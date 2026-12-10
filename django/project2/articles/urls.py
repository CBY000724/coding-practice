from django.urls import path
from . import views

urlpatterns=[
    path('',views.home,name='home'),
    #고정 문자열 경로
    path('articles/new',views.create_article,name='create_article'),
    #정수 컨버터
    path('articles/<int:pk>',views.article_detail,name='article_detail'),
    # slug 컨버터 - 영문자, 숫자, 하이픈, 언더스코어만 허용
    path('posts/<slug:slug>/', views.article_by_slug_converter, name='post_by_slug'),
    path('articles/<str:slug>',views.article_by_slug,name='article_by_slug'),
    # UUID 컨버터
    path('users/<uuid:user_id>/', views.user_detail, name='user_detail'),
    # path 컨버터 - 슬래시 포함 전체 경로
    #    이 패턴은 '/files/' 뒤의 모든 경로를 하나의 변수로 받습니다.
    #    주의: 이 패턴은 매우 포괄적이므로 다른 패턴의 하위 경로와 충돌할 수 있습니다.
    #    보통 마지막에 배치하거나 특정 prefix 아래에서만 사용합니다.
    path('files/<path:file_path>/', views.serve_file, name='serve_file'),
]