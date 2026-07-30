
//adicionado
let usuarioLat = null;
let usuarioLon = null;
let filtroPrecoSelecionado = "todos";

function inicializarCadastroPage() {
    console.log("Página carregada");
}

function previewImagem(event, previewId) {

    const file = event.target.files[0];
    if (!file) return;

    const reader = new FileReader();

    reader.onload = function (e) {

        const preview = document.getElementById(previewId);
        preview.src = e.target.result;
        preview.style.display = "block";
    };

    reader.readAsDataURL(file);
}


async function filtrarProdutos() {

    const lista = document.getElementById("listaProdutos");
    if (!lista) return;

    try {

        const response = await fetch("http://localhost:4567/produtos");
        const produtos = await response.json();

        const busca = document
            .getElementById("buscaProduto")
            .value
            .toLowerCase();

        const filtrados = produtos.filter(p =>
            p.nome.toLowerCase().includes(busca)
        );

        lista.innerHTML = "";

        if (filtrados.length === 0) {
            lista.innerHTML = "<p>Nenhum produto encontrado.</p>";
            return;
        }

        filtrados.forEach(produto => {

            const imagem = produto.foto
                ? `http://localhost:4567/imagens/${produto.foto}`
                : "https://via.placeholder.com/120";

            const preco = produto.preco || produto.preco_base || 0;

            lista.innerHTML += `
                <div class="produto-card">

                    <img src="${imagem}" class="produto-imagem">

                    <div class="produto-info">

                        <h3>${produto.nome}</h3>
                        <p>${produto.descricao || ""}</p>

                        <label>
                            <input
                                type="radio"
                                name="produtoSelecionado"
                                value="${produto.id}"
                                data-preco="${preco}"
                            >
                            Selecionar produto
                        </label>

                    </div>

                </div>
            `;
        });

    } catch (erro) {
        console.log(erro);
        lista.innerHTML = "<p>Erro ao carregar produtos.</p>";
    }
}

/* ========================= */
/* SALVAR OFERTA */
/* ========================= */
async function salvarOfertaAlinhada() {

    const estabelecimento =
        JSON.parse(localStorage.getItem("estabelecimentoLogado"));

    if (!estabelecimento) {
        alert("Faça login como estabelecimento.");
        window.location.href = "loginEstabelecimento.html";
        return;
    }

    const produtoSelecionado =
        document.querySelector('input[name="produtoSelecionado"]:checked');

    if (!produtoSelecionado) {
        alert("Selecione um produto.");
        return;
    }

    const formData = new FormData();

    formData.append("produto_id", produtoSelecionado.value);
    formData.append("nome", document.getElementById("of_nome").value);
    formData.append("tipo", document.getElementById("of_tipo").value);
    formData.append("preco_base", produtoSelecionado.dataset.preco);
    formData.append("preco_promocional", document.getElementById("of_preco_final").value);
    formData.append("quantidade", document.getElementById("of_quantidade").value);
    formData.append("validade", document.getElementById("of_validade").value);
    formData.append("data_f", document.getElementById("of_data_fim").value);
    formData.append("horario_limite", document.getElementById("of_horario").value);
    formData.append("status", document.getElementById("of_status").value);
    formData.append("fornecedor_id", estabelecimento.id);

    const foto = document.getElementById("of_foto").files[0];
    if (foto) formData.append("foto", foto);

    try {

        const response = await fetch("http://localhost:4567/ofertas", {
            method: "POST",
            body: formData
        });

        const mensagem = await response.text();

        if (response.ok) {
            alert("Oferta cadastrada com sucesso!");
            window.location.href = "ofertasEmpresa.html";
        } else {
            alert(mensagem);
        }

    } catch (erro) {
        console.log(erro);
        alert("Erro ao cadastrar oferta.");
    }
}

/* ========================= */
/* MODAL PRODUTOS */
/* ========================= */
function abrirBuscaProdutos() {
    document.getElementById("modalProdutos").classList.remove("hidden");
    filtrarProdutos();
}

function fecharBuscaProdutos() {
    document.getElementById("modalProdutos").classList.add("hidden");
}

/* ========================= */
/* OFERTAS (USUÁRIO) */
/* ========================= */

let ofertas = [];
let categoriaSelecionada = "";

