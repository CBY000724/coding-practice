from django.shortcuts import render,redirect
from django.http import HttpResponse

# Create your views here.
def index(request):
    return HttpResponse("hello, django")
def hello_name(request,name):
    return HttpResponse(f"Hello,{name}!")
def hello_page(request):
    context={
        'user_name':'Django Route'
    }
    return render(request,'hello/hello_page.html',context)
def my_view(request):
    return redirect('hello_name',name='world')
def java_world(request):
    return HttpResponse(f"java world")
def item_num(request,item_id):
    return HttpResponse(f"상품 번호:{item_id}")
def board_detail(request,category,post):
    return HttpResponse(f"게시판:{category}/글 번호:{post}")