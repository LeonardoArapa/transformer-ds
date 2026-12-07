import json

from datasets import load_dataset

from config import DATA_DIR, DATASET, INTENTS, LOCALE


def limpiar(texto):
    return " ".join(texto.replace("\t", " ").replace("\n", " ").split())


def cargar():
    try:
        return load_dataset(DATASET, LOCALE)
    except Exception:
        return load_dataset(DATASET, LOCALE, trust_remote_code=True)


def main():
    ds = cargar()
    DATA_DIR.mkdir(parents=True, exist_ok=True)
    id_por_intent = {nombre: i for i, nombre in enumerate(INTENTS)}
    resumen = {}

    for split in ["train", "validation", "test"]:
        nombres = ds[split].features["intent"].names
        filas = []
        for fila in ds[split]:
            nombre = nombres[fila["intent"]]
            if nombre in id_por_intent:
                filas.append((limpiar(fila["utt"]), id_por_intent[nombre], nombre))

        with open(DATA_DIR / f"{split}.tsv", "w", encoding="utf-8") as f:
            f.write("id\ttexto\tetiqueta_id\tetiqueta\n")
            for i, (texto, eid, nombre) in enumerate(filas, start=1):
                f.write(f"{i}\t{texto}\t{eid}\t{nombre}\n")

        conteo = {nombre: 0 for nombre in INTENTS}
        for _, _, nombre in filas:
            conteo[nombre] += 1
        resumen[split] = {"total": len(filas), "por_clase": conteo}

    with open(DATA_DIR / "labels.txt", "w", encoding="utf-8") as f:
        f.write("\n".join(INTENTS) + "\n")

    with open(DATA_DIR / "split_summary.json", "w", encoding="utf-8") as f:
        json.dump(resumen, f, indent=2, ensure_ascii=False)

    for split, datos in resumen.items():
        print(split, datos["total"])


if __name__ == "__main__":
    main()
