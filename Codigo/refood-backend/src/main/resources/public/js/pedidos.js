const BASE_URL = "http://localhost:4567";

let pedidos = [];
let filtroAtual = "TODOS";

// ==========================
// CARREGAR PEDIDOS
// ==========================
async function carregarPedidos() {

    try {

        const usuario =
            JSON.parse(localStorage.getItem("usuario"));

        if (!usuario) {

            alert("Faça login.");

            window.location.href =
                "loginUsuario.html";

            return;
        }

        const response =
            await fetch(
                `${BASE_URL}/usuario/${usuario.id}/pedidos`
            );

        if (!response.ok) {
            throw new Error("Erro ao carregar pedidos");
        }

        pedidos = await response.json();

// verifica quais já foram avaliados
for (const pedido of pedidos) {

    pedido.avaliado =
        await pedidoJaAvaliado(
            pedido.id
        );

}

        const agora = new Date();

        pedidos = pedidos.filter(pedido => {

            // histórico
            if (pedido.status === "RETIRADO") {
                return true;
            }

            // verificar prazo da reserva
            if (pedido.status === "PENDENTE") {

                const dataHoraReserva = new Date(
                    `${pedido.data}T${pedido.horario}`
                );

                // limite calculado pela oferta
                const limite = new Date(dataHoraReserva);

                limite.setHours(
                    limite.getHours() +
                    Number(pedido.horarioLimite || 0)
                );

                // horário de fechamento do estabelecimento
                if (pedido.horarioFim) {

                    const [hf, mf] =
                        pedido.horarioFim.split(":");

                    const fechamento =
                        new Date(dataHoraReserva);

                    fechamento.setHours(Number(hf));
                    fechamento.setMinutes(Number(mf));
                    fechamento.setSeconds(0);

                    // usa o menor dos dois horários
                    if (limite > fechamento) {
                        limite.setTime(
                            fechamento.getTime()
                        );
                    }
                }

                return agora <= limite;
            }

            return false;
        });

        console.log(pedidos);

        atualizarContadores();
        renderizarPedidos();

    } catch (error) {

        console.error("Erro:", error);
    }
}

// ==========================
// CONTADORES
// ==========================
function atualizarContadores() {

    document.getElementById("contadorPedidos").textContent =
        pedidos.length;

    document.getElementById("contadorAtivos").textContent =
        pedidos.filter(
            p => p.status === "PENDENTE"
        ).length;
}

// ==========================
// FILTRO
// ==========================
function filtrarStatus(status) {

    filtroAtual = status;

    document.querySelectorAll(".chip")
        .forEach(btn =>
            btn.classList.remove("active")
        );

    document
        .querySelector(`[data-status="${status}"]`)
        .classList.add("active");

    renderizarPedidos();
}

// ==========================
// HORÁRIO
// ==========================
function formatarHorarioReserva(pedido) {

    if (!pedido.horario) {
        return "Horário indisponível";
    }

    const [h, m] =
        pedido.horario.split(":");

    const retirada =
        new Date();

    retirada.setHours(Number(h));
    retirada.setMinutes(Number(m));
    retirada.setSeconds(0);

    retirada.setHours(
        retirada.getHours() +
        Number(pedido.horarioLimite || 0)
    );

    if (pedido.horarioFim) {

        const [hf, mf] =
            pedido.horarioFim.split(":");

        const fechamento =
            new Date();

        fechamento.setHours(Number(hf));
        fechamento.setMinutes(Number(mf));
        fechamento.setSeconds(0);

        if (retirada > fechamento) {
            retirada.setTime(
                fechamento.getTime()
            );
        }
    }

    return `Retirar até ${
        retirada
            .toTimeString()
            .substring(0,5)
    }`;
}

// ==========================
// STATUS
// ==========================
function traduzirStatus(status) {

    return {
        PENDENTE: "Pendente",
        ENTREGUE: "Entregue",
        CANCELADO: "Cancelado",
        RETIRADO: "Retirado"
    }[status] || status;
}

// ==========================
// ABRIR FORNECEDOR
// ==========================
function abrirFornecedor(idFornecedor, event) {

    event.stopPropagation();

    window.location.href =
        `perfil-publico-estabelecimento.html?id=${idFornecedor}`;
}

