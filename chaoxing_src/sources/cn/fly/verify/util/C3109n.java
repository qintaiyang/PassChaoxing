package cn.fly.verify.util;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.verify.C3118v;

/* renamed from: cn.fly.verify.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3109n extends cn.fly.tools.utils.ResHelper {

    /* renamed from: a */
    private static Resources f5082a;

    /* renamed from: a */
    public static int m5819a(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        return f5082a.getDimensionPixelSize(i9);
    }

    /* renamed from: b */
    public static int m5824b(int i9) {
        return cn.fly.tools.utils.ResHelper.pxToDip(FlySDK.getContext(), m5819a(i9));
    }

    /* renamed from: c */
    public static int m5826c(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        return f5082a.getColor(i9);
    }

    /* renamed from: d */
    public static String m5828d(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        return f5082a.getString(i9);
    }

    /* renamed from: e */
    public static int m5830e(int i9, int i10) throws Resources.NotFoundException {
        if (i9 <= 0) {
            return i10;
        }
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        try {
            f5082a.getAnimation(i9);
            return i9;
        } catch (Resources.NotFoundException unused) {
            C3118v.m5856a("getColorIdSafe Cokor not found. id: " + i9);
            return i10;
        }
    }

    /* renamed from: a */
    public static int m5820a(int i9, int i10) {
        if (i9 <= 0) {
            if (i10 <= 0) {
                return i10;
            }
            try {
                return m5824b(i10);
            } catch (Resources.NotFoundException unused) {
                return i10;
            }
        }
        try {
            return m5824b(i9);
        } catch (Resources.NotFoundException unused2) {
            C3118v.m5856a("getDimenDpSizeSafe Dimen resource not found. id: " + i9);
            return i9;
        }
    }

    /* renamed from: b */
    public static int m5825b(int i9, int i10) {
        try {
            return m5826c(i9);
        } catch (Resources.NotFoundException e10) {
            C3107l.m5791a(e10);
            C3118v.m5856a("getColorSafe Color resource not found. id: " + i9);
            return i9;
        }
    }

    /* renamed from: c */
    public static String m5827c(int i9, int i10) {
        if (i9 <= 0) {
            return i10 <= 0 ? "" : m5828d(i10);
        }
        try {
            return m5828d(i9);
        } catch (Resources.NotFoundException unused) {
            C3118v.m5856a("getStringSafe String resource not found. id: " + i9);
            return i10 <= 0 ? "" : m5828d(i10);
        }
    }

    /* renamed from: d */
    public static String m5829d(int i9, int i10) {
        int i11 = i9 <= 0 ? i10 : i9;
        try {
            m5832f(i11);
            i10 = i11;
        } catch (Resources.NotFoundException unused) {
            C3118v.m5856a("getResAbsolutePathSafe Resource not found. id: " + i9);
        }
        return m5833g(i10);
    }

    /* renamed from: e */
    public static Drawable m5831e(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        try {
            return f5082a.getDrawable(i9);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m5832f(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        return "android.resource://" + f5082a.getResourcePackageName(i9) + "/" + f5082a.getResourceTypeName(i9) + "/" + f5082a.getResourceEntryName(i9);
    }

    /* renamed from: g */
    public static String m5833g(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        return f5082a.getResourceTypeName(i9) + "/" + f5082a.getResourceEntryName(i9);
    }

    /* renamed from: h */
    public static Drawable m5834h(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        PackageManager packageManager = FlySDK.getContext().getPackageManager();
        try {
            return packageManager.getApplicationInfo(FlySDK.getContext().getPackageName(), 0).loadIcon(packageManager);
        } catch (PackageManager.NameNotFoundException unused) {
            C3118v.m5856a("getIconSafe No icon found");
            try {
                return f5082a.getDrawable(cn.fly.tools.utils.ResHelper.getBitmapRes(FlySDK.getContext(), "ic_launcher"));
            } catch (Throwable unused2) {
                C3118v.m5856a("getIconSafe No icon named 'ic_launcher' found");
                return f5082a.getDrawable(i9);
            }
        }
    }

    /* renamed from: i */
    public static int m5835i(int i9) {
        if (f5082a == null) {
            f5082a = FlySDK.getContext().getResources();
        }
        try {
            return FlySDK.getContext().getPackageManager().getApplicationInfo(FlySDK.getContext().getPackageName(), 0).icon;
        } catch (PackageManager.NameNotFoundException unused) {
            C3118v.m5856a("getIconIdSafe No icon found");
            try {
                return cn.fly.tools.utils.ResHelper.getBitmapRes(FlySDK.getContext(), "ic_launcher");
            } catch (Throwable unused2) {
                C3118v.m5856a("getIconIdSafe No icon named 'ic_launcher' found");
                return i9;
            }
        }
    }

    /* renamed from: a */
    public static int m5821a(String str) {
        return cn.fly.tools.utils.ResHelper.getResId(FlySDK.getContext(), "dimen", str);
    }

    /* renamed from: a */
    public static Drawable m5822a(int i9, Drawable drawable, int i10) {
        if (i9 <= 0 && drawable == null) {
            return m5831e(i10);
        }
        if (i9 <= 0 && drawable != null) {
            return drawable;
        }
        if (i9 <= 0 || drawable != null) {
            try {
                return m5831e(i9);
            } catch (Resources.NotFoundException unused) {
                C3118v.m5856a("getDrawableSafe Drawable resource not found. id: " + i9);
                return drawable;
            }
        }
        try {
            return m5831e(i9);
        } catch (Resources.NotFoundException unused2) {
            C3118v.m5856a("getDrawableSafe Drawable resource not found. id: " + i9);
            return m5831e(i10);
        }
    }

    /* renamed from: a */
    public static String m5823a(int i9, String str, int i10) {
        if (i9 <= 0 && TextUtils.isEmpty(str)) {
            if (i10 <= 0) {
                return "";
            }
            try {
                return m5828d(i10);
            } catch (Resources.NotFoundException unused) {
                return "";
            }
        }
        if (i9 <= 0 || !TextUtils.isEmpty(str)) {
            if (i9 <= 0 && !TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return m5828d(i9);
            } catch (Resources.NotFoundException unused2) {
                C3118v.m5856a("getStringSafe String resource not found. id: " + i9);
                return str;
            }
        }
        try {
            return m5828d(i9);
        } catch (Resources.NotFoundException unused3) {
            C3118v.m5856a("getStringSafe String resource not found. id: " + i9);
            if (i10 <= 0) {
                return "";
            }
            try {
                return m5828d(i10);
            } catch (Resources.NotFoundException unused4) {
                return "";
            }
        }
    }
}
