package com.chaoxing.mobile.resource.p246ui;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.main.p235ui.C17117e;
import com.chaoxing.mobile.main.p235ui.C17122j;
import com.chaoxing.mobile.main.p235ui.MySubDataSearchActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21080a;
import com.chaoxing.mobile.resource.C21096e0;
import com.chaoxing.mobile.resource.C21129h;
import com.chaoxing.mobile.resource.C21227k;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21248r;
import com.chaoxing.mobile.resource.C21249s;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.C21591w;
import com.chaoxing.mobile.resource.C21593y;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.flower.C21125h;
import com.chaoxing.mobile.resource.flower.SubFlowerData;
import com.chaoxing.mobile.resource.p246ui.C21561a;
import com.chaoxing.mobile.resource.p246ui.C21580t;
import com.chaoxing.mobile.resource.p246ui.C21584x;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import ml.C37773j;
import org.json.JSONObject;
import p013ah.C0147c;
import p065ce.C3185a;
import p1063wv.C41243d;
import p1161zl.C41950c;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class FolderShelfFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener, C21249s.f {

    /* renamed from: H */
    public static final String f78615H = "https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s";

    /* renamed from: I */
    public static final int f78616I = -65281;

    /* renamed from: J */
    public static final int f78617J = 65520;

    /* renamed from: K */
    public static final int f78618K = 65264;

    /* renamed from: L */
    public static final int f78619L = 1;

    /* renamed from: M */
    public static final int f78620M = 2;

    /* renamed from: N */
    public static final String f78621N = "action_broadcast_resource_refresh_folder";

    /* renamed from: A */
    public C12049g f78622A;

    /* renamed from: C */
    public boolean f78624C;

    /* renamed from: G */
    public RefreshFolderReceiver f78628G;

    /* renamed from: e */
    public TextView f78629e;

    /* renamed from: f */
    public CToolbar f78630f;

    /* renamed from: g */
    public View f78631g;

    /* renamed from: h */
    public SwipeListView f78632h;

    /* renamed from: i */
    public FolderInfo f78633i;

    /* renamed from: k */
    public C21584x f78635k;

    /* renamed from: m */
    public Activity f78637m;

    /* renamed from: n */
    public Resource f78638n;

    /* renamed from: o */
    public boolean f78639o;

    /* renamed from: p */
    public List<Group> f78640p;

    /* renamed from: q */
    public View f78641q;

    /* renamed from: r */
    public long f78642r;

    /* renamed from: s */
    public C21591w f78643s;

    /* renamed from: t */
    public C21580t f78644t;

    /* renamed from: u */
    public C21125h f78645u;

    /* renamed from: v */
    public boolean f78646v;

    /* renamed from: w */
    public ArrayList<SubFlowerData> f78647w;

    /* renamed from: y */
    public C21129h f78649y;

    /* renamed from: j */
    public List<Resource> f78634j = new ArrayList();

    /* renamed from: l */
    public C21234p f78636l = new C21234p();

    /* renamed from: x */
    public Handler f78648x = new Handler();

    /* renamed from: z */
    public boolean f78650z = false;

    /* renamed from: B */
    public C21591w.d f78623B = new C21390k();

    /* renamed from: D */
    public C21586v.x f78625D = new C21397r();

    /* renamed from: E */
    public C21584x.c0 f78626E = new C21400u();

    /* renamed from: F */
    public CToolbar.InterfaceC8173c f78627F = new C21382c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class RefreshFolderReceiver extends BroadcastReceiver {
        public RefreshFolderReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (FolderShelfFragment.this.isAdded()) {
                FolderShelfFragment folderShelfFragment = FolderShelfFragment.this;
                folderShelfFragment.m84435fa(folderShelfFragment.f78633i.getCfid());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$a */
    public class ViewOnClickListenerC21380a implements View.OnClickListener {
        public ViewOnClickListenerC21380a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            FolderShelfFragment.this.getActivity().startActivityForResult(new Intent(FolderShelfFragment.this.getActivity(), (Class<?>) MySubDataSearchActivity.class), 65520);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$b */
    public class C21381b implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (totalItemCount > visibleItemCount) {
                FolderShelfFragment.this.f78632h.m107073x(true);
                FolderShelfFragment.this.f78632h.m107075z(true, null);
            } else {
                FolderShelfFragment.this.f78632h.m107073x(false);
                FolderShelfFragment.this.f78632h.m107075z(false, null);
            }
        }

        public C21381b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$c */
    public class C21382c implements CToolbar.InterfaceC8173c {
        public C21382c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                FolderShelfFragment.this.f78637m.onBackPressed();
                return;
            }
            if (view == cToolbar.getLeftAction2()) {
                FolderShelfFragment.this.getActivity().finish();
            } else if (view != cToolbar.getRightAction() && view == cToolbar.getRightAction2()) {
                FolderShelfFragment.this.m84399U9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$d */
    public class C21383d implements C3185a.c {

        /* renamed from: a */
        public final /* synthetic */ String f78655a;

        public C21383d(final String val$item) {
            this.f78655a = val$item;
        }

        @Override // p065ce.C3185a.c
        /* renamed from: a */
        public void mo5480a(String menu) {
            if (Objects.equals(menu, this.f78655a)) {
                FolderShelfFragment.this.m84404ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$e */
    public class RunnableC21384e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21384e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            FolderShelfFragment.this.f78632h.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$f */
    public class C21385f implements C21561a.b {

        /* renamed from: a */
        public final /* synthetic */ Resource f78657a;

        public C21385f(final Resource val$resource) {
            this.f78657a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: a */
        public void mo84451a(boolean isHasRights) {
            FolderShelfFragment.this.f78631g.setVisibility(8);
            if (!isHasRights || FolderShelfFragment.this.f78636l == null) {
                return;
            }
            FolderShelfFragment.this.f78636l.m83857i(FolderShelfFragment.this.getContext(), FolderShelfFragment.this, this.f78657a);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21561a.b
        /* renamed from: b */
        public void mo84452b() {
            FolderShelfFragment.this.f78631g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$g */
    public class C21386g extends C17122j {
        public C21386g() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: f */
        public void mo66340f() {
            FolderShelfFragment.this.m84426R9(0);
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: i */
        public void mo66342i() {
            FolderShelfFragment.this.m84447va();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: j */
        public void mo66343j() {
            C21572l.m85063a(FolderShelfFragment.this.f78637m, FolderShelfFragment.this.f78633i);
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: k */
        public void mo66344k() {
            FolderShelfFragment.this.m84446ua();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: m */
        public void mo66345m() {
            FolderShelfFragment.this.m84445ta();
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: a */
        public void mo66335a() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: c */
        public void mo66337c() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: d */
        public void mo66338d() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: g */
        public void mo66284g() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: h */
        public void mo66341h() {
        }

        @Override // com.chaoxing.mobile.main.p235ui.C17122j, com.chaoxing.mobile.main.p235ui.C17117e.c
        /* renamed from: l */
        public void mo66285l() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$h */
    public class AsyncTaskC21387h extends AsyncTask<String, Void, Boolean> {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Boolean doInBackground(String[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolDoInBackground2;
        }

        public AsyncTaskC21387h() {
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Boolean doInBackground2(String... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String strM106677j = C26107m.m106677j(String.format(C40492a.m164802m2(), params[0]));
                if (strM106677j != null) {
                    Boolean boolValueOf = Boolean.valueOf(new JSONObject(strM106677j).optBoolean("succ"));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return boolValueOf;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            Boolean bool = Boolean.FALSE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean b11) {
            super.onPostExecute((AsyncTaskC21387h) b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$i */
    public class DialogInterfaceOnClickListenerC21388i implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21388i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FolderShelfFragment.this.f78632h.m107220N();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$j */
    public class DialogInterfaceOnClickListenerC21389j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f78661a;

        public DialogInterfaceOnClickListenerC21389j(final Resource val$item) {
            this.f78661a = val$item;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FolderShelfFragment.this.f78632h.m107220N();
            FolderShelfFragment.this.m84448xa(this.f78661a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$k */
    public class C21390k implements C21591w.d {
        public C21390k() {
        }

        @Override // com.chaoxing.mobile.resource.C21591w.d
        public void onUpdate() {
            if (!FolderShelfFragment.this.isAdded() || FolderShelfFragment.this.f78635k == null) {
                return;
            }
            FolderShelfFragment.this.f78635k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$l */
    public class RunnableC21391l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ List val$resourceList;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ boolean val$collected;

            public a(final boolean val$collected) {
                this.val$collected = val$collected;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!this.val$collected) {
                    FolderShelfFragment.this.m84416ra();
                } else {
                    C6518a.m23606k(FolderShelfFragment.this.f78637m, "你已全部收藏").m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21391l(final Context val$appContext, final List val$resourceList) {
            this.val$appContext = val$appContext;
            this.val$resourceList = val$resourceList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                FolderShelfFragment.this.m22178i9().post(new a(FolderShelfFragment.this.m84432ca(this.val$appContext, this.val$resourceList)));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$m */
    public class C21392m implements C21248r.a {

        /* renamed from: a */
        public final /* synthetic */ Context f78664a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$m$a */
        public class a implements C21593y.m {
            public a() {
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            /* renamed from: a */
            public void mo44122a(Result result) {
                if (FolderShelfFragment.this.isDetached()) {
                    return;
                }
                FolderShelfFragment.this.f78630f.getRightAction().setEnabled(false);
                FolderShelfFragment.this.f78635k.notifyDataSetChanged();
                FolderShelfFragment.this.f78631g.setVisibility(8);
                C6518a.m23606k(FolderShelfFragment.this.f78637m, result.getMessage()).m23623s();
            }

            @Override // com.chaoxing.mobile.resource.C21593y.m
            public void onStart() {
                FolderShelfFragment.this.f78631g.setVisibility(0);
                FolderShelfFragment.this.f78630f.getRightAction().setEnabled(false);
            }
        }

        public C21392m(final Context val$appContext) {
            this.f78664a = val$appContext;
        }

        @Override // com.chaoxing.mobile.resource.C21248r.a
        /* renamed from: a */
        public void mo51407a(Resource folder) throws Resources.NotFoundException {
            C21593y.m85385k(this.f78664a, folder, FolderShelfFragment.this.f78633i != null ? FolderShelfFragment.this.f78633i.getFolderName() : "新建文件夹", FolderShelfFragment.this.f78634j, new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$n */
    public class C21393n implements C21586v.c0 {
        public C21393n() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            if (status) {
                C6518a.m23605j(FolderShelfFragment.this.f78637m, C8207R.string.add_subscription_success).m23623s();
                if (FolderShelfFragment.this.f78646v) {
                    FolderShelfFragment.this.f78635k.notifyDataSetChanged();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: a */
        public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$o */
    public class C21394o implements C21586v.c0 {

        /* renamed from: a */
        public final /* synthetic */ Resource f78668a;

        public C21394o(final Resource val$resource) {
            this.f78668a = val$resource;
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: b */
        public void mo51414b(Context appContext, List<Resource> resourceList, boolean status, String message) {
            if (status) {
                if (C26117w.m106852d(this.f78668a.getCataid(), "100000017")) {
                    C6518a.m23606k(FolderShelfFragment.this.getActivity(), "操作成功").m23623s();
                } else if (C26117w.m106852d(this.f78668a.getCataid(), "100000001") && ResourceClassBridge.m82686e(this.f78668a.getContent()) != null && ResourceClassBridge.m82686e(this.f78668a.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                    C6518a.m23606k(FolderShelfFragment.this.getActivity(), "操作成功").m23623s();
                    Resource resource = resourceList.get(0);
                    FolderShelfFragment.this.m84428T9(resource.getCataid(), resource.getKey());
                } else {
                    C6518a.m23605j(FolderShelfFragment.this.getActivity(), C8207R.string.cancel_subscription).m23623s();
                }
                FolderShelfFragment.this.m84449ya(this.f78668a);
                if (FolderShelfFragment.this.f78646v) {
                    FolderShelfFragment.this.f78635k.notifyDataSetChanged();
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.c0
        /* renamed from: a */
        public void mo51413a(Context appContext, List<Resource> resourceList, boolean status, String message) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$p */
    public class C21395p implements C21580t.g {
        public C21395p() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21580t.g
        /* renamed from: a */
        public void mo84453a(TMsgList<Resource> result) {
            List<Resource> msg = result.getMsg();
            if (msg != null) {
                FolderShelfFragment.this.f78634j.addAll(msg);
                FolderShelfFragment.this.f78635k.notifyDataSetChanged();
                FolderShelfFragment.this.m84434ea(msg);
                FolderShelfFragment.this.m84443pa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$q */
    public class C21396q implements C21580t.f {
        public C21396q() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21580t.f
        /* renamed from: a */
        public void mo84454a(List<SubFlowerData> flowerList) {
            if (flowerList != null && !flowerList.isEmpty()) {
                FolderShelfFragment.this.f78645u.m83484g(flowerList);
            }
            FolderShelfFragment.this.f78635k.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$r */
    public class C21397r implements C21586v.x {
        public C21397r() {
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: a */
        public void mo84372a() {
            FolderShelfFragment.this.f78631g.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.resource.C21586v.x
        /* renamed from: b */
        public void mo84373b(long folderId, List<Resource> resourceList, Account user) {
            if (FolderShelfFragment.this.isDetached()) {
                resourceList.clear();
                FolderShelfFragment.this.f78624C = false;
                return;
            }
            FolderShelfFragment.this.f78631g.setVisibility(8);
            FolderShelfFragment.this.f78634j.clear();
            FolderShelfFragment.this.f78634j.addAll(resourceList);
            FolderShelfFragment.this.f78635k.notifyDataSetChanged();
            resourceList.clear();
            FolderShelfFragment.this.f78643s.m85361s(FolderShelfFragment.this.f78637m);
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(FolderShelfFragment.this.f78634j);
            arrayList.clear();
            FolderShelfFragment.this.m84443pa();
            FolderShelfFragment.this.f78624C = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$s */
    public class C21398s implements C21584x.i0 {
        public C21398s() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.i0
        /* renamed from: a */
        public boolean mo84455a() {
            if (FolderShelfFragment.this.getArguments() == null) {
                return false;
            }
            return AccountManager.m97946E().m97969F().getUid().equals(FolderShelfFragment.this.getArguments().getString("uid"));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$t */
    public class C21399t implements C21584x.g0 {
        public C21399t() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.g0
        /* renamed from: a */
        public void mo84456a(String keyId, Object resourceObj, String cataId) {
            FolderShelfFragment.this.m84440la(keyId, resourceObj, cataId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$u */
    public class C21400u implements C21584x.c0 {
        public C21400u() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.c0
        /* renamed from: a */
        public int mo84457a(long cfId) {
            return FolderShelfFragment.this.f78646v ? FolderShelfFragment.this.f78644t.m85143p(cfId) : FolderShelfFragment.this.f78643s.m85357o(cfId);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$v */
    public class C21401v implements DialogC21578r.h {
        public C21401v() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.DialogC21578r.h
        /* renamed from: a */
        public void mo44002a(long folderId, Resource folder) throws Throwable {
            FolderShelfFragment.this.f78632h.m107220N();
            if (folderId == FolderShelfFragment.this.f78633i.getCfid()) {
                return;
            }
            FolderShelfFragment.this.f78634j.remove(FolderShelfFragment.this.f78638n);
            if (FolderShelfFragment.this.isAdded()) {
                C6518a.m23606k(FolderShelfFragment.this.f78637m, "操作成功").m23623s();
            }
            FolderShelfFragment.this.f78635k.notifyDataSetChanged();
            FolderShelfFragment.this.f78638n.setCfid(folderId);
            FolderShelfFragment.this.f78638n.setOrder(C37773j.m155402w(FolderShelfFragment.this.f78637m).m155423x());
            C37773j.m155402w(FolderShelfFragment.this.f78637m).m155403A(FolderShelfFragment.this.f78638n);
            if (folderId != -1) {
                Resource resourceM155420t = C37773j.m155402w(FolderShelfFragment.this.f78637m).m155420t(AccountManager.m97946E().m97969F().getUid(), "100000017", folderId + "");
                if (resourceM155420t != null) {
                    FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resourceM155420t);
                    FolderShelfFragment.this.f78633i.setSubsCount(FolderShelfFragment.this.f78633i.getSubsCount() + 1);
                    C37773j.m155402w(FolderShelfFragment.this.f78637m).m155425z(ResourceClassBridge.m82684c(folderInfoM82692k));
                }
                FolderShelfFragment.this.f78649y.m83508c(AccountManager.m97946E().m97969F(), FolderShelfFragment.this.f78643s, folderId, FolderShelfFragment.this.f78638n);
            }
            FolderShelfFragment.this.f78633i.setSubsCount(FolderShelfFragment.this.f78633i.getSubsCount() - 1);
            C37773j.m155402w(FolderShelfFragment.this.f78637m).m155425z(ResourceClassBridge.m82684c(FolderShelfFragment.this.f78633i));
            C21096e0 c21096e0 = new C21096e0();
            c21096e0.m83250w(true);
            c21096e0.m106456f(C21883s.m86766L5(FolderShelfFragment.this.f78637m, FolderShelfFragment.this.f78638n.getCfid(), FolderShelfFragment.this.f78638n.getKey(), FolderShelfFragment.this.f78638n.getCataid()));
            C41950c.m169863q(FolderShelfFragment.this.f78637m, System.currentTimeMillis());
            C41950c.m169864r(FolderShelfFragment.this.f78637m, System.currentTimeMillis());
            FolderShelfFragment.this.m84427S9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$w */
    public class C21402w implements AdapterView.OnItemLongClickListener {
        public C21402w() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!FolderShelfFragment.this.f78646v && position - FolderShelfFragment.this.f78632h.getHeaderViewsCount() < FolderShelfFragment.this.f78634j.size()) {
                Object itemAtPosition = parent.getItemAtPosition(position);
                if (itemAtPosition instanceof Resource) {
                    FolderShelfFragment.this.m84426R9(((Resource) itemAtPosition).getTopsign() == 1 ? 1 : 0);
                }
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$x */
    public class C21403x implements C21584x.b0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$x$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                FolderShelfFragment.this.f78632h.m107220N();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.ui.FolderShelfFragment$x$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ Resource f78680a;

            public b(final Resource val$item) {
                this.f78680a = val$item;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                FolderShelfFragment.this.f78632h.m107220N();
                FolderShelfFragment.this.m84448xa(this.f78680a);
            }
        }

        public C21403x() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: b */
        public void mo84459b(int position, Resource item) {
            C21572l.m85067e(FolderShelfFragment.this.f78637m, item);
            FolderShelfFragment.this.f78632h.m107220N();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: f */
        public void mo84463f(final Resource resource) {
            if (C16758f.m64957a(FolderShelfFragment.this.getContext(), false)) {
                FolderShelfFragment.this.m84444sa(resource);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: g */
        public void mo84464g(int position, Resource item) {
            FolderShelfFragment.this.f78632h.m107220N();
            FolderShelfFragment.this.f78638n = item;
            FolderShelfFragment.this.m84436ga();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: h */
        public void mo84465h(int position, Resource item) {
            FolderShelfFragment.this.f78632h.m107220N();
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                Intent intent = new Intent(FolderShelfFragment.this.f78637m, (Class<?>) CreateFolderActivity.class);
                intent.putExtra("resFolder", item);
                Bundle bundle = new Bundle();
                bundle.putParcelable("parentFolder", FolderShelfFragment.this.f78633i);
                intent.putExtra("args", bundle);
                FolderShelfFragment.this.startActivity(intent);
            }
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: i */
        public void mo84466i(Resource item) {
            String strM87084h8;
            FolderShelfFragment.this.f78632h.m107220N();
            if (item.getTopsign() == 1) {
                item.setTopsign(0);
                strM87084h8 = C21883s.m87123k2(AccountManager.m97946E().m97969F().getUid(), item.getKey(), item.getCataid(), item.getCfid());
            } else {
                item.setTopsign(1);
                strM87084h8 = C21883s.m87084h8(AccountManager.m97946E().m97969F().getUid(), item.getKey(), item.getCataid(), item.getCfid());
            }
            if (C37773j.m155402w(FolderShelfFragment.this.f78637m).m155406D(item.getOwner(), item.getCataid(), item.getKey(), item.getTopsign())) {
                FolderShelfFragment folderShelfFragment = FolderShelfFragment.this;
                folderShelfFragment.m84435fa(folderShelfFragment.f78633i.getCfid());
            }
            FolderShelfFragment.this.m84450za(strM87084h8, null);
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: e */
        public void mo84462e(int position, final Resource item) {
            if (C26117w.m106852d(item.getCataid(), "100000017")) {
                FolderShelfFragment.this.m84442oa(item);
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(FolderShelfFragment.this.f78637m);
            String string = FolderShelfFragment.this.getString(C8207R.string.something_xuexitong_isremoveclloction, "(>﹏<)");
            if (C26117w.m106852d(item.getCataid(), "100000001") && ResourceClassBridge.m82686e(item.getContent()) != null && ResourceClassBridge.m82686e(item.getContent()).equals(AccountManager.m97946E().m97969F().getPuid())) {
                string = FolderShelfFragment.this.getString(C8207R.string.something_xuexitong_isdeleteclloction, "(>﹏<)");
            }
            customerDialog.m24858C(string);
            customerDialog.m24864I(FolderShelfFragment.this.getString(C8207R.string.something_xuexitong_cancle), new a());
            customerDialog.m24869N(FolderShelfFragment.this.getString(C8207R.string.something_xuexitong_ok), new b(item));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: a */
        public void mo84458a() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: c */
        public void mo84460c() {
        }

        @Override // com.chaoxing.mobile.resource.p246ui.C21584x.b0
        /* renamed from: d */
        public void mo84461d() {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        Resource resource;
        if (requestCode != 2 || resultCode != -1) {
            if (requestCode == 1 && resultCode == -1) {
                m84435fa(this.f78633i.getCfid());
                return;
            }
            if (requestCode != 65520 || resultCode != -1 || data == null || (bundleExtra = data.getBundleExtra("data")) == null || (resource = (Resource) bundleExtra.getParcelable("resource")) == null) {
                return;
            }
            m84438ja(resource);
            return;
        }
        this.f78632h.m107220N();
        FolderInfo folderInfo = (FolderInfo) data.getParcelableExtra("folder");
        if (folderInfo.getCfid() == this.f78633i.getCfid()) {
            return;
        }
        this.f78634j.remove(this.f78638n);
        this.f78635k.notifyDataSetChanged();
        this.f78638n.setCfid(folderInfo.getCfid());
        this.f78638n.setOrder(C37773j.m155402w(this.f78637m).m155423x());
        C37773j.m155402w(this.f78637m).m155403A(this.f78638n);
        folderInfo.setSubsCount(folderInfo.getSubsCount() + 1);
        C37773j.m155402w(this.f78637m).m155425z(ResourceClassBridge.m82684c(folderInfo));
        FolderInfo folderInfo2 = this.f78633i;
        folderInfo2.setSubsCount(folderInfo2.getSubsCount() - 1);
        C37773j.m155402w(this.f78637m).m155425z(ResourceClassBridge.m82684c(this.f78633i));
        C21096e0 c21096e0 = new C21096e0();
        c21096e0.m83250w(true);
        c21096e0.m106456f(C21883s.m86766L5(this.f78637m, this.f78638n.getCfid(), this.f78638n.getKey(), this.f78638n.getCataid()));
        C41950c.m169863q(this.f78637m, System.currentTimeMillis());
        C41950c.m169864r(this.f78637m, System.currentTimeMillis());
        m84427S9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m84399U9() {
        Resource resource = new Resource();
        resource.setContent(C41243d.m166798a().m107913D(this.f78633i));
        resource.setCataid("100000017");
        m84429V9(resource);
    }

    /* renamed from: Y9 */
    private String m84400Y9(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: Z9 */
    public static FolderShelfFragment m84401Z9(FolderInfo folder, ArrayList<Resource> resources, ArrayList<Group> groups) {
        FolderShelfFragment folderShelfFragment = new FolderShelfFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", folder);
        if (resources != null) {
            bundle.putParcelableArrayList("resources", resources);
        }
        if (groups != null) {
            bundle.putParcelableArrayList("groups", groups);
        }
        folderShelfFragment.setArguments(bundle);
        return folderShelfFragment;
    }

    /* renamed from: aa */
    private void m84402aa() {
        FolderInfo folderInfo = this.f78633i;
        if (folderInfo == null) {
            throw new NullPointerException("folder must not be null ... ");
        }
        this.f78630f.setTitle(folderInfo.getFolderName());
        C21584x c21584x = new C21584x(this.f78637m, this.f78634j);
        this.f78635k = c21584x;
        c21584x.m85180H(this.f78646v);
        this.f78635k.m85196X(new C21398s());
        this.f78635k.m85185M(this.f78626E);
        ArrayList parcelableArrayList = getArguments().getParcelableArrayList("groups");
        this.f78640p = parcelableArrayList;
        this.f78635k.m85197Y(parcelableArrayList);
        this.f78635k.m85182J(true);
        this.f78635k.m85181I(getArguments().getBoolean("isHisSubscripe", false));
        this.f78635k.m85188P(new C21403x());
        this.f78635k.m85193U(this.f78645u);
        if (!this.f78646v) {
            this.f78635k.m85191S(new C21399t());
        }
        this.f78632h.setAdapter((BaseAdapter) this.f78635k);
    }

    /* renamed from: ba */
    private void m84403ba(View rootView) {
        CToolbar cToolbar = (CToolbar) rootView.findViewById(C8207R.id.toolbar);
        this.f78630f = cToolbar;
        cToolbar.setOnClickListener(this);
        this.f78630f.setOnActionClickListener(this.f78627F);
        this.f78629e = (TextView) rootView.findViewById(C8207R.id.tvTip);
        this.f78630f.getRightAction2().setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.group_shared, 0, 0, 0);
        this.f78630f.getRightAction2().setVisibility(0);
        this.f78630f.getRightAction().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f78630f.getRightAction().setVisibility(8);
        this.f78630f.getLeftAction2().setVisibility(8);
        if (this.f78646v) {
            this.f78630f.getLeftAction2().setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_clear_gray_24dp, 0, 0, 0);
            this.f78630f.getLeftAction2().setVisibility(0);
        }
        View viewFindViewById = rootView.findViewById(C8207R.id.pbWait);
        this.f78631g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.lvFolder);
        this.f78632h = swipeListView;
        swipeListView.m107073x(false);
        this.f78632h.m107217F(this.f78639o ? SwipeListView.f100641V0 : SwipeListView.f100639C0);
        this.f78632h.setOnItemLongClickListener(new C21402w());
        this.f78632h.setOnItemClickListener(this);
        if (!this.f78646v) {
            View viewInflate = LayoutInflater.from(this.f78637m).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
            viewInflate.setOnClickListener(new ViewOnClickListenerC21380a());
            this.f78632h.addHeaderView(viewInflate);
        }
        this.f78632h.setOnScrollListener(new C21381b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m84404ha() {
        if (this.f78634j.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f78634j);
        new Thread(new RunnableC21391l(getContext().getApplicationContext(), arrayList)).start();
    }

    /* renamed from: na */
    private void m84410na() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f78621N);
        this.f78628G = new RefreshFolderReceiver();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f78628G, intentFilter);
    }

    /* renamed from: qa */
    private void m84414qa(View view) throws Resources.NotFoundException {
        if (!this.f78646v) {
            m84439ka(view);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(ResourceSelectorFragment.f79087X0);
        this.f78630f.m31338d(view, arrayList, new C21383d(ResourceSelectorFragment.f79087X0));
    }

    /* renamed from: wa */
    private void m84422wa() {
        int firstVisiblePosition = this.f78632h.getFirstVisiblePosition();
        int lastVisiblePosition = this.f78632h.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f78632h.setSelection(10);
        }
        this.f78632h.postDelayed(new RunnableC21384e(), 20L);
    }

    /* renamed from: S9 */
    public final void m84427S9() {
        long jM169852f = C41950c.m169852f(this.f78637m);
        if (jM169852f != this.f78642r) {
            FolderInfo folderInfo = this.f78633i;
            if (folderInfo != null) {
                m84435fa(folderInfo.getCfid());
            }
            this.f78642r = jM169852f;
        }
    }

    /* renamed from: T9 */
    public final void m84428T9(String cataId, String key) {
        if (!"100000001".equals(cataId) || key == null) {
            return;
        }
        String strM84400Y9 = m84400Y9(key);
        String absolutePath = new File(C12046d.m46428c(getContext()).getDirectory(), strM84400Y9 + ".zip").getAbsolutePath();
        File file = new File(C12046d.m46429d(getContext()).getDirectory(), strM84400Y9);
        File file2 = new File(absolutePath);
        if (file.exists()) {
            C22784o.m91409i(file);
        }
        if (file2.exists()) {
            file2.delete();
        }
    }

    /* renamed from: V9 */
    public final void m84429V9(Resource resource) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(11);
        sourceData.setResource(resource);
        Account account = new Account();
        account.setUid(resource.getOwner());
        if (!C26117w.m106865q(account.getUid())) {
            sourceData.setUser(account);
        }
        C13449m.m51823M(this.f78637m, sourceData);
    }

    /* renamed from: W9 */
    public final View m84430W9() {
        if (this.f78641q == null) {
            this.f78641q = ((ViewGroup) this.f78637m.getWindow().getDecorView()).getChildAt(0);
        }
        return this.f78641q;
    }

    /* renamed from: X9 */
    public FolderInfo m84431X9() {
        return this.f78633i;
    }

    /* renamed from: fa */
    public void m84435fa(long folderId) {
        if (this.f78624C) {
            return;
        }
        this.f78624C = true;
        C21586v.m85230F().m85260O(getActivity(), folderId, this.f78625D);
    }

    /* renamed from: ga */
    public final void m84436ga() {
        C21080a c21080a = new C21080a(getActivity());
        c21080a.m83133e(C8207R.string.sub_moveToFolder);
        c21080a.m83132d(new C21401v());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f78638n);
        c21080a.m83136h(this.f78638n.getCfid(), -1L, false, true, arrayList);
    }

    /* renamed from: ia */
    public final void m84437ia(Resource resource) {
        FolderShelfFragment folderShelfFragment = new FolderShelfFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("folder", ResourceClassBridge.m82692k(resource));
        bundle.putBoolean("isCanOperate", false);
        bundle.putBoolean("isHisSubscripe", true);
        folderShelfFragment.setArguments(bundle);
        HubFragment hubFragment = (HubFragment) getParentFragment();
        if (hubFragment != null) {
            hubFragment.m22179j9(folderShelfFragment);
        }
    }

    /* renamed from: ja */
    public final void m84438ja(final Resource resource) {
        DownloadTask downloadTaskM84433da;
        if (this.f78636l == null) {
            C21561a c21561a = new C21561a(this.f78637m, getLoaderManager(), C21883s.m86613B2(resource.getKey(), resource.getCataid()));
            c21561a.m85057e(new C21385f(resource));
            c21561a.m85056d();
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000002")) {
            C41950c.m169863q(this.f78637m, System.currentTimeMillis());
            C41950c.m169864r(this.f78637m, System.currentTimeMillis());
        }
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            if (this.f78646v) {
                m84437ia(resource);
            } else {
                this.f78636l.m83857i(getContext(), this, resource);
            }
        } else if (!"100000001".equals(resource.getCataid()) || (downloadTaskM84433da = m84433da(resource)) == null) {
            this.f78636l.m83857i(getContext(), this, resource);
        } else {
            C0147c.m746i().m751h(this.f78637m, downloadTaskM84433da, this.f78622A);
            C20740h.m82046l().m82052f(this.f78637m.getApplicationContext(), downloadTaskM84433da);
        }
        this.f78650z = true;
    }

    /* renamed from: ka */
    public final void m84439ka(View v11) throws Resources.NotFoundException {
        C17117e c17117e = new C17117e(getActivity());
        c17117e.m66329e(C8207R.array.my_folder_options);
        c17117e.m66330f(new C21386g());
        c17117e.m66333i(v11);
    }

    /* renamed from: oa */
    public final void m84442oa(final Resource item) {
        int iMo84457a = this.f78626E.mo84457a(((FolderInfo) item.getContents()).getCfid());
        if (iMo84457a <= 0) {
            this.f78632h.m107220N();
            m84448xa(item);
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f78637m);
        customerDialog.m24858C("该文件夹有" + iMo84457a + "个收藏，是否全部删除？");
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21388i());
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21389j(item));
        customerDialog.show();
    }

    /* renamed from: pa */
    public final void m84443pa() {
        if (this.f78634j.isEmpty()) {
            this.f78629e.setVisibility(0);
        } else {
            this.f78629e.setVisibility(8);
        }
    }

    /* renamed from: za */
    public final void m84450za(String url, Map<String, String> pairs) {
        C21227k c21227k = new C21227k(this.f78637m);
        if (pairs != null) {
            c21227k.m83811v(pairs);
        }
        c21227k.m106456f(url);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m84416ra() {
        C21248r.m83930a(getActivity(), new C21392m(getContext().getApplicationContext()));
    }

    /* renamed from: R9 */
    public final void m84426R9(int editMode) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        Intent intent = new Intent(this.f78637m, (Class<?>) FragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, EditSubResourceFragment.class);
        Bundle bundle = new Bundle();
        bundle.putLong("folderId", this.f78633i.getCfid());
        bundle.putInt("editMode", editMode);
        intent.putExtra("extras", bundle);
        getActivity().startActivity(intent);
    }

    /* renamed from: ca */
    public boolean m84432ca(Context context, List<Resource> resourceList) {
        for (Resource resource : resourceList) {
            if (!C26117w.m106852d(resource.getCataid(), "100000017") && !C37773j.m155402w(context).m155416p(AccountManager.m97946E().m97969F().getUid(), resource.getCataid(), resource.getKey())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: da */
    public final DownloadTask m84433da(Resource resourceLog) {
        String str;
        String key = resourceLog.getKey();
        if (!TextUtils.isEmpty(key)) {
            String[] strArrSplit = key.split("_");
            if (strArrSplit.length > 1) {
                str = strArrSplit[1];
            } else {
                str = strArrSplit[0];
            }
            return this.f78622A.m46450u(str);
        }
        return null;
    }

    /* renamed from: ea */
    public final void m84434ea(List<Resource> resources) {
        C21580t.m85134m().m85140l(resources, new C21396q());
    }

    /* renamed from: la */
    public final void m84440la(String keyId, Object resourceObj, String cataId) {
        String channel;
        if (C26117w.m106865q(keyId)) {
            return;
        }
        if (resourceObj instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) resourceObj;
            if (appInfo.getCataId().equals("100000001")) {
                keyId = keyId.substring(5);
            }
            channel = appInfo.getName();
        } else if (resourceObj instanceof RssChannelInfo) {
            channel = ((RssChannelInfo) resourceObj).getChannel();
        } else {
            channel = "";
        }
        String str = String.format("https://yz4.chaoxing.com/circlemarket/relative?resourceId=%s&cataid=%s", keyId, cataId);
        Intent intent = new Intent(this.f78637m, (Class<?>) WebAppCommonViewer.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(str);
        if (!C26117w.m106865q(channel)) {
            webViewerParams.setTitle(channel);
        }
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: ma */
    public final void m84441ma(final Resource item) {
        new AsyncTaskC21387h().execute(((Clazz) ResourceClassBridge.m82675A(item)).f23564id);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (this.f78646v) {
            C21580t.m85134m().m85142o(new C21395p(), this.f78633i.getCfid());
        } else {
            m84410na();
            m84435fa(this.f78633i.getCfid());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f78637m = activity;
        this.f78645u = new C21125h(activity);
        this.f78649y = new C21129h(this.f78637m);
        C21249s.m83936c().m83940g(this);
        this.f78642r = C41950c.m169852f(this.f78637m);
        C21591w c21591wM85350n = C21591w.m85350n();
        this.f78643s = c21591wM85350n;
        c21591wM85350n.m85365w(this.f78623B);
        this.f78622A = C12049g.m46431n(activity);
        this.f78644t = C21580t.m85134m();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.toolbar) {
            m84422wa();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View view = getView();
        if (view == null) {
            view = inflater.inflate(C8207R.layout.folder_shelf_layout, container, false);
            FolderInfo folderInfo = (FolderInfo) getArguments().getParcelable("folder");
            this.f78633i = folderInfo;
            if (folderInfo == null) {
                C6518a.m23606k(this.f78637m, "文件夹信息不能为空").m23623s();
                NBSFragmentSession.fragmentOnCreateViewEnd(this);
                return view;
            }
            this.f78639o = getArguments().getBoolean("isCanOperate", true);
            this.f78646v = getArguments().getBoolean("isHisSubscripe", false);
            m84403ba(view);
            m84402aa();
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.f78628G != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f78628G);
        }
        C21249s.m83936c().m83939f(this);
        C21591w c21591w = this.f78643s;
        if (c21591w != null) {
            c21591w.m85364v(this.f78623B);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        int headerViewsCount = position - this.f78632h.getHeaderViewsCount();
        if (headerViewsCount >= 0 && headerViewsCount < this.f78634j.size()) {
            m84438ja(this.f78634j.get(headerViewsCount));
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f78639o) {
            m84427S9();
        } else {
            this.f78635k.notifyDataSetChanged();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.chaoxing.mobile.resource.C21249s.f
    /* renamed from: s8 */
    public void mo83945s8() {
        if (isAdded() && !this.f78646v) {
            m84435fa(this.f78633i.getCfid());
        }
    }

    /* renamed from: sa */
    public final void m84444sa(final Resource resource) {
        C21586v.m85230F().m85280i0(getActivity(), resource, new C21393n());
    }

    /* renamed from: ta */
    public final void m84445ta() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        Intent intent = new Intent(this.f78637m, (Class<?>) WebAppCommonViewer.class);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUseClientTool(2);
        webViewerParams.setUrl(C40492a.m164795l0());
        webViewerParams.setTitle("新建课程");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cfid", this.f78633i.getCfid());
            webViewerParams.setExtras(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        intent.putExtra("webViewerParams", webViewerParams);
    }

    /* renamed from: ua */
    public final void m84446ua() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateFolderActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("parentFolder", this.f78633i);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: va */
    public final void m84447va() {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateSubjectActivity.class);
        intent.putExtra("type", CreateSubjectActivity.f78502A);
        intent.putExtra("folderId", this.f78633i.getCfid() + "");
        startActivity(intent);
    }

    /* renamed from: xa */
    public final void m84448xa(final Resource resource) {
        C21586v.m85230F().m85285n0(getActivity(), resource, new C21394o(resource));
    }

    /* renamed from: ya */
    public final void m84449ya(Resource resource) {
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        folderInfoM82692k.setSubsCount(folderInfoM82692k.getSubsCount() - 1);
        C37773j.m155402w(this.f78637m).m155425z(ResourceClassBridge.m82684c(folderInfoM82692k));
    }
}
