package com.chaoxing.reader.note;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import com.chaoxing.android.widget.C6518a;
import com.fanzhou.C25727R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class TagEditorPdf extends LinearLayout {

    /* renamed from: a */
    public EditText f88804a;

    /* renamed from: b */
    public boolean f88805b;

    /* renamed from: c */
    public PdfNoteView f88806c;

    /* renamed from: d */
    public Context f88807d;

    /* renamed from: a */
    public final void m96109a() {
        ((InputMethodManager) this.f88807d.getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* renamed from: b */
    public boolean m96110b() {
        return this.f88805b;
    }

    public void setNewAdd(boolean isNewAdd) {
        this.f88805b = isNewAdd;
    }

    public void setPdfNoteView(PdfNoteView noteView) {
        this.f88806c = noteView;
    }

    public void setText(String noteText) {
        if (noteText == null) {
            return;
        }
        this.f88804a.setText(noteText);
    }

    public TagEditorPdf(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88807d = context;
        this.f88805b = false;
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.tagedt_pdf, this);
        this.f88804a = (EditText) findViewById(C25727R.id.mTagText);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (event.getAction() == 1) {
            String string = this.f88804a.getText().toString();
            if (string != null && !"".equals(string)) {
                PdfNoteView pdfNoteView = this.f88806c;
                if (pdfNoteView != null) {
                    pdfNoteView.m96052V0(string);
                }
                m96109a();
                this.f88804a.setText("");
                setVisibility(8);
            } else {
                setVisibility(8);
                m96109a();
                PdfNoteView pdfNoteView2 = this.f88806c;
                if (pdfNoteView2 != null) {
                    int i11 = pdfNoteView2.f88671G1;
                    if (i11 == 0) {
                        pdfNoteView2.m96074g1(i11);
                    } else if (i11 == 1) {
                        pdfNoteView2.m96094q1("");
                    }
                }
                Context context = this.f88807d;
                C6518a.m23606k(context, context.getResources().getString(C25727R.string.tagedit_empty)).m23623s();
            }
        }
        return true;
    }

    /* renamed from: c */
    public void m96111c(float x11, float y11, float zoomValue) {
    }
}
