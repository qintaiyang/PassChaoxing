package cn.fly.verify.p055ui.component;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3118v;
import cn.fly.verify.util.C3100e;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CommonProgressDialog extends Dialog {
    private static CommonProgressDialog dialog;
    private Context context;
    private WindowManager windowManager;

    public CommonProgressDialog(Context context) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
    }

    public static void dismissProgressDialog() {
        try {
            CommonProgressDialog commonProgressDialog = dialog;
            if (commonProgressDialog != null && commonProgressDialog.isShowing()) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException | Exception unused) {
        } finally {
            dialog = null;
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i9, KeyEvent keyEvent) {
        if (i9 == 4) {
            dismissProgressDialog();
        }
        return super.onKeyDown(i9, keyEvent);
    }

    public CommonProgressDialog(Context context, int i9) {
        super(context, i9);
        this.context = context;
    }

    private int getDeviceWidth(Context context) {
        if (this.windowManager == null) {
            this.windowManager = (WindowManager) C2963DH.SyncMtd.getSystemServiceSafe("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return context.getResources().getConfiguration().orientation == 1 ? displayMetrics.widthPixels : displayMetrics.heightPixels;
    }

    public static void showProgressDialog(Context context) {
        dismissProgressDialog();
        try {
            Activity activity = (Activity) context;
            if (C3100e.m5759m() >= 17 && (activity == null || activity.isFinishing() || activity.isDestroyed())) {
                C3118v.m5856a("activity is not running");
                return;
            }
            CommonProgressDialog commonProgressDialog = new CommonProgressDialog(context);
            dialog = commonProgressDialog;
            commonProgressDialog.show();
        } catch (Throwable th) {
            C3118v.m5858a(th, "context should not be application: " + th.getMessage());
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        int deviceWidth = (int) (getDeviceWidth(this.context) * 0.2d);
        setContentView(getLayoutInflater().inflate(ResHelper.getLayoutRes(this.context, "fly_verify_common_progress_dialog"), (ViewGroup) null), new RelativeLayout.LayoutParams(deviceWidth, deviceWidth));
    }
}
