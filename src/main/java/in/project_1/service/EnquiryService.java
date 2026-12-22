package in.project_1.service;

import in.project_1.dto.EnqFilterReqDto;
import in.project_1.dto.EnquiryDto;
import in.project_1.entity.Enquiry;

import java.util.List;

public interface EnquiryService {
    public boolean addEnquiry(EnquiryDto enqDto, Integer counsellorId);

    public List<Enquiry> getAllEnquiries(Integer counsellorId);

    public List<Enquiry> getEnquiriesWithFilters(EnqFilterReqDto reqDto, Integer
            counsellorId);

    public EnquiryDto editEnquiry(Integer enqId);

    public boolean updateEnquiry(EnquiryDto enquiry);
}
