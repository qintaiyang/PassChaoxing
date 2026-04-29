package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.GroupListAdapter;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.viewmodel.HomeGroupViewModel;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.resource.home.C21220a;
import com.chaoxing.mobile.resource.home.GroupHeader;
import com.chaoxing.mobile.resource.home.NewHomeSearchActivity;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.widget.ExtListView;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeBackLayout;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.C35164d;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p047bk.C2986a;
import p1017vh.C40745h;
import p1119yd.C41628a;
import p816oj.C38153c;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class HomeGroupFragment extends BaseFragment {

    /* renamed from: O */
    public static final int f47384O = 26386;

    /* renamed from: P */
    public static final int f47385P = 26387;

    /* renamed from: Q */
    public static final int f47386Q = 26388;

    /* renamed from: R */
    public static final int f47387R = 26389;

    /* renamed from: S */
    public static final int f47388S = 0;

    /* renamed from: T */
    public static final String f47389T = "backEnable";

    /* renamed from: U */
    public static final String f47390U = "toolbarEnable";

    /* renamed from: V */
    public static final String f47391V = "searchbarEnable";

    /* renamed from: W */
    public static final String f47392W = "groupMarketEnable";

    /* renamed from: A */
    public boolean f47393A;

    /* renamed from: B */
    public HomeGroupViewModel f47394B;

    /* renamed from: D */
    public Group f47396D;

    /* renamed from: L */
    public boolean f47404L;

    /* renamed from: e */
    public View f47407e;

    /* renamed from: f */
    public ActionView f47408f;

    /* renamed from: g */
    public AppCompatTextView f47409g;

    /* renamed from: h */
    public ActionView f47410h;

    /* renamed from: i */
    public SwipeListView f47411i;

    /* renamed from: j */
    public NoDataTipView f47412j;

    /* renamed from: k */
    public SearchBar f47413k;

    /* renamed from: l */
    public GroupHeader f47414l;

    /* renamed from: m */
    public GroupHeader f47415m;

    /* renamed from: n */
    public View f47416n;

    /* renamed from: o */
    public View f47417o;

    /* renamed from: p */
    public View f47418p;

    /* renamed from: q */
    public GroupListAdapter f47419q;

    /* renamed from: t */
    public ListFooter f47422t;

    /* renamed from: v */
    public AbstractC14121r f47424v;

    /* renamed from: w */
    public int f47425w;

    /* renamed from: x */
    public boolean f47426x;

    /* renamed from: y */
    public boolean f47427y;

    /* renamed from: z */
    public boolean f47428z;

    /* renamed from: r */
    public List<Group> f47420r = new ArrayList();

    /* renamed from: s */
    public List<Group> f47421s = new ArrayList();

    /* renamed from: u */
    public int f47423u = 0;

    /* renamed from: C */
    public int f47395C = -1;

    /* renamed from: E */
    public CToolbar.InterfaceC8173c f47397E = new C13849s();

    /* renamed from: F */
    public ExtListView.InterfaceC23381d f47398F = new C13850t();

    /* renamed from: G */
    public View.OnClickListener f47399G = new ViewOnClickListenerC13851u();

    /* renamed from: H */
    public AdapterView.OnItemClickListener f47400H = new C13853w();

    /* renamed from: I */
    public AdapterView.OnItemLongClickListener f47401I = new C13854x();

    /* renamed from: J */
    public GroupListAdapter.InterfaceC13738b0 f47402J = new C13835e();

    /* renamed from: K */
    public GroupListAdapter.InterfaceC13740c0 f47403K = new C13836f();

    /* renamed from: M */
    public GroupManager.InterfaceC13816o f47405M = new C13845o();

    /* renamed from: N */
    public InterfaceC24057a f47406N = new C13846p();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$a */
    public class C13831a implements InterfaceC24110v {

        /* renamed from: a */
        public final /* synthetic */ int f47429a;

        public C13831a(final int val$topSign) {
            this.f47429a = val$topSign;
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Group groupM53121P = GroupManager.m53092I(HomeGroupFragment.this.getActivity()).m53121P();
            GroupId groupId = new GroupId();
            groupId.setId(groupM53121P.getId());
            groupId.setBbsId(groupM53121P.getBbsid());
            groupId.setIsFolder(groupM53121P.getIsFolder());
            groupId.setFolderId(groupM53121P.getFolderId());
            C14122s.m54260b(HomeGroupFragment.this.getActivity(), groupId, this.f47429a, HomeGroupFragment.f47384O, HomeGroupFragment.this.f47395C, HomeGroupFragment.this.f47396D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$b */
    public class C13832b implements InterfaceC24110v {
        public C13832b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            HomeGroupFragment.this.startActivityForResult(GroupFolderEditorActivity.m52717j5(HomeGroupFragment.this.getActivity(), null), HomeGroupFragment.f47385P);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$c */
    public class C13833c implements InterfaceC24110v {
        public C13833c() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(HomeGroupFragment.this.getActivity(), (Class<?>) CreateNewGroupActivity.class);
            intent.putExtra(JoinGroupWithDialogHelper.f46537m, "0");
            HomeGroupFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$d */
    public class C13834d implements InterfaceC24110v {
        public C13834d() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            Intent intent = new Intent(HomeGroupFragment.this.getActivity(), (Class<?>) CreateCourseActivity.class);
            intent.putExtra("mode", 30721);
            HomeGroupFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$e */
    public class C13835e implements GroupListAdapter.InterfaceC13738b0 {
        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: T1 */
        public void mo52782T1(Group folder) {
            C35164d.m139654d(6);
            HomeGroupFragment.this.m53256Ha(folder);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: p8 */
        public void mo52785p8(Group group) {
            C35164d.m139654d(7);
            HomeGroupFragment.this.m53268Oa(group);
        }

        public C13835e() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: D0 */
        public void mo52779D0(Group folder) {
            HomeGroupFragment.this.f47411i.m107220N();
            Intent intent = new Intent(HomeGroupFragment.this.getActivity(), (Class<?>) GroupFolderEditorActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("option", "edit");
            bundle.putParcelable("folder", folder);
            intent.putExtra("args", bundle);
            HomeGroupFragment.this.startActivityForResult(intent, HomeGroupFragment.f47387R);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: J0 */
        public void mo52780J0(Group group) {
            HomeGroupFragment.this.f47411i.m107220N();
            HomeGroupFragment.this.m53303ta(group);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: L6 */
        public void mo52781L6(Group group) {
            C35164d.m139654d(8);
            HomeGroupFragment.this.m53284ea(group);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: a0 */
        public void mo52784a0(Group group) {
            HomeGroupFragment.this.m53311y(group);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: u1 */
        public void mo52786u1(Group group) {
            C35164d.m139654d(10);
            HomeGroupFragment.this.m53261Ka(group);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: W1 */
        public void mo52783W1(Group group) {
            if (group.getIsFolder() == 1 && group.getTop() == 0) {
                C35164d.m139654d(2);
            } else {
                C35164d.m139654d(3);
            }
            HomeGroupFragment.this.m53266Na(group);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
        /* renamed from: C1 */
        public void mo52778C1(Group parent) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$f */
    public class C13836f implements GroupListAdapter.InterfaceC13740c0 {
        public C13836f() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13740c0
        /* renamed from: a */
        public void mo52787a() {
            HomeGroupFragment.this.m53326sa();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13740c0
        public boolean isLoading() {
            return HomeGroupFragment.this.f47404L;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$g */
    public class DialogInterfaceOnClickListenerC13837g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f47436a;

        public DialogInterfaceOnClickListenerC13837g(final CustomerDialog val$cd) {
            this.f47436a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f47436a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$h */
    public class DialogInterfaceOnClickListenerC13838h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47438a;

        public DialogInterfaceOnClickListenerC13838h(final Group val$group) {
            this.f47438a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            HomeGroupFragment.this.m53250Da(this.f47438a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$i */
    public class C13839i implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            HomeGroupFragment.this.notifyDataSetChanged();
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(HomeGroupFragment.this.getActivity(), msg).m23623s();
        }

        public C13839i() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(HomeGroupFragment.this.getActivity(), failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$j */
    public class DialogInterfaceOnClickListenerC13840j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13840j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            HomeGroupFragment.this.f47411i.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$k */
    public class C13841k implements SwipeBackLayout.InterfaceC26159c {
        public C13841k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            HomeGroupFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$l */
    public class DialogInterfaceOnClickListenerC13842l implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13842l() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            HomeGroupFragment.this.f47411i.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$m */
    public class DialogInterfaceOnClickListenerC13843m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47444a;

        public DialogInterfaceOnClickListenerC13843m(final Group val$folder) {
            this.f47444a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            HomeGroupFragment.this.f47411i.m107220N();
            HomeGroupFragment.this.m53285ga(this.f47444a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$n */
    public class C13844n implements Observer<C32518b<Data2<Group>>> {
        public C13844n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data2<Group>> response) {
            HomeGroupFragment.this.f47404L = response.m132375f();
            if (response.m132376g()) {
                HomeGroupFragment.this.m53323pa(response.f125855c);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$o */
    public class C13845o implements GroupManager.InterfaceC13816o {
        public C13845o() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13816o
        /* renamed from: y7 */
        public void mo53082y7(boolean refreshDynamic) {
            HomeGroupFragment.this.m53316Ea();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$p */
    public class C13846p extends C24062c0 {
        public C13846p() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            GroupManager.m53092I(HomeGroupFragment.this.getActivity()).m53128Y(HomeGroupFragment.this.getActivity(), GroupManager.LoadMode.LOAD);
            HomeGroupFragment.this.m53326sa();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            GroupManager.m53092I(HomeGroupFragment.this.getActivity()).m53148p();
            HomeGroupFragment.this.f47421s.clear();
            HomeGroupFragment.this.f47394B.m61620b(HomeGroupFragment.this);
            HomeGroupFragment.this.f47404L = false;
            HomeGroupFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$q */
    public class C13847q implements GroupManager.InterfaceC13817p {
        public C13847q() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setName(edge.getName());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$r */
    public class ViewOnClickListenerC13848r implements View.OnClickListener {
        public ViewOnClickListenerC13848r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeGroupFragment.this.m53324q9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$s */
    public class C13849s implements CToolbar.InterfaceC8173c {
        public C13849s() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == HomeGroupFragment.this.f47408f) {
                HomeGroupFragment.this.getActivity().onBackPressed();
            } else if (view == HomeGroupFragment.this.f47410h) {
                HomeGroupFragment.this.m53248Ca();
            } else if (view == HomeGroupFragment.this.f47409g) {
                HomeGroupFragment.this.m53324q9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$t */
    public class C13850t implements ExtListView.InterfaceC23381d {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
        }

        public C13850t() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (HomeGroupFragment.this.f47422t.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    HomeGroupFragment.this.f47422t.setLoadEnable(false);
                } else {
                    HomeGroupFragment.this.f47422t.setLoadEnable(true);
                    HomeGroupFragment.this.f47422t.m107019e();
                }
            }
        }

        @Override // com.chaoxing.mobile.widget.ExtListView.InterfaceC23381d
        /* renamed from: i2 */
        public void mo53330i2(View view) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$u */
    public class ViewOnClickListenerC13851u implements View.OnClickListener {
        public ViewOnClickListenerC13851u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.reload) {
                GroupManager.m53092I(HomeGroupFragment.this.getActivity()).m53128Y(HomeGroupFragment.this.getActivity(), GroupManager.LoadMode.LOAD);
            } else if (v11.equals(HomeGroupFragment.this.f47413k)) {
                HomeGroupFragment.this.startActivity(new Intent(HomeGroupFragment.this.getActivity(), (Class<?>) NewHomeSearchActivity.class));
            } else if (v11.equals(HomeGroupFragment.this.f47414l)) {
                HomeGroupFragment.this.m53315Ba();
            } else if (v11.equals(HomeGroupFragment.this.f47415m)) {
                HomeGroupFragment.this.m53245Aa();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$v */
    public class RunnableC13852v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13852v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            HomeGroupFragment.this.f47411i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$w */
    public class C13853w implements AdapterView.OnItemClickListener {
        public C13853w() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C35164d.m139654d(0);
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof Group) {
                Group group = (Group) itemAtPosition;
                if (group.getIsFolder() == 0) {
                    HomeGroupFragment.this.m53314za(group);
                } else if (group.getIsFolder() == 1) {
                    C14125v.m54298m(HomeGroupFragment.this.getActivity(), group);
                } else if (group.getIsFolder() == -65409) {
                    HomeGroupFragment.this.m53314za(group);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$x */
    public class C13854x implements AdapterView.OnItemLongClickListener {
        public C13854x() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof Group) {
                Group group = (Group) itemAtPosition;
                if (group.getIsFolder() == 0 || group.getIsFolder() == 1) {
                    HomeGroupFragment homeGroupFragment = HomeGroupFragment.this;
                    homeGroupFragment.f47395C = position - homeGroupFragment.f47411i.getHeaderViewsCount();
                    HomeGroupFragment.this.f47396D = group;
                    HomeGroupFragment.this.m53321ha(1);
                    return true;
                }
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$y */
    public class C13855y implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f47456a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$y$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                HomeGroupFragment homeGroupFragment = HomeGroupFragment.this;
                homeGroupFragment.m53319Ma(homeGroupFragment.getActivity(), 0);
            }
        }

        public C13855y(final C26167c val$pwMenu) {
            this.f47456a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            if (!CommonUtils.isFastClick()) {
                this.f47456a.m107252f();
                if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.to_scan))) {
                    HomeGroupFragment.this.m53317Ga();
                    return;
                }
                if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.inviteCode_title))) {
                    AccountManager.m97946E().m98008Y0(HomeGroupFragment.this, new a());
                    return;
                }
                if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.menu_group_list_new_folder))) {
                    HomeGroupFragment.this.m53320fa();
                    return;
                }
                if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.menu_group_list_edit))) {
                    HomeGroupFragment.this.m53321ha(1);
                    return;
                }
                if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.menu_group_list_new_group))) {
                    HomeGroupFragment.this.m53327ua();
                } else if (C26117w.m106852d(item, HomeGroupFragment.this.getString(C8207R.string.create_course))) {
                    HomeGroupFragment.this.m53310xa();
                } else if (TextUtils.equals(item, HomeGroupFragment.this.getString(C8207R.string.menu_group_list_join))) {
                    HomeGroupFragment.this.m53245Aa();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$z */
    public class C13856z extends AbstractC14121r {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.HomeGroupFragment$z$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ GroupManager.LoadMode f47460a;

            public a(final GroupManager.LoadMode val$mode) {
                this.f47460a = val$mode;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                GroupManager.m53092I(HomeGroupFragment.this.getActivity()).m53128Y(HomeGroupFragment.this.getActivity(), this.f47460a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public /* synthetic */ C13856z(HomeGroupFragment homeGroupFragment, Context context, C13841k c13841k) {
            this(context);
        }

        public C13856z(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: b */
        public void mo53085b(GroupManager.LoadMode mode) {
            if (HomeGroupFragment.this.isAdded()) {
                if (HomeGroupFragment.this.f47411i.m107122f()) {
                    HomeGroupFragment.this.f47411i.m107125i();
                }
                HomeGroupFragment.this.f47416n.setVisibility(8);
                HomeGroupFragment.this.f47417o.setVisibility(8);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: c */
        public void mo53086c(final GroupManager.LoadMode mode, String message) {
            if (HomeGroupFragment.this.isAdded()) {
                if (!C26117w.m106867s(message)) {
                    C6518a.m23606k(HomeGroupFragment.this.getActivity(), message).m23623s();
                }
                if ((mode.equals(GroupManager.LoadMode.LOAD) || mode.equals(GroupManager.LoadMode.REFRESH)) && !AccountManager.m97946E().m98012c0()) {
                    HomeGroupFragment.this.f47418p.setVisibility(0);
                    HomeGroupFragment.this.f47418p.setOnClickListener(new a(mode));
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: d */
        public void mo53087d(GroupManager.LoadMode mode) {
            if (HomeGroupFragment.this.isAdded()) {
                HomeGroupFragment.this.f47418p.setVisibility(8);
                HomeGroupFragment.this.f47417o.setVisibility(8);
                HomeGroupFragment.this.f47416n.setVisibility(8);
                if (mode.equals(GroupManager.LoadMode.LOAD)) {
                    HomeGroupFragment.this.f47417o.setVisibility(0);
                } else if (mode.equals(GroupManager.LoadMode.REFRESH)) {
                    HomeGroupFragment.this.f47416n.setVisibility(0);
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: e */
        public void mo53088e(GroupManager.LoadMode mode, String message) {
            if (HomeGroupFragment.this.isAdded()) {
                HomeGroupFragment.this.m53316Ea();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m53245Aa() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(getString(C8207R.string.menu_group_list_group_market));
        webViewerParams.setUrl(C2986a.f3179e + "app/circle/market");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public void m53248Ca() {
        ArrayList arrayList = new ArrayList();
        if (C39327a.f142995A) {
            arrayList.add(getString(C8207R.string.menu_group_list_new_group));
        }
        arrayList.add(getString(C8207R.string.menu_group_list_new_folder));
        arrayList.add(getString(C8207R.string.menu_group_list_edit));
        C26167c c26167c = new C26167c();
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107259m(this.f47410h, 8388693, (int) C6514d.m23592a(getContext(), 7.0f), (int) C6514d.m23592a(getContext(), 1.0f));
        c26167c.m107256j(new C13855y(c26167c));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ha */
    public void m53256Ha(final Group folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        boolean z11 = false;
        while (arrayDeque.size() != 0) {
            Iterator<Group> it = ((Group) arrayDeque.poll()).getList().iterator();
            while (true) {
                if (it.hasNext()) {
                    Group next = it.next();
                    if (next.getIsFolder() != 1) {
                        z11 = true;
                        break;
                    }
                    arrayDeque.add(next);
                }
            }
        }
        if (z11) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(getResources().getString(C8207R.string.grouplist_root_move_text));
            customerDialog.m24864I(getResources().getString(C8207R.string.grouplist_root_move_text_finish), new DialogInterfaceOnClickListenerC13840j());
            customerDialog.show();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(getActivity());
        customerDialog2.m24858C(getString(C8207R.string.common_delete_remind));
        customerDialog2.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13842l());
        customerDialog2.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC13843m(folder));
        customerDialog2.show();
    }

    /* renamed from: Ia */
    private void m53258Ia(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C13839i());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m53268Oa(final Group group) {
        this.f47394B.m61627i(group.getId(), group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.c0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeGroupFragment.m53294n9(this.f48390a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: da */
    private void m53283da() {
        if (this.f47428z) {
            SearchBar searchBar = new SearchBar(getActivity());
            this.f47413k = searchBar;
            searchBar.setSearchText(getString(C8207R.string.chaoxing_finding));
            this.f47413k.setOnClickListener(this.f47399G);
            this.f47411i.addHeaderView(this.f47413k);
        }
        GroupHeader groupHeader = new GroupHeader(getActivity());
        this.f47414l = groupHeader;
        groupHeader.setIcon(C8207R.drawable.ic_group_resource_center);
        this.f47414l.m83509a();
        this.f47414l.setText(getString(C8207R.string.group_unit_portal));
        this.f47414l.setTextColor(-16737793);
        this.f47414l.setOnClickListener(this.f47399G);
        if (this.f47393A) {
            GroupHeader groupHeader2 = new GroupHeader(getActivity());
            this.f47415m = groupHeader2;
            groupHeader2.setIcon(C8207R.drawable.ic_group_groups);
            this.f47415m.m83509a();
            this.f47415m.setText(getString(C8207R.string.menu_group_list_group_market));
            this.f47415m.setTextColor(-16737793);
            this.f47415m.setOnClickListener(this.f47399G);
            this.f47411i.addHeaderView(this.f47415m);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ea */
    public void m53284ea(final Group group) {
        this.f47394B.m61621c(group.getId(), group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeGroupFragment.m53296o9(this.f48499a, group, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m53285ga(final Group folder) {
        this.f47394B.m61622d(folder.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeGroupFragment.m53292m9(this.f48387a, folder, (C32518b) obj);
            }
        });
    }

    private void initView(View contentView) {
        View viewFindViewById = contentView.findViewById(C8207R.id.content_view);
        this.f47407e = viewFindViewById;
        m53300ra(viewFindViewById);
        SwipeListView swipeListView = (SwipeListView) contentView.findViewById(C8207R.id.lv_group);
        this.f47411i = swipeListView;
        swipeListView.m107073x(false);
        this.f47411i.m107217F(SwipeListView.f100641V0);
        this.f47411i.setOnItemClickListener(this.f47400H);
        this.f47411i.setOnItemLongClickListener(this.f47401I);
        this.f47411i.setOnScrollListener(this.f47398F);
        NoDataTipView noDataTipView = (NoDataTipView) contentView.findViewById(C8207R.id.vNoData);
        this.f47412j = noDataTipView;
        noDataTipView.m41461a();
        this.f47412j.f36767b.setText(C8207R.string.no_join_group);
        m53283da();
        this.f47416n = contentView.findViewById(C8207R.id.loading_transparent);
        this.f47417o = contentView.findViewById(C8207R.id.loading);
        View viewFindViewById2 = contentView.findViewById(C8207R.id.reload);
        this.f47418p = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this.f47399G);
        GroupListAdapter groupListAdapter = new GroupListAdapter(getActivity(), this.f47420r, this.f47421s, null, 0);
        this.f47419q = groupListAdapter;
        groupListAdapter.m52738C(this.f47402J);
        this.f47419q.m52740E(this.f47403K);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f47422t = listFooter;
        listFooter.setBackgroundColor(getResources().getColor(C8207R.color.white));
        this.f47422t.f100348c.setBackgroundColor(getResources().getColor(C8207R.color.white));
        this.f47422t.setLoadEnable(false);
        this.f47411i.addFooterView(this.f47422t);
        this.f47411i.setAdapter((BaseAdapter) this.f47419q);
        this.f47423u = getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        this.f47419q.notifyDataSetChanged();
        if (this.f47419q.getCount() > 0) {
            this.f47412j.setVisibility(8);
        } else {
            this.f47412j.setVisibility(0);
        }
    }

    /* renamed from: ra */
    private void m53300ra(View contentView) {
        CToolbar cToolbar = (CToolbar) contentView.findViewById(C8207R.id.toolbar);
        cToolbar.setOnClickListener(new ViewOnClickListenerC13848r());
        this.f47408f = cToolbar.getLeftAction();
        this.f47409g = cToolbar.getTitleView();
        this.f47410h = cToolbar.getRightAction();
        if (this.f47427y) {
            cToolbar.setOnActionClickListener(this.f47397E);
            cToolbar.setVisibility(0);
        } else {
            cToolbar.setVisibility(8);
        }
        if (this.f47426x) {
            this.f47408f.setVisibility(0);
        } else {
            this.f47408f.setVisibility(8);
        }
        this.f47409g.setText(C8207R.string.active);
        this.f47410h.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
        this.f47410h.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m53303ta(Group group) {
        if (group == null) {
            return;
        }
        if (group.getIsFolder() == 1) {
            C35164d.m139654d(4);
        } else {
            C35164d.m139654d(9);
        }
        GroupId groupId = new GroupId();
        groupId.setId(group.getId());
        groupId.setBbsId(group.getBbsid());
        groupId.setIsFolder(group.getIsFolder());
        groupId.setFolderId(group.getFolderId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(groupId);
        C14122s.m54261c(getActivity(), arrayList, f47386Q);
    }

    /* renamed from: va */
    public static HomeGroupFragment m53306va() {
        return new HomeGroupFragment();
    }

    /* renamed from: wa */
    public static HomeGroupFragment m53308wa(Bundle args) {
        HomeGroupFragment homeGroupFragment = new HomeGroupFragment();
        homeGroupFragment.setArguments(args);
        return homeGroupFragment;
    }

    /* renamed from: Ba */
    public final void m53315Ba() {
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(1);
        webViewerParams.setTitle("资源中心");
        webViewerParams.setUrl(C21883s.m86924W9());
        webViewerParams.setShowCloseBtnOnForwardPage(0);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ga */
    public void m53317Ga() {
        startActivity(JumpToScanActivity.m101082W4(requireContext(), new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a()));
    }

    /* renamed from: Ja */
    public final void m53318Ja() {
        this.f47416n.setVisibility(0);
    }

    /* renamed from: Ma */
    public void m53319Ma(Activity activity, int mustBindHome) {
        Intent intent = new Intent(activity, (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        intent.putExtra("mustBindHome", mustBindHome);
        startActivityForResult(intent, C17118f.f61098j);
    }

    /* renamed from: ia */
    public final int m53322ia(int firstVisibleItem) {
        SwipeListView swipeListView = this.f47411i;
        View childAt = swipeListView.getChildAt(swipeListView.getHeaderViewsCount());
        if (childAt == null) {
            return -1;
        }
        return childAt.getHeight() * firstVisibleItem;
    }

    /* renamed from: pa */
    public final void m53323pa(Data2<Group> result) {
        if (result != null && result.getResult() == 1) {
            ListData<Group> data = result.getData();
            ArrayList arrayList = new ArrayList();
            if (!C33960f.m137131g(data.getList())) {
                arrayList.addAll(data.getList());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Group group = (Group) it.next();
                if (group.getStatus_join() != 0) {
                    it.remove();
                } else {
                    group.setIsFolder(GroupListAdapter.f47012z);
                }
            }
            this.f47421s.clear();
            if (!C33960f.m137131g(arrayList)) {
                Group group2 = new Group();
                group2.setName(getString(C8207R.string.grouplist_list_recommend));
                group2.setIsFolder(GroupListAdapter.f47011y);
                this.f47421s.add(group2);
                this.f47421s.addAll(arrayList);
            }
        }
        notifyDataSetChanged();
    }

    /* renamed from: q9 */
    public final void m53324q9() {
        int firstVisiblePosition = this.f47411i.getFirstVisiblePosition();
        int lastVisiblePosition = this.f47411i.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f47411i.setSelection(10);
        }
        this.f47411i.postDelayed(new RunnableC13852v(), 20L);
    }

    /* renamed from: qa */
    public final void m53325qa() {
        this.f47416n.setVisibility(8);
    }

    /* renamed from: sa */
    public final void m53326sa() {
        if (this.f47404L) {
            return;
        }
        if (AccountManager.m97946E().m97969F().getUnitConfigInfo() == null || AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate() != 1) {
            this.f47404L = true;
            notifyDataSetChanged();
            this.f47394B.m61623e().observe(this, new C13844n());
        }
    }

    /* renamed from: ya */
    public void m53328ya(boolean hasFocus) {
        if (hasFocus) {
            m53253Fa();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m53250Da(final Group group) {
        GroupAuth groupAuth = group.getGroupAuth();
        HomeGroupViewModel homeGroupViewModel = this.f47394B;
        String id2 = group.getId();
        boolean z11 = true;
        if (groupAuth.getDismiss() != 1) {
            z11 = false;
        }
        homeGroupViewModel.m61626h(id2, z11, group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeGroupFragment.m53290l9(this.f48497a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: Fa */
    private void m53253Fa() {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        m53263La();
        m53326sa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m53261Ka(final Group group) {
        group.getGroupAuth().getDismiss();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C8207R.string.sure_quit_group);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13837g(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.course_screen_exit), new DialogInterfaceOnClickListenerC13838h(group));
        customerDialog.show();
    }

    /* renamed from: La */
    private void m53263La() {
        if (C33960f.m137131g(GroupManager.m53092I(getActivity()).m53121P().getList())) {
            if (GroupManager.m53094V()) {
                GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.SYNC);
                return;
            } else {
                GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.LOAD);
                return;
            }
        }
        GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.SYNC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m53266Na(final Group group) {
        int i11;
        if (group.getTop() == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        this.f47394B.m61628j(group.getId(), i11).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.w
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HomeGroupFragment.m53286j9(this.f48495a, group, (C32518b) obj);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m53286j9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53295na((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: ja */
    private void m53287ja(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47411i.m107220N();
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
            notifyDataSetChanged();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m53288k9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53291la((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: ka */
    private void m53289ka(Result result, Group folder) {
        if (result.getStatus() == 1) {
            this.f47411i.m107220N();
            GroupManager.m53092I(getActivity()).m53155t(getActivity(), folder);
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l9 */
    public static /* synthetic */ void m53290l9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53293ma((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: la */
    private void m53291la(Result result, Group group) {
        if (result.getStatus() == 1) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.f47421s);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (C26117w.m106852d(((Group) it.next()).getId(), group.getId())) {
                    it.remove();
                    break;
                }
            }
            this.f47421s.clear();
            this.f47421s.addAll(arrayList);
            notifyDataSetChanged();
            arrayList.clear();
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
            m53326sa();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m9 */
    public static /* synthetic */ void m53292m9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53289ka((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: ma */
    private void m53293ma(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47411i.m107220N();
            GroupManager.m53092I(getActivity()).m53155t(getActivity(), group);
            EventBus.getDefault().post(new C40745h(group));
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n9 */
    public static /* synthetic */ void m53294n9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53297oa((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: na */
    private void m53295na(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47411i.m107220N();
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
            notifyDataSetChanged();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o9 */
    public static /* synthetic */ void m53296o9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53287ja((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: oa */
    private void m53297oa(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47411i.m107220N();
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
            notifyDataSetChanged();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p9 */
    public static /* synthetic */ void m53298p9(HomeGroupFragment homeGroupFragment, Group group, C32518b c32518b) {
        homeGroupFragment.getClass();
        if (c32518b.m132375f()) {
            homeGroupFragment.m53318Ja();
            return;
        }
        homeGroupFragment.m53325qa();
        if (c32518b.m132376g()) {
            homeGroupFragment.m53291la((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d() && C41628a.m168537a(c32518b.f125856d) != null) {
            C6518a.m23606k(homeGroupFragment.getActivity(), C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m53310xa() {
        AccountManager.m97946E().m98008Y0(this, new C13834d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m53311y(final Group group) {
        String bbsid;
        if (group.getIsCheck() == 1) {
            m53258Ia(group);
            return;
        }
        if (!TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        if (TextUtils.isEmpty(bbsid)) {
            this.f47394B.m61624f(group.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.z
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    HomeGroupFragment.m53288k9(this.f48501a, group, (C32518b) obj);
                }
            });
        } else {
            this.f47394B.m61625g(bbsid).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.a0
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    HomeGroupFragment.m53298p9(this.f48384a, group, (C32518b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m53314za(Group group) {
        C14125v.m54295j(getActivity(), group);
    }

    /* renamed from: Ea */
    public final void m53316Ea() {
        Group groupM53121P = GroupManager.m53092I(getActivity()).m53121P();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Group group : groupM53121P.getList()) {
            if (group.getTop() == 1) {
                arrayList.add(group);
            } else {
                arrayList2.add(group);
            }
        }
        this.f47420r.clear();
        this.f47420r.addAll(arrayList);
        this.f47420r.addAll(arrayList2);
        notifyDataSetChanged();
    }

    /* renamed from: fa */
    public void m53320fa() {
        AccountManager.m97946E().m98008Y0(this, new C13832b());
    }

    /* renamed from: ha */
    public void m53321ha(int topSign) {
        AccountManager.m97946E().m98008Y0(this, new C13831a(topSign));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        AccountManager.m97946E().m98021l(this, this.f47406N);
        GroupManager.m53092I(getActivity()).m53140l(this.f47424v);
        GroupManager.m53092I(getActivity()).m53145n0(this.f47405M);
        EventBus.getDefault().register(this);
        if (!C33960f.m137131g(GroupManager.m53092I(getActivity()).m53121P().getList())) {
            m53316Ea();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        Bundle bundleExtra2;
        Bundle bundleExtra3;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 26386) {
            if (resultCode == -1 && (bundleExtra3 = data.getBundleExtra("result")) != null && bundleExtra3.getBoolean("changed")) {
                GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
                return;
            }
            return;
        }
        if (requestCode == 26388) {
            if (resultCode == -1 && (bundleExtra2 = data.getBundleExtra("result")) != null) {
                ArrayList parcelableArrayList = bundleExtra2.getParcelableArrayList("newFolderList");
                if (bundleExtra2.getBoolean("moved") || !C33960f.m137131g(parcelableArrayList)) {
                    GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 26389) {
            if (resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("result")) != null) {
                bundleExtra.getString("option");
                GroupManager.m53092I(getActivity()).m53153r0(getActivity(), (Group) bundleExtra.getParcelable("folder"), new C13847q());
                return;
            }
            return;
        }
        if (requestCode == 26387 && resultCode == -1) {
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_home_group, container, false);
        this.f47394B = (HomeGroupViewModel) new ViewModelProvider(this).get(HomeGroupViewModel.class);
        this.f47424v = new C13856z(this, getActivity(), null);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f47425w = arguments.getInt("from");
            this.f47426x = arguments.getBoolean(f47389T, false);
            this.f47427y = arguments.getBoolean(f47390U, true);
            this.f47428z = arguments.getBoolean(f47391V, true);
            this.f47393A = arguments.getBoolean(f47392W, false);
        }
        C35164d.m139653c();
        initView(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C13841k());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f47406N);
        GroupManager.m53092I(getActivity()).m53135g0(this.f47424v);
        GroupManager.m53092I(getActivity()).m53136h0(this.f47405M);
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x002b, code lost:
    
        r3 = r3 + 1;
     */
    @Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDoubleClickEvent(C21220a message) {
        int i11;
        if (isAdded()) {
            int i12 = 0;
            if (this.f47411i.getLastVisiblePosition() == this.f47411i.getCount() || (r3 = this.f47411i.getFirstVisiblePosition() - this.f47411i.getHeaderViewsCount()) < 0) {
                i11 = 0;
                while (true) {
                    if (i11 < this.f47419q.getCount()) {
                        if (this.f47419q.m52758j(i11) > 0) {
                            break;
                        }
                    } else {
                        i11 = -1;
                        break;
                    }
                    i11++;
                }
                if (i11 >= 0) {
                    this.f47411i.setAdapter((BaseAdapter) this.f47419q);
                    SwipeListView swipeListView = this.f47411i;
                    swipeListView.setSelection(i11 + swipeListView.getHeaderViewsCount());
                    return;
                }
                while (true) {
                    if (i12 >= this.f47419q.getCount()) {
                        break;
                    }
                    if (this.f47419q.m52758j(i12) > 0) {
                        i11 = i12;
                        break;
                    }
                    i12++;
                }
                if (i11 >= 0) {
                    this.f47411i.setAdapter((BaseAdapter) this.f47419q);
                    SwipeListView swipeListView2 = this.f47411i;
                    swipeListView2.setSelection(i11 + swipeListView2.getHeaderViewsCount());
                    return;
                }
                return;
            }
            i11++;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m53253Fa();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
    }

    /* renamed from: ua */
    public void m53327ua() {
        AccountManager.m97946E().m98008Y0(this, new C13833c());
    }

    @Subscribe
    public void onChangeToHomeForRefresh(C38153c event) {
    }
}
