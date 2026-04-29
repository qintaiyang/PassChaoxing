package p740le;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.mobile.app.SwipeBackFragmentContainerActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: le.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37442g {
    /* renamed from: a */
    public static Intent m153803a(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        intent.setClassName(component.getPackageName(), SwipeBackFragmentContainerActivity.class.getName());
        intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
        return intent;
    }

    /* renamed from: b */
    public static void m153804b(Context context, Intent intent) {
        try {
            ComponentName component = intent.getComponent();
            if (DefaultFragment.class.isAssignableFrom(Class.forName(component.getClassName()))) {
                intent.setClassName(component.getPackageName(), com.chaoxing.core.FragmentContainerActivity.class.getName());
            } else {
                intent.setClassName(component.getPackageName(), com.chaoxing.mobile.app.FragmentContainerActivity.class.getName());
            }
            intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m153805c(Activity activity, Intent intent, int requestCode) {
        try {
            ComponentName component = intent.getComponent();
            if (DefaultFragment.class.isAssignableFrom(Class.forName(component.getClassName()))) {
                intent.setClassName(component.getPackageName(), com.chaoxing.core.FragmentContainerActivity.class.getName());
            } else {
                intent.setClassName(component.getPackageName(), com.chaoxing.mobile.app.FragmentContainerActivity.class.getName());
            }
            intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
            activity.startActivityForResult(intent, requestCode);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m153806d(Fragment fragment, Intent intent, int requestCode) {
        try {
            ComponentName component = intent.getComponent();
            if (DefaultFragment.class.isAssignableFrom(Class.forName(component.getClassName()))) {
                intent.setClassName(component.getPackageName(), com.chaoxing.core.FragmentContainerActivity.class.getName());
            } else {
                intent.setClassName(component.getPackageName(), com.chaoxing.mobile.app.FragmentContainerActivity.class.getName());
            }
            intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
            fragment.startActivityForResult(intent, requestCode);
        } catch (ClassNotFoundException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: e */
    public static void m153807e(Activity activity, Intent intent, int requestCode) {
        ComponentName component = intent.getComponent();
        intent.setClassName(component.getPackageName(), SwipeBackFragmentContainerActivity.class.getName());
        intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: f */
    public static void m153808f(Fragment fragment, Intent intent, int requestCode) {
        ComponentName component = intent.getComponent();
        intent.setClassName(component.getPackageName(), SwipeBackFragmentContainerActivity.class.getName());
        intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
        fragment.startActivityForResult(intent, requestCode);
    }

    /* renamed from: g */
    public static void m153809g(Context context, Intent intent) {
        ComponentName component = intent.getComponent();
        intent.setClassName(component.getPackageName(), SwipeBackFragmentContainerActivity.class.getName());
        intent.putExtra(FragmentContainerActivity.f26332b, component.getClassName());
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }
}
