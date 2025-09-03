package service;

import domain.Status;
import domain.Task;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import persistence.TaskRepository;

public class TaskService {
    private TaskRepository repo = new TaskRepository();

    Scanner sc = new Scanner(System.in);
    private List<Task> listaTasks = new ArrayList<>();

    public TaskService() {

        listaTasks = repo.loadTasks();
    }

    public void add(String titulo){
        String nome = titulo;
        if (nome == null || nome.isBlank()) {
            System.out.println("Título da tarefa não pode ser vazio.");
            return;
        }
        System.out.println("Informe a descrição da tarefa: ");
        String descricao = sc.nextLine();

        listaTasks.add(new Task(nome, descricao));
        repo.saveTasks(listaTasks);
        System.out.println("Tarefa adicionada!");



    }
    public void list() throws EmptyLIst{

           if (listaTasks.isEmpty()) {
               throw new EmptyLIst("Use 'add' para adicionar uma tarefa.");
           }

           listaTasks.forEach(System.out::println);


    }

    public void done(String titulo){
        System.out.println("Digite o nome da tarefa: ");
        String nome = sc.nextLine();

        for (Task task: listaTasks){
            if (task.getTitle().equalsIgnoreCase(nome) && task.getStatus().equals(Status.ABERTA)){
                task.setStatus(Status.CONCLUÍDA);
                task.setAtualizadaEm(LocalDateTime.now());
            }


            }
        repo.saveTasks(listaTasks);
        }



    public void reopen(String titulo){
        System.out.println("Digite o nome da tarefa: ");
        String nome = sc.nextLine();

        for (Task task: listaTasks){
            if (task.getTitle().equalsIgnoreCase(nome) && task.getStatus().equals(Status.CONCLUÍDA)){
                task.setStatus(Status.ABERTA);
                task.setAtualizadaEm(LocalDateTime.now());
            }

        }
        repo.saveTasks(listaTasks);

    }
    public void rm(String id){
        boolean removida = false;
        for (Task task : new ArrayList<>(listaTasks)){
            if (task.getId().equalsIgnoreCase(id)){
                listaTasks.remove(task);
                System.out.println("Tarefa removida com sucesso");
                removida = true;
                break;
            }
        }
        if (!removida) {
            System.out.println("Tarefa não encontrada");
        }
        repo.saveTasks(listaTasks);
    }

    public void helloWorldTask() {
        Task helloTask = new Task("Hello World", "Imprime Hello World no console");
        listaTasks.add(helloTask);
        repo.saveTasks(listaTasks);
        System.out.println("Tarefa 'Hello World' criada!");
    }



}
