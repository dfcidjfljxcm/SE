package netDome.workbookDome.Dome3;

import java.util.UUID;

public class Test3 {
    public static void main(String[] args) {
        UUID uuid = UUID.randomUUID();
        System.out.println(uuid);
        String str = uuid.toString();
        System.out.println(str.replace("-", ""));
    }
}
