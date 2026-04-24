package base_de_datos.example.ProyectoBd.exceptions;

public class ResourceInUseException extends RuntimeException {
    private final String redirectUrl;

    public ResourceInUseException(String message) {
        super(message);
        this.redirectUrl = "/";
    }

    public ResourceInUseException(String message, String redirectUrl) {
        super(message);
        this.redirectUrl = redirectUrl;
    }

    public String getRedirectUrl() {
        return redirectUrl;
    }
}
