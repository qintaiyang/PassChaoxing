package p635hv;

import android.util.Log;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: hv.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33697a implements InterfaceC33698b {
    @Override // p635hv.InterfaceC33698b
    public void debug(String str, String str2) {
        Log.d(str, str2);
    }

    @Override // p635hv.InterfaceC33698b
    public void error(String str, String str2, Throwable th2) {
        Log.e(str, str2, th2);
    }

    @Override // p635hv.InterfaceC33698b
    public void warning(String str, String str2) {
        Log.w(str, str2);
    }
}
