package oit.is.__group1.g1_4.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.ModelMap;
import java.security.Principal;

@Controller
public class Sample31Controller {

  // 首頁只負責出超連結（static/index.html 會處理）
  @GetMapping("/sample3/step1")
  public String sample31(ModelMap model, Principal prin) {
    String loginUser = prin.getName();
    model.addAttribute("login_user", loginUser);
    return "sample31"; // 對應 templates/sample31.html
  }

  @GetMapping("/sample3/step3")
  public String sample33() {
    return "sample33"; // 對應 templates/sample31.html
  }
}
