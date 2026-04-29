package com.chaoxing.aivoiceui.markdown.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.chaoxing.aivoiceui.markdown.util.C5980a;
import com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.noties.markwon.image.C34308l;
import java.util.ArrayList;
import java.util.List;
import je.C35139a;
import p599g7.C33265d;
import p599g7.C33272k;
import p617h7.AbstractC33592e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMarkdownView extends LinearLayout implements MarkwonDiffUtil.InterfaceC5979c {

    /* renamed from: a */
    public final List<AbstractC33592e> f17706a;

    /* renamed from: b */
    public C34308l f17707b;

    /* renamed from: c */
    public C6088q.c f17708c;

    /* renamed from: d */
    public final RunnableC5982b f17709d;

    public AiMarkdownView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final void m20534e(int i11, int i12) {
        int i13 = i11;
        while (i13 < i11 + i12) {
            AbstractC33592e abstractC33592e = this.f17706a.get(i13);
            InterfaceC5983a interfaceC5983aM20545a = C5986d.m20545a(getContext(), abstractC33592e);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = i13 > 0 ? (int) C5980a.m20511a(getContext(), 12.0f) : 0;
            addView((View) interfaceC5983aM20545a, i13, layoutParams);
            if (interfaceC5983aM20545a instanceof AiMarkdownText) {
                m20532c((AiMarkdownText) interfaceC5983aM20545a, abstractC33592e.m135889b());
            }
            interfaceC5983aM20545a.mo20516b(abstractC33592e, this.f17707b);
            i13++;
        }
    }

    @MainThread
    /* renamed from: f */
    public void m20535f(String str, C35139a c35139a) {
        m20536g(str, false, c35139a);
    }

    @WorkerThread
    /* renamed from: h */
    public void m20537h(String str, C35139a c35139a) {
        m20538i(str, false, c35139a);
    }

    /* renamed from: j */
    public final void m20539j(int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            ((InterfaceC5983a) getChildAt(i13)).mo20516b(this.f17706a.get(i13), this.f17707b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.markdown.view.AiMarkdownView$b */
    public class RunnableC5982b implements Runnable {
        MarkwonDiffUtil.C5978b diffResult;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        List<AbstractC33592e> noteList;

        private RunnableC5982b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AiMarkdownView.this.f17706a.clear();
                AiMarkdownView.this.f17706a.addAll(this.noteList);
                this.diffResult.m20509a(AiMarkdownView.this);
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public AiMarkdownView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public final void m20532c(AiMarkdownText aiMarkdownText, C35139a c35139a) {
        C6086o c6086oM137809b = c35139a != null ? C33272k.f127735d.m137809b(c35139a) : null;
        if (c6086oM137809b == null) {
            c6086oM137809b = new C6086o(1);
        }
        C6088q.m21557m(aiMarkdownText.getContent(), c6086oM137809b, this.f17708c);
    }

    /* renamed from: d */
    public String m20533d() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            KeyEvent.Callback childAt = getChildAt(i11);
            if (childAt instanceof InterfaceC5983a) {
                String copyText = ((InterfaceC5983a) childAt).getCopyText();
                if (!TextUtils.isEmpty(copyText)) {
                    sb2.append(copyText);
                    sb2.append("\n");
                }
            }
        }
        String string = sb2.toString();
        return string.endsWith("\n") ? string.substring(0, string.length() - 1) : string;
    }

    @Override // com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil.InterfaceC5979c
    public void onRemoved(int i11, int i12) {
        if (i12 > 0) {
            removeViews(i11, i12);
        }
    }

    public void setDrawableScheduler(C34308l c34308l) {
        this.f17707b = c34308l;
    }

    public void setSelectorCallback(C6088q.c cVar) {
        this.f17708c = cVar;
    }

    public AiMarkdownView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f17706a = new ArrayList();
        this.f17709d = new RunnableC5982b();
        setOrientation(1);
    }

    @Override // com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil.InterfaceC5979c
    /* renamed from: a */
    public void mo20510a(int i11, int i12) {
        m20539j(i11, i12);
    }

    @MainThread
    /* renamed from: g */
    public void m20536g(String str, boolean z11, C35139a c35139a) {
        try {
            List<AbstractC33592e> listM135035g = C33265d.m135035g(str);
            for (AbstractC33592e abstractC33592e : listM135035g) {
                abstractC33592e.m135893g(c35139a);
                abstractC33592e.m135894h(z11);
                abstractC33592e.m135892f(true);
            }
            removeAllViews();
            this.f17706a.clear();
            this.f17706a.addAll(listM135035g);
            m20534e(0, this.f17706a.size());
        } catch (Exception unused) {
        }
    }

    @WorkerThread
    /* renamed from: i */
    public void m20538i(String str, boolean z11, C35139a c35139a) {
        try {
            List<AbstractC33592e> listM135035g = C33265d.m135035g(str);
            for (AbstractC33592e abstractC33592e : listM135035g) {
                abstractC33592e.m135893g(c35139a);
                abstractC33592e.m135894h(z11);
            }
            removeCallbacks(this.f17709d);
            RunnableC5982b runnableC5982b = this.f17709d;
            runnableC5982b.noteList = listM135035g;
            runnableC5982b.diffResult = MarkwonDiffUtil.m20508a(listM135035g, this.f17706a);
            post(this.f17709d);
        } catch (Exception unused) {
        }
    }

    @Override // com.chaoxing.aivoiceui.markdown.util.MarkwonDiffUtil.InterfaceC5979c
    public void onInserted(int i11, int i12) {
        m20534e(i11, i12);
    }
}
