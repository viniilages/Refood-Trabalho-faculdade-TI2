function navegar(pagina) {

    console.log(
        "Navegando para: " + pagina
    );

    window.location.href = pagina;
}

function paginaofc() {
    navegar("ofertas.html");
}

function login() {
    navegar("login.html");
}

function escolherUsuario() {
    navegar("cadastro.html");
}

function escolherEstabelecimento() {
    navegar("estabelecimento.html");
}

function Cadastrar() {
    navegar("ofertas.html");
}

function concluirPerfil() {
    navegar("produto.html");
}

function finalizarProduto() {

    alert(
        "Produto cadastrado com sucesso!"
    );

    navegar("escolha.html");
}

function comprarAgora() {
    navegar("escolha.html");
}

function Vitrine() {
    navegar("ofertas.html");
}

function CadastroOferta() {
    navegar("cadastro-oferta.html");
}

function login2() {
    navegar("loginestabelecimento.html");
}

function limparErros() {

    document
        .querySelectorAll(".erro")
        .forEach(erro => {

            erro.innerText = "";
        });
}

function mostrarErro(id, mensagem) {

    document
        .getElementById(id)
        .innerText = mensagem;
}

function irParaFinalizarPerfil() {

    limparErros();

    const nome =
        document
            .getElementById("nome")
            .value
            .trim();

    const cnpj =
        document
            .getElementById("cnpj")
            .value
            .trim();

    const telefone =
        document
            .getElementById("telefone")
            .value
            .trim();

    const email =
        document
            .getElementById("email")
            .value
            .trim();

    const senha =
        document
            .getElementById("senha")
            .value
            .trim();

    const endereco =
        document
            .getElementById("endereco")
            .value
            .trim();

    let valido = true;

    if (nome === "") {

        mostrarErro(
            "erro-nome",
            "Informe o nome"
        );

        valido = false;
    }

    if (cnpj === "") {

        mostrarErro(
            "erro-cnpj",
            "Informe o CNPJ"
        );

        valido = false;

    } else if (cnpj.length < 18) {

        mostrarErro(
            "erro-cnpj",
            "CNPJ incompleto"
        );

        valido = false;
    }

    if (telefone === "") {

        mostrarErro(
            "erro-telefone",
            "Informe o telefone"
        );

        valido = false;

    } else if (telefone.length < 15) {

        mostrarErro(
            "erro-telefone",
            "Telefone incompleto"
        );

        valido = false;
    }

    if (email === "") {

        mostrarErro(
            "erro-email",
            "Informe o email"
        );

        valido = false;
    }

    if (senha === "") {

        mostrarErro(
            "erro-senha",
            "Informe a senha"
        );

        valido = false;

    } else if (senha.length < 6) {

        mostrarErro(
            "erro-senha",
            "Senha deve ter no mínimo 6 caracteres"
        );

        valido = false;
    }

    if (endereco === "") {

        mostrarErro(
            "erro-endereco",
            "Informe o endereço"
        );

        valido = false;
    }

    if (!valido) {
        return;
    }

    const estabelecimento = {

        nome: nome,
        cnpj: cnpj,
        telefone: telefone,
        email: email,
        senha: senha,
        endereco: endereco
    };

    localStorage.setItem(
        "estabelecimentoTemp",
        JSON.stringify(estabelecimento)
    );

    window.location.href =
        "perfil.html";
}

function previewFoto(event) {

    const arquivo =
        event.target.files[0];

    if (!arquivo) {
        return;
    }

    const reader =
        new FileReader();

    const output =
        document.getElementById(
            "preview"
        );

    reader.onload = function () {

        output.src =
            reader.result;

        output.style.display =
            "block";
    };

    reader.readAsDataURL(
        arquivo
    );
}

async function buscarCoordenadas(endereco) {

    const resposta =
        await fetch(
            `https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(endereco)}`
        );

    const dados =
        await resposta.json();

    if (dados.length === 0) {
        throw new Error(
            "Endereço não encontrado"
        );
    }

    return {
        latitude: dados[0].lat,
        longitude: dados[0].lon
    };
}

