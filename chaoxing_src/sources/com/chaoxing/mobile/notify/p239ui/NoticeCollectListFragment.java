package com.chaoxing.mobile.notify.p239ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.InterfaceC19020b;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.Folders;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.persistence.C19075a;
import com.chaoxing.mobile.notify.widget.C19726b;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeBackLayout;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import hk.C33659h;
import hk.C33660i;
import hk.C33668q;
import ie.C33960f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p047bk.C2986a;
import p658ik.C33986h;
import p688jk.C35157c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeCollectListFragment extends BaseSearchFragment implements View.OnClickListener, ViewNoticeItem.InterfaceC19711h {

    /* renamed from: w */
    public static final String f70312w = "NoticeCollectListFragment";

    /* renamed from: x */
    public static final int f70313x = 18;

    /* renamed from: y */
    public static final int f70314y = 4000;

    /* renamed from: z */
    public static Executor f70315z = C10881c.m41482b(3, 3, 6);

    /* renamed from: h */
    public String f70316h;

    /* renamed from: i */
    public int f70317i;

    /* renamed from: j */
    public C33659h f70318j;

    /* renamed from: k */
    public List<Parcelable> f70319k = new ArrayList();

    /* renamed from: l */
    public SwipeListView f70320l;

    /* renamed from: m */
    public View f70321m;

    /* renamed from: n */
    public View f70322n;

    /* renamed from: o */
    public TextView f70323o;

    /* renamed from: p */
    public Button f70324p;

    /* renamed from: q */
    public Button f70325q;

    /* renamed from: r */
    public View f70326r;

    /* renamed from: s */
    public NoDataTipView f70327s;

    /* renamed from: t */
    public NoticeListAdapter f70328t;

    /* renamed from: u */
    public String f70329u;

    /* renamed from: v */
    public int f70330v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$a */
    public class C19217a implements InterfaceC40498c<JSONArray> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70331a;

        public C19217a(final NoticeInfo val$noticeInfo) {
            this.f70331a = val$noticeInfo;
        }

        /* renamed from: a */
        public JSONArray m75728a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONArray jSONArray = new JSONArray();
            if (this.f70331a.getIsread() == 0 || this.f70331a.getReadStatus() == 1) {
                C8814z2.m34267t(NoticeCollectListFragment.this.getContext()).m34278L(1, false);
            }
            NoticeCollectListFragment.this.m75727z9(jSONArray, this.f70331a);
            NoticeCollectListFragment.this.f70318j.m136090B0(this.f70331a, 1);
            if (this.f70331a.getFoldId() > 0) {
                NoticeCollectListFragment.this.f70318j.m136148v0(this.f70331a.getFolderId(), this.f70331a.getFoldId());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return jSONArray;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ JSONArray doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONArray jSONArrayM75728a = m75728a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return jSONArrayM75728a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$b */
    public class C19218b implements Observer<C32518b<TData<Folders>>> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70333a;

        public C19218b(final NoticeInfo val$noticeInfo) {
            this.f70333a = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<Folders>> response) {
            if (response.m132373d()) {
                NoticeCollectListFragment.this.m75717I9(this.f70333a);
                return;
            }
            if (response.m132376g()) {
                TData<Folders> tData = response.f125855c;
                if (tData == null || tData.getResult() != 1) {
                    NoticeCollectListFragment.this.m75717I9(this.f70333a);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$c */
    public class C19219c implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70335a;

        public C19219c(final NoticeInfo val$noticeInfo) {
            this.f70335a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeOperInfo noticeOperInfoM75105w = C19073m.m75081t(NoticeCollectListFragment.this.getContext()).m75105w(this.f70335a, 2);
            if (noticeOperInfoM75105w != null) {
                C33660i.m136161l(NoticeCollectListFragment.this.getContext()).m136166n(noticeOperInfoM75105w);
                C6335d.m22919d().m23008u().mo22909i(NoticeCollectListFragment.f70312w, "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$d */
    public class C19220d implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70337a;

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            int i11 = 0;
            while (true) {
                if (i11 >= NoticeCollectListFragment.this.f70319k.size()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) NoticeCollectListFragment.this.f70319k.get(i11);
                if ((parcelable instanceof NoticeInfo) && this.f70337a.getId() == ((NoticeInfo) parcelable).getId()) {
                    NoticeCollectListFragment.this.f70319k.remove(i11);
                    NoticeCollectListFragment.this.f70319k.add(i11, this.f70337a);
                    NoticeCollectListFragment.this.f70328t.notifyDataSetChanged();
                    break;
                }
                i11++;
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeCollectListFragment.f70312w, "===onReadNotice===" + this.f70337a.getId() + "---" + this.f70337a.getIsread());
            C8814z2.m34267t(NoticeCollectListFragment.this.getContext()).m34278L(1, this.f70337a.getIsread() == 0);
            if (C33960f.m137136l(NoticeCollectListFragment.this.getContext())) {
                NoticeCollectListFragment.this.m75720L9(this.f70337a);
            } else {
                NoticeCollectListFragment.this.m75718J9(this.f70337a, 1);
            }
        }

        public C19220d(final NoticeInfo val$noticeInfo) {
            this.f70337a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$e */
    public class C19221e implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70339a;

        public C19221e(final NoticeInfo val$noticeInfo) {
            this.f70339a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws SQLiteException {
            int iM136147v;
            List<NoticeInfo> listM136123h0;
            NBSRunnableInstrumentation.preRunMethod(this);
            int size = 0;
            if (this.f70339a.getIsread() == 0) {
                if (this.f70339a.getRedDot() == 1) {
                    this.f70339a.setRedDot(0);
                }
            } else {
                this.f70339a.setIsread(0);
                this.f70339a.setRedDot(0);
            }
            NoticeCollectListFragment.this.f70318j.m136144s0(this.f70339a, AccountManager.m97946E().m97969F().getPuid());
            if (this.f70339a.getFoldId() > 0) {
                if (this.f70339a.getFolderId() > 0) {
                    listM136123h0 = NoticeCollectListFragment.this.f70318j.m136137p(this.f70339a.getFoldId(), this.f70339a.getFolderId());
                } else {
                    listM136123h0 = NoticeCollectListFragment.this.f70318j.m136123h0(this.f70339a.getFoldId());
                }
                if (!C33960f.m137131g(listM136123h0)) {
                    size = listM136123h0.size();
                }
                this.f70339a.setAllCount(size);
            }
            if (this.f70339a.getFolderId() > 0) {
                iM136147v = NoticeCollectListFragment.this.f70318j.m136145u(this.f70339a.getFoldId(), this.f70339a.getFolderId());
            } else {
                iM136147v = NoticeCollectListFragment.this.f70318j.m136147v(this.f70339a.getFoldId());
            }
            this.f70339a.setUnReadCount(iM136147v);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$f */
    public class RunnableC19222f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$info;

        public RunnableC19222f(final NoticeInfo val$info) {
            this.val$info = val$info;
        }

        @Override // java.lang.Runnable
        public void run() {
            TData<String> tDataM160413a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), this.val$info.getIdCode(), this.val$info.getUuid()).execute();
                if (!c39533e0Execute.m160417g() || (tDataM160413a = c39533e0Execute.m160413a()) == null || tDataM160413a.getResult() != 1) {
                    NoticeCollectListFragment.this.m75718J9(this.val$info, 1);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$g */
    public class C19223g implements SwipeBackLayout.InterfaceC26159c {
        public C19223g() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            NoticeCollectListFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$h */
    public class C19224h implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(NoticeCollectListFragment.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(NoticeCollectListFragment.this.getActivity().getCurrentFocus());
            }
        }

        public C19224h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$i */
    public class C19225i implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19225i() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeCollectListFragment.this.m75696F9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$j */
    public class C19226j implements AdapterView.OnItemClickListener {
        public C19226j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(NoticeCollectListFragment.f70312w, "mListView onItemClick...");
            NoticeCollectListFragment.this.m31678w8();
            NoticeInfo noticeInfo = (NoticeInfo) parent.getItemAtPosition(position);
            if (noticeInfo != null) {
                NoticeCollectListFragment.this.m75716H9(noticeInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$k */
    public class ViewOnClickListenerC19227k implements View.OnClickListener {
        public ViewOnClickListenerC19227k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(NoticeCollectListFragment.this.getContext(), (Class<?>) NoticeCollectSearchActivity.class);
            Bundle arguments = NoticeCollectListFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C10883e.f36843a, NoticeCollectListFragment.this.f70317i);
            intent.putExtras(arguments);
            NoticeCollectListFragment.this.startActivityForResult(intent, 18);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$l */
    public class C19228l implements PullToRefreshListView.InterfaceC26152c {
        public C19228l() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticeCollectListFragment.this.m75696F9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$m */
    public class RunnableC19229m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19229m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeCollectListFragment.this.f70320l.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$n */
    public class DialogInterfaceOnClickListenerC19230n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70347a;

        public DialogInterfaceOnClickListenerC19230n(final NoticeInfo val$noticeInfo) {
            this.f70347a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeCollectListFragment.this.m75713C9(this.f70347a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeCollectListFragment$o */
    public class C19231o implements InterfaceC40499d<JSONArray> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70349a;

        public C19231o(final NoticeInfo val$noticeInfo) {
            this.f70349a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(JSONArray s11) {
            NoticeCollectListFragment.this.f70319k.remove(this.f70349a);
            NoticeCollectListFragment.this.f70328t.notifyDataSetChanged();
            NoticeCollectListFragment.this.m75714D9(this.f70349a, s11);
            C6518a.m23606k(NoticeCollectListFragment.this.getContext(), "操作成功").m23623s();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: B9 */
    private void m75694B9(View view) {
        this.f70322n = C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f70323o = (TextView) C6783l.m24761k(view, C8207R.id.tvTitle);
        this.f70324p = (Button) C6783l.m24761k(view, C8207R.id.btnRight2);
        this.f70325q = (Button) C6783l.m24761k(view, C8207R.id.btnLeft);
        this.f70320l = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f70321m = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f70327s = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* renamed from: E9 */
    private void m75695E9() {
        NoticeListAdapter noticeListAdapter = new NoticeListAdapter(getContext(), this.f70319k);
        this.f70328t = noticeListAdapter;
        noticeListAdapter.m75919g(4000);
        this.f70328t.m75918f(this);
        this.f70320l.setAdapter((BaseAdapter) this.f70328t);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m75696F9(boolean reload) {
        if (this.f27009e && C26117w.m106867s(this.f27011g)) {
            return;
        }
        if (reload) {
            this.f70319k.clear();
            this.f70328t.m75917e(this.f70319k);
            this.f70329u = null;
            this.f70330v = 0;
        }
        List<NoticeInfo> listM136101M = C26117w.m106867s(this.f70316h) ? this.f70318j.m136101M(this.f70329u) : this.f70318j.m136098J(this.f70316h, 4000, 0, null, this.f70330v);
        if (listM136101M != null && listM136101M.size() > 0) {
            this.f70329u = listM136101M.get(listM136101M.size() - 1).getId() + "";
            this.f70330v = this.f70330v + listM136101M.size();
            this.f70319k.addAll(listM136101M);
        }
        this.f70328t.notifyDataSetChanged();
        this.f70321m.setVisibility(8);
        this.f70327s.setVisibility(8);
        this.f70320l.m107125i();
        if (listM136101M == null || listM136101M.size() < 20) {
            this.f70320l.setHasMoreData(false);
        } else {
            this.f70320l.setHasMoreData(true);
        }
        if (!this.f70319k.isEmpty()) {
            m22178i9().postDelayed(new RunnableC19229m(), 10L);
            return;
        }
        if (C26117w.m106867s(this.f70316h)) {
            this.f70327s.setTipText(getString(C8207R.string.no_cotent));
        } else {
            this.f70327s.setTipText(getString(C25727R.string.common_no_search_result));
        }
        this.f70327s.setVisibility(0);
        this.f70320l.m107073x(false);
    }

    /* renamed from: G9 */
    public static NoticeCollectListFragment m75697G9(Bundle args) {
        NoticeCollectListFragment noticeCollectListFragment = new NoticeCollectListFragment();
        noticeCollectListFragment.setArguments(args);
        return noticeCollectListFragment;
    }

    /* renamed from: C9 */
    public final void m75713C9(final NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return;
        }
        this.f70320l.m107220N();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            C40496a.m164886b().mo31222a(new C19217a(noticeInfo)).mo31204a(this, new C19231o(noticeInfo));
        }
    }

    /* renamed from: D9 */
    public final void m75714D9(NoticeInfo noticeInfo, JSONArray sb2) {
        if (noticeInfo == null || sb2 == null) {
            return;
        }
        if (C33960f.m137136l(getContext())) {
            C19075a.m75128q().m75161k(this, null, sb2, new C19218b(noticeInfo));
        } else {
            m75717I9(noticeInfo);
        }
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: H0 */
    public void mo75715H0(NoticeInfo noticeInfo) {
        new CustomerDialog(getContext()).m24858C(getString(C8207R.string.notice_trash_delete_tip)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.delete_resource), new DialogInterfaceOnClickListenerC19230n(noticeInfo)).show();
    }

    /* renamed from: K9 */
    public final void m75719K9() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36887w);
        startActivity(intent);
    }

    /* renamed from: L9 */
    public void m75720L9(NoticeInfo info) {
        f70315z.execute(new RunnableC19222f(info));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f70316h = keyword;
        super.mo925N8(keyword);
        m75696F9(true);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: h5 */
    public void mo75722h5(final NoticeInfo noticeInfo) {
        this.f70320l.m107220N();
        C19075a.m75128q().m75155e(noticeInfo.getIdCode(), "0").observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.notify.ui.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                NoticeCollectListFragment.m75698l9(this.f71997a, noticeInfo, (C32518b) obj);
            }
        });
    }

    /* renamed from: z9 */
    public final void m75727z9(JSONArray array, NoticeInfo noticeInfo) {
        if (array == null || noticeInfo == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C33668q.f128738h, noticeInfo.getId());
            jSONObject.put("idCode", noticeInfo.getIdCode());
            jSONObject.put("sendTag", noticeInfo.getSendTag());
            array.put(jSONObject);
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22907e(f70312w, "addNoticeToArray e = " + e11);
        }
    }

    /* renamed from: A9 */
    private void m75693A9() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f70326r = viewInflate;
        if (this.f27010f != null) {
            this.f70322n.setVisibility(8);
        } else {
            this.f70320l.addHeaderView(viewInflate);
        }
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m75698l9(NoticeCollectListFragment noticeCollectListFragment, NoticeInfo noticeInfo, C32518b c32518b) {
        noticeCollectListFragment.getClass();
        if (c32518b.m132376g()) {
            C6335d.m22919d().m23008u().mo22909i(f70312w, "onUnFavorite isSuccessful");
            C6784m.m24779o(noticeCollectListFragment.f70321m, false);
            noticeInfo.setCollect("0");
            noticeInfo.setCollectTime(System.currentTimeMillis());
            C33659h.m136085t(noticeCollectListFragment.getContext()).m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            EventBus.getDefault().post(new C33986h());
            return;
        }
        if (c32518b.m132375f()) {
            C6784m.m24779o(noticeCollectListFragment.f70321m, true);
            return;
        }
        if (c32518b.m132373d()) {
            C6784m.m24779o(noticeCollectListFragment.f70321m, false);
            C6335d.m22919d().m23008u().mo22909i(f70312w, "onUnFavorite error= " + c32518b.f125856d);
        }
    }

    /* renamed from: H9 */
    public final void m75716H9(NoticeInfo noticeInfo) {
        String strM91367f = C22775j0.m91367f(getActivity(), "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (!C26117w.m106867s(strM91367f) && Integer.parseInt(strM91367f) == noticeInfo.getId()) {
            C19726b.m77693f(getActivity()).m77696g();
        }
        if (!C26117w.m106867s(noticeInfo.getSourceUrl())) {
            if (noticeInfo.getIsread() != 0 && (noticeInfo.getIsread() != 0 || noticeInfo.getRedDot() != 1)) {
                if (noticeInfo.getReadStatus() == 1) {
                    noticeInfo.setReadStatus(0);
                    this.f70318j.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                }
            } else {
                noticeInfo.setIsread(1);
                noticeInfo.setRedDot(1);
                noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                this.f70318j.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
            }
            Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle("");
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(noticeInfo.getSourceUrl());
            intent.putExtra("webViewerParams", webViewerParams);
            getActivity().startActivity(intent);
        } else {
            Intent intent2 = new Intent(getActivity(), (Class<?>) NoticeBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt("sendTag", noticeInfo.getSendTag());
            bundle.putInt(C33668q.f128738h, noticeInfo.getId());
            bundle.putInt("folderId", noticeInfo.getFolderId());
            bundle.putInt("sourceType", noticeInfo.getSourceType());
            bundle.putString("noticeUUID", noticeInfo.getUuid());
            bundle.putString("idCode", noticeInfo.getIdCode());
            intent2.putExtras(bundle);
            getActivity().startActivity(intent2);
        }
        noticeInfo.setIsread(1);
        this.f70328t.notifyDataSetChanged();
    }

    /* renamed from: I9 */
    public final void m75717I9(NoticeInfo noticeInfo) {
        C40496a.m164886b().mo31222a(new C19219c(noticeInfo)).execute();
    }

    /* renamed from: J9 */
    public final void m75718J9(NoticeInfo noticeInfo, int status) {
        NoticeOperInfo noticeOperInfoM75105w = C19073m.m75081t(getContext()).m75105w(noticeInfo, status);
        if (noticeOperInfoM75105w != null) {
            C33660i.m136161l(getContext()).m136166n(noticeOperInfoM75105w);
            C35157c.m139515a(getContext().getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: l1 */
    public void mo75724l1(NoticeInfo noticeInfo) {
        C6335d.m22919d().m23008u().mo22909i(f70312w, "onReadNotice");
        this.f70320l.m107220N();
        C40496a.m164886b().mo31222a(new C19221e(noticeInfo)).mo31204a(this, new C19220d(noticeInfo));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f70324p) {
            m75719K9();
        } else if (v11 == this.f70325q) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f70318j = C33659h.m136085t(getContext());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70316h = arguments.getString("kw");
            this.f70317i = arguments.getInt(C10883e.f36843a, 0);
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notice_collect_list, (ViewGroup) null);
        m75694B9(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19223g());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe
    public void onRefreshNoticeCollectList(C33986h event) {
        C6335d.m22919d().m23008u().mo22909i(f70312w, "onRefreshNoticeCollectList");
        m75696F9(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f70320l;
        if (swipeListView != null) {
            swipeListView.m107220N();
            NoticeListAdapter noticeListAdapter = this.f70328t;
            if (noticeListAdapter != null) {
                noticeListAdapter.notifyDataSetChanged();
            }
        }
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
        this.f70320l.setOnScrollListener(new C19224h());
        this.f70327s.m41461a();
        this.f70327s.setTipText(getString(C8207R.string.has_no_data));
        this.f70320l.mo107119c();
        m75695E9();
        this.f70320l.setLoadNextPageListener(new C19225i());
        if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 1) {
            this.f70324p.setVisibility(4);
        }
        this.f70324p.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8096R.drawable.cl_ic_write_topic_24dp, 0);
        this.f70324p.setOnClickListener(this);
        this.f70324p.setContentDescription("写通知");
        m75696F9(false);
        this.f70325q.setOnClickListener(this);
        this.f70321m.setVisibility(8);
        if (!C26117w.m106867s(this.f70316h)) {
            this.f70322n.setVisibility(8);
        } else {
            m75693A9();
        }
        this.f70320l.m107217F(SwipeListView.f100641V0);
        this.f70320l.setOnItemClickListener(new C19226j());
        View view2 = this.f70326r;
        if (view2 != null) {
            view2.setOnClickListener(new ViewOnClickListenerC19227k());
        }
        this.f70320l.setOnRefreshListener(new C19228l());
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: A1 */
    public void mo75712A1(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: b1 */
    public void mo75721b1(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: i0 */
    public void mo75723i0(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: w0 */
    public void mo75725w0(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: y4 */
    public void mo75726y4(NoticeInfo noticeInfo) {
    }
}
