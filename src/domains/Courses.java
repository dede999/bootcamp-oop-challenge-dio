package domains;

public class Courses extends Content {
    private String code;
    private int hours;

    @Override
    public int awardedXp() {
        return hours * DEFAULT_XP;
    }

    public int getHours() {
        return hours;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Courses(String name, String code, String description, int hours) {
        super(name, description);
        this.code = code;
        this.hours = hours;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%d horas)\n\t- %s", code, getTitle(), hours, getDescription());
    }
}
