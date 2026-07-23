to do  manaraka indray  :

- get izy ah dia tonga dia liste 
- atao text field daholo
liste modele tokony atao anaty base 

etape 1:
- atonga dynamique .avy any anaty base lay liste deroulante


correction :
- tsy zani ilay en dure , tsy maints arai anaty direct
- miantso controlleur 
dia lasa vue antsoina ilay jsp sy data 
- tsy mahazo direct form f miantso vu 
- creer servelet juste antsoina vue ataony avy eo
- manapoitra formulaire
get fotsiny ny ao .prepaprer ilaaina






showform



2- modificaiton
creer okey modifier - apres modifier - mahita formulaire pres rempli - de apres save 
=tsy liste fotsiny, f ilay donner rehetra ...mandefa ID 
GET : 
- get ilay ID avy any anaty liste deroulante
find by ID ilay objet avy any anaty base

insertion ve sa modif;
mande post servelet foana io ah
manisy forme hidden (rehefa mody modif)
update where id 
modif recuperer-na aloha ilay mode 

base : select 
foncion : modification
update : apres modif aza adino 




post ao anaty ordi servlet ; 
servelet form
preparer modele 
forword
code java manao boucle 
mode modif => update ..tsy maints mametraka where id
ajout tsy mila ID 

recupere list model rehetra
methode nah modif ... uptade 




CRUD simple fa tsy maintsy misy session any @ examen 


==========
 TO DO 
alamina aloha tsy DAO fa servelet ;
on va alors faire etape de modification 


- mamorona showform mitsiny
- doGet 
- form.jsp : recuperation variable ilay izy 
- modif manisy tyoe hidden 
- tokony manana capacite ianao mijery hoe ahoana sy ahoana 



raha  modif == > dia manortra selected
tandremmo miantso indroa eeee
hidden = champ fa miten hoe ity ilay valeur any 

tsy tonga d formulaire fa selvelt get mandray azy ;




SPRING MVC 
SPRING TSOTRA 
FRAME WORK FONT END : REACT -ANGULAR - 


examen : session - ajax - insertion - supression - modification - liste deroulante dynamique - jsp - servlet - java - html - css - js


==================================================================
TO DO :
Modification 
suppression
session
php 
java script 




===================
 to do suppression :

 list  modif manisy lien suppression 

 lien suppression => alefa any @ servelt principale 
          on a 2 servlet : - showform et ordiservelt (n'est ce pas?)

pour le show form : formulaire de modification
pour le ordi servelt izany ah : alefa makao @ ordi -> mande direct any @ ordi -> doGet (misy id sa tsy misy id )-> raha misy
id dia miantso ordi.delete ... creer form ordi dia apres averina apoitra indray ny ao anaty base ary miala lay deleter na teo 

- ma question alors que : si on fait l'action de delete , leur id alors ca sera iremplacable ? par exemple on supprime id 1 , il n'y a plus de id 1 alors ???ou le 2 devient id 1 ?


=================================
to do session :

ny ajout /suppression/modication tompoko dia tsy maintsy mila utilisateur connecter 
izany hoe afaka mi kitika ilay modifier , supprimer, ajoute izy fa apres izy mikitika ilay okey ou save: mila mi verifer izany aloha ny action hoe user connecter ve io si oui mety ilay ataony si non: redirection makany @ page login aloha mi connecter .

donc on a besoin de : ajouter une table utilisateur : id /login/ motpss/ role (par exmple admin ou user tsotra)
- on a pas besoin de creer un selvelt eto 
- on doit faire la page de login.jsp ou html , ce que tu veut 
- il entre login /motpass -> ne pas encore crypter pour le fait faciliter 
- apres creer login servelt: dans doPost  qui recupere et verifier dans la tables , il chechk login 
- creation classe utlisateur : - classe check login/motpasse -> boolean
faire selected @ base
- si TRUE : variable dans la session 
FALSE : return vers login.jsp 

mi teste if session variable existe --> sinon rediriger @login 

> list / modif or ajouter or delete -> save or okey -> si existe variable session -> comme d'hab 
sinon redirection dans login.jsp or html



==========================================

TO DO : ajax sy jason 

ilay ordi izany tenentsika hoe mande izy sa tsia mande dia tenenina ny antony 

manampy table iray 
etat : -id -libele 
oh : 1 - fonctionnel ;2 - disfonctionnel } a inserer 
- io etat io tsy atsofoka any anaty table ordi akory fa mamorona table mitokana ordinateur_etat id etat date observation (etat en cours )
ahalalana historique 
id ordi etat date observation

but : mba ahafahanareo mahalala eo teto ty ordi ty made teto iz tsy mande , inona ilay antony sns .....
ahafahana manana historique ilay etat ilay ordi sy mahalala bebe kokoa inona foana mahazo ity ordinateur ity 


otrany tsy mila classe etat 

rehefa anovy etat : na mande na tsia / etat ataovy en dur aloha / oh : fonction   date   / 
dia formulaire a part - list ordi : tsy maintsy base de donnees 
                      - date 
                      - observation
                      dia plus ligne ray ao anaty table etat 

                      ireo formulaire ireo dia atao php tsy miantso direct base de donner anefa fa
                      i creer na servelt iray ordi etat servelt 


ordi servelt : doget  -> tester 
id sy libele : list ordi fotsiny no tiany averina 

fa izao { ordi/ liste } ilay URL = DIA misy bloc executer , valeur retourner ny {tsy text html fa texte jason}


ordi mamarana findall 
out.print 

