package com.chaoxing.mobile.study.home.mainpage2.weilaitong;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.p253ui.C22300b;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage.view.HomePageFloatButton;
import com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveView;
import com.chaoxing.mobile.study.home.mainpage2.active.bean.MainActiveTab;
import com.chaoxing.mobile.study.home.mainpage2.active.viewmodel.MainPageActiveViewModel;
import com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter;
import com.chaoxing.mobile.study.home.mainpage2.event.MainToTopClickEvent;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.EmptyObserver;
import com.chaoxing.mobile.study.home.mainpage2.viewmodel.MainPageRecordViewModel;
import com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment;
import com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureTongHeader;
import com.chaoxing.mobile.study.home.mainpage2.widget.LinearLayoutManagerCompat;
import com.chaoxing.mobile.study.home.mainpage2.widget.nested.NestedParentRecyclerView;
import com.chaoxing.mobile.study.home.record.CommonUseRecordActivity;
import com.chaoxing.mobile.study.home.record.MainRecordManagerActivity;
import com.chaoxing.mobile.study.record.p255ui.RecentRecordActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import ie.C33960f;
import java.util.List;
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
import p1128yn.C41678i;
import p1128yn.C41679j;
import p926rm.C39588a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class FutureMainPageFragment extends MainPageBaseFragment implements InterfaceC37621c, InterfaceC37623e {

    /* renamed from: i */
    public NestedParentRecyclerView f83288i;

    /* renamed from: j */
    public MainPageRecordAdapter f83289j;

    /* renamed from: k */
    public LinearLayoutManagerCompat f83290k;

    /* renamed from: l */
    public FutureTongHeader f83291l;

    /* renamed from: m */
    public MainPageActiveView f83292m;

    /* renamed from: n */
    public HomePageFloatButton f83293n;

    /* renamed from: o */
    public MainPageRecordViewModel f83294o;

    /* renamed from: p */
    public MainPageActiveViewModel f83295p;

    /* renamed from: r */
    public int f83297r;

    /* renamed from: q */
    public Handler f83296q = new Handler(Looper.getMainLooper());

    /* renamed from: s */
    public final View.OnClickListener f83298s = new ViewOnClickListenerC22562a();

    /* renamed from: t */
    public final FutureTongHeader.InterfaceC22571a f83299t = new C22563b();

    /* renamed from: u */
    public final Observer<List<ResourceLog>> f83300u = new C22564c();

    /* renamed from: v */
    public final Observer<List<MainActiveTab>> f83301v = new C22565d();

    /* renamed from: w */
    public final RecyclerView.OnScrollListener f83302w = new C22566e();

    /* renamed from: x */
    public final MainPageActiveView.InterfaceC22404a f83303x = new C22567f();

    /* renamed from: y */
    public final MainPageRecordAdapter.InterfaceC22421c f83304y = new C22568g();

    /* renamed from: z */
    public final InterfaceC37622d f83305z = new C22569h();

    /* renamed from: A */
    public final InterfaceC37626h f83287A = new C22570i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C22561a();
        public String inviteCode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$Params$a */
        public class C22561a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        private Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.inviteCode = in2.readString();
        }

        public static Params create(String inviteCode) {
            Params params = new Params();
            params.inviteCode = inviteCode;
            return params;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.inviteCode);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$a */
    public class ViewOnClickListenerC22562a implements View.OnClickListener {
        public ViewOnClickListenerC22562a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FutureMainPageFragment.this.f83288i.scrollToPosition(0);
            EventBus.getDefault().post(new MainToTopClickEvent(MainToTopClickEvent.From.Future));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$b */
    public class C22563b implements FutureTongHeader.InterfaceC22571a {
        public C22563b() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureTongHeader.InterfaceC22571a
        /* renamed from: a */
        public void mo90261a(C41678i func) {
            C41679j.m168842i(FutureMainPageFragment.this.getActivity(), func);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$c */
    public class C22564c implements Observer<List<ResourceLog>> {
        public C22564c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<ResourceLog> recordList) {
            FutureMainPageFragment.this.f83289j.m89484Q(recordList);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$d */
    public class C22565d implements Observer<List<MainActiveTab>> {
        public C22565d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable List<MainActiveTab> mainActiveTabs) {
            if (FutureMainPageFragment.this.f83292m != null) {
                FutureMainPageFragment.this.f83292m.setData(mainActiveTabs);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$e */
    public class C22566e extends RecyclerView.OnScrollListener {
        public C22566e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            FutureMainPageFragment.this.m90245R9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$f */
    public class C22567f implements MainPageActiveView.InterfaceC22404a {
        public C22567f() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.active.MainPageActiveView.InterfaceC22404a
        /* renamed from: a */
        public void mo89311a() {
            FutureMainPageFragment.this.m90256K9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$g */
    public class C22568g implements MainPageRecordAdapter.InterfaceC22421c {
        public C22568g() {
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: b */
        public void mo89250b() {
            Intent intent = new Intent(FutureMainPageFragment.this.getActivity(), (Class<?>) CreateNewGroupActivity.class);
            intent.putExtra(JoinGroupWithDialogHelper.f46537m, "0");
            FutureMainPageFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: d */
        public void mo89252d() {
            RecentRecordActivity.m90747G5(FutureMainPageFragment.this.getActivity(), 0);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: e */
        public void mo89253e(ResourceLog resourceLog) {
            FutureMainPageFragment.this.m90239I9(resourceLog);
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: f */
        public void mo89254f() {
            if (FutureMainPageFragment.this.f83295p.m89432x()) {
                FutureMainPageFragment.this.m90257O9();
            } else if (FutureMainPageFragment.this.f83295p.m89431w()) {
                FutureMainPageFragment.this.m90256K9();
            }
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: g */
        public void mo89255g() {
            CommonUseRecordActivity.m90419u5(FutureMainPageFragment.this.getActivity());
        }

        @Override // com.chaoxing.mobile.study.home.mainpage2.adapter.MainPageRecordAdapter.InterfaceC22421c
        /* renamed from: c */
        public void mo89251c(ResourceLog resourceLog) {
            if (C41443n.m167758l(resourceLog.getCataid())) {
                if (C41443n.f150724h.equals(resourceLog.getKey())) {
                    CommonUseRecordActivity.m90419u5(FutureMainPageFragment.this.getActivity());
                } else {
                    RecentRecordActivity.m90747G5(FutureMainPageFragment.this.getActivity(), 0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$h */
    public class C22569h implements InterfaceC37622d {
        public C22569h() {
        }

        @Override // m30.InterfaceC37622d
        /* renamed from: m */
        public void mo23858m(View view, int adapterPosition) {
            ResourceLog resourceLogM89477J = FutureMainPageFragment.this.f83289j.m89477J(adapterPosition);
            if (resourceLogM89477J == null || resourceLogM89477J.getTopSign() <= 0) {
                return;
            }
            MainRecordManagerActivity.m90435P5(FutureMainPageFragment.this.getActivity());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.weilaitong.FutureMainPageFragment$i */
    public class C22570i implements InterfaceC37626h {

        /* renamed from: a */
        public Paint f83314a = new Paint();

        /* renamed from: b */
        public C37627i m90264b(int topSign) {
            FutureMainPageFragment futureMainPageFragment;
            int i11;
            if (topSign == 1) {
                futureMainPageFragment = FutureMainPageFragment.this;
                i11 = C8207R.string.common_stick;
            } else {
                futureMainPageFragment = FutureMainPageFragment.this;
                i11 = C8207R.string.common_cancel_stick;
            }
            String string = futureMainPageFragment.getString(i11);
            this.f83314a.setTextSize(C6514d.m23595d(FutureMainPageFragment.this.getContext(), 16.0f));
            return new C37627i(FutureMainPageFragment.this.getContext()).m154664m(Color.parseColor("#C4C9CC")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83314a.measureText(string)) + C6514d.m23592a(FutureMainPageFragment.this.getContext(), 20.0f))).m154666o(-1);
        }

        public C22570i() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            if (FutureMainPageFragment.this.f83289j.m89478K(position)) {
                ResourceLog resourceLogM89477J = FutureMainPageFragment.this.f83289j.m89477J(position);
                if (resourceLogM89477J.getSpeTop() == 1) {
                    return;
                }
                if (resourceLogM89477J.getTopSign() == 1 || resourceLogM89477J.getTopSign() == 2) {
                    rightMenu.m154641a(m90264b(resourceLogM89477J.getTopSign()));
                    rightMenu.m154641a(m90265c());
                }
                if (C22300b.m88749e(resourceLogM89477J)) {
                    rightMenu.m154641a(m90266d(C8207R.string.public_delete_record));
                }
            }
        }

        /* renamed from: c */
        public C37627i m90265c() {
            String string = FutureMainPageFragment.this.getString(C25727R.string.sort);
            this.f83314a.setTextSize(C6514d.m23595d(FutureMainPageFragment.this.getContext(), 16.0f));
            return new C37627i(FutureMainPageFragment.this.getContext()).m154664m(Color.parseColor("#FF9500")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83314a.measureText(string)) + C6514d.m23592a(FutureMainPageFragment.this.getContext(), 20.0f))).m154666o(-1);
        }

        /* renamed from: d */
        public C37627i m90266d(@StringRes int res) {
            String string = FutureMainPageFragment.this.getString(res);
            this.f83314a.setTextSize(C6514d.m23595d(FutureMainPageFragment.this.getContext(), 16.0f));
            return new C37627i(FutureMainPageFragment.this.getContext()).m154664m(Color.parseColor("#FF3B30")).m154670s(string).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f83314a.measureText(string)) + C6514d.m23592a(FutureMainPageFragment.this.getContext(), 20.0f))).m154666o(-1);
        }
    }

    /* renamed from: M9 */
    public static FutureMainPageFragment m90242M9(Params params) {
        FutureMainPageFragment futureMainPageFragment = new FutureMainPageFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("params", params);
        futureMainPageFragment.setArguments(bundle);
        return futureMainPageFragment;
    }

    /* renamed from: N9 */
    private void m90243N9() {
        this.f83294o.m90206r().observe(getViewLifecycleOwner(), this.f83300u);
        this.f83295p.m89424p().observe(getViewLifecycleOwner(), this.f83301v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m90245R9() {
        if (this.f83290k.mo90271i(this.f83294o.m90210v())) {
            if (this.f83297r == 0) {
                this.f83297r = 1;
                this.f83293n.setVisibility(0);
                return;
            }
            return;
        }
        if (this.f83297r == 1) {
            this.f83297r = 0;
            this.f83293n.setVisibility(8);
        }
    }

    /* renamed from: S9 */
    private void m90246S9() {
        FutureTongHeader futureTongHeader = new FutureTongHeader(getContext());
        this.f83291l = futureTongHeader;
        futureTongHeader.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        this.f83291l.setOnFuncClickListener(this.f83299t);
        this.f83288i.m131439c(this.f83291l);
        this.f83291l.setVisibility(8);
        MainPageActiveView mainPageActiveView = new MainPageActiveView(getContext());
        this.f83292m = mainPageActiveView;
        mainPageActiveView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f83292m.setFragmentManager(getChildFragmentManager());
        this.f83292m.setActiveViewCallback(this.f83303x);
        this.f83288i.m131438b(this.f83292m);
        LinearLayoutManagerCompat linearLayoutManagerCompat = new LinearLayoutManagerCompat(getActivity(), 1, false);
        this.f83290k = linearLayoutManagerCompat;
        this.f83288i.setLayoutManager(linearLayoutManagerCompat);
        this.f83288i.m90304M();
        this.f83288i.setAutoLoadMore(true);
        this.f83288i.setSwipeMenuCreator(this.f83287A);
        this.f83288i.setOnItemClickListener(this);
        this.f83288i.setOnItemMenuClickListener(this);
        this.f83288i.setOnItemLongClickListener(this.f83305z);
        MainPageRecordAdapter mainPageRecordAdapter = new MainPageRecordAdapter();
        this.f83289j = mainPageRecordAdapter;
        mainPageRecordAdapter.m89482O(this.f83304y);
        this.f83288i.setAdapter(this.f83289j);
    }

    /* renamed from: T9 */
    private void m90247T9(final C37625g menuBridge, final ResourceLog resourceLog) {
        DialogC8106g dialogC8106g = new DialogC8106g(getContext());
        dialogC8106g.m31044y(C8207R.string.string_home_clear_record);
        dialogC8106g.m31026K(C8207R.string.string_home_clear, new DialogInterface.OnClickListener() { // from class: yn.b
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                FutureMainPageFragment.m90250u9(this.f151257a, menuBridge, resourceLog, dialogInterface, i11);
            }
        });
        dialogC8106g.m31021F(C8207R.string.validate_listview_Cancel, new DialogInterface.OnClickListener() { // from class: yn.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                menuBridge.m154649a();
            }
        });
        dialogC8106g.setCancelable(false);
        dialogC8106g.show();
    }

    /* renamed from: t9 */
    public static /* synthetic */ void m90249t9(FutureMainPageFragment futureMainPageFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            futureMainPageFragment.m90241L9();
        } else {
            futureMainPageFragment.getClass();
        }
    }

    /* renamed from: w9 */
    public static /* synthetic */ void m90252w9(FutureMainPageFragment futureMainPageFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            futureMainPageFragment.m90241L9();
        } else {
            futureMainPageFragment.getClass();
        }
    }

    /* renamed from: O9 */
    public final void m90257O9() {
        MainPageActiveView mainPageActiveView = this.f83292m;
        if (mainPageActiveView != null) {
            mainPageActiveView.m89310f();
        }
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int adapterPosition) {
        ResourceLog resourceLogM89477J;
        if (C33960f.m137134j(200L) || (resourceLogM89477J = this.f83289j.m89477J(adapterPosition)) == null || !C41443n.m167765s(resourceLogM89477J)) {
            return;
        }
        C22300b.m88748d().m88758l(getActivity(), this, resourceLogM89477J);
    }

    @Override // m30.InterfaceC37623e
    /* renamed from: a7 */
    public void mo23861a7(C37625g menuBridge, int adapterPosition) {
        final ResourceLog resourceLogM89477J = this.f83289j.m89477J(adapterPosition);
        if (resourceLogM89477J != null) {
            if (resourceLogM89477J.getTopSign() == 0) {
                m90247T9(menuBridge, resourceLogM89477J);
                return;
            }
            if (menuBridge.m154651c() == 0) {
                menuBridge.m154649a();
                this.f83296q.postDelayed(new Runnable() { // from class: yn.f
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f151263a.m90244P9(resourceLogM89477J);
                    }
                }, 200L);
            } else if (menuBridge.m154651c() != 1) {
                m90247T9(menuBridge, resourceLogM89477J);
            } else {
                menuBridge.m154649a();
                MainRecordManagerActivity.m90435P5(getActivity());
            }
        }
    }

    @Subscribe
    public void onReceiveRecordRefresh(C39588a event) {
        if (event == null || !event.f143648a) {
            return;
        }
        m90241L9();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        NestedParentRecyclerView nestedParentRecyclerView = (NestedParentRecyclerView) view.findViewById(C8207R.id.rv_main_record);
        this.f83288i = nestedParentRecyclerView;
        nestedParentRecyclerView.addOnScrollListener(this.f83302w);
        HomePageFloatButton homePageFloatButton = (HomePageFloatButton) view.findViewById(C8207R.id.iv_to_top);
        this.f83293n = homePageFloatButton;
        homePageFloatButton.setOnClickListener(this.f83298s);
        EventBus.getDefault().register(this);
        m90246S9();
        m90243N9();
        m90258Q9();
        m90256K9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m90239I9(ResourceLog record) {
        MobclickAgent.onEvent(C8104e.m30969l().m30979m(), "home_top");
        this.f83294o.m90196h(record).observe(this, new Observer() { // from class: yn.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FutureMainPageFragment.m90251v9(this.f151261a, (Integer) obj);
            }
        });
        this.f83294o.m90195g(record).observe(this, new EmptyObserver());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m90240J9(ResourceLog resourceLog) {
        int topSign = resourceLog.getTopSign();
        this.f83294o.m90201m(resourceLog).observe(this, new Observer() { // from class: yn.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FutureMainPageFragment.m90252w9(this.f151262a, (Boolean) obj);
            }
        });
        if (topSign > 0) {
            this.f83294o.m90200l(resourceLog).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: L9 */
    private void m90241L9() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        this.f83296q.postDelayed(new Runnable() { // from class: yn.g
            @Override // java.lang.Runnable
            public final void run() {
                FutureMainPageFragment.m90255z9(this.f151265a);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m90244P9(ResourceLog resourceLog) {
        int i11 = 2;
        if (resourceLog.getTopSign() != 1) {
            if (resourceLog.getTopSign() == 2) {
                i11 = 1;
            } else {
                i11 = 0;
            }
        }
        if (i11 > 0) {
            this.f83294o.m90193I(resourceLog, i11).observe(this, new Observer() { // from class: yn.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    FutureMainPageFragment.m90249t9(this.f151266a, (Boolean) obj);
                }
            });
            this.f83294o.m90192H(resourceLog, i11).observe(this, new EmptyObserver());
        }
    }

    /* renamed from: u9 */
    public static /* synthetic */ void m90250u9(final FutureMainPageFragment futureMainPageFragment, C37625g c37625g, final ResourceLog resourceLog, DialogInterface dialogInterface, int i11) {
        futureMainPageFragment.getClass();
        c37625g.m154649a();
        futureMainPageFragment.f83296q.postDelayed(new Runnable() { // from class: yn.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f151255a.m90240J9(resourceLog);
            }
        }, 200L);
    }

    /* renamed from: v9 */
    public static /* synthetic */ void m90251v9(FutureMainPageFragment futureMainPageFragment, Integer num) {
        futureMainPageFragment.getClass();
        if (num != null && num.intValue() > 0) {
            C6518a.m23605j(futureMainPageFragment.getContext(), C8207R.string.string_home_setting_success).m23623s();
            futureMainPageFragment.m90241L9();
        }
    }

    /* renamed from: z9 */
    public static /* synthetic */ void m90255z9(FutureMainPageFragment futureMainPageFragment) {
        if (futureMainPageFragment.isAdded()) {
            futureMainPageFragment.f83294o.m90205q();
        }
    }

    /* renamed from: K9 */
    public final void m90256K9() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        this.f83295p.m89425q("100000013");
    }

    /* renamed from: Q9 */
    public final void m90258Q9() {
        Params params;
        if (getArguments() != null && (params = (Params) getArguments().getParcelable("params")) != null) {
            this.f83291l.setData(C41679j.m168834a(params.inviteCode));
            this.f83291l.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f83294o = (MainPageRecordViewModel) new ViewModelProvider(this).get(MainPageRecordViewModel.class);
        this.f83295p = (MainPageActiveViewModel) new ViewModelProvider(this).get(MainPageActiveViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_page_record_future, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        C22300b.m88747c();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m90241L9();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
