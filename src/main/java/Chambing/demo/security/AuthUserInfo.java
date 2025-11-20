package Chambing.demo.security;

public class AuthUserInfo {

    private Integer id;
    private String email;
    private String role; 
    private String tipo; 

    public AuthUserInfo(Integer id, String email, String role, String tipo) {
        this.id = id;
        this.email = email;
        this.role = role;
        this.tipo = tipo;
    }

    public Integer getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public String getTipo() {
        return tipo;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    
}
