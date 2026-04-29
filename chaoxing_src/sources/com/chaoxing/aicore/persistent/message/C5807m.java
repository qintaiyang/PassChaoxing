package com.chaoxing.aicore.persistent.message;

import android.net.Uri;
import com.chaoxing.aicore.coze.bean.CozeMessageData;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.data.AiCmdData;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.persistent.message.model.AiAnswerWaitMessage;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.AiTipMessage;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import java.util.List;
import java.util.UUID;
import p777n5.C37876b;
import p978u5.AbstractC40462u;
import p978u5.C40443b;
import p978u5.C40444c;
import p978u5.C40446e;
import p978u5.C40447f;
import p978u5.C40448g;
import p978u5.C40449h;
import p978u5.C40450i;
import p978u5.C40451j;
import p978u5.C40452k;
import p978u5.C40453l;
import p978u5.C40455n;
import p978u5.C40456o;
import p978u5.C40458q;
import p978u5.C40459r;
import p978u5.C40460s;
import p978u5.C40461t;
import p978u5.C40463v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5807m {

    /* renamed from: a */
    public static final String f17072a = "uid_robot";

    /* renamed from: b */
    public static final String f17073b = "guest";

    /* renamed from: c */
    public static final String f17074c = "TEXT";

    /* renamed from: d */
    public static final String f17075d = "LLM_TEXT";

    /* renamed from: e */
    public static final String f17076e = "TASK_FLOW_V3";

    /* renamed from: f */
    public static final String f17077f = "MENU";

    /* renamed from: g */
    public static final String f17078g = "RICH_TEXT";

    /* renamed from: a */
    public static C40447f m19381a(AiData data, String title, String logo, String json) {
        C40447f c40447f = new C40447f();
        c40447f.m164458Y(UUID.randomUUID().toString());
        AiCmdData aiCmdData = new AiCmdData();
        aiCmdData.setData(data);
        AiResource aiResource = new AiResource();
        aiResource.setTitle(title);
        aiResource.setLogo(logo);
        aiResource.setExtJson(json);
        aiCmdData.setAiResource(aiResource);
        c40447f.m164400y0(aiCmdData);
        return c40447f;
    }

    /* renamed from: b */
    public static C40448g m19382b(AiData data, Uri uri) {
        C40448g c40448g = new C40448g(data);
        c40448g.m164458Y(UUID.randomUUID().toString());
        c40448g.m164402A0(uri);
        c40448g.m164406z0(C37876b.m155857b());
        return c40448g;
    }

    /* renamed from: c */
    public static AiErrorMessage m19383c(AiErrorMessage.ErrorType errorType) {
        AiErrorMessage aiErrorMessage = new AiErrorMessage();
        aiErrorMessage.m19433A0(errorType);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        aiErrorMessage.m164457X(messageExtra);
        return aiErrorMessage;
    }

    /* renamed from: d */
    public static C40449h m19384d(String msgId) {
        C40449h c40449h = new C40449h();
        c40449h.m164458Y(msgId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c40449h.m164457X(messageExtra);
        return c40449h;
    }

    /* renamed from: e */
    public static C40450i m19385e(String msgId) {
        C40450i c40450i = new C40450i();
        c40450i.m164458Y(msgId);
        return c40450i;
    }

    /* renamed from: f */
    public static C40451j m19386f(AiData data) {
        C40451j c40451j = new C40451j(data);
        c40451j.m164458Y(UUID.randomUUID().toString());
        return c40451j;
    }

    /* renamed from: g */
    public static C40452k m19387g(String msgId) {
        C40452k c40452k = new C40452k();
        c40452k.m164458Y(msgId);
        return c40452k;
    }

    /* renamed from: h */
    public static C40453l m19388h(AiData data) {
        C40453l c40453l = new C40453l();
        c40453l.m164458Y(UUID.randomUUID().toString());
        c40453l.m164438x0(data);
        return c40453l;
    }

    /* renamed from: i */
    public static C40455n m19389i(AiData data) {
        C40455n c40455n = new C40455n();
        c40455n.m164458Y(UUID.randomUUID().toString());
        c40455n.m164506x0(data);
        return c40455n;
    }

    /* renamed from: j */
    public static C40456o m19390j(List<AiNoticeCache> dataList) {
        C40456o c40456o = new C40456o();
        c40456o.m164458Y(UUID.randomUUID().toString());
        c40456o.m164508x0(dataList);
        return c40456o;
    }

    /* renamed from: k */
    public static C40459r m19391k(String msgId) {
        C40459r c40459r = new C40459r();
        c40459r.m164458Y(msgId);
        return c40459r;
    }

    /* renamed from: l */
    public static C40460s m19392l(AiData data) {
        C40460s c40460s = new C40460s(data);
        c40460s.m164458Y(UUID.randomUUID().toString());
        return c40460s;
    }

    /* renamed from: m */
    public static C40461t m19393m(AiData data) {
        C40461t c40461t = new C40461t(data);
        c40461t.m164458Y(UUID.randomUUID().toString());
        return c40461t;
    }

    /* renamed from: n */
    public static C40461t m19394n(String text) {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        aiData.setAnswer(text);
        return m19393m(aiData);
    }

    /* renamed from: o */
    public static AiAnswerWaitMessage m19395o() {
        AiAnswerWaitMessage aiAnswerWaitMessage = new AiAnswerWaitMessage();
        aiAnswerWaitMessage.m164458Y(UUID.randomUUID().toString());
        return aiAnswerWaitMessage;
    }

    /* renamed from: p */
    public static C40443b m19396p(AiAgentFile agentFile) {
        C40443b c40443b = new C40443b();
        c40443b.m164458Y(UUID.randomUUID().toString());
        c40443b.m164385D0(agentFile);
        return c40443b;
    }

    /* renamed from: q */
    public static C40444c m19397q(AiAgentImage agentImage) {
        C40444c c40444c = new C40444c();
        c40444c.m164458Y(UUID.randomUUID().toString());
        c40444c.m164387D0(agentImage);
        return c40444c;
    }

    /* renamed from: r */
    public static C40446e m19398r(String text) {
        C40446e c40446e = new C40446e();
        c40446e.m164458Y(UUID.randomUUID().toString());
        c40446e.m164396D0().setAsk(text);
        return c40446e;
    }

    /* renamed from: s */
    public static AbstractC40462u m19399s(CozeMessageData data) {
        C40463v c40463v = new C40463v(data);
        c40463v.m164458Y(UUID.randomUUID().toString());
        return c40463v;
    }

    /* renamed from: t */
    public static ImageGalleryMessage m19400t(String msgId, List<AiAgentImage> imageList) {
        ImageGalleryMessage imageGalleryMessage = new ImageGalleryMessage();
        imageGalleryMessage.m164458Y(msgId);
        imageGalleryMessage.m19441A0(imageList);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        imageGalleryMessage.m164457X(messageExtra);
        return imageGalleryMessage;
    }

    /* renamed from: u */
    public static C40447f m19401u() {
        C40447f c40447f = new C40447f();
        c40447f.m164458Y(UUID.randomUUID().toString());
        c40447f.m164401z0(false);
        return c40447f;
    }

    /* renamed from: v */
    public static C40458q m19402v(String waitMsgId) {
        C40458q c40458q = new C40458q();
        c40458q.m164458Y(waitMsgId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c40458q.m164457X(messageExtra);
        return c40458q;
    }

    /* renamed from: w */
    public static AiTipMessage m19403w(String msgId) {
        AiTipMessage aiTipMessage = new AiTipMessage();
        aiTipMessage.m164458Y(msgId);
        return aiTipMessage;
    }
}
