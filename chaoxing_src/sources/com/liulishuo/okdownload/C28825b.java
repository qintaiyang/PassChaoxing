package com.liulishuo.okdownload;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.C28854g;
import com.liulishuo.okdownload.core.C28829c;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p639hz.AbstractC33724b;
import p639hz.C33728f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.okdownload.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28825b {

    /* renamed from: f */
    public static final String f108435f = "DownloadContext";

    /* renamed from: g */
    public static final Executor f108436g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), C28829c.m115065E("OkDownload Serial", false));

    /* renamed from: a */
    public final C28854g[] f108437a;

    /* renamed from: b */
    public volatile boolean f108438b;

    /* renamed from: c */
    @Nullable
    public final InterfaceC28826c f108439c;

    /* renamed from: d */
    public final f f108440d;

    /* renamed from: e */
    public Handler f108441e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$scheduleTaskList;
        final /* synthetic */ InterfaceC28851d val$targetListener;

        public a(List list, InterfaceC28851d interfaceC28851d) {
            this.val$scheduleTaskList = list;
            this.val$targetListener = interfaceC28851d;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = this.val$scheduleTaskList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C28854g c28854g = (C28854g) it.next();
                if (!C28825b.this.m114991g()) {
                    C28825b.this.m114988d(c28854g.m115277P());
                    break;
                }
                c28854g.m115296r(this.val$targetListener);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.liulishuo.okdownload.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C28825b c28825b = C28825b.this;
            c28825b.f108439c.mo114938b(c28825b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.b$c */
    public static class c {

        /* renamed from: a */
        public final C28825b f108442a;

        /* renamed from: a */
        public c m114997a(C28854g c28854g, C28854g c28854g2) {
            C28854g[] c28854gArr = this.f108442a.f108437a;
            for (int i11 = 0; i11 < c28854gArr.length; i11++) {
                if (c28854gArr[i11] == c28854g) {
                    c28854gArr[i11] = c28854g2;
                }
            }
            return this;
        }

        public c(C28825b c28825b) {
            this.f108442a = c28825b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.b$d */
    public static class d {

        /* renamed from: a */
        public final ArrayList<C28854g> f108443a;

        /* renamed from: b */
        public final f f108444b;

        /* renamed from: c */
        public InterfaceC28826c f108445c;

        public d() {
            this(new f());
        }

        public d(f fVar) {
            this(fVar, new ArrayList());
        }

        /* renamed from: a */
        public C28854g m114998a(@NonNull C28854g.a aVar) {
            if (this.f108444b.f108449a != null) {
                aVar.m115312h(this.f108444b.f108449a);
            }
            if (this.f108444b.f108451c != null) {
                aVar.m115317m(this.f108444b.f108451c.intValue());
            }
            if (this.f108444b.f108452d != null) {
                aVar.m115311g(this.f108444b.f108452d.intValue());
            }
            if (this.f108444b.f108453e != null) {
                aVar.m115319o(this.f108444b.f108453e.intValue());
            }
            if (this.f108444b.f108458j != null) {
                aVar.m115320p(this.f108444b.f108458j.booleanValue());
            }
            if (this.f108444b.f108454f != null) {
                aVar.m115318n(this.f108444b.f108454f.intValue());
            }
            if (this.f108444b.f108455g != null) {
                aVar.m115307c(this.f108444b.f108455g.booleanValue());
            }
            if (this.f108444b.f108456h != null) {
                aVar.m115313i(this.f108444b.f108456h.intValue());
            }
            if (this.f108444b.f108457i != null) {
                aVar.m115314j(this.f108444b.f108457i.booleanValue());
            }
            C28854g c28854gM115306b = aVar.m115306b();
            if (this.f108444b.f108459k != null) {
                c28854gM115306b.m115288d0(this.f108444b.f108459k);
            }
            this.f108443a.add(c28854gM115306b);
            return c28854gM115306b;
        }

        /* renamed from: b */
        public C28854g m114999b(@NonNull String str) {
            if (this.f108444b.f108450b != null) {
                return m114998a(new C28854g.a(str, this.f108444b.f108450b).m115310f(Boolean.TRUE));
            }
            throw new IllegalArgumentException("If you want to bind only with url, you have to provide parentPath on QueueSet!");
        }

        /* renamed from: c */
        public d m115000c(@NonNull C28854g c28854g) {
            int iIndexOf = this.f108443a.indexOf(c28854g);
            if (iIndexOf >= 0) {
                this.f108443a.set(iIndexOf, c28854g);
                return this;
            }
            this.f108443a.add(c28854g);
            return this;
        }

        /* renamed from: d */
        public C28825b m115001d() {
            return new C28825b((C28854g[]) this.f108443a.toArray(new C28854g[this.f108443a.size()]), this.f108445c, this.f108444b);
        }

        /* renamed from: e */
        public d m115002e(InterfaceC28826c interfaceC28826c) {
            this.f108445c = interfaceC28826c;
            return this;
        }

        /* renamed from: f */
        public void m115003f(int i11) {
            for (C28854g c28854g : (List) this.f108443a.clone()) {
                if (c28854g.mo115043c() == i11) {
                    this.f108443a.remove(c28854g);
                }
            }
        }

        /* renamed from: g */
        public void m115004g(@NonNull C28854g c28854g) {
            this.f108443a.remove(c28854g);
        }

        public d(f fVar, ArrayList<C28854g> arrayList) {
            this.f108444b = fVar;
            this.f108443a = arrayList;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.b$e */
    public static class e extends AbstractC33724b {

        /* renamed from: a */
        public final AtomicInteger f108446a;

        /* renamed from: b */
        @NonNull
        public final InterfaceC28826c f108447b;

        /* renamed from: c */
        @NonNull
        public final C28825b f108448c;

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskEnd(@NonNull C28854g c28854g, @NonNull EndCause endCause, @Nullable Exception exc) {
            int iDecrementAndGet = this.f108446a.decrementAndGet();
            this.f108447b.mo114937a(this.f108448c, c28854g, endCause, exc, iDecrementAndGet);
            if (iDecrementAndGet <= 0) {
                this.f108447b.mo114938b(this.f108448c);
                C28829c.m115075i(C28825b.f108435f, "taskEnd and remainCount " + iDecrementAndGet);
            }
        }

        public e(@NonNull C28825b c28825b, @NonNull InterfaceC28826c interfaceC28826c, int i11) {
            this.f108446a = new AtomicInteger(i11);
            this.f108447b = interfaceC28826c;
            this.f108448c = c28825b;
        }

        @Override // com.liulishuo.okdownload.InterfaceC28851d
        public void taskStart(@NonNull C28854g c28854g) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.okdownload.b$f */
    public static class f {

        /* renamed from: a */
        public Map<String, List<String>> f108449a;

        /* renamed from: b */
        public Uri f108450b;

        /* renamed from: c */
        public Integer f108451c;

        /* renamed from: d */
        public Integer f108452d;

        /* renamed from: e */
        public Integer f108453e;

        /* renamed from: f */
        public Integer f108454f;

        /* renamed from: g */
        public Boolean f108455g;

        /* renamed from: h */
        public Integer f108456h;

        /* renamed from: i */
        public Boolean f108457i;

        /* renamed from: j */
        public Boolean f108458j;

        /* renamed from: k */
        public Object f108459k;

        /* renamed from: A */
        public f m115016A(Integer num) {
            this.f108456h = num;
            return this;
        }

        /* renamed from: B */
        public f m115017B(@NonNull String str) {
            return m115018C(new File(str));
        }

        /* renamed from: D */
        public f m115019D(@NonNull Uri uri) {
            this.f108450b = uri;
            return this;
        }

        /* renamed from: I */
        public f m115024I(Object obj) {
            this.f108459k = obj;
            return this;
        }

        /* renamed from: J */
        public f m115025J(Boolean bool) {
            this.f108458j = bool;
            return this;
        }

        /* renamed from: l */
        public d m115026l() {
            return new d(this);
        }

        /* renamed from: m */
        public Uri m115027m() {
            return this.f108450b;
        }

        /* renamed from: n */
        public int m115028n() {
            Integer num = this.f108452d;
            if (num == null) {
                return 16384;
            }
            return num.intValue();
        }

        /* renamed from: o */
        public Map<String, List<String>> m115029o() {
            return this.f108449a;
        }

        /* renamed from: p */
        public int m115030p() {
            Integer num = this.f108456h;
            if (num == null) {
                return 3000;
            }
            return num.intValue();
        }

        /* renamed from: q */
        public int m115031q() {
            Integer num = this.f108451c;
            if (num == null) {
                return 4096;
            }
            return num.intValue();
        }

        /* renamed from: r */
        public int m115032r() {
            Integer num = this.f108454f;
            if (num == null) {
                return 2000;
            }
            return num.intValue();
        }

        /* renamed from: s */
        public int m115033s() {
            Integer num = this.f108453e;
            if (num == null) {
                return 65536;
            }
            return num.intValue();
        }

        /* renamed from: t */
        public Object m115034t() {
            return this.f108459k;
        }

        /* renamed from: u */
        public boolean m115035u() {
            Boolean bool = this.f108455g;
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        }

        /* renamed from: v */
        public boolean m115036v() {
            Boolean bool = this.f108457i;
            if (bool == null) {
                return true;
            }
            return bool.booleanValue();
        }

        /* renamed from: w */
        public boolean m115037w() {
            Boolean bool = this.f108458j;
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        }

        /* renamed from: x */
        public f m115038x(Boolean bool) {
            this.f108455g = bool;
            return this;
        }

        /* renamed from: z */
        public void m115040z(Map<String, List<String>> map) {
            this.f108449a = map;
        }

        /* renamed from: C */
        public f m115018C(@NonNull File file) {
            if (!file.isFile()) {
                this.f108450b = Uri.fromFile(file);
                return this;
            }
            throw new IllegalArgumentException("parent path only accept directory path");
        }

        /* renamed from: E */
        public f m115020E(boolean z11) {
            this.f108457i = Boolean.valueOf(z11);
            return this;
        }

        /* renamed from: F */
        public f m115021F(int i11) {
            this.f108451c = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: G */
        public f m115022G(int i11) {
            this.f108454f = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: H */
        public f m115023H(int i11) {
            this.f108453e = Integer.valueOf(i11);
            return this;
        }

        /* renamed from: y */
        public f m115039y(int i11) {
            this.f108452d = Integer.valueOf(i11);
            return this;
        }
    }

    public C28825b(@NonNull C28854g[] c28854gArr, @Nullable InterfaceC28826c interfaceC28826c, @NonNull f fVar, @NonNull Handler handler) {
        this(c28854gArr, interfaceC28826c, fVar);
        this.f108441e = handler;
    }

    /* renamed from: i */
    public void m114993i(InterfaceC28851d interfaceC28851d) {
        m114992h(interfaceC28851d, false);
    }

    /* renamed from: j */
    public void m114994j(InterfaceC28851d interfaceC28851d) {
        m114992h(interfaceC28851d, true);
    }

    /* renamed from: c */
    public c m114987c() {
        return new c(this);
    }

    /* renamed from: d */
    public final void m114988d(boolean z11) {
        InterfaceC28826c interfaceC28826c = this.f108439c;
        if (interfaceC28826c == null) {
            return;
        }
        if (!z11) {
            interfaceC28826c.mo114938b(this);
            return;
        }
        if (this.f108441e == null) {
            this.f108441e = new Handler(Looper.getMainLooper());
        }
        this.f108441e.post(new b());
    }

    /* renamed from: e */
    public void m114989e(Runnable runnable) {
        f108436g.execute(runnable);
    }

    @SuppressFBWarnings(justification = "user must know change this array will effect internal job", value = {"EI"})
    /* renamed from: f */
    public C28854g[] m114990f() {
        return this.f108437a;
    }

    /* renamed from: g */
    public boolean m114991g() {
        return this.f108438b;
    }

    /* renamed from: k */
    public void m114995k() {
        if (this.f108438b) {
            C28856i.m115325l().m115330e().m115130a(this.f108437a);
        }
        this.f108438b = false;
    }

    /* renamed from: l */
    public d m114996l() {
        return new d(this.f108440d, new ArrayList(Arrays.asList(this.f108437a))).m115002e(this.f108439c);
    }

    public C28825b(@NonNull C28854g[] c28854gArr, @Nullable InterfaceC28826c interfaceC28826c, @NonNull f fVar) {
        this.f108438b = false;
        this.f108437a = c28854gArr;
        this.f108439c = interfaceC28826c;
        this.f108440d = fVar;
    }

    /* renamed from: h */
    public void m114992h(@Nullable InterfaceC28851d interfaceC28851d, boolean z11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C28829c.m115075i(f108435f, "start " + z11);
        this.f108438b = true;
        if (this.f108439c != null) {
            interfaceC28851d = new C33728f.a().m136607a(interfaceC28851d).m136607a(new e(this, this.f108439c, this.f108437a.length)).m136608b();
        }
        if (z11) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, this.f108437a);
            Collections.sort(arrayList);
            m114989e(new a(arrayList, interfaceC28851d));
        } else {
            C28854g.m115265q(this.f108437a, interfaceC28851d);
        }
        C28829c.m115075i(f108435f, "start finish " + z11 + " " + (SystemClock.uptimeMillis() - jUptimeMillis) + NBSSpanMetricUnit.Millisecond);
    }
}
