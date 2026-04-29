package com.umeng.message.proguard;

import android.database.Cursor;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.b1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31030b1 {

    /* renamed from: a */
    public final String f119780a;

    /* renamed from: b */
    public final long f119781b;

    /* renamed from: c */
    public final int f119782c;

    public C31030b1(Cursor cursor) {
        this.f119780a = cursor.getString(cursor.getColumnIndex("MsgId"));
        this.f119781b = cursor.getLong(cursor.getColumnIndex("Time"));
        this.f119782c = cursor.getInt(cursor.getColumnIndex("ActionType"));
    }
}
