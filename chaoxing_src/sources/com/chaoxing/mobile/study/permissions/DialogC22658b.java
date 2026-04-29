package com.chaoxing.mobile.study.permissions;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.permissions.CPermissions;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.study.permissions.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class DialogC22658b extends Dialog implements View.OnClickListener, DialogInterface.OnDismissListener {

    /* renamed from: a */
    public Context f83711a;

    /* renamed from: b */
    public a f83712b;

    /* renamed from: c */
    public LinearLayout f83713c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.permissions.b$a */
    public interface a {
        /* renamed from: a */
        void mo90723a();

        void onDismiss();
    }

    public DialogC22658b(@NonNull Context context) {
        super(context, C8207R.style.cx_cpermission_prompt);
        this.f83711a = context;
        m90727c();
    }

    /* renamed from: d */
    public final void m90728d(List<CPermissions.Permission> permissions) {
        int i11 = 0;
        while (i11 < permissions.size()) {
            CPermissions.Permission permission = permissions.get(i11);
            TextView textView = new TextView(this.f83711a);
            textView.setTextSize(1, 13.0f);
            textView.setTextColor(Color.parseColor("#333333"));
            textView.setLineSpacing(C6514d.m23592a(this.f83711a, 2.0f), 1.0f);
            textView.setText(m90726b(permission));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = i11 == 0 ? 0 : (int) C6514d.m23592a(this.f83711a, 12.0f);
            this.f83713c.addView(textView, layoutParams);
            i11++;
        }
    }

    /* renamed from: a */
    public final GradientDrawable m90725a() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#FFFFFF"));
        gradientDrawable.setCornerRadius(C6514d.m23592a(this.f83711a, 13.0f));
        return gradientDrawable;
    }

    /* renamed from: b */
    public final SpannableStringBuilder m90726b(CPermissions.Permission permission) {
        String string = this.f83711a.getString(permission.resId);
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder().append((CharSequence) string).append((CharSequence) this.f83711a.getString(permission.descResId));
        spannableStringBuilderAppend.setSpan(new StyleSpan(1), 0, string.length(), 17);
        return spannableStringBuilderAppend;
    }

    /* renamed from: c */
    public final void m90727c() {
        super.setContentView(C8207R.layout.dialog_global_cpermissions_prompt);
        ((LinearLayout) findViewById(C8207R.id.ll_container)).setBackground(m90725a());
        findViewById(C8207R.id.bt_ok).setOnClickListener(this);
        this.f83713c = (LinearLayout) findViewById(C8207R.id.ll_content);
        setCancelable(false);
        setOnDismissListener(this);
    }

    /* renamed from: e */
    public void m90729e(a callback) {
        this.f83712b = callback;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        a aVar = this.f83712b;
        if (aVar != null) {
            aVar.onDismiss();
        }
        this.f83712b = null;
    }

    /* renamed from: f */
    public void m90730f(List<CPermissions.Permission> permissions) {
        m90728d(permissions);
        show();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        a aVar;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.bt_ok && (aVar = this.f83712b) != null) {
            aVar.mo90723a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    public DialogC22658b(@NonNull Context context, boolean cancelable, @Nullable DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.f83711a = context;
        m90727c();
    }
}
