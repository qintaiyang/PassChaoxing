package com.chaoxing.mobile.note.p238ui;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.util.C22789q0;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import p1099xu.AbstractC41484a;
import p540e9.C32778a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.ui.h1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18518h1 extends AbstractC41484a<Parcelable, BaseViewHolder> {

    /* renamed from: c */
    public C17328d f66867c;

    /* renamed from: d */
    public boolean f66868d = false;

    /* renamed from: e */
    public C22789q0.b f66869e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.h1$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteText f66870a;

        /* renamed from: b */
        public final /* synthetic */ int f66871b;

        public a(final NoteText val$noteText, final int val$position) {
            this.f66870a = val$noteText;
            this.f66871b = val$position;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (C18518h1.this.f66868d) {
                C18518h1.this.f66868d = false;
            } else if (C18518h1.this.f66867c != null) {
                C18518h1.this.f66867c.mo67091j(this.f66870a, this.f66871b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.h1$b */
    public class b extends C22789q0.b {

        /* renamed from: c */
        public final /* synthetic */ View f66873c;

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: a */
        public boolean mo38477a() {
            return true;
        }

        public b(final View val$rl_container) {
            this.f66873c = val$rl_container;
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: b */
        public void mo38478b(String email) {
            C18518h1.this.f66868d = true;
            C18518h1.this.m72725n(email);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: c */
        public void mo38479c(String phone) {
            C18518h1.this.f66868d = true;
            C18518h1.this.m72726o(phone, this.f66873c);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            C18518h1.this.f66868d = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.h1$c */
    public class c implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ String f66875a;

        public c(final String val$phone) {
            this.f66875a = val$phone;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            C18518h1.this.m72724m(this.f66875a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            C18518h1.this.m72722k(this.f66875a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: b */
    public int mo54678b() {
        return C8207R.layout.item_note_text_new;
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: e */
    public int mo54679e() {
        return 100;
    }

    /* renamed from: k */
    public final void m72722k(String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        this.f150820a.startActivity(intent);
    }

    @Override // p1099xu.AbstractC41484a
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void mo54677a(BaseViewHolder baseViewHolder, Parcelable parcelable, int i11) {
        m72729r((NoteText) parcelable, baseViewHolder, i11);
    }

    /* renamed from: m */
    public final void m72724m(String text) {
        C32778a.m133243c(this.f150820a).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f150820a, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: o */
    public void m72726o(final String phone, View view) {
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f150820a);
        viewOnClickListenerC18493b0.m72525a(this.f150820a.getResources().getString(C8207R.string.chat_phone_call));
        viewOnClickListenerC18493b0.m72528d(this.f150820a.getResources().getString(C8207R.string.chat_phone_copy));
        viewOnClickListenerC18493b0.m72527c(new c(phone));
        viewOnClickListenerC18493b0.showAtLocation(view.getRootView(), 80, 0, 0);
        C6778g.m24682d().m24684b(viewOnClickListenerC18493b0);
    }

    /* renamed from: p */
    public void m72727p(C17328d contentItemListener) {
        this.f66867c = contentItemListener;
    }

    /* renamed from: r */
    public void m72729r(NoteText noteText, BaseViewHolder baseViewHolder, int position) {
        EditText editText = (EditText) baseViewHolder.m18688t(C8207R.id.et_item);
        TextView textView = (TextView) baseViewHolder.m18688t(C8207R.id.tv_item);
        View viewM18688t = baseViewHolder.m18688t(C8207R.id.rl_container);
        editText.setVisibility(8);
        textView.setVisibility(0);
        textView.setFocusableInTouchMode(true);
        textView.setFocusable(true);
        textView.setOnClickListener(new a(noteText, position));
        this.f66869e = new b(viewM18688t);
        C22789q0.m91453f(this.f150820a, textView, noteText.getText(), this.f66869e);
    }

    /* renamed from: n */
    public void m72725n(String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        intent.addFlags(268435456);
        this.f150820a.startActivity(Intent.createChooser(intent, "发送"));
    }

    /* renamed from: q */
    public void m72728q() {
    }
}
