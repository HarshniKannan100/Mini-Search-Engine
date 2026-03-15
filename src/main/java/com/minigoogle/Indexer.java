package com.minigoogle;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Field;
import org.apache.lucene.document.StringField;
import org.apache.lucene.document.TextField;
import org.apache.lucene.index.IndexWriter;
import org.apache.lucene.index.IndexWriterConfig;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;
import org.apache.lucene.document.Document;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Indexer {
    public static void main(String[] args) throws IOException {
        String dataDir="data";
        String indexDir="index";

        Directory directory= FSDirectory.open(Path.of(indexDir));
        Analyzer analyzer=new StandardAnalyzer();

        IndexWriterConfig config=new IndexWriterConfig(analyzer);
        IndexWriter writer=new IndexWriter(directory,config);

        File folder=new File(dataDir);
        File[] files=folder.listFiles();

        if (files == null) {
            System.out.println("No files found in data folder");
            return;
        }

        for(File file:files){
            if(file.isFile() && file.getName().endsWith(".txt")){
                String fileData = Files.readString(file.toPath());
                String[] parts = fileData.split("\n", 2);

                String url = parts[0];
                String content = parts.length > 1 ? parts[1] : "";

                Document doc = new Document();
                doc.add(new TextField("content", content, Field.Store.NO));
                doc.add(new StringField("url", url, Field.Store.YES));

                writer.addDocument(doc);
                System.out.println("Indexed: " + file.getName());
                
            }
        }
        writer.close();
        System.out.println("Indexing completed.");
    }
}
