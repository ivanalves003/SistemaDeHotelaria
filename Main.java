import java.util.ArrayList;
import java.util.List;

// Pessoa (Classe Abstrata)
abstract class Pessoa {
    protected int id;
    protected String nome;
    protected String documento;
    protected String telefone;

    public Pessoa(int id, String nome, String documento, String telefone) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.telefone = telefone;
    }

    // Getters e Setters para Encapsulamento
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDocumento() { return documento; }
    public void setDocumento(String documento) { this.documento = documento; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}

// Cliente (Herança de Pessoa)
class Cliente extends Pessoa {
    private String email;
    private List<Dependente> dependentes;

    public Cliente(int id, String nome, String documento, String telefone, String email) {
        super(id, nome, documento, telefone);
        this.email = email;
        this.dependentes = new ArrayList<>();
    }

    // RN02 e RN03 - Validação simplificada exigida pela professora para a entrega 1
    public void adicionarDependente(Dependente d) {
        this.dependentes.add(d);
        System.out.println("[Sistema] Dependente " + d.getNome() + " associado ao Cliente " + this.getNome() + ".");
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public List<Dependente> getDependentes() { return dependentes; }
}

// Dependente (Herança de Pessoa)
class Dependente extends Pessoa {
    private int idade;

    public Dependente(int id, String nome, String documento, String telefone, int idade) {
        super(id, nome, documento, telefone);
        this.idade = idade;
    }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
}

// TipoQuarto
class TipoQuarto {
    private int id;
    private String nome;
    private int capacidadeMaxima;

    public TipoQuarto(int id, String nome, int capacidadeMaxima) {
        this.id = id;
        this.nome = nome;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
    public void setCapacidadeMaxima(int capacidadeMaxima) { this.capacidadeMaxima = capacidadeMaxima; }
}

// Quarto (Composição com MiniBar)
class Quarto {
    private int numero;
    private TipoQuarto tipo;
    private double valorDiaria;
    private String status; // Disponível, Reservado, Ocupado
    private MiniBar miniBar;

    public Quarto(int numero, TipoQuarto tipo, double valorDiaria) {
        this.numero = numero;
        this.tipo = tipo;
        this.valorDiaria = valorDiaria;
        this.status = "Disponível";
        this.miniBar = new MiniBar(); // Composição: O MiniBar nasce e existe junto com o Quarto
    }

    public void alterarStatus(String novoStatus) {
        this.status = novoStatus;
        System.out.println("[Sistema] Status do Quarto " + this.numero + " alterado para: " + novoStatus);
    }

    // Getters e Setters
    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public TipoQuarto getTipo() { return tipo; }
    public void setTipo(TipoQuarto tipo) { this.tipo = tipo; }
    public double getValorDiaria() { return valorDiaria; }
    public void setValorDiaria(double valorDiaria) { this.valorDiaria = valorDiaria; }
    public String getStatus() { return status; }
    public MiniBar getMiniBar() { return miniBar; }
}

// Produto
class Produto {
    private int id;
    private String nome;
    private double precoUnitario;
    private int quantidadeDisponivel;

    public Produto(int id, String nome, double precoUnitario, int quantidadeDisponivel) {
        this.id = id;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void tirarDoEstoque(int qtd) {
        this.quantidadeDisponivel -= qtd;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
    public int getQuantidadeDisponivel() { return quantidadeDisponivel; }
    public void setQuantidadeDisponivel(int quantidadeDisponivel) { this.quantidadeDisponivel = quantidadeDisponivel; }
}

// MiniBar (Agregação de Produtos)
class MiniBar {
    private List<Produto> estoque;

    public MiniBar() {
        this.estoque = new ArrayList<>();
    }

    public void adicionarProdutoAoEstoque(Produto p) {
        this.estoque.add(p);
    }

    // RN04 - Controle de estoque simplificado demonstrando comportamento de método
    public void registrarConsumo(Produto p, int qtd) {
        if (p.getQuantidadeDisponivel() >= qtd) {
            p.tirarDoEstoque(qtd);
            System.out.println("[Módulo Hospedagem] Consumo registrado: " + qtd + "x " + p.getNome());
        } else {
            System.out.println("[Erro] Estoque insuficiente para o produto: " + p.getNome());
        }
    }
}

// Reserva
class Reserva {
    private int idReserva;
    private Cliente cliente;
    private Quarto quarto;
    private String dataCheckIn;
    private String dataCheckOut;
    private boolean ativa;

    public Reserva(int idReserva, Cliente cliente, Quarto quarto, String dataCheckIn, String dataCheckOut) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.quarto = quarto;
        this.dataCheckIn = dataCheckIn;
        this.dataCheckOut = dataCheckOut;
        this.ativa = true;
    }

    // Getters e Setters
    public int getIdReserva() { return idReserva; }
    public Cliente getCliente() { return cliente; }
    public Quarto getQuarto() { return quarto; }
    public boolean isAtiva() { return ativa; }
    public void setAtiva(boolean ativa) { this.ativa = ativa; }
}

// Fatura
class Fatura {
    private int idFatura;
    private Reserva reserva;
    private double valorHospedagem;
    private double totalConsumo;
    private double valorTotal;

