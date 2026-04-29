package com.chaoxing.mobile.mobileoa.approval;

import android.content.Context;
import android.os.AsyncTask;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.mobileoa.approval.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17201i {
    /* renamed from: a */
    public static void m66712a(final Context context, String deptId, String uid, InterfaceC17203k callBack) {
        new AsyncTaskC17204l(deptId, uid, callBack).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
    }
}
