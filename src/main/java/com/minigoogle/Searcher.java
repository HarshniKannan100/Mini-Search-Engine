package com.minigoogle;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.analysis.standard.StandardAnalyzer;
import org.apache.lucene.document.Document;
import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.IndexSearcher;
import org.apache.lucene.search.Query;
import org.apache.lucene.search.ScoreDoc;
import org.apache.lucene.search.TopDocs;
import org.apache.lucene.store.Directory;
import org.apache.lucene.store.FSDirectory;

import java.nio.file.Path;
import java.util.Scanner;

public class Searcher {

    public static void main(String[] args) throws Exception {

        Directory directory = FSDirectory.open(Path.of("index"));
        DirectoryReader reader = DirectoryReader.open(directory);
        IndexSearcher searcher = new IndexSearcher(reader);

        Analyzer analyzer = new StandardAnalyzer();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter keyword (or 'exit'): ");
            String keyword = scanner.nextLine();

            if (keyword.equalsIgnoreCase("exit")) break;

            Query query = new QueryParser("content", analyzer).parse(keyword);
            TopDocs results = searcher.search(query, 10);

            if (results.totalHits.value == 0) {
                System.out.println("No URLs found.");
                continue;
            }

            System.out.println("Recommended URLs:");
            for (ScoreDoc sd : results.scoreDocs) {
                Document doc = searcher.doc(sd.doc);
                System.out.println(doc.get("url"));
            }
        }

        reader.close();
        scanner.close();
    }
}
