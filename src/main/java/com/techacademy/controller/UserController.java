package com.techacademy.controller;

import java.util.Set;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult; // 追加
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute; // 追加
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.techacademy.entity.User;
import com.techacademy.service.UserService;

@Controller
@RequestMapping("user")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    /** 一覧画面を表示 */
    @GetMapping("/list")
    public String getList(Model model) {
        // 全件検索結果をModelに登録
        model.addAttribute("userlist", service.getUserList());
        // user/list.htmlに画面遷移
        return "user/list";
    }
    
    /** User登録画面を表示 */
    @GetMapping("/register")
    public String getRegister(@ModelAttribute User user) {
        // User登録画面に遷移
        return "user/register";
    }

    /** User登録処理 */
    @PostMapping("/register")
    public String postRegister(@Validated User user, BindingResult res, Model model) {
        if(res.hasErrors()) {
            // エラーあり
            return getRegister(user);
        }
        // User登録
        service.saveUser(user);
        // 一覧画面にリダイレクト
        return "redirect:/user/list";
    }
    
    /** User更新画面を表示 */
    @GetMapping("/update/{id}/")
    public String getUser(@PathVariable(name = "id", required = false) Integer id, Model model, @ModelAttribute User user) {
        if (id != null) {
            // 一覧画面から遷移：指定IDのユーザー情報を取得してセット
            model.addAttribute("user", service.getUser(id));
        } else {
            // postUpdate() から遷移：入力値(user)をそのまま利用
            model.addAttribute("user", user);
        }
        // 更新画面を表示
        return "user/update";
    }

    
    /** User更新処理 */
    @PostMapping("/update/{id}/")
    public String postUpdate(@PathVariable("id") Integer id,  @Validated  User user, BindingResult res, Model model) {
        if(res.hasErrors()) {
            // エラーあり
            return getUser(null, model, user);
        }
        // User更新
        service.saveUser(user);
        // 一覧画面にリダイレクト
        return "redirect:/user/list";
    }

//    /** User更新処理 */
//    @PostMapping("/update/{id}/")
//    public String postUser(User user) {
//        // User登録
//        service.saveUser(user);
//        // 一覧画面にリダイレクト
//        return "redirect:/user/list";
//    }
    
    /** User削除処理 */
    @PostMapping(path="list", params="deleteRun")
    public String deleteRun(@RequestParam(name="idck") Set<Integer> idck, Model model) {
        // Userを一括削除
        service.deleteUser(idck);
        // 一覧画面にリダイレクト
        return "redirect:/user/list";
    }
}