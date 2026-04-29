package com.chaoxing.reader.pdz;

import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.pdz.booknote.widget.NoteView;
import com.chaoxing.reader.pdz.booknote.widget.NoteWrapperView;
import com.chaoxing.reader.pdz.widget.BookPageLayout;
import com.chaoxing.reader.pdz.widget.PageScaleImageView;
import com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView;
import p1095xq.AbstractC41454a;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookPageViewHolder extends RecyclerView.ViewHolder implements BookSubsamplingScaleImageView.OnStateChangedListener, View.OnTouchListener, NoteView.InterfaceC23822e {

    /* renamed from: a */
    public BookPageLayout f89072a;

    /* renamed from: b */
    public PageScaleImageView f89073b;

    /* renamed from: c */
    public NoteWrapperView f89074c;

    /* renamed from: d */
    public NoteView f89075d;

    /* renamed from: e */
    public View f89076e;

    /* renamed from: f */
    public GestureDetector f89077f;

    /* renamed from: g */
    public C23775a f89078g;

    /* renamed from: h */
    public InterfaceC23799a f89079h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.BookPageViewHolder$a */
    public class C23775a extends GestureDetector.SimpleOnGestureListener {
        public C23775a() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (BookPageViewHolder.this.f89079h != null) {
                BookPageViewHolder.this.f89079h.mo96419g();
            }
            return super.onScroll(e12, e22, distanceX, distanceY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (BookPageViewHolder.this.f89079h == null) {
                return true;
            }
            BookPageViewHolder.this.f89079h.mo96450e(e11, BookPageViewHolder.this.getAdapterPosition());
            return true;
        }
    }

    /* renamed from: l */
    private void m96332l() {
        this.f89072a = (BookPageLayout) this.itemView.findViewById(C23502R.id.rl_page_container);
        this.f89073b = (PageScaleImageView) this.itemView.findViewById(C23502R.id.ivPage);
        this.f89074c = (NoteWrapperView) this.itemView.findViewById(C23502R.id.notewrapperview);
        this.f89075d = (NoteView) this.itemView.findViewById(C23502R.id.pdg_note_board);
        this.f89076e = this.itemView.findViewById(C23502R.id.pb_loading);
        this.f89073b.setDebug(false);
        this.f89073b.setMinimumScaleType(3);
        this.f89073b.setBackgroundResource(C23502R.color.lib_reader_color_pdz_page_bg);
        this.f89077f = new GestureDetector(this.itemView.getContext(), this.f89078g);
    }

    @Override // com.chaoxing.reader.pdz.booknote.widget.NoteView.InterfaceC23822e
    /* renamed from: a */
    public void mo96333a(AbstractC41454a note) {
        InterfaceC23799a interfaceC23799a = this.f89079h;
        if (interfaceC23799a != null) {
            interfaceC23799a.mo96415a(note);
        }
    }

    @Override // com.chaoxing.reader.pdz.booknote.widget.NoteView.InterfaceC23822e
    /* renamed from: b */
    public void mo96334b(AbstractC41454a note) {
        InterfaceC23799a interfaceC23799a = this.f89079h;
        if (interfaceC23799a != null) {
            interfaceC23799a.mo96416b(note);
        }
    }

    @Override // com.chaoxing.reader.pdz.booknote.widget.NoteView.InterfaceC23822e
    /* renamed from: c */
    public void mo96335c(AbstractC41454a note) {
        InterfaceC23799a interfaceC23799a = this.f89079h;
        if (interfaceC23799a != null) {
            interfaceC23799a.mo96417c(note);
        }
    }

    /* renamed from: m */
    public void m96336m(InterfaceC23799a bookListListener) {
        this.f89079h = bookListListener;
    }

    @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnStateChangedListener
    public void onCenterChanged(PointF newCenter, int origin) {
        PointF pointFM96747e = this.f89073b.m96747e(newCenter);
        if (pointFM96747e != null) {
            this.f89075d.mo96561e(pointFM96747e.x, pointFM96747e.y);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnStateChangedListener
    public void onScaleChanged(float newScale, int origin) {
        float fM96748f = this.f89073b.m96748f(newScale);
        C39601i.m160753b().m160765m(fM96748f);
        this.f89075d.setNoteScale(fM96748f);
        InterfaceC23799a interfaceC23799a = this.f89079h;
        if (interfaceC23799a != null) {
            interfaceC23799a.mo96420h(getAdapterPosition(), fM96748f);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v11, MotionEvent event) {
        return this.f89077f.onTouchEvent(event);
    }

    public BookPageViewHolder(View itemView) {
        super(itemView);
        this.f89078g = new C23775a();
        m96332l();
        m96331k();
    }

    /* renamed from: k */
    private void m96331k() {
        this.f89072a.setPosition(getAdapterPosition());
        this.f89072a.setPdgBookListListener(this.f89079h);
        this.f89073b.setOnStateChangedListener(this);
        this.f89073b.setOnTouchListener(this);
        this.f89075d.setOnNoteSettingListener(this);
    }
}
