package com.chaoxing.aivoiceui.p209ui.chat.adapter.ask;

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
import com.chaoxing.aicore.persistent.message.C5810o;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6086o;
import com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q;
import com.chaoxing.aivoiceui.p209ui.chat.selection.ViewOnClickListenerC6075d;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p044b8.C2904a;
import p762m7.InterfaceC37685f;
import p779n7.InterfaceC37884b;
import p978u5.AbstractC40454m;
import p978u5.C40446e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAskTextView extends FrameLayout implements InterfaceC37884b {

    /* renamed from: a */
    public TextView f18064a;

    /* renamed from: b */
    public InterfaceC37685f f18065b;

    /* renamed from: c */
    public C40446e f18066c;

    /* renamed from: d */
    public final C6086o f18067d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.adapter.ask.AiAskTextView$a */
    public class C6039a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f18068a;

        public C6039a(String str) {
            this.f18068a = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            String strTrim = this.f18068a.trim();
            if (AiAskTextView.this.f18065b != null) {
                AiAskTextView.this.f18065b.mo20683p4(strTrim);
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
    public void m21072e(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
        InterfaceC37685f interfaceC37685f = this.f18065b;
        if (interfaceC37685f != null) {
            interfaceC37685f.mo20646N6(viewOnClickListenerC6075d, view, this.f18066c);
        }
    }

    private void setContent(String str) {
        this.f18064a.setText(str);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        this.f18065b = interfaceC37685f;
        this.f18067d.m21547i(C5810o.m19458f(abstractC40454m));
        C40446e c40446e = (C40446e) abstractC40454m;
        this.f18066c = c40446e;
        if (c40446e.m164395C0()) {
            setEditContent(this.f18066c.m164396D0().getAsk());
        } else {
            setContent(this.f18066c.m164396D0().getAsk());
        }
    }

    public AiAskTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18067d = new C6086o(0);
        m21071d();
    }

    /* renamed from: d */
    private void m21071d() {
        TextView textView = (TextView) View.inflate(getContext(), C5947R.layout.cxai_view_chat_ask_text, this).findViewById(C5947R.id.tv_ask_content);
        this.f18064a = textView;
        C6088q.m21557m(textView, this.f18067d, new C6088q.c() { // from class: n7.a
            @Override // com.chaoxing.aivoiceui.p209ui.chat.selection.C6088q.c
            /* renamed from: a */
            public final void mo21028a(ViewOnClickListenerC6075d viewOnClickListenerC6075d, View view) {
                this.f139911a.m21072e(viewOnClickListenerC6075d, view);
            }
        });
    }

    private void setEditContent(String str) {
        String str2 = "  ";
        if (!TextUtils.isEmpty(str)) {
            str2 = str + "  ";
        }
        SpannableString spannableString = new SpannableString(str2);
        C2904a c2904a = new C2904a(getContext(), C5947R.drawable.cxai_ic_ask_text_edit);
        int length = str2.length() - 1;
        int length2 = str2.length();
        spannableString.setSpan(c2904a, length, length2, 33);
        spannableString.setSpan(new C6039a(str2), length, length2, 33);
        this.f18064a.setMovementMethod(LinkMovementMethod.getInstance());
        this.f18064a.setText(spannableString);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
