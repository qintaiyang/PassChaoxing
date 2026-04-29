package cn.fly.tools.log;

import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import cn.fly.commons.C3327c;
import cn.fly.commons.C3386m;
import cn.fly.commons.C3396w;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.ClassKeeper;
import cn.fly.tools.proguard.PublicMemberKeeper;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NLog implements ClassKeeper, PublicMemberKeeper {
    public static final int LEVEL_CRASH = 1;
    public static final int LEVEL_NATIVE_CRASH = 4;
    public static final int LEVEL_NORMAL = 0;

    /* renamed from: b */
    private static final HashMap<String, NLog> f5796b = new HashMap<>();

    /* renamed from: a */
    protected boolean f5797a;

    /* renamed from: c */
    private String f5798c;

    /* renamed from: d */
    private int f5799d;

    private NLog() {
        this.f5797a = false;
        this.f5798c = null;
        this.f5799d = -1;
    }

    /* renamed from: a */
    private int m7916a(int i11, int i12, String str) {
        try {
            String str2 = Process.myPid() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + Process.myTid() + "(" + Thread.currentThread().getName() + ") " + str;
            boolean z11 = true;
            if (i12 == 1 || i12 == 4) {
                if (((Integer) C3327c.m6555c(C3386m.m6881a("004eh1flfl"), 1)).intValue() != 1) {
                    z11 = false;
                }
                FlyLog.getInstance().m7919d("[LGSM] Ck cerr: " + z11, new Object[0]);
                if (z11) {
                    C3396w.m6952a().m6960a(i12, this.f5798c, this.f5799d, str2);
                }
            }
            C3396w.m6952a().m6959a(i11, str2);
        } catch (Throwable unused) {
        }
        return 0;
    }

    public final void crash(Throwable th2) {
        m7916a(6, 1, m7917a(th2));
    }

    /* renamed from: d */
    public final int m7920d(Throwable th2) {
        return log(3, th2);
    }

    /* renamed from: dg */
    public final void m7922dg() {
        this.f5797a = true;
    }

    /* renamed from: e */
    public final int m7925e(Throwable th2) {
        return log(6, th2);
    }

    public final void error(Throwable th2) {
        error(getStackTraceString(th2));
    }

    /* renamed from: i */
    public final int m7929i(Throwable th2) {
        return log(4, th2);
    }

    public final int log(int i11, Throwable th2) {
        return m7916a(i11, 0, getStackTraceString(th2));
    }

    /* renamed from: v */
    public final int m7932v(Throwable th2) {
        return log(2, th2);
    }

    /* renamed from: w */
    public final int m7936w(Throwable th2) {
        return log(5, th2);
    }

    public static NLog getInstance(String str, int i11, String str2) {
        NLog nLog;
        HashMap<String, NLog> map = f5796b;
        synchronized (map) {
            try {
                nLog = map.get(str);
                if (nLog == null) {
                    nLog = new NLog(str, i11);
                    map.put(str, nLog);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nLog;
    }

    public final void crash(int i11, String str) {
        m7916a(6, i11, str);
    }

    /* renamed from: d */
    public final int m7919d(Object obj, Object... objArr) {
        return log(3, obj, objArr);
    }

    /* renamed from: e */
    public final int m7926e(Throwable th2, Object obj, Object... objArr) {
        return log(6, th2, obj, objArr);
    }

    public final void error(String str) {
        m7924e(str);
    }

    /* renamed from: i */
    public final int m7930i(Throwable th2, Object obj, Object... objArr) {
        return log(4, th2, obj, objArr);
    }

    public final int log(int i11, Object obj, Object... objArr) {
        String string = obj.toString();
        if (objArr.length > 0) {
            string = String.format(string, objArr);
        }
        return m7916a(i11, 0, string);
    }

    /* renamed from: v */
    public final int m7931v(Object obj, Object... objArr) {
        return log(2, obj, objArr);
    }

    /* renamed from: w */
    public final int m7934w(Object obj, Object... objArr) {
        return log(5, obj, objArr);
    }

    /* renamed from: b */
    private static String m7918b(Throwable th2) {
        String message = th2.getMessage();
        if (TextUtils.isEmpty(message)) {
            return "";
        }
        if (message.length() <= 1000) {
            return message;
        }
        return message.substring(0, 1000) + "\n[Message over limit size:1000, cut!]";
    }

    public static String getStackTraceString(Throwable th2) {
        try {
            return Log.getStackTraceString(th2);
        } catch (Throwable th3) {
            if (th3 instanceof OutOfMemoryError) {
                return C3386m.m6881a("023Dgl@hkHgnWkfeLgjhefl*feh-gn[k9flfkRgUglkhfmfmfh");
            }
            return th3.getMessage();
        }
    }

    /* renamed from: d */
    public final int m7921d(Throwable th2, Object obj, Object... objArr) {
        return log(3, th2, obj, objArr);
    }

    /* renamed from: e */
    public final int m7923e(Object obj, Object... objArr) {
        return log(6, obj, objArr);
    }

    /* renamed from: i */
    public final int m7927i(Object obj, Object... objArr) {
        return log(4, obj, objArr);
    }

    /* renamed from: v */
    public final int m7933v(Throwable th2, Object obj, Object... objArr) {
        return log(2, th2, obj, objArr);
    }

    /* renamed from: w */
    public final int m7937w(Throwable th2, Object obj, Object... objArr) {
        return log(5, th2, obj, objArr);
    }

    /* renamed from: e */
    public final int m7924e(String str) {
        return log(6, str, new Object[0]);
    }

    /* renamed from: i */
    public final int m7928i(String str) {
        return log(4, str, new Object[0]);
    }

    /* renamed from: w */
    public final int m7935w(String str) {
        return log(5, str, new Object[0]);
    }

    private NLog(String str, int i11) {
        this.f5797a = false;
        this.f5798c = str;
        this.f5799d = i11;
    }

    public final int log(int i11, Throwable th2, Object obj, Object... objArr) {
        String string = obj.toString();
        StringBuilder sb2 = new StringBuilder();
        if (objArr.length > 0) {
            string = String.format(string, objArr);
        }
        sb2.append(string);
        sb2.append('\n');
        sb2.append(getStackTraceString(th2));
        return m7916a(i11, 0, sb2.toString());
    }

    /* renamed from: a */
    private String m7917a(Throwable th2) {
        try {
            String name = th2.getClass().getName();
            String strM7918b = m7918b(th2);
            String string = "";
            if (th2.getStackTrace().length > 0) {
                string = th2.getStackTrace()[0].toString();
            }
            Throwable cause = th2;
            while (cause != null && cause.getCause() != null) {
                cause = cause.getCause();
            }
            if (cause != null && cause != th2) {
                return name + Constants.COLON_SEPARATOR + strM7918b + "\n" + string + "\n......\nCaused by:\n" + getStackTraceString(cause);
            }
            return getStackTraceString(th2);
        } catch (Throwable unused) {
            return getStackTraceString(th2);
        }
    }
}
