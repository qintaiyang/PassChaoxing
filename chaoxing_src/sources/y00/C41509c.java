package y00;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import x00.C41264a;
import y00.C41508b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C41509c extends C41508b.a {

    /* renamed from: a */
    public final Context f150833a;

    /* renamed from: b */
    public final C41264a m167925b() {
        ActivityManager activityManager = (ActivityManager) this.f150833a.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        C41264a c41264a = new C41264a();
        c41264a.setSysMemoryKB(memoryInfo.totalMem >> 10);
        c41264a.setSysMemoryUsageKB((memoryInfo.totalMem - memoryInfo.availMem) >> 10);
        c41264a.setSysMemoryUsageRatio((int) Math.ceil((c41264a.getSysMemoryUsageKB() * 100.0d) / c41264a.getSysMemoryKB()));
        Debug.MemoryInfo memoryInfo2 = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo2);
        c41264a.setAppMemoryUsageKB(memoryInfo2.getTotalPss());
        c41264a.setAppMemoryUsageRatio((int) Math.ceil((c41264a.getAppMemoryUsageKB() * 100.0d) / c41264a.getSysMemoryKB()));
        return c41264a;
    }

    public C41509c(Context context) {
        this.f150833a = context;
    }

    @Override // y00.C41508b.a
    /* renamed from: a */
    public String mo167924a() {
        return m167925b().toString();
    }
}
