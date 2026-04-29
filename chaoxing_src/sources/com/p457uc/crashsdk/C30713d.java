package com.p457uc.crashsdk;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.p457uc.crashsdk.export.ICrashClient;
import com.p457uc.crashsdk.p458a.C30703a;
import com.p457uc.crashsdk.p458a.C30709g;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.uc.crashsdk.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30713d {

    /* renamed from: a */
    private static ICrashClient f117531a = null;

    /* renamed from: b */
    private static int f117532b = 3;

    /* renamed from: c */
    private static volatile List<ValueCallback<Bundle>> f117533c;

    /* renamed from: d */
    private static volatile List<ValueCallback<Bundle>> f117534d;

    /* renamed from: e */
    private static volatile List<ValueCallback<Bundle>> f117535e;

    /* renamed from: f */
    private static volatile List<ValueCallback<Bundle>> f117536f;

    /* renamed from: g */
    private static final Object f117537g = new Object();

    /* renamed from: a */
    public static void m124750a(ICrashClient iCrashClient) {
        f117531a = iCrashClient;
    }

    /* renamed from: a */
    public static void m124752a(String str, String str2, String str3) {
        if (C30709g.m124602a(str)) {
            C30703a.m124546a("crashsdk", "onLogGenerated file name is null!", null);
            return;
        }
        boolean zEquals = C30714e.m124858h().equals(str2);
        if (f117531a != null) {
            File file = new File(str);
            try {
                if (zEquals) {
                    f117531a.onLogGenerated(file, str3);
                } else {
                    f117531a.onClientProcessLogGenerated(str2, file, str3);
                }
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
        List<ValueCallback<Bundle>> list = f117533c;
        if (!zEquals) {
            list = f117534d;
        }
        if (list != null) {
            synchronized (list) {
                try {
                } catch (Throwable th3) {
                    C30709g.m124597a(th3);
                } finally {
                }
                for (ValueCallback<Bundle> valueCallback : list) {
                    Bundle bundle = new Bundle();
                    bundle.putString("filePathName", str);
                    if (!zEquals) {
                        bundle.putString("processName", str2);
                    }
                    bundle.putString("logType", str3);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: b */
    public static boolean m124755b(ValueCallback<Bundle> valueCallback) {
        if (f117534d == null) {
            synchronized (f117537g) {
                try {
                    if (f117534d == null) {
                        f117534d = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f117534d) {
            try {
                if (f117534d.size() >= f117532b) {
                    return false;
                }
                f117534d.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public static boolean m124756c(ValueCallback<Bundle> valueCallback) {
        if (f117535e == null) {
            synchronized (f117537g) {
                try {
                    if (f117535e == null) {
                        f117535e = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f117535e) {
            try {
                if (f117535e.size() >= f117532b) {
                    return false;
                }
                f117535e.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* renamed from: d */
    public static boolean m124757d(ValueCallback<Bundle> valueCallback) {
        if (f117536f == null) {
            synchronized (f117537g) {
                try {
                    if (f117536f == null) {
                        f117536f = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f117536f) {
            try {
                if (f117536f.size() >= f117532b) {
                    return false;
                }
                f117536f.add(valueCallback);
                return true;
            } finally {
            }
        }
    }

    /* renamed from: a */
    public static File m124748a(File file) {
        ICrashClient iCrashClient = f117531a;
        if (iCrashClient != null) {
            try {
                return iCrashClient.onBeforeUploadLog(file);
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
        return file;
    }

    /* renamed from: a */
    public static void m124753a(boolean z11) {
        ICrashClient iCrashClient = f117531a;
        if (iCrashClient != null) {
            try {
                iCrashClient.onCrashRestarting(z11);
            } catch (Throwable th2) {
                C30709g.m124597a(th2);
            }
        }
        if (f117535e != null) {
            synchronized (f117535e) {
                try {
                } catch (Throwable th3) {
                    C30709g.m124597a(th3);
                } finally {
                }
                for (ValueCallback<Bundle> valueCallback : f117535e) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("isJava", z11);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m124751a(String str, int i11, int i12) {
        ICrashClient iCrashClient = f117531a;
        if (iCrashClient != null) {
            iCrashClient.onAddCrashStats(str, i11, i12);
        }
        if (f117536f != null) {
            synchronized (f117536f) {
                try {
                } catch (Throwable th2) {
                    C30709g.m124597a(th2);
                } finally {
                }
                for (ValueCallback<Bundle> valueCallback : f117536f) {
                    Bundle bundle = new Bundle();
                    bundle.putString("processName", str);
                    bundle.putInt("key", i11);
                    bundle.putInt("count", i12);
                    valueCallback.onReceiveValue(bundle);
                }
            }
        }
    }

    /* renamed from: a */
    public static String m124749a(String str, boolean z11) {
        ICrashClient iCrashClient = f117531a;
        if (iCrashClient != null) {
            return iCrashClient.onGetCallbackInfo(str, z11);
        }
        return "";
    }

    /* renamed from: a */
    public static boolean m124754a(ValueCallback<Bundle> valueCallback) {
        if (f117533c == null) {
            synchronized (f117537g) {
                try {
                    if (f117533c == null) {
                        f117533c = new ArrayList();
                    }
                } finally {
                }
            }
        }
        synchronized (f117533c) {
            try {
                if (f117533c.size() >= f117532b) {
                    return false;
                }
                f117533c.add(valueCallback);
                return true;
            } finally {
            }
        }
    }
}
