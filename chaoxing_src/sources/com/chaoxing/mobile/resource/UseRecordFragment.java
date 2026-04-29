package com.chaoxing.mobile.resource;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.FragmentContainerActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.SwipeBackFragmentContainerActivity;
import com.chaoxing.mobile.bookmark.BookmarkListFragment;
import com.chaoxing.mobile.common.LabelHeader;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.recent.C20745m;
import com.chaoxing.mobile.resource.C21094d0;
import com.chaoxing.mobile.resource.C21228l;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.C26167c;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ml.C37771h;
import org.json.JSONException;
import org.json.JSONObject;
import p013ah.C0147c;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class UseRecordFragment extends BaseFragment implements View.OnClickListener, AdapterView.OnItemClickListener {

    /* renamed from: v */
    public static final int f77286v = 3841;

    /* renamed from: w */
    public static final int f77287w = 3842;

    /* renamed from: e */
    public TextView f77288e;

    /* renamed from: f */
    public Button f77289f;

    /* renamed from: g */
    public Button f77290g;

    /* renamed from: h */
    public SwipeListView f77291h;

    /* renamed from: i */
    public TextView f77292i;

    /* renamed from: j */
    public View f77293j;

    /* renamed from: k */
    public ListFooter f77294k;

    /* renamed from: l */
    public Activity f77295l;

    /* renamed from: m */
    public List<ResourceLog> f77296m;

    /* renamed from: n */
    public C21094d0 f77297n;

    /* renamed from: p */
    public C12049g f77299p;

    /* renamed from: r */
    public boolean f77301r;

    /* renamed from: o */
    public C21234p f77298o = new C21234p();

    /* renamed from: q */
    public C21094d0.c f77300q = new C21067c();

    /* renamed from: s */
    public int f77302s = 50;

    /* renamed from: t */
    public DataLoader.OnLoadingListener f77303t = new C21072h();

    /* renamed from: u */
    public C21228l.a f77304u = new C21073i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$a */
    public class C21065a implements AbsListView.OnScrollListener {
        public C21065a() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (totalItemCount <= visibleItemCount) {
                UseRecordFragment.this.f77294k.setLoadEnable(false);
            } else {
                UseRecordFragment.this.f77294k.setLoadEnable(true);
                UseRecordFragment.this.f77294k.m107019e();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$b */
    public class ViewOnClickListenerC21066b implements View.OnClickListener {
        public ViewOnClickListenerC21066b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            UseRecordFragment.this.m83104B9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$c */
    public class C21067c implements C21094d0.c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$c$a */
        public class a implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ResourceLog f77308a;

            public a(final ResourceLog val$recent) {
                this.f77308a = val$recent;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                UseRecordFragment.this.m83103A9(this.f77308a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$c$b */
        public class b implements DialogInterface.OnClickListener {
            public b() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                UseRecordFragment.this.f77291h.m107220N();
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$c$c */
        public class c implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ ResourceLog f77311a;

            public c(final ResourceLog val$log) {
                this.f77311a = val$log;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                UseRecordFragment.this.m83114N9(this.f77311a);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$c$d */
        public class d implements DialogInterface.OnClickListener {
            public d() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        }

        public C21067c() {
        }

        @Override // com.chaoxing.mobile.resource.C21094d0.c
        /* renamed from: a */
        public void mo83115a(final ResourceLog recent) {
            CustomerDialog customerDialog = new CustomerDialog(UseRecordFragment.this.getActivity());
            customerDialog.m24858C(UseRecordFragment.this.f77295l.getString(C8207R.string.record_item_del_tip));
            customerDialog.m24869N(UseRecordFragment.this.getString(C8207R.string.validate_listview_Sure), new a(recent));
            customerDialog.m24864I(UseRecordFragment.this.getString(C8207R.string.validate_listview_Cancel), new b());
            customerDialog.setCancelable(false);
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.resource.C21094d0.c
        /* renamed from: b */
        public void mo83116b(final ResourceLog log) {
            UseRecordFragment.this.f77291h.m107220N();
            if (log.getTopSign() <= 0) {
                UseRecordFragment.this.m83114N9(log);
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(UseRecordFragment.this.getActivity());
            customerDialog.m24858C("确定要取消常用吗？");
            customerDialog.setCancelable(false);
            customerDialog.m24867L(C8207R.string.f26861ok, new c(log));
            customerDialog.m24862G(C8207R.string.cancel, new d());
            customerDialog.show();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$d */
    public class RunnableC21068d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21068d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            UseRecordFragment.this.f77291h.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$e */
    public class C21069e implements C26167c.e {

        /* renamed from: a */
        public final /* synthetic */ C26167c f77314a;

        public C21069e(final C26167c val$pwMenu) {
            this.f77314a = val$pwMenu;
        }

        @Override // com.fanzhou.widget.C26167c.e
        public void onClickItem(String item) {
            if (!CommonUtils.isFastClick()) {
                this.f77314a.m107252f();
                if (C26117w.m106852d(item, UseRecordFragment.this.getString(C8207R.string.record_readbook_order))) {
                    UseRecordFragment.this.m83104B9();
                    return;
                }
                if (C26117w.m106852d(item, UseRecordFragment.this.getString(C8207R.string.record_readbook_report))) {
                    UseRecordFragment.this.m83105C9();
                } else if (C26117w.m106852d(item, UseRecordFragment.this.getString(C8207R.string.validate_cleanall))) {
                    UseRecordFragment.this.m83113L9();
                } else if (C26117w.m106852d(item, UseRecordFragment.this.getString(C8207R.string.menu_bookMark))) {
                    UseRecordFragment.this.m83110H9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$f */
    public class DialogInterfaceOnClickListenerC21070f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21070f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            UseRecordFragment.this.f77291h.m107220N();
            dialog.dismiss();
            UseRecordFragment.this.m83103A9(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$g */
    public class DialogInterfaceOnClickListenerC21071g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21071g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            UseRecordFragment.this.f77291h.m107220N();
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$h */
    public class C21072h implements DataLoader.OnLoadingListener {
        public C21072h() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
        public void onLoadingInBackground(DataLoader loader, Result result) {
            Resource resource;
            if (C26119y.m106919e0(UseRecordFragment.this.getActivity())) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            C37771h c37771hM155367z = C37771h.m155367z(UseRecordFragment.this.getActivity());
            if (!UseRecordFragment.this.f77301r) {
                c37771hM155367z.m155379i();
                UseRecordFragment.this.f77301r = true;
            }
            ArrayList<ResourceLog> arrayList2 = new ArrayList();
            arrayList2.addAll(c37771hM155367z.m155394x(AccountManager.m97946E().m97969F().getUid(), -1));
            arrayList2.addAll(c37771hM155367z.m155393w(AccountManager.m97946E().m97969F().getUid(), UseRecordFragment.this.f77302s));
            Gson gsonM166798a = C41243d.m166798a();
            for (ResourceLog resourceLog : arrayList2) {
                if (resourceLog != null && !C26117w.m106865q(resourceLog.getCataid()) && !C26117w.m106865q(resourceLog.getKey()) && !C26117w.m106865q(resourceLog.getResourceJson()) && (resource = (Resource) gsonM166798a.m107935r(resourceLog.getResourceJson(), Resource.class)) != null && !C26117w.m106865q(resource.getCataid()) && !C26117w.m106865q(resource.getContent())) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            resourceLog.setResource(resource);
                            arrayList.add(resourceLog);
                            break;
                        } else {
                            ResourceLog resourceLog2 = (ResourceLog) it.next();
                            if (!C26117w.m106852d(resourceLog2.getCataid(), resourceLog.getCataid()) || !C26117w.m106852d(resourceLog2.getKey(), resourceLog.getKey())) {
                            }
                        }
                    }
                }
            }
            result.setData(arrayList);
            result.setStatus(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$i */
    public class C21073i implements C21228l.a {
        public C21073i() {
        }

        @Override // com.chaoxing.mobile.resource.C21228l.a
        /* renamed from: a */
        public void mo83117a() {
            if (UseRecordFragment.this.isAdded() && !AccountManager.m97946E().m98012c0()) {
                UseRecordFragment.this.m83109G9(1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$j */
    public class C21074j implements DataLoader.OnLoadingListener {

        /* renamed from: a */
        public ResourceLog f77320a;

        public C21074j(ResourceLog resourceLog) {
            this.f77320a = resourceLog;
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
        public void onLoadingInBackground(DataLoader loader, Result result) throws InterruptedException {
            if (this.f77320a != null) {
                C37771h.m155367z(loader.getContext()).m155382l(AccountManager.m97946E().m97969F().getUid(), this.f77320a.getCataid(), this.f77320a.getKey());
            } else {
                C37771h.m155367z(UseRecordFragment.this.f77295l).m155385o(AccountManager.m97946E().m97969F().getUid());
            }
            result.setStatus(1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.UseRecordFragment$k */
    public class C21075k implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public ResourceLog f77322a;

        public C21075k() {
        }

        public C21075k(ResourceLog mResourceLog) {
            this.f77322a = mResourceLog;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            UseRecordFragment.this.getLoaderManager().destroyLoader(loader.getId());
            UseRecordFragment.this.f77293j.setVisibility(8);
            int id2 = loader.getId();
            if (id2 == 3841) {
                UseRecordFragment.this.m83107E9(data);
            } else {
                if (id2 != 3842) {
                    return;
                }
                UseRecordFragment.this.m83106D9(data, this.f77322a);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 == 3841) {
                DataLoader dataLoader = new DataLoader(UseRecordFragment.this.f77295l, args);
                dataLoader.setOnLoadingListener(UseRecordFragment.this.f77303t);
                return dataLoader;
            }
            if (id2 != 3842) {
                return null;
            }
            DataLoader dataLoader2 = new DataLoader(UseRecordFragment.this.getActivity(), args);
            dataLoader2.setOnLoadingListener(UseRecordFragment.this.new C21074j(this.f77322a));
            return dataLoader2;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* renamed from: G9 */
    public final void m83109G9(int mode) {
        if (mode != 1) {
            this.f77293j.setVisibility(0);
        }
        getLoaderManager().destroyLoader(f77286v);
        getLoaderManager().initLoader(f77286v, null, new C21075k());
    }

    /* renamed from: J9 */
    private void m83084J9() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(getResources().getStringArray(C8207R.array.record_popupwindow)));
        C26167c c26167c = new C26167c();
        c26167c.m107249c(getActivity(), arrayList);
        c26167c.m107257k(this.f77290g, 53);
        c26167c.m107256j(new C21069e(c26167c));
    }

    /* renamed from: M9 */
    private void m83085M9() {
        int firstVisiblePosition = this.f77291h.getFirstVisiblePosition();
        int lastVisiblePosition = this.f77291h.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f77291h.setSelection(10);
        }
        this.f77291h.postDelayed(new RunnableC21068d(), 20L);
    }

    private void initView(View contentView) {
        contentView.findViewById(C8207R.id.toolbar).setOnClickListener(this);
        this.f77288e = (TextView) contentView.findViewById(C8207R.id.tvTitle);
        this.f77289f = (Button) contentView.findViewById(C8207R.id.btnLeft);
        Button button = (Button) contentView.findViewById(C8207R.id.btnRight);
        this.f77290g = button;
        button.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f77290g.setTextSize(14.0f);
        this.f77290g.setVisibility(0);
        SwipeListView swipeListView = (SwipeListView) contentView.findViewById(C8207R.id.lv_record);
        this.f77291h = swipeListView;
        swipeListView.m107217F(SwipeListView.f100641V0);
        this.f77291h.m107073x(false);
        this.f77291h.setOnItemClickListener(this);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f77294k = listFooter;
        listFooter.setLoadEnable(false);
        this.f77291h.addFooterView(this.f77294k);
        this.f77291h.setOnScrollListener(new C21065a());
        this.f77293j = contentView.findViewById(C8207R.id.loading);
        this.f77292i = (TextView) contentView.findViewById(C8207R.id.tvTip);
        this.f77288e.setText(C8207R.string.mine_recentread);
        LabelHeader labelHeader = new LabelHeader(this.f77295l);
        labelHeader.setIcon(C8207R.drawable.ic_read_order);
        labelHeader.setLabel(getString(C8207R.string.record_readbook_order));
        labelHeader.setOnClickListener(new ViewOnClickListenerC21066b());
        this.f77296m = new ArrayList();
        C21094d0 c21094d0 = new C21094d0(this.f77295l, this.f77296m);
        this.f77297n = c21094d0;
        c21094d0.m83236j(this.f77300q);
        this.f77291h.setAdapter((BaseAdapter) this.f77297n);
        this.f77289f.setOnClickListener(this);
        this.f77290g.setOnClickListener(this);
    }

    /* renamed from: B9 */
    public final void m83104B9() {
        Intent intent = new Intent(this.f77295l, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", 1);
        intent.putExtra("url", C21883s.m87290v4());
        this.f77295l.startActivity(intent);
    }

    /* renamed from: C9 */
    public final void m83105C9() {
        Intent intent = new Intent(this.f77295l, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("useClientTool", 1);
        intent.putExtra("title", getString(C8207R.string.record_readbook_report));
        intent.putExtra("url", C21883s.m87023d7());
        this.f77295l.startActivity(intent);
    }

    /* renamed from: D9 */
    public final void m83106D9(Result result, ResourceLog resourceLog) {
        this.f77291h.m107220N();
        if (resourceLog == null) {
            m83109G9(1);
            return;
        }
        Iterator<ResourceLog> it = this.f77296m.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResourceLog next = it.next();
            if (C26117w.m106852d(next.getKey(), resourceLog.getKey()) && C26117w.m106852d(next.getCataid(), resourceLog.getCataid())) {
                it.remove();
                break;
            }
        }
        this.f77297n.notifyDataSetChanged();
    }

    /* renamed from: E9 */
    public final void m83107E9(Result result) {
        this.f77296m.clear();
        this.f77296m.addAll((Collection) result.getData());
        this.f77297n.notifyDataSetChanged();
        if (!this.f77296m.isEmpty()) {
            this.f77292i.setVisibility(8);
        } else {
            this.f77292i.setText(getString(C8207R.string.bookCollections_noherecords));
            this.f77292i.setVisibility(0);
        }
    }

    /* renamed from: H9 */
    public final void m83110H9() {
        Intent intent = new Intent(getActivity(), (Class<?>) SwipeBackFragmentContainerActivity.class);
        intent.putExtra(FragmentContainerActivity.f26332b, BookmarkListFragment.class.getName());
        this.f77295l.startActivity(intent);
    }

    /* renamed from: I9 */
    public final void m83111I9(Resource resource) {
        this.f77298o.m83857i(getContext(), this, resource);
    }

    /* renamed from: K9 */
    public final void m83112K9() {
        this.f77290g.setText(C8207R.string.validate_cleanall);
        if (!this.f77296m.isEmpty()) {
            this.f77292i.setVisibility(8);
            this.f77290g.setVisibility(0);
            this.f77290g.setTextColor(Color.parseColor(WheelView.f45509w));
            this.f77290g.setOnClickListener(this);
            return;
        }
        this.f77292i.setText(getString(C8207R.string.bookCollections_noherecords));
        this.f77292i.setVisibility(0);
        this.f77290g.setVisibility(0);
        this.f77290g.setTextColor(Color.parseColor("#999999"));
        this.f77290g.setOnClickListener(null);
    }

    /* renamed from: L9 */
    public final void m83113L9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.bookCollections_Clearallherecords));
        customerDialog.m24869N(getString(C8207R.string.validate_listview_Sure), new DialogInterfaceOnClickListenerC21070f());
        customerDialog.m24864I(getString(C8207R.string.validate_listview_Cancel), new DialogInterfaceOnClickListenerC21071g());
        customerDialog.setCancelable(false);
        customerDialog.show();
    }

    /* renamed from: A9 */
    public final void m83103A9(ResourceLog resourceLog) {
        getLoaderManager().destroyLoader(f77287w);
        getLoaderManager().initLoader(f77287w, null, new C21075k(resourceLog));
    }

    /* renamed from: F9 */
    public final DownloadTask m83108F9(ResourceLog resourceLog) {
        String str;
        String resourceJson = resourceLog.getResourceJson();
        if (!C26117w.m106867s(resourceJson)) {
            try {
                String strOptString = new JSONObject(resourceJson).optString("key");
                if (!TextUtils.isEmpty(strOptString)) {
                    String[] strArrSplit = strOptString.split("_");
                    if (strArrSplit.length > 1) {
                        str = strArrSplit[1];
                    } else {
                        str = strArrSplit[0];
                    }
                    return this.f77299p.m46450u(str);
                }
                return null;
            } catch (JSONException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return null;
    }

    /* renamed from: N9 */
    public final void m83114N9(ResourceLog log) {
        if (log.getTopSign() == 0) {
            log.setTopSign(1);
        } else {
            log.setTopSign(0);
        }
        log.setUpdateTime(System.currentTimeMillis());
        C20745m.m82080e().m82087j(getActivity(), log, log.getTopSign());
        this.f77297n.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f77295l = activity;
        C21228l.m83812a().m83814c(this.f77304u);
        this.f77299p = C12049g.m46431n(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f77289f) {
            this.f77295l.onBackPressed();
        } else if (v11 == this.f77290g) {
            m83084J9();
        } else if (v11.getId() == C8207R.id.toolbar) {
            m83085M9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_use_record, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C21228l.m83812a().m83814c(null);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        ResourceLog resourceLog = (ResourceLog) parent.getItemAtPosition(position);
        if ("100000001".equals(resourceLog.getCataid())) {
            DownloadTask downloadTaskM83108F9 = m83108F9(resourceLog);
            if (downloadTaskM83108F9 != null) {
                C0147c.m746i().m751h(this.f77295l, downloadTaskM83108F9, this.f77299p);
                C20740h.m82046l().m82052f(this.f77295l.getApplicationContext(), downloadTaskM83108F9);
            } else {
                m83111I9(resourceLog.getResource());
            }
        } else {
            this.f77298o.m83857i(getContext(), this, resourceLog.getResource());
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        m83109G9(1);
    }
}
