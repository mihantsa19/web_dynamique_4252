<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des états</title>
</head>
<body>

<h1>Gestion des états des ordinateurs</h1>

<h2>Ajouter un état</h2>
<form id="etatForm">
    <label>Ordinateur :</label>
    <select id="id_ordinateur" name="id_ordinateur" required>
        <option value="">-- Choisir --</option>
    </select><br><br>

    <label>État :</label>
    <select id="etat" name="etat" required>
        <option value="fonctionnel">Fonctionnel</option>
        <option value="disfonctionnel">Disfonctionnel</option>
    </select><br><br>

    <label>Date :</label>
    <input type="date" id="date" name="date" required><br><br>

    <label>Observation :</label>
    <textarea id="observation" name="observation" rows="3"></textarea><br><br>

    <button type="submit">Enregistrer</button>
</form>

<div id="message"></div>

<script>
// Mettre la date du jour par défaut
document.getElementById('date').value = new Date().toISOString().split('T')[0];

// Remplir le select
fetch('http://localhost:8080/gestion-parc/ordi/list')
    .then(response => response.json())
    .then(data => {
        const select = document.getElementById('id_ordinateur');
        data.forEach(o => {
            const option = document.createElement('option');
            option.value = o.id;
            option.textContent = o.id + ' - ' + o.marque + ' ' + o.modele;
            select.appendChild(option);
        });
    });

// Envoyer le formulaire
document.getElementById('etatForm').onsubmit = function(e) {
    e.preventDefault();

    const data = new URLSearchParams();
    data.append('id_ordinateur', document.getElementById('id_ordinateur').value);
    data.append('etat', document.getElementById('etat').value);
    data.append('date', document.getElementById('date').value);
    data.append('observation', document.getElementById('observation').value);

    fetch('http://localhost:8080/gestion-parc/ordi/etat', {
        method: 'POST',
        body: data
    })
    .then(response => response.text())
    .then(result => {
        document.getElementById('message').innerHTML = result === 'OK' ? '✅ Enregistré !' : '❌ Erreur: ' + result;
        document.getElementById('etatForm').reset();
        document.getElementById('date').value = new Date().toISOString().split('T')[0];
    });
};
</script>

</body>
</html>
