package in.project_1.service;

import in.project_1.dto.EnqFilterReqDto;
import in.project_1.dto.EnquiryDto;
import in.project_1.entity.Counselor;
import in.project_1.entity.Course;
import in.project_1.entity.Enquiry;
import in.project_1.repo.CounselorRepo;
import in.project_1.repo.CourseRepo;
import in.project_1.repo.EnquiryRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EnquiryServiceImpl implements EnquiryService{
    private EnquiryRepo enquiryRepo;
    private CounselorRepo counselorRepo;
    private CourseRepo courseRepo;

    public EnquiryServiceImpl(CounselorRepo counselorRepo, EnquiryRepo enquiryRepo,CourseRepo courseRepo) {
        this.counselorRepo = counselorRepo;
        this.enquiryRepo = enquiryRepo;
        this.courseRepo = courseRepo;
    }

    @Override
    public boolean addEnquiry(EnquiryDto enqDto, Integer counsellorId) {
        Enquiry enquiry = new Enquiry();
        BeanUtils.copyProperties(enqDto, enquiry);

        Course course = courseRepo.findById(enqDto.getCourseId()).get();
        Counselor counsellor = counselorRepo.findById(counsellorId) .get();


        enquiry. setCourse (course);
        enquiry.setCounselor(counsellor);
        try{
            enquiryRepo.save(enquiry);
            return true;
        }catch (Exception e){
            return false;
        }


    }

    @Override
    public EnquiryDto editEnquiry(Integer enqId) {

        Enquiry enquiry = enquiryRepo.findById(enqId).get();
        EnquiryDto enquiryDto = new EnquiryDto();
        BeanUtils.copyProperties(enquiry, enquiryDto);
        enquiryDto.setCourseId(enquiry.getCourse().getCourseId());
        return enquiryDto;



    }

    @Override
    public List<Enquiry> getAllEnquiries(Integer counsellorId) {
        return enquiryRepo.findByCounselorCounselorId(counsellorId  );
    }

    @Override
    public List<Enquiry> getEnquiriesWithFilters(EnqFilterReqDto reqDto, Integer counsellorId) {
        Enquiry enqEntity = new Enquiry();

        if(reqDto.getClassMode() != null)
            enqEntity.setClassMode(reqDto.getClassMode());
        if (reqDto.getCourseId() != null) {
            Course course = courseRepo.findById(reqDto.getCourseId()).get();
            enqEntity.setCourse(course);
        }

        if(reqDto.getEnqStatus() != null)
            enqEntity.setEnqStatus(reqDto.getEnqStatus());
        Counselor counsellor = counselorRepo.findById(counsellorId) .get();
        enqEntity.setCounselor(counsellor);

        return enquiryRepo.findAll(Example.of(enqEntity));
    }

    @Override
    public boolean updateEnquiry(EnquiryDto enquiryDto) {
        Enquiry enquiry = enquiryRepo.findById(enquiryDto.getEnqId()).get();
        enquiry.setClassMode(enquiryDto.getClassMode());
        enquiry.setEnqStatus(enquiryDto.getEnqStatus());
        enquiry.setStuName(enquiryDto.getStuName());
        enquiry.setStuPho(enquiryDto.getStuPhno());
        Course course = courseRepo.findById(enquiryDto.getCourseId()).get();
        enquiry.setCourse(course) ;
        enquiryRepo. save (enquiry) ;

        return true;
    }
}
