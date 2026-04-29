package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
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
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.SelectPersonFragment;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveNoteToHeJiListFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, C18578y0.a, View.OnClickListener, NewNoteItem.InterfaceC18800h, MoveHeJiNoteBookItem.InterfaceC18787c {

    /* renamed from: A */
    public static final int f64102A = 662;

    /* renamed from: B */
    public static final int f64103B = 636;

    /* renamed from: C */
    public static final int f64104C = 678;

    /* renamed from: D */
    public static final int f64105D = 679;

    /* renamed from: E */
    public static final int f64106E = 680;

    /* renamed from: F */
    public static final int f64107F = 688;

    /* renamed from: G */
    public static final int f64108G = 65288;

    /* renamed from: x */
    public static final String f64109x = "_heji_data_holder_id";

    /* renamed from: y */
    public static final int f64110y = 588;

    /* renamed from: z */
    public static final int f64111z = 599;

    /* renamed from: h */
    public View f64112h;

    /* renamed from: i */
    public SwipeListView f64113i;

    /* renamed from: j */
    public C18501d0 f64114j;

    /* renamed from: k */
    public View f64115k;

    /* renamed from: l */
    public View f64116l;

    /* renamed from: m */
    public TextView f64117m;

    /* renamed from: n */
    public MoveNoteToHeJiListViewModel f64118n;

    /* renamed from: o */
    public CToolbar f64119o;

    /* renamed from: p */
    public ActionView f64120p;

    /* renamed from: q */
    public ActionView f64121q;

    /* renamed from: r */
    public ActionView f64122r;

    /* renamed from: s */
    public AppCompatTextView f64123s;

    /* renamed from: t */
    public View f64124t;

    /* renamed from: u */
    public Note f64125u;

    /* renamed from: v */
    public Handler f64126v = new Handler(Looper.getMainLooper());

    /* renamed from: w */
    public CToolbar.InterfaceC8173c f64127w = new C17844c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$a */
    public class RunnableC17842a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17842a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveNoteToHeJiListFragment.this.f64113i.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$b */
    public class C17843b implements Observer<TData<String>> {
        public C17843b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(MoveNoteToHeJiListFragment.this.getContext(), data.getErrorMsg()).m23623s();
            } else {
                MoveNoteToHeJiListFragment.this.notifyDataSetChanged();
                MoveNoteToHeJiListFragment.this.m69779Q9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$c */
    public class C17844c implements CToolbar.InterfaceC8173c {
        public C17844c() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == MoveNoteToHeJiListFragment.this.f64119o.getLeftAction()) {
                MoveNoteToHeJiListFragment.this.getActivity().onBackPressed();
            } else if (actionView == MoveNoteToHeJiListFragment.this.f64119o.getRightAction()) {
                MoveNoteToHeJiListFragment.this.m69760N9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$d */
    public class C17845d implements Observer<NoteBook> {
        public C17845d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            noteBook.setParent(MoveNoteToHeJiListFragment.this.f64118n.m69860z());
            noteBook.setChildList(null);
            arrayList.add(noteBook);
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList("selectedNotebooks", arrayList);
            Intent intent = new Intent();
            intent.putExtras(bundle);
            MoveNoteToHeJiListFragment.this.getActivity().setResult(-1, intent);
            MoveNoteToHeJiListFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$e */
    public class C17846e implements Observer<Boolean> {
        public C17846e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                C6518a.m23606k(MoveNoteToHeJiListFragment.this.getContext(), "移动失败，专题内最多支持三级单元").m23623s();
            } else {
                MoveNoteToHeJiListFragment.this.m69756J9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$f */
    public class C17847f implements Observer<ArrayList<NoteInfo>> {
        public C17847f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<NoteInfo> noteInfos) {
            if (MoveNoteToHeJiListFragment.this.f64125u != null) {
                Intent intent = new Intent();
                intent.putExtra("note", MoveNoteToHeJiListFragment.this.f64125u);
                MoveNoteToHeJiListFragment.this.getActivity().setResult(-1, intent);
            } else {
                MoveNoteToHeJiListFragment.this.getActivity().setResult(-1);
            }
            MoveNoteToHeJiListFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$g */
    public class C17848g implements AdapterView.OnItemClickListener {
        public C17848g() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < MoveNoteToHeJiListFragment.this.f64113i.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (MoveNoteToHeJiListFragment.this.f27009e) {
                MoveNoteToHeJiListFragment.this.m31678w8();
            }
            parent.getItemAtPosition(position);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$h */
    public class C17849h implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (MoveNoteToHeJiListFragment.this.f27010f == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(MoveNoteToHeJiListFragment.this.getActivity().getCurrentFocus());
        }

        public C17849h() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$i */
    public class C17850i implements Observer<TData<HeJiResult>> {
        /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(TData<HeJiResult> data) {
            if (data == null || data.getResult() != 1) {
                if (MoveNoteToHeJiListFragment.this.f64113i.m107122f()) {
                    MoveNoteToHeJiListFragment.this.f64113i.m107125i();
                }
                MoveNoteToHeJiListFragment.this.f64112h.setVisibility(8);
                if (data != null) {
                    String errorMsg = data.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "获取专题失败";
                    }
                    C6518a.m23606k(MoveNoteToHeJiListFragment.this.getContext(), errorMsg).m23623s();
                    MoveNoteToHeJiListFragment.this.f64124t.setVisibility(0);
                }
            } else {
                MoveNoteToHeJiListFragment.this.f64113i.setHasMoreData(false);
                MoveNoteToHeJiListFragment.this.f64114j.notifyDataSetChanged();
                MoveNoteToHeJiListFragment.this.m69762P9();
                MoveNoteToHeJiListFragment.this.m69778H9();
            }
            MoveNoteToHeJiListFragment.this.m69761O9();
            MoveNoteToHeJiListFragment.this.m69758L9();
        }

        public C17850i() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$j */
    public class C17851j implements Observer<TData<HeJiResult>> {
        public C17851j() {
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(TData<HeJiResult> data) {
            if (MoveNoteToHeJiListFragment.this.f64113i.m107122f()) {
                MoveNoteToHeJiListFragment.this.f64113i.m107125i();
            }
            MoveNoteToHeJiListFragment.this.f64112h.setVisibility(8);
            if (data != null && data.getResult() == 1) {
                MoveNoteToHeJiListFragment.this.f64113i.setHasMoreData(false);
                MoveNoteToHeJiListFragment.this.f64114j.notifyDataSetChanged();
                MoveNoteToHeJiListFragment.this.m69762P9();
            } else if (!MoveNoteToHeJiListFragment.this.f64118n.m69812J() || MoveNoteToHeJiListFragment.this.f64118n.m69809G()) {
                if (data != null) {
                    String errorMsg = data.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "获取专题失败";
                    }
                    C6518a.m23606k(MoveNoteToHeJiListFragment.this.getContext(), errorMsg).m23623s();
                    MoveNoteToHeJiListFragment.this.f64124t.setVisibility(0);
                }
            }
            MoveNoteToHeJiListFragment.this.m69761O9();
            MoveNoteToHeJiListFragment.this.m69758L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveNoteToHeJiListFragment$k */
    public class RunnableC17852k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17852k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveNoteToHeJiListFragment.this.f64113i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: C9 */
    private void m69750C9() {
        C18501d0 c18501d0 = new C18501d0(getActivity());
        this.f64114j = c18501d0;
        c18501d0.m72597l(this.f64118n.m69804B());
        this.f64114j.m72595j(this.f64118n.m69860z());
        this.f64114j.m72590e(this.f64118n.m69808F());
        this.f64114j.m72594i(this.f64118n.m69856x());
        this.f64114j.m72598m(this);
        this.f64114j.m72589d(true);
        this.f64114j.m72596k((int) C6514d.m23592a(getContext(), 52.0f), "#FFFFFF");
        this.f64113i.setAdapter((BaseAdapter) this.f64114j);
        this.f64114j.m72600o(this.f64118n.m69816N());
    }

    /* renamed from: D9 */
    private void m69751D9() {
        this.f64113i.setHasMoreData(false);
        this.f64113i.setFooterBackground(-657672);
        this.f64113i.setFooterPaddingBottom((int) C6514d.m23592a(getActivity(), 8.0f));
        this.f64113i.setOpenLongClickMod(false);
    }

    /* renamed from: E9 */
    private void m69752E9() {
        if (this.f27009e) {
            this.f64117m.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f64117m.setText("还没有任何合集哦");
        }
    }

    /* renamed from: G9 */
    private void m69754G9() {
        this.f64119o.setVisibility(!this.f64118n.m69816N() ? 0 : 8);
        if (this.f64118n.m69811I() || this.f64118n.m69813K()) {
            this.f64123s.setText(this.f64118n.m69860z().getName());
            this.f64121q.setText(C8207R.string.f26861ok);
        } else {
            this.f64123s.setText(C8207R.string.move_note_to_heji);
            this.f64121q.setText(C8207R.string.commen_done);
        }
        m69751D9();
        m69750C9();
        m69752E9();
    }

    /* renamed from: I9 */
    private void m69755I9() {
        if (this.f64118n.m69810H()) {
            return;
        }
        if (this.f64118n.m69809G()) {
            this.f64112h.setVisibility(0);
        }
        if (!this.f64118n.m69812J()) {
            m69778H9();
            return;
        }
        try {
            this.f64118n.m69820R().observe(getViewLifecycleOwner(), new C17850i());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m69756J9() {
        LiveData<ArrayList<NoteInfo>> liveDataM69822T = this.f64118n.m69822T();
        if (liveDataM69822T != null) {
            try {
                liveDataM69822T.observe(getViewLifecycleOwner(), new C17847f());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: K9 */
    public static MoveNoteToHeJiListFragment m69757K9(Bundle args) {
        MoveNoteToHeJiListFragment moveNoteToHeJiListFragment = new MoveNoteToHeJiListFragment();
        moveNoteToHeJiListFragment.setArguments(args);
        return moveNoteToHeJiListFragment;
    }

    /* renamed from: M9 */
    private void m69759M9() {
        this.f64113i.setOnItemClickListener(new C17848g());
        this.f64113i.setOnScrollListener(new C17849h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m69760N9() {
        if (!this.f64118n.m69813K()) {
            this.f64118n.m69840p().observe(this, new C17846e());
            return;
        }
        LiveData<NoteBook> liveDataM69823W = this.f64118n.m69823W();
        if (liveDataM69823W != null) {
            try {
                liveDataM69823W.observe(getViewLifecycleOwner(), new C17845d());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m69761O9() {
        if (this.f64118n.m69809G()) {
            this.f64126v.postDelayed(new RunnableC17842a(), 500L);
        } else {
            this.f64126v.postDelayed(new RunnableC17852k(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m69762P9() {
        if (!this.f64118n.m69809G()) {
            this.f64115k.setVisibility(8);
            return;
        }
        if (this.f64118n.m69816N() || this.f64118n.m69808F() || this.f64118n.m69860z() != null) {
            this.f64116l.setVisibility(8);
        } else {
            this.f64116l.setVisibility(8);
        }
        this.f64115k.setVisibility(0);
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64119o = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        this.f64123s = titleView;
        titleView.setText(C8207R.string.move_note_to_heji);
        this.f64120p = this.f64119o.getLeftAction();
        ActionView rightAction = this.f64119o.getRightAction();
        this.f64121q = rightAction;
        rightAction.setVisibility(0);
        this.f64121q.setText(C8207R.string.commen_done);
        this.f64121q.setTextColor(getResources().getColor(C25727R.color.color_999999));
        ActionView rightAction2 = this.f64119o.getRightAction2();
        this.f64122r = rightAction2;
        rightAction2.setVisibility(8);
        this.f64113i = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f64112h = view.findViewById(C8207R.id.viewLoading);
        this.f64124t = view.findViewById(C8207R.id.viewReload);
        this.f64115k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64116l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64117m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f64119o.setOnActionClickListener(this.f64127w);
        m69759M9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        this.f64114j.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: F3 */
    public void mo69637F3() {
        this.f64113i.m107219M();
    }

    /* renamed from: H9 */
    public final void m69778H9() {
        try {
            this.f64118n.m69821S().observe(getViewLifecycleOwner(), new C17851j());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: J */
    public void mo69642J(NoteBook noteBook) {
        MoveNoteToHeJiListViewModel moveNoteToHeJiListViewModel = this.f64118n;
        if (moveNoteToHeJiListViewModel == null) {
            return;
        }
        moveNoteToHeJiListViewModel.m69826Z(noteBook).observe(this, new C17843b());
    }

    /* renamed from: Q9 */
    public void m69779Q9() {
        int iM69805C = this.f64118n.m69805C();
        if (iM69805C < 0) {
            return;
        }
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(iM69805C);
            return;
        }
        ActionView actionView = this.f64121q;
        if (actionView == null || actionView == null) {
            return;
        }
        if (iM69805C == 0) {
            actionView.setTextColor(Color.parseColor("#999999"));
            this.f64121q.setClickable(false);
        } else {
            actionView.setTextColor(Color.parseColor("#0099ff"));
            this.f64121q.setClickable(true);
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64118n.m69808F()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        return fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0;
    }

    /* renamed from: F9 */
    private void m69753F9() {
        NoteBook noteBook;
        String string;
        DataHolder dataHolderM31229e;
        Bundle arguments = getArguments();
        if (arguments != null) {
            noteBook = (NoteBook) arguments.getParcelable("noteBook");
            string = arguments.getString("_note_data_holder_id");
            int i11 = arguments.getInt(C10883e.f36843a);
            boolean z11 = arguments.getBoolean("isMove");
            boolean z12 = arguments.getBoolean("isNoteBookSelect");
            this.f64118n.m69837m0(z11);
            this.f64118n.m69843q0(z12);
            this.f64118n.m69832g0(i11);
            boolean z13 = arguments.getBoolean("isSave", false);
            this.f64118n.m69851u0(z13);
            Attachment attachment = (Attachment) arguments.getParcelable("attachment");
            if (!C26117w.m106867s(arguments.getString(SelectPersonFragment.f36769E)) && z13) {
                if (i11 == C10883e.f36851e) {
                    DataHolder dataHolderM31229e2 = DataHolder.m31229e(string, NoteInfo.class);
                    if (dataHolderM31229e2 != null) {
                        this.f64118n.m69847s0((NoteInfo) dataHolderM31229e2.m31236f());
                    }
                } else if (i11 == C10883e.f36853f && (dataHolderM31229e = DataHolder.m31229e(string, Topic.class)) != null) {
                    this.f64118n.m69855w0((Topic) dataHolderM31229e.m31236f());
                }
            }
            this.f64118n.m69827a0(attachment);
            ArrayList<Note> parcelableArrayList = arguments.getParcelableArrayList("selNoteList");
            if (parcelableArrayList == null) {
                parcelableArrayList = new ArrayList<>();
            }
            if (parcelableArrayList.isEmpty()) {
                Note note = (Note) arguments.getParcelable("selNote");
                this.f64125u = note;
                if (note != null) {
                    parcelableArrayList.add(note);
                }
            }
            this.f64118n.m69839o0(parcelableArrayList);
            ArrayList<NoteBook> parcelableArrayList2 = arguments.getParcelableArrayList("selNoteBookList");
            if (parcelableArrayList2 == null) {
                parcelableArrayList2 = new ArrayList<>();
            }
            NoteBook noteBook2 = (NoteBook) arguments.getParcelable("selNoteBook");
            if (noteBook2 != null) {
                parcelableArrayList2.add(noteBook2);
            }
            this.f64118n.m69838n0(parcelableArrayList2);
        } else {
            noteBook = null;
            string = null;
        }
        if (noteBook == null) {
            getActivity().finish();
            return;
        }
        this.f64118n.m69833h0(string);
        this.f64118n.m69829c0(true);
        this.f64118n.m69853v0(this.f27009e);
        this.f64118n.m69849t0(true);
        this.f64118n.m69841p0(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m69753F9();
        m69754G9();
        m69755I9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64118n = (MoveNoteToHeJiListViewModel) new ViewModelProvider(this).get(MoveNoteToHeJiListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_move_heji_info_list, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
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
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        initView(view);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m69760N9();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: B1 */
    public void mo69634B1(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: B4 */
    public void mo69635B4(Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: E8 */
    public void mo69636E8(final Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: G3 */
    public void mo69639G3(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: H6 */
    public void mo69640H6(Note note) {
    }

    @Override // com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: N0 */
    public void mo69647N0(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: S2 */
    public void mo69650S2(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: T8 */
    public void mo69651T8(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: V1 */
    public void mo69653V1(NoteInfo note) {
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17352g
    /* renamed from: W6 */
    public void mo67393W6(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: X4 */
    public void mo69655X4(Note note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: Z7 */
    public void mo69656Z7(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: f9 */
    public void mo69660f9(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: g0 */
    public void mo69662g0(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: h4 */
    public void mo69664h4(final Note note) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: j0 */
    public void mo69667j0(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: k2 */
    public void mo69669k2(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: p3 */
    public void mo69673p3(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: s3 */
    public void mo69675s3(NoteBook noteBook) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m69758L9() {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View view) {
    }
}
