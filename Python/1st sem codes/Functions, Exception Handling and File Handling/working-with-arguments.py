def calc_bill (price, qty=1, discount=0):
    total = price * qty
    return total - total * discount / 100
def total_marks(*marks):
    return sum(marks)
def show_info(**details):
    for k, v in details.items():
        print(k, "=", v)
print(total_marks(80, 75, 92))
show_info(name="farooq", course="MCA")
print(calc_bill(250,3))
print(calc_bill(350,7))