
    class WalletModel {
        private double saldo;

        public WalletModel(double saldoInicial) {
            this.saldo = saldoInicial;
        }

        public void depositar(double monto) {
            saldo += monto;
        }

        public boolean retirar(double monto) {
            if (monto <= saldo) {
                saldo -= monto;
                return true;
            }
            return false; // Saldo insuficiente
        }

        public double getSaldo() {
            return saldo;
        }
    }

