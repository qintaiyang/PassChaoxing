package com.chaoxing.mobile.intelligentclassroom;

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
/* renamed from: com.chaoxing.mobile.intelligentclassroom.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DialogC16111d extends Dialog {

    /* renamed from: a */
    public ProgressBar f57659a;

    /* renamed from: b */
    public ImageView f57660b;

    /* renamed from: c */
    public TextView f57661c;

    /* renamed from: d */
    public a f57662d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroom.d$a */
    public interface a {
        void onClose();
    }

    /* renamed from: b */
    public final void m62422b() {
        Button button = (Button) findViewById(C8207R.id.close);
        this.f57659a = (ProgressBar) findViewById(C8207R.id.connect_progress);
        this.f57660b = (ImageView) findViewById(C8207R.id.img_status);
        this.f57661c = (TextView) findViewById(C8207R.id.tip_status);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.intelligentclassroom.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DialogC16111d.m62421a(this.f57655a, view);
            }
        });
    }

    /* renamed from: c */
    public void m62423c(int visibility) {
        this.f57659a.setVisibility(visibility);
    }

    /* renamed from: d */
    public void m62424d(@StringRes int resId) {
        this.f57661c.setText(resId);
    }

    /* renamed from: e */
    public void m62425e(@DrawableRes int resId) {
        this.f57660b.setBackground(getContext().getResources().getDrawable(resId));
    }

    /* renamed from: f */
    public void m62426f(int visibility) {
        this.f57660b.setVisibility(visibility);
    }

    /* renamed from: g */
    public void m62427g(a onContentScreenConnectListener) {
        this.f57662d = onContentScreenConnectListener;
    }

    public DialogC16111d(@NonNull Context context) {
        super(context);
        setCancelable(false);
        setContentView(C8207R.layout.dialog_content_screen_connect);
        m62422b();
    }

    /* renamed from: a */
    public static /* synthetic */ void m62421a(DialogC16111d dialogC16111d, View view) {
        dialogC16111d.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        dialogC16111d.dismiss();
        a aVar = dialogC16111d.f57662d;
        if (aVar != null) {
            aVar.onClose();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
