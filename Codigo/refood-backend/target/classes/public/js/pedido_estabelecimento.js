const BASE_URL = "http://localhost:4567";

let pedidos = [];
let filtroAtual = "TODOS";

// ==========================
// INIT
// ==========================
document.addEventListener(
    "DOMContentLoaded",
    carregarPedidos
);

// ==========================
// CARREGAR PEDIDOS
// ==========================
async function carregarPedidos() {

    try {

        const estabelecimento =
            JSON.parse(
                localStorage.getItem("estabelecimentoLogado")
            );

        if (!estabelecimento) {

            alert("Faça login");

            window.location.href =
                "loginEstabelecimento.html";

            return;
        }

const response =
    await fetch(
        `${BASE_URL}/fornecedor/${estabelecimento.id}/pedidos`
    );

        if (!response.ok) {

            throw new Error(
                "Erro ao carregar pedidos"
            );
        }

        pedidos = await response.json();

        console.log("PEDIDOS API:", pedidos);

        const agora = new Date();

        pedidos = pedidos.filter(pedido => {

            console.log("VALIDANDO:", pedido);

            // cancelado nunca aparece
            if (pedido.status === "CANCELADO") {
                return false;
            }

            // retirado aparece sempre
            if (pedido.status === "RETIRADO") {
                return true;
            }

            // somente pendentes
            if (pedido.status !== "PENDENTE") {
                return false;
            }

            const dataHoraPedido =
                new Date(
                    `${pedido.data}T${pedido.horario}`
                );

            console.log(
                "DATA PEDIDO:",
                dataHoraPedido
            );

            const limite =
                new Date(dataHoraPedido);

            limite.setHours(
                limite.getHours()
                + Number(pedido.horarioLimite || 0)
            );

            // horário fim da oferta
            if (pedido.horarioFim) {

                const [hf, mf] =
                    pedido.horarioFim.split(":");

                const fechamento =
                    new Date(dataHoraPedido);

                fechamento.setHours(Number(hf));
                fechamento.setMinutes(Number(mf));
                fechamento.setSeconds(0);

                if (limite > fechamento) {

                    limite.setTime(
                        fechamento.getTime()
                    );
                }
            }

            console.log("LIMITE:", limite);

            console.log("AGORA:", agora);

            // expirado
            if (agora > limite) {

                console.log("EXPIRADO");

                return false;
            }

            console.log("PEDIDO VÁLIDO");

            return true;
        });

        console.log(
            "PEDIDOS VÁLIDOS:",
            pedidos
        );

        atualizarContadores();

        renderizarPedidos();

    } catch (erro) {

        console.error(erro);

        alert(
            "Erro ao carregar pedidos"
        );
    }
}
// ==========================
// CONTADORES
// ==========================
function atualizarContadores() {

    document.getElementById(
        "contadorPedidos"
    ).textContent =
        pedidos.length;

    document.getElementById(
        "contadorPendentes"
    ).textContent =
        pedidos.filter(
            p => p.status === "PENDENTE"
        ).length;
}

// ==========================
// FILTRO
// ==========================
function filtrarStatus(status) {

    filtroAtual = status;

    document
        .querySelectorAll(".chip")
        .forEach(btn =>
            btn.classList.remove("active")
        );

    document
        .querySelector(
            `[data-status="${status}"]`
        )
        .classList.add("active");

    renderizarPedidos();
}

// ==========================
// IMAGEM
// ==========================
function caminhoImagem(nome) {

    if (!nome || nome === "null") {

        return `${BASE_URL}/imagens/logo.png`;
    }

    return `${BASE_URL}/imagens/${nome}`;
}

// ==========================
// HORÁRIO
// ==========================
function formatarHorario(pedido) {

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

    return retirada
        .toTimeString()
        .substring(0,5);
}

// ==========================
// MOSTRAR CAMPO CÓDIGO
// ==========================
function mostrarCampoCodigo(idPedido) {

    const area =
        document.getElementById(
            `area-codigo-${idPedido}`
        );

    if (area.style.display === "flex") {

        area.style.display = "none";
    }

    else {

        area.style.display = "flex";
    }
}

