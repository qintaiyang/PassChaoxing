package com.chaoxing.mobile.office.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.fanzhou.util.C26115u;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.office.widget.z0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class DialogC20236z0 extends Dialog implements View.OnClickListener {

    /* renamed from: a */
    public final String f74604a;

    /* renamed from: b */
    public final boolean f74605b;

    /* renamed from: c */
    public final Context f74606c;

    /* renamed from: d */
    public final String f74607d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.widget.z0$b */
    public static class b {

        /* renamed from: a */
        public final Context f74608a;

        /* renamed from: b */
        public String f74609b;

        /* renamed from: c */
        public boolean f74610c;

        /* renamed from: d */
        public String f74611d;

        /* renamed from: e */
        public DialogC20236z0 m80139e() {
            return new DialogC20236z0(this.f74608a, this);
        }

        /* renamed from: f */
        public b m80140f(boolean isPunchCard) {
            this.f74610c = isPunchCard;
            return this;
        }

        /* renamed from: g */
        public b m80141g(String punchName) {
            this.f74611d = punchName;
            return this;
        }

        /* renamed from: h */
        public b m80142h(String time) {
            this.f74609b = time;
            return this;
        }

        public b(Context context) {
            this.f74608a = context;
        }
    }

    public DialogC20236z0(@NonNull Context context, b builder) {
        super(context, C8207R.style.wifipunch_dialog_style);
        this.f74606c = builder.f74608a;
        this.f74604a = builder.f74609b;
        this.f74605b = builder.f74610c;
        this.f74607d = builder.f74611d;
    }

    /* renamed from: a */
    public final void m80134a() {
        TextView textView = (TextView) findViewById(C8207R.id.punch_card_hint_textview);
        TextView textView2 = (TextView) findViewById(C8207R.id.iknowTv);
        TextView textView3 = (TextView) findViewById(C8207R.id.timeTv);
        ImageView imageView = (ImageView) findViewById(C8207R.id.punch_card_iv);
        textView2.setOnClickListener(this);
        textView3.setOnClickListener(this);
        setCanceledOnTouchOutside(true);
        if (!TextUtils.isEmpty(this.f74604a)) {
            textView3.setText(this.f74604a);
        }
        if (this.f74605b) {
            textView3.setTextColor(this.f74606c.getResources().getColor(C8207R.color.chaoxing_blue));
            imageView.setImageResource(C8207R.drawable.wifi_punch_success_location_icon);
            if (C26115u.m106829l(this.f74607d)) {
                textView.setText(this.f74606c.getResources().getString(C8207R.string.punch_card_success));
                return;
            } else {
                textView.setText(String.format(this.f74606c.getResources().getString(C8207R.string.punch_success_by_name), this.f74607d));
                return;
            }
        }
        textView3.setTextColor(this.f74606c.getResources().getColor(C8207R.color.color_ffd400));
        imageView.setImageResource(C8207R.drawable.punch_after_work_icon);
        if (C26115u.m106829l(this.f74607d)) {
            textView.setText(this.f74606c.getResources().getString(C8207R.string.punch_after_work_success));
        } else {
            textView.setText(String.format(this.f74606c.getResources().getString(C8207R.string.punch_success_by_name), this.f74607d));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        dismiss();
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.wifi_punch_success_dialog);
        m80134a();
    }
}
