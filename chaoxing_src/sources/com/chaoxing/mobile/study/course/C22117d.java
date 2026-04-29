package com.chaoxing.mobile.study.course;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import p575fe.C33047f;
import p575fe.InterfaceC33046e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.course.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22117d extends C33047f {
    public C22117d(AppCompatActivity activity, InterfaceC22118e callback) {
        this(activity, activity, callback);
    }

    public C22117d(Fragment fragment, InterfaceC22118e callback) {
        this(fragment.getContext(), fragment, callback);
    }

    public C22117d(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        m134271a(new C22116c(context.getApplicationContext(), owner, callback));
    }

    public C22117d(InterfaceC33046e responseHandler) {
        super(responseHandler);
    }
}
