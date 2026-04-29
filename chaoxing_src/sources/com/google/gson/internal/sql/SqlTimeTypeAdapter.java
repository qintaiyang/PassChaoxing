package com.google.gson.internal.sql;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class SqlTimeTypeAdapter extends TypeAdapter<Time> {

    /* renamed from: b */
    public static final InterfaceC26948r f101476b = new InterfaceC26948r() { // from class: com.google.gson.internal.sql.SqlTimeTypeAdapter.1
        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            if (c2815a.m2968f() != Time.class) {
                return null;
            }
            return new SqlTimeTypeAdapter();
        }
    };

    /* renamed from: a */
    public final DateFormat f101477a;

    private SqlTimeTypeAdapter() {
        this.f101477a = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Time time) throws IOException {
        String str;
        if (time == null) {
            c3033c.mo4761o0();
            return;
        }
        synchronized (this) {
            str = this.f101477a.format((Date) time);
        }
        c3033c.mo4749D0(str);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Time mo18837e(C3031a c3031a) throws IOException {
        Time time;
        if (c3031a.mo4741y0() == JsonToken.NULL) {
            c3031a.mo4736u0();
            return null;
        }
        String strMo4739w0 = c3031a.mo4739w0();
        try {
            synchronized (this) {
                time = new Time(this.f101477a.parse(strMo4739w0).getTime());
            }
            return time;
        } catch (ParseException e11) {
            throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as SQL Time; at path " + c3031a.mo4719f0(), e11);
        }
    }
}
