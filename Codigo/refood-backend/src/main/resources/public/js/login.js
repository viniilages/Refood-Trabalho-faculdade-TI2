function login() {

  const email = document.getElementById('login-email').value;
  const senha = document.getElementById('login-senha').value;

  fetch('/login', {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify({
      email: email,
      senha: senha
    })
  })
  .then(res => {
    if (!res.ok) {
      return res.text().then(msg => { throw new Error(msg); });
    }
    return res.json();
  })
  .then(usuario => {
    alert("Login realizado com sucesso!");

   
    localStorage.setItem("usuario", JSON.stringify(usuario));

    // redireciona
    window.location.href = "ofertas.html";
  })
  .catch(err => {
    console.error(err);
    alert(err.message || "Erro no login");
  });
}