package org.example;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        repo_file repo = new repo_file();
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n=== AGENDA ===");
            System.out.println("1. Listar");
            System.out.println("2. Buscar por día");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Añadir");
            System.out.println("5. Eliminar");
            System.out.println("6. salir");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    for (cumple_agenda c : repo.get_lista()) {
                        System.out.println(c.get_nombre());
                    }
                    break;

                case "2":
                    System.out.print("Día: ");
                    for (cumple_agenda c : repo.buscar_dia(Integer.parseInt(sc.nextLine()))) {
                        System.out.println(c.get_nombre());
                    }
                    break;

                case "3":
                    System.out.print("Nombre: ");
                    cumple_agenda c = repo.buscar_nombre(sc.nextLine());
                    if (c != null) System.out.println(c.get_nombre());
                    break;

                case "4":
                    System.out.print("Nombre: ");
                    String n = sc.nextLine();
                    System.out.print("Día: ");
                    int k = Integer.parseInt(sc.nextLine());
                    System.out.print("Mes: ");
                    int m = Integer.parseInt(sc.nextLine());
                    repo.add_cumple(new cumple_agenda(n, k, m));
                    break;

                case "5":
                    System.out.print("Eliminar nombre: ");
                    repo.eliminar_nombre(sc.nextLine());
                    break;

                case "6":
                    salir = true;
                    break;
            }
        }
    }
}
