package com.chaoxing.aivoiceui.p209ui.chat.selection;

import android.content.ClipData;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5658c;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6088q extends C6080i.h {

    /* renamed from: a */
    public final TextView f18431a;

    /* renamed from: b */
    public final C6086o f18432b;

    /* renamed from: c */
    public C6080i f18433c;

    /* renamed from: d */
    public ViewOnClickListenerC6075d f18434d;

    /* renamed from: e */
    public String f18435e;

    /* renamed from: f */
    public c f18436f;

    /* renamed from: g */
    public final View.OnAttachStateChangeListener f18437g = new a();

    /* renamed from: h */
    public final ViewOnClickListenerC6075d.a f18438h = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
            C6076e.m21446c().m21447a(view.hashCode(), C6088q.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NonNull View view) {
            C6076e.m21446c().m21449d(view.hashCode());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$b */
    public class b implements ViewOnClickListenerC6075d.a {
        public b() {
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.a
        /* renamed from: b */
        public void mo21445b(int i11) {
            C6088q.this.m21560n(C6088q.this.f18431a.getContext().getApplicationContext(), i11 == 0 ? C6088q.m21558o(C6088q.this.f18431a) : C6088q.this.f18435e);
        }

        @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d.a
        /* renamed from: a */
        public void mo20706a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
            if (view == viewOnClickListenerC6075d.m21432h()) {
                if (C6088q.this.f18433c != null) {
                    C6088q.this.f18433c.m21505c0();
                }
            } else if (C6088q.this.f18436f != null) {
                C6088q.this.f18436f.mo21028a(viewOnClickListenerC6075d, view);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$c */
    public interface c {
        /* renamed from: a */
        void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view);
    }

    /* renamed from: l */
    public static C6088q m21556l(@NonNull TextView textView, C6086o c6086o) {
        return m21557m(textView, c6086o, null);
    }

    /* renamed from: m */
    public static C6088q m21557m(@NonNull TextView textView, C6086o c6086o, c cVar) {
        C6088q c6088q = new C6088q(textView, c6086o);
        c6088q.m21566v(cVar);
        return c6088q;
    }

    /* renamed from: p */
    public static AiMarkdownView m21559p(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        return viewParent instanceof AiMarkdownView ? (AiMarkdownView) viewParent : m21559p(viewParent.getParent());
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i.h
    /* renamed from: b */
    public void mo21529b() {
        ViewOnClickListenerC6075d viewOnClickListenerC6075d = this.f18434d;
        if (viewOnClickListenerC6075d != null) {
            viewOnClickListenerC6075d.m21429e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i.h
    /* renamed from: d */
    public void mo21531d() {
        ViewOnClickListenerC6075d viewOnClickListenerC6075d = this.f18434d;
        if (viewOnClickListenerC6075d != null) {
            viewOnClickListenerC6075d.m21429e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i.h
    /* renamed from: e */
    public void mo21532e(int i11, int i12, int i13, int i14) {
        ViewOnClickListenerC6075d viewOnClickListenerC6075d = this.f18434d;
        if (viewOnClickListenerC6075d != null) {
            viewOnClickListenerC6075d.m21444t(this.f18431a, i11, i12, i13, i14);
        }
    }

    /* renamed from: n */
    public final void m21560n(Context context, String str) {
        C5658c.m18800c(context).m18808i(ClipData.newPlainText(null, str != null ? str.trim() : ""));
        Toast.makeText(context, "复制成功", 0).show();
        C6076e.m21446c().m21450e(null);
    }

    /* renamed from: q */
    public int[] m21561q() {
        C6080i c6080i = this.f18433c;
        return c6080i != null ? c6080i.m21489M() : new int[]{0, 0};
    }

    /* renamed from: r */
    public final void m21562r() {
        Context context = this.f18431a.getContext();
        C6080i c6080iM21513g = new C6080i.f().m21517k(true).m21518l(this.f18432b.m21539a() == 1 ? 2 : 0).m21519m(context.getResources().getColor(C5947R.color.color_661F6EC2)).m21514h(context.getResources().getColor(C5947R.color.color_1F6EC2)).m21513g();
        this.f18433c = c6080iM21513g;
        c6080iM21513g.m21501Y(this.f18431a);
        this.f18433c.m21500X(this);
        this.f18431a.removeOnAttachStateChangeListener(this.f18437g);
        this.f18431a.addOnAttachStateChangeListener(this.f18437g);
        C6076e.m21446c().m21447a(this.f18431a.hashCode(), this);
    }

    /* renamed from: s */
    public boolean m21563s() {
        ViewOnClickListenerC6075d viewOnClickListenerC6075d = this.f18434d;
        return (viewOnClickListenerC6075d == null || !viewOnClickListenerC6075d.m21437m()) && m21564t();
    }

    /* renamed from: t */
    public boolean m21564t() {
        C6080i c6080i = this.f18433c;
        return c6080i != null && c6080i.m21492P();
    }

    /* renamed from: u */
    public void m21565u() {
        C6080i c6080i = this.f18433c;
        if (c6080i != null) {
            c6080i.m21496T();
        }
    }

    /* renamed from: v */
    public void m21566v(c cVar) {
        this.f18436f = cVar;
    }

    public C6088q(TextView textView, C6086o c6086o) {
        this.f18431a = textView;
        this.f18432b = c6086o;
        m21562r();
    }

    /* renamed from: o */
    public static String m21558o(TextView textView) {
        AiMarkdownView aiMarkdownViewM21559p = m21559p(textView.getParent());
        if (aiMarkdownViewM21559p != null) {
            return aiMarkdownViewM21559p.m20533d();
        }
        return null;
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i.h
    /* renamed from: c */
    public void mo21530c(View view, int i11, int i12) {
        C6076e.m21446c().m21450e(this);
        if (this.f18434d == null) {
            ViewOnClickListenerC6075d viewOnClickListenerC6075d = new ViewOnClickListenerC6075d(this.f18431a.getContext());
            this.f18434d = viewOnClickListenerC6075d;
            viewOnClickListenerC6075d.m21440p(this.f18438h);
        }
        if (this.f18432b.m21539a() == 1) {
            this.f18434d.m21443s(this.f18431a, this.f18432b, i11, i12);
        } else {
            this.f18434d.m21441q(this.f18431a, this.f18432b);
        }
    }

    @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6080i.h
    /* renamed from: f */
    public void mo21533f(CharSequence charSequence) {
        this.f18435e = charSequence.toString();
    }
}