async function cadastrarEstabelecimento() {

    const dadosSalvos =
        JSON.parse(
            localStorage.getItem(
                "estabelecimentoTemp"
            )
        );

    const horarioComeco =
        document.getElementById(
            "horarioComeco"
        ).value;

    const horarioFim =
        document.getElementById(
            "horarioFim"
        ).value;

    const descricao =
        document.getElementById(
            "descricao-loja"
        ).value;

    const fotoInput =
        document.getElementById(
            "foto-loja"
        );

    const foto =
        fotoInput.files[0];

   //ADICIONADO 
    const coordenadas =
    await buscarCoordenadas(
        dadosSalvos.endereco
    );

    const formData =
        new FormData();

    formData.append(
        "nome",
        dadosSalvos.nome
    );

    formData.append(
        "cnpj",
        dadosSalvos.cnpj
    );

    // ADICIONADO
    formData.append(
    "latitude",
    coordenadas.latitude
    );

    formData.append(
        "longitude",
        coordenadas.longitude
    );

    formData.append(
        "telefone",
        dadosSalvos.telefone
    );

    formData.append(
        "email",
        dadosSalvos.email
    );

    formData.append(
        "senha",
        dadosSalvos.senha
    );

    formData.append(
        "endereco",
        dadosSalvos.endereco
    );

    formData.append(
        "descricao",
        descricao
    );

    formData.append(
        "horarioComeco",
        horarioComeco
    );

    formData.append(
        "horarioFim",
        horarioFim
    );

    if (foto) {

        formData.append(
            "foto",
            foto
        );
    }

    try {

        const response =
            await fetch(
                "http://localhost:4567/estabelecimentos",
                {
                    method: "POST",
                    body: formData
                }
            );
            
        const mensagem =
            await response.text();

        if (!response.ok) {

            alert(mensagem);
            return;
        }

        alert(
            "Cadastro realizado com sucesso!"
        );

        localStorage.removeItem(
            "estabelecimentoTemp"
        );

        window.location.href =
            "loginEstabelecimento.html";

    } catch (erro) {

        console.log(erro);

        alert(
            "Erro ao conectar com servidor!"
        );
    }
}


async function inicial() {

    const email =
        document
            .getElementById("email")
            .value;

    const senha =
        document
            .getElementById("senha")
            .value;

    const formData =
        new FormData();

    formData.append(
        "email",
        email
    );

    formData.append(
        "senha",
        senha
    );

    try {

        const response =
            await fetch(
                "http://localhost:4567/estabelecimentos/login",
                {
                    method: "POST",
                    body: formData
                }
            );

        if (!response.ok) {

            const mensagem =
                await response.text();

            alert(mensagem);

            return;
        }

        const estabelecimento =
            await response.json();

        localStorage.setItem(
            "estabelecimentoLogado",
            JSON.stringify(estabelecimento)
        );

        alert(
            "Login realizado!"
        );

        window.location.href =
            "ofertasEmpresa.html";

    } catch (erro) {

        console.log(erro);

        alert(
            "Erro ao conectar com servidor!"
        );
    }
}
const campoCnpj =
    document.getElementById("cnpj");

if (campoCnpj) {

    campoCnpj.addEventListener(
        "input",
        function (e) {

            let valor =
                e.target.value.replace(
                    /\D/g,
                    ""
                );

            valor =
                valor.substring(0, 14);

            valor =
                valor.replace(
                    /^(\d{2})(\d)/,
                    "$1.$2"
                );

            valor =
                valor.replace(
                    /^(\d{2})\.(\d{3})(\d)/,
                    "$1.$2.$3"
                );

            valor =
                valor.replace(
                    /\.(\d{3})(\d)/,
                    ".$1/$2"
                );

            valor =
                valor.replace(
                    /(\d{4})(\d)/,
                    "$1-$2"
                );

            e.target.value = valor;
        }
    );
}

const campoTelefone =
    document.getElementById(
        "telefone"
    );

if (campoTelefone) {

    campoTelefone.addEventListener(
        "input",
        function (e) {

            let valor =
                e.target.value.replace(
                    /\D/g,
                    ""
                );

            valor =
                valor.substring(0, 11);

            valor =
                valor.replace(
                    /^(\d{2})(\d)/,
                    "($1) $2"
                );

            valor =
                valor.replace(
                    /(\d{5})(\d)/,
                    "$1-$2"
                );

            e.target.value = valor;
        }
    );
}