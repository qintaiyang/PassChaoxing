package com.chaoxing.reader.bookreader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Handler;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.dao.InterfaceC6831d;
import com.chaoxing.dao.SqliteBookDao;
import com.chaoxing.document.Book;
import com.chaoxing.reader.document.BitmapData;
import com.chaoxing.reader.document.BitmapInfo;
import com.chaoxing.reader.document.PageInfo;
import com.chaoxing.reader.document.PageOutDataInfo;
import com.chaoxing.reader.document.bookCatelog;
import com.chaoxing.reader.util.C23876b;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23509b {

    /* renamed from: w */
    public static int f87329w = 1;

    /* renamed from: x */
    public static int f87330x = 2;

    /* renamed from: y */
    public static int f87331y = 3;

    /* renamed from: a */
    public C23510c f87332a;

    /* renamed from: b */
    public C23876b f87333b;

    /* renamed from: c */
    public AbstractGestureDetectorOnGestureListenerC23516i f87334c;

    /* renamed from: e */
    public d f87336e;

    /* renamed from: o */
    public C23512e f87346o;

    /* renamed from: r */
    public boolean f87349r;

    /* renamed from: s */
    public InterfaceC6831d f87350s;

    /* renamed from: t */
    public boolean f87351t;

    /* renamed from: v */
    public boolean f87353v;

    /* renamed from: d */
    public int f87335d = 0;

    /* renamed from: f */
    public PointF f87337f = new PointF(-1.0f, -1.0f);

    /* renamed from: g */
    public PointF f87338g = new PointF(-1.0f, -1.0f);

    /* renamed from: h */
    public boolean f87339h = false;

    /* renamed from: i */
    public boolean f87340i = false;

    /* renamed from: j */
    public boolean f87341j = false;

    /* renamed from: k */
    public Object f87342k = new Object();

    /* renamed from: l */
    public boolean f87343l = false;

    /* renamed from: m */
    public Integer f87344m = 0;

    /* renamed from: n */
    public Object f87345n = new Object();

    /* renamed from: p */
    public int f87347p = 0;

    /* renamed from: q */
    public int f87348q = 0;

    /* renamed from: u */
    public Handler f87352u = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.b$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23509b.this.f87334c.m94778C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.b$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23509b.this.f87334c.m94778C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.bookreader.b$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C23509b.this.f87334c.m94778C();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.b$d */
    public class d extends Thread {
        private boolean isReDraw;

        /* JADX WARN: Code restructure failed: missing block: B:175:0x0295, code lost:
        
            throw r2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        
            r2 = move-exception;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private void loadBook() {
            while (!isStopLoad()) {
                try {
                    if (C23509b.this.f87341j) {
                        try {
                            synchronized (C23509b.this.f87332a) {
                                C23509b.this.f87332a.wait();
                            }
                        } catch (InterruptedException e11) {
                            C6335d.m22919d().mo22908e("BookPageLoader1", (String) null, e11);
                        }
                    } else {
                        synchronized (C23509b.this.f87342k) {
                            try {
                                synchronized (C23509b.this.f87345n) {
                                    if (C23509b.this.f87344m.intValue() != 0) {
                                        C23509b c23509b = C23509b.this;
                                        c23509b.f87332a.m94661n(c23509b.f87344m.intValue());
                                        C23509b c23509b2 = C23509b.this;
                                        C23509b.m94610n(c23509b2, c23509b2.f87344m.intValue());
                                        C23509b.this.f87344m = 0;
                                    }
                                }
                                if (!isReLoad()) {
                                    C23509b c23509b3 = C23509b.this;
                                    boolean z11 = c23509b3.f87353v;
                                    c23509b3.f87353v = false;
                                    if (!c23509b3.m94628M(0, z11) && C23509b.this.f87346o.m94702B() && C23509b.this.f87346o.f87401R == 2 && C23509b.this.f87332a.m94659k().pageNo > 0) {
                                        int iM96956a0 = C23509b.this.f87333b.m96956a0();
                                        if (iM96956a0 == C23509b.f87329w) {
                                            synchronized (C23509b.this.f87345n) {
                                                C23509b c23509b4 = C23509b.this;
                                                c23509b4.f87344m = Integer.valueOf(c23509b4.f87344m.intValue() + 1);
                                            }
                                        } else if (iM96956a0 == C23509b.f87330x) {
                                            synchronized (C23509b.this.f87345n) {
                                                C23509b c23509b5 = C23509b.this;
                                                c23509b5.f87344m = Integer.valueOf(c23509b5.f87344m.intValue() - 1);
                                            }
                                        }
                                    }
                                    if (!C23509b.this.f87346o.m94702B() || C23509b.this.f87346o.f87401R != 2) {
                                        C23509b.this.f87334c.m94789l(this.isReDraw);
                                    }
                                    if (C23509b.this.f87349r) {
                                        C23509b c23509b6 = C23509b.this;
                                        c23509b6.f87353v = true;
                                        c23509b6.f87349r = false;
                                    } else {
                                        if (isStopLoad()) {
                                            return;
                                        }
                                        if (!isReLoad()) {
                                            C23509b c23509b7 = C23509b.this;
                                            if (!c23509b7.f87353v) {
                                                if (c23509b7.f87344m.intValue() == 0) {
                                                    if (C23509b.this.f87332a.m94657i() >= 1) {
                                                        if (!C23509b.this.m94628M(1, false) && C23509b.this.f87346o.m94702B() && C23509b.this.f87346o.f87401R == 2 && C23509b.this.f87333b.m96956a0() == C23509b.f87330x) {
                                                            C23509b c23509b8 = C23509b.this;
                                                            c23509b8.f87348q = c23509b8.f87332a.m94659k().pageNo;
                                                        }
                                                        if (isStopLoad()) {
                                                            return;
                                                        }
                                                        if (!isReLoad()) {
                                                            C23509b c23509b9 = C23509b.this;
                                                            if (!c23509b9.f87353v) {
                                                                if (c23509b9.f87344m.intValue() != 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (C23509b.this.f87332a.m94658j() >= 1) {
                                                        if (!C23509b.this.m94628M(-1, false) && C23509b.this.f87346o.m94702B() && C23509b.this.f87346o.f87401R == 2 && C23509b.this.f87333b.m96956a0() == C23509b.f87329w) {
                                                            C23509b c23509b10 = C23509b.this;
                                                            c23509b10.f87347p = c23509b10.f87332a.m94659k().pageNo;
                                                        }
                                                        if (isStopLoad()) {
                                                            return;
                                                        }
                                                        if (!isReLoad()) {
                                                            C23509b c23509b11 = C23509b.this;
                                                            if (!c23509b11.f87353v) {
                                                                if (c23509b11.f87344m.intValue() != 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    C23509b.this.f87334c.m94789l(this.isReDraw);
                                                    this.isReDraw = false;
                                                    if (C23509b.this.f87332a.m94657i() >= 2) {
                                                        C23509b.this.m94628M(2, false);
                                                        if (isStopLoad()) {
                                                            return;
                                                        }
                                                        if (!isReLoad()) {
                                                            C23509b c23509b12 = C23509b.this;
                                                            if (!c23509b12.f87353v) {
                                                                if (c23509b12.f87344m.intValue() != 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (C23509b.this.f87332a.m94658j() >= 2) {
                                                        C23509b.this.m94628M(-2, false);
                                                        if (isStopLoad()) {
                                                            return;
                                                        }
                                                        if (!isReLoad()) {
                                                            C23509b c23509b13 = C23509b.this;
                                                            if (!c23509b13.f87353v) {
                                                                if (c23509b13.f87344m.intValue() != 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                } catch (Throwable th2) {
                    C6335d.m22919d().mo22908e("BookPageLoader2", (String) null, th2);
                    return;
                }
            }
        }

        public d(String threadName) {
            super(threadName);
            this.isReDraw = false;
        }

        private boolean isReLoad() {
            if (C23509b.this.f87344m.intValue() == 0 && !C23509b.this.f87339h && !C23509b.this.f87343l && !C23509b.this.f87341j) {
                return false;
            }
            if (C23509b.this.f87339h) {
                this.isReDraw = true;
                C23509b.this.f87339h = false;
            }
            if (C23509b.this.f87343l) {
                C23509b.this.f87332a.m94650b();
                C23509b.this.f87343l = false;
            }
            return true;
        }

        private boolean isStopLoad() {
            return C23509b.this.f87340i;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            loadBook();
        }
    }

    /* renamed from: A */
    public C23508a m94616A() {
        return m94647z(-1);
    }

    /* renamed from: G */
    public final PageOutDataInfo m94622G(PageInfo pi2, int n11) {
        PageOutDataInfo pageOutDataInfoM96934Q;
        if (pi2 == null) {
            return null;
        }
        int i11 = this.f87346o.f87401R;
        if (i11 == 1) {
            return this.f87333b.m97030z(pi2);
        }
        if (i11 != 2) {
            return null;
        }
        int i12 = this.f87335d;
        if (n11 < i12) {
            pageOutDataInfoM96934Q = null;
            while (i12 > n11) {
                pageOutDataInfoM96934Q = this.f87333b.m97013t0();
                if (pageOutDataInfoM96934Q == null) {
                    return null;
                }
                this.f87335d--;
                i12--;
            }
        } else if (n11 > i12) {
            pageOutDataInfoM96934Q = null;
            while (i12 < n11) {
                pageOutDataInfoM96934Q = this.f87333b.m96977h0();
                if (pageOutDataInfoM96934Q == null) {
                    return null;
                }
                this.f87335d++;
                i12++;
            }
        } else {
            pageOutDataInfoM96934Q = this.f87333b.m96934Q();
        }
        this.f87335d = n11;
        return pageOutDataInfoM96934Q;
    }

    /* renamed from: L */
    public void m94627L() {
        this.f87341j = true;
        synchronized (this.f87342k) {
            C6335d.m22919d().mo22905d("BookPageLoader", "pauseLoad");
        }
    }

    /* renamed from: M */
    public final boolean m94628M(int n11, boolean replace) {
        try {
            if (this.f87351t) {
                this.f87332a.m94650b();
                this.f87351t = false;
                this.f87352u.post(new a());
            }
            C23508a c23508aM94647z = m94647z(n11);
            if (replace && n11 == 0) {
                if (c23508aM94647z == null || this.f87332a.m94658j() + this.f87332a.m94657i() <= 0) {
                    this.f87332a.m94650b();
                    this.f87352u.post(new b());
                    c23508aM94647z = null;
                } else {
                    c23508aM94647z.m94595j(true);
                    this.f87332a.m94651c();
                }
            }
            if (c23508aM94647z != null && !replace) {
                if (n11 == 0) {
                    m94640Y(c23508aM94647z.f87324e);
                }
                return true;
            }
            if (c23508aM94647z == null && !replace && this.f87332a.m94658j() + this.f87332a.m94657i() == 0) {
                this.f87332a.m94650b();
                this.f87352u.post(new c());
            }
            PageInfo pageInfoM94663p = c23508aM94647z != null ? c23508aM94647z.f87324e : this.f87332a.m94663p(n11);
            if (pageInfoM94663p == null) {
                return false;
            }
            PageOutDataInfo pageOutDataInfoM94624I = m94624I(pageInfoM94663p, n11);
            if (pageOutDataInfoM94624I == null || pageOutDataInfoM94624I.bitmapData == null) {
                pageOutDataInfoM94624I = null;
            }
            if (pageOutDataInfoM94624I == null) {
                return false;
            }
            if (pageOutDataInfoM94624I.bitmapData == null) {
                pageOutDataInfoM94624I.bitmapData = new BitmapData();
            }
            if (pageOutDataInfoM94624I.bitmapData.isEmpty()) {
                BitmapData bitmapData = pageOutDataInfoM94624I.bitmapData;
                PointF pointF = this.f87337f;
                bitmapData.setBitmap(Bitmap.createBitmap((int) pointF.x, (int) pointF.y, Bitmap.Config.RGB_565));
            }
            C23508a c23508a = new C23508a();
            c23508a.f87321b = pageOutDataInfoM94624I;
            c23508a.f87324e = pageInfoM94663p;
            BitmapInfo bitmapInfo = new BitmapInfo(this.f87346o);
            c23508a.f87322c = bitmapInfo;
            bitmapInfo.setBitmapData(pageOutDataInfoM94624I.bitmapData);
            if (this.f87346o.m94702B()) {
                bookCatelog bookcatelogM96910I = this.f87346o.f87416n.m96910I(c23508a.f87324e.pageNo);
                if (bookcatelogM96910I != null) {
                    c23508a.f87322c.setHeader(bookcatelogM96910I.title);
                }
                if (this.f87346o.f87401R == 1) {
                    c23508a.f87322c.setFooter(c23508a.f87324e.pageNo + "/" + this.f87346o.f87422t);
                }
            }
            if (c23508aM94647z != null) {
                Bitmap bitmap = c23508aM94647z.f87323d;
                BitmapInfo bitmapInfo2 = c23508aM94647z.f87322c;
                BitmapData bitmapData2 = bitmapInfo2 != null ? bitmapInfo2.mBitmapData : null;
                c23508aM94647z.f87323d = c23508a.f87322c.getBitmap();
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
                if (bitmapData2 != null) {
                    bitmapData2.clearData();
                }
            } else {
                this.f87332a.m94664q(pageInfoM94663p, c23508a);
            }
            if (c23508aM94647z == null && n11 == 0) {
                m94640Y(pageInfoM94663p);
            }
            return true;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return false;
        }
    }

    /* renamed from: N */
    public void m94629N() {
        this.f87344m = 0;
        if (this.f87346o.m94702B()) {
            this.f87343l = true;
        }
        m94626K(true);
    }

    /* renamed from: P */
    public void m94631P() {
        this.f87341j = false;
        C6335d.m22919d().mo22905d("BookPageLoader", "resumeLoad");
    }

    /* renamed from: V */
    public void m94637V(float width, float height) {
        this.f87353v = false;
        if (this.f87349r) {
            this.f87338g = new PointF(-1.0f, -1.0f);
            this.f87337f = new PointF(-1.0f, -1.0f);
            this.f87333b.m96933P1((int) width, (int) height);
        }
        if (this.f87338g.x < 0.0f) {
            C23512e c23512e = this.f87346o;
            int iMax = Math.max(c23512e.f87399P * 2, c23512e.f87400Q * 2);
            PointF pointF = this.f87338g;
            pointF.x = iMax;
            pointF.y = height;
        }
        PointF pointF2 = new PointF(width, height);
        PointF pointF3 = this.f87337f;
        float f11 = pointF3.x;
        if (f11 == pointF2.x) {
            return;
        }
        if (f11 <= 0.0f || pointF3.y <= 0.0f) {
            this.f87353v = true;
        } else if (width <= 0.0f || height <= 0.0f) {
            this.f87353v = false;
        } else {
            C23508a c23508a = this.f87346o.f87428z.mBookPageInfo;
            if (c23508a != null) {
                PointF maxSize = c23508a.f87322c.getMaxSize();
                float f12 = maxSize.x;
                if (f12 > 0.0f) {
                    float f13 = maxSize.y;
                    if (f13 > 0.0f) {
                        PointF pointF4 = this.f87337f;
                        if (pointF4.x >= f12 || pointF4.y >= f13) {
                            pointF4.set(maxSize);
                        }
                        this.f87338g.set(maxSize);
                    }
                }
                pointF2.x = Math.min(width, this.f87338g.x);
                pointF2.y = Math.min(height, this.f87338g.y);
                if (this.f87337f.x == pointF2.x) {
                    this.f87353v = false;
                } else {
                    this.f87353v = true;
                }
            }
        }
        if (this.f87353v) {
            this.f87337f = pointF2;
            this.f87333b.m96927N1((int) pointF2.x, (int) pointF2.y);
            m94629N();
        }
    }

    /* renamed from: t */
    public void m94641t() {
        this.f87353v = true;
        this.f87351t = true;
    }

    /* renamed from: w */
    public C23508a m94644w() {
        return m94647z(0);
    }

    /* renamed from: y */
    public C23508a m94646y() {
        return m94647z(1);
    }

    /* renamed from: n */
    public static /* synthetic */ int m94610n(C23509b c23509b, int i11) {
        int i12 = c23509b.f87335d - i11;
        c23509b.f87335d = i12;
        return i12;
    }

    /* renamed from: B */
    public void m94617B(int pageNo, boolean clearCaches) {
        m94618C(new PageInfo(6, pageNo), clearCaches);
    }

    /* renamed from: C */
    public void m94618C(PageInfo pi2, boolean clearCaches) {
        this.f87332a.m94672y(pi2);
        if (clearCaches) {
            m94629N();
        } else {
            this.f87344m = 0;
            m94626K(true);
        }
    }

    /* renamed from: D */
    public boolean m94619D() {
        return this.f87346o.m94702B() ? this.f87346o.f87401R == 1 ? this.f87332a.m94663p(this.f87344m.intValue() - 1) == null : this.f87347p > 0 && this.f87332a.m94663p(this.f87344m.intValue()).pageNo == this.f87347p : this.f87332a.m94663p(this.f87344m.intValue() - 1) == null;
    }

    /* renamed from: E */
    public boolean m94620E() {
        return this.f87346o.m94702B() ? this.f87346o.f87401R == 1 ? this.f87332a.m94663p(this.f87344m.intValue()).pageNo == this.f87346o.f87422t : this.f87348q > 0 && this.f87332a.m94663p(this.f87344m.intValue()).pageNo == this.f87348q : this.f87332a.m94663p(this.f87344m.intValue() + 1) == null;
    }

    /* renamed from: F */
    public boolean m94621F() {
        return this.f87336e != null;
    }

    /* renamed from: H */
    public final PageOutDataInfo m94623H(PageInfo pi2) {
        if (pi2 == null) {
            return null;
        }
        return this.f87333b.m97030z(pi2);
    }

    /* renamed from: I */
    public final PageOutDataInfo m94624I(PageInfo pi2, int n11) {
        try {
            return this.f87346o.m94702B() ? m94622G(pi2, n11) : m94623H(pi2);
        } catch (OutOfMemoryError e11) {
            e11.printStackTrace();
            this.f87332a.m94650b();
            try {
                return this.f87346o.m94702B() ? m94622G(pi2, n11) : m94623H(pi2);
            } catch (OutOfMemoryError unused) {
                return null;
            }
        }
    }

    /* renamed from: J */
    public void m94625J(int offset) {
        if (offset == 0) {
            return;
        }
        synchronized (this.f87345n) {
            this.f87344m = Integer.valueOf(this.f87344m.intValue() + offset);
        }
        m94626K(false);
    }

    /* renamed from: K */
    public void m94626K(boolean redraw) {
        int i11;
        if (this.f87340i || this.f87341j) {
            return;
        }
        if (!this.f87346o.m94702B() || (i11 = this.f87346o.f87401R) == 2 || i11 == 1) {
            this.f87339h = redraw;
            if (this.f87336e != null) {
                synchronized (this.f87332a) {
                    this.f87332a.notifyAll();
                }
            } else {
                d dVar = new d("bookLoader");
                this.f87336e = dVar;
                dVar.start();
            }
        }
    }

    /* renamed from: O */
    public void m94630O(long version) {
        this.f87332a.m94669v(version);
    }

    /* renamed from: Q */
    public void m94632Q(C23876b mBitmapManager) {
        this.f87333b = mBitmapManager;
    }

    /* renamed from: R */
    public void m94633R(InterfaceC6831d bookDao) {
        this.f87350s = bookDao;
    }

    /* renamed from: S */
    public void m94634S(C23512e mBookReaderInfo) {
        this.f87346o = mBookReaderInfo;
        this.f87332a.m94671x(mBookReaderInfo);
    }

    /* renamed from: T */
    public void m94635T(boolean orientationChanged) {
        this.f87349r = orientationChanged;
    }

    /* renamed from: U */
    public void m94636U(AbstractGestureDetectorOnGestureListenerC23516i pageMode) {
        this.f87334c = pageMode;
    }

    /* renamed from: W */
    public final void m94638W() {
        this.f87333b.m96973g();
    }

    /* renamed from: X */
    public void m94639X() {
        d dVar = this.f87336e;
        if (dVar != null && dVar.isAlive()) {
            this.f87340i = true;
            this.f87336e.interrupt();
        }
        this.f87336e = null;
        if (this.f87346o.f87409g == 1) {
            m94638W();
        }
        this.f87332a.m94650b();
    }

    /* renamed from: Y */
    public final void m94640Y(PageInfo pageInfo) {
        Book book;
        try {
            InterfaceC6831d interfaceC6831d = this.f87350s;
            if (interfaceC6831d == null || pageInfo == null || (book = interfaceC6831d.get(this.f87346o.f87412j, SqliteBookDao.BOOK_INFO_MAPPER)) == null) {
                return;
            }
            book.startPage = pageInfo.pageNo;
            book.pageNum = this.f87346o.f87422t;
            this.f87350s.update(book);
            this.f87346o.m94717Q();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: u */
    public void m94642u() {
        this.f87332a.m94650b();
    }

    /* renamed from: v */
    public C23876b m94643v() {
        return this.f87333b;
    }

    /* renamed from: x */
    public PageInfo m94645x() {
        return this.f87332a.m94663p(this.f87344m.intValue());
    }

    /* renamed from: z */
    public C23508a m94647z(int offset) {
        if (this.f87343l) {
            return null;
        }
        return this.f87332a.m94654f(offset + this.f87344m.intValue());
    }

    public C23509b(Context context) {
        this.f87332a = C23510c.m94648l(context);
    }
}
