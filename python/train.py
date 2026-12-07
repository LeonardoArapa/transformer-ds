import numpy as np
import pandas as pd
from datasets import Dataset
from sklearn.metrics import accuracy_score, f1_score
from transformers import (
    AutoModelForSequenceClassification,
    AutoTokenizer,
    Trainer,
    TrainingArguments,
)

from config import (
    BATCH_SIZE,
    DATA_DIR,
    EPOCHS,
    INTENTS,
    LEARNING_RATE,
    MAX_LENGTH,
    MODEL_DIR,
    MODEL_NAME,
    SEED,
)


def leer(split):
    df = pd.read_csv(DATA_DIR / f"{split}.tsv", sep="\t", quoting=3, dtype={"texto": str})
    return Dataset.from_dict({"texto": df["texto"].tolist(), "label": df["etiqueta_id"].tolist()})


def metricas(eval_pred):
    logits, labels = eval_pred
    pred = np.argmax(logits, axis=-1)
    return {
        "accuracy": accuracy_score(labels, pred),
        "macro_f1": f1_score(labels, pred, average="macro"),
    }


def main():
    tokenizer = AutoTokenizer.from_pretrained(MODEL_NAME)

    def tokenizar(lote):
        return tokenizer(lote["texto"], truncation=True, max_length=MAX_LENGTH)

    train = leer("train").map(tokenizar, batched=True)
    val = leer("validation").map(tokenizar, batched=True)

    model = AutoModelForSequenceClassification.from_pretrained(
        MODEL_NAME,
        num_labels=len(INTENTS),
        id2label={i: n for i, n in enumerate(INTENTS)},
        label2id={n: i for i, n in enumerate(INTENTS)},
    )

    args = TrainingArguments(
        output_dir=str(MODEL_DIR / "checkpoints"),
        num_train_epochs=EPOCHS,
        per_device_train_batch_size=BATCH_SIZE,
        per_device_eval_batch_size=BATCH_SIZE,
        learning_rate=LEARNING_RATE,
        eval_strategy="epoch",
        save_strategy="epoch",
        load_best_model_at_end=True,
        metric_for_best_model="macro_f1",
        seed=SEED,
        report_to="none",
    )

    trainer = Trainer(
        model=model,
        args=args,
        train_dataset=train,
        eval_dataset=val,
        tokenizer=tokenizer,
        compute_metrics=metricas,
    )
    trainer.train()
    trainer.save_model(str(MODEL_DIR / "final"))
    tokenizer.save_pretrained(str(MODEL_DIR / "final"))


if __name__ == "__main__":
    main()
