package domains;

import java.time.LocalDate;

public class Mentorships extends Content {
    private LocalDate startDate;

    public Mentorships(String title, String description, LocalDate startDate) {
        super(title, description);
        this.startDate = startDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Override
    public String toString() {
        return String.format("[M] %s (%s)\n\t- %s", getTitle(), startDate, getDescription());
    }
}