// ==========================
// RENDER
// ==========================
function renderizarPedidos() {

    const lista =
        document.getElementById(
            "listaPedidos"
        );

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
        filtrados.map(pedido => `

        <div
            class="pedido-card"
            onclick="abrirModalPedido(${pedido.id})"
        >

            <div class="pedido-topo">

                <div class="fornecedor-info">

                    <h3>
                        Pedido #${pedido.id}
                    </h3>

                    <span class="status ${pedido.status.toLowerCase()}">
                        ${pedido.status}
                    </span>

                </div>

            </div>

            <div class="pedido-oferta">

                <img
                    src="${caminhoImagem(
                        pedido.ofertaFoto
                    )}"
                    class="produto-img"
                >

            </div>

            <div class="pedido-resumo">

                <p>
                    <strong>
                        ${pedido.produtoNome}
                    </strong>
                </p>

                <p>
                    Cliente:
                    ${pedido.usuarioNome || "Não informado"}
                </p>

                <p>
                    Quantidade:
                    ${pedido.quantidade}
                </p>

                <p>
                    R$ ${pedido.valor.toFixed(2)}
                </p>

                <p>
                    Retirada:
                    ${formatarHorario(pedido)}
                </p>

            </div>

        </div>

    `).join("");
}

// ==========================
// MODAL PEDIDO
// ==========================
function abrirModalPedido(idPedido){

const pedido =
pedidos.find(p => p.id === idPedido);

if(!pedido) return;

const modal =
document.createElement("div");

modal.id = "modalPedido";

modal.className =
"modal-overlay";

modal.innerHTML=`

<div class="pedido-modal">

<button
class="modal-close"
onclick="fecharModalPedido()"
>
×
</button>

<img
src="${caminhoImagem(
pedido.ofertaFoto || pedido.produtoFoto
)}"
class="modal-img"
>

<div class="modal-content">

<h2>
Pedido #${pedido.id}
</h2>

<span class="status ${pedido.status.toLowerCase()}">
${pedido.status}
</span>

<div class="modal-info">

<div>
<label>Cliente</label>
<p>${pedido.usuarioNome || "-"}</p>
</div>

<div>
<label>Email</label>
<p>${pedido.usuarioEmail || "-"}</p>
</div>

<div>
<label>Produto</label>
<p>${pedido.produtoNome}</p>
</div>

<div>
<label>Quantidade</label>
<p>${pedido.quantidade}</p>
</div>

<div>
<label>Valor</label>
<p>R$ ${pedido.valor.toFixed(2)}</p>
</div>

<div>
<label>Retirada</label>
<p>${formatarHorario(pedido)}</p>
</div>

</div>

${
pedido.status==="PENDENTE"
?
`
<div class="codigo-box">

<label>
Digite o código informado pelo cliente
</label>

<input
id="codigo-${pedido.id}"
placeholder="Ex: 123456"
>

<button
onclick="validarCodigo(${pedido.id})"
>
Confirmar retirada
</button>

</div>
`
:
""
}

</div>

</div>
`;

document.body.appendChild(modal);

}
// ==========================
// FECHAR MODAL
// ==========================
function fecharModalPedido() {

    const modal =
        document.getElementById(
            "modalPedido"
        );

    if (modal) {
        modal.remove();
    }
}

// ==========================
// VALIDAR CÓDIGO
// ==========================
async function validarCodigo(idPedido) {

    const pedido =
        pedidos.find(
            p => p.id === idPedido
        );

    if (!pedido) {

        alert("Pedido não encontrado");
        return;
    }

    const codigoDigitado =
        document.getElementById(
            `codigo-${pedido.id}`
        ).value.trim();

    if (!codigoDigitado) {

        alert("Digite o código");
        return;
    }

    if (
        String(codigoDigitado)
        !==
        String(pedido.codigo)
    ) {

        alert("Código incorreto");
        return;
    }

    try {

        const response =
        await fetch(
            `${BASE_URL}/pedidos/${pedido.id}/retirar`,
            {
                method: "PUT",

                headers: {
                    "Content-Type":
                    "application/json"
                }
            }
        );

        if (!response.ok) {

            throw new Error(
                "Erro ao atualizar pedido"
            );
        }

        alert(
            "Pedido retirado com sucesso!"
        );

        carregarPedidos();

    } catch (erro) {

        console.error(erro);

        alert(
            "Erro ao confirmar retirada"
        );
    }
}