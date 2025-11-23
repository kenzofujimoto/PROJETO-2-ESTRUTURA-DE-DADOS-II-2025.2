import pandas as pd
import random
from itertools import product

def generate_unique_names(n: int) -> list[str]:
    # AQUI você pode aumentar essas listas se quiser mais combinações
    first_names = [
        "Liam", "Noah", "Oliver", "Elijah", "James", "William", "Benjamin",
        "Lucas", "Henry", "Alexander", "Mason", "Michael", "Ethan", "Daniel",
        "Jacob", "Logan", "Jackson", "Levi", "Sebastian", "Mateo", "Jack",
        "Owen", "Theodore", "Aiden", "Samuel", "Joseph", "John", "David",
        "Wyatt", "Matthew", "Luke", "Asher", "Carter", "Julian", "Grayson",
        "Leo", "Jayden", "Gabriel", "Isaac", "Lincoln", "Anthony", "Hudson",
        "Dylan", "Ezra", "Thomas", "Charles", "Christopher", "Jaxon",
        "Maverick", "Josiah", "Isaiah", "Andrew", "Elias", "Joshua", "Nathan",
        "Caleb", "Ryan", "Adrian", "Miles", "Eli", "Nolan", "Christian",
        "Aaron", "Cameron", "Ezekiel", "Colton", "Luca", "Landon", "Hunter",
        "Jonathan", "Santiago", "Axel", "Easton", "Cooper", "Jeremiah",
        "Angel", "Roman", "Connor", "Jameson", "Robert", "Greyson", "Jordan",
        "Ian", "Carson", "Jaxson", "Leonardo", "Nicholas", "Dominic", "Austin",
        "Everett", "Brooks", "Xavier", "Kai", "Jose"
    ]

    last_names = [
        "Smith", "Johnson", "Williams", "Brown", "Jones", "Garcia", "Miller",
        "Davis", "Rodriguez", "Martinez", "Hernandez", "Lopez", "Gonzalez",
        "Wilson", "Anderson", "Thomas", "Taylor", "Moore", "Jackson", "Martin",
        "Lee", "Perez", "Thompson", "White", "Harris", "Sanchez", "Clark",
        "Ramirez", "Lewis", "Robinson", "Walker", "Young", "Allen", "King",
        "Wright", "Scott", "Torres", "Nguyen", "Hill", "Flores", "Green",
        "Adams", "Nelson", "Baker", "Hall", "Rivera", "Campbell", "Mitchell",
        "Carter", "Roberts", "Gomez", "Phillips", "Evans", "Turner", "Diaz",
        "Parker", "Cruz", "Edwards", "Collins", "Reyes", "Stewart", "Morris",
        "Morales", "Murphy", "Cook", "Rogers", "Gutierrez", "Ortiz",
        "Morgan", "Cooper", "Peterson", "Bailey", "Reed", "Kelly", "Howard",
        "Ramos", "Kim", "Cox", "Ward", "Richardson", "Watson", "Brooks",
        "Chavez", "Wood", "James", "Bennett", "Gray", "Mendoza", "Ruiz",
        "Hughes", "Price", "Alvarez", "Castillo"
    ]

    # Quantidade total de combinações possíveis
    total_combos = len(first_names) * len(last_names)
    if n > total_combos:
        raise ValueError(
            f"Impossivel gerar {n} nomes unicos com as listas atuais. "
            f"Maximo possivel: {total_combos}. Aumente as listas."
        )

    # Gera todas as combinacoes e embaralha
    all_combos = [f"{fn} {ln}" for fn, ln in product(first_names, last_names)]
    random.shuffle(all_combos)

    # Pega apenas os n primeiros nomes
    return all_combos[:n]


def main():
    input_file = "StudentPerformanceFactors.csv"          # <-- ajuste o nome/ caminho
    output_file = "estudantes.csv"     # <-- arquivo de saída

    df = pd.read_csv(input_file)
    n = len(df)
    print(f"Numero de linhas no dataset: {n}")

    # Gera nomes unicos
    unique_names = generate_unique_names(n)

    # Cria coluna id sequencial a partir de 1
    df.insert(0, "id", range(1, n + 1))
    # Cria coluna name logo depois do id
    df.insert(1, "name", unique_names)

    # Salva o novo dataset
    df.to_csv(output_file, index=False)
    print(f"Arquivo salvo em: {output_file}")


if __name__ == "__main__":
    main()
