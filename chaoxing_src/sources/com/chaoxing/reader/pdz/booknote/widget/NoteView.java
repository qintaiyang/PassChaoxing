package com.chaoxing.reader.pdz.booknote.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.chaoxing.reader.C23502R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.List;
import p1059wq.C41223a;
import p1095xq.AbstractC41454a;
import p1095xq.C41459f;
import p1131yq.C41755b;
import p1131yq.C41756c;
import p1131yq.C41758e;
import p1165zq.C41974g;
import p1165zq.InterfaceC41968a;
import p1165zq.InterfaceC41972e;
import p929rq.C39601i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteView extends RelativeLayout implements InterfaceC41972e {

    /* renamed from: n */
    public static final String f89236n = "PdgNoteView";

    /* renamed from: a */
    public C41755b f89237a;

    /* renamed from: b */
    public C41756c f89238b;

    /* renamed from: c */
    public Point f89239c;

    /* renamed from: d */
    public float f89240d;

    /* renamed from: e */
    public float f89241e;

    /* renamed from: f */
    public AbstractC41454a f89242f;

    /* renamed from: g */
    public AbstractC41454a f89243g;

    /* renamed from: h */
    public boolean f89244h;

    /* renamed from: i */
    public Bitmap f89245i;

    /* renamed from: j */
    public C41974g f89246j;

    /* renamed from: k */
    public InterfaceC23821d f89247k;

    /* renamed from: l */
    public InterfaceC23822e f89248l;

    /* renamed from: m */
    public C41974g.a f89249m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteView$a */
    public class C23818a extends C41974g.b {
        public C23818a() {
        }

        @Override // p1165zq.C41974g.b, p1165zq.C41974g.a
        /* renamed from: B7 */
        public void mo96566B7(MotionEvent e11) {
            if (NoteView.this.f89244h) {
                return;
            }
            if (NoteView.this.f89237a.f151394a != 2) {
                C41758e c41758eM168853b = NoteView.this.f89237a.m168853b();
                NoteView.this.f89242f = C41223a.m166657a(c41758eM168853b);
                NoteView.this.f89242f.mo167805l(c41758eM168853b);
                NoteView.this.f89242f.mo167800g(NoteView.this.f89237a.m168854c());
                NoteView.this.f89242f.mo167802i(NoteView.this.f89237a.m168852a());
                NoteView.this.f89242f.mo167815w(NoteView.this.mo96563g(e11.getX()), NoteView.this.mo96564h(e11.getY()));
            }
            if (NoteView.this.f89242f != null) {
                NoteView.this.f89242f.mo167817y(NoteView.this.mo96563g(e11.getX()), NoteView.this.mo96564h(e11.getY()));
                NoteView noteView = NoteView.this;
                noteView.m96550E(noteView.f89242f);
                NoteView noteView2 = NoteView.this;
                noteView2.f89240d = noteView2.mo96563g(e11.getX());
                NoteView noteView3 = NoteView.this;
                noteView3.f89241e = noteView3.mo96564h(e11.getY());
            }
        }

        @Override // p1165zq.C41974g.b, p1165zq.C41974g.a
        /* renamed from: d5 */
        public void mo96567d5(MotionEvent e11) {
            if (NoteView.this.f89244h) {
                NoteView.this.f89244h = false;
                NoteView.this.m96556K();
                NoteView noteView = NoteView.this;
                noteView.mo96558b(noteView.f89243g);
                return;
            }
            if (NoteView.this.f89242f != null) {
                float fMo96563g = NoteView.this.mo96563g(e11.getX());
                float fMo96564h = NoteView.this.mo96564h(e11.getY());
                if (fMo96563g < 0.0f) {
                    fMo96563g = 0.0f;
                } else if (fMo96563g > NoteView.this.getNoteMaxWidth()) {
                    fMo96563g = NoteView.this.getNoteMaxWidth();
                }
                if (fMo96564h < 0.0f) {
                    fMo96564h = 0.0f;
                } else if (fMo96564h > NoteView.this.getNoteMaxHeight()) {
                    fMo96564h = NoteView.this.getNoteMaxHeight();
                }
                NoteView.this.f89242f.mo167818z(NoteView.this.f89240d, NoteView.this.f89241e, fMo96563g, fMo96564h);
                NoteView.this.f89242f.refresh();
                NoteView noteView2 = NoteView.this;
                noteView2.mo96559c(noteView2.f89242f);
                NoteView.this.f89242f = null;
            }
        }

        @Override // p1165zq.C41974g.b, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            if (NoteView.this.f89243g == null) {
                NoteView.this.m96555J();
            } else {
                if (NoteView.this.f89243g.mo167801h(NoteView.this.mo96563g(e11.getX()), NoteView.this.mo96564h(e11.getY()))) {
                    NoteView.this.f89244h = true;
                    return false;
                }
                NoteView.this.f89243g.setSelected(false);
                NoteView.this.f89243g.refresh();
                NoteView.this.f89244h = false;
                NoteView.this.m96555J();
            }
            NoteView noteView = NoteView.this;
            noteView.f89240d = noteView.mo96563g(e11.getX());
            NoteView noteView2 = NoteView.this;
            noteView2.f89241e = noteView2.mo96564h(e11.getY());
            return false;
        }

        @Override // p1165zq.C41974g.b, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            if (NoteView.this.f89244h) {
                NoteView.this.m96555J();
                if (NoteView.this.f89243g != null) {
                    NoteView.this.f89243g.mo167813u(((-distanceX) / NoteView.this.f89238b.f151400c) * NoteView.this.f89238b.f151401d, ((-distanceY) / NoteView.this.f89238b.f151400c) * NoteView.this.f89238b.f151401d);
                    NoteView.this.f89243g.mo167803j();
                }
                return true;
            }
            if (NoteView.this.f89242f != null) {
                float fMo96563g = NoteView.this.mo96563g(e22.getX());
                float fMo96564h = NoteView.this.mo96564h(e22.getY());
                if (fMo96563g < 0.0f) {
                    fMo96563g = 0.0f;
                } else if (fMo96563g > NoteView.this.getNoteMaxWidth()) {
                    fMo96563g = NoteView.this.getNoteMaxWidth();
                }
                if (fMo96564h < 0.0f) {
                    fMo96564h = 0.0f;
                } else if (fMo96564h > NoteView.this.getNoteMaxHeight()) {
                    fMo96564h = NoteView.this.getNoteMaxHeight();
                }
                NoteView.this.f89242f.mo167818z(NoteView.this.f89240d, NoteView.this.f89241e, fMo96563g, fMo96564h);
                NoteView.this.f89240d = fMo96563g;
                NoteView.this.f89241e = fMo96564h;
                NoteView.this.f89242f.refresh();
            }
            return true;
        }

        @Override // p1165zq.C41974g.b, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e11) {
            if (NoteView.this.m96554I(e11)) {
                return true;
            }
            if (NoteView.this.f89237a.f151394a == 2) {
                if (!(NoteView.this.f89242f instanceof C41459f) && !(NoteView.this.f89243g instanceof C41459f)) {
                    C41758e c41758eM168853b = NoteView.this.f89237a.m168853b();
                    NoteView.this.f89242f = C41223a.m166657a(c41758eM168853b);
                    NoteView.this.f89242f.mo167805l(c41758eM168853b);
                    NoteView.this.f89242f.mo167814v(NoteView.this.m96553H());
                    NoteView.this.f89242f.mo167815w(NoteView.this.mo96563g(e11.getX()), NoteView.this.mo96564h(e11.getY()));
                    NoteView noteView = NoteView.this;
                    noteView.f89243g = noteView.f89242f;
                    NoteView.this.f89244h = true;
                    NoteView noteView2 = NoteView.this;
                    noteView2.m96550E(noteView2.f89242f);
                    NoteView noteView3 = NoteView.this;
                    noteView3.mo96559c(noteView3.f89242f);
                    NoteView.this.m96556K();
                    return true;
                }
                NoteView.this.m96555J();
                NoteView.this.f89242f = null;
            }
            NoteView.this.f89243g = null;
            NoteView.this.f89244h = false;
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteView$b */
    public class ViewOnClickListenerC23819b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteSubView f89251a;

        public ViewOnClickListenerC23819b(final NoteSubView val$noteSubView) {
            this.f89251a = val$noteSubView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteView.this.f89243g = this.f89251a.getNote();
            NoteView.this.m96556K();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteView$c */
    public class RunnableC23820c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$notes;

        public RunnableC23820c(final List val$notes) {
            this.val$notes = val$notes;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteView.this.reset();
            for (AbstractC41454a abstractC41454a : this.val$notes) {
                abstractC41454a.mo167814v(NoteView.this.m96553H());
                abstractC41454a.mo167807o(abstractC41454a.mo167816x());
                NoteSubView noteSubViewM96526d = new NoteSubView(NoteView.this.getContext()).m96525c(NoteView.this.f89239c.x).m96524b(NoteView.this.f89239c.y).m96528f(NoteView.this.f89238b).m96527e(abstractC41454a).m96526d();
                abstractC41454a.mo167797d(noteSubViewM96526d);
                NoteView.this.m96551F(noteSubViewM96526d);
                NoteView.this.addView(noteSubViewM96526d);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteView$d */
    public interface InterfaceC23821d {
        /* renamed from: a */
        void mo96568a();

        /* renamed from: b */
        void mo96569b(InterfaceC41968a note);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.booknote.widget.NoteView$e */
    public interface InterfaceC23822e {
        /* renamed from: a */
        void mo96333a(AbstractC41454a note);

        /* renamed from: b */
        void mo96334b(AbstractC41454a note);

        /* renamed from: c */
        void mo96335c(AbstractC41454a note);
    }

    public NoteView(Context context) {
        this(context, null);
    }

    public NoteView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNoteMaxHeight() {
        return (int) (this.f89239c.y * this.f89238b.f151400c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getNoteMaxWidth() {
        return (int) (this.f89239c.x * this.f89238b.f151400c);
    }

    /* renamed from: E */
    public final void m96550E(AbstractC41454a note) {
        NoteSubView noteSubViewM96526d = new NoteSubView(getContext()).m96525c(this.f89239c.x).m96524b(this.f89239c.y).m96528f(this.f89238b).m96527e(note).m96526d();
        note.mo167797d(noteSubViewM96526d);
        m96551F(noteSubViewM96526d);
        addView(noteSubViewM96526d, 0);
    }

    /* renamed from: H */
    public final Bitmap m96553H() {
        if (this.f89245i == null) {
            this.f89245i = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C23502R.drawable.lib_reader_pdz_note_tag_icon_yellow);
        }
        return this.f89245i;
    }

    /* renamed from: J */
    public final void m96555J() {
        InterfaceC23821d interfaceC23821d = this.f89247k;
        if (interfaceC23821d != null) {
            interfaceC23821d.mo96568a();
        }
    }

    /* renamed from: K */
    public final void m96556K() {
        InterfaceC23821d interfaceC23821d = this.f89247k;
        if (interfaceC23821d != null) {
            AbstractC41454a abstractC41454a = this.f89243g;
            if (abstractC41454a == null) {
                AbstractC41454a abstractC41454a2 = this.f89242f;
                if (abstractC41454a2 instanceof C41459f) {
                    interfaceC23821d.mo96569b(abstractC41454a2);
                    return;
                }
            }
            if (abstractC41454a != null) {
                interfaceC23821d.mo96569b(abstractC41454a);
            }
        }
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: a */
    public void mo96557a(AbstractC41454a note) {
        removeView(note.f150758m);
        InterfaceC23822e interfaceC23822e = this.f89248l;
        if (interfaceC23822e != null) {
            interfaceC23822e.mo96333a(note);
        }
        this.f89244h = false;
        this.f89243g = null;
        this.f89242f = null;
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: b */
    public void mo96558b(AbstractC41454a note) {
        InterfaceC23822e interfaceC23822e = this.f89248l;
        if (interfaceC23822e != null) {
            interfaceC23822e.mo96334b(note);
        }
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: c */
    public void mo96559c(AbstractC41454a note) {
        InterfaceC23822e interfaceC23822e = this.f89248l;
        if (interfaceC23822e != null) {
            interfaceC23822e.mo96335c(note);
        }
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: d */
    public void mo96560d(final int position, final List<AbstractC41454a> notes) {
        if (notes == null || notes.isEmpty()) {
            return;
        }
        postDelayed(new RunnableC23820c(notes), 100L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        C41755b c41755b = this.f89237a;
        if (c41755b != null && c41755b.m168855d()) {
            return this.f89246j.m170003d(event);
        }
        m96555J();
        this.f89243g = null;
        return super.dispatchTouchEvent(event);
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: e */
    public void mo96561e(float pivotX, float pivotY) {
        C41756c c41756c = this.f89238b;
        this.f89238b.f151398a = ((getWidth() * 1.0f) / 2.0f) - (pivotX * c41756c.f151400c);
        c41756c.f151399b = ((getHeight() * 1.0f) / 2.0f) - (pivotY * this.f89238b.f151400c);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            ((NoteSubView) getChildAt(i11)).m96528f(this.f89238b).m96526d();
        }
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: f */
    public void mo96562f() {
        AbstractC41454a abstractC41454a = this.f89243g;
        if (abstractC41454a != null) {
            abstractC41454a.setSelected(false);
            this.f89243g.refresh();
            InterfaceC23821d interfaceC23821d = this.f89247k;
            if (interfaceC23821d != null) {
                interfaceC23821d.mo96568a();
            }
        }
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: g */
    public float mo96563g(float touchX) {
        C41756c c41756c = this.f89238b;
        return ((touchX - c41756c.f151398a) / c41756c.f151400c) * c41756c.f151401d;
    }

    @Override // p1165zq.InterfaceC41972e
    public RectF getLimitRectF() {
        return new RectF();
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: h */
    public float mo96564h(float touchY) {
        C41756c c41756c = this.f89238b;
        return ((touchY - c41756c.f151399b) / c41756c.f151400c) * c41756c.f151401d;
    }

    @Override // p1165zq.InterfaceC41972e
    /* renamed from: i */
    public void mo96565i(float transX, float transY) {
        C41756c c41756c = this.f89238b;
        c41756c.f151398a = transX;
        c41756c.f151399b = transY;
    }

    @Override // p1165zq.InterfaceC41972e
    public void setConfig(C41755b config) {
        this.f89237a = config;
    }

    public void setImgInitSize(Point size) {
        this.f89239c = size;
    }

    @Override // p1165zq.InterfaceC41972e
    public void setNoteScale(float scale) {
        this.f89238b.f151400c = scale;
    }

    public void setOnNoteMenuListener(InterfaceC23821d onNoteMenuListener) {
        this.f89247k = onNoteMenuListener;
    }

    public void setOnNoteSettingListener(InterfaceC23822e onNoteSettingListener) {
        this.f89248l = onNoteSettingListener;
    }

    public NoteView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f89249m = new C23818a();
        setKeepScreenOn(true);
        setFocusableInTouchMode(true);
        C41756c c41756c = new C41756c();
        this.f89238b = c41756c;
        c41756c.f151401d = 1.0f;
        c41756c.f151400c = 1.0f;
        this.f89246j = new C41974g(context, this.f89249m);
    }

    /* renamed from: F */
    public final void m96551F(NoteSubView noteSubView) {
        if (noteSubView.getNote() instanceof C41459f) {
            noteSubView.setOnClickListener(new ViewOnClickListenerC23819b(noteSubView));
        }
    }

    /* renamed from: G */
    public final boolean m96552G(int x11, int y11) {
        C39601i.m160753b().m160759e();
        return false;
    }

    /* renamed from: I */
    public final boolean m96554I(MotionEvent e11) {
        int childCount = getChildCount();
        boolean z11 = false;
        for (int i11 = 0; i11 < childCount; i11++) {
            AbstractC41454a note = ((NoteSubView) getChildAt(i11)).getNote();
            note.setSelected(false);
            if (!z11 && note.mo167801h(mo96563g(e11.getX()), mo96564h(e11.getY()))) {
                if (note == this.f89243g) {
                    note.setSelected(false);
                    note.refresh();
                    this.f89243g = null;
                    m96555J();
                } else {
                    note.setSelected(true);
                    note.refresh();
                    this.f89243g = note;
                    m96556K();
                }
                z11 = true;
            }
        }
        return z11;
    }

    @Override // p1165zq.InterfaceC41972e
    public void reset() {
        removeAllViews();
        m96555J();
        AbstractC41454a abstractC41454a = this.f89243g;
        if (abstractC41454a != null) {
            abstractC41454a.setSelected(false);
        }
        this.f89243g = null;
        this.f89244h = false;
        this.f89242f = null;
        this.f89241e = 0.0f;
        this.f89240d = 0.0f;
    }
}
