package p731l2;

import android.content.Context;
import com.ta.utdid2.device.UTDevice;
import java.io.File;
import p533e2.C32696b;
import p774n2.C37848d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37308b {

    /* renamed from: b */
    public static C37308b f137793b;

    /* renamed from: a */
    public Context f137794a;

    /* renamed from: e */
    public static C37308b m153502e() {
        if (f137793b == null) {
            f137793b = new C37308b();
        }
        return f137793b;
    }

    /* renamed from: f */
    public static boolean m153503f() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i11 = 0; i11 < 10; i11++) {
            if (new File(strArr[i11]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public Context m153506c() {
        return this.f137794a;
    }

    /* renamed from: d */
    public String m153507d() {
        try {
            return UTDevice.getUtdid(this.f137794a);
        } catch (Throwable th2) {
            C37848d.m155690e(th2);
            return "getUtdidEx";
        }
    }

    /* renamed from: a */
    public C32696b m153504a() {
        return C32696b.m132990f();
    }

    /* renamed from: b */
    public void m153505b(Context context) {
        C32696b.m132990f();
        this.f137794a = context.getApplicationContext();
    }
}
