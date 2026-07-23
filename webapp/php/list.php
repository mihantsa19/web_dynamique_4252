<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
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
        .message { margin-top: 10px; font-weight: bold; }
        .success { color: green; }
        .error { color: red; }
    </style>
</head>
<body>

    <h1>Gestion des états des ordinateurs</h1>

    <div class="container">
      
       <div class="form-group">
            <form method="POST" action="rapport">
                <label for="date">Choisir une date :</label>
                <input type="date" id="date" name="date" value="<%= request.getAttribute("dateRapport") != null ? request.getAttribute("dateRapport") : "" %>" required>
                <button type="submit">Générer</button>
            </form>
        </div>
        

                <label>État :</label>
                <select id="etat" name="etat" required>
                    <option value="">-- Choisir --</option>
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

        <div>
            <h2>Liste des ordinateurs</h2>
            <div id="ordinateurs"></div>
        </div>
    </div>

   
    <div style="margin-top: 40px;">
        <h2>Historique des états</h2>
        <div id="historique"></div>
    </div>

    <script>
        
        document.getElementById('date').value = new Date().toISOString().split('T')[0];

        fetch('http://127.0.0.1:8080/gestion-parc/ordi/list')
            .then(response => response.json())
            .then(data => {
            
                const select = document.getElementById('id_ordinateur');
                data.forEach(o => {
                    const option = document.createElement('option');
                    option.value = o.id;
                    option.textContent = o.id + ' - ' + o.marque + ' ' + o.modele;
                    select.appendChild(option);
                });

                let html = '<table border="1"><tr><th>ID</th><th>Marque</th><th>Modèle</th><th>RAM</th></tr>';
                data.forEach(o => {
                    html += `<tr><td>${o.id}</td><td>${o.marque}</td><td>${o.modele}</td><td>${o.ram}</td></tr>`;
                });
                html += '</table>';
                document.getElementById('ordinateurs').innerHTML = html;
            })
            .catch(error => {
                document.getElementById('ordinateurs').innerHTML = '<p style="color:red;">❌ Erreur: ' + error.message + '</p>';
            });

        
        function chargerHistorique() {
            fetch('http://127.0.0.1:8080/gestion-parc/ordi/list')
                .then(response => response.json())
                .then(data => {
                    let html = '<table border="1"><tr><th>ID Ordinateur</th><th>État</th><th>Date</th><th>Observation</th></tr>';
                   
                    data.forEach(o => {
                        
                        fetch('http://127.0.0.1:8080/gestion-parc/ordi/list')
                            .then(response => response.json())
                            .then(etats => {
                               
                            });
                    });
                   
                    document.getElementById('historique').innerHTML = '<p>Les états sont enregistrés dans la base de données.</p>';
                });
        }

        document.getElementById('etatForm').addEventListener('submit', function(e) {
            e.preventDefault();

            const id = document.getElementById('id_ordinateur').value;
            const etat = document.getElementById('etat').value;
            const date = document.getElementById('date').value;
            const observation = document.getElementById('observation').value;

            if (id === '' || etat === '' || date === '') {
                document.getElementById('message').textContent = '❌ Veuillez remplir tous les champs !';
                document.getElementById('message').className = 'message error';
                return;
            }

            document.getElementById('message').textContent = '⏳ Envoi en cours...';
            document.getElementById('message').className = 'message';

            const data = new URLSearchParams();
            data.append('id_ordinateur', id);
            data.append('etat', etat);
            data.append('date', date);
            data.append('observation', observation);

            fetch('http://127.0.0.1:8080/gestion-parc/ordi/etat', {
                method: 'POST',
                headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
                body: data
            })
            .then(response => response.text())
            .then(result => {
                result = result.trim();
                if (result === 'OK') {
                    document.getElementById('message').textContent = '✅ Enregistré avec succès !';
                    document.getElementById('message').className = 'message success';
                    document.getElementById('etatForm').reset();
                    document.getElementById('date').value = new Date().toISOString().split('T')[0];
                   
                    chargerHistorique();
                } else {
                    document.getElementById('message').textContent = '❌ Erreur: ' + result;
                    document.getElementById('message').className = 'message error';
                }
            })
            .catch(error => {
                document.getElementById('message').textContent = '❌ Erreur réseau: ' + error.message;
                document.getElementById('message').className = 'message error';
            });
        });

     
        chargerHistorique();
    </script>

</body>
</html>