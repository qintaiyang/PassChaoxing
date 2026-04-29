package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31921bz {

    /* renamed from: a */
    private static String f122113a;

    /* renamed from: a */
    private static SimpleDateFormat f122114a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f122114a = simpleDateFormat;
        f122113a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* renamed from: a */
    public static C32040gj m128858a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C32040gj c32040gj = new C32040gj();
        c32040gj.m129881d("category_push_stat");
        c32040gj.m129862a("push_sdk_stat_channel");
        c32040gj.m129861a(1L);
        c32040gj.m129873b(str);
        c32040gj.m129864a(true);
        c32040gj.m129872b(System.currentTimeMillis());
        c32040gj.m129889g(C31909bn.m128813a(context).m128820a());
        c32040gj.m129884e("com.xiaomi.xmsf");
        c32040gj.m129887f("");
        c32040gj.m129877c("push_stat");
        return c32040gj;
    }
}
