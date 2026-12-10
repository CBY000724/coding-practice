PI = 3.141592

def number_input():
    output =input("숫자입력> ")
    return float(output)

def get_circumference(radius):
    return 2 * PI * radius

def get_circle_area(radius):
    return PI * radius * radius

if __name__ == "__main__":
    print("test_module - ",__name__)
    print("get_circumference:",get_circumference(10))
    print("get_circle_area:",get_circle_area(10))