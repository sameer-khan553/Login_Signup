package Login_Create.Controller;

import Login_Create.entity.User;
import Login_Create.repo.userRepo;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class userController {
    @Autowired
    private userRepo userRepo;

    // ================= UI PAGES =================
    @GetMapping("/register")
    public String registerPage() {
        return "register"; // register.html
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name, Model model){
        model.addAttribute("msg", name + ", Good evening...!!!");
        return "";
    }
    // ================= FORM ACTIONS =================
    @PostMapping("/register")
    public String register(@ModelAttribute User user, Model model) {
        if (userRepo.existsByEmail(user.getEmail())) {
            model.addAttribute("error", "User already exists");
            return "register";
        }
        userRepo.save(user);
        model.addAttribute("success", "User registered successfully");
        return "login";
    }
    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        User user = userRepo.findByEmail(email);

        if (user == null || !user.getPassword().equals(password)) {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
        session.setAttribute("user", user);
        return "redirect:/dashboard";

    }
    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("user", user);

        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate(); // destroys session

        return "redirect:/login";
    }
}
