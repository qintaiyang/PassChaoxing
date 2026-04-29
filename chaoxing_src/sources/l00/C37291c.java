package l00;

import com.rkcloud.common.LogLevel;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C37291c {

    /* renamed from: b */
    public static a f137624b;

    /* renamed from: a */
    public static final C37291c f137623a = new C37291c();

    /* renamed from: c */
    public static final Logger f137625c = m153260b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l00.c$a */
    /* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
    public interface a {
        /* renamed from: a */
        void mo3105a(int i11, String str, String str2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: l00.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f137626a;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.LOG_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.LOG_WARN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.LOG_TRACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f137626a = iArr;
        }
    }

    /* renamed from: b */
    public static final Logger m153260b() throws SecurityException {
        Logger logger = Logger.getLogger("com.rkcloud.Logging");
        logger.setLevel(Level.ALL);
        C35645f0.m144273m(logger);
        return logger;
    }

    /* renamed from: c */
    public static final void m153261c(LogLevel logLevel, String str, String str2) {
        Level SEVERE;
        a aVar = f137624b;
        if (aVar != null) {
            aVar.mo3105a(logLevel.getValue(), str, str2);
            return;
        }
        int i11 = b.f137626a[logLevel.ordinal()];
        if (i11 == 1) {
            SEVERE = Level.SEVERE;
            C35645f0.m144275o(SEVERE, "SEVERE");
        } else if (i11 == 2) {
            SEVERE = Level.WARNING;
            C35645f0.m144275o(SEVERE, "WARNING");
        } else if (i11 != 3) {
            SEVERE = Level.FINE;
            C35645f0.m144275o(SEVERE, "FINE");
        } else {
            SEVERE = Level.INFO;
            C35645f0.m144275o(SEVERE, "INFO");
        }
        f137625c.log(SEVERE, str + ": " + str2);
    }

    /* renamed from: f */
    public static final void m153264f(a aVar) {
        f137624b = aVar;
    }

    /* renamed from: a */
    public final String m153269a(Throwable th2) {
        if (th2 == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th2.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        C35645f0.m144275o(string, "toString(...)");
        return string;
    }

    /* renamed from: d */
    public static final void m153262d(String tag, String message) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        m153261c(LogLevel.LOG_DEBUG, tag, message);
    }

    /* renamed from: e */
    public static final void m153263e(String tag, String message, Throwable e11) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        C35645f0.m144276p(e11, "e");
        LogLevel logLevel = LogLevel.LOG_ERROR;
        m153261c(logLevel, tag, message);
        m153261c(logLevel, tag, e11.toString());
        m153261c(logLevel, tag, f137623a.m153269a(e11));
    }

    /* renamed from: g */
    public static final void m153265g(String tag, String message) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        m153261c(LogLevel.LOG_ERROR, tag, message);
    }

    /* renamed from: h */
    public static final void m153266h(String tag, String message, Throwable e11) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        C35645f0.m144276p(e11, "e");
        LogLevel logLevel = LogLevel.LOG_WARN;
        m153261c(logLevel, tag, message);
        m153261c(logLevel, tag, e11.toString());
        m153261c(logLevel, tag, f137623a.m153269a(e11));
    }

    /* renamed from: i */
    public static final void m153267i(String tag, String message) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        m153261c(LogLevel.LOG_TRACE, tag, message);
    }

    /* renamed from: j */
    public static final void m153268j(String tag, String message) {
        C35645f0.m144276p(tag, "tag");
        C35645f0.m144276p(message, "message");
        m153261c(LogLevel.LOG_WARN, tag, message);
    }
}
