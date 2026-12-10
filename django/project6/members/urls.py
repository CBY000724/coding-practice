from django.urls import path
from . import views

app_name="members"

urlpatterns = [
    path("", views.list_members, name="list"),
    path("insert/", views.insert_form, name="insert_form"),
    path("insert/save/", views.insert, name="insert"),
    path("<int:member_id>/delete/", views.delete, name="delete"),
    path("<int:member_id>/edit/", views.edit_form, name="edit_form"),
    path("<int:member_id>/update/", views.update, name="update"),
    path("<int:member_id>/", views.detail, name="detail"),
]