    public Fatura(int idFatura, Reserva reserva, int totalDiarias, double totalConsumo) {
        this.idFatura = idFatura;
        this.reserva = reserva;
        this.totalConsumo = totalConsumo;
        // RN06 - Composição analítica do valor da faturamento
        this.valorHospedagem = totalDiarias * reserva.getQuarto().getValorDiaria();
        this.valorTotal = this.valorHospedagem + this.totalConsumo;
    }

    // RF11 - Geração textual estruturada dos detalhes da fatura
    public String gerarDetalhes() {
        return "--------------------------------------------------\n" +
               "               DETALHES DA FATURA                 \n" +
               "--------------------------------------------------\n" +
               "Fatura ID: " + idFatura + "\n" +
               "Hóspede Titular: " + reserva.getCliente().getNome() + "\n" +
               "Documento: " + reserva.getCliente().getDocumento() + "\n" +
               "Acomodação: Quarto Nº " + reserva.getQuarto().getNumero() + " (" + reserva.getQuarto().getTipo().getNome() + ")\n" +
               "Valor Total de Hospedagem (Diárias): R$ " + valorHospedagem + "\n" +
               "Valor Total de Consumos extras (Minibar): R$ " + totalConsumo + "\n" +
               "--------------------------------------------------\n" +
               "VALOR TOTAL CONSOLIDADO: R$ " + valorTotal + "\n" +
               "--------------------------------------------------";
    }
}

//FUTURA ATUALIZAÇÃO - NAO MEXER
//public class Main {
//    public static void main(String[] args) {
//        System.out.println("========== INICIANDO SIMULAÇÃO DO SISTEMA HOTELEIRO ==========\n");
//
//        // 1. Instanciação da Estrutura (Administrador operando UC02 e UC03)
//        TipoQuarto suiteCasal = new TipoQuarto(101, "Suíte Master Casal", 2);
//        Quarto quarto302 = new Quarto(302, suiteCasal, 320.00);
//
//        Produto aguaMineral = new Produto(1, "Água Mineral Sem Gás", 5.00, 20);
//        quarto302.getMiniBar().adicionarProdutoAoEstoque(aguaMineral);
//
//        // 2. Instanciação de Hóspedes (Atendente operando UC01)
//        Cliente titular = new Cliente(1, "Ivan Alves Pires", "111.222.333-44", "(62) 98888-7766", "ivan@ufg.br");
//        Dependente dep = new Dependente(2, "Nicole Cassiano", "555.666.777-88", "(62) 91111-2233", 21);
//        titular.adicionarDependente(dep);
//
//        // 3. Criação de Reserva (Atendente operando UC04)
//        System.out.println("\n[Módulo Reservas] Solicitando reserva para Quarto " + quarto302.getNumero() + "...");
//        Reserva res = new Reserva(8001, titular, quarto302, "24/05/2026", "26/05/2026");
//        quarto302.alterarStatus("Reservado");
//
//        // 4. Execução do Check-in (UC05)
//        System.out.println("\n[Módulo Hospedagem] Hóspedes chegaram ao hotel.");
//        quarto302.alterarStatus("Ocupado");
//
//        // 5. Lançamento de Consumos no Minibar (UC06)
//        System.out.println("\n[Módulo Hospedagem] Lançando consumos do quarto...");
//        quarto302.getMiniBar().registrarConsumo(aguaMineral, 3); // Ivan e Nicole consomem 3 águas
//        double valorGastoEmConsumo = aguaMineral.getPrecoUnitario() * 3;
//
//        // 6. Fechamento de Conta e Checkout (UC07)
//        System.out.println("\n[Módulo Saída] Finalizando estadia de 2 diárias...");
//        quarto302.alterarStatus("Disponível");
//
//        Fatura f = new Fatura(9551, res, 2, valorGastoEmConsumo);
//
//        // Exibição do relatório formatado exigido por RF11
//        System.out.println("\n" + f.gerarDetalhes());
//        System.out.println("\n========== SIMULAÇÃO CONCLUÍDA COM SUCESSO ==========");
//    }
//}
