package com.maliha.tracker.service;
import com.maliha.tracker.model.Problem;
import java.util.ArrayList;
import java.util.List;

public class TrackerService {

    private List<Problem> problems = new ArrayList<>();

    public void addProblem(String name, String topic, String difficulty) {
        problems.add(new Problem(name, topic, difficulty));
    }

    public void markRevised(String name) {
        for (Problem p : problems) {
            if (p.toString().contains(name)) {
                p.markRevised();
                return;
            }
        }
        throw new RuntimeException("Problem not found");
    }

    public void showAll() {
        for (Problem p : problems) {
            System.out.println(p);
        }
    }

    public void filterByTopic(String topic) {
        for (Problem p : problems) {
            if (p.getTopic().equalsIgnoreCase(topic)) {
                System.out.println(p);
            }
        }
    }
}
