package com.example.trainingspring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.trainingspring.entity.User;

/**
 * ユーザー情報 Repository
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // これだけで「保存」「全検索」「削除」などの基本機能が全部使えます。
    // Spring Data JPAという機能が、裏側で魔法のようにSQLを作ってくれます。
}