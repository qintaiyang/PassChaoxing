package com.networkbench.com.google.gson.internal.p433a;

import com.networkbench.com.google.gson.Gson;
import com.networkbench.com.google.gson.JsonSyntaxException;
import com.networkbench.com.google.gson.TypeAdapter;
import com.networkbench.com.google.gson.TypeAdapterFactory;
import com.networkbench.com.google.gson.reflect.TypeToken;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonToken;
import com.networkbench.com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.internal.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C29791d extends TypeAdapter<Date> {

    /* renamed from: a */
    public static final TypeAdapterFactory f112698a = new TypeAdapterFactory() { // from class: com.networkbench.com.google.gson.internal.a.d.1
        @Override // com.networkbench.com.google.gson.TypeAdapterFactory
        public <T> TypeAdapter<T> create(Gson gson, TypeToken<T> typeToken) {
            if (typeToken.getRawType() == Date.class) {
                return new C29791d();
            }
            return null;
        }
    };

    /* renamed from: b */
    private final DateFormat f112699b = DateFormat.getDateTimeInstance(2, 2, Locale.US);

    /* renamed from: c */
    private final DateFormat f112700c = DateFormat.getDateTimeInstance(2, 2);

    /* renamed from: d */
    private final DateFormat f112701d = m120399a();

    /* renamed from: a */
    private static DateFormat m120399a() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
        return simpleDateFormat;
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        return m120400a(jsonReader.nextString());
    }

    /* renamed from: a */
    private synchronized Date m120400a(String str) {
        try {
            try {
                try {
                } catch (ParseException unused) {
                    return this.f112701d.parse(str);
                }
            } catch (ParseException e11) {
                throw new JsonSyntaxException(str, e11);
            }
        } catch (ParseException unused2) {
            return this.f112699b.parse(str);
        }
        return this.f112700c.parse(str);
    }

    @Override // com.networkbench.com.google.gson.TypeAdapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized void write(JsonWriter jsonWriter, Date date) throws IOException {
        if (date == null) {
            jsonWriter.nullValue();
        } else {
            jsonWriter.value(this.f112699b.format(date));
        }
    }
}
