package repositories;

import models.Gate;
import models.GateStatus;
import models.GateType;
import models.Operator;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class GateRepository {
    private Map<Long, Gate> gates = new HashMap<>();
    MockDB mockDB = new MockDB();

    public GateRepository() {
        gates.put(1L, mockDB.gateList().get(0));
        gates.put(2L, mockDB.gateList().get(1));
    }

    public Optional<Gate> findById(Long id){
        if(gates.containsKey(id)){
            return Optional.of(gates.get(id));
        }
        return Optional.empty();
    }
}
