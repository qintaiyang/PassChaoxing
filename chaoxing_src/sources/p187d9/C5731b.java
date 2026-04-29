package p187d9;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.window.layout.C2394d;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowMetrics;
import com.chaoxing.aivoiceui.image.camera.InterfaceC5441d;
import com.chaoxing.android.app.WindowHeightSizeClass;
import com.chaoxing.android.app.WindowWidthSizeClass;
import p179d1.InterfaceC5687r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C5731b {
    /* renamed from: a */
    public static C5733d m19262a(int widthDp, int heightDp) {
        return new C5733d(widthDp >= 840 ? WindowWidthSizeClass.EXPANDED : widthDp >= 600 ? WindowWidthSizeClass.MEDIUM : WindowWidthSizeClass.COMPACT, heightDp >= 900 ? WindowHeightSizeClass.EXPANDED : heightDp >= 480 ? WindowHeightSizeClass.MEDIUM : WindowHeightSizeClass.COMPACT);
    }

    /* renamed from: b */
    public static int m19263b(@NonNull Context context) {
        int rotation;
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = context.getDisplay();
            rotation = display != null ? display.getRotation() : 0;
        } else {
            rotation = ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return InterfaceC5687r.f17547g1;
        }
        if (rotation == 3) {
            return InterfaceC5441d.f15850j;
        }
        return 0;
    }

    /* renamed from: c */
    public static boolean m19264c(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.VERTICAL) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m19265d(@NonNull Context context) {
        int iM19263b = m19263b(context);
        if (iM19263b != 90 && iM19263b != 270) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m19266e(@NonNull Context context) {
        int iHeight;
        int iWidth;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetricsComputeMaximumWindowMetrics = C2394d.m1395c().computeMaximumWindowMetrics(context);
            iWidth = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().width() / context.getResources().getDisplayMetrics().density);
            iHeight = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().height() / context.getResources().getDisplayMetrics().density);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                float f10 = displayMetrics.widthPixels;
                float f11 = displayMetrics.density;
                int i9 = (int) (displayMetrics.heightPixels / f11);
                iWidth = (int) (f10 / f11);
                iHeight = i9;
            } else {
                iHeight = 0;
                iWidth = 0;
            }
        }
        C5733d c5733dM19262a = m19262a(iWidth, iHeight);
        if (!c5733dM19262a.f17779a.isAtLeast(WindowWidthSizeClass.MEDIUM) || !c5733dM19262a.f17780b.isAtLeast(WindowHeightSizeClass.MEDIUM)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m19267f(@NonNull Context context) {
        int iHeight;
        int iWidth;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetricsComputeMaximumWindowMetrics = C2394d.m1395c().computeMaximumWindowMetrics(context);
            iWidth = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().width() / context.getResources().getDisplayMetrics().density);
            iHeight = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().height() / context.getResources().getDisplayMetrics().density);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                float f10 = displayMetrics.widthPixels;
                float f11 = displayMetrics.density;
                int i9 = (int) (displayMetrics.heightPixels / f11);
                iWidth = (int) (f10 / f11);
                iHeight = i9;
            } else {
                iHeight = 0;
                iWidth = 0;
            }
        }
        C5733d c5733dM19262a = m19262a(iWidth, iHeight);
        if (iWidth > iHeight) {
            if (!c5733dM19262a.f17779a.isAtLeast(WindowWidthSizeClass.EXPANDED) || !c5733dM19262a.f17780b.isAtLeast(WindowHeightSizeClass.MEDIUM)) {
                return false;
            }
            return true;
        }
        if (!c5733dM19262a.f17779a.isAtLeast(WindowWidthSizeClass.MEDIUM) || !c5733dM19262a.f17780b.isAtLeast(WindowHeightSizeClass.EXPANDED)) {
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m19268g(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.FLAT && foldFeature.isSeparating()) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m19269h(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.HORIZONTAL) {
            return true;
        }
        return false;
    }
}
