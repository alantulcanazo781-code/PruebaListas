package modelo;

public class Numeros {
    
    public boolean esPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
    public boolean esMultiploDos(int n) {
        return n % 2 == 0;
    }
}