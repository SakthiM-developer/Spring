package springsecurity.JWT.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import springsecurity.JWT.Entity.ProjectDTO;
import springsecurity.JWT.Entity.ProjectEntity;
import springsecurity.JWT.Repository.ProjectRepository;

import java.util.Date;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepo;

    public ProjectDTO addProject(ProjectDTO project){

        ProjectDTO dto = new ProjectDTO();
        try{

            String projectName = project.getProjectName();
            String desc= project.getProjectDescription();
            String priority = project.getPriority();
            Date startDate = project.getStartDate();
            Date endDate = project.getEndDate();
            String[] teamMembers = project.getUserIds();
            String manager = project.getManager();
            String projectStatus = project.getStatus();
            System.out.println("desc "+desc);

            ProjectEntity entity = new ProjectEntity();
            entity.setProjectName(projectName);
            entity.setProjectDescription(desc);
            entity.setPriority(priority);
            entity.setStartDate(startDate);
            entity.setEndDate(endDate);
            entity.setProjectManager(manager);
            entity.setStatus(projectStatus);
            entity.setTeamMembers(teamMembers);
            
            projectRepo.save(entity);
            dto.setStatus("Success");
            dto.setMessage("Project details saved successfully");
        } catch (Exception e) {
            
            dto.setStatus("Failure");
            dto.setMessage(e.getMessage());
            throw new RuntimeException(e);
        }
        return dto;
    }

    public Page<ProjectDTO> getProjectList(Pageable pageable){

        try{

            Page<ProjectEntity> entity = projectRepo.findAll(pageable);
            return entity.map(member -> {

               ProjectDTO dt = new ProjectDTO();
               dt.setProjectName(member.getProjectName());
               dt.setProjectDescription(member.getProjectDescription());
               dt.setPriority(member.getPriority());
               dt.setStartDate(member.getStartDate());
               dt.setEndDate(member.getEndDate());
               dt.setProjectStatus(member.getStatus());
               dt.setUserIds(member.getTeamMembers());
               dt.setManager(member.getProjectManager());
               dt.setProjectId(member.getProjectId());
               return dt;
            });

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ProjectDTO deleteProject(long projectId){

        ProjectDTO dto = new ProjectDTO();
        try {
            projectRepo.deleteById(projectId);
            dto.setStatus("Success");
            dto.setMessage("project deleted successfully");
        } catch (Exception e) {
            dto.setStatus("Failure");
            dto.setMessage(e.getMessage());
            throw new RuntimeException(e);

        }
        return dto;
    }
}
