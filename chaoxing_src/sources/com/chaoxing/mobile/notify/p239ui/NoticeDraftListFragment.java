package com.chaoxing.mobile.notify.p239ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.graphics.Color;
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
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.android.common.utils.CommonUtils;
import com.android.common.utils.NetworkUtils;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.notify.C19065e;
import com.chaoxing.mobile.notify.C19066f;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.widget.ViewNoticeItem;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.statistic.C24204b;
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
import hk.C33658g;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p658ik.C33980b;
import p658ik.C33981c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeDraftListFragment extends BaseSearchFragment implements View.OnClickListener, ViewNoticeItem.InterfaceC19711h {

    /* renamed from: B */
    public static final String f70351B = "NoticeDraftListFragment";

    /* renamed from: C */
    public static final int f70352C = 65299;

    /* renamed from: D */
    public static final int f70353D = 18;

    /* renamed from: E */
    public static final int f70354E = 27;

    /* renamed from: F */
    public static final int f70355F = 28;

    /* renamed from: G */
    public static final int f70356G = 4003;

    /* renamed from: A */
    public int f70357A;

    /* renamed from: h */
    public String f70358h;

    /* renamed from: i */
    public int f70359i;

    /* renamed from: j */
    public C33658g f70360j;

    /* renamed from: k */
    public Activity f70361k;

    /* renamed from: l */
    public String f70362l;

    /* renamed from: m */
    public String f70363m;

    /* renamed from: n */
    public List<Parcelable> f70364n = new ArrayList();

    /* renamed from: o */
    public SwipeListView f70365o;

    /* renamed from: p */
    public View f70366p;

    /* renamed from: q */
    public View f70367q;

    /* renamed from: r */
    public View f70368r;

    /* renamed from: s */
    public View f70369s;

    /* renamed from: t */
    public TextView f70370t;

    /* renamed from: u */
    public Button f70371u;

    /* renamed from: v */
    public Button f70372v;

    /* renamed from: w */
    public View f70373w;

    /* renamed from: x */
    public NoDataTipView f70374x;

    /* renamed from: y */
    public NoticeListAdapter f70375y;

    /* renamed from: z */
    public int f70376z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$a */
    public class DialogInterfaceOnClickListenerC19232a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoticeInfo f70377a;

        public DialogInterfaceOnClickListenerC19232a(final NoticeInfo val$noticeInfo) {
            this.f70377a = val$noticeInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws SQLiteException {
            List<NoticeInfo> listM136080v;
            C24204b.m98686H();
            NoticeDraftListFragment.this.f70365o.m107220N();
            if (this.f70377a != null) {
                NoticeDraftListFragment.this.f70360j.delete(this.f70377a.getUu_id());
                C19066f.m74974E(NoticeDraftListFragment.this.f70361k).m75017c0(this.f70377a.getUu_id());
                NoticeDraftListFragment.this.f70364n.clear();
                if (C26117w.m106867s(NoticeDraftListFragment.this.f70358h)) {
                    listM136080v = NoticeDraftListFragment.this.f70360j.m136071l(0);
                } else {
                    listM136080v = NoticeDraftListFragment.this.f70360j.m136080v(NoticeDraftListFragment.this.f70358h, 0, NoticeDraftListFragment.this.m75741L9());
                }
                if (NoticeDraftListFragment.this.f70359i == C10883e.f36826J) {
                    for (int i11 = 0; i11 < listM136080v.size(); i11++) {
                        NoticeInfo noticeInfo = listM136080v.get(i11);
                        if (noticeInfo.getSourceType() != 1000) {
                            NoticeDraftListFragment.this.f70364n.add(noticeInfo);
                        }
                    }
                } else if (!C26117w.m106867s(NoticeDraftListFragment.this.f70362l)) {
                    for (NoticeInfo noticeInfo2 : listM136080v) {
                        if (!C26117w.m106867s(noticeInfo2.getTag()) && noticeInfo2.getTag().contains(NoticeDraftListFragment.this.f70362l)) {
                            NoticeDraftListFragment.this.f70364n.add(noticeInfo2);
                        }
                    }
                } else if (!C26117w.m106867s(NoticeDraftListFragment.this.f70363m)) {
                    for (NoticeInfo noticeInfo3 : listM136080v) {
                        if (!C26117w.m106867s(noticeInfo3.getTag()) && noticeInfo3.getTag().contains(NoticeDraftListFragment.this.f70363m)) {
                            NoticeDraftListFragment.this.f70364n.add(noticeInfo3);
                        }
                    }
                } else {
                    NoticeDraftListFragment.this.f70364n.addAll(listM136080v);
                }
                NoticeDraftListFragment noticeDraftListFragment = NoticeDraftListFragment.this;
                noticeDraftListFragment.m75761P9(noticeDraftListFragment.f70364n);
                NoticeDraftListFragment.this.f70375y.notifyDataSetChanged();
                NoticeDraftListFragment.this.f70365o.m107075z(true, null);
                NoticeDraftListFragment.this.m75739J9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$b */
    public class C19233b implements SwipeBackLayout.InterfaceC26159c {
        public C19233b() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            NoticeDraftListFragment.this.f70361k.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$c */
    public class C19234c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(NoticeDraftListFragment.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(NoticeDraftListFragment.this.getActivity().getCurrentFocus());
            }
        }

        public C19234c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$d */
    public class C19235d implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C19235d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            NoticeDraftListFragment.this.m75743N9(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$e */
    public class C19236e implements AdapterView.OnItemClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$e$a */
        public class a implements Observer<C32518b<TData<String>>> {

            /* renamed from: a */
            public final /* synthetic */ NoticeInfo f70383a;

            public a(final NoticeInfo val$noticeInfo) {
                this.f70383a = val$noticeInfo;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(C32518b<TData<String>> response) {
                if (response.m132376g()) {
                    TData<String> tData = response.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            NoticeDraftListFragment.this.m75762Q9(this.f70383a);
                            return;
                        } else {
                            if (tData.getResult() == 0) {
                                NoticeDraftListFragment.this.f70360j.delete(this.f70383a.getUu_id());
                                C19066f.m74974E(NoticeDraftListFragment.this.f70361k).m75017c0(this.f70383a.getUu_id());
                                NoticeDraftListFragment.this.f70364n.remove(this.f70383a);
                                NoticeDraftListFragment.this.f70375y.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                if (response.m132373d()) {
                    C6335d.m22919d().m23008u().mo22954v("deleteNoticeDraftScheduled isError = " + this.f70383a.getUu_id());
                }
            }
        }

        public C19236e() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            C6335d.m22919d().m23008u().mo22905d(NoticeDraftListFragment.f70351B, "mListView onItemClick...");
            NoticeDraftListFragment.this.m31678w8();
            NoticeInfo noticeInfo = (NoticeInfo) parent.getItemAtPosition(position);
            if (noticeInfo != null) {
                if (noticeInfo.getSendTime() <= 0) {
                    NoticeDraftListFragment.this.m75762Q9(noticeInfo);
                } else {
                    if (!NetworkUtils.isNetworkAvailable(NoticeDraftListFragment.this.getContext())) {
                        C6518a.m23606k(NoticeDraftListFragment.this.getContext(), NoticeDraftListFragment.this.getString(C8207R.string.validate_error_tip)).m23623s();
                        NBSActionInstrumentation.onItemClickExit();
                        return;
                    }
                    C19066f.m74974E(NoticeDraftListFragment.this.getContext()).m75027x(noticeInfo.getUu_id()).observeForever(new a(noticeInfo));
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$f */
    public class C19237f implements AdapterView.OnItemLongClickListener {
        public C19237f() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            String uu_id;
            NoticeInfo noticeInfo = (NoticeInfo) parent.getItemAtPosition(position);
            int i11 = 0;
            while (true) {
                if (i11 >= NoticeDraftListFragment.this.f70364n.size()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) NoticeDraftListFragment.this.f70364n.get(i11);
                if ((parcelable instanceof NoticeInfo) && C26117w.m106852d(((NoticeInfo) parcelable).getUu_id(), noticeInfo.getUu_id())) {
                    NoticeDraftListFragment.this.f70376z = i11;
                    break;
                }
                i11++;
            }
            NoticeDraftListFragment.this.f70357A = view.getTop();
            if (noticeInfo != null) {
                uu_id = noticeInfo.getUu_id();
            } else {
                uu_id = "";
            }
            C6335d.m22919d().m23008u().mo22909i(NoticeDraftListFragment.f70351B, "mLongClickDataIndex = " + NoticeDraftListFragment.this.f70376z + ", mScrollOffset = " + NoticeDraftListFragment.this.f70357A + ", noticeUUID = " + uu_id);
            NoticeDraftListFragment.this.m75760I9(uu_id);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$g */
    public class ViewOnClickListenerC19238g implements View.OnClickListener {
        public ViewOnClickListenerC19238g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(NoticeDraftListFragment.this.f70361k, (Class<?>) NoticeDraftSearchActivity.class);
            Bundle arguments = NoticeDraftListFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C10883e.f36843a, NoticeDraftListFragment.this.f70359i);
            intent.putExtras(arguments);
            NoticeDraftListFragment.this.startActivityForResult(intent, 18);
            C24204b.m98687I();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$h */
    public class C19239h implements PullToRefreshListView.InterfaceC26152c {
        public C19239h() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoticeDraftListFragment.this.m75743N9(true);
            C19066f.m74974E(NoticeDraftListFragment.this.f70361k).m75012Y();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$i */
    public class RunnableC19240i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19240i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeDraftListFragment.this.f70365o.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$j */
    public class DialogInterfaceOnClickListenerC19241j implements DialogInterface.OnClickListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.notify.ui.NoticeDraftListFragment$j$a */
        public class a implements Observer<C32518b<TData<String>>> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(@Nullable C32518b<TData<String>> response) throws InterruptedException {
                if (response.m132375f()) {
                    NoticeDraftListFragment.this.f70366p.setVisibility(0);
                    return;
                }
                if (response.m132376g()) {
                    NoticeDraftListFragment.this.f70366p.setVisibility(8);
                    TData<String> tData = response.f125855c;
                    if (tData != null) {
                        if (tData.getResult() == 1) {
                            for (Parcelable parcelable : NoticeDraftListFragment.this.f70364n) {
                                if (parcelable instanceof NoticeInfo) {
                                    NoticeDraftListFragment.this.f70360j.m136079u(((NoticeInfo) parcelable).getUu_id());
                                }
                            }
                            NoticeDraftListFragment.this.f70364n.clear();
                            NoticeDraftListFragment.this.m75739J9();
                            NoticeDraftListFragment.this.f70375y.notifyDataSetChanged();
                            return;
                        }
                        if (!C26117w.m106867s(tData.getErrorMsg())) {
                            C6518a.m23606k(NoticeDraftListFragment.this.f70361k, tData.getErrorMsg()).m23623s();
                            return;
                        } else {
                            C6518a.m23606k(NoticeDraftListFragment.this.f70361k, "清空失败!").m23623s();
                            return;
                        }
                    }
                    C6518a.m23606k(NoticeDraftListFragment.this.f70361k, "清空失败!").m23623s();
                    return;
                }
                if (response.m132373d()) {
                    NoticeDraftListFragment.this.f70366p.setVisibility(8);
                    if (response.f125856d != null) {
                        C6518a.m23606k(NoticeDraftListFragment.this.f70361k, response.f125856d.getMessage()).m23623s();
                    } else {
                        C6518a.m23606k(NoticeDraftListFragment.this.f70361k, "清空失败!").m23623s();
                    }
                }
            }
        }

        public DialogInterfaceOnClickListenerC19241j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            String str;
            String str2;
            C24204b.m98685G();
            String str3 = "";
            if (NoticeDraftListFragment.this.f70359i == C10883e.f36826J) {
                str2 = "0,14";
            } else if (!C26117w.m106867s(NoticeDraftListFragment.this.f70362l)) {
                str3 = NoticeDraftListFragment.this.f70362l;
                str2 = "14";
            } else {
                if (!C26117w.m106867s(NoticeDraftListFragment.this.f70363m)) {
                    str = NoticeDraftListFragment.this.f70363m;
                } else {
                    str = "";
                }
                C19066f.m74974E(NoticeDraftListFragment.this.f70361k).m75021r(NoticeDraftListFragment.this.f70361k, str3, str, new a());
            }
            String str4 = str3;
            str3 = str2;
            str = str4;
            C19066f.m74974E(NoticeDraftListFragment.this.f70361k).m75021r(NoticeDraftListFragment.this.f70361k, str3, str, new a());
        }
    }

    /* renamed from: P9 */
    public final void m75761P9(List<Parcelable> list) {
        if (C33960f.m137131g(list)) {
            return;
        }
        for (Parcelable parcelable : list) {
            if (parcelable instanceof NoticeInfo) {
                NoticeInfo noticeInfo = (NoticeInfo) parcelable;
                String strM74971f = C19065e.m74966a().m74971f(noticeInfo.getSelPersonInfo());
                if (!C26117w.m106867s(strM74971f)) {
                    noticeInfo.setToNameStr(strM74971f);
                }
            }
        }
    }

    @Subscribe
    public void onRefreshNoticeDraftSync(C33980b event) {
        m75743N9(true);
        if (event.m137259a()) {
            return;
        }
        this.f70369s.setVisibility(8);
        this.f70370t.setVisibility(0);
    }

    /* renamed from: G9 */
    private void m75737G9() {
        View viewInflate = LayoutInflater.from(this.f70361k).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f70373w = viewInflate;
        if (this.f27010f != null) {
            this.f70368r.setVisibility(8);
        } else {
            this.f70365o.addHeaderView(viewInflate);
        }
    }

    /* renamed from: H9 */
    private void m75738H9(View view) {
        this.f70368r = C6783l.m24761k(view, C8207R.id.viewTitleBar);
        this.f70369s = C6783l.m24761k(view, C8207R.id.ll_status);
        this.f70370t = (TextView) C6783l.m24761k(view, C8207R.id.tvTitle);
        this.f70371u = (Button) C6783l.m24761k(view, C8207R.id.btnRight2);
        this.f70372v = (Button) C6783l.m24761k(view, C8207R.id.btnLeft);
        this.f70365o = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f70366p = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f70367q = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f70374x = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m75739J9() {
        List<Parcelable> list = this.f70364n;
        if (list == null || list.isEmpty()) {
            this.f70371u.setTextColor(Color.parseColor(WheelView.f45510x));
            this.f70371u.setEnabled(false);
        } else {
            this.f70371u.setTextColor(Color.parseColor("#0099ff"));
            this.f70371u.setEnabled(true);
        }
    }

    /* renamed from: K9 */
    private void m75740K9() {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.note_draft_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC19241j()).show();
    }

    /* renamed from: M9 */
    private void m75742M9() {
        NoticeListAdapter noticeListAdapter = new NoticeListAdapter(this.f70361k, this.f70364n);
        this.f70375y = noticeListAdapter;
        noticeListAdapter.m75919g(this.f70359i);
        this.f70375y.m75918f(this);
        this.f70365o.setAdapter((BaseAdapter) this.f70375y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m75743N9(boolean reload) {
        if (this.f27009e && C26117w.m106867s(this.f27011g)) {
            return;
        }
        List<NoticeInfo> listM136071l = C26117w.m106867s(this.f70358h) ? this.f70360j.m136071l(0) : this.f70360j.m136080v(this.f70358h, 0, m75741L9());
        this.f70366p.setVisibility(8);
        this.f70374x.setVisibility(8);
        this.f70365o.m107125i();
        if (reload) {
            ArrayList arrayList = new ArrayList();
            this.f70364n = arrayList;
            this.f70375y.m75917e(arrayList);
        }
        this.f70365o.setHasMoreData(false);
        if (this.f70359i == C10883e.f36826J) {
            for (int i11 = 0; i11 < listM136071l.size(); i11++) {
                NoticeInfo noticeInfo = listM136071l.get(i11);
                if (noticeInfo.getSourceType() != 1000) {
                    this.f70364n.add(noticeInfo);
                }
            }
        } else if (!C26117w.m106867s(this.f70362l)) {
            for (NoticeInfo noticeInfo2 : listM136071l) {
                if (!C26117w.m106867s(noticeInfo2.getTag()) && noticeInfo2.getTag().contains(this.f70362l)) {
                    this.f70364n.add(noticeInfo2);
                }
            }
        } else if (C26117w.m106867s(this.f70363m)) {
            this.f70364n.addAll(listM136071l);
        } else {
            for (NoticeInfo noticeInfo3 : listM136071l) {
                if (!C26117w.m106867s(noticeInfo3.getTag()) && noticeInfo3.getTag().contains(this.f70363m)) {
                    this.f70364n.add(noticeInfo3);
                }
            }
        }
        m75739J9();
        if (!this.f70364n.isEmpty()) {
            m75761P9(this.f70364n);
            this.f70375y.notifyDataSetChanged();
            m22178i9().postDelayed(new RunnableC19240i(), 10L);
        } else {
            if (C26117w.m106867s(this.f70358h)) {
                this.f70374x.setTipText(getString(C8207R.string.no_cotent));
            } else {
                this.f70374x.setTipText(getString(C25727R.string.common_no_search_result));
            }
            this.f70374x.setVisibility(0);
            this.f70365o.m107073x(false);
        }
    }

    /* renamed from: O9 */
    public static NoticeDraftListFragment m75744O9(Bundle args) {
        NoticeDraftListFragment noticeDraftListFragment = new NoticeDraftListFragment();
        noticeDraftListFragment.setArguments(args);
        return noticeDraftListFragment;
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewNoticeItem.InterfaceC19711h
    /* renamed from: H0 */
    public void mo75715H0(NoticeInfo noticeInfo) {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.message_notice_delete_message).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.something_xuexitong_delete, new DialogInterfaceOnClickListenerC19232a(noticeInfo)).show();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f70358h = keyword;
        super.mo925N8(keyword);
        m75743N9(true);
    }

    /* renamed from: Q9 */
    public final void m75762Q9(NoticeInfo noticeInfo) {
        if (noticeInfo == null) {
            return;
        }
        Intent intent = new Intent(this.f70361k, (Class<?>) CreateNoticeActivity2.class);
        if (noticeInfo.getIsRtf() == 1) {
            intent = new Intent(this.f70361k, (Class<?>) CreateNoticeEditorActivity.class);
        }
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36848c0);
        C12265d.m47318b().m47322e("noticeInfo", C22765e0.m91329a(noticeInfo));
        intent.putExtras(bundle);
        startActivityForResult(intent, 65299);
        C24204b.m98688J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public List<String> m75741L9() {
        List<ContactPersonInfo> listM74970e = C19065e.m74966a().m74970e(this.f70358h);
        ArrayList arrayList = new ArrayList();
        if (!C33960f.m137131g(listM74970e)) {
            for (ContactPersonInfo contactPersonInfo : listM74970e) {
                if (!C26117w.m106867s(contactPersonInfo.getPuid())) {
                    arrayList.add(contactPersonInfo.getPuid());
                }
            }
        }
        return arrayList;
    }

    /* renamed from: I9 */
    public final void m75760I9(String noticeUUID) {
        int size;
        AbstractC6346o abstractC6346oM23008u = C6335d.m22919d().m23008u();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("batchEditingNoticeFolder = ");
        List<Parcelable> list = this.f70364n;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        sb2.append(size);
        abstractC6346oM23008u.mo22909i(f70351B, sb2.toString());
        Intent intent = new Intent(getActivity(), (Class<?>) NoticeFolderBatchEditingActivity.class);
        intent.putExtra("from", 4003);
        intent.putExtra("longClickUuId", noticeUUID);
        intent.putExtra("KEY_SCROLL_POSITION", this.f70376z);
        intent.putExtra("KEY_SCROLL_OFFSET", this.f70357A);
        C12265d.m47318b().m47322e("mListData", new ArrayList(this.f70364n));
        startActivityForResult(intent, 28);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f70365o.setOnScrollListener(new C19234c());
        this.f70374x.m41461a();
        this.f70374x.setTipText(getString(C8207R.string.has_no_data));
        this.f70365o.mo107119c();
        m75742M9();
        this.f70365o.setLoadNextPageListener(new C19235d());
        m75743N9(false);
        this.f70371u.setOnClickListener(this);
        this.f70372v.setOnClickListener(this);
        this.f70366p.setVisibility(8);
        if (!C26117w.m106867s(this.f70358h)) {
            this.f70368r.setVisibility(8);
        } else {
            m75737G9();
        }
        this.f70365o.m107217F(SwipeListView.f100641V0);
        this.f70365o.setOnItemClickListener(new C19236e());
        this.f70365o.setOnItemLongClickListener(new C19237f());
        View view = this.f70373w;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC19238g());
        }
        this.f70365o.setOnRefreshListener(new C19239h());
        m75739J9();
        C19066f.m74974E(this.f70361k).m75012Y();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws SQLiteException {
        List<NoticeInfo> listM136080v;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65299) {
            this.f70364n.clear();
            if (C26117w.m106867s(this.f70358h)) {
                listM136080v = this.f70360j.m136071l(0);
            } else {
                listM136080v = this.f70360j.m136080v(this.f70358h, 0, m75741L9());
            }
            if (this.f70359i == C10883e.f36826J) {
                for (int i11 = 0; i11 < listM136080v.size(); i11++) {
                    NoticeInfo noticeInfo = listM136080v.get(i11);
                    if (noticeInfo.getSourceType() != 1000) {
                        this.f70364n.add(noticeInfo);
                    }
                }
            } else if (!C26117w.m106867s(this.f70362l)) {
                for (NoticeInfo noticeInfo2 : listM136080v) {
                    if (!C26117w.m106867s(noticeInfo2.getTag()) && noticeInfo2.getTag().contains(this.f70362l)) {
                        this.f70364n.add(noticeInfo2);
                    }
                }
            } else if (!C26117w.m106867s(this.f70363m)) {
                for (NoticeInfo noticeInfo3 : listM136080v) {
                    if (!C26117w.m106867s(noticeInfo3.getTag()) && noticeInfo3.getTag().contains(this.f70363m)) {
                        this.f70364n.add(noticeInfo3);
                    }
                }
            } else {
                this.f70364n.addAll(listM136080v);
            }
            m75761P9(this.f70364n);
            this.f70375y.notifyDataSetChanged();
            m75739J9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f70361k = activity;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        EventBus.getDefault().post(new C33981c());
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f70371u) {
            m75740K9();
        } else if (v11 == this.f70372v) {
            this.f70361k.onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f70360j = C33658g.m136067o(this.f70361k);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f70358h = arguments.getString("kw");
            this.f70359i = arguments.getInt(C10883e.f36843a, 0);
            this.f70362l = arguments.getString("courseId");
            this.f70363m = arguments.getString("groupId");
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_noticedraft_list, (ViewGroup) null);
        m75738H9(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19233b());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f70365o;
        if (swipeListView != null) {
            swipeListView.m107220N();
            NoticeListAdapter noticeListAdapter = this.f70375y;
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
    /* renamed from: l1 */
    public void mo75724l1(NoticeInfo noticeInfo) {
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
