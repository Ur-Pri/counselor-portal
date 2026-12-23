package in.project_1.repo;

import in.project_1.entity.Enquiry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface EnquiryRepo extends JpaRepository<Enquiry,Integer> {
    public List<Enquiry> findByCounselorCounselorId(Integer counselorId);
}
