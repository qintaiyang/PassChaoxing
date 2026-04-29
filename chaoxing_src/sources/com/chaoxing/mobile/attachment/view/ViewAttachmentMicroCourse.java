package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.mobile.attachment.C8279R;
import com.chaoxing.mobile.attachment.model.MicroCourse;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import ie.C33962h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ViewAttachmentMicroCourse extends AttachmentView {

    /* renamed from: m */
    public Context f27514m;

    /* renamed from: n */
    public View f27515n;

    /* renamed from: o */
    public LayoutInflater f27516o;

    /* renamed from: p */
    public RelativeLayout f27517p;

    /* renamed from: q */
    public ImageView f27518q;

    /* renamed from: r */
    public ImageView f27519r;

    /* renamed from: s */
    public TextView f27520s;

    /* renamed from: t */
    public TextView f27521t;

    /* renamed from: u */
    public TextView f27522u;

    /* renamed from: v */
    public ViewGroup f27523v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentMicroCourse$a */
    public class ViewOnClickListenerC8445a implements View.OnClickListener {
        public ViewOnClickListenerC8445a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentMicroCourse viewAttachmentMicroCourse = ViewAttachmentMicroCourse.this;
            AttachmentView.InterfaceC8346d interfaceC8346d = viewAttachmentMicroCourse.f27113b;
            if (interfaceC8346d != null) {
                interfaceC8346d.mo31896b(viewAttachmentMicroCourse.f27118g);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.attachment.view.ViewAttachmentMicroCourse$b */
    public class ViewOnClickListenerC8446b implements View.OnClickListener {
        public ViewOnClickListenerC8446b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            ViewAttachmentMicroCourse.this.m31892d();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public ViewAttachmentMicroCourse(Context context) {
        super(context);
        m32016i(context);
    }

    /* renamed from: i */
    private void m32016i(Context context) {
        this.f27514m = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f27516o = layoutInflaterFrom;
        this.f27515n = layoutInflaterFrom.inflate(C8279R.layout.lib_attachment_view_microcourse, (ViewGroup) null);
        addView(this.f27515n, new FrameLayout.LayoutParams(-1, -2));
        m32017j(this.f27515n);
    }

    /* renamed from: j */
    private void m32017j(View view) {
        this.f27517p = (RelativeLayout) view.findViewById(C8279R.id.rlcontainer);
        this.f27518q = (ImageView) view.findViewById(C8279R.id.iv_linker_image);
        this.f27520s = (TextView) view.findViewById(C8279R.id.tv_linkers_contexts);
        this.f27519r = (ImageView) findViewById(C8279R.id.iv_remove);
        this.f27521t = (TextView) view.findViewById(C8279R.id.tv_Time);
        this.f27522u = (TextView) view.findViewById(C8279R.id.tvTag);
        this.f27523v = (ViewGroup) view.findViewById(C8279R.id.llContainer);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return this.f27520s;
    }

    public View getRlcontainer() {
        return this.f27517p;
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        MicroCourse att_micro_course = this.f27118g.getAtt_micro_course();
        if (att_micro_course != null) {
            if (C33960f.m137129e(att_micro_course.getCover())) {
                this.f27518q.setImageResource(C8279R.drawable.lib_attachment_icon_att_weburl2);
            } else {
                C33962h.m137153b(this.f27514m, att_micro_course.getCover(), this.f27518q, C8279R.drawable.lib_attachment_icon_att_weburl2);
            }
            this.f27520s.setText(att_micro_course.getTitle());
            this.f27521t.setVisibility(8);
            this.f27522u.setVisibility(0);
            setOnClickListener(new ViewOnClickListenerC8445a());
            if (this.f27116e == 1) {
                this.f27519r.setVisibility(0);
                this.f27519r.setOnClickListener(new ViewOnClickListenerC8446b());
            } else {
                this.f27519r.setVisibility(8);
                this.f27519r.setOnClickListener(null);
            }
            m31895g(this.f27519r, this.f27523v);
        }
    }

    public ViewAttachmentMicroCourse(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m32016i(context);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
