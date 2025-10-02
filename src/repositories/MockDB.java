package repositories;

import models.Gate;
import models.GateStatus;
import models.GateType;
import models.Operator;

import java.util.List;

public class MockDB {
    // This class can be expanded to include mock data and methods to simulate database operations

    public List<Gate> gateList() {
        return List.of(
                new Gate(1L, 101, new Operator(1011L, "Alice"), GateType.ENTRY, GateStatus.OPEN),
                new Gate(2L, 102, new Operator(1021L, "Bob"), GateType.EXIT, GateStatus.OPEN)
        );
    }
}
