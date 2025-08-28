package storage;

import java.io.*;

public class AppendableObjectOutputStream extends ObjectOutputStream {
    public AppendableObjectOutputStream(OutputStream out, boolean append) throws IOException {
        super(out);
        if (append) {
            // when appending, we must NOT write a new stream header
            super.reset();
        }
    }
    @Override
    protected void writeStreamHeader() throws IOException {
        // do nothing to avoid extra header when appending
    }
}
