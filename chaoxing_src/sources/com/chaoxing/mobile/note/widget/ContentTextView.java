package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.NoteText;
import com.chaoxing.mobile.util.C22764e;
import com.chaoxing.mobile.util.C22789q0;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ContentTextView extends LinearLayout implements View.OnClickListener, View.OnLongClickListener, View.OnTouchListener {

    /* renamed from: n */
    public static final int f68297n = 9;

    /* renamed from: a */
    public NoteText f68298a;

    /* renamed from: b */
    public ContentEditText f68299b;

    /* renamed from: c */
    public TextView f68300c;

    /* renamed from: d */
    public C17328d f68301d;

    /* renamed from: e */
    public boolean f68302e;

    /* renamed from: f */
    public int f68303f;

    /* renamed from: g */
    public boolean f68304g;

    /* renamed from: h */
    public Handler f68305h;

    /* renamed from: i */
    public C18758i f68306i;

    /* renamed from: j */
    public Context f68307j;

    /* renamed from: k */
    public C22789q0.b f68308k;

    /* renamed from: l */
    public InterfaceC18757h f68309l;

    /* renamed from: m */
    public Handler f68310m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$a */
    public class HandlerC18750a extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC18750a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 9) {
                int i11 = msg.arg1;
                Editable text = ContentTextView.this.f68299b.getText();
                if (i11 <= text.length()) {
                    text.insert(i11, "\n");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$b */
    public class C18751b extends C22789q0.b {
        public C18751b() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            ContentTextView.this.f68304g = true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$c */
    public class RunnableC18752c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18752c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ContentTextView.this.f68309l.mo68954y3(ContentTextView.this.f68299b.getSelectionStart(), ContentTextView.this.f68303f);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$d */
    public class RunnableC18753d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18753d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextView.this.f68307j, ContentTextView.this.f68299b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$e */
    public class RunnableC18754e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18754e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextView.this.f68307j, ContentTextView.this.f68299b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$f */
    public class RunnableC18755f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18755f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C26119y.m106951u0(ContentTextView.this.f68307j, ContentTextView.this.f68299b);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$g */
    public class ViewOnKeyListenerC18756g implements View.OnKeyListener {
        public ViewOnKeyListenerC18756g() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View v11, int keyCode, KeyEvent event) {
            if ((v11 instanceof EditText) && event.getAction() == 0) {
                int selectionStart = ((EditText) v11).getSelectionStart();
                if (keyCode == 67) {
                    if (selectionStart <= 0 && ContentTextView.this.f68301d != null && ContentTextView.this.f68303f > 0) {
                        if (!C22764e.m91327a(v11)) {
                            ContentTextView.this.f68301d.mo67082a(ContentTextView.this.f68303f - 1);
                        }
                        return true;
                    }
                } else if (keyCode == 66) {
                    Message message = new Message();
                    message.what = 9;
                    message.arg1 = selectionStart;
                    ContentTextView.this.f68305h.sendMessageDelayed(message, 10L);
                }
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$h */
    public interface InterfaceC18757h {
        /* renamed from: y3 */
        void mo68954y3(int selection, int position);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.widget.ContentTextView$i */
    public class C18758i implements TextWatcher {

        /* renamed from: a */
        public String f68313a;

        public C18758i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (!ContentTextView.this.m74073n(this.f68313a) ? ContentTextView.this.m74073n(s11.toString()) : !ContentTextView.this.m74073n(s11.toString())) {
                if (ContentTextView.this.f68301d != null) {
                    ContentTextView.this.f68301d.mo67103v();
                }
            }
            if (ContentTextView.this.f68309l != null) {
                ContentTextView.this.f68309l.mo68954y3(ContentTextView.this.f68299b.getSelectionEnd(), ContentTextView.this.f68303f);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
            ContentTextView.this.f68305h.removeMessages(9);
            this.f68313a = s11.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    public ContentTextView(Context context) {
        this(context, null);
        this.f68307j = context;
    }

    /* renamed from: j */
    public void m74069j(boolean cursorToEnd) {
        m74070k(cursorToEnd, false);
    }

    public EditText getEditText() {
        return this.f68299b;
    }

    public int getPosition() {
        return this.f68303f;
    }

    public String getText() {
        return this.f68299b.getText().toString();
    }

    /* renamed from: i */
    public void m74068i(int cursor) {
        this.f68299b.clearFocus();
        this.f68299b.setFocusable(true);
        this.f68299b.requestFocus();
        this.f68299b.setSelection(cursor);
        this.f68305h.postDelayed(new RunnableC18754e(), 100L);
    }

    /* renamed from: k */
    public void m74070k(boolean cursorToEnd, boolean force) {
        this.f68299b.clearFocus();
        this.f68299b.setFocusable(true);
        this.f68299b.requestFocus();
        if (cursorToEnd) {
            ContentEditText contentEditText = this.f68299b;
            contentEditText.setSelection(contentEditText.getText().length());
        }
        this.f68305h.postDelayed(new RunnableC18753d(), 100L);
    }

    /* renamed from: l */
    public void m74071l(boolean cursorToEnd, boolean force, String action) {
        this.f68299b.clearFocus();
        this.f68299b.setFocusable(true);
        this.f68299b.requestFocus();
        if (cursorToEnd) {
            ContentEditText contentEditText = this.f68299b;
            contentEditText.setSelection(contentEditText.getText().length());
        }
        if (C26117w.m106852d(action, "voiceRecord")) {
            return;
        }
        this.f68305h.postDelayed(new RunnableC18755f(), 100L);
    }

    /* renamed from: n */
    public final boolean m74073n(String text) {
        return "".equals(text.trim());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        if (!this.f68302e || this.f68309l == null) {
            return false;
        }
        this.f68310m.postDelayed(new RunnableC18752c(), 1L);
        return false;
    }

    public void setContentItemListener(C17328d contentItemListener) {
        this.f68301d = contentItemListener;
    }

    public void setEditMode(boolean editMode) {
        if (this.f68302e != editMode) {
            this.f68302e = editMode;
            if (editMode) {
                this.f68300c.setVisibility(8);
                this.f68299b.setVisibility(0);
            } else {
                this.f68299b.setVisibility(8);
                this.f68300c.setVisibility(0);
            }
        }
    }

    public void setMinHeight(int height) {
        this.f68299b.setMinHeight(height);
    }

    public void setNoteText(NoteText noteText) {
        this.f68298a = noteText;
        this.f68299b.removeTextChangedListener(this.f68306i);
        this.f68299b.setText(noteText.getText());
        this.f68299b.addTextChangedListener(this.f68306i);
        this.f68308k = new C18751b();
        C22789q0.m91452e(getContext(), this.f68300c, noteText.getText(), this.f68308k);
    }

    public void setOnContentTouchListener(InterfaceC18757h onContentTouchListener) {
        this.f68309l = onContentTouchListener;
    }

    public void setPosition(int position) {
        this.f68303f = position;
    }

    @Override // android.view.View
    public String toString() {
        if (this.f68299b == null || this.f68298a == null) {
            return "";
        }
        return "{ContentTextView:" + System.identityHashCode(this.f68299b) + "_" + this.f68299b.getText().toString() + "_" + this.f68298a.getText() + C37850f.f139769d;
    }

    public ContentTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68302e = true;
        this.f68304g = false;
        this.f68306i = new C18758i();
        this.f68310m = new Handler();
        this.f68307j = context;
        m74072m();
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (!super.isFocused() && !this.f68299b.isFocused()) {
            return false;
        }
        return true;
    }

    /* renamed from: m */
    public final void m74072m() {
        LayoutInflater.from(getContext()).inflate(C8207R.layout.item_note_text, this);
        this.f68299b = (ContentEditText) findViewById(C8207R.id.et_item);
        this.f68300c = (TextView) findViewById(C8207R.id.tv_item);
        this.f68299b.setOnClickListener(this);
        this.f68300c.setOnClickListener(this);
        this.f68299b.setOnLongClickListener(this);
        this.f68300c.setOnLongClickListener(this);
        this.f68299b.setOnTouchListener(this);
        setOnLongClickListener(this);
        setOnClickListener(this);
        this.f68299b.setOnKeyListener(new ViewOnKeyListenerC18756g());
        this.f68299b.addTextChangedListener(this.f68306i);
        this.f68299b.setTextWatcher(this.f68306i);
        this.f68305h = new HandlerC18750a();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (this.f68304g) {
            this.f68304g = false;
        } else {
            C17328d c17328d = this.f68301d;
            if (c17328d != null) {
                c17328d.mo67091j(this.f68298a, this.f68303f);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v11) {
        NBSActionInstrumentation.onLongClickEventEnter(v11);
        C22789q0.b bVar = this.f68308k;
        if (bVar != null) {
            bVar.f84203a = true;
        }
        C17328d c17328d = this.f68301d;
        if (c17328d != null) {
            boolean zMo67101t = c17328d.mo67101t(this.f68298a, this.f68303f);
            NBSActionInstrumentation.onLongClickEventExit();
            return zMo67101t;
        }
        NBSActionInstrumentation.onLongClickEventExit();
        return false;
    }
}
