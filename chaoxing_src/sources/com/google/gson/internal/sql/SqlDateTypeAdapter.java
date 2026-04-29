package com.google.gson.internal.sql;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class SqlDateTypeAdapter extends TypeAdapter<Date> {

    /* renamed from: b */
    public static final InterfaceC26948r f101474b = new InterfaceC26948r() { // from class: com.google.gson.internal.sql.SqlDateTypeAdapter.1
        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            if (c2815a.m2968f() != Date.class) {
                return null;
            }
            return new SqlDateTypeAdapter();
        }
    };

    /* renamed from: a */
    public final DateFormat f101475a;

    private SqlDateTypeAdapter() {
        this.f101475a = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Date date) throws IOException {
        String str;
        if (date == null) {
            c3033c.mo4761o0();
            return;
        }
        synchronized (this) {
            str = this.f101475a.format((java.util.Date) date);
        }
        c3033c.mo4749D0(str);
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Date mo18837e(C3031a c3031a) throws IOException {
        java.util.Date date;
        if (c3031a.mo4741y0() == JsonToken.NULL) {
            c3031a.mo4736u0();
            return null;
        }
        String strMo4739w0 = c3031a.mo4739w0();
        try {
            synchronized (this) {
                date = this.f101475a.parse(strMo4739w0);
            }
            return new Date(date.getTime());
        } catch (ParseException e11) {
            throw new JsonSyntaxException("Failed parsing '" + strMo4739w0 + "' as SQL Date; at path " + c3031a.mo4719f0(), e11);
        }
    }
}
