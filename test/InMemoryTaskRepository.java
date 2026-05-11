import model.Task;
import repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;

public class InMemoryTaskRepository extends TaskRepository {

    private List<Task> data = new ArrayList<>();

    @Override
    public List<Task> load() {
        return new ArrayList<>(data);
    }

    @Override
    public void save(List<Task> tasks) {
        this.data = new ArrayList<>(tasks);
    }
}
