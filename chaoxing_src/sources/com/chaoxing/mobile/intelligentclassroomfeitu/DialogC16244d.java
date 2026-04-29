package com.chaoxing.mobile.intelligentclassroomfeitu;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC16244d extends Dialog {

    /* renamed from: a */
    public ProgressBar f58142a;

    /* renamed from: b */
    public ImageView f58143b;

    /* renamed from: c */
    public TextView f58144c;

    /* renamed from: d */
    public a f58145d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.d$a */
    public interface a {
        void onClose();
    }

    /* renamed from: b */
    public final void m62862b() {
        Button button = (Button) findViewById(C8207R.id.close);
        this.f58142a = (ProgressBar) findViewById(C8207R.id.connect_progress);
        this.f58143b = (ImageView) findViewById(C8207R.id.img_status);
        this.f58144c = (TextView) findViewById(C8207R.id.tip_status);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroomfeitu.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC16244d.m62861a(this.f58075a, view);
            }
        });
    }

    /* renamed from: c */
    public void m62863c(int visibility) {
        this.f58142a.setVisibility(visibility);
    }

    /* renamed from: d */
    public void m62864d(@StringRes int resId) {
        this.f58144c.setText(resId);
    }

    /* renamed from: e */
    public void m62865e(@DrawableRes int resId) {
        this.f58143b.setBackground(getContext().getResources().getDrawable(resId));
    }

    /* renamed from: f */
    public void m62866f(int visibility) {
        this.f58143b.setVisibility(visibility);
    }

    /* renamed from: g */
    public void m62867g(a onContentScreenConnectListener) {
        this.f58145d = onContentScreenConnectListener;
    }

    public DialogC16244d(@NonNull Context context) {
        super(context);
        setCancelable(false);
        setContentView(C8207R.layout.dialog_content_screen_connect);
        m62862b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62861a(DialogC16244d dialogC16244d, View view) {
        dialogC16244d.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC16244d.dismiss();
        a aVar = dialogC16244d.f58145d;
        if (aVar != null) {
            aVar.onClose();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
