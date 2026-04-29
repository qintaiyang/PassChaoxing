package com.chaoxing.mobile.group.branch;

import am.C0163c;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.ForwardHistory;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.GroupCate;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.GroupListAdapter;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15932u;
import com.chaoxing.mobile.group.p230ui.ContainerFragmentActivity;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupCategoryFragment;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.TopicReaderFragment;
import com.chaoxing.mobile.group.viewmodel.GroupListViewModel;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.flower.C21120c;
import com.chaoxing.mobile.resource.flower.C21121d;
import com.chaoxing.mobile.resource.flower.UserFlowerData;
import com.chaoxing.mobile.resource.home.HomeFragment;
import com.chaoxing.mobile.resource.home.NewHomeSearchActivity;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.mine.C24702w;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Data2;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33961g;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ml.C37777n;
import org.json.JSONObject;
import p047bk.C2986a;
import p1063wv.C41243d;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;
import p624he.C33627c;
import p740le.C37442g;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupListFragment extends BaseFragment implements InterfaceC32467c, GroupManager.InterfaceC13816o, View.OnClickListener, AdapterView.OnItemClickListener, PullToRefreshListView.InterfaceC26152c, GroupListAdapter.InterfaceC13738b0, AdapterView.OnItemLongClickListener, GroupManager.InterfaceC13810i {

    /* renamed from: V0 */
    public static final String f47190V0 = "toolbarStyle";

    /* renamed from: W0 */
    public static final int f47191W0 = 20;

    /* renamed from: X0 */
    public static final int f47192X0 = 2;

    /* renamed from: Y0 */
    public static final int f47193Y0 = 36912;

    /* renamed from: Z0 */
    public static final int f47194Z0 = 36913;

    /* renamed from: a1 */
    public static final int f47195a1 = 36914;

    /* renamed from: b1 */
    public static final int f47196b1 = 36915;

    /* renamed from: c1 */
    public static final int f47197c1 = 32833;

    /* renamed from: d1 */
    public static final int f47198d1 = 1;

    /* renamed from: A */
    public View f47199A;

    /* renamed from: B */
    public TextView f47200B;

    /* renamed from: C */
    public TextView f47201C;

    /* renamed from: D */
    public LabelHeader f47203D;

    /* renamed from: E */
    public Group f47204E;

    /* renamed from: F */
    public Group f47205F;

    /* renamed from: J */
    public int f47209J;

    /* renamed from: L */
    public boolean f47211L;

    /* renamed from: M */
    public int f47212M;

    /* renamed from: N */
    public C16694s1 f47213N;

    /* renamed from: P */
    public C21121d f47215P;

    /* renamed from: P0 */
    public boolean f47216P0;

    /* renamed from: Q */
    public UserFlowerData f47217Q;

    /* renamed from: R */
    public C21120c f47218R;

    /* renamed from: U */
    public AbstractC14121r f47221U;

    /* renamed from: V */
    public SearchBar f47222V;

    /* renamed from: W */
    public GroupListViewModel f47223W;

    /* renamed from: Z */
    public boolean f47226Z;

    /* renamed from: a0 */
    public Group f47227a0;

    /* renamed from: c0 */
    public boolean f47229c0;

    /* renamed from: e */
    public int f47230e;

    /* renamed from: f */
    public int f47231f;

    /* renamed from: g */
    public int f47232g;

    /* renamed from: i */
    public FragmentActivity f47234i;

    /* renamed from: j */
    public View f47235j;

    /* renamed from: k */
    public CToolbar f47236k;

    /* renamed from: l */
    public ActionView f47237l;

    /* renamed from: m */
    public AppCompatTextView f47238m;

    /* renamed from: n */
    public ActionView f47239n;

    /* renamed from: o */
    public ActionView f47240o;

    /* renamed from: p */
    public View f47241p;

    /* renamed from: q */
    public FooterLoadTrigger f47242q;

    /* renamed from: r */
    public ListFooter f47243r;

    /* renamed from: s */
    public SwipeListView f47244s;

    /* renamed from: w */
    public GroupListAdapter f47248w;

    /* renamed from: x */
    public int f47249x;

    /* renamed from: y */
    public View f47250y;

    /* renamed from: z */
    public View f47251z;

    /* renamed from: h */
    public Handler f47233h = new Handler();

    /* renamed from: t */
    public List<Group> f47245t = new ArrayList();

    /* renamed from: u */
    public Map<Long, List<DynamicDataInfo>> f47246u = new HashMap();

    /* renamed from: v */
    public List<DynamicDataInfo> f47247v = new ArrayList();

    /* renamed from: G */
    public Map<Long, Integer> f47206G = new HashMap();

    /* renamed from: H */
    public String f47207H = "";

    /* renamed from: I */
    public List<Group> f47208I = new ArrayList();

    /* renamed from: K */
    public boolean f47210K = false;

    /* renamed from: O */
    public C13779d0 f47214O = new C13779d0();

    /* renamed from: S */
    public Map<Long, Long> f47219S = new HashMap();

    /* renamed from: T */
    public Map<Long, Integer> f47220T = new HashMap();

    /* renamed from: X */
    public int f47224X = 0;

    /* renamed from: Y */
    public CToolbar.InterfaceC8173c f47225Y = new C13800y();

    /* renamed from: b0 */
    public InterfaceC24057a f47228b0 = new C13785j();

    /* renamed from: C0 */
    public List<Group> f47202C0 = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ToolbarStyle {
        NORMAL,
        HIDE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$a */
    public class C13772a implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            @NBSInstrumented
            /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$a$a$a, reason: collision with other inner class name */
            public class RunnableC42098a implements Runnable {
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                public RunnableC42098a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    C6518a.m23606k(GroupListFragment.this.f47234i, "请先加入一个小组之后再来发话题吧！").m23623s();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                Group group;
                NBSRunnableInstrumentation.preRunMethod(this);
                List<ForwardHistory> listM61546n = new C15932u().m61546n(GroupListFragment.this.f47234i, 1, 10);
                ArrayList arrayList = new ArrayList();
                if (listM61546n != null && !listM61546n.isEmpty()) {
                    for (ForwardHistory forwardHistory : listM61546n) {
                        if (forwardHistory.getGroup() == null) {
                            group = (Group) C41243d.m166798a().m107935r(forwardHistory.getJson(), Group.class);
                        } else {
                            group = null;
                        }
                        if (group != null) {
                            arrayList.add(group);
                        }
                    }
                    GroupListFragment.this.f47227a0 = (Group) arrayList.get(0);
                    GroupListFragment groupListFragment = GroupListFragment.this;
                    groupListFragment.m53039Ua(groupListFragment.f47227a0);
                    GroupListFragment.this.f47226Z = false;
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(C33627c.m135959g(C21883s.m86778M3(GroupListFragment.this.f47234i)));
                        if (jSONObject.optInt("result") == 1) {
                            GroupListFragment.this.f47227a0 = (Group) C41243d.m166798a().m107935r(jSONObject.optJSONObject("data").toString(), Group.class);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (GroupListFragment.this.f47227a0 == null) {
                        List list = GroupListFragment.this.f47245t;
                        if (!GroupListFragment.this.f47245t.isEmpty()) {
                            GroupListFragment.this.f47227a0 = (Group) list.get(0);
                            GroupListFragment groupListFragment2 = GroupListFragment.this;
                            groupListFragment2.m53039Ua(groupListFragment2.f47227a0);
                            GroupListFragment.this.f47226Z = false;
                        } else {
                            GroupListFragment.this.f47233h.post(new RunnableC42098a());
                        }
                    } else {
                        GroupListFragment groupListFragment3 = GroupListFragment.this;
                        groupListFragment3.m53039Ua(groupListFragment3.f47227a0);
                        GroupListFragment.this.f47226Z = false;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C13772a() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (GroupListFragment.this.f47226Z) {
                return;
            }
            GroupListFragment.this.f47226Z = true;
            new Thread(new a()).start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$a0 */
    public class RunnableC13773a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC13773a0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            GroupListFragment.this.f47244s.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$b */
    public class C13774b implements InterfaceC24110v {
        public C13774b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            String strM86711Ha = C21883s.m86711Ha();
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(strM86711Ha);
            webViewerParams.setTitle(GroupListFragment.this.getString(C8207R.string.group_office));
            webViewerParams.setUseClientTool(1);
            Intent intent = new Intent(GroupListFragment.this.f47234i, (Class<?>) WebAppViewerActivity.class);
            intent.putExtra("webViewerParams", webViewerParams);
            GroupListFragment.this.f47234i.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$b0 */
    public class C13775b0 implements GroupListAdapter.InterfaceC13767z {
        public C13775b0() {
        }

        public /* synthetic */ C13775b0(GroupListFragment groupListFragment, C13786k c13786k) {
            this();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: a */
        public void mo52857a(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53038Ta(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: b */
        public void mo52858b(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53037Sb(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: c */
        public void mo52859c() {
            GroupListFragment.this.m53042Vb();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: d */
        public void mo52860d(DynamicDataInfo dynamic, View v11) {
            GroupListFragment.this.m53033Qb(dynamic, v11);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: e */
        public boolean mo52861e() {
            return GroupListFragment.this.f47216P0;
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: f */
        public void mo52862f(DynamicDataInfo dynamic) {
            GroupListFragment.this.m52966cc(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: g */
        public void mo52863g(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53016Bb(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        public int getGroupCount() {
            return GroupManager.m53092I(GroupListFragment.this.getActivity()).m53111E(GroupListFragment.this.f47205F).size();
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: h */
        public void mo52864h(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53016Bb(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: i */
        public void mo52865i(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53029Nb(dynamic);
        }

        @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13767z
        /* renamed from: j */
        public void mo52866j(DynamicDataInfo dynamic) {
            GroupListFragment.this.m53017Cb(dynamic);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$c */
    public class DialogInterfaceOnClickListenerC13776c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f47255a;

        public DialogInterfaceOnClickListenerC13776c(final CustomerDialog val$cd) {
            this.f47255a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f47255a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$c0 */
    public class C13777c0 extends AbstractC14121r {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$c0$a */
        public class a implements View.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ GroupManager.LoadMode f47258a;

            public a(final GroupManager.LoadMode val$mode) {
                this.f47258a = val$mode;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                GroupManager.m53092I(GroupListFragment.this.f47234i).m53128Y(GroupListFragment.this.f47234i, this.f47258a);
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        public C13777c0(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: b */
        public void mo53085b(GroupManager.LoadMode mode) {
            if (GroupListFragment.this.f47250y != null && GroupListFragment.this.isAdded()) {
                if (GroupListFragment.this.f47244s.m107122f()) {
                    GroupListFragment.this.f47244s.m107125i();
                }
                GroupListFragment.this.f47251z.setVisibility(8);
                GroupListFragment.this.f47250y.setVisibility(8);
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: c */
        public void mo53086c(final GroupManager.LoadMode mode, String message) {
            if (GroupListFragment.this.f47250y != null && GroupListFragment.this.isAdded()) {
                C6518a.m23606k(GroupListFragment.this.f47234i, message).m23623s();
                if ((mode.equals(GroupManager.LoadMode.LOAD) || mode.equals(GroupManager.LoadMode.REFRESH)) && !AccountManager.m97946E().m98012c0()) {
                    GroupListFragment.this.f47199A.setVisibility(0);
                    GroupListFragment.this.f47199A.setOnClickListener(new a(mode));
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: d */
        public void mo53087d(GroupManager.LoadMode mode) {
            if (GroupListFragment.this.f47250y != null && GroupListFragment.this.isAdded()) {
                GroupListFragment.this.f47199A.setVisibility(8);
                GroupListFragment.this.f47251z.setVisibility(8);
                GroupListFragment.this.f47250y.setVisibility(8);
                if (mode.equals(GroupManager.LoadMode.LOAD)) {
                    GroupListFragment.this.f47251z.setVisibility(0);
                } else if (mode.equals(GroupManager.LoadMode.REFRESH)) {
                    GroupListFragment.this.f47250y.setVisibility(0);
                }
            }
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: e */
        public void mo53088e(GroupManager.LoadMode mode, String message) {
            if (GroupListFragment.this.f47250y != null && GroupListFragment.this.isAdded()) {
                if (mode.equals(GroupManager.LoadMode.LOAD)) {
                    GroupListFragment.this.m53036Sa();
                    Group groupM53157v = GroupManager.m53092I(GroupListFragment.this.getActivity()).m53157v(GroupListFragment.this.f47205F.getId());
                    if (groupM53157v == null) {
                        groupM53157v = GroupManager.m53092I(GroupListFragment.this.getActivity()).m53121P();
                    }
                    GroupListFragment.this.f47205F = groupM53157v;
                    GroupListFragment groupListFragment = GroupListFragment.this;
                    groupListFragment.m53018Eb(groupListFragment.f47205F, true, true);
                    return;
                }
                if (mode.equals(GroupManager.LoadMode.REFRESH)) {
                    GroupListFragment.this.m53036Sa();
                    GroupListFragment.this.m53040Ub(true);
                } else {
                    if (!mode.equals(GroupManager.LoadMode.SYNC) || GroupListFragment.this.f47245t.size() == 1) {
                        return;
                    }
                    GroupListFragment.this.m53040Ub(false);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$d */
    public class DialogInterfaceOnClickListenerC13778d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47260a;

        public DialogInterfaceOnClickListenerC13778d(final Group val$group) {
            this.f47260a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupListFragment.this.m52952Tb(this.f47260a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$d0 */
    public class C13779d0 implements C16694s1.c {
        public C13779d0() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            GroupListFragment groupListFragment = GroupListFragment.this;
            groupListFragment.m53080wb(groupListFragment.f47205F);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$e */
    public class DialogInterfaceOnClickListenerC13780e implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13780e() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupListFragment.this.f47244s.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$f */
    public class DialogInterfaceOnClickListenerC13781f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC13781f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            GroupListFragment.this.f47244s.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$g */
    public class DialogInterfaceOnClickListenerC13782g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f47265a;

        public DialogInterfaceOnClickListenerC13782g(final Group val$folder) {
            this.f47265a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupListFragment.this.f47244s.m107220N();
            GroupListFragment.this.m53041Va(this.f47265a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$h */
    public class C13783h implements GroupManager.InterfaceC13817p {
        public C13783h() {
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
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$i */
    public class C13784i implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            GroupListFragment.this.f47248w.notifyDataSetChanged();
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(GroupListFragment.this.f47234i, msg).m23623s();
        }

        public C13784i() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(GroupListFragment.this.f47234i, failedMessage).m23623s();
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
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$j */
    public class C13785j extends C24062c0 {
        public C13785j() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            GroupListFragment.this.f47211L = false;
            if (GroupListFragment.this.isAdded()) {
                GroupManager.m53092I(GroupListFragment.this.f47234i).m53128Y(GroupListFragment.this.f47234i, GroupManager.LoadMode.LOAD);
                GroupListFragment.this.m52957Wb();
            }
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            if (GroupListFragment.this.isAdded()) {
                GroupListFragment.this.m53036Sa();
                GroupListFragment.this.f47206G.clear();
                GroupListFragment.this.f47217Q = null;
                GroupManager.m53092I(GroupListFragment.this.f47234i).m53148p();
                GroupListFragment.this.m52957Wb();
            }
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$k */
    public class C13786k implements InterfaceC24110v {
        public C13786k() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (GroupListFragment.this.m52986nb()) {
                GroupListFragment.this.m52962Zb();
            } else {
                GroupListFragment groupListFragment = GroupListFragment.this;
                groupListFragment.m52922Db(groupListFragment.f47205F, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$l */
    public class RunnableC13787l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ String val$keyword;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$results;

            public a(final List val$results) {
                this.val$results = val$results;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                GroupListFragment.this.f47229c0 = false;
                if (GroupListFragment.this.isAdded() && !C26119y.m106919e0(GroupListFragment.this.getActivity())) {
                    GroupListFragment.this.f47200B.setVisibility(8);
                    GroupListFragment.this.f47245t.clear();
                    GroupListFragment.this.f47245t.addAll(this.val$results);
                    GroupListFragment.this.f47248w.notifyDataSetChanged();
                    RunnableC13787l runnableC13787l = RunnableC13787l.this;
                    if (!C26117w.m106852d(runnableC13787l.val$keyword, GroupListFragment.this.f47207H)) {
                        GroupListFragment.this.m52962Zb();
                    } else if (GroupListFragment.this.f47245t.isEmpty()) {
                        GroupListFragment.this.m53084zb();
                    } else if (GroupListFragment.this.f47231f == 1) {
                        GroupListFragment.this.f47242q.m52705a();
                    } else {
                        GroupListFragment.this.f47242q.m52706b();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC13787l(final Context val$appContext, final String val$keyword) {
            this.val$appContext = val$appContext;
            this.val$keyword = val$keyword;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (GroupListFragment.this.f47202C0.isEmpty()) {
                GroupListFragment.this.f47202C0.addAll(GroupManager.m53092I(this.val$appContext).m53112F());
            }
            ArrayList arrayList = new ArrayList();
            for (Group group : GroupListFragment.this.f47202C0) {
                if (group.getName().toUpperCase().contains(this.val$keyword.toUpperCase())) {
                    arrayList.add(group);
                }
            }
            GroupListFragment.this.f47233h.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$m */
    public class DialogInterfaceOnClickListenerC13788m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f47271a;

        public DialogInterfaceOnClickListenerC13788m(final Topic4Newest val$topic4Newest) {
            this.f47271a = val$topic4Newest;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupListFragment.this.m53054dc(this.f47271a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$n */
    public class ViewOnClickListenerC13789n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47273a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f47274b;

        public ViewOnClickListenerC13789n(final DynamicDataInfo val$dynamic, final PopupWindow val$popupWindow) {
            this.f47273a = val$dynamic;
            this.f47274b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListFragment.this.m52940La(this.f47273a);
            this.f47274b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$o */
    public class ViewOnClickListenerC13790o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47276a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f47277b;

        public ViewOnClickListenerC13790o(final DynamicDataInfo val$dynamic, final PopupWindow val$popupWindow) {
            this.f47276a = val$dynamic;
            this.f47277b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListFragment.this.m52940La(this.f47276a);
            this.f47277b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$p */
    public class ViewOnClickListenerC13791p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47279a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f47280b;

        public ViewOnClickListenerC13791p(final DynamicDataInfo val$dynamic, final PopupWindow val$popupWindow) {
            this.f47279a = val$dynamic;
            this.f47280b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListFragment.this.m53081xb(this.f47279a);
            this.f47280b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$q */
    public class ViewOnClickListenerC13792q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f47282a;

        public ViewOnClickListenerC13792q(final PopupWindow val$popupWindow) {
            this.f47282a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f47282a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$r */
    public class ViewOnClickListenerC13793r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f47284a;

        public ViewOnClickListenerC13793r(final PopupWindow val$popupWindow) {
            this.f47284a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f47284a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$s */
    public class DialogInterfaceOnClickListenerC13794s implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f47286a;

        public DialogInterfaceOnClickListenerC13794s(final DynamicDataInfo val$dynamic) {
            this.f47286a = val$dynamic;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            GroupListFragment.this.m53058fc(this.f47286a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$t */
    public class C13795t implements C21120c.c {
        public C13795t() {
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: a */
        public void mo53090a(int loadResult) {
            if (GroupListFragment.this.isAdded()) {
                GroupListFragment.this.m53079v9(true);
            }
        }

        @Override // com.chaoxing.mobile.resource.flower.C21120c.c
        /* renamed from: b */
        public void mo53091b() {
            if (GroupListFragment.this.isAdded()) {
                GroupListFragment groupListFragment = GroupListFragment.this;
                if (groupListFragment.f47224X < 2) {
                    groupListFragment.m53075rb();
                    GroupListFragment.this.f47224X++;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$u */
    public class ViewOnClickListenerC13796u implements View.OnClickListener {
        public ViewOnClickListenerC13796u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            GroupListFragment.this.m53020Hb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$v */
    public class C13797v implements ListFooter.InterfaceC26135b {
        public C13797v() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            if (GroupListFragment.this.f47230e == 1) {
                GroupListFragment.this.m53048ac();
            } else {
                GroupListFragment groupListFragment = GroupListFragment.this;
                groupListFragment.m53073qb(groupListFragment.f47205F);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$w */
    public class C13798w implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1) {
                GroupListFragment.this.f47243r.m107024j();
            }
        }

        public C13798w() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (GroupListFragment.this.f47243r.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    GroupListFragment.this.f47243r.setLoadEnable(false);
                } else {
                    GroupListFragment.this.f47243r.setLoadEnable(true);
                    GroupListFragment.this.f47243r.m107019e();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$x */
    public class C13799x implements TextWatcher {
        public C13799x() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (GroupListFragment.this.f47238m.getText().length() >= 8) {
                GroupListFragment.this.f47238m.setTextSize(14.0f);
            } else {
                GroupListFragment.this.f47238m.setTextSize(18.0f);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i22) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$y */
    public class C13800y implements CToolbar.InterfaceC8173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$y$a */
        public class a implements InterfaceC24110v {

            /* renamed from: a */
            public final /* synthetic */ View f47294a;

            public a(final View val$view) {
                this.f47294a = val$view;
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                GroupListFragment.this.m52949Rb(this.f47294a);
            }
        }

        public C13800y() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == GroupListFragment.this.f47236k) {
                GroupListFragment.this.m52978kc();
                return;
            }
            if (view == GroupListFragment.this.f47237l) {
                GroupListFragment.this.getActivity().onBackPressed();
            } else if (view == GroupListFragment.this.f47239n) {
                AccountManager.m97946E().m98008Y0(GroupListFragment.this, new a(view));
            } else if (view == GroupListFragment.this.f47240o) {
                GroupListFragment.this.m53074qc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.GroupListFragment$z */
    public class C13801z implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f47296a;

        public C13801z(final C26167c val$pwMenu) {
            this.f47296a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            this.f47296a.m107252f();
            if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_new_folder))) {
                GroupListFragment.this.startActivityForResult(GroupListFragment.this.m53072pb() ? GroupFolderEditorActivity.m52717j5(GroupListFragment.this.f47234i, null) : GroupFolderEditorActivity.m52717j5(GroupListFragment.this.f47234i, GroupListFragment.this.f47205F), GroupListFragment.f47196b1);
                return;
            }
            if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_new_group))) {
                GroupListFragment.this.m53003ub();
                return;
            }
            if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_edit))) {
                GroupListFragment.this.m52959Xa(0);
                return;
            }
            if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_group_market))) {
                GroupListFragment.this.m53020Hb();
                return;
            }
            if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_scan))) {
                ScanOptions scanOptionsM23461a = new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a();
                GroupListFragment groupListFragment = GroupListFragment.this;
                groupListFragment.startActivity(JumpToScanActivity.m101082W4(groupListFragment.requireContext(), scanOptionsM23461a));
            } else if (C26117w.m106852d(item, GroupListFragment.this.getString(C8207R.string.menu_group_list_invalid_code))) {
                GroupListFragment.this.m53021Ib();
            }
        }
    }

    /* renamed from: Vb */
    public final void m53042Vb() {
        this.f47216P0 = true;
        this.f47248w.notifyDataSetChanged();
        m53073qb(this.f47205F);
    }

    /* renamed from: Gb */
    private void m52929Gb() {
        GroupCate groupCate = new GroupCate();
        groupCate.setCateName(getString(C8207R.string.grouplist_title));
        groupCate.setIspublic(0);
        Intent intent = new Intent(getActivity(), (Class<?>) ContainerFragmentActivity.class);
        intent.putExtra("class", GroupCategoryFragment.class.getName());
        Bundle bundle = new Bundle();
        bundle.putSerializable("cate", groupCate);
        bundle.putBoolean("isShowTopBar", true);
        intent.putExtra("data", bundle);
        startActivity(intent);
    }

    /* renamed from: Oa */
    private void m52944Oa() {
        m53018Eb(this.f47205F.getParent(), true, true);
    }

    /* renamed from: Pa */
    private boolean m52946Pa() {
        Group group = this.f47205F;
        if (group == null || group.getParent() == null) {
            return false;
        }
        Group group2 = this.f47204E;
        return group2 == null || !C26117w.m106852d(group2.getId(), this.f47205F.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m52949Rb(View v11) {
        if (this.f47205F == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!m53072pb() || this.f47232g == 1) {
            arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.menu_groupfolder_list)));
        } else {
            arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.menu_group_list)));
        }
        if (!C39327a.f142995A) {
            arrayList.remove(getString(C8207R.string.menu_group_list_new_group));
        }
        C26167c c26167c = new C26167c();
        c26167c.m107249c(this.f47234i, arrayList);
        c26167c.m107259m(this.f47239n, 8388693, (int) C6514d.m23592a(this.f47234i, 8.0f), C33961g.m137143a(this.f47234i, 1.0f));
        c26167c.m107256j(new C13801z(c26167c));
    }

    /* renamed from: Wa */
    private void m52956Wa() {
        startActivity(new Intent(getActivity(), (Class<?>) NewHomeSearchActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m52959Xa(int top2) {
        GroupId groupId = new GroupId();
        groupId.setId(this.f47205F.getId());
        groupId.setBbsId(this.f47205F.getBbsid());
        groupId.setIsFolder(this.f47205F.getIsFolder());
        groupId.setFolderId(this.f47205F.getFolderId());
        C14122s.m54259a(getActivity(), groupId, top2, 36914);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m52962Zb() {
        if (this.f47229c0) {
            return;
        }
        this.f47229c0 = true;
        this.f47243r.setLoadEnable(false);
        this.f47242q.m52705a();
        String str = this.f47207H;
        if (C26117w.m106865q(str)) {
            this.f47245t.clear();
            this.f47248w.notifyDataSetChanged();
            this.f47229c0 = false;
        }
        new Thread(new RunnableC13787l(getActivity().getApplicationContext(), str)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cc */
    public void m52966cc(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo != null && dynamicDataInfo.getType() == 1) {
            Topic4Newest topic = dynamicDataInfo.getTopic();
            Group4Newest circle = dynamicDataInfo.getCircle();
            Group group = new Group();
            group.setId(circle.getId());
            group.setLogo(circle.getLogo());
            group.setName(circle.getName());
            group.setIsCheck(circle.getIsCheck());
            topic.setGroup(group);
            if (circle.getIsCheck() == 1) {
                m53056ec(topic);
            } else {
                m53054dc(topic);
            }
        }
    }

    /* renamed from: hc */
    private void m52972hc(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C13784i());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
    }

    private void initView(View view) {
        this.f47235j = view.findViewById(C8207R.id.container);
        m52983mb(view);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lv_group);
        this.f47244s = swipeListView;
        swipeListView.m107073x(false);
        C13786k c13786k = null;
        if (!m52986nb()) {
            View viewInflate = LayoutInflater.from(this.f47234i).inflate(C8207R.layout.search_bar_normal_parent_nobottomsize, (ViewGroup) null);
            this.f47241p = viewInflate;
            this.f47222V = (SearchBar) viewInflate.findViewById(C8207R.id.searchBar);
            this.f47241p.setOnClickListener(this);
            this.f47244s.addHeaderView(this.f47241p);
            LabelHeader labelHeader = new LabelHeader(this.f47234i);
            this.f47203D = labelHeader;
            labelHeader.m41456c();
            this.f47203D.setLabel(getString(C8207R.string.menu_group_list_group_market));
            this.f47203D.setLabelTextColor(-16750900);
            this.f47203D.setOnClickListener(new ViewOnClickListenerC13796u());
        }
        this.f47244s.m107217F(SwipeListView.f100641V0);
        this.f47244s.setOnItemClickListener(this);
        GroupListAdapter groupListAdapter = new GroupListAdapter(this.f47234i, this.f47245t, null, this.f47247v, this.f47230e);
        this.f47248w = groupListAdapter;
        groupListAdapter.m52772x(this.f47213N);
        this.f47248w.m52738C(this);
        this.f47248w.m52737B(new C13775b0(this, c13786k));
        if (m52986nb()) {
            FooterLoadTrigger footerLoadTrigger = new FooterLoadTrigger(this.f47234i);
            this.f47242q = footerLoadTrigger;
            footerLoadTrigger.m52705a();
            this.f47242q.setOnClickListener(this);
            this.f47244s.addFooterView(this.f47242q);
        } else {
            this.f47244s.setOnItemLongClickListener(this);
        }
        ListFooter listFooter = new ListFooter(getActivity());
        this.f47243r = listFooter;
        listFooter.setOnLoadMoreListener(new C13797v());
        this.f47243r.setLoadEnable(false);
        this.f47244s.addFooterView(this.f47243r);
        this.f47244s.setOnScrollListener(new C13798w());
        this.f47244s.setAdapter((BaseAdapter) this.f47248w);
        this.f47250y = view.findViewById(C8207R.id.loading);
        this.f47251z = view.findViewById(C8207R.id.foo_loading);
        this.f47199A = view.findViewById(C8207R.id.reload);
        this.f47200B = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        TextView textView = (TextView) view.findViewById(C8207R.id.tv_empty_list_tip);
        this.f47201C = textView;
        textView.setVisibility(8);
        m52957Wb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: kc */
    public void m52978kc() {
        int firstVisiblePosition = this.f47244s.getFirstVisiblePosition();
        int lastVisiblePosition = this.f47244s.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f47244s.setSelection(10);
        }
        this.f47244s.postDelayed(new RunnableC13773a0(), 20L);
    }

    /* renamed from: mb */
    private void m52983mb(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f47236k = cToolbar;
        cToolbar.setOnActionClickListener(this.f47225Y);
        ActionView rightAction = this.f47236k.getRightAction();
        this.f47239n = rightAction;
        rightAction.setVisibility(0);
        ActionView rightAction2 = this.f47236k.getRightAction2();
        this.f47240o = rightAction2;
        rightAction2.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
        this.f47237l = this.f47236k.getLeftAction();
        AppCompatTextView titleView = this.f47236k.getTitleView();
        this.f47238m = titleView;
        titleView.addTextChangedListener(new C13799x());
        this.f47238m.setMaxLines(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nb */
    public boolean m52986nb() {
        return this.f47230e == 1;
    }

    /* renamed from: oc */
    private void m52989oc() {
        if (this.f47245t.isEmpty()) {
            this.f47243r.setLoadEnable(false);
        } else if (m53067lb(this.f47205F)) {
            this.f47243r.setLoadEnable(true);
            this.f47243r.m107021g();
        } else {
            this.f47243r.setLoadEnable(true);
            this.f47243r.m107019e();
        }
    }

    /* renamed from: pc */
    private void m52992pc() {
        if (C26117w.m106865q(this.f47207H)) {
            return;
        }
        C2994b c2994bM4529l = C2994b.m4529l(this.f47234i);
        C0163c c0163cM4533j = c2994bM4529l.m4533j(2, this.f47207H);
        if (c0163cM4533j != null) {
            c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
            c0163cM4533j.m923i(System.currentTimeMillis());
            c2994bM4529l.m4538p(c0163cM4533j);
        } else {
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(this.f47207H);
            c0163c.m924j(2);
            c2994bM4529l.m4536n(c0163c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ub */
    public void m53003ub() {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNewGroupActivity.class);
        Group group = this.f47205F;
        intent.putExtra(JoinGroupWithDialogHelper.f46537m, group == null ? "0" : group.getId());
        startActivity(intent);
    }

    /* renamed from: vb */
    public static GroupListFragment m53005vb(Bundle args) {
        GroupListFragment groupListFragment = new GroupListFragment();
        groupListFragment.setArguments(args);
        return groupListFragment;
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: D0 */
    public void mo52779D0(Group folder) {
        this.f47244s.m107220N();
        Intent intent = new Intent(this.f47234i, (Class<?>) GroupFolderEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("option", "edit");
        bundle.putParcelable("folder", folder);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 36912);
    }

    /* renamed from: Eb */
    public final void m53018Eb(Group folder, boolean back, boolean refreshDynamic) {
        if (folder == null) {
            return;
        }
        if (back) {
            m53045Yb();
        } else {
            m53076sb();
        }
        m52922Db(folder, refreshDynamic);
    }

    /* renamed from: Hb */
    public final void m53020Hb() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(getString(C8207R.string.menu_group_list_group_market));
        webViewerParams.setUrl(C2986a.f3179e + "app/circle/market");
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f47234i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: Ib */
    public final void m53021Ib() {
        Intent intent = new Intent(this.f47234i, (Class<?>) InvitationCodeActivity.class);
        intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
        startActivityForResult(intent, C17118f.f61098j);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: J0 */
    public void mo52780J0(Group group) {
        this.f47244s.m107220N();
        m53077tb(group);
    }

    /* renamed from: Lb */
    public final void m53024Lb() {
        Intent intent = new Intent(this.f47234i, (Class<?>) ResCourseFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26928);
        intent.putExtras(bundle);
        C37442g.m153804b(getActivity(), intent);
    }

    /* renamed from: Ma */
    public final boolean m53025Ma(Group folder) {
        this.f47247v.clear();
        List<DynamicDataInfo> list = this.f47246u.get(Long.valueOf(C14125v.m54288c(folder)));
        if (list == null) {
            this.f47243r.setLoadEnable(true);
            this.f47243r.m107024j();
            return false;
        }
        this.f47247v.addAll(list);
        if (!this.f47247v.isEmpty()) {
            DynamicDataInfo dynamicDataInfo = new DynamicDataInfo();
            dynamicDataInfo.setType(GroupListAdapter.f47006B);
            this.f47247v.add(0, dynamicDataInfo);
        }
        m53028Na(list);
        return true;
    }

    /* renamed from: Pb */
    public final void m53031Pb() {
        C37442g.m153804b(getContext(), new Intent(this.f47234i, (Class<?>) HomeFragment.class));
    }

    /* renamed from: Qa */
    public final void m53032Qa(final Group group) {
        this.f47223W.m61606c(group.getId(), group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52981m9(this.f48453a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: Qb */
    public final void m53033Qb(final DynamicDataInfo dynamic, View v11) {
        View viewInflate = LayoutInflater.from(this.f47234i).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAddAttention);
        textView.setVisibility(8);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvShield);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.llShield);
        textView2.setText(C8207R.string.something_xuexitong_group_Block);
        dynamic.getTopic();
        Group4Newest circle = dynamic.getCircle();
        if (circle != null) {
            if (circle.getAttention() == 0) {
                textView.setText(getString(C8207R.string.Timeline_group_Focus));
                textView.setOnClickListener(null);
                textView.setOnClickListener(new ViewOnClickListenerC13789n(dynamic, popupWindow));
            } else if (circle.getAttention() == 1) {
                textView.setText(getString(C8207R.string.Timeline_group_notFocus));
                textView.setOnClickListener(null);
                textView.setOnClickListener(new ViewOnClickListenerC13790o(dynamic, popupWindow));
            } else {
                textView.setVisibility(8);
            }
        }
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC13791p(dynamic, popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC13792q(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC13793r(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: Ra */
    public final void m53035Ra() {
        if (this.f47218R.m83427b(this.f47234i)) {
            m53079v9(false);
        } else {
            m53075rb();
        }
    }

    /* renamed from: Sa */
    public final void m53036Sa() {
        this.f47246u.clear();
        this.f47219S.clear();
        this.f47220T.clear();
    }

    /* renamed from: Ua */
    public final void m53039Ua(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        Intent intent = new Intent(this.f47234i, (Class<?>) CreateTopicActivityNew.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, f47197c1);
    }

    /* renamed from: Ub */
    public final void m53040Ub(boolean refreshDynamic) {
        if (this.f47205F == null) {
            return;
        }
        Group groupM53157v = GroupManager.m53092I(this.f47234i).m53157v(this.f47205F.getId());
        if (groupM53157v == null) {
            m53018Eb(GroupManager.m53092I(this.f47234i).m53121P(), true, true);
        } else {
            m53076sb();
            m52922Db(groupM53157v, refreshDynamic);
        }
    }

    /* renamed from: Va */
    public final void m53041Va(final Group folder) {
        this.f47223W.m61607d(folder.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52997s9(this.f48461a, folder, (C32518b) obj);
            }
        });
    }

    /* renamed from: Xb */
    public final void m53043Xb(String dynamicGroupId) {
        Iterator<Map.Entry<Long, List<DynamicDataInfo>>> it = this.f47246u.entrySet().iterator();
        while (it.hasNext()) {
            List<DynamicDataInfo> value = it.next().getValue();
            if (value != null) {
                Iterator<DynamicDataInfo> it2 = value.iterator();
                while (it2.hasNext()) {
                    if (C26117w.m106852d(it2.next().getCircle().getId(), dynamicGroupId)) {
                        it2.remove();
                    }
                }
            }
        }
        m53080wb(this.f47205F);
    }

    /* renamed from: Ya */
    public final int m53044Ya() {
        Group group;
        Integer num;
        Map<Long, Integer> map = this.f47206G;
        if (map == null || (group = this.f47205F) == null || (num = map.get(Long.valueOf(C14125v.m54288c(group)))) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* renamed from: Yb */
    public final void m53045Yb() {
        Group group;
        Map<Long, Integer> map = this.f47206G;
        if (map == null || (group = this.f47205F) == null) {
            return;
        }
        map.remove(Long.valueOf(C14125v.m54288c(group)));
    }

    /* renamed from: Za */
    public Group m53046Za() {
        return this.f47205F;
    }

    /* renamed from: ac */
    public final void m53048ac() {
        this.f47223W.m61608e(this.f47207H, 2, (this.f47208I.size() / 20) + 1, 20).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52995r9(this.f48463a, (C32518b) obj);
            }
        });
    }

    /* renamed from: db */
    public final void m53053db(Data2<DynamicDataInfo> result, Group group) {
        if (result != null && result.getResult() == 1) {
            if (this.f47216P0) {
                this.f47246u.remove(Long.valueOf(C14125v.m54288c(group)));
                this.f47219S.remove(Long.valueOf(C14125v.m54288c(group)));
                this.f47220T.remove(Long.valueOf(C14125v.m54288c(group)));
            }
            ListData<DynamicDataInfo> data = result.getData();
            List<DynamicDataInfo> arrayList = data.getList() == null ? new ArrayList<>() : data.getList();
            if (this.f47246u.containsKey(Long.valueOf(C14125v.m54288c(group)))) {
                List<DynamicDataInfo> list = this.f47246u.get(Long.valueOf(C14125v.m54288c(group)));
                Iterator<DynamicDataInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    DynamicDataInfo next = it.next();
                    Iterator<DynamicDataInfo> it2 = list.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            DynamicDataInfo next2 = it2.next();
                            if (next.getType() == 1 && next.getTopic().getId() == next2.getTopic().getId()) {
                                it.remove();
                                break;
                            }
                        }
                    }
                }
                this.f47219S.put(Long.valueOf(C14125v.m54288c(group)), Long.valueOf(data.getIndex_updateTime()));
                this.f47220T.put(Long.valueOf(C14125v.m54288c(group)), Integer.valueOf(data.getIndex_Id()));
                if (arrayList.isEmpty()) {
                    m53073qb(group);
                } else {
                    list.addAll(arrayList);
                }
            } else {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(arrayList);
                this.f47246u.put(Long.valueOf(C14125v.m54288c(group)), arrayList2);
                this.f47219S.put(Long.valueOf(C14125v.m54288c(group)), Long.valueOf(data.getIndex_updateTime()));
                this.f47220T.put(Long.valueOf(C14125v.m54288c(group)), Integer.valueOf(data.getIndex_Id()));
            }
            m53080wb(this.f47205F);
        }
        this.f47216P0 = false;
    }

    /* renamed from: dc */
    public final void m53054dc(Topic mTopic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(1);
        sourceData.setTopic(mTopic);
        C13449m.m51823M(this.f47234i, sourceData);
    }

    /* renamed from: ec */
    public final void m53056ec(final Topic4Newest topic4Newest) {
        CustomerDialog customerDialog = new CustomerDialog(this.f47234i);
        customerDialog.m24858C(getString(C8207R.string.forward_topic_share_message));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC13788m(topic4Newest));
        customerDialog.show();
    }

    /* renamed from: gc */
    public final void m53060gc(final Group folder) {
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
            customerDialog.m24864I(getResources().getString(C8207R.string.grouplist_root_move_text_finish), new DialogInterfaceOnClickListenerC13780e());
            customerDialog.show();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(getActivity());
        customerDialog2.m24858C(getString(C8207R.string.common_delete_remind));
        customerDialog2.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13781f());
        customerDialog2.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC13782g(folder));
        customerDialog2.show();
    }

    /* renamed from: hb */
    public final void m53061hb(Data2<Group> result) {
        this.f47243r.m107021g();
        if (result == null || result.getResult() != 1) {
            if (!this.f47245t.isEmpty()) {
                this.f47200B.setVisibility(8);
                this.f47243r.m107019e();
                return;
            } else {
                this.f47200B.setText("没有找到检索内容，换个关键词试试吧");
                this.f47200B.setVisibility(0);
                this.f47243r.setLoadEnable(false);
                return;
            }
        }
        ListData<Group> data = result.getData();
        this.f47209J = data.getAllCount();
        ArrayList arrayList = new ArrayList();
        List<Group> arrayList2 = data.getList() == null ? new ArrayList<>() : data.getList();
        arrayList.addAll(arrayList2);
        this.f47208I.addAll(arrayList2);
        if (this.f47208I.size() >= this.f47209J) {
            this.f47243r.m107019e();
        }
        for (Group group : this.f47245t) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (C26117w.m106852d(((Group) it.next()).getId(), group.getId())) {
                        it.remove();
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((Group) it2.next()).setIsFolder(GroupListAdapter.f47012z);
        }
        this.f47245t.addAll(arrayList);
        this.f47248w.notifyDataSetChanged();
        if (!this.f47245t.isEmpty()) {
            this.f47200B.setVisibility(8);
        } else {
            this.f47200B.setText("没有找到检索内容，换个关键词试试吧");
            this.f47200B.setVisibility(0);
        }
    }

    /* renamed from: jc */
    public final void m53065jc() {
        if (this.f47205F == null) {
            return;
        }
        if (!GroupManager.m53092I(getActivity()).m53121P().getList().isEmpty()) {
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.SYNC);
        } else if (GroupManager.m53094V()) {
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.SYNC);
        } else {
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.LOAD);
        }
    }

    /* renamed from: lb */
    public final boolean m53067lb(Group folder) {
        return (this.f47219S.containsKey(Long.valueOf(C14125v.m54288c(folder))) ? this.f47219S.get(Long.valueOf(C14125v.m54288c(folder))).longValue() : 0L) != -1;
    }

    /* renamed from: mc */
    public final void m53069mc(final Group group) {
        this.f47223W.m61614k(group.getId(), group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52999t9(this.f48421a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: nc */
    public final void m53070nc(UserFlowerData flowerData) {
        if (flowerData == null) {
            return;
        }
        this.f47217Q = flowerData;
    }

    @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
    public void onRefresh() {
        GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.SYNC);
    }

    /* renamed from: pb */
    public final boolean m53072pb() {
        return C14125v.m54288c(this.f47205F) == 0;
    }

    /* renamed from: qb */
    public final void m53073qb(final Group folder) {
        long jLongValue;
        String str;
        String strM86906V5;
        String str2;
        if (!m53067lb(folder) && !this.f47216P0) {
            m52989oc();
            return;
        }
        int iIntValue = 0;
        if (this.f47216P0) {
            jLongValue = 0;
        } else {
            jLongValue = this.f47219S.containsKey(Long.valueOf(C14125v.m54288c(folder))) ? this.f47219S.get(Long.valueOf(C14125v.m54288c(folder))).longValue() : 0L;
            if (this.f47220T.containsKey(Long.valueOf(C14125v.m54288c(folder)))) {
                iIntValue = this.f47220T.get(Long.valueOf(C14125v.m54288c(folder))).intValue();
            }
        }
        String str3 = "";
        if (C14125v.m54288c(folder) == 0) {
            FragmentActivity fragmentActivity = this.f47234i;
            int i11 = this.f47249x;
            if (jLongValue == 0) {
                str2 = "";
            } else {
                str2 = jLongValue + "";
            }
            if (iIntValue != 0) {
                str3 = iIntValue + "";
            }
            strM86906V5 = C21883s.m86906V5(fragmentActivity, 4, null, null, 0, 20, null, null, null, i11, str2, str3);
        } else {
            FragmentActivity fragmentActivity2 = this.f47234i;
            String str4 = folder.getId() + "";
            int i12 = this.f47249x;
            if (jLongValue == 0) {
                str = "";
            } else {
                str = jLongValue + "";
            }
            if (iIntValue != 0) {
                str3 = iIntValue + "";
            }
            strM86906V5 = C21883s.m86906V5(fragmentActivity2, 4, null, null, 0, 20, null, null, str4, i12, str, str3);
        }
        this.f47223W.m61609f(strM86906V5).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52974j9(this.f48455a, folder, (C32518b) obj);
            }
        });
    }

    /* renamed from: sb */
    public final void m53076sb() {
        Group group;
        Map<Long, Integer> map = this.f47206G;
        if (map == null || (group = this.f47205F) == null || this.f47244s == null) {
            return;
        }
        map.put(Long.valueOf(C14125v.m54288c(group)), Integer.valueOf(this.f47244s.getFirstVisiblePosition()));
    }

    /* renamed from: tb */
    public final void m53077tb(Group group) {
        GroupId groupId = new GroupId();
        groupId.setId(group.getId());
        groupId.setBbsId(group.getBbsid());
        groupId.setIsFolder(group.getIsFolder());
        groupId.setFolderId(group.getFolderId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(groupId);
        C14122s.m54261c(getActivity(), arrayList, 36913);
    }

    /* renamed from: xb */
    public final void m53081xb(final DynamicDataInfo dynamic) {
        CustomerDialog customerDialog = new CustomerDialog(this.f47234i);
        customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
        customerDialog.m24864I(getString(C8207R.string.Timeline_code_Cancel), null);
        customerDialog.m24869N(getString(C8207R.string.Timeline_code_Sure), new DialogInterfaceOnClickListenerC13794s(dynamic));
        customerDialog.show();
    }

    /* renamed from: yb */
    public final void m53083yb(long topicId) {
        Iterator<Map.Entry<Long, List<DynamicDataInfo>>> it = this.f47246u.entrySet().iterator();
        while (it.hasNext()) {
            List<DynamicDataInfo> value = it.next().getValue();
            if (value != null) {
                Iterator<DynamicDataInfo> it2 = value.iterator();
                while (it2.hasNext()) {
                    Topic4Newest topic = it2.next().getTopic();
                    if (topic.getId() == topicId) {
                        if (topic.getIsPraise() == 0) {
                            topic.setIsPraise(1);
                            topic.setPraise_count(topic.getPraise_count() + 1);
                            topic.addS_praisecount(1);
                        } else {
                            topic.setPraise_count(topic.getPraise_count() - 1);
                            topic.setIsPraise(0);
                            topic.addS_praisecount(-1);
                        }
                    }
                }
            }
        }
        m53080wb(this.f47205F);
    }

    /* renamed from: zb */
    public final void m53084zb() {
        this.f47242q.m52705a();
        this.f47243r.setLoadEnable(true);
        this.f47208I.clear();
        this.f47209J = 0;
        this.f47243r.setLoadEnable(true);
        this.f47243r.m107024j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Db */
    public void m52922Db(Group folder, boolean refreshDynamic) {
        boolean zM53025Ma;
        if (!m52986nb()) {
            this.f47222V.setVisibility(0);
            if (m53072pb()) {
                this.f47203D.m41458e();
            } else {
                this.f47203D.m41454a();
            }
        }
        boolean zM98012c0 = AccountManager.m97946E().m98012c0();
        if (folder != null) {
            int firstVisiblePosition = this.f47244s.getFirstVisiblePosition();
            this.f47244s.m107220N();
            this.f47205F = folder;
            m52957Wb();
            if (!zM98012c0) {
                if (folder.getList() == null) {
                    folder.setList(new ArrayList());
                }
                this.f47245t.clear();
                this.f47245t.addAll(folder.getList());
                if (!this.f47245t.isEmpty()) {
                    zM53025Ma = m53025Ma(folder);
                } else {
                    if (!m53072pb()) {
                        this.f47201C.setVisibility(0);
                        if (!m52986nb()) {
                            this.f47222V.setVisibility(8);
                        }
                    }
                    this.f47247v.clear();
                    zM53025Ma = true;
                }
            } else {
                zM53025Ma = true;
            }
            this.f47248w.notifyDataSetChanged();
            int iM53044Ya = m53044Ya();
            if (iM53044Ya != firstVisiblePosition) {
                this.f47244s.setAdapter((BaseAdapter) this.f47248w);
                this.f47244s.setSelection(iM53044Ya);
            }
            if (!this.f47245t.isEmpty()) {
                this.f47201C.setVisibility(8);
                if (zM53025Ma) {
                    m52989oc();
                    if (refreshDynamic) {
                        m53042Vb();
                        return;
                    }
                    return;
                }
                return;
            }
            if (!this.f47211L) {
                this.f47211L = true;
            }
            this.f47243r.setLoadEnable(false);
        }
    }

    /* renamed from: Jb */
    private void m52936Jb() {
        String strM86726Ia = C21883s.m86726Ia();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM86726Ia);
        webViewerParams.setTitle(getString(C8207R.string.group_live));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f47234i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f47234i.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m52940La(final DynamicDataInfo dynamic) {
        if (dynamic.getCircle() == null && dynamic.getCircle().getId() == null) {
            return;
        }
        int i11 = 1;
        if (dynamic.getCircle().getAttention() == 1) {
            i11 = 0;
        }
        this.f47223W.m61604a(dynamic.getCircle().getId(), i11).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52976k9(this.f48413a, dynamic, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Tb */
    public void m52952Tb(final Group group) {
        GroupAuth groupAuth = group.getGroupAuth();
        GroupListViewModel groupListViewModel = this.f47223W;
        String id2 = group.getId();
        boolean z11 = true;
        if (groupAuth.getDismiss() != 1) {
            z11 = false;
        }
        groupListViewModel.m61613j(id2, z11, group.getBbsid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52993q9(this.f48445a, group, (C32518b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wb */
    public void m52957Wb() {
        if (!isAdded() || this.f47205F == null) {
            return;
        }
        if (m52986nb()) {
            this.f47236k.setVisibility(8);
            return;
        }
        if (this.f47212M == ToolbarStyle.HIDE.ordinal()) {
            this.f47236k.setVisibility(8);
            return;
        }
        if (m53072pb()) {
            this.f47237l.setVisibility(0);
            this.f47238m.setText(getString(C8207R.string.my_group));
            this.f47238m.setTextColor(Color.parseColor("#FF333333"));
            this.f47239n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
            return;
        }
        this.f47237l.setVisibility(0);
        this.f47238m.setText(this.f47205F.getName());
        this.f47238m.setTextColor(Color.parseColor("#FF333333"));
        this.f47240o.setVisibility(8);
        this.f47239n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_toolbar_plus_24dp, 0, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j9 */
    public static /* synthetic */ void m52974j9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132376g()) {
            groupListFragment.m53053db((Data2) c32518b.f125855c, group);
            groupListFragment.f47216P0 = false;
        } else if (c32518b.m132373d()) {
            groupListFragment.f47216P0 = false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k9 */
    public static /* synthetic */ void m52976k9(GroupListFragment groupListFragment, DynamicDataInfo dynamicDataInfo, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132376g()) {
            groupListFragment.m53052cb((Result) c32518b.f125855c, dynamicDataInfo);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l9 */
    public static /* synthetic */ void m52979l9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        if (c32518b.m132376g()) {
            groupListFragment.m53055eb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: m9 */
    public static /* synthetic */ void m52981m9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            groupListFragment.f47237l.setEnabled(false);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        groupListFragment.f47237l.setEnabled(true);
        if (c32518b.m132376g()) {
            groupListFragment.m53047ab((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n9 */
    public static /* synthetic */ void m52984n9(GroupListFragment groupListFragment, DynamicDataInfo dynamicDataInfo, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132376g()) {
            groupListFragment.m53057fb((Result) c32518b.f125855c, dynamicDataInfo);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: o9 */
    public static /* synthetic */ void m52987o9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            groupListFragment.f47237l.setEnabled(false);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        groupListFragment.f47237l.setEnabled(true);
        if (c32518b.m132376g()) {
            groupListFragment.m53064jb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p9 */
    public static /* synthetic */ void m52990p9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        if (c32518b.m132376g()) {
            groupListFragment.m53055eb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q9 */
    public static /* synthetic */ void m52993q9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            groupListFragment.f47237l.setEnabled(false);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        groupListFragment.f47237l.setEnabled(true);
        if (c32518b.m132376g()) {
            groupListFragment.m53059gb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r9 */
    public static /* synthetic */ void m52995r9(GroupListFragment groupListFragment, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132376g()) {
            groupListFragment.m53061hb((Data2) c32518b.f125855c);
        } else if (c32518b.m132373d()) {
            groupListFragment.f47243r.m107021g();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: s9 */
    public static /* synthetic */ void m52997s9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            groupListFragment.f47237l.setEnabled(false);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        groupListFragment.f47237l.setEnabled(true);
        if (c32518b.m132376g()) {
            groupListFragment.m53049bb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t9 */
    public static /* synthetic */ void m52999t9(GroupListFragment groupListFragment, Group group, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132375f()) {
            groupListFragment.f47250y.setVisibility(0);
            groupListFragment.f47237l.setEnabled(false);
            return;
        }
        groupListFragment.f47250y.setVisibility(8);
        groupListFragment.f47237l.setEnabled(true);
        if (c32518b.m132376g()) {
            groupListFragment.m53066kb((Result) c32518b.f125855c, group);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: u9 */
    public static /* synthetic */ void m53001u9(GroupListFragment groupListFragment, DynamicDataInfo dynamicDataInfo, C32518b c32518b) {
        groupListFragment.getClass();
        if (c32518b.m132376g()) {
            groupListFragment.m53062ib((Result) c32518b.f125855c, dynamicDataInfo);
        } else if (c32518b.m132373d()) {
            C6518a.m23606k(groupListFragment.f47234i, C41628a.m168537a(c32518b.f125856d)).m23623s();
        }
    }

    /* renamed from: y */
    private void m53010y(final Group group) {
        String bbsid;
        if (group.getIsCheck() == 1) {
            m52972hc(group);
            return;
        }
        if (!TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        if (TextUtils.isEmpty(bbsid)) {
            this.f47223W.m61610g(group.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupListFragment.m52990p9(this.f48457a, group, (C32518b) obj);
                }
            });
        } else {
            this.f47223W.m61611h(bbsid).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.o
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    GroupListFragment.m52979l9(this.f48459a, group, (C32518b) obj);
                }
            });
        }
    }

    /* renamed from: Ab */
    public final void m53015Ab(DynamicDataInfo item) {
        Topic4Newest topic = item.getTopic();
        Group group = new Group();
        group.setId(topic.getCircleId() + "");
        group.setName(topic.getCircleName());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
        if (item.getIsRecom() == 1) {
            topicArgsBean.setExtraFrom(C10883e.f36893z);
        } else {
            topicArgsBean.setExtraFrom(C10883e.f36814A);
        }
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("topic", item.getTopic());
        bundle.putLong("topicId", item.getTopic().getId());
        bundle.putString("groupId", item.getTopic().getCircleId() + "");
        bundle.putString(C14164z.f48667f, item.getTopic().getCircleName());
        bundle.putInt("from", 5);
        if (item.getIsRecom() == 1) {
            bundle.putInt(C10883e.f36843a, C10883e.f36893z);
        } else {
            bundle.putInt(C10883e.f36843a, C10883e.f36814A);
        }
        Intent intent = new Intent(this.f47234i, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        this.f47234i.startActivity(intent);
    }

    /* renamed from: Bb */
    public final void m53016Bb(DynamicDataInfo dynamic) {
        String id2;
        String name;
        String bbsid;
        Group4Newest circle = dynamic.getCircle();
        if (circle != null) {
            id2 = circle.getId();
            bbsid = circle.getBbsid();
            name = circle.getName();
        } else {
            id2 = null;
            name = null;
            bbsid = null;
        }
        if (C26117w.m106865q(id2) && C26117w.m106865q(bbsid)) {
            id2 = dynamic.getTopic().getCircleId() + "";
            if (C26117w.m106865q(id2)) {
                return;
            }
        }
        C14125v.m54296k(getActivity(), id2, bbsid, name);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: C1 */
    public void mo52778C1(Group parent) {
        C14125v.m54298m(getActivity(), parent);
    }

    /* renamed from: Cb */
    public final void m53017Cb(DynamicDataInfo dynamic) {
        if (dynamic.getTopic() == null) {
            return;
        }
        Intent intent = new Intent(this.f47234i, (Class<?>) TopicReaderFragment.class);
        intent.putExtra("topicId", dynamic.getTopic().getId() + "");
        intent.putExtra("uuid", dynamic.getTopic().getUuid() + "");
        intent.putExtra("s_readCount", dynamic.getTopic().getS_readcount());
        intent.putExtra(C37777n.f139418q, dynamic.getTopic().getReadPersonCount());
        intent.putExtra("s_readCount", dynamic.getTopic().getS_readcount());
        intent.putExtra("bbsid", dynamic.getTopic().getBbsid());
        C37442g.m153804b(getContext(), intent);
    }

    /* renamed from: Fb */
    public final void m53019Fb(Group group) {
        C14125v.m54295j(getActivity(), group);
    }

    /* renamed from: Kb */
    public final void m53022Kb() {
        String strM86696Ga = C21883s.m86696Ga(AccountManager.m97946E().m97969F().getDxfid());
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(strM86696Ga);
        webViewerParams.setTitle(getString(C8207R.string.group_mobile_library));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f47234i, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f47234i.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: L6 */
    public void mo52781L6(Group group) {
        m53032Qa(group);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13810i
    /* renamed from: L7 */
    public void mo53023L7() {
        m53042Vb();
    }

    /* renamed from: Mb */
    public final void m53026Mb() {
        AccountManager.m97946E().m98008Y0(this, new C13774b());
    }

    /* renamed from: N8 */
    public void m53027N8(String kw2) {
        this.f47207H = kw2.trim();
        if (isAdded()) {
            m52962Zb();
        }
    }

    /* renamed from: Na */
    public final void m53028Na(final List<DynamicDataInfo> dynamicList) {
        Iterator<DynamicDataInfo> it = dynamicList.iterator();
        while (it.hasNext()) {
            this.f47213N.m64782h(it.next().getTopic().getAttachment());
        }
    }

    /* renamed from: Nb */
    public final void m53029Nb(DynamicDataInfo dynamic) {
        Topic4Newest topic = dynamic.getTopic();
        if (topic != null) {
            getContext().startActivity(C24702w.m101055b(getContext(), null, topic.getCreaterId() + ""));
        }
    }

    /* renamed from: Ob */
    public final void m53030Ob(Group group) {
        if (group.getStatus_join() != 1 && group.getIsCheck() == 1) {
            m52972hc(group);
        } else {
            m53019Fb(group);
        }
    }

    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13810i
    /* renamed from: R3 */
    public void mo53034R3(String groupId) {
        m53043Xb(groupId);
    }

    /* renamed from: Sb */
    public final void m53037Sb(final DynamicDataInfo dynamic) {
        boolean z11;
        Topic4Newest topic = dynamic.getTopic();
        GroupListViewModel groupListViewModel = this.f47223W;
        String uuid = topic.getUuid();
        if (topic.getIsPraise() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        groupListViewModel.m61612i(uuid, z11).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52984n9(this.f48449a, dynamic, (C32518b) obj);
            }
        });
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: T1 */
    public void mo52782T1(Group folder) {
        m53060gc(folder);
    }

    /* renamed from: Ta */
    public final void m53038Ta(DynamicDataInfo dynamic) {
        Topic4Newest topic = dynamic.getTopic();
        Group group = new Group();
        group.setId(topic.getCircleId() + "");
        group.setName(topic.getCircleName());
        TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 2);
        topicArgsBean.setReplyMode(true);
        if (dynamic.getIsRecom() == 1) {
            topicArgsBean.setExtraFrom(C10883e.f36893z);
        } else {
            topicArgsBean.setExtraFrom(C10883e.f36814A);
        }
        C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
        Bundle bundle = new Bundle();
        C12265d.m47318b().m47322e("topic", dynamic.getTopic());
        bundle.putLong("topicId", dynamic.getTopic().getId());
        bundle.putString("groupId", dynamic.getTopic().getCircleId() + "");
        bundle.putString(C14164z.f48667f, dynamic.getTopic().getCircleName());
        bundle.putInt("from", 2);
        bundle.putBoolean("replyMode", true);
        if (dynamic.getIsRecom() == 1) {
            bundle.putInt(C10883e.f36843a, C10883e.f36893z);
        } else {
            bundle.putInt(C10883e.f36843a, C10883e.f36814A);
        }
        Intent intent = new Intent(this.f47234i, (Class<?>) TopicBodyActivity.class);
        intent.putExtra("args", bundle);
        this.f47234i.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: W1 */
    public void mo52783W1(Group group) {
        m53068lc(group);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: a0 */
    public void mo52784a0(Group group) {
        m53010y(group);
    }

    /* renamed from: ab */
    public final void m53047ab(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47244s.m107220N();
            GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
            if (m52986nb()) {
                group.setTop(0);
            }
            this.f47248w.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: bb */
    public final void m53049bb(Result result, Group folder) {
        if (result.getStatus() == 1) {
            this.f47244s.m107220N();
            GroupManager.m53092I(this.f47234i).m53155t(this.f47234i, folder);
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13810i
    /* renamed from: c2 */
    public void mo53051c2(long topicId) {
        m53083yb(topicId);
    }

    /* renamed from: cb */
    public final void m53052cb(Result result, DynamicDataInfo dynamic) {
        if (result.getStatus() == 1) {
            List<DynamicDataInfo> list = this.f47246u.get(Long.valueOf(C14125v.m54288c(this.f47205F)));
            if (!list.isEmpty()) {
                Iterator<DynamicDataInfo> it = list.iterator();
                while (it.hasNext()) {
                    Group4Newest circle = it.next().getCircle();
                    if (C26117w.m106852d(circle.getId(), dynamic.getCircle().getId())) {
                        if (circle.getAttention() == 0) {
                            circle.setAttention(1);
                        } else {
                            circle.setAttention(0);
                        }
                    }
                }
            }
            C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
            m53080wb(this.f47205F);
            return;
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: eb */
    public final void m53055eb(Result result, Group group) {
        if (result.getStatus() == 1) {
            GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
            if (m52986nb()) {
                group.setIsFolder(0);
                group.setStatus_join(1);
                if (group.getGroupAuth() == null) {
                    group.setGroupAuth(new GroupAuth());
                }
                group.getGroupAuth().setQuit(1);
                this.f47202C0.add(group);
                this.f47248w.notifyDataSetChanged();
            }
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: fb */
    public final void m53057fb(Result result, DynamicDataInfo dynamic) {
        if (result.getStatus() == 1) {
            Topic4Newest topic = dynamic.getTopic();
            if (topic.getIsPraise() == 0) {
                GroupManager.m53092I(getActivity()).m53131c0(topic.getId());
            } else {
                GroupManager.m53092I(getActivity()).m53144n(topic.getId());
            }
            C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
            return;
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: fc */
    public final void m53058fc(final DynamicDataInfo dynamic) {
        if (dynamic.getCircle() == null && dynamic.getCircle().getId() == null) {
            return;
        }
        this.f47223W.m61605b(String.valueOf(dynamic.getTopic().getCircleId()), 0).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m53001u9(this.f48451a, dynamic, (C32518b) obj);
            }
        });
    }

    /* renamed from: gb */
    public final void m53059gb(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47244s.m107220N();
            if (m52986nb()) {
                GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
                group.setIsFolder(GroupListAdapter.f47012z);
                group.setStatus_join(0);
                group.setTop(0);
                if (group.getGroupAuth().getDismiss() == 1) {
                    Iterator<Group> it = this.f47245t.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Group next = it.next();
                        if (C26117w.m106852d(next.getId(), group.getId())) {
                            this.f47245t.remove(next);
                            break;
                        }
                    }
                }
                Iterator<Group> it2 = this.f47202C0.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Group next2 = it2.next();
                    if (C26117w.m106852d(next2.getId(), group.getId())) {
                        this.f47202C0.remove(next2);
                        break;
                    }
                }
                this.f47248w.notifyDataSetChanged();
            } else {
                GroupManager.m53092I(this.f47234i).m53155t(this.f47234i, group);
            }
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return m52946Pa();
    }

    /* renamed from: ib */
    public final void m53062ib(Result result, DynamicDataInfo dynamic) {
        if (result.getStatus() == 1) {
            m53043Xb(dynamic.getCircle().getId());
        }
    }

    /* renamed from: ic */
    public final void m53063ic(final Group group) {
        group.getGroupAuth().getDismiss();
        CustomerDialog customerDialog = new CustomerDialog(this.f47234i);
        customerDialog.m24883z(C8207R.string.sure_quit_group);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC13776c(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.course_screen_exit), new DialogInterfaceOnClickListenerC13778d(group));
        customerDialog.show();
    }

    /* renamed from: jb */
    public final void m53064jb(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47244s.m107220N();
            GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
            if (m52986nb()) {
                group.setTop(1);
            }
            this.f47248w.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: kb */
    public final void m53066kb(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f47244s.m107220N();
            GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
            if (m52986nb()) {
                group.setTop(1);
            }
            this.f47248w.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f47234i, result.getMessage()).m23623s();
    }

    /* renamed from: lc */
    public final void m53068lc(final Group group) {
        int i11;
        if (group.getTop() == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        this.f47223W.m61615l(group.getId(), i11).observe(this, new Observer() { // from class: com.chaoxing.mobile.group.branch.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                GroupListFragment.m52987o9(this.f48447a, group, (C32518b) obj);
            }
        });
    }

    /* renamed from: ob */
    public final boolean m53071ob() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Group group;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 36912) {
            if (resultCode == -1 && data != null) {
                Bundle bundleExtra = data.getBundleExtra("result");
                bundleExtra.getString("option");
                GroupManager.m53092I(this.f47234i).m53153r0(this.f47234i, (Group) bundleExtra.getParcelable("folder"), new C13783h());
                return;
            }
            return;
        }
        if (requestCode == 36913) {
            if (resultCode == -1) {
                Bundle bundleExtra2 = data.getBundleExtra("result");
                ArrayList parcelableArrayList = bundleExtra2.getParcelableArrayList("newFolderList");
                if (bundleExtra2.getBoolean("moved") || !parcelableArrayList.isEmpty()) {
                    GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 36914) {
            if (resultCode == -1 && data.getBundleExtra("result").getBoolean("changed")) {
                GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
                return;
            }
            return;
        }
        if (requestCode == 36915) {
            if (resultCode == -1) {
                GroupManager.m53092I(this.f47234i).m53128Y(this.f47234i, GroupManager.LoadMode.REFRESH);
            }
        } else if (requestCode == 32833 && resultCode == -1 && data != null && (group = (Group) data.getParcelableExtra("group")) != null) {
            m53019Fb(group);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        Group groupM53157v;
        super.onAttach(activity);
        this.f47234i = (FragmentActivity) activity;
        this.f47221U = new C13777c0(getActivity());
        Group group = (Group) getArguments().getParcelable("folder");
        this.f47204E = group;
        if (group != null && (groupM53157v = GroupManager.m53092I(activity).m53157v(this.f47204E.getId())) != null) {
            this.f47205F = groupM53157v;
        }
        this.f47249x = (int) ((C6515e.m23596a(getActivity()).getWidth() - C6514d.m23592a(getActivity(), 36.0f)) / 2.0f);
        this.f47230e = getArguments().getInt("from");
        this.f47232g = getArguments().getInt("showGroupPlaza", 0);
        this.f47231f = getArguments().getInt("showFooterTrigger");
        this.f47207H = getArguments().getString("keyword");
        this.f47212M = getArguments().getInt(f47190V0);
        if (!m52986nb()) {
            GroupManager.m53092I(activity).m53140l(this.f47221U);
            GroupManager.m53092I(activity).m53141l0(this);
        }
        GroupManager.m53092I(activity).m53145n0(this);
        this.f47213N = new C16694s1(this.f47234i, this.f47214O);
        this.f47215P = C21121d.m83436d();
        this.f47218R = C21120c.m83426a();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        if (hasPrevious()) {
            m52944Oa();
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        view.getId();
        if (view.equals(this.f47241p)) {
            m52956Wa();
        } else if (view.equals(this.f47242q)) {
            m53084zb();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f47223W = (GroupListViewModel) new ViewModelProvider(this).get(GroupListViewModel.class);
        AccountManager.m97946E().m98021l(this, this.f47228b0);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_group_list, container, false);
        if (this.f47205F == null) {
            this.f47205F = GroupManager.m53092I(this.f47234i).m53121P();
        }
        initView(viewInflate);
        AccountManager.m97946E().m98008Y0(this, new C13786k());
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        GroupManager.m53092I(getActivity()).m53135g0(this.f47221U);
        GroupManager.m53092I(getActivity()).m53136h0(this);
        GroupManager.m53092I(getActivity()).m53133e0(this);
        this.f47213N.m64790p();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f47228b0);
        super.onDestroyView();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long l11) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (CommonUtils.isFastClick()) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition instanceof Group) {
            Group group = (Group) itemAtPosition;
            if (group.getIsFolder() == -65408) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (group.getIsFolder() == 0) {
                m53019Fb(group);
            } else if (group.getIsFolder() == 1) {
                m53018Eb(group, false, true);
            } else if (group.getIsFolder() == -65409) {
                m53030Ob(group);
            } else if (group.getIsFolder() == -65410) {
                if (this.f47245t.size() == 1) {
                    m53040Ub(false);
                } else {
                    this.f47245t.clear();
                    this.f47245t.add(group);
                    this.f47248w.notifyDataSetChanged();
                }
            }
        } else if (itemAtPosition instanceof DynamicDataInfo) {
            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) itemAtPosition;
            if (dynamicDataInfo.getType() == -65411) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            m53015Ab(dynamicDataInfo);
        }
        if (m52986nb()) {
            m52992pc();
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int position, long l11) {
        Object itemAtPosition = adapterView.getItemAtPosition(position);
        if (itemAtPosition instanceof Group) {
            Group group = (Group) itemAtPosition;
            if (group.getTop() == 1 && (group.getIsFolder() == 0 || group.getIsFolder() == 1)) {
                m52959Xa(group.getTop());
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f47213N.m64791q();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (AccountManager.m97946E().m98012c0()) {
            NBSFragmentSession.fragmentResumeEnd(this);
            return;
        }
        m53065jc();
        this.f47213N.m64792r();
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

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: p8 */
    public void mo52785p8(Group group) {
        m53069mc(group);
    }

    /* renamed from: qc */
    public final void m53074qc() {
        AccountManager.m97946E().m98008Y0(this, new C13772a());
    }

    /* renamed from: rb */
    public final void m53075rb() {
        C21120c.m83426a().m83428c(this.f47234i, new C13795t());
    }

    @Override // com.chaoxing.mobile.group.branch.GroupListAdapter.InterfaceC13738b0
    /* renamed from: u1 */
    public void mo52786u1(Group group) {
        m53063ic(group);
    }

    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13810i
    /* renamed from: v4 */
    public void mo53078v4(long topicId) {
        m53083yb(topicId);
    }

    /* renamed from: wb */
    public final void m53080wb(Group folder) {
        boolean zM53025Ma = m53025Ma(folder);
        this.f47248w.notifyDataSetChanged();
        if (zM53025Ma) {
            m52989oc();
        }
    }

    @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13816o
    /* renamed from: y7 */
    public void mo53082y7(boolean refreshDynamic) {
        if (m52986nb()) {
            this.f47248w.notifyDataSetChanged();
        } else {
            m53040Ub(refreshDynamic);
        }
    }

    /* renamed from: v9 */
    public final void m53079v9(final boolean isRefreshFlower) {
    }

    /* renamed from: bc */
    public void m53050bc() {
    }
}
