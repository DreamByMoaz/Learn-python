import unittest

def add(a, b):
    return a + b

class TestAdd(unittest.TestCase):
    def test_typical(self):
        self.assertEqual(add(2, 3), 5)
    def test_negative(self):
        self.assertTrue(add(2,3) > 0)

result = unittest.TextTestRunner().run(
    unittest.defaultTestLoader.loadTestsFromTestCase(TestAdd)
)
print("OK" if result.wasSuccessful() else "FAIL", result.testsRun)
