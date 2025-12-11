package com.example.erp.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
@Controller
public class HomeController {
 @GetMapping("/home")
 public String home(HttpSession s,Model m){
   Object u=s.getAttribute("user");
   if(u==null)return "redirect:/";
   m.addAttribute("username",u.toString());
   return "home";
 }
 @GetMapping("/exams")
 public String exams(HttpSession s){
   return s.getAttribute("user")==null? "redirect:/":"exams";
 }
 @GetMapping("/fees")
 public String fees(HttpSession s){
   return s.getAttribute("user")==null? "redirect:/":"fees";
 }
}
