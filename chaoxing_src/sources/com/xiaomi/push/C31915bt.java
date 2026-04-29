package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.xiaomi.push.C31918bw;
import me.C37737b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bt */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31915bt extends C31918bw.e {

    /* renamed from: a */
    private String f122084a;

    /* renamed from: a */
    public static C31915bt m128834a(Context context, String str, C32040gj c32040gj) {
        byte[] bArrM130448a = C32073hp.m130448a(c32040gj);
        if (bArrM130448a == null || bArrM130448a.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", c32040gj.m129882d());
        contentValues.put("messageItem", bArrM130448a);
        contentValues.put(C37737b.f139172f, C31909bn.m128813a(context).m128825b());
        contentValues.put("packageName", C31909bn.m128813a(context).m128820a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new C31915bt(str, contentValues, "a job build to insert message to db");
    }

    public C31915bt(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f122084a = str2;
    }
}
