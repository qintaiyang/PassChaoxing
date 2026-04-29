package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.InterfaceC28821q;
import com.liulishuo.filedownloader.message.MessageSnapshot;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.liulishuo.filedownloader.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface InterfaceC28823s extends InterfaceC28821q.a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.s$a */
    public interface a {
        /* renamed from: a */
        InterfaceC28822r m114969a();

        /* renamed from: b */
        MessageSnapshot m114970b(Throwable th2);

        /* renamed from: c */
        boolean m114971c(MessageSnapshot messageSnapshot);

        /* renamed from: d */
        boolean m114972d(MessageSnapshot messageSnapshot);

        /* renamed from: e */
        boolean m114973e(MessageSnapshot messageSnapshot);

        /* renamed from: f */
        boolean m114974f(MessageSnapshot messageSnapshot);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.liulishuo.filedownloader.s$b */
    public interface b {
        /* renamed from: a */
        boolean m114975a(AbstractC28813k abstractC28813k);

        void start();
    }

    /* renamed from: a */
    boolean m114961a();

    /* renamed from: b */
    boolean m114962b();

    /* renamed from: c */
    int m114963c();

    /* renamed from: d */
    String m114964d();

    /* renamed from: e */
    void m114965e();

    /* renamed from: f */
    boolean m114966f();

    void free();

    /* renamed from: g */
    Throwable m114967g();

    byte getStatus();

    long getTotalBytes();

    /* renamed from: j */
    long m114968j();

    boolean pause();

    void reset();
}
