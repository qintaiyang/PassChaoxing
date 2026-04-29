package yt;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.WindowManager;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.fragment.app.FragmentActivity;
import java.io.File;
import java.util.Formatter;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41763a {
    /* renamed from: a */
    public static boolean m168875a(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()) ? false : true;
    }

    /* renamed from: e */
    public static Activity m168879e(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return m168892r(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return m168892r(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: f */
    public static AppCompatActivity m168880f(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof AppCompatActivity) {
            return (AppCompatActivity) context;
        }
        if (context instanceof ContextThemeWrapper) {
            return m168880f(((ContextThemeWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: o */
    public static boolean m168889o(Context context) {
        if (context != null) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo networkInfo = connectivityManager.getNetworkInfo(0);
            NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(1);
            if ((networkInfo == null || !networkInfo.isConnectedOrConnecting()) && (networkInfo2 == null || !networkInfo2.isConnectedOrConnecting())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: r */
    public static Activity m168892r(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof TintContextWrapper) {
            return m168892r(((TintContextWrapper) context).getBaseContext());
        }
        if (context instanceof ContextWrapper) {
            return m168892r(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* renamed from: b */
    public static void m168876b(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return;
            }
            for (String str : file.list()) {
                m168876b(filePath + File.separator + str);
            }
            file.delete();
        }
    }

    /* renamed from: d */
    public static int m168878d(Activity activity) {
        TypedValue typedValue = new TypedValue();
        if (activity.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* renamed from: h */
    public static int m168882h(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    /* renamed from: i */
    public static int m168883i(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    /* renamed from: k */
    public static String m168885k(long speed) {
        if (speed >= 0 && speed < 1024) {
            return speed + " KB/s";
        }
        if (speed >= 1024 && speed < 1048576) {
            return Long.toString(speed / 1024) + " KB/s";
        }
        if (speed < 1048576 || speed >= 1073741824) {
            return "";
        }
        return Long.toString(speed / 1048576) + " MB/s";
    }

    /* renamed from: l */
    public static void m168886l(Context context) {
        ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(2562);
    }

    /* renamed from: m */
    public static void m168887m(Context context, boolean actionBar, boolean statusBar) {
        AppCompatActivity appCompatActivityM168880f;
        ActionBar supportActionBar;
        if (actionBar && (appCompatActivityM168880f = m168880f(context)) != null && (supportActionBar = appCompatActivityM168880f.getSupportActionBar()) != null) {
            supportActionBar.setShowHideAnimationEnabled(false);
            supportActionBar.hide();
        }
        if (statusBar) {
            if (context instanceof FragmentActivity) {
                ((FragmentActivity) context).getWindow().setFlags(1024, 1024);
            } else {
                m168880f(context).getWindow().setFlags(1024, 1024);
            }
        }
    }

    /* renamed from: n */
    public static boolean m168888n(Context context) {
        if (context == null) {
            return true;
        }
        if (context instanceof Activity) {
            return ((Activity) context).isFinishing();
        }
        if (context instanceof TintContextWrapper) {
            return m168892r(((TintContextWrapper) context).getBaseContext()).isFinishing();
        }
        if (context instanceof ContextWrapper) {
            return m168892r(((ContextWrapper) context).getBaseContext()).isFinishing();
        }
        return false;
    }

    /* renamed from: p */
    public static boolean m168890p(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getNetworkInfo(1);
        return networkInfo != null && networkInfo.isConnected();
    }

    /* renamed from: s */
    public static void m168893s(Context context, int systemUiVisibility) {
        ((Activity) context).getWindow().getDecorView().setSystemUiVisibility(systemUiVisibility);
    }

    /* renamed from: t */
    public static void m168894t(Context context, boolean actionBar, boolean statusBar) {
        AppCompatActivity appCompatActivityM168880f;
        ActionBar supportActionBar;
        if (actionBar && (appCompatActivityM168880f = m168880f(context)) != null && (supportActionBar = appCompatActivityM168880f.getSupportActionBar()) != null) {
            supportActionBar.setShowHideAnimationEnabled(false);
            supportActionBar.show();
        }
        if (statusBar) {
            if (context instanceof FragmentActivity) {
                ((FragmentActivity) context).getWindow().clearFlags(1024);
            } else {
                m168880f(context).getWindow().clearFlags(1024);
            }
        }
    }

    /* renamed from: u */
    public static String m168895u(int timeMs) {
        if (timeMs <= 0 || timeMs >= 86400000) {
            return "00:00";
        }
        int i11 = timeMs / 1000;
        int i12 = i11 % 60;
        int i13 = (i11 / 60) % 60;
        int i14 = i11 / 3600;
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return i14 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i14), Integer.valueOf(i13), Integer.valueOf(i12)).toString() : formatter.format("%02d:%02d", Integer.valueOf(i13), Integer.valueOf(i12)).toString();
    }

    /* renamed from: c */
    public static int m168877c(Context context, float dipValue) {
        return (int) ((dipValue * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    /* renamed from: g */
    public static boolean m168881g(Activity context) {
        if (context.getWindowManager().getDefaultDisplay().getRotation() == 1 || context.getWindowManager().getDefaultDisplay().getRotation() == 3) {
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public static int m168884j(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* renamed from: q */
    public static int m168891q(Context context, float pxValue) {
        return (int) ((pxValue / context.getResources().getDisplayMetrics().density) + 0.5f);
    }
}
