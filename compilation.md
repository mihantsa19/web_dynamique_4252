cd ~/Documents/S4/mr\ naina/gestion-parc

# 1. Supprimer l'ancien build
rm -rf build

# 2. Recréer les dossiers
mkdir -p build/WEB-INF/classes
mkdir -p build/WEB-INF/lib

# 3. Compiler TOUT
javac -cp "lib/postgresql-42.7.3.jar:/opt/tomcat9/lib/servlet-api.jar" -d build/WEB-INF/classes src/model/*.java src/servlet/*.java

# 4. Copier les fichiers web
cp webapp/form.jsp build/
cp webapp/list.jsp build/
cp webapp/login.jsp build/
cp webapp/WEB-INF/web.xml build/WEB-INF/

# 5. Copier le pilote
cp lib/postgresql-42.7.3.jar build/WEB-INF/lib/

# 6. Créer le WAR
cd build && jar -cvf ../gestion-parc.war * && cd ..

# 7. Supprimer l'ancien déploiement
sudo rm -rf /opt/tomcat9/webapps/gestion-parc*

# 8. Copier le nouveau WAR
sudo cp gestion-parc.war /opt/tomcat9/webapps/

# 9. Redémarrer Tomcat
/opt/tomcat9/bin/shutdown.sh && sleep 3 && /opt/tomcat9/bin/startup.sh






==========================================================================







cd ~/Documents/S4/mr\ naina/gestion-parc

# 1. Nettoyer
rm -rf build
mkdir -p build/WEB-INF/classes
mkdir -p build/WEB-INF/lib

# 2. Copier les fichiers web
cp webapp/form.jsp build/
cp webapp/list.jsp build/
cp webapp/login.jsp build/
cp -r webapp/php build/
cp webapp/WEB-INF/web.xml build/WEB-INF/

# 3. Compiler
javac -cp "lib/gson-2.10.1.jar:lib/postgresql-42.7.3.jar:/opt/tomcat9/lib/servlet-api.jar" -d build/WEB-INF/classes src/model/*.java src/servlet/*.java

# 4. Copier les JARs
cp lib/gson-2.10.1.jar build/WEB-INF/lib/
cp lib/postgresql-42.7.3.jar build/WEB-INF/lib/

# 5. Créer le WAR
cd build && jar -cvf ../gestion-parc.war * && cd ..

# 6. Déployer
sudo rm -rf /opt/tomcat9/webapps/gestion-parc*
sudo cp gestion-parc.war /opt/tomcat9/webapps/
/opt/tomcat9/bin/shutdown.sh && sleep 3 && /opt/tomcat9/bin/startup.sh



======================================================================================

cd ~/Documents/S4/mr\ naina/gestion-parc

# 1. Nettoyer
rm -rf build
mkdir -p build/WEB-INF/classes
mkdir -p build/WEB-INF/lib

# 2. Copier les fichiers web
cp webapp/form.jsp build/
cp webapp/list.jsp build/
cp webapp/login.jsp build/
cp -r webapp/php build/
cp webapp/WEB-INF/web.xml build/WEB-INF/

# 3. Compiler TOUT
javac -cp "lib/gson-2.10.1.jar:lib/postgresql-42.7.3.jar:/opt/tomcat9/lib/servlet-api.jar" -d build/WEB-INF/classes src/model/*.java src/servlet/*.java

# 4. Copier les JARs
cp lib/gson-2.10.1.jar build/WEB-INF/lib/
cp lib/postgresql-42.7.3.jar build/WEB-INF/lib/

# 5. Créer le WAR
cd build && jar -cvf ../gestion-parc.war * && cd ..

# 6. Déployer
sudo rm -rf /opt/tomcat9/webapps/gestion-parc*
sudo cp gestion-parc.war /opt/tomcat9/webapps/
/opt/tomcat9/bin/shutdown.sh && sleep 3 && /opt/tomcat9/bin/startup.sh