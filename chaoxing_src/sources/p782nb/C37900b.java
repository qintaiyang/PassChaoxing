package p782nb;

import android.os.Build;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: nb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37900b {

    /* renamed from: a */
    public static String[] f139931a = {"hwH60", "hwPE", "hwH30", "hwHol", "hwG750", "hw7D", "hwChe2"};

    /* renamed from: a */
    public static String m155885a() {
        return "手机型号：" + Build.DEVICE + "\n系统版本：" + Build.VERSION.RELEASE + "\nSDK版本：" + Build.VERSION.SDK_INT;
    }

    /* renamed from: b */
    public static String m155886b() {
        return Build.DEVICE;
    }

    /* renamed from: c */
    public static boolean m155887c() {
        int length = f139931a.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (f139931a[i11].equals(m155886b())) {
                return true;
            }
        }
        return false;
    }
}
