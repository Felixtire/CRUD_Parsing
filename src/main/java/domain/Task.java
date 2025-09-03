package domain;
import java.time.LocalDateTime;
import java.util.UUID;

public class Task {
private  String id ;
private String title;
private String description;
private  Status status;
private LocalDateTime criadaEM = LocalDateTime.now();
private  LocalDateTime atualizadaEm = LocalDateTime.now();


    public Task() {
    }

    public Task(String title, String description){
        if (title == null || title.isBlank()){
            throw new InvalidTask("Título da tarefa está inválido");

        }
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.description = description;
        this.status = Status.ABERTA;


    }

    public String getId() {
        return id;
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

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDateTime getCriadaEM() {
        return criadaEM;
    }

    public void setCriadaEM(LocalDateTime criadaEM) {
        this.criadaEM = criadaEM;
    }

    public LocalDateTime getAtualizadaEm() {
        return atualizadaEm;
    }

    public void setAtualizadaEm(LocalDateTime atualizadaEm) {
        this.atualizadaEm = atualizadaEm;
    }

    @Override
    public String toString() {
        return "Task{" +
                "criadaEM=" + criadaEM +
                ", status=" + status +
                ", description='" + description + '\'' +
                ", title='" + title + '\'' +
                ", id='" + id + '\'' +
                '}';
    }
}
