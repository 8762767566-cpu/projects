// ==========================================
// 1. INTERFACES (Basic Contracts)
// ==========================================

interface Security {
    boolean checkPassword(String password);
    String encrypt(String data);
    String decrypt(String data);
}

interface FileOperation {
    void upload(String fileName, String content, String password);
    void download(String fileName, String password);
    void delete(String fileName, String password);
}

interface Storage {
    void showStorageType();
}

// ==========================================
// 2. SECURITY CLASSES
// ==========================================

class BasicSecurity implements Security {
    public boolean checkPassword(String password) {
        return password.equals("1234");
    }

    public String encrypt(String data) {
        return "SECURED_" + data;
    }

    public String decrypt(String data) {
        return data.replace("SECURED_", "");
    }
}

class HighSecurity implements Security {
    public boolean checkPassword(String password) {
        return password.equals("ADMIN99");
    }

    public String encrypt(String data) {
        return "LOCKED_" + data + "_LOCKED";
    }

    public String decrypt(String data) {
        String step1 = data.replace("LOCKED_", "");
        return step1.replace("_LOCKED", "");
    }
}

// ==========================================
// 3. STORAGE CLASSES (Using Simple Arrays)
// ==========================================

class LocalStorage implements Storage, FileOperation {
    Security sec;
    String[] fileNames = new String[10];
    String[] fileContents = new String[10];
    int count = 0;

    LocalStorage(Security sec) {
        this.sec = sec;
    }

    public void showStorageType() {
        System.out.println("--- Local Computer Storage ---");
    }

    public void upload(String fileName, String content, String password) {
        if (sec.checkPassword(password)) {
            fileNames[count] = fileName;
            fileContents[count] = sec.encrypt(content);
            count++;
            System.out.println("Local: Uploaded " + fileName);
        } else {
            System.out.println("Local: Wrong Password!");
        }
    }

    public void download(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("Local: Wrong Password!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                String original = sec.decrypt(fileContents[i]);
                System.out.println("Local Downloaded [" + fileName + "]: " + original);
                return;
            }
        }
        System.out.println("Local: File not found.");
    }

    public void delete(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("Local: Wrong Password!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                fileNames[i] = null;
                fileContents[i] = null;
                System.out.println("Local: Deleted " + fileName);
                return;
            }
        }
    }
}

class AWSStorage implements Storage, FileOperation {
    Security sec;
    String[] fileNames = new String[10];
    String[] fileContents = new String[10];
    int count = 0;

    AWSStorage(Security sec) {
        this.sec = sec;
    }

    public void showStorageType() {
        System.out.println("--- AWS Cloud Storage ---");
    }

    public void upload(String fileName, String content, String password) {
        if (sec.checkPassword(password)) {
            fileNames[count] = fileName;
            fileContents[count] = sec.encrypt(content);
            count++;
            System.out.println("AWS: Uploaded " + fileName);
        } else {
            System.out.println("AWS: Access Denied!");
        }
    }

    public void download(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("AWS: Access Denied!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                String original = sec.decrypt(fileContents[i]);
                System.out.println("AWS Downloaded [" + fileName + "]: " + original);
                return;
            }
        }
        System.out.println("AWS: File not found.");
    }

    public void delete(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("AWS: Access Denied!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                fileNames[i] = null;
                fileContents[i] = null;
                System.out.println("AWS: Deleted " + fileName);
                return;
            }
        }
    }
}

class GoogleCloudStorage implements Storage, FileOperation {
    Security sec;
    String[] fileNames = new String[10];
    String[] fileContents = new String[10];
    int count = 0;

    GoogleCloudStorage(Security sec) {
        this.sec = sec;
    }

    public void showStorageType() {
        System.out.println("--- Google Cloud Storage ---");
    }

    public void upload(String fileName, String content, String password) {
        if (sec.checkPassword(password)) {
            fileNames[count] = fileName;
            fileContents[count] = sec.encrypt(content);
            count++;
            System.out.println("Google Cloud: Uploaded " + fileName);
        } else {
            System.out.println("Google Cloud: Access Denied!");
        }
    }

    public void download(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("Google Cloud: Access Denied!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                String original = sec.decrypt(fileContents[i]);
                System.out.println("Google Cloud Downloaded [" + fileName + "]: " + original);
                return;
            }
        }
        System.out.println("Google Cloud: File not found.");
    }

    public void delete(String fileName, String password) {
        if (!sec.checkPassword(password)) {
            System.out.println("Google Cloud: Access Denied!");
            return;
        }
        for (int i = 0; i < count; i++) {
            if (fileNames[i] != null && fileNames[i].equals(fileName)) {
                fileNames[i] = null;
                fileContents[i] = null;
                System.out.println("Google Cloud: Deleted " + fileName);
                return;
            }
        }
    }
}

// ==========================================
// 4. MAIN CLASS (Google Drive / Dropbox Demo)
// ==========================================

public class interfaces {
    public static void main(String[] args) {
        Security basic = new BasicSecurity();
        Security high = new HighSecurity();

        // 1. Local Storage
        LocalStorage local = new LocalStorage(basic);
        local.showStorageType();
        local.upload("notes.txt", "Java OOP Project", "1234");
        local.download("notes.txt", "1234");
        local.delete("notes.txt", "1234");

        // 2. AWS Storage
        AWSStorage aws = new AWSStorage(high);
        aws.showStorageType();
        aws.upload("bank.txt", "Account Balance 5000", "ADMIN99");
        aws.download("bank.txt", " ADMIN99");

        // 3. Google Cloud Storage
        GoogleCloudStorage gdrive = new GoogleCloudStorage(basic);
        gdrive.showStorageType();
        gdrive.upload("photo.jpg", "Vacation Image Data", "1234");
        gdrive.download("photo.jpg", "1234");
    }
}