async function inicializarOfertasPage() {

    // ADICIONADO
    const usuario =
        JSON.parse(
            localStorage.getItem("usuario")
        );

    if (usuario) {

        usuarioLat =
            Number(
                usuario.latitude ||
                usuario.lat
            );

        usuarioLon =
            Number(
                usuario.longitude ||
                usuario.lon
            );

        console.log(
            "Latitude usuário:",
            usuarioLat
        );

        console.log(
            "Longitude usuário:",
            usuarioLon
        );
    }

    await carregarEmpresas();
    await carregarOfertas();

    atualizarFotoUsuario();
}

/* ========================= */
/* STATS */
/* ========================= */
function atualizarStats() {

    document.getElementById("statTotal").innerText = ofertas.length;

    document.getElementById("statGratis").innerText =
        ofertas.filter(o => Number(o.preco_promocional) === 0).length;

    document.getElementById("statDesconto").innerText =
        ofertas.filter(o => {
            const base = Number(o.preco_base || 0);
            const promo = Number(o.preco_promocional || 0);
            return base > 0 && ((base - promo) / base) >= 0.4;
        }).length;
}

/* ========================= */
/* CARREGAR OFERTAS */
/* ========================= */
async function carregarOfertas() {
    try {

        const res =
            await fetch("http://localhost:4567/oferta");

        const dados = await res.json();

        console.log(dados);
// ADICIONADO
const hoje = new Date();
hoje.setHours(0, 0, 0, 0);

ofertas = dados.filter(o => {

    if (o.status !== "ATIVA") {
        return false;
    }

    if (!o.validade) {
        return true;
    }

    const dataValidade = new Date(o.validade);
    dataValidade.setHours(0, 0, 0, 0);

    return dataValidade >= hoje;
});

        atualizarStats();
        renderizarOfertas();

    } catch (e) {
        console.log(
            "Erro ao carregar ofertas:",
            e
        );
    }
}

/* ========================= */
/* RENDER OFERTAS (COM FOTO) */
/* ========================= */
function renderizarOfertas() {

    const container =
        document.getElementById("categoriasOfertas");

    if (!container) return;


    const busca =
        document
            .getElementById("buscaOferta")
            .value
            .toLowerCase();


const filtroPreco = filtroPrecoSelecionado;



    // copia das ofertas
    let lista = [...ofertas];



    // =========================
    // CALCULAR DISTÂNCIA
    // =========================

    lista.forEach(o => {

        const empresa =
            empresas.find(
                e =>
                    Number(e.id) ===
                    Number(o.fornecedor_id)
            );


        if (
            empresa &&
            usuarioLat &&
            usuarioLon
        ) {


            o.distancia =
                calcularDistancia(
                    usuarioLat,
                    usuarioLon,
                    Number(empresa.latitude),
                    Number(empresa.longitude)
                );


        } else {

            o.distancia = 9999;

        }

    });



    // ordenar por proximidade

    lista.sort(
        (a,b)=>
            a.distancia - b.distancia
    );



    // =========================
    // BUSCA
    // =========================

    if(busca){

        lista =
            lista.filter(o =>

                (o.nome || "")
                .toLowerCase()
                .includes(busca)

                ||

                (o.tipo || "")
                .toLowerCase()
                .includes(busca)

            );

    }



    // =========================
    // FILTRO PREÇO
    // =========================

    lista =
        lista.filter(o=>{


            const preco =
                Number(
                    o.preco_promocional || 0
                );


            if(
                filtroPreco === "gratis"
            ){
                return preco === 0;
            }


            if(
                filtroPreco === "ate10"
            ){
                return preco <= 10;
            }


            if(
                filtroPreco === "ate20"
            ){
                return preco <= 20;
            }


            if(
                filtroPreco === "acima20"
            ){
                return preco > 20;
            }


            return true;

        });





    // =========================
    // SEPARAR POR CATEGORIA
    // =========================

    const categorias = {};



    lista.forEach(o=>{


        const categoria =
            o.tipo || "Outros";



        if(
            !categorias[categoria]
        ){

            categorias[categoria] = [];

        }



        categorias[categoria].push(o);


    });





    // =========================
    // RENDERIZAR
    // =========================

    container.innerHTML = "";



    if(lista.length === 0){

        container.innerHTML =
        `
        <p>
        Nenhuma oferta encontrada.
        </p>
        `;

        return;

    }





    Object.keys(categorias)
    .forEach(cat=>{


        container.innerHTML +=
        `

        <section class="categoria-section">


            <h2>
                ${cat}
            </h2>



            <div class="categoria-carousel">


                ${
                    categorias[cat]
                    .map(o =>
                        montarCardOferta(o)
                    )
                    .join("")
                }


            </div>


        </section>


        `;


    });


}
/* ========================= */
/* FILTRO CATEGORIA */
/* ========================= */
function selecionarCategoria(cat) {
    categoriaSelecionada = cat;
    renderizarOfertas();
}

