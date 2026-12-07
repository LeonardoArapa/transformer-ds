import json

import numpy as np
import pandas as pd
import torch
from sklearn.metrics import accuracy_score, confusion_matrix, f1_score, precision_recall_fscore_support
from transformers import AutoModelForSequenceClassification, AutoTokenizer

from config import DATA_DIR, INTENTS, MAX_LENGTH, MODEL_DIR, MODEL_NAME, RESULTS_DIR


def main():
    RESULTS_DIR.mkdir(parents=True, exist_ok=True)
    ruta = MODEL_DIR / "final"
    tokenizer = AutoTokenizer.from_pretrained(ruta)
    model = AutoModelForSequenceClassification.from_pretrained(ruta)
    model.eval()

    df = pd.read_csv(DATA_DIR / "test.tsv", sep="\t", quoting=3, dtype={"texto": str})
    textos = df["texto"].tolist()
    reales = df["etiqueta_id"].tolist()

    preds, scores = [], []
    for i in range(0, len(textos), 64):
        lote = tokenizer(textos[i:i + 64], truncation=True, max_length=MAX_LENGTH,
                         padding=True, return_tensors="pt")
        with torch.no_grad():
            probs = torch.softmax(model(**lote).logits, dim=-1)
        conf, idx = probs.max(dim=-1)
        preds.extend(idx.tolist())
        scores.extend(conf.tolist())

    with open(RESULTS_DIR / "predictions_test.tsv", "w", encoding="utf-8") as f:
        f.write("id\ttexto\treal\tpred\tscore\n")
        for id_, texto, r, p, s in zip(df["id"], textos, reales, preds, scores):
            f.write(f"{id_}\t{texto}\t{r}\t{p}\t{s:.6f}\n")

    labels = list(range(len(INTENTS)))
    cm = confusion_matrix(reales, preds, labels=labels)
    with open(RESULTS_DIR / "confusion_matrix.csv", "w", encoding="utf-8") as f:
        f.write("real/pred," + ",".join(INTENTS) + "\n")
        for nombre, fila in zip(INTENTS, cm):
            f.write(nombre + "," + ",".join(str(int(x)) for x in fila) + "\n")

    p, r, f1, soporte = precision_recall_fscore_support(reales, preds, labels=labels, zero_division=0)
    metricas = {
        "modelo": MODEL_NAME,
        "n_test": len(reales),
        "accuracy": accuracy_score(reales, preds),
        "macro_f1": f1_score(reales, preds, labels=labels, average="macro", zero_division=0),
        "por_clase": {
            INTENTS[i]: {"precision": float(p[i]), "recall": float(r[i]),
                         "f1": float(f1[i]), "soporte": int(soporte[i])}
            for i in labels
        },
    }
    with open(RESULTS_DIR / "metrics.json", "w", encoding="utf-8") as f:
        json.dump(metricas, f, indent=2, ensure_ascii=False)

    print("accuracy", metricas["accuracy"], "macro_f1", metricas["macro_f1"])


if __name__ == "__main__":
    main()
