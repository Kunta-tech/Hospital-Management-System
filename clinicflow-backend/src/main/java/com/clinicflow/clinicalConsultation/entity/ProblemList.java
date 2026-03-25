package com.clinicflow.entity;
import lombok.Data;
import java.util.List;
@Data
public class ProblemList {
    private List<String> problem;
    private List<String> status;
    public ProblemList() {
    }
    public ProblemList(List<String> problem, List<String> status) {
        this.problem = problem;
        this.status = status;
    }
}