package com.example.crud;


import jakarta.validation.constraints.*;
public class CustomerForm {
    @NotBlank(message="고객명을 입력하세요.") @Size(max=100, message="고객명은 100자 이하입니다.")
    private String name;
    @NotBlank(message="이메일을 입력하세요.") @Email(message="올바른 이메일을 입력하세요.") @Size(max=255, message="이메일은 255자 이하입니다.")
    private String email;
    @Size(max=30, message="연락처는 30자 이하입니다.") private String phone;
    public static CustomerForm from(Customer c) {
        CustomerForm f=new CustomerForm(); f.name=c.getName(); f.email=c.getEmail(); f.phone=c.getPhone(); return f;
    }
    public String getName() { return name; }
    public void setName(String value) { this.name = value; }
    public String getEmail() { return email; }
    public void setEmail(String value) { this.email = value; }
    public String getPhone() { return phone; }
    public void setPhone(String value) { this.phone = value; }
}
