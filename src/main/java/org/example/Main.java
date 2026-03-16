package org.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        String eposter="";
        String bannlysta="";
        String vips="";
        String volontärer="";
    try {
      eposter = Files.readString(Path.of("src/epost.txt"));
      bannlysta = Files.readString(Path.of("src/bannlysta.txt"));
      vips = Files.readString(Path.of("src/vips.txt"));
      volontärer = Files.readString(Path.of("src/volontärer.txt"));
    }
    catch(Exception e){
      IO.println("Fel på fil, meddelande: "+e.getMessage());
    }

    String[] eposter_arr = eposter.split(System.lineSeparator());
    String[] bannlysa_arr = bannlysta.split(System.lineSeparator());
    String[] vips_arr = vips.split(System.lineSeparator());
    String[] volontärer_arr = volontärer.split(System.lineSeparator());



    IO.println(eposter_arr.length);

    Set<String> unikaGäster = new HashSet(Arrays.asList(eposter_arr));
    Set<String> Vips = new HashSet(Arrays.asList(vips_arr));
    Set<String> Supervolontärer = new HashSet(Arrays.asList(volontärer_arr));
    Set<String> CombineradSet = Supervolontärer;

        Set<String> unikaBannlystaGäster = new HashSet(Arrays.asList(bannlysa_arr));
        List<String> sorteradBannlystaLista =  new ArrayList<>(unikaBannlystaGäster);


        if (unikaGäster.contains(sorteradBannlystaLista)) {
            unikaGäster.remove(sorteradBannlystaLista);
        }

        List<String> sorteradGästLista =  new ArrayList<>(unikaGäster);
    Collections.sort(sorteradGästLista);
    IO.println(sorteradGästLista.size());

        Supervolontärer.retainAll(Vips);
        IO.println("Personer som ska ha special bagage: "+Vips);

        CombineradSet.addAll(Vips);
        IO.println(CombineradSet);


    while (true) {
        String email = IO.readln("Chek email: ");
        if (sorteradGästLista.contains(email)) {
            IO.println("Godkänd");
        } else {
            IO.println("IkeGodkänd personen finns inte med på listan");
        }


    }}
}
