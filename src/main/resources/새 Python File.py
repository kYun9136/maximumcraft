from pathlib import Path

JAVA_SRC = Path(r"D:\Java\Workspace\maximumcraft\src\main\java")
KEYWORDS = ("banana", "orange", "Registries.ITEM", "Registry.register", "Identifier")


def search_java_items(root_dir: Path) -> None:
    if not root_dir.exists():
        print(f"[경로 없음] {root_dir}")
        return

    for java_file in root_dir.rglob("*.java"):
        lines = java_file.read_text(encoding="utf-8").splitlines()
        hits = []
        for idx, line in enumerate(lines, start=1):
            if "banana" in line.lower() or "orange" in line.lower() or "register" in line.lower():
                hits.append((idx, line.strip()))

        if any("banana" in l.lower() or "orange" in l.lower() for _, l in hits):
            print(f"\n[파일] {java_file}")
            for line_no, text in hits:
                print(f"  {line_no}: {text}")


if __name__ == "__main__":
    search_java_items(JAVA_SRC)
