///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
// */
//package daos;
//
//import dominio.Perfil;
//import java.util.Calendar;
//import java.util.List;
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// *
// * @author juanpheras
// */
//public class PerfilesDAOTest {
//
//    PerfilesDAO dao = new PerfilesDAO();
//
//    public PerfilesDAOTest() {
//    }
//
//    /**
//     * Test of obtenerPerfilesPorCriterio method, of class PerfilesDAO.
//     */
//    @Test
//    public void testObtenerPerfilesPorCriterio() throws Exception {
//        List<Perfil> perfilesObtenidos = dao.obtenerPerfilesPorCriterio("F", "Méxsafioc", 21);
//        perfilesObtenidos.forEach(perfil -> System.out.println(perfil.getNombre()));
//        assertEquals(3l, perfilesObtenidos.size());
//    }
//
//    @Test
//    public void testRegisrarUsuario() throws Exception {
//
//        Calendar fechaNacimiento = Calendar.getInstance();
//        fechaNacimiento.set(2004, Calendar.APRIL, 21);
//        Perfil perfil = new Perfil("Probador", "Probin", "Pruebas",
//                fechaNacimiento, "/imgs/lol", "prueba@correo.com", "H", "España",
//                "6444335522", "6442308732", "Cibeles", 23);
//        
//        Perfil nuevoPerfil = dao.registrarPerfil(perfil);
//
//        assertNotNull(nuevoPerfil);
//        assertTrue(perfil.getEdad() > 0);
//    }
//
//    /**
//     * Test of registrarPerfil method, of class PerfilesDAO.
//     */
//    @org.junit.jupiter.api.Test
//    public void testRegistrarPerfil() throws Exception {
//    }
//
//}
