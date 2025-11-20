package Chambing.demo.security;
import jakarta.validation.constraints.NotNull;
public class PostulacionRequest {
    @NotNull
    private Integer idUsuario;
    @NotNull
    private Integer idPropuesta;
    private Integer idEstadoPost;
    public Integer getIdUsuario() {
        return idUsuario;
    }
    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }
    public Integer getIdPropuesta() {
        return idPropuesta;
    }
    public void setIdPropuesta(Integer idPropuesta) {
        this.idPropuesta = idPropuesta;
    }
    public Integer getIdEstadoPost() {
        return idEstadoPost;
    }
    public void setIdEstadoPost(Integer idEstadoPost) {
        this.idEstadoPost = idEstadoPost;
    }

    
}
