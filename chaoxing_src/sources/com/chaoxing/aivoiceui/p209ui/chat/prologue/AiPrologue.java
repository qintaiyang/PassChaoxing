package com.chaoxing.aivoiceui.p209ui.chat.prologue;

import android.text.TextUtils;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p978u5.AbstractC40454m;
import p978u5.C40449h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AiPrologue {

    /* renamed from: a */
    public static final String f18295a = "cx_special_message_guide";

    /* renamed from: b */
    public static final String f18296b = "cx_special_message_guide2";

    /* renamed from: c */
    public static final String f18297c = "cx_special_message_student_affairs";

    /* renamed from: d */
    public static final String f18298d = "cx_special_message_course_ai_practice";

    /* renamed from: e */
    public static final long f18299e = 300;

    /* renamed from: f */
    public static final long f18300f = 900;

    /* renamed from: g */
    public static final Map<String, Boolean> f18301g = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        none,
        show,
        force_show
    }

    /* renamed from: d */
    public abstract boolean mo21394d();

    /* renamed from: f */
    public abstract boolean mo21396f();

    /* renamed from: h */
    public abstract String mo21398h();

    /* renamed from: a */
    public static void m21390a() {
        f18301g.clear();
    }

    /* renamed from: i */
    public boolean m21399i() {
        return f18301g.get(mo21398h()) == Boolean.TRUE;
    }

    /* renamed from: b */
    public static C40449h m21391b(String str, AiPlatform aiPlatform) {
        C40449h c40449hM19384d = C5807m.m19384d(str);
        c40449hM19384d.m164417K0(true);
        c40449hM19384d.m164418L0(true);
        c40449hM19384d.m164465c0(aiPlatform);
        return c40449hM19384d;
    }

    /* renamed from: c */
    public static C40449h m21392c(String str, AiPlatform aiPlatform) {
        C40449h c40449hM19384d = C5807m.m19384d(str);
        c40449hM19384d.m164413G0(1);
        c40449hM19384d.m164417K0(false);
        c40449hM19384d.m164418L0(true);
        c40449hM19384d.m164465c0(aiPlatform);
        return c40449hM19384d;
    }

    /* renamed from: j */
    public static void m21393j(List<AbstractC40454m> list) {
        AbstractC40454m abstractC40454m;
        AbstractC40454m abstractC40454m2 = null;
        boolean z11 = false;
        if (!list.isEmpty()) {
            abstractC40454m = list.get(0);
        } else {
            abstractC40454m = null;
        }
        if (abstractC40454m instanceof C40449h) {
            ((C40449h) abstractC40454m).m164418L0(true);
            if (list.size() > 1) {
                abstractC40454m2 = list.get(1);
            }
            if (abstractC40454m2 instanceof C40449h) {
                C40449h c40449h = (C40449h) abstractC40454m2;
                c40449h.m164418L0(false);
                if (c40449h.m164421y0() == 0) {
                    z11 = true;
                }
                c40449h.m164417K0(z11);
            }
        }
    }

    /* renamed from: g */
    public String m21397g() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (TextUtils.isEmpty(uid)) {
            return "guest";
        }
        return uid;
    }

    /* renamed from: k */
    public boolean m21400k(State state) {
        String strMo21398h = mo21398h();
        boolean z11 = false;
        if (TextUtils.isEmpty(strMo21398h)) {
            return false;
        }
        if (state == State.none) {
            f18301g.put(strMo21398h, Boolean.TRUE);
            return false;
        }
        if (state != State.force_show && f18301g.get(strMo21398h) == Boolean.TRUE) {
            return false;
        }
        boolean zMo21394d = mo21394d();
        boolean zMo21396f = mo21396f();
        mo21395e();
        Map<String, Boolean> map = f18301g;
        if (zMo21394d && zMo21396f) {
            z11 = true;
        }
        map.put(strMo21398h, Boolean.valueOf(z11));
        return true;
    }

    /* renamed from: e */
    public void mo21395e() {
    }
}
