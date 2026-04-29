package com.chaoxing.reader.pdz;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.reader.C23502R;
import com.chaoxing.reader.CReader;
import com.chaoxing.reader.pdz.C23826e;
import com.chaoxing.reader.pdz.bean.Book;
import com.chaoxing.reader.pdz.bean.BookNote;
import com.chaoxing.reader.pdz.booknote.widget.NotePanelView;
import com.chaoxing.reader.pdz.viewmodel.BookMarkViewModel;
import com.chaoxing.reader.pdz.viewmodel.BookNoteViewModel;
import com.chaoxing.reader.pdz.viewmodel.BookViewModel;
import com.chaoxing.reader.pdz.viewmodel.factory.BookViewModelFactory;
import com.chaoxing.reader.pdz.widget.AlertDialogC23860b;
import com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout;
import com.chaoxing.reader.pdz.widget.BookMenuView;
import com.chaoxing.reader.pdz.widget.BookTopToolbarLayout;
import com.chaoxing.reader.pdz.widget.C23861c;
import com.chaoxing.reader.pdz.widget.PageRecyclerView;
import com.chaoxing.reader.pdz.widget.ViewOnClickListenerC23862d;
import com.chaoxing.reader.statistics.StatisticsTimer;
import com.chaoxing.reader.util.C23881f;
import com.chaoxing.reader.util.C23901z;
import com.chaoxing.router.reader.bean.CBook;
import com.chaoxing.router.reader.bean.CBookOnline;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import fr.C33131a;
import gr.C33381a;
import gr.C33382b;
import gr.C33387g;
import gr.C33388h;
import gr.C33390j;
import gr.C33391k;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import l30.C37317b;
import p065ce.C3185a;
import p1095xq.AbstractC41454a;
import p1131yq.C41755b;
import p929rq.C39594b;
import p929rq.C39595c;
import p929rq.C39596d;
import p929rq.C39597e;
import p929rq.C39599g;
import p929rq.C39601i;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PdzActivity extends AppCompatActivity implements C23826e.a {

    /* renamed from: L */
    public static final String f89081L = "PdzActivity";

    /* renamed from: a */
    public DrawerLayout f89093a;

    /* renamed from: b */
    public BookMenuView f89094b;

    /* renamed from: c */
    public BookTopToolbarLayout f89095c;

    /* renamed from: d */
    public BookBottomToolbarLayout f89096d;

    /* renamed from: e */
    public NotePanelView f89097e;

    /* renamed from: f */
    public PageRecyclerView f89098f;

    /* renamed from: g */
    public LinearLayoutManager f89099g;

    /* renamed from: h */
    public BookListAdapter f89100h;

    /* renamed from: i */
    public C33391k f89101i;

    /* renamed from: j */
    public BookViewModel f89102j;

    /* renamed from: k */
    public BookNoteViewModel f89103k;

    /* renamed from: l */
    public BookMarkViewModel f89104l;

    /* renamed from: o */
    public C23826e f89107o;

    /* renamed from: p */
    public boolean f89108p;

    /* renamed from: q */
    public C33387g f89109q;

    /* renamed from: m */
    public Handler f89105m = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public int f89106n = 1;

    /* renamed from: r */
    public final Observer<Boolean> f89110r = new C23787k();

    /* renamed from: s */
    public StatisticsTimer.InterfaceC23869b f89111s = new C23791o();

    /* renamed from: t */
    public InterfaceC8103d f89112t = new C23792p();

    /* renamed from: u */
    public Observer<C40086e<?>> f89113u = new C23793q();

    /* renamed from: v */
    public Observer<C40086e<?>> f89114v = new C23794r();

    /* renamed from: w */
    public Observer<C40086e<C39597e>> f89115w = new C23795s();

    /* renamed from: x */
    public Observer<Integer> f89116x = new C23796t();

    /* renamed from: y */
    public Observer<List<BookNote>> f89117y = new C23797u();

    /* renamed from: z */
    public Observer<Integer> f89118z = new C23798v();

    /* renamed from: A */
    public Observer<Boolean> f89082A = new C23777a();

    /* renamed from: B */
    public Observer<BookNote> f89083B = new C23778b();

    /* renamed from: C */
    public Observer<List<C39596d>> f89084C = new C23779c();

    /* renamed from: D */
    public RecyclerView.OnScrollListener f89085D = new C23780d();

    /* renamed from: E */
    public final C33131a.a f89086E = new C23781e();

    /* renamed from: F */
    public final PageRecyclerView.InterfaceC23857a f89087F = new C23782f();

    /* renamed from: G */
    public InterfaceC23799a f89088G = new C23783g();

    /* renamed from: H */
    public NotePanelView.InterfaceC23817c f89089H = new C23786j();

    /* renamed from: I */
    public BookTopToolbarLayout.InterfaceC23856a f89090I = new C23788l();

    /* renamed from: J */
    public BookBottomToolbarLayout.InterfaceC23842c f89091J = new C23789m();

    /* renamed from: K */
    public BookMenuView.InterfaceC23852b f89092K = new C23790n();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$a */
    public class C23777a implements Observer<Boolean> {
        public C23777a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean refresh) {
            if (Boolean.TRUE == refresh) {
                PdzActivity.this.f89094b.m96707h(PdzActivity.this.f89103k.m96614n());
            }
            PdzActivity.this.m96399p6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$b */
    public class C23778b implements Observer<BookNote> {
        public C23778b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable BookNote bookNote) {
            int iM96617q = PdzActivity.this.f89103k.m96617q(bookNote);
            if (iM96617q >= 0) {
                PdzActivity.this.f89103k.m96614n().remove(iM96617q);
                PdzActivity.this.f89094b.m96700a(iM96617q);
                int iM96384X5 = PdzActivity.this.m96384X5();
                int iM96650p = PdzActivity.this.f89102j.m96650p(bookNote.getPageType(), bookNote.getPageNo());
                if (iM96650p < iM96384X5 - 1 || iM96650p > iM96384X5 + 1) {
                    return;
                }
                PdzActivity.this.f89102j.m96645k().get(iM96650p).m162962h().m160668a();
                PdzActivity.this.f89100h.notifyItemChanged(iM96650p, BookListAdapter.f89062j);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$c */
    public class C23779c implements Observer<List<C39596d>> {
        public C23779c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<C39596d> bookMarkList) {
            PdzActivity.this.f89094b.m96704e(bookMarkList);
            PdzActivity pdzActivity = PdzActivity.this;
            pdzActivity.m96394k6(pdzActivity.f89099g.findLastVisibleItemPosition());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$d */
    public class C23780d extends RecyclerView.OnScrollListener {
        public C23780d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            if (newState == 0) {
                if (PdzActivity.this.f89106n == 1) {
                    int iFindLastVisibleItemPosition = PdzActivity.this.f89099g.findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition >= 0) {
                        PdzActivity.this.m96409z6(iFindLastVisibleItemPosition, false);
                        PdzActivity.this.f89102j.m96637B(iFindLastVisibleItemPosition);
                        PdzActivity.this.m96394k6(iFindLastVisibleItemPosition);
                        PdzActivity.this.m96406w6(iFindLastVisibleItemPosition);
                        return;
                    }
                    return;
                }
                PdzActivity pdzActivity = PdzActivity.this;
                pdzActivity.m96394k6(pdzActivity.m96384X5());
                PdzActivity pdzActivity2 = PdzActivity.this;
                pdzActivity2.m96406w6(pdzActivity2.m96384X5());
                return;
            }
            if (newState == 1 && PdzActivity.this.f89102j.m96648n().m160733o() > 0) {
                PdzActivity.this.m96385Y5();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            int iFindLastVisibleItemPosition;
            super.onScrolled(recyclerView, dx2, dy2);
            if (PdzActivity.this.f89106n == 0 && (iFindLastVisibleItemPosition = PdzActivity.this.f89099g.findLastVisibleItemPosition()) >= 0) {
                PdzActivity.this.f89102j.m96637B(iFindLastVisibleItemPosition);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$e */
    public class C23781e implements C33131a.a {
        public C23781e() {
        }

        @Override // fr.C33131a.a
        /* renamed from: a */
        public void mo96413a() {
            PdzActivity.this.f89098f.setCanScroll(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$f */
    public class C23782f implements PageRecyclerView.InterfaceC23857a {
        public C23782f() {
        }

        @Override // com.chaoxing.reader.pdz.widget.PageRecyclerView.InterfaceC23857a
        /* renamed from: a */
        public void mo96414a(boolean isLeftScroll) {
            int iM96384X5 = PdzActivity.this.m96384X5();
            if (iM96384X5 == 0 && isLeftScroll) {
                return;
            }
            if (iM96384X5 != PdzActivity.this.f89102j.m96645k().size() - 1 || isLeftScroll) {
                PdzActivity.this.m96405v6();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$g */
    public class C23783g extends AbstractC23827f {

        /* renamed from: d */
        public float f89125d = 0.0f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.pdz.PdzActivity$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$position;
            final /* synthetic */ float val$scale;

            public a(final float val$scale, final int val$position) {
                this.val$scale = val$scale;
                this.val$position = val$position;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$scale == C39601i.m160753b().m160757c()) {
                    if (PdzActivity.this.f89102j.m96659y(this.val$position - 1)) {
                        PdzActivity.this.f89100h.notifyItemChanged(this.val$position - 1);
                    }
                    if (PdzActivity.this.f89102j.m96659y(this.val$position + 1)) {
                        PdzActivity.this.f89100h.notifyItemChanged(this.val$position + 1);
                    }
                    PdzActivity.this.f89102j.m96657w(this.val$position, this.val$scale);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23783g() {
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: a */
        public void mo96415a(AbstractC41454a note) {
            PdzActivity.this.f89103k.m96612l(note);
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: b */
        public void mo96416b(AbstractC41454a note) {
            PdzActivity.this.f89103k.m96624x(note);
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: c */
        public void mo96417c(AbstractC41454a note) {
            PdzActivity.this.f89103k.m96610j(note);
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: f */
        public void mo96418f(C40086e<C39597e> pageInfo, int position) {
            PdzActivity.this.f89102j.m96658x(position, PdzActivity.this.m96384X5());
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: g */
        public void mo96419g() {
            PdzActivity.this.m96385Y5();
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: h */
        public void mo96420h(final int position, final float scale) {
            if (this.f89125d == scale) {
                return;
            }
            this.f89125d = scale;
            PdzActivity.this.f89105m.postDelayed(new a(scale, position), 300L);
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: i */
        public void mo96421i(C40086e<C39597e> resource, int position) {
            PdzActivity.this.f89103k.m96621u(resource, position);
        }

        @Override // com.chaoxing.reader.pdz.InterfaceC23799a
        /* renamed from: j */
        public void mo96422j(C40086e<C39597e> resource, int position) {
            PdzActivity.this.m96388c6(resource, position);
        }

        @Override // com.chaoxing.reader.pdz.AbstractC23827f
        /* renamed from: l */
        public void mo96423l(int position, int clickType) {
            if (PdzActivity.this.f89106n == 1) {
                if (clickType == 1) {
                    PdzActivity.this.m96385Y5();
                    PdzActivity.this.m96391g6();
                    return;
                } else if (clickType == 2) {
                    PdzActivity.this.m96385Y5();
                    PdzActivity.this.m96389d6();
                    return;
                }
            }
            PdzActivity.this.f89101i.m135319j();
            PdzActivity.this.m96395m6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$h */
    public class C23784h implements C23861c.a {
        public C23784h() {
        }

        @Override // com.chaoxing.reader.pdz.widget.C23861c.a
        /* renamed from: a */
        public void mo96424a(int value) throws Settings.SettingNotFoundException {
            if (value != PdzActivity.this.f89102j.m96652r().m160690a()) {
                PdzActivity.this.m96400q6(value);
                PdzActivity.this.f89102j.m96652r().m160696g(value);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$i */
    public class C23785i implements ViewOnClickListenerC23862d.a {

        /* renamed from: a */
        public final /* synthetic */ ViewOnClickListenerC23862d f89128a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.reader.pdz.PdzActivity$i$a */
        public class a implements AlertDialogC23860b.a {
            public a() {
            }

            @Override // com.chaoxing.reader.pdz.widget.AlertDialogC23860b.a
            /* renamed from: a */
            public void mo96427a(int page) {
                C39597e c39597e = new C39597e();
                c39597e.m160688u(6);
                c39597e.m160687t(page);
                if (PdzActivity.this.m96390e6(c39597e)) {
                    C23785i c23785i = C23785i.this;
                    c23785i.f89128a.m96767e(PdzActivity.this.f89102j.m96648n());
                }
            }
        }

        public C23785i(final ViewOnClickListenerC23862d val$readProcessPopupWindow) {
            this.f89128a = val$readProcessPopupWindow;
        }

        @Override // com.chaoxing.reader.pdz.widget.ViewOnClickListenerC23862d.a
        /* renamed from: a */
        public boolean mo96425a(int progress, boolean gotoPage) {
            int iM160737s = progress + PdzActivity.this.f89102j.m96648n().m160737s();
            if (!gotoPage) {
                PdzActivity.this.f89096d.setReadTip(String.format("%d/%d", Integer.valueOf(iM160737s), Integer.valueOf(PdzActivity.this.f89102j.m96648n().m160733o())));
                return true;
            }
            C39597e c39597e = new C39597e();
            c39597e.m160688u(6);
            c39597e.m160687t(iM160737s);
            boolean zM96390e6 = PdzActivity.this.m96390e6(c39597e);
            if (!zM96390e6) {
                PdzActivity.this.m96395m6();
            }
            return zM96390e6;
        }

        @Override // com.chaoxing.reader.pdz.widget.ViewOnClickListenerC23862d.a
        /* renamed from: b */
        public void mo96426b() {
            AlertDialogC23860b alertDialogC23860b = new AlertDialogC23860b(PdzActivity.this);
            alertDialogC23860b.m96762e(new a());
            alertDialogC23860b.m96763f(PdzActivity.this.f89102j.m96648n());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$j */
    public class C23786j implements NotePanelView.InterfaceC23817c {
        public C23786j() {
        }

        @Override // com.chaoxing.reader.pdz.booknote.widget.NotePanelView.InterfaceC23817c
        /* renamed from: a */
        public void mo96428a(int tag) {
            C41755b c41755bM96649o = PdzActivity.this.f89102j.m96649o();
            if (tag == -1) {
                PdzActivity.this.f89103k.m96623w();
                PdzActivity.this.f89097e.m96519b();
                c41755bM96649o.m168856e(false);
                PdzActivity.this.f89100h.notifyItemChanged(PdzActivity.this.f89102j.m96648n().m160727i(), BookListAdapter.f89063k);
                PdzActivity.this.m96401r6();
                return;
            }
            if (tag == -2) {
                PdzActivity.this.m96393j6();
                return;
            }
            c41755bM96649o.m168856e(true);
            c41755bM96649o.f151394a = tag;
            c41755bM96649o.f151395b = -2147483393;
            c41755bM96649o.f151396c = 5;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$k */
    public class C23787k implements Observer<Boolean> {
        public C23787k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean change) throws Settings.SettingNotFoundException {
            if (change == Boolean.TRUE) {
                PdzActivity pdzActivity = PdzActivity.this;
                pdzActivity.m96400q6(pdzActivity.f89102j.m96652r().m160690a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$l */
    public class C23788l implements BookTopToolbarLayout.InterfaceC23856a {
        public C23788l() {
        }

        @Override // com.chaoxing.reader.pdz.widget.BookTopToolbarLayout.InterfaceC23856a
        /* renamed from: a */
        public void mo96430a() {
            PdzActivity.this.m96356T5();
        }

        @Override // com.chaoxing.reader.pdz.widget.BookTopToolbarLayout.InterfaceC23856a
        /* renamed from: b */
        public void mo96431b(CToolbar cToolbar) {
            CBook cBookM160740v = PdzActivity.this.f89102j.m96648n().m160740v();
            if (cBookM160740v == null || !C33960f.m137137m(cBookM160740v.getExtras())) {
                PdzActivity.this.m96392i6();
            } else {
                PdzActivity.this.m96407x6(cToolbar, cBookM160740v);
            }
        }

        @Override // com.chaoxing.reader.pdz.widget.BookTopToolbarLayout.InterfaceC23856a
        /* renamed from: j */
        public void mo96432j() {
            PdzActivity.this.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$m */
    public class C23789m implements BookBottomToolbarLayout.InterfaceC23842c {
        public C23789m() {
        }

        @Override // com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout.InterfaceC23842c
        /* renamed from: a */
        public void mo96433a() {
            PdzActivity.this.m96404u6();
        }

        @Override // com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout.InterfaceC23842c
        /* renamed from: b */
        public void mo96434b() {
            PdzActivity.this.m96402s6();
        }

        @Override // com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout.InterfaceC23842c
        /* renamed from: c */
        public void mo96435c() {
            PdzActivity.this.m96403t6();
        }

        @Override // com.chaoxing.reader.pdz.widget.BookBottomToolbarLayout.InterfaceC23842c
        /* renamed from: d */
        public void mo96436d() {
            PdzActivity.this.m96408y6();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$n */
    public class C23790n implements BookMenuView.InterfaceC23852b {
        public C23790n() {
        }

        @Override // com.chaoxing.reader.pdz.widget.BookMenuView.InterfaceC23852b
        /* renamed from: a */
        public void mo96437a(BookNote note) {
            PdzActivity.this.f89103k.m96611k(note);
        }

        @Override // com.chaoxing.reader.pdz.widget.BookMenuView.InterfaceC23852b
        /* renamed from: e */
        public void mo96441e(C39596d mark) {
            C39597e c39597eM162962h = PdzActivity.this.f89102j.m96645k().get(PdzActivity.this.f89099g.findLastVisibleItemPosition()).m162962h();
            PdzActivity.this.f89104l.m96591e(PdzActivity.this.f89104l.m96594h(mark));
            if (c39597eM162962h.m160674g() == mark.m160654c() && c39597eM162962h.m160673f() == mark.m160653b()) {
                PdzActivity.this.f89095c.setMarking(false);
            }
        }

        /* renamed from: f */
        public final void m96442f(int pageType, int pageNo) {
            C39597e c39597e = new C39597e();
            c39597e.m160688u(pageType);
            c39597e.m160687t(pageNo);
            PdzActivity.this.m96390e6(c39597e);
            PdzActivity.this.f89093a.closeDrawer(PdzActivity.this.f89094b);
        }

        @Override // com.chaoxing.reader.pdz.widget.BookMenuView.InterfaceC23852b
        /* renamed from: b */
        public void mo96438b(BookNote note) {
            m96442f(note.getPageType(), note.getPageNo());
        }

        @Override // com.chaoxing.reader.pdz.widget.BookMenuView.InterfaceC23852b
        /* renamed from: c */
        public void mo96439c(C39594b catalog) {
            m96442f(catalog.m160634f(), catalog.m160633e());
        }

        @Override // com.chaoxing.reader.pdz.widget.BookMenuView.InterfaceC23852b
        /* renamed from: d */
        public void mo96440d(C39596d mark) {
            m96442f(mark.m160654c(), mark.m160653b());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$o */
    public class C23791o implements StatisticsTimer.InterfaceC23869b {
        public C23791o() {
        }

        @Override // com.chaoxing.reader.statistics.StatisticsTimer.InterfaceC23869b
        /* renamed from: a */
        public void mo95175a() {
            if (PdzActivity.this.f89102j != null) {
                PdzActivity.this.f89102j.m96639D(2);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$p */
    public class C23792p implements InterfaceC8103d {
        public C23792p() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            PdzActivity.this.f89102j.m96639D(1);
            StatisticsTimer.m96824e().m96826f();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            PdzActivity.this.f89102j.m96639D(0);
            StatisticsTimer.m96824e().m96825d();
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: c */
        public void mo4566c(Activity activity) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$q */
    public class C23793q implements Observer<C40086e<?>> {
        public C23793q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e bookResource) {
            if (bookResource.m162969o()) {
                C39596d c39596dM96595i = PdzActivity.this.f89104l.m96595i();
                int iM96650p = PdzActivity.this.f89102j.m96650p(c39596dM96595i.m160654c(), c39596dM96595i.m160653b());
                if (iM96650p < 0) {
                    iM96650p = PdzActivity.this.f89102j.m96643i();
                }
                PdzActivity.this.f89102j.m96637B(iM96650p);
                PdzActivity.this.f89098f.scrollToPosition(iM96650p);
                PdzActivity.this.f89100h.notifyDataSetChanged();
                PdzActivity.this.m96397n6();
                PdzActivity.this.m96395m6();
                PdzActivity.this.f89102j.m96654t();
                PdzActivity.this.f89103k.m96622v();
                PdzActivity.this.f89104l.m96597k();
                StatisticsTimer.m96824e().m96826f();
                PdzActivity.this.m96409z6(iM96650p, true);
                return;
            }
            if (bookResource.m162970p()) {
                PdzActivity.this.finish();
            } else if (bookResource.m162966l()) {
                C6335d.m22919d().mo22952m(bookResource.m162963i());
                C6518a.m23606k(PdzActivity.this, "打开失败!").m23623s();
                PdzActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$r */
    public class C23794r implements Observer<C40086e<?>> {
        public C23794r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e resource) {
            if (resource.m162969o()) {
                PdzActivity.this.f89094b.m96706g((C39595c) resource.m162962h());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$s */
    public class C23795s implements Observer<C40086e<C39597e>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.pdz.PdzActivity$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$pagePosition;

            public a(final int val$pagePosition) {
                this.val$pagePosition = val$pagePosition;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PdzActivity.this.f89100h.notifyItemChanged(this.val$pagePosition);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23795s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C40086e<C39597e> resource) {
            int iM96384X5 = PdzActivity.this.m96384X5();
            int iM96651q = PdzActivity.this.f89102j.m96651q(resource.m162962h());
            if (iM96651q == iM96384X5) {
                PdzActivity.this.m96385Y5();
            }
            int iFindFirstVisibleItemPosition = PdzActivity.this.f89099g.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = PdzActivity.this.f89099g.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0 && iM96651q >= iFindFirstVisibleItemPosition - 1 && iM96651q <= iFindLastVisibleItemPosition + 1) {
                PdzActivity.this.f89098f.post(new a(iM96651q));
            }
            PdzActivity.this.m96383W5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$t */
    public class C23796t implements Observer<Integer> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.reader.pdz.PdzActivity$t$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Integer val$position;

            public a(final Integer val$position) {
                this.val$position = val$position;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                PdzActivity.this.f89100h.notifyItemChanged(this.val$position.intValue(), BookListAdapter.f89060h);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C23796t() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer position) {
            if (position == null || position.intValue() < 0) {
                return;
            }
            PdzActivity.this.f89098f.post(new a(position));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$u */
    public class C23797u implements Observer<List<BookNote>> {
        public C23797u() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<BookNote> bookNoteList) {
            PdzActivity.this.f89094b.m96707h(bookNoteList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.PdzActivity$v */
    public class C23798v implements Observer<Integer> {
        public C23798v() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Integer pagePosition) {
            if (pagePosition == null || pagePosition.intValue() < 0) {
                return;
            }
            PdzActivity.this.m96406w6(pagePosition.intValue());
        }
    }

    /* renamed from: A6 */
    private void m96340A6() {
        this.f89102j.m96644j().observe(this, this.f89113u);
        this.f89102j.m96642h().observe(this, this.f89114v);
        this.f89102j.m96646l().observe(this, this.f89115w);
        this.f89102j.m96647m().observe(this, this.f89116x);
        this.f89103k.m96615o().observe(this, this.f89117y);
        this.f89103k.m96613m().observe(this, this.f89083B);
        this.f89103k.m96620t().observe(this, this.f89118z);
        this.f89103k.m96618r().observe(this, this.f89082A);
        this.f89103k.m96619s().observe(this, this.f89082A);
        this.f89104l.m96593g().observe(this, this.f89084C);
        this.f89109q.m135295c().observe(this, this.f89110r);
    }

    /* renamed from: a6 */
    private void m96362a6() {
        this.f89107o.m96585b(this);
        this.f89095c.setOnPdgTopbarClickListener(this.f89090I);
        this.f89096d.setOnPdgBottombarClickListener(this.f89091J);
        this.f89097e.setOnNotePanelClickListener(this.f89089H);
        this.f89094b.setOnMenuItemClickListener(this.f89092K);
        this.f89098f.addOnScrollListener(this.f89085D);
        this.f89098f.setPageScrollCallback(this.f89087F);
        this.f89100h.m96327t(this.f89088G);
        C8104e.m30969l().m30971d(this.f89112t);
        StatisticsTimer.m96824e().m96827g(this, this.f89111s);
    }

    private void init() {
        C39599g c39599gM96648n = this.f89102j.m96648n();
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("homeFolder");
        c39599gM96648n.m160719a(TextUtils.isEmpty(stringExtra) ? C33382b.m135259d() : new File(stringExtra));
        c39599gM96648n.m160706F(intent.getStringExtra("extra_user_name"));
        c39599gM96648n.m160716P(C33382b.m135263h());
        c39599gM96648n.m160711K(false);
        Uri data = intent.getData();
        this.f89108p = data != null;
        if (data != null) {
            Book bookM160721c = c39599gM96648n.m160721c();
            bookM160721c.setUniqueId(C33382b.m135263h() + "");
            bookM160721c.setBookPath(C23901z.m97285h(data) ? data.getPath() : "");
            bookM160721c.setReadFrom(0);
            bookM160721c.setSource(2);
            if (C33381a.m135255k(bookM160721c.getBookPath())) {
                return;
            }
            C6518a.m23605j(this, C23502R.string.lib_reader_not_support_book_format).m23623s();
            finish();
            return;
        }
        CBookOnline cBookOnline = (CBookOnline) intent.getParcelableExtra(CReader.ARGS_CBOOK_ONLINE);
        if (cBookOnline != null) {
            c39599gM96648n.m160703C(cBookOnline);
            c39599gM96648n.m160711K(true);
            c39599gM96648n.m160706F(c39599gM96648n.m160725g().getExtraUserName());
            return;
        }
        CBook cBook = (CBook) intent.getParcelableExtra(CReader.ARGS_CBOOK);
        c39599gM96648n.m160718R(cBook);
        if (cBook == null) {
            C6518a.m23606k(this, "参数错误").m23623s();
            finish();
            return;
        }
        Book bookM160721c2 = c39599gM96648n.m160721c();
        bookM160721c2.setTitle(cBook.getTitle());
        bookM160721c2.setBookType(C33381a.m135251g(cBook));
        bookM160721c2.setUniqueId(C33382b.m135263h() + "");
        bookM160721c2.setSsId(cBook.getSsid());
        bookM160721c2.setBookPath(cBook.getPath());
        bookM160721c2.setReadFrom(cBook.getReadFrom());
        bookM160721c2.setSource(cBook.getSource());
        bookM160721c2.setAnalysisExt(cBook.getAnalysisExt());
        if (TextUtils.isEmpty(bookM160721c2.getBookPath())) {
            C6518a.m23605j(this, C23502R.string.lib_reader_file_not_exists).m23623s();
            finish();
        }
    }

    private void initData() {
        this.f89102j.m96653s(this.f89108p);
    }

    private void initView() {
        DrawerLayout drawerLayout = (DrawerLayout) findViewById(C23502R.id.pdg_container);
        this.f89093a = drawerLayout;
        drawerLayout.setDrawerLockMode(1);
        BookMenuView bookMenuView = (BookMenuView) findViewById(C23502R.id.pdg_menu);
        this.f89094b = bookMenuView;
        bookMenuView.setOrientation(this.f89106n);
        this.f89095c = (BookTopToolbarLayout) findViewById(C23502R.id.pdg_top_bar);
        BookBottomToolbarLayout bookBottomToolbarLayout = (BookBottomToolbarLayout) findViewById(C23502R.id.pdg_bottom_bar);
        this.f89096d = bookBottomToolbarLayout;
        this.f89101i = new C33391k(this, this.f89095c, bookBottomToolbarLayout);
        this.f89097e = (NotePanelView) findViewById(C23502R.id.pdg_note_panel);
        PageRecyclerView pageRecyclerView = (PageRecyclerView) findViewById(C23502R.id.rvBookView);
        this.f89098f = pageRecyclerView;
        pageRecyclerView.setConfig(this.f89102j.m96649o());
        this.f89098f.setHasFixedSize(true);
        this.f89098f.setItemViewCacheSize(1);
        this.f89098f.m96741e();
        this.f89098f.setPageLayoutManager(this.f89106n);
        this.f89099g = (LinearLayoutManager) this.f89098f.getLayoutManager();
        BookListAdapter bookListAdapter = new BookListAdapter(this, this.f89102j.m96645k());
        this.f89100h = bookListAdapter;
        bookListAdapter.m96329v(this.f89106n);
        this.f89100h.m96328u(this.f89102j.m96649o());
        this.f89098f.setAdapter(this.f89100h);
    }

    /* renamed from: U5 */
    public final boolean m96382U5() {
        if (!this.f89102j.m96655u() || this.f89098f.m96738b()) {
            return false;
        }
        m96405v6();
        return true;
    }

    /* renamed from: X5 */
    public final int m96384X5() {
        int iM160727i = this.f89102j.m96648n().m160727i();
        return iM160727i < 0 ? this.f89099g.findLastVisibleItemPosition() : iM160727i;
    }

    /* renamed from: Y5 */
    public final void m96385Y5() {
        this.f89101i.m135317h();
    }

    /* renamed from: Z5 */
    public final void m96386Z5() throws Settings.SettingNotFoundException {
        this.f89107o = new C23826e(this);
        if (this.f89102j.m96655u() || !this.f89107o.canDetectOrientation()) {
            this.f89107o.disable();
        } else {
            this.f89107o.enable();
        }
        m96400q6(this.f89102j.m96652r().m160690a());
        C33387g c33387g = new C33387g();
        this.f89109q = c33387g;
        c33387g.m135296d();
    }

    /* renamed from: b6 */
    public final void m96387b6() {
        if (this.f89102j.m96655u()) {
            C33131a.m134520b().m134526g(this.f89102j.m96648n().m160725g().getFlippingTime());
            C33131a.m134520b().m134525f(this.f89086E);
        }
    }

    /* renamed from: c6 */
    public final void m96388c6(final C40086e<C39597e> pageInfo, final int position) {
        this.f89102j.m96645k().set(position, C40086e.m162959e(pageInfo.m162962h()));
        this.f89102j.m96656v(pageInfo.m162962h(), position);
        C6335d.m22919d().mo22905d(f89081L, "load position start:" + position + " type:" + pageInfo.m162962h().m160674g() + " page:" + pageInfo.m162962h().m160673f());
    }

    /* renamed from: e6 */
    public final boolean m96390e6(C39597e bookPageInfo) {
        int iM96651q = this.f89102j.m96651q(bookPageInfo);
        if (iM96651q == -1) {
            C6518a.m23606k(this, "不在阅读范围内").m23623s();
            return false;
        }
        if (m96382U5()) {
            return false;
        }
        int iM160727i = this.f89102j.m96648n().m160727i();
        if (this.f89102j.m96655u() && Math.abs(iM160727i - iM96651q) > 1) {
            return false;
        }
        m96409z6(iM96651q, false);
        this.f89102j.m96637B(iM96651q);
        this.f89099g.scrollToPositionWithOffset(iM96651q, 0);
        m96395m6();
        m96394k6(iM96651q);
        m96406w6(iM96651q);
        return true;
    }

    /* renamed from: i6 */
    public final void m96392i6() {
        Uri uriFromFile;
        try {
            File file = new File(this.f89102j.m96648n().m160721c().getBookPath());
            Intent intent = new Intent("android.intent.action.VIEW");
            if (Build.VERSION.SDK_INT > 23) {
                uriFromFile = CReader.get().getCallback().getUriForFile(this, file);
                intent.addFlags(1);
            } else {
                uriFromFile = Uri.fromFile(file);
            }
            intent.addFlags(268435456);
            intent.setDataAndType(uriFromFile, "application/pdf");
            startActivity(intent);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: k6 */
    public final void m96394k6(int currentPosition) {
        if (currentPosition >= 0) {
            C39597e c39597eM162962h = this.f89102j.m96645k().get(currentPosition).m162962h();
            C39596d c39596d = new C39596d();
            c39596d.f143701a = this.f89102j.m96648n().m160736r();
            c39596d.f143703c = c39597eM162962h.m160674g();
            c39596d.f143704d = c39597eM162962h.m160673f();
            this.f89095c.setMarking(this.f89104l.m96594h(c39596d) >= 0);
        }
    }

    /* renamed from: m6 */
    public final void m96395m6() {
        if (this.f89096d.getVisibility() == 0) {
            this.f89096d.setReadTip(this.f89102j.m96648n());
        }
    }

    @Override // com.chaoxing.reader.pdz.C23826e.a
    /* renamed from: n0 */
    public void mo96396n0(int direction) {
        if (this.f89106n == direction) {
            return;
        }
        this.f89106n = direction;
        C33390j.m135309a(this, true, direction);
        this.f89094b.setOrientation(this.f89106n);
        this.f89100h.m96329v(this.f89106n);
        if (this.f89106n == 0) {
            C39601i.m160753b().m160769q(C39601i.m160753b().m160757c());
            C39601i.m160753b().m160765m(((C39601i.m160753b().m160762h() - C39601i.m160753b().m160760f()) * 1.0f) / C39601i.m160753b().m160763j());
        } else if (C39601i.m160753b().m160761g() > 0.0f) {
            C39601i.m160753b().m160765m(C39601i.m160753b().m160761g());
        }
        this.f89102j.m96660z();
        this.f89098f.setPageLayoutManager(this.f89106n);
        this.f89099g = (LinearLayoutManager) this.f89098f.getLayoutManager();
        int iM96384X5 = m96384X5();
        if (iM96384X5 != -1) {
            this.f89099g.scrollToPositionWithOffset(iM96384X5, 0);
        }
        this.f89100h.notifyDataSetChanged();
    }

    /* renamed from: n6 */
    public final void m96397n6() {
        if (this.f89102j.m96648n().m160741w()) {
            this.f89095c.setTitle(this.f89102j.m96648n().m160725g().getBookName());
            return;
        }
        Book bookM160721c = this.f89102j.m96648n().m160721c();
        this.f89095c.setTitle(bookM160721c.getTitle());
        this.f89095c.setBookType(bookM160721c.getBookType());
    }

    /* renamed from: q6 */
    public final void m96400q6(int value) throws Settings.SettingNotFoundException {
        if (value >= 0) {
            C33388h.m135299c(this, (value * 1.0f) / 255.0f);
        }
    }

    /* renamed from: r6 */
    public final void m96401r6() {
        this.f89101i.m135318i();
        m96395m6();
    }

    /* renamed from: s6 */
    public final void m96402s6() {
        C23861c c23861c = new C23861c(this);
        c23861c.m96764e(this.f89102j.m96652r().m160690a());
        c23861c.m96765f(new C23784h());
        c23861c.m96766g();
    }

    /* renamed from: t6 */
    public final void m96403t6() {
        this.f89093a.openDrawer((View) this.f89094b, true);
        int iFindLastVisibleItemPosition = this.f89099g.findLastVisibleItemPosition();
        if (iFindLastVisibleItemPosition >= 0) {
            C39597e c39597eM162962h = this.f89102j.m96645k().get(iFindLastVisibleItemPosition).m162962h();
            this.f89094b.m96705f(c39597eM162962h.m160674g(), c39597eM162962h.m160673f());
        }
    }

    /* renamed from: w6 */
    public final void m96406w6(int position) {
        C39597e c39597eM160726h;
        int iM160727i = this.f89102j.m96648n().m160727i();
        if (position < iM160727i - 1 || position > iM160727i + 1 || (c39597eM160726h = this.f89102j.m96648n().m160726h()) == null || !c39597eM160726h.m160678k()) {
            return;
        }
        if (c39597eM160726h.m160679l()) {
            this.f89103k.m96621u(this.f89102j.m96645k().get(position), position);
        } else {
            if (c39597eM160726h.m160677j()) {
                return;
            }
            this.f89100h.notifyItemChanged(position, BookListAdapter.f89061i);
        }
    }

    /* renamed from: x6 */
    public final void m96407x6(CToolbar toolbar, final CBook cBook) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("其他应用");
        arrayList.add("加为常用");
        toolbar.m31338d(toolbar.getRightAction2(), arrayList, new C3185a.c() { // from class: com.chaoxing.reader.pdz.d
            @Override // p065ce.C3185a.c
            /* renamed from: a */
            public final void mo5480a(String str) {
                PdzActivity.m96350O4(this.f89259a, cBook, str);
            }
        });
    }

    /* renamed from: y6 */
    public final void m96408y6() {
        ViewOnClickListenerC23862d viewOnClickListenerC23862d = new ViewOnClickListenerC23862d(this);
        viewOnClickListenerC23862d.m96767e(this.f89102j.m96648n());
        viewOnClickListenerC23862d.m96768f(new C23785i(viewOnClickListenerC23862d));
        viewOnClickListenerC23862d.m96769g();
    }

    /* renamed from: z6 */
    public final void m96409z6(int position, boolean force) {
        if (this.f89102j.m96655u()) {
            if (force) {
                this.f89098f.setCanScroll(false);
                C33131a.m134520b().m134527h(this);
            } else if (position != this.f89102j.m96648n().m160727i()) {
                this.f89098f.setCanScroll(false);
                C33131a.m134520b().m134527h(this);
            }
        }
    }

    /* renamed from: O4 */
    public static /* synthetic */ void m96350O4(PdzActivity pdzActivity, CBook cBook, String str) {
        pdzActivity.getClass();
        if (Objects.equals(str, "其他应用")) {
            pdzActivity.m96392i6();
        } else if (Objects.equals(str, "加为常用") && CReader.get().getCallback() != null) {
            CReader.get().getCallback().addCommonRecord(pdzActivity, cBook);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T5 */
    public void m96356T5() {
        int iM96384X5 = m96384X5();
        if (iM96384X5 >= 0 && iM96384X5 <= this.f89102j.m96645k().size() - 1) {
            C39597e c39597eM162962h = this.f89102j.m96645k().get(iM96384X5).m162962h();
            C39596d c39596d = new C39596d();
            c39596d.f143701a = this.f89102j.m96648n().m160736r();
            c39596d.f143702b = DateFormat.format(C37317b.f137893b, new Date()).toString();
            c39596d.f143703c = c39597eM162962h.m160674g();
            c39596d.f143704d = c39597eM162962h.m160673f();
            int iM96594h = this.f89104l.m96594h(c39596d);
            if (iM96594h >= 0) {
                this.f89095c.setMarking(false);
                this.f89104l.m96591e(iM96594h);
            } else {
                this.f89095c.setMarking(true);
                this.f89104l.m96590d(c39596d);
            }
            this.f89094b.m96704e(this.f89104l.m96592f());
        }
    }

    /* renamed from: V5 */
    private void m96358V5() throws Settings.SettingNotFoundException {
        init();
        initView();
        m96387b6();
        m96386Z5();
        m96340A6();
        m96362a6();
        initData();
    }

    /* renamed from: W5 */
    public final void m96383W5() {
        int iM160675h;
        int iM160675h2;
        int iM96384X5 = m96384X5();
        List<C40086e<C39597e>> listM96645k = this.f89102j.m96645k();
        if (iM96384X5 >= 0 && iM96384X5 <= listM96645k.size() - 1) {
            C40086e<C39597e> c40086e = listM96645k.get(iM96384X5);
            if (!c40086e.m162968n() && !c40086e.m162962h().m160678k() && (iM160675h2 = c40086e.m162962h().m160675h()) < 2) {
                c40086e.m162962h().m160689v(iM160675h2 + 1);
                m96388c6(c40086e, iM96384X5);
                return;
            }
            if (iM96384X5 <= listM96645k.size() - 2) {
                int i11 = iM96384X5 + 1;
                C40086e<C39597e> c40086e2 = listM96645k.get(i11);
                if (!c40086e2.m162968n() && !c40086e2.m162962h().m160678k()) {
                    int iM160675h3 = c40086e2.m162962h().m160675h();
                    if (iM160675h3 < 2) {
                        c40086e2.m162962h().m160689v(iM160675h3 + 1);
                        m96388c6(c40086e2, i11);
                        return;
                    }
                    return;
                }
            }
            if (iM96384X5 > 0) {
                int i12 = iM96384X5 - 1;
                C40086e<C39597e> c40086e3 = listM96645k.get(i12);
                if (!c40086e3.m162968n() && !c40086e3.m162962h().m160678k() && (iM160675h = c40086e3.m162962h().m160675h()) < 2) {
                    c40086e3.m162962h().m160689v(iM160675h + 1);
                    m96388c6(c40086e3, i12);
                }
            }
        }
    }

    /* renamed from: d6 */
    public final void m96389d6() {
        int iM96384X5 = m96384X5();
        if (iM96384X5 >= 0 && iM96384X5 < this.f89102j.m96645k().size() - 1) {
            if (this.f89102j.m96655u()) {
                m96390e6(this.f89102j.m96645k().get(iM96384X5 + 1).m162962h());
            } else {
                this.f89098f.smoothScrollToPosition(iM96384X5 + 1);
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g6 */
    public final void m96391g6() {
        int iM96384X5 = m96384X5();
        if (iM96384X5 > 0 && iM96384X5 < this.f89102j.m96645k().size()) {
            if (this.f89102j.m96655u()) {
                m96390e6(this.f89102j.m96645k().get(iM96384X5 - 1).m162962h());
            } else {
                this.f89098f.smoothScrollToPosition(iM96384X5 - 1);
            }
        }
    }

    /* renamed from: j6 */
    public final void m96393j6() {
        List<AbstractC41454a> list = this.f89102j.m96645k().get(m96384X5()).m162962h().f143715g;
        if (list != null && !list.isEmpty()) {
            list.get(list.size() - 1).mo167795b();
        }
    }

    /* renamed from: o6 */
    public final void m96398o6() {
        int iM96384X5 = m96384X5();
        List<C40086e<C39597e>> listM96645k = this.f89102j.m96645k();
        if (iM96384X5 >= 0 && listM96645k.size() > 0) {
            C39597e c39597eM162962h = this.f89102j.m96645k().get(iM96384X5).m162962h();
            C39596d c39596d = new C39596d();
            c39596d.f143701a = this.f89102j.m96648n().m160736r();
            c39596d.f143702b = DateFormat.format(C37317b.f137893b, new Date()).toString();
            c39596d.f143703c = c39597eM162962h.m160674g();
            c39596d.f143704d = c39597eM162962h.m160673f();
            this.f89104l.m96598l(c39596d);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        setResult(0);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws Settings.SettingNotFoundException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        CReader.get().getCallback().statisticalAnalysis();
        super.onCreate(savedInstanceState);
        C33390j.m135309a(this, true, this.f89106n);
        setContentView(C23502R.layout.lib_reader_pdz_activity_pdg_reader);
        if (C23881f.m97063v() && C23881f.m97057p(this, true)) {
            C39601i.m160753b().m160768p(C23881f.m97052k(this));
        }
        BookViewModelFactory bookViewModelFactory = new BookViewModelFactory(getApplication(), new C39599g());
        this.f89102j = (BookViewModel) new ViewModelProvider(this, bookViewModelFactory).get(BookViewModel.class);
        this.f89103k = (BookNoteViewModel) new ViewModelProvider(this, bookViewModelFactory).get(BookNoteViewModel.class);
        this.f89104l = (BookMarkViewModel) new ViewModelProvider(this, bookViewModelFactory).get(BookMarkViewModel.class);
        m96358V5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C33131a.m134521e(this);
        C33387g c33387g = this.f89109q;
        if (c33387g != null) {
            c33387g.m135294b();
        }
        this.f89102j.m96639D(0);
        StatisticsTimer.m96824e().m96825d();
        C8104e.m30969l().m30988v(this.f89112t);
        this.f89102j.m96641g();
        super.onDestroy();
        this.f89105m.removeCallbacksAndMessages(null);
        C23826e c23826e = this.f89107o;
        if (c23826e != null) {
            c23826e.disable();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        try {
            m96398o6();
            this.f89102j.m96638C();
        } catch (Exception e11) {
            e11.printStackTrace();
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
        m96409z6(-1, true);
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
        C33131a.m134520b().m134522a(this);
    }

    /* renamed from: p6 */
    public final void m96399p6() {
        boolean z11;
        C40086e<C39597e> c40086e = this.f89102j.m96645k().get(m96384X5());
        if (c40086e.m162962h().f143715g != null && !c40086e.m162962h().f143715g.isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f89097e.setRevokeState(z11);
    }

    /* renamed from: u6 */
    public final void m96404u6() {
        m96385Y5();
        this.f89097e.m96522e();
        this.f89097e.setSelect(5);
        C41755b c41755bM96649o = this.f89102j.m96649o();
        c41755bM96649o.m168856e(true);
        c41755bM96649o.f151394a = 5;
        c41755bM96649o.f151395b = -2147483393;
        c41755bM96649o.f151396c = 5;
        m96399p6();
    }

    /* renamed from: v6 */
    public final void m96405v6() {
        C6518a.m23606k(this, "教师设置图书翻页时间为" + (C33131a.m134520b().m134523c() / 1000) + "秒").m23623s();
    }
}
