package com.chaoxing.reader.epub.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ImageView;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.reader.epub.C23618b;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.epub.InterfaceC23711x1;
import com.chaoxing.reader.epub.animation.AbstractC23615b;
import com.chaoxing.reader.epub.animation.C23614a;
import com.chaoxing.reader.epub.animation.C23616c;
import com.chaoxing.reader.epub.animation.C23617d;
import com.chaoxing.reader.epub.animation.PageAnimation;
import com.chaoxing.reader.epub.animation.PageMode;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.util.C23893r;
import java.util.ArrayList;
import java.util.List;
import p824oq.C38280k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookPageView extends AppCompatImageView {

    /* renamed from: y */
    public static final String f88197y = "BookPageView";

    /* renamed from: a */
    public EpubPage f88198a;

    /* renamed from: b */
    public C38280k f88199b;

    /* renamed from: c */
    public List<PageMark> f88200c;

    /* renamed from: d */
    public PageMark f88201d;

    /* renamed from: e */
    public EpubViewModel f88202e;

    /* renamed from: f */
    public final List<PageMark> f88203f;

    /* renamed from: g */
    public PageAnimation f88204g;

    /* renamed from: h */
    public C23618b f88205h;

    /* renamed from: i */
    public int f88206i;

    /* renamed from: j */
    public int f88207j;

    /* renamed from: k */
    public InterfaceC23696d f88208k;

    /* renamed from: l */
    public int f88209l;

    /* renamed from: m */
    public int f88210m;

    /* renamed from: n */
    public InterfaceC23711x1 f88211n;

    /* renamed from: o */
    public boolean f88212o;

    /* renamed from: p */
    public boolean f88213p;

    /* renamed from: q */
    public boolean f88214q;

    /* renamed from: r */
    public boolean f88215r;

    /* renamed from: s */
    public boolean f88216s;

    /* renamed from: t */
    public boolean f88217t;

    /* renamed from: u */
    public boolean f88218u;

    /* renamed from: v */
    public boolean f88219v;

    /* renamed from: w */
    public final PageAnimation.InterfaceC23613a f88220w;

    /* renamed from: x */
    public final GestureDetector f88221x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.BookPageView$a */
    public class C23693a implements PageAnimation.InterfaceC23613a {
        public C23693a() {
        }

        @Override // com.chaoxing.reader.epub.animation.PageAnimation.InterfaceC23613a
        /* renamed from: a */
        public boolean mo95384a() {
            return BookPageView.this.m95689q();
        }

        @Override // com.chaoxing.reader.epub.animation.PageAnimation.InterfaceC23613a
        /* renamed from: b */
        public void mo95385b() {
            BookPageView.this.m95678C();
        }

        @Override // com.chaoxing.reader.epub.animation.PageAnimation.InterfaceC23613a
        public boolean hasNext() {
            return BookPageView.this.m95688p();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.BookPageView$b */
    public class C23694b extends GestureDetector.SimpleOnGestureListener {
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e11) {
            return true;
        }

        public C23694b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            BookPageView.this.f88218u = true;
            BookPageView.this.f88211n.mo95162f(BookPageView.this, e11);
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e11) {
            BookPageView.this.f88219v = true;
            BookPageView.this.f88211n.mo95163g(BookPageView.this, e11);
            super.onLongPress(e11);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e11) {
            BookPageView.this.f88216s = true;
            BookPageView.this.f88211n.mo95164h(BookPageView.this, e11);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.BookPageView$d */
    public interface InterfaceC23696d {
        /* renamed from: T1 */
        void mo95116T1();

        /* renamed from: W2 */
        void mo95120W2();

        void cancel();

        /* renamed from: t */
        void mo95135t();
    }

    public BookPageView(Context context) {
        this(context, null);
    }

    /* renamed from: C */
    public final void m95678C() {
        this.f88217t = true;
        InterfaceC23696d interfaceC23696d = this.f88208k;
        if (interfaceC23696d != null) {
            interfaceC23696d.cancel();
        }
        C23618b c23618b = this.f88205h;
        if (c23618b != null) {
            c23618b.m95405D();
        }
    }

    /* renamed from: D */
    public final void m95679D() {
        this.f88213p = false;
        this.f88216s = false;
        this.f88217t = false;
        this.f88218u = false;
        this.f88214q = false;
        this.f88219v = false;
    }

    /* renamed from: s */
    public void m95691s() {
        C23618b c23618b;
        this.f88212o = true;
        if (this.f88206i == 0 || this.f88207j == 0 || (c23618b = this.f88205h) == null) {
            return;
        }
        c23618b.m95448z();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.widget.BookPageView$c */
    public static /* synthetic */ class C23695c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f88224a;

        static {
            int[] iArr = new int[PageMode.values().length];
            f88224a = iArr;
            try {
                iArr[PageMode.COVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f88224a[PageMode.SLIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public BookPageView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    /* renamed from: E */
    public final void m95680E(PageAnimation.Direction direction) {
        if (this.f88208k == null || this.f88204g == null) {
            return;
        }
        m95681a();
        if (direction == PageAnimation.Direction.NEXT) {
            float f11 = this.f88206i;
            float f12 = this.f88207j;
            this.f88204g.mo95381j(f11, f12);
            this.f88204g.mo95382k(f11, f12);
            boolean zM95688p = m95688p();
            this.f88204g.mo95380i(direction);
            if (!zM95688p) {
                return;
            }
        } else {
            float f13 = 0;
            float f14 = this.f88207j;
            this.f88204g.mo95381j(f13, f14);
            this.f88204g.mo95382k(f13, f14);
            this.f88204g.mo95380i(direction);
            if (!m95689q()) {
                return;
            }
        }
        this.f88204g.mo95383l();
        postInvalidate();
    }

    /* renamed from: a */
    public void m95681a() {
        PageAnimation pageAnimation = this.f88204g;
        if (pageAnimation != null) {
            pageAnimation.mo95372a();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        PageAnimation pageAnimation = this.f88204g;
        if (pageAnimation != null) {
            pageAnimation.mo95379h();
        }
        super.computeScroll();
    }

    public EpubPage getEpubPage() {
        return this.f88198a;
    }

    public List<PageMark> getMarkList() {
        return this.f88200c;
    }

    public Bitmap getNextBitmap() {
        return this.f88204g.mo95376e();
    }

    public List<PageMark> getOpenedShareNoteList() {
        return this.f88203f;
    }

    public int getStyle() {
        return this.f88202e.m95276u().m95578o().m95359m();
    }

    @MainThread
    /* renamed from: j */
    public void m95682j(PageMark mark) {
        this.f88200c.add(mark);
    }

    /* renamed from: k */
    public void m95683k() {
        m95680E(PageAnimation.Direction.NEXT);
    }

    /* renamed from: l */
    public void m95684l() {
        m95680E(PageAnimation.Direction.PRE);
    }

    /* renamed from: m */
    public final void m95685m(Canvas canvas) {
        C23618b c23618b;
        PageMark pageMark;
        this.f88204g.mo95374c(canvas);
        if (this.f88199b != null && m95693v() && (pageMark = this.f88201d) != null) {
            this.f88199b.mo158003a(this, canvas, pageMark);
        }
        if (!this.f88214q || m95693v() || (c23618b = this.f88205h) == null) {
            return;
        }
        c23618b.m95426d(false);
    }

    /* renamed from: n */
    public void m95686n(Bitmap contentBitmap, boolean showBookMarksIcon) {
        PageAnimation pageAnimation;
        if (!this.f88212o || (pageAnimation = this.f88204g) == null) {
            return;
        }
        if (pageAnimation instanceof C23616c) {
            ((C23616c) pageAnimation).m95400y(false);
        } else if (pageAnimation instanceof C23614a) {
            ((C23614a) pageAnimation).m95389q(false);
        } else if (pageAnimation instanceof C23617d) {
            ((C23617d) pageAnimation).m95401p(false);
        }
        this.f88205h.m95430h(getNextBitmap(), contentBitmap, showBookMarksIcon);
    }

    /* renamed from: o */
    public void m95687o(Bitmap bitmap) {
        PageAnimation pageAnimation;
        if (!this.f88212o || (pageAnimation = this.f88204g) == null) {
            return;
        }
        if (pageAnimation instanceof C23616c) {
            ((C23616c) pageAnimation).m95400y(false);
        } else if (pageAnimation instanceof C23614a) {
            ((C23614a) pageAnimation).m95389q(false);
        } else if (pageAnimation instanceof C23617d) {
            ((C23617d) pageAnimation).m95401p(false);
        }
        PageAnimation pageAnimation2 = this.f88204g;
        if (pageAnimation2 instanceof AbstractC23615b) {
            ((AbstractC23615b) pageAnimation2).m95390m();
        }
        C23618b c23618b = this.f88205h;
        if (c23618b != null) {
            c23618b.m95430h(getNextBitmap(), bitmap, this.f88205h.m95433k(this.f88198a));
        }
    }

    /* renamed from: p */
    public boolean m95688p() {
        InterfaceC23696d interfaceC23696d = this.f88208k;
        if (interfaceC23696d != null) {
            interfaceC23696d.mo95116T1();
        }
        C23618b c23618b = this.f88205h;
        if (c23618b != null) {
            return c23618b.m95403B();
        }
        return false;
    }

    /* renamed from: q */
    public final boolean m95689q() {
        InterfaceC23696d interfaceC23696d = this.f88208k;
        if (interfaceC23696d != null) {
            interfaceC23696d.mo95120W2();
        }
        C23618b c23618b = this.f88205h;
        if (c23618b != null) {
            return c23618b.m95407F();
        }
        return false;
    }

    /* renamed from: r */
    public void m95690r() {
        setScaleType(ImageView.ScaleType.MATRIX);
        this.f88199b = new C38280k();
    }

    @MainThread
    public void setEditMark(PageMark editMark) {
        this.f88201d = editMark;
    }

    public void setEpubPage(EpubPage epubPage) {
        this.f88198a = epubPage;
    }

    public void setMarkList(List<PageMark> markList) {
        this.f88200c.clear();
        if (C23893r.m97227e(markList)) {
            return;
        }
        this.f88200c.addAll(markList);
    }

    public void setMarking(boolean marking) {
        this.f88215r = marking;
    }

    public void setOpenedShareNoteList(List<PageMark> list) {
        this.f88203f.clear();
        if (C23893r.m97227e(list)) {
            return;
        }
        this.f88203f.addAll(list);
    }

    public void setPageController(C23618b pageProvider) {
        this.f88205h = pageProvider;
    }

    public void setPageListener(InterfaceC23711x1 pageListener) {
        this.f88211n = pageListener;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        ImageView.ScaleType scaleType2 = ImageView.ScaleType.MATRIX;
        if (scaleType != scaleType2) {
            scaleType = scaleType2;
        }
        super.setScaleType(scaleType);
    }

    public void setTouchListener(InterfaceC23696d mTouchListener) {
        this.f88208k = mTouchListener;
    }

    public void setViewModel(EpubViewModel viewModel) {
        this.f88202e = viewModel;
    }

    /* renamed from: t */
    public void m95692t(int width, int height, PageMode pageMode) {
        this.f88206i = width;
        this.f88207j = height;
        if (width == 0 || height == 0) {
            return;
        }
        int i11 = C23695c.f88224a[pageMode.ordinal()];
        if (i11 == 1) {
            this.f88204g = new C23614a(this.f88206i, this.f88207j, this, this.f88220w, true);
        } else if (i11 != 2) {
            this.f88204g = new C23616c(this.f88206i, this.f88207j, this, this.f88220w, true);
        } else {
            this.f88204g = new C23617d(this.f88206i, this.f88207j, this, this.f88220w, true);
        }
    }

    /* renamed from: v */
    public boolean m95693v() {
        return this.f88215r;
    }

    /* renamed from: w */
    public boolean m95694w() {
        return this.f88217t;
    }

    /* renamed from: x */
    public boolean m95695x() {
        PageAnimation pageAnimation = this.f88204g;
        if (pageAnimation == null) {
            return false;
        }
        return pageAnimation.m95377f();
    }

    /* renamed from: y */
    public final boolean m95696y(MotionEvent event) {
        return Math.abs(((float) this.f88209l) - event.getX()) < 5.0f && Math.abs(((float) this.f88210m) - event.getY()) < 5.0f;
    }

    public BookPageView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.f88200c = new ArrayList();
        this.f88203f = new ArrayList();
        this.f88209l = 0;
        this.f88210m = 0;
        this.f88220w = new C23693a();
        this.f88221x = new GestureDetector(getContext(), new C23694b());
        m95690r();
    }

    /* renamed from: u */
    private boolean m95675u() {
        if (!m95693v() && !this.f88219v) {
            return false;
        }
        return true;
    }

    /* renamed from: A */
    public final void m95676A(MotionEvent event) {
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        if (m95675u()) {
            this.f88211n.mo95160d(this, event);
        }
        if (!this.f88213p && !this.f88219v && !m95693v()) {
            float f11 = scaledTouchSlop * 2;
            if (event.getY() - this.f88210m > f11 && Math.abs(this.f88209l - event.getX()) < f11) {
                this.f88213p = false;
                this.f88214q = true;
                getParent().requestDisallowInterceptTouchEvent(false);
            } else if (Math.abs(this.f88209l - event.getX()) >= f11) {
                this.f88213p = true;
                this.f88214q = false;
            }
        }
        if (this.f88213p && !this.f88219v && !m95693v() && !this.f88214q) {
            getParent().requestDisallowInterceptTouchEvent(true);
            PageAnimation pageAnimation = this.f88204g;
            if (pageAnimation != null) {
                pageAnimation.mo95378g(event);
            }
        }
    }

    /* renamed from: B */
    public final void m95677B(MotionEvent event) {
        PageAnimation pageAnimation;
        if (m95696y(event)) {
            this.f88216s = true;
        }
        this.f88211n.mo95157a(this, event);
        if (!this.f88218u && !this.f88214q && !this.f88219v && !m95693v() && !this.f88216s && (pageAnimation = this.f88204g) != null) {
            pageAnimation.mo95378g(event);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m95681a();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            super.onDraw(canvas);
            m95685m(canvas);
        } catch (Exception e11) {
            Log.e(f88197y, Log.getStackTraceString(e11));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        this.f88206i = w11;
        this.f88207j = h11;
        this.f88212o = true;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    m95676A(event);
                }
            } else {
                m95677B(event);
            }
        } else {
            m95697z(event);
        }
        return this.f88221x.onTouchEvent(event);
    }

    /* renamed from: z */
    public final void m95697z(MotionEvent event) {
        m95679D();
        this.f88209l = (int) event.getX();
        this.f88210m = (int) event.getY();
        if (m95693v()) {
            this.f88211n.mo95161e(this, event);
        }
        PageAnimation pageAnimation = this.f88204g;
        if (pageAnimation != null) {
            pageAnimation.mo95378g(event);
        }
    }
}
