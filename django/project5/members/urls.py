from django.urls import path
from . import views

app_name="member"

urlpatterns = [
    path('',views.home,name='home'),
    path('insert/',views.insert_form,name='insert_form'),
    path('insert/save/',views.insert,name='insert'),
    path('list/',views.list_members,name='list'),
]