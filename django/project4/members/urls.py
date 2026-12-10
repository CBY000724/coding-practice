from django.urls import path
from . import views

urlpatterns = [
    path('', views.home, name='home'),
    path('get-page/', views.get_page, name='get_page'),
    path('get-send-page/', views.get_send_page, name='get_send_page'),
    path('get-receive-page/', views.get_receive_page, name='get_receive_page'),
    path('post-page/', views.post_page, name='post_page'),
    path('post-send-page/', views.post_send_page, name='post_send_page'),
    path('post-receive-page/', views.post_receive_page, name='post_receive_page'),
]
