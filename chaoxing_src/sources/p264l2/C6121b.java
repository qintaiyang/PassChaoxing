package p264l2;

import android.content.Context;
import com.ta.utdid2.device.UTDevice;
import java.io.File;
import p192e2.C5793b;
import p284n2.C6271d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l2.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6121b {

    /* renamed from: b */
    public static C6121b f18929b;

    /* renamed from: a */
    public Context f18930a;

    /* renamed from: e */
    public static C6121b m20536e() {
        if (f18929b == null) {
            f18929b = new C6121b();
        }
        return f18929b;
    }

    /* renamed from: f */
    public static boolean m20537f() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i9 = 0; i9 < 10; i9++) {
            if (new File(strArr[i9]).exists()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public Context m20540c() {
        return this.f18930a;
    }

    /* renamed from: d */
    public String m20541d() {
        try {
            return UTDevice.getUtdid(this.f18930a);
        } catch (Throwable th) {
            C6271d.m20878e(th);
            return "getUtdidEx";
        }
    }

    /* renamed from: a */
    public C5793b m20538a() {
        return C5793b.m19444f();
    }

    /* renamed from: b */
    public void m20539b(Context context) {
        C5793b.m19444f();
        this.f18930a = context.getApplicationContext();
    }
}
