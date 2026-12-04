a, b, c=int(input("Enter Number")), int(input("Enter Number")), int(input("Enter Number"))

if a > b and a > c:
    print(a,"is the largest number among",b,"and",c)
elif b > a and b > c:
    print(b,"is the largest number among",a,"and",c)
else:
    print(c,"is the largest number among",a,"and",b)