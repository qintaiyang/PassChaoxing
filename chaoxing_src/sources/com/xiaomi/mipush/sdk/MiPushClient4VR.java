package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C32049gs;
import com.xiaomi.push.C32062he;
import com.xiaomi.push.EnumC32036gf;
import com.xiaomi.push.EnumC32046gp;
import com.xiaomi.push.service.C32156aj;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class MiPushClient4VR {
    public static void uploadData(Context context, String str) {
        C32062he c32062he = new C32062he();
        c32062he.m130199c(EnumC32046gp.VRUpload.f123192a);
        c32062he.m130195b(C31844b.m128356a(context).m128360a());
        c32062he.m130203d(context.getPackageName());
        c32062he.m130190a("data", str);
        c32062he.m130182a(C32156aj.m130823a());
        C31863u.m128507a(context).m128539a((C31863u) c32062he, EnumC32036gf.Notification, (C32049gs) null);
    }
}