let empresas = [];

async function carregarEmpresas() {
    try {
        const res =
            await fetch("http://localhost:4567/estabelecimentos");

        if (!res.ok) {
            throw new Error("Erro ao buscar empresas");
        }

        empresas = await res.json();
        console.log(empresas);

    } catch (erro) {
        console.log(erro);
        empresas = [];
    }
}
function scrollLeft() {
    document.getElementById("listaOfertas")
        .scrollBy({ left: -300, behavior: "smooth" });
}

function scrollRight() {
    document.getElementById("listaOfertas")
        .scrollBy({ left: 300, behavior: "smooth" });
}

function abrirModal(oferta) {

    const modal =
        document.getElementById("modalOferta");

    const detalhes =
        document.getElementById("detalhesOferta");

    const empresa = empresas.find(
        e => Number(e.id) === Number(oferta.fornecedor_id)
    );

    const fornecedorNome =
        empresa?.nome || "Fornecedor";

    const fotoEmpresa =
        empresa?.foto;

    const fornecedorFoto =
        fotoEmpresa &&
        fotoEmpresa !== "null" &&
        fotoEmpresa.trim() !== ""
            ? `http://localhost:4567/imagens/${fotoEmpresa}`
            : "user-avatar.jpg";

    const fotoOferta =
        oferta.foto &&
        oferta.foto !== "null"
            ? `http://localhost:4567/imagens/${oferta.foto}`
            : "semfoto.png";

    // =========================
    // PRODUTOS DA OFERTA
    // =========================
    let produtosHTML = "";

    if (
        oferta.produtos &&
        oferta.produtos.length > 0
    ) {

        produtosHTML =
            oferta.produtos.map(produto => {

                const fotoProduto =
                    produto.foto &&
                    produto.foto !== "null"
                        ? `http://localhost:4567/imagens/${produto.foto}`
                        : "semfoto.png";

                return `
                    <div class="produto-oferta-item">

                        <img
                            src="${fotoProduto}"
                            class="produto-oferta-foto"
                        >

                        <span class="produto-oferta-nome">
                            ${produto.nome}
                        </span>

                    </div>
                `;

            }).join("");

    } else {

        produtosHTML =
            "<p>Nenhum produto vinculado.</p>";
    }

    detalhes.innerHTML = `
        <div class="detalhe-oferta">

            <div class="empresa-header-modal">

                <img
                    src="${fornecedorFoto}"
                    class="empresa-foto-modal"
                >

                <span class="empresa-nome-modal">
                    ${fornecedorNome}
                </span>

            </div>

            <img
                src="${fotoOferta}"
                class="detalhe-img"
            >

            <h2>${oferta.nome}</h2>

            <p>
                <strong>Categoria:</strong>
                ${oferta.tipo}
            </p>

            <p>
                <strong>Preço base:</strong>
                R$ ${Number(oferta.preco_base).toFixed(2)}
            </p>

            <p>
                <strong>Preço promocional:</strong>
                R$ ${Number(oferta.preco_promocional).toFixed(2)}
            </p>

            <p>
                <strong>Quantidade disponível:</strong>
                ${oferta.quantidade}
            </p>

            <p>
                <strong>Validade:</strong>
                ${oferta.validade || "-"}
            </p>

            <p>
                <strong>Descrição:</strong>
                ${oferta.descricao || "Sem descrição"}
            </p>

            <!-- ========================= -->
            <!-- PRODUTOS -->
            <!-- ========================= -->

            <div class="produtos-oferta-box">

                <h3>
                    Produtos da oferta
                </h3>

                <div class="produtos-oferta-lista">
                    ${produtosHTML}
                </div>

            </div>

            <div class="reserva-box">

                <label>
                    Quantidade para reservar:
                </label>

                <input
                    type="number"
                    id="qtdReserva"
                    min="1"
                    max="${oferta.quantidade}"
                    value="1"
                >

            </div>

            <button
                class="btn-reserva"
                onclick="fazerReserva(${oferta.id}, ${oferta.quantidade})">

                Fazer Reserva

            </button>

        </div>
    `;

    modal.classList.remove("hidden");
}

