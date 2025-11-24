package org.example;

import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        repo_file Repo = new repo_file();
        Scanner Sc = new Scanner(System.in);
        boolean Salir = false;

        while (!Salir) {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por día");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Añadir");
            System.out.println("5. Eliminar");
            System.out.println("6. Salir");

            String Opcion = Sc.nextLine();

            switch (Opcion) {
                case "1":
                    extracted(Repo);
                    break;

                case "2":
                    extracted(Repo, Sc);
                    break;

                case "3":
                    extracted1(Repo, Sc);
                    break;

                case "4":
                    extracted(Sc, Repo);
                    break;

                case "5":
                    extracted2(Repo, Sc);
                    break;

                case "6":
                    Salir = isSalir();
                    break;
            }
        }
    }

    private static boolean isSalir() {
        boolean Salir;
        Salir = true;
        return Salir;
    }

    private static void extracted2(repo_file Repo, Scanner Sc) {
        System.out.print("Eliminar nombre: ");
        Repo.eliminar_nombre(Sc.nextLine());
    }

    private static void extracted(Scanner Sc, repo_file Repo) {
        System.out.print("Nombre: ");
        String N = Sc.nextLine();
        System.out.print("Día: ");
        int D = Integer.parseInt(Sc.nextLine());
        System.out.print("Mes: ");
        int M = Integer.parseInt(Sc.nextLine());
        Repo.add_cumple(new cumple_agenda(N, D, M));
    }

    private static void extracted1(repo_file Repo, Scanner Sc) {
        System.out.print("Nombre: ");
        cumple_agenda c = Repo.buscar_nombre(Sc.nextLine());
        if (c != null) System.out.println(c.get_nombre());
    }

    private static void extracted(repo_file Repo, Scanner Sc) {
        System.out.print("Día: ");
        for (cumple_agenda c : Repo.buscar_dia(Integer.parseInt(Sc.nextLine()))) {
            System.out.println(c.get_nombre());
        }
    }

    private static void extracted(repo_file Repo) {
        for (cumple_agenda c : Repo.get_lista()) {
            System.out.println(c.get_nombre());
        }
    }
}
