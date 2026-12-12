package springsecurity.JWT.Entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class ProjectDTO {

    private String status;
    private String message;
    private String projectName;
    private String projectDescription;
    private Date startDate;
    private Date endDate;
    private String priority;
    private String projectStatus;
    private String projectImg;
    private String[] userIds;
    private String manager;
    private long projectId;

    public ProjectDTO(String status, String message, String projectName, String projectDescription, Date startDate, Date endDate, String priority, String projectStatus,
                      String projectImg, String[] userIds, String manager, long projectId) {
        this.status = status;
        this.message = message;
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.startDate = startDate;
        this.endDate = endDate;
        this.priority = priority;
        this.projectStatus = projectStatus;
        this.projectImg = projectImg;
        this.userIds = userIds;
        this.manager = manager;
        this.projectId = projectId;
    }

    public ProjectDTO() {
    }
}
