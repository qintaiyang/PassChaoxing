package com.huawei.hms.framework.network.grs.p311g.p313j;

import android.os.SystemClock;
import com.huawei.hms.framework.network.grs.p311g.C27380d;
import java.util.concurrent.Future;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.framework.network.grs.g.j.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27387b {

    /* renamed from: a */
    private final Future<C27380d> f103150a;

    /* renamed from: b */
    private final long f103151b = SystemClock.elapsedRealtime();

    /* renamed from: a */
    public Future<C27380d> m110046a() {
        return this.f103150a;
    }

    public C27387b(Future<C27380d> future) {
        this.f103150a = future;
    }

    /* renamed from: b */
    public boolean m110047b() {
        if (SystemClock.elapsedRealtime() - this.f103151b <= 300000) {
            return true;
        }
        return false;
    }
}
