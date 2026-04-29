package com.chaoxing.reader.epub;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.C23506a0;
import com.chaoxing.reader.C23721i;
import com.chaoxing.reader.C23906w;
import com.chaoxing.reader.C23908y;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.DialogC23718f;
import com.chaoxing.reader.epub.BookmarkView;
import com.chaoxing.reader.epub.BottomBar;
import com.chaoxing.reader.epub.C23618b;
import com.chaoxing.reader.epub.C23629d2;
import com.chaoxing.reader.epub.CatalogView;
import com.chaoxing.reader.epub.DashView;
import com.chaoxing.reader.epub.EpubActivity;
import com.chaoxing.reader.epub.EpubPage;
import com.chaoxing.reader.epub.EpubViewModel;
import com.chaoxing.reader.epub.NaviView;
import com.chaoxing.reader.epub.animation.PageMode;
import com.chaoxing.reader.epub.mark.BookMarks;
import com.chaoxing.reader.epub.mark.C23662a;
import com.chaoxing.reader.epub.mark.PageMark;
import com.chaoxing.reader.epub.nativeapi.Bookmark;
import com.chaoxing.reader.epub.nativeapi.Catalog;
import com.chaoxing.reader.epub.nativeapi.EpubDocument;
import com.chaoxing.reader.epub.nativeapi.PageInfo;
import com.chaoxing.reader.epub.widget.BookPageView;
import com.chaoxing.reader.epub.widget.C23706b;
import com.chaoxing.reader.epub.widget.DocumentPager;
import com.chaoxing.reader.epub.widget.PagerLayoutManager;
import com.chaoxing.reader.epub.widget.TopBar;
import com.chaoxing.reader.p262db.Preference;
import com.chaoxing.reader.p262db.ReadingRecord;
import com.chaoxing.reader.pdz.C23823c;
import com.chaoxing.reader.statistics.StatisticsTimer;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23883h;
import com.chaoxing.reader.util.C23893r;
import com.chaoxing.reader.util.C23896u;
import com.chaoxing.reader.util.C23898w;
import com.chaoxing.reader.util.C23900y;
import com.chaoxing.reader.util.C23901z;
import com.chaoxing.router.reader.bean.BookFormat;
import com.chaoxing.router.reader.bean.CBook;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import ie.C33968n;
import ie.InterfaceC33958d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p789nq.C37993e;
import p824oq.InterfaceC38270a;
import p863pq.C39125a;
import p863pq.C39126b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class EpubActivity extends AppCompatActivity implements C23618b.c, BookPageView.InterfaceC23696d, View.OnClickListener {

    /* renamed from: W0 */
    public static final String f87664W0 = "EPUB_READER";

    /* renamed from: X0 */
    public static final int f87665X0 = 6;

    /* renamed from: a */
    public HandlerC23571d0 f87695a;

    /* renamed from: b */
    public HandlerC23569c0 f87697b;

    /* renamed from: c */
    public EpubViewModel f87699c;

    /* renamed from: d */
    public C23662a f87701d;

    /* renamed from: e */
    public DrawerLayout f87702e;

    /* renamed from: f */
    public TopBar f87703f;

    /* renamed from: g */
    public BottomBar f87704g;

    /* renamed from: h */
    public NaviView f87705h;

    /* renamed from: i */
    public DocumentPager f87706i;

    /* renamed from: j */
    public BookPageView f87707j;

    /* renamed from: k */
    public EpubPagerAdapter f87708k;

    /* renamed from: l */
    public View f87709l;

    /* renamed from: m */
    public View f87710m;

    /* renamed from: n */
    public TextView f87711n;

    /* renamed from: o */
    public C23629d2 f87712o;

    /* renamed from: q */
    public long f87714q;

    /* renamed from: r */
    public EpubPage f87715r;

    /* renamed from: s */
    public int f87716s;

    /* renamed from: t */
    public Catalog f87717t;

    /* renamed from: u */
    public Bookmark f87718u;

    /* renamed from: v */
    public DialogC23718f f87719v;

    /* renamed from: w */
    public C23618b f87720w;

    /* renamed from: x */
    public C23706b f87721x;

    /* renamed from: y */
    public C23689v1 f87722y;

    /* renamed from: p */
    public boolean f87713p = false;

    /* renamed from: z */
    public boolean f87723z = true;

    /* renamed from: A */
    public final InterfaceC23686u1 f87666A = new C23578k();

    /* renamed from: B */
    public final StatisticsTimer.InterfaceC23869b f87667B = new C23588u();

    /* renamed from: C */
    public final Observer<C23717z1<C23672q>> f87668C = new Observer() { // from class: com.chaoxing.reader.epub.c0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            EpubActivity.m95044X4(this.f87984a, (C23717z1) obj);
        }
    };

    /* renamed from: D */
    public final Observer<C23717z1<Object[]>> f87670D = new Observer() { // from class: com.chaoxing.reader.epub.f0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            EpubActivity.m95077s5(this.f88020a, (C23717z1) obj);
        }
    };

    /* renamed from: E */
    public final Observer<C23717z1<Object[]>> f87671E = new C23589v();

    /* renamed from: F */
    public final Observer<C23717z1<EpubPage>> f87672F = new C23590w();

    /* renamed from: G */
    public final Observer<C23717z1<C23682t0>> f87673G = new Observer() { // from class: com.chaoxing.reader.epub.g0
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            EpubActivity.m95042W4(this.f88026a, (C23717z1) obj);
        }
    };

    /* renamed from: H */
    public final Observer<C23717z1<Object[]>> f87674H = new C23591x();

    /* renamed from: I */
    public final Observer<C23717z1<Object[]>> f87675I = new C23592y();

    /* renamed from: J */
    public final Observer<ReadingRecord> f87676J = new C23593z();

    /* renamed from: K */
    public final Observer<C23717z1<Boolean>> f87677K = new C23565a0();

    /* renamed from: L */
    public final Observer<Preference> f87678L = new C23567b0();

    /* renamed from: M */
    public final Observer<C23717z1<C23691w0>> f87679M = new C23564a();

    /* renamed from: N */
    public final Observer<C23717z1<C23691w0>> f87680N = new C23566b();

    /* renamed from: O */
    public final Observer<C23717z1<C23691w0>> f87681O = new C23568c();

    /* renamed from: P */
    public final Observer<C23717z1<C23691w0>> f87682P = new C23570d();

    /* renamed from: Q */
    public final Observer<C23717z1<C23691w0>> f87684Q = new C23572e();

    /* renamed from: R */
    public final DocumentPager.InterfaceC23697a f87685R = new C23573f();

    /* renamed from: S */
    public final View.OnTouchListener f87686S = new View.OnTouchListener() { // from class: com.chaoxing.reader.epub.h0
        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            return EpubActivity.m95032O4(this.f88029a, view, motionEvent);
        }
    };

    /* renamed from: T */
    public final DrawerLayout.SimpleDrawerListener f87687T = new C23574g();

    /* renamed from: U */
    public final BottomBar.InterfaceC23548e f87688U = new C23575h();

    /* renamed from: V */
    public final NaviView.InterfaceC23608c f87689V = new C23576i();

    /* renamed from: W */
    public final EpubViewModel.InterfaceC23599e f87691W = new C23577j();

    /* renamed from: X */
    public final InterfaceC8103d f87692X = new C23579l();

    /* renamed from: Y */
    public final RecyclerView.OnScrollListener f87693Y = new C23580m();

    /* renamed from: Z */
    public final CatalogView.InterfaceC23554c f87694Z = new C23581n();

    /* renamed from: a0 */
    public final DashView.InterfaceC23563e f87696a0 = new C23582o();

    /* renamed from: b0 */
    public final BookmarkView.InterfaceC23543f f87698b0 = new C23583p();

    /* renamed from: c0 */
    public final InterfaceC23711x1 f87700c0 = new C23584q();

    /* renamed from: C0 */
    public final TopBar.InterfaceC23703a f87669C0 = new C23585r();

    /* renamed from: P0 */
    public final InterfaceC38270a f87683P0 = new C23586s();

    /* renamed from: V0 */
    public final InterfaceC23683t1 f87690V0 = new C23587t();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$a */
    public class C23564a implements Observer<C23717z1<C23691w0>> {
        public C23564a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<C23691w0> resource) {
            C23691w0 c23691w0M95812b;
            if (resource == null || !resource.m95818i() || (c23691w0M95812b = resource.m95812b()) == null) {
                return;
            }
            List<BookMarks> listM95651a = c23691w0M95812b.m95651a();
            EpubActivity.this.f87705h.getBookmarkView().setMarkList(listM95651a);
            EpubActivity.this.f87708k.m95205t(listM95651a);
            if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                EpubActivity.this.f87720w.m95413L(listM95651a);
            }
            EpubActivity.this.m95103L7();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$a0 */
    public class C23565a0 implements Observer<C23717z1<Boolean>> {
        public C23565a0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Boolean> resource) {
            if (resource != null && resource.m95818i()) {
                EpubActivity.this.f87699c.m95254a0(CReader.get().getCallback().getUserId(), EpubActivity.this.f87699c.m95276u().m95567d().getId());
                return;
            }
            if (resource == null || !resource.m95815f()) {
                return;
            }
            EpubActivity.this.f87699c.m95276u().m95560F(true);
            EpubActivity.this.f87699c.m95276u().m95556B(true);
            EpubActivity.this.f87710m.setVisibility(8);
            EpubActivity.this.f87711n.setText(resource.m95813c());
            EpubActivity.this.f87711n.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$b */
    public class C23566b implements Observer<C23717z1<C23691w0>> {
        public C23566b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<C23691w0> resource) {
            if (resource == null || !resource.m95818i()) {
                return;
            }
            C23691w0 c23691w0M95812b = resource.m95812b();
            if (c23691w0M95812b != null) {
                List<PageMark> listM95652b = c23691w0M95812b.m95652b();
                if (EpubActivity.this.f87708k != null) {
                    EpubActivity.this.f87708k.m95210y(listM95652b);
                    EpubActivity.this.f87708k.notifyDataSetChanged();
                }
                if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                    EpubActivity.this.f87720w.m95418Q(listM95652b);
                }
                EpubActivity.this.f87705h.getDashView().setPageMarkList(listM95652b);
            }
            EpubActivity.this.f87699c.m95258f0();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$b0 */
    public class C23567b0 implements Observer<Preference> {
        public C23567b0() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m95143a(C23567b0 c23567b0, Preference preference) {
            if (EpubActivity.this.isFinishing()) {
                return;
            }
            EpubActivity.this.f87699c.m95240M(EpubActivity.this.f87706i.getWidth(), EpubActivity.this.f87706i.getHeight(), preference);
            EpubActivity.this.f87699c.m95239L();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable final Preference preference) {
            EpubActivity.this.f87706i.post(new Runnable() { // from class: com.chaoxing.reader.epub.s0
                @Override // java.lang.Runnable
                public final void run() {
                    EpubActivity.C23567b0.m95143a(this.f88149a, preference);
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$c */
    public class C23568c implements Observer<C23717z1<C23691w0>> {
        public C23568c() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m95145a(C23568c c23568c, List list) {
            EpubActivity.this.f87720w.m95414M(list);
            EpubActivity.this.f87720w.m95419R();
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<C23691w0> resource) {
            C23691w0 c23691w0M95812b;
            if (resource == null || !resource.m95818i() || (c23691w0M95812b = resource.m95812b()) == null) {
                return;
            }
            final List<PageMark> listM95652b = c23691w0M95812b.m95652b();
            if (EpubActivity.this.f87708k != null) {
                EpubActivity.this.f87708k.m95207v(listM95652b);
                EpubActivity.this.f87708k.notifyDataSetChanged();
            }
            if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                if (EpubActivity.this.f87723z) {
                    EpubActivity.this.f87697b.postDelayed(new Runnable() { // from class: com.chaoxing.reader.epub.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            EpubActivity.C23568c.m95145a(this.f88093a, listM95652b);
                        }
                    }, 200L);
                } else {
                    EpubActivity.this.f87720w.m95414M(listM95652b);
                    EpubActivity.this.f87720w.m95419R();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$c0 */
    public static class HandlerC23569c0 extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final WeakReference<EpubActivity> weakReference;

        public HandlerC23569c0(EpubActivity activity) {
            this.weakReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(msg);
            EpubActivity epubActivity = this.weakReference.get();
            if (epubActivity != null) {
                Object obj = msg.obj;
                if (obj instanceof PageMark) {
                    int i11 = msg.arg1;
                    if (i11 == 0) {
                        PageMark pageMark = (PageMark) obj;
                        pageMark.setOperation(PageMark.OPERATION.MODIFY.ordinal());
                        C37993e.m156477g(epubActivity).m156494r(pageMark);
                    } else if (i11 == 3) {
                        epubActivity.f87699c.m95251X();
                    }
                } else if (obj instanceof BookMarks) {
                    int i12 = msg.arg1;
                    if (i12 == 0) {
                        BookMarks bookMarks = (BookMarks) obj;
                        bookMarks.setOperation(BookMarks.OPERATION.MODIFY.ordinal());
                        C37993e.m156477g(epubActivity).m156493q(bookMarks);
                    } else if (i12 == 3) {
                        epubActivity.f87699c.m95246S();
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$d */
    public class C23570d implements Observer<C23717z1<C23691w0>> {
        public C23570d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<C23691w0> resource) {
            if (resource == null || !resource.m95818i() || resource.m95812b() == null || !C23883h.m97090k()) {
                return;
            }
            EpubActivity epubActivity = EpubActivity.this;
            long jM97246f = C23896u.m97246f(epubActivity, epubActivity.f87699c.m95276u().m95567d().getId());
            C23908y.m97416v(EpubActivity.this).m97418B(EpubActivity.this, jM97246f == 0 ? "" : String.valueOf(jM97246f), EpubActivity.this.f87699c.m95276u().m95567d().getId(), EpubActivity.this.f87697b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$d0 */
    public static class HandlerC23571d0 extends Handler {
        WeakReference<EpubActivity> mReference;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC23571d0(EpubActivity activity) {
            this.mReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            EpubActivity epubActivity = this.mReference.get();
            if (epubActivity != null && !C23883h.m97084e(epubActivity)) {
                epubActivity.m95122X6(new C23638g(msg.what, (String) msg.obj));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$e */
    public class C23572e implements Observer<C23717z1<C23691w0>> {
        public C23572e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<C23691w0> resource) {
            if (resource == null || !resource.m95818i() || resource.m95812b() == null || !C23883h.m97090k()) {
                return;
            }
            EpubActivity epubActivity = EpubActivity.this;
            long jM97247g = C23896u.m97247g(epubActivity, epubActivity.f87699c.m95276u().m95567d().getId());
            C23906w.m97384v(EpubActivity.this).m97386B(EpubActivity.this, jM97247g == 0 ? "" : String.valueOf(jM97247g), EpubActivity.this.f87699c.m95276u().m95567d().getId(), EpubActivity.this.f87697b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$f */
    public class C23573f implements DocumentPager.InterfaceC23697a {
        public C23573f() {
        }

        @Override // com.chaoxing.reader.epub.widget.DocumentPager.InterfaceC23697a
        /* renamed from: a */
        public void mo95149a(View view) {
            if (view == EpubActivity.this.f87706i) {
                int width = view.getWidth();
                int height = view.getHeight();
                if (EpubActivity.this.f87699c.m95276u().m95583t()) {
                    C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
                    C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
                    C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
                    if (c23612a2M95573j == null && (c23612a2M95578o.m95361o() != width || c23612a2M95578o.m95357k() != height)) {
                        C23612a2 c23612a2M95349a = c23612a2M95578o.m95349a();
                        c23612a2M95349a.m95348B(width);
                        c23612a2M95349a.m95369x(height);
                        c23669pM95276u.m95559E(c23612a2M95349a);
                        EpubActivity.this.m95133o7();
                        return;
                    }
                    if (c23612a2M95573j != null) {
                        if (c23612a2M95573j.m95361o() == width && c23612a2M95573j.m95357k() == height) {
                            return;
                        }
                        c23612a2M95573j.m95348B(width);
                        c23612a2M95573j.m95369x(height);
                        EpubActivity.this.m95133o7();
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$g */
    public class C23574g extends DrawerLayout.SimpleDrawerListener {
        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int newState) {
            if (newState == 1 || newState == 2) {
                EpubActivity.this.f87712o.m95477j();
            }
        }

        public C23574g() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View drawerView) {
            EpubActivity.this.f87704g.m94930C();
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View drawerView) {
            EpubActivity.this.f87705h.getCatalogView().m94970f();
            EpubActivity.this.f87704g.m94931D();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$h */
    public class C23575h implements BottomBar.InterfaceC23548e {
        public C23575h() {
        }

        /* renamed from: b */
        public static /* synthetic */ void m95150b(C23575h c23575h, int i11) {
            if (EpubActivity.this.f87713p) {
                return;
            }
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
            C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
            if (c23612a2M95573j != null) {
                if (c23612a2M95573j.m95360n() != i11) {
                    c23612a2M95573j.m95347A(i11);
                }
                if (c23669pM95276u.m95583t()) {
                    EpubActivity.this.m95133o7();
                    return;
                }
                return;
            }
            if (c23612a2M95578o.m95360n() != i11) {
                C23612a2 c23612a2M95349a = c23612a2M95578o.m95349a();
                c23612a2M95349a.m95347A(i11);
                c23669pM95276u.m95559E(c23612a2M95349a);
                if (c23669pM95276u.m95583t()) {
                    EpubActivity.this.m95133o7();
                }
            }
        }

        /* renamed from: o */
        public static /* synthetic */ void m95151o(C23575h c23575h, int i11) {
            if (EpubActivity.this.f87713p) {
                return;
            }
            if (i11 == PageMode.SIMULATION.ordinal()) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) EpubActivity.this.f87706i.getLayoutManager();
                if (C23893r.m97229g(linearLayoutManager)) {
                    int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                    EpubActivity epubActivity = EpubActivity.this;
                    epubActivity.m95107N7(iFindFirstVisibleItemPosition, epubActivity.f87708k.m95202q(), i11);
                }
            } else {
                EpubActivity.this.f87706i.setVisibility(0);
                if (EpubActivity.this.f87720w != null) {
                    EpubActivity.this.f87706i.scrollToPosition(EpubActivity.this.f87720w.m95436n());
                } else {
                    EpubActivity.this.f87706i.scrollToPosition(0);
                }
                EpubActivity.this.f87707j.setVisibility(8);
            }
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
            C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
            if (c23612a2M95573j != null) {
                if (c23612a2M95573j.m95358l() != i11) {
                    c23612a2M95573j.m95370y(i11);
                }
                if (c23669pM95276u.m95583t()) {
                    EpubActivity.this.m95133o7();
                    return;
                }
                return;
            }
            if (c23612a2M95578o.m95358l() != i11) {
                C23612a2 c23612a2M95349a = c23612a2M95578o.m95349a();
                c23612a2M95349a.m95370y(i11);
                c23669pM95276u.m95559E(c23612a2M95349a);
                if (c23669pM95276u.m95583t()) {
                    EpubActivity.this.m95133o7();
                }
            }
        }

        /* renamed from: p */
        public static /* synthetic */ void m95152p(C23575h c23575h, int i11) {
            if (EpubActivity.this.f87713p) {
                return;
            }
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
            C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
            if (c23612a2M95573j != null) {
                if (c23612a2M95573j.m95359m() != i11) {
                    c23612a2M95573j.m95371z(i11);
                    c23612a2M95573j.m95362q(C23612a2.m95344c(EpubActivity.this.getApplicationContext(), c23612a2M95573j.m95359m()));
                    c23612a2M95573j.m95368w(C23612a2.m95345j(EpubActivity.this.getApplicationContext(), c23612a2M95573j.m95359m()));
                    if (c23669pM95276u.m95583t()) {
                        EpubActivity.this.m95133o7();
                        return;
                    }
                    return;
                }
                return;
            }
            if (c23612a2M95578o.m95359m() != i11) {
                C23612a2 c23612a2M95349a = c23612a2M95578o.m95349a();
                c23612a2M95349a.m95371z(i11);
                c23612a2M95349a.m95362q(C23612a2.m95344c(EpubActivity.this.getApplicationContext(), c23612a2M95349a.m95359m()));
                c23612a2M95349a.m95368w(C23612a2.m95345j(EpubActivity.this.getApplicationContext(), c23612a2M95349a.m95359m()));
                c23669pM95276u.m95559E(c23612a2M95349a);
                if (c23669pM95276u.m95583t()) {
                    EpubActivity.this.m95133o7();
                }
            }
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: a */
        public C23669p mo94944a() {
            return EpubActivity.this.f87699c.m95276u();
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: c */
        public float mo94945c() {
            return EpubActivity.this.f87699c.m95276u().m95568e().m95496c();
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: d */
        public void mo94946d(final int level) {
            C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.q0
                @Override // ie.InterfaceC33958d
                public final void run() {
                    EpubActivity.C23575h.m95150b(this.f88142a, level);
                }
            });
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: e */
        public void mo94947e(String objectId) {
            EpubActivity.this.m95121W6(objectId);
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: f */
        public void mo94948f(int brightness) {
            WindowManager.LayoutParams attributes = EpubActivity.this.getWindow().getAttributes();
            attributes.screenBrightness = brightness * 0.01f;
            EpubActivity.this.getWindow().setAttributes(attributes);
            EpubActivity.this.f87699c.m95276u().m95578o().m95364s(brightness);
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: g */
        public EpubPage mo94949g(int position) {
            if (!EpubActivity.this.f87699c.m95244Q()) {
                if (EpubActivity.this.f87720w != null) {
                    return EpubActivity.this.f87720w.m95438p(position).m95812b();
                }
                return null;
            }
            if (position < 0 || position >= EpubActivity.this.f87708k.getItemCount()) {
                return null;
            }
            return EpubActivity.this.f87708k.m95201p(position).m95812b();
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: h */
        public void mo94950h() {
            if (C23883h.m97087h(EpubActivity.this.f87699c) && EpubActivity.this.f87699c.m95276u().m95585v()) {
                return;
            }
            if (EpubActivity.this.f87702e.isDrawerOpen(GravityCompat.START)) {
                EpubActivity.this.m95030K6();
            } else {
                EpubActivity.this.m95022E7();
            }
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: i */
        public void mo94951i() {
            EpubActivity.this.m95126e7();
            EpubActivity.this.m95098I7(true);
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: j */
        public void mo94952j() {
            EpubActivity.this.f87699c.m95271r0();
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: k */
        public void mo94953k(final int style) {
            C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.p0
                @Override // ie.InterfaceC33958d
                public final void run() {
                    EpubActivity.C23575h.m95152p(this.f88134a, style);
                }
            });
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: l */
        public void mo94954l(int position) {
            EpubActivity.this.m95126e7();
            EpubActivity.this.f87716s = position;
            EpubActivity.this.m95101K7(position, false);
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: m */
        public void mo94955m(final int pageStyle) {
            C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.o0
                @Override // ie.InterfaceC33958d
                public final void run() {
                    EpubActivity.C23575h.m95151o(this.f88116a, pageStyle);
                }
            });
        }

        @Override // com.chaoxing.reader.epub.BottomBar.InterfaceC23548e
        /* renamed from: n */
        public void mo94956n() {
            EpubActivity.this.m95126e7();
            EpubActivity.this.m95131k7(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$i */
    public class C23576i implements NaviView.InterfaceC23608c {
        public C23576i() {
        }

        @Override // com.chaoxing.reader.epub.NaviView.InterfaceC23608c
        /* renamed from: a */
        public C23669p mo95153a() {
            return EpubActivity.this.f87699c.m95276u();
        }

        @Override // com.chaoxing.reader.epub.NaviView.InterfaceC23608c
        /* renamed from: b */
        public DrawerLayout mo95154b() {
            return EpubActivity.this.f87702e;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$j */
    public class C23577j implements EpubViewModel.InterfaceC23599e {
        public C23577j() {
        }

        @Override // com.chaoxing.reader.epub.EpubViewModel.InterfaceC23599e
        public void onComplete() {
            if (EpubActivity.this.f87699c.m95276u().m95585v()) {
                EpubActivity.this.m95133o7();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$k */
    public class C23578k implements InterfaceC23686u1 {
        public C23578k() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23686u1
        /* renamed from: a */
        public void mo94894a(C23612a2 newSettings) {
            EpubActivity.this.f87703f.setTheme(newSettings.m95359m());
            C23881f.m97064w(EpubActivity.this, newSettings.m95359m() != 3);
            if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                EpubActivity.this.f87720w.m95408G();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$l */
    public class C23579l implements InterfaceC8103d {
        public C23579l() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            EpubActivity.this.f87699c.m95266o0(1);
            StatisticsTimer.m96824e().m96826f();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            EpubActivity.this.f87699c.m95266o0(0);
            StatisticsTimer.m96824e().m96825d();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: c */
        public void mo4566c(Activity activity) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$m */
    public class C23580m extends RecyclerView.OnScrollListener {
        public C23580m() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            Bookmark bookmark;
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 1 || newState == 0) {
                EpubActivity.this.m95125c7();
                EpubActivity.this.f87712o.m95477j();
                EpubActivity.this.m95126e7();
                EpubActivity.this.m95103L7();
                EpubActivity.this.f87708k.m95196B(true);
                EpubActivity.this.f87708k.notifyDataSetChanged();
                if (newState == 0 && EpubActivity.this.f87715r != null) {
                    PageInfo pageInfoM95183c = EpubActivity.this.f87715r.m95183c();
                    if (pageInfoM95183c != null && (bookmark = pageInfoM95183c.bookmark) != null && bookmark.pageNumber > 0) {
                        EpubActivity.this.f87699c.m95248U();
                    }
                    EpubActivity.this.f87699c.m95266o0(1);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            int iFindFirstVisibleItemPosition;
            PageInfo pageInfoM95183c;
            Bookmark bookmark;
            super.onScrolled(recyclerView, dx2, dy2);
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
            if (C23893r.m97229g(linearLayoutManager) && (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) != -1 && iFindFirstVisibleItemPosition < EpubActivity.this.f87708k.getItemCount()) {
                EpubActivity.this.f87704g.setPagePosition(iFindFirstVisibleItemPosition);
                if (EpubActivity.this.f87708k.m95201p(iFindFirstVisibleItemPosition) != null) {
                    EpubActivity epubActivity = EpubActivity.this;
                    epubActivity.f87715r = epubActivity.f87708k.m95201p(iFindFirstVisibleItemPosition).m95812b();
                }
                if (EpubActivity.this.f87715r != null && (pageInfoM95183c = EpubActivity.this.f87715r.m95183c()) != null && (bookmark = pageInfoM95183c.bookmark) != null && bookmark.pageNumber > 0) {
                    EpubActivity.this.f87699c.m95267p0(EpubActivity.this.f87715r.m95183c().bookmark);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$n */
    public class C23581n implements CatalogView.InterfaceC23554c {
        public C23581n() {
        }

        @Override // com.chaoxing.reader.epub.CatalogView.InterfaceC23554c
        /* renamed from: a */
        public C23669p mo94975a() {
            return EpubActivity.this.f87699c.m95276u();
        }

        @Override // com.chaoxing.reader.epub.CatalogView.InterfaceC23554c
        /* renamed from: b */
        public void mo94976b(Catalog catalog) {
            EpubActivity.this.m95030K6();
            if (EpubActivity.this.f87699c.m95276u().m95585v()) {
                return;
            }
            if (EpubActivity.this.f87717t == null || EpubActivity.this.f87717t.index != catalog.index) {
                EpubActivity.this.f87717t = catalog;
                EpubActivity.this.f87718u = null;
                Bookmark bookmark = catalog.bookmark;
                if (bookmark == null) {
                    EpubActivity.this.f87699c.m95245R(catalog);
                } else {
                    EpubActivity.this.m95127f7(bookmark);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$o */
    public class C23582o implements DashView.InterfaceC23563e {
        public C23582o() {
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: a */
        public C23669p mo95008a() {
            return EpubActivity.this.f87699c.m95276u();
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: b */
        public void mo95009b(Bookmark mark) {
            EpubActivity.this.m95030K6();
            if (EpubActivity.this.f87699c.m95276u().m95585v()) {
                return;
            }
            if (EpubActivity.this.f87718u == null || !EpubActivity.this.f87718u.location(mark)) {
                EpubActivity.this.f87718u = mark;
                EpubActivity.this.f87717t = null;
                EpubActivity.this.m95127f7(mark);
            }
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: d */
        public int mo95011d(Bookmark bookmark) {
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            Bookmark bookmarkM95566c = c23669pM95276u.m95566c(bookmark);
            if (bookmarkM95566c != null) {
                return c23669pM95276u.m95576m(bookmarkM95566c);
            }
            return 0;
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: e */
        public void mo95012e(Bookmark bookmark) {
            EpubActivity.this.m95061h7(bookmark);
        }

        /* renamed from: g */
        public static /* synthetic */ void m95155g(C23582o c23582o, PageMark pageMark, View view) {
            c23582o.getClass();
            NBSActionInstrumentation.onClickEventEnter(view);
            EpubActivity.this.f87719v.dismiss();
            if (view.getId() == C23502R.id.tv_confirm) {
                c23582o.m95156h(pageMark);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: c */
        public void mo95010c(PageMark pageMark) {
            CReader cReader = CReader.get();
            EpubActivity epubActivity = EpubActivity.this;
            cReader.openNote(epubActivity, epubActivity.f87699c.m95276u().m95567d(), pageMark, 2);
        }

        @Override // com.chaoxing.reader.epub.DashView.InterfaceC23563e
        /* renamed from: f */
        public int mo95013f(final PageMark pageMark) {
            if (!TextUtils.isEmpty(pageMark.getNoteCid())) {
                EpubActivity.this.f87719v = C23721i.m95846a().m95847b(EpubActivity.this, new View.OnClickListener() { // from class: com.chaoxing.reader.epub.r0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        EpubActivity.C23582o.m95155g(this.f88146a, pageMark, view);
                    }
                });
                return 0;
            }
            m95156h(pageMark);
            return 0;
        }

        /* renamed from: h */
        public final void m95156h(PageMark pageMark) {
            if (!TextUtils.isEmpty(pageMark.getNoteCid())) {
                CReader cReader = CReader.get();
                EpubActivity epubActivity = EpubActivity.this;
                cReader.deleteNote(epubActivity, epubActivity.f87699c.m95276u().m95567d(), pageMark);
            }
            pageMark.setOperation(PageMark.OPERATION.DELETE.ordinal());
            pageMark.setModifyTime(System.currentTimeMillis());
            C37993e.m156477g(EpubActivity.this).m156494r(pageMark);
            if (C23883h.m97090k()) {
                C23908y.m97416v(EpubActivity.this).m97421E(pageMark, EpubActivity.this.f87697b);
            }
            EpubActivity.this.f87699c.m95251X();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$p */
    public class C23583p implements BookmarkView.InterfaceC23543f {
        public C23583p() {
        }

        @Override // com.chaoxing.reader.epub.BookmarkView.InterfaceC23543f
        /* renamed from: a */
        public C23669p mo94898a() {
            return EpubActivity.this.f87699c.m95276u();
        }

        @Override // com.chaoxing.reader.epub.BookmarkView.InterfaceC23543f
        /* renamed from: b */
        public void mo94899b(Bookmark bookmark) {
            EpubActivity.this.m95030K6();
            if (EpubActivity.this.f87699c.m95276u().m95585v()) {
                return;
            }
            if (EpubActivity.this.f87718u == null || !EpubActivity.this.f87718u.location(bookmark)) {
                EpubActivity.this.f87718u = bookmark;
                EpubActivity.this.f87717t = null;
                EpubActivity.this.m95127f7(bookmark);
            }
        }

        @Override // com.chaoxing.reader.epub.BookmarkView.InterfaceC23543f
        /* renamed from: d */
        public int mo94900d(Bookmark bookmark) {
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            Bookmark bookmarkM95566c = c23669pM95276u.m95566c(bookmark);
            if (bookmarkM95566c != null) {
                return c23669pM95276u.m95576m(bookmarkM95566c);
            }
            return 0;
        }

        @Override // com.chaoxing.reader.epub.BookmarkView.InterfaceC23543f
        /* renamed from: e */
        public void mo94901e(Bookmark bookmark) {
            EpubActivity.this.m95061h7(bookmark);
        }

        @Override // com.chaoxing.reader.epub.BookmarkView.InterfaceC23543f
        /* renamed from: f */
        public int mo94902f(BookMarks bookMarks) {
            EpubActivity.this.m95104M6(bookMarks);
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$q */
    public class C23584q implements InterfaceC23711x1 {
        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: l */
        public boolean mo95168l(View pageView, MotionEvent e12, MotionEvent e22, float distanceX, float distanceY) {
            return false;
        }

        public C23584q() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: a */
        public void mo95157a(View pageView, MotionEvent e11) {
            EpubActivity.this.f87701d.mo95526a(pageView, e11);
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: b */
        public void mo95158b(Bookmark bookmark) {
            EpubActivity.this.m95127f7(bookmark);
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: c */
        public float mo95159c() {
            return EpubActivity.this.f87699c.m95276u().m95568e().m95496c();
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: d */
        public boolean mo95160d(View pageView, MotionEvent e11) {
            boolean zMo95527d = EpubActivity.this.f87701d.mo95527d(pageView, e11);
            if (zMo95527d) {
                EpubActivity.this.f87712o.m95477j();
            }
            return zMo95527d;
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: e */
        public void mo95161e(View pageView, MotionEvent e11) {
            if (EpubActivity.this.f87701d != null) {
                EpubActivity.this.f87701d.mo95528e(pageView, e11);
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: f */
        public void mo95162f(View pageView, MotionEvent e11) {
            if (EpubActivity.this.f87701d.mo95529f(pageView, e11)) {
                EpubActivity.this.f87712o.m95477j();
                return;
            }
            if (EpubActivity.this.f87699c.m95279w().contains((int) e11.getX(), (int) e11.getY())) {
                if (EpubActivity.this.f87704g.getVisibility() != 0) {
                    EpubActivity.this.m95098I7(false);
                }
                EpubActivity.this.f87712o.m95477j();
            } else if (EpubActivity.this.f87699c.m95234G().contains((int) e11.getX(), (int) e11.getY())) {
                if (EpubActivity.this.f87704g.getVisibility() != 0) {
                    EpubActivity.this.m95131k7(false);
                }
                EpubActivity.this.f87712o.m95477j();
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: g */
        public void mo95163g(View pageView, MotionEvent e11) {
            if (EpubActivity.this.f87701d.mo95530g(pageView, e11)) {
                EpubActivity.this.f87712o.m95477j();
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: h */
        public void mo95164h(View pageView, MotionEvent e11) {
            if (EpubActivity.this.f87701d.mo95531h(pageView, e11)) {
                EpubActivity.this.f87712o.m95477j();
                return;
            }
            if (EpubActivity.this.f87699c.m95279w().contains((int) e11.getX(), (int) e11.getY())) {
                if (EpubActivity.this.f87704g.getVisibility() != 0) {
                    EpubActivity.this.m95098I7(false);
                }
                EpubActivity.this.f87712o.m95477j();
            } else {
                if (!EpubActivity.this.f87699c.m95234G().contains((int) e11.getX(), (int) e11.getY())) {
                    EpubActivity.this.f87712o.m95481n();
                    return;
                }
                if (EpubActivity.this.f87704g.getVisibility() != 0) {
                    EpubActivity.this.m95131k7(false);
                }
                EpubActivity.this.f87712o.m95477j();
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: i */
        public void mo95165i(EpubPage page) {
            if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                EpubActivity.this.f87721x.m95780b(page);
            } else {
                EpubActivity.this.m95100J7(page);
            }
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: j */
        public boolean mo95166j() {
            return EpubActivity.this.f87699c.m95276u().m95580q();
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: k */
        public String mo95167k(EpubPage page) {
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            Catalog catalogM95569f = c23669pM95276u.m95569f(page);
            String str = catalogM95569f != null ? catalogM95569f.title : null;
            return str == null ? c23669pM95276u.m95567d().getTitle() : str;
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: n */
        public boolean mo95170n() {
            return EpubActivity.this.f87706i.isComputingLayout();
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23711x1
        /* renamed from: m */
        public void mo95169m(EpubPage page) {
            if (page.m95185e() == EpubPage.PageType.FILE) {
                EpubActivity.this.f87699c.m95250W(page.m95182b());
            } else {
                EpubActivity.this.f87699c.m95249V(page);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$r */
    public class C23585r implements TopBar.InterfaceC23703a {
        public C23585r() {
        }

        @Override // com.chaoxing.reader.epub.widget.TopBar.InterfaceC23703a
        /* renamed from: a */
        public void mo95171a() {
            EpubActivity.this.m95093D7(true);
            EpubActivity.this.m95095G6();
        }

        @Override // com.chaoxing.reader.epub.widget.TopBar.InterfaceC23703a
        /* renamed from: b */
        public void mo95172b() {
            EpubActivity.this.m95093D7(false);
            EpubActivity.this.m95102L6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$s */
    public class C23586s implements InterfaceC38270a {
        public C23586s() {
        }

        @Override // p824oq.InterfaceC38270a
        /* renamed from: a */
        public void mo95173a() {
            if (C23893r.m97229g(EpubActivity.this.f87706i.getLayoutManager())) {
                ((PagerLayoutManager) EpubActivity.this.f87706i.getLayoutManager()).m95723n(true);
            }
        }

        @Override // p824oq.InterfaceC38270a
        /* renamed from: b */
        public void mo95174b() {
            if (C23893r.m97229g(EpubActivity.this.f87706i.getLayoutManager())) {
                ((PagerLayoutManager) EpubActivity.this.f87706i.getLayoutManager()).m95723n(false);
            }
            EpubActivity.this.m95030K6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$t */
    public class C23587t implements InterfaceC23683t1 {
        public C23587t() {
        }

        @Override // com.chaoxing.reader.epub.InterfaceC23683t1
        public void onEvent(int event, String message) {
            if (EpubActivity.this.f87695a != null) {
                Message messageObtain = Message.obtain();
                messageObtain.what = event;
                messageObtain.obj = message;
                EpubActivity.this.f87695a.sendMessage(messageObtain);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$u */
    public class C23588u implements StatisticsTimer.InterfaceC23869b {
        public C23588u() {
        }

        @Override // com.chaoxing.reader.statistics.StatisticsTimer.InterfaceC23869b
        /* renamed from: a */
        public void mo95175a() {
            if (EpubActivity.this.f87699c != null) {
                EpubActivity.this.f87699c.m95266o0(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$v */
    public class C23589v implements Observer<C23717z1<Object[]>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Object[]> resource) {
            if (resource == null || !resource.m95818i()) {
                if (resource == null || !resource.m95815f()) {
                    return;
                }
                Catalog catalog = (Catalog) resource.m95812b()[0];
                if (EpubActivity.this.f87717t == null || EpubActivity.this.f87717t.index != catalog.index) {
                    return;
                }
                EpubActivity.this.f87717t = null;
                return;
            }
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            if (c23669pM95276u.m95585v()) {
                EpubActivity.this.m95133o7();
                return;
            }
            Catalog catalog2 = (Catalog) resource.m95812b()[0];
            Bookmark bookmark = (Bookmark) resource.m95812b()[1];
            int i11 = bookmark.fileId;
            if (i11 < 0 || i11 >= c23669pM95276u.m95571h().m95597h().size() || catalog2.bookmark != null) {
                return;
            }
            catalog2.bookmark = bookmark;
            if (EpubActivity.this.f87717t == null || catalog2.index != EpubActivity.this.f87717t.index) {
                return;
            }
            EpubActivity.this.f87718u = bookmark;
            EpubActivity.this.m95061h7(catalog2.bookmark);
        }

        public C23589v() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$w */
    public class C23590w implements Observer<C23717z1<EpubPage>> {
        public C23590w() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<EpubPage> resource) {
            if (resource == null || !resource.m95818i()) {
                if (resource == null || !resource.m95815f()) {
                    return;
                }
                EpubActivity.this.m95138x7(resource);
                return;
            }
            EpubActivity.this.f87710m.setVisibility(8);
            EpubActivity.this.m95139y7(resource);
            if (EpubActivity.this.f87699c.m95243P(EpubActivity.this.f87720w)) {
                EpubActivity.this.f87720w.m95406E();
            } else {
                EpubActivity.this.f87699c.m95257d0(EpubActivity.this.f87706i, EpubActivity.this.f87708k);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$x */
    public class C23591x implements Observer<C23717z1<Object[]>> {
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Object[]> resource) {
            if (resource == null || !resource.m95818i() || C23883h.m97084e(EpubActivity.this)) {
                if (resource == null || !resource.m95815f()) {
                    return;
                }
                EpubActivity.this.f87713p = false;
                return;
            }
            EpubActivity.this.f87713p = false;
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            C23612a2 c23612a2 = (C23612a2) resource.m95812b()[0];
            C23612a2 c23612a22 = (C23612a2) resource.m95812b()[1];
            C23682t0 c23682t0 = (C23682t0) resource.m95812b()[2];
            Bookmark bookmark = (Bookmark) resource.m95812b()[3];
            C23672q c23672qM95571h = c23669pM95276u.m95571h();
            if (c23682t0 != null && c23672qM95571h != null && c23672qM95571h.m95597h() != null && c23672qM95571h.m95597h().size() > c23682t0.m95607a()) {
                c23669pM95276u.m95571h().m95597h().set(c23682t0.m95607a(), c23682t0);
            }
            if (bookmark != null) {
                EpubActivity.this.f87699c.m95267p0(bookmark);
            }
            C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
            if (!c23612a22.equals(c23612a2M95573j)) {
                EpubActivity.this.m95133o7();
                return;
            }
            c23669pM95276u.m95559E(null);
            C23823c.m96575c().m96580f(c23612a2M95573j);
            EpubActivity.this.f87699c.m95271r0();
            if (C23612a2.m95346p(c23612a2, c23612a22)) {
                EpubActivity.this.f87699c.m95247T();
            } else if (c23669pM95276u.m95580q()) {
                EpubActivity.this.m95096G7();
            } else if (EpubActivity.this.f87699c.m95276u().m95568e().m95497d()) {
                EpubActivity.this.f87699c.m95247T();
            }
        }

        public C23591x() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$y */
    public class C23592y implements Observer<C23717z1<Object[]>> {
        public C23592y() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C23717z1<Object[]> resource) {
            if (resource != null && resource.m95817h()) {
                EpubActivity.this.f87710m.setVisibility(0);
                EpubActivity.this.f87711n.setVisibility(8);
                return;
            }
            if (resource == null || !resource.m95818i()) {
                if (resource == null || !resource.m95815f()) {
                    return;
                }
                EpubActivity.this.f87699c.m95276u().m95560F(true);
                EpubActivity.this.f87699c.m95276u().m95556B(true);
                EpubActivity.this.f87710m.setVisibility(8);
                EpubActivity.this.f87711n.setText(resource.m95813c());
                EpubActivity.this.f87711n.setVisibility(0);
                return;
            }
            EpubActivity.this.f87699c.m95276u().m95560F(true);
            EpubActivity.this.f87699c.m95276u().m95556B(false);
            EpubActivity.this.f87710m.setVisibility(8);
            C23672q c23672q = (C23672q) resource.m95812b()[0];
            Bookmark bookmark = (Bookmark) resource.m95812b()[1];
            C23669p c23669pM95276u = EpubActivity.this.f87699c.m95276u();
            CBook cBookM95567d = c23669pM95276u.m95567d();
            c23669pM95276u.m95555A(c23672q);
            c23669pM95276u.m95558D(bookmark);
            EpubActivity.this.f87703f.setTopTitle(cBookM95567d.getTitle());
            if (TextUtils.isEmpty(cBookM95567d.getAuthor()) && c23672q.m95595f() != null && !TextUtils.isEmpty(c23672q.m95595f().creator)) {
                cBookM95567d.setAuthor(c23672q.m95595f().creator);
                c23669pM95276u.m95586w(cBookM95567d);
            }
            C23898w.m97266b(EpubActivity.this.getApplicationContext(), EpubActivity.this.f87699c.m95276u().m95567d().getId());
            EpubActivity.this.f87704g.m94934G(0, 0);
            EpubActivity.this.f87704g.m94938K();
            EpubActivity.this.f87704g.m94939L(EpubActivity.this.f87699c.m95276u().m95578o().m95358l());
            EpubActivity.this.m95132m7();
            EpubActivity.this.f87705h.getCatalogView().m94973i();
            if (EpubActivity.this.f87699c.m95276u().m95585v()) {
                EpubActivity.this.m95133o7();
            } else {
                EpubActivity.this.m95111Q6();
            }
            if (C23883h.m97085f()) {
                EpubActivity.this.f87699c.m95277u0();
                EpubActivity.this.f87699c.m95275t0();
                EpubActivity epubActivity = EpubActivity.this;
                long jM97248h = C23896u.m97248h(epubActivity, epubActivity.f87699c.m95276u().m95567d().getId());
                C23506a0.m94581m(EpubActivity.this).m94584n(EpubActivity.this.f87699c.m95276u().m95567d().getId(), jM97248h == 0 ? "" : String.valueOf(jM97248h));
            }
            EpubActivity.this.f87699c.m95251X();
            EpubActivity.this.f87723z = true;
            EpubActivity.this.f87699c.m95258f0();
            EpubActivity.this.f87699c.m95246S();
            if (c23669pM95276u.m95584u()) {
                c23669pM95276u.m95561G(false);
                EpubActivity.this.f87699c.m95247T();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.EpubActivity$z */
    public class C23593z implements Observer<ReadingRecord> {
        public C23593z() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable ReadingRecord readingRecord) {
            EpubActivity.this.f87699c.m95255b0(readingRecord);
        }
    }

    /* renamed from: e7 */
    public final void m95126e7() {
        this.f87717t = null;
        this.f87718u = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E7 */
    public void m95022E7() {
        this.f87702e.openDrawer(GravityCompat.START);
        this.f87702e.setDrawerLockMode(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K6 */
    public void m95030K6() {
        this.f87702e.closeDrawers();
        this.f87702e.setDrawerLockMode(1);
    }

    /* renamed from: b5 */
    public static /* synthetic */ void m95050b5(EpubActivity epubActivity, String str, String str2) {
        C23669p c23669pM95276u = epubActivity.f87699c.m95276u();
        C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
        C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
        if (c23612a2M95573j != null) {
            if (!C23893r.m97223a(c23612a2M95578o.m95355h(), str) || !C23893r.m97223a(c23612a2M95578o.m95354g(), str2)) {
                c23612a2M95573j.m95367v(str);
                c23612a2M95573j.m95366u(str2);
            }
            if (c23669pM95276u.m95583t()) {
                epubActivity.m95133o7();
            }
        } else if (!C23893r.m97223a(c23612a2M95578o.m95355h(), str) || !C23893r.m97223a(c23612a2M95578o.m95354g(), str2)) {
            C23612a2 c23612a2M95349a = c23612a2M95578o.m95349a();
            c23612a2M95349a.m95367v(str);
            c23612a2M95349a.m95366u(str2);
            c23669pM95276u.m95559E(c23612a2M95349a);
            if (c23669pM95276u.m95583t()) {
                epubActivity.m95133o7();
            }
        }
        epubActivity.f87704g.m94938K();
    }

    /* renamed from: c5 */
    public static /* synthetic */ boolean m95052c5(EpubActivity epubActivity) {
        EpubViewModel epubViewModel = epubActivity.f87699c;
        return (epubViewModel == null || epubViewModel.m95276u().m95578o() == null || epubActivity.f87699c.m95276u().m95578o().m95359m() != 3) ? false : true;
    }

    /* renamed from: h5 */
    public static /* synthetic */ void m95060h5(EpubActivity epubActivity) {
        epubActivity.f87708k.notifyDataSetChanged();
        if (epubActivity.f87699c.m95243P(epubActivity.f87720w)) {
            epubActivity.f87720w.m95419R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h7 */
    public void m95061h7(Bookmark bookmark) {
        C23669p c23669pM95276u = this.f87699c.m95276u();
        Bookmark bookmarkM95566c = c23669pM95276u.m95566c(bookmark);
        if (bookmarkM95566c != null) {
            m95130j7(C23717z1.m95811k(new Object[]{bookmark, Integer.valueOf(bookmarkM95566c.pageNumber)}));
        } else {
            if (c23669pM95276u.m95585v()) {
                return;
            }
            this.f87699c.m95252Y(bookmark);
        }
    }

    /* renamed from: j5 */
    public static /* synthetic */ void m95064j5(EpubActivity epubActivity) {
        epubActivity.f87708k.m95208w(new ArrayList());
        epubActivity.f87708k.notifyDataSetChanged();
    }

    /* renamed from: u5 */
    public static /* synthetic */ void m95081u5(EpubActivity epubActivity) {
        epubActivity.f87722y.m95650d(epubActivity.f87718u, epubActivity.f87717t);
        Object[] objArrM95648b = epubActivity.f87722y.m95648b(epubActivity.f87708k);
        if (objArrM95648b != null) {
            int i11 = 0;
            List<C23717z1<EpubPage>> list = (List) objArrM95648b[0];
            int iIntValue = ((Integer) objArrM95648b[1]).intValue();
            if (iIntValue >= 0 && iIntValue < epubActivity.f87708k.getItemCount()) {
                i11 = iIntValue;
            }
            epubActivity.f87708k.m95208w(list);
            epubActivity.f87708k.notifyDataSetChanged();
            if (epubActivity.f87699c.m95242O()) {
                epubActivity.m95107N7(i11, list, PageMode.SIMULATION.ordinal());
            }
            if (epubActivity.f87708k.getItemCount() > 0) {
                epubActivity.f87706i.scrollToPosition(i11);
            }
            epubActivity.m95097H6();
        }
    }

    /* renamed from: v5 */
    public static /* synthetic */ void m95083v5(final EpubActivity epubActivity) {
        if (!C23883h.m97088i(epubActivity.f87699c) && epubActivity.f87713p) {
            epubActivity.f87697b.postDelayed(new Runnable() { // from class: com.chaoxing.reader.epub.m0
                @Override // java.lang.Runnable
                public final void run() {
                    EpubActivity.m95039U4(this.f88061a);
                }
            }, 1000L);
            return;
        }
        C39125a.m159286a().m159288c(true);
        epubActivity.setResult(0);
        epubActivity.finish();
    }

    /* renamed from: D7 */
    public final void m95093D7(boolean isAddBookMark) {
        this.f87703f.m95766f(isAddBookMark);
        this.f87708k.m95196B(true);
        this.f87708k.notifyDataSetChanged();
        if (this.f87699c.m95243P(this.f87720w)) {
            this.f87720w.m95426d(false);
        }
    }

    /* renamed from: G7 */
    public final void m95096G7() {
        if (this.f87699c.m95244Q()) {
            this.f87708k.m95204s();
            if (this.f87706i.isComputingLayout()) {
                this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.a0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f87860a.f87708k.notifyDataSetChanged();
                    }
                });
            } else {
                this.f87708k.notifyDataSetChanged();
            }
        }
    }

    /* renamed from: H6 */
    public final void m95097H6() {
        EpubPagerAdapter epubPagerAdapter = this.f87708k;
        if (epubPagerAdapter == null || epubPagerAdapter.getItemCount() == 0) {
            this.f87709l.setVisibility(0);
        } else {
            this.f87709l.setVisibility(8);
        }
    }

    /* renamed from: I7 */
    public final void m95098I7(boolean smooth) {
        int iFindLastVisibleItemPosition;
        if (this.f87699c.m95276u().m95578o().m95358l() == PageMode.SLIDE.ordinal() && !this.f87706i.isComputingLayout()) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f87706i.getLayoutManager();
            if (C23893r.m97229g(linearLayoutManager) && (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition()) != -1) {
                m95101K7(iFindLastVisibleItemPosition - 1, smooth);
            }
        }
        if (this.f87699c.m95243P(this.f87720w)) {
            int iM95436n = this.f87720w.m95436n() - 1;
            this.f87716s = iM95436n;
            this.f87720w.m95445w(iM95436n);
        }
    }

    @Override // com.chaoxing.reader.epub.C23618b.c
    /* renamed from: J3 */
    public void mo95099J3(int position) {
        PageInfo pageInfoM95183c;
        Bookmark bookmark;
        this.f87712o.m95477j();
        if (this.f87699c.m95276u().m95580q()) {
            this.f87704g.setPagePosition(position);
            this.f87704g.m94934G(position, this.f87720w.m95439q());
        }
        this.f87704g.m94940M();
        if (this.f87720w.m95438p(position) != null) {
            this.f87715r = this.f87720w.m95438p(position).m95812b();
        }
        EpubPage epubPage = this.f87715r;
        if (epubPage == null || (pageInfoM95183c = epubPage.m95183c()) == null || (bookmark = pageInfoM95183c.bookmark) == null || bookmark.pageNumber <= 0) {
            return;
        }
        this.f87699c.m95267p0(this.f87715r.m95183c().bookmark);
        this.f87723z = false;
        this.f87699c.m95258f0();
    }

    /* renamed from: J7 */
    public final void m95100J7(final EpubPage page) {
        if (this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88151a.f87721x.m95779a(page);
                }
            });
        } else {
            this.f87721x.m95779a(page);
        }
    }

    /* renamed from: K7 */
    public final void m95101K7(int position, boolean smooth) {
        if (C23883h.m97088i(this.f87699c)) {
            if (this.f87699c.m95244Q()) {
                if (position >= 0 && position < this.f87708k.getItemCount()) {
                    if (smooth) {
                        this.f87706i.smoothScrollToPosition(position);
                    } else {
                        this.f87706i.scrollToPosition(position);
                    }
                }
            } else if (this.f87699c.m95243P(this.f87720w)) {
                this.f87720w.m95411J(position);
            }
            this.f87699c.m95266o0(1);
            m95108O7();
        }
    }

    /* renamed from: M6 */
    public final void m95104M6(BookMarks bookMarks) {
        bookMarks.setOperation(BookMarks.OPERATION.DELETE.ordinal());
        C37993e.m156477g(this).m156493q(bookMarks);
        if (C23883h.m97090k()) {
            C23906w.m97384v(this).m97388D(bookMarks, this.f87697b);
        }
        this.f87699c.m95246S();
    }

    /* renamed from: M7 */
    public final void m95105M7(boolean isAddBookMark, int duration) {
        this.f87703f.m95766f(isAddBookMark);
        if (this.f87699c.m95276u().m95578o().m95358l() == PageMode.SLIDE.ordinal()) {
            this.f87708k.m95197C(this.f87716s, isAddBookMark);
        }
        this.f87697b.postDelayed(new Runnable() { // from class: com.chaoxing.reader.epub.s
            @Override // java.lang.Runnable
            public final void run() {
                EpubActivity.m95060h5(this.f88148a);
            }
        }, duration);
    }

    /* renamed from: N6 */
    public final void m95106N6() {
        this.f87704g.m94940M();
        if (this.f87699c.m95276u().m95578o().m95358l() != PageMode.SLIDE.ordinal()) {
            C23618b c23618b = this.f87720w;
            if (c23618b != null) {
                c23618b.m95408G();
                return;
            }
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f87706i.getLayoutManager();
        if (C23893r.m97229g(linearLayoutManager)) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition != -1) {
                int i11 = iFindFirstVisibleItemPosition - 1;
                if (i11 < 0) {
                    i11 = 0;
                }
                int itemCount = iFindLastVisibleItemPosition + 1;
                if (itemCount >= this.f87708k.getItemCount()) {
                    itemCount = this.f87708k.getItemCount() - 1;
                }
                this.f87708k.notifyItemRangeChanged(i11, (itemCount - i11) + 1);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0095 A[PHI: r1
  0x0095: PHI (r1v2 com.chaoxing.reader.epub.animation.PageMode) = (r1v0 com.chaoxing.reader.epub.animation.PageMode), (r1v1 com.chaoxing.reader.epub.animation.PageMode) binds: [B:3:0x0093, B:6:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: N7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m95107N7(int position, List<C23717z1<EpubPage>> pageList, int pageStyle) {
        C23618b.b bVar = new C23618b.b();
        bVar.m95460l(this);
        bVar.m95461m(position);
        bVar.m95464p(this.f87700c0);
        bVar.m95466r(this.f87707j);
        bVar.m95467s(this.f87699c);
        bVar.m95463o(pageList);
        bVar.m95465q(this.f87708k.m95203r());
        bVar.m95462n(this.f87708k.m95200o());
        bVar.m95459k(this.f87708k.m95199n());
        C23618b c23618bM95458j = bVar.m95458j();
        this.f87720w = c23618bM95458j;
        this.f87721x.m95781c(c23618bM95458j);
        this.f87720w.m95415N(this.f87710m);
        this.f87720w.m95417P(this);
        this.f87707j.setPageController(this.f87720w);
        this.f87707j.setViewModel(this.f87699c);
        this.f87706i.setVisibility(8);
        this.f87707j.setVisibility(0);
        this.f87707j.setDrawingCacheEnabled(false);
        int iM95361o = this.f87699c.m95276u().m95578o().m95361o();
        int iM95357k = this.f87699c.m95276u().m95578o().m95357k();
        PageMode pageMode = PageMode.SIMULATION;
        PageMode pageMode2 = PageMode.SLIDE;
        if (pageStyle == pageMode2.ordinal()) {
            pageMode = pageMode2;
        } else {
            pageMode2 = PageMode.COVER;
            if (pageStyle == pageMode2.ordinal()) {
            }
        }
        this.f87707j.m95692t(iM95361o, iM95357k, pageMode);
        this.f87707j.m95691s();
        this.f87720w.m95406E();
        this.f87707j.setTouchListener(this);
        this.f87699c.m95264m0(new WeakReference<>(this.f87720w));
    }

    /* renamed from: O7 */
    public final void m95108O7() {
        this.f87697b.postDelayed(new Runnable() { // from class: com.chaoxing.reader.epub.d0
            @Override // java.lang.Runnable
            public final void run() {
                EpubActivity.m95035Q4(this.f87987a);
            }
        }, 150L);
    }

    /* renamed from: P6 */
    public final void m95109P6() {
        Object[] objArrM95647a = this.f87722y.m95647a();
        if (objArrM95647a != null) {
            int i11 = 0;
            List<C23717z1<EpubPage>> list = (List) objArrM95647a[0];
            int iIntValue = ((Integer) objArrM95647a[1]).intValue();
            this.f87708k.m95208w(list);
            this.f87708k.notifyDataSetChanged();
            if (iIntValue >= 0 && iIntValue < this.f87708k.getItemCount()) {
                i11 = iIntValue;
            }
            if (this.f87708k.getItemCount() > 0) {
                this.f87706i.scrollToPosition(i11);
            }
            if (this.f87699c.m95243P(this.f87720w)) {
                this.f87720w.m95422U(list, i11);
                this.f87720w.m95408G();
            }
            this.f87704g.m94934G(i11, list.size());
            this.f87704g.m94940M();
            m95097H6();
            if (C23893r.m97227e(list)) {
                return;
            }
            this.f87715r = list.get(i11).m95812b();
            this.f87699c.m95266o0(1);
        }
    }

    /* renamed from: P7 */
    public final void m95110P7(int position, C23717z1<EpubPage> epubPageResource) {
        C23618b c23618b = this.f87720w;
        if (c23618b != null) {
            c23618b.m95421T(c23618b.m95440r(), position, epubPageResource);
        }
    }

    /* renamed from: Q6 */
    public final void m95111Q6() {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.w
            @Override // ie.InterfaceC33958d
            public final void run() {
                EpubActivity.m95081u5(this.f88189a);
            }
        });
    }

    /* renamed from: Q7 */
    public void m95112Q7(final String fontIdZH, final String fontIdEN) {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.v
            @Override // ie.InterfaceC33958d
            public final void run() {
                EpubActivity.m95050b5(this.f88174a, fontIdZH, fontIdEN);
            }
        });
    }

    /* renamed from: T6 */
    public final void m95117T6(C23672q newEpub) {
        this.f87699c.m95261i0();
        if (this.f87699c.m95276u().m95585v()) {
            m95133o7();
            return;
        }
        C23669p c23669pM95276u = this.f87699c.m95276u();
        C23672q c23672qM95571h = c23669pM95276u.m95571h();
        if (newEpub != null) {
            c23672qM95571h.m95604o(newEpub.m95597h());
            c23672qM95571h.m95599j(newEpub.m95593d());
        }
        this.f87705h.getCatalogView().m94973i();
        Catalog catalog = this.f87717t;
        if (catalog != null) {
            Catalog catalogM95591b = c23672qM95571h.m95591b(catalog);
            this.f87717t = catalogM95591b;
            this.f87718u = catalogM95591b.bookmark;
        }
        c23669pM95276u.m95589z(true);
        this.f87699c.m95269q0(c23669pM95276u.m95572i(), true);
        m95109P6();
        this.f87705h.getCatalogView().m94970f();
        m95103L7();
        m95114R7();
        StatisticsTimer.m96824e().m96826f();
    }

    /* renamed from: W6 */
    public final void m95121W6(String objectId) {
        Intent intent = new Intent(this, (Class<?>) FontSettingActivity.class);
        intent.putExtra(FontSettingActivity.f87827f, objectId);
        startActivityForResult(intent, 6);
    }

    /* renamed from: X6 */
    public final void m95122X6(C23638g event) throws NumberFormatException {
        C23669p c23669pM95276u = this.f87699c.m95276u();
        if (event.m95494a() == 0) {
            C6335d.m22919d().mo22909i("EPUB_READER", event.toString());
            c23669pM95276u.m95588y(event);
            c23669pM95276u.m95589z(false);
            c23669pM95276u.m95587x(false);
            this.f87704g.m94934G(0, 0);
            m95132m7();
            return;
        }
        float f11 = 100.0f;
        if (event.m95494a() == 3) {
            C6335d.m22919d().mo22909i("EPUB_READER", event.toString());
            event.m95498f(100.0f);
            c23669pM95276u.m95588y(event);
            m95132m7();
            if (c23669pM95276u.m95583t()) {
                this.f87699c.m95247T();
                return;
            } else {
                c23669pM95276u.m95561G(true);
                return;
            }
        }
        if (event.m95494a() != 5) {
            if (event.m95494a() == 4) {
                c23669pM95276u.m95588y(event);
                return;
            }
            return;
        }
        try {
            float f12 = Float.parseFloat(event.m95495b());
            if (f12 < 0.0f) {
                f12 = 0.0f;
            }
            if (f12 <= 100.0f) {
                f11 = f12;
            }
            c23669pM95276u.m95568e().m95498f(f11);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f87714q > 200) {
                this.f87714q = jCurrentTimeMillis;
                m95132m7();
            }
        } catch (Exception e11) {
            C6335d.m22919d().m22986L().mo22908e("EPUB_READER", (String) null, e11);
        }
    }

    /* renamed from: Y6 */
    public final void m95123Y6() {
        CBook cBook;
        int iLastIndexOf;
        if (this.f87699c.m95276u().m95567d() != null) {
            m95073p7();
            return;
        }
        Uri data = getIntent().getData();
        if (data != null) {
            String strM97279b = C23901z.m97279b(this, data);
            if (TextUtils.isEmpty(strM97279b) || (iLastIndexOf = strM97279b.lastIndexOf(C3734b.f7400h)) < 0) {
                cBook = null;
            } else {
                BookFormat bookFormat = BookFormat.get(strM97279b.substring(iLastIndexOf));
                if (bookFormat == null || !(bookFormat.isEpub() || bookFormat.isTxt() || bookFormat.isPdzx())) {
                    C6518a.m23605j(this, C23502R.string.lib_reader_not_support_book_format).m23623s();
                    finish();
                    return;
                }
                cBook = new CBook();
                cBook.setFormat(bookFormat);
                cBook.setPath(strM97279b);
                cBook.setTitle(data.getLastPathSegment());
                cBook.setSource(2);
                cBook.setReadFrom(0);
            }
        } else {
            cBook = (CBook) getIntent().getParcelableExtra(CReader.ARGS_CBOOK);
        }
        C39125a.m159286a().m159288c(false);
        this.f87699c.m95276u().m95586w(cBook);
        if (cBook == null || cBook.getPath() == null) {
            C6518a.m23605j(this, C23502R.string.lib_reader_file_not_exists).m23623s();
            finish();
        } else if (!EpubDocument.get().closeDocument()) {
            finish();
        } else {
            m95073p7();
            this.f87699c.m95253Z(CReader.get().getCallback().getUserId());
        }
    }

    /* renamed from: Z6 */
    public void m95124Z6() throws IllegalStateException {
        this.f87695a = new HandlerC23571d0(this);
        this.f87699c = (EpubViewModel) new ViewModelProvider(this).get(EpubViewModel.class);
        this.f87697b = new HandlerC23569c0(this);
        this.f87707j = (BookPageView) findViewById(C23502R.id.pageView);
        ImageView imageView = (ImageView) findViewById(C23502R.id.floatView);
        DrawerLayout drawerLayout = (DrawerLayout) findViewById(C23502R.id.drawer_layout);
        this.f87702e = drawerLayout;
        drawerLayout.setDrawerLockMode(1);
        this.f87702e.addDrawerListener(this.f87687T);
        this.f87702e.setOnTouchListener(this.f87686S);
        View viewFindViewById = findViewById(C23502R.id.page_container);
        TopBar topBar = (TopBar) findViewById(C23502R.id.top_bar);
        this.f87703f = topBar;
        topBar.m95765e(this.f87699c).m95763c(viewFindViewById);
        this.f87703f.setTopBarCallback(this.f87669C0);
        this.f87704g = (BottomBar) findViewById(C23502R.id.bottom_bar);
        C23823c.m96575c().m96577b(this.f87704g.getOnSettingsChangedListener());
        this.f87704g.setBottomBarCallback(this.f87688U);
        NaviView naviView = (NaviView) findViewById(C23502R.id.navigation_view);
        this.f87705h = naviView;
        naviView.setNavigationViewCallback(this.f87689V);
        C23823c.m96575c().m96577b(this.f87705h.getOnSettingsChangedListener());
        C23823c.m96575c().m96577b(this.f87705h.getCatalogView().getOnSettingsChangedListener());
        C23823c.m96575c().m96577b(this.f87705h.getBookmarkView().getOnSettingsChangedListener());
        C23823c.m96575c().m96577b(this.f87705h.getDashView().getOnSettingsChangedListener());
        this.f87705h.getCatalogView().setCatalogViewCallback(this.f87694Z);
        this.f87705h.getDashView().setOnDashViewCallBack(this.f87696a0);
        this.f87705h.getBookmarkView().setBookmarkViewCallback(this.f87698b0);
        C23823c.m96575c().m96576a(this.f87705h.getBookmarkView().getCalcPageNumberCallback());
        C23823c.m96575c().m96576a(this.f87705h.getDashView().getCalcPageNumberCallback());
        DocumentPager documentPager = (DocumentPager) findViewById(C23502R.id.document_pager);
        this.f87706i = documentPager;
        documentPager.setOnSizeChangedListener(this.f87685R);
        this.f87706i.setLayoutManager(new PagerLayoutManager(this, 0, false));
        this.f87706i.setHasFixedSize(true);
        new PagerSnapHelper().attachToRecyclerView(this.f87706i);
        this.f87706i.setItemViewCacheSize(1);
        EpubPagerAdapter epubPagerAdapter = new EpubPagerAdapter();
        this.f87708k = epubPagerAdapter;
        epubPagerAdapter.m95206u(this.f87699c.m95276u());
        this.f87708k.m95209x(this.f87700c0);
        this.f87706i.setAdapter(this.f87708k);
        this.f87706i.addOnScrollListener(this.f87693Y);
        this.f87706i.getItemAnimator().setAddDuration(0L);
        this.f87706i.getItemAnimator().setChangeDuration(0L);
        this.f87706i.getItemAnimator().setMoveDuration(0L);
        this.f87706i.getItemAnimator().setRemoveDuration(0L);
        RecyclerView.ItemAnimator itemAnimator = this.f87706i.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        View viewFindViewById2 = findViewById(C23502R.id.empty_cover);
        this.f87709l = viewFindViewById2;
        viewFindViewById2.setVisibility(0);
        this.f87709l.setOnClickListener(this);
        View viewFindViewById3 = findViewById(C23502R.id.pb_loading);
        this.f87710m = viewFindViewById3;
        viewFindViewById3.setVisibility(8);
        TextView textView = (TextView) findViewById(C23502R.id.tv_message);
        this.f87711n = textView;
        textView.setVisibility(8);
        if (C23881f.m97063v()) {
            this.f87703f.m95764d();
            this.f87704g.m94935H();
        }
        C23629d2 c23629d2 = new C23629d2(this, this.f87703f.getTopToolBar(), this.f87704g);
        this.f87712o = c23629d2;
        c23629d2.m95479l(new C23629d2.f() { // from class: com.chaoxing.reader.epub.r
            @Override // com.chaoxing.reader.epub.C23629d2.f
            /* renamed from: a */
            public final boolean mo95482a() {
                return EpubActivity.m95052c5(this.f88145a);
            }
        });
        this.f87721x = new C23706b(this.f87706i, this.f87708k);
        this.f87722y = new C23689v1(this.f87699c);
        this.f87699c.m95265n0(this.f87691W);
        C23662a c23662a = new C23662a(this.f87699c);
        this.f87701d = c23662a;
        c23662a.m95540w(imageView);
        this.f87701d.m95522B(this.f87700c0);
        this.f87701d.m95532o(this.f87683P0);
        C23823c.m96575c().m96577b(this.f87666A);
        this.f87699c.m95263k0(new WeakReference<>(this.f87704g));
    }

    /* renamed from: c7 */
    public final void m95125c7() {
        if (this.f87706i.getVisibility() != 0) {
            if (!this.f87699c.m95243P(this.f87720w) || this.f87720w.m95435m() == null) {
                return;
            }
            this.f87715r = this.f87720w.m95435m().m95812b();
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f87706i.getLayoutManager();
        if (C23893r.m97229g(linearLayoutManager)) {
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == -1 || iFindFirstVisibleItemPosition >= this.f87708k.getItemCount() || iFindLastVisibleItemPosition == -1 || iFindLastVisibleItemPosition >= this.f87708k.getItemCount() || this.f87708k.m95201p(iFindFirstVisibleItemPosition) == null) {
                return;
            }
            this.f87715r = this.f87708k.m95201p(iFindFirstVisibleItemPosition).m95812b();
        }
    }

    /* renamed from: f7 */
    public final void m95127f7(Bookmark bookmark) {
        if (this.f87699c.m95276u().m95585v()) {
            return;
        }
        if (bookmark.pageNumber <= 0) {
            this.f87718u = bookmark;
            m95061h7(bookmark);
            return;
        }
        C23669p c23669pM95276u = this.f87699c.m95276u();
        if (!c23669pM95276u.m95580q()) {
            C23682t0 c23682t0 = c23669pM95276u.m95571h().m95597h().get(bookmark.fileId);
            if (c23682t0.m95609c().get(0).m95185e() == EpubPage.PageType.FILE) {
                this.f87718u = bookmark;
                this.f87699c.m95250W(c23682t0);
                return;
            } else if (this.f87706i.isComputingLayout()) {
                this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.k0
                    @Override // java.lang.Runnable
                    public final void run() {
                        EpubActivity.m95058g5(this.f88048a);
                    }
                });
                return;
            } else {
                m95111Q6();
                m95126e7();
                return;
            }
        }
        int i11 = 0;
        while (true) {
            if (i11 < this.f87708k.getItemCount()) {
                EpubPage epubPageM95812b = this.f87708k.m95201p(i11).m95812b();
                if (epubPageM95812b != null && epubPageM95812b.m95182b().m95607a() == bookmark.fileId && epubPageM95812b.m95184d() == bookmark.pageNumber) {
                    m95101K7(i11, false);
                    break;
                }
                i11++;
            } else {
                break;
            }
        }
        m95126e7();
    }

    @Override // android.app.Activity
    public void finish() {
        this.f87699c.m95268q();
        this.f87697b.removeCallbacksAndMessages(null);
        this.f87695a.removeCallbacksAndMessages(null);
        C23823c.m96575c().m96581g();
        EpubDocument.get().closeDocument();
        super.finish();
    }

    /* renamed from: g7 */
    public final void m95128g7(BookMarks bookMarks) {
        m95105M7(bookMarks != null, 20);
    }

    /* renamed from: k7 */
    public final void m95131k7(boolean smooth) {
        int iFindLastVisibleItemPosition;
        if (this.f87699c.m95276u().m95578o().m95358l() == PageMode.SLIDE.ordinal() && !this.f87706i.isComputingLayout()) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f87706i.getLayoutManager();
            if (C23893r.m97229g(linearLayoutManager) && (iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition()) != -1) {
                m95101K7(iFindLastVisibleItemPosition + 1, smooth);
            }
        }
        if (this.f87699c.m95243P(this.f87720w)) {
            int iM95436n = this.f87720w.m95436n() + 1;
            this.f87716s = iM95436n;
            this.f87720w.m95445w(iM95436n);
        }
    }

    /* renamed from: m7 */
    public final void m95132m7() {
        if (this.f87706i.getVisibility() == 0 && this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.i0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88033a.m95106N6();
                }
            });
        } else {
            m95106N6();
        }
    }

    /* renamed from: o7 */
    public final void m95133o7() {
        C23669p c23669pM95276u = this.f87699c.m95276u();
        if (!c23669pM95276u.m95585v() || this.f87713p) {
            return;
        }
        m95030K6();
        if (this.f87699c.m95235H() != 0 || this.f87713p) {
            return;
        }
        this.f87713p = true;
        C23612a2 c23612a2M95578o = c23669pM95276u.m95578o();
        C23612a2 c23612a2M95573j = c23669pM95276u.m95573j();
        c23669pM95276u.m95563I(c23612a2M95573j.m95349a());
        if (C23612a2.m95346p(c23612a2M95578o, c23612a2M95573j)) {
            c23669pM95276u.m95589z(false);
            c23669pM95276u.m95587x(false);
            c23669pM95276u.m95588y(C23638g.m95493e());
            if (c23669pM95276u.m95571h() != null) {
                c23669pM95276u.m95571h().m95590a();
            }
            Bookmark bookmarkM95572i = c23669pM95276u.m95572i();
            if (bookmarkM95572i != null) {
                bookmarkM95572i.pageNumber = 0;
            }
            this.f87715r = null;
            m95126e7();
            c23669pM95276u.m95565b();
            this.f87704g.m94933F();
            if (this.f87706i.getVisibility() == 0) {
                if (this.f87706i.isComputingLayout()) {
                    this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.e0
                        @Override // java.lang.Runnable
                        public final void run() {
                            EpubActivity.m95064j5(this.f88015a);
                        }
                    });
                } else {
                    int itemCount = this.f87708k.getItemCount();
                    this.f87708k.m95208w(new ArrayList());
                    this.f87708k.notifyItemRangeRemoved(0, itemCount);
                }
                m95097H6();
            }
        } else if (this.f87699c.m95244Q()) {
            m95096G7();
        } else {
            this.f87720w.m95404C();
        }
        this.f87699c.m95273s0(c23612a2M95578o.m95349a(), c23612a2M95573j.m95349a());
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.l0
            @Override // ie.InterfaceC33958d
            public final void run() {
                EpubActivity.m95083v5(this.f88056a);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        EpubViewModel epubViewModel = this.f87699c;
        if (epubViewModel != null) {
            epubViewModel.m95266o0(0);
        }
        StatisticsTimer.m96824e().m96825d();
        EpubDocument.get().setOnEventListener(null);
        C8104e.m30969l().m30988v(this.f87692X);
        super.onDestroy();
    }

    /* renamed from: r7 */
    public final void m95134r7(final C23717z1<C23682t0> resource) {
        if (this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.y
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88393a.m95113R6(resource);
                }
            });
        } else {
            m95113R6(resource);
        }
    }

    @Override // com.chaoxing.reader.epub.widget.BookPageView.InterfaceC23696d
    /* renamed from: t */
    public void mo95135t() {
        this.f87712o.m95480m();
    }

    /* renamed from: u7 */
    public final void m95136u7(final C23717z1<C23682t0> resource) {
        if (this.f87706i.isLayoutFrozen()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.b0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f87977a.m95115S6(resource);
                }
            });
        } else {
            m95115S6(resource);
        }
    }

    /* renamed from: v7 */
    public final void m95137v7(final C23672q newEpub) {
        if (this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88391a.m95117T6(newEpub);
                }
            });
        } else {
            m95117T6(newEpub);
        }
    }

    /* renamed from: x7 */
    public final void m95138x7(final C23717z1<EpubPage> resource) {
        if (this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88037a.m95118U6(resource);
                }
            });
        } else {
            m95118U6(resource);
        }
    }

    /* renamed from: y7 */
    public final void m95139y7(final C23717z1<EpubPage> resource) {
        if (this.f87706i.isComputingLayout()) {
            this.f87697b.post(new Runnable() { // from class: com.chaoxing.reader.epub.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f88399a.m95119V6(resource);
                }
            });
        } else {
            m95119V6(resource);
        }
    }

    /* renamed from: O4 */
    public static /* synthetic */ boolean m95032O4(EpubActivity epubActivity, View view, MotionEvent motionEvent) {
        epubActivity.getClass();
        if (motionEvent.getAction() == 0) {
            epubActivity.m95030K6();
            return false;
        }
        return false;
    }

    /* renamed from: Q4 */
    public static /* synthetic */ void m95035Q4(EpubActivity epubActivity) {
        epubActivity.m95125c7();
        epubActivity.f87699c.m95258f0();
        BookMarks bookMarksM159290a = C39126b.m159289b().m159290a(epubActivity.f87715r, epubActivity.f87705h.getBookmarkView().getMarkList());
        if (bookMarksM159290a != null) {
            epubActivity.m95128g7(bookMarksM159290a);
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m95039U4(EpubActivity epubActivity) {
        epubActivity.getClass();
        C39125a.m159286a().m159288c(true);
        epubActivity.setResult(0);
        epubActivity.finish();
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m95042W4(EpubActivity epubActivity, C23717z1 c23717z1) {
        epubActivity.getClass();
        if (c23717z1 != null) {
            C23682t0 c23682t0 = (C23682t0) c23717z1.m95812b();
            if (c23717z1.m95818i()) {
                if (c23682t0 != null && c23682t0.m95608b() > 0) {
                    epubActivity.m95136u7(c23717z1);
                    return;
                }
                return;
            }
            if (c23717z1.m95815f()) {
                epubActivity.m95134r7(c23717z1);
            }
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m95044X4(EpubActivity epubActivity, C23717z1 c23717z1) {
        epubActivity.getClass();
        if (c23717z1 != null && c23717z1.m95818i()) {
            epubActivity.m95137v7((C23672q) c23717z1.m95812b());
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m95048a5(EpubActivity epubActivity, Intent intent) {
        epubActivity.getClass();
        String stringExtra = intent.getStringExtra("noteId");
        PageMark pageMark = (PageMark) intent.getParcelableExtra(CReader.ARGS_PAGE_MARK);
        CBook cBook = (CBook) intent.getParcelableExtra(CReader.ARGS_CBOOK);
        if (pageMark != null) {
            pageMark.setNoteCid(stringExtra);
            CReader.get().openNote(epubActivity, cBook, pageMark, 2);
            pageMark.setCreateTime(System.currentTimeMillis());
            pageMark.setOperation(PageMark.OPERATION.DEFAULT.ordinal());
            C37993e.m156477g(epubActivity).m156491o(pageMark);
            epubActivity.f87699c.m95251X();
            if (C23883h.m97090k()) {
                C23908y.m97416v(epubActivity).m97421E(pageMark, epubActivity.f87697b);
            }
        }
    }

    /* renamed from: g5 */
    public static /* synthetic */ void m95058g5(EpubActivity epubActivity) {
        epubActivity.m95111Q6();
        epubActivity.m95126e7();
    }

    private void init() throws IllegalStateException {
        m95094F7();
    }

    /* renamed from: p7 */
    private void m95073p7() {
        StatisticsTimer.m96824e().m96827g(this, this.f87667B);
        EpubDocument.get().setOnEventListener(this.f87690V0);
        this.f87699c.m95274t().observe(this, this.f87679M);
        this.f87699c.m95231D().observe(this, this.f87680N);
        this.f87699c.m95278v().observe(this, this.f87681O);
        this.f87699c.m95237J().observe(this, this.f87682P);
        this.f87699c.m95236I().observe(this, this.f87684Q);
        this.f87699c.m95232E().observe(this, this.f87678L);
        this.f87699c.m95272s().observe(this, this.f87677K);
        this.f87699c.m95233F().observe(this, this.f87676J);
        this.f87699c.m95230C().observe(this, this.f87675I);
        this.f87699c.m95238K().observe(this, this.f87674H);
        this.f87699c.m95282z().observe(this, this.f87673G);
        this.f87699c.m95228A().observe(this, this.f87672F);
        this.f87699c.m95281y().observe(this, this.f87668C);
        this.f87699c.m95229B().observe(this, this.f87670D);
        this.f87699c.m95280x().observe(this, this.f87671E);
        C8104e.m30969l().m30971d(this.f87692X);
    }

    /* renamed from: s5 */
    public static /* synthetic */ void m95077s5(EpubActivity epubActivity, C23717z1 c23717z1) {
        epubActivity.getClass();
        if (c23717z1 != null && c23717z1.m95818i()) {
            epubActivity.m95130j7(c23717z1);
        } else if (c23717z1 != null && c23717z1.m95815f()) {
            epubActivity.m95129i7(c23717z1);
        }
    }

    /* renamed from: F7 */
    public final void m95094F7() throws IllegalStateException {
        m95124Z6();
        m95123Y6();
        CBook cBookM95567d = this.f87699c.m95276u().m95567d();
        int bookSource = cBookM95567d.getBookSource();
        String extras = cBookM95567d.getExtras();
        if (bookSource == 14 && !C33960f.m137127c(extras)) {
            this.f87703f.m95767g();
        }
    }

    /* renamed from: G6 */
    public final void m95095G6() {
        m95125c7();
        if (C23883h.m97081b(this.f87715r)) {
            return;
        }
        BookMarks bookMarks = new BookMarks();
        bookMarks.setUuid(C23900y.m97276a());
        bookMarks.setFileId(this.f87715r.m95183c().bookmark.fileId);
        bookMarks.setBookId(this.f87699c.m95276u().m95567d().getId());
        bookMarks.setContent(C39126b.m159289b().m159292d(this.f87715r));
        bookMarks.setContentId(this.f87715r.m95183c().bookmark.contentId);
        bookMarks.setUserId(CReader.get().getUserPuid());
        bookMarks.setCreateTime(System.currentTimeMillis());
        bookMarks.setOffset(this.f87715r.m95183c().bookmark.offset);
        C37993e.m156477g(this).m156490n(bookMarks);
        if (C23883h.m97090k()) {
            C23906w.m97384v(this).m97388D(bookMarks, this.f87697b);
        }
        this.f87699c.m95246S();
    }

    /* renamed from: L6 */
    public final void m95102L6() {
        m95125c7();
        if (C23883h.m97081b(this.f87715r)) {
            return;
        }
        BookMarks bookMarksM159290a = C39126b.m159289b().m159290a(this.f87715r, this.f87705h.getBookmarkView().getMarkList());
        if (bookMarksM159290a != null) {
            bookMarksM159290a.setBookId(this.f87699c.m95276u().m95567d().getId());
            bookMarksM159290a.setOperation(BookMarks.OPERATION.DELETE.ordinal());
            C37993e.m156477g(this).m156493q(bookMarksM159290a);
            if (C23883h.m97090k()) {
                C23906w.m97384v(this).m97388D(bookMarksM159290a, this.f87697b);
            }
        }
        this.f87699c.m95246S();
    }

    /* renamed from: L7 */
    public final void m95103L7() {
        boolean z11;
        m95125c7();
        if (C39126b.m159289b().m159290a(this.f87715r, this.f87705h.getBookmarkView().getMarkList()) != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        m95105M7(z11, 150);
    }

    /* renamed from: R6 */
    public final void m95113R6(C23717z1<C23682t0> resource) {
        C23682t0 c23682t0M95812b = resource.m95812b();
        if (c23682t0M95812b != null) {
            this.f87699c.m95260h0(c23682t0M95812b.m95607a());
        }
        if (this.f87699c.m95276u().m95568e().m95497d()) {
            this.f87699c.m95247T();
        }
        for (int i11 = 0; i11 < this.f87708k.getItemCount(); i11++) {
            EpubPage epubPageM95812b = this.f87708k.m95201p(i11).m95812b();
            if (epubPageM95812b != null && epubPageM95812b.m95185e() == EpubPage.PageType.FILE && c23682t0M95812b != null && epubPageM95812b.m95182b().m95607a() == c23682t0M95812b.m95607a()) {
                C23717z1<EpubPage> c23717z1M95808a = C23717z1.m95808a(resource.m95813c(), epubPageM95812b);
                this.f87708k.m95198D(i11, c23717z1M95808a);
                this.f87708k.notifyItemChanged(i11);
                m95110P7(i11, c23717z1M95808a);
                return;
            }
        }
    }

    /* renamed from: R7 */
    public final void m95114R7() {
        if (C23896u.m97244d(this) == 0) {
            Intent intent = new Intent(this, (Class<?>) GuideActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(67108864);
            startActivity(intent);
            overridePendingTransition(0, 0);
        }
    }

    /* renamed from: S6 */
    public final void m95115S6(C23717z1<C23682t0> resource) {
        C23682t0 c23682t0M95812b = resource.m95812b();
        if (c23682t0M95812b != null) {
            this.f87699c.m95260h0(c23682t0M95812b.m95607a());
        }
        if (this.f87699c.m95276u().m95568e().m95497d()) {
            this.f87699c.m95247T();
        }
        if (c23682t0M95812b != null) {
            this.f87699c.m95276u().m95571h().m95605p(c23682t0M95812b.m95607a(), c23682t0M95812b.m95608b());
        }
        if (this.f87699c.m95276u().m95580q()) {
            m95109P6();
        } else {
            m95111Q6();
        }
    }

    @Override // com.chaoxing.reader.epub.widget.BookPageView.InterfaceC23696d
    /* renamed from: T1 */
    public void mo95116T1() {
        m95125c7();
        m95126e7();
        if (this.f87699c.m95243P(this.f87720w) && this.f87720w.m95446x()) {
            this.f87720w.m95419R();
        }
        this.f87699c.m95266o0(1);
    }

    /* renamed from: U6 */
    public final void m95118U6(C23717z1<EpubPage> resource) {
        EpubPage epubPageM95812b = resource.m95812b();
        if (epubPageM95812b != null) {
            this.f87699c.m95262j0(new C23692w1(epubPageM95812b.m95182b().m95607a(), epubPageM95812b.m95184d()));
            if (this.f87699c.m95276u().m95585v()) {
                m95133o7();
                return;
            }
            int i11 = 0;
            if (this.f87699c.m95243P(this.f87720w)) {
                while (i11 < this.f87720w.m95439q()) {
                    EpubPage epubPageM95812b2 = this.f87720w.m95438p(i11).m95812b();
                    if (epubPageM95812b2 != null && epubPageM95812b2.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && epubPageM95812b2.m95184d() == epubPageM95812b.m95184d()) {
                        m95110P7(i11, C23717z1.m95808a(resource.m95813c(), epubPageM95812b2));
                        return;
                    }
                    i11++;
                }
                return;
            }
            while (i11 < this.f87708k.getItemCount()) {
                EpubPage epubPageM95812b3 = this.f87708k.m95201p(i11).m95812b();
                if (epubPageM95812b3 != null && epubPageM95812b3.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && epubPageM95812b3.m95184d() == epubPageM95812b.m95184d()) {
                    this.f87708k.m95198D(i11, C23717z1.m95808a(resource.m95813c(), epubPageM95812b3));
                    this.f87708k.notifyItemChanged(i11);
                    return;
                }
                i11++;
            }
        }
    }

    /* renamed from: V6 */
    public final void m95119V6(C23717z1<EpubPage> resource) {
        EpubPage epubPageM95812b = resource.m95812b();
        if (epubPageM95812b != null) {
            this.f87699c.m95262j0(new C23692w1(epubPageM95812b.m95182b().m95607a(), epubPageM95812b.m95184d()));
            C23669p c23669pM95276u = this.f87699c.m95276u();
            EpubPage epubPage = this.f87715r;
            if (epubPage != null && epubPage.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && this.f87715r.m95184d() == epubPageM95812b.m95184d() && epubPageM95812b.m95183c().bookmark != null) {
                this.f87699c.m95267p0(epubPageM95812b.m95183c().bookmark);
            }
            if (c23669pM95276u.m95585v()) {
                m95133o7();
                return;
            }
        }
        int i11 = 0;
        if (!this.f87699c.m95243P(this.f87720w)) {
            while (true) {
                if (i11 < this.f87708k.getItemCount()) {
                    EpubPage epubPageM95812b2 = this.f87708k.m95201p(i11).m95812b();
                    if (epubPageM95812b2 != null && epubPageM95812b != null && epubPageM95812b2.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && epubPageM95812b2.m95184d() == epubPageM95812b.m95184d()) {
                        epubPageM95812b2.m95191k(epubPageM95812b.m95183c());
                        epubPageM95812b2.m95189i(epubPageM95812b.m95181a());
                        this.f87708k.m95198D(i11, C23717z1.m95811k(epubPageM95812b2));
                        this.f87708k.notifyItemChanged(i11);
                        break;
                    }
                    i11++;
                } else {
                    break;
                }
            }
        } else {
            while (true) {
                if (i11 < this.f87720w.m95439q()) {
                    EpubPage epubPageM95812b3 = this.f87720w.m95438p(i11).m95812b();
                    if (epubPageM95812b3 != null && epubPageM95812b != null && epubPageM95812b3.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && epubPageM95812b3.m95184d() == epubPageM95812b.m95184d()) {
                        epubPageM95812b3.m95191k(epubPageM95812b.m95183c());
                        epubPageM95812b3.m95189i(epubPageM95812b.m95181a());
                        m95110P7(i11, C23717z1.m95811k(epubPageM95812b3));
                        break;
                    }
                    i11++;
                } else {
                    break;
                }
            }
        }
        EpubPage epubPage2 = this.f87715r;
        if (epubPage2 != null && epubPageM95812b != null && epubPage2.m95182b().m95607a() == epubPageM95812b.m95182b().m95607a() && this.f87715r.m95184d() == epubPageM95812b.m95184d()) {
            m95103L7();
        }
    }

    @Override // com.chaoxing.reader.epub.widget.BookPageView.InterfaceC23696d
    /* renamed from: W2 */
    public void mo95120W2() {
        m95125c7();
        m95126e7();
        if (this.f87699c.m95243P(this.f87720w) && this.f87720w.m95447y()) {
            this.f87720w.m95419R();
        }
        this.f87699c.m95266o0(1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i7 */
    public final void m95129i7(C23717z1<Object[]> resource) {
        Bookmark bookmark = (Bookmark) resource.m95812b()[0];
        this.f87699c.m95259g0(bookmark);
        Bookmark bookmark2 = this.f87718u;
        if (bookmark2 != null && bookmark2.location(bookmark)) {
            m95126e7();
        }
        C23823c.m96575c().m96578d(bookmark);
    }

    /* renamed from: j7 */
    public final void m95130j7(C23717z1<Object[]> resource) {
        Bookmark bookmark = (Bookmark) resource.m95812b()[0];
        this.f87699c.m95259g0(bookmark);
        int iIntValue = ((Integer) resource.m95812b()[1]).intValue();
        if (bookmark.pageNumber <= 0) {
            bookmark.pageNumber = iIntValue;
        }
        this.f87699c.m95276u().m95564a(bookmark);
        Bookmark bookmark2 = this.f87718u;
        if (bookmark2 != null && bookmark2.location(bookmark)) {
            m95127f7(this.f87718u);
        }
        C23823c.m96575c().m96579e(bookmark);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, final Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 0 && data != null) {
                C33968n.m137221b(new InterfaceC33958d() { // from class: com.chaoxing.reader.epub.u
                    @Override // ie.InterfaceC33958d
                    public final void run() {
                        EpubActivity.m95048a5(this.f88156a, data);
                    }
                });
                return;
            }
            if (requestCode != 2 && requestCode != 3) {
                if (requestCode == 6 && data != null && !this.f87699c.m95276u().m95581r()) {
                    m95112Q7(data.getStringExtra("fontId"), null);
                    return;
                }
                return;
            }
            this.f87699c.m95251X();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C23502R.id.empty_cover) {
            this.f87712o.m95481n();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IllegalStateException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        CReader.get().getCallback().statisticalAnalysis();
        C23881f.m97065x(this, this.f87699c, true);
        super.onCreate(savedInstanceState);
        setContentView(C23502R.layout.lib_reader_activity_epub);
        init();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (C23883h.m97088i(this.f87699c)) {
            finish();
            startActivity((Intent) intent.clone());
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        C23881f.m97065x(this, this.f87699c, false);
    }

    @Override // com.chaoxing.reader.epub.widget.BookPageView.InterfaceC23696d
    public void cancel() {
    }
}
