package com.umeng.message.proguard;

import android.database.Cursor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31029b0 {

    /* renamed from: a */
    public final String f119771a;

    /* renamed from: b */
    public final int f119772b;

    /* renamed from: c */
    public final int f119773c;

    /* renamed from: d */
    public final int f119774d;

    /* renamed from: e */
    public final int f119775e;

    /* renamed from: f */
    public final int f119776f;

    /* renamed from: g */
    public final int f119777g;

    /* renamed from: h */
    public final int f119778h;

    /* renamed from: i */
    public final int f119779i;

    public C31029b0(Cursor cursor) {
        this.f119771a = cursor.getString(cursor.getColumnIndexOrThrow("MsgId"));
        this.f119772b = cursor.getInt(cursor.getColumnIndexOrThrow("MsgType"));
        this.f119773c = cursor.getInt(cursor.getColumnIndexOrThrow("NumDisplay"));
        this.f119774d = cursor.getInt(cursor.getColumnIndexOrThrow("NumOpenFull"));
        this.f119775e = cursor.getInt(cursor.getColumnIndexOrThrow("NumOpenTop"));
        this.f119776f = cursor.getInt(cursor.getColumnIndexOrThrow("NumOpenBottom"));
        this.f119777g = cursor.getInt(cursor.getColumnIndexOrThrow("NumClose"));
        this.f119778h = cursor.getInt(cursor.getColumnIndexOrThrow("NumDuration"));
        this.f119779i = cursor.getInt(cursor.getColumnIndexOrThrow("NumCustom"));
    }
}
