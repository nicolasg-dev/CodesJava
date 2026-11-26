package cliente;

import java.lang.reflect.Type;
import java.security.DEREncodable;
import java.util.Scanner;
import java.util.concurrent.atomic.DoubleAccumulator;

import pilhaComGenerics.*;

public class GUI_generics{
    
    Pilha <String> pilhaStr = new Pilha<>();
    Pilha <Number> pilhaNum = new Pilha<>();
    
    public void executar() {
        pilhaStr.push("Nicolas");
        pilhaNum.push(1);

        System.out.println("Pilha (String):");

        pilhaStr.printpilha();
        System.out.println("Pilha (Number):");
        pilhaNum.printpilha();

        pilhaStr.push(1); // O compilador não aceita
        pilhaNum.push("Maçã"); // O compilador não aceita

    }
    
}


