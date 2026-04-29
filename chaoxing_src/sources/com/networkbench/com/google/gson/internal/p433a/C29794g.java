package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonPrimitive;
import com.networkbench.com.google.gson.JsonSyntaxException;
import com.networkbench.com.google.gson.TypeAdapter;
import com.networkbench.com.google.gson.TypeAdapterFactory;
import com.networkbench.com.google.gson.internal.C$Gson$Types;
import com.networkbench.com.google.gson.internal.ConstructorConstructor;
import com.networkbench.com.google.gson.internal.JsonReaderInternalAccess;
import com.networkbench.com.google.gson.internal.ObjectConstructor;
import com.networkbench.com.google.gson.internal.Streams;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonToken;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29794g implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f112710a;

    /* renamed from: b */
    private final boolean f112711b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.a.g$a */
    public final class a<K, V> extends TypeAdapter<Map<K, V>> {

        /* renamed from: b */
        private final TypeAdapter<K> f112713b;

        /* renamed from: c */
        private final TypeAdapter<V> f112714c;

        /* renamed from: d */
        private final ObjectConstructor<? extends Map<K, V>> f112715d;

        @Override // com.networkbench.com.google.gson.TypeAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map<K, V> read(JsonReader jsonReader) throws IOException {
            JsonToken jsonTokenPeek = jsonReader.peek();
            if (jsonTokenPeek == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            Map<K, V> mapConstruct = this.f112715d.construct();
            if (jsonTokenPeek != JsonToken.BEGIN_ARRAY) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    JsonReaderInternalAccess.INSTANCE.promoteNameToValue(jsonReader);
                    K k11 = this.f112713b.read(jsonReader);
                    if (mapConstruct.put(k11, this.f112714c.read(jsonReader)) != null) {
                        throw new JsonSyntaxException("duplicate key: " + k11);
                    }
                }
                jsonReader.endObject();
                return mapConstruct;
            }
            jsonReader.beginArray();
            while (jsonReader.hasNext()) {
                jsonReader.beginArray();
                K k12 = this.f112713b.read(jsonReader);
                if (mapConstruct.put(k12, this.f112714c.read(jsonReader)) != null) {
                    throw new JsonSyntaxException("duplicate key: " + k12);
                }
                jsonReader.endArray();
            }
            jsonReader.endArray();
            return mapConstruct;
        }

        public a(Gson gson, Type type, TypeAdapter<K> typeAdapter, Type type2, TypeAdapter<V> typeAdapter2, ObjectConstructor<? extends Map<K, V>> objectConstructor) {
            this.f112713b = new C29799l(gson, typeAdapter, type);
            this.f112714c = new C29799l(gson, typeAdapter2, type2);
            this.f112715d = objectConstructor;
        }

        @Override // com.networkbench.com.google.gson.TypeAdapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void write(JsonWriter jsonWriter, Map<K, V> map) throws IOException {
            if (map != null) {
                if (!C29794g.this.f112711b) {
                    jsonWriter.beginObject();
                    for (Map.Entry<K, V> entry : map.entrySet()) {
                        jsonWriter.name(String.valueOf(entry.getKey()));
                        this.f112714c.write(jsonWriter, entry.getValue());
                    }
                    jsonWriter.endObject();
                    return;
                }
                ArrayList arrayList = new ArrayList(map.size());
                ArrayList arrayList2 = new ArrayList(map.size());
                int i11 = 0;
                boolean z11 = false;
                for (Map.Entry<K, V> entry2 : map.entrySet()) {
                    JsonElement jsonTree = this.f112713b.toJsonTree(entry2.getKey());
                    arrayList.add(jsonTree);
                    arrayList2.add(entry2.getValue());
                    z11 |= jsonTree.isJsonArray() || jsonTree.isJsonObject();
                }
                if (z11) {
                    jsonWriter.beginArray();
                    while (i11 < arrayList.size()) {
                        jsonWriter.beginArray();
                        Streams.write((JsonElement) arrayList.get(i11), jsonWriter);
                        this.f112714c.write(jsonWriter, arrayList2.get(i11));
                        jsonWriter.endArray();
                        i11++;
                    }
                    jsonWriter.endArray();
                    return;
                }
                jsonWriter.beginObject();
                while (i11 < arrayList.size()) {
                    jsonWriter.name(m120412a((JsonElement) arrayList.get(i11)));
                    this.f112714c.write(jsonWriter, arrayList2.get(i11));
                    i11++;
                }
                jsonWriter.endObject();
                return;
            }
            jsonWriter.nullValue();
        }

        /* renamed from: a */
        private String m120412a(JsonElement jsonElement) {
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (asJsonPrimitive.isNumber()) {
                    return String.valueOf(asJsonPrimitive.getAsNumber());
                }
                if (asJsonPrimitive.isBoolean()) {
                    return Boolean.toString(asJsonPrimitive.getAsBoolean());
                }
                if (asJsonPrimitive.isString()) {
                    return asJsonPrimitive.getAsString();
                }
                throw new AssertionError();
            }
            if (jsonElement.isJsonNull()) {
                return "null";
            }
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    private TypeAdapter<?> m120410a(Gson gson, Type type) {
        return (type == Boolean.TYPE || type == Boolean.class) ? C29800m.f112763f : gson.getAdapter(TypeToken.get(type));
    }

    public C29794g(ConstructorConstructor constructorConstructor, boolean z11) {
        this.f112710a = constructorConstructor;
        this.f112711b = z11;
    }

    @Override // com.networkbench.com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) throws NoSuchMethodException, SecurityException {
        Type type = typeToken.getType();
        if (!Map.class.isAssignableFrom(typeToken.getRawType())) {
            return null;
        }
        Type[] mapKeyAndValueTypes = C$Gson$Types.getMapKeyAndValueTypes(type, C$Gson$Types.getRawType(type));
        return new a(gson, mapKeyAndValueTypes[0], m120410a(gson, mapKeyAndValueTypes[0]), mapKeyAndValueTypes[1], gson.getAdapter(TypeToken.get(mapKeyAndValueTypes[1])), this.f112710a.get(typeToken));
    }
}