// ==========================
// IMAGEM
// ==========================
function caminhoImagem(nome) {

    if (
        !nome ||
        nome === "null" ||
        nome.trim() === ""
    ) {

        return `${BASE_URL}/imagens/user-avatar.jpg`;
    }

    return `${BASE_URL}/imagens/${nome}`;
}

// ==========================
// RENDERIZAR PEDIDOS
// ==========================
function renderizarPedidos() {

const lista =
    document.getElementById("listaPedidos");

const filtrados =
    filtroAtual === "TODOS"
        ? pedidos
        : pedidos.filter(
            p => p.status === filtroAtual
        );

if (!filtrados.length) {

    lista.innerHTML = `
        <div class="pedido-card">
            Nenhum pedido encontrado
        </div>
    `;

    return;
}

lista.innerHTML =
    filtrados.map(pedido => {

        const horarioInfo =
            formatarHorarioReserva(pedido);

        return `

            <div class="pedido-card"
                 onclick="mostrarDetalhes(${pedido.id})">

                <div class="pedido-topo">

                    <img
                        src="${caminhoImagem(pedido.fotoFornecedor)}"
                        class="fornecedor-avatar"
                        alt="${pedido.fornecedorNome}"
                        onclick="abrirFornecedor(${pedido.fornecedorId}, event)"
                    >

                    <div class="fornecedor-info">

                        <h3>
                            ${pedido.fornecedorNome || "Fornecedor"}
                        </h3>

                        <span class="status ${pedido.status.toLowerCase()}">
                            ${traduzirStatus(pedido.status)}
                        </span>

                    </div>

                </div>

                <div class="pedido-oferta">

                    <img
                        src="${caminhoImagem(pedido.ofertaFoto)}"
                        class="produto-img"
                        alt="${pedido.ofertaNome}"
                    >

                </div>

                <div class="pedido-resumo">

                    <p>
                        <strong>
                            ${pedido.ofertaNome || "Oferta"}
                        </strong>
                    </p>

                    <p>
                        R$ ${Number(pedido.valor).toFixed(2)}
                    </p>

                    <p>
                        Reservado às:
                        ${pedido.horario.substring(0,5)}
                    </p>

                    <p>
                        Prazo:
                        ${pedido.horarioLimite}h
                    </p>

                    <p>
                        ${horarioInfo}
                    </p>

                </div>

                ${
                   pedido.status === "RETIRADO"
&&
!pedido.avaliado
?
`
<div
class="bloco-avaliacao"
onclick="event.stopPropagation()"
>

<button
class="btn-avaliar"
onclick="
event.stopPropagation();
mostrarEstrelas(
${pedido.id},
${pedido.fornecedorId},
this
)
"
>

Avaliar pedido

</button>

</div>
`
:
pedido.status === "RETIRADO"
&&
pedido.avaliado
?
`
<div class="pedido-avaliado">

✓ Pedido avaliado

</div>
`
:
""
                }

            </div>
        `;

    }).join("");

}
async function mostrarEstrelas(
pedidoId,
fornecedorId,
botao
){

if(
await pedidoJaAvaliado(
pedidoId
)
){

alert(
"Você já avaliou este pedido."
);

botao.disabled =
true;

botao.innerHTML =
"Pedido avaliado";

return;

}

botao.outerHTML = `

<div class="avaliacao-estrelas">

<span onclick="avaliarPedido(${pedidoId},${fornecedorId},1)">
★
</span>

<span onclick="avaliarPedido(${pedidoId},${fornecedorId},2)">
★
</span>

<span onclick="avaliarPedido(${pedidoId},${fornecedorId},3)">
★
</span>

<span onclick="avaliarPedido(${pedidoId},${fornecedorId},4)">
★
</span>

<span onclick="avaliarPedido(${pedidoId},${fornecedorId},5)">
★
</span>

</div>

`;

}

async function pedidoJaAvaliado(
pedidoId
){

try{

const response =
await fetch(
`${BASE_URL}/avaliacao/pedido/${pedidoId}`
);

const dados =
await response.json();

return dados.avaliado;

}catch{

return false;

}

}



