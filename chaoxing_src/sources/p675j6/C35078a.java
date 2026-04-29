package p675j6;

import android.text.TextUtils;
import com.chaoxing.aicore.data.AiAgentImage;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.ImageGalleryMessage;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.platform.star.session.AiSession;
import com.chaoxing.aicore.platform.star.session.C5869a;
import com.chaoxing.aicore.platform.star.session.C5871c;
import com.chaoxing.aicore.platform.star.session.CustomSessionData;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.AbstractC5930t;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.RequesterType;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.ImageStyle;
import com.chaoxing.android.log.C6335d;
import com.hyphenate.util.ImageUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;
import p1145z4.C41869a;
import p647i6.C33842a;
import p761m6.C37667e;
import p909r4.C39425a;
import p956t4.C40159b;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40446e;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35078a extends AbstractC5930t {

    /* renamed from: d */
    public static final String f132557d = "a";

    /* renamed from: e */
    public static final C35078a f132558e = new C35078a();

    /* renamed from: b */
    public final Map<String, InterfaceC39530d<?>> f132559b;

    /* renamed from: c */
    public final Map<String, ImageGalleryMessage> f132560c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: j6.a$a */
    public class a implements InterfaceC39534f<AgentResponse<List<AiAgentImage>>> {

        /* renamed from: a */
        public final /* synthetic */ String f132561a;

        /* renamed from: b */
        public final /* synthetic */ C33842a f132562b;

        public a(final String val$answerId, final C33842a val$imageParam) {
            this.f132561a = val$answerId;
            this.f132562b = val$imageParam;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AgentResponse<List<AiAgentImage>>> call, Throwable throwable) {
            C35078a.this.f132559b.remove(this.f132561a);
            C35078a.this.m139141r(this.f132561a, this.f132562b);
            C6335d.m22919d().m23008u().mo22905d(C35078a.f132557d, "onFailure:" + this.f132561a + "::" + throwable.getMessage());
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AgentResponse<List<AiAgentImage>>> call, C39533e0<AgentResponse<List<AiAgentImage>>> response) {
            C35078a.this.f132559b.remove(this.f132561a);
            C6335d.m22919d().m23008u().mo22905d(C35078a.f132557d, "response:" + this.f132561a + "::" + response);
            if (!response.m160417g() || response.m160413a() == null || response.m160413a().getCode() != 1 || response.m160413a().getData() == null || response.m160413a().getData().isEmpty()) {
                C35078a.this.m139141r(this.f132561a, this.f132562b);
            } else {
                C35078a.this.m139139p(this.f132561a, this.f132562b, response.m160413a().getData());
            }
            if (response.m160413a() != null) {
                C6335d.m22919d().m23008u().mo22905d(C35078a.f132557d, "response:" + this.f132561a + "::" + C41869a.m169307g(response.m160413a()));
            }
        }
    }

    public C35078a() {
        super(RequesterType.agent_text_to_img);
        this.f132559b = new HashMap();
        this.f132560c = new ConcurrentHashMap();
    }

    /* renamed from: k */
    public static String m139132k(String question, String size, String style, long time) {
        return C39425a.m160238b(question + size + style + "~1LjEgl#B4$M%5K^&4$M%A" + time);
    }

    /* renamed from: m */
    public static String m139133m(String question, C33842a image) {
        try {
            String str = image.m136918c() + "*" + image.m136916a();
            String str2 = image.m136917b().value;
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM139132k = m139132k(question, str, str2, jCurrentTimeMillis);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", question);
            jSONObject.put("size", str);
            jSONObject.put("style", str2);
            jSONObject.put("time", jCurrentTimeMillis);
            jSONObject.put("sign", strM139132k);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: n */
    public static C35078a m139134n() {
        return f132558e;
    }

    /* renamed from: l */
    public void m139137l() {
        if (this.f132559b.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f132559b.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC39530d<?> interfaceC39530d = this.f132559b.get(it.next());
            if (interfaceC39530d != null) {
                interfaceC39530d.cancel();
            }
        }
        this.f132559b.clear();
    }

    /* renamed from: o */
    public ImageGalleryMessage m139138o(String answerId) {
        return this.f132560c.get(answerId);
    }

    /* renamed from: p */
    public final void m139139p(String answerId, C33842a imageParam, List<AiAgentImage> imageList) {
        ImageGalleryMessage imageGalleryMessageRemove = this.f132560c.remove(answerId);
        if (imageGalleryMessageRemove == null) {
            return;
        }
        float fM136918c = (imageParam.m136918c() * 1.0f) / imageParam.m136916a();
        Iterator<AiAgentImage> it = imageList.iterator();
        while (it.hasNext()) {
            it.next().setAspectRatio(fM136918c);
        }
        imageGalleryMessageRemove.m19441A0(imageList);
        imageGalleryMessageRemove.m19448z0(ImageGalleryMessage.CreateState.success);
        MessageCenter.m19324q().m19338v(imageGalleryMessageRemove);
    }

    /* renamed from: r */
    public final void m139141r(String answerId, C33842a imageParam) {
        ImageGalleryMessage imageGalleryMessageRemove = this.f132560c.remove(answerId);
        if (imageGalleryMessageRemove == null) {
            return;
        }
        imageGalleryMessageRemove.m19448z0(ImageGalleryMessage.CreateState.failed);
        MessageSetting messageSetting = new MessageSetting(true);
        messageSetting.m19355i(false);
        MessageCenter.m19324q().m19339w(imageGalleryMessageRemove, messageSetting);
    }

    /* renamed from: j */
    public static void m139131j(AbstractC40454m message) {
        MessageExtra messageExtraM164476i;
        if (message.m164476i() == null) {
            messageExtraM164476i = new MessageExtra();
        } else {
            messageExtraM164476i = message.m164476i();
        }
        messageExtraM164476i.setSessionStatus(1);
        messageExtraM164476i.setSessionName("AI生图");
        message.m164457X(messageExtraM164476i);
        AiSession aiSessionM19661h = C5869a.m19661h(4);
        aiSessionM19661h.setSessionId(message.m164439A());
        CustomSessionData customSessionData = new CustomSessionData();
        customSessionData.setId(CustomSessionData.ID_AI_IMAGE);
        customSessionData.setName("AI生图");
        aiSessionM19661h.setCustomSessionData(customSessionData);
        C5871c.m19677n(aiSessionM19661h);
    }

    /* renamed from: s */
    public static void m139135s(String content) {
        String string = UUID.randomUUID().toString();
        C40446e c40446eM19398r = C5807m.m19398r(content);
        c40446eM19398r.m164494r0(string);
        c40446eM19398r.m164465c0(AiPlatform.star);
        MessageCenter.m19324q().m19327B(c40446eM19398r);
        C33842a c33842a = new C33842a();
        c33842a.m136921f(ImageUtils.SCALE_IMAGE_HEIGHT);
        c33842a.m136919d(720);
        c33842a.m136920e(ImageStyle.auto);
        C5929s c5929s = new C5929s();
        c5929s.f17400f = string;
        c5929s.f17402h.mo134988d(RequestExtra.f17158i, c33842a);
        m139134n().mo4551e(c40446eM19398r, UUID.randomUUID().toString(), c5929s);
    }

    /* renamed from: t */
    public static void m139136t(String answerId, String conversationId, String content) {
        C40446e c40446eM19398r = C5807m.m19398r(content);
        c40446eM19398r.m164465c0(AiPlatform.star);
        C33842a c33842a = new C33842a();
        c33842a.m136921f(ImageUtils.SCALE_IMAGE_HEIGHT);
        c33842a.m136919d(720);
        c33842a.m136920e(ImageStyle.auto);
        C5929s c5929s = new C5929s();
        c5929s.f17400f = conversationId;
        c5929s.f17402h.mo134988d(RequestExtra.f17158i, c33842a);
        m139134n().mo4551e(c40446eM19398r, answerId, c5929s);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        String strMo164391w0 = askMessage.mo164391w0();
        if (TextUtils.isEmpty(strMo164391w0)) {
            return;
        }
        C33842a c33842aM134994b = RequestExtra.f17158i.m134994b(requestParam.f17402h);
        m139140q(askMessage, answerId, requestParam.f17400f, c33842aM134994b);
        InterfaceC39530d<AgentResponse<List<AiAgentImage>>> interfaceC39530dM19831e = ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154746c()).m164369o(InterfaceC5882a.class)).m19831e(RequestBody.create(MediaType.parse("application/json"), m139133m(strMo164391w0, c33842aM134994b)));
        C6335d.m22919d().m23008u().mo22905d(f132557d, "request:" + askMessage.mo164391w0() + "---" + answerId);
        interfaceC39530dM19831e.mo160392i(new a(answerId, c33842aM134994b));
        this.f132559b.put(answerId, interfaceC39530dM19831e);
    }

    /* renamed from: q */
    public final void m139140q(AbstractC40445d askMessage, String answerId, String conversationId, C33842a imageParam) {
        float fM136918c = (imageParam.m136918c() * 1.0f) / imageParam.m136916a();
        AiAgentImage aiAgentImage = new AiAgentImage();
        aiAgentImage.setAspectRatio(fM136918c);
        ArrayList arrayList = new ArrayList();
        arrayList.add(aiAgentImage);
        ImageGalleryMessage imageGalleryMessageM19400t = C5807m.m19400t(answerId, arrayList);
        imageGalleryMessageM19400t.m164494r0(conversationId);
        imageGalleryMessageM19400t.m19448z0(ImageGalleryMessage.CreateState.loading);
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setAskContent(askMessage.mo164391w0());
        imageGalleryMessageM19400t.m164457X(messageExtra);
        imageGalleryMessageM19400t.m164454U(System.currentTimeMillis() + 100);
        imageGalleryMessageM19400t.m164492q0(System.currentTimeMillis() + 100);
        m139131j(imageGalleryMessageM19400t);
        this.f132560c.put(answerId, imageGalleryMessageM19400t);
        MessageCenter.m19324q().m19338v(imageGalleryMessageM19400t);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
    }
}
