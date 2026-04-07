import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class PaymentLoader {
    public static List<Payment> load(Path cvs){
        List<Payment> payments = new ArrayList<>();
        System.out.println("Loading payments from " + cvs.toString());
        try(FileInputStream fis = new FileInputStream(cvs.toString())){
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            String line;
            while((line = br.readLine()) != null){
                String[] lineArr = line.split(",");
                    try {
                        int id = Integer.parseInt(lineArr[0]);
                        String email = lineArr[1];
                        PaymentStatus status = PaymentStatus.valueOf(lineArr[2]);
                        int amountCents = Integer.parseInt(lineArr[3]);
                        payments.add(new Payment(id, email, status, amountCents));
                    }catch(Exception e){
                       // System.out.println("Error parsing line: " + line);
                    }

            }
        }catch(IOException e){
            System.out.println("Error loading file\n");
        }
        System.out.println("Loaded payments:\n");
        payments.forEach(System.out::println);
        System.out.println("\n\n");
        return payments;
    }
    public static Map.Entry<List<Payment>, List<String>> loadWithStatus(Path cvs){
        List<Payment> payments = new ArrayList<>();
        List<String> failedPayments = new ArrayList<>();
        int count = 0;
        System.out.println("Loading payments from " + cvs.toString());
        try(FileInputStream fis = new FileInputStream(cvs.toString())){
            InputStreamReader isr = new InputStreamReader(fis);
            BufferedReader br = new BufferedReader(isr);
            String line;
            while((line = br.readLine()) != null){
                String[] lineArr = line.split(",");
                try {
                    int id = Integer.parseInt(lineArr[0]);
                    String email = lineArr[1];
                    PaymentStatus status = PaymentStatus.valueOf(lineArr[2]);
                    int amountCents = Integer.parseInt(lineArr[3]);
                    payments.add(new Payment(id, email, status, amountCents));
                    count++;
                }catch(Exception e){
                    System.out.println("Invalid line: " + line);
                    failedPayments.add(line);
                }

            }
        }catch(IOException e){
            System.out.println("Error loading file\n");
        }
        //System.out.println("Loaded payments:\n");
        //payments.forEach(System.out::println);
        System.out.println("Number of valid lines: " + count);
        System.out.println("\n\n");
        return Map.entry(payments, failedPayments);
    }

    public static void main(String[] args) {
        Path cvs = Path.of("src", "main", "resources", "pay_records.csv");
        Path rep = Path.of("src", "main", "resources", "pay_records_rep.txt");
        PaymentLoader.load(cvs);
        Map.Entry<List<Payment>, List<String>> entry = PaymentLoader.loadWithStatus(cvs);
        PaymentReportWriter.writeReport(rep, entry);

        //Path inbox = Path.of("src", "main", "practical-data","inbox");
        //Path archive = Path.of("src", "main", "practical-data","archive");
        //InboxArchiver.archiveTempFiles(inbox, archive);
        Path base = Path.of("src", "main", "practical-data");
        Path badinput = Path.of("../", "secret.txt");
        try {
            System.out.println(PathSafety.safeResolve(base, badinput));
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        Path input = Path.of("2025.txt");
        System.out.println(PathSafety.safeResolve(base, input));

        Path statusBin = Path.of("src", "main", "practical-data", "status.bin");
        try {
            Files.createFile(statusBin);
        }catch(IOException e){
            System.out.println("Error creating file\n");
        }
        try(FileOutputStream fos = new FileOutputStream(statusBin.toString())){
           fos.write(new byte[8*32]);
        }catch(IOException e){
            System.out.println("Error creating file\n");
        }
        StatusFile.updateStatus(statusBin, 5L, (byte)70);
    }
}
