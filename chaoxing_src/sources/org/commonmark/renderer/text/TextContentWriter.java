package org.commonmark.renderer.text;

import io.noties.markwon.ext.latex.C34207e;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class TextContentWriter {
    private final Appendable buffer;
    private char lastChar;

    private void append(String str) throws IOException {
        try {
            this.buffer.append(str);
            int length = str.length();
            if (length != 0) {
                this.lastChar = str.charAt(length - 1);
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public void write(String str) throws IOException {
        append(str);
    }

    public void colon() throws IOException {
        char c11 = this.lastChar;
        if (c11 == 0 || c11 == ':') {
            return;
        }
        append(':');
    }

    public void line() throws IOException {
        char c11 = this.lastChar;
        if (c11 == 0 || c11 == '\n') {
            return;
        }
        append('\n');
    }

    public void whitespace() throws IOException {
        char c11 = this.lastChar;
        if (c11 == 0 || c11 == ' ') {
            return;
        }
        append(C34207e.f129636e);
    }

    public void write(char c11) throws IOException {
        append(c11);
    }

    public void writeStripped(String str) throws IOException {
        append(str.replaceAll("[\\r\\n\\s]+", " "));
    }

    public TextContentWriter(Appendable appendable) {
        this.buffer = appendable;
    }

    private void append(char c11) throws IOException {
        try {
            this.buffer.append(c11);
            this.lastChar = c11;
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }
}
