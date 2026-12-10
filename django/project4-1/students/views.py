from django.shortcuts import render
from django.http import HttpResponse


def home(request):
    return render(request, 'students/home.html')


def get_send_page(request):
    context = {
        'title': 'GET 전송 페이지',
        'studentname': 'hong',
        'email': 'hong@example.com',
        'grade': '1',
        'gpa': '4.5',
        'height': '175.50',
        'bio': '안녕하세요. Django GET 실습입니다.',
    }
    return render(request, 'students/get_send_page.html', context)


def get_receive_page(request):
    studentname = request.GET.get('studentname', 'hong')
    email = request.GET.get('email', 'hong@example.com')
    grade = request.GET.get('grade', '1')
    gpa = request.GET.get('gpa', '4.5')
    height = request.GET.get('height', '175.50')
    bio = request.GET.get('bio', '안녕하세요. Django GET 실습입니다.')

    context = {
        'title': 'GET 수신 페이지',
        'studentname': studentname,
        'email': email,
        'grade': grade,
        'gpa': gpa,
        'height': height,
        'bio': bio,
        'message': 'URL 쿼리스트링으로 전달된 데이터가 수신되었습니다.',
    }
    return render(request, 'students/get_receive_page.html', context)


def get_page(request):
    return get_send_page(request)


def post_send_page(request):
    context = {
        'title': 'POST 전송 페이지',
        'studentname': 'hong',
        'email': 'hong@example.com',
        'grade': '1',
        'gpa': '4.5',
        'height': '175.50',
        'bio': '안녕하세요. Django POST 실습입니다.',
        'message': '아래 폼을 작성하고 제출하면 POST 방식으로 받습니다.',
    }
    return render(request, 'students/post_send_page.html', context)


def post_receive_page(request):
    if request.method == 'POST':
        studentname = request.POST.get('studentname', 'hong')
        email = request.POST.get('email', 'hong@example.com')
        grade = request.POST.get('grade', '1')
        gpa = request.POST.get('gpa', '4.5')
        height = request.POST.get('height', '175.50')
        bio = request.POST.get('bio', '안녕하세요. Django POST 실습입니다.')

        context = {
            'title': 'POST 수신 페이지',
            'submitted': True,
            'studentname': studentname,
            'email': email,
            'grade': grade,
            'gpa': gpa,
            'height': height,
            'bio': bio,
            'message': '폼으로 전송된 데이터가 수신되었습니다.',
        }
        return render(request, 'students/post_receive_page.html', context)

    context = {
        'title': 'POST 수신 페이지',
        'submitted': False,
        'studentname': 'hong',
        'email': 'hong@example.com',
        'grade': '1',
        'gpa': '4.5',
        'height': '175.50',
        'bio': '안녕하세요. Django POST 실습입니다.',
        'message': 'POST 전송 페이지에서 데이터를 보낸 뒤 이 페이지에서 확인합니다.',
    }
    return render(request, 'students/post_receive_page.html', context)


def post_page(request):
    return post_send_page(request)


