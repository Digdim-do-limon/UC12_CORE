/*
 * AULA 17 - Interfaces e classes abstratas
 * Atividade integradora 14.1 e desafio intermediário: contrato de comprovante.
 *
 * Enunciado resumido: a TechStore precisa emitir comprovantes de venda e de
 * serviço. Os dados e os fluxos são diferentes, mas os dois precisam gerar
 * uma descrição para o comprovante. Em vez de forçar uma classe-base comum
 * artificial, definimos só o compromisso: gerarDescricao().
 *
 * Responsabilidade do contrato: garantir que existe uma descrição textual.
 * Responsabilidade de cada classe concreta: guardar seus dados e montar a
 * descrição do seu jeito. Quem imprime o relatório depende só desta
 * interface, não das classes concretas.
 */
public interface Comprovante {

    String gerarDescricao();
}
