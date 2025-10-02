package models;

public class Gate extends BaseModel {
    private int gateNumber;
    private Operator currentOperator;
    private GateType gateType;
    private GateStatus status;

    public Gate(Long id, int gateNumber, Operator currentOperator, GateType gateType, GateStatus status) {
        super(id);
        this.gateNumber = gateNumber;
        this.currentOperator = currentOperator;
        this.gateType = gateType;
        this.status = status;
    }

    public int getGateNumber() {
        return gateNumber;
    }

    public void setGateNumber(int gateNumber) {
        this.gateNumber = gateNumber;
    }

    public Operator getOperator() {
        return currentOperator;
    }

    public void setOperator(Operator currentOperator) {
        this.currentOperator = currentOperator;
    }

    public GateType getGateType() {
        return gateType;
    }

    public void setGateType(GateType gateType) {
        this.gateType = gateType;
    }

    public GateStatus getStatus() {
        return status;
    }

    public void setStatus(GateStatus status) {
        this.status = status;
    }
}
