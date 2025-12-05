package domains;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Bootcamp {
    private String title;
    private String description;

    private LocalDate startDate = LocalDate.now();
    private LocalDate endDate = startDate.plusDays(50);
    private Set<Developer> enrolledDevelopers = new HashSet<>();
    private Set<Content> contents = new LinkedHashSet<>();

    public Bootcamp(String title, String description) {
        this.title = title;
        this.description = description;
    }

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Set<Developer> getEnrolledDevelopers() {
        return enrolledDevelopers;
    }

    public void setEnrolledDevelopers(Set<Developer> enrolledDevelopers) {
        this.enrolledDevelopers = enrolledDevelopers;
    }

    public Set<Content> getContents() {
        return contents;
    }

    public void setContents(Set<Content> contents) {
        this.contents = contents;
    }

    public void addContent(Content content) {
        contents.add(content);
    }
}
