package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonNull;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29793f extends JsonWriter {

    /* renamed from: a */
    private static final Writer f112705a = new Writer() { // from class: com.networkbench.com.google.gson.internal.a.f.1
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) {
            throw new AssertionError();
        }
    };

    /* renamed from: b */
    private static final JsonPrimitive f112706b = new JsonPrimitive("closed");

    /* renamed from: c */
    private final List<JsonElement> f112707c;

    /* renamed from: d */
    private String f112708d;

    /* renamed from: e */
    private JsonElement f112709e;

    /* renamed from: a */
    public JsonElement m120409a() {
        if (this.f112707c.isEmpty()) {
            return this.f112709e;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f112707c);
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter value(String str) throws IOException {
        if (str == null) {
            return nullValue();
        }
        m120407a(new JsonPrimitive(str));
        return this;
    }

    public C29793f() {
        super(f112705a);
        this.f112707c = new ArrayList();
        this.f112709e = JsonNull.INSTANCE;
    }

    /* renamed from: b */
    private JsonElement m120408b() {
        return this.f112707c.get(r0.size() - 1);
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter beginArray() throws IOException {
        JsonArray jsonArray = new JsonArray();
        m120407a(jsonArray);
        this.f112707c.add(jsonArray);
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter beginObject() throws IOException {
        JsonObject jsonObject = new JsonObject();
        m120407a(jsonObject);
        this.f112707c.add(jsonObject);
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f112707c.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f112707c.add(f112706b);
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter endArray() throws IOException {
        if (this.f112707c.isEmpty() || this.f112708d != null) {
            throw new IllegalStateException();
        }
        if (!(m120408b() instanceof JsonArray)) {
            throw new IllegalStateException();
        }
        this.f112707c.remove(r0.size() - 1);
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter endObject() throws IOException {
        if (this.f112707c.isEmpty() || this.f112708d != null) {
            throw new IllegalStateException();
        }
        if (!(m120408b() instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        this.f112707c.remove(r0.size() - 1);
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter name(String str) throws IOException {
        if (this.f112707c.isEmpty() || this.f112708d != null) {
            throw new IllegalStateException();
        }
        if (!(m120408b() instanceof JsonObject)) {
            throw new IllegalStateException();
        }
        this.f112708d = str;
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter nullValue() throws IOException {
        m120407a(JsonNull.INSTANCE);
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter value(boolean z11) throws IOException {
        m120407a(new JsonPrimitive(Boolean.valueOf(z11)));
        return this;
    }

    /* renamed from: a */
    private void m120407a(JsonElement jsonElement) {
        if (this.f112708d != null) {
            if (!jsonElement.isJsonNull() || getSerializeNulls()) {
                ((JsonObject) m120408b()).add(this.f112708d, jsonElement);
            }
            this.f112708d = null;
            return;
        }
        if (this.f112707c.isEmpty()) {
            this.f112709e = jsonElement;
            return;
        }
        JsonElement jsonElementM120408b = m120408b();
        if (jsonElementM120408b instanceof JsonArray) {
            ((JsonArray) jsonElementM120408b).add(jsonElement);
            return;
        }
        throw new IllegalStateException();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter value(double d11) throws IOException {
        if (!isLenient() && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d11);
        }
        m120407a(new JsonPrimitive((Number) Double.valueOf(d11)));
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter value(long j11) throws IOException {
        m120407a(new JsonPrimitive((Number) Long.valueOf(j11)));
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter
    public JsonWriter value(Number number) throws IOException {
        if (number == null) {
            return nullValue();
        }
        if (!isLenient()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        m120407a(new JsonPrimitive(number));
        return this;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonWriter, java.io.Flushable
    public void flush() throws IOException {
    }
}
