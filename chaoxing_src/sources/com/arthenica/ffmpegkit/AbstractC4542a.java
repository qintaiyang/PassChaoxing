package com.arthenica.ffmpegkit;

import android.util.Log;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;
import p039b3.C2858a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.arthenica.ffmpegkit.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class AbstractC4542a implements InterfaceC4565x {

    /* renamed from: n */
    public static final AtomicLong f9850n = new AtomicLong(1);

    /* renamed from: o */
    public static final int f9851o = 5000;

    /* renamed from: b */
    public final InterfaceC4557o f9853b;

    /* renamed from: f */
    public final String[] f9857f;

    /* renamed from: m */
    public final LogRedirectionStrategy f9864m;

    /* renamed from: a */
    public final long f9852a = f9850n.getAndIncrement();

    /* renamed from: c */
    public final Date f9854c = new Date();

    /* renamed from: d */
    public Date f9855d = null;

    /* renamed from: e */
    public Date f9856e = null;

    /* renamed from: g */
    public final List<C4556n> f9858g = new LinkedList();

    /* renamed from: h */
    public final Object f9859h = new Object();

    /* renamed from: i */
    public Future<?> f9860i = null;

    /* renamed from: j */
    public SessionState f9861j = SessionState.CREATED;

    /* renamed from: k */
    public C4564w f9862k = null;

    /* renamed from: l */
    public String f9863l = null;

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: a */
    public Date mo12155a() {
        return this.f9855d;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: b */
    public Date mo12156b() {
        return this.f9854c;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: c */
    public String mo12157c() {
        return mo12164l(5000);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public void cancel() {
        if (this.f9861j == SessionState.RUNNING) {
            C4550h.m12212b(this.f9852a);
        }
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: d */
    public Date mo12158d() {
        return this.f9856e;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: e */
    public List<C4556n> mo12159e() {
        LinkedList linkedList;
        synchronized (this.f9859h) {
            linkedList = new LinkedList(this.f9858g);
        }
        return linkedList;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: f */
    public List<C4556n> mo12160f() {
        return mo12166n(5000);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public String[] getArguments() {
        return this.f9857f;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public String getCommand() {
        return FFmpegKitConfig.m12120c(this.f9857f);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public long getDuration() {
        Date date = this.f9855d;
        Date date2 = this.f9856e;
        if (date == null || date2 == null) {
            return 0L;
        }
        return date2.getTime() - date.getTime();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public long getSessionId() {
        return this.f9852a;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    public SessionState getState() {
        return this.f9861j;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: h */
    public void mo12161h(C4556n c4556n) {
        synchronized (this.f9859h) {
            this.f9858g.add(c4556n);
        }
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: j */
    public C4564w mo12162j() {
        return this.f9862k;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: m */
    public boolean mo12165m() {
        return FFmpegKitConfig.messagesInTransmit(this.f9852a) != 0;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: o */
    public LogRedirectionStrategy mo12167o() {
        return this.f9864m;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: p */
    public InterfaceC4557o mo12168p() {
        return this.f9853b;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: r */
    public String mo12169r() {
        return this.f9863l;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: s */
    public Future<?> mo12170s() {
        return this.f9860i;
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: t */
    public String mo12171t() {
        StringBuilder sb2 = new StringBuilder();
        synchronized (this.f9859h) {
            try {
                Iterator<C4556n> it = this.f9858g.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next().m12268b());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sb2.toString();
    }

    /* renamed from: u */
    public void m12172u(C4564w c4564w) {
        this.f9862k = c4564w;
        this.f9861j = SessionState.COMPLETED;
        this.f9856e = new Date();
    }

    /* renamed from: w */
    public void m12174w(Future<?> future) {
        this.f9860i = future;
    }

    /* renamed from: x */
    public void m12175x() {
        this.f9861j = SessionState.RUNNING;
        this.f9855d = new Date();
    }

    public AbstractC4542a(String[] strArr, InterfaceC4557o interfaceC4557o, LogRedirectionStrategy logRedirectionStrategy) {
        this.f9853b = interfaceC4557o;
        this.f9857f = strArr;
        this.f9864m = logRedirectionStrategy;
        FFmpegKitConfig.m12118b(this);
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: k */
    public String mo12163k() {
        return mo12157c();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: l */
    public String mo12164l(int i11) {
        m12176y(i11);
        if (mo12165m()) {
            Log.i(FFmpegKitConfig.f9825a, String.format("getAllLogsAsString was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f9852a)));
        }
        return mo12171t();
    }

    @Override // com.arthenica.ffmpegkit.InterfaceC4565x
    /* renamed from: n */
    public List<C4556n> mo12166n(int i11) {
        m12176y(i11);
        if (mo12165m()) {
            Log.i(FFmpegKitConfig.f9825a, String.format("getAllLogs was called to return all logs but there are still logs being transmitted for session id %d.", Long.valueOf(this.f9852a)));
        }
        return mo12159e();
    }

    /* renamed from: v */
    public void m12173v(Exception exc) {
        this.f9863l = C2858a.m3166l(exc);
        this.f9861j = SessionState.FAILED;
        this.f9856e = new Date();
    }

    /* renamed from: y */
    public void m12176y(int i11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (mo12165m() && System.currentTimeMillis() < i11 + jCurrentTimeMillis) {
            synchronized (this) {
                try {
                    wait(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
