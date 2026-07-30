console.log("editar.js carregado");

// =========================
// CARREGAR USUÁRIO
// =========================
const usuario = JSON.parse(localStorage.getItem("usuario"));

if (!usuario) {
  alert("Você precisa fazer login!");
  window.location.href = "login.html";
}

// =========================
// PREENCHER CAMPOS
// =========================
document.getElementById("nome").value = usuario.nome || "";
document.getElementById("email").value = usuario.email || "";
document.getElementById("senha").value = "";
document.getElementById("telefone").value = usuario.telefone || "";
document.getElementById("endereco").value = usuario.endereco || "";

// =========================
// EXIBIR FOTO ATUAL
// =========================
const preview = document.getElementById("preview");

if (usuario.foto && usuario.foto.trim() !== "") {
  preview.src = "http://localhost:4567/imagens/" + usuario.foto;
  preview.style.display = "block";
}

// =========================
// PREVIEW DA NOVA FOTO
// =========================
function previewFoto(event) {
  const arquivo = event.target.files[0];
  if (arquivo) {
    preview.src = URL.createObjectURL(arquivo);
    preview.style.display = "block";
  }
}

// =========================
// SALVAR ALTERAÇÕES
// =========================
function salvar() {

  const formData = new FormData();

  formData.append("nome", document.getElementById("nome").value);
  formData.append("email", document.getElementById("email").value);
 const senha =
document.getElementById("senha").value;

if (senha.trim() !== "") {
    formData.append(
        "senha",
        senha
    );
}
  formData.append("telefone", document.getElementById("telefone").value);
  formData.append("endereco", document.getElementById("endereco").value);

  // envia a foto atual caso não seja alterada
  formData.append("fotoAtual", usuario.foto);

  const arquivoFoto = document.getElementById("foto").files[0];
  if (arquivoFoto) {
    formData.append("foto", arquivoFoto);
  }

  fetch(`http://localhost:4567/usuarios/${usuario.id}`, {
    method: "PUT",
    body: formData // ⚠️ NÃO definir headers
  })
  .then(res => {
    if (!res.ok) throw new Error("Erro ao atualizar usuário");
    return res.text();
  })
  .then(() => {
    alert("Perfil atualizado com sucesso!");

    // atualiza localStorage (foto será atualizada no reload do perfil)
    usuario.nome = document.getElementById("nome").value;
    usuario.email = document.getElementById("email").value;
    usuario.telefone = document.getElementById("telefone").value;
    usuario.endereco = document.getElementById("endereco").value;

    localStorage.setItem("usuario", JSON.stringify(usuario));

    window.location.href = "perfilUsuario.html";
  })
  .catch(err => {
    console.error(err);
    alert(err.message);
  });
}

// =========================
// VOLTAR
// =========================
function voltar() {
  window.location.href = "perfilUsuario.html";
}