/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import logica.Cliente;

/**
 *
 * @author Student
 */
public class ClientesStore {

    public Cliente[] getVectCliente() {
        return vectCliente;
    }

    public void setVectCliente(Cliente[] vectCliente) {
        this.vectCliente = vectCliente;
    }

    public int getNumReg() {
        return numReg;
    }

    public void setNumReg(int numReg) {
        this.numReg = numReg;
    }

    private Cliente vectCliente[];
    private int numReg;
    
    public ClientesStore(int tam){
        this.numReg = 0;
        this.vectCliente = new Cliente[tam];
        for (int i = 0; i < vectCliente.length; i++) {
           this.vectCliente[i] = new Cliente();
        }
    }
    
    public boolean estaLleno(){
        return this.numReg == this.vectCliente.length;
    }
    
    public boolean insertarClientes(Cliente cli){
        if (cli != null && !estaLleno()){
            //Se inserta el objeto vehículo
            this.vectCliente[numReg] = cli;
            this.numReg ++;
            return true;
        }
        return false;
    }
    
    public void eliminarCliente(int index){
        
        for (int i = index; i < this.numReg-1; i++) {
            vectCliente[i] = vectCliente[i+1]; 
        }
        this.numReg --;
    }
    
    public void editarClienets(Cliente Cli, int index){
        if (index >= 0 && index < numReg){
            vectCliente[index] = Cli;
        }
    }
    
}
