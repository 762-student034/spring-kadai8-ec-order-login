package com.example.demo.data;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.Data;

@Data
public class CustomerForm {

    @NotBlank(message = "名前は必須です")
    private String name;

    @NotBlank(message = "住所は必須です")
    private String address;

    @NotBlank(message = "電話番号は必須です")
    @Pattern(regexp = "^[0-9]{10,11}$", message = "電話番号は10〜11桁の数字のみです")
    private String telNo;

    @NotBlank(message = "メールは必須です")
    @Email(message = "メール形式が正しくありません")
    private String email;

    @NotBlank(message = "パスワードは必須です")
    private String password;

    @NotBlank(message = "パスワードは必須です")
    private String passwordConfirm;

    // getters & setters
}


