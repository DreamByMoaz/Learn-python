def gross(net):
    """Return gross using the exercise VAT rate of 23%."""
    # Fixed demonstration rate, not a tax calculator.
    return net * 1.23


print(gross(100))
