from django.urls import path
from . import views

urlpatterns = [
    path('',views.home, name='home'),
    path('index/',views.index,name='index'),
    path('filter/',views.filter_demo,name='filter_demo'),
    path('if/', views.if_demo, name='if_demo'),
    path('for/', views.for_demo, name='for_demo'),
    path('url/', views.url_demo, name='url_demo'),
    path('static-demo/', views.static_demo, name='static_demo'),
    path('include/', views.include_demo, name='include_demo'),
    path('with/', views.with_demo, name='with_demo'),
    path('csrf/', views.csrf_demo, name='csrf_demo'),
    path('inheritance/', views.inheritance_demo, name='inheritance_demo'),
    path('comment/', views.comment_demo, name='comment_demo'),
]