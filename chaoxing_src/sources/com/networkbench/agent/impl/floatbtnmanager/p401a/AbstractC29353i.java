package com.networkbench.agent.impl.floatbtnmanager.p401a;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Intent;
import android.os.Binder;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.floatbtnmanager.a.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC29353i {

    /* renamed from: b */
    protected static final InterfaceC29242e f110889b = C29243f.m117462a();

    /* renamed from: a */
    protected Activity f110890a;

    /* renamed from: a */
    public abstract boolean mo118122a();

    @TargetApi(19)
    /* renamed from: a */
    public boolean m118139a(int i11) {
        AppOpsManager appOpsManager = (AppOpsManager) this.f110890a.getSystemService("appops");
        try {
            Class cls = Integer.TYPE;
            return ((Integer) AppOpsManager.class.getDeclaredMethod("checkOp", cls, cls, String.class).invoke(appOpsManager, Integer.valueOf(i11), Integer.valueOf(Binder.getCallingUid()), this.f110890a.getPackageName())).intValue() == 0;
        } catch (Exception e11) {
            f110889b.mo117454a("error ignore:" + e11.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public abstract Intent mo118123b();

    public AbstractC29353i(Activity activity) {
        this.f110890a = activity;
    }
}
