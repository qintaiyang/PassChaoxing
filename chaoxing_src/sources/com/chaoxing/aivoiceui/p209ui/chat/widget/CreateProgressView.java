package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.chaoxing.aivoiceui.C5947R;
import com.hjq.shape.layout.ShapeRelativeLayout;
import com.hjq.shape.view.ShapeView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CreateProgressView extends ShapeRelativeLayout implements View.OnClickListener {

    /* renamed from: c */
    public ShapeView f18512c;

    /* renamed from: d */
    public TextView f18513d;

    /* renamed from: e */
    public ProgressBar f18514e;

    /* renamed from: f */
    public TextView f18515f;

    /* renamed from: g */
    public TextView f18516g;

    /* renamed from: h */
    public InterfaceC6101a f18517h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.CreateProgressView$a */
    public interface InterfaceC6101a {
        /* renamed from: a */
        void mo21029a();
    }

    public CreateProgressView(Context context) {
        this(context, null);
    }

    public CreateProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCallback(InterfaceC6101a interfaceC6101a) {
        this.f18517h = interfaceC6101a;
    }

    public void setError(String str) {
        this.f18512c.getShapeDrawableBuilder().m170142m0(-881628).m170108R();
        this.f18513d.setText(str);
        this.f18514e.setVisibility(8);
        this.f18515f.setVisibility(8);
        this.f18516g.setVisibility(0);
    }

    public void setNormal(String str) {
        this.f18512c.getShapeDrawableBuilder().m170142m0(-16737793).m170108R();
        this.f18513d.setText(str);
    }

    public void setProgress(int i11) {
        this.f18514e.setProgress(Math.min(100, i11));
        this.f18514e.setVisibility(0);
        this.f18515f.setText(String.format(getContext().getString(C5947R.string.cxai_download_progress2), Integer.valueOf(i11)));
        this.f18515f.setVisibility(0);
        this.f18516g.setVisibility(8);
    }

    public CreateProgressView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21629a();
    }

    /* renamed from: a */
    private void m21629a() {
        View viewInflate = View.inflate(getContext(), C5947R.layout.cxai_view_create_progress, this);
        this.f18512c = (ShapeView) viewInflate.findViewById(C5947R.id.view_dot);
        this.f18513d = (TextView) viewInflate.findViewById(C5947R.id.tv_title);
        this.f18514e = (ProgressBar) viewInflate.findViewById(C5947R.id.pb_progress);
        this.f18515f = (TextView) viewInflate.findViewById(C5947R.id.tv_progress);
        TextView textView = (TextView) viewInflate.findViewById(C5947R.id.tv_retry);
        this.f18516g = textView;
        textView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6101a interfaceC6101a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18516g && (interfaceC6101a = this.f18517h) != null) {
            interfaceC6101a.mo21029a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
