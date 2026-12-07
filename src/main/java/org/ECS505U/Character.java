package org.ECS505U;

import java.util.Iterator;

public class Character implements Iterable<Integer> {
    private final String name;
    private final int[] classLevels;

    public Character(String name, DNDClass firstClass) {
        this.name = name;
        this.classLevels = new int[DNDClass.values().length];
        this.classLevels[firstClass.getIndex() - 1] = 1;
    }

    public String getName() {
        return name;
    }

    public DNDClass getMainClass() {
        // Find the class with the highest level
        int maxLevel = 0;
        DNDClass mainClass = null;
        for (DNDClass c : DNDClass.values()) {
            if (classLevels[c.getIndex() - 1] > maxLevel) {
                maxLevel = classLevels[c.getIndex() - 1];
                mainClass = c;
            }
        }
        return mainClass;
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < classLevels.length;
            }

            @Override
            public Integer next() {
                return classLevels[index++];
            }
        };
    }
}