function validarQuantidade(input, estoqueMax) {

    const erro = document.getElementById("erroQuantidade");
    const btn = document.getElementById("btnReserva");

    input.value = Math.floor(Number(input.value));

    const qtd = Number(input.value);

    if (qtd > estoqueMax) {
        erro.style.display = "block";
        btn.disabled = true;
        btn.style.opacity = "0.5";
    } else {
        erro.style.display = "none";
        btn.disabled = false;
        btn.style.opacity = "1";
    }
}


function fecharModal() {
    document
        .getElementById("modalOferta")
        .classList.add("hidden");
}

function atualizarFotoUsuario() {

  const usuario =
    JSON.parse(localStorage.getItem("usuario"));

    const img =
        document.querySelector(".user-bubble img");

console.log(usuario);
    if (!img) return;

    const foto =
        usuario?.foto ||
        usuario?.arquivoFotoUsuario;

    console.log("Usuário:", usuario);
    console.log("Foto:", foto);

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



async function fazerReserva(ofertaId, estoqueMax) {

    const usuarioRaw = localStorage.getItem("usuario");

    if (!usuarioRaw) {
        alert("Faça login para fazer uma reserva.");
        window.location.href = "loginUsuario.html";
        return;
    }

    const usuario = JSON.parse(usuarioRaw);

    const qtd = Math.floor(Number(document.getElementById("qtdReserva").value));

    if (!qtd || qtd < 1) {
        alert("Informe uma quantidade válida.");
        return;
    }

    if (qtd > estoqueMax) {
        alert("Quantidade insuficiente de produtos.");
        return;
    }

    const oferta = ofertas.find(
        o => Number(o.id) === Number(ofertaId)
    );

    if (!oferta) {
        alert("Oferta não encontrada.");
        return;
    }

    const empresa = empresas.find(
        e => Number(e.id) === Number(oferta.fornecedor_id)
    );

    if (empresa) {

        console.log("Empresa:", empresa);

        const horarioComeco =
            empresa.horarioComeco ||
            empresa.horario_comeco ||
            empresa.horarioInicio ||
            empresa.horario_inicio;

        const horarioFim =
            empresa.horarioFim ||
            empresa.horario_fim ||
            empresa.horarioTermino ||
            empresa.horario_termino;

        if (!horarioComeco || !horarioFim) {
            alert("Horário de funcionamento não configurado para este estabelecimento.");
            return;
        }

        const agora = new Date();

        const horarioAtual =
            agora.getHours() * 60 +
            agora.getMinutes();

        const [horaInicio, minutoInicio] =
            horarioComeco.toString().substring(0, 5).split(":");

        const [horaFimNum, minutoFim] =
            horarioFim.toString().substring(0, 5).split(":");

        const inicio =
            Number(horaInicio) * 60 +
            Number(minutoInicio);

        const fim =
            Number(horaFimNum) * 60 +
            Number(minutoFim);

        if (
            horarioAtual < inicio ||
            horarioAtual > fim
        ) {
            alert(
                `Este estabelecimento está fechado.\n\n` +
                `Horário de funcionamento: ${horarioComeco.toString().substring(0, 5)} às ${horarioFim.toString().substring(0, 5)}\n\n` +
                `Aguarde o estabelecimento abrir para realizar reservas.`
            );

            return;
        }
    }

    let ofertaProdutoId;

    try {

        const res =
            await fetch(`http://localhost:4567/oferta-produtos/${ofertaId}`);

        const texto =
            await res.text();

        const dados =
            JSON.parse(texto);

        if (!dados || dados.length === 0) {
            alert("Produto da oferta não encontrado.");
            return;
        }

        ofertaProdutoId = dados[0].id;

    } catch (erro) {

        console.log(
            "ERRO ao buscar oferta-produtos:",
            erro
        );

        alert("Erro ao buscar produto da oferta.");
        return;
    }

    const valorTotal =
        (
            Number(oferta.preco_promocional) * qtd
        ).toFixed(2);

    const codigo =
        Math.floor(
            100000 + Math.random() * 900000
        );

    const agora = new Date();

    const data = [
        agora.getFullYear(),
        String(agora.getMonth() + 1).padStart(2, "0"),
        String(agora.getDate()).padStart(2, "0")
    ].join("-");

    const horario = [
        String(agora.getHours()).padStart(2, "0"),
        String(agora.getMinutes()).padStart(2, "0"),
        String(agora.getSeconds()).padStart(2, "0")
    ].join(":");

    const body = {
        usuario_id: usuario.id,
        oferta_produto_id: ofertaProdutoId,
        quantidade: qtd,
        codigo: codigo,
        valor: valorTotal,
        status: "PENDENTE",
        data: data,
        horario: horario
    };

    try {

        const response =
            await fetch(
                "http://localhost:4567/pedidos",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify(body)
                }
            );

        if (response.ok) {

            alert(
                `Reserva feita com sucesso! Seu código: ${codigo}`
            );

            fecharModal();

        } else {

            const msg =
                await response.text();

            alert(
                "Erro ao fazer reserva: " + msg
            );
        }

    } catch (erro) {

        console.log(erro);

        alert(
            "Erro de conexão ao fazer reserva."
        );
    }
}

