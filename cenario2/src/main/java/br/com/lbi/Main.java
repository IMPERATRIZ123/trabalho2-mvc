package br.com.lbi;

import br.com.lbi.controller.ClienteController;
import br.com.lbi.controller.OrdemServicoController;
import br.com.lbi.controller.VeiculoController;
import br.com.lbi.model.Cliente;
import br.com.lbi.model.OrdemServico;
import br.com.lbi.model.Veiculo;

import java.math.BigDecimal;

/**
 * Simulação do fluxo completo:
 *   Cliente → Veículo → Ordem de Serviço
 *
 * Antes de executar, crie o banco no PostgreSQL:
 *   CREATE DATABASE oficina_mecanica;
 * E rode os CREATEs do README.md.
 * Ajuste usuário/senha em util/Conexao.java se necessário.
 */
public class Main {

    public static void main(String[] args) {

        ClienteController      clienteCtrl = new ClienteController();
        VeiculoController      veiculoCtrl = new VeiculoController();
        OrdemServicoController osCtrl      = new OrdemServicoController();

        System.out.println("========================================");
        System.out.println("    SISTEMA DE OFICINA MECÂNICA");
        System.out.println("========================================\n");

        // 1. Cadastrar cliente
        System.out.println("--- 1. Cadastrando cliente ---");
        Cliente cliente = clienteCtrl.cadastrar("João da Silva", "(44) 98888-5678");

        // 2. Cadastrar veículo vinculado ao cliente
        System.out.println("\n--- 2. Cadastrando veículo ---");
        Veiculo veiculo = veiculoCtrl.cadastrar("ABC-1234", "Fiat Uno", 2018, cliente.getId());

        // 3. Abrir ordem de serviço (movimento)
        System.out.println("\n--- 3. Abrindo ordem de serviço ---");
        OrdemServico os = osCtrl.abrir(
            veiculo.getId(),
            "Troca de óleo e filtro de ar",
            new BigDecimal("320.00")
        );

        // 4. Tentar abrir OS com valor negativo (deve falhar — RN03)
        System.out.println("\n--- 4. Tentando abrir OS com valor negativo (deve falhar) ---");
        osCtrl.abrir(veiculo.getId(), "Teste inválido", new BigDecimal("-100.00"));

        // 5. Tentar abrir OS para veículo inexistente (deve falhar — RN02)
        System.out.println("\n--- 5. Tentando abrir OS para veículo inexistente (deve falhar) ---");
        osCtrl.abrir(99999, "Veículo fantasma", new BigDecimal("200.00"));

        // 6. Concluir a ordem de serviço
        System.out.println("\n--- 6. Concluindo ordem de serviço ---");
        osCtrl.concluir(os.getId());

        // 7. Histórico do veículo
        System.out.println("\n--- 7. Histórico de manutenções do veículo ---");
        osCtrl.listarHistoricoVeiculo(veiculo.getId());

        System.out.println("\n========================================");
        System.out.println("Simulação concluída com sucesso!");
        System.out.println("========================================");
    }
}
