package springsecurity.JWT.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.apache.tomcat.util.http.fileupload.FileUpload;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name = "project")
public class ProjectEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long projectId;
    private String projectName;
    private String projectDescription;
    private Date startDate;
    private Date endDate;
    private String projectManager;
    private String[] teamMembers;
    private String priority;
    private String status;
    private String base64;


}
