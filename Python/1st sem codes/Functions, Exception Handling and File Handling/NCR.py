def ncr(n, r):
    if n < 0 or r < 0 or r > n:
        return 0
    
    def fact(num):
        res = 1
        for i in range(2, num + 1):
            res *= i
        return res

    return fact(n) // (fact(r) * fact(n - r))

print(ncr(20, 30))  
print(ncr(50000, 2000))    