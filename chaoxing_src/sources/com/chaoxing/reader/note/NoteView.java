package com.chaoxing.reader.note;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6778g;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteView extends View {

    /* renamed from: A */
    public Bitmap f88617A;

    /* renamed from: B */
    public Canvas f88618B;

    /* renamed from: C */
    public Bitmap f88619C;

    /* renamed from: D */
    public Bitmap f88620D;

    /* renamed from: E */
    public int f88621E;

    /* renamed from: F */
    public HandlerC23744e f88622F;

    /* renamed from: G */
    public DialogC23766h f88623G;

    /* renamed from: H */
    public HashMap<Integer, Integer> f88624H;

    /* renamed from: I */
    public int f88625I;

    /* renamed from: a */
    public int f88626a;

    /* renamed from: b */
    public int f88627b;

    /* renamed from: c */
    public int f88628c;

    /* renamed from: d */
    public Paint f88629d;

    /* renamed from: e */
    public float f88630e;

    /* renamed from: f */
    public float f88631f;

    /* renamed from: g */
    public float f88632g;

    /* renamed from: h */
    public float f88633h;

    /* renamed from: i */
    public float f88634i;

    /* renamed from: j */
    public float f88635j;

    /* renamed from: k */
    public float f88636k;

    /* renamed from: l */
    public float f88637l;

    /* renamed from: m */
    public NoteContainer f88638m;

    /* renamed from: n */
    public NotePopViewContainer f88639n;

    /* renamed from: o */
    public Context f88640o;

    /* renamed from: p */
    public C23764f f88641p;

    /* renamed from: q */
    public C23765g f88642q;

    /* renamed from: r */
    public boolean f88643r;

    /* renamed from: s */
    public boolean f88644s;

    /* renamed from: t */
    public boolean f88645t;

    /* renamed from: u */
    public boolean f88646u;

    /* renamed from: v */
    public boolean f88647v;

    /* renamed from: w */
    public LinkedList<C23745f> f88648w;

    /* renamed from: x */
    public Handler f88649x;

    /* renamed from: y */
    public final int f88650y;

    /* renamed from: z */
    public final int f88651z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteView$a */
    public class ViewOnClickListenerC23740a implements View.OnClickListener {
        public ViewOnClickListenerC23740a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NoteView.this.f88623G.m96209u()) {
                NoteView.this.m95968J();
                NoteView noteView = NoteView.this;
                noteView.f88634i = noteView.f88632g;
                NoteView noteView2 = NoteView.this;
                noteView2.f88635j = noteView2.f88633h;
            }
            NoteView.this.f88623G.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteView$b */
    public class ViewOnClickListenerC23741b implements View.OnClickListener {
        public ViewOnClickListenerC23741b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NoteView noteView = NoteView.this;
            noteView.f88634i = noteView.f88632g;
            NoteView noteView2 = NoteView.this;
            noteView2.f88635j = noteView2.f88633h;
            NoteView.this.f88623G.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteView$c */
    public class DialogInterfaceOnCancelListenerC23742c implements DialogInterface.OnCancelListener {
        public DialogInterfaceOnCancelListenerC23742c() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialog) {
            NoteView noteView = NoteView.this;
            noteView.f88634i = noteView.f88632g;
            NoteView noteView2 = NoteView.this;
            noteView2.f88635j = noteView2.f88633h;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteView$d */
    public class DialogInterfaceOnDismissListenerC23743d implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC23743d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            NoteView.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteView$e */
    public class HandlerC23744e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC23744e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (msg.what == 0) {
                if (NoteView.this.f88619C != null && !NoteView.this.f88619C.isRecycled()) {
                    NoteView.this.f88619C.recycle();
                    NoteView.this.f88619C = null;
                }
                if (NoteView.this.f88620D != null && !NoteView.this.f88620D.isRecycled()) {
                    NoteView.this.f88620D.recycle();
                    NoteView.this.f88620D = null;
                }
                NoteView.this.f88619C = null;
                NoteView noteView = NoteView.this;
                noteView.f88620D = NoteView.m95959z(noteView.getRootView());
                NoteView.this.f88646u = true;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.note.NoteView$f */
    public class C23745f extends Thread {
        private int delay;
        private boolean isCancled = false;

        public C23745f(int delay) {
            this.delay = delay;
        }

        public boolean isCancled() {
            return this.isCancled;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            try {
                Thread.sleep(this.delay);
                if (!NoteView.this.f88643r && !NoteView.this.f88644s && !this.isCancled) {
                    NoteView.this.f88622F.sendEmptyMessage(0);
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            synchronized (NoteView.this.f88648w) {
                NoteView.this.f88648w.remove(this);
            }
        }

        public void setCancled(boolean isCancled) {
            this.isCancled = isCancled;
        }
    }

    /* renamed from: z */
    public static Bitmap m95959z(View view) {
        view.setDrawingCacheEnabled(true);
        view.buildDrawingCache();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getDrawingCache());
        view.setDrawingCacheEnabled(false);
        return bitmapCreateBitmap;
    }

    /* renamed from: C */
    public final int m95961C(float sx2, float sy2, float ex2, float ey2) {
        float fAbs = Math.abs(ex2 - sx2);
        float fAbs2 = Math.abs(ey2 - sy2);
        if (fAbs2 == 0.0f) {
            return 0;
        }
        float f11 = fAbs2 / fAbs;
        if (f11 < 1.0f) {
            return 0;
        }
        return (fAbs == 0.0f || f11 > 1.0f) ? 1 : 2;
    }

    /* renamed from: E */
    public final Bitmap m95963E(Bitmap bmp1, Bitmap bmp2, int px2, int py2) {
        if (bmp2 == null) {
            return null;
        }
        this.f88618B.drawBitmap(bmp2, 0.0f, 0.0f, (Paint) null);
        this.f88618B.drawPoint(px2, py2, this.f88629d);
        return this.f88617A;
    }

    /* renamed from: A */
    public static int m95941A(View v11) {
        Rect rect = new Rect();
        v11.getRootView().getWindowVisibleDisplayFrame(rect);
        int i11 = rect.top;
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }

    /* renamed from: p */
    public static LayerDrawable m95957p(Bitmap bm1, Bitmap bm2) {
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{new BitmapDrawable(bm1), new BitmapDrawable(bm2)});
        layerDrawable.setLayerInset(0, 0, 0, 0, 0);
        layerDrawable.setLayerInset(1, 0, 0, 0, 0);
        return layerDrawable;
    }

    /* renamed from: y */
    public static Bitmap m95958y(Bitmap bitmap, float roundPX) {
        if (bitmap == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, roundPX, roundPX, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    /* renamed from: B */
    public final Bitmap m95960B(int x11, int y11, int width, int height) {
        Bitmap bitmap = this.f88620D;
        if (bitmap == null || x11 < 0 || y11 - this.f88621E < 0) {
            return null;
        }
        if (x11 + width > bitmap.getWidth()) {
            x11 = this.f88620D.getWidth() - width;
        }
        if ((y11 - this.f88621E) + height > this.f88620D.getHeight()) {
            y11 = (this.f88620D.getHeight() - height) + this.f88621E;
        }
        return m95958y(m95963E(null, Bitmap.createBitmap(this.f88620D, x11, y11 - this.f88621E, width, height), width / 2, height / 2), 12.0f);
    }

    /* renamed from: D */
    public final boolean m95962D() {
        this.f88632g -= this.f88638m.getPageLTPoint().x;
        this.f88633h -= this.f88638m.getPageLTPoint().y;
        this.f88634i -= this.f88638m.getPageLTPoint().x;
        this.f88635j -= this.f88638m.getPageLTPoint().y;
        float f11 = this.f88632g;
        if (f11 < 0.0f && this.f88634i < 0.0f) {
            return false;
        }
        if (f11 > this.f88638m.getCurBookWidth() && this.f88634i > this.f88638m.getCurBookWidth()) {
            return false;
        }
        if (this.f88632g < 0.0f) {
            this.f88632g = 0.0f;
        }
        if (this.f88632g > this.f88638m.getCurBookWidth()) {
            this.f88632g = this.f88638m.getCurBookWidth();
        }
        if (this.f88633h < 0.0f) {
            this.f88633h = 0.0f;
        }
        if (this.f88633h > this.f88638m.getCurBookHeight()) {
            this.f88633h = this.f88638m.getCurBookHeight();
        }
        if (this.f88634i < 0.0f) {
            this.f88634i = 0.0f;
        }
        if (this.f88635j < 0.0f) {
            this.f88635j = 0.0f;
        }
        if (this.f88634i > this.f88638m.getCurBookWidth()) {
            this.f88634i = this.f88638m.getCurBookWidth();
        }
        if (this.f88635j <= this.f88638m.getCurBookHeight()) {
            return true;
        }
        this.f88635j = this.f88638m.getCurBookHeight();
        return true;
    }

    /* renamed from: F */
    public void m95964F(Paint.Style style, Paint.Cap cap, float penWidth) {
        this.f88629d.setColor(this.f88626a);
        this.f88629d.setAntiAlias(true);
        this.f88629d.setDither(false);
        this.f88629d.setStyle(style);
        this.f88629d.setStrokeJoin(Paint.Join.ROUND);
        this.f88629d.setStrokeCap(cap);
        this.f88629d.setStrokeWidth(penWidth * this.f88631f);
    }

    /* renamed from: G */
    public final void m95965G(int ms2) {
        C23745f c23745f = new C23745f(ms2);
        this.f88648w.add(c23745f);
        c23745f.start();
    }

    /* renamed from: H */
    public void m95966H() {
        if (this.f88645t) {
            invalidate(((int) r0) - 20, ((int) r2) - 20, ((int) this.f88632g) + 20, ((int) this.f88633h) + 20);
        }
    }

    /* renamed from: I */
    public void m95967I() {
        int i11 = this.f88627b;
        if (i11 == 1) {
            m95964F(Paint.Style.FILL, Paint.Cap.ROUND, 20.0f);
            return;
        }
        if (i11 != 3) {
            if (i11 == 4) {
                m95964F(Paint.Style.FILL, Paint.Cap.ROUND, 10.0f);
                return;
            } else if (i11 != 5) {
                if (i11 != 6) {
                    return;
                }
                m95964F(Paint.Style.STROKE, Paint.Cap.ROUND, 5.0f);
                return;
            }
        }
        m95964F(Paint.Style.FILL, Paint.Cap.SQUARE, this.f88630e);
    }

    /* renamed from: J */
    public final void m95968J() {
        if (this.f88638m.f88493j.isEmpty()) {
            this.f88638m.m95885a();
        }
        NoteLayer noteLayerPop = this.f88638m.f88493j.pop();
        noteLayerPop.setmLiberalLine(this.f88641p);
        noteLayerPop.setmNoteLink(this.f88642q);
        noteLayerPop.f88539g = this.f88627b;
        noteLayerPop.setmZoomCurValue(this.f88631f);
        float f11 = this.f88632g;
        float f12 = this.f88631f;
        noteLayerPop.m95903a(f11 / f12, this.f88633h / f12, this.f88634i / f12, this.f88635j / f12, this, null, this.f88638m, this.f88639n);
        if (this.f88627b == 1) {
            noteLayerPop.setmPaintCurWidth(20.0f);
        } else {
            noteLayerPop.setmPaintCurWidth(this.f88630e);
        }
        noteLayerPop.m95908f(this.f88631f, this.f88638m.getLayerOffsetX(), this.f88638m.getLayerOffsetY());
        this.f88638m.m95886b(noteLayerPop);
    }

    /* renamed from: K */
    public void m95969K(HashMap<Integer, Integer> pageInfo, int startPage) {
        this.f88624H = pageInfo;
        this.f88625I = startPage;
    }

    /* renamed from: L */
    public boolean m95970L(float mPenWidth) {
        if (this.f88627b == 1) {
            this.f88629d.setStrokeWidth(20.0f);
        } else {
            this.f88630e = mPenWidth;
            this.f88629d.setStrokeWidth(this.f88631f * mPenWidth);
        }
        return this.f88630e == mPenWidth;
    }

    /* renamed from: M */
    public final void m95971M() {
        DialogC23766h dialogC23766h = this.f88623G;
        if (dialogC23766h == null || !dialogC23766h.isShowing()) {
            C23765g c23765g = new C23765g(getContext());
            this.f88642q = c23765g;
            c23765g.m96183k(this.f88649x);
            DialogC23766h dialogC23766h2 = new DialogC23766h(this.f88640o, C25727R.style.MyDialog);
            this.f88623G = dialogC23766h2;
            dialogC23766h2.m96212x(this.f88624H, this.f88625I);
            this.f88642q.m96187o(3);
            this.f88623G.m96208t(this.f88642q);
            this.f88623G.m96211w(new ViewOnClickListenerC23740a());
            this.f88623G.m96210v(new ViewOnClickListenerC23741b());
            this.f88623G.setCanceledOnTouchOutside(true);
            this.f88623G.setOnCancelListener(new DialogInterfaceOnCancelListenerC23742c());
            this.f88623G.setOnDismissListener(new DialogInterfaceOnDismissListenerC23743d());
            this.f88623G.show();
            C6778g.m24682d().m24683a(this.f88623G);
        }
    }

    public C23764f getmLiberalLine() {
        return this.f88641p;
    }

    public Handler getmNoteHandler() {
        return this.f88649x;
    }

    public float getmPenWidth() {
        return this.f88630e;
    }

    public float getmZoomCurValue() {
        return this.f88631f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        List<InterfaceC23763e> list;
        int i11 = this.f88627b;
        if (i11 == 0 || i11 < 0) {
            this.f88638m.f88499p = false;
            return false;
        }
        if (this.f88638m.getmPageHeight() != 0 && this.f88638m.getmPageWidth() != 0) {
            int action = event.getAction();
            if (action != 0) {
                if (action == 1) {
                    this.f88644s = true;
                    m95973r();
                    if (this.f88646u) {
                        this.f88645t = true;
                        this.f88646u = false;
                        invalidate(new Rect(((int) this.f88632g) - 50, ((int) this.f88633h) - 50, ((int) this.f88634i) + 50, ((int) this.f88635j) + 50));
                        if (this.f88627b == 5) {
                            C23764f c23764f = new C23764f();
                            this.f88641p = c23764f;
                            c23764f.m96165s(this.f88632g, this.f88633h, this.f88631f, this.f88638m.getPageLTPoint().x, this.f88638m.getPageLTPoint().y);
                        }
                    } else {
                        if (!this.f88643r && (list = this.f88639n.f88606f) != null && list.size() > 0) {
                            NotePopViewContainer notePopViewContainer = this.f88639n;
                            notePopViewContainer.setSelectedNote(notePopViewContainer.f88606f.get(0));
                            this.f88639n.m95938j((int) this.f88634i, (int) this.f88635j, true);
                            this.f88628c = this.f88627b;
                            this.f88627b = 7;
                        }
                        if (this.f88627b == 5) {
                            this.f88632g = this.f88641p.m96155i();
                            this.f88633h = this.f88641p.m96156j();
                            this.f88634i = this.f88641p.m96152f();
                            this.f88635j = this.f88641p.m96153g();
                            this.f88641p.m96166t(this.f88631f, this.f88632g, this.f88633h);
                        }
                        if (this.f88645t) {
                            this.f88645t = false;
                        }
                        if (m95962D()) {
                            if (this.f88627b == 2) {
                                if (this.f88639n.m95935g()) {
                                    this.f88639n.setSelectedNote(null);
                                } else {
                                    this.f88639n.setSelectedNote(m95972q());
                                    this.f88639n.m95938j(0, 0, true);
                                }
                            } else if (Math.abs(this.f88632g - this.f88634i) >= 5.0f || Math.abs(this.f88633h - this.f88635j) >= 5.0f) {
                                if (this.f88627b == 5) {
                                    C23764f c23764f2 = this.f88641p;
                                    c23764f2.m96171y(c23764f2.m96158l() - ((this.f88632g + this.f88638m.getPageLTPoint().x) - this.f88641p.m96155i()));
                                }
                                if (this.f88627b == 6) {
                                    m95971M();
                                } else {
                                    m95968J();
                                    float f11 = this.f88632g;
                                    float f12 = this.f88630e;
                                    invalidate((int) (f11 - f12), (int) (this.f88633h - f12), (int) (this.f88634i + f12), (int) (this.f88635j + f12));
                                    this.f88634i = this.f88632g;
                                    this.f88635j = this.f88633h;
                                }
                            } else {
                                invalidate(((int) this.f88632g) - 40, ((int) this.f88633h) - 40, ((int) this.f88634i) + 40, ((int) this.f88635j) + 40);
                                this.f88632g = this.f88634i;
                                this.f88633h = this.f88635j;
                                this.f88647v = true;
                            }
                        }
                    }
                } else if (action == 2 && this.f88627b != 2) {
                    if (this.f88646u) {
                        Rect rect = new Rect(((int) this.f88632g) - 50, ((int) this.f88633h) - 50, ((int) this.f88634i) + 50, ((int) this.f88635j) + 50);
                        this.f88632g = (int) event.getX();
                        float y11 = (int) event.getY();
                        this.f88633h = y11;
                        float f13 = this.f88632g;
                        this.f88634i = f13;
                        this.f88635j = y11;
                        rect.union(((int) f13) - 50, ((int) y11) - 50, ((int) f13) + 50, ((int) y11) + 50);
                        invalidate(rect);
                    } else {
                        this.f88634i = (int) event.getX();
                        this.f88635j = (int) event.getY();
                        if (!this.f88643r && (Math.abs(this.f88632g - this.f88634i) > 5.0f || Math.abs(this.f88633h - this.f88635j) > 5.0f)) {
                            this.f88643r = true;
                            m95973r();
                        }
                        int i12 = this.f88627b;
                        if (i12 == 3 || i12 == 1) {
                            m95978w();
                        } else if (i12 == 5) {
                            m95977v();
                        } else if (i12 == 4 || i12 == 6) {
                            m95979x();
                        }
                    }
                }
            } else if (!this.f88645t) {
                if (this.f88627b == 7) {
                    this.f88627b = this.f88628c;
                }
                if (this.f88627b != 2) {
                    this.f88639n.setSelectedNote(null);
                }
                this.f88632g = (int) event.getX();
                float y12 = (int) event.getY();
                this.f88633h = y12;
                float f14 = this.f88632g;
                this.f88634i = f14;
                this.f88635j = y12;
                this.f88636k = f14;
                this.f88637l = y12;
                if (this.f88627b == 5) {
                    C23764f c23764f3 = new C23764f();
                    this.f88641p = c23764f3;
                    c23764f3.m96165s(this.f88632g, this.f88633h, this.f88631f, this.f88638m.getPageLTPoint().x, this.f88638m.getPageLTPoint().y);
                }
                this.f88643r = false;
                this.f88644s = false;
                m95965G(500);
            }
            this.f88636k = this.f88634i;
            this.f88637l = this.f88635j;
        }
        return true;
    }

    /* renamed from: q */
    public TagLayer m95972q() {
        if (this.f88638m.f88494k.isEmpty()) {
            this.f88638m.m95887c();
        }
        TagLayer tagLayerPop = this.f88638m.f88494k.pop();
        float f11 = this.f88634i;
        float f12 = this.f88631f;
        float f13 = f11 / f12;
        float f14 = this.f88635j / f12;
        tagLayerPop.m96113a(f13, f14, C6514d.m23592a(getContext(), 40.0f) + f13, f14 + C6514d.m23592a(getContext(), 40.0f), this.f88631f, "", this.f88638m, this.f88639n, this);
        tagLayerPop.m96115g(this.f88631f, this.f88638m.getLayerOffsetX(), this.f88638m.getLayerOffsetY());
        this.f88638m.m95888d(tagLayerPop);
        tagLayerPop.show();
        tagLayerPop.invalidate();
        return tagLayerPop;
    }

    /* renamed from: r */
    public final void m95973r() {
        synchronized (this.f88648w) {
            try {
                Iterator<C23745f> it = this.f88648w.iterator();
                while (it.hasNext()) {
                    it.next().setCancled(true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public void m95974s() {
        if (this.f88645t) {
            this.f88645t = false;
            invalidate(((int) r0) - 20, ((int) r2) - 20, ((int) this.f88632g) + 20, ((int) this.f88633h) + 20);
        }
    }

    public void setNoteContainer(NoteContainer ctnr) {
        this.f88638m = ctnr;
    }

    public void setNotePopViewContainer(NotePopViewContainer ctnr) {
        this.f88639n = ctnr;
    }

    public void setNoteStyle(int style) {
        this.f88627b = style;
        this.f88628c = style;
    }

    public void setmLiberalLine(C23764f mLiberalLine) {
        this.f88641p = mLiberalLine;
    }

    public void setmNoteHandler(Handler mNoteHandler) {
        this.f88649x = mNoteHandler;
    }

    public void setmZoomCurValue(float mCurZoomValue) {
        this.f88631f = mCurZoomValue;
    }

    /* renamed from: t */
    public void m95975t() {
        if (this.f88617A == null) {
            this.f88617A = Bitmap.createBitmap(100, 45, Bitmap.Config.ARGB_8888);
        }
        if (this.f88618B == null) {
            this.f88618B = new Canvas(this.f88617A);
        }
    }

    /* renamed from: u */
    public void m95976u() {
        Bitmap bitmap = this.f88617A;
        if (bitmap != null && !bitmap.isRecycled()) {
            this.f88617A.recycle();
            this.f88617A = null;
        }
        if (this.f88618B != null) {
            this.f88618B = null;
        }
        Bitmap bitmap2 = this.f88619C;
        if (bitmap2 != null && !bitmap2.isRecycled()) {
            this.f88619C.recycle();
            this.f88619C = null;
        }
        Bitmap bitmap3 = this.f88620D;
        if (bitmap3 == null || bitmap3.isRecycled()) {
            return;
        }
        this.f88620D.recycle();
        this.f88620D = null;
    }

    /* renamed from: v */
    public final void m95977v() {
        this.f88641p.m96170x((int) this.f88630e);
        Rect rectM96163q = this.f88641p.m96163q(this.f88634i, this.f88635j, this.f88631f, this.f88638m.getPageLTPoint().x, this.f88638m.getPageLTPoint().y);
        if (rectM96163q != null) {
            invalidate(rectM96163q);
        }
    }

    /* renamed from: w */
    public final void m95978w() {
        if (Math.abs(this.f88632g - this.f88634i) >= 2.0f || Math.abs(this.f88633h - this.f88635j) >= 2.0f) {
            Rect rect = new Rect();
            int iM95961C = m95961C(this.f88632g, this.f88633h, this.f88634i, this.f88635j);
            if (iM95961C == 0) {
                this.f88635j = this.f88633h;
            } else if (iM95961C == 1 || iM95961C == 2) {
                this.f88634i = this.f88632g;
            }
            rect.set((int) (Math.min(this.f88632g, this.f88634i) - this.f88629d.getStrokeWidth()), (int) (Math.min(this.f88633h, this.f88635j) - this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88632g, this.f88634i) + this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88633h, this.f88635j) + this.f88629d.getStrokeWidth()));
            invalidate(rect);
            rect.set((int) (Math.min(this.f88632g, this.f88636k) - this.f88629d.getStrokeWidth()), (int) (Math.min(this.f88633h, this.f88637l) - this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88632g, this.f88636k) + this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88633h, this.f88637l) + this.f88629d.getStrokeWidth()));
            invalidate(rect);
        }
    }

    /* renamed from: x */
    public final void m95979x() {
        Rect rect = new Rect();
        rect.set((int) (Math.min(this.f88632g, this.f88634i) - this.f88629d.getStrokeWidth()), (int) (Math.min(this.f88633h, this.f88635j) - this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88632g, this.f88634i) + this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88633h, this.f88635j) + this.f88629d.getStrokeWidth()));
        rect.union((int) (Math.min(this.f88632g, this.f88636k) - this.f88629d.getStrokeWidth()), (int) (Math.min(this.f88633h, this.f88637l) - this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88632g, this.f88636k) + this.f88629d.getStrokeWidth()), (int) (Math.max(this.f88633h, this.f88637l) + this.f88629d.getStrokeWidth()));
        invalidate(rect);
    }

    public NoteView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f88631f = 1.0f;
        this.f88643r = false;
        this.f88644s = true;
        this.f88645t = false;
        this.f88646u = false;
        this.f88647v = false;
        this.f88650y = 100;
        this.f88651z = 45;
        this.f88617A = null;
        this.f88618B = null;
        this.f88619C = null;
        this.f88620D = null;
        this.f88621E = 0;
        this.f88640o = context;
        this.f88626a = -2130771968;
        this.f88627b = 0;
        this.f88628c = 0;
        this.f88629d = new Paint();
        this.f88630e = 10.0f;
        m95964F(Paint.Style.STROKE, Paint.Cap.ROUND, 10.0f);
        this.f88648w = new LinkedList<>();
        this.f88622F = new HandlerC23744e();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f88646u) {
            canvas.drawPoint(this.f88632g, this.f88633h, this.f88629d);
            Bitmap bitmapM95960B = m95960B(((int) this.f88632g) - 50, ((int) this.f88633h) - 22, 100, 45);
            if (bitmapM95960B != null) {
                this.f88639n.m95940l(bitmapM95960B, (int) this.f88632g, (int) this.f88633h);
                return;
            }
            return;
        }
        if (this.f88645t) {
            canvas.drawPoint(this.f88632g, this.f88633h, this.f88629d);
            this.f88639n.m95934f();
        }
        if (this.f88647v) {
            this.f88647v = false;
            return;
        }
        int i11 = this.f88627b;
        if (i11 != 1 && i11 != 3) {
            if (i11 != 4) {
                if (i11 != 5) {
                    if (i11 == 6) {
                        this.f88629d.setStyle(Paint.Style.STROKE);
                        this.f88629d.setStrokeWidth(2.0f);
                        canvas.drawRect(this.f88632g, this.f88633h, this.f88634i, this.f88635j, this.f88629d);
                        this.f88629d.setStyle(Paint.Style.FILL);
                        this.f88629d.setColor(553647872);
                        this.f88629d.setStrokeWidth(this.f88630e);
                        canvas.drawRect(this.f88632g, this.f88633h, this.f88634i, this.f88635j, this.f88629d);
                        this.f88629d.setColor(this.f88626a);
                        return;
                    }
                    return;
                }
                C23764f c23764f = this.f88641p;
                if (c23764f != null) {
                    c23764f.m96147a(canvas, this.f88629d);
                    return;
                }
                return;
            }
            canvas.drawRect(this.f88632g, this.f88633h, this.f88634i, this.f88635j, this.f88629d);
            return;
        }
        canvas.drawLine(this.f88632g, this.f88633h, this.f88634i, this.f88635j, this.f88629d);
    }
}
