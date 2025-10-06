package com.example.m202.EFM_BMKH2025

class Groupe(var nom : String) {
    val lstStagiaire : MutableList<Stagiaire> = mutableListOf()
    fun rechercherStagiaire(code:Int): Stagiaire?{
       for(s in lstStagiaire){
           if (s.code === code) return  s
       }
        return null
        val find = lstStagiaire.filter { it.code==code }
        return  if(find.isEmpty()) null else find[0]
        return  if(find.size ==0) null else find[0]
    }
    fun ajouterStagiaire(stagiaire: Stagiaire){
        if(rechercherStagiaire(stagiaire.code)==null){
            lstStagiaire.add(stagiaire)
        }else{
            throw Exception("Stagiaire existe déja dans la list")
        }
    }
    fun supprimerStagiaire(code: Int){
        for(s in lstStagiaire){
            if(s.code==code) lstStagiaire.remove(s)
        }
        val s = rechercherStagiaire(code)
        s?.let{
            lstStagiaire.remove(s)
        }
        rechercherStagiaire(code)?.let{
            lstStagiaire.remove(s)
        }
        lstStagiaire.removeIf { it.code==code }
    }
    fun stagiaireAdmis(): List<Stagiaire>{
        val list : MutableList<Stagiaire> = mutableListOf()
        lstStagiaire.forEach {
            if(it.calculerMoyenne()>=10f) list.add(it)
        }
        return  list
        return lstStagiaire.filter { it.calculerMoyenne()>=10f }
    }
}