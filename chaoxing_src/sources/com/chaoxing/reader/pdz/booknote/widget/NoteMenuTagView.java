package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.booknote.widget.NoteMenuView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import p501d1.InterfaceC32369r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteMenuTagView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    public NoteEditText f89204a;

    /* renamed from: b */
    public ImageView f89205b;

    /* renamed from: c */
    public NoteMenuView.InterfaceC23814b f89206c;

    public NoteMenuTagView(Context context) {
        this(context, null);
    }

    public NoteMenuTagView(Context context, AttributeSet attrs) {
        super(context, attrs);
        View.inflate(context, C23502R.layout.lib_reader_pdz_view_book_note_tag, this);
        NoteEditText noteEditText = (NoteEditText) findViewById(C23502R.id.mTagText);
        this.f89204a = noteEditText;
        noteEditText.setLineColor(Color.rgb(InterfaceC32369r.f125201f1, InterfaceC32369r.f125201f1, InterfaceC32369r.f125201f1));
        ImageView imageView = (ImageView) findViewById(C23502R.id.btn_note_tag_del);
        this.f89205b = imageView;
        imageView.setOnClickListener(this);
    }

    public String getContent() {
        return this.f89204a.getText().toString();
    }

    public void setContent(String text) {
        this.f89204a.setText(text);
    }

    public void setOnNoteMenuActionListener(NoteMenuView.InterfaceC23814b onNoteMenuActionListener) {
        this.f89206c = onNoteMenuActionListener;
    }

    /* renamed from: a */
    public final void m96505a() {
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NoteMenuView.InterfaceC23814b interfaceC23814b;
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C23502R.id.btn_note_tag_del && (interfaceC23814b = this.f89206c) != null) {
            interfaceC23814b.onDelete();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m96505a();
    }
}
