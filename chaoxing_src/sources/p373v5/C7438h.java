package p373v5;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.alipay.sdk.widget.C3978d;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p311p4.C6610a;
import p311p4.InterfaceC6612c;
import p363u5.C7386o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v5.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7438h {

    /* renamed from: b */
    public static volatile C7438h f23119b;

    /* renamed from: a */
    public final MediatorLiveData<List<AiNoticeCache>> f23120a = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$a */
    public class a implements InterfaceC6612c<Long> {

        /* renamed from: a */
        public final /* synthetic */ Context f23121a;

        /* renamed from: b */
        public final /* synthetic */ String f23122b;

        public a(final Context val$context, final String val$puid) {
            this.f23121a = val$context;
            this.f23122b = val$puid;
        }

        /* renamed from: a */
        public Long m24910a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(C7434d.m24889i(this.f23121a, this.f23122b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ Long doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM24910a = m24910a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM24910a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$b */
    public class b implements InterfaceC6612c<List<AiNoticeCache>> {

        /* renamed from: a */
        public final /* synthetic */ Context f23124a;

        /* renamed from: b */
        public final /* synthetic */ String f23125b;

        public b(final Context val$context, final String val$puid) {
            this.f23124a = val$context;
            this.f23125b = val$puid;
        }

        /* renamed from: a */
        public List<AiNoticeCache> m24911a() throws Throwable {
            long endTime;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AiNoticeCache> listM24887g = C7434d.m24887g(this.f23124a, this.f23125b);
            ArrayList arrayList = new ArrayList();
            for (AiNoticeCache aiNoticeCache : listM24887g) {
                if (aiNoticeCache.getSourceType() == 2) {
                    endTime = aiNoticeCache.getStartTime();
                } else {
                    endTime = aiNoticeCache.getEndTime();
                }
                if (endTime <= System.currentTimeMillis() + TimeUnit.HOURS.toMillis(24L)) {
                    if (aiNoticeCache.getReadCount() == -1) {
                        aiNoticeCache.setReadCount(1);
                    }
                    if (aiNoticeCache.getReadCount() >= 1) {
                        arrayList.add(aiNoticeCache);
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ List<AiNoticeCache> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AiNoticeCache> listM24911a = m24911a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM24911a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$c */
    public class c implements InterfaceC6612c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f23127a;

        /* renamed from: b */
        public final /* synthetic */ String f23128b;

        public c(final Context val$context, final String val$puid) {
            this.f23127a = val$context;
            this.f23128b = val$puid;
        }

        /* renamed from: a */
        public Integer m24912a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C7434d.m24888h(this.f23127a, this.f23128b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ Integer doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM24912a = m24912a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM24912a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$d */
    public class d implements InterfaceC6612c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f23130a;

        /* renamed from: b */
        public final /* synthetic */ String f23131b;

        /* renamed from: c */
        public final /* synthetic */ Context f23132c;

        public d(final String[] val$noticeInfos, final String val$puid, final Context val$context) {
            this.f23130a = val$noticeInfos;
            this.f23131b = val$puid;
            this.f23132c = val$context;
        }

        /* renamed from: a */
        public Boolean m24913a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str : this.f23130a) {
                AiNoticeCache aiNoticeCacheM24899e = C7438h.this.m24899e(str, this.f23131b, this.f23132c);
                arrayList.add(aiNoticeCacheM24899e);
                arrayList2.add(aiNoticeCacheM24899e.getNoticeId() + "");
            }
            for (AiNoticeCache aiNoticeCache : C7434d.m24890j(this.f23132c, this.f23131b, arrayList2)) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        AiNoticeCache aiNoticeCache2 = (AiNoticeCache) it.next();
                        if (aiNoticeCache.getNoticeId() == aiNoticeCache2.getNoticeId()) {
                            aiNoticeCache2.setReadCount(aiNoticeCache.getReadCount());
                            break;
                        }
                    }
                }
            }
            C7434d.m24885e(this.f23132c, this.f23131b, arrayList);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM24913a = m24913a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM24913a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$e */
    public class e implements InterfaceC6612c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f23134a;

        /* renamed from: b */
        public final /* synthetic */ List f23135b;

        public e(final String val$puid, final List val$aiNoticeCaches) {
            this.f23134a = val$puid;
            this.f23135b = val$aiNoticeCaches;
        }

        /* renamed from: a */
        public Boolean m24914a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7434d.m24893m(this.f23134a, this.f23135b, 1);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM24914a = m24914a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM24914a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$f */
    public class f implements InterfaceC6612c<List<C7386o>> {

        /* renamed from: a */
        public final /* synthetic */ Context f23137a;

        /* renamed from: b */
        public final /* synthetic */ String f23138b;

        public f(final Context val$context, final String val$puid) {
            this.f23137a = val$context;
            this.f23138b = val$puid;
        }

        /* renamed from: a */
        public List<C7386o> m24915a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            List<AiNoticeCache> listM24891k = C7434d.m24891k(this.f23137a, this.f23138b);
            HashMap map = new HashMap();
            for (AiNoticeCache aiNoticeCache : listM24891k) {
                if (!map.containsKey(Integer.valueOf(aiNoticeCache.getPushMessage()))) {
                    map.put(Integer.valueOf(aiNoticeCache.getPushMessage()), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(aiNoticeCache.getPushMessage()))).add(aiNoticeCache);
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(C5281m.m16130j((List) map.get((Integer) it.next())));
            }
            C7434d.m24893m(this.f23138b, listM24891k, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ List<C7386o> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<C7386o> listM24915a = m24915a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM24915a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$g */
    public class g implements InterfaceC6612c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f23140a;

        public g(final String val$puid) {
            this.f23140a = val$puid;
        }

        /* renamed from: a */
        public Boolean m24916a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C7434d.m24884d(this.f23140a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p311p4.InterfaceC6612c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM24916a = m24916a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM24916a;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m24896c(MediatorLiveData mediatorLiveData, AiCallData aiCallData) {
        if (aiCallData == null || !aiCallData.isSuccess()) {
            return;
        }
        mediatorLiveData.postValue((List) aiCallData.getData());
    }

    /* renamed from: g */
    public static C7438h m24898g() {
        if (f23119b == null) {
            synchronized (C7438h.class) {
                try {
                    if (f23119b == null) {
                        f23119b = new C7438h();
                    }
                } finally {
                }
            }
        }
        return f23119b;
    }

    /* renamed from: e */
    public final AiNoticeCache m24899e(String noticeInfo, String puid, Context context) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        AiNoticeCache aiNoticeCache = new AiNoticeCache();
        JSONObject jSONObject = new JSONObject(noticeInfo);
        String strOptString = jSONObject.optString("attachment");
        aiNoticeCache.setNoticeId(jSONObject.optLong("id", 0L));
        aiNoticeCache.setAttachmentJson(strOptString);
        String strOptString2 = jSONObject.optString("extendParam");
        if (TextUtils.isEmpty(strOptString2)) {
            strOptString2 = jSONObject.optString("extendParamStr");
        }
        if (TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        JSONObject jSONObject2 = new JSONObject(new JSONObject(strOptString2).optString("cparams"));
        int iOptInt = jSONObject2.optInt("rawType", 0);
        aiNoticeCache.setSourceType(iOptInt);
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("funConfig");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("content")) == null) {
            return null;
        }
        aiNoticeCache.setCourseName(jSONObjectOptJSONObject.optString("courseName"));
        aiNoticeCache.setKey(jSONObjectOptJSONObject.optString("key"));
        aiNoticeCache.setCourseType(jSONObjectOptJSONObject.optString("courseType"));
        long jOptLong = jSONObjectOptJSONObject.optLong("startTime");
        long jOptLong2 = jSONObjectOptJSONObject.optLong("endTime");
        if (iOptInt != 2) {
            jOptLong = jOptLong2;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis >= jOptLong || jOptLong > jCurrentTimeMillis + TimeUnit.HOURS.toMillis(24L)) {
            aiNoticeCache.setReadCount(-1);
        } else {
            aiNoticeCache.setReadCount(1);
        }
        aiNoticeCache.setEndTime(jSONObjectOptJSONObject.optLong("endTime"));
        aiNoticeCache.setStartTime(jSONObjectOptJSONObject.optLong("startTime"));
        aiNoticeCache.setCourseId(jSONObjectOptJSONObject.optString("courseId"));
        aiNoticeCache.setTitle(jSONObjectOptJSONObject.optString(C3978d.f8041v));
        aiNoticeCache.setPuid(puid);
        return aiNoticeCache;
    }

    /* renamed from: f */
    public MediatorLiveData<List<AiNoticeCache>> m24900f() {
        return this.f23120a;
    }

    /* renamed from: h */
    public LiveData<AiCallData<Long>> m24901h(Context context, String puid) {
        return C6610a.m21746b(new a(context, puid)).execute();
    }

    /* renamed from: i */
    public void m24902i(Context context, String puid) {
        C6610a.m21746b(new b(context, puid)).execute().observeForever(new Observer() { // from class: v5.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C7438h.m24895b(this.f23113a, (AiCallData) obj);
            }
        });
    }

    /* renamed from: j */
    public LiveData<AiCallData<Integer>> m24903j(Context context, String puid) {
        return C6610a.m21746b(new c(context, puid)).execute();
    }

    /* renamed from: k */
    public LiveData<List<C7386o>> m24904k(Context context, String puid) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C6610a.m21746b(new f(context, puid)).execute(), new Observer() { // from class: v5.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C7438h.m24896c(mediatorLiveData, (AiCallData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<Boolean> m24905l(final Context context, final String puid, String[] noticeInfos) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C6610a.m21746b(new d(noticeInfos, puid, context)).execute().observeForever(new Observer() { // from class: v5.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C7438h.m24894a(this.f23114a, context, puid, mediatorLiveData, (AiCallData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: n */
    public boolean m24907n(Context context, String puid, String[] noticeInfos) {
        AiNoticeCache aiNoticeCacheM24899e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : noticeInfos) {
            try {
                aiNoticeCacheM24899e = m24899e(str, puid, context);
            } catch (JSONException e10) {
                e10.printStackTrace();
                aiNoticeCacheM24899e = null;
            }
            arrayList.add(aiNoticeCacheM24899e);
            arrayList2.add(aiNoticeCacheM24899e.getNoticeId() + "");
        }
        for (AiNoticeCache aiNoticeCache : C7434d.m24890j(context, puid, arrayList2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    AiNoticeCache aiNoticeCache2 = (AiNoticeCache) it.next();
                    if (aiNoticeCache.getNoticeId() == aiNoticeCache2.getNoticeId()) {
                        aiNoticeCache2.setReadCount(aiNoticeCache.getReadCount());
                        break;
                    }
                }
            }
        }
        return C7434d.m24885e(context, puid, arrayList) > 0;
    }

    /* renamed from: o */
    public LiveData<AiCallData<Boolean>> m24908o(String puid) {
        return C6610a.m21746b(new g(puid)).execute();
    }

    /* renamed from: p */
    public void m24909p(String puid, List<AiNoticeCache> aiNoticeCaches) {
        C6610a.m21746b(new e(puid, aiNoticeCaches)).execute();
    }

    /* renamed from: a */
    public static /* synthetic */ void m24894a(C7438h c7438h, Context context, String str, MediatorLiveData mediatorLiveData, AiCallData aiCallData) {
        c7438h.getClass();
        if (aiCallData != null && aiCallData.isSuccess()) {
            c7438h.m24902i(context, str);
            mediatorLiveData.postValue(Boolean.TRUE);
        } else {
            mediatorLiveData.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m24895b(C7438h c7438h, AiCallData aiCallData) {
        c7438h.getClass();
        if (aiCallData != null && aiCallData.isSuccess()) {
            c7438h.f23120a.setValue((List) aiCallData.getData());
        }
    }

    /* renamed from: m */
    public long m24906m(Context context, String puid) {
        return C7434d.m24889i(context, puid);
    }
}
