package cn.fly.verify.p088ui.component;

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
import cn.fly.tools.utils.C3479DH;
import cn.fly.tools.utils.ResHelper;
import cn.fly.verify.C3634v;
import cn.fly.verify.util.C3616e;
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

    public static PopupDialog create(Context context, int i11, int i12, int i13, View.OnClickListener onClickListener, int i14, View.OnClickListener onClickListener2, boolean z11, boolean z12, boolean z13) {
        return create(context, i11, i12, i13, onClickListener, i14, onClickListener2, z11, z12, z13, null);
    }

    public void setDialogButton(int i11, CharSequence charSequence, final View.OnClickListener onClickListener) {
        if (charSequence == null || "".equals(charSequence)) {
            if (i11 == -2) {
                TextView textView = this.cancel;
                if (textView != null) {
                    textView.setVisibility(8);
                    return;
                }
                return;
            }
            if (i11 != -1) {
                C3634v.m9147a("Button can not be found. whichButton=" + i11);
                return;
            }
            TextView textView2 = this.confirm;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        if (i11 == -2) {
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
        if (i11 != -1) {
            C3634v.m9147a("Button can not be found. whichButton=" + i11);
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

    public PopupDialog(Context context, boolean z11, boolean z12) {
        super(context, ResHelper.getStyleRes(context, "Dialog_Common"));
        this.context = context;
        this.width = (int) (getScreenWidth(context) * 0.7d);
        setCancelable(z11);
        setCanceledOnTouchOutside(z12);
        this.view = LayoutInflater.from(this.context).inflate(ResHelper.getLayoutRes(context, "fly_verify_popup_dialog"), (ViewGroup) null);
        initView();
    }

    public static PopupDialog create(Context context, int i11, int i12, int i13, View.OnClickListener onClickListener, int i14, View.OnClickListener onClickListener2, boolean z11, boolean z12, boolean z13, DialogInterface.OnDismissListener onDismissListener) throws Resources.NotFoundException {
        String string;
        String string2;
        String string3;
        PopupDialog popupDialog = new PopupDialog(context, z11, z12);
        if (onDismissListener != null) {
            popupDialog.setOnDismissListener(onDismissListener);
        }
        String string4 = null;
        if (i11 > 0) {
            try {
                string = context.getResources().getString(i11);
            } catch (Resources.NotFoundException e11) {
                C3634v.m9149a(e11, "Resource not found. resId=" + i11);
            }
        } else {
            string = null;
        }
        popupDialog.setDialogTitle(string, z13);
        if (i12 > 0) {
            try {
                string2 = context.getResources().getString(i12);
            } catch (Resources.NotFoundException e12) {
                C3634v.m9149a(e12, "Resource not found. resId=" + i12);
            }
        } else {
            string2 = null;
        }
        popupDialog.setDialogMessage(string2);
        if (i13 > 0) {
            try {
                string3 = context.getResources().getString(i13);
            } catch (Resources.NotFoundException e13) {
                e = e13;
                string3 = null;
                C3634v.m9149a(e, "Resource not found.");
                popupDialog.setDialogButton(string3, onClickListener, string4, onClickListener2);
                return popupDialog;
            }
        } else {
            string3 = null;
        }
        if (i14 > 0) {
            try {
                string4 = context.getResources().getString(i14);
            } catch (Resources.NotFoundException e14) {
                e = e14;
                C3634v.m9149a(e, "Resource not found.");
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
            windowManager = (WindowManager) C3479DH.SyncMtd.getSystemServiceSafe("window");
        } catch (Throwable th2) {
            C3634v.m9149a(th2, "get SCreenSize Exception");
            windowManager = null;
        }
        if (windowManager == null) {
            return new int[]{0, 0};
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (C3616e.m9050m() < 13) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            return new int[]{displayMetrics.widthPixels, displayMetrics.heightPixels};
        }
        try {
            Point point = new Point();
            C3479DH.SyncMtd.invokeInstanceMethod(defaultDisplay, "getRealSize", new Object[]{point}, new Class[]{Point.class});
            return new int[]{point.x, point.y};
        } catch (Throwable th3) {
            C3634v.m9149a(th3, "get SCreenSize Exception");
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

    public void setCancel(int i11) {
        this.cancel.setText(this.context.getResources().getString(i11));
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

    public void setDialogTitle(CharSequence charSequence, boolean z11) {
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
        if (!z11 || (imageView = this.close) == null) {
            return;
        }
        imageView.setVisibility(0);
    }

    public static PopupDialog create(Context context, String str, String str2, String str3, View.OnClickListener onClickListener, String str4, View.OnClickListener onClickListener2, boolean z11, boolean z12, boolean z13) {
        PopupDialog popupDialog = new PopupDialog(context, z11, z12);
        popupDialog.setDialogTitle(str, z13);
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
