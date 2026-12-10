from django.shortcuts import render
from django.http import HttpResponse
from datetime import datetime


class User:
    def __init__(self, name, is_authenticated, is_staff):
        self.name = name
        self.is_authenticated = is_authenticated
        self.is_staff = is_staff

def home(request):
    context={

    }
    return render(request,'blog/home.html',context)
def index(request):
    context = {
        'title': 'Django 템플릿 문법 실습',
        'username': '홍길동',
        'user': User('홍길동', True, False),
        'items': ['사과', '바나나', '딸기'],
        'info': {'key': 'value', 'count': 42},
        'today': datetime.now(),
    }
    return render(request,'blog/index.html',context)
def filter_demo(request):
    context = {
        'name': '  django template  ',
        'text': '첫 번째 줄입니다.\n두 번째 줄입니다.',
        'long_text': '이 문장은 매우 길어서 잘라야 합니다. ' * 10,
        'price': 12345.6789,
        'empty_value': '',
        'none_value': None,
        'html_content': '<strong>안녕하세요</strong>',
        'numbers': [1, 2, 3, 4, 5],
        'date': datetime.now(),
    }
    return render(request, 'blog/filter_demo.html', context)
def if_demo(request):
    context = {
        'user': User('관리자', True, True),
        'age': 25,
        'is_staff': True,
        'score': 85,
    }
    return render(request, 'blog/if_demo.html', context)
def for_demo(request):
    posts = [
        {'title': '첫 번째 글', 'author': '홍길동', 'views': 10},
        {'title': '두 번째 글', 'author': '김철수', 'views': 5},
        {'title': '세 번째 글', 'author': '이영희', 'views': 20},
        {'title': '네 번째 글', 'author': '박민수', 'views': 15},
    ]
    context = {'posts': posts}
    return render(request, 'blog/for_demo.html', context)

def url_demo(request):
    return render(request, 'blog/url_demo.html')




def static_demo(request):
    return render(request, 'blog/static_demo.html')




def include_demo(request):
    return render(request, 'blog/include_demo.html')




def with_demo(request):
    context = {'post': {'title': '제목', 'comments': ['댓글1', '댓글2', '댓글3']}}
    return render(request, 'blog/with_demo.html', context)




def csrf_demo(request):
    if request.method == 'POST':
        return HttpResponse("폼이 제출되었습니다!")
    return render(request, 'blog/csrf_demo.html')




def inheritance_demo(request):
    context = {'title': '상속 데모 페이지', 'message': '자식 템플릿에서 정의한 내용입니다.'}
    return render(request, 'blog/child.html', context)




def comment_demo(request):
    return render(request, 'blog/comment_demo.html')