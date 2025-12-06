///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// */
//
//package com.api_match_persistencia;
//
//import daos.IPerfilesDAO;
//import daos.PerfilesDAO;
//import dominio.Perfil;
//import java.util.List;
//import java.util.logging.Level;
//import java.util.logging.Logger;
//
///**
// *
// * @author juanpheras
// */
//public class API_MATCH_Persistencia {
//
//    public static void main(String[] args) {
//        IPerfilesDAO p = new PerfilesDAO();
//        try {
//            List<Perfil> lista =  p.obtenerPerfilesPorCriterio("H", "México", 20);
//            lista.stream().forEach(System.out::println);
//        } catch (Exception ex) {
//            Logger.getLogger(API_MATCH_Persistencia.class.getName()).log(Level.SEVERE, null, ex);
//        }
//       
//    }
//}
