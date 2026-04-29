package cn.fly.verify.util;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import cn.fly.verify.C3041aa;
import cn.fly.verify.C3047ag;
import cn.fly.verify.C3067i;
import cn.fly.verify.datatype.LandUiSettings;
import cn.fly.verify.datatype.UiSettings;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* renamed from: cn.fly.verify.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3110o {

    /* renamed from: a */
    public static int f5083a;

    /* renamed from: a */
    public static C3047ag m5836a(int i9) {
        return i9 == 1 ? C3041aa.m5087a().m5094b(C3067i.m5558a().m5570c()) : C3041aa.m5087a().m5091a(C3067i.m5558a().m5572d());
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: b */
    public static void m5845b(Activity activity) {
        if (activity != null && C3067i.m5558a().m5582k()) {
            UiSettings uiSettingsM5570c = C3067i.m5558a().m5570c();
            LandUiSettings landUiSettingsM5572d = C3067i.m5558a().m5572d();
            if (uiSettingsM5570c == null && landUiSettingsM5572d == null) {
                activity.setRequestedOrientation(3);
                return;
            }
            if (C3100e.m5759m() == 26) {
                activity.setRequestedOrientation(3);
                return;
            }
            if (uiSettingsM5570c != null && landUiSettingsM5572d != null) {
                m5839a(activity, true, true);
            } else if (landUiSettingsM5572d != null) {
                m5839a(activity, true, false);
            } else {
                m5839a(activity, false, true);
            }
        }
    }

    /* renamed from: a */
    public static void m5837a(Activity activity) {
        if (activity != null && C3100e.m5759m() >= 28) {
            WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            activity.getWindow().setAttributes(attributes);
        }
    }

    /* renamed from: b */
    public static void m5846b(Activity activity, C3047ag c3047ag) {
        if (activity == null || c3047ag == null || !c3047ag.m5305as() || C3100e.m5759m() < 21) {
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(1280);
        activity.getWindow().clearFlags(67108864);
        activity.getWindow().addFlags(Integer.MIN_VALUE);
        activity.getWindow().setStatusBarColor(0);
        if (!c3047ag.m5306at() || C3100e.m5759m() < 23) {
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(BmLocated.HALF_RIGHT_TOP);
    }

    /* renamed from: a */
    public static void m5838a(Activity activity, C3047ag c3047ag) {
        if (c3047ag != null) {
            if (c3047ag.m5297am()) {
                activity.overridePendingTransition(c3047ag.m5300ao(), c3047ag.m5302ap());
                return;
            }
            if (c3047ag.m5287ah()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_out"));
                return;
            }
            if (c3047ag.m5291aj()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_right_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_left_out"));
                return;
            }
            if (c3047ag.m5289ai()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_translate_bottom_out"));
            } else if (c3047ag.m5293ak()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_zoom_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_zoom_out"));
            } else if (c3047ag.m5295al()) {
                activity.overridePendingTransition(cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_fade_in"), cn.fly.tools.utils.ResHelper.getAnimRes(activity, "fly_verify_fade_out"));
            }
        }
    }

    /* renamed from: b */
    public static void m5847b(Context context, View view) {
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
    private static void m5839a(Activity activity, boolean z9, boolean z10) {
        int i9;
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation == 0) {
            i9 = 1;
        } else if (rotation == 1) {
            i9 = 0;
        } else if (rotation == 2) {
            i9 = 9;
        } else if (rotation == 3) {
            i9 = 8;
        }
        if (!z9 || z10) {
            if (!z10 || z9 || i9 == 1 || i9 == 9) {
                f5083a = i9;
            } else {
                f5083a = 1;
            }
        } else if (i9 != 0 && i9 != 8) {
            f5083a = 0;
        }
        activity.setRequestedOrientation(f5083a);
    }

    /* renamed from: a */
    public static void m5840a(Context context, int i9, int i10, int i11, int i12, int i13, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i9);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i10);
        if (i10 == -1) {
            marginLayoutParams.leftMargin = iDipToPx2;
        } else {
            marginLayoutParams.rightMargin = iDipToPx3;
        }
        if (i11 != -1) {
            marginLayoutParams.topMargin = iDipToPx;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        layoutParams2.addRule(i10 == -1 ? 9 : 11);
        layoutParams2.addRule(i11 == -1 ? 15 : 10);
        if (i12 != -1) {
            layoutParams2.width = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        }
        if (i13 != -1) {
            layoutParams2.height = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m5841a(Context context, View view) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, 30);
        layoutParams.leftMargin = iDipToPx;
        layoutParams.rightMargin = iDipToPx;
        view.setLayoutParams(layoutParams);
    }

    /* renamed from: a */
    public static void m5842a(Context context, View view, int i9, int i10, int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i9);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i10);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        if (i9 != -1) {
            layoutParams2.leftMargin = iDipToPx;
        }
        if (i10 != -1) {
            layoutParams2.rightMargin = iDipToPx2;
        }
        if (i11 != -1) {
            layoutParams2.topMargin = iDipToPx3;
        }
        if (i12 != -1) {
            layoutParams2.bottomMargin = iDipToPx4;
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m5843a(Context context, View view, int i9, int i10, int i11, int i12, int i13, int i14, boolean z9) {
        int i15;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i9);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i10);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        if (i9 != -1) {
            marginLayoutParams.leftMargin = iDipToPx;
        }
        if (i10 != -1) {
            marginLayoutParams.rightMargin = iDipToPx2;
        }
        if (i11 != -1) {
            marginLayoutParams.topMargin = iDipToPx3;
        }
        if (i12 != -1) {
            marginLayoutParams.bottomMargin = iDipToPx4;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        if (z9) {
            layoutParams2.addRule(11);
        } else {
            if (i10 != -1 || i9 != -1) {
                i15 = i9 != -1 ? 9 : 14;
                layoutParams2.addRule(11);
            }
            layoutParams2.addRule(i15);
        }
        layoutParams2.addRule(i12 != -1 ? 12 : 10);
        if (i13 != -1) {
            layoutParams2.width = cn.fly.tools.utils.ResHelper.dipToPx(context, i13);
        } else {
            layoutParams2.width = i13;
        }
        if (i14 != -1) {
            layoutParams2.height = cn.fly.tools.utils.ResHelper.dipToPx(context, i14);
        }
        view.setLayoutParams(layoutParams2);
    }

    /* renamed from: a */
    public static void m5844a(Context context, View view, int i9, int i10, int i11, int i12, boolean z9) {
        int i13;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        int iDipToPx = cn.fly.tools.utils.ResHelper.dipToPx(context, i9);
        int iDipToPx2 = cn.fly.tools.utils.ResHelper.dipToPx(context, i10);
        int iDipToPx3 = cn.fly.tools.utils.ResHelper.dipToPx(context, i11);
        int iDipToPx4 = cn.fly.tools.utils.ResHelper.dipToPx(context, i12);
        if (i9 != -1) {
            marginLayoutParams.leftMargin = iDipToPx;
        }
        if (i10 != -1) {
            marginLayoutParams.rightMargin = iDipToPx2;
        }
        if (i11 != -1) {
            marginLayoutParams.topMargin = iDipToPx3;
        }
        if (i12 != -1) {
            marginLayoutParams.bottomMargin = iDipToPx4;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(marginLayoutParams);
        if (z9) {
            layoutParams2.addRule(11);
        } else {
            if (i10 != -1 || i9 != -1) {
                i13 = i9 != -1 ? 9 : 14;
                layoutParams2.addRule(11);
            }
            layoutParams2.addRule(i13);
        }
        layoutParams2.addRule(i12 != -1 ? 12 : 10);
        view.setLayoutParams(layoutParams2);
    }
}
