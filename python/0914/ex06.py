def create_student(name,korean=0,math=0,english=0,science=0):
    return {"name":name,"korean":korean,"math":math,"english":english,"science":science}

students=[
    create_student("윤인성1",100,100,100,100),
    create_student("윤인성2",96,95,93,96),
    {"name":"윤인성2","korean":57,"math":58,"english":81,"science":82},
    {"name":"윤인성3","korean":47,"math":68,"english":83,"science":94},
    {"name":"윤인성4","korean":77,"math":78,"english":85,"science":72},
    {"name":"윤인성5","korean":87,"math":88,"english":83,"science":95},
    {"name":"윤인성6","korean":89,"math":98,"english":93,"science":85}
]

print("name","sum","avg",sep="\t")

def student_get_sum(student):
    return student["korean"] + student["math"] + student["english"] + student["science"]

def student_get_avg(student):
    return student_get_sum(student) / 4

def student_to_string(student):
    return "{}\t{}\t{}\t".format(student["name"],student_get_sum(student),student_get_avg(student))
                                                                               
for student in students:
   print(student_to_string(student))
# print(students)
