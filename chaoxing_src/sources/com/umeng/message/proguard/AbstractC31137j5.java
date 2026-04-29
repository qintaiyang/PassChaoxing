package com.umeng.message.proguard;

import android.app.Application;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.WebSettings;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.j5 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31137j5 {

    /* renamed from: a */
    public static Boolean f119997a;

    /* renamed from: b */
    public static String f119998b;

    /* renamed from: c */
    public static String f119999c;

    /* renamed from: d */
    public static Boolean f120000d;

    /* renamed from: e */
    public static Boolean f120001e;

    /* renamed from: f */
    public static final Object f120002f = new Object();

    /* renamed from: g */
    public static volatile Pair f120003g;

    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m126762a(Application application) {
        boolean z11;
        String currentProcessName;
        Boolean bool = f120000d;
        if (bool != null) {
            return bool.booleanValue();
        }
        String packageName = application.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            z11 = false;
        } else {
            if (TextUtils.isEmpty(f119999c)) {
                String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : null;
                currentProcessName = TextUtils.isEmpty(processName) ? UMFrUtils.getCurrentProcessName(application) : processName;
                f119999c = currentProcessName;
            } else {
                currentProcessName = f119999c;
            }
            if (TextUtils.equals(currentProcessName, packageName)) {
                z11 = true;
            }
        }
        f120000d = Boolean.valueOf(z11);
        return z11;
    }

    /* renamed from: b */
    public static synchronized String m126763b() {
        String defaultUserAgent;
        String str = f119998b;
        if (str != null) {
            return str;
        }
        Application applicationM126817a = AbstractC31236s5.m126817a();
        if (!m126762a(applicationM126817a)) {
            return "";
        }
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get ua start"));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            defaultUserAgent = WebSettings.getDefaultUserAgent(applicationM126817a);
        } catch (Throwable unused) {
            defaultUserAgent = null;
        }
        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get ua consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
        if (defaultUserAgent == null) {
            defaultUserAgent = "";
        }
        f119998b = defaultUserAgent;
        return defaultUserAgent;
    }

    /* renamed from: c */
    public static boolean m126764c() {
        Boolean bool = f120001e;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean bool2 = null;
        try {
            bool2 = (Boolean) AbstractC31217q8.m126801a(UMConfigure.class.getName(), "isSilentMode", null, null);
        } catch (Throwable th2) {
            C31295x9.f120368d.mo2396e(AbstractC31242t0.m126821a("Utils"), AbstractC31242t0.m126822a(Log.getStackTraceString(th2)));
        }
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        f120001e = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }

    /* renamed from: a */
    public static String m126760a(int i11, C31119h9 c31119h9, String str) {
        String strM126761a;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (i11 == 5 || i11 == 11) {
            strM126761a = m126761a(m126761a(str, "__TS_MS__", Long.valueOf(c31119h9.f119955l)), "__TS__", Long.valueOf(c31119h9.f119955l / 1000));
        } else if (i11 == 4) {
            strM126761a = m126761a(m126761a(str, "__TS_MS__", Long.valueOf(c31119h9.f119954k)), "__TS__", Long.valueOf(c31119h9.f119954k / 1000));
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            strM126761a = m126761a(m126761a(str, "__TS_MS__", Long.valueOf(jCurrentTimeMillis)), "__TS__", Long.valueOf(jCurrentTimeMillis / 1000));
        }
        int i12 = c31119h9.f119949f;
        if (i12 != -1) {
            strM126761a = m126761a(m126761a(strM126761a, "__VIDEO_MS__", Integer.valueOf(i12)), "__VIDEO_S__", Integer.valueOf(c31119h9.f119949f / 1000));
        }
        int i13 = c31119h9.f119950g;
        if (i13 != -1) {
            strM126761a = m126761a(strM126761a, "__SLOT_W__", Integer.valueOf(i13));
        }
        int i14 = c31119h9.f119951h;
        if (i14 != -1) {
            strM126761a = m126761a(strM126761a, "__SLOT_H__", Integer.valueOf(i14));
        }
        long j11 = c31119h9.f119952i;
        if (j11 != -1) {
            strM126761a = m126761a(strM126761a, "__RESPONSE_TIME__", Long.valueOf(j11));
        }
        if (c31119h9.f119952i != -1) {
            strM126761a = m126761a(strM126761a, "__READY_TIME__", Long.valueOf(c31119h9.f119953j));
        }
        long j12 = c31119h9.f119954k;
        if (j12 != -1) {
            strM126761a = m126761a(strM126761a, "__SHOW_TIME__", Long.valueOf(j12));
        }
        long j13 = c31119h9.f119955l;
        if (j13 != -1) {
            strM126761a = m126761a(strM126761a, "__CLICK_TIME__", Long.valueOf(j13));
        }
        float f11 = c31119h9.f119956m;
        if (f11 != -1.0f && c31119h9.f119957n != -1.0f) {
            strM126761a = m126761a(m126761a(strM126761a, "__DOWN_X__", Float.valueOf(f11)), "__DOWN_Y__", Float.valueOf(c31119h9.f119957n));
        }
        float f12 = c31119h9.f119958o;
        if (f12 != -1.0f && c31119h9.f119959p != -1.0f) {
            strM126761a = m126761a(m126761a(strM126761a, "__UP_X__", Float.valueOf(f12)), "__UP_Y__", Float.valueOf(c31119h9.f119959p));
        }
        float f13 = c31119h9.f119960q;
        if (f13 != -1.0f && c31119h9.f119961r != -1.0f) {
            strM126761a = m126761a(m126761a(strM126761a, "__PNT_DOWN_X__", Float.valueOf(f13)), "__PNT_DOWN_Y__", Float.valueOf(c31119h9.f119961r));
        }
        float f14 = c31119h9.f119962s;
        return (f14 == -1.0f || c31119h9.f119963t == -1.0f) ? strM126761a : m126761a(m126761a(strM126761a, "__PNT_UP_X__", Float.valueOf(f14)), "__PNT_UP_Y__", Float.valueOf(c31119h9.f119963t));
    }

    /* renamed from: a */
    public static String m126761a(String str, String str2, Number number) {
        if (str == null) {
            return "";
        }
        return str.contains(str2) ? str.replaceAll(str2, String.valueOf(number)) : str;
    }

    /* renamed from: a */
    public static Pair m126759a() {
        BufferedReader bufferedReader;
        if (f120003g != null) {
            return f120003g;
        }
        synchronized (f120002f) {
            try {
                if (f120003g != null) {
                    return f120003g;
                }
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get mark start"));
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                String str = "";
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/sys/kernel/random/boot_id"));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            str = line;
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    bufferedReader = null;
                }
                AbstractC31194o7.m126793a(bufferedReader);
                AtomicReference atomicReference = new AtomicReference("");
                try {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    AbstractC31172m7.m126775a(new RunnableC31136j4(atomicReference, countDownLatch));
                    countDownLatch.await(3L, TimeUnit.SECONDS);
                } catch (Throwable unused3) {
                }
                f120003g = Pair.create(str, (String) atomicReference.get());
                C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Load"), AbstractC31242t0.m126822a("get mark consume:", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime)));
                return f120003g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
