package com.mobeta.android.dslv;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.RequiresApi;
import com.chaoxing.android.log.C6335d;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DragSortListView extends ListView {

    /* renamed from: g1 */
    public static final int f109406g1 = 0;

    /* renamed from: h1 */
    public static final int f109407h1 = 1;

    /* renamed from: i1 */
    public static final int f109408i1 = 2;

    /* renamed from: j1 */
    public static final int f109409j1 = 3;

    /* renamed from: k1 */
    public static final int f109410k1 = 4;

    /* renamed from: l1 */
    public static final int f109411l1 = 1;

    /* renamed from: m1 */
    public static final int f109412m1 = 2;

    /* renamed from: n1 */
    public static final int f109413n1 = 4;

    /* renamed from: o1 */
    public static final int f109414o1 = 8;

    /* renamed from: p1 */
    public static final int f109415p1 = 0;

    /* renamed from: q1 */
    public static final int f109416q1 = 1;

    /* renamed from: r1 */
    public static final int f109417r1 = 2;

    /* renamed from: s1 */
    public static final int f109418s1 = 3;

    /* renamed from: A */
    public View[] f109419A;

    /* renamed from: B */
    public RunnableC29067f f109420B;

    /* renamed from: C */
    public float f109421C;

    /* renamed from: C0 */
    public boolean f109422C0;

    /* renamed from: D */
    public float f109423D;

    /* renamed from: E */
    public int f109424E;

    /* renamed from: F */
    public int f109425F;

    /* renamed from: G */
    public float f109426G;

    /* renamed from: H */
    public float f109427H;

    /* renamed from: I */
    public float f109428I;

    /* renamed from: J */
    public float f109429J;

    /* renamed from: K */
    public float f109430K;

    /* renamed from: L */
    public InterfaceC29066e f109431L;

    /* renamed from: M */
    public int f109432M;

    /* renamed from: N */
    public int f109433N;

    /* renamed from: O */
    public int f109434O;

    /* renamed from: P */
    public int f109435P;

    /* renamed from: P0 */
    public C29069h f109436P0;

    /* renamed from: Q */
    public int f109437Q;

    /* renamed from: R */
    public int f109438R;

    /* renamed from: S */
    public boolean f109439S;

    /* renamed from: T */
    public boolean f109440T;

    /* renamed from: U */
    public InterfaceC29072k f109441U;

    /* renamed from: V */
    public MotionEvent f109442V;

    /* renamed from: V0 */
    public boolean f109443V0;

    /* renamed from: W */
    public int f109444W;

    /* renamed from: W0 */
    public boolean f109445W0;

    /* renamed from: X0 */
    public C29073l f109446X0;

    /* renamed from: Y0 */
    public C29075n f109447Y0;

    /* renamed from: Z0 */
    public C29074m f109448Z0;

    /* renamed from: a */
    public View f109449a;

    /* renamed from: a0 */
    public float f109450a0;

    /* renamed from: a1 */
    public C29070i f109451a1;

    /* renamed from: b */
    public Point f109452b;

    /* renamed from: b0 */
    public float f109453b0;

    /* renamed from: b1 */
    public boolean f109454b1;

    /* renamed from: c */
    public Point f109455c;

    /* renamed from: c0 */
    public C29064c f109456c0;

    /* renamed from: c1 */
    public float f109457c1;

    /* renamed from: d */
    public int f109458d;

    /* renamed from: d1 */
    public ListAdapter f109459d1;

    /* renamed from: e */
    public boolean f109460e;

    /* renamed from: e1 */
    public boolean f109461e1;

    /* renamed from: f */
    public DataSetObserver f109462f;

    /* renamed from: f1 */
    public boolean f109463f1;

    /* renamed from: g */
    public float f109464g;

    /* renamed from: h */
    public float f109465h;

    /* renamed from: i */
    public int f109466i;

    /* renamed from: j */
    public int f109467j;

    /* renamed from: k */
    public int f109468k;

    /* renamed from: l */
    public boolean f109469l;

    /* renamed from: m */
    public int f109470m;

    /* renamed from: n */
    public int f109471n;

    /* renamed from: o */
    public int f109472o;

    /* renamed from: p */
    public int f109473p;

    /* renamed from: q */
    public int f109474q;

    /* renamed from: r */
    public InterfaceC29065d f109475r;

    /* renamed from: s */
    public InterfaceC29071j f109476s;

    /* renamed from: t */
    public InterfaceC29076o f109477t;

    /* renamed from: u */
    public boolean f109478u;

    /* renamed from: v */
    public int f109479v;

    /* renamed from: w */
    public int f109480w;

    /* renamed from: x */
    public int f109481x;

    /* renamed from: y */
    public int f109482y;

    /* renamed from: z */
    public int f109483z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$a */
    public class C29062a implements InterfaceC29066e {
        public C29062a() {
        }

        @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29066e
        /* renamed from: a */
        public float mo116610a(float w11, long t11) {
            return DragSortListView.this.f109430K * w11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$b */
    public class C29063b extends DataSetObserver {
        public C29063b() {
        }

        /* renamed from: a */
        public final void m116611a() {
            if (DragSortListView.this.f109479v == 4) {
                DragSortListView.this.m116579S();
            }
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            m116611a();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            m116611a();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$c */
    public class C29064c extends BaseAdapter {

        /* renamed from: a */
        public ListAdapter f109486a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.mobeta.android.dslv.DragSortListView$c$a */
        public class a extends DataSetObserver {

            /* renamed from: a */
            public final /* synthetic */ DragSortListView f109488a;

            public a(final DragSortListView val$this$0) {
                this.f109488a = val$this$0;
            }

            @Override // android.database.DataSetObserver
            public void onChanged() {
                C29064c.this.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                C29064c.this.notifyDataSetInvalidated();
            }
        }

        public C29064c(ListAdapter adapter) {
            this.f109486a = adapter;
            adapter.registerDataSetObserver(new a(DragSortListView.this));
        }

        /* renamed from: a */
        public ListAdapter m116612a() {
            return this.f109486a;
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return this.f109486a.areAllItemsEnabled();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f109486a.getCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return this.f109486a.getItem(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return this.f109486a.getItemId(position);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int position) {
            return this.f109486a.getItemViewType(position);
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            DragSortItemView dragSortItemView;
            if (convertView != null) {
                dragSortItemView = (DragSortItemView) convertView;
                View childAt = dragSortItemView.getChildAt(0);
                View view = this.f109486a.getView(position, childAt, DragSortListView.this);
                if (view != childAt) {
                    if (childAt != null) {
                        dragSortItemView.removeViewAt(0);
                    }
                    dragSortItemView.addView(view);
                }
            } else {
                View view2 = this.f109486a.getView(position, null, DragSortListView.this);
                DragSortItemView dragSortItemViewCheckable = view2 instanceof Checkable ? new DragSortItemViewCheckable(DragSortListView.this.getContext()) : new DragSortItemView(DragSortListView.this.getContext());
                dragSortItemViewCheckable.setLayoutParams(new AbsListView.LayoutParams(-1, -2));
                dragSortItemViewCheckable.addView(view2);
                dragSortItemView = dragSortItemViewCheckable;
            }
            DragSortListView dragSortListView = DragSortListView.this;
            dragSortListView.m116574M(position + dragSortListView.getHeaderViewsCount(), dragSortItemView, true);
            return dragSortItemView;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return this.f109486a.getViewTypeCount();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean hasStableIds() {
            return this.f109486a.hasStableIds();
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public boolean isEmpty() {
            return this.f109486a.isEmpty();
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return this.f109486a.isEnabled(position);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$d */
    public interface InterfaceC29065d {
        /* renamed from: c */
        void mo82265c(int from, int to2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$e */
    public interface InterfaceC29066e {
        /* renamed from: a */
        float mo116610a(float w11, long t11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.mobeta.android.dslv.DragSortListView$f */
    public class RunnableC29067f implements Runnable {
        public static final int DOWN = 1;
        public static final int STOP = -1;

        /* renamed from: UP */
        public static final int f109490UP = 0;

        /* renamed from: dt */
        private float f109491dt;

        /* renamed from: dy */
        private int f109492dy;
        private boolean mAbort;
        private long mCurrTime;
        private int mFirstFooter;
        private int mLastHeader;
        private long mPrevTime;
        private float mScrollSpeed;
        private int scrollDir;
        private long tStart;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private boolean mScrolling = false;

        public RunnableC29067f() {
        }

        public int getScrollDir() {
            if (this.mScrolling) {
                return this.scrollDir;
            }
            return -1;
        }

        public boolean isScrolling() {
            return this.mScrolling;
        }

        public void startScrolling(int dir) {
            if (this.mScrolling) {
                return;
            }
            this.mAbort = false;
            this.mScrolling = true;
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.tStart = jUptimeMillis;
            this.mPrevTime = jUptimeMillis;
            this.scrollDir = dir;
            DragSortListView.this.post(this);
        }

        public void stopScrolling(boolean now) {
            if (!now) {
                this.mAbort = true;
            } else {
                DragSortListView.this.removeCallbacks(this);
                this.mScrolling = false;
            }
        }

        @Override // java.lang.Runnable
        @RequiresApi(api = 21)
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mAbort) {
                this.mScrolling = false;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            int lastVisiblePosition = DragSortListView.this.getLastVisiblePosition();
            int count = DragSortListView.this.getCount();
            int paddingTop = DragSortListView.this.getPaddingTop();
            int height = (DragSortListView.this.getHeight() - paddingTop) - DragSortListView.this.getPaddingBottom();
            int iMin = Math.min(DragSortListView.this.f109433N, DragSortListView.this.f109458d + DragSortListView.this.f109482y);
            int iMax = Math.max(DragSortListView.this.f109433N, DragSortListView.this.f109458d - DragSortListView.this.f109482y);
            if (this.scrollDir == 0) {
                View childAt = DragSortListView.this.getChildAt(0);
                if (childAt == null) {
                    this.mScrolling = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (firstVisiblePosition == 0 && childAt.getTop() == paddingTop) {
                        this.mScrolling = false;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    this.mScrollSpeed = DragSortListView.this.f109431L.mo116610a((DragSortListView.this.f109427H - iMax) / DragSortListView.this.f109428I, this.mPrevTime);
                }
            } else {
                View childAt2 = DragSortListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
                if (childAt2 == null) {
                    this.mScrolling = false;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                } else {
                    if (lastVisiblePosition == count - 1 && childAt2.getBottom() <= height + paddingTop) {
                        this.mScrolling = false;
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    this.mScrollSpeed = -DragSortListView.this.f109431L.mo116610a((iMin - DragSortListView.this.f109426G) / DragSortListView.this.f109429J, this.mPrevTime);
                }
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            this.mCurrTime = jUptimeMillis;
            float f11 = jUptimeMillis - this.mPrevTime;
            this.f109491dt = f11;
            int iRound = Math.round(this.mScrollSpeed * f11);
            this.f109492dy = iRound;
            if (iRound >= 0) {
                this.f109492dy = Math.min(height, iRound);
                lastVisiblePosition = firstVisiblePosition;
            } else {
                this.f109492dy = Math.max(-height, iRound);
            }
            View childAt3 = DragSortListView.this.getChildAt(lastVisiblePosition - firstVisiblePosition);
            int top2 = childAt3.getTop() + this.f109492dy;
            if (lastVisiblePosition == 0 && top2 > paddingTop) {
                top2 = paddingTop;
            }
            DragSortListView.this.f109443V0 = true;
            DragSortListView.this.setSelectionFromTop(lastVisiblePosition, top2 - paddingTop);
            DragSortListView.this.layoutChildren();
            DragSortListView.this.invalidate();
            DragSortListView.this.f109443V0 = false;
            DragSortListView.this.m116584X(lastVisiblePosition, childAt3, false);
            this.mPrevTime = this.mCurrTime;
            DragSortListView.this.post(this);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$g */
    public interface InterfaceC29068g extends InterfaceC29071j, InterfaceC29065d, InterfaceC29076o {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$h */
    public class C29069h {

        /* renamed from: b */
        public File f109494b;

        /* renamed from: a */
        public StringBuilder f109493a = new StringBuilder();

        /* renamed from: c */
        public int f109495c = 0;

        /* renamed from: d */
        public int f109496d = 0;

        /* renamed from: e */
        public boolean f109497e = false;

        public C29069h() throws IOException {
            File file = new File(C39258a.m159706h(DragSortListView.this.getContext()).getDirectory(), "dslv_state.txt");
            this.f109494b = file;
            if (file.exists()) {
                return;
            }
            try {
                this.f109494b.createNewFile();
                C6335d.m22919d().mo22905d("mobeta", "file created");
            } catch (IOException e11) {
                C6335d.m22919d().mo22911w("mobeta", "Could not create dslv_state.txt");
                C6335d.m22919d().mo22906d("mobeta", (String) null, e11);
            }
        }

        /* renamed from: a */
        public void m116613a() throws IOException {
            if (this.f109497e) {
                this.f109493a.append("<DSLVState>\n");
                int childCount = DragSortListView.this.getChildCount();
                int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
                this.f109493a.append("    <Positions>");
                for (int i11 = 0; i11 < childCount; i11++) {
                    StringBuilder sb2 = this.f109493a;
                    sb2.append(firstVisiblePosition + i11);
                    sb2.append(",");
                }
                this.f109493a.append("</Positions>\n");
                this.f109493a.append("    <Tops>");
                for (int i12 = 0; i12 < childCount; i12++) {
                    StringBuilder sb3 = this.f109493a;
                    sb3.append(DragSortListView.this.getChildAt(i12).getTop());
                    sb3.append(",");
                }
                this.f109493a.append("</Tops>\n");
                this.f109493a.append("    <Bottoms>");
                for (int i13 = 0; i13 < childCount; i13++) {
                    StringBuilder sb4 = this.f109493a;
                    sb4.append(DragSortListView.this.getChildAt(i13).getBottom());
                    sb4.append(",");
                }
                this.f109493a.append("</Bottoms>\n");
                StringBuilder sb5 = this.f109493a;
                sb5.append("    <FirstExpPos>");
                sb5.append(DragSortListView.this.f109467j);
                sb5.append("</FirstExpPos>\n");
                StringBuilder sb6 = this.f109493a;
                sb6.append("    <FirstExpBlankHeight>");
                DragSortListView dragSortListView = DragSortListView.this;
                int iM116592g0 = dragSortListView.m116592g0(dragSortListView.f109467j);
                DragSortListView dragSortListView2 = DragSortListView.this;
                sb6.append(iM116592g0 - dragSortListView2.m116590e0(dragSortListView2.f109467j));
                sb6.append("</FirstExpBlankHeight>\n");
                StringBuilder sb7 = this.f109493a;
                sb7.append("    <SecondExpPos>");
                sb7.append(DragSortListView.this.f109468k);
                sb7.append("</SecondExpPos>\n");
                StringBuilder sb8 = this.f109493a;
                sb8.append("    <SecondExpBlankHeight>");
                DragSortListView dragSortListView3 = DragSortListView.this;
                int iM116592g02 = dragSortListView3.m116592g0(dragSortListView3.f109468k);
                DragSortListView dragSortListView4 = DragSortListView.this;
                sb8.append(iM116592g02 - dragSortListView4.m116590e0(dragSortListView4.f109468k));
                sb8.append("</SecondExpBlankHeight>\n");
                StringBuilder sb9 = this.f109493a;
                sb9.append("    <SrcPos>");
                sb9.append(DragSortListView.this.f109470m);
                sb9.append("</SrcPos>\n");
                StringBuilder sb10 = this.f109493a;
                sb10.append("    <SrcHeight>");
                sb10.append(DragSortListView.this.f109481x + DragSortListView.this.getDividerHeight());
                sb10.append("</SrcHeight>\n");
                StringBuilder sb11 = this.f109493a;
                sb11.append("    <ViewHeight>");
                sb11.append(DragSortListView.this.getHeight());
                sb11.append("</ViewHeight>\n");
                StringBuilder sb12 = this.f109493a;
                sb12.append("    <LastY>");
                sb12.append(DragSortListView.this.f109435P);
                sb12.append("</LastY>\n");
                StringBuilder sb13 = this.f109493a;
                sb13.append("    <FloatY>");
                sb13.append(DragSortListView.this.f109458d);
                sb13.append("</FloatY>\n");
                this.f109493a.append("    <ShuffleEdges>");
                for (int i14 = 0; i14 < childCount; i14++) {
                    StringBuilder sb14 = this.f109493a;
                    DragSortListView dragSortListView5 = DragSortListView.this;
                    sb14.append(dragSortListView5.m116593h0(firstVisiblePosition + i14, dragSortListView5.getChildAt(i14).getTop()));
                    sb14.append(",");
                }
                this.f109493a.append("</ShuffleEdges>\n");
                this.f109493a.append("</DSLVState>\n");
                int i15 = this.f109495c + 1;
                this.f109495c = i15;
                if (i15 > 1000) {
                    m116614b();
                    this.f109495c = 0;
                }
            }
        }

        /* renamed from: b */
        public void m116614b() throws IOException {
            if (this.f109497e) {
                try {
                    FileWriter fileWriter = new FileWriter(this.f109494b, this.f109496d != 0);
                    fileWriter.write(this.f109493a.toString());
                    StringBuilder sb2 = this.f109493a;
                    sb2.delete(0, sb2.length());
                    fileWriter.flush();
                    fileWriter.close();
                    this.f109496d++;
                } catch (IOException unused) {
                }
            }
        }

        /* renamed from: c */
        public void m116615c() {
            this.f109493a.append("<DSLVStates>\n");
            this.f109496d = 0;
            this.f109497e = true;
        }

        /* renamed from: d */
        public void m116616d() throws IOException {
            if (this.f109497e) {
                this.f109493a.append("</DSLVStates>\n");
                m116614b();
                this.f109497e = false;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$i */
    public class C29070i extends RunnableC29077p {
        private int mDropPos;
        private float mInitDeltaX;
        private float mInitDeltaY;
        private int srcPos;

        public C29070i(float smoothness, int duration) {
            super(smoothness, duration);
        }

        private int getTargetY() {
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            int dividerHeight = (DragSortListView.this.f109480w + DragSortListView.this.getDividerHeight()) / 2;
            View childAt = DragSortListView.this.getChildAt(this.mDropPos - firstVisiblePosition);
            if (childAt == null) {
                cancel();
                return -1;
            }
            int i11 = this.mDropPos;
            int i12 = this.srcPos;
            return i11 == i12 ? childAt.getTop() : i11 < i12 ? childAt.getTop() - dividerHeight : (childAt.getBottom() + dividerHeight) - DragSortListView.this.f109481x;
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onStart() {
            this.mDropPos = DragSortListView.this.f109466i;
            this.srcPos = DragSortListView.this.f109470m;
            DragSortListView.this.f109479v = 2;
            this.mInitDeltaY = DragSortListView.this.f109452b.y - getTargetY();
            this.mInitDeltaX = DragSortListView.this.f109452b.x - DragSortListView.this.getPaddingLeft();
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onStop() {
            DragSortListView.this.m116589c0();
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onUpdate(float frac, float smoothFrac) {
            int targetY = getTargetY();
            int paddingLeft = DragSortListView.this.getPaddingLeft();
            float f11 = DragSortListView.this.f109452b.y - targetY;
            float f12 = DragSortListView.this.f109452b.x - paddingLeft;
            float f13 = 1.0f - smoothFrac;
            if (f13 < Math.abs(f11 / this.mInitDeltaY) || f13 < Math.abs(f12 / this.mInitDeltaX)) {
                DragSortListView.this.f109452b.y = targetY + ((int) (this.mInitDeltaY * f13));
                DragSortListView.this.f109452b.x = DragSortListView.this.getPaddingLeft() + ((int) (this.mInitDeltaX * f13));
                DragSortListView.this.m116585Y(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$j */
    public interface InterfaceC29071j {
        /* renamed from: U */
        void mo27104U(int from, int to2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$k */
    public interface InterfaceC29072k {
        /* renamed from: a */
        void mo116617a(View floatView);

        /* renamed from: b */
        View mo116618b(int position);

        /* renamed from: c */
        void mo116619c(View floatView, Point location, Point touch);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$l */
    public class C29073l {

        /* renamed from: a */
        public SparseIntArray f109499a;

        /* renamed from: b */
        public ArrayList<Integer> f109500b;

        /* renamed from: c */
        public int f109501c;

        public C29073l(int size) {
            this.f109499a = new SparseIntArray(size);
            this.f109500b = new ArrayList<>(size);
            this.f109501c = size;
        }

        /* renamed from: a */
        public void m116620a(int position, int height) {
            int i11 = this.f109499a.get(position, -1);
            if (i11 != height) {
                if (i11 != -1) {
                    this.f109500b.remove(Integer.valueOf(position));
                } else if (this.f109499a.size() == this.f109501c) {
                    this.f109499a.delete(this.f109500b.remove(0).intValue());
                }
                this.f109499a.put(position, height);
                this.f109500b.add(Integer.valueOf(position));
            }
        }

        /* renamed from: b */
        public void m116621b() {
            this.f109499a.clear();
            this.f109500b.clear();
        }

        /* renamed from: c */
        public int m116622c(int position) {
            return this.f109499a.get(position, -1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$m */
    public class C29074m extends RunnableC29077p {
        private float mFinalDragDeltaY;
        private float mInitDragDeltaY;

        public C29074m(float smoothness, int duration) {
            super(smoothness, duration);
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onStart() {
            this.mInitDragDeltaY = DragSortListView.this.f109472o;
            this.mFinalDragDeltaY = DragSortListView.this.f109482y;
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onUpdate(float frac, float smoothFrac) {
            if (DragSortListView.this.f109479v != 4) {
                cancel();
                return;
            }
            DragSortListView.this.f109472o = (int) ((this.mFinalDragDeltaY * smoothFrac) + ((1.0f - smoothFrac) * this.mInitDragDeltaY));
            DragSortListView.this.f109452b.y = DragSortListView.this.f109433N - DragSortListView.this.f109472o;
            DragSortListView.this.m116585Y(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$n */
    public class C29075n extends RunnableC29077p {
        private int mFirstChildHeight;
        private int mFirstPos;
        private float mFirstStartBlank;
        private float mFloatLocX;
        private int mSecondChildHeight;
        private int mSecondPos;
        private float mSecondStartBlank;
        private int srcPos;

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onStart() {
            this.mFirstChildHeight = -1;
            this.mSecondChildHeight = -1;
            this.mFirstPos = DragSortListView.this.f109467j;
            this.mSecondPos = DragSortListView.this.f109468k;
            this.srcPos = DragSortListView.this.f109470m;
            DragSortListView.this.f109479v = 1;
            this.mFloatLocX = DragSortListView.this.f109452b.x;
            if (!DragSortListView.this.f109454b1) {
                DragSortListView.this.m116582V();
                return;
            }
            float width = DragSortListView.this.getWidth() * 2.0f;
            if (DragSortListView.this.f109457c1 == 0.0f) {
                DragSortListView.this.f109457c1 = (this.mFloatLocX >= 0.0f ? 1 : -1) * width;
                return;
            }
            float f11 = width * 2.0f;
            if (DragSortListView.this.f109457c1 < 0.0f) {
                float f12 = -f11;
                if (DragSortListView.this.f109457c1 > f12) {
                    DragSortListView.this.f109457c1 = f12;
                    return;
                }
            }
            if (DragSortListView.this.f109457c1 <= 0.0f || DragSortListView.this.f109457c1 >= f11) {
                return;
            }
            DragSortListView.this.f109457c1 = f11;
        }

        public C29075n(float smoothness, int duration) {
            super(smoothness, duration);
            this.mFirstChildHeight = -1;
            this.mSecondChildHeight = -1;
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onStop() {
            DragSortListView.this.m116586Z();
        }

        @Override // com.mobeta.android.dslv.DragSortListView.RunnableC29077p
        public void onUpdate(float frac, float smoothFrac) {
            View childAt;
            float f11 = 1.0f - smoothFrac;
            int firstVisiblePosition = DragSortListView.this.getFirstVisiblePosition();
            View childAt2 = DragSortListView.this.getChildAt(this.mFirstPos - firstVisiblePosition);
            if (DragSortListView.this.f109454b1) {
                float fUptimeMillis = (SystemClock.uptimeMillis() - this.mStartTime) / 1000.0f;
                if (fUptimeMillis == 0.0f) {
                    return;
                }
                float f12 = DragSortListView.this.f109457c1 * fUptimeMillis;
                int width = DragSortListView.this.getWidth();
                DragSortListView dragSortListView = DragSortListView.this;
                float f13 = (dragSortListView.f109457c1 > 0.0f ? 1 : -1) * fUptimeMillis;
                float f14 = width;
                DragSortListView.m116550l(dragSortListView, f13 * f14);
                this.mFloatLocX += f12;
                Point point = DragSortListView.this.f109452b;
                float f15 = this.mFloatLocX;
                point.x = (int) f15;
                if (f15 < f14 && f15 > (-width)) {
                    this.mStartTime = SystemClock.uptimeMillis();
                    DragSortListView.this.m116585Y(true);
                    return;
                }
            }
            if (childAt2 != null) {
                if (this.mFirstChildHeight == -1) {
                    this.mFirstChildHeight = DragSortListView.this.m116591f0(this.mFirstPos, childAt2, false);
                    this.mFirstStartBlank = childAt2.getHeight() - this.mFirstChildHeight;
                }
                int iMax = Math.max((int) (this.mFirstStartBlank * f11), 1);
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                layoutParams.height = this.mFirstChildHeight + iMax;
                childAt2.setLayoutParams(layoutParams);
            }
            int i11 = this.mSecondPos;
            if (i11 == this.mFirstPos || (childAt = DragSortListView.this.getChildAt(i11 - firstVisiblePosition)) == null) {
                return;
            }
            if (this.mSecondChildHeight == -1) {
                this.mSecondChildHeight = DragSortListView.this.m116591f0(this.mSecondPos, childAt, false);
                this.mSecondStartBlank = childAt.getHeight() - this.mSecondChildHeight;
            }
            int iMax2 = Math.max((int) (f11 * this.mSecondStartBlank), 1);
            ViewGroup.LayoutParams layoutParams2 = childAt.getLayoutParams();
            layoutParams2.height = this.mSecondChildHeight + iMax2;
            childAt.setLayoutParams(layoutParams2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.mobeta.android.dslv.DragSortListView$o */
    public interface InterfaceC29076o {
        void remove(int which);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.mobeta.android.dslv.DragSortListView$p */
    public class RunnableC29077p implements Runnable {

        /* renamed from: mA */
        private float f109503mA;
        private float mAlpha;

        /* renamed from: mB */
        private float f109504mB;

        /* renamed from: mC */
        private float f109505mC;
        private boolean mCanceled;

        /* renamed from: mD */
        private float f109506mD;
        private float mDurationF;
        protected long mStartTime;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void cancel() {
            this.mCanceled = true;
        }

        public RunnableC29077p(float smoothness, int duration) {
            this.mAlpha = smoothness;
            this.mDurationF = duration;
            float f11 = 1.0f / ((smoothness * 2.0f) * (1.0f - smoothness));
            this.f109506mD = f11;
            this.f109503mA = f11;
            this.f109504mB = smoothness / ((smoothness - 1.0f) * 2.0f);
            this.f109505mC = 1.0f / (1.0f - smoothness);
        }

        public float transform(float frac) {
            float f11 = this.mAlpha;
            if (frac < f11) {
                return this.f109503mA * frac * frac;
            }
            if (frac < 1.0f - f11) {
                return this.f109504mB + (this.f109505mC * frac);
            }
            float f12 = frac - 1.0f;
            return 1.0f - ((this.f109506mD * f12) * f12);
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.mCanceled) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            float fUptimeMillis = (SystemClock.uptimeMillis() - this.mStartTime) / this.mDurationF;
            if (fUptimeMillis >= 1.0f) {
                onUpdate(1.0f, 1.0f);
                onStop();
            } else {
                onUpdate(fUptimeMillis, transform(fUptimeMillis));
                DragSortListView.this.post(this);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }

        public void start() {
            this.mStartTime = SystemClock.uptimeMillis();
            this.mCanceled = false;
            onStart();
            DragSortListView.this.post(this);
        }

        public void onStart() {
        }

        public void onStop() {
        }

        public void onUpdate(float frac, float smoothFrac) {
        }
    }

    /* renamed from: A0 */
    public boolean m116566A0(boolean remove) {
        this.f109454b1 = false;
        return m116567B0(remove, 0.0f);
    }

    /* renamed from: C0 */
    public boolean m116568C0(boolean remove, float velocityX) {
        this.f109454b1 = true;
        return m116567B0(remove, velocityX);
    }

    /* renamed from: T */
    public final void m116580T() {
        this.f109470m = -1;
        this.f109467j = -1;
        this.f109468k = -1;
        this.f109466i = -1;
    }

    /* renamed from: W */
    public final void m116583W() {
        this.f109444W = 0;
        this.f109440T = false;
        if (this.f109479v == 3) {
            this.f109479v = 0;
        }
        this.f109465h = this.f109464g;
        this.f109461e1 = false;
        this.f109446X0.m116621b();
    }

    /* renamed from: X */
    public final void m116584X(int movePos, View moveItem, boolean forceInvalidate) {
        this.f109443V0 = true;
        m116569D0();
        int i11 = this.f109467j;
        int i12 = this.f109468k;
        boolean zM116570E0 = m116570E0();
        if (zM116570E0) {
            m116572K();
            setSelectionFromTop(movePos, (moveItem.getTop() + m116576O(movePos, moveItem, i11, i12)) - getPaddingTop());
            layoutChildren();
        }
        if (zM116570E0 || forceInvalidate) {
            invalidate();
        }
        this.f109443V0 = false;
    }

    /* renamed from: a0 */
    public final void m116587a0(int which) {
        this.f109479v = 1;
        InterfaceC29076o interfaceC29076o = this.f109477t;
        if (interfaceC29076o != null) {
            interfaceC29076o.remove(which);
        }
        m116582V();
        m116575N();
        m116580T();
        if (this.f109440T) {
            this.f109479v = 3;
        } else {
            this.f109479v = 0;
        }
    }

    /* renamed from: c0 */
    public final void m116589c0() {
        int i11;
        this.f109479v = 2;
        if (this.f109476s != null && (i11 = this.f109466i) >= 0 && i11 < getCount()) {
            int headerViewsCount = getHeaderViewsCount();
            this.f109476s.mo27104U(this.f109470m - headerViewsCount, this.f109466i - headerViewsCount);
        }
        m116582V();
        m116575N();
        m116580T();
        m116572K();
        if (this.f109440T) {
            this.f109479v = 3;
        } else {
            this.f109479v = 0;
        }
    }

    /* renamed from: j0 */
    public final void m116594j0() {
        this.f109463f1 = true;
    }

    /* renamed from: t0 */
    public void m116604t0(int which) {
        this.f109454b1 = false;
        m116605u0(which, 0.0f);
    }

    public DragSortListView(Context context, AttributeSet attrs) {
        int i11;
        super(context, attrs);
        this.f109452b = new Point();
        this.f109455c = new Point();
        this.f109460e = false;
        this.f109464g = 1.0f;
        this.f109465h = 1.0f;
        this.f109469l = false;
        this.f109478u = true;
        this.f109479v = 0;
        this.f109480w = 1;
        this.f109483z = 0;
        this.f109419A = new View[1];
        this.f109421C = 0.33333334f;
        this.f109423D = 0.33333334f;
        this.f109430K = 0.5f;
        this.f109431L = new C29062a();
        this.f109438R = 0;
        this.f109439S = false;
        this.f109440T = false;
        this.f109441U = null;
        this.f109444W = 0;
        this.f109450a0 = 0.25f;
        this.f109453b0 = 0.0f;
        this.f109422C0 = false;
        this.f109443V0 = false;
        this.f109445W0 = false;
        this.f109446X0 = new C29073l(3);
        this.f109457c1 = 0.0f;
        this.f109461e1 = false;
        this.f109463f1 = false;
        int i12 = 150;
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, C25727R.styleable.DragSortListView, 0, 0);
            this.f109480w = Math.max(1, typedArrayObtainStyledAttributes.getDimensionPixelSize(C25727R.styleable.DragSortListView_collapsed_height, 1));
            boolean z11 = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.DragSortListView_track_drag_sort, false);
            this.f109422C0 = z11;
            if (z11) {
                this.f109436P0 = new C29069h();
            }
            float f11 = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.DragSortListView_float_alpha, this.f109464g);
            this.f109464g = f11;
            this.f109465h = f11;
            this.f109478u = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.DragSortListView_drag_enabled, this.f109478u);
            float fMax = Math.max(0.0f, Math.min(1.0f, 1.0f - typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.DragSortListView_slide_shuffle_speed, 0.75f)));
            this.f109450a0 = fMax;
            this.f109469l = fMax > 0.0f;
            setDragScrollStart(typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.DragSortListView_drag_scroll_start, this.f109421C));
            this.f109430K = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.DragSortListView_max_drag_scroll_speed, this.f109430K);
            int i13 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.DragSortListView_remove_animation_duration, 150);
            i11 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.DragSortListView_drop_animation_duration, 150);
            if (typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.DragSortListView_use_default_controller, true)) {
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.DragSortListView_remove_enabled, false);
                int i14 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.DragSortListView_remove_mode, 1);
                boolean z13 = typedArrayObtainStyledAttributes.getBoolean(C25727R.styleable.DragSortListView_sort_enabled, true);
                int i15 = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.DragSortListView_drag_start_mode, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.DragSortListView_drag_handle_id, 0);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.DragSortListView_fling_handle_id, 0);
                int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(C25727R.styleable.DragSortListView_click_remove_id, 0);
                int color = typedArrayObtainStyledAttributes.getColor(C25727R.styleable.DragSortListView_float_background_color, 0);
                ViewOnTouchListenerC29081b viewOnTouchListenerC29081b = new ViewOnTouchListenerC29081b(this, resourceId, i15, i14, resourceId3, resourceId2);
                viewOnTouchListenerC29081b.m116644u(z12);
                viewOnTouchListenerC29081b.m116646w(z13);
                viewOnTouchListenerC29081b.m116650d(color);
                this.f109441U = viewOnTouchListenerC29081b;
                setOnTouchListener(viewOnTouchListenerC29081b);
            }
            typedArrayObtainStyledAttributes.recycle();
            i12 = i13;
        } else {
            i11 = 150;
        }
        this.f109420B = new RunnableC29067f();
        if (i12 > 0) {
            this.f109447Y0 = new C29075n(0.5f, i12);
        }
        if (i11 > 0) {
            this.f109451a1 = new C29070i(0.5f, i11);
        }
        this.f109442V = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        this.f109462f = new C29063b();
    }

    /* renamed from: l */
    public static /* synthetic */ float m116550l(DragSortListView dragSortListView, float f11) {
        float f12 = dragSortListView.f109457c1 + f11;
        dragSortListView.f109457c1 = f12;
        return f12;
    }

    /* renamed from: v0 */
    public static int m116561v0(int value, int offset, int lowerBound, int upperBound) {
        int i11 = upperBound - lowerBound;
        int i12 = value + offset;
        return i12 < lowerBound ? i12 + i11 : i12 >= upperBound ? i12 - i11 : i12;
    }

    /* renamed from: B0 */
    public boolean m116567B0(boolean remove, float velocityX) throws IOException {
        if (this.f109449a == null) {
            return false;
        }
        this.f109420B.stopScrolling(true);
        if (remove) {
            m116605u0(this.f109470m - getHeaderViewsCount(), velocityX);
        } else {
            C29070i c29070i = this.f109451a1;
            if (c29070i != null) {
                c29070i.start();
            } else {
                m116589c0();
            }
        }
        if (this.f109422C0) {
            this.f109436P0.m116616d();
        }
        return true;
    }

    /* renamed from: D0 */
    public final void m116569D0() {
        int i11;
        int i12;
        if (this.f109441U != null) {
            this.f109455c.set(this.f109432M, this.f109433N);
            this.f109441U.mo116619c(this.f109449a, this.f109452b, this.f109455c);
        }
        Point point = this.f109452b;
        int i13 = point.x;
        int i14 = point.y;
        int paddingLeft = getPaddingLeft();
        int i15 = this.f109438R;
        if ((i15 & 1) == 0 && i13 > paddingLeft) {
            this.f109452b.x = paddingLeft;
        } else if ((i15 & 2) == 0 && i13 < paddingLeft) {
            this.f109452b.x = paddingLeft;
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int paddingTop = getPaddingTop();
        if (firstVisiblePosition < headerViewsCount) {
            paddingTop = getChildAt((headerViewsCount - firstVisiblePosition) - 1).getBottom();
        }
        if ((this.f109438R & 8) == 0 && firstVisiblePosition <= (i12 = this.f109470m)) {
            paddingTop = Math.max(getChildAt(i12 - firstVisiblePosition).getTop(), paddingTop);
        }
        int height = getHeight() - getPaddingBottom();
        if (lastVisiblePosition >= (getCount() - footerViewsCount) - 1) {
            height = getChildAt(((getCount() - footerViewsCount) - 1) - firstVisiblePosition).getBottom();
        }
        if ((this.f109438R & 4) == 0 && lastVisiblePosition >= (i11 = this.f109470m)) {
            height = Math.min(getChildAt(i11 - firstVisiblePosition).getBottom(), height);
        }
        if (i14 < paddingTop) {
            this.f109452b.y = paddingTop;
        } else {
            int i16 = this.f109481x;
            if (i14 + i16 > height) {
                this.f109452b.y = height - i16;
            }
        }
        this.f109458d = this.f109452b.y + this.f109482y;
    }

    /* renamed from: S */
    public void m116579S() {
        if (this.f109479v == 4) {
            this.f109420B.stopScrolling(true);
            m116582V();
            m116580T();
            m116572K();
            if (this.f109440T) {
                this.f109479v = 3;
            } else {
                this.f109479v = 0;
            }
        }
    }

    /* renamed from: U */
    public final void m116581U(int x11, int y11) {
        Point point = this.f109452b;
        point.x = x11 - this.f109471n;
        point.y = y11 - this.f109472o;
        m116585Y(true);
        int iMin = Math.min(y11, this.f109458d + this.f109482y);
        int iMax = Math.max(y11, this.f109458d - this.f109482y);
        int scrollDir = this.f109420B.getScrollDir();
        int i11 = this.f109435P;
        if (iMin > i11 && iMin > this.f109425F && scrollDir != 1) {
            if (scrollDir != -1) {
                this.f109420B.stopScrolling(true);
            }
            this.f109420B.startScrolling(1);
        } else if (iMax < i11 && iMax < this.f109424E && scrollDir != 0) {
            if (scrollDir != -1) {
                this.f109420B.stopScrolling(true);
            }
            this.f109420B.startScrolling(0);
        } else {
            if (iMax < this.f109424E || iMin > this.f109425F || !this.f109420B.isScrolling()) {
                return;
            }
            this.f109420B.stopScrolling(true);
        }
    }

    /* renamed from: V */
    public final void m116582V() {
        View view = this.f109449a;
        if (view != null) {
            view.setVisibility(8);
            InterfaceC29072k interfaceC29072k = this.f109441U;
            if (interfaceC29072k != null) {
                interfaceC29072k.mo116617a(this.f109449a);
            }
            this.f109449a = null;
            invalidate();
        }
    }

    /* renamed from: Z */
    public final void m116586Z() {
        m116587a0(this.f109470m - getHeaderViewsCount());
    }

    /* renamed from: e0 */
    public final int m116590e0(int position) {
        View view;
        if (position == this.f109470m) {
            return 0;
        }
        View childAt = getChildAt(position - getFirstVisiblePosition());
        if (childAt != null) {
            return m116591f0(position, childAt, false);
        }
        int iM116622c = this.f109446X0.m116622c(position);
        if (iM116622c != -1) {
            return iM116622c;
        }
        ListAdapter adapter = getAdapter();
        int itemViewType = adapter.getItemViewType(position);
        int viewTypeCount = adapter.getViewTypeCount();
        if (viewTypeCount != this.f109419A.length) {
            this.f109419A = new View[viewTypeCount];
        }
        if (itemViewType >= 0) {
            View view2 = this.f109419A[itemViewType];
            if (view2 == null) {
                view = adapter.getView(position, null, this);
                this.f109419A[itemViewType] = view;
            } else {
                view = adapter.getView(position, view2, this);
            }
        } else {
            view = adapter.getView(position, null, this);
        }
        int iM116591f0 = m116591f0(position, view, true);
        this.f109446X0.m116620a(position, iM116591f0);
        return iM116591f0;
    }

    /* renamed from: f0 */
    public final int m116591f0(int position, View item, boolean invalidChildHeight) {
        int i11;
        if (position == this.f109470m) {
            return 0;
        }
        if (position >= getHeaderViewsCount() && position < getCount() - getFooterViewsCount()) {
            item = ((ViewGroup) item).getChildAt(0);
        }
        ViewGroup.LayoutParams layoutParams = item.getLayoutParams();
        if (layoutParams != null && (i11 = layoutParams.height) > 0) {
            return i11;
        }
        int height = item.getHeight();
        if (height != 0 && !invalidChildHeight) {
            return height;
        }
        m116598n0(item);
        return item.getMeasuredHeight();
    }

    public float getFloatAlpha() {
        return this.f109465h;
    }

    public ListAdapter getInputAdapter() {
        C29064c c29064c = this.f109456c0;
        if (c29064c == null) {
            return null;
        }
        return c29064c.m116612a();
    }

    /* renamed from: k0 */
    public boolean m116595k0() {
        return this.f109478u;
    }

    /* renamed from: l0 */
    public boolean m116596l0() {
        return this.f109461e1;
    }

    /* renamed from: m0 */
    public final void m116597m0() {
        View view = this.f109449a;
        if (view != null) {
            m116598n0(view);
            int measuredHeight = this.f109449a.getMeasuredHeight();
            this.f109481x = measuredHeight;
            this.f109482y = measuredHeight / 2;
        }
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        boolean z11;
        if (!this.f109478u) {
            return super.onInterceptTouchEvent(ev2);
        }
        m116606w0(ev2);
        this.f109439S = true;
        int action = ev2.getAction() & 255;
        if (action == 0) {
            if (this.f109479v != 0) {
                this.f109445W0 = true;
                return true;
            }
            this.f109440T = true;
        }
        if (this.f109449a != null) {
            z11 = true;
        } else {
            if (super.onInterceptTouchEvent(ev2)) {
                this.f109461e1 = true;
                z11 = true;
            } else {
                z11 = false;
            }
            if (action == 1 || action == 3) {
                m116583W();
            } else if (z11) {
                this.f109444W = 1;
            } else {
                this.f109444W = 2;
            }
        }
        if (action != 1 && action != 3) {
            return z11;
        }
        this.f109440T = false;
        return z11;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev2) {
        boolean z11 = false;
        if (this.f109445W0) {
            this.f109445W0 = false;
            return false;
        }
        if (!this.f109478u) {
            return super.onTouchEvent(ev2);
        }
        boolean z12 = this.f109439S;
        this.f109439S = false;
        if (!z12) {
            m116606w0(ev2);
        }
        int i11 = this.f109479v;
        if (i11 == 4) {
            m116601q0(ev2);
            return true;
        }
        if (i11 == 0 && super.onTouchEvent(ev2)) {
            z11 = true;
        }
        int action = ev2.getAction() & 255;
        if (action == 1 || action == 3) {
            m116583W();
            return z11;
        }
        if (z11) {
            this.f109444W = 1;
        }
        return z11;
    }

    /* renamed from: p0 */
    public void m116600p0(int from, int to2) {
        if (this.f109476s != null) {
            int count = getInputAdapter().getCount();
            if (from < 0 || from >= count || to2 < 0 || to2 >= count) {
                return;
            }
            this.f109476s.mo27104U(from, to2);
        }
    }

    @Override // android.widget.AbsListView, android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f109443V0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        this.f109459d1 = adapter;
        if (adapter != null) {
            this.f109456c0 = new C29064c(adapter);
            adapter.registerDataSetObserver(this.f109462f);
            if (adapter instanceof InterfaceC29071j) {
                setDropListener((InterfaceC29071j) adapter);
            }
            if (adapter instanceof InterfaceC29065d) {
                setDragListener((InterfaceC29065d) adapter);
            }
            if (adapter instanceof InterfaceC29076o) {
                setRemoveListener((InterfaceC29076o) adapter);
            }
        } else {
            this.f109456c0 = null;
        }
        super.setAdapter((ListAdapter) this.f109456c0);
    }

    public void setDragEnabled(boolean enabled) {
        this.f109478u = enabled;
    }

    public void setDragListener(InterfaceC29065d l11) {
        this.f109475r = l11;
    }

    public void setDragScrollProfile(InterfaceC29066e ssp) {
        if (ssp != null) {
            this.f109431L = ssp;
        }
    }

    public void setDropListener(InterfaceC29071j l11) {
        this.f109476s = l11;
    }

    public void setFloatAlpha(float alpha) {
        this.f109465h = alpha;
    }

    public void setFloatViewManager(InterfaceC29072k manager) {
        this.f109441U = manager;
    }

    public void setMaxScrollSpeed(float max) {
        this.f109430K = max;
    }

    public void setRemoveListener(InterfaceC29076o l11) {
        this.f109477t = l11;
    }

    /* renamed from: u0 */
    public void m116605u0(int which, float velocityX) {
        int i11 = this.f109479v;
        if (i11 == 0 || i11 == 4) {
            if (i11 == 0) {
                int headerViewsCount = getHeaderViewsCount() + which;
                this.f109470m = headerViewsCount;
                this.f109467j = headerViewsCount;
                this.f109468k = headerViewsCount;
                this.f109466i = headerViewsCount;
                View childAt = getChildAt(headerViewsCount - getFirstVisiblePosition());
                if (childAt != null) {
                    childAt.setVisibility(4);
                }
            }
            this.f109479v = 1;
            this.f109457c1 = velocityX;
            if (this.f109440T) {
                int i12 = this.f109444W;
                if (i12 == 1) {
                    super.onTouchEvent(this.f109442V);
                } else if (i12 == 2) {
                    super.onInterceptTouchEvent(this.f109442V);
                }
            }
            C29075n c29075n = this.f109447Y0;
            if (c29075n != null) {
                c29075n.start();
            } else {
                m116587a0(which);
            }
        }
    }

    /* renamed from: x0 */
    public void m116607x0(float upperFrac, float lowerFrac) {
        if (lowerFrac > 0.5f) {
            this.f109423D = 0.5f;
        } else {
            this.f109423D = lowerFrac;
        }
        if (upperFrac > 0.5f) {
            this.f109421C = 0.5f;
        } else {
            this.f109421C = upperFrac;
        }
        if (getHeight() != 0) {
            m116571F0();
        }
    }

    /* renamed from: y0 */
    public boolean m116608y0(int position, int dragFlags, int deltaX, int deltaY) {
        View viewMo116618b;
        if (!this.f109440T || this.f109441U == null) {
            return false;
        }
        ListAdapter listAdapter = this.f109459d1;
        if ((!(listAdapter instanceof C29080a) || ((C29080a) listAdapter).mo49830b(position)) && (viewMo116618b = this.f109441U.mo116618b(position)) != null) {
            return m116609z0(position, viewMo116618b, dragFlags, deltaX, deltaY);
        }
        return false;
    }

    /* renamed from: z0 */
    public boolean m116609z0(int position, View floatView, int dragFlags, int deltaX, int deltaY) {
        if (this.f109479v != 0 || !this.f109440T || this.f109449a != null || floatView == null || !this.f109478u) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        int headerViewsCount = position + getHeaderViewsCount();
        this.f109467j = headerViewsCount;
        this.f109468k = headerViewsCount;
        this.f109470m = headerViewsCount;
        this.f109466i = headerViewsCount;
        this.f109479v = 4;
        this.f109438R = dragFlags;
        this.f109449a = floatView;
        m116597m0();
        this.f109471n = deltaX;
        this.f109472o = deltaY;
        int i11 = this.f109433N;
        this.f109437Q = i11;
        Point point = this.f109452b;
        point.x = this.f109432M - deltaX;
        point.y = i11 - deltaY;
        View childAt = getChildAt(this.f109470m - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setVisibility(4);
        }
        if (this.f109422C0) {
            this.f109436P0.m116615c();
        }
        int i12 = this.f109444W;
        if (i12 == 1) {
            super.onTouchEvent(this.f109442V);
        } else if (i12 == 2) {
            super.onInterceptTouchEvent(this.f109442V);
        }
        requestLayout();
        C29074m c29074m = this.f109448Z0;
        if (c29074m != null) {
            c29074m.start();
        }
        return true;
    }

    /* renamed from: P */
    public static int m116536P(SparseBooleanArray cip, int rangeStart, int rangeEnd, int[] runStart, int[] runEnd) {
        int iKeyAt;
        int iM116541d0 = m116541d0(cip, rangeStart, rangeEnd);
        if (iM116541d0 == -1) {
            return 0;
        }
        int iKeyAt2 = cip.keyAt(iM116541d0);
        int i11 = iKeyAt2 + 1;
        int i12 = 0;
        for (int i13 = iM116541d0 + 1; i13 < cip.size() && (iKeyAt = cip.keyAt(i13)) < rangeEnd; i13++) {
            if (cip.valueAt(i13)) {
                if (iKeyAt == i11) {
                    i11++;
                } else {
                    runStart[i12] = iKeyAt2;
                    runEnd[i12] = i11;
                    i12++;
                    i11 = iKeyAt + 1;
                    iKeyAt2 = iKeyAt;
                }
            }
        }
        if (i11 == rangeEnd) {
            i11 = rangeStart;
        }
        runStart[i12] = iKeyAt2;
        runEnd[i12] = i11;
        int i14 = i12 + 1;
        if (i14 > 1 && runStart[0] == rangeStart && runEnd[i12] == rangeStart) {
            runStart[0] = runStart[i12];
            return i12;
        }
        return i14;
    }

    /* renamed from: d0 */
    public static int m116541d0(SparseBooleanArray sba, int rangeStart, int rangeEnd) {
        int size = sba.size();
        int iM116547i0 = m116547i0(sba, rangeStart);
        while (iM116547i0 < size && sba.keyAt(iM116547i0) < rangeEnd && !sba.valueAt(iM116547i0)) {
            iM116547i0++;
        }
        if (iM116547i0 != size && sba.keyAt(iM116547i0) < rangeEnd) {
            return iM116547i0;
        }
        return -1;
    }

    /* renamed from: i0 */
    public static int m116547i0(SparseBooleanArray sba, int key) {
        int size = sba.size();
        int i11 = 0;
        while (size - i11 > 0) {
            int i12 = (i11 + size) >> 1;
            if (sba.keyAt(i12) < key) {
                i11 = i12 + 1;
            } else {
                size = i12;
            }
        }
        return i11;
    }

    /* renamed from: E0 */
    public final boolean m116570E0() {
        int i11;
        int i12;
        boolean z11;
        int firstVisiblePosition = getFirstVisiblePosition();
        int count = this.f109467j;
        View childAt = getChildAt(count - firstVisiblePosition);
        if (childAt == null) {
            count = (getChildCount() / 2) + firstVisiblePosition;
            childAt = getChildAt(count - firstVisiblePosition);
        }
        int top2 = childAt.getTop();
        int height = childAt.getHeight();
        int iM116593h0 = m116593h0(count, top2);
        int dividerHeight = getDividerHeight();
        if (this.f109458d < iM116593h0) {
            while (count >= 0) {
                count--;
                int iM116592g0 = m116592g0(count);
                if (count == 0) {
                    i11 = (top2 - dividerHeight) - iM116592g0;
                    int i13 = iM116593h0;
                    iM116593h0 = i11;
                    i12 = i13;
                    break;
                }
                top2 -= iM116592g0 + dividerHeight;
                int iM116593h02 = m116593h0(count, top2);
                if (this.f109458d >= iM116593h02) {
                    i12 = iM116593h0;
                    iM116593h0 = iM116593h02;
                    break;
                }
                iM116593h0 = iM116593h02;
            }
            i12 = iM116593h0;
        } else {
            int count2 = getCount();
            while (count < count2) {
                if (count == count2 - 1) {
                    i11 = top2 + dividerHeight + height;
                    int i132 = iM116593h0;
                    iM116593h0 = i11;
                    i12 = i132;
                    break;
                }
                top2 += height + dividerHeight;
                int i14 = count + 1;
                int iM116592g02 = m116592g0(i14);
                int iM116593h03 = m116593h0(i14, top2);
                if (this.f109458d < iM116593h03) {
                    i12 = iM116593h0;
                    iM116593h0 = iM116593h03;
                    break;
                }
                count = i14;
                height = iM116592g02;
                iM116593h0 = iM116593h03;
            }
            i12 = iM116593h0;
        }
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        int i15 = this.f109467j;
        int i16 = this.f109468k;
        float f11 = this.f109453b0;
        if (this.f109469l) {
            int iAbs = Math.abs(iM116593h0 - i12);
            int i17 = this.f109458d;
            if (i17 < iM116593h0) {
                int i18 = iM116593h0;
                iM116593h0 = i12;
                i12 = i18;
            }
            int i19 = (int) (this.f109450a0 * 0.5f * iAbs);
            float f12 = i19;
            int i21 = iM116593h0 + i19;
            int i22 = i12 - i19;
            if (i17 < i21) {
                this.f109467j = count - 1;
                this.f109468k = count;
                this.f109453b0 = ((i21 - i17) * 0.5f) / f12;
            } else if (i17 < i22) {
                this.f109467j = count;
                this.f109468k = count;
            } else {
                this.f109467j = count;
                this.f109468k = count + 1;
                this.f109453b0 = (((i12 - i17) / f12) + 1.0f) * 0.5f;
            }
        } else {
            this.f109467j = count;
            this.f109468k = count;
        }
        if (this.f109467j < headerViewsCount) {
            this.f109467j = headerViewsCount;
            this.f109468k = headerViewsCount;
            count = headerViewsCount;
        } else if (this.f109468k >= getCount() - footerViewsCount) {
            count = (getCount() - footerViewsCount) - 1;
            this.f109467j = count;
            this.f109468k = count;
        }
        if (this.f109467j == i15 && this.f109468k == i16 && this.f109453b0 == f11) {
            z11 = false;
        } else {
            z11 = true;
        }
        int i23 = this.f109466i;
        if (count != i23) {
            InterfaceC29065d interfaceC29065d = this.f109475r;
            if (interfaceC29065d != null) {
                interfaceC29065d.mo82265c(i23 - headerViewsCount, count - headerViewsCount);
            }
            this.f109466i = count;
            return true;
        }
        return z11;
    }

    /* renamed from: F0 */
    public final void m116571F0() {
        int paddingTop = getPaddingTop();
        float height = (getHeight() - paddingTop) - getPaddingBottom();
        float f11 = paddingTop;
        float f12 = (this.f109421C * height) + f11;
        this.f109427H = f12;
        float f13 = ((1.0f - this.f109423D) * height) + f11;
        this.f109426G = f13;
        this.f109424E = (int) f12;
        this.f109425F = (int) f13;
        this.f109428I = f12 - f11;
        this.f109429J = (paddingTop + r1) - f13;
    }

    /* renamed from: K */
    public final void m116572K() {
        int firstVisiblePosition = getFirstVisiblePosition();
        int lastVisiblePosition = getLastVisiblePosition();
        int iMin = Math.min(lastVisiblePosition - firstVisiblePosition, ((getCount() - 1) - getFooterViewsCount()) - firstVisiblePosition);
        for (int iMax = Math.max(0, getHeaderViewsCount() - firstVisiblePosition); iMax <= iMin; iMax++) {
            View childAt = getChildAt(iMax);
            if (childAt != null) {
                m116574M(firstVisiblePosition + iMax, childAt, false);
            }
        }
    }

    /* renamed from: L */
    public final void m116573L(int position) {
        View childAt = getChildAt(position - getFirstVisiblePosition());
        if (childAt != null) {
            m116574M(position, childAt, false);
        }
    }

    /* renamed from: M */
    public final void m116574M(int position, View v11, boolean invalidChildHeight) {
        int iM116578R;
        int i11;
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        if (position != this.f109470m && position != this.f109467j && position != this.f109468k) {
            iM116578R = -2;
        } else {
            iM116578R = m116578R(position, v11, invalidChildHeight);
        }
        if (iM116578R != layoutParams.height) {
            layoutParams.height = iM116578R;
            v11.setLayoutParams(layoutParams);
        }
        if (position == this.f109467j || position == this.f109468k) {
            int i12 = this.f109470m;
            if (position < i12) {
                ((DragSortItemView) v11).setGravity(80);
            } else if (position > i12) {
                ((DragSortItemView) v11).setGravity(48);
            }
        }
        int visibility = v11.getVisibility();
        if (position == this.f109470m && this.f109449a != null) {
            i11 = 4;
        } else {
            i11 = 0;
        }
        if (i11 != visibility) {
            v11.setVisibility(i11);
        }
    }

    /* renamed from: N */
    public final void m116575N() {
        int firstVisiblePosition = getFirstVisiblePosition();
        if (this.f109470m < firstVisiblePosition) {
            int top2 = 0;
            View childAt = getChildAt(0);
            if (childAt != null) {
                top2 = childAt.getTop();
            }
            setSelectionFromTop(firstVisiblePosition - 1, top2 - getPaddingTop());
        }
    }

    /* renamed from: O */
    public final int m116576O(int movePos, View moveItem, int oldFirstExpPos, int oldSecondExpPos) {
        int i11;
        int i12;
        int iM116590e0 = m116590e0(movePos);
        int height = moveItem.getHeight();
        int iM116577Q = m116577Q(movePos, iM116590e0);
        int i13 = this.f109470m;
        if (movePos != i13) {
            i11 = height - iM116590e0;
            i12 = iM116577Q - iM116590e0;
        } else {
            i11 = height;
            i12 = iM116577Q;
        }
        int i14 = this.f109481x;
        int i15 = this.f109467j;
        if (i13 != i15 && i13 != this.f109468k) {
            i14 -= this.f109480w;
        }
        if (movePos <= oldFirstExpPos) {
            if (movePos <= i15) {
                return 0;
            }
            return i14 - i12;
        }
        if (movePos == oldSecondExpPos) {
            if (movePos <= i15) {
                return i11 - i14;
            }
            if (movePos == this.f109468k) {
                return height - iM116577Q;
            }
            return i11;
        }
        if (movePos <= i15) {
            return 0 - i14;
        }
        if (movePos != this.f109468k) {
            return 0;
        }
        return 0 - i12;
    }

    /* renamed from: Q */
    public final int m116577Q(int position, int childHeight) {
        boolean z11;
        getDividerHeight();
        if (this.f109469l && this.f109467j != this.f109468k) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i11 = this.f109481x;
        int i12 = this.f109480w;
        int i13 = i11 - i12;
        int i14 = (int) (this.f109453b0 * i13);
        int i15 = this.f109470m;
        if (position == i15) {
            if (i15 == this.f109467j) {
                if (z11) {
                    return i14 + i12;
                }
                return i11;
            }
            if (i15 == this.f109468k) {
                return i11 - i14;
            }
            return i12;
        }
        if (position == this.f109467j) {
            if (z11) {
                return childHeight + i14;
            }
            return childHeight + i13;
        }
        if (position == this.f109468k) {
            return (childHeight + i13) - i14;
        }
        return childHeight;
    }

    /* renamed from: R */
    public final int m116578R(int position, View item, boolean invalidChildHeight) {
        return m116577Q(position, m116591f0(position, item, invalidChildHeight));
    }

    /* renamed from: Y */
    public final void m116585Y(boolean forceInvalidate) {
        int firstVisiblePosition = getFirstVisiblePosition() + (getChildCount() / 2);
        View childAt = getChildAt(getChildCount() / 2);
        if (childAt == null) {
            return;
        }
        m116584X(firstVisiblePosition, childAt, forceInvalidate);
    }

    /* renamed from: b0 */
    public final void m116588b0(int expPosition, Canvas canvas) {
        ViewGroup viewGroup;
        int i11;
        int top2;
        Drawable divider = getDivider();
        int dividerHeight = getDividerHeight();
        if (divider != null && dividerHeight != 0 && (viewGroup = (ViewGroup) getChildAt(expPosition - getFirstVisiblePosition())) != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int height = viewGroup.getChildAt(0).getHeight();
            if (expPosition > this.f109470m) {
                top2 = viewGroup.getTop() + height;
                i11 = dividerHeight + top2;
            } else {
                int bottom = viewGroup.getBottom() - height;
                int i12 = bottom - dividerHeight;
                i11 = bottom;
                top2 = i12;
            }
            canvas.save();
            canvas.clipRect(paddingLeft, top2, width, i11);
            divider.setBounds(paddingLeft, top2, width, i11);
            divider.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float f11;
        super.dispatchDraw(canvas);
        if (this.f109479v != 0) {
            int i11 = this.f109467j;
            if (i11 != this.f109470m) {
                m116588b0(i11, canvas);
            }
            int i12 = this.f109468k;
            if (i12 != this.f109467j && i12 != this.f109470m) {
                m116588b0(i12, canvas);
            }
        }
        View view = this.f109449a;
        if (view != null) {
            int width = view.getWidth();
            int height = this.f109449a.getHeight();
            int i13 = this.f109452b.x;
            int width2 = getWidth();
            if (i13 < 0) {
                i13 = -i13;
            }
            if (i13 < width2) {
                float f12 = (width2 - i13) / width2;
                f11 = f12 * f12;
            } else {
                f11 = 0.0f;
            }
            int i14 = (int) (this.f109465h * 255.0f * f11);
            canvas.save();
            Point point = this.f109452b;
            canvas.translate(point.x, point.y);
            canvas.clipRect(0, 0, width, height);
            canvas.saveLayerAlpha(0.0f, 0.0f, width, height, i14, 31);
            this.f109449a.draw(canvas);
            canvas.restore();
            canvas.restore();
        }
    }

    /* renamed from: g0 */
    public final int m116592g0(int position) {
        View childAt = getChildAt(position - getFirstVisiblePosition());
        if (childAt != null) {
            return childAt.getHeight();
        }
        return m116577Q(position, m116590e0(position));
    }

    /* renamed from: h0 */
    public final int m116593h0(int position, int top2) {
        int headerViewsCount = getHeaderViewsCount();
        int footerViewsCount = getFooterViewsCount();
        if (position > headerViewsCount && position < getCount() - footerViewsCount) {
            int dividerHeight = getDividerHeight();
            int i11 = this.f109481x - this.f109480w;
            int iM116590e0 = m116590e0(position);
            int iM116592g0 = m116592g0(position);
            int i12 = this.f109468k;
            int i13 = this.f109470m;
            if (i12 <= i13) {
                if (position == i12 && this.f109467j != i12) {
                    if (position == i13) {
                        top2 += iM116592g0;
                        i11 = this.f109481x;
                    } else {
                        top2 += iM116592g0 - iM116590e0;
                    }
                } else if (position > i12 && position <= i13) {
                }
                top2 -= i11;
            } else if (position > i13 && position <= this.f109467j) {
                top2 += i11;
            } else if (position == i12 && this.f109467j != i12) {
                top2 += iM116592g0 - iM116590e0;
            }
            if (position <= i13) {
                return top2 + (((this.f109481x - dividerHeight) - m116590e0(position - 1)) / 2);
            }
            return top2 + (((iM116590e0 - dividerHeight) - this.f109481x) / 2);
        }
        return top2;
    }

    @Override // android.widget.ListView, android.widget.AbsListView
    public void layoutChildren() {
        super.layoutChildren();
        View view = this.f109449a;
        if (view != null) {
            if (view.isLayoutRequested() && !this.f109460e) {
                m116597m0();
            }
            View view2 = this.f109449a;
            view2.layout(0, 0, view2.getMeasuredWidth(), this.f109449a.getMeasuredHeight());
            this.f109460e = false;
        }
    }

    /* renamed from: n0 */
    public final void m116598n0(View item) {
        int iMakeMeasureSpec;
        ViewGroup.LayoutParams layoutParams = item.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new AbsListView.LayoutParams(-1, -2);
            item.setLayoutParams(layoutParams);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f109483z, getListPaddingLeft() + getListPaddingRight(), layoutParams.width);
        int i11 = layoutParams.height;
        if (i11 > 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        }
        item.measure(childMeasureSpec, iMakeMeasureSpec);
    }

    /* renamed from: o0 */
    public void m116599o0(int from, int to2) {
        int i11;
        int i12;
        SparseBooleanArray checkedItemPositions = getCheckedItemPositions();
        if (to2 < from) {
            i12 = from;
            i11 = to2;
        } else {
            i11 = from;
            i12 = to2;
        }
        int i13 = i12 + 1;
        int[] iArr = new int[checkedItemPositions.size()];
        int[] iArr2 = new int[checkedItemPositions.size()];
        int iM116536P = m116536P(checkedItemPositions, i11, i13, iArr, iArr2);
        if (iM116536P != 1 || iArr[0] != iArr2[0]) {
            if (from < to2) {
                for (int i14 = 0; i14 != iM116536P; i14++) {
                    setItemChecked(m116561v0(iArr[i14], -1, i11, i13), true);
                    setItemChecked(m116561v0(iArr2[i14], -1, i11, i13), false);
                }
                return;
            }
            for (int i15 = 0; i15 != iM116536P; i15++) {
                setItemChecked(iArr[i15], false);
                setItemChecked(iArr2[i15], true);
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws IOException {
        super.onDraw(canvas);
        if (this.f109422C0) {
            this.f109436P0.m116613a();
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        View view = this.f109449a;
        if (view != null) {
            if (view.isLayoutRequested()) {
                m116597m0();
            }
            this.f109460e = true;
        }
        this.f109483z = widthMeasureSpec;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        super.onSizeChanged(w11, h11, oldw, oldh);
        m116571F0();
    }

    /* renamed from: q0 */
    public boolean m116601q0(MotionEvent ev2) {
        ev2.getAction();
        int action = ev2.getAction() & 255;
        if (action != 1) {
            if (action != 2) {
                if (action == 3) {
                    if (this.f109479v == 4) {
                        m116579S();
                    }
                    m116583W();
                }
            } else {
                m116581U((int) ev2.getX(), (int) ev2.getY());
            }
        } else {
            if (this.f109479v == 4) {
                m116566A0(false);
            }
            m116583W();
        }
        return true;
    }

    /* renamed from: r0 */
    public final void m116602r0() {
        C6335d.m22919d().mo22905d("mobeta", "mSrcPos=" + this.f109470m + " mFirstExpPos=" + this.f109467j + " mSecondExpPos=" + this.f109468k);
    }

    /* renamed from: s0 */
    public void m116603s0(int position) {
        int i11;
        SparseBooleanArray checkedItemPositions = getCheckedItemPositions();
        if (checkedItemPositions.size() != 0) {
            int[] iArr = new int[checkedItemPositions.size()];
            int[] iArr2 = new int[checkedItemPositions.size()];
            int iKeyAt = checkedItemPositions.keyAt(checkedItemPositions.size() - 1) + 1;
            int iM116536P = m116536P(checkedItemPositions, position, iKeyAt, iArr, iArr2);
            for (int i12 = 0; i12 != iM116536P; i12++) {
                int i13 = iArr[i12];
                if (i13 != position && ((i11 = iArr2[i12]) >= i13 || i11 <= position)) {
                    setItemChecked(m116561v0(i13, -1, position, iKeyAt), true);
                }
                setItemChecked(m116561v0(iArr2[i12], -1, position, iKeyAt), false);
            }
        }
    }

    public void setDragScrollStart(float heightFraction) {
        m116607x0(heightFraction, heightFraction);
    }

    public void setDragSortListener(InterfaceC29068g l11) {
        setDropListener(l11);
        setDragListener(l11);
        setRemoveListener(l11);
    }

    /* renamed from: w0 */
    public final void m116606w0(MotionEvent ev2) {
        int action = ev2.getAction() & 255;
        if (action != 0) {
            this.f109434O = this.f109432M;
            this.f109435P = this.f109433N;
        }
        this.f109432M = (int) ev2.getX();
        int y11 = (int) ev2.getY();
        this.f109433N = y11;
        if (action == 0) {
            this.f109434O = this.f109432M;
            this.f109435P = y11;
        }
        this.f109473p = ((int) ev2.getRawX()) - this.f109432M;
        this.f109474q = ((int) ev2.getRawY()) - this.f109433N;
    }
}
