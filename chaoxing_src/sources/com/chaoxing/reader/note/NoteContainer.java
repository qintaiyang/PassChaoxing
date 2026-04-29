package com.chaoxing.reader.note;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.reader.util.C23889n;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.Stack;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NoteContainer extends RelativeLayout {

    /* renamed from: Q */
    public static boolean f88467Q = true;

    /* renamed from: A */
    public final int f88468A;

    /* renamed from: B */
    public int f88469B;

    /* renamed from: C */
    public Context f88470C;

    /* renamed from: D */
    public float f88471D;

    /* renamed from: E */
    public boolean f88472E;

    /* renamed from: F */
    public boolean f88473F;

    /* renamed from: G */
    public float f88474G;

    /* renamed from: H */
    public PointF f88475H;

    /* renamed from: I */
    public float f88476I;

    /* renamed from: J */
    public float f88477J;

    /* renamed from: K */
    public int f88478K;

    /* renamed from: L */
    public int f88479L;

    /* renamed from: M */
    public float f88480M;

    /* renamed from: N */
    public float f88481N;

    /* renamed from: O */
    public int f88482O;

    /* renamed from: P */
    public int f88483P;

    /* renamed from: a */
    public int f88484a;

    /* renamed from: b */
    public boolean f88485b;

    /* renamed from: c */
    public View f88486c;

    /* renamed from: d */
    public String f88487d;

    /* renamed from: e */
    public String f88488e;

    /* renamed from: f */
    public String f88489f;

    /* renamed from: g */
    public int f88490g;

    /* renamed from: h */
    public int f88491h;

    /* renamed from: i */
    public HandlerC23728b f88492i;

    /* renamed from: j */
    public Stack<NoteLayer> f88493j;

    /* renamed from: k */
    public Stack<TagLayer> f88494k;

    /* renamed from: l */
    public LinkedList<NoteLayer> f88495l;

    /* renamed from: m */
    public LinkedList<TagLayer> f88496m;

    /* renamed from: n */
    public Canvas f88497n;

    /* renamed from: o */
    public LinearLayout f88498o;

    /* renamed from: p */
    public boolean f88499p;

    /* renamed from: q */
    public boolean f88500q;

    /* renamed from: r */
    public C23889n f88501r;

    /* renamed from: s */
    public int f88502s;

    /* renamed from: t */
    public int f88503t;

    /* renamed from: u */
    public boolean f88504u;

    /* renamed from: v */
    public List<InterfaceC23763e> f88505v;

    /* renamed from: w */
    public NoteView f88506w;

    /* renamed from: x */
    public final int f88507x;

    /* renamed from: y */
    public int f88508y;

    /* renamed from: z */
    public final int f88509z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteContainer$b */
    public final class HandlerC23728b extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        public final int RESET = 0;
        public final int ONSCROLL = 1;
        public final int ONFLING = 2;
        public final int ONSCALE = 3;
        public final int SHOWVIEW = 4;
        public final int SHOWSHELF = 5;
        public final int ADDMARKCACHE = 6;
        public final int ADDTAGCACHE = 7;

        public HandlerC23728b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 4) {
                        if (i11 != 5) {
                            if (i11 != 6) {
                                if (i11 == 7) {
                                    NoteContainer.this.m95887c();
                                }
                            } else {
                                NoteContainer.this.m95885a();
                            }
                        } else {
                            NoteContainer.this.setVisibility(0);
                        }
                    } else {
                        ((InterfaceC23763e) msg.obj).show();
                    }
                } else {
                    ArrayList arrayList = (ArrayList) msg.obj;
                    int iIntValue = ((Integer) arrayList.get(0)).intValue();
                    int iIntValue2 = ((Integer) arrayList.get(1)).intValue();
                    float fFloatValue = ((Float) arrayList.get(2)).floatValue();
                    NoteContainer.this.m95899q(iIntValue, iIntValue2, ((Float) arrayList.get(3)).floatValue(), ((Float) arrayList.get(4)).floatValue(), fFloatValue);
                }
            } else {
                NoteContainer.this.m95898p();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: p */
    public void m95898p() {
        this.f88472E = false;
        this.f88473F = false;
        this.f88483P = 0;
        this.f88482O = 0;
        PointF pointF = this.f88475H;
        pointF.x = this.f88474G;
        pointF.y = 0.0f;
        setVisibility(8);
        m95889e();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.note.NoteContainer$c */
    public final class RunnableC23729c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC23729c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteContainer.this.scrollTo(0, 0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: g */
    public static void m95883g(String msg) {
        if (f88467Q) {
            C6335d.m22919d().mo22909i("zzy", msg);
        }
    }

    /* renamed from: h */
    public static void m95884h(String format, Object... args) {
        if (f88467Q) {
            C6335d.m22919d().mo22909i("zzy", String.format(format, args));
        }
    }

    /* renamed from: a */
    public void m95885a() {
        if (this.f88493j == null) {
            return;
        }
        for (int i11 = 0; i11 < 20; i11++) {
            NoteLayer noteLayer = new NoteLayer(this.f88470C);
            noteLayer.setLayoutParams(new FrameLayout.LayoutParams(1, 1));
            noteLayer.setClickable(true);
            noteLayer.setDrawingCacheEnabled(true);
            noteLayer.buildDrawingCache(true);
            this.f88493j.push(noteLayer);
            addView(noteLayer);
        }
    }

    /* renamed from: b */
    public void m95886b(final NoteLayer noteLayer) {
        if (noteLayer == null) {
            return;
        }
        if (this.f88483P == 0 || this.f88482O == 0) {
            noteLayer.m95910h();
            this.f88493j.push(noteLayer);
        } else {
            this.f88495l.add(noteLayer);
            this.f88501r.m97130c(noteLayer, null, String.valueOf(this.f88502s), String.valueOf(this.f88503t), String.valueOf(this.f88483P), String.valueOf(this.f88482O));
        }
    }

    /* renamed from: c */
    public void m95887c() {
        if (this.f88494k == null) {
            return;
        }
        for (int i11 = 0; i11 < 10; i11++) {
            TagLayer tagLayer = new TagLayer(this.f88470C);
            tagLayer.setLayoutParams(new FrameLayout.LayoutParams(1, 1));
            tagLayer.setClickable(true);
            tagLayer.setDrawingCacheEnabled(true);
            tagLayer.buildDrawingCache(true);
            this.f88494k.push(tagLayer);
            addView(tagLayer);
        }
    }

    /* renamed from: d */
    public void m95888d(TagLayer tagLayer) {
        if (tagLayer == null) {
            return;
        }
        if (this.f88483P == 0 || this.f88482O == 0) {
            tagLayer.m96118j();
            this.f88494k.push(tagLayer);
        } else {
            this.f88496m.add(tagLayer);
            this.f88501r.m97130c(null, tagLayer, String.valueOf(this.f88502s), String.valueOf(this.f88503t), String.valueOf(this.f88483P), String.valueOf(this.f88482O));
        }
    }

    /* renamed from: e */
    public void m95889e() {
        while (!this.f88495l.isEmpty()) {
            NoteLayer noteLayer = this.f88495l.get(0);
            this.f88493j.push(noteLayer);
            this.f88495l.remove(noteLayer);
            noteLayer.m95910h();
        }
        while (!this.f88496m.isEmpty()) {
            TagLayer tagLayer = this.f88496m.get(0);
            this.f88496m.remove(tagLayer);
            this.f88494k.push(tagLayer);
            tagLayer.m96118j();
        }
        this.f88495l.clear();
        this.f88496m.clear();
    }

    /* renamed from: f */
    public boolean m95890f() {
        return this.f88472E;
    }

    public float getBookOffsetX() {
        return this.f88474G;
    }

    public float getCurBookHeight() {
        return this.f88481N;
    }

    public float getCurBookWidth() {
        return this.f88480M;
    }

    public float getLayerOffsetX() {
        return this.f88476I;
    }

    public float getLayerOffsetY() {
        return this.f88477J;
    }

    public PointF getPageLTPoint() {
        return this.f88475H;
    }

    public NoteView getmNoteView() {
        return this.f88506w;
    }

    public int getmPageHeight() {
        return this.f88482O;
    }

    public int getmPageWidth() {
        return this.f88483P;
    }

    /* renamed from: i */
    public void m95891i(int pos, int pageType, int readState) {
        this.f88502s = pos;
        this.f88503t = pageType;
        if (readState == 0 || readState == 2) {
            m95898p();
            return;
        }
        Message messageObtainMessage = this.f88492i.obtainMessage();
        Objects.requireNonNull(this.f88492i);
        messageObtainMessage.what = 0;
        messageObtainMessage.sendToTarget();
    }

    /* renamed from: j */
    public void m95892j(float zoomValue, float offsetX, float offsetY) {
        Iterator<NoteLayer> it = this.f88495l.iterator();
        while (it.hasNext()) {
            NoteLayer next = it.next();
            this.f88500q = true;
            next.m95908f(zoomValue, offsetX, offsetY);
        }
        Iterator<TagLayer> it2 = this.f88496m.iterator();
        while (it2.hasNext()) {
            TagLayer next2 = it2.next();
            this.f88500q = true;
            next2.m96115g(zoomValue, offsetX, offsetY);
        }
    }

    /* renamed from: k */
    public void m95893k() {
        setVisibility(8);
    }

    /* renamed from: l */
    public void m95894l(MotionEvent e12, MotionEvent e22, int distanceX, int distanceY) {
        if (!this.f88500q) {
            distanceY = 0;
        }
        scrollBy(distanceX, distanceY);
        int x11 = (int) e22.getX();
        if (distanceX < 0) {
            this.f88469B = 0;
            this.f88491h = x11;
        } else {
            this.f88469B = 1;
            this.f88491h = this.f88484a - x11;
        }
    }

    /* renamed from: m */
    public void m95895m() {
        if (this.f88491h < this.f88484a / 2) {
            scrollTo(0, 0);
        } else {
            int i11 = this.f88469B;
            if (i11 == 0) {
                setVisibility(8);
                scrollTo(-this.f88484a, 0);
            } else if (i11 == 1) {
                setVisibility(8);
                scrollTo(this.f88484a, 0);
            }
        }
        new Handler().postDelayed(new RunnableC23729c(), 100L);
    }

    /* renamed from: n */
    public void m95896n() {
        Iterator<NoteLayer> it = this.f88495l.iterator();
        while (it.hasNext()) {
            it.next().m95909g();
        }
    }

    /* renamed from: o */
    public void m95897o() {
        if (this.f88504u && !this.f88472E) {
            setVisibility(8);
            m95889e();
            setVisibility(0);
            this.f88501r.m97153z(String.valueOf(this.f88502s), String.valueOf(this.f88503t), this.f88478K, this.f88479L);
            this.f88472E = true;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(this.f88497n);
    }

    /* renamed from: q */
    public void m95899q(int left, int top2, float width, float height, float scale) {
        this.f88480M = width;
        this.f88481N = height;
        PointF pointF = this.f88475H;
        float f11 = left;
        pointF.x = f11;
        float f12 = top2;
        pointF.y = f12;
        if (!this.f88473F) {
            this.f88474G = f11;
            this.f88473F = true;
            this.f88478K = (int) width;
            this.f88479L = (int) height;
            if (this.f88482O == 0) {
                this.f88482O = (int) height;
                this.f88483P = (int) width;
            }
        }
        this.f88471D = scale;
        this.f88476I = f11 - this.f88474G;
        this.f88477J = f12;
        if (!this.f88472E) {
            m95897o();
            float f13 = this.f88481N / this.f88482O;
            this.f88471D = f13;
            this.f88506w.setmZoomCurValue(f13);
        }
        float f14 = this.f88481N / this.f88482O;
        this.f88471D = f14;
        this.f88506w.setmZoomCurValue(f14);
        m95892j(this.f88471D, this.f88476I, this.f88475H.y);
    }

    /* renamed from: r */
    public void m95900r() {
        this.f88501r.m97127L(String.valueOf(this.f88502s), String.valueOf(this.f88503t));
    }

    public void setBookOffsetX(float bookOffsetX) {
        this.f88474G = bookOffsetX;
    }

    public void setCurBookHeight(float curBookHeight) {
        this.f88481N = curBookHeight;
    }

    public void setCurBookWidth(float curBookWidth) {
        this.f88480M = curBookWidth;
    }

    public void setIsLoaded(boolean isLoaded) {
        this.f88472E = isLoaded;
    }

    public void setLayerOffsetX(float layerOffsetX) {
        this.f88476I = layerOffsetX;
    }

    public void setLayerOffsetY(float layerOffsetY) {
        this.f88477J = layerOffsetY;
    }

    public void setPageLTPoint(PointF pageLTPoint) {
        this.f88475H = pageLTPoint;
    }

    public void setmNoteView(NoteView mNoteView) {
        this.f88506w = mNoteView;
    }

    public void setmPageHeight(int mPageHeight) {
        this.f88482O = mPageHeight;
    }

    public void setmPageWidth(int mPageWidth) {
        this.f88483P = mPageWidth;
    }

    public NoteContainer(Context context, AttributeSet as2) {
        super(context, as2);
        this.f88507x = 1024;
        this.f88509z = 0;
        this.f88468A = 1;
        this.f88472E = false;
        this.f88473F = false;
        this.f88474G = 0.0f;
        this.f88476I = 0.0f;
        this.f88477J = 0.0f;
        this.f88470C = context;
        setWillNotDraw(false);
        this.f88484a = 0;
        this.f88469B = -1;
        this.f88500q = false;
        this.f88485b = true;
        this.f88499p = false;
        this.f88492i = new HandlerC23728b();
        this.f88493j = new Stack<>();
        this.f88494k = new Stack<>();
        this.f88495l = new LinkedList<>();
        this.f88496m = new LinkedList<>();
        ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C25727R.layout.notecontainer_filler, this);
        m95885a();
        m95887c();
        this.f88475H = new PointF(0.0f, 0.0f);
        this.f88505v = new LinkedList();
        this.f88504u = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingCacheEnabled(boolean enabled) {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            childAt.setDrawingCacheEnabled(true);
            childAt.buildDrawingCache(true);
        }
    }
}
