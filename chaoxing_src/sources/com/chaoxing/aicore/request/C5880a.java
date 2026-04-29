package com.chaoxing.aicore.request;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ax.C2815a;
import com.chaoxing.aicommon.utils.C5668m;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.data.AiLocalResource;
import com.chaoxing.aicore.data.AiResourceData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aicore.persistent.message.model.MessageStreamState;
import com.chaoxing.aicore.persistent.message.stream.C5829c;
import com.chaoxing.aicore.prop.RequestExtra;
import com.chaoxing.aicore.request.model.AiBookSearchData;
import com.chaoxing.aicore.request.model.CloudData;
import com.chaoxing.android.log.C6335d;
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
import p1145z4.C41869a;
import p708k6.C35268d;
import p761m6.C37667e;
import p978u5.AbstractC40445d;
import p978u5.C40458q;
import p978u5.C40459r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.request.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5880a extends AbstractC5930t {

    /* renamed from: d */
    public static final String f17232d = "a";

    /* renamed from: e */
    public static final C5880a f17233e = new C5880a();

    /* renamed from: b */
    public final Map<String, Integer> f17234b;

    /* renamed from: c */
    public RealEventSource f17235c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.a$a */
    public class a extends EventSourceListener {

        /* renamed from: a */
        public final /* synthetic */ String f17236a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC40445d f17237b;

        /* renamed from: c */
        public final /* synthetic */ C5929s f17238c;

        public a(final String val$answerId, final AbstractC40445d val$askMessage, final C5929s val$requestParam) {
            this.f17236a = val$answerId;
            this.f17237b = val$askMessage;
            this.f17238c = val$requestParam;
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onClosed(@NonNull EventSource eventSource) {
            super.onClosed(eventSource);
            C5880a.this.m19793s(this.f17236a);
            C6335d.m22919d().m23008u().mo22905d(C5880a.f17232d, "onClosed:" + this.f17236a);
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onEvent(@NonNull EventSource eventSource, @Nullable String id2, @Nullable String type, @NonNull String data) {
            boolean z11;
            super.onEvent(eventSource, id2, type, data);
            C6335d.m22919d().m23008u().mo22905d(C5880a.f17232d, "onEvent:" + this.f17236a + "::" + data);
            AiBookSearchData aiBookSearchDataM19794w = C5880a.m19794w(data);
            if (TextUtils.equals(aiBookSearchDataM19794w.getStatus(), "notfound")) {
                C5905e.m19954i(this.f17237b, this.f17236a, this.f17238c);
                return;
            }
            if (aiBookSearchDataM19794w.getCloudDataList() != null && !aiBookSearchDataM19794w.getCloudDataList().isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (TextUtils.isEmpty(aiBookSearchDataM19794w.getProcess()) && !z11) {
                C5880a.this.m19795o(this.f17236a, AiErrorMessage.ErrorType.request_error);
            } else if (z11) {
                C5880a.this.m19798u(this.f17236a, aiBookSearchDataM19794w);
            } else {
                C5880a.this.m19799v(this.f17236a, aiBookSearchDataM19794w);
            }
        }

        @Override // okhttp3.sse.EventSourceListener
        public void onFailure(@NonNull EventSource eventSource, @Nullable Throwable t11, @Nullable Response response) {
            super.onFailure(eventSource, t11, response);
            C5880a.this.m19797t(this.f17236a, eventSource);
            if (response != null) {
                C6335d.m22919d().m23008u().mo22905d(C5880a.f17232d, "onFailure:" + this.f17236a + "::" + response);
            }
            if (t11 != null) {
                C6335d.m22919d().m23008u().mo22905d(C5880a.f17232d, "Throwable:" + this.f17236a + "::" + t11.getMessage());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.a$b */
    public class b extends C2815a<List<CloudData>> {
    }

    /* renamed from: p */
    public static int[] m19791p(String process) {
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

    public C5880a() {
        super(RequesterType.book_search);
        this.f17234b = new ConcurrentHashMap();
    }

    /* renamed from: m */
    public static String m19789m(Map<String, String> params) {
        ArrayList arrayList = new ArrayList(params.keySet());
        Collections.sort(arrayList);
        StringBuilder sb2 = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                sb2.append("_key");
                sb2.append("=");
                sb2.append("4ffeab0fdb7fd2f4a1bac2f82369cceb");
                try {
                    return C5668m.m18904c(sb2.toString());
                } catch (Exception unused) {
                    return "";
                }
            }
            String str2 = (String) it.next();
            String str3 = params.get(str2);
            sb2.append(str2);
            sb2.append("=");
            if (str3 != null) {
                str = str3;
            }
            sb2.append(str);
            sb2.append("&");
        }
    }

    /* renamed from: n */
    public static Request m19790n(HashMap<String, String> params) {
        params.put("_time", System.currentTimeMillis() + "");
        params.put("token", "cfe8a113efd54fc4b9ee99675ae361f4");
        params.put("copyRight", AiAccountManager.m18917c().m18919d().getCopyRight() + "");
        params.put("industry", AiAccountManager.m18917c().m18919d().getIndustry() + "");
        HttpUrl.Builder builderNewBuilder = HttpUrl.parse("https://literaturesearch.mh.chaoxing.com/sse/events").newBuilder();
        for (String str : params.keySet()) {
            String str2 = params.get(str);
            if (str2 == null) {
                str2 = "";
            }
            builderNewBuilder.addQueryParameter(str, str2);
        }
        builderNewBuilder.addQueryParameter("inf_enc", m19789m(params));
        return new Request.Builder().url(builderNewBuilder.toString()).build();
    }

    /* renamed from: q */
    public static C5880a m19792q() {
        return f17233e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m19793s(String answerId) {
        if (this.f17234b.containsKey(answerId)) {
            m19795o(answerId, AiErrorMessage.ErrorType.force_stop);
        }
    }

    /* renamed from: w */
    public static AiBookSearchData m19794w(String data) {
        AiBookSearchData aiBookSearchData = (AiBookSearchData) C41869a.m169301a(data, AiBookSearchData.class);
        try {
            aiBookSearchData.setCloudDataList((List) C41869a.m169302b(aiBookSearchData.getDatas(), new b().m2969g()));
        } catch (Exception unused) {
        }
        return aiBookSearchData;
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: e */
    public void mo4551e(AbstractC40445d askMessage, String answerId, C5929s requestParam) {
        HashMap<String, String> mapM134994b = RequestExtra.f17156g.m134994b(requestParam.f17402h);
        if (mapM134994b == null) {
            mapM134994b = new HashMap<>();
        }
        Request requestM19790n = m19790n(mapM134994b);
        this.f17234b.put(answerId, -1);
        C6335d.m22919d().m23008u().mo22905d(f17232d, "request:" + askMessage.mo164391w0() + "---" + answerId);
        RealEventSource realEventSource = new RealEventSource(requestM19790n, new a(answerId, askMessage, requestParam));
        this.f17235c = realEventSource;
        realEventSource.connect(C37667e.m154746c());
    }

    /* renamed from: r */
    public final void m19796r() {
        if (this.f17234b.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17234b.keySet().iterator();
        while (it.hasNext()) {
            m19795o(it.next(), AiErrorMessage.ErrorType.force_stop);
        }
    }

    /* renamed from: t */
    public final void m19797t(String answerId, EventSource eventSource) {
        if (this.f17234b.containsKey(answerId)) {
            m19795o(answerId, m20158b(eventSource) ? AiErrorMessage.ErrorType.force_stop : AiErrorMessage.ErrorType.request_error);
        }
    }

    /* renamed from: u */
    public final void m19798u(String answerId, AiBookSearchData searchData) {
        this.f17234b.remove(answerId);
        int[] iArrM19791p = m19791p(searchData.getProcess());
        C40458q c40458qM19402v = C5807m.m19402v(answerId);
        c40458qM19402v.m164521D0(iArrM19791p[1]);
        c40458qM19402v.m164520C0(true);
        MessageCenter.m19324q().m19338v(c40458qM19402v);
        C40458q c40458qM19402v2 = C5807m.m19402v(answerId);
        c40458qM19402v2.m164521D0(iArrM19791p[1] + 1);
        c40458qM19402v2.m164520C0(true);
        MessageCenter.m19324q().m19339w(c40458qM19402v2, new MessageSetting(500L));
        List<AiLocalResource> listM140355f = C35268d.m140355f(searchData.getCloudDataList());
        AiResourceData aiResourceData = new AiResourceData();
        aiResourceData.setAnswer("为您找到以下信息");
        aiResourceData.setDataList(listM140355f);
        C40459r c40459rM19391k = C5807m.m19391k(answerId);
        c40459rM19391k.m164530z0(aiResourceData);
        if (!TextUtils.isEmpty(c40459rM19391k.m164529y0())) {
            c40459rM19391k.m164481k0(new C5829c(c40459rM19391k));
            c40459rM19391k.m164483l0(MessageStreamState.start);
        }
        MessageCenter.m19324q().m19339w(c40459rM19391k, new MessageSetting(800L));
    }

    /* renamed from: v */
    public final void m19799v(String answerId, AiBookSearchData searchData) {
        Integer num = this.f17234b.get(answerId);
        if (num == null) {
            return;
        }
        int[] iArrM19791p = m19791p(searchData.getProcess());
        if (iArrM19791p[0] == num.intValue()) {
            return;
        }
        this.f17234b.put(answerId, Integer.valueOf(iArrM19791p[0]));
        C40458q c40458qM19402v = C5807m.m19402v(answerId);
        c40458qM19402v.m164521D0(iArrM19791p[0]);
        c40458qM19402v.m164519B0(Math.max(iArrM19791p[1], 3));
        c40458qM19402v.m164520C0(true);
        MessageCenter.m19324q().m19338v(c40458qM19402v);
    }

    @Override // com.chaoxing.aicore.request.AbstractC5930t
    /* renamed from: a */
    public void mo19779a(Object... data) {
        m19796r();
        RealEventSource realEventSource = this.f17235c;
        if (realEventSource != null) {
            realEventSource.cancel();
            this.f17235c = null;
        }
    }

    /* renamed from: o */
    public final void m19795o(String msgId, AiErrorMessage.ErrorType errorType) {
        if (!TextUtils.isEmpty(msgId)) {
            this.f17234b.remove(msgId);
            AiErrorMessage aiErrorMessageM19383c = C5807m.m19383c(errorType);
            aiErrorMessageM19383c.m164458Y(msgId);
            MessageCenter.m19324q().m19338v(aiErrorMessageM19383c);
        }
    }
}
