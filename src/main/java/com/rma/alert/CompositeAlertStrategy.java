package com.rma.alert;

import com.rma.model.Reminder;

import java.util.ArrayList;
import java.util.List;

public class CompositeAlertStrategy implements AlertStrategy {

    private final List<AlertStrategy> strategies = new ArrayList<>();

    public CompositeAlertStrategy addStrategy(AlertStrategy strategy) {
        strategies.add(strategy);
        return this;
    }

    @Override
    public void trigger(Reminder reminder) {
        strategies.forEach(strategy -> strategy.trigger(reminder));
    }
}
