package com.google.gson.internal.sql;

import ax.C2815a;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26948r;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class SqlTimestampTypeAdapter extends TypeAdapter<Timestamp> {

    /* renamed from: b */
    public static final InterfaceC26948r f101478b = new InterfaceC26948r() { // from class: com.google.gson.internal.sql.SqlTimestampTypeAdapter.1
        @Override // com.google.gson.InterfaceC26948r
        /* renamed from: a */
        public <T> TypeAdapter<T> mo108057a(Gson gson, C2815a<T> c2815a) {
            if (c2815a.m2968f() != Timestamp.class) {
                return null;
            }
            return new SqlTimestampTypeAdapter(gson.m107938u(Date.class));
        }
    };

    /* renamed from: a */
    public final TypeAdapter<Date> f101479a;

    public SqlTimestampTypeAdapter(TypeAdapter<Date> typeAdapter) {
        this.f101479a = typeAdapter;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public Timestamp mo18837e(C3031a c3031a) throws IOException {
        Date dateMo18837e = this.f101479a.mo18837e(c3031a);
        if (dateMo18837e != null) {
            return new Timestamp(dateMo18837e.getTime());
        }
        return null;
    }

    @Override // com.google.gson.TypeAdapter
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public void mo18838i(C3033c c3033c, Timestamp timestamp) throws IOException {
        this.f101479a.mo18838i(c3033c, timestamp);
    }
}
