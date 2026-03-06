package com.example.trainingspring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.trainingspring.entity.User;
import com.example.trainingspring.repository.UserRepository;

/**
 * ユーザー情報 Service
 */
@Service
public class UserService {

    @Autowired
    UserRepository userRepository; // さっき作った窓口を自動で呼び出します

    public List<User> searchAll() {
        // 台帳の中身を「全部持ってきて！」とお願いするだけのシンプルな業務です
        return userRepository.findAll();
    }
}
