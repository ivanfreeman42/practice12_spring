import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;

public class PaymentReportWriter {
    public static void writeReport(Path out, Map.Entry<List<Payment>, List<String>> entry){
        Path file = Path.of(out.getParent().toString(), "temp.txt");

         try(FileOutputStream fos = new FileOutputStream(file.toString())){
             OutputStreamWriter osw = new OutputStreamWriter(fos);
             BufferedWriter bw = new BufferedWriter(osw);
             bw.write("invalidLines=");
             entry.getValue().forEach(l ->{
                 try {
                     bw.write(l + "\t");
                     bw.flush();
                 }catch (IOException e){
                     System.out.println("Error writing to file");
                 }
             });
             bw.newLine();
             bw.write("paidTotalCents= " + entry.getKey().stream().mapToInt(P -> P.amountCents()).sum());
             bw.newLine();
             bw.write("NEW: " + entry.getKey().stream().filter(P -> P.status() == PaymentStatus.NEW).toList());
             bw.newLine();
             bw.write("PAID: " + entry.getKey().stream().filter(P -> P.status() == PaymentStatus.PAID).toList());
             bw.newLine();
             bw.write("FAILED: " + entry.getKey().stream().filter(P -> P.status() == PaymentStatus.FAILED).toList());
             bw.flush();
             Files.move(file, out, StandardCopyOption.REPLACE_EXISTING);
         }catch (IOException e){
             System.out.println("Error writing report");
         }

    }
}
