package com.ksyun.media.player.misc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ksyun.media.player.KSYMediaPlayer;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.ksyun.media.player.misc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28285d {

    /* renamed from: a */
    private static final int f106736a = 12;

    /* renamed from: b */
    private static final int f106737b = 13;

    /* renamed from: c */
    private static final int f106738c = 14;

    /* renamed from: h */
    private WeakReference<KSYMediaPlayer> f106743h;

    /* renamed from: n */
    private long f106749n;

    /* renamed from: o */
    private int f106750o;

    /* renamed from: p */
    private int f106751p;

    /* renamed from: r */
    private int f106753r;

    /* renamed from: s */
    private int f106754s;

    /* renamed from: d */
    private final int f106739d = 10;

    /* renamed from: e */
    private final String f106740e = "#KSYFILELIST";

    /* renamed from: f */
    private final String f106741f = "#KSY_DURATION:";

    /* renamed from: g */
    private final String f106742g = "\r\n";

    /* renamed from: q */
    private boolean f106752q = false;

    /* renamed from: t */
    private Handler.Callback f106755t = new Handler.Callback() { // from class: com.ksyun.media.player.misc.d.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            switch (message.what) {
                case 12:
                    C28285d.m113681a(C28285d.this);
                    C28285d.m113683b(C28285d.this);
                    C28285d.this.f106746k.set(message.arg1, (String) message.obj);
                    break;
                case 13:
                    C28285d.m113681a(C28285d.this);
                    break;
                case 14:
                    C28285d.this.m113686c();
                    break;
            }
            if (C28285d.this.f106753r != C28285d.this.f106744i.size()) {
                return false;
            }
            C28285d.this.m113686c();
            return false;
        }
    };

    /* renamed from: i */
    private List<String> f106744i = new ArrayList();

    /* renamed from: j */
    private ExecutorService f106745j = Executors.newSingleThreadExecutor();

    /* renamed from: k */
    private ArrayList<String> f106746k = new ArrayList<>();

    /* renamed from: l */
    private Handler f106747l = new Handler(Looper.getMainLooper(), this.f106755t);

    /* renamed from: m */
    private Map<String, String> f106748m = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.ksyun.media.player.misc.d$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (int i11 = 0; i11 < C28285d.this.f106744i.size() && !C28285d.this.f106752q; i11++) {
                String str = (String) C28285d.this.f106744i.get(i11);
                KSYProbeMediaInfo kSYProbeMediaInfo = new KSYProbeMediaInfo();
                kSYProbeMediaInfo.probeMediaInfo(str, C28285d.this.f106750o, C28285d.this.f106748m, true);
                if (System.currentTimeMillis() - C28285d.this.f106749n >= C28285d.this.f106751p) {
                    if (!C28285d.this.f106752q) {
                        C28285d.this.f106752q = true;
                        C28285d.this.f106747l.obtainMessage(14).sendToTarget();
                    }
                } else {
                    long mediaDuration = kSYProbeMediaInfo.getMediaDuration();
                    if (mediaDuration > 0) {
                        C28285d.this.f106747l.obtainMessage(12, i11, 0, String.valueOf(mediaDuration)).sendToTarget();
                    } else {
                        C28285d.this.f106747l.obtainMessage(13, i11, 0).sendToTarget();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m113681a(C28285d c28285d) {
        int i11 = c28285d.f106753r;
        c28285d.f106753r = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    public static /* synthetic */ int m113683b(C28285d c28285d) {
        int i11 = c28285d.f106754s;
        c28285d.f106754s = i11 + 1;
        return i11;
    }

    /* renamed from: b */
    private void m113684b() {
        this.f106744i.clear();
        this.f106748m.clear();
        this.f106753r = 0;
        this.f106754s = 0;
        this.f106750o = 10;
        this.f106751p = 10000;
        if (!this.f106746k.isEmpty()) {
            this.f106746k.clear();
        }
        this.f106746k = null;
        WeakReference<KSYMediaPlayer> weakReference = this.f106743h;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f106743h = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m113686c() {
        if (this.f106754s <= 0) {
            WeakReference<KSYMediaPlayer> weakReference = this.f106743h;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f106743h.get().prepareSourceList(null, false);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("#KSYFILELIST");
        sb2.append("\r\n");
        for (int i11 = 0; i11 < this.f106744i.size(); i11++) {
            if (Long.valueOf(this.f106746k.get(i11)).longValue() > 0) {
                sb2.append("#KSY_DURATION:");
                sb2.append(String.valueOf(r3 / 1000));
                sb2.append("\r\n");
                sb2.append(this.f106744i.get(i11));
                sb2.append("\r\n");
            }
        }
        WeakReference<KSYMediaPlayer> weakReference2 = this.f106743h;
        if (weakReference2 == null || weakReference2.get() == null) {
            return;
        }
        this.f106743h.get().prepareSourceList(sb2.toString(), true);
    }

    /* renamed from: a */
    public void m113699a(List<String> list, Map<String, String> map) {
        m113684b();
        this.f106744i.addAll(list);
        if (map != null) {
            this.f106748m.putAll(map);
        }
    }

    /* renamed from: a */
    public void m113697a(int i11) {
        if (i11 > 0) {
            this.f106750o = i11;
            this.f106751p = i11 * 1000;
        }
    }

    /* renamed from: a */
    public void m113698a(KSYMediaPlayer kSYMediaPlayer, long j11) {
        if (this.f106744i.isEmpty()) {
            return;
        }
        this.f106749n = j11;
        this.f106743h = new WeakReference<>(kSYMediaPlayer);
        this.f106746k = new ArrayList<>(Collections.nCopies(this.f106744i.size(), "0"));
        this.f106745j.execute(new a());
    }

    /* renamed from: a */
    public void m113696a() {
        this.f106752q = true;
        this.f106745j.shutdown();
        this.f106747l.removeCallbacksAndMessages(null);
    }
}
