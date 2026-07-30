// perfilusuario.js COMPLETO CORRIGIDO

const usuario = JSON.parse(localStorage.getItem("usuario"));

if (!usuario) {
  alert("Você precisa fazer login!");
  window.location.href = "login.html";
} else {

  // =========================
  // PREENCHER DADOS
  // =========================
  document.getElementById("nome").innerText = usuario.nome;
  document.getElementById("email").innerText = "Email: " + usuario.email;

  // =========================
  // FOTO
  // =========================
  if (usuario.foto && usuario.foto.trim() !== "") {

    const nomeFoto = usuario.foto.trim();

    document.getElementById("foto").src =
      "http://localhost:4567/imagens/" + encodeURIComponent(nomeFoto);

    console.log(
      "Foto carregada:",
      "http://localhost:4567/imagens/" + encodeURIComponent(nomeFoto)
    );

  } else {

    document.getElementById("foto").src =
      "http://localhost:4567/imagens/user-avatar.jpg";
  }
}

// =========================
// EDITAR PERFIL
// =========================
function editar() {
  window.location.href = "editarperfilusuario.html";
}

// =========================
// LOGOUT
// =========================
function logout() {
  localStorage.removeItem("usuario");
  window.location.href = "login.html";
}