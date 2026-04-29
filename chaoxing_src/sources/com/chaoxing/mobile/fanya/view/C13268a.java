package com.chaoxing.mobile.fanya.view;

import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.view.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13268a {

    /* renamed from: a */
    public final Context f45530a;

    /* renamed from: b */
    public WheelView f45531b;

    /* renamed from: c */
    public Dialog f45532c;

    /* renamed from: d */
    public TextView f45533d;

    /* renamed from: e */
    public c f45534e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13268a.this.m51005c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.view.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C13268a.this.m51005c();
            if (C13268a.this.f45534e != null) {
                C13268a.this.f45534e.mo45515a(C13268a.this.f45531b.getSeletedIndex(), C13268a.this.f45531b.getSeletedItem());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.view.a$c */
    public interface c {
        /* renamed from: a */
        void mo45515a(int index, String item);

        void onDismiss();
    }

    /* renamed from: c */
    public void m51005c() {
        Dialog dialog = this.f45532c;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* renamed from: d */
    public final void m51006d() {
        View viewInflate = LayoutInflater.from(this.f45530a).inflate(C8207R.layout.dialog_change_score, (ViewGroup) null);
        this.f45533d = (TextView) viewInflate.findViewById(C8207R.id.tv_title);
        Dialog dialog = new Dialog(this.f45530a, C8207R.style.NoBoundDialog);
        this.f45532c = dialog;
        Window window = dialog.getWindow();
        this.f45532c.setContentView(viewInflate);
        this.f45532c.setCanceledOnTouchOutside(true);
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        viewInflate.findViewById(C8207R.id.btnCancle).setOnClickListener(new a());
        viewInflate.findViewById(C8207R.id.btnSure).setOnClickListener(new b());
        this.f45531b = (WheelView) viewInflate.findViewById(C8207R.id.wvList);
    }

    /* renamed from: e */
    public void m51007e(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f45531b.setItems(list);
    }

    /* renamed from: f */
    public void m51008f(int offset) {
        if (offset > 0) {
            this.f45531b.setOffset(offset);
        }
    }

    /* renamed from: g */
    public void m51009g(c onChangeSorceListener) {
        this.f45534e = onChangeSorceListener;
    }

    /* renamed from: h */
    public void m51010h(int position) {
        if (position > 0) {
            this.f45531b.setSeletion(position);
        }
    }

    /* renamed from: i */
    public void m51011i(String title) {
        this.f45533d.setText(title);
    }

    /* renamed from: j */
    public void m51012j() {
        Dialog dialog = this.f45532c;
        if (dialog != null) {
            dialog.show();
        }
    }

    public C13268a(@NonNull Context context) {
        this.f45530a = context;
        m51006d();
    }
}
