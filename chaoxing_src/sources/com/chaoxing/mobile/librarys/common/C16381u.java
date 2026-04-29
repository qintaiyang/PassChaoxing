package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.study.mine.C24702w;
import p990uj.InterfaceC40538u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16381u implements InterfaceC40538u {
    @Override // p990uj.InterfaceC40538u
    /* renamed from: b */
    public void mo63344b(Activity activity, Fragment fragment, String uid, String puid, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intentM101055b = C24702w.m101055b(activity, puid, uid);
        if (fragment != null) {
            fragment.startActivityForResult(intentM101055b, requestCode);
        } else {
            activity.startActivityForResult(intentM101055b, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40538u
    /* renamed from: a */
    public void mo63343a(Context context, String uId, String puid) {
        Intent intentM101055b = C24702w.m101055b(context, puid, uId);
        if (!Activity.class.isInstance(context)) {
            intentM101055b.addFlags(268435456);
        }
        if (!Activity.class.isInstance(context)) {
            intentM101055b.addFlags(268435456);
        }
        context.startActivity(intentM101055b);
    }
}
