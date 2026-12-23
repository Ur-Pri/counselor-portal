package in.project_1.controller;

import in.project_1.dto.EnqFilterReqDto;
import in.project_1.dto.EnquiryDto;
import in.project_1.entity.Enquiry;
import in.project_1.service.CourseService;
import in.project_1.service.EnquiryService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@Controller
public class EnquiryController {
    private EnquiryService enquiryService;
    private CourseService courseService;

    public EnquiryController(CourseService courseService, EnquiryService enquiryService) {
        this.courseService = courseService;
        this.enquiryService = enquiryService;
    }
    @GetMapping("/enquiry")
    public String returnEnqForm(Model model) {
        model.addAttribute("enquiryDto", new EnquiryDto());
        model.addAttribute("courses", courseService.getCourse());
        return "add-enq";
    }
    @PostMapping("/enquiry")
    public String addEnquiry(EnquiryDto enquiryDto, Model model, HttpServletRequest req){
        HttpSession session = req.getSession(false);
        Integer cid = (Integer) session.getAttribute("cid");
        Boolean issaved = enquiryService.addEnquiry(enquiryDto,cid);
        if(issaved){
             model.addAttribute("success","successfully added");
        }else model.addAttribute("fail","failed");
        model.addAttribute("enquiryDto",new EnquiryDto());
        model.addAttribute("courses",courseService.getCourse());
        return "add-enq";
    }
    @GetMapping("/view-enquiries")
    public String viewEnquiries (Model model,HttpServletRequest request){
        HttpSession session = request.getSession(false);
        Integer cid = (Integer) session.getAttribute("cid");
        List<Enquiry> allEnquiries = enquiryService.getAllEnquiries(cid);
        model.addAttribute("enqs",allEnquiries);
        model.addAttribute("filter",new EnqFilterReqDto());
        model.addAttribute("courses",courseService.getCourse());
        return "view-enqs";

    }
    @PostMapping("/filter-enqs")
    public String filterEnquiries(EnqFilterReqDto enqFilterReqDto,Model model,HttpServletRequest request){
        HttpSession session = request.getSession(false);
        Integer cid = (Integer) session.getAttribute("cid");
        List<Enquiry> allEnquiries = enquiryService.getEnquiriesWithFilters(enqFilterReqDto,cid);
        model.addAttribute("enqs",allEnquiries);
        model.addAttribute("filter",new EnqFilterReqDto());
        model.addAttribute("courses",courseService.getCourse());
        return "view-enqs";
    }
    @GetMapping("/edit-enq")
    public String editEnquiry(@RequestParam Integer enqId, Model model) {
        EnquiryDto enquiryDto = enquiryService.editEnquiry(enqId);
        model.addAttribute("enquiryDto", enquiryDto);
        model.addAttribute("courses", courseService.getCourse());
        return "edit-enq";
    }
}
