package com.umeng.message.proguard;

import android.os.Build;
import com.umeng.message.MessageSharedPrefs;
import com.umeng.message.entity.UMessage;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31308z0 {
    /* renamed from: a */
    public static void m126908a(C31259u6 c31259u6) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        C31309z1 c31309z1 = c31259u6.f120274b;
        if (c31309z1 != null) {
            Future future = c31309z1.f120296a;
            if (future != null) {
                try {
                    if (!future.isCancelled() && !future.isDone()) {
                        future.cancel(false);
                    }
                } catch (Throwable unused) {
                }
            }
            c31309z1.f120296a = null;
        }
        c31259u6.f120274b = null;
    }

    /* renamed from: b */
    public static void m126909b(C31259u6 c31259u6) {
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        UMessage uMessage = c31259u6.f120273a;
        if (c31259u6.f120274b == null && uMessage.isRepost()) {
            C31286x0.m126872b(MessageSharedPrefs.getInstance(AbstractC31313z5.m126914a()).f119613b.m126875a("re_pop_cfg"), String.valueOf(uMessage.getRepostCount()));
            C31309z1 c31309z1 = new C31309z1(c31259u6);
            c31309z1.f120296a = c31309z1.m126911a();
            c31259u6.f120274b = c31309z1;
        }
    }
}
