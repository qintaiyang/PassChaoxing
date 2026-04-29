package com.chaoxing.aicore.platform.star.session;

import a5.d;
import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.request.C5403s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p286n4.C6284a;
import p286n4.C6289f;
import p286n4.InterfaceC6286c;
import p343s5.C7202o;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.session.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5345c {

    /* renamed from: a */
    public static final int f15423a = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.c$a */
    public class a extends C6289f<List<AbstractC7384m>> {
        @Override // p286n4.C6289f, p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<List<AbstractC7384m>> callData) {
            List<AbstractC7384m> data = callData.getData();
            if (data != null && !data.isEmpty()) {
                for (AbstractC7384m abstractC7384m : data) {
                    MessageSetting messageSetting = new MessageSetting();
                    messageSetting.m16095i(false);
                    messageSetting.m16094h(MessageSetting.Part.extra);
                    MessageCenter.m16064q().m16069E(abstractC7384m, messageSetting);
                }
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ List m16404a(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC7384m abstractC7384mM16407d = m16407d((AiSession) it.next());
            if (abstractC7384mM16407d != null) {
                arrayList.add(abstractC7384mM16407d);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static void m16405b(AiSession session) {
        if (session != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(session);
            m16408e(arrayList);
        }
    }

    /* renamed from: c */
    public static void m16406c() {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : C5343a.m16396c()) {
            if (!C5343a.m16399f(aiSession)) {
                arrayList.add(aiSession);
            }
        }
        m16408e(arrayList);
    }

    /* renamed from: k */
    public static void m16414k(AiCozeConfig coze, String sessionId) {
        if (coze == null || sessionId == null || !TextUtils.equals(C5178f.m15852g().m15857h(coze.getRobotId()), sessionId)) {
            return;
        }
        C5178f.m15852g().m15861n(coze.getRobotId());
    }

    /* renamed from: m */
    public static void m16416m(AbstractC7384m message, C5403s param) {
        if (param.f15677j == AiPlatform.star && !Objects.equals(AiCoze.fallback.config(), param.f15670c)) {
            List<AiSession> listM16413j = m16413j();
            AiSession aiSessionM16409f = m16409f(listM16413j, param.f15670c);
            if (aiSessionM16409f == null || !TextUtils.equals(aiSessionM16409f.getSessionId(), param.f15673f)) {
                AiCozeConfig aiCozeConfig = param.f15670c;
                String str = param.f15673f;
                AiSession aiSessionM16401h = C5343a.m16401h(2);
                aiSessionM16401h.setSessionId(str);
                aiSessionM16401h.setCozeConfig(aiCozeConfig);
                if (aiSessionM16409f != null) {
                    m16405b(aiSessionM16409f);
                } else if (listM16413j.size() >= 3) {
                    m16405b(listM16413j.get(0));
                }
                m16415l(aiSessionM16401h);
                MessageExtra messageExtra = message.m24698i() == null ? new MessageExtra() : message.m24698i();
                messageExtra.setSessionStatus(1);
                messageExtra.setSessionName(aiCozeConfig.getRobotName());
                message.m24679X(messageExtra);
            }
        }
    }

    /* renamed from: p */
    public static void m16419p(AbstractC7384m message, C5403s param) {
        AiRobotConfig aiRobotConfig = param.f15669b;
        AiRobotConfig aiRobotConfigM19698m = d.e().m19698m();
        if (aiRobotConfigM19698m != null && TextUtils.equals(aiRobotConfigM19698m.getRobotId(), aiRobotConfig.getRobotId()) && TextUtils.equals(aiRobotConfigM19698m.getRobotAppId(), aiRobotConfig.getRobotAppId())) {
            return;
        }
        List<AiSession> listM16413j = m16413j();
        if (m16412i(listM16413j, aiRobotConfig) == null) {
            if (listM16413j.size() >= 3) {
                m16405b(listM16413j.get(0));
            }
            AiSession aiSessionM16401h = C5343a.m16401h(3);
            aiSessionM16401h.setSessionId(UUID.randomUUID().toString());
            aiSessionM16401h.setRobotConfig(aiRobotConfig);
            m16415l(aiSessionM16401h);
            MessageExtra messageExtra = message.m24698i() == null ? new MessageExtra() : message.m24698i();
            messageExtra.setSessionStatus(1);
            messageExtra.setSessionName(aiRobotConfig.getRobotName());
            message.m24679X(messageExtra);
            message.m24716r0(aiSessionM16401h.getSessionId());
        }
    }

    /* renamed from: d */
    public static AbstractC7384m m16407d(@NonNull AiSession session) throws Exception {
        AbstractC7384m abstractC7384mM24136s;
        MessageExtra messageExtraM24698i;
        Application applicationG = a5.b.f().g();
        String strName = AiPlatform.star.name();
        if (session.getType() != 1 && session.getType() != 4) {
            if (session.getType() == 3) {
                abstractC7384mM24136s = C7202o.m24137t(applicationG, session.getRobotId(), strName);
            } else if (session.getType() == 2) {
                abstractC7384mM24136s = C7202o.m24135r(applicationG, session.getRobotId(), session.getSessionId(), strName);
            } else {
                abstractC7384mM24136s = null;
            }
        } else {
            abstractC7384mM24136s = C7202o.m24136s(applicationG, session.getSessionId(), strName);
        }
        if (abstractC7384mM24136s == null) {
            return null;
        }
        if (abstractC7384mM24136s.m24698i() == null) {
            messageExtraM24698i = new MessageExtra();
        } else {
            messageExtraM24698i = abstractC7384mM24136s.m24698i();
        }
        messageExtraM24698i.setSessionEndStatus(2);
        messageExtraM24698i.setSessionName(session.getSessionName());
        if (!C7202o.m24116O(applicationG, abstractC7384mM24136s.m24700j(), messageExtraM24698i)) {
            return null;
        }
        return abstractC7384mM24136s;
    }

    /* renamed from: e */
    public static void m16408e(@NonNull final List<AiSession> sessions) {
        if (sessions.isEmpty()) {
            return;
        }
        C5343a.m16394a(sessions);
        for (AiSession aiSession : sessions) {
            if (aiSession.getType() == 2) {
                m16414k(aiSession.getCozeConfig(), aiSession.getSessionId());
            }
        }
        C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.platform.star.session.b
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C5345c.m16404a(sessions);
            }
        }).mo20990a(new a());
    }

    /* renamed from: f */
    public static AiSession m16409f(List<AiSession> sessionList, AiCozeConfig coze) {
        if (sessionList.isEmpty()) {
            return null;
        }
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == 2 && Objects.equals(aiSession.getCozeConfig(), coze)) {
                return aiSession;
            }
        }
        return null;
    }

    /* renamed from: g */
    public static AiSession m16410g(List<AiSession> sessionList, AiSession newSession) {
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == newSession.getType()) {
                CustomSessionData customSessionData = aiSession.getCustomSessionData();
                CustomSessionData customSessionData2 = aiSession.getCustomSessionData();
                if (customSessionData != null && customSessionData2 != null && TextUtils.equals(customSessionData.getId(), customSessionData2.getId())) {
                    return aiSession;
                }
            }
        }
        return null;
    }

    /* renamed from: h */
    public static AiSession m16411h(List<AiSession> sessionList) {
        if (sessionList.isEmpty()) {
            return null;
        }
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == 1) {
                return aiSession;
            }
        }
        return null;
    }

    /* renamed from: i */
    public static AiSession m16412i(List<AiSession> sessionList, AiRobotConfig robot) {
        if (sessionList.isEmpty()) {
            return null;
        }
        for (AiSession aiSession : sessionList) {
            if (aiSession.getType() == 3 && TextUtils.equals(aiSession.getRobotId(), robot.getRobotId())) {
                return aiSession;
            }
        }
        return null;
    }

    /* renamed from: j */
    public static List<AiSession> m16413j() {
        return C5343a.m16398e();
    }

    /* renamed from: l */
    public static void m16415l(AiSession session) {
        C5343a.m16402i(session);
    }

    /* renamed from: n */
    public static void m16417n(AiSession newSession) {
        List<AiSession> listM16413j = m16413j();
        AiSession aiSessionM16410g = m16410g(listM16413j, newSession);
        if (aiSessionM16410g != null) {
            m16405b(aiSessionM16410g);
        } else if (listM16413j.size() >= 3) {
            m16405b(listM16413j.get(0));
        }
        m16415l(newSession);
    }

    /* renamed from: o */
    public static void m16418o(AiSession newSession) {
        List<AiSession> listM16413j = m16413j();
        AiSession aiSessionM16411h = m16411h(listM16413j);
        if (aiSessionM16411h != null) {
            m16405b(aiSessionM16411h);
        } else if (listM16413j.size() >= 3) {
            m16405b(listM16413j.get(0));
        }
        m16415l(newSession);
    }
}
