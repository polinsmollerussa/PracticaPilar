public class CompteBancari {

    private String titular;
    private String iban;
    private double saldo;

    public CompteBancari(String titular, String iban, double saldoInicial) {
        if (titular == null || titular.trim().isEmpty()) {
            throw new IllegalArgumentException("El nom del titular no pot estar buit");
        }
        if (iban == null || iban.trim().isEmpty()) {
            throw new IllegalArgumentException("L'IBAN no pot estar buit");
        }
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no pot ser negatiu");
        }

        this.titular = titular;
        this.iban = iban;
        this.saldo = saldoInicial;
    }

    public void ingressar(double quantitat) {
        if (quantitat <= 0) {
            throw new IllegalArgumentException("La quantitat a ingressar ha de ser major a 0");
        }
        
        System.out.println("Ingrés iniciat");
        saldo += quantitat;
        System.out.println("S'ha ingressat " + quantitat);
        System.out.println("Saldo actual " + saldo);
        imprimirEstatSaldo();
        System.out.println("Ingrés acabat");
    }

    public void retirar(double quantitat) {
        if (quantitat <= 0) {
            throw new IllegalArgumentException("La quantitat a retirar ha de ser major a 0");
        }
        if (quantitat > saldo) {
            throw new IllegalArgumentException("Fons insuficients per retirar aquesta quantitat");
        }
        
        System.out.println("Retirada iniciada");
        saldo -= quantitat;
        System.out.println("S'ha retirat " + quantitat);
        System.out.println("Saldo actual " + saldo);
        imprimirEstatSaldo();
        System.out.println("Retirada acabada");
    }

    public void mostrarDades() {
        System.out.println("Titular: " + titular);
        System.out.println("IBAN: " + iban);
        System.out.println("Saldo: " + saldo);
        imprimirEstatSaldo();
    }

    private void imprimirEstatSaldo() {
        if (saldo < 1000) {
            System.out.println("Saldo baix");
        } else if (saldo >= 1000 && saldo < 5000) {
            System.out.println("Saldo normal");
        } else {
            System.out.println("Saldo alt");
        }
    }

    public String getTitular() {
        return titular;
    }

    public String getIban() {
        return iban;
    }

    public double getSaldo() {
        return saldo;
    }
}
