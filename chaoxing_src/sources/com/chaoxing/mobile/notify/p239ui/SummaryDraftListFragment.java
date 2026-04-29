package com.chaoxing.mobile.notify.p239ui;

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
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.NoDataTipView;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.note.C17353h;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.notify.widget.ViewSummaryItem;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeBackLayout;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p985ud.C40496a;
import p985ud.InterfaceC40497b;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SummaryDraftListFragment extends BaseSearchFragment implements View.OnClickListener, ViewSummaryItem.InterfaceC19717c {

    /* renamed from: y */
    public static final int f71813y = 65299;

    /* renamed from: z */
    public static final int f71814z = 18;

    /* renamed from: h */
    public String f71815h;

    /* renamed from: i */
    public int f71816i;

    /* renamed from: j */
    public Activity f71817j;

    /* renamed from: k */
    public List<Note> f71818k = new ArrayList();

    /* renamed from: l */
    public SwipeListView f71819l;

    /* renamed from: m */
    public View f71820m;

    /* renamed from: n */
    public View f71821n;

    /* renamed from: o */
    public View f71822o;

    /* renamed from: p */
    public View f71823p;

    /* renamed from: q */
    public TextView f71824q;

    /* renamed from: r */
    public Button f71825r;

    /* renamed from: s */
    public Button f71826s;

    /* renamed from: t */
    public View f71827t;

    /* renamed from: u */
    public NoDataTipView f71828u;

    /* renamed from: v */
    public C19618j1 f71829v;

    /* renamed from: w */
    public InterfaceC40497b f71830w;

    /* renamed from: x */
    public View f71831x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$a */
    public class C19574a implements InterfaceC40498c<Object> {
        public C19574a() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = SummaryDraftListFragment.this.f71818k.iterator();
            while (it.hasNext()) {
                C17335g.m67238p(SummaryDraftListFragment.this.f71817j).m67246I((Note) it.next());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$b */
    public class DialogInterfaceOnClickListenerC19575b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f71833a;

        public DialogInterfaceOnClickListenerC19575b(final Note val$note) {
            this.f71833a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SummaryDraftListFragment.this.f71819l.m107220N();
            SummaryDraftListFragment.this.m77362I9(this.f71833a);
            C17335g.m67238p(SummaryDraftListFragment.this.getActivity()).m67246I(this.f71833a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$c */
    public class RunnableC19576c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC19576c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            SummaryDraftListFragment.this.f71819l.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$d */
    public class C19577d implements SwipeBackLayout.InterfaceC26159c {
        public C19577d() {
        }

        @Override // com.fanzhou.widget.SwipeBackLayout.InterfaceC26159c
        /* renamed from: a */
        public void mo31730a() {
            SummaryDraftListFragment.this.f71817j.onBackPressed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$e */
    public class C19578e implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
                if (C26119y.m106919e0(SummaryDraftListFragment.this.getActivity())) {
                    return;
                }
                C8162a.m31301a(SummaryDraftListFragment.this.getActivity().getCurrentFocus());
            }
        }

        public C19578e() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$f */
    public class C19579f implements AdapterView.OnItemClickListener {
        public C19579f() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Note note = (Note) parent.getItemAtPosition(position);
            if (note != null) {
                SummaryDraftListFragment.this.m77343F9(note);
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$g */
    public class ViewOnClickListenerC19580g implements View.OnClickListener {
        public ViewOnClickListenerC19580g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CommonUtils.isFastClick(500L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            Intent intent = new Intent(SummaryDraftListFragment.this.f71817j, (Class<?>) SummaryDraftSearchActivity.class);
            Bundle arguments = SummaryDraftListFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putInt(C10883e.f36843a, SummaryDraftListFragment.this.f71816i);
            intent.putExtras(arguments);
            SummaryDraftListFragment.this.startActivityForResult(intent, 18);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$h */
    public class C19581h implements PullToRefreshListView.InterfaceC26152c {
        public C19581h() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            SummaryDraftListFragment.this.m77345H9();
            if (SummaryDraftListFragment.this.f27009e) {
                return;
            }
            C17353h.m67404p(SummaryDraftListFragment.this.f71817j).m67411r();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$i */
    public class C19582i implements InterfaceC40498c<List<Note>> {
        public C19582i() {
        }

        /* renamed from: a */
        public List<Note> m77364a() {
            List<Note> listM67266q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            if (SummaryDraftListFragment.this.f71815h != null) {
                SummaryDraftListFragment summaryDraftListFragment = SummaryDraftListFragment.this;
                listM67266q = summaryDraftListFragment.m77363J9(summaryDraftListFragment.f71815h);
                if (!TextUtils.isEmpty(C23913a.m97494i0()) && listM67266q != null && !listM67266q.isEmpty()) {
                    Iterator<Note> it = listM67266q.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Note next = it.next();
                        if (TextUtils.equals(next.getCid(), C23913a.m97494i0())) {
                            listM67266q.remove(next);
                            break;
                        }
                    }
                }
            } else {
                if (SummaryDraftListFragment.this.f71816i == C10883e.f36870n0) {
                    listM67266q = C17335g.m67238p(SummaryDraftListFragment.this.f71817j).m67265o();
                } else {
                    listM67266q = C17335g.m67238p(SummaryDraftListFragment.this.f71817j).m67266q(5);
                }
                if (!TextUtils.isEmpty(C23913a.m97494i0()) && listM67266q != null && !listM67266q.isEmpty()) {
                    Iterator<Note> it2 = listM67266q.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Note next2 = it2.next();
                        if (TextUtils.equals(next2.getCid(), C23913a.m97494i0())) {
                            listM67266q.remove(next2);
                            break;
                        }
                    }
                }
            }
            if (listM67266q != null && !listM67266q.isEmpty()) {
                arrayList.addAll(listM67266q);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM77364a = m77364a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM77364a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$j */
    public class C19583j implements InterfaceC40499d<List<Note>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$j$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SummaryDraftListFragment.this.f71819l.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19583j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> list) {
            if (C26119y.m106919e0(SummaryDraftListFragment.this.f71817j)) {
                return;
            }
            SummaryDraftListFragment.this.f71820m.setVisibility(8);
            if (SummaryDraftListFragment.this.f71819l.m107122f()) {
                SummaryDraftListFragment.this.f71819l.m107125i();
            }
            SummaryDraftListFragment.this.f71819l.setHasMoreData(false);
            SummaryDraftListFragment.this.f71818k.clear();
            if (list != null && !list.isEmpty()) {
                SummaryDraftListFragment.this.f71818k.addAll(list);
            }
            SummaryDraftListFragment.this.f71820m.setVisibility(8);
            SummaryDraftListFragment.this.m77340C9();
            SummaryDraftListFragment.this.f71828u.setVisibility(8);
            if (SummaryDraftListFragment.this.f71818k != null && !SummaryDraftListFragment.this.f71818k.isEmpty()) {
                SummaryDraftListFragment.this.f71829v.notifyDataSetChanged();
                SummaryDraftListFragment.this.m22178i9().postDelayed(new a(), 10L);
                return;
            }
            if (C26117w.m106867s(SummaryDraftListFragment.this.f71815h)) {
                SummaryDraftListFragment.this.f71828u.setTipText(SummaryDraftListFragment.this.getString(C8207R.string.no_cotent));
            } else {
                SummaryDraftListFragment.this.f71828u.setTipText(SummaryDraftListFragment.this.getString(C25727R.string.common_no_search_result));
            }
            SummaryDraftListFragment.this.f71828u.setVisibility(0);
            SummaryDraftListFragment.this.f71819l.m107073x(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$k */
    public class DialogInterfaceOnClickListenerC19584k implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC19584k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SummaryDraftListFragment.this.m77341D9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$l */
    public class C19585l implements InterfaceC40499d<Object> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.notify.ui.SummaryDraftListFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                SummaryDraftListFragment.this.f71819l.m107075z(true, null);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C19585l() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object o11) {
            C17353h.m67404p(SummaryDraftListFragment.this.f71817j).m67411r();
            SummaryDraftListFragment.this.f71818k.clear();
            SummaryDraftListFragment.this.m77340C9();
            SummaryDraftListFragment.this.f71828u.setVisibility(8);
            if (!SummaryDraftListFragment.this.f71818k.isEmpty()) {
                SummaryDraftListFragment.this.f71829v.notifyDataSetChanged();
                SummaryDraftListFragment.this.m22178i9().postDelayed(new a(), 10L);
                return;
            }
            if (C26117w.m106867s(SummaryDraftListFragment.this.f71815h)) {
                SummaryDraftListFragment.this.f71828u.setTipText(SummaryDraftListFragment.this.getString(C8207R.string.no_cotent));
            } else {
                SummaryDraftListFragment.this.f71828u.setTipText(SummaryDraftListFragment.this.getString(C25727R.string.common_no_search_result));
            }
            SummaryDraftListFragment.this.f71828u.setVisibility(0);
            SummaryDraftListFragment.this.f71819l.m107073x(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: A9 */
    private void m77338A9() {
        View viewInflate = LayoutInflater.from(this.f71817j).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f71827t = viewInflate;
        this.f71831x = viewInflate.findViewById(C8207R.id.container);
        if (this.f27010f != null) {
            this.f71822o.setVisibility(8);
        } else {
            this.f71819l.addHeaderView(this.f71827t);
        }
    }

    /* renamed from: B9 */
    private void m77339B9(View view) {
        this.f71822o = C6783l.m24761k(view, C8207R.id.viewTitleBar);
        View viewM24761k = C6783l.m24761k(view, C8207R.id.ll_status);
        this.f71823p = viewM24761k;
        viewM24761k.setVisibility(8);
        TextView textView = (TextView) C6783l.m24761k(view, C8207R.id.tvTitle);
        this.f71824q = textView;
        textView.setVisibility(0);
        this.f71825r = (Button) C6783l.m24761k(view, C8207R.id.btnRight2);
        this.f71826s = (Button) C6783l.m24761k(view, C8207R.id.btnLeft);
        this.f71819l = (SwipeListView) C6783l.m24761k(view, C8207R.id.listView);
        this.f71820m = C6783l.m24761k(view, C8207R.id.viewLoading);
        this.f71821n = C6783l.m24761k(view, C8207R.id.viewReload);
        this.f71828u = (NoDataTipView) C6783l.m24761k(view, C8207R.id.vg_no_list_tip);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m77340C9() {
        List<Note> list = this.f71818k;
        if (list == null || list.isEmpty()) {
            this.f71825r.setTextColor(Color.parseColor(WheelView.f45510x));
            this.f71825r.setEnabled(false);
            this.f71831x.setVisibility(8);
        } else {
            this.f71825r.setTextColor(Color.parseColor("#0099ff"));
            this.f71825r.setEnabled(true);
            this.f71831x.setVisibility(0);
        }
    }

    /* renamed from: E9 */
    private void m77342E9() {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.note_draft_clear_notice).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.comment_clear, new DialogInterfaceOnClickListenerC19584k()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m77343F9(Note mNote) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoticeEditorActivity.class);
        intent.putExtra("editMode", true);
        intent.putExtra("_note_holder_id", DataHolder.m31235r(this, Note.class).m31239k((Note) C22765e0.m91329a(mNote)).m31238j(true).m31237g());
        String extension = mNote.getExtension();
        String strOptString = null;
        try {
            if (!C26117w.m106867s(extension)) {
                JSONObject jSONObject = new JSONObject(extension);
                String strOptString2 = jSONObject.optString("receiveParams");
                String strOptString3 = jSONObject.optString("ccParams");
                intent.putExtra("sends", strOptString2);
                intent.putExtra("toccs", strOptString3);
                strOptString = jSONObject.optString("summaryUuid");
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        intent.putExtra("summary_uuid", strOptString);
        intent.putExtra("noteBookCid", mNote.getNotebookCid());
        intent.putExtra(C10883e.f36843a, C10883e.f36870n0);
        startActivityForResult(intent, 65299);
    }

    /* renamed from: G9 */
    private void m77344G9() {
        C19618j1 c19618j1 = new C19618j1(this.f71817j, this.f71818k);
        this.f71829v = c19618j1;
        c19618j1.m77398d(this.f71816i);
        this.f71829v.m77397c(this);
        this.f71819l.setAdapter((BaseAdapter) this.f71829v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m77345H9() {
        if (this.f27009e && TextUtils.isEmpty(this.f71815h)) {
            return;
        }
        if (this.f71818k.isEmpty()) {
            this.f71820m.setVisibility(0);
        }
        InterfaceC40497b interfaceC40497b = this.f71830w;
        if (interfaceC40497b != null && !interfaceC40497b.isCanceled()) {
            this.f71830w.cancel();
        }
        InterfaceC40497b interfaceC40497bMo31222a = C40496a.m164886b().mo31222a(new C19582i());
        this.f71830w = interfaceC40497bMo31222a;
        interfaceC40497bMo31222a.mo31204a(this, new C19583j());
    }

    @Override // com.chaoxing.mobile.notify.widget.ViewSummaryItem.InterfaceC19717c
    /* renamed from: E4 */
    public void mo77361E4(Note note) {
        new CustomerDialog(getActivity()).m24883z(C8207R.string.message_notice_delete_message).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.something_xuexitong_delete, new DialogInterfaceOnClickListenerC19575b(note)).show();
    }

    /* renamed from: I9 */
    public final void m77362I9(Note note) {
        List<Note> list = this.f71818k;
        if (list != null && !list.isEmpty()) {
            int i11 = 0;
            while (true) {
                if (i11 >= this.f71818k.size()) {
                    break;
                }
                Note note2 = this.f71818k.get(i11);
                if (C26117w.m106852d(note.getCid(), note2.getCid())) {
                    this.f71818k.remove(note2);
                    break;
                }
                i11++;
            }
        }
        m77340C9();
        this.f71828u.setVisibility(8);
        if (!this.f71818k.isEmpty()) {
            this.f71829v.notifyDataSetChanged();
            m22178i9().postDelayed(new RunnableC19576c(), 10L);
            return;
        }
        if (C26117w.m106867s(this.f71815h)) {
            this.f71828u.setTipText(getString(C8207R.string.no_cotent));
        } else {
            this.f71828u.setTipText(getString(C25727R.string.common_no_search_result));
        }
        this.f71828u.setVisibility(0);
        this.f71819l.m107073x(false);
    }

    /* renamed from: J9 */
    public final List<Note> m77363J9(String kw2) {
        List<Note> listM67251N = this.f71816i == C10883e.f36870n0 ? C17335g.m67238p(this.f71817j).m67251N(kw2) : C17335g.m67238p(this.f71817j).m67250M(kw2);
        if (listM67251N == null) {
            return null;
        }
        for (int size = listM67251N.size() - 1; size >= 0; size--) {
            Note note = listM67251N.get(size);
            if ((TextUtils.isEmpty(note.getTitle()) || !note.getTitle().contains(kw2)) && (TextUtils.isEmpty(note.getAttachTitles()) || !note.getAttachTitles().contains(kw2))) {
                ContentItems contentItems = new ContentItems(this.f71817j);
                contentItems.setContentText(note.getContent());
                String txtContentText = contentItems.getTxtContentText();
                if (TextUtils.isEmpty(txtContentText) || !txtContentText.contains(kw2)) {
                    listM67251N.remove(size);
                }
            }
        }
        return listM67251N;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f71815h = keyword;
        super.mo925N8(keyword);
        m77345H9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        this.f71817j.finish();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m77341D9() {
        C40496a.m164886b().mo31222a(new C19574a()).mo31204a(this, new C19585l());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f71819l.setOnScrollListener(new C19578e());
        this.f71828u.m41461a();
        this.f71828u.setTipText(getString(C8207R.string.has_no_data));
        this.f71819l.mo107119c();
        m77344G9();
        m77345H9();
        this.f71825r.setOnClickListener(this);
        this.f71826s.setOnClickListener(this);
        this.f71820m.setVisibility(8);
        if (!C26117w.m106867s(this.f71815h)) {
            this.f71822o.setVisibility(8);
        } else {
            m77338A9();
        }
        this.f71819l.m107217F(SwipeListView.f100641V0);
        this.f71819l.setOnItemClickListener(new C19579f());
        View view = this.f71827t;
        if (view != null) {
            view.setOnClickListener(new ViewOnClickListenerC19580g());
        }
        this.f71819l.setOnRefreshListener(new C19581h());
        m77340C9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65299) {
            m77345H9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f71817j = activity;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f71815h = arguments.getString("kw");
            this.f71816i = arguments.getInt(C10883e.f36843a, 0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f71825r) {
            m77342E9();
        } else if (v11 == this.f71826s) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_noticedraft_list, (ViewGroup) null);
        m77339B9(viewInflate);
        SwipeBackLayout swipeBackLayout = new SwipeBackLayout(getContext());
        swipeBackLayout.m107196u();
        swipeBackLayout.setOnSwipeBackListener(new C19577d());
        View viewM107188m = swipeBackLayout.m107188m(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewM107188m;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        SwipeListView swipeListView = this.f71819l;
        if (swipeListView != null) {
            swipeListView.m107220N();
            C19618j1 c19618j1 = this.f71829v;
            if (c19618j1 != null) {
                c19618j1.notifyDataSetChanged();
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
}