async function avaliarPedido(
pedidoId,
fornecedorId,
nota
){

const usuario =
JSON.parse(
localStorage.getItem("usuario")
);

try{

const response =
await fetch(
`${BASE_URL}/avaliacao`,
{

method:"POST",

headers:{
"Content-Type":
"application/json"
},

body:JSON.stringify({

usuario_id:
usuario.id,

fornecedor_id:
fornecedorId,

pedido_id:
pedidoId,

nota:
nota,

comentario:null

})

}

);

const dados =
await response.json();

alert(
dados.msg ||
dados.erro
);

location.reload();

}catch(e){

console.log(e);

alert(
"Erro ao avaliar"
);

}

}


// ==========================
// DETALHES
// ==========================
function mostrarDetalhes(id) {

    const pedido = pedidos.find(p => p.id === id);

    if (!pedido) return;

    const modal = document.createElement("div");

    modal.className = "modal-overlay";

    // PRODUTOS
    let produtosHTML = "";

    if (
        pedido.produtos &&
        pedido.produtos.length > 0
    ) {

        produtosHTML += `
            <div class="produtos-oferta">
                <h3>Produtos da oferta</h3>
        `;

        pedido.produtos.forEach(produto => {

            produtosHTML += `

                <div class="produto-item">

                    <img
                        src="${caminhoImagem(produto.foto)}"
                        class="produto-item-img"
                    >

                    <div>

                        <strong>
                            ${produto.nome}
                        </strong>

                    </div>

                </div>
            `;
        });

        produtosHTML += `
            </div>
        `;
    }

    modal.innerHTML = `

        <div class="modal">

            <div class="modal-header">

                <h3>
                    Pedido #${pedido.id}
                </h3>

                <button
                    class="modal-close"
                    onclick="this.closest('.modal-overlay').remove()"
                >
                    ×
                </button>

            </div>

           <span class="modal-status ${pedido.status.toLowerCase()}">
    ${traduzirStatus(pedido.status)}
</span>

<div class="modal-body">


<div class="empresa-header-modal">

    <img
        src="${caminhoImagem(pedido.fotoFornecedor)}"
        class="empresa-foto-modal"
    >

    <div class="empresa-texto">

        <span>Fornecedor</span>

        <strong>
            ${pedido.fornecedorNome || "Fornecedor"}
        </strong>

    </div>

</div>


<div class="oferta-destaque-modal">

    <img
        src="${caminhoImagem(pedido.ofertaFoto)}"
        class="modal-img"
    >

    <h2>
        ${pedido.ofertaNome || "Oferta"}
    </h2>

</div>

                <p>
                    <span>Quantidade</span>
                    <strong>${pedido.quantidade}</strong>
                </p>

                <p>
                    <span>Valor</span>
                    <strong>
                        R$ ${Number(pedido.valor).toFixed(2)}
                    </strong>
                </p>

                <p>
                    <span>Código</span>
                    <strong>${pedido.codigo}</strong>
                </p>

                <p>
                    <span>Reservado às</span>
                    <strong>
                        ${pedido.horario.substring(0,5)}
                    </strong>
                </p>

                <p>
                    <span>Prazo</span>
                    <strong>
                        ${pedido.horarioLimite}h
                    </strong>
                </p>

                <p>
                    <span>Retirada</span>
                    <strong>
                        ${formatarHorarioReserva(pedido)}
                    </strong>
                </p>

                ${produtosHTML}

            </div>

            <div class="modal-footer">

                ${
                    pedido.status === "PENDENTE"
                    ? `
                        <button onclick="cancelarPedido(${pedido.id})">
                            Cancelar Pedido
                        </button>
                    `
                    : ""
                }

                <button onclick="this.closest('.modal-overlay').remove()">
                    Fechar
                </button>

            </div>

        </div>
    `;

    document.body.appendChild(modal);
}



// ==========================
// INIT
// ==========================
document.addEventListener(
    "DOMContentLoaded",
    carregarPedidos
);

// ==========================
// CANCELAR PEDIDO
// ==========================
async function cancelarPedido(id) {

    if (!confirm("Deseja cancelar este pedido?")) {
        return;
    }

    try {

        const response =
            await fetch(
                `${BASE_URL}/pedido/${id}/cancelar`,
                {
                    method: "PUT"
                }
            );

        const dados =
            await response.json();

        alert(dados.msg || dados.erro);

        location.reload();

    } catch (erro) {

        console.error(erro);

        alert("Erro ao cancelar pedido.");
    }
}

