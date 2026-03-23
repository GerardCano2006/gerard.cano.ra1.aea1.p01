package gerard.cano.ra1.aea1.p01;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.Scanner;

public class SubprocesMain {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Creació d'un arxiu de text via Subprocés ===");

        // 1. Demanar contingut, ruta i nom de l'arxiu per consola
        System.out.print("Introdueix el text que vols guardar: ");
        String text = scanner.nextLine();

        System.out.print("Introdueix la ruta on vols guardar l'arxiu (ex: C:\\temp): ");
        String ruta = scanner.nextLine();

        System.out.print("Introdueix el nom de l'arxiu (ex: elmeutext.txt): ");
        String nomArxiu = scanner.nextLine();

        // Ajuntem la ruta i el nom de l'arxiu de forma segura
        String rutaCompleta = ruta + File.separator + nomArxiu;

        try {
            // 2. Definim el procés que volem executar
            // La comanda completa serà tipus: cmd.exe /c echo El teu text > C:\temp\elmeutext.txt
            String comanda = "echo " + text + " > " + rutaCompleta;
            ProcessBuilder pb = new ProcessBuilder("cmd.exe", "/c", comanda);

            System.out.println("\n[INFO] Executant la comanda: cmd.exe /c " + comanda);

            // 3. Iniciem el procés
            Process p = pb.start();

            // 4. Llegim la sortida del procés (tot i que l'echo no sol retornar text si va bé)
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream()));

            String linia;
            while ((linia = reader.readLine()) != null) {
                System.out.println("[SUBPROCÉS] " + linia);
            }

            // 5. Esperem que acabi i mostrem el codi de retorn
            p.waitFor();
            int exitCode = p.exitValue();
            System.out.println("Subprocés finalitzat amb codi: " + exitCode);
            
            if (exitCode == 0) {
                System.out.println("[ÈXIT] L'arxiu s'ha creat correctament a la ruta especificada.");
            } else {
                System.err.println("[ERROR] No s'ha pogut crear l'arxiu. Comprova que la ruta existeix i tens permisos.");
            }

        } catch (Exception e) {
            System.err.println("Error executant subprocés: " + e.getMessage());
        } finally {
            scanner.close(); // Tanquem l'scanner
        }
    }
}