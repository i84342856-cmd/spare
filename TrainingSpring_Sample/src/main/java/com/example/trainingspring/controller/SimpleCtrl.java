package com.example.trainingspring.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;



@Controller
public class SimpleCtrl {
	@GetMapping("/hello")
	public String hello() {
		return "Hello";
	}
	
	@GetMapping("/hello/msg")
	public String hello(@RequestParam("ans")String msg,Model model) {
		model.addAttribute("answer", msg);
		return "Hello";
	}
	
	// http://localhost:8080/hello/msg?ans=100
	
	@GetMapping("/hello/msg2")
	public String hello2(
			@RequestParam("ansa")String msga,
			@RequestParam("ansb")String msgb,
			Model model) {
		String msgab = msga + msgb;
		model.addAttribute("answer", msgab);
		return "Hello";
	// http://localhost:8080/hello/msg2?ansa=100&ansb=200
	}
	
	// GETリクエストの名前と変数名を同一にしたい場合
	@GetMapping("/hello/msg3")
	public String hello3(
			@RequestParam String msga,
			@RequestParam String msgb,
			Model model) {
		String msgab = msga + msgb;
		model.addAttribute("answer", msgab);
		return "Hello";
	// http://localhost:8080/hello/msg3?msga=100&msgb=200
	}
	
	// @PathVariableでGetリクエストを受け取る
	@GetMapping("/hello/{msg5}")
	public String hello5(@PathVariable String msg5,
			Model model) {
		model.addAttribute("answer", msg5);
		return "Hello";
	// http://localhost:8080/hello/msg5
	}
}
