package pl.droidsonroids.relinker;

import android.os.Build;
import pl.droidsonroids.relinker.C39110d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: pl.droidsonroids.relinker.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39112f implements C39110d.b {
    @Override // pl.droidsonroids.relinker.C39110d.b
    /* renamed from: b */
    public String[] mo159246b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !C39113g.m159265a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // pl.droidsonroids.relinker.C39110d.b
    /* renamed from: d */
    public String mo159248d(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // pl.droidsonroids.relinker.C39110d.b
    /* renamed from: a */
    public String mo159245a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // pl.droidsonroids.relinker.C39110d.b
    /* renamed from: c */
    public void mo159247c(String str) {
        System.load(str);
    }

    @Override // pl.droidsonroids.relinker.C39110d.b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }
}
