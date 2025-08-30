package planosaude.model;

import java.util.Date;

public class Main {
    public static void main(String[] args) {
        
        //Criando um plano de saúde
        PlanoDeSaude plano = new PlanoDeSaude();
        plano.setId(1);
        plano.setNome("Saúde Premium");

        //Criando um contrato
        Contrato contrato = new Contrato();
        contrato.setId(1);
        contrato.setNumeroContrato("CT-001");
        contrato.setDataFechamento(new Date());
        contrato.setDataRenovacao(new Date());
        contrato.setDataFechamento(new Date());

        // Associando contrato ao plano
        contrato.setPlanoDeSaude(plano);

        // Criando titular
        Titular titular = new Titular();
        titular.setId(1);
        titular.setNome("João Silva");
        titular.setEndereco("Rua A, 123");
        titular.setSexo("Masculino");
        titular.setDataNascimento(new Date());
        titular.setValorMensal(500);

        // Criando dependente
        Dependente dependente = new Dependente();
        dependente.setId(2);
        dependente.setNome("Maria Silva");
        dependente.setEndereco("Rua A, 123");
        dependente.setSexo("Feminino");
        dependente.setDataNascimento(new Date());
        dependente.setValorMensal(300);

        // Adicionando pessoas ao contrato
        contrato.addPessoa(titular);
        contrato.addPessoa(dependente);

        // Criando profissional de saúde
        ProfissionalDeSaude medico = new ProfissionalDeSaude();
        medico.setId(1);
        medico.setNome("Dr. Pedro");
        medico.setEspecialidade("Cardiologia");
        medico.setCrm(123456);

        // Criando consulta
        Consulta consulta = new Consulta();
        consulta.setId(1);
        consulta.setDiagnostico("Check-up");
        consulta.setTipoConsulta("Rotina");
        consulta.setDataConsulta(new Date());
        consulta.setValor(200);
        consulta.setProfissionalDeSaude(medico);

        // Associando consulta ao titular
        titular.addConsulta(consulta);

        // Criando fatura
        Fatura fatura = new Fatura();
        fatura.setId(1);
        fatura.setNumeroFatura(1001);
        fatura.setDataEmissao(new Date());
        fatura.setDataFechamento(new Date());
        fatura.setPercentualMulta(2.0);
        fatura.setPercentualJuros(0.1);
        fatura.setStatusPagamento(false);

        contrato.setFatura(fatura);

        // Exibindo informações básicas
        System.out.println("Plano: " + plano.getNome());
        System.out.println("Titular: " + titular.getNome());
        System.out.println("Dependente: " + dependente.getNome());
        System.out.println("Consulta realizada com: " + consulta.getProfissionalDeSaude().getNome());
    }
}
