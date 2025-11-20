package Chambing.demo.security;

public class LoginResponse {

    private String token;
    private String tipo;    
    private Integer id;    
    private String role; 

    public LoginResponse(String token, String tipo, Integer id, String role) {
        this.token = token;
        this.tipo = tipo;
        this.id = id;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

}
