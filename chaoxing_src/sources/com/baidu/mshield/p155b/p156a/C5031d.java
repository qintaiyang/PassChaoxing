package com.baidu.mshield.p155b.p156a;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5042b;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.sec.privacy.p200f.C5335e;
import com.bumptech.glide.manager.C5552f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5031d {
    /* renamed from: b */
    public static boolean m15270b(Context context) {
        try {
            if (!C5335e.m16909a(context, new String[]{C5552f.f16373b})) {
                return true;
            }
            NetworkInfo networkInfoM15322a = C5042b.m15322a(context);
            if (networkInfoM15322a == null) {
                return false;
            }
            return networkInfoM15322a.isConnected();
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m15271c(Context context) {
        NetworkInfo networkInfoM15322a;
        try {
            if (!C5335e.m16909a(context, new String[]{C5552f.f16373b}) || (networkInfoM15322a = C5042b.m15322a(context)) == null) {
                return false;
            }
            return 1 == networkInfoM15322a.getType();
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
        }
        return false;
    }

    /* renamed from: a */
    public static String m15269a(Context context) {
        try {
            return C5043c.m15323a(context, context.getPackageName(), 0).versionName;
        } catch (Throwable th2) {
            C5036a.m15290a(th2);
            return "";
        }
    }
}
