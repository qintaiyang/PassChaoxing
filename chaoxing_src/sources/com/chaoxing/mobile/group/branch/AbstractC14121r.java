package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import com.chaoxing.mobile.group.branch.GroupManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.r */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public abstract class AbstractC14121r {

    /* renamed from: a */
    public Context f48464a;

    /* renamed from: b */
    public abstract void mo53085b(GroupManager.LoadMode mode);

    /* renamed from: c */
    public abstract void mo53086c(GroupManager.LoadMode mode, String message);

    /* renamed from: d */
    public abstract void mo53087d(GroupManager.LoadMode mode);

    /* renamed from: e */
    public abstract void mo53088e(GroupManager.LoadMode mode, String message);

    /* renamed from: a */
    public boolean m54258a() {
        Context context = this.f48464a;
        if (context == null) {
            return false;
        }
        if (context instanceof Activity) {
            return !((Activity) context).isFinishing();
        }
        return true;
    }

    public AbstractC14121r(Context context) {
        this.f48464a = context;
    }
}
