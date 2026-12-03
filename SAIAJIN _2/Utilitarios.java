public class Utilitarios {

    /**
     * Copia todas as pessoas do repositório A para o repositório B.
     */
    public static void duplica(Repositorio a, Repositorio b) {
        Pessoa p = a.primeiro();
        while (p != null) {
            b.guarda(p);
            p = a.proximo();
        }
    }

    /**
     * Coloca no repositório C todas as pessoas de A que não estão em B.
     */
    public static void diferenca(Repositorio a, Repositorio b, Repositorio c) {
        Pessoa p = a.primeiro();
        while (p != null) {
            if (b.recupera(p.getCPF()) == null) {
                c.guarda(p);
            }
            p = a.proximo();
        }
    }
}
