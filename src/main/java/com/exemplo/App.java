package com.exemplo;

import com.fasterxml.jackson.databind.ObjectMapper;
import service.TaskService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Scanner;

public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        logger.info("Aplicação iniciada");
        ObjectMapper mapper = new ObjectMapper();
        TaskService ts = new TaskService();

        if (args.length == 0) {
            System.out.println("Bem-vindo ao gerenciador de tarefas!");
            return;
        }
        String comando = args[0];

        switch (comando) {
            case "add" -> {
                if (args.length < 2) {
                    System.out.println("Uso: add <título da tarefa>");
                    return;
                }
                String titulo = args[1];
                ts.add(titulo);
            }
            case "list" -> ts.list();

            case "done" -> {
                if (args.length < 2) {
                    System.out.println("Uso: done <título da tarefa>");
                    return;
                }
                String titulo = args[1];
                ts.done(titulo);
                System.out.println("Tarefa marcada como concluída.");
            }
            case "reopen" -> {
                if (args.length < 2) {
                    System.out.println("Uso: reopen <título da tarefa>");
                    return;
                }
                String titulo = args[1];
                ts.reopen( titulo);
                System.out.println("Tarefa reaberta.");
            }
            case "rm" -> {
                if (args.length < 2) {
                    System.out.println("Uso: rm <id da tarefa>");
                    return;
                }
                String id = args[1];
                ts.rm(id);
                System.out.println("Tarefa removida.");
            }
            default -> System.out.println("Comando não reconhecido.");

        }



//        Scanner sc = new Scanner(System.in);
//
//        int parse;
//
//        do {
//            System.out.println("-------MENU-------");
//            System.out.println("1- Adicionar Tarefa");
//            System.out.println("2- Remover Tarefa por ID");
//            System.out.println("3- Listar Tarefas");
//            System.out.println("4- Marcar Tarefa como concluída");
//            System.out.println("5- Reabrir Tarefa");
//            System.out.println("6- Criar tarefa Hello World");
//            System.out.println("0- Sair");
//            System.out.print("Escolha uma opção: ");
//            parse = sc.nextInt();
//            sc.nextLine();
//
//            switch (parse) {
//                case 1 -> {
//                    System.out.print("Digite o título da tarefa: ");
//                    String titulo = sc.nextLine();
//                    ts.add(titulo);
//                }
//                case 2 -> {
//                    System.out.print("Digite o id da tarefa para removê-la: ");
//                    String id = sc.nextLine();
//                    ts.rm(id);
//                }
//                case 3 -> ts.list();
//                case 4 -> ts.done(titulo);
//                case 5 -> ts.reopen(titulo);
//                case 6 -> ts.helloWorldTask();
//                default -> System.out.println("FIM");
//            }
//        } while (parse != 0);
//
//        sc.close();
   }
}


