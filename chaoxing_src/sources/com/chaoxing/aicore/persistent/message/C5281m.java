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
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import java.util.List;
import java.util.UUID;
import p287n5.C6291b;
import p363u5.AbstractC7392u;
import p363u5.C7373b;
import p363u5.C7374c;
import p363u5.C7376e;
import p363u5.C7377f;
import p363u5.C7378g;
import p363u5.C7379h;
import p363u5.C7380i;
import p363u5.C7381j;
import p363u5.C7382k;
import p363u5.C7383l;
import p363u5.C7385n;
import p363u5.C7386o;
import p363u5.C7388q;
import p363u5.C7389r;
import p363u5.C7390s;
import p363u5.C7391t;
import p363u5.C7393v;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.persistent.message.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5281m {

    /* renamed from: a */
    public static final String f15345a = "uid_robot";

    /* renamed from: b */
    public static final String f15346b = "guest";

    /* renamed from: c */
    public static final String f15347c = "TEXT";

    /* renamed from: d */
    public static final String f15348d = "LLM_TEXT";

    /* renamed from: e */
    public static final String f15349e = "TASK_FLOW_V3";

    /* renamed from: f */
    public static final String f15350f = "MENU";

    /* renamed from: g */
    public static final String f15351g = "RICH_TEXT";

    /* renamed from: a */
    public static C7377f m16121a(AiData data, String title, String logo, String json) {
        C7377f c7377f = new C7377f();
        c7377f.m24680Y(UUID.randomUUID().toString());
        AiCmdData aiCmdData = new AiCmdData();
        aiCmdData.setData(data);
        AiResource aiResource = new AiResource();
        aiResource.setTitle(title);
        aiResource.setLogo(logo);
        aiResource.setExtJson(json);
        aiCmdData.setAiResource(aiResource);
        c7377f.m24622y0(aiCmdData);
        return c7377f;
    }

    /* renamed from: b */
    public static C7378g m16122b(AiData data, Uri uri) {
        C7378g c7378g = new C7378g(data);
        c7378g.m24680Y(UUID.randomUUID().toString());
        c7378g.m24624A0(uri);
        c7378g.m24628z0(C6291b.m20995b());
        return c7378g;
    }

    /* renamed from: c */
    public static AiErrorMessage m16123c(AiErrorMessage.ErrorType errorType) {
        AiErrorMessage aiErrorMessage = new AiErrorMessage();
        aiErrorMessage.m16173A0(errorType);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        aiErrorMessage.m24679X(messageExtra);
        return aiErrorMessage;
    }

    /* renamed from: d */
    public static C7379h m16124d(String msgId) {
        C7379h c7379h = new C7379h();
        c7379h.m24680Y(msgId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c7379h.m24679X(messageExtra);
        return c7379h;
    }

    /* renamed from: e */
    public static C7380i m16125e(String msgId) {
        C7380i c7380i = new C7380i();
        c7380i.m24680Y(msgId);
        return c7380i;
    }

    /* renamed from: f */
    public static C7381j m16126f(AiData data) {
        C7381j c7381j = new C7381j(data);
        c7381j.m24680Y(UUID.randomUUID().toString());
        return c7381j;
    }

    /* renamed from: g */
    public static C7382k m16127g(String msgId) {
        C7382k c7382k = new C7382k();
        c7382k.m24680Y(msgId);
        return c7382k;
    }

    /* renamed from: h */
    public static C7383l m16128h(AiData data) {
        C7383l c7383l = new C7383l();
        c7383l.m24680Y(UUID.randomUUID().toString());
        c7383l.m24660x0(data);
        return c7383l;
    }

    /* renamed from: i */
    public static C7385n m16129i(AiData data) {
        C7385n c7385n = new C7385n();
        c7385n.m24680Y(UUID.randomUUID().toString());
        c7385n.m24728x0(data);
        return c7385n;
    }

    /* renamed from: j */
    public static C7386o m16130j(List<AiNoticeCache> dataList) {
        C7386o c7386o = new C7386o();
        c7386o.m24680Y(UUID.randomUUID().toString());
        c7386o.m24730x0(dataList);
        return c7386o;
    }

    /* renamed from: k */
    public static C7389r m16131k(String msgId) {
        C7389r c7389r = new C7389r();
        c7389r.m24680Y(msgId);
        return c7389r;
    }

    /* renamed from: l */
    public static C7390s m16132l(AiData data) {
        C7390s c7390s = new C7390s(data);
        c7390s.m24680Y(UUID.randomUUID().toString());
        return c7390s;
    }

    /* renamed from: m */
    public static C7391t m16133m(AiData data) {
        C7391t c7391t = new C7391t(data);
        c7391t.m24680Y(UUID.randomUUID().toString());
        return c7391t;
    }

    /* renamed from: n */
    public static C7391t m16134n(String text) {
        AiData aiData = new AiData();
        aiData.setAnswerType(f15347c);
        aiData.setAnswer(text);
        return m16133m(aiData);
    }

    /* renamed from: o */
    public static AiAnswerWaitMessage m16135o() {
        AiAnswerWaitMessage aiAnswerWaitMessage = new AiAnswerWaitMessage();
        aiAnswerWaitMessage.m24680Y(UUID.randomUUID().toString());
        return aiAnswerWaitMessage;
    }

    /* renamed from: p */
    public static C7373b m16136p(AiAgentFile agentFile) {
        C7373b c7373b = new C7373b();
        c7373b.m24680Y(UUID.randomUUID().toString());
        c7373b.m24607D0(agentFile);
        return c7373b;
    }

    /* renamed from: q */
    public static C7374c m16137q(AiAgentImage agentImage) {
        C7374c c7374c = new C7374c();
        c7374c.m24680Y(UUID.randomUUID().toString());
        c7374c.m24609D0(agentImage);
        return c7374c;
    }

    /* renamed from: r */
    public static C7376e m16138r(String text) {
        C7376e c7376e = new C7376e();
        c7376e.m24680Y(UUID.randomUUID().toString());
        c7376e.m24618D0().setAsk(text);
        return c7376e;
    }

    /* renamed from: s */
    public static AbstractC7392u m16139s(CozeMessageData data) {
        C7393v c7393v = new C7393v(data);
        c7393v.m24680Y(UUID.randomUUID().toString());
        return c7393v;
    }

    /* renamed from: t */
    public static ImageGalleryMessage m16140t(String msgId, List<AiAgentImage> imageList) {
        ImageGalleryMessage imageGalleryMessage = new ImageGalleryMessage();
        imageGalleryMessage.m24680Y(msgId);
        imageGalleryMessage.m16181A0(imageList);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        imageGalleryMessage.m24679X(messageExtra);
        return imageGalleryMessage;
    }

    /* renamed from: u */
    public static C7377f m16141u() {
        C7377f c7377f = new C7377f();
        c7377f.m24680Y(UUID.randomUUID().toString());
        c7377f.m24623z0(false);
        return c7377f;
    }

    /* renamed from: v */
    public static C7388q m16142v(String waitMsgId) {
        C7388q c7388q = new C7388q();
        c7388q.m24680Y(waitMsgId);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c7388q.m24679X(messageExtra);
        return c7388q;
    }

    /* renamed from: w */
    public static AiTipMessage m16143w(String msgId) {
        AiTipMessage aiTipMessage = new AiTipMessage();
        aiTipMessage.m24680Y(msgId);
        return aiTipMessage;
    }
}
