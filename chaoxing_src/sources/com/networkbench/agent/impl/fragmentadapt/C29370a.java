package com.networkbench.agent.impl.fragmentadapt;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import com.networkbench.C29104R;
import com.networkbench.agent.impl.util.Logger;
import java.lang.reflect.Method;
import java.util.Locale;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.fragmentadapt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29370a {

    /* renamed from: a */
    private static final String f110978a = "NBSAgent.AopUtil";

    /* renamed from: a */
    public static Activity m118240a(Context context) {
        if (context != null) {
            try {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                if (context instanceof ContextWrapper) {
                    while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                    if (context instanceof Activity) {
                        return (Activity) context;
                    }
                }
            } catch (Exception e11) {
                Logger.error(f110978a, "error getActivityFromContext", e11);
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m118247b(View view, Activity activity) {
        Window window;
        if (view == null) {
            return null;
        }
        try {
            String str = (String) view.getTag(C29104R.id.tingyun_tag_view_fragment_name);
            if (TextUtils.isEmpty(str)) {
                if (activity == null) {
                    activity = m118240a(view.getContext());
                }
                if (activity != null && (window = activity.getWindow()) != null && window.isActive() && window.getDecorView().getRootView().getTag(C29104R.id.tingyun_tag_view_fragment_name) != null) {
                    return m118244a(view);
                }
            }
            return str;
        } catch (Exception e11) {
            Logger.error(f110978a, "error getFragmentFromView", e11);
            return null;
        }
    }

    /* renamed from: a */
    public static String m118245a(Object obj, Activity activity) {
        try {
            if (!TextUtils.isEmpty("")) {
                return "";
            }
            return obj.getClass().getCanonicalName();
        } catch (Exception e11) {
            Logger.error(f110978a, "getScreenNameAndTitleFromFragment error", e11);
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m118246a(JSONObject jSONObject, Object obj, Activity activity) {
        String str;
        try {
            boolean zIsEmpty = TextUtils.isEmpty(null);
            boolean zIsEmpty2 = TextUtils.isEmpty(null);
            if (zIsEmpty || zIsEmpty2) {
                if (activity == null) {
                    activity = m118241a(obj);
                }
                if (activity != null) {
                    String strM118243a = zIsEmpty ? m118243a(activity) : null;
                    str = zIsEmpty2 ? String.format(Locale.CHINA, "%s|%s", activity.getClass().getCanonicalName(), obj.getClass().getCanonicalName()) : null;
                    canonicalName = strM118243a;
                } else {
                    str = null;
                }
            }
            if (TextUtils.isEmpty(canonicalName)) {
                canonicalName = obj.getClass().getCanonicalName();
            }
            TextUtils.isEmpty(canonicalName);
            if (TextUtils.isEmpty(str)) {
                obj.getClass();
            }
        } catch (Exception e11) {
            Logger.error(f110978a, "getScreenNameAndTitleFromFragment error", e11);
        }
    }

    /* renamed from: a */
    public static Activity m118241a(Object obj) throws NoSuchMethodException, SecurityException {
        try {
            Method method = obj.getClass().getMethod("getActivity", null);
            if (method != null) {
                return (Activity) method.invoke(obj, null);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    /* renamed from: a */
    public static String m118243a(Activity activity) throws PackageManager.NameNotFoundException {
        PackageManager packageManager;
        if (activity != null) {
            try {
                String string = !TextUtils.isEmpty(activity.getTitle()) ? activity.getTitle().toString() : null;
                if (TextUtils.isEmpty(string) && (packageManager = activity.getPackageManager()) != null) {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 0);
                    if (!TextUtils.isEmpty(activityInfo.loadLabel(packageManager))) {
                        return activityInfo.loadLabel(packageManager).toString();
                    }
                }
                return string;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    public static Object m118242a(View view, Activity activity) {
        Window window;
        if (view == null) {
            return null;
        }
        try {
            String strM118244a = (String) view.getTag(C29104R.id.tingyun_tag_view_fragment_name);
            if (TextUtils.isEmpty(strM118244a)) {
                if (activity == null) {
                    activity = m118240a(view.getContext());
                }
                if (activity != null && (window = activity.getWindow()) != null && window.isActive() && window.getDecorView().getRootView().getTag(C29104R.id.tingyun_tag_view_fragment_name) != null) {
                    strM118244a = m118244a(view);
                }
            }
            return C29371b.m118248a(strM118244a);
        } catch (Exception e11) {
            Logger.error(f110978a, "error getFragmentFromView", e11);
            return null;
        }
    }

    /* renamed from: a */
    private static String m118244a(View view) {
        try {
            String str = null;
            for (ViewParent parent = view.getParent(); TextUtils.isEmpty(str) && (parent instanceof View); parent = parent.getParent()) {
                str = (String) ((View) parent).getTag(C29104R.id.tingyun_tag_view_fragment_name);
            }
            return str;
        } catch (Exception e11) {
            Logger.error(f110978a, "error traverseParentViewTag", e11);
            return "";
        }
    }
}
