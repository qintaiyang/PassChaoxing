package com.networkbench.com.google.gson;

import com.networkbench.com.google.gson.internal.C$Gson$Preconditions;
import com.networkbench.com.google.gson.internal.Streams;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C29753b<T> extends TypeAdapter<T> {

    /* renamed from: a */
    private final JsonSerializer<T> f112584a;

    /* renamed from: b */
    private final JsonDeserializer<T> f112585b;

    /* renamed from: c */
    private final Gson f112586c;

    /* renamed from: d */
    private final TypeToken<T> f112587d;

    /* renamed from: e */
    private final TypeAdapterFactory f112588e;

    /* renamed from: f */
    private TypeAdapter<T> f112589f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.b$a */
    public static class a implements TypeAdapterFactory {

        /* renamed from: a */
        private final TypeToken<?> f112590a;

        /* renamed from: b */
        private final boolean f112591b;

        /* renamed from: c */
        private final Class<?> f112592c;

        /* renamed from: d */
        private final JsonSerializer<?> f112593d;

        /* renamed from: e */
        private final JsonDeserializer<?> f112594e;

        private a(Object obj, TypeToken<?> typeToken, boolean z11, Class<?> cls) {
            JsonSerializer<?> jsonSerializer = obj instanceof JsonSerializer ? (JsonSerializer) obj : null;
            this.f112593d = jsonSerializer;
            JsonDeserializer<?> jsonDeserializer = obj instanceof JsonDeserializer ? (JsonDeserializer) obj : null;
            this.f112594e = jsonDeserializer;
            C$Gson$Preconditions.checkArgument((jsonSerializer == null && jsonDeserializer == null) ? false : true);
            this.f112590a = typeToken;
            this.f112591b = z11;
            this.f112592c = cls;
        }

        @Override // com.networkbench.com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            TypeToken<?> typeToken2 = this.f112590a;
            if (typeToken2 != null ? typeToken2.equals(typeToken) || (this.f112591b && this.f112590a.getType() == typeToken.getRawType()) : this.f112592c.isAssignableFrom(typeToken.getRawType())) {
                return new C29753b(this.f112593d, this.f112594e, gson, typeToken, this);
            }
            return null;
        }
    }

    /* renamed from: a */
    private TypeAdapter<T> m120358a() {
        TypeAdapter<T> typeAdapter = this.f112589f;
        if (typeAdapter != null) {
            return typeAdapter;
        }
        TypeAdapter<T> delegateAdapter = this.f112586c.getDelegateAdapter(this.f112588e, this.f112587d);
        this.f112589f = delegateAdapter;
        return delegateAdapter;
    }

    private C29753b(JsonSerializer<T> jsonSerializer, JsonDeserializer<T> jsonDeserializer, Gson gson, TypeToken<T> typeToken, TypeAdapterFactory typeAdapterFactory) {
        this.f112584a = jsonSerializer;
        this.f112585b = jsonDeserializer;
        this.f112586c = gson;
        this.f112587d = typeToken;
        this.f112588e = typeAdapterFactory;
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    public T read(JsonReader jsonReader) throws IOException, JsonParseException {
        if (this.f112585b == null) {
            return m120358a().read(jsonReader);
        }
        JsonElement jsonElement = Streams.parse(jsonReader);
        if (jsonElement.isJsonNull()) {
            return null;
        }
        return this.f112585b.deserialize(jsonElement, this.f112587d.getType(), this.f112586c.f112571b);
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    public void write(JsonWriter jsonWriter, T t11) throws IOException {
        JsonSerializer<T> jsonSerializer = this.f112584a;
        if (jsonSerializer == null) {
            m120358a().write(jsonWriter, t11);
        } else if (t11 == null) {
            jsonWriter.nullValue();
        } else {
            Streams.write(jsonSerializer.serialize(t11, this.f112587d.getType(), this.f112586c.f112572c), jsonWriter);
        }
    }

    /* renamed from: a */
    public static TypeAdapterFactory m120359a(TypeToken<?> typeToken, Object obj) {
        return new a(obj, typeToken, false, null);
    }

    /* renamed from: b */
    public static TypeAdapterFactory m120361b(TypeToken<?> typeToken, Object obj) {
        boolean z11;
        if (typeToken.getType() == typeToken.getRawType()) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new a(obj, typeToken, z11, null);
    }

    /* renamed from: a */
    public static TypeAdapterFactory m120360a(Class<?> cls, Object obj) {
        return new a(obj, null, false, cls);
    }
}
