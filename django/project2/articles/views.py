from django.shortcuts import render
from django.http import HttpResponse

def home(request):
    return HttpResponse("홈페이지 입니다.")
def create_article(request):
    return HttpResponse("새 게시글 작성 페이지 (고정 URL)")
def article_detail(request,pk):
    return HttpResponse(f"정수 PK 게시글 상세:{pk}")
def article_by_slug_converter(request, slug):
    return HttpResponse(f"slug 컨버터 게시글: {slug}")
def article_by_slug(request,slug):
    return HttpResponse(f"문자열 슬러그 게시글:{slug}")
def user_detail(request, user_id):
    return HttpResponse(f"UUID 사용자 ID: {user_id}")
def serve_file(request, file_path):
    return HttpResponse(f"파일 경로: {file_path}")
