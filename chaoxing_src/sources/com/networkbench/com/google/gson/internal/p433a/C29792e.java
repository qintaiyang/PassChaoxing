package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.JsonArray;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonNull;
import com.networkbench.com.google.gson.JsonObject;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29792e extends JsonReader {

    /* renamed from: a */
    private static final Reader f112702a = new Reader() { // from class: com.networkbench.com.google.gson.internal.a.e.1
        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            throw new AssertionError();
        }

        @Override // java.io.Reader
        public int read(char[] cArr, int i11, int i12) throws IOException {
            throw new AssertionError();
        }
    };

    /* renamed from: b */
    private static final Object f112703b = new Object();

    /* renamed from: c */
    private final List<Object> f112704c;

    /* renamed from: a */
    private void m120403a(JsonToken jsonToken) throws IOException {
        if (peek() == jsonToken) {
            return;
        }
        throw new IllegalStateException("Expected " + jsonToken + " but was " + peek());
    }

    public C29792e(JsonElement jsonElement) {
        super(f112702a);
        ArrayList arrayList = new ArrayList();
        this.f112704c = arrayList;
        arrayList.add(jsonElement);
    }

    /* renamed from: b */
    private Object m120404b() {
        return this.f112704c.get(r0.size() - 1);
    }

    /* renamed from: c */
    private Object m120405c() {
        return this.f112704c.remove(r0.size() - 1);
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void beginArray() throws IOException {
        m120403a(JsonToken.BEGIN_ARRAY);
        this.f112704c.add(((JsonArray) m120404b()).iterator());
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void beginObject() throws IOException {
        m120403a(JsonToken.BEGIN_OBJECT);
        this.f112704c.add(((JsonObject) m120404b()).entrySet().iterator());
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f112704c.clear();
        this.f112704c.add(f112703b);
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void endArray() throws IOException {
        m120403a(JsonToken.END_ARRAY);
        m120405c();
        m120405c();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void endObject() throws IOException {
        m120403a(JsonToken.END_OBJECT);
        m120405c();
        m120405c();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public boolean nextBoolean() throws IOException {
        m120403a(JsonToken.BOOLEAN);
        return ((JsonPrimitive) m120405c()).getAsBoolean();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public String nextName() throws IOException {
        m120403a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m120404b()).next();
        this.f112704c.add(entry.getValue());
        return (String) entry.getKey();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void nextNull() throws IOException {
        m120403a(JsonToken.NULL);
        m120405c();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public JsonToken peek() throws IOException {
        if (this.f112704c.isEmpty()) {
            return JsonToken.END_DOCUMENT;
        }
        Object objM120404b = m120404b();
        if (objM120404b instanceof Iterator) {
            boolean z11 = this.f112704c.get(r1.size() - 2) instanceof JsonObject;
            Iterator it = (Iterator) objM120404b;
            if (!it.hasNext()) {
                return z11 ? JsonToken.END_OBJECT : JsonToken.END_ARRAY;
            }
            if (z11) {
                return JsonToken.NAME;
            }
            this.f112704c.add(it.next());
            return peek();
        }
        if (objM120404b instanceof JsonObject) {
            return JsonToken.BEGIN_OBJECT;
        }
        if (objM120404b instanceof JsonArray) {
            return JsonToken.BEGIN_ARRAY;
        }
        if (!(objM120404b instanceof JsonPrimitive)) {
            if (objM120404b instanceof JsonNull) {
                return JsonToken.NULL;
            }
            if (objM120404b == f112703b) {
                throw new IllegalStateException("JsonReader is closed");
            }
            throw new AssertionError();
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) objM120404b;
        if (jsonPrimitive.isString()) {
            return JsonToken.STRING;
        }
        if (jsonPrimitive.isBoolean()) {
            return JsonToken.BOOLEAN;
        }
        if (jsonPrimitive.isNumber()) {
            return JsonToken.NUMBER;
        }
        throw new AssertionError();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public String toString() {
        return C29792e.class.getSimpleName();
    }

    /* renamed from: a */
    public void m120406a() throws IOException {
        m120403a(JsonToken.NAME);
        Map.Entry entry = (Map.Entry) ((Iterator) m120404b()).next();
        this.f112704c.add(entry.getValue());
        this.f112704c.add(new JsonPrimitive((String) entry.getKey()));
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public boolean hasNext() throws IOException {
        JsonToken jsonTokenPeek = peek();
        if (jsonTokenPeek != JsonToken.END_OBJECT && jsonTokenPeek != JsonToken.END_ARRAY) {
            return true;
        }
        return false;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public double nextDouble() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek);
        }
        double asDouble = ((JsonPrimitive) m120404b()).getAsDouble();
        if (!isLenient() && (Double.isNaN(asDouble) || Double.isInfinite(asDouble))) {
            throw new NumberFormatException("JSON forbids NaN and infinities: " + asDouble);
        }
        m120405c();
        return asDouble;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public int nextInt() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek);
        }
        int asInt = ((JsonPrimitive) m120404b()).getAsInt();
        m120405c();
        return asInt;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public long nextLong() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.NUMBER;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.STRING) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek);
        }
        long asLong = ((JsonPrimitive) m120404b()).getAsLong();
        m120405c();
        return asLong;
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public String nextString() throws IOException {
        JsonToken jsonTokenPeek = peek();
        JsonToken jsonToken = JsonToken.STRING;
        if (jsonTokenPeek != jsonToken && jsonTokenPeek != JsonToken.NUMBER) {
            throw new IllegalStateException("Expected " + jsonToken + " but was " + jsonTokenPeek);
        }
        return ((JsonPrimitive) m120405c()).getAsString();
    }

    @Override // com.networkbench.com.google.gson.stream.JsonReader
    public void skipValue() throws IOException {
        if (peek() == JsonToken.NAME) {
            nextName();
        } else {
            m120405c();
        }
    }
}
