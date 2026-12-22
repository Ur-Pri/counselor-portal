package in.project_1.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class DashboardResponseDto {

    private Integer totalEnqs;
    private Integer newEnqs;
    private Integer enrolledEnqs;
    private Integer lostEnqs;
}
