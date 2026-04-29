package com.chaoxing.mobile.live;

import android.content.Context;
import android.os.Handler;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.s1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16694s1 {

    /* renamed from: h */
    public static final int f59487h = 3856;

    /* renamed from: a */
    public Context f59488a;

    /* renamed from: b */
    public Handler f59489b = new Handler();

    /* renamed from: c */
    public Set<LiveId> f59490c = new HashSet();

    /* renamed from: d */
    public Map<LiveId, LiveStatus> f59491d = new HashMap();

    /* renamed from: e */
    public c f59492e;

    /* renamed from: f */
    public boolean f59493f;

    /* renamed from: g */
    public boolean f59494g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.s1$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Map val$newStatusMap;

        public a(final Map val$newStatusMap) {
            this.val$newStatusMap = val$newStatusMap;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(C16694s1.this.f59488a)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (C16694s1.this.f59490c.isEmpty()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Set<Map.Entry> setEntrySet = this.val$newStatusMap.entrySet();
            boolean z11 = false;
            for (Map.Entry entry : setEntrySet) {
                LiveId liveId = (LiveId) entry.getKey();
                LiveStatus liveStatus = (LiveStatus) entry.getValue();
                if (C16694s1.this.f59490c.contains(liveId)) {
                    LiveStatus liveStatus2 = (LiveStatus) C16694s1.this.f59491d.get(liveId);
                    if (liveStatus2 == null || !liveStatus2.equalsStatus(liveStatus)) {
                        z11 = true;
                    }
                    C16694s1.this.f59491d.put(liveId, liveStatus);
                }
            }
            setEntrySet.clear();
            if (z11 && C16694s1.this.f59492e != null) {
                C16694s1.this.f59492e.onUpdate();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.s1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ InterfaceC16616c3 val$callback;
        final /* synthetic */ String val$liveId;
        final /* synthetic */ String val$vdoid;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.s1$b$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Map val$finalStatusMap;

            public a(final Map val$finalStatusMap) {
                this.val$finalStatusMap = val$finalStatusMap;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Map.Entry entry = (Map.Entry) this.val$finalStatusMap.entrySet().iterator().next();
                b.this.val$callback.m64599a((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public b(final String val$liveId, final String val$vdoid, final InterfaceC16616c3 val$callback) {
            this.val$liveId = val$liveId;
            this.val$vdoid = val$vdoid;
            this.val$callback = val$callback;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            a aVar;
            Handler handler;
            NBSRunnableInstrumentation.preRunMethod(this);
            HashMap map = null;
            try {
                try {
                    String strM135959g = C33627c.m135959g(C21883s.m87103ic(this.val$liveId, this.val$vdoid));
                    C6335d.m22919d().mo22952m("Live Response Live Status : result = " + strM135959g);
                    if (!C26117w.m106865q(strM135959g)) {
                        String strOptString = new JSONObject(strM135959g).optString("livestatus");
                        if (!C26117w.m106865q(strOptString)) {
                            int i11 = Integer.parseInt(strOptString);
                            HashMap map2 = new HashMap();
                            try {
                                map2.put(this.val$liveId, Integer.valueOf(i11));
                                map = map2;
                            } catch (Exception e11) {
                                e = e11;
                                map = map2;
                                e.printStackTrace();
                                C16694s1.this.f59494g = false;
                                if (map == null) {
                                    map = new HashMap();
                                    map.put(this.val$liveId, 3856);
                                }
                                handler = C16694s1.this.f59489b;
                                aVar = new a(map);
                                handler.post(aVar);
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            } catch (Throwable th2) {
                                th = th2;
                                map = map2;
                                C16694s1.this.f59494g = false;
                                if (map == null) {
                                    map = new HashMap();
                                    map.put(this.val$liveId, 3856);
                                }
                                C16694s1.this.f59489b.post(new a(map));
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th;
                            }
                        }
                    }
                    C16694s1.this.f59494g = false;
                    if (map == null) {
                        map = new HashMap();
                        map.put(this.val$liveId, 3856);
                    }
                    handler = C16694s1.this.f59489b;
                    aVar = new a(map);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e12) {
                e = e12;
            }
            handler.post(aVar);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.s1$c */
    public interface c {
        void onUpdate();
    }

    /* renamed from: p */
    public void m64790p() {
        this.f59493f = false;
        C16609b3.m64577i().m64585o(this);
        this.f59492e = null;
        this.f59490c.clear();
        this.f59491d.clear();
    }

    /* renamed from: q */
    public void m64791q() {
        this.f59493f = true;
        C16609b3.m64577i().m64585o(this);
    }

    /* renamed from: r */
    public void m64792r() {
        this.f59493f = false;
        C16609b3.m64577i().m64578g(this);
    }

    /* renamed from: g */
    public void m64781g(List<LiveId> liveIds) {
        if (liveIds == null || liveIds.isEmpty()) {
            return;
        }
        this.f59490c.addAll(liveIds);
        C16609b3.m64577i().m64586p();
    }

    /* renamed from: h */
    public void m64782h(List<Attachment> attachmentList) {
        LiveParams liveParams;
        if (attachmentList == null || attachmentList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(attachmentList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AttChatCourse att_chat_course = ((Attachment) it.next()).getAtt_chat_course();
            if (att_chat_course != null && att_chat_course.getType() == 4 && (liveParams = (LiveParams) att_chat_course.getLiveParams(LiveParams.class)) != null && !C26117w.m106865q(liveParams.getStreamName())) {
                LiveId liveId = new LiveId();
                liveId.setStreamName(liveParams.getStreamName());
                liveId.setVdoid(liveParams.getVdoid());
                arrayList2.add(liveId);
            }
        }
        m64781g(arrayList2);
    }

    /* renamed from: i */
    public Context m64783i() {
        return this.f59488a;
    }

    /* renamed from: j */
    public Set<LiveId> m64784j() {
        return this.f59490c;
    }

    /* renamed from: m */
    public boolean m64787m() {
        return this.f59493f;
    }

    /* renamed from: n */
    public void m64788n(final String liveId, final String vdoid, final InterfaceC16616c3 callback) {
        if (this.f59494g) {
            return;
        }
        this.f59494g = true;
        new Thread(new b(liveId, vdoid, callback)).start();
    }

    /* renamed from: o */
    public void m64789o(Map<LiveId, LiveStatus> statusMap) {
        if (this.f59492e == null || C26119y.m106919e0(this.f59488a)) {
            return;
        }
        HashMap map = new HashMap();
        map.putAll(statusMap);
        this.f59489b.post(new a(map));
    }

    /* renamed from: s */
    public void m64793s(LiveId liveId, LiveStatus status) {
        this.f59490c.add(liveId);
        C16609b3.m64577i().m64589s(liveId, status);
    }

    public C16694s1(Context context, c onUpdateStatusListener) {
        this.f59488a = context;
        this.f59492e = onUpdateStatusListener;
        if (onUpdateStatusListener != null) {
            C16609b3.m64577i().m64578g(this);
        }
    }

    /* renamed from: k */
    public LiveStatus m64785k(LiveId liveId) {
        return C16609b3.m64577i().m64580j(liveId);
    }

    /* renamed from: l */
    public LiveStatus m64786l(String streamName, String vdoid) {
        return C16609b3.m64577i().m64581k(streamName, vdoid);
    }
}
