package p1009v5;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import hk.C33666o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p978u5.C40456o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v5.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40655h {

    /* renamed from: b */
    public static volatile C40655h f148256b;

    /* renamed from: a */
    public final MediatorLiveData<List<AiNoticeCache>> f148257a = new MediatorLiveData<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$a */
    public class a implements InterfaceC38904c<Long> {

        /* renamed from: a */
        public final /* synthetic */ Context f148258a;

        /* renamed from: b */
        public final /* synthetic */ String f148259b;

        public a(final Context val$context, final String val$puid) {
            this.f148258a = val$context;
            this.f148259b = val$puid;
        }

        /* renamed from: a */
        public Long m165408a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lValueOf = Long.valueOf(C40651d.m165387i(this.f148258a, this.f148259b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lValueOf;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ Long doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Long lM165408a = m165408a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return lM165408a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$b */
    public class b implements InterfaceC38904c<List<AiNoticeCache>> {

        /* renamed from: a */
        public final /* synthetic */ Context f148261a;

        /* renamed from: b */
        public final /* synthetic */ String f148262b;

        public b(final Context val$context, final String val$puid) {
            this.f148261a = val$context;
            this.f148262b = val$puid;
        }

        /* renamed from: a */
        public List<AiNoticeCache> m165409a() throws Throwable {
            long endTime;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AiNoticeCache> listM165385g = C40651d.m165385g(this.f148261a, this.f148262b);
            ArrayList arrayList = new ArrayList();
            for (AiNoticeCache aiNoticeCache : listM165385g) {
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

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ List<AiNoticeCache> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<AiNoticeCache> listM165409a = m165409a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM165409a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$c */
    public class c implements InterfaceC38904c<Integer> {

        /* renamed from: a */
        public final /* synthetic */ Context f148264a;

        /* renamed from: b */
        public final /* synthetic */ String f148265b;

        public c(final Context val$context, final String val$puid) {
            this.f148264a = val$context;
            this.f148265b = val$puid;
        }

        /* renamed from: a */
        public Integer m165410a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numValueOf = Integer.valueOf(C40651d.m165386h(this.f148264a, this.f148265b));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numValueOf;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ Integer doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numM165410a = m165410a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numM165410a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$d */
    public class d implements InterfaceC38904c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String[] f148267a;

        /* renamed from: b */
        public final /* synthetic */ String f148268b;

        /* renamed from: c */
        public final /* synthetic */ Context f148269c;

        public d(final String[] val$noticeInfos, final String val$puid, final Context val$context) {
            this.f148267a = val$noticeInfos;
            this.f148268b = val$puid;
            this.f148269c = val$context;
        }

        /* renamed from: a */
        public Boolean m165411a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (String str : this.f148267a) {
                AiNoticeCache aiNoticeCacheM165397e = C40655h.this.m165397e(str, this.f148268b, this.f148269c);
                arrayList.add(aiNoticeCacheM165397e);
                arrayList2.add(aiNoticeCacheM165397e.getNoticeId() + "");
            }
            for (AiNoticeCache aiNoticeCache : C40651d.m165388j(this.f148269c, this.f148268b, arrayList2)) {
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
            C40651d.m165383e(this.f148269c, this.f148268b, arrayList);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM165411a = m165411a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM165411a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$e */
    public class e implements InterfaceC38904c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f148271a;

        /* renamed from: b */
        public final /* synthetic */ List f148272b;

        public e(final String val$puid, final List val$aiNoticeCaches) {
            this.f148271a = val$puid;
            this.f148272b = val$aiNoticeCaches;
        }

        /* renamed from: a */
        public Boolean m165412a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40651d.m165391m(this.f148271a, this.f148272b, 1);
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM165412a = m165412a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM165412a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$f */
    public class f implements InterfaceC38904c<List<C40456o>> {

        /* renamed from: a */
        public final /* synthetic */ Context f148274a;

        /* renamed from: b */
        public final /* synthetic */ String f148275b;

        public f(final Context val$context, final String val$puid) {
            this.f148274a = val$context;
            this.f148275b = val$puid;
        }

        /* renamed from: a */
        public List<C40456o> m165413a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            List<AiNoticeCache> listM165389k = C40651d.m165389k(this.f148274a, this.f148275b);
            HashMap map = new HashMap();
            for (AiNoticeCache aiNoticeCache : listM165389k) {
                if (!map.containsKey(Integer.valueOf(aiNoticeCache.getPushMessage()))) {
                    map.put(Integer.valueOf(aiNoticeCache.getPushMessage()), new ArrayList());
                }
                ((List) map.get(Integer.valueOf(aiNoticeCache.getPushMessage()))).add(aiNoticeCache);
            }
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                arrayList.add(C5807m.m19390j((List) map.get((Integer) it.next())));
            }
            C40651d.m165391m(this.f148275b, listM165389k, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ List<C40456o> doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<C40456o> listM165413a = m165413a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM165413a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: v5.h$g */
    public class g implements InterfaceC38904c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ String f148277a;

        public g(final String val$puid) {
            this.f148277a = val$puid;
        }

        /* renamed from: a */
        public Boolean m165414a() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C40651d.m165382d(this.f148277a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p850p4.InterfaceC38904c
        public /* bridge */ /* synthetic */ Boolean doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM165414a = m165414a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM165414a;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m165394c(MediatorLiveData mediatorLiveData, AiCallData aiCallData) {
        if (aiCallData == null || !aiCallData.isSuccess()) {
            return;
        }
        mediatorLiveData.postValue((List) aiCallData.getData());
    }

    /* renamed from: g */
    public static C40655h m165396g() {
        if (f148256b == null) {
            synchronized (C40655h.class) {
                try {
                    if (f148256b == null) {
                        f148256b = new C40655h();
                    }
                } finally {
                }
            }
        }
        return f148256b;
    }

    /* renamed from: e */
    public final AiNoticeCache m165397e(String noticeInfo, String puid, Context context) throws JSONException {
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
        int iOptInt = jSONObject2.optInt(C33666o.f128693a0, 0);
        aiNoticeCache.setSourceType(iOptInt);
        JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("funConfig");
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("content")) == null) {
            return null;
        }
        aiNoticeCache.setCourseName(jSONObjectOptJSONObject.optString("courseName"));
        aiNoticeCache.setKey(jSONObjectOptJSONObject.optString("key"));
        aiNoticeCache.setCourseType(jSONObjectOptJSONObject.optString("courseType"));
        long jOptLong = jSONObjectOptJSONObject.optLong(AnalyticsConfig.RTD_START_TIME);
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
        aiNoticeCache.setStartTime(jSONObjectOptJSONObject.optLong(AnalyticsConfig.RTD_START_TIME));
        aiNoticeCache.setCourseId(jSONObjectOptJSONObject.optString("courseId"));
        aiNoticeCache.setTitle(jSONObjectOptJSONObject.optString("title"));
        aiNoticeCache.setPuid(puid);
        return aiNoticeCache;
    }

    /* renamed from: f */
    public MediatorLiveData<List<AiNoticeCache>> m165398f() {
        return this.f148257a;
    }

    /* renamed from: h */
    public LiveData<AiCallData<Long>> m165399h(Context context, String puid) {
        return C38902a.m158853b(new a(context, puid)).execute();
    }

    /* renamed from: i */
    public void m165400i(Context context, String puid) {
        C38902a.m158853b(new b(context, puid)).execute().observeForever(new Observer() { // from class: v5.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40655h.m165393b(this.f148250a, (AiCallData) obj);
            }
        });
    }

    /* renamed from: j */
    public LiveData<AiCallData<Integer>> m165401j(Context context, String puid) {
        return C38902a.m158853b(new c(context, puid)).execute();
    }

    /* renamed from: k */
    public LiveData<List<C40456o>> m165402k(Context context, String puid) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(C38902a.m158853b(new f(context, puid)).execute(), new Observer() { // from class: v5.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40655h.m165394c(mediatorLiveData, (AiCallData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: l */
    public LiveData<Boolean> m165403l(final Context context, final String puid, String[] noticeInfos) {
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C38902a.m158853b(new d(noticeInfos, puid, context)).execute().observeForever(new Observer() { // from class: v5.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C40655h.m165392a(this.f148251a, context, puid, mediatorLiveData, (AiCallData) obj);
            }
        });
        return mediatorLiveData;
    }

    /* renamed from: n */
    public boolean m165405n(Context context, String puid, String[] noticeInfos) {
        AiNoticeCache aiNoticeCacheM165397e;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : noticeInfos) {
            try {
                aiNoticeCacheM165397e = m165397e(str, puid, context);
            } catch (JSONException e11) {
                e11.printStackTrace();
                aiNoticeCacheM165397e = null;
            }
            arrayList.add(aiNoticeCacheM165397e);
            arrayList2.add(aiNoticeCacheM165397e.getNoticeId() + "");
        }
        for (AiNoticeCache aiNoticeCache : C40651d.m165388j(context, puid, arrayList2)) {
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
        return C40651d.m165383e(context, puid, arrayList) > 0;
    }

    /* renamed from: o */
    public LiveData<AiCallData<Boolean>> m165406o(String puid) {
        return C38902a.m158853b(new g(puid)).execute();
    }

    /* renamed from: p */
    public void m165407p(String puid, List<AiNoticeCache> aiNoticeCaches) {
        C38902a.m158853b(new e(puid, aiNoticeCaches)).execute();
    }

    /* renamed from: a */
    public static /* synthetic */ void m165392a(C40655h c40655h, Context context, String str, MediatorLiveData mediatorLiveData, AiCallData aiCallData) {
        c40655h.getClass();
        if (aiCallData != null && aiCallData.isSuccess()) {
            c40655h.m165400i(context, str);
            mediatorLiveData.postValue(Boolean.TRUE);
        } else {
            mediatorLiveData.postValue(Boolean.FALSE);
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m165393b(C40655h c40655h, AiCallData aiCallData) {
        c40655h.getClass();
        if (aiCallData != null && aiCallData.isSuccess()) {
            c40655h.f148257a.setValue((List) aiCallData.getData());
        }
    }

    /* renamed from: m */
    public long m165404m(Context context, String puid) {
        return C40651d.m165387i(context, puid);
    }
}
