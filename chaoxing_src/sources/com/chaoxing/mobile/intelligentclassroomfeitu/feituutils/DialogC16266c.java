package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC16266c extends Dialog {

    /* renamed from: a */
    public View f58203a;

    /* renamed from: b */
    public TextView f58204b;

    /* renamed from: c */
    public ProgressBar f58205c;

    /* renamed from: d */
    public int f58206d;

    public DialogC16266c(Context context) {
        this(context, C8207R.style.dialogTheme);
        this.f58206d = 0;
    }

    /* renamed from: a */
    public final void m62931a(View view) {
        this.f58204b = (TextView) view.findViewById(C8207R.id.loading_content);
        this.f58205c = (ProgressBar) view.findViewById(C8207R.id.loading_progress);
    }

    /* renamed from: c */
    public void m62933c(int resId) {
        if (this.f58204b == null) {
            this.f58204b = (TextView) this.f58203a.findViewById(C8207R.id.loading_content);
        }
        this.f58204b.setText(resId);
    }

    /* renamed from: d */
    public void m62934d(String str) {
        if (this.f58204b == null) {
            this.f58204b = (TextView) this.f58203a.findViewById(C8207R.id.loading_content);
        }
        this.f58204b.setText(str);
    }

    /* renamed from: e */
    public final void m62935e() throws Resources.NotFoundException {
        TextView textView = this.f58204b;
        if (textView == null || this.f58205c == null || textView.getText() == null) {
            return;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        int iMeasureText = (int) this.f58204b.getPaint().measureText(this.f58204b.getText().toString());
        if (iMeasureText < this.f58205c.getMeasuredWidth()) {
            iMeasureText = this.f58205c.getMeasuredWidth();
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(C8207R.dimen.dp_50);
        if (iMeasureText < dimensionPixelSize) {
            iMeasureText = dimensionPixelSize;
        }
        attributes.width = iMeasureText;
        getWindow().setAttributes(attributes);
    }

    public DialogC16266c(Context context, int theme) {
        super(context, theme);
        this.f58203a = View.inflate(context, C8207R.layout.feitu_loading_dialog, null);
        setCanceledOnTouchOutside(false);
    }

    /* renamed from: b */
    public void m62932b(float f11) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.alpha = f11;
        getWindow().setAttributes(attributes);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(this.f58203a, new LinearLayout.LayoutParams(-2, -2));
        m62931a(this.f58203a);
    }

    @Override // android.app.Dialog
    public void show() throws Resources.NotFoundException {
        super.show();
        m62935e();
    }
}
