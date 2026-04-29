package org.commonmark.renderer.html;

import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import org.commonmark.internal.util.Escaping;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HtmlWriter {
    private static final Map<String, String> NO_ATTRIBUTES = Collections.EMPTY_MAP;
    private final Appendable buffer;
    private char lastChar = 0;

    public void tag(String str) throws IOException {
        tag(str, NO_ATTRIBUTES);
    }

    public void append(String str) throws IOException {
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

    public void line() throws IOException {
        char c11 = this.lastChar;
        if (c11 == 0 || c11 == '\n') {
            return;
        }
        append("\n");
    }

    public void tag(String str, Map<String, String> map) throws IOException {
        tag(str, map, false);
    }

    public HtmlWriter(Appendable appendable) {
        if (appendable != null) {
            this.buffer = appendable;
            return;
        }
        throw new NullPointerException("out must not be null");
    }

    public void raw(String str) throws IOException {
        append(str);
    }

    public void tag(String str, Map<String, String> map, boolean z11) throws IOException {
        append("<");
        append(str);
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                append(" ");
                append(Escaping.escapeHtml(entry.getKey()));
                append("=\"");
                append(Escaping.escapeHtml(entry.getValue()));
                append("\"");
            }
        }
        if (z11) {
            append(" /");
        }
        append(">");
    }

    public void text(String str) throws IOException {
        append(Escaping.escapeHtml(str));
    }
}
