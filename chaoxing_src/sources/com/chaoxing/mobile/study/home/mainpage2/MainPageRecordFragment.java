package com.chaoxing.mobile.study.home.mainpage2;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyFragment;
import com.chaoxing.mobile.main.p235ui.MainTabChangeManager;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.recent.C20745m;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.recommend.C22475e;
import com.chaoxing.mobile.study.home.mainpage2.recommend.C22476f;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendNote;
import com.chaoxing.mobile.study.home.mainpage2.recommend.bean.RecommendTopic;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageRecordViewModel;
import com.chaoxing.mobile.study.home.mainpage2.widget.LinearLayoutManagerCompat;
import com.chaoxing.mobile.study.home.mainpage2.widget.MainSwipeRecyclerView;
import com.chaoxing.mobile.study.home.record.CommonUseRecordActivity;
import com.chaoxing.mobile.study.home.record.MainRecordManagerActivity;
import com.chaoxing.mobile.study.home.record.commonuse.CommonUseGridLayout;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24063d;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.List;
import java.util.Objects;
import jm.C35165e;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37622d;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1092xn.C41443n;
import p1162zn.InterfaceC41961a;
import p1162zn.ViewOnClickListenerC41964d;
import p514df.C32577t0;
import p519dn.C32633a;
import p551en.C32855a;
import p551en.C32856b;
import p552eo.C32876t;
import p605go.InterfaceC33375b;
import p770mj.C37762k;
import p774n2.C37850f;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MainPageRecordFragment extends MainPageBaseFragment implements InterfaceC37621c, InterfaceC37623e, SwipeRecyclerView.InterfaceC32249g, MainTabChangeManager.InterfaceC17060a {

    /* renamed from: i */
    public MainSwipeRecyclerView f82517i;

    /* renamed from: j */
    public LoadMoreFooter f82518j;

    /* renamed from: k */
    public CommonUseGridLayout f82519k;

    /* renamed from: l */
    public MainPageRecordAdapter f82520l;

    /* renamed from: p */
    public int f82524p;

    /* renamed from: q */
    public ViewOnClickListenerC41964d f82525q;

    /* renamed from: r */
    public MainPageRecordViewModel f82526r;

    /* renamed from: m */
    public final Handler f82521m = new Handler(Looper.getMainLooper());

    /* renamed from: n */
    public final C32876t f82522n = new C32876t();

    /* renamed from: o */
    public final C22476f f82523o = new C22476f();

    /* renamed from: s */
    public final InterfaceC24063d f82527s = new C22382c();

    /* renamed from: t */
    public final Observer<Boolean> f82528t = new C22383d();

    /* renamed from: u */
    public final Observer<List<ResourceLog>> f82529u = new C22384e();

    /* renamed from: v */
    public final Observer<C32633a> f82530v = new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.j
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            MainPageRecordFragment.m89220y9(this.f82758a, (C32633a) obj);
        }
    };

    /* renamed from: w */
    public final Observer<List<ResourceLog>> f82531w = new C22385f();

    /* renamed from: x */
    public final MainPageRecordAdapter.InterfaceC22422d f82532x = new C22386g();

    /* renamed from: y */
    public final ViewOnClickListenerC41964d.a f82533y = new C22387h();

    /* renamed from: z */
    public final RecyclerView.OnScrollListener f82534z = new C22388i();

    /* renamed from: A */
    public final MainPageRecordAdapter.InterfaceC22421c f82513A = new C22389j();

    /* renamed from: B */
    public final InterfaceC37622d f82514B = new C22390k();

    /* renamed from: C */
    public final InterfaceC33375b f82515C = new C22380a();

    /* renamed from: D */
    public final InterfaceC37626h f82516D = new C22381b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$a */
    public class C22380a implements InterfaceC33375b {
        @Override // p605go.InterfaceC33375b
        /* renamed from: c */
        public void mo89232c(int type) {
            if (type == 1) {
                CommonUseRecordActivity.m90419u5(MainPageRecordFragment.this.getActivity());
            } else {
                RecentRecordActivity.m90747G5(MainPageRecordFragment.this.getActivity(), 0);
            }
        }

        public C22380a() {
        }

        @Override // p605go.InterfaceC33375b
        /* renamed from: a */
        public void mo89230a(ResourceLog resourceLog) {
            if (resourceLog == null || resourceLog.getTopSign() <= 0) {
                return;
            }
            MainRecordManagerActivity.m90435P5(MainPageRecordFragment.this.getActivity());
        }

        @Override // p605go.InterfaceC33375b
        /* renamed from: b */
        public void mo89231b(ResourceLog resourceLog) {
            MainPageRecordFragment.this.m89225X9(resourceLog);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$b */
    public class C22381b implements InterfaceC37626h {

        /* renamed from: a */
        public final Paint f82536a = new Paint();

        /* renamed from: b */
        public C37627i m89233b(int topSign) {
            MainPageRecordFragment mainPageRecordFragment;
            int i11;
            if (topSign == 1) {
                mainPageRecordFragment = MainPageRecordFragment.this;
                i11 = C8207R.string.common_stick;
            } else {
                mainPageRecordFragment = MainPageRecordFragment.this;
                i11 = C8207R.string.common_cancel_stick;
            }
            String string = mainPageRecordFragment.getString(i11);
            this.f82536a.setTextSize(C6514d.m23595d(MainPageRecordFragment.this.getContext(), 16.0f));
            return new C37627i(MainPageRecordFragment.this.getContext()).m154664m(Color.parseColor("#C4C9CC")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f82536a.measureText(string)) + C6514d.m23592a(MainPageRecordFragment.this.getContext(), 20.0f))).m154666o(-1);
        }

        public C22381b() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            ResourceLog resourceLogM89477J;
            if (!MainPageRecordFragment.this.f82520l.m89478K(position) || (resourceLogM89477J = MainPageRecordFragment.this.f82520l.m89477J(position)) == null || resourceLogM89477J.getSpeTop() == 1) {
                return;
            }
            if (resourceLogM89477J.getTopSign() == 1 || resourceLogM89477J.getTopSign() == 2) {
                rightMenu.m154641a(m89233b(resourceLogM89477J.getTopSign()));
                rightMenu.m154641a(m89234c());
            }
            if (C22300b.m88749e(resourceLogM89477J)) {
                rightMenu.m154641a(m89235d(C8207R.string.public_delete_record));
            }
        }

        /* renamed from: c */
        public C37627i m89234c() {
            this.f82536a.setTextSize(C6514d.m23595d(MainPageRecordFragment.this.getContext(), 16.0f));
            return new C37627i(MainPageRecordFragment.this.getContext()).m154664m(Color.parseColor("#FF9500")).m154670s("排序").m154672u(-1).m154674w(16).m154677z((int) (((int) this.f82536a.measureText("排序")) + C6514d.m23592a(MainPageRecordFragment.this.getContext(), 20.0f))).m154666o(-1);
        }

        /* renamed from: d */
        public C37627i m89235d(@StringRes int res) {
            String string = MainPageRecordFragment.this.getString(res);
            this.f82536a.setTextSize(C6514d.m23595d(MainPageRecordFragment.this.getContext(), 16.0f));
            return new C37627i(MainPageRecordFragment.this.getContext()).m154664m(Color.parseColor("#FF3B30")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f82536a.measureText(string)) + C6514d.m23592a(MainPageRecordFragment.this.getContext(), 20.0f))).m154666o(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$c */
    public class C22382c implements InterfaceC24063d {
        public C22382c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24063d
        /* renamed from: a */
        public void mo89188a() {
            if (MainPageRecordFragment.this.f82526r.m90198j()) {
                MainPageRecordFragment.this.m89224R9(false, false, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$d */
    public class C22383d implements Observer<Boolean> {
        public C22383d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean stateChange) {
            if (stateChange == Boolean.TRUE && MainPageRecordFragment.this.m88606l9() && MainTabChangeManager.m66106g().m66110d()) {
                MainPageRecordFragment.this.m89227Z9();
                MainPageRecordFragment.this.f82520l.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$e */
    public class C22384e implements Observer<List<ResourceLog>> {
        public C22384e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            if (recordList == null || recordList.isEmpty()) {
                return;
            }
            MainPageRecordFragment.this.m89227Z9();
            MainPageRecordFragment.this.f82520l.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$f */
    public class C22385f implements Observer<List<ResourceLog>> {
        public C22385f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            MainPageRecordFragment.this.f82520l.m89484Q(recordList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$g */
    public class C22386g implements MainPageRecordAdapter.InterfaceC22422d {
        public C22386g() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: b */
        public void mo89240b(ResourceLog resourceLog) {
            MainPageRecordFragment.this.f82526r.m90191G(resourceLog);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: c */
        public void mo89241c(ResourceLog resourceLog) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) resource.getContents();
                Intent intent = new Intent(MainPageRecordFragment.this.getContext(), (Class<?>) ShowNoteActivity.class);
                intent.putExtra("createrId", recommendNote.getCreaterId());
                intent.putExtra("createrPuId", recommendNote.getCreaterPuid());
                intent.putExtra("noteId", recommendNote.getCid());
                intent.putExtra("enterMarkType", 1);
                intent.putExtra("isShowRecommend", true);
                intent.putExtra("canClickTitle", true);
                MainPageRecordFragment.this.startActivity(intent);
                C22476f.m89676a(resource.getCataid(), resource.getKey());
                C35165e.m139674k(resource.getCataid(), resource.getKey(), null);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: f */
        public void mo89244f(View view, ResourceLog resourceLog) {
            if (MainPageRecordFragment.this.f82525q == null) {
                MainPageRecordFragment mainPageRecordFragment = MainPageRecordFragment.this;
                mainPageRecordFragment.f82525q = new ViewOnClickListenerC41964d(mainPageRecordFragment.getContext());
                MainPageRecordFragment.this.f82525q.m169943h(MainPageRecordFragment.this.f82533y);
            }
            MainPageRecordFragment.this.f82525q.m169944i(view, resourceLog);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: a */
        public void mo89239a(ResourceLog resourceLog) {
            ?? r12;
            int iMax;
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                RecommendNote recommendNote = (RecommendNote) resource.getContents();
                if (recommendNote.getIsPraise() != 1) {
                    r12 = 1;
                } else {
                    r12 = 0;
                }
                if (r12 != 0) {
                    iMax = recommendNote.getPraiseCount() + 1;
                } else {
                    iMax = Math.max(recommendNote.getPraiseCount() - 1, 0);
                }
                recommendNote.setPraiseCount(iMax);
                if (r12 != 0) {
                    recommendNote.addS_praisecount(1);
                } else {
                    recommendNote.delS_praisecount(1);
                }
                recommendNote.setIsPraise(r12);
                MainPageRecordFragment.this.f82520l.m89479L(resourceLog);
                MainPageRecordFragment.this.f82526r.m90188D(recommendNote.getCid(), r12).observe(MainPageRecordFragment.this, new EmptyObserver());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: d */
        public void mo89242d(ResourceLog resourceLog) {
            SourceData sourceDataM89673a = C22475e.m89673a(MainPageRecordFragment.this.getContext(), resourceLog.getResource());
            if (sourceDataM89673a != null) {
                C13449m.m51828R(MainPageRecordFragment.this, sourceDataM89673a);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: e */
        public void mo89243e(ResourceLog resourceLog) {
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                MainPageRecordFragment.this.startActivity(TopicBodyFragment.m59468zc(MainPageRecordFragment.this.getContext(), recommendTopic.getCircleId(), recommendTopic.getBbsid(), recommendTopic.getCircleName(), 0L, recommendTopic.getUuid()));
                C22476f.m89676a(resource.getCataid(), resource.getKey());
                C35165e.m139674k(resource.getCataid(), resource.getKey(), recommendTopic.getUuid());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: g */
        public void mo89245g(ResourceLog resourceLog) throws NumberFormatException {
            ?? r12;
            int iMax;
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendTopic) {
                RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                if (recommendTopic.getIsPraise() != 1) {
                    r12 = 1;
                } else {
                    r12 = 0;
                }
                if (r12 != 0) {
                    iMax = recommendTopic.getPraiseCount() + 1;
                } else {
                    iMax = Math.max(recommendTopic.getPraiseCount() - 1, 0);
                }
                recommendTopic.setPraiseCount(iMax);
                if (r12 != 0) {
                    recommendTopic.addS_praisecount(1);
                } else {
                    recommendTopic.delS_praisecount(1);
                }
                recommendTopic.setIsPraise(r12);
                MainPageRecordFragment.this.f82520l.m89479L(resourceLog);
                MainPageRecordFragment.this.f82526r.m90189E(recommendTopic.getUuid(), r12).observe(MainPageRecordFragment.this, new EmptyObserver());
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: h */
        public void mo89246h(ResourceLog resourceLog) {
            Resource resource = resourceLog.getResource();
            if (resource.getContents() instanceof RecommendNote) {
                C37762k.m155295e(MainPageRecordFragment.this, ((RecommendNote) resource.getContents()).getCreaterPuid(), 1);
            } else if (resource.getContents() instanceof RecommendTopic) {
                C37762k.m155295e(MainPageRecordFragment.this, ((RecommendTopic) resource.getContents()).getCreaterPuid(), 1);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22422d
        /* renamed from: i */
        public void mo89247i(ResourceLog resourceLog) {
            SourceData sourceDataM89673a = C22475e.m89673a(MainPageRecordFragment.this.getContext(), resourceLog.getResource());
            if (sourceDataM89673a != null) {
                C13449m.m51828R(MainPageRecordFragment.this, sourceDataM89673a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$h */
    public class C22387h implements ViewOnClickListenerC41964d.a {
        public C22387h() {
        }

        @Override // p1162zn.ViewOnClickListenerC41964d.a
        /* renamed from: v5 */
        public void mo89249v5(ResourceLog resourceLog) {
            MainPageRecordFragment.this.f82520l.m89475H(resourceLog);
        }

        @Override // p1162zn.ViewOnClickListenerC41964d.a
        /* renamed from: c8 */
        public void mo89248c8(ResourceLog resourceLog) {
            Resource resource = resourceLog.getResource();
            Intent intent = new Intent(MainPageRecordFragment.this.getContext(), (Class<?>) GroupReportActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
            bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
            if (Objects.equals(resource.getCataid(), "100000020")) {
                bundle.putString("type", "topic");
                if (resource.getContents() instanceof RecommendTopic) {
                    RecommendTopic recommendTopic = (RecommendTopic) resource.getContents();
                    if (TextUtils.isDigitsOnly(recommendTopic.getId())) {
                        bundle.putLong("sourceId", Long.parseLong(resource.getKey()));
                    }
                    bundle.putString("sourceContent", "{\"bbsid\":" + recommendTopic.getBbsid() + C37850f.f139769d);
                }
            } else {
                bundle.putString("type", "note");
                bundle.putString("sourceIdstr", resource.getKey());
            }
            intent.putExtra("args", bundle);
            MainPageRecordFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$i */
    public class C22388i extends RecyclerView.OnScrollListener {
        public C22388i() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MainPageRecordFragment.this.m89228aa();
            MainPageRecordFragment.this.m89213ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$j */
    public class C22389j implements MainPageRecordAdapter.InterfaceC22421c {
        public C22389j() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: b */
        public void mo89250b() {
            Intent intent = new Intent(MainPageRecordFragment.this.getActivity(), (Class<?>) CreateNewGroupActivity.class);
            intent.putExtra(JoinGroupWithDialogHelper.f46537m, "0");
            MainPageRecordFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: d */
        public void mo89252d() {
            RecentRecordActivity.m90747G5(MainPageRecordFragment.this.getActivity(), 0);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: e */
        public void mo89253e(ResourceLog resourceLog) {
            if (resourceLog != null) {
                MainPageRecordFragment.this.m89222O9(resourceLog);
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: f */
        public void mo89254f() {
            MainPageRecordFragment.this.m89224R9(true, false, false);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: g */
        public void mo89255g() {
            CommonUseRecordActivity.m90419u5(MainPageRecordFragment.this.getActivity());
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: c */
        public void mo89251c(ResourceLog resourceLog) {
            if (C41443n.m167758l(resourceLog.getCataid())) {
                if (C41443n.f150724h.equals(resourceLog.getKey())) {
                    CommonUseRecordActivity.m90419u5(MainPageRecordFragment.this.getActivity());
                } else {
                    RecentRecordActivity.m90747G5(MainPageRecordFragment.this.getActivity(), 0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.MainPageRecordFragment$k */
    public class C22390k implements InterfaceC37622d {
        public C22390k() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            ResourceLog resourceLogM89477J = MainPageRecordFragment.this.f82520l.m89477J(adapterPosition);
            if (resourceLogM89477J == null || resourceLogM89477J.getTopSign() <= 0) {
                return;
            }
            MainRecordManagerActivity.m90435P5(MainPageRecordFragment.this.getActivity());
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m89224R9(false, true, false);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        m89224R9(false, false, true);
    }

    /* renamed from: V9 */
    public static MainPageRecordFragment m89209V9() {
        return new MainPageRecordFragment();
    }

    /* renamed from: W9 */
    private void m89210W9() {
        this.f82526r.m90206r().observe(getViewLifecycleOwner(), this.f82531w);
        this.f82526r.m90207s().observe(getViewLifecycleOwner(), this.f82530v);
        this.f82526r.m90208t().observe(getViewLifecycleOwner(), this.f82528t);
        this.f82522n.m133673c().observe(getViewLifecycleOwner(), this.f82529u);
    }

    /* renamed from: ba */
    private void m89211ba() {
        this.f82517i.m90304M();
        this.f82517i.m131439c(this.f82519k);
        this.f82517i.m131451t(0, false);
        this.f82517i.m131438b(this.f82518j);
        this.f82517i.setLoadMoreView(this.f82518j);
        this.f82517i.setAutoLoadMore(true);
        this.f82518j.m31681c();
        this.f82517i.setLayoutManager(new LinearLayoutManagerCompat(getContext()));
        this.f82517i.setSwipeMenuCreator(this.f82516D);
        this.f82517i.setOnItemClickListener(this);
        this.f82517i.setOnItemMenuClickListener(this);
        this.f82517i.setOnItemLongClickListener(this.f82514B);
        MainPageRecordAdapter mainPageRecordAdapter = new MainPageRecordAdapter();
        this.f82520l = mainPageRecordAdapter;
        mainPageRecordAdapter.m89482O(this.f82513A);
        this.f82520l.m89481N(this.f82532x);
        this.f82517i.setAdapter(this.f82520l);
    }

    /* renamed from: ca */
    private void m89212ca(final C37625g menuBridge, final ResourceLog resourceLog) {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31044y(C8207R.string.string_home_clear_record);
        dialogC8106g.m31026K(C8207R.string.string_home_clear, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.e
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                MainPageRecordFragment.m89216u9(this.f82721a, menuBridge, resourceLog, dialogInterface, i11);
            }
        });
        dialogC8106g.m31021F(C8207R.string.validate_listview_Cancel, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.study.home.mainpage2.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                menuBridge.m154649a();
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m89213ea() {
        try {
            if (this.f82520l.getItemCount() == 0) {
                LoadMoreFooter loadMoreFooter = this.f82518j;
                if (loadMoreFooter != null) {
                    loadMoreFooter.m31681c();
                    return;
                }
                return;
            }
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f82517i.getLayoutManager();
            int itemCount = this.f82517i.getAdapter().getItemCount() - 1;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (itemCount <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
                LoadMoreFooter loadMoreFooter2 = this.f82518j;
                if (loadMoreFooter2 != null) {
                    loadMoreFooter2.m31681c();
                    return;
                }
                return;
            }
            LoadMoreFooter loadMoreFooter3 = this.f82518j;
            if (loadMoreFooter3 != null) {
                loadMoreFooter3.m31683e();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s9 */
    public static /* synthetic */ void m89214s9(MainPageRecordFragment mainPageRecordFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            mainPageRecordFragment.m89206S9();
        } else {
            mainPageRecordFragment.getClass();
        }
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m89218w9(MainPageRecordFragment mainPageRecordFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            mainPageRecordFragment.m89206S9();
        } else {
            mainPageRecordFragment.getClass();
        }
    }

    /* renamed from: P9 */
    public final void m89223P9(boolean start) {
        if (!start) {
            this.f82523o.m89681f();
            return;
        }
        C22476f c22476f = this.f82523o;
        MainPageRecordAdapter mainPageRecordAdapter = this.f82520l;
        c22476f.m89680e(mainPageRecordAdapter.f82690c, mainPageRecordAdapter.f82691d);
    }

    /* renamed from: X9 */
    public final void m89225X9(ResourceLog resourceLog) {
        if (C33960f.m137134j(200L) || resourceLog == null || !C41443n.m167765s(resourceLog)) {
            return;
        }
        C22300b.m88748d().m88758l(getActivity(), this, resourceLog);
        if (resourceLog.getTopSign() != 1 || this.f82526r.m90214z(resourceLog)) {
            return;
        }
        this.f82526r.m90187C(resourceLog).observe(this, new EmptyObserver());
        C20745m.m82080e().m82081c(resourceLog.getResource());
    }

    /* renamed from: Z9 */
    public final void m89227Z9() {
        C32633a value = this.f82526r.m90207s().getValue();
        if (value != null) {
            this.f82519k.m90586f(value.m132629b(), C22462n.m89616a(), value.m132630c() > 24);
        }
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        m89225X9(this.f82520l.m89477J(adapterPosition));
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) {
        ResourceLog resourceLogM89477J = this.f82520l.m89477J(adapterPosition);
        if (resourceLogM89477J != null) {
            m89226Y9(menuBridge, resourceLogM89477J);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: aa */
    public final void m89228aa() {
        boolean zMo90271i;
        if (!(this.f82517i.getLayoutManager() instanceof InterfaceC41961a) || this.f82524p == (zMo90271i = ((InterfaceC41961a) this.f82517i.getLayoutManager()).mo90271i(this.f82526r.m90210v()))) {
            return;
        }
        this.f82524p = zMo90271i ? 1 : 0;
        EventBus.getDefault().post(new C32856b(this.f82524p == 1));
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C22476f c22476f = this.f82523o;
        if (c22476f != null) {
            c22476f.m89681f();
        }
        C22300b.m88747c();
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    @Subscribe
    public void onReceiveRecordRefresh(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        m89206S9();
    }

    @Subscribe
    public void onReceiveSJXUnReadChange(C32577t0 event) {
        this.f82521m.post(new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.l
            @Override // java.lang.Runnable
            public final void run() {
                MainPageRecordFragment.m89192B9(this.f82760a);
            }
        });
    }

    @Subscribe
    public void onReceiveToTopClickEvent(MainToTopClickEvent event) {
        if (event.f82724a == MainToTopClickEvent.From.Record) {
            this.f82517i.scrollToPosition(0);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f82517i = (MainSwipeRecyclerView) view.findViewById(C8207R.id.rv_main_record);
        this.f82519k = new CommonUseGridLayout(getContext());
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f82518j = loadMoreFooter;
        loadMoreFooter.setContentColor(Color.parseColor("#F5F6F8"));
        m89207T9();
    }

    /* renamed from: A9 */
    public static /* synthetic */ void m89191A9(MainPageRecordFragment mainPageRecordFragment, Integer num) {
        mainPageRecordFragment.getClass();
        if (num != null && num.intValue() > 0) {
            C6518a.m23605j(mainPageRecordFragment.getContext(), C8207R.string.string_home_setting_success).m23623s();
            mainPageRecordFragment.m89206S9();
        }
    }

    /* renamed from: B9 */
    public static /* synthetic */ void m89192B9(MainPageRecordFragment mainPageRecordFragment) {
        mainPageRecordFragment.getClass();
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        mainPageRecordFragment.f82526r.m90197i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m89205Q9(ResourceLog resourceLog) {
        int topSign = resourceLog.getTopSign();
        this.f82526r.m90201m(resourceLog).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordFragment.m89214s9(this.f82761a, (Boolean) obj);
            }
        });
        if (topSign > 0) {
            this.f82526r.m90200l(resourceLog).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: S9 */
    private void m89206S9() {
        if (!AccountManager.m97946E().m98012c0()) {
            this.f82526r.m90204p();
        }
    }

    /* renamed from: T9 */
    private void m89207T9() {
        m89208U9();
        m89211ba();
        m89210W9();
    }

    /* renamed from: U9 */
    private void m89208U9() {
        EventBus.getDefault().register(this);
        this.f82517i.addOnScrollListener(this.f82534z);
        this.f82517i.setLoadMoreListener(this);
        this.f82518j.mo31679a(this);
        this.f82519k.setRecordGridCallback(this.f82515C);
        AccountManager.m97946E().m98023m(this, this.f82527s);
        MainTabChangeManager.m66106g().m66109c(this, this);
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m89216u9(final MainPageRecordFragment mainPageRecordFragment, C37625g c37625g, final ResourceLog resourceLog, DialogInterface dialogInterface, int i11) {
        mainPageRecordFragment.getClass();
        c37625g.m154649a();
        mainPageRecordFragment.f82521m.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f82719a.m89205Q9(resourceLog);
            }
        }, 200L);
    }

    /* renamed from: x9 */
    public static /* synthetic */ void m89219x9(MainPageRecordFragment mainPageRecordFragment, DataModel dataModel) {
        mainPageRecordFragment.getClass();
        if (dataModel == null) {
            return;
        }
        boolean z11 = true;
        if (dataModel.getResult() == 1) {
            mainPageRecordFragment.f82520l.m89483P((List) dataModel.getData());
            if (mainPageRecordFragment.f82526r.m90185A() || !mainPageRecordFragment.f82526r.m90213y()) {
                z11 = false;
            }
            mainPageRecordFragment.f82517i.m90303L(false, z11);
            mainPageRecordFragment.f82517i.stopScroll();
        } else {
            mainPageRecordFragment.f82517i.m90302K();
        }
        mainPageRecordFragment.m89213ea();
    }

    /* renamed from: y9 */
    public static /* synthetic */ void m89220y9(MainPageRecordFragment mainPageRecordFragment, C32633a c32633a) {
        mainPageRecordFragment.m89227Z9();
        if (c32633a != null) {
            mainPageRecordFragment.f82522n.m133674d(mainPageRecordFragment.getContext(), c32633a.m132628a());
        }
    }

    /* renamed from: O9 */
    public final void m89222O9(ResourceLog record) {
        MobclickAgent.onEvent(C8104e.m30969l().m30979m(), "home_top");
        this.f82526r.m90196h(record).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordFragment.m89191A9(this.f82757a, (Integer) obj);
            }
        });
        this.f82526r.m90195g(record).observe(this, new EmptyObserver());
    }

    @Override // com.chaoxing.mobile.main.p235ui.MainTabChangeManager.InterfaceC17060a
    /* renamed from: R8 */
    public void mo66115R8(String tabId) {
        boolean z11;
        if (m88606l9() && MainTabChangeManager.m66107h(tabId)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            m89206S9();
        }
        m89223P9(z11);
    }

    /* renamed from: R9 */
    public final void m89224R9(boolean isChange, boolean isLoadMore, boolean isFirstLoad) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        this.f82526r.m90203o(isChange, isLoadMore, isFirstLoad).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainPageRecordFragment.m89219x9(this.f82728a, (DataModel) obj);
            }
        });
    }

    /* renamed from: Y9 */
    public final void m89226Y9(C37625g menuBridge, final ResourceLog resourceLog) {
        if (resourceLog.getTopSign() == 0) {
            m89212ca(menuBridge, resourceLog);
            return;
        }
        if (menuBridge.m154651c() == 0) {
            menuBridge.m154649a();
            this.f82521m.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.study.home.mainpage2.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f82726a.m89229da(resourceLog);
                }
            }, 200L);
        } else if (menuBridge.m154651c() == 1) {
            menuBridge.m154649a();
            MainRecordManagerActivity.m90435P5(getActivity());
        } else {
            m89212ca(menuBridge, resourceLog);
        }
    }

    /* renamed from: da */
    public final void m89229da(ResourceLog resourceLog) {
        int i11 = 2;
        if (resourceLog.getTopSign() != 1) {
            if (resourceLog.getTopSign() == 2) {
                i11 = 1;
            } else {
                i11 = 0;
            }
        }
        if (i11 > 0) {
            this.f82526r.m90193I(resourceLog, i11).observe(this, new Observer() { // from class: com.chaoxing.mobile.study.home.mainpage2.k
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    MainPageRecordFragment.m89218w9(this.f82759a, (Boolean) obj);
                }
            });
            this.f82526r.m90192H(resourceLog, i11).observe(this, new EmptyObserver());
        }
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: o9 */
    public void mo88608o9(boolean isVisible) {
        m89223P9(isVisible);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f82526r = (MainPageRecordViewModel) new ViewModelProvider(this).get(MainPageRecordViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_record, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe
    public void onReceiveRightFuncEvent(C32855a event) {
        if (C32855a.m133670d(event)) {
            this.f82520l.m89484Q(this.f82526r.m90194J());
            m89227Z9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m89206S9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: q9 */
    public void mo88610q9() {
        m89206S9();
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: n9 */
    public void mo88607n9() {
    }
}
