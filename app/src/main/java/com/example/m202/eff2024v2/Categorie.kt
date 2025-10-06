package com.example.m202.eff2024v2

val definirCategorie : (m: Float)-> Char ={
     when{
       it<1000-> 'A'
       it<=100000->'B'
       else -> 'C'
   }
}
