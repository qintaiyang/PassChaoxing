package com.chaoxing.mobile.office.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.widget.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20234y0 extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public TextView f74585a;

    /* renamed from: b */
    public TextView f74586b;

    /* renamed from: c */
    public final String f74587c;

    /* renamed from: d */
    public final boolean f74588d;

    /* renamed from: e */
    public final Context f74589e;

    /* renamed from: f */
    public final boolean f74590f;

    /* renamed from: g */
    public final boolean f74591g;

    /* renamed from: h */
    public final String f74592h;

    /* renamed from: i */
    public final View.OnClickListener f74593i;

    /* renamed from: j */
    public final View.OnClickListener f74594j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.y0$b */
    public static class b {

        /* renamed from: a */
        public final Context f74595a;

        /* renamed from: b */
        public String f74596b;

        /* renamed from: c */
        public boolean f74597c;

        /* renamed from: d */
        public boolean f74598d;

        /* renamed from: e */
        public boolean f74599e;

        /* renamed from: f */
        public String f74600f;

        /* renamed from: g */
        public View.OnClickListener f74601g;

        /* renamed from: h */
        public View.OnClickListener f74602h;

        /* renamed from: h */
        public DialogC20234y0 m80126h() {
            return new DialogC20234y0(this.f74595a, this);
        }

        /* renamed from: i */
        public b m80127i(boolean confirm) {
            this.f74598d = confirm;
            return this;
        }

        /* renamed from: j */
        public b m80128j(String message) {
            this.f74596b = message;
            return this;
        }

        /* renamed from: k */
        public b m80129k(View.OnClickListener onCancelListener) {
            this.f74602h = onCancelListener;
            return this;
        }

        /* renamed from: l */
        public b m80130l(View.OnClickListener onClickListener) {
            this.f74601g = onClickListener;
            return this;
        }

        /* renamed from: m */
        public b m80131m(boolean quit) {
            this.f74597c = quit;
            return this;
        }

        /* renamed from: n */
        public b m80132n(boolean showCancel) {
            this.f74599e = showCancel;
            return this;
        }

        /* renamed from: o */
        public b m80133o(String text) {
            this.f74600f = text;
            return this;
        }

        public b(Context context) {
            this.f74595a = context;
        }
    }

    public DialogC20234y0(@NonNull Context context, b builder) {
        super(context, C8207R.style.wifipunch_dialog_style);
        this.f74589e = context;
        this.f74587c = builder.f74596b;
        this.f74588d = builder.f74597c;
        this.f74590f = builder.f74598d;
        this.f74591g = builder.f74599e;
        this.f74593i = builder.f74601g;
        this.f74594j = builder.f74602h;
        this.f74592h = builder.f74600f;
    }

    /* renamed from: a */
    public final void m80118a() {
        Resources resources;
        int i11;
        this.f74585a = (TextView) findViewById(C8207R.id.textTv);
        this.f74586b = (TextView) findViewById(C8207R.id.cancelTv);
        TextView textView = (TextView) findViewById(C8207R.id.messageTv);
        textView.setOnClickListener(this);
        this.f74586b.setOnClickListener(this);
        if (!TextUtils.isEmpty(this.f74587c)) {
            textView.setText(this.f74587c);
        }
        if (this.f74591g) {
            setCancelable(false);
            setCanceledOnTouchOutside(false);
        } else {
            setCancelable(!this.f74588d);
            setCanceledOnTouchOutside(!this.f74588d);
        }
        this.f74586b.setVisibility(this.f74591g ? 0 : 8);
        View.OnClickListener onClickListener = this.f74594j;
        if (onClickListener != null) {
            this.f74586b.setOnClickListener(onClickListener);
        }
        if (this.f74590f) {
            this.f74585a.setOnClickListener(this.f74593i);
            this.f74585a.setText(getContext().getResources().getString(C8207R.string.confirm));
            if (TextUtils.isEmpty(this.f74592h)) {
                return;
            }
            this.f74585a.setText(this.f74592h);
            return;
        }
        this.f74585a.setOnClickListener(this);
        TextView textView2 = this.f74585a;
        if (this.f74588d) {
            resources = getContext().getResources();
            i11 = C8207R.string.recorder_quit;
        } else {
            resources = getContext().getResources();
            i11 = C8207R.string.close_hint;
        }
        textView2.setText(resources.getString(i11));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f74585a) {
            dismiss();
            if (this.f74588d) {
                ((Activity) this.f74589e).finish();
            }
        } else if (view == this.f74586b) {
            dismiss();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.wifi_add_dialog_hint);
        m80118a();
    }
}
