package cn.fly.verify.p088ui.component;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3616e;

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
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (i11 == 4) {
            dismissProgressDialog();
        }
        return super.onKeyDown(i11, keyEvent);
    }

    public CommonProgressDialog(Context context, int i11) {
        super(context, i11);
        this.context = context;
    }

    private int getDeviceWidth(Context context) {
        if (this.windowManager == null) {
            this.windowManager = (WindowManager) C3479DH.SyncMtd.getSystemServiceSafe("window");
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        this.windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return context.getResources().getConfiguration().orientation == 1 ? displayMetrics.widthPixels : displayMetrics.heightPixels;
    }

    public static void showProgressDialog(Context context) {
        dismissProgressDialog();
        try {
            Activity activity = (Activity) context;
            if (C3616e.m9050m() >= 17 && (activity == null || activity.isFinishing() || activity.isDestroyed())) {
                C3634v.m9147a("activity is not running");
                return;
            }
            CommonProgressDialog commonProgressDialog = new CommonProgressDialog(context);
            dialog = commonProgressDialog;
            commonProgressDialog.show();
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "context should not be application: " + th2.getMessage());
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
