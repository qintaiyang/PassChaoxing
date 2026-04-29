package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4016a implements InterfaceC4039x {

    /* renamed from: n */
    public static final AtomicLong f8123n = new AtomicLong(1);

    /* renamed from: o */
    public static final int f8124o = 5000;

    /* renamed from: b */
    public final InterfaceC4031o f8126b;

    /* renamed from: f */
    public final String[] f8130f;

    /* renamed from: m */
    public final LogRedirectionStrategy f8137m;

    /* renamed from: a */
    public final long f8125a = f8123n.getAndIncrement();

    /* renamed from: c */
    public final Date f8127c = new Date();

    /* renamed from: d */
    public Date f8128d = null;

    /* renamed from: e */
    public Date f8129e = null;

    /* renamed from: g */
    public final List<C4030n> f8131g = new LinkedList();

    /* renamed from: h */
    public final Object f8132h = new Object();

    /* renamed from: i */
    public Future<?> f8133i = null;

    /* renamed from: j */
    public SessionState f8134j = SessionState.CREATED;

    /* renamed from: k */
    public C4038w f8135k = null;

    /* renamed from: l */
    public String f8136l = null;

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: a */
    public Date mo8874a() {
        return this.f8128d;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: b */
    public Date mo8875b() {
        return this.f8127c;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: c */
    public String mo8876c() {
        return mo8883l(5000);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public void cancel() {
        if (this.f8134j == SessionState.RUNNING) {
            C4024h.m8931b(this.f8125a);
        }
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: d */
    public Date mo8877d() {
        return this.f8129e;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: e */
    public List<C4030n> mo8878e() {
        LinkedList linkedList;
        synchronized (this.f8132h) {
            linkedList = new LinkedList(this.f8131g);
        }
        return linkedList;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: f */
    public List<C4030n> mo8879f() {
        return mo8885n(5000);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public String[] getArguments() {
        return this.f8130f;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public String getCommand() {
        return FFmpegKitConfig.m8839c(this.f8130f);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public long getDuration() {
        Date date = this.f8128d;
        Date date2 = this.f8129e;
        if (date == null || date2 == null) {
            return 0L;
        }
        return date2.getTime() - date.getTime();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public long getSessionId() {
        return this.f8125a;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    public SessionState getState() {
        return this.f8134j;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: h */
    public void mo8880h(C4030n c4030n) {
        synchronized (this.f8132h) {
            this.f8131g.add(c4030n);
        }
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: j */
    public C4038w mo8881j() {
        return this.f8135k;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: m */
    public boolean mo8884m() {
        return FFmpegKitConfig.messagesInTransmit(this.f8125a) != 0;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: o */
    public LogRedirectionStrategy mo8886o() {
        return this.f8137m;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: p */
    public InterfaceC4031o mo8887p() {
        return this.f8126b;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: r */
    public String mo8888r() {
        return this.f8136l;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: s */
    public Future<?> mo8889s() {
        return this.f8133i;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: t */
    public String mo8890t() {
        StringBuilder sb = new StringBuilder();
        synchronized (this.f8132h) {
            try {
                Iterator<C4030n> it = this.f8131g.iterator();
                while (it.hasNext()) {
                    sb.append(it.next().m8987b());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }

    /* renamed from: u */
    public void m8891u(C4038w c4038w) {
        this.f8135k = c4038w;
        this.f8134j = SessionState.COMPLETED;
        this.f8129e = new Date();
    }

    /* renamed from: w */
    public void m8893w(Future<?> future) {
        this.f8133i = future;
    }

    /* renamed from: x */
    public void m8894x() {
        this.f8134j = SessionState.RUNNING;
        this.f8128d = new Date();
    }

    public AbstractC4016a(String[] strArr, InterfaceC4031o interfaceC4031o, LogRedirectionStrategy logRedirectionStrategy) {
        this.f8126b = interfaceC4031o;
        this.f8130f = strArr;
        this.f8137m = logRedirectionStrategy;
        FFmpegKitConfig.m8837b(this);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: k */
    public String mo8882k() {
        return mo8876c();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: l */
    public String mo8883l(int i9) {
        m8895y(i9);
        if (mo8884m()) {
            Log.i(FFmpegKitConfig.f8098a, String.format("getAllLogsAsString was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f8125a)));
        }
        return mo8890t();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4039x
    /* renamed from: n */
    public List<C4030n> mo8885n(int i9) {
        m8895y(i9);
        if (mo8884m()) {
            Log.i(FFmpegKitConfig.f8098a, String.format("getAllLogs was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f8125a)));
        }
        return mo8878e();
    }

    /* renamed from: v */
    public void m8892v(Exception exc) {
        this.f8136l = b3.a.l(exc);
        this.f8134j = SessionState.FAILED;
        this.f8129e = new Date();
    }

    /* renamed from: y */
    public void m8895y(int i9) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (mo8884m() && System.currentTimeMillis() < i9 + jCurrentTimeMillis) {
            synchronized (this) {
                try {
                    wait(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
