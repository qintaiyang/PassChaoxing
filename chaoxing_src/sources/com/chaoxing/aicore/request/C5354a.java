package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5142m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5303c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.model.AiBookSearchData;
import com.chaoxing.aicore.request.model.CloudData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.sse.RealEventSource;
import okhttp3.sse.EventSource;
import okhttp3.sse.EventSourceListener;
import p258k6.C6103d;
import p278m6.C6236c;
import p278m6.C6238e;
import p363u5.AbstractC7375d;
import p363u5.C7388q;
import p363u5.C7389r;
import p412z4.C7905a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5354a extends AbstractC5404t {

    /* renamed from: d */
    public static final String f15505d = "a";

    /* renamed from: e */
    public static final C5354a f15506e = new C5354a();

    /* renamed from: b */
    public final Map<String, Integer> f15507b;

    /* renamed from: c */
    public RealEventSource f15508c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.a$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f15509a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC7375d f15510b;

        /* renamed from: c */
        public final /* synthetic */ C5403s f15511c;

        public a(final String val$answerId, final AbstractC7375d val$askMessage, final C5403s val$requestParam) {
            this.f15509a = val$answerId;
            this.f15510b = val$askMessage;
            this.f15511c = val$requestParam;
        }

        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5354a.this.m16534s(this.f15509a);
            com.chaoxing.android.log.d.d().u().d(C5354a.f15505d, "onClosed:" + this.f15509a);
        }

        public void onEvent(@NonNull EventSource eventSource, @Nullable String id, @Nullable String type, @NonNull String data) {
            boolean z9;
            super.onEvent(eventSource, id, type, data);
            com.chaoxing.android.log.d.d().u().d(C5354a.f15505d, "onEvent:" + this.f15509a + "::" + data);
            AiBookSearchData aiBookSearchDataM16535w = C5354a.m16535w(data);
            if (TextUtils.equals(aiBookSearchDataM16535w.getStatus(), "notfound")) {
                C5379e.m16695i(this.f15510b, this.f15509a, this.f15511c);
                return;
            }
            if (aiBookSearchDataM16535w.getCloudDataList() != null && !aiBookSearchDataM16535w.getCloudDataList().isEmpty()) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (TextUtils.isEmpty(aiBookSearchDataM16535w.getProcess()) && !z9) {
                C5354a.this.m16536o(this.f15509a, AiErrorMessage.ErrorType.request_error);
            } else if (z9) {
                C5354a.this.m16539u(this.f15509a, aiBookSearchDataM16535w);
            } else {
                C5354a.this.m16540v(this.f15509a, aiBookSearchDataM16535w);
            }
        }

        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t9, @Nullable Response response) {
            super.onFailure(eventSource, t9, response);
            C5354a.this.m16538t(this.f15509a, eventSource);
            if (response != null) {
                com.chaoxing.android.log.d.d().u().d(C5354a.f15505d, "onFailure:" + this.f15509a + "::" + response);
            }
            if (t9 != null) {
                com.chaoxing.android.log.d.d().u().d(C5354a.f15505d, "Throwable:" + this.f15509a + "::" + t9.getMessage());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.a$b */
    public class b extends ax.a<List<CloudData>> {
    }

    /* renamed from: p */
    public static int[] m16532p(String process) {
        int[] iArr = new int[2];
        try {
            String[] strArrSplit = process.split("/");
            if (strArrSplit.length == 2) {
                iArr[0] = Integer.parseInt(strArrSplit[0]);
                iArr[1] = Integer.parseInt(strArrSplit[1]);
            }
        } catch (Exception unused) {
        }
        return iArr;
    }

    public C5354a() {
        super(RequesterType.book_search);
        this.f15507b = new ConcurrentHashMap();
    }

    /* renamed from: m */
    public static String m16530m(Map<String, String> params) {
        ArrayList arrayList = new ArrayList(params.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                sb.append("_key");
                sb.append("=");
                sb.append("4ffeab0fdb7fd2f4a1bac2f82369cceb");
                try {
                    return C5142m.m15644c(sb.toString());
                } catch (Exception unused) {
                    return "";
                }
            }
            String str2 = (String) it.next();
            String str3 = params.get(str2);
            sb.append(str2);
            sb.append("=");
            if (str3 != null) {
                str = str3;
            }
            sb.append(str);
            sb.append("&");
        }
    }

    /* renamed from: n */
    public static Request m16531n(HashMap<String, String> params) {
        params.put("_time", System.currentTimeMillis() + "");
        params.put("token", "cfe8a113efd54fc4b9ee99675ae361f4");
        params.put(C6236c.f19181f, AiAccountManager.m15657c().m15659d().getCopyRight() + "");
        params.put(C6236c.f19182g, AiAccountManager.m15657c().m15659d().getIndustry() + "");
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse("https://literaturesearch.mh.chaoxing.com/sse/events").newBuilder();
        for (String str : params.keySet()) {
            String str2 = params.get(str);
            if (str2 == null) {
                str2 = "";
            }
            builderNewBuilder.addQueryParameter(str, str2);
        }
        builderNewBuilder.addQueryParameter("inf_enc", m16530m(params));
        return new Request.Builder().url(builderNewBuilder.toString()).build();
    }

    /* renamed from: q */
    public static C5354a m16533q() {
        return f15506e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m16534s(String answerId) {
        if (this.f15507b.containsKey(answerId)) {
            m16536o(answerId, AiErrorMessage.ErrorType.force_stop);
        }
    }

    /* renamed from: w */
    public static AiBookSearchData m16535w(String data) {
        AiBookSearchData aiBookSearchData = (AiBookSearchData) C7905a.m26113a(data, AiBookSearchData.class);
        try {
            aiBookSearchData.setCloudDataList((List) C7905a.m26114b(aiBookSearchData.getDatas(), new b().g()));
        } catch (Exception unused) {
        }
        return aiBookSearchData;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: e */
    public void mo16520e(AbstractC7375d askMessage, String answerId, C5403s requestParam) {
        HashMap<String, String> mapM19915b = RequestExtra.f15429g.m19915b(requestParam.f15675h);
        if (mapM19915b == null) {
            mapM19915b = new HashMap<>();
        }
        Request requestM16531n = m16531n(mapM19915b);
        this.f15507b.put(answerId, -1);
        com.chaoxing.android.log.d.d().u().d(f15505d, "request:" + askMessage.mo24613w0() + "---" + answerId);
        RealEventSource realEventSource = new RealEventSource(requestM16531n, new a(answerId, askMessage, requestParam));
        this.f15508c = realEventSource;
        realEventSource.connect(C6238e.m20735c());
    }

    /* renamed from: r */
    public final void m16537r() {
        if (this.f15507b.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f15507b.keySet().iterator();
        while (it.hasNext()) {
            m16536o(it.next(), AiErrorMessage.ErrorType.force_stop);
        }
    }

    /* renamed from: t */
    public final void m16538t(String answerId, EventSource eventSource) {
        if (this.f15507b.containsKey(answerId)) {
            m16536o(answerId, m16899b(eventSource) ? AiErrorMessage.ErrorType.force_stop : AiErrorMessage.ErrorType.request_error);
        }
    }

    /* renamed from: u */
    public final void m16539u(String answerId, AiBookSearchData searchData) {
        this.f15507b.remove(answerId);
        int[] iArrM16532p = m16532p(searchData.getProcess());
        C7388q c7388qM16142v = C5281m.m16142v(answerId);
        c7388qM16142v.m24743D0(iArrM16532p[1]);
        c7388qM16142v.m24742C0(true);
        MessageCenter.m16064q().m16078v(c7388qM16142v);
        C7388q c7388qM16142v2 = C5281m.m16142v(answerId);
        c7388qM16142v2.m24743D0(iArrM16532p[1] + 1);
        c7388qM16142v2.m24742C0(true);
        MessageCenter.m16064q().m16079w(c7388qM16142v2, new MessageSetting(500L));
        List<AiLocalResource> listM20467f = C6103d.m20467f(searchData.getCloudDataList());
        AiResourceData aiResourceData = new AiResourceData();
        aiResourceData.setAnswer("为您找到以下信息");
        aiResourceData.setDataList(listM20467f);
        C7389r c7389rM16131k = C5281m.m16131k(answerId);
        c7389rM16131k.m24752z0(aiResourceData);
        if (!TextUtils.isEmpty(c7389rM16131k.m24751y0())) {
            c7389rM16131k.m24703k0(new C5303c(c7389rM16131k));
            c7389rM16131k.m24705l0(MessageStreamState.start);
        }
        MessageCenter.m16064q().m16079w(c7389rM16131k, new MessageSetting(800L));
    }

    /* renamed from: v */
    public final void m16540v(String answerId, AiBookSearchData searchData) {
        Integer num = this.f15507b.get(answerId);
        if (num == null) {
            return;
        }
        int[] iArrM16532p = m16532p(searchData.getProcess());
        if (iArrM16532p[0] == num.intValue()) {
            return;
        }
        this.f15507b.put(answerId, Integer.valueOf(iArrM16532p[0]));
        C7388q c7388qM16142v = C5281m.m16142v(answerId);
        c7388qM16142v.m24743D0(iArrM16532p[0]);
        c7388qM16142v.m24741B0(Math.max(iArrM16532p[1], 3));
        c7388qM16142v.m24742C0(true);
        MessageCenter.m16064q().m16078v(c7388qM16142v);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5404t
    /* renamed from: a */
    public void mo16519a(Object... data) {
        m16537r();
        RealEventSource realEventSource = this.f15508c;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f15508c = null;
        }
    }

    /* renamed from: o */
    public final void m16536o(String msgId, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(msgId)) {
            this.f15507b.remove(msgId);
            AiErrorMessage aiErrorMessageM16123c = C5281m.m16123c(errorType);
            aiErrorMessageM16123c.m24680Y(msgId);
            MessageCenter.m16064q().m16078v(aiErrorMessageM16123c);
        }
    }
}
