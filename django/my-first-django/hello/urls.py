from django.urls import path
from . import views


urlpatterns = [
    path('',views.index, name='index'),
    path('hello/<str:name>/',views.hello_name,name='hello_name'),
    path('hello-page/',views.hello_page,name='hello_page'),
    path('my-view', views.my_view,name='my_view'),
    path('java-world',views.java_world,name="java_world"),
    path('items/<int:item_id>/',views.item_num,name="item_num"),
    path('board/<str:category>/<int:post>',views.board_detail,name="board_detail")
]