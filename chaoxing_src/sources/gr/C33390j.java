package gr;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.reader.C23502R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33390j {
    /* renamed from: a */
    public static void m135309a(Activity activity, boolean showStatusBar, int orientation) {
        int i11;
        Window window = activity.getWindow();
        View decorView = window.getDecorView();
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 23) {
            if (i12 >= 28) {
                WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
                int i13 = 1;
                if (orientation != 1) {
                    i13 = 0;
                }
                attributes.layoutInDisplayCutoutMode = i13;
                window.setAttributes(attributes);
            }
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            if (C8104e.m30969l().m30986t()) {
                window.setStatusBarColor(activity.getResources().getColor(C23502R.color.lib_reader_color_eyes_protect_color));
            } else {
                window.setStatusBarColor(0);
            }
            if (!showStatusBar) {
                i11 = 14086;
            } else {
                i11 = 14082;
            }
            decorView.setSystemUiVisibility(i11);
            return;
        }
        WindowManager.LayoutParams attributes2 = window.getAttributes();
        attributes2.flags |= 1024;
        window.setAttributes(attributes2);
    }
}
