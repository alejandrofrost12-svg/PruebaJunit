package Entorns;

public class PasswordValidator {


    public boolean isValid(String password) {
        if (password == null) {
          return false;
        }
 
        if (password.length() < 8) {
          return false;
        }    
                            
        if (!password.matches(".*[0-9].*")) { 
          return false;
        }
                          
        return true;
    }
}

/*
¿Qué devuelve el método si la contraseña es null?

Si el valor es null retorna false 

¿Qué devuelve si la contraseña tiene menos de 8 caracteres?

Si la contraseña es de menos de 8 caracteres lo que retornara es false 

¿Qué devuelve si no tiene ningún número?

Si la contraseña no tiene ningun numero lo que devolvera es false 

Escribe un ejemplo de contraseña válida. 

Ilerna1234

Escribe un ejemplo de contraseña inválida.

Casoco
*/
