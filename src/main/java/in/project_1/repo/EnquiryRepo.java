package in.project_1.repo;

import in.project_1.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnquiryRepo extends JpaRepository<Enquiry,Integer> {
    public List<Enquiry> findByCounselorCounselorId(Integer counselorId);
}
