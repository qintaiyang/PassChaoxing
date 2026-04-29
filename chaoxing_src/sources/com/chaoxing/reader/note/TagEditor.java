package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.LinearLayout;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TagEditor extends LinearLayout {

    /* renamed from: a */
    public NoteEditText f88795a;

    /* renamed from: b */
    public boolean f88796b;

    /* renamed from: c */
    public NoteContainer f88797c;

    /* renamed from: d */
    public NoteView f88798d;

    /* renamed from: e */
    public Button f88799e;

    /* renamed from: f */
    public InterfaceC23768j f88800f;

    /* renamed from: g */
    public TagLayer f88801g;

    /* renamed from: h */
    public View.OnClickListener f88802h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.TagEditor$a */
    public class ViewOnClickListenerC23758a implements View.OnClickListener {
        public ViewOnClickListenerC23758a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C25727R.id.btn_note_tag_del) {
                TagEditor.this.f88801g.mo95904b();
                if (TagEditor.this.f88800f != null) {
                    TagEditor.this.f88800f.onDelete();
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public TagEditor(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88802h = new ViewOnClickListenerC23758a();
        m96106d();
    }

    /* renamed from: d */
    public void m96106d() {
        this.f88796b = false;
        ((LayoutInflater) getContext().getSystemService("layout_inflater")).inflate(C25727R.layout.tagedt, this);
        NoteEditText noteEditText = (NoteEditText) findViewById(C25727R.id.mTagText);
        this.f88795a = noteEditText;
        noteEditText.setLineColor(Color.rgb(InterfaceC32369r.f125201f1, InterfaceC32369r.f125201f1, InterfaceC32369r.f125201f1));
        Button button = (Button) findViewById(C25727R.id.btn_note_tag_del);
        this.f88799e = button;
        button.setOnClickListener(this.f88802h);
    }

    /* renamed from: e */
    public boolean m96107e() {
        return this.f88796b;
    }

    /* renamed from: f */
    public void m96108f() {
        TagLayer tagLayer = this.f88801g;
        if (tagLayer == null) {
            return;
        }
        tagLayer.f88823c = this.f88795a.getText().toString();
        setTitle(this.f88801g);
        this.f88801g.m96119k();
        m96105c();
    }

    public void setNewAdd(boolean isNewAdd) {
        this.f88796b = isNewAdd;
    }

    public void setNoteContainer(NoteContainer container) {
        this.f88797c = container;
    }

    public void setNoteMenuAction(InterfaceC23768j noteMenuAction) {
        this.f88800f = noteMenuAction;
    }

    public void setNoteView(NoteView nv2) {
        this.f88798d = nv2;
    }

    public void setTarget(TagLayer tag) {
        this.f88801g = tag;
        this.f88795a.setText(tag.f88823c);
    }

    public void setTitle(TagLayer tl2) {
        if (tl2.f88823c.length() <= 5) {
            tl2.f88821a.setText(tl2.f88823c);
            return;
        }
        tl2.f88821a.setText(tl2.f88823c.substring(0, 5) + " ...");
    }

    /* renamed from: c */
    public final void m96105c() {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 1) {
            m96108f();
        }
        return true;
    }

    public TagEditor(Context context) {
        super(context);
        this.f88802h = new ViewOnClickListenerC23758a();
        m96106d();
    }
}
