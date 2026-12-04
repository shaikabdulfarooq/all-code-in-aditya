i=chr(ord('A'))
for i in range(ord('A'), ord('F')):
    for j in range(1,i+1):
        print(chr(i),end="")
    print("*")