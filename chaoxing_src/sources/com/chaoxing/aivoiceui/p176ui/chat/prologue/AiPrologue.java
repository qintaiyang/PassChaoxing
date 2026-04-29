package com.chaoxing.aivoiceui.p176ui.chat.prologue;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p363u5.AbstractC7384m;
import p363u5.C7379h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiPrologue {

    /* renamed from: a */
    public static final String f16568a = "cx_special_message_guide";

    /* renamed from: b */
    public static final String f16569b = "cx_special_message_guide2";

    /* renamed from: c */
    public static final String f16570c = "cx_special_message_student_affairs";

    /* renamed from: d */
    public static final String f16571d = "cx_special_message_course_ai_practice";

    /* renamed from: e */
    public static final long f16572e = 300;

    /* renamed from: f */
    public static final long f16573f = 900;

    /* renamed from: g */
    public static final Map<String, Boolean> f16574g = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        none,
        show,
        force_show
    }

    /* renamed from: d */
    public abstract boolean mo18144d();

    /* renamed from: f */
    public abstract boolean mo18146f();

    /* renamed from: h */
    public abstract String mo18148h();

    /* renamed from: a */
    public static void m18140a() {
        f16574g.clear();
    }

    /* renamed from: i */
    public boolean m18149i() {
        return f16574g.get(mo18148h()) == Boolean.TRUE;
    }

    /* renamed from: b */
    public static C7379h m18141b(String str, AiPlatform aiPlatform) {
        C7379h c7379hM16124d = C5281m.m16124d(str);
        c7379hM16124d.m24639K0(true);
        c7379hM16124d.m24640L0(true);
        c7379hM16124d.m24687c0(aiPlatform);
        return c7379hM16124d;
    }

    /* renamed from: c */
    public static C7379h m18142c(String str, AiPlatform aiPlatform) {
        C7379h c7379hM16124d = C5281m.m16124d(str);
        c7379hM16124d.m24635G0(1);
        c7379hM16124d.m24639K0(false);
        c7379hM16124d.m24640L0(true);
        c7379hM16124d.m24687c0(aiPlatform);
        return c7379hM16124d;
    }

    /* renamed from: j */
    public static void m18143j(List<AbstractC7384m> list) {
        AbstractC7384m abstractC7384m;
        AbstractC7384m abstractC7384m2 = null;
        boolean z9 = false;
        if (!list.isEmpty()) {
            abstractC7384m = list.get(0);
        } else {
            abstractC7384m = null;
        }
        if (abstractC7384m instanceof C7379h) {
            ((C7379h) abstractC7384m).m24640L0(true);
            if (list.size() > 1) {
                abstractC7384m2 = list.get(1);
            }
            if (abstractC7384m2 instanceof C7379h) {
                C7379h c7379h = (C7379h) abstractC7384m2;
                c7379h.m24640L0(false);
                if (c7379h.m24643y0() == 0) {
                    z9 = true;
                }
                c7379h.m24639K0(z9);
            }
        }
    }

    /* renamed from: g */
    public String m18147g() {
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        if (TextUtils.isEmpty(uid)) {
            return C5281m.f15346b;
        }
        return uid;
    }

    /* renamed from: k */
    public boolean m18150k(State state) {
        String strMo18148h = mo18148h();
        boolean z9 = false;
        if (TextUtils.isEmpty(strMo18148h)) {
            return false;
        }
        if (state == State.none) {
            f16574g.put(strMo18148h, Boolean.TRUE);
            return false;
        }
        if (state != State.force_show && f16574g.get(strMo18148h) == Boolean.TRUE) {
            return false;
        }
        boolean zMo18144d = mo18144d();
        boolean zMo18146f = mo18146f();
        mo18145e();
        Map<String, Boolean> map = f16574g;
        if (zMo18144d && zMo18146f) {
            z9 = true;
        }
        map.put(strMo18148h, Boolean.valueOf(z9));
        return true;
    }

    /* renamed from: e */
    public void mo18145e() {
    }
}
