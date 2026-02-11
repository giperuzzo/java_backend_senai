package Heranca;

public class Exemplo01 {

	public static void main(String[] args) {
		
		Aluno a = new Aluno();
		Professor prof = new Professor();
		
		a.setNome("Valentina");
		a.setIdade(20);
		a.setCurso("Odonto");
		a.aniversario();
		
		prof.setNome("Lucas");
		prof.setIdade(30);
		prof.setDisciplina("Dados");
		prof.setSalario(3000);
		prof.aniversario();
		prof.aumento(2000);
			
		
		System.out.println("Dados da aluna: ");
		System.out.println("Nome: " +a.getNome() + "Idade:" +a.getIdade());
		System.out.println("Curso: " +a.getCurso());
		System.out.println("Dados do Professor");
		System.out.println("Nome: " +prof.getNome()+"\nIdade:" +prof.getIdade());
		System.out.println("Disciplina: "+prof.getDisciplina());
		System.out.println("Salario: " +prof.getSalario());
		

	}

}
