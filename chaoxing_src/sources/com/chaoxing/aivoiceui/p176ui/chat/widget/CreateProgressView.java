package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5421R;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.hjq.shape.view.ShapeView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CreateProgressView extends ShapeRelativeLayout implements View.OnClickListener {

    /* renamed from: c */
    public ShapeView f16785c;

    /* renamed from: d */
    public TextView f16786d;

    /* renamed from: e */
    public ProgressBar f16787e;

    /* renamed from: f */
    public TextView f16788f;

    /* renamed from: g */
    public TextView f16789g;

    /* renamed from: h */
    public InterfaceC5575a f16790h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.CreateProgressView$a */
    public interface InterfaceC5575a {
        /* renamed from: a */
        void mo17777a();
    }

    public CreateProgressView(Context context) {
        this(context, null);
    }

    public CreateProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC5575a interfaceC5575a) {
        this.f16790h = interfaceC5575a;
    }

    public void setError(String str) {
        this.f16785c.getShapeDrawableBuilder().m0(-881628).R();
        this.f16786d.setText(str);
        this.f16787e.setVisibility(8);
        this.f16788f.setVisibility(8);
        this.f16789g.setVisibility(0);
    }

    public void setNormal(String str) {
        this.f16785c.getShapeDrawableBuilder().m0(-16737793).R();
        this.f16786d.setText(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setProgress(int i9) {
        this.f16787e.setProgress(Math.min(100, i9));
        this.f16787e.setVisibility(0);
        this.f16788f.setText(String.format(getContext().getString(C5421R.string.cxai_download_progress2), Integer.valueOf(i9)));
        this.f16788f.setVisibility(0);
        this.f16789g.setVisibility(8);
    }

    public CreateProgressView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18380a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m18380a() {
        View viewInflate = View.inflate(getContext(), C5421R.layout.cxai_view_create_progress, this);
        this.f16785c = viewInflate.findViewById(C5421R.id.view_dot);
        this.f16786d = (TextView) viewInflate.findViewById(C5421R.id.tv_title);
        this.f16787e = (ProgressBar) viewInflate.findViewById(C5421R.id.pb_progress);
        this.f16788f = (TextView) viewInflate.findViewById(C5421R.id.tv_progress);
        TextView textView = (TextView) viewInflate.findViewById(C5421R.id.tv_retry);
        this.f16789g = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5575a interfaceC5575a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16789g && (interfaceC5575a = this.f16790h) != null) {
            interfaceC5575a.mo17777a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
