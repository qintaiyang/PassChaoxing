package p1062wu;

import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.C5906f;
import com.chaoxing.aicore.request.C5929s;
import p978u5.AbstractC40454m;
import p978u5.C40446e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wu.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41238c {

    /* renamed from: a */
    public static final String f149737a = "group_chat";

    /* renamed from: c */
    public static void m166791c(String answerId, String content, AiRobotConfig robot) {
        m166792d(answerId, content, robot, null);
    }

    /* renamed from: e */
    public static void m166793e(String answerId, String content, String atInfo, String ext, AiRobotConfig robot) {
        RequestExtra requestExtra = new RequestExtra();
        requestExtra.mo134988d(RequestExtra.f17161l, ext);
        requestExtra.mo134988d(RequestExtra.f17162m, atInfo);
        m166792d(answerId, content, robot, requestExtra);
    }

    /* renamed from: a */
    public static void m166789a() {
        C5906f.m19976r().mo19779a(new Object[0]);
    }

    /* renamed from: b */
    public static boolean m166790b(AbstractC40454m message) {
        return message.mo19405M();
    }

    /* renamed from: d */
    public static void m166792d(String answerId, String content, AiRobotConfig robot, RequestExtra extra) {
        AiAnswerWaitMessage aiAnswerWaitMessageM19395o = C5807m.m19395o();
        aiAnswerWaitMessageM19395o.m164458Y(answerId);
        aiAnswerWaitMessageM19395o.m164487n0(f149737a);
        AiPlatform aiPlatform = AiPlatform.cx_chat;
        aiAnswerWaitMessageM19395o.m164465c0(aiPlatform);
        MessageCenter.m19324q().m19338v(aiAnswerWaitMessageM19395o);
        C40446e c40446eM19398r = C5807m.m19398r(content);
        c40446eM19398r.m164465c0(aiPlatform);
        C5929s c5929s = new C5929s();
        c5929s.f17396b = robot;
        c5929s.f17403i = f149737a;
        c5929s.f17404j = aiPlatform;
        c5929s.f17402h.m134990f(extra);
        C5906f.m19976r().mo4551e(c40446eM19398r, answerId, c5929s);
    }
}
