package cn.fly.verify.util;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.verify.C3634v;

/* renamed from: cn.fly.verify.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3625n extends cn.fly.tools.utils.ResHelper {

    /* renamed from: a */
    private static Resources f6789a;

    /* renamed from: a */
    public static int m9110a(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        return f6789a.getDimensionPixelSize(i11);
    }

    /* renamed from: b */
    public static int m9115b(int i11) {
        return cn.fly.tools.utils.ResHelper.pxToDip(FlySDK.getContext(), m9110a(i11));
    }

    /* renamed from: c */
    public static int m9117c(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        return f6789a.getColor(i11);
    }

    /* renamed from: d */
    public static String m9119d(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        return f6789a.getString(i11);
    }

    /* renamed from: e */
    public static int m9121e(int i11, int i12) throws Resources.NotFoundException {
        if (i11 <= 0) {
            return i12;
        }
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        try {
            f6789a.getAnimation(i11);
            return i11;
        } catch (Resources.NotFoundException unused) {
            C3634v.m9147a("getColorIdSafe Cokor not found. id: " + i11);
            return i12;
        }
    }

    /* renamed from: a */
    public static int m9111a(int i11, int i12) {
        if (i11 <= 0) {
            if (i12 <= 0) {
                return i12;
            }
            try {
                return m9115b(i12);
            } catch (Resources.NotFoundException unused) {
                return i12;
            }
        }
        try {
            return m9115b(i11);
        } catch (Resources.NotFoundException unused2) {
            C3634v.m9147a("getDimenDpSizeSafe Dimen resource not found. id: " + i11);
            return i11;
        }
    }

    /* renamed from: b */
    public static int m9116b(int i11, int i12) {
        try {
            return m9117c(i11);
        } catch (Resources.NotFoundException e11) {
            C3623l.m9082a(e11);
            C3634v.m9147a("getColorSafe Color resource not found. id: " + i11);
            return i11;
        }
    }

    /* renamed from: c */
    public static String m9118c(int i11, int i12) {
        if (i11 <= 0) {
            return i12 <= 0 ? "" : m9119d(i12);
        }
        try {
            return m9119d(i11);
        } catch (Resources.NotFoundException unused) {
            C3634v.m9147a("getStringSafe String resource not found. id: " + i11);
            return i12 <= 0 ? "" : m9119d(i12);
        }
    }

    /* renamed from: d */
    public static String m9120d(int i11, int i12) {
        int i13 = i11 <= 0 ? i12 : i11;
        try {
            m9123f(i13);
            i12 = i13;
        } catch (Resources.NotFoundException unused) {
            C3634v.m9147a("getResAbsolutePathSafe Resource not found. id: " + i11);
        }
        return m9124g(i12);
    }

    /* renamed from: e */
    public static Drawable m9122e(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        try {
            return f6789a.getDrawable(i11);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m9123f(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        return "android.resource://" + f6789a.getResourcePackageName(i11) + "/" + f6789a.getResourceTypeName(i11) + "/" + f6789a.getResourceEntryName(i11);
    }

    /* renamed from: g */
    public static String m9124g(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        return f6789a.getResourceTypeName(i11) + "/" + f6789a.getResourceEntryName(i11);
    }

    /* renamed from: h */
    public static Drawable m9125h(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        PackageManager packageManager = FlySDK.getContext().getPackageManager();
        try {
            return packageManager.getApplicationInfo(FlySDK.getContext().getPackageName(), 0).loadIcon(packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            C3634v.m9147a("getIconSafe No icon found");
            try {
                return f6789a.getDrawable(cn.fly.tools.utils.ResHelper.getBitmapRes(FlySDK.getContext(), "ic_launcher"));
            } catch (Throwable unused2) {
                C3634v.m9147a("getIconSafe No icon named 'ic_launcher' found");
                return f6789a.getDrawable(i11);
            }
        }
    }

    /* renamed from: i */
    public static int m9126i(int i11) {
        if (f6789a == null) {
            f6789a = FlySDK.getContext().getResources();
        }
        try {
            return FlySDK.getContext().getPackageManager().getApplicationInfo(FlySDK.getContext().getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException unused) {
            C3634v.m9147a("getIconIdSafe No icon found");
            try {
                return cn.fly.tools.utils.ResHelper.getBitmapRes(FlySDK.getContext(), "ic_launcher");
            } catch (Throwable unused2) {
                C3634v.m9147a("getIconIdSafe No icon named 'ic_launcher' found");
                return i11;
            }
        }
    }

    /* renamed from: a */
    public static int m9112a(String str) {
        return cn.fly.tools.utils.ResHelper.getResId(FlySDK.getContext(), "dimen", str);
    }

    /* renamed from: a */
    public static Drawable m9113a(int i11, Drawable drawable, int i12) {
        if (i11 <= 0 && drawable == null) {
            return m9122e(i12);
        }
        if (i11 <= 0 && drawable != null) {
            return drawable;
        }
        if (i11 <= 0 || drawable != null) {
            try {
                return m9122e(i11);
            } catch (Resources.NotFoundException unused) {
                C3634v.m9147a("getDrawableSafe Drawable resource not found. id: " + i11);
                return drawable;
            }
        }
        try {
            return m9122e(i11);
        } catch (Resources.NotFoundException unused2) {
            C3634v.m9147a("getDrawableSafe Drawable resource not found. id: " + i11);
            return m9122e(i12);
        }
    }

    /* renamed from: a */
    public static String m9114a(int i11, String str, int i12) {
        if (i11 <= 0 && TextUtils.isEmpty(str)) {
            if (i12 <= 0) {
                return "";
            }
            try {
                return m9119d(i12);
            } catch (Resources.NotFoundException unused) {
                return "";
            }
        }
        if (i11 <= 0 || !TextUtils.isEmpty(str)) {
            if (i11 <= 0 && !TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return m9119d(i11);
            } catch (Resources.NotFoundException unused2) {
                C3634v.m9147a("getStringSafe String resource not found. id: " + i11);
                return str;
            }
        }
        try {
            return m9119d(i11);
        } catch (Resources.NotFoundException unused3) {
            C3634v.m9147a("getStringSafe String resource not found. id: " + i11);
            if (i12 <= 0) {
                return "";
            }
            try {
                return m9119d(i12);
            } catch (Resources.NotFoundException unused4) {
                return "";
            }
        }
    }
}
