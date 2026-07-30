function cadastrar() {

  navigator.geolocation.getCurrentPosition((posicao) => {

    const formData = new FormData();

    formData.append("nome", document.getElementById("nome").value);
    formData.append("email", document.getElementById("email").value);
    formData.append("senha", document.getElementById("senha").value);
    formData.append("telefone", document.getElementById("telefone").value);
    formData.append("endereco", document.getElementById("endereco").value);

    // pega localização REAL
    formData.append("lat", posicao.coords.latitude);
    formData.append("lon", posicao.coords.longitude);

    const foto =
      document.getElementById("foto").files[0];

    if (foto) {
      formData.append("foto", foto);
    }

    console.log(
      "Lat:",
      posicao.coords.latitude
    );

    console.log(
      "Lon:",
      posicao.coords.longitude
    );

    fetch("http://localhost:4567/usuarios", {
      method: "POST",
      body: formData
    })
    .then(res => {
      if (!res.ok) {
        return res.text().then(msg => {
          throw new Error(msg);
        });
      }

      return res.text();
    })
    .then(() => {

      alert("Cadastro realizado!");

      window.location.href =
        "login.html";

    })
    .catch(err => {

      console.error(err);

      alert(err.message);

    });

  },
  (erro) => {

    alert(
      "Permita acesso à localização"
    );

    console.log(erro);

  });

}

function previewFoto(event) {
  const img = document.getElementById("preview");

  if (event.target.files[0]) {
    img.src = URL.createObjectURL(event.target.files[0]);
    img.style.display = "block";
  }
}

document
  .getElementById("btnCadastrar")
  .addEventListener("click", cadastrar);