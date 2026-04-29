package p248j6;

import android.text.TextUtils;
import anet.channel.strategy.dispatch.DispatchConstants;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5343a;
import com.chaoxing.aicore.platform.star.session.C5345c;
import com.chaoxing.aicore.platform.star.session.CustomSessionData;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5404t;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.CozeBaseRequester;
import com.chaoxing.aicore.request.RequesterType;
import com.chaoxing.aicore.request.agent.InterfaceC5356a;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.ImageStyle;
import com.chaoxing.android.log.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p238i6.C6030a;
import p278m6.C6238e;
import p331r4.C6757a;
import p352t4.C7255b;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7376e;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;
import retrofit2.InterfaceC6808f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6084a extends AbstractC5404t {

    /* renamed from: d */
    public static final String f18825d = "a";

    /* renamed from: e */
    public static final C6084a f18826e = new C6084a();

    /* renamed from: b */
    public final Map<String, InterfaceC6804d<?>> f18827b;

    /* renamed from: c */
    public final Map<String, ImageGalleryMessage> f18828c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j6.a$a */
    public class a implements InterfaceC6808f<AgentResponse<List<AiAgentImage>>> {

        /* renamed from: a */
        public final /* synthetic */ String f18829a;

        /* renamed from: b */
        public final /* synthetic */ C6030a f18830b;

        public a(final String val$answerId, final C6030a val$imageParam) {
            this.f18829a = val$answerId;
            this.f18830b = val$imageParam;
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: a */
        public void mo1968a(InterfaceC6804d<AgentResponse<List<AiAgentImage>>> call, Throwable throwable) {
            C6084a.this.f18827b.remove(this.f18829a);
            C6084a.this.m20437r(this.f18829a, this.f18830b);
            d.d().u().d(C6084a.f18825d, "onFailure:" + this.f18829a + "::" + throwable.getMessage());
        }

        @Override // retrofit2.InterfaceC6808f
        /* renamed from: b */
        public void mo1969b(InterfaceC6804d<AgentResponse<List<AiAgentImage>>> call, C6807e0<AgentResponse<List<AiAgentImage>>> response) {
            C6084a.this.f18827b.remove(this.f18829a);
            d.d().u().d(C6084a.f18825d, "response:" + this.f18829a + "::" + response);
            if (!response.m22286g() || response.m22282a() == null || response.m22282a().getCode() != 1 || response.m22282a().getData() == null || response.m22282a().getData().isEmpty()) {
                C6084a.this.m20437r(this.f18829a, this.f18830b);
            } else {
                C6084a.this.m20435p(this.f18829a, this.f18830b, response.m22282a().getData());
            }
            if (response.m22282a() != null) {
                d.d().u().d(C6084a.f18825d, "response:" + this.f18829a + "::" + C7905a.m26119g(response.m22282a()));
            }
        }
    }

    public C6084a() {
        super(RequesterType.agent_text_to_img);
        this.f18827b = new HashMap();
        this.f18828c = new ConcurrentHashMap();
    }

    /* renamed from: k */
    public static String m20428k(String question, String size, String style, long time) {
        return C6757a.m22190b(question + size + style + "~1LjEgl#B4$M%5K^&4$M%A" + time);
    }

    /* renamed from: m */
    public static String m20429m(String question, C6030a image) throws JSONException {
        try {
            String str = image.m20330c() + "*" + image.m20328a();
            String str2 = image.m20329b().value;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM20428k = m20428k(question, str, str2, jCurrentTimeMillis);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(CozeBaseRequester.f15481s, question);
            jSONObject.put("size", str);
            jSONObject.put("style", str2);
            jSONObject.put("time", jCurrentTimeMillis);
            jSONObject.put(DispatchConstants.SIGN, strM20428k);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: n */
    public static C6084a m20430n() {
        return f18826e;
    }

    /* renamed from: l */
    public void m20433l() {
        if (this.f18827b.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f18827b.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC6804d<?> interfaceC6804d = this.f18827b.get(it.next());
            if (interfaceC6804d != null) {
                interfaceC6804d.cancel();
            }
        }
        this.f18827b.clear();
    }

    /* renamed from: o */
    public ImageGalleryMessage m20434o(String answerId) {
        return this.f18828c.get(answerId);
    }

    /* renamed from: p */
    public final void m20435p(String answerId, C6030a imageParam, List<AiAgentImage> imageList) {
        ImageGalleryMessage imageGalleryMessageRemove = this.f18828c.remove(answerId);
        if (imageGalleryMessageRemove == null) {
            return;
        }
        float fM20330c = (imageParam.m20330c() * 1.0f) / imageParam.m20328a();
        Iterator<AiAgentImage> it = imageList.iterator();
        while (it.hasNext()) {
            it.next().setAspectRatio(fM20330c);
        }
        imageGalleryMessageRemove.m16181A0(imageList);
        imageGalleryMessageRemove.m16188z0(ImageGalleryMessage.CreateState.success);
        MessageCenter.m16064q().m16078v(imageGalleryMessageRemove);
    }

    /* renamed from: r */
    public final void m20437r(String answerId, C6030a imageParam) {
        ImageGalleryMessage imageGalleryMessageRemove = this.f18828c.remove(answerId);
        if (imageGalleryMessageRemove == null) {
            return;
        }
        imageGalleryMessageRemove.m16188z0(ImageGalleryMessage.CreateState.failed);
        MessageSetting messageSetting = new MessageSetting(true);
        messageSetting.m16095i(false);
        MessageCenter.m16064q().m16079w(imageGalleryMessageRemove, messageSetting);
    }

    /* renamed from: j */
    public static void m20427j(AbstractC7384m message) {
        MessageExtra messageExtraM24698i;
        if (message.m24698i() == null) {
            messageExtraM24698i = new MessageExtra();
        } else {
            messageExtraM24698i = message.m24698i();
        }
        messageExtraM24698i.setSessionStatus(1);
        messageExtraM24698i.setSessionName("AI生图");
        message.m24679X(messageExtraM24698i);
        AiSession aiSessionM16401h = C5343a.m16401h(4);
        aiSessionM16401h.setSessionId(message.m24661A());
        CustomSessionData customSessionData = new CustomSessionData();
        customSessionData.setId(CustomSessionData.ID_AI_IMAGE);
        customSessionData.setName("AI生图");
        aiSessionM16401h.setCustomSessionData(customSessionData);
        C5345c.m16417n(aiSessionM16401h);
    }

    /* renamed from: s */
    public static void m20431s(String content) {
        String string = UUID.randomUUID().toString();
        C7376e c7376eM16138r = C5281m.m16138r(content);
        c7376eM16138r.m24716r0(string);
        c7376eM16138r.m24687c0(AiPlatform.star);
        MessageCenter.m16064q().m16067B(c7376eM16138r);
        C6030a c6030a = new C6030a();
        c6030a.m20333f(960);
        c6030a.m20331d(AiImageUrlBuilder.f15085i);
        c6030a.m20332e(ImageStyle.auto);
        C5403s c5403s = new C5403s();
        c5403s.f15673f = string;
        c5403s.f15675h.mo19909d(RequestExtra.f15431i, c6030a);
        m20430n().mo16520e(c7376eM16138r, UUID.randomUUID().toString(), c5403s);
    }

    /* renamed from: t */
    public static void m20432t(String answerId, String conversationId, String content) {
        C7376e c7376eM16138r = C5281m.m16138r(content);
        c7376eM16138r.m24687c0(AiPlatform.star);
        C6030a c6030a = new C6030a();
        c6030a.m20333f(960);
        c6030a.m20331d(AiImageUrlBuilder.f15085i);
        c6030a.m20332e(ImageStyle.auto);
        C5403s c5403s = new C5403s();
        c5403s.f15673f = conversationId;
        c5403s.f15675h.mo19909d(RequestExtra.f15431i, c6030a);
        m20430n().mo16520e(c7376eM16138r, answerId, c5403s);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String answerId, C5403s requestParam) {
        String strMo24613w0 = askMessage.mo24613w0();
        if (TextUtils.isEmpty(strMo24613w0)) {
            return;
        }
        C6030a c6030aM19915b = RequestExtra.f15431i.m19915b(requestParam.f15675h);
        m20436q(askMessage, answerId, requestParam.f15673f, c6030aM19915b);
        InterfaceC6804d<AgentResponse<List<AiAgentImage>>> interfaceC6804dM16572e = ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20735c()).m24603o(InterfaceC5356a.class)).m16572e(RequestBody.create(MediaType.parse("application/json"), m20429m(strMo24613w0, c6030aM19915b)));
        d.d().u().d(f18825d, "request:" + askMessage.mo24613w0() + "---" + answerId);
        interfaceC6804dM16572e.mo22261i(new a(answerId, c6030aM19915b));
        this.f18827b.put(answerId, interfaceC6804dM16572e);
    }

    /* renamed from: q */
    public final void m20436q(AbstractC7375d askMessage, String answerId, String conversationId, C6030a imageParam) {
        float fM20330c = (imageParam.m20330c() * 1.0f) / imageParam.m20328a();
        AiAgentImage aiAgentImage = new AiAgentImage();
        aiAgentImage.setAspectRatio(fM20330c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(aiAgentImage);
        ImageGalleryMessage imageGalleryMessageM16140t = C5281m.m16140t(answerId, arrayList);
        imageGalleryMessageM16140t.m24716r0(conversationId);
        imageGalleryMessageM16140t.m16188z0(ImageGalleryMessage.CreateState.loading);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setAskContent(askMessage.mo24613w0());
        imageGalleryMessageM16140t.m24679X(messageExtra);
        imageGalleryMessageM16140t.m24676U(System.currentTimeMillis() + 100);
        imageGalleryMessageM16140t.m24714q0(System.currentTimeMillis() + 100);
        m20427j(imageGalleryMessageM16140t);
        this.f18828c.put(answerId, imageGalleryMessageM16140t);
        MessageCenter.m16064q().m16078v(imageGalleryMessageM16140t);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
    }
}
