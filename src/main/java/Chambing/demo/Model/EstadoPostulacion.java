package Chambing.demo.Model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
@Entity
@Table(name = "EstadoPostulacion")
public class EstadoPostulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEstadoPost")
    private Integer idEstadoPost;

    @NotBlank
    @Column(name = "estado", nullable = false, unique = true, length = 20)
    private String estado;

    public Integer getIdEstadoPost() {
        return idEstadoPost;
    }

    public void setIdEstadoPost(Integer idEstadoPost) {
        this.idEstadoPost = idEstadoPost;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

}
