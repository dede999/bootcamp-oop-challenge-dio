package domains;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Developer {
    private String name;
    private Set<Content> enrolled = new LinkedHashSet<>();
    private Set<Content> completed  = new LinkedHashSet<>();

    public Developer(String name) {
        this.name = name;
    }

    public void enrollBootcamp(Bootcamp bootcamp) {
        for (Content content : bootcamp.getContents()) {
            if (completed.contains(content)) {
                continue;
            }
            enrolled.add(content);
        }
    }

    public void progress() {
        Optional<Content> firstAvailableContent = enrolled
                .stream()
                .findFirst();
        if (firstAvailableContent.isPresent()) {
            Content content = firstAvailableContent.get();
            completed.add(content);
            enrolled.remove(content);
        } else  {
            System.out.printf("You've seen it all, %s 😃😎%n", name);
        }
    }

    public int getAwardedXp() {
        return completed
                .stream()
                .filter(content -> content instanceof Courses)
                .map(content -> (Courses) content)
                .map(Courses::awardedXp)
                .reduce(0, Integer::sum);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Content> getEnrolled() {
        return enrolled;
    }

    public void setEnrolled(Set<Content> enrolled) {
        this.enrolled = enrolled;
    }

    public Set<Content> getCompleted() {
        return completed;
    }

    public void setCompleted(Set<Content> completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return String.format("Developer [name=%s xP=%d]", name, getAwardedXp());
    }
}
