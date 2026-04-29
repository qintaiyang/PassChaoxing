package com.chaoxing.mobile.note.widget;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.util.C22764e;
import com.chaoxing.mobile.util.C22789q0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import p540e9.C32778a;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentTextViewNew extends LinearLayout implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: n */
    public static final int f68315n = 9;

    /* renamed from: a */
    public NoteText f68316a;

    /* renamed from: b */
    public EditText f68317b;

    /* renamed from: c */
    public TextView f68318c;

    /* renamed from: d */
    public C17328d f68319d;

    /* renamed from: e */
    public boolean f68320e;

    /* renamed from: f */
    public int f68321f;

    /* renamed from: g */
    public boolean f68322g;

    /* renamed from: h */
    public Handler f68323h;

    /* renamed from: i */
    public C18767i f68324i;

    /* renamed from: j */
    public Context f68325j;

    /* renamed from: k */
    public C22789q0.b f68326k;

    /* renamed from: l */
    public InterfaceC18766h f68327l;

    /* renamed from: m */
    public View f68328m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$a */
    public class HandlerC18759a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC18759a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 9) {
                int i11 = msg.arg1;
                Editable text = ContentTextViewNew.this.f68317b.getText();
                if (i11 <= text.length()) {
                    text.insert(i11, "\n");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$b */
    public class C18760b extends C22789q0.b {
        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: a */
        public boolean mo38477a() {
            return true;
        }

        public C18760b() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: b */
        public void mo38478b(String email) {
            ContentTextViewNew.this.f68322g = true;
            ContentTextViewNew.this.m74091r(email);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: c */
        public void mo38479c(String phone) {
            ContentTextViewNew.this.f68322g = true;
            ContentTextViewNew.this.m74092s(phone);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            ContentTextViewNew.this.f68322g = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$c */
    public class C18761c implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ String f68330a;

        public C18761c(final String val$phone) {
            this.f68330a = val$phone;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            ContentTextViewNew.this.m74084k(this.f68330a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            ContentTextViewNew.this.m74083j(this.f68330a);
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

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$d */
    public class RunnableC18762d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18762d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextViewNew.this.f68325j, ContentTextViewNew.this.f68317b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$e */
    public class RunnableC18763e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18763e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextViewNew.this.f68325j, ContentTextViewNew.this.f68317b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$f */
    public class RunnableC18764f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18764f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextViewNew.this.f68325j, ContentTextViewNew.this.f68317b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$g */
    public class ViewOnKeyListenerC18765g implements View.OnKeyListener {
        public ViewOnKeyListenerC18765g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if ((v11 instanceof EditText) && event.getAction() == 0) {
                int selectionStart = ((EditText) v11).getSelectionStart();
                if (keyCode == 67) {
                    if (selectionStart <= 0 && ContentTextViewNew.this.f68319d != null && ContentTextViewNew.this.f68321f > 0) {
                        if (!C22764e.m91327a(v11)) {
                            ContentTextViewNew.this.f68319d.mo67082a(ContentTextViewNew.this.f68321f - 1);
                        }
                        return true;
                    }
                } else if (keyCode == 66) {
                    Message message = new Message();
                    message.what = 9;
                    message.arg1 = selectionStart;
                    ContentTextViewNew.this.f68323h.sendMessageDelayed(message, 10L);
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$h */
    public interface InterfaceC18766h {
        /* renamed from: a */
        void mo72699a(String s11, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextViewNew$i */
    public class C18767i implements TextWatcher {

        /* renamed from: a */
        public String f68333a;

        public C18767i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            boolean z11 = true;
            if (!ContentTextViewNew.this.m74090q(this.f68333a) ? !ContentTextViewNew.this.m74090q(s11.toString()) : ContentTextViewNew.this.m74090q(s11.toString())) {
                z11 = false;
            }
            if (ContentTextViewNew.this.f68327l != null) {
                ContentTextViewNew.this.f68327l.mo72699a(s11.toString(), ContentTextViewNew.this.f68321f);
            }
            if (!z11 || ContentTextViewNew.this.f68319d == null) {
                return;
            }
            ContentTextViewNew.this.f68319d.mo67103v();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            ContentTextViewNew.this.f68323h.removeMessages(9);
            this.f68333a = s11.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public ContentTextViewNew(Context context) {
        this(context, null);
        this.f68325j = context;
    }

    /* renamed from: m */
    public void m74086m(boolean cursorToEnd) {
        m74087n(cursorToEnd, false);
    }

    public EditText getEditText() {
        return this.f68317b;
    }

    public int getPosition() {
        return this.f68321f;
    }

    public String getText() {
        return this.f68317b.getText().toString();
    }

    /* renamed from: j */
    public final void m74083j(String mphone) {
        Intent intent = new Intent("android.intent.action.DIAL", Uri.parse("tel:" + mphone));
        intent.addFlags(268435456);
        getContext().startActivity(intent);
    }

    /* renamed from: k */
    public final void m74084k(String text) {
        C32778a.m133243c(this.f68325j).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23605j(this.f68325j, C8207R.string.copy_success_tip).m23623s();
    }

    /* renamed from: l */
    public void m74085l(int cursor) {
        this.f68317b.clearFocus();
        this.f68317b.setFocusable(true);
        this.f68317b.requestFocus();
        this.f68317b.setSelection(cursor);
        this.f68323h.postDelayed(new RunnableC18763e(), 100L);
    }

    /* renamed from: n */
    public void m74087n(boolean cursorToEnd, boolean force) {
        this.f68317b.clearFocus();
        this.f68317b.setFocusable(true);
        this.f68317b.requestFocus();
        if (cursorToEnd) {
            EditText editText = this.f68317b;
            editText.setSelection(editText.getText().length());
        }
        this.f68323h.postDelayed(new RunnableC18762d(), 100L);
    }

    /* renamed from: o */
    public void m74088o(boolean cursorToEnd, boolean force, String action) {
        this.f68317b.clearFocus();
        this.f68317b.setFocusable(true);
        this.f68317b.requestFocus();
        if (cursorToEnd) {
            EditText editText = this.f68317b;
            editText.setSelection(editText.getText().length());
        }
        if (C26117w.m106852d(action, "voiceRecord")) {
            return;
        }
        this.f68323h.postDelayed(new RunnableC18764f(), 100L);
    }

    /* renamed from: q */
    public final boolean m74090q(String text) {
        return "".equals(text.trim());
    }

    /* renamed from: s */
    public void m74092s(final String phone) {
        ViewOnClickListenerC18493b0 viewOnClickListenerC18493b0 = new ViewOnClickListenerC18493b0(this.f68325j);
        viewOnClickListenerC18493b0.m72525a(this.f68325j.getResources().getString(C8207R.string.chat_phone_call));
        viewOnClickListenerC18493b0.m72528d(this.f68325j.getResources().getString(C8207R.string.chat_phone_copy));
        viewOnClickListenerC18493b0.m72527c(new C18761c(phone));
        viewOnClickListenerC18493b0.showAtLocation(getRootView(), 80, 0, 0);
        C6778g.m24682d().m24684b(viewOnClickListenerC18493b0);
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f68319d = contentItemListener;
    }

    public void setEditMode(boolean editMode) {
        if (this.f68320e != editMode) {
            this.f68320e = editMode;
            if (editMode) {
                this.f68318c.setVisibility(8);
                this.f68317b.setVisibility(0);
            } else {
                this.f68317b.setVisibility(8);
                this.f68318c.setVisibility(0);
            }
        }
    }

    public void setMinHeight(int height) {
        this.f68317b.setMinHeight(height);
    }

    public void setNoteText(NoteText noteText) {
        this.f68316a = noteText;
        m74093t();
        this.f68317b.removeTextChangedListener(this.f68324i);
        this.f68317b.setText(noteText.getText());
        this.f68317b.addTextChangedListener(this.f68324i);
        C22789q0.m91453f(getContext(), this.f68318c, noteText.getText(), new C18760b());
    }

    public void setOnTextContentChangedListener(InterfaceC18766h onTextContentChangedListener) {
        this.f68327l = onTextContentChangedListener;
    }

    public void setPosition(int position) {
        this.f68321f = position;
    }

    /* renamed from: t */
    public void m74093t() {
        this.f68317b.setOnClickListener(this);
        this.f68318c.setOnClickListener(this);
        this.f68317b.setOnLongClickListener(this);
        setOnClickListener(this);
        this.f68317b.setOnKeyListener(new ViewOnKeyListenerC18765g());
        this.f68317b.addTextChangedListener(this.f68324i);
        this.f68323h = new HandlerC18759a();
    }

    @Override // android.view.View
    public String toString() {
        if (this.f68317b == null || this.f68316a == null) {
            return "";
        }
        return "{ContentTextView:" + System.identityHashCode(this.f68317b) + "_" + this.f68317b.getText().toString() + "_" + this.f68316a.getText() + C37850f.f139769d;
    }

    public ContentTextViewNew(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68320e = true;
        this.f68322g = false;
        this.f68324i = new C18767i();
        this.f68325j = context;
        m74089p();
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (!super.isFocused() && !this.f68317b.isFocused()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (this.f68322g) {
            this.f68322g = false;
        } else {
            C17328d c17328d = this.f68319d;
            if (c17328d != null) {
                c17328d.mo67091j(this.f68316a, this.f68321f);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        NBSActionInstrumentation.onLongClickEventEnter(v11);
        C22789q0.b bVar = this.f68326k;
        if (bVar != null) {
            bVar.f84203a = true;
        }
        C17328d c17328d = this.f68319d;
        if (c17328d != null) {
            boolean zMo67101t = c17328d.mo67101t(this.f68316a, this.f68321f);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo67101t;
        }
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
    }

    /* renamed from: p */
    public final void m74089p() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_text_new, this);
        this.f68317b = (EditText) findViewById(C8207R.id.et_item);
        this.f68318c = (TextView) findViewById(C8207R.id.tv_item);
        this.f68328m = findViewById(C8207R.id.rl_container);
    }

    /* renamed from: r */
    public void m74091r(String email) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{email});
        intent.addFlags(268435456);
        getContext().startActivity(Intent.createChooser(intent, "发送"));
    }
}
