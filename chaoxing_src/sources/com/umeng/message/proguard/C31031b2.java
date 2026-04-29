package com.umeng.message.proguard;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.umeng.message.common.UPLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.b2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31031b2 {

    /* renamed from: b */
    public static C31031b2 f119783b;

    /* renamed from: a */
    public final Context f119784a;

    public C31031b2(Context context) {
        this.f119784a = context.getApplicationContext();
    }

    /* renamed from: a */
    public final void m126666a(String str, int i11, long j11) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolver = this.f119784a.getContentResolver();
            Uri uriM126906d = AbstractC31303y6.m126906d(this.f119784a);
            ContentValues contentValues = new ContentValues();
            contentValues.put("MsgId", str);
            contentValues.put("Time", Long.valueOf(j11));
            contentValues.put("ActionType", Integer.valueOf(i11));
            contentResolver.insert(uriM126906d, contentValues);
        } catch (Exception e11) {
            UPLog.m126625e("MsgLog", e11);
        }
    }
}
