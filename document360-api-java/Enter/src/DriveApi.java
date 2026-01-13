import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class DriveApi {

    private static final HttpClient client = HttpClient.newHttpClient();

    public static void getAllFolders() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(Config.BASE_URL))
                .header("api_token", Config.API_TOKEN)
                .GET()
                .build();

        logAndSend(request, "GET All Folders");
    }

    public static String createFolder(String folderName) throws Exception {
        String requestBody = "{" +
                "\"title\": \"" + folderName + "\"," +
                "\"user_id\": \"" + Config.USER_ID + "\"" +
                "}";
    
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(Config.BASE_URL))
                .header("api_token", Config.API_TOKEN)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();
    
        HttpResponse<String> response = logAndSend(request, "POST Create Folder");
        
        if (response.statusCode() == 200 || response.statusCode() == 201) {
            return extractFolderId(response.body());
        }
        return null;
    }

    public static void updateFolder(String folderId, String newName) throws Exception {
        String url = Config.BASE_URL + "/" + folderId;
        String requestBody = "{" +
                "\"title\": \"" + newName + "\"," +
                "\"userId\": \"" + Config.USER_ID + "\"" +
                "}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("api_token", Config.API_TOKEN)
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        logAndSend(request, "PUT Update Folder");
    }

    public static void deleteFolder(String folderId) throws Exception {
        String url = Config.BASE_URL + "/" + folderId;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("api_token", Config.API_TOKEN)
                .DELETE()
                .build();

        logAndSend(request, "DELETE Folder");
    }

    private static HttpResponse<String> logAndSend(HttpRequest request, String label) throws Exception {
        System.out.println("\n--- " + label + " REQUEST ---");
        System.out.println("Method: " + request.method());
        System.out.println("URL: " + request.uri());
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("--- RESPONSE ---");
        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Body: " + response.body());
        
        return response;
    }

    private static String extractFolderId(String responseBody) {
        try {
            if (responseBody == null) return null;
    
            if (responseBody.contains("\"media_folder_id\"")) {
                int idIndex = responseBody.indexOf("\"media_folder_id\"");
                int colonIndex = responseBody.indexOf(":", idIndex);
                int startQuote = responseBody.indexOf("\"", colonIndex);
                int endQuote = responseBody.indexOf("\"", startQuote + 1);
                return responseBody.substring(startQuote + 1, endQuote);
            }
    
            return null;
        } catch (Exception e) {
            return null;
        }
    }
    
}