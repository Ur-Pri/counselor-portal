package in.ashokit.repo;

import in.ashokit.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnquiryRepo extends JpaRepository<Enquiry,Integer> {
    public List<Enquiry> findByCounselorCounselorId(Integer counselorId);
}
