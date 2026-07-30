let estabelecimentoPerfil = null;
let ofertasPerfil = [];
let categoriaPerfilSelecionada = "";

function pegarIdEstabelecimentoDaUrl() {
    const parametros = new URLSearchParams(window.location.search);
    return parametros.get("id");
}

async function inicializarPerfilPublicoEstabelecimento() {
    const id = pegarIdEstabelecimentoDaUrl();

    if (!id) {
        mostrarErro("Estabelecimento não informado.");
        return;
    }

    await carregarDadosEstabelecimento(id);
    await carregarOfertasDoEstabelecimento(id);
}

async function carregarDadosEstabelecimento(id) {
    try {
        const resposta = await fetch("http://localhost:4567/estabelecimentos/" + id);

        if (!resposta.ok) {
            throw new Error("Estabelecimento não encontrado.");
        }

        estabelecimentoPerfil = await resposta.json();
        console.log(estabelecimentoPerfil);
        preencherDadosEstabelecimento(estabelecimentoPerfil);
        await carregarMedia(id);

    } catch (erro) {
        console.log(erro);
        mostrarErro("Não foi possível carregar os dados do estabelecimento.");
    }
}

async function carregarOfertasDoEstabelecimento(id) {
    try {
        const resposta = await fetch("http://localhost:4567/oferta");

        if (!resposta.ok) {
            throw new Error("Erro ao buscar ofertas.");
        }

        const dados = await resposta.json();

        const hoje = new Date();

hoje.setHours(
0,
0,
0,
0
);

ofertasPerfil =
dados.filter(oferta => {

const fornecedorOk =
Number(
oferta.fornecedor_id
) === Number(id);

const statusOk =
String(
oferta.status || ""
)
.toUpperCase() ===
"ATIVA";

let validadeOk =
true;

if(
oferta.validade
){

const validade =
new Date(
oferta.validade
);

validade.setHours(
23,
59,
59,
999
);

validadeOk =
validade >= hoje;

}

return (
fornecedorOk &&
statusOk &&
validadeOk
);

});

        renderizarOfertasPerfil();

    } catch (erro) {
        console.log(erro);
        document.getElementById("listaOfertasPerfil").innerHTML = `
            <div class="empty-state">
                <h3>Erro ao carregar ofertas.</h3>
            </div>
        `;
    }
}

function preencherDadosEstabelecimento(estabelecimento) {
console.log(estabelecimento);
    document.getElementById("nomeEstabelecimento").innerText =
        estabelecimento.nome || "Estabelecimento";

    document.getElementById("descricaoEstabelecimento").innerText =
        estabelecimento.descricao || "Este estabelecimento ainda não adicionou uma descrição.";

    document.getElementById("enderecoEstabelecimento").innerText =
        estabelecimento.endereco || "Não informado";

    document.getElementById("telefoneEstabelecimento").innerText =
        estabelecimento.telefone || "Não informado";

    document.getElementById("emailEstabelecimento").innerText =
        estabelecimento.email || "Não informado";

    const horarioComeco =
    formatarHorario(estabelecimento.horarioComeco);

const horarioFim =
    formatarHorario(estabelecimento.horarioFim);

    document.getElementById("horarioEstabelecimento").innerText =
        horarioComeco && horarioFim
            ? `${horarioComeco} às ${horarioFim}`
            : "Não informado";

    document.getElementById("fotoEstabelecimento").src =
        montarCaminhoImagem(estabelecimento.foto, "logo.png");
}

function selecionarCategoriaPerfil(categoria, botao) {
    categoriaPerfilSelecionada = categoria;

    document
        .querySelectorAll("#filtrosCategoriaPerfil .chip")
        .forEach(chip => chip.classList.remove("active"));

    botao.classList.add("active");
    renderizarOfertasPerfil();
}