findall ->string print.writter ->  dojason(afaka maka libraiirier jsaon.jar na kakson.jar ) 


ordi / = html no averiny
fa ordi/list = jason no mipoitra eo maka libraiirer omena ilay objet dia miverina jason print writter 
                                        manao if[html/jason]
                                        else....



/ordi /list = jason -> miantso localhost8080  antsoy @ javascript -> maha jason -> former nareo ho jason 



> etat en dur 
> ordi - alaina @ etat 


. js -> localhost8080 ordi/list -> mahazo jasin -> anaovana select 

azo ordi okey -> miantso URL servelet , manao acces base , minatso ordi/etat/id:7 ohatra passer na @ url  do get -> tsy mirara io na php na inona fa ataony ny getparameter -> classe ordi asivo save etat -> antsoina 


ordi ihany no sauvegarder ny  
ny etatny 
tsy mi creer classe etat
fa any anaty ordi no mana save 



resume :

ordi etat
creer etat
fichier php : ametrahana php 

java script -> manao requete http fa tsy xml 
au chargement page 


/ordi/list -> page -> jason -> ordi etat 


======================================================================


to do indray mandeha , examen final :

SCRIPT REINITIALISATION DONNER 
ORDRE SQL 

SERVELT :


1- page iray : - miantso page de mandefa parametre date an @2 URL  = date exacte dia apoitra eo 
               page mamoka nombre ordi fonctionnel izay novana t@ io date io (id,etat,date)

t@ date 06 etat fonctionnelle isaina ny isany fonctionnelle 1 dia ray /disfonction 2 dia rao ohatra  ,

- manaraka detailler nareo ny  disfonction :

alimentation : 5 
au niveau carte mere : 3
au niveau  disque dur : 4 


fa regrouper na par type de panne 
fa date iray ihany no anaovana ilay izy 

jsp 

un seul page zan no afficher na 

tsy  maintsy connecter ilay olona ah 

=============================================================================

TO DO A FAIRE : 

mila page iray

- miantso io page io dia mandefa parametre date , izay soratana ao @ URL = date modifiable eo @ navigateur dia apoitra eo 
@ io page io mamoaka nombre ordinateur  fonctionnnel izay fonctionnel t@ io date io (id,etat,date);

- izany hoe sommer na zani hoe : 
 fonctionnelle : 7 ohatra 
 disfonctionnelle : 5 ohatra  t@ io date no taper na io , dia raha manova date izy eo @ url ohatra zani hoe 23 juin 2026 dia tokony mipoitra eo ihany koa somme ordi fonctionnel ; ary ny somme ny ordi disfonctionnelle 

 dans le meme page ihany :

 - manaraka detailler ihany koa eo ambany izany ny disfonctionnement :
        - par exemple ny alimentation dia anaky : 5
        - au niveau carte mere dia 3 
        - au miveau disque dur dia anaky 4 ohatra 

FA MEME DATE FOANA IHANY ANEFA KA .
donc regrouper na par type de panne 
fa un seul date no anaovana ilay JSP 


- UN seul page no afficher na 
- MAIS il faut que user soit connecter vao afaka manao an'izay sy mahita an zay 
- tsy magataka page insertion details anaovana panne (tsy interface)
- fa afaka ataonareo insert into any @ izay 



==============================

- creation script pour la inserer donner car mr a donner des donner apres 
- etat panne anakiroa ihant no takiana : 1- alimentation ; 2- disque dur ; 3- carte mere


table hafa dia mi inserer ordinateur vaovao mitsiny elh apres 



- donne moi le donner qui efface tout les donner dans la tables 
- sauf pour le login : reste le donner 
- ensuite donne moi le script qui insert de donner dans le tables 



- le probleme dans ce type ce que : 
le tableau compte tout les nombres de pannes pas le nombre de pannes seulement dans ce date :
par exemple , le nombre total dit dans ce date 22/07/26 , il y a 5 total ordi(fonction+dis)
et le dis c'est 2 , alors dans le tableau doit contenir le 2 disfonctionnement detailler:
" regrader error :"
ETU : 4252
Choisir une date :
Rapport du : 2026-07-22

Total ordinateurs : 5
3
Fonctionnel
2
Disfonctionnel
Détail des pannes
Type de panne 	Nombre
ram 	10
Panne 	1
Panne écran 	1
Problème de clavier 	1
ram 	1
← Retour à la liste
"

- comment eviter sur le redondant ??? dans les insertion que mon prf a donner
si il y a un ordi peut tomber en panne 3 fois dans une journnee et alors que si on compte 1 dans le nombre de details 
pas 2 ???
qui est plutot logique selon toi car je pense que c;est une piege



============
  Exemple : /rapport?date=2026-07-22


  =========================

  donneer :
  ORDINATEUR : 1-8
  id   marque  modele ram  processeur  disque dur 
  1
  8


  ETAT : 
  id  libelle 
  1    fonctionnel
  2    disfonctionnel


  TYPE_PANNE 

  id  libele 
  1   alimentation
  2   carte mere
  3   disque dur 


  ORDINATEUR_PANNE 

id     idordi    idtypepanne
1       2         3
2       5         1
3       6         1
4       8         2
5       11        3
6       12        1
7       14        2


  ETAT : 1 = FONCTIONNEL ;2- NON
  TYPE_PANNE : 1= ALIMENTATION ;2- CARTE MERE; 3- DISQUE DUR 
  ORDINATEUR_ETAT: id . 
  ORDINATEUR_PANNE 

