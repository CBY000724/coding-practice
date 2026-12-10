def print_3_times(value,n):
    for i in range(n):
        print(value)
    
def print_n(n,*values):
    for i in range(n):
        for str in values:
            print(str)

print_3_times("안녕",3)
print_3_times("반가워",4)

print_n(2,"1","2")
print_n(3,"11","22","33","44")

def f(x):
    return 2*x + 1
print(f(10))

def f(x):
    return x**2 + 2*x + 1
print(f(10))

def mul(*values):
    result = 1
    for i in values:
       result *= i
    return result

print(mul(5,7,9,10))