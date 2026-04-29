package com.chaoxing.mobile.librarys.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.GroupInviteActivity;
import com.chaoxing.mobile.notify.p239ui.SelGroupReceiverFragment;
import p990uj.InterfaceC40529l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16372l implements InterfaceC40529l {
    @Override // p990uj.InterfaceC40529l
    /* renamed from: a */
    public void mo63312a(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        if (fragment != null) {
            C8107h.m31050e(fragment, SelGroupReceiverFragment.class, args, requestCode);
        } else {
            C8107h.m31048c(activity, SelGroupReceiverFragment.class, args, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40529l
    /* renamed from: b */
    public void mo63313b(Context context, String id2, String bbsId, String name) {
        C14125v.m54296k(context, id2, "", "");
    }

    @Override // p990uj.InterfaceC40529l
    /* renamed from: c */
    public void mo63314c(Activity activity, Fragment fragment, Bundle args, int requestCode) {
        if (fragment != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) GroupInviteActivity.class);
        intent.putExtra("args", args);
        if (fragment != null) {
            fragment.startActivityForResult(intent, requestCode);
        } else {
            activity.startActivityForResult(intent, requestCode);
        }
    }

    @Override // p990uj.InterfaceC40529l
    /* renamed from: d */
    public void mo63315d(Context context, Bundle args) {
        Intent intent = new Intent(context, (Class<?>) CreateNewGroupActivity.class);
        if (args != null) {
            intent.putExtras(args);
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
