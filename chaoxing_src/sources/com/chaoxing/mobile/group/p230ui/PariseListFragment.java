package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bi.C2979d;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TTopicDataList;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicListDataLoader;
import com.chaoxing.mobile.group.bean.PariseItem;
import com.chaoxing.mobile.group.bean.PariseNote;
import com.chaoxing.mobile.group.bean.PariseSpecial;
import com.chaoxing.mobile.group.bean.PariseSpecialReply;
import com.chaoxing.mobile.group.bean.PariseWeb;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.C15879h2;
import com.chaoxing.mobile.group.p230ui.C15894k2;
import com.chaoxing.mobile.group.p230ui.ViewTopicListFooter;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.p238ui.ShareNoteListActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import es.C32898p;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p678j9.C35095f;
import p678j9.C35109t;
import ye.InterfaceC41629a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class PariseListFragment extends BaseFragment {

    /* renamed from: F */
    public static final int f53373F = 1;

    /* renamed from: G */
    public static final int f53374G = 17;

    /* renamed from: H */
    public static final int f53375H = 18;

    /* renamed from: I */
    public static final int f53376I = 19;

    /* renamed from: J */
    public static final int f53377J = 1;

    /* renamed from: K */
    public static final int f53378K = 2;

    /* renamed from: L */
    public static final int f53379L = 20;

    /* renamed from: E */
    public C15879h2 f53384E;

    /* renamed from: e */
    public Activity f53385e;

    /* renamed from: f */
    public LoaderManager f53386f;

    /* renamed from: g */
    public Button f53387g;

    /* renamed from: h */
    public TextView f53388h;

    /* renamed from: i */
    public Button f53389i;

    /* renamed from: j */
    public Button f53390j;

    /* renamed from: k */
    public ViewTopicListFooter f53391k;

    /* renamed from: l */
    public PullToRefreshListView f53392l;

    /* renamed from: m */
    public C15894k2 f53393m;

    /* renamed from: n */
    public RelativeLayout f53394n;

    /* renamed from: o */
    public ImageView f53395o;

    /* renamed from: p */
    public TextView f53396p;

    /* renamed from: q */
    public View f53397q;

    /* renamed from: r */
    public View f53398r;

    /* renamed from: s */
    public TextView f53399s;

    /* renamed from: u */
    public boolean f53401u;

    /* renamed from: v */
    public int f53402v;

    /* renamed from: x */
    public int f53404x;

    /* renamed from: y */
    public String f53405y;

    /* renamed from: z */
    public int f53406z;

    /* renamed from: t */
    public List<PariseItem> f53400t = new ArrayList();

    /* renamed from: w */
    public boolean f53403w = false;

    /* renamed from: A */
    public long f53380A = 0;

    /* renamed from: B */
    public C15894k2.h f53381B = new C15275d();

    /* renamed from: C */
    public boolean f53382C = true;

    /* renamed from: D */
    public C15879h2.e f53383D = new C15277f();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$a */
    public class C15272a implements AdapterView.OnItemClickListener {
        public C15272a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$b */
    public class C15273b implements AbsListView.OnScrollListener {
        public C15273b() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (PariseListFragment.this.f53391k.m61057f()) {
                return;
            }
            if (totalItemCount > visibleItemCount) {
                PariseListFragment.this.f53391k.m61059h(false, true);
            } else {
                PariseListFragment.this.f53391k.m61059h(false, false);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0 && view.getLastVisiblePosition() == view.getCount() - 1 && PariseListFragment.this.f53391k.getState() == 0 && PariseListFragment.this.f53391k.m61057f()) {
                PariseListFragment.this.f53391k.m61060i();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$c */
    public class C15274c implements ViewTopicListFooter.InterfaceC15833c {
        public C15274c() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.ViewTopicListFooter.InterfaceC15833c
        /* renamed from: i */
        public void mo37059i() {
            PariseListFragment pariseListFragment = PariseListFragment.this;
            if (pariseListFragment.f53382C) {
                pariseListFragment.m58987D9();
            } else {
                pariseListFragment.m59010C9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$d */
    public class C15275d implements C15894k2.h {
        public C15275d() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15894k2.h
        /* renamed from: a */
        public void mo59025a(PariseItem item) {
            if (item == null) {
                return;
            }
            PariseListFragment.this.m58992j8(item.getPraiserPuid());
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15894k2.h
        /* renamed from: b */
        public void mo59026b(PariseItem item) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            PariseListFragment.this.m59012G9(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15894k2.h
        /* renamed from: d */
        public void mo59028d(PariseItem item) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            PariseListFragment.this.m59012G9(item);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15894k2.h
        /* renamed from: c */
        public void mo59027c(PariseItem item) {
            if (item.getResourceType() != 30001 && item.getResourceType() != 30002) {
                if (item.getResourceType() != 30003 && item.getResourceType() != 30004) {
                    if (item.getResourceType() != 30005 && item.getResourceType() != 30006) {
                        if (item.getResourceType() == 30008) {
                            PariseListFragment.this.m59017L9(item);
                            return;
                        }
                        return;
                    } else {
                        PariseListFragment.this.startActivity(new Intent(PariseListFragment.this.f53385e, (Class<?>) NoticeListActivity.class));
                        return;
                    }
                }
                NoteBook notebook = item.getNotebook();
                if (notebook != null) {
                    Intent intent = new Intent(PariseListFragment.this.f53385e, (Class<?>) ShareNoteListActivity.class);
                    intent.putExtra("noteBookCid", notebook.getCid());
                    intent.putExtra("noteBookName", notebook.getName());
                    PariseListFragment.this.startActivity(intent);
                    return;
                }
                return;
            }
            if (item.getCircle() != null) {
                C14125v.m54296k(PariseListFragment.this.getContext(), item.getCircle().getId() + "", null, item.getCircle().getName());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$e */
    public class C15276e implements Observer<C35109t<TTopicDataList<PariseItem>>> {
        public C15276e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<TTopicDataList<PariseItem>> response) {
            if (response.isSuccessful()) {
                PariseListFragment.this.m59011F9(response.m139286g());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$f */
    public class C15277f implements C15879h2.e {
        public C15277f() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: a */
        public void mo52331a() {
            PariseListFragment.this.f53388h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
            PariseListFragment.this.f53388h.setCompoundDrawablePadding((int) C6514d.m23592a(PariseListFragment.this.f53385e, 4.0f));
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: b */
        public void mo52332b() {
            PariseListFragment.this.m59024z9();
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15879h2.e
        /* renamed from: c */
        public void mo52333c() {
            PariseListFragment.this.m59009A9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$g */
    public final class ViewOnClickListenerC15278g implements View.OnClickListener {
        public ViewOnClickListenerC15278g() {
        }

        public /* synthetic */ ViewOnClickListenerC15278g(PariseListFragment pariseListFragment, C15272a c15272a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                PariseListFragment.this.getActivity().onBackPressed();
            } else if (id2 == C8207R.id.viewReload) {
                PariseListFragment.this.f53397q.setVisibility(8);
                PariseListFragment.this.f53392l.m107127k();
            } else if (id2 == C8207R.id.searchBar) {
                PariseListFragment.this.m58986B9();
            } else if (id2 == C8207R.id.tvTitle) {
                PariseListFragment.this.m58990T9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$h */
    public class C15279h implements LoaderManager.LoaderCallbacks<TTopicDataList<PariseItem>> {
        public C15279h() {
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TTopicDataList<PariseItem>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 1) {
                return new TopicListDataLoader(PariseListFragment.this.getActivity(), args, PariseItem.class);
            }
            return null;
        }

        public /* synthetic */ C15279h(PariseListFragment pariseListFragment, C15272a c15272a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TTopicDataList<PariseItem>> loader, TTopicDataList<PariseItem> data) {
            PariseListFragment.this.f53386f.destroyLoader(1);
            PariseListFragment.this.m59011F9(data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TTopicDataList<PariseItem>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.PariseListFragment$i */
    public final class C15280i implements PullToRefreshListView.InterfaceC26152c {
        public C15280i() {
        }

        public /* synthetic */ C15280i(PariseListFragment pariseListFragment, C15272a c15272a) {
            this();
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            PariseListFragment.this.f53401u = true;
            PariseListFragment.this.f53406z = 0;
            PariseListFragment pariseListFragment = PariseListFragment.this;
            if (pariseListFragment.f53382C) {
                pariseListFragment.m58987D9();
            } else {
                pariseListFragment.m59010C9();
            }
        }
    }

    /* renamed from: z9 */
    public void m59024z9() {
        this.f53382C = false;
        this.f53401u = true;
        this.f53406z = 0;
        this.f53380A = 0L;
        this.f53388h.setText(C8207R.string.pcenter_myreply_my_likes);
        this.f53388h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f53388h.setCompoundDrawablePadding((int) C6514d.m23592a(this.f53385e, 4.0f));
        m59010C9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B9 */
    public void m58986B9() {
        Intent intent = new Intent(this.f53385e, (Class<?>) ReplyMeSearcherActivity.class);
        intent.putExtra("args", new Bundle());
        startActivity(intent);
    }

    /* renamed from: E9 */
    public static PariseListFragment m58988E9(Bundle args) {
        PariseListFragment pariseListFragment = new PariseListFragment();
        pariseListFragment.setArguments(args);
        return pariseListFragment;
    }

    /* renamed from: Q9 */
    private static List<Integer> m58989Q9(String text, String key, int fromIndex, List<Integer> result) {
        String upperCase = key.replaceAll(" ", "").toUpperCase();
        String upperCase2 = text.toUpperCase();
        int iIndexOf = upperCase2.indexOf(upperCase, fromIndex);
        if (iIndexOf >= 0) {
            result.add(Integer.valueOf(iIndexOf));
        }
        return (iIndexOf < 0 || iIndexOf == text.length() + (-1)) ? result : m58989Q9(upperCase2, upperCase, iIndexOf + 1, result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m58990T9() {
        if (this.f53382C) {
            m58991U9(0);
        } else {
            m58991U9(1);
        }
    }

    /* renamed from: U9 */
    private void m58991U9(int type) {
        int i11;
        this.f53384E.m61287e(this.f53383D);
        if (this.f53384E.m61286d()) {
            i11 = C8207R.drawable.blue_ic_down;
            this.f53384E.m61285c();
        } else {
            int i12 = C8207R.drawable.blue_ic_up;
            this.f53384E.m61289g(type);
            i11 = i12;
        }
        this.f53388h.setCompoundDrawablesWithIntrinsicBounds(0, 0, i11, 0);
        this.f53388h.setCompoundDrawablePadding((int) C6514d.m23592a(this.f53385e, 4.0f));
    }

    /* renamed from: A9 */
    public void m59009A9() {
        this.f53388h.setText(C8207R.string.pcenter_myreply_receive_likes);
        this.f53382C = true;
        this.f53388h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f53388h.setCompoundDrawablePadding((int) C6514d.m23592a(this.f53385e, 4.0f));
        this.f53401u = true;
        this.f53406z = 0;
        m58987D9();
    }

    /* renamed from: F9 */
    public final void m59011F9(TTopicDataList<PariseItem> data) {
        this.f53391k.m61058g();
        if (data == null || data.getResult() != 1) {
            List<PariseItem> list = this.f53400t;
            if (list == null || list.size() <= 0) {
                this.f53397q.setVisibility(0);
            }
            String errorMsg = data != null ? data.getErrorMsg() : "";
            if (C26117w.m106865q(errorMsg) && this.f53382C) {
                errorMsg = this.f53385e.getString(C25727R.string.exception_data_get_error);
            }
            C6518a.m23606k(getActivity(), errorMsg).m23623s();
        } else {
            if (data.getData() != null) {
                this.f53380A = data.getData().getLastValue();
                int lastPage = data.getData().getLastPage();
                if (this.f53400t == null || this.f53401u) {
                    this.f53402v = data.getData().getAllCount();
                    m59023S9();
                }
                List<PariseItem> list2 = data.getData().getList();
                if (list2 != null) {
                    if (this.f53401u) {
                        this.f53400t.clear();
                    }
                    this.f53393m.m61391e(this.f53382C);
                    this.f53400t.addAll(list2);
                    if (this.f53406z <= 0 && data.getData() != null) {
                        this.f53393m.m61393g(data.getData().getLastGetMsgListTime());
                    }
                    this.f53393m.notifyDataSetChanged();
                }
                if (lastPage == 1) {
                    this.f53406z = 0;
                    if (this.f53400t.isEmpty()) {
                        this.f53391k.m61059h(false, false);
                    } else {
                        this.f53391k.m61059h(false, true);
                    }
                } else {
                    this.f53406z++;
                    this.f53391k.m61059h(true, false);
                }
            } else {
                this.f53400t.clear();
                this.f53393m.notifyDataSetChanged();
            }
            if (this.f53400t.size() > 0) {
                this.f53394n.setVisibility(8);
            } else if (this.f53404x != 1) {
                this.f53394n.setVisibility(0);
                if (this.f53382C) {
                    this.f53396p.setText(getString(C8207R.string.message_no_like_message));
                } else {
                    this.f53396p.setText("暂无数据");
                }
                this.f53391k.m61059h(false, false);
            }
        }
        this.f53401u = false;
        if (this.f53392l.m107122f()) {
            this.f53392l.m107125i();
        }
    }

    /* renamed from: R9 */
    public final void m59022R9() {
        this.f53393m.m61394h(this.f53381B);
    }

    /* renamed from: S9 */
    public final void m59023S9() {
        String string = this.f53382C ? getString(C8207R.string.pcenter_myreply_receive_likes) : getString(C8207R.string.pcenter_myreply_my_likes);
        if (this.f53402v <= 0) {
            this.f53388h.setText(string);
        } else {
            this.f53388h.setText(string + "(" + C2979d.m4410a(this.f53402v) + ")");
        }
        this.f53388h.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.blue_ic_down, 0);
        this.f53388h.setCompoundDrawablePadding((int) C6514d.m23592a(this.f53385e, 4.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D9 */
    public void m58987D9() {
        String strM86783M8;
        if (!isAdded()) {
            return;
        }
        C6515e.m23596a(this.f53385e).getWidth();
        C6514d.m23592a(this.f53385e, 36.0f);
        this.f53386f.destroyLoader(1);
        Bundle bundle = new Bundle();
        if (this.f53406z <= 0) {
            strM86783M8 = C21883s.m86783M8(AccountManager.m97946E().m97969F().getPuid(), "", 20);
        } else {
            strM86783M8 = C21883s.m86783M8(AccountManager.m97946E().m97969F().getPuid(), this.f53380A + "", 20);
        }
        bundle.putString("url", strM86783M8);
        this.f53397q.setVisibility(8);
        this.f53394n.setVisibility(8);
        this.f53386f.initLoader(1, bundle, new C15279h(this, null));
    }

    private void initView(View view) {
        boolean z11;
        if (getArguments() != null) {
            z11 = getArguments().getBoolean("isShowTopBar", true);
        } else {
            z11 = true;
        }
        C15272a c15272a = null;
        if (z11) {
            if (this.f53404x != 1) {
                view.findViewById(C8207R.id.viewTitleBar).setVisibility(0);
            } else {
                view.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
            }
            Button button = (Button) view.findViewById(C8207R.id.btnLeft);
            this.f53387g = button;
            button.setOnClickListener(new ViewOnClickListenerC15278g(this, c15272a));
            this.f53388h = (TextView) view.findViewById(C8207R.id.tvTitle);
            m59023S9();
            Button button2 = (Button) view.findViewById(C8207R.id.btnRight2);
            this.f53389i = button2;
            button2.setOnClickListener(new ViewOnClickListenerC15278g(this, c15272a));
            this.f53389i.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C8207R.drawable.ic_go_group_info), (Drawable) null, (Drawable) null, (Drawable) null);
            Button button3 = (Button) view.findViewById(C8207R.id.btnRight);
            this.f53390j = button3;
            button3.setOnClickListener(new ViewOnClickListenerC15278g(this, c15272a));
            this.f53389i.setVisibility(8);
            this.f53390j.setVisibility(8);
        } else {
            view.findViewById(C8207R.id.viewTitleBar).setVisibility(8);
        }
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) view.findViewById(C8207R.id.lvReply);
        this.f53392l = pullToRefreshListView;
        pullToRefreshListView.mo107119c();
        this.f53392l.setOnItemClickListener(new C15272a());
        ViewTopicListFooter viewTopicListFooter = new ViewTopicListFooter(this.f53385e);
        this.f53391k = viewTopicListFooter;
        viewTopicListFooter.m61055d(getString(C8207R.string.public_list_no_more_hint));
        this.f53392l.addFooterView(this.f53391k);
        this.f53392l.setOnRefreshListener(new C15280i(this, c15272a));
        this.f53392l.setOnScrollListener(new C15273b());
        this.f53391k.setTopicListFooterListener(new C15274c());
        View viewFindViewById = view.findViewById(C8207R.id.viewReload);
        this.f53397q = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f53397q.setOnClickListener(new ViewOnClickListenerC15278g(this, c15272a));
        C15894k2 c15894k2 = new C15894k2(this.f53385e, this.f53400t);
        this.f53393m = c15894k2;
        this.f53392l.setAdapter((BaseAdapter) c15894k2);
        this.f53394n = (RelativeLayout) view.findViewById(C8207R.id.rl_no_list_tip);
        this.f53395o = (ImageView) view.findViewById(C8207R.id.iv_no_data_tip);
        this.f53396p = (TextView) view.findViewById(C8207R.id.tv_no_data_tip);
        this.f53395o.setVisibility(8);
        this.f53396p.setText(getString(C8207R.string.message_no_like_message));
        this.f53392l.m107127k();
        View viewFindViewById2 = view.findViewById(C8207R.id.viewLoading);
        this.f53398r = viewFindViewById2;
        this.f53399s = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
        C15879h2 c15879h2 = new C15879h2(getActivity(), this.f53388h);
        this.f53384E = c15879h2;
        c15879h2.m61288f(getString(C8207R.string.pcenter_myreply_receive_likes), getString(C8207R.string.pcenter_myreply_my_likes));
        this.f53388h.setOnClickListener(new ViewOnClickListenerC15278g(this, c15272a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j8 */
    public void m58992j8(String puId) {
        startActivity(C24702w.m101054a(getContext(), puId));
    }

    /* renamed from: C9 */
    public final void m59010C9() {
        if (!isAdded()) {
            return;
        }
        this.f53397q.setVisibility(8);
        this.f53394n.setVisibility(8);
        String str = "";
        if (this.f53406z > 0) {
            str = this.f53380A + "";
        }
        ((InterfaceC41629a) C35095f.m139223e(C21883s.f80762D).m140461n(C32898p.m133723e(C32898p.f126771b)).m140462o(InterfaceC41629a.class)).m168587o(AccountManager.m97946E().m97969F().getPuid(), str, 20).observe(this, new C15276e());
    }

    /* renamed from: G9 */
    public final void m59012G9(PariseItem item) {
        if (item.getResourceType() == 30001) {
            m59019N9(item);
            return;
        }
        if (item.getResourceType() == 30009) {
            m59021P9(item);
            return;
        }
        if (item.getResourceType() == 30003) {
            m59013H9(item);
            return;
        }
        if (item.getResourceType() == 30002) {
            m59020O9(item);
            return;
        }
        if (item.getResourceType() == 30004) {
            m59014I9(item);
            return;
        }
        if (item.getResourceType() == 30005) {
            m59015J9(item);
            return;
        }
        if (item.getResourceType() == 30006) {
            m59016K9(item);
        } else if (item.getResourceType() == 30007) {
            m59017L9(item);
        } else if (item.getResourceType() == 30008) {
            m59018M9(item);
        }
    }

    /* renamed from: H9 */
    public final void m59013H9(PariseItem item) {
        if (item.getNote() == null) {
            return;
        }
        Intent intent = new Intent(this.f53385e, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
        intent.putExtra("noteId", item.getNote().getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, item.getNote().isCooperateNote());
        try {
            intent.putExtra(C33668q.f128739i, Long.parseLong(item.getId()));
        } catch (Exception unused) {
        }
        startActivityForResult(intent, 18);
    }

    /* renamed from: I9 */
    public final void m59014I9(PariseItem item) {
        PariseNote note = item.getNote();
        if (note != null && item.getNoteReply() != null) {
            Intent intent = new Intent(this.f53385e, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("uId", AccountManager.m97946E().m97969F().getUid());
            intent.putExtra("noteId", note.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
            intent.putExtra(C33668q.f128739i, item.getNoteReply().getId());
            intent.putExtra("from", C10883e.f36823G);
            startActivityForResult(intent, 18);
        }
    }

    /* renamed from: J9 */
    public final void m59015J9(PariseItem item) {
        if (item.getNotice() == null) {
            return;
        }
        Intent intent = new Intent(this.f53385e, (Class<?>) NoticeBodyActivity.class);
        intent.putExtra(C33668q.f128738h, item.getNotice().getId());
        intent.putExtra("idCode", item.getNotice().getIdCode());
        startActivityForResult(intent, 19);
    }

    /* renamed from: K9 */
    public final void m59016K9(PariseItem item) {
        if (item.getNotice() != null && item.getNoticeReply() != null) {
            Intent intent = new Intent(this.f53385e, (Class<?>) NoticeBodyActivity.class);
            intent.putExtra(C33668q.f128738h, item.getNotice().getId());
            intent.putExtra("idCode", item.getNotice().getIdCode());
            intent.putExtra(C33668q.f128739i, item.getNoticeReply().getId());
            intent.putExtra(C10883e.f36843a, C10883e.f36823G);
            startActivityForResult(intent, 19);
        }
    }

    /* renamed from: L9 */
    public final void m59017L9(PariseItem item) {
        PariseSpecial special = item.getSpecial();
        if (special == null) {
            return;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(special.getOpenUrl());
        webViewerParams.setTitle(special.getName());
        webViewerParams.setUseClientTool(2);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f53385e, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    /* renamed from: M9 */
    public final void m59018M9(PariseItem item) {
        PariseSpecialReply specialReply = item.getSpecialReply();
        if (specialReply == null) {
            return;
        }
        startActivity(TopicBodyFragment.m59463yc(this.f53385e, specialReply.getCircleId() + "", null, null, specialReply.getId()));
    }

    /* renamed from: N9 */
    public final void m59019N9(PariseItem item) {
        if (item.getCircle() != null && item.getTopic() != null) {
            Topic topic = new Topic();
            topic.setId(item.getTopic().getId());
            Group group = new Group();
            group.setId(item.getCircle().getId() + "");
            group.setBbsid(item.getCircle().getBbsid());
            group.setName(item.getCircle().getName());
            TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 3);
            try {
                topicArgsBean.setReplyId(Integer.parseInt(item.getId()));
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
            topicArgsBean.setShowFrom(true);
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
            Intent intent = new Intent(this.f53385e, (Class<?>) TopicBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
            bundle.putString("groupId", item.getCircle().getId() + "");
            bundle.putLong("topicId", (long) item.getTopic().getId());
            try {
                bundle.putLong(C33668q.f128739i, Long.parseLong(item.getId()));
            } catch (NumberFormatException e12) {
                e12.printStackTrace();
            }
            bundle.putInt("from", 2);
            bundle.putBoolean("showFrom", true);
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 17);
        }
    }

    /* renamed from: O9 */
    public final void m59020O9(PariseItem item) {
        if (item.getCircle() != null && item.getTopic() != null && item.getTopicReply() != null) {
            Topic topic = new Topic();
            topic.setId(item.getTopic().getId());
            Group group = new Group();
            group.setId(item.getCircle().getId() + "");
            group.setBbsid(item.getCircle().getBbsid());
            group.setName(item.getCircle().getName());
            TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 3);
            topicArgsBean.setReplyId(item.getTopicReply().getId());
            topicArgsBean.setShowFrom(true);
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
            Intent intent = new Intent(this.f53385e, (Class<?>) TopicBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
            bundle.putString("groupId", item.getCircle().getId() + "");
            bundle.putLong("topicId", (long) item.getTopic().getId());
            try {
                bundle.putLong(C33668q.f128739i, item.getTopicReply().getId());
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
            bundle.putInt("from", 3);
            bundle.putBoolean("showFrom", true);
            intent.putExtra("args", bundle);
            startActivityForResult(intent, 17);
        }
    }

    /* renamed from: P9 */
    public final void m59021P9(PariseItem item) {
        if (item.getWeb() == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22935D("openWeb");
        PariseWeb web = item.getWeb();
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(web.getUrl());
        Intent intent = new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivity(intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f53385e = activity;
        this.f53386f = getLoaderManager();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (container == null) {
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            this.f53385e.onBackPressed();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f53404x = arguments.getInt("from");
            this.f53405y = arguments.getString("searchContent");
        }
        View viewInflate = inflater.inflate(C8207R.layout.fragment_replyme_list, container, false);
        initView(viewInflate);
        m59022R9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (this.f53403w) {
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager.getBackStackEntryCount() > 0) {
                fragmentManager.popBackStack();
            }
            this.f53403w = false;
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
