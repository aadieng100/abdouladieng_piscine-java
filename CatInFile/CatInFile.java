import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args == null || args.length == 0) {
            return;
        }

        try (
            InputStream is = System.in;
            OutputStream os = new FileOutputStream(args[0]);
        ){
            byte[] buffer = new byte[1024];

            int bytesRead;

            while((bytesRead = is.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }
        }catch(IOException e) {
            e.printStackTrace();
        }
    }
}
