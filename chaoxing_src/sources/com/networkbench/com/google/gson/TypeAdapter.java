package com.networkbench.com.google.gson;

import com.networkbench.com.google.gson.internal.p433a.C29792e;
import com.networkbench.com.google.gson.internal.p433a.C29793f;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonToken;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class TypeAdapter<T> {
    public final T fromJson(Reader reader) throws IOException {
        return read(new JsonReader(reader));
    }

    public abstract T read(JsonReader jsonReader) throws IOException;

    public final void toJson(Writer writer, T t11) throws IOException {
        write(new JsonWriter(writer), t11);
    }

    public abstract void write(JsonWriter jsonWriter, T t11) throws IOException;

    public final T fromJsonTree(JsonElement jsonElement) {
        try {
            return read(new C29792e(jsonElement));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    public final TypeAdapter<T> nullSafe() {
        return new TypeAdapter<T>() { // from class: com.networkbench.com.google.gson.TypeAdapter.1
            @Override // com.networkbench.com.google.gson.TypeAdapter
            public void write(JsonWriter jsonWriter, T t11) throws IOException {
                if (t11 == null) {
                    jsonWriter.nullValue();
                } else {
                    TypeAdapter.this.write(jsonWriter, t11);
                }
            }

            @Override // com.networkbench.com.google.gson.TypeAdapter
            public T read(JsonReader jsonReader) throws IOException {
                if (jsonReader.peek() == JsonToken.NULL) {
                    jsonReader.nextNull();
                    return null;
                }
                return (T) TypeAdapter.this.read(jsonReader);
            }
        };
    }

    public final JsonElement toJsonTree(T t11) {
        try {
            C29793f c29793f = new C29793f();
            write(c29793f, t11);
            return c29793f.m120409a();
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    public final T fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(T t11) throws IOException {
        StringWriter stringWriter = new StringWriter();
        toJson(stringWriter, t11);
        return stringWriter.toString();
    }
}
