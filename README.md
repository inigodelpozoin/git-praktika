# Git praktika
Iñigo del Pozo, Unai Hurtado eta Aimar Hierro
# git-praktika
Nire programazio-lengoaia gustukoena Java da.
### Zer desberdintasun dago `git fetch` eta `git pull`-en artean?

* **`git fetch`:** Urruneko biltegiko (GitHub-eko) aldaketa berriak deskargatzen ditu zure ordenagailura, baina **ez ditu zuzenean zure laneko adarrean aplikatzen**. Aldaketak ikusteko eta berrikusteko aukera ematen dizu zure kodearekin nahastu baino lehen (seguruagoa da).
* **`git pull`:** Aldaketak deskargatzeaz gain, **automatikoki batzen (`merge`) ditu** une horretan zauden adarrarekin. Laburbilduz: `git pull` egitea `git fetch` + `git merge` aldi berean egitearen baliokidea da.

## Gatazkaren Analisia eta Prebentzioa

### Zergatik sortu da gatazka?
Gatazka (*merge conflict*) bi garatzailek edo adarrek fitxategi beraren lerro berberak aldi berean aldatu dituztelako sortu da. Horren ondorioz, bertsio-kontrol sistemak ezin du automatikoki erabaki zein aldaketa lehenetsi, eta eskuzko berrikuspena eskatzen du.

### Nola saihestu proiektu erreal batean?
Proiektu profesional batean mota honetako gatazkak minimizatzeko, honako praktika hauek jarraituko genituzke:

* **Komunikazioa eta lanaren banaketa:** Taldearen arteko komunikazio ona mantendu eta zereginak moduluka banatu, bi pertsonak fitxategi bera aldi berean ukitu ez dezaten.
* **Sinkronizazio maiztua:** Adar nagusitik (*main*) aldaketak maiz eguneratu (*pull* egin) norberaren lan-adarrera, aldaketak pilatu ez daitezen.
* **Aldaketa txikiak:** *Commit* eta *Pull Request* txikiak eta sarriak egin, integrazioa errazteko.

* <img width="666" height="150" alt="image" src="https://github.com/user-attachments/assets/5452fc96-67f8-4a66-9903-dbe67664820f" />
