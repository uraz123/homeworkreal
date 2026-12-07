package org.ECS505U;

public enum DNDClass {
    Barbarian(1),
    Bard(2),
    Cleric(3),
    Druid(4),
    Fighter(5),
    Paladin(6),
    Ranger(7),
    Rogue(8),
    Sorcerer(9),
    Warlock(10),
    Wizard(11);

    private final int index;

    DNDClass(int index) {
        this.index = index;
    }

    public int getIndex() {
        return index;
    }

    public static String getClassNameByIndex(int index) {
        for (DNDClass dndClass : values()) {
            if (dndClass.index == index) {
                return dndClass.name();
            }
        }
        throw new IllegalArgumentException("Unknown class index: " + index);
    }

    public static int getIndexByClassName(String className) {
        for (DNDClass dndClass : values()) {
            if (dndClass.name().equals(className)) {
                return dndClass.index;
            }
        }
        throw new IllegalArgumentException("Unknown class name: " + className);
    }
}