function renderizarOfertasPerfil() {
    const container = document.getElementById("listaOfertasPerfil");
    const total = document.getElementById("totalOfertasPerfil");
    const busca = (document.getElementById("buscaOfertaPerfil").value || "").toLowerCase();

    let lista = [...ofertasPerfil];

    if (categoriaPerfilSelecionada) {
        lista = lista.filter(oferta => oferta.tipo === categoriaPerfilSelecionada);
    }

    if (busca) {
        lista = lista.filter(oferta =>
            (oferta.nome || "").toLowerCase().includes(busca) ||
            (oferta.descricao || "").toLowerCase().includes(busca) ||
            (oferta.tipo || "").toLowerCase().includes(busca)
        );
    }

    total.innerText = `${lista.length} oferta${lista.length === 1 ? "" : "s"}`;
    container.innerHTML = "";

    if (lista.length === 0) {
        container.innerHTML = `
            <div class="empty-state perfil-empty">
                <h3>Nenhuma oferta encontrada</h3>
                <p>Esse estabelecimento ainda não possui oferta nessa categoria.</p>
            </div>
        `;
        return;
    }

    lista.forEach(oferta => {

        const precoBase = Number(oferta.preco_base || 0);
        const precoPromo = Number(oferta.preco_promocional || 0);
        const desconto = precoBase > 0
            ? Math.round(((precoBase - precoPromo) / precoBase) * 100)
            : 0;

        const fotoOferta = montarCaminhoImagem(oferta.foto, "logo.png");

        container.innerHTML += `
            <article class="offer-card perfil-offer-card">

                <img src="${fotoOferta}" class="offer-image" alt="Foto da oferta">

                <div class="offer-content">
                    <span class="offer-category">${oferta.tipo || "Sem categoria"}</span>

                    <h3>${oferta.nome || "Oferta"}</h3>

                    <p class="descricao">
                        ${oferta.descricao || "Sem descrição"}
                    </p>

                    <div class="price-row price-row-compact">
                        <div>
                            <span class="old-price">R$ ${precoBase.toFixed(2)}</span>
                            <strong class="new-price">
                                ${precoPromo === 0 ? "GRÁTIS" : "R$ " + precoPromo.toFixed(2)}
                            </strong>
                        </div>

                        <span class="discount-badge ${precoPromo === 0 ? "free" : ""}">
                            ${precoPromo === 0 ? "Grátis" : desconto + "% OFF"}
                        </span>
                    </div>

                    <div class="perfil-oferta-meta">
                        <span>Quantidade: ${oferta.quantidade || 0}</span>
                        <span>Validade: ${oferta.validade || "-"}</span>
                    </div>

                    <!-- BOTÃO NOVO -->
                    <button class="btn-detalhes"
                        onclick='abrirModalPerfil(${JSON.stringify(oferta)})'>
                        Ver detalhes
                    </button>

                </div>
            </article>
        `;
    });
}

function montarCaminhoImagem(nomeImagem, imagemPadrao) {
    if (
        nomeImagem &&
        nomeImagem !== "null" &&
        String(nomeImagem).trim() !== ""
    ) {
        return "http://localhost:4567/imagens/" + nomeImagem;
    }

    return imagemPadrao;
}

function formatarHorario(horario) {
    if (!horario) {
        return "";
    }

    return String(horario).substring(0, 5);
}

function mostrarErro(mensagem) {
    document.getElementById("nomeEstabelecimento").innerText = "Ops...";
    document.getElementById("descricaoEstabelecimento").innerText = mensagem;
    document.getElementById("listaOfertasPerfil").innerHTML = `
        <div class="empty-state perfil-empty">
            <h3>${mensagem}</h3>
            <button class="chip active" onclick="window.location.href='ofertas.html'">
                Voltar para ofertas
            </button>
        </div>
    `;
}

