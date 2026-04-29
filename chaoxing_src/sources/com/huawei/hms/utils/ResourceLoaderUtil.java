package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.huawei.hms.support.log.HMSLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class ResourceLoaderUtil {

    /* renamed from: a */
    private static Context f105162a;

    /* renamed from: b */
    private static String f105163b;

    public static String getString(String str) {
        Context context = f105162a;
        return context == null ? "" : context.getResources().getString(getStringId(str));
    }

    public static int getAnimId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "anim", f105163b);
    }

    public static int getColorId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "color", f105163b);
    }

    public static int getDimenId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "dimen", f105163b);
    }

    public static Drawable getDrawable(String str) {
        Context context = f105162a;
        if (context == null) {
            return null;
        }
        return context.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "drawable", f105163b);
    }

    public static int getIdId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "id", f105163b);
    }

    public static int getLayoutId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "layout", f105163b);
    }

    public static int getStringId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, TypedValues.Custom.S_STRING, f105163b);
    }

    public static int getStyleId(String str) {
        Context context = f105162a;
        if (context == null) {
            return 0;
        }
        return context.getResources().getIdentifier(str, "style", f105163b);
    }

    public static Context getmContext() {
        return f105162a;
    }

    public static void setmContext(Context context) {
        f105162a = context;
        if (context != null) {
            f105163b = context.getPackageName();
        } else {
            f105163b = null;
            HMSLog.m112534e("ResourceLoaderUtil", "context is null");
        }
    }

    public static String getString(String str, Object... objArr) {
        Context context = f105162a;
        if (context == null) {
            return "";
        }
        return context.getResources().getString(getStringId(str), objArr);
    }
}
