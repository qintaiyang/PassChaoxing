package p258k6;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3209b;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.C5280l;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aicore.request.C5379e;
import com.chaoxing.aicore.request.C5403s;
import com.chaoxing.aicore.request.agent.InterfaceC5356a;
import com.chaoxing.aicore.request.model.CloudData;
import com.chaoxing.aicore.request.model.CloudResult;
import com.chaoxing.aicore.request.model.CloudSearchResponse;
import com.chaoxing.android.log.d;
import com.chaoxing.android.log.o;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
import p234i2.AbstractC6021e;
import p278m6.C6237d;
import p286n4.C6284a;
import p286n4.InterfaceC6285b;
import p286n4.InterfaceC6286c;
import p286n4.InterfaceC6287d;
import p287n5.C6290a;
import p342s4.C7181c;
import p352t4.C7255b;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7389r;
import p412z4.C7905a;
import retrofit2.C6807e0;
import retrofit2.InterfaceC6804d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6103d {

    /* renamed from: b */
    public static final String f18864b = "d";

    /* renamed from: c */
    public static final C6103d f18865c = new C6103d();

    /* renamed from: a */
    public final Map<String, InterfaceC6285b<?>> f18866a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k6.d$a */
    public class a implements InterfaceC6287d<AbstractC7384m> {

        /* renamed from: a */
        public final /* synthetic */ String f18867a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f18868b;

        /* renamed from: c */
        public final /* synthetic */ boolean f18869c;

        public a(final String val$answerId, final AbstractC7375d val$askMessage, final boolean val$isBookSearch) {
            this.f18867a = val$answerId;
            this.f18868b = val$askMessage;
            this.f18869c = val$isBookSearch;
        }

        @Override // p286n4.InterfaceC6287d
        /* renamed from: a */
        public void mo1967a(AiCallData<AbstractC7384m> data) {
            C6103d.this.f18866a.remove(this.f18867a);
            if (!data.isSuccess() || data.getData() == null) {
                C5379e.m16695i(this.f18868b, this.f18867a, new C5403s());
                return;
            }
            AbstractC7384m data2 = data.getData();
            if (this.f18869c && (data2 instanceof C7389r)) {
                ((C7389r) data2).m24749w0().setSourceType(1);
            }
            MessageCenter.m16064q().m16078v(data.getData());
        }

        @Override // p286n4.InterfaceC6287d
        public void onCancel() {
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM16123c.m24680Y(this.f18867a);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }

    /* renamed from: e */
    public static String m20466e(CloudData cloudData) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", AiResource.RESOURCE_CATA_CLOUND_DISK);
            jSONObject.put("key", cloudData.getObjectId());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isfile", true);
            jSONObject2.put("name", cloudData.getName());
            jSONObject2.put("objectId", cloudData.getObjectId());
            jSONObject.put("content", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static List<AiLocalResource> m20467f(List<CloudData> data) {
        ArrayList arrayList = new ArrayList();
        for (CloudData cloudData : data) {
            AiLocalResource aiLocalResourceM20470i = cloudData.getSourceType() == 1 ? m20470i(cloudData) : m20468g(cloudData);
            if (aiLocalResourceM20470i != null) {
                arrayList.add(aiLocalResourceM20470i);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static AiLocalResource m20468g(CloudData cloudData) {
        AiResource aiResource = new AiResource();
        aiResource.setResourceType(AiResource.RESOURCE_CATA_CLOUND_DISK);
        aiResource.setLogo(TextUtils.isEmpty(cloudData.getLogo()) ? m20473l(cloudData) : cloudData.getLogo());
        aiResource.setKey(cloudData.getObjectId());
        String title = cloudData.getTitle();
        if (TextUtils.isEmpty(title) && !TextUtils.isEmpty(cloudData.getName())) {
            title = cloudData.getName().substring(0, title.indexOf(C3209b.f5673h));
        }
        aiResource.setTitle(title);
        aiResource.setAuthor(cloudData.getAuthor());
        aiResource.setSummary(cloudData.getAbstracts());
        aiResource.setSubtitle(cloudData.getFlags());
        aiResource.setExtJson(m20466e(cloudData));
        AiLocalResource aiLocalResource = new AiLocalResource();
        aiLocalResource.setSource(AiLocalResource.Source.UNKNOWN.ordinal());
        aiLocalResource.setResource(aiResource);
        return aiLocalResource;
    }

    /* renamed from: h */
    public static InterfaceC6804d<CloudSearchResponse> m20469h(String url) {
        if (!url.contains("robotUid")) {
            StringBuilder sb = new StringBuilder(url);
            if (url.contains("?")) {
                sb.append("&");
            } else {
                sb.append("?");
            }
            sb.append("robotUid=");
            sb.append(AiAccountManager.m15657c().m15659d().getUid());
            sb.append("&");
            sb.append("robotTime=");
            sb.append(System.currentTimeMillis());
            sb.append("&");
            sb.append("bot_source=");
            sb.append("xiaoxing");
            url = sb.toString();
        }
        return ((InterfaceC5356a) C7255b.m24272e("https://literaturesearch.mh.chaoxing.com/").m24602n(C6237d.m20734b()).m24603o(InterfaceC5356a.class)).m16575h(url);
    }

    /* renamed from: j */
    public static String m20471j(String iframeUrl) {
        try {
            URL url = new URL(iframeUrl);
            if (TextUtils.equals(url.getHost(), "m.chaoxing.com")) {
                String query = url.getQuery();
                if (!TextUtils.isEmpty(query)) {
                    String[] strArrSplit = query.split("&");
                    StringBuilder sb = new StringBuilder();
                    boolean z9 = false;
                    boolean z10 = false;
                    for (String str : strArrSplit) {
                        int iIndexOf = str.indexOf("=");
                        String strSubstring = str.substring(0, iIndexOf);
                        String strSubstring2 = str.substring(iIndexOf + 1);
                        if (!TextUtils.equals(strSubstring.trim(), "uid")) {
                            sb.append(str);
                            sb.append("&");
                        } else if (TextUtils.isEmpty(strSubstring2.trim())) {
                            String uid = AiAccountManager.m15657c().m15659d().getUid();
                            sb.append(strSubstring);
                            sb.append("=");
                            sb.append(uid);
                            sb.append("&");
                            z9 = true;
                            z10 = true;
                        } else {
                            z9 = true;
                            sb.append(str);
                            sb.append("&");
                        }
                    }
                    if (!z9) {
                        sb.append("&");
                        sb.append("uid");
                        sb.append("=");
                        sb.append(AiAccountManager.m15657c().m15659d().getUid());
                        z10 = true;
                    }
                    String string = sb.toString();
                    if (string.endsWith("&")) {
                        string = string.substring(0, string.length() - 1);
                    }
                    if (z10) {
                        return iframeUrl.substring(0, iframeUrl.lastIndexOf("?")) + "?" + string;
                    }
                }
            }
            return iframeUrl;
        } catch (Exception e10) {
            e10.printStackTrace();
            return iframeUrl;
        }
    }

    /* renamed from: k */
    public static C6103d m20472k() {
        return f18865c;
    }

    /* renamed from: l */
    public static String m20473l(CloudData cloudData) {
        String name;
        int iLastIndexOf;
        if (cloudData == null || TextUtils.isEmpty(cloudData.getName()) || (iLastIndexOf = (name = cloudData.getName()).lastIndexOf(C3209b.f5673h)) == -1 || iLastIndexOf == name.length() - 1) {
            return "";
        }
        String lowerCase = name.substring(iLastIndexOf + 1).toLowerCase();
        return (TextUtils.equals(C7181c.f22540g, lowerCase) || TextUtils.equals(C7181c.f22541h, lowerCase) || TextUtils.equals("pptm", lowerCase)) ? "https://p.cldisk.com/star3/origin/0b7908f8d8c0849328a27b68e2e094ee.png" : (TextUtils.equals(C7181c.f22536c, lowerCase) || TextUtils.equals(C7181c.f22537d, lowerCase)) ? "https://p.cldisk.com/star3/origin/295bbf8234ae865c64af2c6a34f81d1a.png" : (TextUtils.equals(C7181c.f22526M, lowerCase) || TextUtils.equals(C7181c.f22525L, lowerCase)) ? "https://p.cldisk.com/star3/origin/03bc29e4d3ba4ee4f583fb8f50b58246.png" : (TextUtils.equals(C7181c.f22543j, lowerCase) || TextUtils.equals(C7181c.f22545l, lowerCase) || TextUtils.equals(C7181c.f22544k, lowerCase) || TextUtils.equals(C7181c.f22550q, lowerCase) || TextUtils.equals("tiff", lowerCase) || TextUtils.equals(C7181c.f22546m, lowerCase) || TextUtils.equals(C7181c.f22547n, lowerCase) || TextUtils.equals("heic", lowerCase)) ? "" : (TextUtils.equals(C7181c.f22551r, lowerCase) || TextUtils.equals(C7181c.f22554u, lowerCase) || TextUtils.equals(C7181c.f22556w, lowerCase) || TextUtils.equals(C7181c.f22559z, lowerCase) || TextUtils.equals(C7181c.f22558y, lowerCase) || TextUtils.equals(C7181c.f22515B, lowerCase) || TextUtils.equals("divx", lowerCase) || TextUtils.equals("mpg", lowerCase) || TextUtils.equals("mpeg", lowerCase) || TextUtils.equals("mpe", lowerCase) || TextUtils.equals(C7181c.f22557x, lowerCase) || TextUtils.equals("vob", lowerCase) || TextUtils.equals("flv", lowerCase) || TextUtils.equals(C7181c.f22553t, lowerCase) || TextUtils.equals(C7181c.f22555v, lowerCase) || TextUtils.equals("f4v", lowerCase) || TextUtils.equals(C7181c.f22514A, lowerCase)) ? "https://p.cldisk.com/star3/origin/49efb3f530899befe7a10626716cce73.png" : (TextUtils.equals(C7181c.f22516C, lowerCase) || TextUtils.equals(C7181c.f22519F, lowerCase) || TextUtils.equals(C7181c.f22518E, lowerCase) || TextUtils.equals(C7181c.f22522I, lowerCase) || TextUtils.equals("mp3pro", lowerCase) || TextUtils.equals("ra", lowerCase) || TextUtils.equals("rma", lowerCase) || TextUtils.equals("real", lowerCase) || TextUtils.equals("midi", lowerCase) || TextUtils.equals("mid", lowerCase) || TextUtils.equals("mod", lowerCase) || TextUtils.equals(C7181c.f22523J, lowerCase) || TextUtils.equals(C7181c.f22524K, lowerCase) || TextUtils.equals(C7181c.f22521H, lowerCase) || TextUtils.equals("aiff", lowerCase) || TextUtils.equals(C7181c.f22517D, lowerCase) || TextUtils.equals(C7181c.f22519F, lowerCase) || TextUtils.equals(C7181c.f22520G, lowerCase)) ? "https://p.cldisk.com/star3/origin/ab0d258a6d6172ba7cbe1731abdedbc4.png" : TextUtils.equals(C7181c.f22534a, lowerCase) ? "https://p.cldisk.com/star3/origin/7580af734fbc443ecbaf6d9eb6c8591c.png" : TextUtils.equals(C7181c.f22528O, lowerCase) ? "https://p.cldisk.com/star3/origin/0e382a293c0125572526af98b90a5e2b.png" : (TextUtils.equals(C7181c.f22539f, lowerCase) || TextUtils.equals(C7181c.f22538e, lowerCase) || TextUtils.equals("xlsm", lowerCase) || TextUtils.equals("xltm", lowerCase) || TextUtils.equals("xlsb", lowerCase)) ? "https://p.cldisk.com/star3/origin/dff28a7385d57357c2f7ac7be3136121.png" : TextUtils.equals(C7181c.f22535b, lowerCase) ? "https://p.cldisk.com/star3/origin/17763b324e3fed4edc97f6982f3931e9.png" : TextUtils.equals(C7181c.f22529P, lowerCase) ? "https://p.cldisk.com/star3/origin/db106630d1ce7d6f88dc8e6620af076e.png" : "";
    }

    /* renamed from: m */
    public static AbstractC7384m m20474m(String answerId, Uri uri) {
        String queryParameter = uri.getQueryParameter(AbstractC6021e.f18737m);
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        List<AiLocalResource> listM20467f = m20467f(((CloudResult) C7905a.m26113a(queryParameter, CloudResult.class)).getList());
        AiResourceData aiResourceData = new AiResourceData();
        aiResourceData.setAnswer("为您找到以下信息");
        aiResourceData.setDataList(listM20467f);
        C7389r c7389rM16131k = C5281m.m16131k(answerId);
        c7389rM16131k.m24752z0(aiResourceData);
        if (!TextUtils.isEmpty(c7389rM16131k.m24751y0())) {
            c7389rM16131k.m24703k0(new C5303c(c7389rM16131k));
            c7389rM16131k.m24705l0(MessageStreamState.start);
        }
        return c7389rM16131k;
    }

    /* renamed from: n */
    public static AbstractC7384m m20475n(Uri uri, AbstractC7375d askMessage, String answerId) throws UnsupportedEncodingException {
        AiData aiData = new AiData();
        aiData.setAnswerType(C5281m.f15347c);
        String queryParameter = uri.getQueryParameter("url");
        try {
            queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
        } catch (Exception unused) {
        }
        aiData.setMobileIframeUrl(m20471j(queryParameter));
        AbstractC7384m abstractC7384mMo16120b = C5280l.m16118c().mo16120b(askMessage, answerId, aiData);
        if (abstractC7384mMo16120b != null) {
            abstractC7384mMo16120b.m24680Y(answerId);
        }
        return abstractC7384mMo16120b;
    }

    /* renamed from: q */
    public static String m20477q(CloudData cloudData, String key, String url) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", AiResource.RESOURCE_CATA_WEBVIEW);
            jSONObject.put("key", key);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("toolbarType", 2);
            jSONObject2.put("resTitle", cloudData.getTitle());
            jSONObject2.put("resUrl", url);
            jSONObject2.put("resLogo", cloudData.getLogo());
            jSONObject2.put("resContent", cloudData.getAbstracts());
            jSONObject.put("content", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public void m20478c(String msgId) {
        InterfaceC6285b<?> interfaceC6285bRemove = this.f18866a.remove(msgId);
        if (interfaceC6285bRemove != null) {
            interfaceC6285bRemove.cancel();
        }
    }

    /* renamed from: d */
    public void m20479d() {
        if (this.f18866a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f18866a.keySet().iterator();
        while (it.hasNext()) {
            m20478c(it.next());
        }
    }

    /* renamed from: p */
    public void m20480p(final AbstractC7375d askMessage, final String answerId, final String url, boolean isBookSearch) {
        InterfaceC6285b<?> interfaceC6285bM20988a = C6284a.m20988a(new InterfaceC6286c() { // from class: k6.c
            @Override // p286n4.InterfaceC6286c
            public final Object doInBackground() {
                return C6103d.m20476o(askMessage, answerId, url);
            }
        });
        interfaceC6285bM20988a.mo20990a(new a(answerId, askMessage, isBookSearch));
        this.f18866a.put(answerId, interfaceC6285bM20988a);
    }

    /* renamed from: i */
    public static AiLocalResource m20470i(CloudData cloudData) throws NoSuchAlgorithmException {
        String logo;
        String strM15644c;
        String url = cloudData.getUrl();
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        AiResource aiResource = new AiResource();
        aiResource.setResourceType(AiResource.RESOURCE_CATA_WEBVIEW);
        if (TextUtils.isEmpty(cloudData.getLogo())) {
            logo = m20473l(cloudData);
        } else {
            logo = cloudData.getLogo();
        }
        aiResource.setLogo(logo);
        if (url.lastIndexOf("/") == url.length() - 1) {
            strM15644c = C5142m.m15644c(url.substring(0, url.length() - 1));
        } else {
            strM15644c = C5142m.m15644c(url);
        }
        aiResource.setKey(strM15644c);
        aiResource.setTitle(cloudData.getTitle());
        aiResource.setAuthor(cloudData.getAuthor());
        aiResource.setSummary(cloudData.getAbstracts());
        aiResource.setSubtitle(cloudData.getFlags());
        aiResource.setExtJson(m20477q(cloudData, strM15644c, url));
        AiLocalResource aiLocalResource = new AiLocalResource();
        aiLocalResource.setSource(AiLocalResource.Source.UNKNOWN.ordinal());
        aiLocalResource.setResource(aiResource);
        return aiLocalResource;
    }

    /* renamed from: o */
    public static AbstractC7384m m20476o(AbstractC7375d askMessage, String answerId, String url) throws Exception {
        C6807e0<CloudSearchResponse> c6807e0Execute = m20469h(url).execute();
        o oVarU = d.d().u();
        String str = f18864b;
        oVarU.d(str, "response:" + answerId + "::" + c6807e0Execute);
        CloudSearchResponse cloudSearchResponseM22282a = c6807e0Execute.m22282a();
        if (cloudSearchResponseM22282a != null && cloudSearchResponseM22282a.getCode() == 1) {
            d.d().u().d(str, "response:" + answerId + "::" + C7905a.m26119g(cloudSearchResponseM22282a));
            String data = cloudSearchResponseM22282a.getData();
            if (TextUtils.isEmpty(data)) {
                return null;
            }
            Uri uri = Uri.parse(data);
            String path = uri.getPath();
            if (Objects.equals(path, C6290a.f19403p)) {
                return m20475n(uri, askMessage, answerId);
            }
            if (Objects.equals(path, C6290a.f19379U)) {
                return m20474m(answerId, uri);
            }
        }
        return null;
    }
}
