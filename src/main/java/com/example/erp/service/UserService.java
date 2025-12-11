package com.example.erp.service;
import org.springframework.stereotype.Service;
@Service
public class UserService {
  public boolean validate(String u,String p){ return "admin".equals(u)&&"admin".equals(p); }
}
