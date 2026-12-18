/*
 * AULA 17 - Interfaces e classes abstratas
 * Exercício prático 9: criar a interface Identificavel com o método identificar().
 *
 * Enunciado resumido: uma interface é um CONTRATO de comportamento. Ela diz
 * O QUE a classe precisa saber fazer, mas não COMO. Produto e Cliente são
 * coisas bem diferentes (não faz sentido um herdar do outro), mas os dois
 * podem assumir o mesmo compromisso: saber se identificar.
 *
 * Detalhes: métodos de interface são públicos e abstratos por padrão, por
 * isso não escrevemos corpo nem precisamos repetir public abstract.
 * Interface não tem construtor nem atributos de instância.
 */
public interface Identificavel {

    // Quem implementar esta interface é obrigado a criar este método.
    String identificar();
}
