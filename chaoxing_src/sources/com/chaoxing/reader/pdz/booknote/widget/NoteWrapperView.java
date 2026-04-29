package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.booknote.widget.NoteView;
import p1165zq.InterfaceC41968a;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteWrapperView extends RelativeLayout implements NoteView.InterfaceC23821d {

    /* renamed from: a */
    public NoteMenuView f89253a;

    /* renamed from: b */
    public NoteView f89254b;

    /* renamed from: c */
    public int f89255c;

    public NoteWrapperView(Context context) {
        this(context, null);
    }

    public NoteWrapperView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: c */
    public void m96570c() {
        NoteMenuView noteMenuView = this.f89253a;
        if (noteMenuView != null) {
            noteMenuView.m96508c();
            this.f89253a = null;
        }
    }

    /* renamed from: d */
    public final void m96571d() {
        this.f89254b.setOnNoteMenuListener(this);
    }

    /* renamed from: e */
    public final void m96572e() {
        this.f89254b = (NoteView) findViewById(C23502R.id.pdg_note_board);
    }

    /* renamed from: f */
    public void m96573f(int width, int height) {
        if (width == 0 || height == 0) {
            width = this.f89255c == 1 ? C39601i.m160753b().m160763j() : C39601i.m160753b().m160762h();
            height = this.f89255c == 1 ? C39601i.m160753b().m160762h() : (int) (C39601i.m160753b().m160762h() * C39601i.m160753b().m160757c());
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        layoutParams.width = width;
        layoutParams.height = height;
        setLayoutParams(layoutParams);
    }

    public void setRotateOrientation(int orientation) {
        this.f89255c = orientation;
    }

    public NoteWrapperView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89255c = 1;
    }

    @Override // com.chaoxing.reader.pdz.booknote.widget.NoteView.InterfaceC23821d
    /* renamed from: a */
    public void mo96568a() {
        m96570c();
    }

    @Override // com.chaoxing.reader.pdz.booknote.widget.NoteView.InterfaceC23821d
    /* renamed from: b */
    public void mo96569b(InterfaceC41968a note) {
        m96574g(note);
    }

    /* renamed from: g */
    public void m96574g(InterfaceC41968a note) {
        m96570c();
        NoteMenuView noteMenuView = (NoteMenuView) LayoutInflater.from(getContext()).inflate(C23502R.layout.lib_reader_pdz_popup_triangle_view, (ViewGroup) null);
        this.f89253a = noteMenuView;
        noteMenuView.m96507b(this).m96512g(note).m96511f(C23502R.drawable.lib_reader_pdz_popup_content_bg_white).m96510e(C23502R.drawable.lib_reader_pdz_popup_arrow_down_white).m96513h();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m96572e();
        m96571d();
    }
}
