package com.example.trainingspring.entity;
// javax ではなく jakarta を使う
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Entity // これがないとリポジトリでエラーになる
@Data
public class Person {

    @Id // 主キー設定
    @GeneratedValue(strategy = GenerationType.IDENTITY) // MySQLならこれがベスト
    private long id;

    @NotBlank
    @Size(max=10)
    private String name;

    @NotNull
    @Min(1)
    @Max(120)
    private Integer age;

    @NotBlank
    @Size(max=10)
    private String business;

    @NotBlank
    @Email
    @Size(max=64)
    private String email;
}
