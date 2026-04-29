package com.toofifi.mobile.component.mark;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.mark.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30501b {

    /* renamed from: o */
    public static Lock f116123o = new ReentrantLock();

    /* renamed from: d */
    public Bitmap f116127d;

    /* renamed from: g */
    public Bitmap f116130g;

    /* renamed from: k */
    public Paint f116134k;

    /* renamed from: m */
    public b f116136m;

    /* renamed from: n */
    public Rect f116137n;

    /* renamed from: a */
    public String f116124a = "PanelManager";

    /* renamed from: b */
    public int f116125b = 0;

    /* renamed from: c */
    public SurfaceHolder f116126c = null;

    /* renamed from: e */
    public Canvas f116128e = null;

    /* renamed from: f */
    public Canvas f116129f = null;

    /* renamed from: h */
    public List<C30502c> f116131h = Collections.synchronizedList(new ArrayList());

    /* renamed from: j */
    public float f116133j = 2.0f;

    /* renamed from: l */
    public BlockingQueue<Rect> f116135l = new ArrayBlockingQueue(60);

    /* renamed from: i */
    public C30500a f116132i = new C30500a(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.component.mark.b$b */
    public class b extends Thread {

        /* renamed from: a */
        private boolean f116139a;

        private b() {
            this.f116139a = true;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            Rect rectTake;
            super.run();
            Rect rect = new Rect();
            while (this.f116139a) {
                try {
                    rectTake = C30501b.this.f116135l.take();
                } catch (InterruptedException e11) {
                    e11.printStackTrace();
                    rectTake = null;
                }
                if (rectTake != null) {
                    rect.set(rectTake);
                    int size = C30501b.this.f116135l.size();
                    if (size > 0) {
                        for (int i11 = 0; i11 < size; i11++) {
                            try {
                                rectTake = C30501b.this.f116135l.take();
                            } catch (InterruptedException e12) {
                                e12.printStackTrace();
                            }
                            if (rectTake != null) {
                                rect.union(rectTake);
                            }
                        }
                    }
                    if (C30501b.this.f116130g != null && !C30501b.this.f116130g.isRecycled()) {
                        C30501b.f116123o.lock();
                        Canvas canvasLockCanvas = C30501b.this.f116126c.lockCanvas(rect);
                        if (canvasLockCanvas == null) {
                            Log.d(C30501b.this.f116124a, "redrawDirtyArea --- canvas is null!!");
                            C30501b c30501b = C30501b.this;
                            c30501b.f116135l.offer(c30501b.f116137n);
                        } else {
                            canvasLockCanvas.drawBitmap(C30501b.this.f116130g, 0.0f, 0.0f, C30501b.this.f116134k);
                            C30501b.this.f116126c.unlockCanvasAndPost(canvasLockCanvas);
                        }
                        C30501b.f116123o.unlock();
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: b */
    public Canvas m123693b() {
        f116123o.lock();
        Canvas canvas = this.f116129f;
        f116123o.unlock();
        return canvas;
    }

    /* renamed from: f */
    public void m123694f() {
        this.f116135l.offer(this.f116137n);
    }

    /* renamed from: g */
    public void m123695g(Rect rect, boolean z11) {
        Bitmap bitmap = this.f116130g;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        if (rect != null) {
            if (rect.left >= rect.right || rect.top >= rect.bottom) {
                if (z11) {
                    m123694f();
                    return;
                }
                return;
            }
            this.f116129f.save();
            this.f116129f.clipRect(rect);
        }
        f116123o.lock();
        Canvas canvas = this.f116129f;
        Bitmap bitmap2 = this.f116127d;
        if (rect != null) {
            canvas.drawBitmap(bitmap2, rect, rect, (Paint) null);
        } else {
            canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
        if (this.f116131h == null) {
            this.f116131h = new ArrayList();
        }
        Iterator it = new ArrayList(this.f116131h).iterator();
        while (it.hasNext()) {
            C30502c c30502c = (C30502c) it.next();
            this.f116129f.drawPath(c30502c.f116145e, c30502c.f116143c);
        }
        f116123o.unlock();
        if (rect != null) {
            this.f116129f.restore();
        }
        if (z11) {
            m123694f();
        }
    }

    /* renamed from: h */
    public void m123696h(SurfaceHolder surfaceHolder, int i11, int i12) {
        this.f116137n = new Rect(0, 0, i11, i12);
        b bVar = this.f116136m;
        if (bVar == null || !bVar.isAlive()) {
            b bVar2 = new b();
            this.f116136m = bVar2;
            bVar2.start();
        }
        Paint paint = new Paint();
        this.f116134k = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.f116126c = surfaceHolder;
        Canvas canvas = new Canvas();
        this.f116129f = canvas;
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i11, i12, config);
        this.f116130g = bitmapCreateBitmap;
        this.f116129f.setBitmap(bitmapCreateBitmap);
        Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
        if (canvasLockCanvas != null) {
            canvasLockCanvas.setBitmap(this.f116130g);
            surfaceHolder.unlockCanvasAndPost(canvasLockCanvas);
        }
        C30500a c30500a = new C30500a(this);
        this.f116132i = c30500a;
        c30500a.f116111a = SupportMenu.CATEGORY_MASK;
        c30500a.f116112b = this.f116133j;
        this.f116128e = new Canvas();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(i11, i12, config);
        this.f116127d = bitmapCreateBitmap2;
        this.f116128e.setBitmap(bitmapCreateBitmap2);
        int i13 = this.f116125b;
        this.f116125b = i13;
        if (this.f116128e != null) {
            this.f116129f.drawColor(i13);
            m123694f();
        }
        Log.d(this.f116124a, "init finish !");
    }

    /* renamed from: i */
    public boolean m123697i(MotionEvent motionEvent) {
        this.f116132i.m123688b(motionEvent);
        return true;
    }

    public C30501b(Context context) {
    }
}
