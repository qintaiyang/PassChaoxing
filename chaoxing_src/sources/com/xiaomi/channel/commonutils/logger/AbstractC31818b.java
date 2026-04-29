package com.xiaomi.channel.commonutils.logger;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import com.xiaomi.push.C32097j;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.channel.commonutils.logger.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31818b {

    /* renamed from: a */
    private static int f121722a = 2;

    /* renamed from: a */
    private static Context f121723a;

    /* renamed from: a */
    private static boolean f121729a;

    /* renamed from: b */
    private static boolean f121731b;

    /* renamed from: a */
    private static String f121726a = "XMPush-" + Process.myPid();

    /* renamed from: a */
    private static LoggerInterface f121724a = new a();

    /* renamed from: a */
    private static final HashMap<Integer, Long> f121727a = new HashMap<>();

    /* renamed from: b */
    private static final HashMap<Integer, String> f121730b = new HashMap<>();

    /* renamed from: a */
    private static final Integer f121725a = -1;

    /* renamed from: a */
    private static AtomicInteger f121728a = new AtomicInteger(1);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.xiaomi.channel.commonutils.logger.b$a */
    public static class a implements LoggerInterface {

        /* renamed from: a */
        private String f121732a = AbstractC31818b.f121726a;

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str) {
            Log.v(this.f121732a, str);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void log(String str, Throwable th2) {
            Log.v(this.f121732a, str, th2);
        }

        @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
        public void setTag(String str) {
            this.f121732a = str;
        }
    }

    /* renamed from: a */
    private static boolean m128232a() {
        return false;
    }

    /* renamed from: b */
    public static void m128236b(String str) {
        if (m128233a(0)) {
            m128221a(0, m128217a(str));
        }
    }

    /* renamed from: c */
    public static void m128239c(String str) {
        if (m128233a(0)) {
            m128221a(1, m128217a(str));
        }
    }

    /* renamed from: d */
    public static void m128241d(String str) {
        if (m128233a(4)) {
            m128221a(4, m128217a(str));
        }
    }

    /* renamed from: e */
    public static void m128243e(String str) {
        if (f121729a) {
            m128227a(str);
            return;
        }
        Log.w(f121726a, m128217a(str));
        if (f121731b) {
            return;
        }
        m128227a(str);
    }

    /* renamed from: a */
    public static void m128225a(LoggerInterface loggerInterface) {
        f121724a = loggerInterface;
    }

    /* renamed from: b */
    public static void m128237b(String str, String str2) {
        if (m128233a(1)) {
            m128221a(1, m128235b(str, str2));
        }
    }

    /* renamed from: c */
    public static void m128240c(String str, String str2) {
        if (m128233a(4)) {
            m128221a(4, m128235b(str, str2));
        }
    }

    /* renamed from: d */
    public static void m128242d(String str, String str2) {
        if (f121729a) {
            m128228a(str, str2);
            return;
        }
        Log.w(f121726a, m128235b(str, str2));
        if (f121731b) {
            return;
        }
        m128228a(str, str2);
    }

    /* renamed from: a */
    private static boolean m128233a(int i11) {
        return i11 >= f121722a || m128232a();
    }

    /* renamed from: a */
    public static void m128227a(String str) {
        if (m128233a(2)) {
            m128221a(2, m128217a(str));
        }
    }

    /* renamed from: b */
    public static void m128238b(String str, Object... objArr) {
        if (m128233a(1)) {
            m128221a(1, m128219a(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m128228a(String str, String str2) {
        if (m128233a(2)) {
            m128221a(2, m128235b(str, str2));
        }
    }

    /* renamed from: b */
    private static String m128235b(String str, String str2) {
        return m128234b() + m128218a(str, str2);
    }

    /* renamed from: b */
    private static String m128234b() {
        return "[Tid:" + Thread.currentThread().getId() + "] ";
    }

    /* renamed from: a */
    public static void m128230a(String str, Object... objArr) {
        if (m128233a(2)) {
            m128221a(2, m128219a(str, objArr));
        }
    }

    /* renamed from: a */
    public static void m128229a(String str, Throwable th2) {
        if (m128233a(4)) {
            m128222a(4, m128217a(str), th2);
        }
    }

    /* renamed from: a */
    public static void m128231a(Throwable th2) {
        if (m128233a(4)) {
            m128223a(4, th2);
        }
    }

    /* renamed from: a */
    public static Integer m128215a(String str) {
        if (f121722a <= 1) {
            Integer numValueOf = Integer.valueOf(f121728a.incrementAndGet());
            f121727a.put(numValueOf, Long.valueOf(System.currentTimeMillis()));
            f121730b.put(numValueOf, str);
            f121724a.log(str + " starts");
            return numValueOf;
        }
        return f121725a;
    }

    /* renamed from: a */
    public static void m128226a(Integer num) {
        if (f121722a <= 1) {
            HashMap<Integer, Long> map = f121727a;
            if (map.containsKey(num)) {
                long jLongValue = map.remove(num).longValue();
                String strRemove = f121730b.remove(num);
                long jCurrentTimeMillis = System.currentTimeMillis() - jLongValue;
                f121724a.log(strRemove + " ends in " + jCurrentTimeMillis + " ms");
            }
        }
    }

    /* renamed from: a */
    public static void m128221a(int i11, String str) {
        if (i11 >= f121722a) {
            f121724a.log(str);
            return;
        }
        if (m128232a()) {
            Log.d("MyLog", "-->log(" + i11 + "): " + str);
        }
    }

    /* renamed from: a */
    public static void m128223a(int i11, Throwable th2) {
        if (i11 >= f121722a) {
            f121724a.log("", th2);
            return;
        }
        if (m128232a()) {
            Log.w("MyLog", "-->log(" + i11 + "): ", th2);
        }
    }

    /* renamed from: a */
    public static void m128222a(int i11, String str, Throwable th2) {
        if (i11 >= f121722a) {
            f121724a.log(str, th2);
            return;
        }
        if (m128232a()) {
            Log.w("MyLog", "-->log(" + i11 + "): " + str, th2);
        }
    }

    /* renamed from: a */
    private static String m128217a(String str) {
        return m128234b() + str;
    }

    /* renamed from: a */
    private static String m128219a(String str, Object... objArr) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[Tid:");
        sb2.append(Thread.currentThread().getId());
        sb2.append("] ");
        sb2.append("[");
        sb2.append(str);
        sb2.append("] ");
        if (objArr != null && objArr.length > 0) {
            for (Object obj : objArr) {
                sb2.append(obj);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a */
    public static String m128218a(String str, String str2) {
        return "[" + str + "] " + str2;
    }

    /* renamed from: a */
    public static void m128220a(int i11) {
        if (i11 < 0 || i11 > 5) {
            m128221a(2, "set log level as " + i11);
        }
        f121722a = i11;
    }

    /* renamed from: a */
    public static int m128214a() {
        return f121722a;
    }

    /* renamed from: a */
    public static void m128224a(Context context) {
        f121723a = context;
        if (C32097j.m130562a(context)) {
            f121729a = true;
        }
        if (C32097j.m130561a()) {
            f121731b = true;
        }
    }
}
