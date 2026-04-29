package com.chaoxing.mobile.note.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ListView;
import com.chaoxing.android.log.C6335d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListView extends ListView {

    /* renamed from: a */
    public boolean f68871a;

    /* renamed from: b */
    public Handler f68872b;

    public NoteListView(Context context) {
        super(context);
        this.f68871a = false;
        this.f68872b = new Handler();
    }

    public void setKyebordShow(boolean kyebordShow) {
        this.f68871a = kyebordShow;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "onDraw");
    }

    @Override // android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean changed, int l11, int t11, int r11, int b11) {
        super.onLayout(changed, l11, t11, r11, b11);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "onLayout");
    }

    @Override // android.view.View
    public void scrollBy(int x11, int y11) {
        super.scrollBy(x11, y11);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "scrollBy,x=" + x11 + ",y=" + y11);
    }

    @Override // android.widget.AbsListView
    public void scrollListBy(int y11) {
        super.scrollListBy(y11);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "scrollBy,y=" + y11);
    }

    @Override // android.view.View
    public void scrollTo(int x11, int y11) {
        super.scrollTo(x11, y11);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "scrollTo,x=" + x11 + ",y=" + y11);
    }

    @Override // android.widget.ListView, android.widget.AdapterView
    public void setSelection(int position) {
        super.setSelection(position);
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "setSelection,position=" + position);
    }

    @Override // android.widget.AbsListView
    public void setSelectionFromTop(int position, int y11) {
        C6335d.m22919d().mo22909i("CreateNoteFragmentNew", "setSelectionFromTop,position=" + position + ",y=" + y11 + ",isKyebordShow=" + this.f68871a);
        super.setSelectionFromTop(position, y11);
    }

    public NoteListView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f68871a = false;
        this.f68872b = new Handler();
    }

    public NoteListView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f68871a = false;
        this.f68872b = new Handler();
    }
}
