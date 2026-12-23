package in.project_1.controller;

import in.project_1.dto.DashboardResponseDto;
import in.project_1.entity.Counselor;
import in.project_1.service.CounselorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CounselorController {

    private CounselorService counselorService;

    public CounselorController(CounselorService counselorService) {
        this.counselorService = counselorService;

        }
    @GetMapping("/")
    public String home() {
        return "index";
    }
        @GetMapping("/login")
    public String loginForm(Model model){
        model.addAttribute("counselor",new Counselor() );
        return "login";
        }
        @PostMapping("/login")
    public String login(@ModelAttribute("counsellor") Counselor counselor, Model model, HttpServletRequest req){
            Counselor counselor1 = counselorService.login(counselor.getEmail(),counselor.getPwd());
            if(counselor1 != null){
                HttpSession session = req.getSession(true);
                session.setAttribute("cid",counselor1.getCounselorId());
                return "redirect:dashboard";
            }
            else {
                model.addAttribute("error","Invalid");
                return "login";
            }
        }
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("counsellor", new Counselor());
        return "register";
    }
    @PostMapping("/register")
    public String handleRegistration(@ModelAttribute("counsellor") Counselor counsellor, Model model) {
        boolean isSaved = counselorService.saveCouselor(counsellor);
        if (isSaved) {
            model.addAttribute("success", "registration successful");
        } else {
            model.addAttribute("error", "Registration Failed");
        }
        model.addAttribute("counsellor", new Counselor());
        return "register";
    }
    @GetMapping(value = "/dashboard")
    public String buildDashboard (Model model ,HttpServletRequest req){
        HttpSession session = req.getSession(false);
        Integer counselorId = (Integer) session.getAttribute("cid");
        DashboardResponseDto dashboardResponseDto = counselorService.getDashboardInfo(counselorId);
        model.addAttribute("dashboardInfo",dashboardResponseDto);
        return "dashboard";
    }
    @GetMapping("/logout")
    public String logout(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        session.invalidate();
        return "redirect:/";
    }
}
