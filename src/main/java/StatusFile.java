import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class StatusFile {
    public static void updateStatus(Path file, long index, byte status){
        try(FileChannel fc = FileChannel.open(file, StandardOpenOption.WRITE, StandardOpenOption.READ)){
            ByteBuffer buffer = ByteBuffer.allocate(1);
            buffer.put(status);
            buffer.flip();
            fc.write(buffer, index);
            buffer.flip();
            fc.read(buffer, index + 2);
            buffer.clear();
            fc.read(buffer, index);
            buffer.flip();
            byte b = buffer.get();
            System.out.println((char) b);
        }catch(IOException e){
            System.out.println("Error opening file");
        }
    }
}
