package in.project_1.service;

import in.project_1.dto.DashboardResponseDto;
import in.project_1.entity.Counselor;
import in.project_1.entity.Enquiry;
import in.project_1.repo.CounselorRepo;
import in.project_1.repo.EnquiryRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class ConselorServiceImpl implements CounselorService{
    private CounselorRepo conselorRepo;
    private EnquiryRepo enquiryRepo;

    public ConselorServiceImpl(CounselorRepo conselorRepo,EnquiryRepo enquiryRepo) {
        this.conselorRepo = conselorRepo;
        this.enquiryRepo = enquiryRepo;
    }

    @Override
    public DashboardResponseDto getDashboardInfo(Integer counselorId) {
        List<Enquiry> list = enquiryRepo.findByCounselorCounselorId( counselorId);
        int totalEnq = list.size();
        Map<String,Long> map = list.stream()
                .collect(Collectors.groupingBy(Enquiry::getEnqStatus , Collectors.counting()));
        int newEnqs = map.getOrDefault("NEW",0l).intValue();
        int enrollEnqs = map.getOrDefault("ENROLLED",0L).intValue();
        int lostEnqs = map.getOrDefault("LOST",0L).intValue();
        DashboardResponseDto dto = new DashboardResponseDto();
        dto.setTotalEnqs(totalEnq);
        dto.setEnrolledEnqs(enrollEnqs);
        dto.setNewEnqs(newEnqs);
        dto.setLostEnqs(lostEnqs);
        return dto;

    }

    @Override
    public boolean saveCouselor(Counselor counsellor) {
        try{
            conselorRepo.save(counsellor);
            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public Counselor login(String email, String pwd) {
        Optional<Counselor> opt =conselorRepo.findByEmailAndPwd(email,pwd);
         return opt.orElse(null);

    }
}
