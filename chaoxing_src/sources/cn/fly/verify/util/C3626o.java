package cn.fly.verify.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import cn.fly.verify.C3557aa;
import cn.fly.verify.C3563ag;
import cn.fly.verify.C3583i;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* renamed from: cn.fly.verify.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3626o {

    /* renamed from: a */
    public static int f6790a;

    /* renamed from: a */
    public static C3563ag m9127a(int i11) {
        return i11 == 1 ? C3557aa.m8378a().m8385b(C3583i.m8849a().m8861c()) : C3557aa.m8378a().m8382a(C3583i.m8849a().m8863d());
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: b */
    public static void m9136b(Activity activity) {
        if (activity != null && C3583i.m8849a().m8873k()) {
            UiSettings uiSettingsM8861c = C3583i.m8849a().m8861c();
            LandUiSettings landUiSettingsM8863d = C3583i.m8849a().m8863d();
            if (uiSettingsM8861c == null && landUiSettingsM8863d == null) {
                activity.setRequestedOrientation(3);
                return;
            }
            if (C3616e.m9050m() == 26) {
                activity.setRequestedOrientation(3);
                return;
            }
            if (uiSettingsM8861c != null && landUiSettingsM8863d != null) {
                m9130a(activity, true, true);
            } else if (landUiSettingsM8863d != null) {
                m9130a(activity, true, false);
            } else {
                m9130a(activity, false, true);
            }
        }
    }

    /* renamed from: a */
    public static void m9128a(Activity activity) {
        if (activity != null && C3616e.m9050m() >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }

    /* renamed from: b */
    public static void m9137b(Activity activity, C3563ag c3563ag) {
        if (activity == null || c3563ag == null || !c3563ag.m8596as() || C3616e.m9050m() < 21) {
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(0);
        if (!c3563ag.m8597at() || C3616e.m9050m() < 23) {
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(BmLocated.HALF_RIGHT_TOP);
    }

    /* renamed from: a */
    public static void m9129a(Activity activity, C3563ag c3563ag) {
        if (c3563ag != null) {
            if (c3563ag.m8588am()) {
                activity.overridePendingTransition(c3563ag.m8591ao(), c3563ag.m8593ap());
                return;
            }
            if (c3563ag.m8578ah()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_out"));
                return;
            }
            if (c3563ag.m8582aj()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_right_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_left_out"));
                return;
            }
            if (c3563ag.m8580ai()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_out"));
            } else if (c3563ag.m8584ak()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_zoom_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_zoom_out"));
            } else if (c3563ag.m8586al()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_fade_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_fade_out"));
            }
        }
    }

    /* renamed from: b */
    public static void m9138b(Context context, View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, 30);
        layoutParams.leftMargin = iDipToPx;
        layoutParams.rightMargin = iDipToPx;
        view.setLayoutParams(layoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m9130a(Activity activity, boolean z11, boolean z12) {
        int i11;
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i11 = 1;
        } else if (rotation == 1) {
            i11 = 0;
        } else if (rotation == 2) {
            i11 = 9;
        } else if (rotation == 3) {
            i11 = 8;
        }
        if (!z11 || z12) {
            if (!z12 || z11 || i11 == 1 || i11 == 9) {
                f6790a = i11;
            } else {
                f6790a = 1;
            }
        } else if (i11 != 0 && i11 != 8) {
            f6790a = 0;
        }
        activity.setRequestedOrientation(f6790a);
    }

    /* renamed from: a */
    public static void m9131a(Context context, int i11, int i12, int i13, int i14, int i15, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        if (i12 == -1) {
            marginLayoutParams.leftMargin = iDipToPx2;
        } else {
            marginLayoutParams.rightMargin = iDipToPx3;
        }
        if (i13 != -1) {
            marginLayoutParams.topMargin = iDipToPx;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        layoutParams2.addRule(i12 == -1 ? 9 : 11);
        layoutParams2.addRule(i13 == -1 ? 15 : 10);
        if (i14 != -1) {
            layoutParams2.width = cn.fly.tools.utils.ResHelper.dipToPx(context, i14);
        }
        if (i15 != -1) {
            layoutParams2.height = cn.fly.tools.utils.ResHelper.dipToPx(context, i15);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m9132a(Context context, View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, 30);
        layoutParams.leftMargin = iDipToPx;
        layoutParams.rightMargin = iDipToPx;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m9133a(Context context, View view, int i11, int i12, int i13, int i14) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i14);
        if (i11 != -1) {
            layoutParams2.leftMargin = iDipToPx;
        }
        if (i12 != -1) {
            layoutParams2.rightMargin = iDipToPx2;
        }
        if (i13 != -1) {
            layoutParams2.topMargin = iDipToPx3;
        }
        if (i14 != -1) {
            layoutParams2.bottomMargin = iDipToPx4;
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m9134a(Context context, View view, int i11, int i12, int i13, int i14, int i15, int i16, boolean z11) {
        int i17;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i14);
        if (i11 != -1) {
            marginLayoutParams.leftMargin = iDipToPx;
        }
        if (i12 != -1) {
            marginLayoutParams.rightMargin = iDipToPx2;
        }
        if (i13 != -1) {
            marginLayoutParams.topMargin = iDipToPx3;
        }
        if (i14 != -1) {
            marginLayoutParams.bottomMargin = iDipToPx4;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        if (z11) {
            layoutParams2.addRule(11);
        } else {
            if (i12 != -1 || i11 != -1) {
                i17 = i11 != -1 ? 9 : 14;
                layoutParams2.addRule(11);
            }
            layoutParams2.addRule(i17);
        }
        layoutParams2.addRule(i14 != -1 ? 12 : 10);
        if (i15 != -1) {
            layoutParams2.width = cn.fly.tools.utils.ResHelper.dipToPx(context, i15);
        } else {
            layoutParams2.width = i15;
        }
        if (i16 != -1) {
            layoutParams2.height = cn.fly.tools.utils.ResHelper.dipToPx(context, i16);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m9135a(Context context, View view, int i11, int i12, int i13, int i14, boolean z11) {
        int i15;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i14);
        if (i11 != -1) {
            marginLayoutParams.leftMargin = iDipToPx;
        }
        if (i12 != -1) {
            marginLayoutParams.rightMargin = iDipToPx2;
        }
        if (i13 != -1) {
            marginLayoutParams.topMargin = iDipToPx3;
        }
        if (i14 != -1) {
            marginLayoutParams.bottomMargin = iDipToPx4;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        if (z11) {
            layoutParams2.addRule(11);
        } else {
            if (i12 != -1 || i11 != -1) {
                i15 = i11 != -1 ? 9 : 14;
                layoutParams2.addRule(11);
            }
            layoutParams2.addRule(i15);
        }
        layoutParams2.addRule(i14 != -1 ? 12 : 10);
        view.setLayoutParams(layoutParams2);
    }
}
