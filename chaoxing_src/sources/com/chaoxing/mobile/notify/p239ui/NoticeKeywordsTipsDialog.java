package com.chaoxing.mobile.notify.p239ui;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.core.widget.BaseDialog;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeKeywordsTipsDialog extends BaseDialog implements View.OnClickListener {

    /* renamed from: b */
    public Context f70506b;

    /* renamed from: c */
    public ImageView f70507c;

    /* renamed from: d */
    public TextView f70508d;

    public NoticeKeywordsTipsDialog(@NonNull Context context) {
        super(context, C8207R.style.customer_dialog);
        this.f70506b = context;
        m75912b();
    }

    /* renamed from: b */
    private void m75912b() {
        setContentView(C8207R.layout.notice_keywords_dialog_tips);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivClose);
        this.f70507c = imageView;
        imageView.setOnClickListener(this);
        TextView textView = (TextView) findViewById(C8207R.id.btDetermine);
        this.f70508d = textView;
        textView.setOnClickListener(this);
        Window window = getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
    }

    @Override // com.chaoxing.core.widget.BaseDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing()) {
            super.dismiss();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f70507c || view == this.f70508d) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
