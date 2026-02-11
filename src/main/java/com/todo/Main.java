package com.todo;

import picocli.CommandLine;
import picocli.CommandLine.Command;
import org.fusesource.jansi.AnsiConsole;

@Command(name = "todo", description = "A simple todo app", mixinStandardHelpOptions = true)
public class Main implements Runnable {

    public static void main(String[] args) {
        AnsiConsole.systemInstall();

        TodoRepository todoRepository = new TodoRepository();
        TodoService todoService = new TodoService(todoRepository);

        Main mainCommand = new Main();
        CommandLine cmd = new CommandLine(mainCommand);

        cmd.addSubcommand("add", new AddCommand(todoService));
        cmd.addSubcommand("list", new ListCommand(todoService));
        cmd.addSubcommand("done", new MarkCompletedCommand(todoService));
        cmd.addSubcommand("delete", new DeleteCommand(todoService));

        int exitCode = cmd.execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        System.out.println("Use a subcommand. Try todo add \"task\"");
    }
}
