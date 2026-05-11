package cli;

import model.Priority;

public class UpdateOptions {
    public String title;
    public String description;
    public Priority priority;

    public boolean isEmpty() {
        return title == null && description == null && priority == null;
    }
}
