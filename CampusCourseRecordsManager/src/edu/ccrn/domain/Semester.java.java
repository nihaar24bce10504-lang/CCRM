package edu.ccrm.domain;

public enum Semester {
    SPRING("Spring", 1),
    SUMMER("Summer", 2),
    FALL("Fall", 3);
    
    private final String displayName;
    private final int code;
    
    Semester(String displayName, int code) {
        this.displayName = displayName;
        this.code = code;
    }
    
    public String getDisplayName() { return displayName; }
    public int getCode() { return code; }
    
    public static Semester fromCode(int code) {
        for (Semester semester : values()) {
            if (semester.code == code) return semester;
        }
        throw new IllegalArgumentException("Invalid semester code: " + code);
    }
}