package com.reptithcm.edu.demo.repository;

import com.reptithcm.edu.demo.entity.Line;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
@Repository
public class LineRepository {

    private static final List<Line> lines = new ArrayList<>();
    static {
        lines.add(new Line("line101", "quang doanh car", "1000100", 5));
        lines.add(new Line("line102", "tien oand car", "1000101", 5));
    }

    public List<Line> getLines(){
        return lines;
    }

    public Optional<Line> getLineById(String id){
        return lines.stream().filter(p -> p.getId().equals(id)).findAny();
    }

    public Line updateLine(String id, Line request){
        Line line = getLineById(id).orElseThrow(() -> new RuntimeException("Line not found"));
        line.setAvailableSlot(request.getAvailableSlot());
        line.setCarName(request.getCarName());
        line.setCarNumber(request.getCarNumber());
        return line;
    }

    public boolean deleteLine(String id){
        return lines.removeIf(p -> p.getId().equals(id));
    }

}
