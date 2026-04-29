package com.chaoxing.aicore.platform.star.session;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.SharedPreferencesC5136g;
import com.chaoxing.aicore.account.AiAccountManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.session.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5343a {

    /* renamed from: a */
    public static final long f15420a = 7200000;

    /* renamed from: b */
    public static final String f15421b = "cx_ai_voice_session";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.a$a */
    public class a extends ax.a<List<AiSession>> {
    }

    /* renamed from: d */
    public static List<AiSession> m16397d(List<AiSession> list) {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : list) {
            if (aiSession.isHasContext()) {
                arrayList.add(aiSession);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static List<AiSession> m16398e() {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : m16396c()) {
            if (m16399f(aiSession)) {
                arrayList.add(aiSession);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static boolean m16399f(AiSession session) {
        return session != null && System.currentTimeMillis() - session.getUpdateTime() < 7200000;
    }

    /* renamed from: g */
    public static String m16400g(String uid) {
        return uid + "_sessions";
    }

    /* renamed from: h */
    public static AiSession m16401h(int type) {
        AiSession aiSession = new AiSession(type);
        aiSession.setId(UUID.randomUUID().toString());
        aiSession.setCreateTime(System.currentTimeMillis());
        aiSession.setUpdateTime(System.currentTimeMillis());
        return aiSession;
    }

    /* renamed from: a */
    public static void m16394a(List<AiSession> sessions) {
        List<AiSession> listM16396c = m16396c();
        if (!listM16396c.isEmpty() && listM16396c.removeAll(sessions)) {
            m16403j(listM16396c);
        }
    }

    /* renamed from: b */
    public static AiSession m16395b(List<AiSession> sessionList) {
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == 1) {
                return aiSession;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: c */
    public static List<AiSession> m16396c() {
        List list;
        Application applicationG = a5.b.f().g();
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        ArrayList arrayList = new ArrayList();
        try {
            String string = SharedPreferencesC5136g.m15555h(applicationG, f15421b).getString(m16400g(uid), null);
            if (!TextUtils.isEmpty(string) && (list = (List) C7905a.m26114b(string, new a().g())) != null) {
                arrayList.addAll(list);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: i */
    public static void m16402i(@NonNull AiSession session) {
        List<AiSession> listM16396c = m16396c();
        listM16396c.add(session);
        m16403j(listM16396c);
    }

    /* renamed from: j */
    public static void m16403j(@NonNull List<AiSession> sessionList) {
        Application applicationG = a5.b.f().g();
        String uid = AiAccountManager.m15657c().m15659d().getUid();
        try {
            SharedPreferencesC5136g.m15555h(applicationG, f15421b).edit().putString(m16400g(uid), C7905a.m26119g(sessionList)).apply();
        } catch (Exception unused) {
        }
    }
}
