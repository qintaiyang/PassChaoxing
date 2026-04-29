package com.chaoxing.aivoiceui.p176ui.chat.selection;

import android.content.ClipData;
import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.chaoxing.aicommon.utils.C5132c;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.markdown.view.AiMarkdownView;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5562q extends C5554i.h {

    /* renamed from: a */
    public final TextView f16704a;

    /* renamed from: b */
    public final C5560o f16705b;

    /* renamed from: c */
    public C5554i f16706c;

    /* renamed from: d */
    public ViewOnClickListenerC5549d f16707d;

    /* renamed from: e */
    public String f16708e;

    /* renamed from: f */
    public c f16709f;

    /* renamed from: g */
    public final View.OnAttachStateChangeListener f16710g = new a();

    /* renamed from: h */
    public final ViewOnClickListenerC5549d.a f16711h = new b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$a */
    public class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NonNull View view) {
            C5550e.m18197c().m18198a(view.hashCode(), C5562q.this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NonNull View view) {
            C5550e.m18197c().m18200d(view.hashCode());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$b */
    public class b implements ViewOnClickListenerC5549d.a {
        public b() {
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.a
        /* renamed from: b */
        public void mo18196b(int i9) {
            C5562q.this.m18311n(C5562q.this.f16704a.getContext().getApplicationContext(), i9 == 0 ? C5562q.m18309o(C5562q.this.f16704a) : C5562q.this.f16708e);
        }

        @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d.a
        /* renamed from: a */
        public void mo17447a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
            if (view == viewOnClickListenerC5549d.m18183h()) {
                if (C5562q.this.f16706c != null) {
                    C5562q.this.f16706c.m18256c0();
                }
            } else if (C5562q.this.f16709f != null) {
                C5562q.this.f16709f.mo17776a(viewOnClickListenerC5549d, view);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.selection.q$c */
    public interface c {
        /* renamed from: a */
        void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view);
    }

    /* renamed from: l */
    public static C5562q m18307l(@NonNull TextView textView, C5560o c5560o) {
        return m18308m(textView, c5560o, null);
    }

    /* renamed from: m */
    public static C5562q m18308m(@NonNull TextView textView, C5560o c5560o, c cVar) {
        C5562q c5562q = new C5562q(textView, c5560o);
        c5562q.m18317v(cVar);
        return c5562q;
    }

    /* renamed from: p */
    public static AiMarkdownView m18310p(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        return viewParent instanceof AiMarkdownView ? (AiMarkdownView) viewParent : m18310p(viewParent.getParent());
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i.h
    /* renamed from: b */
    public void mo18280b() {
        ViewOnClickListenerC5549d viewOnClickListenerC5549d = this.f16707d;
        if (viewOnClickListenerC5549d != null) {
            viewOnClickListenerC5549d.m18180e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i.h
    /* renamed from: d */
    public void mo18282d() {
        ViewOnClickListenerC5549d viewOnClickListenerC5549d = this.f16707d;
        if (viewOnClickListenerC5549d != null) {
            viewOnClickListenerC5549d.m18180e();
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i.h
    /* renamed from: e */
    public void mo18283e(int i9, int i10, int i11, int i12) {
        ViewOnClickListenerC5549d viewOnClickListenerC5549d = this.f16707d;
        if (viewOnClickListenerC5549d != null) {
            viewOnClickListenerC5549d.m18195t(this.f16704a, i9, i10, i11, i12);
        }
    }

    /* renamed from: n */
    public final void m18311n(Context context, String str) {
        C5132c.m15530c(context).m15538i(ClipData.newPlainText(null, str != null ? str.trim() : ""));
        Toast.makeText(context, "复制成功", 0).show();
        C5550e.m18197c().m18201e(null);
    }

    /* renamed from: q */
    public int[] m18312q() {
        C5554i c5554i = this.f16706c;
        return c5554i != null ? c5554i.m18240M() : new int[]{0, 0};
    }

    /* renamed from: r */
    public final void m18313r() {
        Context context = this.f16704a.getContext();
        C5554i c5554iM18264g = new C5554i.f().m18268k(true).m18269l(this.f16705b.m18290a() == 1 ? 2 : 0).m18270m(context.getResources().getColor(C5421R.color.color_661F6EC2)).m18265h(context.getResources().getColor(C5421R.color.color_1F6EC2)).m18264g();
        this.f16706c = c5554iM18264g;
        c5554iM18264g.m18252Y(this.f16704a);
        this.f16706c.m18251X(this);
        this.f16704a.removeOnAttachStateChangeListener(this.f16710g);
        this.f16704a.addOnAttachStateChangeListener(this.f16710g);
        C5550e.m18197c().m18198a(this.f16704a.hashCode(), this);
    }

    /* renamed from: s */
    public boolean m18314s() {
        ViewOnClickListenerC5549d viewOnClickListenerC5549d = this.f16707d;
        return (viewOnClickListenerC5549d == null || !viewOnClickListenerC5549d.m18188m()) && m18315t();
    }

    /* renamed from: t */
    public boolean m18315t() {
        C5554i c5554i = this.f16706c;
        return c5554i != null && c5554i.m18243P();
    }

    /* renamed from: u */
    public void m18316u() {
        C5554i c5554i = this.f16706c;
        if (c5554i != null) {
            c5554i.m18247T();
        }
    }

    /* renamed from: v */
    public void m18317v(c cVar) {
        this.f16709f = cVar;
    }

    public C5562q(TextView textView, C5560o c5560o) {
        this.f16704a = textView;
        this.f16705b = c5560o;
        m18313r();
    }

    /* renamed from: o */
    public static String m18309o(TextView textView) {
        AiMarkdownView aiMarkdownViewM18310p = m18310p(textView.getParent());
        if (aiMarkdownViewM18310p != null) {
            return aiMarkdownViewM18310p.m17274d();
        }
        return null;
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i.h
    /* renamed from: c */
    public void mo18281c(View view, int i9, int i10) {
        C5550e.m18197c().m18201e(this);
        if (this.f16707d == null) {
            ViewOnClickListenerC5549d viewOnClickListenerC5549d = new ViewOnClickListenerC5549d(this.f16704a.getContext());
            this.f16707d = viewOnClickListenerC5549d;
            viewOnClickListenerC5549d.m18191p(this.f16711h);
        }
        if (this.f16705b.m18290a() == 1) {
            this.f16707d.m18194s(this.f16704a, this.f16705b, i9, i10);
        } else {
            this.f16707d.m18192q(this.f16704a, this.f16705b);
        }
    }

    @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5554i.h
    /* renamed from: f */
    public void mo18284f(CharSequence charSequence) {
        this.f16708e = charSequence.toString();
    }
}
