package com.chaoxing.library.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: com.chaoxing.library.app.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8107h {
    /* renamed from: a */
    public static void m31046a(Context context, Class<? extends Fragment> fragmentClazz, Bundle args) {
        m31047b(context, fragmentClazz, args, true);
    }

    /* renamed from: c */
    public static void m31048c(Activity activity, Class<? extends Fragment> fragmentClazz, Bundle args, int requestCode) {
        m31049d(activity, fragmentClazz, args, requestCode, true);
    }

    /* renamed from: e */
    public static void m31050e(Fragment fragment, Class<? extends Fragment> fragmentClazz, Bundle args, int requestCode) {
        m31051f(fragment, fragmentClazz, args, requestCode, true);
    }

    /* renamed from: b */
    public static void m31047b(Context context, Class<? extends Fragment> fragmentClazz, Bundle args, boolean swipeBackEnable) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, fragmentClazz);
        intent.putExtra("extras", args);
        intent.putExtra(FragmentContainerActivity.f26334d, swipeBackEnable);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: d */
    public static void m31049d(Activity activity, Class<? extends Fragment> fragmentClazz, Bundle args, int requestCode, boolean swipeBackEnable) {
        if (activity == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, fragmentClazz);
        intent.putExtra("extras", args);
        intent.putExtra(FragmentContainerActivity.f26334d, swipeBackEnable);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: f */
    public static void m31051f(Fragment fragment, Class<? extends Fragment> fragmentClazz, Bundle args, int requestCode, boolean swipeBackEnable) {
        if (fragment == null) {
            return;
        }
        Intent intent = new Intent(fragment.getContext(), (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, fragmentClazz);
        intent.putExtra("extras", args);
        intent.putExtra(FragmentContainerActivity.f26334d, swipeBackEnable);
        fragment.startActivityForResult(intent, requestCode);
    }
}
