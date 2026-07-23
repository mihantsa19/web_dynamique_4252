<!DOCTYPE html>
<html>
<head>
    <title>Gestion des états</title>
    <style>
        body { font-family: Arial; margin: 30px; }
        table { border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        .container { display: flex; gap: 40px; flex-wrap: wrap; }
        .form-container { background: #f9f9f9; padding: 20px; border-radius: 10px; }
        input, select, textarea { margin: 5px 0 15px 0; padding: 8px; width: 100%; }
        button { background: #4CAF50; color: white; padding: 10px 20px; border: none; cursor: pointer; }
        button:hover { background: #45a049; }
        .message { color: green; margin-top: 10px; }
    </style>
</head>
<body>
    <meta charset="UTF-8">

    <h1>Gestion des états des ordinateurs</h1>

    <div class="container">
        <!-- Formulaire pour ajouter un état -->
        <div class="form-container">
            <h2>Ajouter un état</h2>
            <form id="etatForm">
                <label>Ordinateur :</label>
                <select id="id_ordinateur" name="id_ordinateur" required>
                    <option value="">-- Choisir --</option>
                </select>

                <label>État :</label>
                <select id="etat" name="etat" required>
                    <option value="fonctionnel">Fonctionnel</option>
                    <option value="disfonctionnel">Disfonctionnel</option>
                </select>

                <label>Date :</label>
                <input type="date" id="date" name="date" required>

                <label>Observation :</label>
                <textarea id="observation" name="observation" rows="3"></textarea>

                <button type="submit">Enregistrer</button>
            </form>
            <div id="message" class="message"></div>
        </div>

        <!-- Liste des ordinateurs -->
        <div>
            <h2>Liste des ordinateurs</h2>
            <div id="ordinateurs"></div>
        </div>
    </div>

    <script>
        // Récupérer la liste des ordinateurs depuis la servlet
        fetch('http://localhost:8080/gestion-parc/ordi/list')
            .then(response => response.json())
            .then(data => {
                // Remplir le select
                const select = document.getElementById('id_ordinateur');
                data.forEach(o => {
                    const option = document.createElement('option');
                    option.value = o.id;
                    option.textContent = o.id + ' - ' + o.marque + ' ' + o.modele;
                    select.appendChild(option);
                });

                // Afficher la liste
                let html = '<table><tr><th>ID</th><th>Marque</th><th>Modèle</th><th>RAM</th></tr>';
                data.forEach(o => {
                    html += `<tr><td>${o.id}</td><td>${o.marque}</td><td>${o.modele}</td><td>${o.ram}</td></tr>`;
                });
                html += '</table>';
                document.getElementById('ordinateurs').innerHTML = html;
            });

        // Envoyer le formulaire
        document.getElementById('etatForm').addEventListener('submit', function(e) {
            e.preventDefault();

            const data = new URLSearchParams();
            data.append('id_ordinateur', document.getElementById('id_ordinateur').value);
            data.append('etat', document.getElementById('etat').value);
            data.append('date', document.getElementById('date').value);
            data.append('observation', document.getElementById('observation').value);

            fetch('http://localhost:8080/gestion-parc/ordi/etat', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: data
            })
            .then(response => response.text())
            .then(result => {
                document.getElementById('message').textContent = result === 'OK' ? '✅ Enregistré avec succès !' : '❌ Erreur: ' + result;
                document.getElementById('etatForm').reset();
            });
        });
    </script>

</body>
</html>
