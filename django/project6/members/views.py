from django.shortcuts import render,redirect
from django.db import connection

def _fetch_all(sql, params=None):
    with connection.cursor() as cursor:
        cursor.execute(sql, params or [])
        columns = [col[0] for col in cursor.description]
        return [dict(zip(columns, row)) for row in cursor.fetchall()]

def _fetch_one(sql, params=None):
    rows = _fetch_all(sql, params)
    return rows[0] if rows else None
    
def home(request):
    return render(request,'members/home.html')

def list_members(request):
    # 배열형태에 딕셔너리를 담은형태
    members = _fetch_all(
        "SELECT id, username, email, birth_date, age, points, height, bio, created_at, updated_at "
        "FROM members ORDER BY id DESC"
    )
    return render(request, "members/list.html", {"members": members})

def insert_form(request):
    return render(request, "members/insert.html")

def insert(request):
    if request.method == "POST":
        username = request.POST.get("username")
        email = request.POST.get("email")
        birth_date = request.POST.get("birth_date") or None
        age = request.POST.get("age") or None
        points = request.POST.get("points") or 0
        height = request.POST.get("height") or None
        bio = request.POST.get("bio")

        if birth_date:
            birth_date = birth_date.replace("T", " ")

        sql = """
            INSERT INTO members (username, email, birth_date, age, points, height, bio)
            VALUES (%s, %s, %s, %s, %s, %s, %s)
        """
        with connection.cursor() as cursor:
            cursor.execute(sql, [username, email, birth_date, age, points, height, bio])

    return redirect("members:list")

def delete(request, member_id):
    if request.method == "POST":
        with connection.cursor() as cursor:
            cursor.execute("DELETE FROM members WHERE id = %s", [member_id])

    return redirect("members:list")

def edit_form(request, member_id):
    member = _fetch_one(
        "SELECT id, username, email, birth_date, age, points, height, bio "
        "FROM members WHERE id = %s",
        [member_id],
    )
    if member is None:
        return redirect("members:list")
    return render(request, "members/edit.html", {"member": member})

def update(request, member_id):
    if request.method == "POST":
        username = request.POST.get("username")
        email = request.POST.get("email")
        birth_date = request.POST.get("birth_date") or None
        age = request.POST.get("age") or None
        points = request.POST.get("points") or 0
        height = request.POST.get("height") or None
        bio = request.POST.get("bio")

        if birth_date:
            birth_date = birth_date.replace("T", " ")

        sql = """
            UPDATE members
            SET username=%s, email=%s, birth_date=%s, age=%s, points=%s, height=%s, bio=%s
            WHERE id=%s
        """
        with connection.cursor() as cursor:
            cursor.execute(sql, [username, email, birth_date, age, points, height, bio, member_id])

    return redirect("members:list")


def detail(request, member_id):
    member = _fetch_one(
        "SELECT id, username, email, birth_date, age, points, height, bio, created_at, updated_at "
        "FROM members WHERE id = %s",
        [member_id],
    )
    if member is None:
        return redirect("members:list")
    return render(request, "members/detail.html", {"member": member})