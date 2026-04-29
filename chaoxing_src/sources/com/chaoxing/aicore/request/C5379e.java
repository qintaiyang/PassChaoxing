package com.chaoxing.aicore.request;

import android.net.Uri;
import android.text.TextUtils;
import com.baidu.speech.asr.SpeechConstant;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.AiImageUrlBuilder;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.config.AiCozeConfig;
import com.chaoxing.aicore.config.AiRobotConfig;
import com.chaoxing.aicore.config.C5162b;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.agent.InterfaceC5356a;
import com.chaoxing.aicore.request.agent.bean.ImageStyle;
import com.chaoxing.aicore.request.agent.ppt.AgentPPTStructRequester;
import com.chaoxing.aicore.request.model.AgentResponseData;
import com.chaoxing.aicore.request.model.AgentResult;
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
import p026c2.C2656b;
import p238i6.C6030a;
import p248j6.C6084a;
import p258k6.C6101b;
import p258k6.C6103d;
import p258k6.C6104e;
import p277m5.C6233a;
import p278m6.C6238e;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p342s4.C7181c;
import p352t4.C7255b;
import p363u5.AbstractC7375d;
import p363u5.C7388q;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5379e extends AbstractC5404t {

    /* renamed from: c */
    public static final String f15579c = "e";

    /* renamed from: d */
    public static final C5379e f15580d = new C5379e();

    /* renamed from: b */
    public final Map<String, InterfaceC6285b<?>> f15581b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.e$a */
    public class a implements InterfaceC6287d<AgentResult> {

        /* renamed from: a */
        public final /* synthetic */ String f15582a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f15583b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15584c;

        public a(final String val$answerId, final AbstractC7375d val$askMessage, final C5403s val$requestParam) {
            this.f15582a = val$answerId;
            this.f15583b = val$askMessage;
            this.f15584c = val$requestParam;
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<AgentResult> data) throws UnsupportedEncodingException {
            C5379e.this.f15581b.remove(this.f15582a);
            if (data == null || data.getData() == null) {
                C5379e.m16695i(this.f15583b, this.f15582a, this.f15584c);
            } else {
                C5379e.m16697k(data.getData(), this.f15583b, this.f15582a, this.f15584c);
            }
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            C5379e.this.m16901d(this.f15582a);
        }
    }

    public C5379e() {
        super(RequesterType.recognition);
        this.f15581b = new ConcurrentHashMap();
    }

    /* renamed from: j */
    public static C5379e m16696j() {
        return f15580d;
    }

    /* renamed from: p */
    public static void m16702p(String waitMsgId, String name) {
        C6030a c6030a = new C6030a();
        c6030a.m20333f(960);
        c6030a.m20331d(AiImageUrlBuilder.f15085i);
        c6030a.m20332e(ImageStyle.auto);
        C5403s c5403s = new C5403s();
        c5403s.f15675h.mo19909d(RequestExtra.f15431i, c6030a);
        C6084a.m20430n().mo16520e(C5281m.m16138r(name), waitMsgId, c5403s);
    }

    /* renamed from: q */
    public static void m16703q(String waitMsgId, Uri uri, String name) {
        C5403s c5403s = new C5403s();
        AgentPPTStructRequester.m16606q().mo16520e(C5281m.m16138r(name), waitMsgId, c5403s);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        if (!this.f15581b.isEmpty()) {
            Iterator<String> it = this.f15581b.keySet().iterator();
            while (it.hasNext()) {
                InterfaceC6285b<?> interfaceC6285bRemove = this.f15581b.remove(it.next());
                if (interfaceC6285bRemove != null) {
                    interfaceC6285bRemove.cancel();
                }
            }
            this.f15581b.clear();
        }
        C6101b.m20458d().m20462c();
        C6103d.m20472k().m20479d();
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(final AbstractC7375d askMessage, final String answerId, C5403s requestParam) {
        InterfaceC6285b<?> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: com.chaoxing.aicore.request.d
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C5379e.m16692f(askMessage, answerId);
            }
        });
        interfaceC6285bM20988a.mo20990a(new a(answerId, askMessage, requestParam));
        this.f15581b.put(answerId, interfaceC6285bM20988a);
    }

    /* renamed from: f */
    public static /* synthetic */ AgentResult m16692f(AbstractC7375d abstractC7375d, String str) throws IOException {
        com.chaoxing.android.log.o oVarU = com.chaoxing.android.log.d.d().u();
        String str2 = f15579c;
        oVarU.d(str2, "request:" + abstractC7375d.mo24613w0() + "---" + str);
        C6807e0<AgentResponseData> c6807e0Execute = m16694h(abstractC7375d.mo24613w0()).execute();
        com.chaoxing.android.log.d.d().u().d(str2, "response:" + str + "::" + c6807e0Execute);
        if (c6807e0Execute.m22286g() && c6807e0Execute.m22282a() != null) {
            com.chaoxing.android.log.d.d().u().d(str2, "data:" + str + "::" + C7905a.m26119g(c6807e0Execute.m22282a()));
            List<AgentResponseData.Data> data = c6807e0Execute.m22282a().getData();
            if (data != null && !data.isEmpty()) {
                return C6104e.m20482b(data.get(0).getUrl());
            }
            return null;
        }
        return null;
    }

    /* renamed from: h */
    public static InterfaceC6804d<AgentResponseData> m16694h(String question) throws JSONException, NoSuchAlgorithmException {
        String string;
        C5162b c5162bM15741c = a5.d.e().m15741c();
        String strM15752c = c5162bM15741c.m15752c();
        if (AiAccountManager.m15657c().m15660e() && !TextUtils.isEmpty(c5162bM15741c.m15753d())) {
            strM15752c = c5162bM15741c.m15753d();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("question", question);
            jSONObject.put("fid", AiAccountManager.m15657c().m15659d().getFid());
            jSONObject.put("uid", AiAccountManager.m15657c().m15659d().getUid());
            jSONObject.put("product", c5162bM15741c.m15750a());
            jSONObject.put("rebot_id", strM15752c);
            string = jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            string = "";
        }
        int iRound = Math.round(new Date().getTime() / 1000.0f);
        String strM15644c = C5142m.m15644c((string + "[" + c5162bM15741c.m15751b() + "][" + iRound + "]").replace("\\/", "/"));
        RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), string);
        return ((InterfaceC5356a) C7255b.m24272e(InterfaceC5356a.f15521a).m24602n(C6238e.m20736d()).m24603o(InterfaceC5356a.class)).m16576i(strM15644c, iRound + "", requestBodyCreate);
    }

    /* renamed from: i */
    public static void m16695i(AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        RequestExtra.DSMode dSMode;
        if (C6233a.m20726c()) {
            dSMode = RequestExtra.DSMode.R1;
        } else {
            dSMode = RequestExtra.DSMode.V3;
        }
        if (requestParam == null) {
            requestParam = new C5403s();
        }
        requestParam.f15675h.mo19909d(RequestExtra.f15424b, dSMode);
        requestParam.f15675h.mo19909d(RequestExtra.f15425c, Boolean.FALSE);
        DeepSeekRequester.m16505w().mo16520e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: k */
    public static void m16697k(AgentResult result, AbstractC7375d askMessage, String answerId, C5403s requestParam) throws UnsupportedEncodingException {
        int resultType = result.getResultType();
        if (resultType == 1) {
            m16700n(result, askMessage, answerId);
            return;
        }
        if (resultType == 2) {
            m16704r(result, askMessage, answerId);
            return;
        }
        if (resultType == 3) {
            m16705s(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 4) {
            m16706t(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 5) {
            m16701o(result, askMessage, answerId, requestParam);
            return;
        }
        if (resultType == 6) {
            m16699m(result, askMessage, answerId);
            return;
        }
        if (resultType == 7) {
            m16698l(result, askMessage, answerId, requestParam);
        } else if (resultType == 8) {
            m16707u(result, askMessage, answerId, requestParam);
        } else {
            m16695i(askMessage, answerId, requestParam);
        }
    }

    /* renamed from: l */
    public static void m16698l(AgentResult agentResult, AbstractC7375d askMessage, String answerId, C5403s requestParam) {
        C7388q c7388qM16142v = C5281m.m16142v(answerId);
        c7388qM16142v.m24742C0(true);
        MessageCenter.m16064q().m16078v(c7388qM16142v);
        if (requestParam == null) {
            requestParam = new C5403s();
        }
        requestParam.f15675h.mo19909d(RequestExtra.f15429g, agentResult.getParams());
        C5354a.m16533q().mo16520e(askMessage, answerId, requestParam);
    }

    /* renamed from: m */
    public static void m16699m(AgentResult agentResult, AbstractC7375d askMessage, String answerId) {
        MessageCenter.m16064q().m16078v(C5281m.m16142v(answerId));
        C6103d.m20472k().m20480p(askMessage, answerId, agentResult.getUrl(), true);
    }

    /* renamed from: n */
    public static void m16700n(AgentResult agentResult, AbstractC7375d askMessage, String answerId) {
        C6101b.m20458d().m20463f(agentResult, askMessage, answerId);
    }

    /* renamed from: o */
    public static void m16701o(AgentResult result, AbstractC7375d askMessage, String waitMsgId, C5403s param) {
        Uri uri = Uri.parse(result.getUrl());
        HashMap map = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            map.put(str, uri.getQueryParameter(str));
        }
        String str2 = (String) map.get(SpeechConstant.BOT_ID);
        String str3 = (String) map.get(C2656b.f2097K0);
        String str4 = (String) map.get("robot_name");
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            askMessage.m24693f0(str2);
            askMessage.m24672P(str3);
            askMessage.m24678W(str4);
            AiCozeConfig aiCozeConfig = new AiCozeConfig();
            aiCozeConfig.setAppId(str3);
            aiCozeConfig.setRobotId(str2);
            aiCozeConfig.setRobotName(str4);
            C5403s c5403s = new C5403s();
            c5403s.f15670c = aiCozeConfig;
            C5383i.m16766k().mo16520e(askMessage, waitMsgId, c5403s);
            return;
        }
        m16695i(askMessage, waitMsgId, param);
    }

    /* renamed from: r */
    public static void m16704r(AgentResult agentResult, AbstractC7375d askMessage, String answerId) {
        C6103d.m20472k().m20480p(askMessage, answerId, agentResult.getUrl(), false);
    }

    /* renamed from: s */
    public static void m16705s(AgentResult result, AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) throws UnsupportedEncodingException {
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
        } catch (UnsupportedEncodingException e10) {
            e10.printStackTrace();
        }
        if (TextUtils.isEmpty(str2)) {
            m16695i(askMessage, waitMsgId, requestParam);
            return;
        }
        AiRobotConfig.C5160b c5160b = new AiRobotConfig.C5160b();
        if (TextUtils.isEmpty(str5)) {
            str5 = "10008360";
        }
        AiRobotConfig.C5160b c5160bM15738m = c5160b.m15733h(str5).m15736k(str2).m15737l(strDecode).m15738m(str3);
        if (TextUtils.isEmpty(str4)) {
            str4 = "4a1e131bd4f6b1f779efed0134c34ef9";
        }
        AiRobotConfig aiRobotConfigM15732g = c5160bM15738m.m15734i(str4).m15732g();
        if (requestParam == null) {
            requestParam = new C5403s();
        }
        requestParam.f15669b = aiRobotConfigM15732g;
        C5380f.m16717r().mo16520e(askMessage, waitMsgId, requestParam);
    }

    /* renamed from: t */
    public static void m16706t(AgentResult agentResult, AbstractC7375d askMessage, String answerId, C5403s requestParam) {
        RequestExtra.DSMode dSMode;
        if (C6233a.m20726c()) {
            dSMode = RequestExtra.DSMode.R1;
        } else {
            dSMode = RequestExtra.DSMode.V3;
        }
        if (requestParam == null) {
            requestParam = new C5403s();
        }
        requestParam.f15675h.mo19909d(RequestExtra.f15424b, dSMode);
        requestParam.f15675h.mo19909d(RequestExtra.f15425c, Boolean.TRUE);
        DeepSeekRequester.m16505w().mo16520e(askMessage, answerId, requestParam);
    }

    /* renamed from: u */
    public static void m16707u(AgentResult result, AbstractC7375d askMessage, String waitMsgId, C5403s requestParam) {
        Uri uri = Uri.parse(result.getUrl());
        String queryParameter = uri.getQueryParameter("action");
        String queryParameter2 = uri.getQueryParameter("name");
        if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
            if (TextUtils.equals(queryParameter, C7181c.f22540g)) {
                m16703q(waitMsgId, uri, queryParameter2);
                return;
            } else {
                if (TextUtils.equals(queryParameter, "texttoimage")) {
                    m16702p(waitMsgId, queryParameter2);
                    return;
                }
                return;
            }
        }
        m16695i(askMessage, waitMsgId, requestParam);
    }
}
