
package dominio;

import java.io.Serializable;
import java.util.Calendar;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Juan Pablo Heras Carrazco
 */
@Entity
@Table (name="perfiles")
public class Perfil implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nombre", length = 100, nullable = false)
    private String nombre;
   
    @Column(name = "apellido_paterno", length = 100, nullable = false)
    private String apelllidoPaterno;
    
    @Column(name = "apellido_materno", length = 100, nullable = false)
    private String apellidoMaterno;
    
    @Column(name = "fecha_nacimiento", nullable = false)
    private Calendar fechaNacimiento;
    
    @Column(name = "foto", length = 100, nullable = false)
    private String foto;
    
    @Column(name = "correo", length = 100, nullable = false)
    private String correo;
    
    @Column(name = "genero", length = 50, nullable = false)
    private String genero;
    
    @Column(name = "pais", length = 100, nullable = false)
    private String pais;
    
    @Column(name = "telefono", length = 15, nullable = false)
    private String telefono;
    
    @Column(name = "celular", length = 15, nullable = false)
    private String celular;
    
    @Column(name = "direccion", length = 55, nullable = false)
    private String direccion;
    
    @Column(name = "edad", length = 15, nullable = false)
    private int edad;

    public Perfil() {
    }

    
    public Perfil(Long id, String nombre, String apelllidoPaterno, String apellidoMaterno, Calendar fechaNacimiento, String foto, String correo, String genero, String pais, String telefono, String celular, String direccion, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.apelllidoPaterno = apelllidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.foto = foto;
        this.correo = correo;
        this.genero = genero;
        this.pais = pais;
        this.telefono = telefono;
        this.celular = celular;
        this.direccion = direccion;
        this.edad = edad;
    }

    public Perfil(String nombre, String apelllidoPaterno, String apellidoMaterno, Calendar fechaNacimiento, String foto, String correo, String genero, String pais, String telefono, String celular, String direccion, int edad) {
        this.nombre = nombre;
        this.apelllidoPaterno = apelllidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.foto = foto;
        this.correo = correo;
        this.genero = genero;
        this.pais = pais;
        this.telefono = telefono;
        this.celular = celular;
        this.direccion = direccion;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApelllidoPaterno() {
        return apelllidoPaterno;
    }

    public void setApelllidoPaterno(String apelllidoPaterno) {
        this.apelllidoPaterno = apelllidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public Calendar getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Calendar fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Perfil)) {
            return false;
        }
        Perfil other = (Perfil) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Perfil{" + "nombre=" + nombre + ", apelllidoPaterno=" + apelllidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", fechaNacimiento=" + fechaNacimiento + ", foto=" + foto + ", correo=" + correo + ", genero=" + genero + ", pais=" + pais + ", telefono=" + telefono + ", celular=" + celular + ", direccion=" + direccion + ", edad=" + edad + '}';
    }

    
    
}
