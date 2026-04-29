package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.FieldNamingStrategy;
import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.Gson$$$Internal;
import com.networkbench.com.google.gson.JsonSyntaxException;
import com.networkbench.com.google.gson.TypeAdapter;
import com.networkbench.com.google.gson.TypeAdapterFactory;
import com.networkbench.com.google.gson.annotations.Adapt;
import com.networkbench.com.google.gson.annotations.SerializedName;
import com.networkbench.com.google.gson.internal.C$Gson$Types;
import com.networkbench.com.google.gson.internal.ConstructorConstructor;
import com.networkbench.com.google.gson.internal.Excluder;
import com.networkbench.com.google.gson.internal.ObjectConstructor;
import com.networkbench.com.google.gson.internal.Primitives;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonToken;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29796i implements TypeAdapterFactory {

    /* renamed from: a */
    private final ConstructorConstructor f112719a;

    /* renamed from: b */
    private final FieldNamingStrategy f112720b;

    /* renamed from: c */
    private final Excluder f112721c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.a.i$a */
    public static final class a<T> extends TypeAdapter<T> {

        /* renamed from: a */
        private final ObjectConstructor<T> f112728a;

        /* renamed from: b */
        private final Map<String, b> f112729b;

        private a(ObjectConstructor<T> objectConstructor, Map<String, b> map) {
            this.f112728a = objectConstructor;
            this.f112729b = map;
        }

        @Override // com.networkbench.com.google.gson.TypeAdapter
        public void write(JsonWriter jsonWriter, T t11) throws IOException {
            if (t11 == null) {
                jsonWriter.nullValue();
                return;
            }
            jsonWriter.beginObject();
            try {
                for (b bVar : this.f112729b.values()) {
                    if (bVar.f112731h) {
                        jsonWriter.name(bVar.f112730g);
                        bVar.mo120422a(jsonWriter, t11);
                    }
                }
                jsonWriter.endObject();
            } catch (IllegalAccessException unused) {
                throw new AssertionError();
            }
        }

        @Override // com.networkbench.com.google.gson.TypeAdapter
        public T read(JsonReader jsonReader) throws IOException {
            if (jsonReader.peek() == JsonToken.NULL) {
                jsonReader.nextNull();
                return null;
            }
            T tConstruct = this.f112728a.construct();
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    b bVar = this.f112729b.get(jsonReader.nextName());
                    if (bVar != null && bVar.f112732i) {
                        bVar.mo120421a(jsonReader, tConstruct);
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                return tConstruct;
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (IllegalStateException e12) {
                throw new JsonSyntaxException(e12);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.a.i$b */
    public static abstract class b {

        /* renamed from: g */
        final String f112730g;

        /* renamed from: h */
        final boolean f112731h;

        /* renamed from: i */
        final boolean f112732i;

        /* renamed from: a */
        public abstract void mo120421a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException;

        /* renamed from: a */
        public abstract void mo120422a(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException;

        public b(String str, boolean z11, boolean z12) {
            this.f112730g = str;
            this.f112731h = z11;
            this.f112732i = z12;
        }
    }

    /* renamed from: a */
    public boolean m120420a(Field field, boolean z11) {
        return (this.f112721c.excludeClass(field.getType(), z11) || this.f112721c.excludeField(field, z11)) ? false : true;
    }

    public C29796i(ConstructorConstructor constructorConstructor, FieldNamingStrategy fieldNamingStrategy, Excluder excluder) {
        this.f112719a = constructorConstructor;
        this.f112720b = fieldNamingStrategy;
        this.f112721c = excluder;
    }

    /* renamed from: a */
    private String m120418a(Field field) {
        SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
        return serializedName == null ? this.f112720b.translateName(field) : serializedName.value();
    }

    @Override // com.networkbench.com.google.gson.TypeAdapterFactory
    public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        if (!Object.class.isAssignableFrom(rawType)) {
            return null;
        }
        a aVar = new a(this.f112719a.get(typeToken), m120419a(gson, (TypeToken<?>) typeToken, (Class<?>) rawType));
        Gson$$$Internal.addGeneratedTypeAdapter(gson, aVar);
        return aVar;
    }

    /* renamed from: a */
    private b m120417a(Gson gson, Field field, String str, TypeToken<?> typeToken, boolean z11, boolean z12) {
        return new b(str, z11, z12, gson, field, typeToken, Primitives.isPrimitive(typeToken.getRawType())) { // from class: com.networkbench.com.google.gson.internal.a.i.1

            /* renamed from: a */
            final TypeAdapter<?> f112722a;

            /* renamed from: b */
            final /* synthetic */ Gson f112723b;

            /* renamed from: c */
            final /* synthetic */ Field f112724c;

            /* renamed from: d */
            final /* synthetic */ TypeToken f112725d;

            /* renamed from: e */
            final /* synthetic */ boolean f112726e;

            @Override // com.networkbench.com.google.gson.internal.p433a.C29796i.b
            /* renamed from: a */
            public void mo120422a(JsonWriter jsonWriter, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
                new C29799l(this.f112723b, this.f112722a, this.f112725d.getType()).write(jsonWriter, this.f112724c.get(obj));
            }

            {
                this.f112723b = gson;
                this.f112724c = field;
                this.f112725d = typeToken;
                this.f112726e = z;
                this.f112722a = C29796i.this.m120415a(gson, field, (TypeToken<?>) typeToken);
            }

            @Override // com.networkbench.com.google.gson.internal.p433a.C29796i.b
            /* renamed from: a */
            public void mo120421a(JsonReader jsonReader, Object obj) throws IllegalAccessException, IOException, IllegalArgumentException {
                Object obj2 = this.f112722a.read(jsonReader);
                if (obj2 == null && this.f112726e) {
                    return;
                }
                this.f112724c.set(obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public TypeAdapter<?> m120415a(Gson gson, Field field, TypeToken<?> typeToken) {
        TypeAdapter<?> adapter = gson.getAdapter(typeToken);
        if (!Gson$$$Internal.isGeneratedTypeAdapter(gson, adapter) || !field.isAnnotationPresent(Adapt.class)) {
            return adapter;
        }
        return C29788a.m120396a(gson, this.f112719a, (Adapt) field.getAnnotation(Adapt.class));
    }

    /* renamed from: a */
    private Map<String, b> m120419a(Gson gson, TypeToken<?> typeToken, Class<?> cls) throws SecurityException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!cls.isInterface()) {
            Type type = typeToken.getType();
            TypeToken<?> typeToken2 = typeToken;
            Class<?> rawType = cls;
            while (rawType != Object.class) {
                for (Field field : rawType.getDeclaredFields()) {
                    boolean zM120420a = m120420a(field, true);
                    boolean zM120420a2 = m120420a(field, false);
                    if (zM120420a || zM120420a2) {
                        field.setAccessible(true);
                        b bVarM120417a = m120417a(gson, field, m120418a(field), TypeToken.get(C$Gson$Types.resolve(typeToken2.getType(), rawType, field.getGenericType())), zM120420a, zM120420a2);
                        b bVar = (b) linkedHashMap.put(bVarM120417a.f112730g, bVarM120417a);
                        if (bVar != null) {
                            throw new IllegalArgumentException(type + " declares multiple JSON fields named " + bVar.f112730g);
                        }
                    }
                }
                typeToken2 = TypeToken.get(C$Gson$Types.resolve(typeToken2.getType(), rawType, rawType.getGenericSuperclass()));
                rawType = typeToken2.getRawType();
            }
        }
        return linkedHashMap;
    }
}
