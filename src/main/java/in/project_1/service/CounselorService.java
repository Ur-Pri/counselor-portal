package in.project_1.service;

import in.project_1.dto.DashboardResponseDto;
import in.project_1.entity.Counselor;

public interface CounselorService {

    public boolean saveCouselor(Counselor counsellor);

    public Counselor login(String email, String pwd);

    public DashboardResponseDto getDashboardInfo(Integer counselorId);
}
