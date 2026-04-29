package com.chaoxing.aivoiceui.p176ui.chat.adapter.ask;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.GlideException;
import com.chaoxing.aicore.persistent.message.C5284o;
import com.chaoxing.aivoiceui.C5421R;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5560o;
import com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q;
import com.chaoxing.aivoiceui.p176ui.chat.selection.ViewOnClickListenerC5549d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p021b8.C2617a;
import p279m7.InterfaceC6246f;
import p289n7.InterfaceC6294b;
import p363u5.AbstractC7384m;
import p363u5.C7376e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskTextView extends FrameLayout implements InterfaceC6294b {

    /* renamed from: a */
    public TextView f16337a;

    /* renamed from: b */
    public InterfaceC6246f f16338b;

    /* renamed from: c */
    public C7376e f16339c;

    /* renamed from: d */
    public final C5560o f16340d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.ask.AiAskTextView$a */
    public class C5513a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f16341a;

        public C5513a(String str) {
            this.f16341a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = this.f16341a.trim();
            if (AiAskTextView.this.f16338b != null) {
                AiAskTextView.this.f16338b.mo17424p4(strTrim);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public AiAskTextView(@NonNull Context context) {
        this(context, null);
    }

    public AiAskTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m17821e(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
        InterfaceC6246f interfaceC6246f = this.f16338b;
        if (interfaceC6246f != null) {
            interfaceC6246f.mo17387N6(viewOnClickListenerC5549d, view, this.f16339c);
        }
    }

    private void setContent(String str) {
        this.f16337a.setText(str);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        this.f16338b = interfaceC6246f;
        this.f16340d.m18298i(C5284o.m16198f(abstractC7384m));
        C7376e c7376e = (C7376e) abstractC7384m;
        this.f16339c = c7376e;
        if (c7376e.m24617C0()) {
            setEditContent(this.f16339c.m24618D0().getAsk());
        } else {
            setContent(this.f16339c.m24618D0().getAsk());
        }
    }

    public AiAskTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16340d = new C5560o(0);
        m17820d();
    }

    /* renamed from: d */
    private void m17820d() {
        TextView textView = (TextView) View.inflate(getContext(), C5421R.layout.cxai_view_chat_ask_text, this).findViewById(C5421R.id.tv_ask_content);
        this.f16337a = textView;
        C5562q.m18308m(textView, this.f16340d, new C5562q.c() { // from class: n7.a
            @Override // com.chaoxing.aivoiceui.p176ui.chat.selection.C5562q.c
            /* renamed from: a */
            public final void mo17776a(ViewOnClickListenerC5549d viewOnClickListenerC5549d, View view) {
                this.f19420a.m17821e(viewOnClickListenerC5549d, view);
            }
        });
    }

    private void setEditContent(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = GlideException.C4914a.f14130d;
        if (!zIsEmpty) {
            str2 = str + GlideException.C4914a.f14130d;
        }
        SpannableString spannableString = new SpannableString(str2);
        C2617a c2617a = new C2617a(getContext(), C5421R.drawable.cxai_ic_ask_text_edit);
        int length = str2.length() - 1;
        int length2 = str2.length();
        spannableString.setSpan(c2617a, length, length2, 33);
        spannableString.setSpan(new C5513a(str2), length, length2, 33);
        this.f16337a.setMovementMethod(LinkMovementMethod.getInstance());
        this.f16337a.setText(spannableString);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
