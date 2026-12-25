from pathlib import Path
from tempfile import TemporaryDirectory

from main import amount, load, save, total

assert amount("abc") is None
assert amount("0") is None
assert amount("-5") is None
assert amount("250") == 250
assert total([]) == 0
assert total([100, 250]) == 350

with TemporaryDirectory() as folder:
    path = Path(folder) / "test_expenses.txt"
    assert load(path) == []
    save(path, [100, 250, 50])
    assert load(path) == [100, 250, 50]

print("OK")
