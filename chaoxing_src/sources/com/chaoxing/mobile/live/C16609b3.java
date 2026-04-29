package com.chaoxing.mobile.live;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.chaoxing.mobile.C21883s;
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
import p1063wv.C41243d;
import p624he.C33627c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16609b3 {

    /* renamed from: f */
    public static final int f59310f = 50;

    /* renamed from: g */
    public static final long f59311g = 20000;

    /* renamed from: h */
    public static volatile C16609b3 f59312h;

    /* renamed from: i */
    public static Handler f59313i = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    public final Map<LiveId, LiveStatus> f59314a = new HashMap();

    /* renamed from: b */
    public final Set<C16694s1> f59315b = new HashSet();

    /* renamed from: c */
    public Runnable f59316c = new a();

    /* renamed from: d */
    public long f59317d;

    /* renamed from: e */
    public boolean f59318e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.b3$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16609b3.this.m64582l(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.b3$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Set val$liveIdSet;

        public b(final Set val$liveIdSet) {
            this.val$liveIdSet = val$liveIdSet;
        }

        @Override // java.lang.Runnable
        public void run() {
            List listSubList;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.val$liveIdSet);
                    this.val$liveIdSet.clear();
                    int i11 = 1;
                    while (true) {
                        int i12 = i11 * 50;
                        if (arrayList.size() >= i12) {
                            listSubList = arrayList.subList((i11 - 1) * 50, i12);
                        } else {
                            listSubList = arrayList.subList((i11 - 1) * 50, arrayList.size());
                        }
                        Map mapM64583m = C16609b3.this.m64583m(listSubList);
                        C16609b3.this.m64588r(mapM64583m);
                        C16609b3.this.m64584n(mapM64583m);
                        mapM64583m.clear();
                        listSubList.clear();
                        int i13 = i11 + 1;
                        if (arrayList.size() <= i11 * 50) {
                            break;
                        } else {
                            i11 = i13;
                        }
                    }
                    arrayList.clear();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                C16609b3.this.f59318e = false;
                C16609b3.this.m64587q();
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (Throwable th2) {
                C16609b3.this.f59318e = false;
                C16609b3.this.m64587q();
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public void m64586p() {
        m64582l(true);
    }

    /* renamed from: i */
    public static C16609b3 m64577i() {
        if (f59312h == null) {
            synchronized (C16609b3.class) {
                try {
                    if (f59312h == null) {
                        f59312h = new C16609b3();
                    }
                } finally {
                }
            }
        }
        return f59312h;
    }

    /* renamed from: g */
    public void m64578g(C16694s1 helper) {
        this.f59315b.add(helper);
        m64582l(false);
    }

    /* renamed from: h */
    public final Set<LiveId> m64579h() {
        HashSet hashSet = new HashSet();
        Iterator<C16694s1> it = this.f59315b.iterator();
        while (it.hasNext()) {
            C16694s1 next = it.next();
            if (next == null || C26119y.m106919e0(next.m64783i())) {
                it.remove();
            } else if (!next.m64787m()) {
                hashSet.addAll(next.m64784j());
            }
        }
        return hashSet;
    }

    /* renamed from: j */
    public LiveStatus m64580j(LiveId liveId) {
        if (this.f59314a.containsKey(liveId)) {
            return this.f59314a.get(liveId);
        }
        return null;
    }

    /* renamed from: k */
    public LiveStatus m64581k(String streamName, String vdoid) {
        if (streamName == null) {
            streamName = "";
        }
        if (vdoid == null) {
            vdoid = "";
        }
        for (Map.Entry<LiveId, LiveStatus> entry : this.f59314a.entrySet()) {
            LiveId key = entry.getKey();
            if (key != null) {
                String streamName2 = key.getStreamName();
                if (streamName2 == null) {
                    streamName2 = "";
                }
                String vdoid2 = key.getVdoid();
                if (vdoid2 == null) {
                    vdoid2 = "";
                }
                if (C26117w.m106852d(streamName, streamName2) && C26117w.m106852d(vdoid, vdoid2)) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }

    /* renamed from: l */
    public final void m64582l(boolean ignoreTime) {
        if (!ignoreTime && SystemClock.elapsedRealtime() - this.f59317d < 20000) {
            m64587q();
            return;
        }
        if (this.f59318e) {
            return;
        }
        this.f59317d = SystemClock.elapsedRealtime();
        this.f59318e = true;
        Set<LiveId> setM64579h = m64579h();
        if (setM64579h.isEmpty()) {
            this.f59318e = false;
        } else {
            new Thread(new b(setM64579h)).start();
        }
    }

    /* renamed from: m */
    public final Map<LiveId, LiveStatus> m64583m(List<LiveId> liveIds) {
        HashMap map = new HashMap();
        try {
            String strM87011ca = C21883s.m87011ca();
            ArrayList arrayList = new ArrayList();
            for (LiveId liveId : liveIds) {
                if (liveId != null) {
                    arrayList.add(liveId);
                }
            }
            HashMap map2 = new HashMap();
            map2.put("data", C41243d.m166798a().m107913D(arrayList));
            String strM135960h = C33627c.m135960h(strM87011ca, map2);
            LiveStatusResult liveStatusResult = !C26117w.m106865q(strM135960h) ? (LiveStatusResult) C41243d.m166798a().m107935r(strM135960h, LiveStatusResult.class) : null;
            if (liveStatusResult != null && liveStatusResult.getResult() != 0 && liveStatusResult.getData() != null && !liveStatusResult.getData().isEmpty()) {
                for (LiveStatus liveStatus : liveStatusResult.getData()) {
                    if (liveStatus != null) {
                        LiveId liveId2 = new LiveId();
                        liveId2.setStreamName(liveStatus.getStreamName());
                        liveId2.setVdoid(liveStatus.getVdoid());
                        map.put(liveId2, liveStatus);
                    }
                }
            }
            return map;
        } catch (Exception e11) {
            e11.printStackTrace();
            return map;
        }
    }

    /* renamed from: n */
    public final void m64584n(Map<LiveId, LiveStatus> statusMap) {
        Iterator<C16694s1> it = this.f59315b.iterator();
        while (it.hasNext()) {
            C16694s1 next = it.next();
            if (next == null || C26119y.m106919e0(next.m64783i())) {
                it.remove();
            } else {
                next.m64789o(statusMap);
            }
        }
    }

    /* renamed from: o */
    public void m64585o(C16694s1 helper) {
        this.f59315b.remove(helper);
    }

    /* renamed from: q */
    public final void m64587q() {
        f59313i.removeCallbacks(this.f59316c);
        f59313i.postDelayed(this.f59316c, 20000L);
    }

    /* renamed from: r */
    public final void m64588r(Map<LiveId, LiveStatus> statusMap) {
        this.f59314a.putAll(statusMap);
    }

    /* renamed from: s */
    public void m64589s(LiveId liveId, LiveStatus status) {
        this.f59314a.put(liveId, status);
        HashMap map = new HashMap();
        map.put(liveId, status);
        m64584n(map);
    }
}
