package com.chaoxing.aicore.platform.star.session;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import ax.C2815a;
import com.chaoxing.aicommon.utils.SharedPreferencesC5662g;
import com.chaoxing.aicore.account.AiAccountManager;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p006a5.C0092b;
import p1145z4.C41869a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.session.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5869a {

    /* renamed from: a */
    public static final long f17147a = 7200000;

    /* renamed from: b */
    public static final String f17148b = "cx_ai_voice_session";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.a$a */
    public class a extends C2815a<List<AiSession>> {
    }

    /* renamed from: d */
    public static List<AiSession> m19657d(List<AiSession> list) {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : list) {
            if (aiSession.isHasContext()) {
                arrayList.add(aiSession);
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static List<AiSession> m19658e() {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : m19656c()) {
            if (m19659f(aiSession)) {
                arrayList.add(aiSession);
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static boolean m19659f(AiSession session) {
        return session != null && System.currentTimeMillis() - session.getUpdateTime() < 7200000;
    }

    /* renamed from: g */
    public static String m19660g(String uid) {
        return uid + "_sessions";
    }

    /* renamed from: h */
    public static AiSession m19661h(int type) {
        AiSession aiSession = new AiSession(type);
        aiSession.setId(UUID.randomUUID().toString());
        aiSession.setCreateTime(System.currentTimeMillis());
        aiSession.setUpdateTime(System.currentTimeMillis());
        return aiSession;
    }

    /* renamed from: a */
    public static void m19654a(List<AiSession> sessions) {
        List<AiSession> listM19656c = m19656c();
        if (!listM19656c.isEmpty() && listM19656c.removeAll(sessions)) {
            m19663j(listM19656c);
        }
    }

    /* renamed from: b */
    public static AiSession m19655b(List<AiSession> sessionList) {
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == 1) {
                return aiSession;
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: c */
    public static List<AiSession> m19656c() {
        List list;
        Application applicationM385g = C0092b.m378f().m385g();
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        ArrayList arrayList = new ArrayList();
        try {
            String string = SharedPreferencesC5662g.m18825h(applicationM385g, f17148b).getString(m19660g(uid), null);
            if (!TextUtils.isEmpty(string) && (list = (List) C41869a.m169302b(string, new a().m2969g())) != null) {
                arrayList.addAll(list);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    /* renamed from: i */
    public static void m19662i(@NonNull AiSession session) {
        List<AiSession> listM19656c = m19656c();
        listM19656c.add(session);
        m19663j(listM19656c);
    }

    /* renamed from: j */
    public static void m19663j(@NonNull List<AiSession> sessionList) {
        Application applicationM385g = C0092b.m378f().m385g();
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        try {
            SharedPreferencesC5662g.m18825h(applicationM385g, f17148b).edit().putString(m19660g(uid), C41869a.m169307g(sessionList)).apply();
        } catch (Exception unused) {
        }
    }
}
