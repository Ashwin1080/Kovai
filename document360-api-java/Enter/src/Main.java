public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Starting Document360 API Assessment Tasks...");

            DriveApi.getAllFolders();

            String folderName = "API-Test-Folder";
            String folderId = DriveApi.createFolder(folderName);

            if (folderId != null && !folderId.isEmpty()) {
                System.out.println("\nSuccessfully created folder. ID: " + folderId);

                String updatedName = "API-Test-Folder-Renamed";
                DriveApi.updateFolder(folderId, updatedName);
                System.out.println("Update Folder skipped: API does not support folder rename.");


                DriveApi.deleteFolder(folderId);
                
                System.out.println("\nAll API Tasks completed successfully.");
            } else {
                System.out.println("\nFolder creation failed. Skipping Update and Delete tasks.");
            }

        } catch (Exception e) {
            System.err.println("\nAn error occurred during execution:");
            e.printStackTrace();
        }
    }
}