package com.chaoxing.mobile.notify.p239ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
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
import ax.C2815a;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.res.C6447R;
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
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.InterfaceC19020b;
import com.chaoxing.mobile.notify.IssuingArray;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.bean.ExtendParam;
import com.chaoxing.mobile.notify.bean.NoticeOperInfo;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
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
import p658ik.C33991m;
import p688jk.C35157c;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import retrofit2.C39533e0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeTrashListFragment extends BaseSearchFragment implements View.OnClickListener, ViewNoticeItem.InterfaceC19711h {

    /* renamed from: A */
    public static final int f71068A = 4001;

    /* renamed from: B */
    public static final int f71069B = 24;

    /* renamed from: C */
    public static Executor f71070C = C10881c.m41482b(3, 3, 6);

    /* renamed from: y */
    public static final String f71071y = "NoticeTrashListFragment";

    /* renamed from: z */
    public static final int f71072z = 18;

    /* renamed from: h */
    public String f71073h;

    /* renamed from: i */
    public C33659h f71074i;

    /* renamed from: j */
    public List<Parcelable> f71075j = new ArrayList();

    /* renamed from: k */
    public SwipeListView f71076k;

    /* renamed from: l */
    public View f71077l;

    /* renamed from: m */
    public View f71078m;

    /* renamed from: n */
    public TextView f71079n;

    /* renamed from: o */
    public Button f71080o;

    /* renamed from: p */
    public Button f71081p;

    /* renamed from: q */
    public Button f71082q;

    /* renamed from: r */
    public View f71083r;

    /* renamed from: s */
    public NoDataTipView f71084s;

    /* renamed from: t */
    public NoticeListAdapter f71085t;

    /* renamed from: u */
    public int f71086u;

    /* renamed from: v */
    public int f71087v;

    /* renamed from: w */
    public String f71088w;

    /* renamed from: x */
    public int f71089x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$a */
    public class C19412a extends C2815a<ArrayList<NoticePersonnelInfo>> {
        public C19412a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$b */
    public class RunnableC19413b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19413b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeTrashListFragment.this.f71076k.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$c */
    public class C19414c implements AdapterView.OnItemLongClickListener {
        public C19414c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            NoticeInfo noticeInfo = (NoticeInfo) adapterView.getItemAtPosition(i11);
            int id2 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= NoticeTrashListFragment.this.f71075j.size()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) NoticeTrashListFragment.this.f71075j.get(i12);
                if ((parcelable instanceof NoticeInfo) && ((NoticeInfo) parcelable).equals(noticeInfo)) {
                    NoticeTrashListFragment.this.f71086u = i12;
                    break;
                }
                i12++;
            }
            NoticeTrashListFragment.this.f71087v = view.getTop();
            if (noticeInfo != null) {
                id2 = noticeInfo.getId();
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeTrashListFragment.f71071y, "onItemLongClick mLongClickDataIndex = " + NoticeTrashListFragment.this.f71086u + ",mScrollOffset= " + NoticeTrashListFragment.this.f71087v + "noticeId= " + id2);
            NoticeTrashListFragment.this.m76538B9(id2);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$d */
    public class DialogInterfaceOnClickListenerC19415d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71092a;

        public DialogInterfaceOnClickListenerC19415d(final NoticeInfo val$noticeInfo) {
            this.f71092a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeTrashListFragment.this.m76539C9(this.f71092a, 0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$e */
    public class C19416e implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ int f71094a;

        /* renamed from: b */
        public final /* synthetic */ NoticeInfo f71095b;

        public C19416e(final int val$type, final NoticeInfo val$noticeInfo) {
            this.f71094a = val$type;
            this.f71095b = val$noticeInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> response) throws InterruptedException {
            if (response.m132373d()) {
                C6784m.m24779o(NoticeTrashListFragment.this.f71077l, false);
                return;
            }
            if (response.m132376g()) {
                C6784m.m24779o(NoticeTrashListFragment.this.f71077l, false);
                TData<String> tData = response.f125855c;
                if (tData != null) {
                    if (tData.getResult() != 1) {
                        C6518a.m23606k(NoticeTrashListFragment.this.getContext(), tData.getErrorMsg()).m23623s();
                        return;
                    }
                    int i11 = this.f71094a;
                    if (i11 == 0) {
                        C6335d.m22919d().m23008u().mo22909i(NoticeTrashListFragment.f71071y, this.f71095b.getSendTag() + " = DELETE_TYPE_DELETE = " + this.f71095b.getId());
                        NoticeTrashListFragment.this.f71074i.m136126j(this.f71095b);
                        if (this.f71095b.getIsread() == 0 || this.f71095b.getReadStatus() == 1) {
                            C8814z2.m34267t(NoticeTrashListFragment.this.getContext()).m34278L(1, false);
                        }
                    } else if (i11 == 1) {
                        C6335d.m22919d().m23008u().mo22909i(NoticeTrashListFragment.f71071y, this.f71095b.getSendTag() + " = updateToRecycle 恢复 = " + this.f71095b.getId());
                        NoticeTrashListFragment.this.f71074i.m136090B0(this.f71095b, 0);
                        if (this.f71095b.getIsread() == 0 || this.f71095b.getReadStatus() == 1) {
                            C8814z2.m34267t(NoticeTrashListFragment.this.getContext()).m34278L(1, true);
                        }
                    }
                    if (this.f71095b.getFoldId() > 0) {
                        NoticeTrashListFragment.this.f71074i.m136148v0(this.f71095b.getFolderId(), this.f71095b.getFoldId());
                    }
                    NoticeTrashListFragment.this.f71075j.remove(this.f71095b);
                    NoticeTrashListFragment.this.f71085t.notifyDataSetChanged();
                    EventBus.getDefault().post(new C33991m(this.f71094a));
                    C6518a.m23606k(NoticeTrashListFragment.this.getContext(), "操作成功").m23623s();
                    return;
                }
                return;
            }
            if (response.m132375f()) {
                C6784m.m24779o(NoticeTrashListFragment.this.f71077l, true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$f */
    public class C19417f implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71097a;

        public C19417f(final NoticeInfo val$noticeInfo) {
            this.f71097a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeOperInfo noticeOperInfoM75105w = C19073m.m75081t(NoticeTrashListFragment.this.getContext()).m75105w(this.f71097a, 2);
            if (noticeOperInfoM75105w != null) {
                C33660i.m136161l(NoticeTrashListFragment.this.getContext()).m136166n(noticeOperInfoM75105w);
                C6335d.m22919d().m23008u().mo22909i(NoticeTrashListFragment.f71071y, "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$g */
    public class DialogInterfaceOnClickListenerC19418g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71099a;

        public DialogInterfaceOnClickListenerC19418g(final NoticeInfo val$noticeInfo) {
            this.f71099a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoticeTrashListFragment.this.m76539C9(this.f71099a, 1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$h */
    public class C19419h implements InterfaceC40499d<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71101a;

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            int i11 = 0;
            while (true) {
                if (i11 >= NoticeTrashListFragment.this.f71075j.size()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) NoticeTrashListFragment.this.f71075j.get(i11);
                if ((parcelable instanceof NoticeInfo) && this.f71101a.getId() == ((NoticeInfo) parcelable).getId()) {
                    NoticeTrashListFragment.this.f71075j.remove(i11);
                    NoticeTrashListFragment.this.f71075j.add(i11, this.f71101a);
                    NoticeTrashListFragment.this.f71085t.notifyDataSetChanged();
                    break;
                }
                i11++;
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeTrashListFragment.f71071y, "===onReadNotice===" + this.f71101a.getId() + "---" + this.f71101a.getIsread());
            C8814z2.m34267t(NoticeTrashListFragment.this.getContext()).m34278L(1, this.f71101a.getIsread() == 0);
            if (C33960f.m137136l(NoticeTrashListFragment.this.getContext())) {
                NoticeTrashListFragment.this.m76541L9(this.f71101a);
            } else {
                NoticeTrashListFragment.this.m76521J9(this.f71101a, 1);
            }
        }

        public C19419h(final NoticeInfo val$noticeInfo) {
            this.f71101a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$i */
    public class C19420i implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f71103a;

        public C19420i(final NoticeInfo val$noticeInfo) {
            this.f71103a = val$noticeInfo;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws SQLiteException {
            int iM136147v;
            List<NoticeInfo> listM136123h0;
            NBSRunnableInstrumentation.preRunMethod(this);
            int size = 0;
            if (this.f71103a.getIsread() == 0) {
                if (this.f71103a.getRedDot() == 1) {
                    this.f71103a.setRedDot(0);
                }
            } else {
                this.f71103a.setIsread(0);
                this.f71103a.setRedDot(0);
            }
            NoticeTrashListFragment.this.f71074i.m136144s0(this.f71103a, AccountManager.m97946E().m97969F().getPuid());
            if (this.f71103a.getFoldId() > 0) {
                if (this.f71103a.getFolderId() > 0) {
                    listM136123h0 = NoticeTrashListFragment.this.f71074i.m136137p(this.f71103a.getFoldId(), this.f71103a.getFolderId());
                } else {
                    listM136123h0 = NoticeTrashListFragment.this.f71074i.m136123h0(this.f71103a.getFoldId());
                }
                if (!C33960f.m137131g(listM136123h0)) {
                    size = listM136123h0.size();
                }
                this.f71103a.setAllCount(size);
            }
            if (this.f71103a.getFolderId() > 0) {
                iM136147v = NoticeTrashListFragment.this.f71074i.m136145u(this.f71103a.getFoldId(), this.f71103a.getFolderId());
            } else {
                iM136147v = NoticeTrashListFragment.this.f71074i.m136147v(this.f71103a.getFoldId());
            }
            this.f71103a.setUnReadCount(iM136147v);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$j */
    public class RunnableC19421j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoticeInfo val$info;

        public RunnableC19421j(final NoticeInfo val$info) {
            this.val$info = val$info;
        }

        @Override // java.lang.Runnable
        public void run() {
            TData<String> tDataM160413a;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C39533e0<TData<String>> c39533e0Execute = ((InterfaceC19020b) C32535s.m132434f(C2986a.f3180f).m160426g(InterfaceC19020b.class)).m74863e(AccountManager.m97946E().m97969F().getPuid(), this.val$info.getIdCode(), this.val$info.getUuid()).execute();
                if (!c39533e0Execute.m160417g() || (tDataM160413a = c39533e0Execute.m160413a()) == null || tDataM160413a.getResult() != 1) {
                    NoticeTrashListFragment.this.m76521J9(this.val$info, 1);
                }
            } catch (IOException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$k */
    public class C19422k implements SwipeBackLayout.InterfaceC26159c {
        public C19422k() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            NoticeTrashListFragment.this.getActivity().onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$l */
    public class C19423l implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(NoticeTrashListFragment.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(NoticeTrashListFragment.this.getActivity().getCurrentFocus());
            }
        }

        public C19423l() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$m */
    public class C19424m implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19424m() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeTrashListFragment.this.m76517F9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$n */
    public class C19425n implements AdapterView.OnItemClickListener {
        public C19425n() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NoticeInfo noticeInfo = (NoticeInfo) parent.getItemAtPosition(position);
            if (noticeInfo != null) {
                NoticeTrashListFragment.this.m76519H9(noticeInfo);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$o */
    public class ViewOnClickListenerC19426o implements View.OnClickListener {
        public ViewOnClickListenerC19426o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            NoticeTrashListFragment.this.startActivityForResult(new Intent(NoticeTrashListFragment.this.getContext(), (Class<?>) NoticeTrashSearchActivity.class), 18);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$p */
    public class C19427p implements PullToRefreshListView.InterfaceC26152c {
        public C19427p() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticeTrashListFragment.this.m76517F9(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$q */
    public class C19428q extends C2815a<ArrayList<String>> {
        public C19428q() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$r */
    public class C19429r extends C2815a<ExtendParam> {
        public C19429r() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeTrashListFragment$s */
    public class C19430s extends C2815a<ArrayList<IssuingArray>> {
        public C19430s() {
        }
    }

    /* renamed from: A9 */
    private void m76515A9(View view) {
        this.f71078m = C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f71079n = (TextView) C6783l.m24761k(view, C8207R.id.tvTitle);
        this.f71080o = (Button) C6783l.m24761k(view, C8207R.id.btnRight2);
        this.f71081p = (Button) C6783l.m24761k(view, C8207R.id.btnRight);
        this.f71082q = (Button) C6783l.m24761k(view, C8207R.id.btnLeft);
        this.f71076k = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f71077l = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f71084s = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
        this.f71079n.setText(C8207R.string.common_trash);
    }

    /* renamed from: E9 */
    private void m76516E9() {
        NoticeListAdapter noticeListAdapter = new NoticeListAdapter(getContext(), this.f71075j);
        this.f71085t = noticeListAdapter;
        noticeListAdapter.m75919g(4001);
        this.f71085t.m75918f(this);
        this.f71076k.setAdapter((BaseAdapter) this.f71085t);
        this.f71076k.setOnItemLongClickListener(new C19414c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m76517F9(boolean reload) {
        if (this.f27009e && C26117w.m106867s(this.f27011g)) {
            return;
        }
        if (reload) {
            this.f71075j.clear();
            this.f71085t.m75917e(this.f71075j);
            this.f71088w = null;
            this.f71089x = 0;
        }
        List<NoticeInfo> listM136117c0 = C26117w.m106867s(this.f71073h) ? this.f71074i.m136117c0() : this.f71074i.m136098J(this.f71073h, 4001, 0, null, this.f71089x);
        if (listM136117c0 != null && listM136117c0.size() > 0) {
            for (NoticeInfo noticeInfo : listM136117c0) {
                if (noticeInfo != null) {
                    noticeInfo.setToNames((List) C40262a.m163449b(noticeInfo.getToNameStr(), new C19428q().m2969g()));
                    noticeInfo.setExtendParam((ExtendParam) C40262a.m163449b(noticeInfo.getExtendParamStr(), new C19429r().m2969g()));
                    noticeInfo.setIssuingArray((List) C40262a.m163449b(noticeInfo.getIssuingArrayStr(), new C19430s().m2969g()));
                    noticeInfo.setReceiverArray((ArrayList) C40262a.m163449b(noticeInfo.getReceiverArrayStr(), new C19412a().m2969g()));
                }
            }
            this.f71088w = listM136117c0.get(listM136117c0.size() - 1).getId() + "";
            this.f71089x = this.f71089x + listM136117c0.size();
            this.f71075j.addAll(listM136117c0);
        }
        this.f71085t.notifyDataSetChanged();
        this.f71077l.setVisibility(8);
        this.f71084s.setVisibility(8);
        this.f71076k.m107125i();
        this.f71076k.setHasMoreData(false);
        if (!this.f71075j.isEmpty()) {
            m22178i9().postDelayed(new RunnableC19413b(), 10L);
            return;
        }
        if (C26117w.m106867s(this.f71073h)) {
            this.f71084s.setTipText(getString(C8207R.string.no_cotent));
        } else {
            this.f71084s.setTipText(getString(C25727R.string.common_no_search_result));
        }
        this.f71084s.setVisibility(0);
        this.f71076k.m107073x(false);
    }

    /* renamed from: G9 */
    public static NoticeTrashListFragment m76518G9(Bundle args) {
        NoticeTrashListFragment noticeTrashListFragment = new NoticeTrashListFragment();
        noticeTrashListFragment.setArguments(args);
        return noticeTrashListFragment;
    }

    /* renamed from: K9 */
    private void m76522K9() {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra(C10883e.f36843a, C10883e.f36887w);
        startActivity(intent);
    }

    /* renamed from: C9 */
    public final void m76539C9(final NoticeInfo noticeInfo, int type) {
        if (noticeInfo == null) {
            return;
        }
        this.f71076k.m107220N();
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
        } else {
            m76540D9(noticeInfo, type);
        }
    }

    /* renamed from: D9 */
    public final void m76540D9(NoticeInfo noticeInfo, int type) {
        if (noticeInfo == null) {
            return;
        }
        if (!C33960f.m137136l(getContext())) {
            C6518a.m23606k(getContext(), getString(C6447R.string.cx_exception_unknown_host_exception_network_unavailable)).m23623s();
            return;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C33668q.f128738h, noticeInfo.getId());
            jSONObject.put("idCode", noticeInfo.getIdCode());
            jSONObject.put("sendTag", noticeInfo.getSendTag());
            jSONArray.put(jSONObject);
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22907e(f71071y, "addNoticeToArray e = " + e11);
        }
        C19075a.m75128q().m75159i(jSONArray, type).observe(this, new C19416e(type, noticeInfo));
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: H0 */
    public void mo75715H0(NoticeInfo noticeInfo) {
        new CustomerDialog(getContext()).m24858C(getString(C8207R.string.common_trash_sure_to_delete)).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.delete_resource), new DialogInterfaceOnClickListenerC19415d(noticeInfo)).show();
    }

    /* renamed from: L9 */
    public void m76541L9(NoticeInfo info) {
        f71070C.execute(new RunnableC19421j(info));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f71073h = keyword;
        super.mo925N8(keyword);
        m76517F9(true);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: y4 */
    public void mo75726y4(NoticeInfo noticeInfo) throws Resources.NotFoundException {
        if (noticeInfo == null) {
            C6335d.m22919d().m23008u().mo22909i(f71071y, "onRecycleNotice null");
            return;
        }
        String string = getResources().getString(C8207R.string.message_notice);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("确认恢复该");
        if (noticeInfo.getSourceType() == 1000) {
            string = "信函";
        }
        sb2.append((Object) string);
        sb2.append("?");
        new CustomerDialog(getContext()).m24858C(sb2.toString()).m24864I(getString(C8207R.string.comment_cancle), null).m24869N(getString(C8207R.string.clazz_option_recover), new DialogInterfaceOnClickListenerC19418g(noticeInfo)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m76519H9(NoticeInfo noticeInfo) {
        String strM91367f = C22775j0.m91367f(getActivity(), "floatingWindowViewNoticeId_" + AccountManager.m97946E().m97969F().getPuid(), "");
        if (!C26117w.m106867s(strM91367f) && Integer.parseInt(strM91367f) == noticeInfo.getId()) {
            C19726b.m77693f(getActivity()).m77696g();
        }
        if (!C26117w.m106867s(noticeInfo.getSourceUrl())) {
            if (noticeInfo.getIsread() != 0 && (noticeInfo.getIsread() != 0 || noticeInfo.getRedDot() != 1)) {
                if (noticeInfo.getReadStatus() == 1) {
                    noticeInfo.setReadStatus(0);
                    this.f71074i.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
                }
            } else {
                noticeInfo.setIsread(1);
                noticeInfo.setRedDot(1);
                noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                this.f71074i.m136144s0(noticeInfo, AccountManager.m97946E().m97969F().getPuid());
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
        this.f71085t.notifyDataSetChanged();
    }

    /* renamed from: I9 */
    private void m76520I9(NoticeInfo noticeInfo) {
        C40496a.m164886b().mo31222a(new C19417f(noticeInfo)).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m76521J9(NoticeInfo noticeInfo, int status) {
        NoticeOperInfo noticeOperInfoM75105w = C19073m.m75081t(getContext()).m75105w(noticeInfo, status);
        if (noticeOperInfoM75105w != null) {
            C33660i.m136161l(getContext()).m136166n(noticeOperInfoM75105w);
            C35157c.m139515a(getContext().getApplicationContext(), "===insertUnreadRecord===" + noticeOperInfoM75105w.getId() + "---" + noticeOperInfoM75105w.getIsread());
        }
    }

    /* renamed from: z9 */
    private void m76537z9() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71083r = viewInflate;
        if (this.f27010f != null) {
            this.f71078m.setVisibility(8);
        } else {
            this.f71076k.addHeaderView(viewInflate);
        }
    }

    /* renamed from: B9 */
    public final void m76538B9(int noticeId) {
        int size;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("batchEditingNoticeFolder = ");
        List<Parcelable> list = this.f71075j;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb2.append(size);
        abstractC6346oM23008u.mo22909i(f71071y, sb2.toString());
        Intent intent = new Intent(getActivity(), (Class<?>) NoticeFolderBatchEditingActivity.class);
        intent.putExtra("lastGetId", this.f71088w);
        intent.putExtra("from", 4001);
        intent.putExtra("longClickNoticeID", noticeId);
        intent.putExtra("KEY_SCROLL_POSITION", this.f71086u);
        intent.putExtra("KEY_SCROLL_OFFSET", this.f71087v);
        C12265d.m47318b().m47322e("mListData", new ArrayList(this.f71075j));
        startActivityForResult(intent, 24);
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: l1 */
    public void mo75724l1(NoticeInfo noticeInfo) {
        C6335d.m22919d().m23008u().mo22909i(f71071y, "onReadNotice");
        this.f71076k.m107220N();
        C40496a.m164886b().mo31222a(new C19420i(noticeInfo)).mo31204a(this, new C19419h(noticeInfo));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 24 && resultCode == -1 && data.getBooleanExtra("isRefreshed", false)) {
            m76517F9(true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71080o) {
            m76522K9();
        } else if (v11 == this.f71082q) {
            getActivity().onBackPressed();
        } else if (v11 == this.f71081p) {
            m76538B9(0);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f71074i = C33659h.m136085t(getContext());
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71073h = arguments.getString("kw");
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notice_collect_list, (ViewGroup) null);
        m76515A9(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19422k());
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
        C6335d.m22919d().m23008u().mo22909i(f71071y, "onRefreshNoticeCollectList");
        m76517F9(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f71076k;
        if (swipeListView != null) {
            swipeListView.m107220N();
            NoticeListAdapter noticeListAdapter = this.f71085t;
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
        this.f71076k.setOnScrollListener(new C19423l());
        this.f71084s.m41461a();
        this.f71084s.setTipText(getString(C8207R.string.has_no_data));
        this.f71076k.mo107119c();
        m76516E9();
        this.f71076k.setLoadNextPageListener(new C19424m());
        if (ServiceAppConfig.getCurConfig().getNoSendXxtMail() == 1) {
            this.f71080o.setVisibility(4);
        }
        this.f71080o.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8096R.drawable.cl_ic_write_topic_24dp, 0);
        this.f71080o.setOnClickListener(this);
        this.f71080o.setContentDescription("写通知");
        this.f71081p.setVisibility(0);
        this.f71081p.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.toolbar_menu, 0);
        this.f71081p.setOnClickListener(this);
        m76517F9(false);
        this.f71082q.setOnClickListener(this);
        this.f71077l.setVisibility(8);
        if (!C26117w.m106867s(this.f71073h)) {
            this.f71078m.setVisibility(8);
        } else {
            m76537z9();
        }
        this.f71076k.m107217F(SwipeListView.f100641V0);
        this.f71076k.setOnItemClickListener(new C19425n());
        View view2 = this.f71083r;
        if (view2 != null) {
            view2.setOnClickListener(new ViewOnClickListenerC19426o());
        }
        this.f71076k.setOnRefreshListener(new C19427p());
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
    /* renamed from: h5 */
    public void mo75722h5(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: i0 */
    public void mo75723i0(NoticeInfo noticeInfo) {
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: w0 */
    public void mo75725w0(NoticeInfo noticeInfo) {
    }
}
