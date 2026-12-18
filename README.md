# Git praktika
Iñigo del Pozo, Unai Hurtado eta Aimar Hierro
# git-praktika
Nire programazio-lengoaia gustukoena Java da.
### Zer desberdintasun dago `git fetch` eta `git pull`-en artean?

* **`git fetch`:** Urruneko biltegiko (GitHub-eko) aldaketa berriak deskargatzen ditu zure ordenagailura, baina **ez ditu zuzenean zure laneko adarrean aplikatzen**. Aldaketak ikusteko eta berrikusteko aukera ematen dizu zure kodearekin nahastu baino lehen (seguruagoa da).
* **`git pull`:** Aldaketak deskargatzeaz gain, **automatikoki batzen (`merge`) ditu** une horretan zauden adarrarekin. Laburbilduz: `git pull` egitea `git fetch` + `git merge` aldi berean egitearen baliokidea da.