
console.log("editarEmpresa.js carregado");

const estabelecimento =
    JSON.parse(
        localStorage.getItem(
            "estabelecimentoLogado"
        )
    );

console.log(
    "ESTABELECIMENTO:",
    estabelecimento
);

if (!estabelecimento) {

    alert("Faça login!");

    window.location.href =
        "loginEstabelecimento.html";
}

// =========================
// PREENCHER CAMPOS
// =========================

document.getElementById("nome").value =
    estabelecimento.nome || "";

document.getElementById("cnpj").value =
    estabelecimento.cnpj || "";

document.getElementById("telefone").value =
    estabelecimento.telefone || "";

document.getElementById("email").value =
    estabelecimento.email || "";

document.getElementById("senha").value = "";

document.getElementById("endereco").value =
    estabelecimento.endereco || "";

document.getElementById("descricao").value =
    estabelecimento.descricao || "";

document.getElementById("horarioComeco").value =
    estabelecimento.horarioComeco || "";

document.getElementById("horarioFim").value =
    estabelecimento.horarioFim || "";


// =========================
// EXIBIR FOTO ATUAL
// =========================

const preview =
    document.getElementById(
        "preview"
    );

if (
    estabelecimento.foto &&
    estabelecimento.foto.trim() !== ""
) {

    preview.src =
        "http://localhost:4567/imagens/"
        + estabelecimento.foto;

    preview.style.display =
        "block";
}

// =========================
// PREVIEW NOVA FOTO
// =========================

function previewFoto(event) {

    const arquivo =
        event.target.files[0];

    if (arquivo) {

        preview.src =
            URL.createObjectURL(
                arquivo
            );

        preview.style.display =
            "block";
    }
}

// =========================
// SALVAR ALTERAÇÕES
// =========================

function salvar() {

    const formData =
        new FormData();

    formData.append(
        "nome",
        document.getElementById(
            "nome"
        ).value
    );

    formData.append(
        "cnpj",
        document.getElementById(
            "cnpj"
        ).value
    );

    formData.append(
        "telefone",
        document.getElementById(
            "telefone"
        ).value
    );

    formData.append(
        "email",
        document.getElementById(
            "email"
        ).value
    );

const senha =
document.getElementById(
"senha"
).value.trim();

if (senha !== "") {

formData.append(
"senha",
senha
);

}

    formData.append(
        "endereco",
        document.getElementById(
            "endereco"
        ).value
    );

    formData.append(
        "descricao",
        document.getElementById(
            "descricao"
        ).value
    );

    formData.append(
        "horarioComeco",
        document.getElementById(
            "horarioComeco"
        ).value
    );

    formData.append(
        "horarioFim",
        document.getElementById(
            "horarioFim"
        ).value
    );

    // foto atual

    formData.append(
        "fotoAtual",
        estabelecimento.foto || ""
    );

    // nova foto

    const arquivoFoto =
        document.getElementById(
            "foto"
        ).files[0];

    if (arquivoFoto) {

        formData.append(
            "foto",
            arquivoFoto
        );
    }

    fetch(
        `http://localhost:4567/estabelecimentos/${estabelecimento.id}`,
        {
            method: "PUT",
            body: formData
        }
    )

    .then(res => {

        if (!res.ok) {

            throw new Error(
                "Erro ao atualizar."
            );
        }

        return res.text();
    })

    .then(() => {

        alert(
            "Perfil atualizado!"
        );

        // atualiza localStorage

        estabelecimento.nome =
            document.getElementById(
                "nome"
            ).value;

        estabelecimento.cnpj =
            document.getElementById(
                "cnpj"
            ).value;

        estabelecimento.telefone =
            document.getElementById(
                "telefone"
            ).value;

        estabelecimento.email =
            document.getElementById(
                "email"
            ).value;

        estabelecimento.senha =
            document.getElementById(
                "senha"
            ).value;

        estabelecimento.endereco =
            document.getElementById(
                "endereco"
            ).value;

        estabelecimento.descricao =
            document.getElementById(
                "descricao"
            ).value;

        estabelecimento.horarioComeco =
            document.getElementById(
                "horarioComeco"
            ).value;

        estabelecimento.horarioFim =
            document.getElementById(
                "horarioFim"
            ).value;

        localStorage.setItem(
            "estabelecimentoLogado",
            JSON.stringify(estabelecimento)
        );

        window.location.href =
            "perfil-estabelecimento.html";
    })

    .catch(err => {

        console.error(err);

        alert(err.message);
    });
}


