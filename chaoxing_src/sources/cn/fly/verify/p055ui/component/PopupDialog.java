package cn.fly.verify.p055ui.component;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cn.fly.tools.utils.C2963DH;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3118v;
import cn.fly.verify.util.C3100e;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PopupDialog extends AlertDialog {
    private static final String TAG = "PopupDialog";
    private LinearLayout bottomLl;
    private TextView cancel;
    private ImageView close;
    private TextView confirm;
    private Context context;
    private TextView msg;
    private TextView title;
    private RelativeLayout topRl;
    private View verticalLine;
    private View view;
    private int width;

    public static PopupDialog create(Context context, int i9, int i10, int i11, View.OnClickListener onClickListener, int i12, View.OnClickListener onClickListener2, boolean z9, boolean z10, boolean z11) {
        return create(context, i9, i10, i11, onClickListener, i12, onClickListener2, z9, z10, z11, null);
    }

    public void setDialogButton(int i9, CharSequence charSequence, final View.OnClickListener onClickListener) {
        if (charSequence == null || "".equals(charSequence)) {
            if (i9 == -2) {
                TextView textView = this.cancel;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            if (i9 != -1) {
                C3118v.m5856a("Button can not be found. whichButton=" + i9);
                return;
            }
            TextView textView2 = this.confirm;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (i9 == -2) {
            TextView textView3 = this.cancel;
            if (textView3 != null) {
                textView3.setText(charSequence);
                this.cancel.setOnClickListener(new View.OnClickListener() { // from class: cn.fly.verify.ui.component.PopupDialog.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        NBSActionInstrumentation.onClickEventEnter(view);
                        View.OnClickListener onClickListener2 = onClickListener;
                        if (onClickListener2 != null) {
                            onClickListener2.onClick(view);
                        }
                        PopupDialog.this.dismiss();
                        NBSActionInstrumentation.onClickEventExit();
                    }
                });
                return;
            }
            return;
        }
        if (i9 != -1) {
            C3118v.m5856a("Button can not be found. whichButton=" + i9);
            return;
        }
        TextView textView4 = this.confirm;
        if (textView4 != null) {
            textView4.setText(charSequence);
            this.confirm.setOnClickListener(new View.OnClickListener() { // from class: cn.fly.verify.ui.component.PopupDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    View.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(view);
                    }
                    PopupDialog.this.dismiss();
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
    }

    public PopupDialog(Context context, boolean z9, boolean z10) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
        this.width = (int) (getScreenWidth(context) * 0.7d);
        setCancelable(z9);
        setCanceledOnTouchOutside(z10);
        this.view = LayoutInflater.from(this.context).inflate(ResHelper.getLayoutRes(context, "fly_verify_popup_dialog"), (ViewGroup) null);
        initView();
    }

    public static PopupDialog create(Context context, int i9, int i10, int i11, View.OnClickListener onClickListener, int i12, View.OnClickListener onClickListener2, boolean z9, boolean z10, boolean z11, DialogInterface.OnDismissListener onDismissListener) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        PopupDialog popupDialog = new PopupDialog(context, z9, z10);
        if (onDismissListener != null) {
            popupDialog.setOnDismissListener(onDismissListener);
        }
        String string4 = null;
        if (i9 > 0) {
            try {
                string = context.getResources().getString(i9);
            } catch (Resources.NotFoundException e10) {
                C3118v.m5858a(e10, "Resource not found. resId=" + i9);
            }
        } else {
            string = null;
        }
        popupDialog.setDialogTitle(string, z11);
        if (i10 > 0) {
            try {
                string2 = context.getResources().getString(i10);
            } catch (Resources.NotFoundException e11) {
                C3118v.m5858a(e11, "Resource not found. resId=" + i10);
            }
        } else {
            string2 = null;
        }
        popupDialog.setDialogMessage(string2);
        if (i11 > 0) {
            try {
                string3 = context.getResources().getString(i11);
            } catch (Resources.NotFoundException e12) {
                e = e12;
                string3 = null;
                C3118v.m5858a(e, "Resource not found.");
                popupDialog.setDialogButton(string3, onClickListener, string4, onClickListener2);
                return popupDialog;
            }
        } else {
            string3 = null;
        }
        if (i12 > 0) {
            try {
                string4 = context.getResources().getString(i12);
            } catch (Resources.NotFoundException e13) {
                e = e13;
                C3118v.m5858a(e, "Resource not found.");
                popupDialog.setDialogButton(string3, onClickListener, string4, onClickListener2);
                return popupDialog;
            }
        }
        popupDialog.setDialogButton(string3, onClickListener, string4, onClickListener2);
        return popupDialog;
    }

    private int[] getScreenSize(Context context) {
        WindowManager windowManager;
        try {
            windowManager = (WindowManager) C2963DH.SyncMtd.getSystemServiceSafe("window");
        } catch (Throwable th) {
            C3118v.m5858a(th, "get SCreenSize Exception");
            windowManager = null;
        }
        if (windowManager == null) {
            return new int[]{0, 0};
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (C3100e.m5759m() < 13) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        }
        try {
            Point point = new Point();
            C2963DH.SyncMtd.invokeInstanceMethod(defaultDisplay, "getRealSize", new Object[]{point}, new Class[]{Point.class});
            return new int[]{point.x, point.y};
        } catch (Throwable th2) {
            C3118v.m5858a(th2, "get SCreenSize Exception");
            return new int[]{0, 0};
        }
    }

    private void initView() {
        this.title = (TextView) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_title_tv"));
        this.close = (ImageView) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_close_iv"));
        TextView textView = (TextView) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_message_tv"));
        this.msg = textView;
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.confirm = (TextView) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_confirm_tv"));
        this.cancel = (TextView) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_cancel_tv"));
        this.bottomLl = (LinearLayout) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_bottom_ll"));
        this.topRl = (RelativeLayout) this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_top_rl"));
        this.verticalLine = this.view.findViewById(ResHelper.getIdRes(this.context, "common_dialog_vertical_line"));
        ImageView imageView = this.close;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: cn.fly.verify.ui.component.PopupDialog.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    PopupDialog.this.dismiss();
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
        }
    }

    public void setCancel(int i9) {
        this.cancel.setText(this.context.getResources().getString(i9));
    }

    public void setDialogButton(String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2) {
        if ((str == null || "".equals(str)) && (str2 == null || "".equals(str2))) {
            LinearLayout linearLayout = this.bottomLl;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (str != null && !"".equals(str) && str2 != null && !"".equals(str2)) {
            setDialogButton(-1, str, onClickListener);
            setDialogButton(-2, str2, onClickListener2);
            return;
        }
        this.verticalLine.setVisibility(8);
        setDialogButton(-1, null, null);
        if (str == null || "".equals(str)) {
            setDialogButton(-2, str2, onClickListener2);
        } else {
            setDialogButton(-2, str, onClickListener);
        }
    }

    public void setDialogMessage(CharSequence charSequence) {
        if (charSequence == null || "".equals(charSequence)) {
            TextView textView = this.msg;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.msg;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
    }

    public void setDialogTitle(CharSequence charSequence, boolean z9) {
        ImageView imageView;
        if (charSequence == null || "".equals(charSequence)) {
            TextView textView = this.title;
            if (textView != null) {
                textView.setVisibility(8);
            }
        } else {
            TextView textView2 = this.title;
            if (textView2 != null) {
                textView2.setText(charSequence);
            }
        }
        if (!z9 || (imageView = this.close) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    public static PopupDialog create(Context context, String str, String str2, String str3, View.OnClickListener onClickListener, String str4, View.OnClickListener onClickListener2, boolean z9, boolean z10, boolean z11) {
        PopupDialog popupDialog = new PopupDialog(context, z9, z10);
        popupDialog.setDialogTitle(str, z11);
        popupDialog.setDialogMessage(str2);
        popupDialog.setDialogButton(str3, onClickListener, str4, onClickListener2);
        return popupDialog;
    }

    private int getScreenHeight(Context context) {
        return getScreenSize(context)[1];
    }

    private int getScreenWidth(Context context) {
        return getScreenSize(context)[0];
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(this.view, new LinearLayout.LayoutParams(this.width, -2, 0.0f));
    }
}
