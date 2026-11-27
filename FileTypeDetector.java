import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
public class FileTypeDetector {

    private static final Map<String, byte[]> types = new LinkedHashMap<>();

    static {
        types.put("mp3", new byte[]{0x49, 0x44, 0x33});
        types.put("png", new byte[]{(byte) 0x89, 0x50, 0x4E, 0x47});
        types.put("gif", new byte[]{0x47, 0x49, 0x46});
        types.put("jpg", new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF});
    }

    public static String detectFileType(String filePath) {
        try (FileInputStream in = new FileInputStream(filePath)) {
            byte[] header = new byte[4];
            int bytesRead = in.read(header);

            for (Map.Entry<String, byte[]> entry : types.entrySet()) {
                byte[] sig = entry.getValue();
                if (bytesRead >= sig.length
                        && Arrays.equals(Arrays.copyOf(header, sig.length), sig)) {
                    return entry.getKey();
                }
            }
        } catch (IOException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
        }
        return "Неизвестно";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true){
            System.out.println("Введите путь к файлу без ковычек или 'стоп' для выхода:");
            String path = scanner.nextLine();
            if (path.equals("стоп")){
                break;
            }
            System.out.println("Тип файла: " + detectFileType(path));
        }
    }
}