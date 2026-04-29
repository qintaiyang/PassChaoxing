package com.google.gson.internal.sql;

import com.google.gson.InterfaceC26948r;
import com.google.gson.internal.bind.DefaultDateTypeAdapter;
import java.sql.Timestamp;
import java.util.Date;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.sql.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26939a {

    /* renamed from: a */
    public static final boolean f101480a;

    /* renamed from: b */
    public static final DefaultDateTypeAdapter.AbstractC26878b<? extends Date> f101481b;

    /* renamed from: c */
    public static final DefaultDateTypeAdapter.AbstractC26878b<? extends Date> f101482c;

    /* renamed from: d */
    public static final InterfaceC26948r f101483d;

    /* renamed from: e */
    public static final InterfaceC26948r f101484e;

    /* renamed from: f */
    public static final InterfaceC26948r f101485f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.sql.a$a */
    public class a extends DefaultDateTypeAdapter.AbstractC26878b<java.sql.Date> {
        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC26878b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public java.sql.Date mo108101f(Date date) {
            return new java.sql.Date(date.getTime());
        }

        public a(Class cls) {
            super(cls);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.sql.a$b */
    public class b extends DefaultDateTypeAdapter.AbstractC26878b<Timestamp> {
        @Override // com.google.gson.internal.bind.DefaultDateTypeAdapter.AbstractC26878b
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public Timestamp mo108101f(Date date) {
            return new Timestamp(date.getTime());
        }

        public b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z11;
        try {
            Class.forName("java.sql.Date");
            z11 = true;
        } catch (ClassNotFoundException unused) {
            z11 = false;
        }
        f101480a = z11;
        if (z11) {
            f101481b = new a(java.sql.Date.class);
            f101482c = new b(Timestamp.class);
            f101483d = SqlDateTypeAdapter.f101474b;
            f101484e = SqlTimeTypeAdapter.f101476b;
            f101485f = SqlTimestampTypeAdapter.f101478b;
            return;
        }
        f101481b = null;
        f101482c = null;
        f101483d = null;
        f101484e = null;
        f101485f = null;
    }
}
