package in.project_1.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EnqFilterReqDto {

    private String classMode;
    private Integer courseId;
    private String enqStatus;
}