function abrirModalPerfil(oferta) {

    const modal =
        document.getElementById("modalOfertaPerfil");

    const detalhes =
        document.getElementById("detalhesOfertaPerfil");

    const precoBase =
        Number(oferta.preco_base || 0);

    const precoPromo =
        Number(oferta.preco_promocional || 0);

    const desconto =
        precoBase > 0
        ? Math.round(
            ((precoBase - precoPromo)
            / precoBase) * 100
        )
        : 0;

    const fotoOferta =
        montarCaminhoImagem(
            oferta.foto,
            "logo.png"
        );

    detalhes.innerHTML = `

    <div style="
        background:white;
        border-radius:35px;
        overflow:hidden;
        box-shadow:0 25px 80px rgba(0,0,0,.25);
        font-family:Poppins,sans-serif;
    ">

        <div style="
            position:relative;
            height:320px;
        ">

            <img
                src="${fotoOferta}"
                alt="${oferta.nome}"
                style="
                    width:100%;
                    height:100%;
                    object-fit:cover;
                "
            >

            <div style="
                position:absolute;
                inset:0;
                background:
                linear-gradient(
                    to top,
                    rgba(0,0,0,.82),
                    rgba(0,0,0,.15)
                );
                display:flex;
                flex-direction:column;
                justify-content:flex-end;
                padding:30px;
            ">

                <span style="
                    background:
                    rgba(255,255,255,.15);
                    width:max-content;
                    padding:10px 18px;
                    border-radius:999px;
                    color:white;
                    margin-bottom:12px;
                    backdrop-filter:blur(8px);
                    font-weight:600;
                ">
                    ${oferta.tipo || "Oferta"}
                </span>

                <h2 style="
                    color:white;
                    font-size:38px;
                    margin:0;
                ">
                    ${oferta.nome || "Oferta"}
                </h2>

            </div>
        </div>

        <div style="padding:35px;">

            <p style="
                color:#666;
                line-height:1.8;
                margin-bottom:28px;
            ">
                ${oferta.descricao ||
                "Sem descrição disponível"}
            </p>

            <div style="
                display:grid;
                grid-template-columns:
                repeat(auto-fit,minmax(150px,1fr));
                gap:15px;
                margin-bottom:30px;
            ">

                <div style="
                    background:#f8faf8;
                    border-radius:20px;
                    padding:20px;
                    text-align:center;
                ">
                    <span style="
                        display:block;
                        color:#777;
                        margin-bottom:8px;
                    ">
                        Quantidade
                    </span>

                    <strong style="
                        color:#2e7d32;
                        font-size:20px;
                    ">
                        ${oferta.quantidade || 0}
                    </strong>
                </div>

                <div style="
                    background:#f8faf8;
                    border-radius:20px;
                    padding:20px;
                    text-align:center;
                ">
                    <span style="
                        display:block;
                        color:#777;
                        margin-bottom:8px;
                    ">
                        Validade
                    </span>

                    <strong>
                        ${oferta.validade || "-"}
                    </strong>
                </div>

                <div style="
                    background:#f8faf8;
                    border-radius:20px;
                    padding:20px;
                    text-align:center;
                ">
                    <span style="
                        display:block;
                        color:#777;
                        margin-bottom:8px;
                    ">
                        Desconto
                    </span>

                    <strong style="
                        color:#2e7d32;
                    ">
                        ${
                            precoPromo === 0
                            ? "GRÁTIS"
                            : desconto + "% OFF"
                        }
                    </strong>
                </div>

            </div>

            <div style="
                background:#eefcf0;
                border-radius:25px;
                padding:24px;
                display:flex;
                justify-content:center;
                align-items:center;
                gap:14px;
                margin-bottom:28px;
            ">

                ${
                    precoBase > precoPromo
                    ? `
                    <span style="
                        text-decoration:line-through;
                        color:#999;
                        font-size:18px;
                    ">
                        R$ ${precoBase.toFixed(2)}
                    </span>
                    `
                    : ""
                }

                <span style="
                    color:#2e7d32;
                    font-size:38px;
                    font-weight:800;
                ">
                    ${
                        precoPromo === 0
                        ? "GRÁTIS"
                        : "R$ " +
                        precoPromo.toFixed(2)
                    }
                </span>

            </div>

          <div class="food-input-area">

    <label>
        Quantidade para reservar
    </label>

    <div class="quantidade-wrap">

        <button
            class="qtd-btn"
            onclick="alterarQuantidade(-1)"
        >
            −
        </button>

        <input
            type="number"
            id="qtdReservaPerfil"
            min="1"
            max="${oferta.quantidade}"
            value="1"
            readonly
        >

        <button
            class="qtd-btn"
            onclick="alterarQuantidade(1)"
        >
            +
        </button>

    </div>

</div>

<button
    class="food-btn"
    onclick="fazerReservaPerfil(${oferta.id})"
>
    Fazer Reserva 🍽️
</button>

        </div>
    </div>
    `;

    modal.classList.remove("hidden");
}
function fecharModalPerfil() {
    document.getElementById("modalOfertaPerfil").classList.add("hidden");
}


