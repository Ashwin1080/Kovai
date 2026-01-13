public class ApiLogger {

    public static void logRequest(String method, String url, String headers, String body) {
        System.out.println("\n--- REQUEST ---");
        System.out.println("Method: " + method);
        System.out.println("URL: " + url);
        System.out.println("Headers: " + headers);
        if (body != null) {
            System.out.println("Body: " + body);
        }
    }

    public static void logResponse(int statusCode, String body) {
        System.out.println("\n--- RESPONSE ---");
        System.out.println("Status Code: " + statusCode);
        System.out.println("Body: " + body);
    }
}