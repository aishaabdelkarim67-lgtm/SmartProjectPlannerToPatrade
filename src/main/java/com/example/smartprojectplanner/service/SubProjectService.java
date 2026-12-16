
package com.example.smartprojectplanner.service;

import com.example.smartprojectplanner.model.SubProject;
import com.example.smartprojectplanner.repository.SubProjectRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubProjectService {

    private final SubProjectRepository subProjectRepository;

    public SubProjectService(SubProjectRepository subprojectRepository) {
        this.subProjectRepository = subprojectRepository;
    }


    public void createSubProject(SubProject subProject) {

        if (subProject.getProjectId() <= 0) {
            throw new IllegalArgumentException(
                    "Delprojektet skal tilhøre et hovedprojekt"
            );
        }

        if (subProject.getName() == null
                || subProject.getName().isBlank()) {

            throw new IllegalArgumentException(
                    "Delprojektets navn er påkrævet"
            );
        }

            if (subProject.getStartDate() != null
                    && subProject.getDeadline() != null
                    && subProject.getDeadline().isBefore(
                    subProject.getStartDate())) {

                throw new IllegalArgumentException(
                        "Deadline må ikke være før startdatoen"
                );
            }

            subProjectRepository.save(subProject);
        }

        public List<SubProject> getSubProjectsByProjectId (
        int projectId){
            return subProjectRepository.findByProjectId(projectId);
        }
    }








