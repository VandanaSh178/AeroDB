package org.example;

import org.example.storage.*;

import java.io.File;

public class DBReader {
    public static void main(String[] args) {

        File dbFile = new File("data.db");

        if (!dbFile.exists()) {
            System.out.println("Error: data.db not found. Run Main.java first!");
            return;
        }

        // Schema (must match Main.java)
        TupleDesc schema = new TupleDesc();
        schema.addField(Type.INT, "id");
        schema.addField(Type.STRING, "name");
        schema.addField(Type.INT, "age");

        HeapFile heapFile = new HeapFile(dbFile);

        System.out.printf("%-10s %-20s %-10s%n", "ID", "NAME", "AGE");
        System.out.println("------------------------------------------");

        try {
            int numPages = heapFile.getNumPages();

            for (int i = 0; i < numPages; i++) {

                Page p = heapFile.readPage(i);
                HeapPage heapPage = new HeapPage(p);

                int tupleCount = heapPage.getNumTuples();

                for (int slot = 0; slot < tupleCount; slot++) {
                    Tuple t = heapPage.getTuple(slot, schema);

                    System.out.printf(
                        "%-10s %-20s %-10s%n",
                        t.getField(0),
                        t.getField(1),
                        t.getField(2)
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("------------------------------------------");
        System.out.println("End of File.");
    }
}
