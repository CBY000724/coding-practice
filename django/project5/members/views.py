from django.shortcuts import render
from django.db import connection

def _fetch_all(sql, params=None):
    with connection.cursor() as cursor:
        cursor.execute(sql, params or [])
        columns = [col[0] for col in cursor.description]
        return [dict(zip(columns, row)) for row in cursor.fetchall()]

def home(request):
    return render(request,'members/home.html')

def insert_form(request):
    return render(request,'members/insert.html')

def insert(request):
    if request.method=="POST":
        username = request.POST.get("username")
        email = request.POST.get("email")
        birth_date = request.POST.get("birth_date") or None
        age = request.POST.get("age") or None
        points = request.POST.get("points") or 0
        height = request.POST.get("height") or None
        bio = request.POST.get("bio")
        print(birth_date)
        if birth_date:
            birth_date = birth_date.replace("T", " ")
        print(birth_date)
        sql="""insert into members (username,email,birth_date,age,points,height,bio)
        values (%s,%s,%s,%s,%s,%s,%s)"""
        with connection.cursor() as cursor:
            cursor.execute(sql,[username,email,birth_date,age,points,height,bio])
    return render(request,'members/home.html')

def list_members(request):
    # 검색 결과가 딕셔너리 배열로 members에 들어간다
    members=_fetch_all("select id,username,email,birth_date,age,points,height,bio,created_at,updated_at "
                       "from members Order by id desc")
    print(members)
    return render(request,"members/list.html",{"members":members})