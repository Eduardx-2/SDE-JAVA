/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package destinatarios;

import com.util.JpaUtil;
import jakarta.persistence.EntityManager;
import java.util.Scanner;
import destinatarios.Destinatarios;
import java.time.LocalDate;
import java.time.LocalDateTime;
import envios.Envios;
import envios.EnviosDb;
/**
 *
 * @author eduardx_2
 */
public class SysDestinatarios {
    
    private static Scanner scan = new Scanner(System.in); 
    
    public static void data_input_destinarios(int id,int id_paquete){
        String nombre;
        int telefono;
        String correo;
        String direccion;
        String referencias;
        String fecha_env;
        String fecha_entrega;
        System.out.println("--------- REGISTRO DESTINATARIO----------");
        System.out.print("Nombre: ");
        nombre = scan.nextLine();
        System.out.print("Telefono: ");
        telefono = Integer.parseInt(scan.nextLine());
        System.out.print("Correo: ");
        correo = scan.nextLine();
        System.out.print("dirección: ");
        direccion = scan.nextLine();
        System.out.println("Referencia (Color/casa/etc):");
        referencias = scan.nextLine();
        System.out.println("Fecha Envio (dd/MM/aa): ");
        fecha_env = scan.nextLine();
        System.out.println("Fecha de Entrega (dd/MM/aa): ");
        fecha_entrega = scan.nextLine();
        int[] secuencia = {id,id_paquete};
        EnviosDb env = new EnviosDb(Envios.dataCodeFormat(secuencia),
                id_paquete,
                id,
                Envios.Estado.ENVIADO,
                Envios.convert_fecha(fecha_env),Envios.convert_fecha(fecha_entrega));
        Destinatarios destin = new Destinatarios(nombre,telefono,correo,direccion,referencias,LocalDateTime.now(),0);
        registered_destinatario(destin,env);
    }
    
    
    
    
        private static void registered_destinatario(Destinatarios destinatarios, EnviosDb envios){
        EntityManager manager = JpaUtil.getEntityManagerFactory().createEntityManager();
        try {
            manager.getTransaction().begin();
            manager.persist(envios);
            manager.flush();
            destinatarios.setId_envio(envios.getId_envio());
            manager.persist(destinatarios);
            manager.getTransaction().commit();

            System.out.println("Se agrego destinatario correctamente");

        } catch (Exception e) {
            if (manager.getTransaction().isActive()) {
                manager.getTransaction().rollback();
            }
            e.printStackTrace();

        } finally {
            manager.close();
        }
    }
    
}
