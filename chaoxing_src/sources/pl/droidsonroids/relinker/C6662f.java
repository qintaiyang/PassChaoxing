package pl.droidsonroids.relinker;

import android.os.Build;
import pl.droidsonroids.relinker.C6660d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6662f implements C6660d.b {
    @Override // pl.droidsonroids.relinker.C6660d.b
    /* renamed from: b */
    public String[] mo21982b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !C6663g.m22001a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // pl.droidsonroids.relinker.C6660d.b
    /* renamed from: d */
    public String mo21984d(String str) {
        return (str.startsWith(C6661e.f20095g) && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // pl.droidsonroids.relinker.C6660d.b
    /* renamed from: a */
    public String mo21981a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // pl.droidsonroids.relinker.C6660d.b
    /* renamed from: c */
    public void mo21983c(String str) {
        System.load(str);
    }

    @Override // pl.droidsonroids.relinker.C6660d.b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }
}
