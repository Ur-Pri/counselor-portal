package in.project_1.repo;

import in.project_1.entity.Counselor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CounselorRepo extends JpaRepository<Counselor,Integer> {

    public Optional<Counselor> findByEmailAndPwd (String email,String pwd);
}
