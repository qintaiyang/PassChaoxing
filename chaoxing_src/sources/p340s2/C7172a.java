package p340s2;

import android.content.Context;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: s2.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C7172a {

    /* renamed from: a */
    public static C7172a f22508a = new C7172a();

    /* renamed from: b */
    public static C7172a m23998b() {
        return f22508a;
    }

    /* renamed from: a */
    public static String m23997a(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16).versionName;
        } catch (Exception unused) {
            return "0.0.0";
        }
    }
}
