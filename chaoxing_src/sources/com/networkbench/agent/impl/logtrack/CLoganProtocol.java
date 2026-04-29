package com.networkbench.agent.impl.logtrack;

import com.networkbench.agent.impl.logtrack.C29523b;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class CLoganProtocol implements LoganProtocolHandler {

    /* renamed from: e */
    private static final String f111330e = "nbslog";

    /* renamed from: f */
    private static CLoganProtocol f111331f;

    /* renamed from: g */
    private static boolean f111332g;

    /* renamed from: a */
    private boolean f111333a;

    /* renamed from: b */
    private boolean f111334b;

    /* renamed from: c */
    private OnLoganProtocolStatus f111335c;

    /* renamed from: d */
    private Set<Integer> f111336d = Collections.synchronizedSet(new HashSet());

    /* renamed from: a */
    public static boolean m118682a() {
        return f111332g;
    }

    private native void nbslog_debug(boolean z11);

    private native void nbslog_flush();

    private native int nbslog_init(String str, String str2, int i11, String str3, String str4);

    private native int nbslog_open(String str);

    private native int nbslog_write(String str, String str2, long j11, String str3, String str4, String str5, String str6, int i11, int i12);

    static {
        try {
            System.loadLibrary(f111330e);
            f111332g = true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            f111332g = false;
        }
    }

    /* renamed from: a */
    private void m118681a(String str, int i11) {
        if (i11 < 0) {
            if (C29523b.a.f111382p.endsWith(str) && i11 != -4060) {
                if (this.f111336d.contains(Integer.valueOf(i11))) {
                    return;
                } else {
                    this.f111336d.add(Integer.valueOf(i11));
                }
            }
            OnLoganProtocolStatus onLoganProtocolStatus = this.f111335c;
            if (onLoganProtocolStatus != null) {
                onLoganProtocolStatus.loganProtocolStatus(str, i11);
            }
        }
    }

    /* renamed from: b */
    public static CLoganProtocol m118683b() {
        if (f111331f == null) {
            synchronized (CLoganProtocol.class) {
                try {
                    if (f111331f == null) {
                        f111331f = new CLoganProtocol();
                    }
                } finally {
                }
            }
        }
        return f111331f;
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_debug(boolean z11) {
        if (this.f111333a && f111332g) {
            try {
                nbslog_debug(z11);
            } catch (UnsatisfiedLinkError e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_flush() {
        if (this.f111334b && f111332g) {
            try {
                nbslog_flush();
            } catch (UnsatisfiedLinkError e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_init(String str, String str2, int i11, String str3, String str4) {
        if (this.f111333a) {
            return;
        }
        if (!f111332g) {
            m118681a(C29523b.a.f111389w, C29523b.a.f111390x);
            return;
        }
        try {
            int iNbslog_init = nbslog_init(str, str2, i11, str3, str4);
            this.f111333a = true;
            m118681a(C29523b.a.f111367a, iNbslog_init);
        } catch (UnsatisfiedLinkError e11) {
            e11.printStackTrace();
            m118681a(C29523b.a.f111367a, C29523b.a.f111373g);
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_open(String str) {
        if (this.f111333a && f111332g) {
            try {
                int iNbslog_open = nbslog_open(str);
                this.f111334b = true;
                m118681a(C29523b.a.f111374h, iNbslog_open);
            } catch (UnsatisfiedLinkError e11) {
                e11.printStackTrace();
                m118681a(C29523b.a.f111374h, C29523b.a.f111381o);
            }
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void logan_write(String str, String str2, long j11, String str3, String str4, String str5, String str6, int i11, int i12) {
        if (!this.f111334b || !f111332g) {
            return;
        }
        try {
            int iNbslog_write = nbslog_write(str, str2, j11, str3, str4, str5, str6, i11, i12);
            if (iNbslog_write == -4010) {
                try {
                    if (!Logan.f111339c) {
                        return;
                    }
                } catch (UnsatisfiedLinkError e11) {
                    e = e11;
                    e.printStackTrace();
                    m118681a(C29523b.a.f111382p, C29523b.a.f111388v);
                    return;
                }
            }
            m118681a(C29523b.a.f111382p, iNbslog_write);
        } catch (UnsatisfiedLinkError e12) {
            e = e12;
        }
    }

    @Override // com.networkbench.agent.impl.logtrack.LoganProtocolHandler
    public void setOnLoganProtocolStatus(OnLoganProtocolStatus onLoganProtocolStatus) {
        this.f111335c = onLoganProtocolStatus;
    }
}
