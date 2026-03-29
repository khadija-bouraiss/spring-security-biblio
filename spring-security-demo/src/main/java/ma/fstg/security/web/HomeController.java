package ma.fstg.security.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

  @GetMapping("/")
  public String index() { return "index"; }

  @GetMapping("/login")
  public String login() { return "login"; }

  @GetMapping("/user/mon-espace")
  public String user() { return "user_espace"; }

  @GetMapping("/admin/gestion")
  public String admin() { return "admin_gestion"; }
}