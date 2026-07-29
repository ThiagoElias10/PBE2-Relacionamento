# Estudo de caso
<img width="1920" height="1080" alt="recanto_suave" src="https://github.com/user-attachments/assets/f83fa404-6ed7-4107-a838-3f4f0c3a525f" />

## Com base no case
- Criar um diagrama de entidade e relacionamento para as tabelas que você jugar necessárias
- Criar classes usando annotations JPA
- Registrar a linha de raciocínio na criação das tabelas no readme

## Linha de raciocínio da criação das tabelas
A criação das tabelas foi feita pensando na organização das informações de uma pousada.
A tabela Hospede foi criada para armazenar os dados dos clientes.
A tabela Reserva registra as hospedagens realizadas, relacionando o hóspede ao quarto escolhido.
A tabela Quarto representa os quartos disponíveis na pousada.
A tabela TipoQuarto organiza as categorias de quartos e seus valores.

Relacionamentos:
- Um hóspede pode realizar várias reservas.
- Um quarto pode possuir várias reservas.
- Um tipo de quarto pode possuir vários quartos cadastrados.
  
Essa estrutura facilita o controle das reservas e mantém os dados organizados.
