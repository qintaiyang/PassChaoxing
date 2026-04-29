package com.alibaba.sdk.android.httpdns.p099h;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.sdk.android.httpdns.log.HttpDnsLog;
import com.alibaba.sdk.android.httpdns.p097f.C4326b;
import com.alibaba.sdk.android.httpdns.p100i.AbstractC4342f;
import com.alibaba.sdk.android.httpdns.p100i.C4344h;
import com.alibaba.sdk.android.httpdns.p100i.InterfaceC4340d;
import com.alibaba.sdk.android.httpdns.p100i.InterfaceC4341e;
import com.alibaba.sdk.android.httpdns.p102k.C4355f;
import com.alibaba.sdk.android.httpdns.p102k.C4360k;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i;
import com.alibaba.sdk.android.httpdns.p102k.InterfaceC4359j;
import com.alibaba.sdk.android.httpdns.p103l.C4372j;
import com.alibaba.sdk.android.httpdns.p106o.C4395a;
import com.alibaba.sdk.android.httpdns.p107p.C4398c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.h.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4336c {

    /* renamed from: a */
    private final Handler f9186a;

    /* renamed from: a */
    private C4326b f9187a;

    /* renamed from: a */
    private String f9188a;

    /* renamed from: a */
    private static final ExecutorService f9182a = C4398c.m11722c();

    /* renamed from: b */
    private static final ExecutorService f9184b = C4398c.m11723d();

    /* renamed from: a */
    private static final char[] f9183a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private int f9185a = 0;

    /* renamed from: a */
    private List<AbstractC4342f> f9190a = new ArrayList();

    /* renamed from: a */
    private boolean f9192a = true;

    /* renamed from: b */
    private boolean f9194b = false;

    /* renamed from: a */
    private AtomicBoolean f9191a = new AtomicBoolean(false);

    /* renamed from: a */
    private ArrayDeque<Long> f9189a = new ArrayDeque<>();

    /* renamed from: b */
    private AtomicBoolean f9193b = new AtomicBoolean(false);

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
                C4336c.this.m11485a();
                if (C4336c.this.m11489a() || !C4336c.this.f9190a.isEmpty()) {
                    C4336c.this.f9186a.sendEmptyMessageDelayed(101, C4336c.this.f9187a.m11417a().f9176b * 1000);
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
        final /* synthetic */ AbstractC4342f f9197a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b(AbstractC4342f abstractC4342f) {
            this.f9197a = abstractC4342f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AbstractC4342f abstractC4342f = this.f9197a;
            ((InterfaceC4341e) abstractC4342f).mo11511a(abstractC4342f.m11518a());
            C4336c.this.m11497c(this.f9197a);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AbstractC4342f f9199a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c(AbstractC4342f abstractC4342f) {
            this.f9199a = abstractC4342f;
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb2;
            String str;
            InterfaceC4340d interfaceC4340d;
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.f9199a instanceof InterfaceC4340d) {
                int i11 = 0;
                while (true) {
                    if (i11 != C4336c.this.f9190a.size()) {
                        Object obj = (AbstractC4342f) C4336c.this.f9190a.get(i11);
                        if (obj instanceof InterfaceC4340d) {
                            interfaceC4340d = (InterfaceC4340d) obj;
                            if (interfaceC4340d.mo11512a(this.f9199a)) {
                                break;
                            }
                        }
                        i11++;
                    } else {
                        interfaceC4340d = null;
                        break;
                    }
                }
                if (interfaceC4340d != null) {
                    interfaceC4340d.mo11510a(this.f9199a);
                    if (HttpDnsLog.m11666a()) {
                        HttpDnsLog.m11663a("group event: " + interfaceC4340d.toString());
                    }
                } else {
                    if (HttpDnsLog.m11666a()) {
                        sb2 = new StringBuilder();
                        str = "add group event: ";
                        sb2.append(str);
                        sb2.append(this.f9199a.toString());
                        HttpDnsLog.m11663a(sb2.toString());
                    }
                    C4336c.this.m11488a(this.f9199a);
                    C4336c.this.m11493b();
                }
            } else {
                if (HttpDnsLog.m11666a()) {
                    sb2 = new StringBuilder();
                    str = "add event: ";
                    sb2.append(str);
                    sb2.append(this.f9199a.toString());
                    HttpDnsLog.m11663a(sb2.toString());
                }
                C4336c.this.m11488a(this.f9199a);
                C4336c.this.m11493b();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$d */
    public class d implements InterfaceC4359j<String> {
        public d() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4359j
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public String mo11500a(String str, String str2) {
            return str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.alibaba.sdk.android.httpdns.h.c$e */
    public class e implements InterfaceC4358i<String> {
        public e() {
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo11501a(String str) {
            C4336c.this.f9193b.set(false);
            C4336c.this.f9186a.removeMessages(101);
            C4336c.this.f9186a.sendEmptyMessage(101);
        }

        @Override // com.alibaba.sdk.android.httpdns.p102k.InterfaceC4358i
        /* renamed from: a */
        public void mo11502a(Throwable th2) {
            C4336c.this.f9193b.set(false);
        }
    }

    /* renamed from: a */
    private float m11477a() {
        return new Random(System.currentTimeMillis()).nextFloat();
    }

    /* renamed from: b */
    private String m11492b(String str) {
        byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b11 : bArrDigest) {
            char[] cArr = f9183a;
            sb2.append(cArr[(b11 & InterfaceC3877j.a.f7822b0) >>> 4]);
            sb2.append(cArr[b11 & 15]);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m11493b() {
        if (this.f9190a.size() >= this.f9187a.m11417a().f9172a) {
            this.f9186a.removeMessages(101);
            this.f9186a.sendEmptyMessage(101);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m11497c(AbstractC4342f abstractC4342f) {
        this.f9186a.post(new c(abstractC4342f));
        if (this.f9191a.compareAndSet(false, true)) {
            this.f9186a.sendEmptyMessageDelayed(101, this.f9187a.m11417a().f9176b * 1000);
        }
    }

    public C4336c(C4326b c4326b, String str) {
        this.f9188a = null;
        this.f9187a = c4326b;
        this.f9188a = str;
        if (c4326b.m11411a() < 0.0f) {
            this.f9187a.m11421a(m11477a());
        }
        if (HttpDnsLog.m11666a()) {
            HttpDnsLog.m11663a("observable: " + this.f9187a.m11411a());
        }
        HandlerThread handlerThread = new HandlerThread("httpdns_observable");
        handlerThread.start();
        this.f9186a = new a(handlerThread.getLooper());
    }

    /* renamed from: a */
    private String m11480a() {
        StringBuilder sb2 = new StringBuilder();
        int iMin = Math.min(this.f9187a.m11417a().f9172a, this.f9190a.size());
        for (int i11 = 0; i11 != iMin; i11++) {
            sb2.append(this.f9190a.get(i11).toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    /* renamed from: a */
    private String m11481a(String str) {
        String str2 = this.f9187a.m11417a().f9173a;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!TextUtils.isEmpty(str2) && !str2.startsWith("http://") && !str2.startsWith("https://")) {
            str2 = "https://" + str2;
        }
        if (!str2.endsWith("/")) {
            str2 = str2 + "/";
        }
        String str3 = str2 + this.f9187a.m11431b() + "/metrics";
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str4 = ((str3 + "?t=" + jCurrentTimeMillis) + "&ssk=" + (!TextUtils.isEmpty(this.f9188a) ? 1 : 0)) + C4372j.m11609a(this.f9187a);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m11492b(str));
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(TextUtils.isEmpty(this.f9188a) ? this.f9187a.m11431b() : this.f9188a);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(jCurrentTimeMillis);
        return str4 + "&s=" + m11492b(sb2.toString());
    }

    /* renamed from: b */
    public void m11499b(AbstractC4342f abstractC4342f) {
        if (m11489a() && abstractC4342f != null) {
            if (abstractC4342f instanceof InterfaceC4341e) {
                try {
                    f9182a.execute(new b(abstractC4342f));
                    return;
                } catch (Exception unused) {
                }
            }
            m11497c(abstractC4342f);
        }
    }

    /* renamed from: b */
    private boolean m11496b() {
        return this.f9192a && !TextUtils.isEmpty(this.f9187a.m11417a().f9173a);
    }

    /* renamed from: a */
    private Map<String, String> m11483a(int i11) {
        HashMap map = new HashMap();
        map.put("User-Agent", this.f9187a.m11442f());
        map.put("X-HTTPDNS-REQUEST-ID", C4395a.m11712a().m11713a() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i11);
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11485a() {
        if (TextUtils.isEmpty(this.f9187a.m11417a().f9173a) || this.f9190a.isEmpty()) {
            return;
        }
        if (!m11496b()) {
            this.f9190a.clear();
            this.f9185a++;
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!m11490a(jCurrentTimeMillis) && this.f9193b.compareAndSet(false, true)) {
            String strM11480a = m11480a();
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11663a("observable: " + strM11480a);
            }
            int iMin = Math.min(this.f9187a.m11417a().f9172a, this.f9190a.size());
            for (int i11 = 0; i11 != iMin; i11++) {
                this.f9190a.remove(0);
            }
            int i12 = this.f9185a;
            this.f9185a = i12 + 1;
            Map<String, String> mapM11483a = m11483a(i12);
            try {
                String strM11481a = m11481a(strM11480a);
                if (TextUtils.isEmpty(strM11481a)) {
                    return;
                }
                this.f9189a.addLast(Long.valueOf(jCurrentTimeMillis));
                f9184b.execute(new C4355f(new C4360k(new C4335b(strM11481a, new d(), mapM11483a, strM11480a), 2), new e()));
            } catch (Throwable unused) {
                this.f9193b.set(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m11488a(AbstractC4342f abstractC4342f) {
        int iIntValue;
        this.f9190a.add(abstractC4342f);
        if (this.f9190a.size() >= 400) {
            C4344h c4344h = new C4344h();
            c4344h.m11525c(200);
            HashMap map = new HashMap();
            Iterator<AbstractC4342f> it = this.f9190a.iterator();
            while (true) {
                iIntValue = 0;
                if (!it.hasNext()) {
                    break;
                }
                AbstractC4342f next = it.next();
                Integer num = (Integer) map.get(Integer.valueOf(next.m11526d()));
                if (num == null) {
                    num = 0;
                }
                map.put(Integer.valueOf(next.m11526d()), Integer.valueOf(num.intValue() + 1));
            }
            int iIntValue2 = -1;
            for (Map.Entry entry : map.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > iIntValue) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    iIntValue2 = ((Integer) entry.getKey()).intValue();
                }
            }
            c4344h.m11531d(iIntValue2);
            m11499b(c4344h);
            if (HttpDnsLog.m11666a()) {
                HttpDnsLog.m11670d("observable report rate exception.");
            }
            this.f9194b = true;
        }
    }

    /* renamed from: a */
    public void m11498a(boolean z11) {
        this.f9192a = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m11489a() {
        return this.f9192a && this.f9187a.m11417a().f9175a && ((double) this.f9187a.m11411a()) < this.f9187a.m11417a().f9171a && !this.f9194b;
    }

    /* renamed from: a */
    private boolean m11490a(long j11) {
        int i11 = this.f9187a.m11417a().f9177c;
        if (this.f9189a.size() < i11) {
            return false;
        }
        while (this.f9189a.size() > i11) {
            this.f9189a.pollFirst();
        }
        Long lPeekFirst = this.f9189a.peekFirst();
        return lPeekFirst != null && j11 - lPeekFirst.longValue() < 60000;
    }
}
