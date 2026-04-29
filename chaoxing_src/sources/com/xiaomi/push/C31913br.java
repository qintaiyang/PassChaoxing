package com.xiaomi.push;

import android.content.Context;
import android.database.Cursor;
import com.xiaomi.push.C31918bw;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.br */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31913br extends C31918bw.b<Long> {

    /* renamed from: a */
    private long f122081a;

    /* renamed from: a */
    private String f122082a;

    /* renamed from: a */
    public static C31913br m128829a(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("count(*)");
        return new C31913br(str, arrayList, null, null, null, null, null, 0, "job to get count of all message");
    }

    public C31913br(String str, List<String> list, String str2, String[] strArr, String str3, String str4, String str5, int i11, String str6) {
        super(str, list, str2, strArr, str3, str4, str5, i11);
        this.f122081a = 0L;
        this.f122082a = str6;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xiaomi.push.C31918bw.b
    /* renamed from: a */
    public Long mo128830a(Context context, Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // com.xiaomi.push.C31918bw.b
    /* renamed from: a */
    public void mo128832a(Context context, List<Long> list) {
        if (context == null || list == null || list.size() <= 0) {
            return;
        }
        this.f122081a = list.get(0).longValue();
    }

    @Override // com.xiaomi.push.C31918bw.a
    /* renamed from: a */
    public Object mo128831a() {
        return Long.valueOf(this.f122081a);
    }
}
