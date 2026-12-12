package springsecurity.JWT.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import springsecurity.JWT.Entity.ProjectDTO;
import springsecurity.JWT.Entity.RegisterRequest;
import springsecurity.JWT.Service.ProjectService;

@RestController
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @PostMapping("addProject")
    public ProjectDTO addProject(@RequestBody ProjectDTO dto){
        ProjectDTO project = projectService.addProject(dto);
        return project;
    }
    
    @GetMapping("/getProjectList")
    public ResponseEntity<Page<ProjectDTO>> getUserList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return ResponseEntity.ok(
                projectService.getProjectList(pageable)
        );
    }

    @DeleteMapping("/deleteProject/{projectId}")
    public ProjectDTO deleteProject(@PathVariable("projectId") long projectId){

        ProjectDTO req = projectService.deleteProject(projectId);
        return req;
    }
}
