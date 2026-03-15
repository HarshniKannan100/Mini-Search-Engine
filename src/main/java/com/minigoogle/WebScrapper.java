package com.minigoogle;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;

public class WebScrapper {
    public static void main(String[] args){

        List<String> urls=List.of(
                "https://www.example.com",
                "https://www.wikipedia.org",
                "https://docs.oracle.com",
                "https://docs.oracle.com/en/java/javase/17/"
        );

        new File("data").mkdir();

        int count=1;
        for(String url:urls){
            try{
                Document doc=Jsoup.connect(url).userAgent("Mozilla/5.0").timeout(10000).get();

                String cleanText=doc.text();

                FileWriter writer = new FileWriter("data/doc" + count + ".txt");
                writer.write(url + "\n");      // first line = URL
                writer.write(cleanText);
                writer.close();


                System.out.println("Saved:doc"+count+".txt");
                count++;
            }catch (Exception e){
                System.out.println("Failed to fetch "+url);
            }
        }
    }
}
