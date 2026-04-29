package p040b4;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import p758m3.InterfaceC37612b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2864b {

    /* renamed from: a */
    public static final String f2853a = "AppVersionSignature";

    /* renamed from: b */
    public static final ConcurrentMap<String, InterfaceC37612b> f2854b = new ConcurrentHashMap();

    @NonNull
    /* renamed from: b */
    public static String m3186b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @VisibleForTesting
    /* renamed from: e */
    public static void m3189e() {
        f2854b.clear();
    }

    @Nullable
    /* renamed from: a */
    public static PackageInfo m3185a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e(f2853a, "Cannot resolve info for" + context.getPackageName(), e11);
            return null;
        }
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC37612b m3187c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, InterfaceC37612b> concurrentMap = f2854b;
        InterfaceC37612b interfaceC37612b = concurrentMap.get(packageName);
        if (interfaceC37612b == null) {
            InterfaceC37612b interfaceC37612bM3188d = m3188d(context);
            InterfaceC37612b interfaceC37612bPutIfAbsent = concurrentMap.putIfAbsent(packageName, interfaceC37612bM3188d);
            if (interfaceC37612bPutIfAbsent == null) {
                return interfaceC37612bM3188d;
            }
            return interfaceC37612bPutIfAbsent;
        }
        return interfaceC37612b;
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC37612b m3188d(@NonNull Context context) {
        return new C2867e(m3186b(m3185a(context)));
    }
}
