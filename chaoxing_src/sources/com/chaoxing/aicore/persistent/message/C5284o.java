package com.chaoxing.aicore.persistent.message;

import android.text.TextUtils;
import p363u5.AbstractC7372a;
import p363u5.AbstractC7384m;
import p363u5.C7381j;
import p363u5.C7383l;
import p363u5.C7390s;
import p363u5.C7391t;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5284o {
    /* renamed from: b */
    public static boolean m16194b(AbstractC7384m message) {
        if ((message instanceof C7381j) || (message instanceof C7393v)) {
            return true;
        }
        return (message instanceof C7391t) && !m16196d((C7391t) message);
    }

    /* renamed from: d */
    public static boolean m16196d(C7391t message) {
        if (!(message instanceof C7390s) || TextUtils.isEmpty(((C7390s) message).m24753w0().getUrl())) {
            return !TextUtils.isEmpty(message.m24753w0().getMobileIframeUrl());
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m16193a(AbstractC7384m message) {
        if (message.m24710o() != AiPlatform.star && message.m24710o() != AiPlatform.coze && message.m24710o() != AiPlatform.robot) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m16195c(C7383l message) {
        if (message.m24659w0() != null && !TextUtils.isEmpty(message.m24659w0().getMobileIframeUrl())) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m16197e(AbstractC7384m message) {
        if (message.m24710o() != AiPlatform.learning && message.m24710o() != AiPlatform.cx_chat && (message instanceof AbstractC7372a)) {
            if (message.m24698i() == null || message.m24698i().getDislike() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m16198f(AbstractC7384m message) {
        if (a5.d.e().m15749k().m15801e() && message.mo24610H()) {
            return true;
        }
        return false;
    }
}
