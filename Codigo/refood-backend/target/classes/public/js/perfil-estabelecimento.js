const BASE_URL = "http://localhost:4567";

// ==========================
// INIT
// ==========================

document.addEventListener(
    "DOMContentLoaded",
    () => {

        carregarPerfil();

        carregarOfertas();
    }
);

// ==========================
// CARREGAR PERFIL
// ==========================

function carregarPerfil() {

    try {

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

            console.log(
                "Estabelecimento não encontrado"
            );

            return;
        }

        // =========================
        // NOME
        // =========================

        document.getElementById(
            "nomeLoja"
        ).textContent =
            estabelecimento.nome
            || "Minha Loja";

        // =========================
        // DESCRIÇÃO
        // =========================

        document.getElementById(
            "descricaoLoja"
        ).textContent =
            estabelecimento.descricao
            || "Sem descrição";

        // =========================
        // HORÁRIO
        // =========================

        let horarioTexto =
            "Horário não informado";

        if (
            estabelecimento.horarioComeco &&
            estabelecimento.horarioFim
        ) {

            horarioTexto =
                `${estabelecimento.horarioComeco} às ${estabelecimento.horarioFim}`;
        }

        document.getElementById(
            "horarioLoja"
        ).textContent =
            horarioTexto;

        // =========================
        // FOTO
        // =========================

        document.getElementById(
            "fotoLoja"
        ).src =

            estabelecimento.foto

            ? `${BASE_URL}/imagens/${estabelecimento.foto}`

            : "logo.png";

    } catch (erro) {

        console.error(
            "Erro ao carregar perfil:",
            erro
        );
    }
}

// ==========================
// CARREGAR OFERTAS
// ==========================

async function carregarOfertas() {

    try {

        const estabelecimento =
            JSON.parse(
                localStorage.getItem(
                    "estabelecimentoLogado"
                )
            );

        if (!estabelecimento) {
            return;
        }

        const response =
            await fetch(
                `${BASE_URL}/oferta`
            );

        if (!response.ok) {

            throw new Error(
                "Erro ao carregar ofertas"
            );
        }

        const todasOfertas =
            await response.json();

        console.log(
            "OFERTAS BANCO:",
            todasOfertas
        );

        // filtra só as ofertas do estabelecimento
       const hoje = new Date();

const ofertas =
    todasOfertas.filter(oferta => {

        // estabelecimento correto
        if (
            oferta.fornecedor_id !=
            estabelecimento.id
        ) {
            return false;
        }

        // validade
        const validade =
            new Date(oferta.validade);

        return validade >= hoje;
    });

        console.log(
            "OFERTAS FILTRADAS:",
            ofertas
        );

        const lista =
            document.getElementById(
                "listaOfertas"
            );

        if (!lista) {
            return;
        }

        if (!ofertas.length) {

            lista.innerHTML = `

                <div class="offer-card">

                    <div class="offer-content">

                        <h3>
                            Nenhuma oferta cadastrada
                        </h3>

                    </div>

                </div>

            `;

            return;
        }

       lista.innerHTML =
    ofertas.map(oferta => {

        const precoBase =
            Number(
                oferta.preco_base || 0
            );

        const precoPromo =
            Number(
                oferta.preco_promocional || 0
            );

        return `

            <div
                class="offer-card"
                onclick="abrirModalOferta(${oferta.id})"
            >

                <img
                    src="${
                        oferta.foto
                        ? `${BASE_URL}/imagens/${oferta.foto}`
                        : "logo.png"
                    }"
                    class="offer-image"
                >

                <div class="offer-content">

                    <h3>
                        ${oferta.nome}
                    </h3>

                    <p class="descricao">
                        ${oferta.descricao || ""}
                    </p>

                    <div class="precos">

                        <div class="preco-antigo">

                            R$ ${precoBase.toFixed(2)}

                        </div>

                        <div class="preco-promo">

                            ${
                                precoPromo === 0
                                ? "GRÁTIS"
                                : "R$ " + precoPromo.toFixed(2)
                            }

                        </div>

                    </div>

                </div>

            </div>

        `;
    }).join("");

    } catch (erro) {

        console.error(
            "Erro ao carregar ofertas:",
            erro
        );
    }
}

function abrirModalOferta(id) {

    const estabelecimento =
        JSON.parse(
            localStorage.getItem(
                "estabelecimentoLogado"
            )
        );

    fetch(`${BASE_URL}/oferta`)
        .then(res => res.json())
        .then(ofertas => {

            const oferta =
                ofertas.find(o => o.id == id);

            if (!oferta) {
                return;
            }

            let produtosHTML = "";

            if (
                oferta.produtos &&
                oferta.produtos.length > 0
            ) {

                produtosHTML += `
                    <h3>Produtos</h3>
                `;

                oferta.produtos.forEach(produto => {

                    produtosHTML += `

                        <div
                            style="
                                display:flex;
                                gap:10px;
                                align-items:center;
                                margin-bottom:10px;
                            "
                        >

                            <img
                                src="${
                                    produto.foto
                                    ? `${BASE_URL}/imagens/${produto.foto}`
                                    : "logo.png"
                                }"
                                width="60"
                                height="60"
                                style="
                                    object-fit:cover;
                                    border-radius:10px;
                                "
                            >

                            <strong>
                                ${produto.nome}
                            </strong>

                        </div>
                    `;
                });
            }

            document.getElementById(
                "modalOferta"
            ).innerHTML = `

                <div class="modal-overlay">

                    <div class="modal-content">

                        <button
                            onclick="fecharModal()"
                            class="close-btn"
                        >
                            X
                        </button>

                        <img
                            src="${
                                oferta.foto
                                ? `${BASE_URL}/imagens/${oferta.foto}`
                                : "logo.png"
                            }"
                            class="modal-img"
                        >

                        <h2>
                            ${oferta.nome}
                        </h2>

                        <p>
                            ${oferta.descricao || ""}
                        </p>

                        <p>
                            <strong>Categoria:</strong>
                            ${oferta.tipo || "-"}
                        </p>

                        <p>
                            <strong>Preço Base:</strong>
                            R$ ${Number(
                                oferta.preco_base || 0
                            ).toFixed(2)}
                        </p>

                        <p>
                            <strong>Preço Promocional:</strong>

                            ${
                                Number(
                                    oferta.preco_promocional
                                ) === 0

                                ? "GRÁTIS"

                                : "R$ " +
                                  Number(
                                    oferta.preco_promocional
                                  ).toFixed(2)
                            }
                        </p>

                        <p>
                            <strong>Quantidade:</strong>
                            ${oferta.quantidade || 0}
                        </p>

                        <p>
                            <strong>Validade:</strong>
                            ${oferta.validade || "-"}
                        </p>

                        ${produtosHTML}

                    </div>

                </div>
            `;
        });
}

function fecharModal() {

    document.getElementById(
        "modalOferta"
    ).innerHTML = "";
}

// ==========================
// LOGOUT
// ==========================

function logout() {

    localStorage.removeItem(
        "estabelecimentoLogado"
    );

    window.location.href =
        "loginestabelecimento.html";
}