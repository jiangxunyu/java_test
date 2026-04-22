package com.xy.test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LineIntersection {
    public static void main(String[] args) {
        List<Line> lines = new ArrayList<>();
        lines.add(new Line(1, 2));
        lines.add(new Line(1, 4));
        lines.add(new Line(2, 1));
        lines.add(new Line(2, 4));
        lines.add(new Line(4, 2));

        Set<Line> uniqueLines = removeDuplicates(lines);
        System.out.println("Unique Lines:");
        for (Line line : uniqueLines) {
            System.out.println(line.getStart() + " - " + line.getEnd());
        }
    }

    private static Set<Line> removeDuplicates(List<Line> lines) {
        return new HashSet<>(lines);
    }

    static class Line {
        private int start;
        private int end;

        public Line(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public int getStart() {
            return start;
        }

        public int getEnd() {
            return end;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Line other = (Line) obj;
            return (start == other.start && end == other.end) || (start == other.end && end == other.start);
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(start) + Integer.hashCode(end);
        }
    }
}