package com.chaoxing.booktransfer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p584ft.C33146f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ProgressItemView extends LinearLayout {

    /* renamed from: a */
    public Context f20850a;

    /* renamed from: b */
    public TextView f20851b;

    /* renamed from: c */
    public TextView f20852c;

    /* renamed from: d */
    public ProgressBar f20853d;

    /* renamed from: e */
    public TextView f20854e;

    /* renamed from: f */
    public Button f20855f;

    /* renamed from: g */
    public InterfaceC6701e f20856g;

    /* renamed from: h */
    public ProgressInfo f20857h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.booktransfer.ProgressItemView$a */
    public class ViewOnClickListenerC6685a implements View.OnClickListener {
        public ViewOnClickListenerC6685a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ProgressItemView.this.m24467c();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ProgressItemView(Context context) {
        super(context);
        this.f20850a = context;
    }

    /* renamed from: b */
    public final void m24466b() {
        this.f20851b = (TextView) findViewById(C25727R.id.tv_booktitle);
        this.f20852c = (TextView) findViewById(C25727R.id.tv_transfer_direction);
        this.f20853d = (ProgressBar) findViewById(C25727R.id.pb_progress);
        this.f20854e = (TextView) findViewById(C25727R.id.tv_progress);
        this.f20855f = (Button) findViewById(C25727R.id.btn_cancel);
    }

    /* renamed from: c */
    public final void m24467c() {
        if (this.f20857h.getTransfer_direction() == 0) {
            this.f20856g.mo24475u1(this.f20857h.getSsid());
        } else {
            this.f20856g.mo24472J0(this.f20857h.getSsid());
        }
    }

    /* renamed from: d */
    public void m24468d(int curProgress, int maxSize) {
        this.f20853d.setMax(maxSize);
        this.f20853d.setProgress(curProgress);
        this.f20854e.setText(C33146f.m134597a(curProgress) + "/" + C33146f.m134597a(maxSize));
    }

    public ProgressInfo getpInfo() {
        return this.f20857h;
    }

    public void setpControl(InterfaceC6701e pControl) {
        this.f20856g = pControl;
    }

    public void setpInfo(ProgressInfo pInfo) {
        this.f20857h = pInfo;
        this.f20851b.setText(getResources().getString(C25727R.string.book_title, pInfo.getBookTitle()));
        this.f20852c.setText(pInfo.getTransfer_direction() == 0 ? C25727R.string.send : C25727R.string.accept);
    }

    public ProgressItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f20850a = context;
    }

    /* renamed from: e */
    public void m24469e(ProgressInfo pInfo) {
        m24468d(pInfo.getCurProgress(), pInfo.getBookSize());
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m24466b();
        this.f20855f.setOnClickListener(new ViewOnClickListenerC6685a());
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
    }
}
