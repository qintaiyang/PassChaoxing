package internal.com.getkeepsafe.relinker;

import android.os.Build;
import internal.com.getkeepsafe.relinker.C33999c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: internal.com.getkeepsafe.relinker.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C34001e implements C33999c.b {
    @Override // internal.com.getkeepsafe.relinker.C33999c.b
    /* renamed from: b */
    public String[] mo137296b() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return !C34002f.m137315a(str) ? new String[]{Build.CPU_ABI, str} : new String[]{Build.CPU_ABI};
    }

    @Override // internal.com.getkeepsafe.relinker.C33999c.b
    /* renamed from: d */
    public String mo137298d(String str) {
        return (str.startsWith("lib") && str.endsWith(".so")) ? str : System.mapLibraryName(str);
    }

    @Override // internal.com.getkeepsafe.relinker.C33999c.b
    /* renamed from: a */
    public String mo137295a(String str) {
        return str.substring(3, str.length() - 3);
    }

    @Override // internal.com.getkeepsafe.relinker.C33999c.b
    /* renamed from: c */
    public void mo137297c(String str) {
        System.load(str);
    }

    @Override // internal.com.getkeepsafe.relinker.C33999c.b
    public void loadLibrary(String str) {
        System.loadLibrary(str);
    }
}
