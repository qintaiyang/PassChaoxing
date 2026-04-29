package b10;

import com.rkcloud.msclient.Logger;
import l00.C37291c;
import l00.InterfaceC37290b;
import org.webrtc.Loggable;
import org.webrtc.Logging;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b10.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2850e {

    /* renamed from: a */
    public static final int f2820a = 2048;

    /* renamed from: b */
    public static InterfaceC37290b f2821b;

    /* renamed from: c */
    public static InterfaceC37290b f2822c;

    /* renamed from: d */
    public static final Logger.LogLevel f2823d = Logger.LogLevel.LOG_WARN;

    /* renamed from: e */
    public static final Logging.Severity f2824e = Logging.Severity.LS_WARNING;

    /* renamed from: f */
    public static final Loggable f2825f = new Loggable() { // from class: b10.c
        @Override // org.webrtc.Loggable
        public final void onLogMessage(String str, Logging.Severity severity, String str2) {
            C2850e.m3106a(str, severity, str2);
        }
    };

    /* renamed from: b */
    public static /* synthetic */ void m3107b(int i11, String str, String str2) {
        if (i11 == 1) {
            m3110e(f2821b, str, str2);
            return;
        }
        if (i11 == 2) {
            m3116k(f2821b, str, str2);
        } else if (i11 == 3) {
            m3109d(f2821b, str, str2);
        } else {
            if (i11 != 4) {
                return;
            }
            m3111f(f2821b, str, str2);
        }
    }

    /* renamed from: d */
    public static void m3109d(InterfaceC37290b interfaceC37290b, String str, String str2) {
        int i11 = 0;
        while (i11 < str2.length()) {
            int i12 = i11 + 2048;
            interfaceC37290b.mo153259d(str, str2.substring(i11, Math.min(str2.length(), i12)));
            i11 = i12;
        }
    }

    /* renamed from: e */
    public static void m3110e(InterfaceC37290b interfaceC37290b, String str, String str2) {
        int i11 = 0;
        while (i11 < str2.length()) {
            int i12 = i11 + 2048;
            interfaceC37290b.mo153256b(str, str2.substring(i11, Math.min(str2.length(), i12)));
            i11 = i12;
        }
    }

    /* renamed from: f */
    public static void m3111f(InterfaceC37290b interfaceC37290b, String str, String str2) {
        int i11 = 0;
        while (i11 < str2.length()) {
            int i12 = i11 + 2048;
            interfaceC37290b.mo153254a(str, str2.substring(i11, Math.min(str2.length(), i12)));
            i11 = i12;
        }
    }

    /* renamed from: k */
    public static void m3116k(InterfaceC37290b interfaceC37290b, String str, String str2) {
        int i11 = 0;
        while (i11 < str2.length()) {
            int i12 = i11 + 2048;
            interfaceC37290b.mo153258c(str, str2.substring(i11, Math.min(str2.length(), i12)));
            i11 = i12;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: b10.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2826a;

        static {
            int[] iArr = new int[Logging.Severity.values().length];
            f2826a = iArr;
            try {
                iArr[Logging.Severity.LS_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2826a[Logging.Severity.LS_WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2826a[Logging.Severity.LS_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2826a[Logging.Severity.LS_VERBOSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m3106a(String str, Logging.Severity severity, String str2) {
        int i11 = a.f2826a[severity.ordinal()];
        if (i11 == 1) {
            m3110e(f2822c, str2, str);
            return;
        }
        if (i11 == 2) {
            m3116k(f2822c, str2, str);
        } else if (i11 == 3) {
            m3109d(f2822c, str2, str);
        } else {
            if (i11 != 4) {
                return;
            }
            m3111f(f2822c, str2, str);
        }
    }

    /* renamed from: g */
    public static void m3112g(boolean z11) {
        if (!z11) {
            Logger.setHandler(null);
        } else {
            Logger.setLogLevel(f2823d);
            Logger.setHandler(new Logger.LogHandlerInterface() { // from class: b10.d
                @Override // com.rkcloud.msclient.Logger.LogHandlerInterface
                public final void OnLog(Integer num, String str, String str2) {
                    C2850e.m3108c(num, str, str2);
                }
            });
        }
    }

    /* renamed from: h */
    public static void m3113h(boolean z11) {
        if (z11) {
            C37291c.m153264f(new C37291c.a() { // from class: b10.b
                @Override // l00.C37291c.a
                /* renamed from: a */
                public final void mo3105a(int i11, String str, String str2) {
                    C2850e.m3107b(i11, str, str2);
                }
            });
        } else {
            C37291c.m153264f(null);
        }
    }

    /* renamed from: i */
    public static void m3114i(InterfaceC37290b interfaceC37290b) {
        f2821b = interfaceC37290b;
    }

    /* renamed from: j */
    public static void m3115j(InterfaceC37290b interfaceC37290b) {
        f2822c = interfaceC37290b;
    }

    /* renamed from: c */
    public static /* synthetic */ void m3108c(Integer num, String str, String str2) {
        int iIntValue = num.intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 3) {
                    if (iIntValue != 4) {
                        return;
                    }
                    m3111f(f2821b, str, str2);
                    return;
                }
                m3109d(f2821b, str, str2);
                return;
            }
            m3116k(f2821b, str, str2);
            return;
        }
        m3110e(f2821b, str, str2);
    }
}