//ADICIONADO
function calcularDistancia(
    lat1,
    lon1,
    lat2,
    lon2
) {

    const R = 6371;

    const dLat =
        (lat2 - lat1) * Math.PI / 180;

    const dLon =
        (lon2 - lon1) * Math.PI / 180;

    const a =
        Math.sin(dLat / 2) *
        Math.sin(dLat / 2)
        +
        Math.cos(lat1 * Math.PI / 180)
        *
        Math.cos(lat2 * Math.PI / 180)
        *
        Math.sin(dLon / 2)
        *
        Math.sin(dLon / 2);

    const c =
        2 * Math.atan2(
            Math.sqrt(a),
            Math.sqrt(1 - a)
        );

    return R * c;
}

function montarCardOferta(o){

    const empresa = empresas.find(
        e => Number(e.id) === Number(o.fornecedor_id)
    );


    const nomeEmpresa =
        empresa?.nome || "Estabelecimento";


    const fotoEmpresa =
        empresa?.foto &&
        empresa.foto !== "null"
        ?
        `http://localhost:4567/imagens/${empresa.foto}`
        :
        "user-avatar.jpg";



    const fotoOferta =
        o.foto
        ?
        `http://localhost:4567/imagens/${o.foto}`
        :
        "semfoto.png";



    const precoBase =
        Number(o.preco_base || 0).toFixed(2);


    const precoPromo =
        Number(o.preco_promocional || 0).toFixed(2);



    // verificar horário
    let aberto = true;


    if(empresa){

        const inicio =
        empresa.horarioComeco ||
        empresa.horario_comeco;

        const fim =
        empresa.horarioFim ||
        empresa.horario_fim;


        if(inicio && fim){

            const agora = new Date();

            const minutos =
            agora.getHours()*60 +
            agora.getMinutes();


            const [hi,mi] =
            inicio.substring(0,5).split(":");


            const [hf,mf] =
            fim.substring(0,5).split(":");


            const inicioMin =
            Number(hi)*60+Number(mi);


            const fimMin =
            Number(hf)*60+Number(mf);


            aberto =
            minutos >= inicioMin &&
            minutos <= fimMin;

        }

    }



return `


<div class="offer-card">



<div class="empresa-header">


<img 
src="${fotoEmpresa}"
class="empresa-foto"
onclick="abrirPerfilEstabelecimento(${empresa.id})">

<div class="empresa-info">


<div class="empresa-topo">


<span class="empresa-nome">
${nomeEmpresa}
</span>



<span class="badge-status ${aberto ? "aberto":"fechado"}">

${aberto ? "Aberto":"Fechado"}

</span>


</div>


</div>


</div>





<img 
src="${fotoOferta}"
class="offer-image">





<div class="offer-content">


<h3>
${o.nome}
</h3>



<p class="descricao">
${o.descricao || "Sem descrição"}
</p>



<div class="precos">


<span class="preco-base">

R$ ${precoBase}

</span>



<span class="preco-promo">

R$ ${precoPromo}

</span>


</div>





<div class="info-extra">


<span>
Validade: ${o.validade || "Não informado"}
</span>



<span>
${o.distancia ? o.distancia.toFixed(1)+" km de distância" : "--"}
</span>


</div>



</div>





<button onclick='abrirModal(${JSON.stringify(o)})'>

Ver detalhes

</button>



</div>


`;

}
function filtrarPreco(valor, botao){

    filtroPrecoSelecionado = valor;


    document
    .querySelectorAll(".filtro-preco")
    .forEach(btn=>{
        btn.classList.remove("ativo");
    });


    botao.classList.add("ativo");


    renderizarOfertas();

}

function abrirPerfilEstabelecimento(id){

    if(!id){
        console.log("Estabelecimento não encontrado");
        return;
    }


    window.location.href =
    `perfil-publico-estabelecimento.html?id=${id}`;

}