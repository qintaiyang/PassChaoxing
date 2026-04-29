package cn.fly.tools.xcrash;

import android.content.Context;
import android.text.TextUtils;
import cn.fly.tools.p086b.C3449c;
import cn.fly.tools.utils.C3479DH;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
class NativeHandler {
    private ICrashCallback anrCallback;
    private boolean anrCheckProcessState;
    private boolean anrEnable;
    private ICrashCallback anrFastCallback;
    private long anrTimeoutMs = 25000;
    private ICrashCallback crashCallback;
    private boolean crashRethrow;
    private Context ctx;
    private static final NativeHandler INSTANCE = new NativeHandler();
    private static AtomicBoolean libLoaded = new AtomicBoolean(false);
    private static AtomicBoolean nrInited = new AtomicBoolean(false);
    private static volatile boolean flagNrInit = false;
    private static volatile boolean initNativeLibOk = false;

    /* renamed from: fC */
    public static native Class<?> m8351fC(String str) throws Throwable;

    public static native Object get0(Object obj, String str, boolean z11, String str2) throws Throwable;

    public static native Object inv0(Object obj, String str, boolean z11, String str2, String[] strArr, Object... objArr) throws Throwable;

    private static native int nativeInit(int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z11, boolean z12, int i12, int i13, int i14, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i15, String[] strArr, boolean z18, boolean z19, int i16, int i17, int i18, boolean z21, boolean z22);

    private static native void nativeNotifyJavaCrashed();

    public static native boolean nrInit() throws Throwable;

    public static native void set0(Object obj, String str, boolean z11, String str2, Object obj2) throws Throwable;

    public int initialize(Context context, String str, String str2, String str3, boolean z11, boolean z12, int i11, int i12, int i13, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, int i14, String[] strArr, ICrashCallback iCrashCallback, boolean z18, boolean z19, boolean z21, int i15, int i16, int i17, boolean z22, boolean z23, ICrashCallback iCrashCallback2, ICrashCallback iCrashCallback3) {
        try {
            isInitNativeLibOk();
            this.ctx = context;
            this.crashRethrow = z12;
            this.crashCallback = iCrashCallback;
            this.anrEnable = z18;
            this.anrCheckProcessState = z21;
            this.anrCallback = iCrashCallback2;
            this.anrFastCallback = iCrashCallback3;
            this.anrTimeoutMs = z19 ? 25000L : 45000L;
            try {
                if (nativeInit(C3479DH.SyncMtd.getOSVersionIntForFly(), C3479DH.SyncMtd.getOSVersionName(), C3449c.m7704a(context).m7709d().mo7485D(), C3479DH.SyncMtd.getManufacturerForFly(), C3479DH.SyncMtd.getBrandForFly(), C3449c.m7704a(context).m7709d().mo7583n(), C3449c.m7704a(context).m7709d().mo7580l(), str, str2, context.getApplicationInfo().nativeLibraryDir, str3, z11, z12, i11, i12, i13, z13, z14, z15, false, z17, i14, strArr, false, z19, i15, i16, i17, z22, z23) == 0) {
                    return 0;
                }
                XCrash.getLogger().m8343e("NCRASH", "NH init failed");
                return -3;
            } catch (Throwable th2) {
                XCrash.getLogger().m8344e("NCRASH", "NH init failed", th2);
                return -3;
            }
        } catch (Throwable th3) {
            XCrash.getLogger().m8344e("NCRASH", "NH loadLi failed", th3);
            return -2;
        }
    }

    public static NativeHandler getInstance() {
        return INSTANCE;
    }

    public static boolean isInitNativeLibOk() {
        if (libLoaded.compareAndSet(false, true)) {
            try {
                System.loadLibrary("fntvcrash");
                initNativeLibOk = true;
            } catch (Throwable unused) {
                XCrash.getLogger().m8343e("NCRASH", "[HH] NH init failed -2");
            }
        }
        return initNativeLibOk;
    }

    public void notifyJavaCrashed() {
        if (initNativeLibOk && this.anrEnable) {
            nativeNotifyJavaCrashed();
        }
    }

    private NativeHandler() {
    }

    private static void crashCallback(String str, String str2, boolean z11, boolean z12, String str3) {
        if (!TextUtils.isEmpty(str)) {
            XCrash.getLogger().m8341d("NCRASH", "isMainThread " + z12 + " tn " + str3);
            if (!TextUtils.isEmpty(str3)) {
                String stacktraceByThreadName = getStacktraceByThreadName(z12, str3);
                if (!TextUtils.isEmpty(stacktraceByThreadName)) {
                    TombstoneManager.appendSection(str, "java stacktrace", stacktraceByThreadName);
                }
            }
        }
        ICrashCallback iCrashCallback = getInstance().crashCallback;
        if (iCrashCallback != null) {
            try {
                iCrashCallback.onCrash(str, str2);
            } catch (Exception e11) {
                XCrash.getLogger().m8350w("NCRASH", "NH native crash callback.onCrash failed", e11);
            }
        }
    }

    private static String getStacktraceByThreadName(boolean z11, String str) {
        try {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if ((z11 && key.getName().equals("main")) || (!z11 && key.getName().contains(str))) {
                    StringBuilder sb2 = new StringBuilder();
                    StackTraceElement[] value = entry.getValue();
                    for (StackTraceElement stackTraceElement : value) {
                        sb2.append("    at ");
                        sb2.append(stackTraceElement.toString());
                        sb2.append("\n");
                    }
                    return sb2.toString();
                }
            }
            return null;
        } catch (Exception e11) {
            XCrash.getLogger().m8344e("NCRASH", "NH gsb failed", e11);
            return null;
        }
    }

    public static boolean nrInited() {
        if (isInitNativeLibOk() && nrInited.compareAndSet(false, true)) {
            try {
                flagNrInit = nrInit();
            } catch (Throwable unused) {
                XCrash.getLogger().m8343e("NCRASH", "[HH] NH nrInit failed -2");
                flagNrInit = false;
            }
        }
        return flagNrInit;
    }

    private static void traceCallback(String str, String str2) {
        TextUtils.isEmpty(str);
    }

    private static void traceCallbackBeforeDump() {
        ICrashCallback iCrashCallback = getInstance().anrFastCallback;
        if (iCrashCallback != null) {
            try {
                iCrashCallback.onCrash(null, null);
            } catch (Exception e11) {
                XCrash.getLogger().m8350w("NCRASH", "NH ANR callback.onCrash failed", e11);
            }
        }
    }
}
