package org.example.storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;


/**
 * HeapFile represents a heap-organized database file.
 *
 * A heap file stores pages sequentially on disk with no ordering.
 * PageId → physical disk offset mapping:
 *
 * offset = pageId * PAGE_SIZE
 *
 * This class is responsible ONLY for disk I/O.
 * It does NOT handle caching, locking, or indexing.
 */
public class HeapFile {

    // Reference to the physical database file on disk
    private final File file;

    // RandomAccessFile allows reading/writing at arbitrary positions
    private final RandomAccessFile raf;

    /**
     * Opens (or creates) a heap file in read-write mode.
     *
     * @param f database file
     */
    public HeapFile(File f) {
        this.file = f;
        try {
            // "rw" mode → read + write, creates file if it does not exist
            this.raf = new RandomAccessFile(f, "rw");
        } catch (FileNotFoundException e) {
            // Fail fast if the file cannot be opened
            throw new RuntimeException("Could not open DB file: " + f.getPath(), e);
        }
    }

    /**
     * Reads a page from disk given its pageId.
     *
     * @param pageId logical page number
     * @return Page object containing page data
     */
    public Page readPage(int pageId) {

        // Convert pageId to byte offset on disk
        long offset = (long) pageId * Page.PAGE_SIZE;

        try {
            // Check if the requested page exists in the file
            if (offset + Page.PAGE_SIZE > raf.length()) {
                throw new IllegalArgumentException(
                        "Page " + pageId + " does not exist in file."
                );
            }

            // Create an empty page object
            Page page = new Page(pageId);

            // Move file pointer to the page's offset
            raf.seek(offset);

            // Read exactly PAGE_SIZE bytes into the page buffer
            raf.readFully(page.getData());

            return page;

        } catch (IOException e) {
            throw new RuntimeException("Error reading page " + pageId, e);
        }
    }

    /**
     * Writes a page to disk at its corresponding offset.
     *
     * @param page Page object to be written
     */
    public void writePage(Page page) {

        // Convert pageId to byte offset
        long offset = (long) page.getPageId() * Page.PAGE_SIZE;

        try {
            // Move file pointer to correct location
            raf.seek(offset);

            // Write full page data to disk
            raf.write(page.getData());

            // Optional (for durability):
            // raf.getFD().sync();

        } catch (IOException e) {
            throw new RuntimeException(
                    "Error writing page " + page.getPageId(), e
            );
        }
    }

    /**
     * Returns the total number of pages currently stored in the heap file.
     *
     * @return number of pages
     */
    public int getNumPages() {
        try {
            // File size divided by page size gives total pages
            return (int) (raf.length() / Page.PAGE_SIZE);
        } catch (IOException e) {
            throw new RuntimeException("Error getting file size", e);
        }
    }

    /**
     * Closes the underlying file descriptor.
     * Must be called to release OS resources.
     */
    public void close() throws IOException {
        raf.close();
    }
}
