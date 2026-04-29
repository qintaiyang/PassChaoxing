package com.networkbench.com.google.gson.stream;

import com.xiaomi.mipush.sdk.Constants;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;
import p774n2.C37850f;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class JsonWriter implements Closeable, Flushable {
    private static final String[] HTML_SAFE_REPLACEMENT_CHARS;
    private static final String[] REPLACEMENT_CHARS = new String[128];
    private String deferredName;
    private boolean htmlSafe;
    private String indent;
    private boolean lenient;
    private final Writer out;
    private String separator;
    private boolean serializeNulls;
    private int[] stack = new int[32];
    private int stackSize = 0;

    private JsonWriter close(int i11, int i12, String str) throws IOException {
        int iPeek = peek();
        if (iPeek != i12 && iPeek != i11) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException("Dangling name: " + this.deferredName);
        }
        this.stackSize--;
        if (iPeek == i12) {
            newline();
        }
        this.out.write(str);
        return this;
    }

    private JsonWriter open(int i11, String str) throws IOException {
        beforeValue(true);
        push(i11);
        this.out.write(str);
        return this;
    }

    public JsonWriter endArray() throws IOException {
        return close(1, 2, "]");
    }

    public JsonWriter endObject() throws IOException {
        return close(3, 5, C37850f.f139769d);
    }

    public JsonWriter value(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        writeDeferredName();
        beforeValue(false);
        string(str);
        return this;
    }

    static {
        for (int i11 = 0; i11 <= 31; i11++) {
            REPLACEMENT_CHARS[i11] = String.format("\\u%04x", Integer.valueOf(i11));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        HTML_SAFE_REPLACEMENT_CHARS = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    private void newline() throws IOException {
        if (this.indent == null) {
            return;
        }
        this.out.write("\n");
        int i11 = this.stackSize;
        for (int i12 = 1; i12 < i11; i12++) {
            this.out.write(this.indent);
        }
    }

    private int peek() {
        int i11 = this.stackSize;
        if (i11 != 0) {
            return this.stack[i11 - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    private void push(int i11) {
        int i12 = this.stackSize;
        int[] iArr = this.stack;
        if (i12 == iArr.length) {
            int[] iArr2 = new int[i12 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i12);
            this.stack = iArr2;
        }
        int[] iArr3 = this.stack;
        int i13 = this.stackSize;
        this.stackSize = i13 + 1;
        iArr3[i13] = i11;
    }

    private void replaceTop(int i11) {
        this.stack[this.stackSize - 1] = i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void string(String str) throws IOException {
        String str2;
        String[] strArr = this.htmlSafe ? HTML_SAFE_REPLACEMENT_CHARS : REPLACEMENT_CHARS;
        this.out.write("\"");
        int length = str.length();
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = str.charAt(i12);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i11 < i12) {
                        this.out.write(str, i11, i12 - i11);
                    }
                    this.out.write(str2);
                    i11 = i12 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i11 < i12) {
                }
                this.out.write(str2);
                i11 = i12 + 1;
            }
        }
        if (i11 < length) {
            this.out.write(str, i11, length - i11);
        }
        this.out.write("\"");
    }

    private void writeDeferredName() throws IOException {
        if (this.deferredName != null) {
            beforeName();
            string(this.deferredName);
            this.deferredName = null;
        }
    }

    public void flush() throws IOException {
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.out.flush();
    }

    public final boolean getSerializeNulls() {
        return this.serializeNulls;
    }

    public final boolean isHtmlSafe() {
        return this.htmlSafe;
    }

    public boolean isLenient() {
        return this.lenient;
    }

    public JsonWriter name(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.deferredName != null) {
            throw new IllegalStateException();
        }
        if (this.stackSize == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.deferredName = str;
        return this;
    }

    public JsonWriter nullValue() throws IOException {
        if (this.deferredName != null) {
            if (!this.serializeNulls) {
                this.deferredName = null;
                return this;
            }
            writeDeferredName();
        }
        beforeValue(false);
        this.out.write("null");
        return this;
    }

    public final void setHtmlSafe(boolean z11) {
        this.htmlSafe = z11;
    }

    public final void setLenient(boolean z11) {
        this.lenient = z11;
    }

    public final void setSerializeNulls(boolean z11) {
        this.serializeNulls = z11;
    }

    public JsonWriter(Writer writer) {
        push(6);
        this.separator = Constants.COLON_SEPARATOR;
        this.serializeNulls = true;
        if (writer != null) {
            this.out = writer;
            return;
        }
        throw new NullPointerException("out == null");
    }

    private void beforeName() throws IOException {
        int iPeek = peek();
        if (iPeek == 5) {
            this.out.write(44);
        } else if (iPeek != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        newline();
        replaceTop(4);
    }

    private void beforeValue(boolean z11) throws IOException {
        int iPeek = peek();
        if (iPeek != 1) {
            if (iPeek != 2) {
                if (iPeek != 4) {
                    if (iPeek != 6) {
                        if (iPeek == 7) {
                            if (!this.lenient) {
                                throw new IllegalStateException("JSON must have only one top-level value.");
                            }
                        } else {
                            throw new IllegalStateException("Nesting problem.");
                        }
                    }
                    if (!this.lenient && !z11) {
                        throw new IllegalStateException("JSON must start with an array or an object.");
                    }
                    replaceTop(7);
                    return;
                }
                this.out.append((CharSequence) this.separator);
                replaceTop(5);
                return;
            }
            this.out.append(',');
            newline();
            return;
        }
        replaceTop(2);
        newline();
    }

    public JsonWriter beginArray() throws IOException {
        writeDeferredName();
        return open(1, "[");
    }

    public JsonWriter beginObject() throws IOException {
        writeDeferredName();
        return open(3, "{");
    }

    public final void setIndent(String str) {
        if (str.length() == 0) {
            this.indent = null;
            this.separator = Constants.COLON_SEPARATOR;
        } else {
            this.indent = str;
            this.separator = ": ";
        }
    }

    public JsonWriter value(boolean z11) throws IOException {
        writeDeferredName();
        beforeValue(false);
        this.out.write(z11 ? C40111a.f146200j : "false");
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.out.close();
        int i11 = this.stackSize;
        if (i11 <= 1 && (i11 != 1 || this.stack[i11 - 1] == 7)) {
            this.stackSize = 0;
            return;
        }
        throw new IOException("Incomplete document");
    }

    public JsonWriter value(double d11) throws IOException {
        if (!Double.isNaN(d11) && !Double.isInfinite(d11)) {
            writeDeferredName();
            beforeValue(false);
            this.out.append((CharSequence) Double.toString(d11));
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + d11);
    }

    public JsonWriter value(long j11) throws IOException {
        writeDeferredName();
        beforeValue(false);
        this.out.write(Long.toString(j11));
        return this;
    }

    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            return nullValue();
        }
        writeDeferredName();
        String string = number.toString();
        if (!this.lenient && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
        }
        beforeValue(false);
        this.out.append((CharSequence) string);
        return this;
    }
}