function atualizarFotoUsuarioHeader() {

    const usuario =
        JSON.parse(
            localStorage.getItem("usuarioLogado")
        );

    console.log("USUARIO:", usuario);

    const img =
        document.getElementById(
            "fotoUsuarioHeader"
        );

    if (!img) return;

    const FOTO_PADRAO =
        "http://localhost:4567/imagens/user-avatar.jpg";

    if (
        !usuario ||
        !usuario.foto ||
        usuario.foto === "null" ||
        usuario.foto.trim() === ""
    ) {

        img.src = FOTO_PADRAO;
        return;
    }

    const caminho =
        "http://localhost:4567/imagens/" +
        usuario.foto;

    console.log("CAMINHO FOTO:", caminho);

    img.src = caminho;

    img.onerror = function () {

        console.log(
            "Erro ao carregar foto"
        );

        this.src = FOTO_PADRAO;
    };
}

async function inicializarPerfilPublicoEstabelecimento() {

    const id = pegarIdEstabelecimentoDaUrl();

    if (!id) {
        mostrarErro("Estabelecimento não informado.");
        return;
    }

    await carregarDadosEstabelecimento(id);
    await carregarOfertasDoEstabelecimento(id);

    atualizarFotoUsuario();
}

function alterarQuantidade(valor) {

    const input =
        document.getElementById(
            "qtdReservaPerfil"
        );

    if (!input) return;

    const min =
        Number(input.min);

    const max =
        Number(input.max);

    let atual =
        Number(input.value);

    atual += valor;

    if (atual < min) {
        atual = min;
    }

    if (atual > max) {
        atual = max;
    }

    input.value = atual;
}

function atualizarFotoUsuario() {

    const usuario =
        JSON.parse(localStorage.getItem("usuario"));

    const img =
        document.getElementById("fotoUsuarioHeader");

    if (!img) return;

    const foto =
        usuario?.foto ||
        usuario?.arquivoFotoUsuario;

    const FOTO_PADRAO =
        "http://localhost:4567/imagens/user-avatar.jpg";

    if (
        !foto ||
        foto === "null" ||
        foto.trim() === ""
    ) {

        img.src = FOTO_PADRAO;
        return;
    }

    img.src =
        foto.startsWith("http")
            ? foto
            : `http://localhost:4567/imagens/${foto}`;

    img.onerror = function () {

        console.log("Imagem não encontrada");

        this.src = FOTO_PADRAO;
    };
}

async function carregarMedia(id){

try{

const response =
await fetch(
`http://localhost:4567/avaliacao/media/${id}`
);

const dados =
await response.json();

document
.getElementById(
"mediaEstabelecimento"
)
.innerHTML =
dados.media > 0
?
`⭐ ${Number(
dados.media
).toFixed(1)}/5`
:
"Sem avaliações";

}catch(e){

console.log(e);

document
.getElementById(
"mediaEstabelecimento"
)
.innerHTML =
"Sem avaliações";

}

}