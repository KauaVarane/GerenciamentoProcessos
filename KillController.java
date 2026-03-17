/*
EXERCÍCIO 2: Fazer, em java, uma aplicação que liste os processos ativos, permita ao usuário entrar com
o nome ou o PID do processo e o mate.
A aplicação deverá funcionar, minimamente em Windows e Linux (Alunos com Mac podem fazer para os
3 SO).
É notório que cada SO tem comandos diferentes para as ações supracitadas, portanto:
Criar em Eclipse, um novo Java Project com uma classe chamada KillController.java no package controller
e uma classe Main.java no package view.

A classe KillController.java deve ter 4 métodos.
1) O primeiro, chamado os, que identifica e retorna o nome do Sistema Operacional (Fazê-lo privado)
2) O segundo, chamado listaProcessos, que verifica o SO e, de acordo com SO, selecione o comando para
listar os processos ativos.
O método deve receber todas as linhas de saída do processo de listagem e exibi-las em console
3) O terceiro, chamado mataPid, que recebe um PID como parâmetro de entrada, verifica o SO e, de
acordo com SO, selecione o comando para matar o processo e o finalize
4) O quarto, chamado mataNome, que recebe um nome de processo como parâmetro de entrada, verifica
o SO e, de acordo com SO, selecione o comando para matar o processo e o finalize
 */
package Controller;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

public class KillController {
	// ex1 identificar o SO
    private String os() {
        return System.getProperty("os.name");
    }

    // ex2 Lista de processos ativos
    public void listaProcessos() {
        String comando;

        if (os().contains("Windows")) {
            comando = "TASKLIST /FO TABLE";
            //System.out.println(os());
        } else if (os().contains("Linux")) {
            comando = "ps -ef";
        } else {
            System.out.println("Sistema Operacional não encontrado");
            return;
        }

        try {
            Process p = Runtime.getRuntime().exec(comando);
            InputStream fluxo = p.getInputStream();
            InputStreamReader leitor = new InputStreamReader(fluxo);
            BufferedReader buffer = new BufferedReader(leitor);

            String linha = buffer.readLine();
            while (linha != null) {
                System.out.println(linha);
                linha = buffer.readLine();
            }

            buffer.close();
            leitor.close();
            fluxo.close();

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    // ex3 Mata processo por PID
    public void mataPid(String pid) {
        String comando;

        if (os().contains("Windows")) {
            comando = "TASKKILL /PID " + pid;
        } else if (os().contains("Linux")) {
            comando = "kill -9 " + pid;
        } else {
            System.out.println("Sistema Operacional não encontrado");
            return;
        }

        callProcess(comando);
    }

    // ex4 Mata processo por nome
    public void mataNome(String nome) {
        String comando;

        if (os().contains("Windows")) {
            comando = "TASKKILL /IM " + nome;
        } else if (os().contains("Linux")) {
            comando = "pkill -f " + nome;
        } else {
            System.out.println("Sistema Operacional não encontrado");
            return;
        }

        callProcess(comando);
    }

    // método auxiliar que chama o processo e trata erro 740 do Windows
    private void callProcess(String proc) {
        String[] procArr = proc.split(" ");
        try {
            Runtime.getRuntime().exec(procArr);
        } catch (Exception e) {
            String msg = e.getMessage();
            System.err.println(msg);
            if (msg.contains("740")) {
                try {
                    String[] procArr2 = ("cmd /c " + proc).split(" ");
                    Runtime.getRuntime().exec(procArr2);
                } catch (Exception e1) {
                    System.err.println(e1.getMessage());
                }
            }
        }
    }
}