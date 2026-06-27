package br.com.lbi;

import br.com.lbi.controller.AnimalController;
import br.com.lbi.controller.ConsultaController;
import br.com.lbi.controller.TutorController;
import br.com.lbi.model.Animal;
import br.com.lbi.model.Tutor;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Simulação do fluxo completo:
 *   Tutor → Animal → Consulta
 *
 * Antes de executar, crie o banco no PostgreSQL:
 *   CREATE DATABASE clinica_veterinaria;
 * E rode os CREATEs do README.md.
 * Ajuste usuário/senha em util/Conexao.java se necessário.
 */
public class Main {

    public static void main(String[] args) {

        TutorController    tutorCtrl    = new TutorController();
        AnimalController   animalCtrl   = new AnimalController();
        ConsultaController consultaCtrl = new ConsultaController();

        System.out.println("========================================");
        System.out.println("   SISTEMA DE CLÍNICA VETERINÁRIA");
        System.out.println("========================================\n");

        // 1. Cadastrar tutor
        System.out.println("--- 1. Cadastrando tutor ---");
        Tutor tutor = tutorCtrl.cadastrar(
            "Maria Souza",
            "Rua das Flores, 100 — Maringá/PR",
            "(44) 99999-1234"
        );

        // 2. Cadastrar animal vinculado ao tutor
        System.out.println("\n--- 2. Cadastrando animal ---");
        Animal animal = animalCtrl.cadastrar("Rex", "Cachorro", "Labrador", tutor.getId());

        // 3. Registrar consulta (movimento)
        System.out.println("\n--- 3. Registrando consulta ---");
        consultaCtrl.registrar(
            animal.getId(),
            LocalDate.now(),
            "Check-up anual e vacinação",
            new BigDecimal("150.00")
        );

        // 4. Tentar registrar consulta com valor negativo (deve falhar — RN03)
        System.out.println("\n--- 4. Tentando registrar consulta com valor negativo (deve falhar) ---");
        consultaCtrl.registrar(
            animal.getId(),
            LocalDate.now(),
            "Teste inválido",
            new BigDecimal("-50.00")
        );

        // 5. Tentar registrar consulta para animal inexistente (deve falhar — RN02)
        System.out.println("\n--- 5. Tentando registrar consulta para animal inexistente (deve falhar) ---");
        consultaCtrl.registrar(
            99999,
            LocalDate.now(),
            "Animal fantasma",
            new BigDecimal("100.00")
        );

        // 6. Consultar histórico do animal
        System.out.println("\n--- 6. Histórico de consultas do animal ---");
        consultaCtrl.listarHistoricoAnimal(animal.getId());

        // 7. Listar todos os animais do tutor
        System.out.println("\n--- 7. Animais do tutor ---");
        tutorCtrl.listarAnimaisDoTutor(tutor.getId());

        System.out.println("\n========================================");
        System.out.println("Simulação concluída com sucesso!");
        System.out.println("========================================");
    }
}
