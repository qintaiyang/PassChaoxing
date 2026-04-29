package p017b4;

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
import p275m3.InterfaceC6223b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b4.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2596b {

    /* renamed from: a */
    public static final String f1988a = "AppVersionSignature";

    /* renamed from: b */
    public static final ConcurrentMap<String, InterfaceC6223b> f1989b = new ConcurrentHashMap();

    @NonNull
    /* renamed from: b */
    public static String m1934b(@Nullable PackageInfo packageInfo) {
        return packageInfo != null ? String.valueOf(packageInfo.versionCode) : UUID.randomUUID().toString();
    }

    @VisibleForTesting
    /* renamed from: e */
    public static void m1937e() {
        f1989b.clear();
    }

    @Nullable
    /* renamed from: a */
    public static PackageInfo m1933a(@NonNull Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e(f1988a, "Cannot resolve info for" + context.getPackageName(), e10);
            return null;
        }
    }

    @NonNull
    /* renamed from: c */
    public static InterfaceC6223b m1935c(@NonNull Context context) {
        String packageName = context.getPackageName();
        ConcurrentMap<String, InterfaceC6223b> concurrentMap = f1989b;
        InterfaceC6223b interfaceC6223b = concurrentMap.get(packageName);
        if (interfaceC6223b == null) {
            InterfaceC6223b interfaceC6223bM1936d = m1936d(context);
            InterfaceC6223b interfaceC6223bPutIfAbsent = concurrentMap.putIfAbsent(packageName, interfaceC6223bM1936d);
            if (interfaceC6223bPutIfAbsent == null) {
                return interfaceC6223bM1936d;
            }
            return interfaceC6223bPutIfAbsent;
        }
        return interfaceC6223b;
    }

    @NonNull
    /* renamed from: d */
    public static InterfaceC6223b m1936d(@NonNull Context context) {
        return new C2599e(m1934b(m1933a(context)));
    }
}
