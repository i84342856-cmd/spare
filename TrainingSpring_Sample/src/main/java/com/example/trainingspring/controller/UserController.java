package com.example.trainingspring.controller; // 修正ポイント1

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

// 修正ポイント2: 自分のパッケージからインポートする
import com.example.trainingspring.entity.User;
import com.example.trainingspring.service.UserService;

/**
 * ユーザー情報 Controller
 */
@Controller
public class UserController {

  /**
   * ユーザー情報 Service（実务担当者を呼び出す）
   */
  @Autowired
  UserService userService;

  /**
   * ユーザー情報一覧画面を表示
   * @param model Model（データを運ぶカゴ）
   * @return ユーザー情報一覧画面のHTML
   */
  @RequestMapping(value = "/user/list", method = RequestMethod.GET)
  public String displayList(Model model) {
    // 1. Serviceに「全員分のデータを取ってきて」と依頼する
    List<User> userlist = userService.searchAll();
    
    // 2. カゴ（Model）に「userlist」という名前でデータを入れる
    model.addAttribute("userlist", userlist);
    
    // 3. userフォルダの中にある list.html を表示する
    return "user/list";
  }
}