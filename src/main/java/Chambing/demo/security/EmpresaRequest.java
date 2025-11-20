package Chambing.demo.security;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
public class EmpresaRequest {
    @NotNull
    private Integer nit;
    @NotBlank
    private String nombreEmpresa;
    private Integer idDireccion;
    @Email
    @NotBlank
    private String correo;
    @NotBlank
    @Size(min = 4)
    private String contrasena;
    public Integer getNit() {
        return nit;
    }
    public void setNit(Integer nit) {
        this.nit = nit;
    }
    public String getNombreEmpresa() {
        return nombreEmpresa;
    }
    public void setNombreEmpresa(String nombreEmpresa) {
        this.nombreEmpresa = nombreEmpresa;
    }
    public Integer getIdDireccion() {
        return idDireccion;
    }
    public void setIdDireccion(Integer idDireccion) {
        this.idDireccion = idDireccion;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
    public String getContrasena() {
        return contrasena;
    }
    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

}
