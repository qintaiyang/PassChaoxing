package com.chaoxing.mobile.bookmark;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Bundle;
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
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.bookmark.C8527a;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21267t;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.jsprotocal.subject.C23218i;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.ListData;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.ListFooter;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import p1083xe.C41381a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookmarkListFragment extends BaseFragment implements DataLoader.OnCompleteListener, AdapterView.OnItemClickListener {

    /* renamed from: A */
    public static final int f27962A = 20;

    /* renamed from: v */
    public static final int f27963v = 61699;

    /* renamed from: w */
    public static final int f27964w = 61700;

    /* renamed from: x */
    public static final int f27965x = 61701;

    /* renamed from: y */
    public static final int f27966y = 61702;

    /* renamed from: z */
    public static final String f27967z = "com.chaoxing.mobile.bookmark.BookmarkListFragment.OnReflsuLocalMarkDataReceiver";

    /* renamed from: e */
    public Button f27968e;

    /* renamed from: f */
    public TextView f27969f;

    /* renamed from: g */
    public SwipeListView f27970g;

    /* renamed from: h */
    public View f27971h;

    /* renamed from: i */
    public ListFooter f27972i;

    /* renamed from: j */
    public TextView f27973j;

    /* renamed from: k */
    public View f27974k;

    /* renamed from: l */
    public Button f27975l;

    /* renamed from: m */
    public int f27976m;

    /* renamed from: o */
    public C8527a f27978o;

    /* renamed from: p */
    public C41381a f27979p;

    /* renamed from: s */
    public C8525n f27982s;

    /* renamed from: t */
    public Activity f27983t;

    /* renamed from: n */
    public List<Bookmark> f27977n = new ArrayList();

    /* renamed from: q */
    public List<Bookmark> f27980q = new ArrayList();

    /* renamed from: r */
    public List<Bookmark> f27981r = new ArrayList();

    /* renamed from: u */
    public C21234p f27984u = new C21234p();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$a */
    public class C8512a implements Comparator<Bookmark> {
        public C8512a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Bookmark lhs, Bookmark rhs) {
            return rhs.compareTo(lhs);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$b */
    public class DialogInterfaceOnClickListenerC8513b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8513b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookmarkListFragment.this.m32272x9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$c */
    public class ViewOnClickListenerC8514c implements View.OnClickListener {
        public ViewOnClickListenerC8514c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookmarkListFragment.this.m32249J9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$d */
    public class ViewOnClickListenerC8515d implements View.OnClickListener {
        public ViewOnClickListenerC8515d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookmarkListFragment.this.f27983t.onBackPressed();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$e */
    public class C8516e implements ListFooter.InterfaceC26135b {
        public C8516e() {
        }

        @Override // com.fanzhou.widget.ListFooter.InterfaceC26135b
        /* renamed from: b */
        public void mo26402b() {
            BookmarkListFragment.this.m32264A9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$f */
    public class C8517f implements AbsListView.OnScrollListener {
        public C8517f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (BookmarkListFragment.this.f27972i.getStatus() == 2) {
                if (totalItemCount <= visibleItemCount) {
                    BookmarkListFragment.this.f27972i.setLoadEnable(false);
                } else {
                    BookmarkListFragment.this.f27972i.setLoadEnable(true);
                    BookmarkListFragment.this.f27972i.m107019e();
                }
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && BookmarkListFragment.this.f27970g.getLastVisiblePosition() == BookmarkListFragment.this.f27970g.getCount() - 1) {
                BookmarkListFragment.this.f27972i.m107024j();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$g */
    public class C8518g implements C8527a.c {
        public C8518g() {
        }

        @Override // com.chaoxing.mobile.bookmark.C8527a.c
        /* renamed from: a */
        public void mo32276a(Bookmark bookmark) {
            BookmarkListFragment.this.m32270H9(bookmark);
        }

        @Override // com.chaoxing.mobile.bookmark.C8527a.c
        /* renamed from: b */
        public void mo32277b(Bookmark bookmark) {
            if (bookmark.getType() == 3 || bookmark.getType() == 4) {
                BookmarkListFragment.this.m32267E9(bookmark, true);
                return;
            }
            String jsonInfo = bookmark.getJsonInfo();
            if (!C26117w.m106865q(jsonInfo)) {
                try {
                    Resource resourceM83997d = C21267t.m83997d(new JSONObject(jsonInfo));
                    if (resourceM83997d != null) {
                        BookmarkListFragment.this.f27984u.m83857i(BookmarkListFragment.this.getContext(), BookmarkListFragment.this, resourceM83997d);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$h */
    public class ViewOnClickListenerC8519h implements View.OnClickListener {
        public ViewOnClickListenerC8519h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            BookmarkListFragment.this.m32269G9();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$i */
    public class RunnableC8520i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC8520i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BookmarkListFragment.this.f27970g.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$j */
    public class DialogInterfaceOnClickListenerC8521j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Bookmark f27993a;

        public DialogInterfaceOnClickListenerC8521j(final Bookmark val$bookmark) {
            this.f27993a = val$bookmark;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BookmarkListFragment.this.m32273y9(this.f27993a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$k */
    public class ViewOnClickListenerC8522k implements View.OnClickListener {
        public ViewOnClickListenerC8522k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            BookmarkListFragment.this.m32264A9(false);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$l */
    public final class C8523l implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Bookmark f27996a;

        public C8523l() {
        }

        public C8523l(Bookmark bookmark) {
            this.f27996a = bookmark;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(BookmarkListFragment.this.getActivity(), args);
            dataLoader.setOnCompleteListener(BookmarkListFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            int id2 = loader.getId();
            BookmarkListFragment.this.getLoaderManager().destroyLoader(id2);
            BookmarkListFragment.this.f27974k.setVisibility(8);
            BookmarkListFragment.this.m32274z9(id2, data, this.f27996a);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$m */
    public class C8524m implements LoaderManager.LoaderCallbacks<List<Bookmark>> {
        public C8524m() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<List<Bookmark>> loader, List<Bookmark> list) {
            BookmarkListFragment.this.getLoaderManager().destroyLoader(loader.getId());
            if (list != null) {
                BookmarkListFragment.this.f27981r.clear();
                if (BookmarkListFragment.this.f27977n.isEmpty()) {
                    BookmarkListFragment.this.f27981r.addAll(list);
                } else {
                    long insertTime = ((Bookmark) BookmarkListFragment.this.f27977n.get(BookmarkListFragment.this.f27977n.size() - 1)).getInsertTime();
                    if (BookmarkListFragment.this.f27976m >= 20) {
                        for (Bookmark bookmark : list) {
                            if (bookmark.getInsertTime() > insertTime) {
                                BookmarkListFragment.this.f27981r.add(bookmark);
                            }
                        }
                    } else {
                        BookmarkListFragment.this.f27981r.addAll(list);
                    }
                }
            }
            BookmarkListFragment.this.m32266D9();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<List<Bookmark>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 61701) {
                return new MarkDataLoader(BookmarkListFragment.this.getActivity());
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<List<Bookmark>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.bookmark.BookmarkListFragment$n */
    public class C8525n extends BroadcastReceiver {
        public C8525n() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BookmarkListFragment.this.m32264A9(false);
        }
    }

    /* renamed from: z9 */
    public final void m32274z9(int loaderId, Result result, Bookmark bookmark) {
        switch (loaderId) {
            case f27963v /* 61699 */:
                if (result.getStatus() == 1) {
                    ListData listData = (ListData) result.getData();
                    this.f27976m = listData.getAllCount();
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(listData.getList());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Bookmark bookmark2 = (Bookmark) it.next();
                        Iterator<Bookmark> it2 = this.f27977n.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (bookmark2.getId() == it2.next().getId()) {
                                    it.remove();
                                }
                            }
                        }
                    }
                    this.f27977n.addAll(arrayList);
                    this.f27972i.setLoadEnable(true);
                    if (this.f27977n.size() >= this.f27976m) {
                        this.f27972i.m107019e();
                    } else {
                        this.f27972i.m107021g();
                    }
                } else {
                    if (this.f27977n.isEmpty()) {
                        this.f27971h.setVisibility(0);
                        this.f27971h.setOnClickListener(new ViewOnClickListenerC8522k());
                    } else {
                        this.f27972i.m107021g();
                    }
                    C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
                }
                m32265B9();
                break;
            case f27964w /* 61700 */:
                if (result.getStatus() == 1) {
                    this.f27970g.m107220N();
                    for (Bookmark bookmark3 : this.f27977n) {
                        if (bookmark3.getId() == bookmark.getId()) {
                            this.f27977n.remove(bookmark3);
                            m32266D9();
                            break;
                        }
                    }
                    break;
                } else {
                    C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
                    break;
                }
            case 61702:
                if (result.getStatus() == 1) {
                    this.f27979p.m167638j(AccountManager.m97946E().m97969F().getPuid());
                    this.f27977n.clear();
                    this.f27981r.clear();
                    m32266D9();
                    break;
                } else {
                    C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
                    break;
                }
        }
    }

    /* renamed from: C9 */
    public static BookmarkListFragment m32248C9() {
        return new BookmarkListFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m32249J9() {
        int firstVisiblePosition = this.f27970g.getFirstVisiblePosition();
        int lastVisiblePosition = this.f27970g.getLastVisiblePosition();
        if (firstVisiblePosition == 0) {
            return;
        }
        if (lastVisiblePosition > 10) {
            this.f27970g.setSelection(10);
        }
        this.f27970g.postDelayed(new RunnableC8520i(), 20L);
    }

    private void initView(View contentView) {
        contentView.findViewById(C8207R.id.toolbar).setOnClickListener(new ViewOnClickListenerC8514c());
        Button button = (Button) contentView.findViewById(C8207R.id.btnLeft);
        this.f27968e = button;
        button.setOnClickListener(new ViewOnClickListenerC8515d());
        TextView textView = (TextView) contentView.findViewById(C8207R.id.tvTitle);
        this.f27969f = textView;
        textView.setText(getString(C8207R.string.bookmark));
        SwipeListView swipeListView = (SwipeListView) contentView.findViewById(C8207R.id.lv_bookmark);
        this.f27970g = swipeListView;
        swipeListView.m107073x(false);
        this.f27970g.m107217F(SwipeListView.f100641V0);
        ListFooter listFooter = new ListFooter(getActivity());
        this.f27972i = listFooter;
        listFooter.setLoadEnable(false);
        this.f27972i.setOnLoadMoreListener(new C8516e());
        this.f27970g.addFooterView(this.f27972i);
        this.f27970g.setOnScrollListener(new C8517f());
        this.f27970g.setOnItemClickListener(this);
        C8527a c8527a = new C8527a(getActivity(), this.f27980q);
        this.f27978o = c8527a;
        c8527a.m32290f(new C8518g());
        this.f27970g.setAdapter((BaseAdapter) this.f27978o);
        this.f27971h = contentView.findViewById(C8207R.id.reload);
        this.f27973j = (TextView) contentView.findViewById(C8207R.id.tvTip);
        this.f27974k = contentView.findViewById(C8207R.id.circle_loading);
        Button button2 = (Button) contentView.findViewById(C8207R.id.btnRight);
        this.f27975l = button2;
        button2.setTextColor(Color.parseColor("#999999"));
        this.f27975l.setText(C8207R.string.common_clear);
        this.f27975l.setOnClickListener(new ViewOnClickListenerC8519h());
        this.f27975l.setClickable(false);
        this.f27975l.setVisibility(0);
    }

    /* renamed from: A9 */
    public final void m32264A9(boolean pull) {
        this.f27971h.setVisibility(8);
        if (!pull) {
            this.f27974k.setVisibility(0);
        }
        getLoaderManager().destroyLoader(f27963v);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86730J(AccountManager.m97946E().m97969F().getUid(), (this.f27977n.size() / 20) + 1, 20));
        getLoaderManager().initLoader(f27963v, bundle, new C8523l());
    }

    /* renamed from: D9 */
    public void m32266D9() {
        this.f27980q.clear();
        this.f27980q.addAll(this.f27977n);
        this.f27980q.addAll(this.f27981r);
        m32271I9();
        if (this.f27980q.isEmpty()) {
            this.f27972i.setLoadEnable(false);
            this.f27973j.setText("暂无书签！");
            this.f27973j.setVisibility(0);
            this.f27975l.setTextColor(Color.parseColor("#999999"));
            this.f27975l.setClickable(false);
        } else {
            this.f27973j.setVisibility(8);
            if (!this.f27975l.isClickable()) {
                this.f27975l.setTextColor(Color.parseColor("#0099ff"));
                this.f27975l.setClickable(true);
            }
        }
        this.f27978o.notifyDataSetChanged();
    }

    /* renamed from: E9 */
    public final void m32267E9(Bookmark bookmark, boolean isMain) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(bookmark.getChapterName());
        if (!isMain) {
            webViewerParams.setUrl(bookmark.getChapterUrl());
        } else if (C26117w.m106867s(bookmark.getSpecialUrl())) {
            return;
        } else {
            webViewerParams.setUrl(bookmark.getSpecialUrl());
        }
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f27983t, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        intent.putExtra("isLocal", true);
        if (bookmark.getType() == 3) {
            C23218i.f85665p = false;
        } else if (bookmark.getType() == 4) {
            C23218i.f85665p = true;
        }
        this.f27983t.startActivity(intent);
    }

    /* renamed from: F9 */
    public void m32268F9() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(f27967z);
        this.f27982s = new C8525n();
        LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f27982s, intentFilter);
    }

    /* renamed from: G9 */
    public void m32269G9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_deleteallbookmark));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC8513b());
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), null);
        customerDialog.show();
    }

    /* renamed from: H9 */
    public void m32270H9(final Bookmark bookmark) {
        this.f27970g.m107220N();
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C8207R.string.something_xuexitong_deletebookmark));
        customerDialog.m24869N(getString(C8207R.string.something_xuexitong_ok), new DialogInterfaceOnClickListenerC8521j(bookmark));
        customerDialog.m24864I(getString(C8207R.string.something_xuexitong_cancle), null);
        customerDialog.show();
    }

    /* renamed from: I9 */
    public final void m32271I9() {
        Collections.sort(this.f27980q, new C8512a());
    }

    /* renamed from: B9 */
    public void m32265B9() {
        getLoaderManager().destroyLoader(f27965x);
        getLoaderManager().initLoader(f27965x, null, new C8524m());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m32264A9(false);
        m32268F9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f27983t = getActivity();
        this.f27979p = new C41381a(activity);
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        switch (loaderId) {
            case f27963v /* 61699 */:
                DataParser.parseList(context, result, Bookmark.class);
                break;
            case f27964w /* 61700 */:
                DataParser.parseResultStatus(context, result);
                break;
            case 61702:
                DataParser.parseResultStatus(context, result);
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_bookmark_list, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.f27982s != null) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f27982s);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        Bookmark bookmark = (Bookmark) parent.getItemAtPosition(position);
        if (bookmark.getType() != 3 && bookmark.getType() != 4) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUrl(bookmark.getChapterUrl());
            webViewerParams.setTitle(bookmark.getChapterName());
            webViewerParams.setUseClientTool(2);
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            Intent intent = new Intent(getActivity(), (Class<?>) WebAppCommonViewer.class);
            intent.putExtra("webViewerParams", webViewerParams);
            startActivity(intent);
        } else {
            m32267E9(bookmark, false);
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

    /* renamed from: x9 */
    public final void m32272x9() {
        getLoaderManager().destroyLoader(61702);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86887U0(AccountManager.m97946E().m97969F().getPuid()));
        getLoaderManager().initLoader(61702, bundle, new C8523l());
    }

    /* renamed from: y9 */
    public final void m32273y9(Bookmark bookmark) {
        if (bookmark.getType() != 3 && bookmark.getType() != 4) {
            this.f27974k.setVisibility(0);
            getLoaderManager().destroyLoader(f27964w);
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", C21883s.m86901V0(AccountManager.m97946E().m97969F().getUid(), Integer.parseInt(bookmark.getId())));
            getLoaderManager().initLoader(f27964w, bundle, new C8523l(bookmark));
            return;
        }
        if (this.f27979p.m167635h(bookmark.getId()) > 0) {
            this.f27981r.remove(bookmark);
            this.f27970g.m107220N();
            m32266D9();
        }
    }
}
