public class Credential {
    private String service;
    private String login;

    public Credential(String service, String login) {
        this.service = service;
        this.login = login;
    }

    public String getService() { return service; }
    public String getLogin() { return login; }
}