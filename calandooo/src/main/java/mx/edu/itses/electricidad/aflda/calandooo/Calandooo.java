/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package mx.edu.itses.electricidad.aflda.calandooo;

import com.panamahitek.ArduinoException;
import com.panamahitek.PanamaHitek_Arduino;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import jssc.SerialPortEvent;
import jssc.SerialPortEventListener;
import jssc.SerialPortException;

/**
 *
 * @author ferlo
 */


public class Calandooo {
    
    static PanamaHitek_Arduino ardu = new PanamaHitek_Arduino();
    static int humedadAct = 0;
    static long arriba_claro = 0xF30CFF00;
    static long abajo_oscuro = 0xE718FF00;
    static JPanel pane = new JPanel();


    public static void main(String[] args) throws SerialPortException {
        
        
            JFrame ventana = new JFrame("Proyecto");
            pane.setSize(250, 200);
            ventana.setSize(400, 500);
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.add(pane);
            JButton boton = new JButton("Mucha humedad");
            boton.setSize(40, 40);
            ventana.add(pane);
            pane.add(boton);

            ventana.setVisible(true);
            
            boton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                try {
                    ardu.sendData("h");
                } catch (ArduinoException ex) {
                    Logger.getLogger(Calandooo.class.getName()).log(Level.SEVERE, null, ex);
                } catch (SerialPortException ex) {
                    Logger.getLogger(Calandooo.class.getName()).log(Level.SEVERE, null, ex);
                }

            }
        });
            
            
        
        try{
            ardu.arduinoRXTX("COM3", 9600, listener);
        } catch(ArduinoException ex){
            System.out.println("Error al momento de conectar: " + ex.getMessage());
        }
        
    }
    
    
        
      static SerialPortEventListener listener = new SerialPortEventListener(){
          
        @Override
        public void serialEvent(SerialPortEvent serial){
            try{
                if(ardu.isMessageAvailable()){
                    String mensaje = ardu.printMessage().trim();
                                        
                  try{  
                    humedadAct = Integer.parseInt(mensaje);
                    colorHumedad();    
                    
                    
                    }catch(NumberFormatException e){
                        
                        if(mensaje.equals("F30CFF00")){
             pane.setBackground(Color.decode("#FFFFFF"));
             
                }else if(mensaje.equals("E718FF00")){
              pane.setBackground(Color.decode("#000000"));
          }
        
        pane.repaint();
      }
   }
                    
            }catch (SerialPortException | ArduinoException ex){
                System.out.println("Error al recibir datos: " + ex.getMessage());
                    
            }

        }
        
            public static void colorHumedad(){
       if(humedadAct >= 1 && humedadAct <= 18)
           pane.setBackground(Color.decode("#2727F5"));
           
       else if(humedadAct >= 19 && humedadAct<= 36)
           pane.setBackground(Color.decode("#F527F5"));
       
       else if(humedadAct >= 37 && humedadAct <= 54)
           pane.setBackground(Color.decode("#35F527"));
       
       else if(humedadAct >= 55 && humedadAct <= 72)
           pane.setBackground(Color.decode("#E4F527"));
       
        else if(humedadAct >= 73 && humedadAct <= 90)
           pane.setBackground(Color.decode("#F59C27"));
       
       else
            pane.setBackground(Color.decode("#A8A8A8"));
       
       pane.repaint();
        
          }
      
      };
}