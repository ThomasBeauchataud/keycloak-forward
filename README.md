Pour pouvoir creer des utilisateurs sur keycloak il faut etre user-management sur le realm. Ce qui donne acces a tout les user du realm
Impact : Sur generic, si on veut faire ca il faudra créé 1 realm par reseller

Dans un cas de multi-realm par plateforme, le realm registry doit etre dynamique (pour que le realm d'un nouveau reseller soit dispo, si on doit modifier les props de reployer l'app)
Impact : les Realm secret doivent etre stocké en bdd

Pour les jobs de gestion des users, il faut utiliser un service account

