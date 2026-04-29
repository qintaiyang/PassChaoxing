package org.json;

import java.io.IOException;
import java.io.Writer;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class JSONWriter {
    private static final int maxdepth = 20;
    private boolean comma = false;
    protected char mode = 'i';
    private JSONObject[] stack = new JSONObject[20];

    /* renamed from: top, reason: collision with root package name */
    private int f152737top = 0;
    protected Writer writer;

    public JSONWriter value(boolean z11) throws JSONException {
        return append(z11 ? C40111a.f146200j : "false");
    }

    private JSONWriter append(String str) throws JSONException, IOException {
        if (str == null) {
            throw new JSONException("Null pointer");
        }
        char c11 = this.mode;
        if (c11 != 'o' && c11 != 'a') {
            throw new JSONException("Value out of sequence.");
        }
        try {
            if (this.comma && c11 == 'a') {
                this.writer.write(44);
            }
            this.writer.write(str);
            if (this.mode == 'o') {
                this.mode = 'k';
            }
            this.comma = true;
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    private JSONWriter end(char c11, char c12) throws JSONException, IOException {
        if (this.mode != c11) {
            throw new JSONException(c11 == 'o' ? "Misplaced endObject." : "Misplaced endArray.");
        }
        pop(c11);
        try {
            this.writer.write(c12);
            this.comma = true;
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    private void pop(char c11) throws JSONException {
        int i11 = this.f152737top;
        if (i11 <= 0) {
            throw new JSONException("Nesting error.");
        }
        JSONObject[] jSONObjectArr = this.stack;
        char c12 = 'k';
        if ((jSONObjectArr[i11 + (-1)] == null ? 'a' : 'k') != c11) {
            throw new JSONException("Nesting error.");
        }
        int i12 = i11 - 1;
        this.f152737top = i12;
        if (i12 == 0) {
            c12 = 'd';
        } else if (jSONObjectArr[i11 - 2] == null) {
            c12 = 'a';
        }
        this.mode = c12;
    }

    private void push(JSONObject jSONObject) throws JSONException {
        int i11 = this.f152737top;
        if (i11 >= 20) {
            throw new JSONException("Nesting too deep.");
        }
        this.stack[i11] = jSONObject;
        this.mode = jSONObject == null ? 'a' : 'k';
        this.f152737top = i11 + 1;
    }

    public JSONWriter array() throws JSONException, IOException {
        char c11 = this.mode;
        if (c11 != 'i' && c11 != 'o' && c11 != 'a') {
            throw new JSONException("Misplaced array.");
        }
        push(null);
        append("[");
        this.comma = false;
        return this;
    }

    public JSONWriter endArray() throws JSONException {
        return end('a', ']');
    }

    public JSONWriter endObject() throws JSONException {
        return end('k', '}');
    }

    public JSONWriter key(String str) throws JSONException, IOException {
        if (str == null) {
            throw new JSONException("Null key.");
        }
        if (this.mode != 'k') {
            throw new JSONException("Misplaced key.");
        }
        try {
            if (this.comma) {
                this.writer.write(44);
            }
            this.stack[this.f152737top - 1].putOnce(str, Boolean.TRUE);
            this.writer.write(JSONObject.quote(str));
            this.writer.write(58);
            this.comma = false;
            this.mode = 'o';
            return this;
        } catch (IOException e11) {
            throw new JSONException(e11);
        }
    }

    public JSONWriter object() throws JSONException, IOException {
        if (this.mode == 'i') {
            this.mode = 'o';
        }
        char c11 = this.mode;
        if (c11 != 'o' && c11 != 'a') {
            throw new JSONException("Misplaced object.");
        }
        append("{");
        push(new JSONObject());
        this.comma = false;
        return this;
    }

    public JSONWriter value(double d11) throws JSONException {
        return value(new Double(d11));
    }

    public JSONWriter(Writer writer) {
        this.writer = writer;
    }

    public JSONWriter value(long j11) throws JSONException {
        return append(Long.toString(j11));
    }

    public JSONWriter value(Object obj) throws JSONException {
        return append(JSONObject.valueToString(obj));
    }
}
