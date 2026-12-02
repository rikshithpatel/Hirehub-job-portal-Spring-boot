package com.alpha.jobportal.dto;

import java.util.List;
import jakarta.validation.constraints.NotBlank;

public class UpdateSkillDto {

    private List<@NotBlank String> addSkills;
    private List<@NotBlank String> removeSkills;

    public List<String> getAddSkills() {
        return addSkills;
    }

    public void setAddSkills(List<String> addSkills) {
        this.addSkills = addSkills;
    }

    public List<String> getRemoveSkills() {
        return removeSkills;
    }

    public void setRemoveSkills(List<String> removeSkills) {
        this.removeSkills = removeSkills;
    }
}