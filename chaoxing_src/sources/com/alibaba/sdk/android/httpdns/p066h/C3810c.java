package com.alibaba.sdk.android.httpdns.p066h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p064f.C3800b;
import com.alibaba.sdk.android.httpdns.p067i.AbstractC3816f;
import com.alibaba.sdk.android.httpdns.p067i.C3818h;
import com.alibaba.sdk.android.httpdns.p067i.InterfaceC3814d;
import com.alibaba.sdk.android.httpdns.p067i.InterfaceC3815e;
import com.alibaba.sdk.android.httpdns.p069k.C3829f;
import com.alibaba.sdk.android.httpdns.p069k.C3834k;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i;
import com.alibaba.sdk.android.httpdns.p069k.InterfaceC3833j;
import com.alibaba.sdk.android.httpdns.p070l.C3846j;
import com.alibaba.sdk.android.httpdns.p073o.C3869a;
import com.alibaba.sdk.android.httpdns.p074p.C3872c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import p310p3.C6595j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3810c {

    /* renamed from: a */
    private final Handler f7459a;

    /* renamed from: a */
    private C3800b f7460a;

    /* renamed from: a */
    private String f7461a;

    /* renamed from: a */
    private static final ExecutorService f7455a = C3872c.m8440c();

    /* renamed from: b */
    private static final ExecutorService f7457b = C3872c.m8441d();

    /* renamed from: a */
    private static final char[] f7456a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private int f7458a = 0;

    /* renamed from: a */
    private List<AbstractC3816f> f7463a = new ArrayList();

    /* renamed from: a */
    private boolean f7465a = true;

    /* renamed from: b */
    private boolean f7467b = false;

    /* renamed from: a */
    private AtomicBoolean f7464a = new AtomicBoolean(false);

    /* renamed from: a */
    private ArrayDeque<Long> f7462a = new ArrayDeque<>();

    /* renamed from: b */
    private AtomicBoolean f7466b = new AtomicBoolean(false);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$a */
    public class a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (message.what == 101) {
                C3810c.this.m8203a();
                if (C3810c.this.m8207a() || !C3810c.this.f7463a.isEmpty()) {
                    C3810c.this.f7459a.sendEmptyMessageDelayed(101, C3810c.this.f7460a.m8135a().f7449b * 1000);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3816f f7470a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(AbstractC3816f abstractC3816f) {
            this.f7470a = abstractC3816f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC3816f abstractC3816f = this.f7470a;
            ((InterfaceC3815e) abstractC3816f).mo8229a(abstractC3816f.m8236a());
            C3810c.this.m8215c(this.f7470a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC3816f f7472a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(AbstractC3816f abstractC3816f) {
            this.f7472a = abstractC3816f;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb;
            String str;
            InterfaceC3814d interfaceC3814d;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f7472a instanceof InterfaceC3814d) {
                int i9 = 0;
                while (true) {
                    if (i9 != C3810c.this.f7463a.size()) {
                        Object obj = (AbstractC3816f) C3810c.this.f7463a.get(i9);
                        if (obj instanceof InterfaceC3814d) {
                            interfaceC3814d = (InterfaceC3814d) obj;
                            if (interfaceC3814d.mo8230a(this.f7472a)) {
                                break;
                            }
                        }
                        i9++;
                    } else {
                        interfaceC3814d = null;
                        break;
                    }
                }
                if (interfaceC3814d != null) {
                    interfaceC3814d.mo8228a(this.f7472a);
                    if (HttpDnsLog.m8384a()) {
                        HttpDnsLog.m8381a("group event: " + interfaceC3814d.toString());
                    }
                } else {
                    if (HttpDnsLog.m8384a()) {
                        sb = new StringBuilder();
                        str = "add group event: ";
                        sb.append(str);
                        sb.append(this.f7472a.toString());
                        HttpDnsLog.m8381a(sb.toString());
                    }
                    C3810c.this.m8206a(this.f7472a);
                    C3810c.this.m8211b();
                }
            } else {
                if (HttpDnsLog.m8384a()) {
                    sb = new StringBuilder();
                    str = "add event: ";
                    sb.append(str);
                    sb.append(this.f7472a.toString());
                    HttpDnsLog.m8381a(sb.toString());
                }
                C3810c.this.m8206a(this.f7472a);
                C3810c.this.m8211b();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$d */
    public class d implements InterfaceC3833j<String> {
        public d() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3833j
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public String mo8218a(String str, String str2) {
            return str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$e */
    public class e implements InterfaceC3832i<String> {
        public e() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo8219a(String str) {
            C3810c.this.f7466b.set(false);
            C3810c.this.f7459a.removeMessages(101);
            C3810c.this.f7459a.sendEmptyMessage(101);
        }

        @Override // com.alibaba.sdk.android.httpdns.p069k.InterfaceC3832i
        /* renamed from: a */
        public void mo8220a(Throwable th) {
            C3810c.this.f7466b.set(false);
        }
    }

    /* renamed from: a */
    private float m8195a() {
        return new Random(System.currentTimeMillis()).nextFloat();
    }

    /* renamed from: b */
    private String m8210b(String str) {
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
        for (byte b2 : bArrDigest) {
            char[] cArr = f7456a;
            sb.append(cArr[(b2 & InterfaceC3351j.a.f6095b0) >>> 4]);
            sb.append(cArr[b2 & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m8211b() {
        if (this.f7463a.size() >= this.f7460a.m8135a().f7445a) {
            this.f7459a.removeMessages(101);
            this.f7459a.sendEmptyMessage(101);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m8215c(AbstractC3816f abstractC3816f) {
        this.f7459a.post(new c(abstractC3816f));
        if (this.f7464a.compareAndSet(false, true)) {
            this.f7459a.sendEmptyMessageDelayed(101, this.f7460a.m8135a().f7449b * 1000);
        }
    }

    public C3810c(C3800b c3800b, String str) {
        this.f7461a = null;
        this.f7460a = c3800b;
        this.f7461a = str;
        if (c3800b.m8129a() < 0.0f) {
            this.f7460a.m8139a(m8195a());
        }
        if (HttpDnsLog.m8384a()) {
            HttpDnsLog.m8381a("observable: " + this.f7460a.m8129a());
        }
        HandlerThread handlerThread = new HandlerThread("httpdns_observable");
        handlerThread.start();
        this.f7459a = new a(handlerThread.getLooper());
    }

    /* renamed from: a */
    private String m8198a() {
        StringBuilder sb = new StringBuilder();
        int iMin = Math.min(this.f7460a.m8135a().f7445a, this.f7463a.size());
        for (int i9 = 0; i9 != iMin; i9++) {
            sb.append(this.f7463a.get(i9).toString());
            sb.append("\n");
        }
        return sb.toString();
    }

    /* renamed from: a */
    private String m8199a(String str) {
        String str2 = this.f7460a.m8135a().f7446a;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2) && !str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = "https://" + str2;
        }
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        String str3 = str2 + this.f7460a.m8149b() + "/metrics";
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str4 = ((str3 + "?t=" + jCurrentTimeMillis) + "&ssk=" + (!TextUtils.isEmpty(this.f7461a) ? 1 : 0)) + C3846j.m8327a(this.f7460a);
        StringBuilder sb = new StringBuilder();
        sb.append(m8210b(str));
        sb.append("-");
        sb.append(TextUtils.isEmpty(this.f7461a) ? this.f7460a.m8149b() : this.f7461a);
        sb.append("-");
        sb.append(jCurrentTimeMillis);
        return str4 + "&s=" + m8210b(sb.toString());
    }

    /* renamed from: b */
    public void m8217b(AbstractC3816f abstractC3816f) {
        if (m8207a() && abstractC3816f != null) {
            if (abstractC3816f instanceof InterfaceC3815e) {
                try {
                    f7455a.execute(new b(abstractC3816f));
                    return;
                } catch (Exception unused) {
                }
            }
            m8215c(abstractC3816f);
        }
    }

    /* renamed from: b */
    private boolean m8214b() {
        return this.f7465a && !TextUtils.isEmpty(this.f7460a.m8135a().f7446a);
    }

    /* renamed from: a */
    private Map<String, String> m8201a(int i9) {
        HashMap map = new HashMap();
        map.put(C6595j.a.f19922d, this.f7460a.m8160f());
        map.put("X-HTTPDNS-REQUEST-ID", C3869a.m8430a().m8431a() + "-" + i9);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8203a() {
        if (TextUtils.isEmpty(this.f7460a.m8135a().f7446a) || this.f7463a.isEmpty()) {
            return;
        }
        if (!m8214b()) {
            this.f7463a.clear();
            this.f7458a++;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m8208a(jCurrentTimeMillis) && this.f7466b.compareAndSet(false, true)) {
            String strM8198a = m8198a();
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8381a("observable: " + strM8198a);
            }
            int iMin = Math.min(this.f7460a.m8135a().f7445a, this.f7463a.size());
            for (int i9 = 0; i9 != iMin; i9++) {
                this.f7463a.remove(0);
            }
            int i10 = this.f7458a;
            this.f7458a = i10 + 1;
            Map<String, String> mapM8201a = m8201a(i10);
            try {
                String strM8199a = m8199a(strM8198a);
                if (TextUtils.isEmpty(strM8199a)) {
                    return;
                }
                this.f7462a.addLast(Long.valueOf(jCurrentTimeMillis));
                f7457b.execute(new C3829f(new C3834k(new C3809b(strM8199a, new d(), mapM8201a, strM8198a), 2), new e()));
            } catch (Throwable unused) {
                this.f7466b.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8206a(AbstractC3816f abstractC3816f) {
        int iIntValue;
        this.f7463a.add(abstractC3816f);
        if (this.f7463a.size() >= 400) {
            C3818h c3818h = new C3818h();
            c3818h.m8243c(200);
            HashMap map = new HashMap();
            Iterator<AbstractC3816f> it = this.f7463a.iterator();
            while (true) {
                iIntValue = 0;
                if (!it.hasNext()) {
                    break;
                }
                AbstractC3816f next = it.next();
                Integer num = (Integer) map.get(Integer.valueOf(next.m8244d()));
                if (num == null) {
                    num = 0;
                }
                map.put(Integer.valueOf(next.m8244d()), Integer.valueOf(num.intValue() + 1));
            }
            int iIntValue2 = -1;
            for (Map.Entry entry : map.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > iIntValue) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    iIntValue2 = ((Integer) entry.getKey()).intValue();
                }
            }
            c3818h.m8249d(iIntValue2);
            m8217b(c3818h);
            if (HttpDnsLog.m8384a()) {
                HttpDnsLog.m8388d("observable report rate exception.");
            }
            this.f7467b = true;
        }
    }

    /* renamed from: a */
    public void m8216a(boolean z9) {
        this.f7465a = z9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m8207a() {
        return this.f7465a && this.f7460a.m8135a().f7448a && ((double) this.f7460a.m8129a()) < this.f7460a.m8135a().f7444a && !this.f7467b;
    }

    /* renamed from: a */
    private boolean m8208a(long j9) {
        int i9 = this.f7460a.m8135a().f7450c;
        if (this.f7462a.size() < i9) {
            return false;
        }
        while (this.f7462a.size() > i9) {
            this.f7462a.pollFirst();
        }
        Long lPeekFirst = this.f7462a.peekFirst();
        return lPeekFirst != null && j9 - lPeekFirst.longValue() < 60000;
    }
}
