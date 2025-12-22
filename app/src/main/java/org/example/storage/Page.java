package org.example.storage;

import java.nio.ByteBuffer;

/**
 * Represents a fixed-size block of data in the database.
 * Standard Page Size: 4KB (4096 bytes)
 */
public class Page {
    public static final int PAGE_SIZE = 4096;
    private final int pageId;
    private final byte[] data;

    public Page(int pageId) {
        this.pageId = pageId;
        this.data = new byte[PAGE_SIZE];
    }

    public int getPageId() {
        return pageId;
    }

    public byte[] getData() {
        return data;
    }

    public void setInt(int offset, int value) {
        ByteBuffer.wrap(data).putInt(offset, value);
    }

    public int getInt(int offset) {
        return ByteBuffer.wrap(data).getInt(offset);
    }
}
