package p509d9;

import android.content.Context;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.window.layout.C2589d;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowMetrics;
import com.chaoxing.android.app.WindowHeightSizeClass;
import com.chaoxing.android.app.WindowWidthSizeClass;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: d9.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C32466b {
    /* renamed from: a */
    public static C32468d m132280a(int widthDp, int heightDp) {
        return new C32468d(widthDp >= 840 ? WindowWidthSizeClass.EXPANDED : widthDp >= 600 ? WindowWidthSizeClass.MEDIUM : WindowWidthSizeClass.COMPACT, heightDp >= 900 ? WindowHeightSizeClass.EXPANDED : heightDp >= 480 ? WindowHeightSizeClass.MEDIUM : WindowHeightSizeClass.COMPACT);
    }

    /* renamed from: b */
    public static int m132281b(@NonNull Context context) {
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
            return 180;
        }
        return rotation == 3 ? 270 : 0;
    }

    /* renamed from: c */
    public static boolean m132282c(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.VERTICAL) {
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m132283d(@NonNull Context context) {
        int iM132281b = m132281b(context);
        if (iM132281b != 90 && iM132281b != 270) {
            return false;
        }
        return true;
    }

    /* renamed from: e */
    public static boolean m132284e(@NonNull Context context) {
        int iHeight;
        int iWidth;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetricsComputeMaximumWindowMetrics = C2589d.m2331c().computeMaximumWindowMetrics(context);
            iWidth = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().width() / context.getResources().getDisplayMetrics().density);
            iHeight = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().height() / context.getResources().getDisplayMetrics().density);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                float f11 = displayMetrics.widthPixels;
                float f12 = displayMetrics.density;
                int i11 = (int) (displayMetrics.heightPixels / f12);
                iWidth = (int) (f11 / f12);
                iHeight = i11;
            } else {
                iHeight = 0;
                iWidth = 0;
            }
        }
        C32468d c32468dM132280a = m132280a(iWidth, iHeight);
        if (!c32468dM132280a.f125554a.isAtLeast(WindowWidthSizeClass.MEDIUM) || !c32468dM132280a.f125555b.isAtLeast(WindowHeightSizeClass.MEDIUM)) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public static boolean m132285f(@NonNull Context context) {
        int iHeight;
        int iWidth;
        WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics windowMetricsComputeMaximumWindowMetrics = C2589d.m2331c().computeMaximumWindowMetrics(context);
            iWidth = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().width() / context.getResources().getDisplayMetrics().density);
            iHeight = (int) (windowMetricsComputeMaximumWindowMetrics.getBounds().height() / context.getResources().getDisplayMetrics().density);
        } else {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                float f11 = displayMetrics.widthPixels;
                float f12 = displayMetrics.density;
                int i11 = (int) (displayMetrics.heightPixels / f12);
                iWidth = (int) (f11 / f12);
                iHeight = i11;
            } else {
                iHeight = 0;
                iWidth = 0;
            }
        }
        C32468d c32468dM132280a = m132280a(iWidth, iHeight);
        if (iWidth > iHeight) {
            if (!c32468dM132280a.f125554a.isAtLeast(WindowWidthSizeClass.EXPANDED) || !c32468dM132280a.f125555b.isAtLeast(WindowHeightSizeClass.MEDIUM)) {
                return false;
            }
            return true;
        }
        if (!c32468dM132280a.f125554a.isAtLeast(WindowWidthSizeClass.MEDIUM) || !c32468dM132280a.f125555b.isAtLeast(WindowHeightSizeClass.EXPANDED)) {
            return false;
        }
        return true;
    }

    /* renamed from: g */
    public static boolean m132286g(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.FLAT && foldFeature.isSeparating()) {
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public static boolean m132287h(@NonNull FoldingFeature foldFeature) {
        if (foldFeature.getState() == FoldingFeature.State.HALF_OPENED && foldFeature.getOrientation() == FoldingFeature.Orientation.HORIZONTAL) {
            return true;
        }
        return false;
    }
}
