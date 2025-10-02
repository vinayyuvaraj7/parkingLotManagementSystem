package models;

public class Operator extends BaseModel {
    private Long empId;
    private String name;

    public Operator(Long empId, String name) {
        this.empId = empId;
        this.name = name;
    }

    public Long getEmpId() {
        return empId;
    }

    public String getName() {
        return name;
    }
}
