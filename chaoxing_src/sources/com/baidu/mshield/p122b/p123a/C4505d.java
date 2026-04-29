package com.baidu.mshield.p122b.p123a;

import android.content.Context;
import android.net.NetworkInfo;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4516b;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.sec.privacy.p167f.C4809e;
import com.bumptech.glide.manager.C5026f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.b.a.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4505d {
    /* renamed from: b */
    public static boolean m11989b(Context context) {
        try {
            if (!C4809e.m13628a(context, new String[]{C5026f.f14646b})) {
                return true;
            }
            NetworkInfo networkInfoM12041a = C4516b.m12041a(context);
            if (networkInfoM12041a == null) {
                return false;
            }
            return networkInfoM12041a.isConnected();
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m11990c(Context context) {
        NetworkInfo networkInfoM12041a;
        try {
            if (!C4809e.m13628a(context, new String[]{C5026f.f14646b}) || (networkInfoM12041a = C4516b.m12041a(context)) == null) {
                return false;
            }
            return 1 == networkInfoM12041a.getType();
        } catch (Throwable th) {
            C4510a.m12009a(th);
        }
        return false;
    }

    /* renamed from: a */
    public static String m11988a(Context context) {
        try {
            return C4517c.m12042a(context, context.getPackageName(), 0).versionName;
        } catch (Throwable th) {
            C4510a.m12009a(th);
            return "";
        }
    }
}
