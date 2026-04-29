package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.C8279R;
import java.util.HashSet;
import java.util.Set;
import ne.C37916l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class AttachmentView extends FrameLayout {

    /* renamed from: h */
    public static final int f27107h = 0;

    /* renamed from: i */
    public static final int f27108i = 1;

    /* renamed from: j */
    public static final int f27109j = 0;

    /* renamed from: k */
    public static final int f27110k = 1;

    /* renamed from: l */
    public static final int f27111l = 101;

    /* renamed from: a */
    public InterfaceC8346d f27112a;

    /* renamed from: b */
    public InterfaceC8346d f27113b;

    /* renamed from: c */
    public Set<InterfaceC8345c> f27114c;

    /* renamed from: d */
    public InterfaceC8344b f27115d;

    /* renamed from: e */
    public int f27116e;

    /* renamed from: f */
    public int f27117f;

    /* renamed from: g */
    public Attachment f27118g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentView$a */
    public class C8343a implements InterfaceC8346d {
        public C8343a() {
        }

        @Override // com.chaoxing.mobile.attachment.view.AttachmentView.InterfaceC8346d
        /* renamed from: b */
        public void mo31896b(Attachment attachment) {
            if (AttachmentView.this.f27118g != null) {
                C37916l.m156016d().mo156039e(AttachmentView.this.getContext(), AttachmentView.this.f27118g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentView$b */
    public interface InterfaceC8344b {
        /* renamed from: a */
        void mo31897a(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentView$c */
    public interface InterfaceC8345c {
        /* renamed from: a */
        void mo31898a(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.view.AttachmentView$d */
    public interface InterfaceC8346d {
        /* renamed from: b */
        void mo31896b(Attachment attachment);
    }

    public AttachmentView(@NonNull Context context) {
        this(context, null);
    }

    public abstract View getAttTitleView();

    /* renamed from: h */
    public abstract void mo31886h();

    public abstract void setAttBackground(Drawable drawable);

    public AttachmentView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m31890b(InterfaceC8345c interfaceC8345c) {
        if (this.f27114c == null) {
            this.f27114c = new HashSet();
        }
        this.f27114c.add(interfaceC8345c);
    }

    /* renamed from: d */
    public void m31892d() {
        Set<InterfaceC8345c> set = this.f27114c;
        if (set != null) {
            for (InterfaceC8345c interfaceC8345c : set) {
                if (interfaceC8345c != null) {
                    interfaceC8345c.mo31898a(this.f27118g);
                }
            }
        }
    }

    /* renamed from: e */
    public void m31893e() {
        Set<InterfaceC8345c> set = this.f27114c;
        if (set != null) {
            set.clear();
        }
    }

    /* renamed from: g */
    public void m31895g(View view, ViewGroup viewGroup) {
        if (view == null || viewGroup == null) {
            return;
        }
        int i11 = view.getVisibility() == 0 ? 26 : 12;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        }
        ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = (int) C6514d.m23592a(view.getContext(), i11);
        viewGroup.setLayoutParams(layoutParams);
    }

    public Attachment getAttachment() {
        return this.f27118g;
    }

    public int getStatus() {
        return this.f27116e;
    }

    public int getStyle() {
        return this.f27117f;
    }

    public void setAttachment(Attachment attachment) {
        this.f27118g = attachment;
    }

    public void setOnAddCommonUseListener(InterfaceC8344b interfaceC8344b) {
        this.f27115d = interfaceC8344b;
    }

    public void setOperationCallback(InterfaceC8346d interfaceC8346d) {
        this.f27113b = interfaceC8346d;
    }

    public void setStatus(int i11) {
        this.f27116e = i11;
    }

    public void setStyle(int i11) {
        this.f27117f = i11;
    }

    public AttachmentView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        C8343a c8343a = new C8343a();
        this.f27112a = c8343a;
        this.f27113b = c8343a;
        this.f27116e = 0;
        this.f27117f = 0;
        setAttBackground(getResources().getDrawable(C8279R.drawable.lib_attachment_bg_circle_border_f4f5f6));
    }

    /* renamed from: c */
    public int m31891c(float f11) {
        return (int) ((f11 * getResources().getDisplayMetrics().density) + 0.5d);
    }

    /* renamed from: f */
    public void mo31894f() {
        m31893e();
        setOnClickListener(null);
        setOnLongClickListener(null);
        setOnAddCommonUseListener(null);
    }

    public void setCommonUseButtonVisible(boolean z11) {
    }
}
