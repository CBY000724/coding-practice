class Student:
    def __init__(self,name,korean,math,english,science):
        self.name = name
        self.korean = korean
        self.math = math
        self.english = english
        self.science = science

    def get_sum(self):
        total = self.korean+self.math+self.english+self.science
        return total

    def get_average(self):
        return self.get_sum() / 4

    def to_string(self):
        return "{}\t{}\t{}".format(self.name,self.get_sum(),self.get_average())

students = [
    Student("윤인성1",88,89,83,85),
    Student("윤인성2",85,99,84,95),
    Student("윤인성3",83,83,98,93),
    Student("윤인성4",82,85,85,91),
    Student("윤인성5",81,86,78,92)
]

print("이름","총점","평균",sep="\t")
for student in students:
    print(student.to_string())