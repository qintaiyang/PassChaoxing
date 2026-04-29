package com.chaoxing.webkit.layer.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.view.AttachmentView;
import com.chaoxing.webkit.layer.bean.AttDOMRect;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ne.C37915k;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttDomView extends FrameLayout {

    /* renamed from: a */
    public AttDom f95600a;

    /* renamed from: b */
    public View f95601b;

    /* renamed from: c */
    public InterfaceC25090c f95602c;

    /* renamed from: d */
    public InterfaceC25091d f95603d;

    /* renamed from: e */
    public AttachmentView.InterfaceC8346d f95604e;

    /* renamed from: f */
    public View.OnLongClickListener f95605f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttDomView$a */
    public class C25088a implements AttachmentView.InterfaceC8346d {
        public C25088a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8346d
        /* renamed from: b */
        public void mo31896b(Attachment attachment) {
            if ((AttDomView.this.f95603d != null ? AttDomView.this.f95603d.mo71864a(attachment) : false) || attachment == null) {
                return;
            }
            C37916l.m156016d().mo156039e(AttDomView.this.getContext(), attachment);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.webkit.layer.view.AttDomView$b */
    public class ViewOnLongClickListenerC25089b implements View.OnLongClickListener {
        public ViewOnLongClickListenerC25089b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (AttDomView.this.f95602c != null) {
                InterfaceC25090c interfaceC25090c = AttDomView.this.f95602c;
                AttDomView attDomView = AttDomView.this;
                interfaceC25090c.mo59943a(attDomView, attDomView.f95600a);
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttDomView$c */
    public interface InterfaceC25090c {
        /* renamed from: a */
        void mo59943a(AttDomView attDomView, AttDom attDom);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.view.AttDomView$d */
    public interface InterfaceC25091d {
        /* renamed from: a */
        boolean mo71864a(Attachment attachment);
    }

    public AttDomView(@NonNull Context context) {
        this(context, null);
    }

    public AttDomView(@NonNull Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: e */
    public static AttDomView m102823e(Context context, AttDom attDom) {
        AttDomView attDomView = new AttDomView(context);
        attDomView.setAttachmentDom(attDom);
        attDomView.m102825d();
        return attDomView;
    }

    /* renamed from: f */
    public static AttDomView m102824f(Context context, AttDom attDom) {
        AttDomView attDomView = new AttDomView(context);
        attDomView.setAttachmentDom(attDom);
        return attDomView;
    }

    /* renamed from: d */
    public final void m102825d() {
        AttDom attDom = this.f95600a;
        if (attDom == null || attDom.getAttachment() == null) {
            return;
        }
        if (this.f95600a.getAttachment().getAttachmentType() == 29) {
            this.f95601b = new AttVideoDomView(getContext());
        } else {
            this.f95601b = C37915k.m156012a(getContext(), this.f95600a.getAttachment());
        }
        addView(this.f95601b, new FrameLayout.LayoutParams(-1, -2));
    }

    /* renamed from: g */
    public boolean m102826g() {
        return this.f95601b instanceof AttVideoDomView;
    }

    public String getAttId() {
        AttDom attDom = this.f95600a;
        return attDom != null ? attDom.getAttId() : "";
    }

    public AttDom getAttachmentDom() {
        return this.f95600a;
    }

    public View getAttachmentView() {
        return this.f95601b;
    }

    public float getDomBottom() {
        AttDom attDom = this.f95600a;
        if (attDom != null) {
            return attDom.getDomBounds().getY() + this.f95600a.getDomBounds().getHeight();
        }
        return -1.0f;
    }

    public float getDomTop() {
        AttDom attDom = this.f95600a;
        if (attDom != null) {
            return attDom.getDomBounds().getY();
        }
        return -1.0f;
    }

    /* renamed from: h */
    public boolean m102827h(AttDOMRect newBounds) {
        AttDom attDom = this.f95600a;
        if (attDom == null) {
            return false;
        }
        AttDOMRect domBounds = attDom.getDomBounds();
        return domBounds == null || ((int) domBounds.getY()) != ((int) newBounds.getY());
    }

    /* renamed from: i */
    public boolean m102828i() {
        return this.f95601b instanceof AttVideoDomView;
    }

    /* renamed from: j */
    public void m102829j() {
        AttDom attDom = this.f95600a;
        if (attDom == null || attDom.getDomBounds() == null) {
            return;
        }
        measure(View.MeasureSpec.makeMeasureSpec(this.f95600a.getDomBounds().getWidth(), 1073741824), 0);
    }

    public void setAttachmentBounds(AttDOMRect domBounds) {
        AttDom attDom = this.f95600a;
        if (attDom != null) {
            attDom.setDomBounds(domBounds);
        }
    }

    public void setAttachmentDom(AttDom attDom) {
        this.f95600a = attDom;
    }

    public void setOnAttLongClickListener(InterfaceC25090c listener) {
        this.f95602c = listener;
    }

    public void setOnAttPreClickListener(InterfaceC25091d onAttPreClickListener) {
        this.f95603d = onAttPreClickListener;
    }

    public void setup(boolean delayLoad) {
        AttDom attDom = this.f95600a;
        if (attDom == null || attDom.getAttachment() == null) {
            return;
        }
        if (this.f95601b == null) {
            m102825d();
        }
        View view = this.f95601b;
        if (view instanceof AttVideoDomView) {
            ((AttVideoDomView) view).m102838k(this.f95600a, delayLoad);
            this.f95601b.setOnLongClickListener(this.f95605f);
        } else if (view instanceof AttachmentView) {
            ((AttachmentView) view).setAttachment(this.f95600a.getAttachment());
            ((AttachmentView) this.f95601b).mo31886h();
            this.f95601b.setOnLongClickListener(this.f95605f);
            ((AttachmentView) this.f95601b).setOperationCallback(this.f95604e);
        }
    }

    public AttDomView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f95604e = new C25088a();
        this.f95605f = new ViewOnLongClickListenerC25089b();
    }
}
