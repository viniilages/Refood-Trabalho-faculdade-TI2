let estabelecimento;

window.onload = async () => {

    estabelecimento =
        JSON.parse(
            localStorage.getItem(
                "estabelecimentoLogado"
            )
        );

    if (!estabelecimento) {

        alert(
            "Nenhum estabelecimento logado."
        );

        window.location.href =
            "loginestabelecimento.html";

        return;
    }

    await carregarDashboard();
};

async function carregarDashboard() {

    try {

        const fornecedorId =
            estabelecimento.id;

        const pedidosRes =
            await fetch(
                `http://localhost:4567/fornecedor/${fornecedorId}/pedidos`
            );

        if (!pedidosRes.ok) {
            throw new Error(
                "Erro ao buscar pedidos"
            );
        }

        const pedidos =
            await pedidosRes.json();

        const avaliacoesRes =
            await fetch(
                `http://localhost:4567/avaliacao/fornecedor/${fornecedorId}`
            );

        if (!avaliacoesRes.ok) {
            throw new Error(
                "Erro ao buscar avaliações"
            );
        }

        const avaliacoes =
            await avaliacoesRes.json();

        preencherCards(
            pedidos,
            avaliacoes
        );

        criarGraficoPedidos(
            pedidos
        );

        criarGraficoFaturamento(
            pedidos
        );

    } catch (e) {

        console.error(
            "Erro Dashboard:",
            e
        );

    }
}
function preencherCards(
    pedidos,
    avaliacoes
) {

    let faturamento = 0;

    pedidos.forEach(p => {

        if (p.status === "RETIRADO") {

            faturamento +=
                Number(p.valor);

        }
    });

    const media =
        avaliacoes.length > 0
        ?
        (
            avaliacoes.reduce(
                (s,a)=>s+a.nota,
                0
            )
            /
            avaliacoes.length
        ).toFixed(1)
        :
        "0";

    document.getElementById(
        "faturamento"
    ).innerText =
        "R$ " +
        faturamento.toFixed(2);

    document.getElementById(
        "totalPedidos"
    ).innerText =
        pedidos.length;

    document.getElementById(
        "notaMedia"
    ).innerText =
        media;

    document.getElementById(
        "totalAvaliacoes"
    ).innerText =
        avaliacoes.length;
}

function criarGraficoPedidos(
    pedidos
) {

    let retirados = 0;
    let pendentes = 0;
    let cancelados = 0;

    pedidos.forEach(p => {

        if (p.status === "RETIRADO")
            retirados++;

        else if (p.status === "PENDENTE")
            pendentes++;

        else if (p.status === "CANCELADO")
            cancelados++;
    });

    new Chart(
        document.getElementById(
            "graficoPedidos"
        ),
        {
            type: "doughnut",

            data: {

                labels: [
                    "Retirados",
                    "Pendentes",
                    "Cancelados"
                ],

                datasets: [{
                    data: [
                        retirados,
                        pendentes,
                        cancelados
                    ]
                }]
            }
        }
    );
}

function criarGraficoFaturamento(
    pedidos
) {

    let total = 0;

    pedidos.forEach(p => {

        if (p.status === "RETIRADO") {

            total +=
                Number(
                    p.valor
                );

        }
    });

    new Chart(
        document.getElementById(
            "graficoFaturamento"
        ),
        {
            type: "bar",

            data: {

                labels: [
                    "Faturamento"
                ],

                datasets: [{
                    label: "R$",
                    data: [total]
                }]
            }
        }
    );
}