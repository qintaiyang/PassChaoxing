package com.chaoxing.aicore.persistent.message;

import android.text.TextUtils;
import p006a5.C0094d;
import p978u5.AbstractC40442a;
import p978u5.AbstractC40454m;
import p978u5.C40451j;
import p978u5.C40453l;
import p978u5.C40460s;
import p978u5.C40461t;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5810o {
    /* renamed from: b */
    public static boolean m19454b(AbstractC40454m message) {
        if ((message instanceof C40451j) || (message instanceof C40463v)) {
            return true;
        }
        return (message instanceof C40461t) && !m19456d((C40461t) message);
    }

    /* renamed from: d */
    public static boolean m19456d(C40461t message) {
        if (!(message instanceof C40460s) || TextUtils.isEmpty(((C40460s) message).m164531w0().getUrl())) {
            return !TextUtils.isEmpty(message.m164531w0().getMobileIframeUrl());
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m19453a(AbstractC40454m message) {
        if (message.m164488o() != AiPlatform.star && message.m164488o() != AiPlatform.coze && message.m164488o() != AiPlatform.robot) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m19455c(C40453l message) {
        if (message.m164437w0() != null && !TextUtils.isEmpty(message.m164437w0().getMobileIframeUrl())) {
            return true;
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m19457e(AbstractC40454m message) {
        if (message.m164488o() != AiPlatform.learning && message.m164488o() != AiPlatform.cx_chat && (message instanceof AbstractC40442a)) {
            if (message.m164476i() == null || message.m164476i().getDislike() == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m19458f(AbstractC40454m message) {
        if (C0094d.m405e().m19009k().m19061e() && message.mo164388H()) {
            return true;
        }
        return false;
    }
}
