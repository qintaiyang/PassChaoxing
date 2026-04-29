package p708k6;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.aicommon.async.AiCallData;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.C5806l;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aicore.request.C5905e;
import com.chaoxing.aicore.request.C5929s;
import com.chaoxing.aicore.request.agent.InterfaceC5882a;
import com.chaoxing.aicore.request.model.CloudData;
import com.chaoxing.aicore.request.model.CloudResult;
import com.chaoxing.aicore.request.model.CloudSearchResponse;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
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
import p1145z4.C41869a;
import p761m6.C37666d;
import p776n4.C37868a;
import p776n4.InterfaceC37869b;
import p776n4.InterfaceC37870c;
import p776n4.InterfaceC37871d;
import p777n5.C37875a;
import p956t4.C40159b;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40459r;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C35268d {

    /* renamed from: b */
    public static final String f133191b = "d";

    /* renamed from: c */
    public static final C35268d f133192c = new C35268d();

    /* renamed from: a */
    public final Map<String, InterfaceC37869b<?>> f133193a = new ConcurrentHashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: k6.d$a */
    public class a implements InterfaceC37871d<AbstractC40454m> {

        /* renamed from: a */
        public final /* synthetic */ String f133194a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f133195b;

        /* renamed from: c */
        public final /* synthetic */ boolean f133196c;

        public a(final String val$answerId, final AbstractC40445d val$askMessage, final boolean val$isBookSearch) {
            this.f133194a = val$answerId;
            this.f133195b = val$askMessage;
            this.f133196c = val$isBookSearch;
        }

        @Override // p776n4.InterfaceC37871d
        /* renamed from: a */
        public void mo3996a(AiCallData<AbstractC40454m> data) {
            C35268d.this.f133193a.remove(this.f133194a);
            if (!data.isSuccess() || data.getData() == null) {
                C5905e.m19954i(this.f133195b, this.f133194a, new C5929s());
                return;
            }
            AbstractC40454m data2 = data.getData();
            if (this.f133196c && (data2 instanceof C40459r)) {
                ((C40459r) data2).m164527w0().setSourceType(1);
            }
            MessageCenter.m19324q().m19338v(data.getData());
        }

        @Override // p776n4.InterfaceC37871d
        public void onCancel() {
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(AiErrorMessage.ErrorType.force_stop);
            aiErrorMessageM19383c.m164458Y(this.f133194a);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }

    /* renamed from: e */
    public static String m140354e(CloudData cloudData) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", "100000019");
            jSONObject.put("key", cloudData.getObjectId());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isfile", true);
            jSONObject2.put("name", cloudData.getName());
            jSONObject2.put("objectId", cloudData.getObjectId());
            jSONObject.put("content", jSONObject2.toString());
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static List<AiLocalResource> m140355f(List<CloudData> data) {
        ArrayList arrayList = new ArrayList();
        for (CloudData cloudData : data) {
            AiLocalResource aiLocalResourceM140358i = cloudData.getSourceType() == 1 ? m140358i(cloudData) : m140356g(cloudData);
            if (aiLocalResourceM140358i != null) {
                arrayList.add(aiLocalResourceM140358i);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static AiLocalResource m140356g(CloudData cloudData) {
        AiResource aiResource = new AiResource();
        aiResource.setResourceType("100000019");
        aiResource.setLogo(TextUtils.isEmpty(cloudData.getLogo()) ? m140361l(cloudData) : cloudData.getLogo());
        aiResource.setKey(cloudData.getObjectId());
        String title = cloudData.getTitle();
        if (TextUtils.isEmpty(title) && !TextUtils.isEmpty(cloudData.getName())) {
            title = cloudData.getName().substring(0, title.indexOf(C3734b.f7400h));
        }
        aiResource.setTitle(title);
        aiResource.setAuthor(cloudData.getAuthor());
        aiResource.setSummary(cloudData.getAbstracts());
        aiResource.setSubtitle(cloudData.getFlags());
        aiResource.setExtJson(m140354e(cloudData));
        AiLocalResource aiLocalResource = new AiLocalResource();
        aiLocalResource.setSource(AiLocalResource.Source.UNKNOWN.ordinal());
        aiLocalResource.setResource(aiResource);
        return aiLocalResource;
    }

    /* renamed from: h */
    public static InterfaceC39530d<CloudSearchResponse> m140357h(String url) {
        if (!url.contains("robotUid")) {
            StringBuilder sb2 = new StringBuilder(url);
            if (url.contains("?")) {
                sb2.append("&");
            } else {
                sb2.append("?");
            }
            sb2.append("robotUid=");
            sb2.append(AiAccountManager.m18917c().m18919d().getUid());
            sb2.append("&");
            sb2.append("robotTime=");
            sb2.append(System.currentTimeMillis());
            sb2.append("&");
            sb2.append("bot_source=");
            sb2.append("xiaoxing");
            url = sb2.toString();
        }
        return ((InterfaceC5882a) C40159b.m163172e("https://literaturesearch.mh.chaoxing.com/").m164368n(C37666d.m154745b()).m164369o(InterfaceC5882a.class)).m19834h(url);
    }

    /* renamed from: j */
    public static String m140359j(String iframeUrl) {
        try {
            URL url = new URL(iframeUrl);
            if (TextUtils.equals(url.getHost(), "m.chaoxing.com")) {
                String query = url.getQuery();
                if (!TextUtils.isEmpty(query)) {
                    String[] strArrSplit = query.split("&");
                    StringBuilder sb2 = new StringBuilder();
                    boolean z11 = false;
                    boolean z12 = false;
                    for (String str : strArrSplit) {
                        int iIndexOf = str.indexOf("=");
                        String strSubstring = str.substring(0, iIndexOf);
                        String strSubstring2 = str.substring(iIndexOf + 1);
                        if (!TextUtils.equals(strSubstring.trim(), "uid")) {
                            sb2.append(str);
                            sb2.append("&");
                        } else if (TextUtils.isEmpty(strSubstring2.trim())) {
                            String uid = AiAccountManager.m18917c().m18919d().getUid();
                            sb2.append(strSubstring);
                            sb2.append("=");
                            sb2.append(uid);
                            sb2.append("&");
                            z11 = true;
                            z12 = true;
                        } else {
                            z11 = true;
                            sb2.append(str);
                            sb2.append("&");
                        }
                    }
                    if (!z11) {
                        sb2.append("&");
                        sb2.append("uid");
                        sb2.append("=");
                        sb2.append(AiAccountManager.m18917c().m18919d().getUid());
                        z12 = true;
                    }
                    String string = sb2.toString();
                    if (string.endsWith("&")) {
                        string = string.substring(0, string.length() - 1);
                    }
                    if (z12) {
                        return iframeUrl.substring(0, iframeUrl.lastIndexOf("?")) + "?" + string;
                    }
                }
            }
            return iframeUrl;
        } catch (Exception e11) {
            e11.printStackTrace();
            return iframeUrl;
        }
    }

    /* renamed from: k */
    public static C35268d m140360k() {
        return f133192c;
    }

    /* renamed from: l */
    public static String m140361l(CloudData cloudData) {
        String name;
        int iLastIndexOf;
        if (cloudData == null || TextUtils.isEmpty(cloudData.getName()) || (iLastIndexOf = (name = cloudData.getName()).lastIndexOf(C3734b.f7400h)) == -1 || iLastIndexOf == name.length() - 1) {
            return "";
        }
        String lowerCase = name.substring(iLastIndexOf + 1).toLowerCase();
        return (TextUtils.equals("ppt", lowerCase) || TextUtils.equals("pptx", lowerCase) || TextUtils.equals("pptm", lowerCase)) ? "https://p.cldisk.com/star3/origin/0b7908f8d8c0849328a27b68e2e094ee.png" : (TextUtils.equals("doc", lowerCase) || TextUtils.equals("docx", lowerCase)) ? "https://p.cldisk.com/star3/origin/295bbf8234ae865c64af2c6a34f81d1a.png" : (TextUtils.equals("rar", lowerCase) || TextUtils.equals("zip", lowerCase)) ? "https://p.cldisk.com/star3/origin/03bc29e4d3ba4ee4f583fb8f50b58246.png" : (TextUtils.equals("jpg", lowerCase) || TextUtils.equals("png", lowerCase) || TextUtils.equals("jpeg", lowerCase) || TextUtils.equals("psd", lowerCase) || TextUtils.equals("tiff", lowerCase) || TextUtils.equals("gif", lowerCase) || TextUtils.equals("bmp", lowerCase) || TextUtils.equals("heic", lowerCase)) ? "" : (TextUtils.equals("mp4", lowerCase) || TextUtils.equals("3gp", lowerCase) || TextUtils.equals("avi", lowerCase) || TextUtils.equals("rmvb", lowerCase) || TextUtils.equals("rm", lowerCase) || TextUtils.equals("asf", lowerCase) || TextUtils.equals("divx", lowerCase) || TextUtils.equals("mpg", lowerCase) || TextUtils.equals("mpeg", lowerCase) || TextUtils.equals("mpe", lowerCase) || TextUtils.equals("mkv", lowerCase) || TextUtils.equals("vob", lowerCase) || TextUtils.equals("flv", lowerCase) || TextUtils.equals("m4v", lowerCase) || TextUtils.equals("mov", lowerCase) || TextUtils.equals("f4v", lowerCase) || TextUtils.equals("wmv", lowerCase)) ? "https://p.cldisk.com/star3/origin/49efb3f530899befe7a10626716cce73.png" : (TextUtils.equals("mp3", lowerCase) || TextUtils.equals("wav", lowerCase) || TextUtils.equals("ogg", lowerCase) || TextUtils.equals("amr", lowerCase) || TextUtils.equals("mp3pro", lowerCase) || TextUtils.equals("ra", lowerCase) || TextUtils.equals("rma", lowerCase) || TextUtils.equals("real", lowerCase) || TextUtils.equals("midi", lowerCase) || TextUtils.equals("mid", lowerCase) || TextUtils.equals("mod", lowerCase) || TextUtils.equals("flac", lowerCase) || TextUtils.equals("ape", lowerCase) || TextUtils.equals("aac", lowerCase) || TextUtils.equals("aiff", lowerCase) || TextUtils.equals("m4a", lowerCase) || TextUtils.equals("wav", lowerCase) || TextUtils.equals("wma", lowerCase)) ? "https://p.cldisk.com/star3/origin/ab0d258a6d6172ba7cbe1731abdedbc4.png" : TextUtils.equals("pdf", lowerCase) ? "https://p.cldisk.com/star3/origin/7580af734fbc443ecbaf6d9eb6c8591c.png" : TextUtils.equals("epub", lowerCase) ? "https://p.cldisk.com/star3/origin/0e382a293c0125572526af98b90a5e2b.png" : (TextUtils.equals("xlsx", lowerCase) || TextUtils.equals("xls", lowerCase) || TextUtils.equals("xlsm", lowerCase) || TextUtils.equals("xltm", lowerCase) || TextUtils.equals("xlsb", lowerCase)) ? "https://p.cldisk.com/star3/origin/dff28a7385d57357c2f7ac7be3136121.png" : TextUtils.equals("txt", lowerCase) ? "https://p.cldisk.com/star3/origin/17763b324e3fed4edc97f6982f3931e9.png" : TextUtils.equals("pdz", lowerCase) ? "https://p.cldisk.com/star3/origin/db106630d1ce7d6f88dc8e6620af076e.png" : "";
    }

    /* renamed from: m */
    public static AbstractC40454m m140362m(String answerId, Uri uri) {
        String queryParameter = uri.getQueryParameter("data");
        if (TextUtils.isEmpty(queryParameter)) {
            return null;
        }
        List<AiLocalResource> listM140355f = m140355f(((CloudResult) C41869a.m169301a(queryParameter, CloudResult.class)).getList());
        AiResourceData aiResourceData = new AiResourceData();
        aiResourceData.setAnswer("为您找到以下信息");
        aiResourceData.setDataList(listM140355f);
        C40459r c40459rM19391k = C5807m.m19391k(answerId);
        c40459rM19391k.m164530z0(aiResourceData);
        if (!TextUtils.isEmpty(c40459rM19391k.m164529y0())) {
            c40459rM19391k.m164481k0(new C5829c(c40459rM19391k));
            c40459rM19391k.m164483l0(MessageStreamState.start);
        }
        return c40459rM19391k;
    }

    /* renamed from: n */
    public static AbstractC40454m m140363n(Uri uri, AbstractC40445d askMessage, String answerId) throws UnsupportedEncodingException {
        AiData aiData = new AiData();
        aiData.setAnswerType("TEXT");
        String queryParameter = uri.getQueryParameter("url");
        try {
            queryParameter = URLDecoder.decode(queryParameter, "UTF-8");
        } catch (Exception unused) {
        }
        aiData.setMobileIframeUrl(m140359j(queryParameter));
        AbstractC40454m abstractC40454mMo19380b = C5806l.m19378c().mo19380b(askMessage, answerId, aiData);
        if (abstractC40454mMo19380b != null) {
            abstractC40454mMo19380b.m164458Y(answerId);
        }
        return abstractC40454mMo19380b;
    }

    /* renamed from: q */
    public static String m140365q(CloudData cloudData, String key, String url) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cataid", "100000015");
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
    public void m140366c(String msgId) {
        InterfaceC37869b<?> interfaceC37869bRemove = this.f133193a.remove(msgId);
        if (interfaceC37869bRemove != null) {
            interfaceC37869bRemove.cancel();
        }
    }

    /* renamed from: d */
    public void m140367d() {
        if (this.f133193a.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f133193a.keySet().iterator();
        while (it.hasNext()) {
            m140366c(it.next());
        }
    }

    /* renamed from: p */
    public void m140368p(final AbstractC40445d askMessage, final String answerId, final String url, boolean isBookSearch) {
        InterfaceC37869b<?> interfaceC37869bM155840a = C37868a.m155840a(new InterfaceC37870c() { // from class: k6.c
            @Override // p776n4.InterfaceC37870c
            public final Object doInBackground() {
                return C35268d.m140364o(askMessage, answerId, url);
            }
        });
        interfaceC37869bM155840a.mo155842a(new a(answerId, askMessage, isBookSearch));
        this.f133193a.put(answerId, interfaceC37869bM155840a);
    }

    /* renamed from: i */
    public static AiLocalResource m140358i(CloudData cloudData) throws NoSuchAlgorithmException {
        String logo;
        String strM18904c;
        String url = cloudData.getUrl();
        if (TextUtils.isEmpty(url)) {
            return null;
        }
        AiResource aiResource = new AiResource();
        aiResource.setResourceType("100000015");
        if (TextUtils.isEmpty(cloudData.getLogo())) {
            logo = m140361l(cloudData);
        } else {
            logo = cloudData.getLogo();
        }
        aiResource.setLogo(logo);
        if (url.lastIndexOf("/") == url.length() - 1) {
            strM18904c = C5668m.m18904c(url.substring(0, url.length() - 1));
        } else {
            strM18904c = C5668m.m18904c(url);
        }
        aiResource.setKey(strM18904c);
        aiResource.setTitle(cloudData.getTitle());
        aiResource.setAuthor(cloudData.getAuthor());
        aiResource.setSummary(cloudData.getAbstracts());
        aiResource.setSubtitle(cloudData.getFlags());
        aiResource.setExtJson(m140365q(cloudData, strM18904c, url));
        AiLocalResource aiLocalResource = new AiLocalResource();
        aiLocalResource.setSource(AiLocalResource.Source.UNKNOWN.ordinal());
        aiLocalResource.setResource(aiResource);
        return aiLocalResource;
    }

    /* renamed from: o */
    public static AbstractC40454m m140364o(AbstractC40445d askMessage, String answerId, String url) throws Exception {
        C39533e0<CloudSearchResponse> c39533e0Execute = m140357h(url).execute();
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        String str = f133191b;
        abstractC6346oM23008u.mo22905d(str, "response:" + answerId + "::" + c39533e0Execute);
        CloudSearchResponse cloudSearchResponseM160413a = c39533e0Execute.m160413a();
        if (cloudSearchResponseM160413a != null && cloudSearchResponseM160413a.getCode() == 1) {
            C6335d.m22919d().m23008u().mo22905d(str, "response:" + answerId + "::" + C41869a.m169307g(cloudSearchResponseM160413a));
            String data = cloudSearchResponseM160413a.getData();
            if (TextUtils.isEmpty(data)) {
                return null;
            }
            Uri uri = Uri.parse(data);
            String path = uri.getPath();
            if (Objects.equals(path, C37875a.f139890p)) {
                return m140363n(uri, askMessage, answerId);
            }
            if (Objects.equals(path, C37875a.f139866U)) {
                return m140362m(answerId, uri);
            }
        }
        return null;
    }
}
