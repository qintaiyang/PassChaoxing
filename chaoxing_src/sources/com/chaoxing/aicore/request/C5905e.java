package com.chaoxing.aicore.request;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.C5688b;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
import com.chaoxing.aicore.request.agent.bean.ImageStyle;
import com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester;
import com.chaoxing.aicore.request.model.AgentResponseData;
import com.chaoxing.aicore.request.model.AgentResult;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.hyphenate.util.ImageUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONException;
import org.json.JSONObject;
import p006a5.C0094d;
import p1145z4.C41869a;
import p647i6.C33842a;
import p675j6.C35078a;
import p708k6.C35266b;
import p708k6.C35268d;
import p708k6.C35269e;
import p760m5.C37656a;
import p761m6.C37667e;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p956t4.C40159b;
import p978u5.AbstractC40445d;
import p978u5.C40458q;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5905e extends AbstractC5930t {

    /* renamed from: c */
    public static final String f17306c = "e";

    /* renamed from: d */
    public static final C5905e f17307d = new C5905e();

    /* renamed from: b */
    public final Map<String, InterfaceC37869b<?>> f17308b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.e$a */
    public class a implements InterfaceC37871d<AgentResult> {

        /* renamed from: a */
        public final /* synthetic */ String f17309a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17310b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17311c;

        public a(final String val$answerId, final AbstractC40445d val$askMessage, final C5929s val$requestParam) {
            this.f17309a = val$answerId;
            this.f17310b = val$askMessage;
            this.f17311c = val$requestParam;
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<AgentResult> data) throws UnsupportedEncodingException {
            C5905e.this.f17308b.remove(this.f17309a);
            if (data == null || data.getData() == null) {
                C5905e.m19954i(this.f17310b, this.f17309a, this.f17311c);
            } else {
                C5905e.m19956k(data.getData(), this.f17310b, this.f17309a, this.f17311c);
            }
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            C5905e.this.m20160d(this.f17309a);
        }
    }

    public C5905e() {
        super(RequesterType.recognition);
        this.f17308b = new ConcurrentHashMap();
    }

    /* renamed from: j */
    public static C5905e m19955j() {
        return f17307d;
    }

    /* renamed from: p */
    public static void m19961p(String waitMsgId, String name) {
        C33842a c33842a = new C33842a();
        c33842a.m136921f(ImageUtils.SCALE_IMAGE_HEIGHT);
        c33842a.m136919d(720);
        c33842a.m136920e(ImageStyle.auto);
        C5929s c5929s = new C5929s();
        c5929s.f17402h.mo134988d(RequestExtra.f17158i, c33842a);
        C35078a.m139134n().mo4551e(C5807m.m19398r(name), waitMsgId, c5929s);
    }

    /* renamed from: q */
    public static void m19962q(String waitMsgId, Uri uri, String name) {
        C5929s c5929s = new C5929s();
        AgentPPTStructRequester.m19865q().mo4551e(C5807m.m19398r(name), waitMsgId, c5929s);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        if (!this.f17308b.isEmpty()) {
            Iterator<String> it = this.f17308b.keySet().iterator();
            while (it.hasNext()) {
                InterfaceC37869b<?> interfaceC37869bRemove = this.f17308b.remove(it.next());
                if (interfaceC37869bRemove != null) {
                    interfaceC37869bRemove.cancel();
                }
            }
            this.f17308b.clear();
        }
        C35266b.m140346d().m140350c();
        C35268d.m140360k().m140367d();
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(final AbstractC40445d askMessage, final String answerId, C5929s requestParam) {
        InterfaceC37869b<?> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: com.chaoxing.aicore.request.d
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C5905e.m19951f(askMessage, answerId);
            }
        });
        interfaceC37869bM155840a.mo155842a(new a(answerId, askMessage, requestParam));
        this.f17308b.put(answerId, interfaceC37869bM155840a);
    }

    /* renamed from: f */
    public static /* synthetic */ AgentResult m19951f(AbstractC40445d abstractC40445d, String str) throws IOException {
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str2 = f17306c;
        abstractC6346oM23008u.mo22905d(str2, "request:" + abstractC40445d.mo164391w0() + "---" + str);
        C39533e0<AgentResponseData> c39533e0Execute = m19953h(abstractC40445d.mo164391w0()).execute();
        C6335d.m22919d().m23008u().mo22905d(str2, "response:" + str + "::" + c39533e0Execute);
        if (c39533e0Execute.m160417g() && c39533e0Execute.m160413a() != null) {
            C6335d.m22919d().m23008u().mo22905d(str2, "data:" + str + "::" + C41869a.m169307g(c39533e0Execute.m160413a()));
            List<AgentResponseData.Data> data = c39533e0Execute.m160413a().getData();
            if (data != null && !data.isEmpty()) {
                return C35269e.m140370b(data.get(0).getUrl());
            }
            return null;
        }
        return null;
    }

    /* renamed from: h */
    public static InterfaceC39530d<AgentResponseData> m19953h(String question) throws NoSuchAlgorithmException {
        String string;
        C5688b c5688bM19001c = C0094d.m405e().m19001c();
        String strM19012c = c5688bM19001c.m19012c();
        if (AiAccountManager.m18917c().m18920e() && !TextUtils.isEmpty(c5688bM19001c.m19013d())) {
            strM19012c = c5688bM19001c.m19013d();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("question", question);
            jSONObject.put("fid", AiAccountManager.m18917c().m18919d().getFid());
            jSONObject.put("uid", AiAccountManager.m18917c().m18919d().getUid());
            jSONObject.put("product", c5688bM19001c.m19010a());
            jSONObject.put("rebot_id", strM19012c);
            string = jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            string = "";
        }
        int iRound = Math.round(new Date().getTime() / 1000.0f);
        String strM18904c = C5668m.m18904c((string + "[" + c5688bM19001c.m19011b() + "][" + iRound + "]").replace("\\/", "/"));
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string);
        return ((InterfaceC5882a) C40159b.m163172e(InterfaceC5882a.f17248a).m164368n(C37667e.m154747d()).m164369o(InterfaceC5882a.class)).m19835i(strM18904c, iRound + "", requestBodyCreate);
    }

    /* renamed from: i */
    public static void m19954i(AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        RequestExtra.DSMode dSMode;
        if (C37656a.m154719c()) {
            dSMode = RequestExtra.DSMode.R1;
        } else {
            dSMode = RequestExtra.DSMode.V3;
        }
        if (requestParam == null) {
            requestParam = new C5929s();
        }
        requestParam.f17402h.mo134988d(RequestExtra.f17151b, dSMode);
        requestParam.f17402h.mo134988d(RequestExtra.f17152c, Boolean.FALSE);
        DeepSeekRequester.m19765w().mo4551e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: k */
    public static void m19956k(AgentResult result, AbstractC40445d askMessage, String answerId, C5929s requestParam) throws UnsupportedEncodingException {
        int resultType = result.getResultType();
        if (resultType == 1) {
            m19959n(result, askMessage, answerId);
            return;
        }
        if (resultType == 2) {
            m19963r(result, askMessage, answerId);
            return;
        }
        if (resultType == 3) {
            m19964s(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 4) {
            m19965t(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 5) {
            m19960o(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 6) {
            m19958m(result, askMessage, answerId);
            return;
        }
        if (resultType == 7) {
            m19957l(result, askMessage, answerId, requestParam);
        } else if (resultType == 8) {
            m19966u(result, askMessage, answerId, requestParam);
        } else {
            m19954i(askMessage, answerId, requestParam);
        }
    }

    /* renamed from: l */
    public static void m19957l(AgentResult agentResult, AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        C40458q c40458qM19402v = C5807m.m19402v(answerId);
        c40458qM19402v.m164520C0(true);
        MessageCenter.m19324q().m19338v(c40458qM19402v);
        if (requestParam == null) {
            requestParam = new C5929s();
        }
        requestParam.f17402h.mo134988d(RequestExtra.f17156g, agentResult.getParams());
        C5880a.m19792q().mo4551e(askMessage, answerId, requestParam);
    }

    /* renamed from: m */
    public static void m19958m(AgentResult agentResult, AbstractC40445d askMessage, String answerId) {
        MessageCenter.m19324q().m19338v(C5807m.m19402v(answerId));
        C35268d.m140360k().m140368p(askMessage, answerId, agentResult.getUrl(), true);
    }

    /* renamed from: n */
    public static void m19959n(AgentResult agentResult, AbstractC40445d askMessage, String answerId) {
        C35266b.m140346d().m140351f(agentResult, askMessage, answerId);
    }

    /* renamed from: o */
    public static void m19960o(AgentResult result, AbstractC40445d askMessage, String waitMsgId, C5929s param) {
        Uri uri = Uri.parse(result.getUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String str2 = (String) map.get(SpeechConstant.BOT_ID);
        String str3 = (String) map.get("app_id");
        String str4 = (String) map.get("robot_name");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            askMessage.m164471f0(str2);
            askMessage.m164450P(str3);
            askMessage.m164456W(str4);
            AiCozeConfig aiCozeConfig = new AiCozeConfig();
            aiCozeConfig.setAppId(str3);
            aiCozeConfig.setRobotId(str2);
            aiCozeConfig.setRobotName(str4);
            C5929s c5929s = new C5929s();
            c5929s.f17397c = aiCozeConfig;
            C5909i.m20025k().mo4551e(askMessage, waitMsgId, c5929s);
            return;
        }
        m19954i(askMessage, waitMsgId, param);
    }

    /* renamed from: r */
    public static void m19963r(AgentResult agentResult, AbstractC40445d askMessage, String answerId) {
        C35268d.m140360k().m140368p(askMessage, answerId, agentResult.getUrl(), false);
    }

    /* renamed from: s */
    public static void m19964s(AgentResult result, AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) throws UnsupportedEncodingException {
        Uri uri = Uri.parse(result.getUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String str2 = (String) map.get("robotId");
        String str3 = (String) map.get("robotUid");
        String strDecode = (String) map.get("robotName");
        String str4 = (String) map.get("robotKey");
        String str5 = (String) map.get("robotAppId");
        try {
            strDecode = URLDecoder.decode(strDecode, "UTF-8");
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
        }
        if (TextUtils.isEmpty(str2)) {
            m19954i(askMessage, waitMsgId, requestParam);
            return;
        }
        AiRobotConfig.C5686b c5686b = new AiRobotConfig.C5686b();
        if (TextUtils.isEmpty(str5)) {
            str5 = "10008360";
        }
        AiRobotConfig.C5686b c5686bM18998m = c5686b.m18993h(str5).m18996k(str2).m18997l(strDecode).m18998m(str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "4a1e131bd4f6b1f779efed0134c34ef9";
        }
        AiRobotConfig aiRobotConfigM18992g = c5686bM18998m.m18994i(str4).m18992g();
        if (requestParam == null) {
            requestParam = new C5929s();
        }
        requestParam.f17396b = aiRobotConfigM18992g;
        C5906f.m19976r().mo4551e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: t */
    public static void m19965t(AgentResult agentResult, AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        RequestExtra.DSMode dSMode;
        if (C37656a.m154719c()) {
            dSMode = RequestExtra.DSMode.R1;
        } else {
            dSMode = RequestExtra.DSMode.V3;
        }
        if (requestParam == null) {
            requestParam = new C5929s();
        }
        requestParam.f17402h.mo134988d(RequestExtra.f17151b, dSMode);
        requestParam.f17402h.mo134988d(RequestExtra.f17152c, Boolean.TRUE);
        DeepSeekRequester.m19765w().mo4551e(askMessage, answerId, requestParam);
    }

    /* renamed from: u */
    public static void m19966u(AgentResult result, AbstractC40445d askMessage, String waitMsgId, C5929s requestParam) {
        Uri uri = Uri.parse(result.getUrl());
        String queryParameter = uri.getQueryParameter("action");
        String queryParameter2 = uri.getQueryParameter("name");
        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
            if (TextUtils.equals(queryParameter, "ppt")) {
                m19962q(waitMsgId, uri, queryParameter2);
                return;
            } else {
                if (TextUtils.equals(queryParameter, "texttoimage")) {
                    m19961p(waitMsgId, queryParameter2);
                    return;
                }
                return;
            }
        }
        m19954i(askMessage, waitMsgId, requestParam);
    }
}
