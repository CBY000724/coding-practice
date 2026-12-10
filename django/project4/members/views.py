from django.shortcuts import render
from django.http import HttpResponse


def home(request):
    return render(request, 'members/home.html')


def get_send_page(request):
    context = {
        'title': 'GET 전송 페이지',
        'username': 'hong',
        'email': 'hong@example.com',
        'birth_date': '1998-05-20T12:30:45',
        'age': '27',
        'points': '1500',
        'height': '175.50',
        'bio': '안녕하세요. Django GET 실습입니다.',
    }
    return render(request, 'members/get_send_page.html', context)


def get_receive_page(request):
    username = request.GET.get('username', 'hong')
    email = request.GET.get('email', 'hong@example.com')
    birth_date = request.GET.get('birth_date', '1998-05-20T12:30:45')
    age = request.GET.get('age', '27')
    points = request.GET.get('points', '1500')
    height = request.GET.get('height', '175.50')
    bio = request.GET.get('bio', '안녕하세요. Django GET 실습입니다.')

    context = {
        'title': 'GET 수신 페이지',
        'username': username,
        'email': email,
        'birth_date': birth_date,
        'age': age,
        'points': points,
        'height': height,
        'bio': bio,
        'message': 'URL 쿼리스트링으로 전달된 데이터가 수신되었습니다.',
    }
    return render(request, 'members/get_receive_page.html', context)


def get_page(request):
    return get_send_page(request)


def post_send_page(request):
    context = {
        'title': 'POST 전송 페이지',
        'username': 'hong',
        'email': 'hong@example.com',
        'birth_date': '1998-05-20T12:30:45',
        'age': '27',
        'points': '1500',
        'height': '175.50',
        'bio': '안녕하세요. Django POST 실습입니다.',
        'message': '아래 폼을 작성하고 제출하면 POST 방식으로 받습니다.',
    }
    return render(request, 'members/post_send_page.html', context)


def post_receive_page(request):
    if request.method == 'POST':
        username = request.POST.get('username', 'hong')
        email = request.POST.get('email', 'hong@example.com')
        birth_date = request.POST.get('birth_date', '1998-05-20T12:30:45')
        age = request.POST.get('age', '27')
        points = request.POST.get('points', '1500')
        height = request.POST.get('height', '175.50')
        bio = request.POST.get('bio', '안녕하세요. Django POST 실습입니다.')

        context = {
            'title': 'POST 수신 페이지',
            'submitted': True,
            'username': username,
            'email': email,
            'birth_date': birth_date,
            'age': age,
            'points': points,
            'height': height,
            'bio': bio,
            'message': '폼으로 전송된 데이터가 수신되었습니다.',
        }
        return render(request, 'members/post_receive_page.html', context)

    context = {
        'title': 'POST 수신 페이지',
        'submitted': False,
        'username': 'hong',
        'email': 'hong@example.com',
        'birth_date': '1998-05-20T12:30:45',
        'age': '27',
        'points': '1500',
        'height': '175.50',
        'bio': '안녕하세요. Django POST 실습입니다.',
        'message': 'POST 전송 페이지에서 데이터를 보낸 뒤 이 페이지에서 확인합니다.',
    }
    return render(request, 'members/post_receive_page.html', context)


def post_page(request):
    return post_send_page(request)


