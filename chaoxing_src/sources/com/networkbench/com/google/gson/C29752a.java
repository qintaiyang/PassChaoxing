package com.networkbench.com.google.gson;

import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import p1136yw.C41784a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.com.google.gson.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C29752a implements JsonDeserializer<Date>, JsonSerializer<Date> {

    /* renamed from: a */
    private final DateFormat f112581a;

    /* renamed from: b */
    private final DateFormat f112582b;

    /* renamed from: c */
    private final DateFormat f112583c;

    public C29752a() {
        this(DateFormat.getDateTimeInstance(2, 2, Locale.US), DateFormat.getDateTimeInstance(2, 2));
    }

    @Override // com.networkbench.com.google.gson.JsonSerializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public JsonElement serialize(Date date, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonPrimitive jsonPrimitive;
        synchronized (this.f112582b) {
            jsonPrimitive = new JsonPrimitive(this.f112581a.format(date));
        }
        return jsonPrimitive;
    }

    public String toString() {
        return C29752a.class.getSimpleName() + '(' + this.f112582b.getClass().getSimpleName() + ')';
    }

    public C29752a(String str) {
        this(new SimpleDateFormat(str, Locale.US), new SimpleDateFormat(str));
    }

    public C29752a(int i11) {
        this(DateFormat.getDateInstance(i11, Locale.US), DateFormat.getDateInstance(i11));
    }

    @Override // com.networkbench.com.google.gson.JsonDeserializer
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Date deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) throws JsonParseException {
        if (jsonElement instanceof JsonPrimitive) {
            Date dateM120355a = m120355a(jsonElement);
            if (type == Date.class) {
                return dateM120355a;
            }
            if (type == Timestamp.class) {
                return new Timestamp(dateM120355a.getTime());
            }
            if (type == java.sql.Date.class) {
                return new java.sql.Date(dateM120355a.getTime());
            }
            throw new IllegalArgumentException(C29752a.class + " cannot deserialize to " + type);
        }
        throw new JsonParseException("The date should be a string value");
    }

    public C29752a(int i11, int i12) {
        this(DateFormat.getDateTimeInstance(i11, i12, Locale.US), DateFormat.getDateTimeInstance(i11, i12));
    }

    public C29752a(DateFormat dateFormat, DateFormat dateFormat2) {
        this.f112581a = dateFormat;
        this.f112582b = dateFormat2;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.US);
        this.f112583c = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(C41784a.f151568a));
    }

    /* renamed from: a */
    private Date m120355a(JsonElement jsonElement) {
        Date date;
        synchronized (this.f112582b) {
            try {
                try {
                    try {
                        date = this.f112582b.parse(jsonElement.getAsString());
                    } catch (ParseException unused) {
                        return this.f112581a.parse(jsonElement.getAsString());
                    }
                } catch (ParseException e11) {
                    throw new JsonSyntaxException(jsonElement.getAsString(), e11);
                }
            } catch (ParseException unused2) {
                return this.f112583c.parse(jsonElement.getAsString());
            }
        }
        return date;
    }
}
