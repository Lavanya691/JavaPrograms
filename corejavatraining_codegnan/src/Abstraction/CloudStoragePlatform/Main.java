package Abstraction.CloudStoragePlatform;

public class Main {
    public static void main(String[] args) {
      	CloudStorage google = new GoogleDrive("Google Drive", 100, 40,"Lavanya");

        CloudStorage dropbox = new DropBox("Dropbox", 200, 80,"Priya");

        CloudStorage onedrive = new OneDrive("OneDrive", 150, 50, "Rahul");
        
        
        System.out.println("===== GOOGLE DRIVE =====");

        google.display();
        google.upload(10);
        google.downloading("Java.pdf");
        google.syncFiles();
        google.backupFiles();


        System.out.println("\n===== DROPBOX =====");

        dropbox.display();
        dropbox.upload(20);
        dropbox.downloading("Resume.docx");
        dropbox.syncFiles();
        dropbox.backupFiles();


        System.out.println("\n===== ONEDRIVE =====");

        onedrive.display();
        onedrive.upload(30);
        onedrive.downloading("Project.java");
        onedrive.syncFiles();
        onedrive.backupFiles();
        
}
    
} 