package com.chaoxing.aicore.platform.star.session;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.preset.AiCoze;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.request.C5929s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p006a5.C0092b;
import p006a5.C0094d;
import p776n4.C37868a;
import p776n4.C37873f;
import p776n4.InterfaceC37870c;
import p942s5.C40005o;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.star.session.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5871c {

    /* renamed from: a */
    public static final int f17150a = 3;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.star.session.c$a */
    public class a extends C37873f<List<AbstractC40454m>> {
        @Override // p776n4.C37873f, p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<List<AbstractC40454m>> callData) {
            List<AbstractC40454m> data = callData.getData();
            if (data != null && !data.isEmpty()) {
                for (AbstractC40454m abstractC40454m : data) {
                    MessageSetting messageSetting = new MessageSetting();
                    messageSetting.m19355i(false);
                    messageSetting.m19354h(MessageSetting.Part.extra);
                    MessageCenter.m19324q().m19329E(abstractC40454m, messageSetting);
                }
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ List m19664a(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC40454m abstractC40454mM19667d = m19667d((AiSession) it.next());
            if (abstractC40454mM19667d != null) {
                arrayList.add(abstractC40454mM19667d);
            }
        }
        return arrayList;
    }

    /* renamed from: b */
    public static void m19665b(AiSession session) {
        if (session != null) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(session);
            m19668e(arrayList);
        }
    }

    /* renamed from: c */
    public static void m19666c() {
        ArrayList arrayList = new ArrayList();
        for (AiSession aiSession : C5869a.m19656c()) {
            if (!C5869a.m19659f(aiSession)) {
                arrayList.add(aiSession);
            }
        }
        m19668e(arrayList);
    }

    /* renamed from: k */
    public static void m19674k(AiCozeConfig coze, String sessionId) {
        if (coze == null || sessionId == null || !TextUtils.equals(C5704f.m19112g().m19117h(coze.getRobotId()), sessionId)) {
            return;
        }
        C5704f.m19112g().m19121n(coze.getRobotId());
    }

    /* renamed from: m */
    public static void m19676m(AbstractC40454m message, C5929s param) {
        if (param.f17404j == AiPlatform.star && !Objects.equals(AiCoze.fallback.config(), param.f17397c)) {
            List<AiSession> listM19673j = m19673j();
            AiSession aiSessionM19669f = m19669f(listM19673j, param.f17397c);
            if (aiSessionM19669f == null || !TextUtils.equals(aiSessionM19669f.getSessionId(), param.f17400f)) {
                AiCozeConfig aiCozeConfig = param.f17397c;
                String str = param.f17400f;
                AiSession aiSessionM19661h = C5869a.m19661h(2);
                aiSessionM19661h.setSessionId(str);
                aiSessionM19661h.setCozeConfig(aiCozeConfig);
                if (aiSessionM19669f != null) {
                    m19665b(aiSessionM19669f);
                } else if (listM19673j.size() >= 3) {
                    m19665b(listM19673j.get(0));
                }
                m19675l(aiSessionM19661h);
                MessageExtra messageExtra = message.m164476i() == null ? new MessageExtra() : message.m164476i();
                messageExtra.setSessionStatus(1);
                messageExtra.setSessionName(aiCozeConfig.getRobotName());
                message.m164457X(messageExtra);
            }
        }
    }

    /* renamed from: p */
    public static void m19679p(AbstractC40454m message, C5929s param) {
        AiRobotConfig aiRobotConfig = param.f17396b;
        AiRobotConfig aiRobotConfigM134027m = C0094d.m405e().m134027m();
        if (aiRobotConfigM134027m != null && TextUtils.equals(aiRobotConfigM134027m.getRobotId(), aiRobotConfig.getRobotId()) && TextUtils.equals(aiRobotConfigM134027m.getRobotAppId(), aiRobotConfig.getRobotAppId())) {
            return;
        }
        List<AiSession> listM19673j = m19673j();
        if (m19672i(listM19673j, aiRobotConfig) == null) {
            if (listM19673j.size() >= 3) {
                m19665b(listM19673j.get(0));
            }
            AiSession aiSessionM19661h = C5869a.m19661h(3);
            aiSessionM19661h.setSessionId(UUID.randomUUID().toString());
            aiSessionM19661h.setRobotConfig(aiRobotConfig);
            m19675l(aiSessionM19661h);
            MessageExtra messageExtra = message.m164476i() == null ? new MessageExtra() : message.m164476i();
            messageExtra.setSessionStatus(1);
            messageExtra.setSessionName(aiRobotConfig.getRobotName());
            message.m164457X(messageExtra);
            message.m164494r0(aiSessionM19661h.getSessionId());
        }
    }

    /* renamed from: d */
    public static AbstractC40454m m19667d(@NonNull AiSession session) throws Exception {
        AbstractC40454m abstractC40454mM162651s;
        MessageExtra messageExtraM164476i;
        Application applicationM385g = C0092b.m378f().m385g();
        String strName = AiPlatform.star.name();
        if (session.getType() != 1 && session.getType() != 4) {
            if (session.getType() == 3) {
                abstractC40454mM162651s = C40005o.m162652t(applicationM385g, session.getRobotId(), strName);
            } else if (session.getType() == 2) {
                abstractC40454mM162651s = C40005o.m162650r(applicationM385g, session.getRobotId(), session.getSessionId(), strName);
            } else {
                abstractC40454mM162651s = null;
            }
        } else {
            abstractC40454mM162651s = C40005o.m162651s(applicationM385g, session.getSessionId(), strName);
        }
        if (abstractC40454mM162651s == null) {
            return null;
        }
        if (abstractC40454mM162651s.m164476i() == null) {
            messageExtraM164476i = new MessageExtra();
        } else {
            messageExtraM164476i = abstractC40454mM162651s.m164476i();
        }
        messageExtraM164476i.setSessionEndStatus(2);
        messageExtraM164476i.setSessionName(session.getSessionName());
        if (!C40005o.m162631O(applicationM385g, abstractC40454mM162651s.m164478j(), messageExtraM164476i)) {
            return null;
        }
        return abstractC40454mM162651s;
    }

    /* renamed from: e */
    public static void m19668e(@NonNull final List<AiSession> sessions) {
        if (sessions.isEmpty()) {
            return;
        }
        C5869a.m19654a(sessions);
        for (AiSession aiSession : sessions) {
            if (aiSession.getType() == 2) {
                m19674k(aiSession.getCozeConfig(), aiSession.getSessionId());
            }
        }
        C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.platform.star.session.b
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C5871c.m19664a(sessions);
            }
        }).mo155842a(new a());
    }

    /* renamed from: f */
    public static AiSession m19669f(List<AiSession> sessionList, AiCozeConfig coze) {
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
    public static AiSession m19670g(List<AiSession> sessionList, AiSession newSession) {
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
    public static AiSession m19671h(List<AiSession> sessionList) {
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
    public static AiSession m19672i(List<AiSession> sessionList, AiRobotConfig robot) {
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
    public static List<AiSession> m19673j() {
        return C5869a.m19658e();
    }

    /* renamed from: l */
    public static void m19675l(AiSession session) {
        C5869a.m19662i(session);
    }

    /* renamed from: n */
    public static void m19677n(AiSession newSession) {
        List<AiSession> listM19673j = m19673j();
        AiSession aiSessionM19670g = m19670g(listM19673j, newSession);
        if (aiSessionM19670g != null) {
            m19665b(aiSessionM19670g);
        } else if (listM19673j.size() >= 3) {
            m19665b(listM19673j.get(0));
        }
        m19675l(newSession);
    }

    /* renamed from: o */
    public static void m19678o(AiSession newSession) {
        List<AiSession> listM19673j = m19673j();
        AiSession aiSessionM19671h = m19671h(listM19673j);
        if (aiSessionM19671h != null) {
            m19665b(aiSessionM19671h);
        } else if (listM19673j.size() >= 3) {
            m19665b(listM19673j.get(0));
        }
        m19675l(newSession);
    }
}
