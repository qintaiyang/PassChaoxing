package com.xiaomi.push;

import android.app.NotificationChannel;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32080hw;
import com.xiaomi.push.C32091ig;
import com.xiaomi.push.service.C32152af;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.hp */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32073hp {
    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> byte[] m130448a(T t11) {
        if (t11 == null) {
            return null;
        }
        try {
            return new C32079hv(new C32080hw.a()).m130469a(t11);
        } catch (C32078hu e11) {
            AbstractC31818b.m128229a("convertThriftObjectToBytes catch TException.", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static <T extends InterfaceC32074hq<T, ?>> void m130447a(T t11, byte[] bArr) {
        if (bArr != null) {
            new C32077ht(new C32091ig.a(true, true, bArr.length)).m130468a(t11, bArr);
            return;
        }
        throw new C32078hu("the message byte is empty.");
    }

    /* renamed from: a */
    public static short m130444a(Context context, C32059hb c32059hb) {
        C32049gs c32049gsM130145a = c32059hb.m130145a();
        return m130446a(context, c32059hb.f123428b, (c32049gsM130145a == null || c32049gsM130145a.m129978a() == null) ? null : c32049gsM130145a.m129978a().get("channel_id"));
    }

    /* renamed from: a */
    public static short m130445a(Context context, String str) {
        return m130446a(context, str, (String) null);
    }

    /* renamed from: a */
    public static short m130446a(Context context, String str, String str2) {
        return (short) (C32030g.m129810a(context, str, false).m129825a() + (C31872ad.m128577b(context) ? 4 : 0) + (C31872ad.m128576a(context) ? 8 : 0) + (C32152af.m130764a(context) ? 16 : 0) + m130443a(context, str, str2));
    }

    /* renamed from: a */
    private static int m130443a(Context context, String str, String str2) {
        C32152af c32152afM130756a;
        NotificationChannel notificationChannelM130768a;
        if (Build.VERSION.SDK_INT < 26 || context == null || TextUtils.isEmpty(str) || (c32152afM130756a = C32152af.m130756a(context, str)) == null || (notificationChannelM130768a = c32152afM130756a.m130768a(c32152afM130756a.m130771a(str2))) == null) {
            return 0;
        }
        return notificationChannelM130768a.getImportance() != 0 ? 32 : 64;
    }
}
