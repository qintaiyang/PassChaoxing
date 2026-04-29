package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.DialogInterface;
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
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem;
import com.chaoxing.mobile.note.widget.MoveHeJiNoteItem;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p010a9.C0112b;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MoveHeJiToNoteListFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, C18578y0.a, View.OnClickListener, NewNoteItem.InterfaceC18800h, MoveHeJiNoteBookItem.InterfaceC18787c, MoveHeJiNoteItem.InterfaceC18789b {

    /* renamed from: J */
    public static final String f64025J = "_heji_data_holder_id";

    /* renamed from: K */
    public static final int f64026K = 588;

    /* renamed from: L */
    public static final int f64027L = 599;

    /* renamed from: M */
    public static final int f64028M = 662;

    /* renamed from: N */
    public static final int f64029N = 636;

    /* renamed from: O */
    public static final int f64030O = 678;

    /* renamed from: P */
    public static final int f64031P = 679;

    /* renamed from: Q */
    public static final int f64032Q = 680;

    /* renamed from: A */
    public InterfaceC17837q f64033A;

    /* renamed from: B */
    public ViewOnClickListenerC18493b0 f64034B;

    /* renamed from: C */
    public View f64035C;

    /* renamed from: F */
    public View f64038F;

    /* renamed from: G */
    public View f64039G;

    /* renamed from: H */
    public View f64040H;

    /* renamed from: h */
    public View f64042h;

    /* renamed from: i */
    public SwipeListView f64043i;

    /* renamed from: j */
    public C18501d0 f64044j;

    /* renamed from: k */
    public View f64045k;

    /* renamed from: l */
    public View f64046l;

    /* renamed from: m */
    public TextView f64047m;

    /* renamed from: n */
    public MoveHeJiToNoteListViewModel f64048n;

    /* renamed from: o */
    public CToolbar f64049o;

    /* renamed from: p */
    public View f64050p;

    /* renamed from: q */
    public View f64051q;

    /* renamed from: r */
    public View f64052r;

    /* renamed from: s */
    public View f64053s;

    /* renamed from: t */
    public View f64054t;

    /* renamed from: u */
    public ActionView f64055u;

    /* renamed from: v */
    public ActionView f64056v;

    /* renamed from: w */
    public ActionView f64057w;

    /* renamed from: x */
    public AppCompatTextView f64058x;

    /* renamed from: y */
    public View f64059y;

    /* renamed from: z */
    public SearchBar f64060z;

    /* renamed from: D */
    public Handler f64036D = new Handler(Looper.getMainLooper());

    /* renamed from: E */
    public boolean f64037E = false;

    /* renamed from: I */
    public CToolbar.InterfaceC8173c f64041I = new C17829i();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$a */
    public class RunnableC17821a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17821a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveHeJiToNoteListFragment.this.f64043i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$b */
    public class RunnableC17822b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17822b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveHeJiToNoteListFragment.this.f64043i.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$c */
    public class C17823c implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64061a;

        public C17823c(final NoteBook val$noteBook) {
            this.f64061a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (!aBoolean.booleanValue()) {
                MoveHeJiToNoteListFragment.this.m69674pa(this.f64061a.getCid(), true);
            } else {
                MoveHeJiToNoteListFragment.this.f64048n.m69719f0();
            }
            MoveHeJiToNoteListFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$d */
    public class C17824d implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64063a;

        public C17824d(final boolean val$needReload) {
            this.f64063a = val$needReload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 1 && this.f64063a) {
                MoveHeJiToNoteListFragment.this.m69610V9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$e */
    public class C17825e implements ViewOnClickListenerC18493b0.a {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64065a;

        public C17825e(final NoteBook val$noteBook) {
            this.f64065a = val$noteBook;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: a */
        public void mo54128a() {
            MoveHeJiToNoteListFragment.this.f64034B.dismiss();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: b */
        public void mo54129b() {
            MoveHeJiToNoteListFragment.this.m69643J9(this.f64065a);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: c */
        public void mo54130c() {
            MoveHeJiToNoteListFragment.this.m69644K9();
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18493b0.a
        /* renamed from: d */
        public void mo54131d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$f */
    public class DialogInterfaceOnClickListenerC17826f implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17826f() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MoveHeJiToNoteListFragment.this.f64048n.m69720g();
            MoveHeJiToNoteListFragment.this.f64037E = true;
            MoveHeJiToNoteListFragment.this.m69614ca();
            MoveHeJiToNoteListFragment.this.m69619ma();
            MoveHeJiToNoteListFragment.this.m69657aa();
            MoveHeJiToNoteListFragment.this.m69621na();
            if (MoveHeJiToNoteListFragment.this.f64033A != null) {
                MoveHeJiToNoteListFragment.this.f64033A.m69682e(true ^ MoveHeJiToNoteListFragment.this.f64048n.m69690D());
            }
            MoveHeJiToNoteListFragment.this.getActivity().setResult(-1);
            MoveHeJiToNoteListFragment.this.getActivity().finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$g */
    public class C17827g implements Observer<TData<String>> {
        public C17827g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(MoveHeJiToNoteListFragment.this.getContext(), data.getErrorMsg()).m23623s();
                return;
            }
            MoveHeJiToNoteListFragment.this.notifyDataSetChanged();
            MoveHeJiToNoteListFragment.this.m69672oa();
            MoveHeJiToNoteListFragment.this.m69670la();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$h */
    public class C17828h implements Observer<ArrayList<Parcelable>> {
        public C17828h() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<Parcelable> noteBooks) {
            if (MoveHeJiToNoteListFragment.this.f64044j != null) {
                MoveHeJiToNoteListFragment.this.f64044j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$i */
    public class C17829i implements CToolbar.InterfaceC8173c {
        public C17829i() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == MoveHeJiToNoteListFragment.this.f64049o.getLeftAction()) {
                MoveHeJiToNoteListFragment.this.getActivity().onBackPressed();
            } else if (actionView == MoveHeJiToNoteListFragment.this.f64049o.getRightAction()) {
                MoveHeJiToNoteListFragment.this.m69668ja();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$j */
    public class RunnableC17830j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17830j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MoveHeJiToNoteListFragment.this.f64043i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$k */
    public class C17831k implements AdapterView.OnItemLongClickListener {
        public C17831k() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!MoveHeJiToNoteListFragment.this.f64048n.m69689C() && position >= MoveHeJiToNoteListFragment.this.f64043i.getHeaderViewsCount()) {
                if (MoveHeJiToNoteListFragment.this.f64048n.m69732o() == null) {
                    boolean unused = MoveHeJiToNoteListFragment.this.f27009e;
                }
                Object itemAtPosition = parent.getItemAtPosition(position);
                if (itemAtPosition instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) itemAtPosition;
                    if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4")) {
                        return true;
                    }
                }
                if (!MoveHeJiToNoteListFragment.this.f27009e) {
                    MoveHeJiToNoteListFragment.this.f64043i.m107220N();
                    return true;
                }
                MoveHeJiToNoteListFragment.this.f64043i.setSlidePosition(position);
                MoveHeJiToNoteListFragment.this.mo69637F3();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$l */
    public class C17832l implements PullToRefreshListView.InterfaceC26152c {
        public C17832l() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            MoveHeJiToNoteListFragment.this.m69610V9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$m */
    public class C17833m implements AdapterView.OnItemClickListener {
        public C17833m() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < MoveHeJiToNoteListFragment.this.f64043i.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (MoveHeJiToNoteListFragment.this.f27009e) {
                MoveHeJiToNoteListFragment.this.m31678w8();
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) itemAtPosition;
                if (MoveHeJiToNoteListFragment.this.f64048n.m69689C()) {
                    C6518a.m23606k(MoveHeJiToNoteListFragment.this.getContext(), "仅支持操作笔记").m23623s();
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                MoveHeJiToNoteListFragment.this.mo69642J(noteBook);
            } else if (itemAtPosition instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) itemAtPosition;
                if (!MoveHeJiToNoteListFragment.this.f64048n.m69689C()) {
                    MoveHeJiToNoteListFragment.this.m69666ia(noteInfo);
                } else {
                    MoveHeJiToNoteListFragment.this.mo69671o4(noteInfo);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$n */
    public class C17834n implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (MoveHeJiToNoteListFragment.this.f27010f == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(MoveHeJiToNoteListFragment.this.getActivity().getCurrentFocus());
        }

        public C17834n() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$o */
    public class C17835o implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Note f64075a;

        public C17835o(final Note val$note) {
            this.f64075a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(MoveHeJiToNoteListFragment.this.getActivity(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", this.f64075a.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f64075a.isCooperateNote());
            if (noteBook != null) {
                intent.putExtra("notebookCid", noteBook.getCid());
                intent.putExtra("notebookName", noteBook.getName());
            } else {
                intent.putExtra("notebookCid", "");
                intent.putExtra("notebookName", "根目录");
            }
            intent.putExtra("canClickTitle", true);
            MoveHeJiToNoteListFragment.this.startActivity(intent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$p */
    public class C17836p implements Observer<List<Parcelable>> {
        public C17836p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<Parcelable> noteBooks) {
            MoveHeJiToNoteListFragment.this.f64042h.setVisibility(8);
            if (MoveHeJiToNoteListFragment.this.f64043i.m107122f()) {
                MoveHeJiToNoteListFragment.this.f64043i.m107125i();
            }
            MoveHeJiToNoteListFragment.this.f64043i.setHasMoreData(false);
            if (MoveHeJiToNoteListFragment.this.f64033A != null) {
                MoveHeJiToNoteListFragment.this.f64033A.m69682e(!MoveHeJiToNoteListFragment.this.f64048n.m69690D());
            }
            MoveHeJiToNoteListFragment.this.m69619ma();
            MoveHeJiToNoteListFragment.this.m69657aa();
            MoveHeJiToNoteListFragment.this.m69621na();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.MoveHeJiToNoteListFragment$q */
    public interface InterfaceC17837q {
        /* renamed from: e */
        void m69682e(boolean has);
    }

    /* renamed from: O9 */
    private void m69605O9() {
        Intent intent = new Intent(getActivity(), (Class<?>) MoveHeJiToNoteSearchActivity.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt("selCount", this.f64048n.m69730m().size());
        arguments.putString("_heji_data_holder_id", m69648N9().m31237g());
        arguments.putString(NoteHeJiInfoFragment.f64441M, m69646M9().m31237g());
        intent.putExtras(arguments);
        startActivityForResult(intent, 588);
    }

    /* renamed from: P9 */
    private void m69606P9() {
        C18501d0 c18501d0 = new C18501d0(getActivity());
        this.f64044j = c18501d0;
        c18501d0.m72597l(this.f64048n.m69735r());
        this.f64044j.m72595j(this.f64048n.m69732o());
        this.f64044j.m72590e(this.f64048n.m69689C());
        this.f64044j.m72593h(this.f64048n.m69730m());
        this.f64044j.m72598m(this);
        this.f64044j.m72599n(this);
        this.f64043i.setAdapter((BaseAdapter) this.f64044j);
        this.f64044j.m72600o(this.f64048n.m69694H());
    }

    /* renamed from: R9 */
    private void m69607R9() {
        if (this.f27009e) {
            this.f64047m.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f64047m.setText("还没有任何合集哦");
        }
    }

    /* renamed from: T9 */
    private void m69609T9() {
        this.f64054t.setVisibility(8);
        this.f64050p.setVisibility(this.f64048n.m69688B() ? 0 : 8);
        this.f64049o.setVisibility(this.f64048n.m69694H() ? 8 : 0);
        m69649Q9();
        m69606P9();
        m69607R9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m69610V9() {
        if (!this.f64048n.m69694H() || !TextUtils.isEmpty(this.f64048n.m69728k())) {
            if (this.f64048n.m69690D()) {
                this.f64042h.setVisibility(0);
            }
            this.f64048n.m69697K().observe(getActivity(), new C17836p());
        } else {
            InterfaceC17837q interfaceC17837q = this.f64033A;
            if (interfaceC17837q != null) {
                interfaceC17837q.m69682e(!this.f64048n.m69690D());
            }
        }
    }

    /* renamed from: X9 */
    public static MoveHeJiToNoteListFragment m69611X9(Bundle args) {
        MoveHeJiToNoteListFragment moveHeJiToNoteListFragment = new MoveHeJiToNoteListFragment();
        moveHeJiToNoteListFragment.setArguments(args);
        return moveHeJiToNoteListFragment;
    }

    /* renamed from: Y9 */
    private void m69612Y9() {
        try {
            this.f64048n.m69733p().observe(getViewLifecycleOwner(), new C17828h());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ca */
    public void m69614ca() {
        MoveHeJiToNoteListViewModel moveHeJiToNoteListViewModel = this.f64048n;
        if (moveHeJiToNoteListViewModel == null) {
            return;
        }
        if (moveHeJiToNoteListViewModel.m69695I()) {
            this.f64050p.setVisibility(8);
        } else {
            this.f64050p.setVisibility(0);
        }
        this.f64054t.setVisibility(8);
    }

    /* renamed from: da */
    private void m69615da() {
        this.f64043i.setOnItemLongClickListener(new C17831k());
        this.f64043i.setOnRefreshListener(new C17832l());
        this.f64043i.setOnItemClickListener(new C17833m());
        this.f64043i.setOnScrollListener(new C17834n());
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64049o = cToolbar;
        AppCompatTextView titleView = cToolbar.getTitleView();
        this.f64058x = titleView;
        titleView.setText(C8207R.string.common_batch_edit);
        this.f64050p = view.findViewById(C8207R.id.edit_container);
        this.f64051q = view.findViewById(C8207R.id.rl_delete);
        this.f64052r = view.findViewById(C8207R.id.rl_move);
        this.f64053s = view.findViewById(C8207R.id.rl_Share);
        this.f64054t = view.findViewById(C8207R.id.rl_subject);
        this.f64038F = view.findViewById(C8207R.id.deleteCover);
        this.f64039G = view.findViewById(C8207R.id.moveCover);
        this.f64040H = view.findViewById(C8207R.id.shareCover);
        this.f64055u = this.f64049o.getLeftAction();
        ActionView rightAction = this.f64049o.getRightAction();
        this.f64056v = rightAction;
        rightAction.setVisibility(8);
        this.f64056v.setText(C8207R.string.common_move);
        this.f64056v.setTextColor(getResources().getColor(C25727R.color.color_999999));
        ActionView rightAction2 = this.f64049o.getRightAction2();
        this.f64057w = rightAction2;
        rightAction2.setVisibility(8);
        this.f64043i = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f64042h = view.findViewById(C8207R.id.viewLoading);
        this.f64045k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64046l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64047m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        View viewFindViewById = this.f64060z.findViewById(C8207R.id.container);
        this.f64035C = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f64049o.setOnActionClickListener(this.f64041I);
        this.f64060z.setOnClickListener(this);
        this.f64052r.setOnClickListener(this);
        this.f64051q.setOnClickListener(this);
        this.f64053s.setOnClickListener(this);
        this.f64054t.setOnClickListener(this);
        m69615da();
    }

    /* renamed from: ka */
    private void m69616ka() {
        SwipeListView swipeListView = this.f64043i;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f64043i.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f64043i.setSelection(10);
            }
            this.f64043i.postDelayed(new RunnableC17830j(), 20L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ma */
    public void m69619ma() {
        if (this.f64048n.m69690D()) {
            this.f64036D.postDelayed(new RunnableC17822b(), 500L);
        } else {
            this.f64036D.postDelayed(new RunnableC17821a(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m69621na() {
        if (!this.f64048n.m69690D()) {
            this.f64045k.setVisibility(8);
            return;
        }
        if (this.f64048n.m69694H() || this.f64048n.m69689C() || this.f64048n.m69732o() != null) {
            this.f64046l.setVisibility(8);
        } else {
            this.f64046l.setVisibility(8);
        }
        this.f64045k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        this.f64044j.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: F3 */
    public void mo69637F3() {
        this.f64043i.m107219M();
    }

    /* renamed from: I9 */
    public void m69641I9() {
        Intent intent = new Intent();
        intent.putExtra("_heji_data_holder_id", m69648N9().m31237g());
        getActivity().setResult(0, intent);
    }

    /* renamed from: K9 */
    public void m69644K9() {
        NoteBookEditActivity.m69960T4(this, null, this.f64048n.m69732o(), 636);
    }

    /* renamed from: M9 */
    public final DataHolder m69646M9() {
        SelectNoteData selectNoteData = new SelectNoteData();
        selectNoteData.addAll(this.f64048n.m69742y());
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(selectNoteData).m31238j(true);
    }

    /* renamed from: N9 */
    public final DataHolder m69648N9() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64048n.m69740w()).m31238j(true);
    }

    /* renamed from: Q9 */
    public final void m69649Q9() {
        this.f64043i.setHasMoreData(false);
        this.f64043i.setFooterBackground(-657672);
        this.f64043i.setFooterPaddingBottom((int) C6514d.m23592a(getActivity(), 8.0f));
        if (!this.f64048n.m69689C()) {
            this.f64043i.m107217F(SwipeListView.f100641V0);
        }
        this.f64043i.mo107119c();
        if (!this.f64048n.m69694H()) {
            this.f64043i.addHeaderView(this.f64059y);
        }
        this.f64043i.setOpenLongClickMod(true);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: S2 */
    public void mo69650S2(NoteBook noteBook) {
        this.f64043i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBook", noteBook);
        startActivityForResult(intent, 662);
    }

    /* renamed from: U9 */
    public boolean m69652U9() {
        return this.f64037E;
    }

    /* renamed from: W9 */
    public final void m69654W9() {
        if (this.f64048n.m69695I()) {
            C6518a.m23606k(getActivity(), "请选择要移动的笔记或文件夹").m23623s();
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        MoveHeJiToNoteListViewModel moveHeJiToNoteListViewModel = this.f64048n;
        intent.putExtra("selNoteList", moveHeJiToNoteListViewModel.m69717e(moveHeJiToNoteListViewModel.m69730m()));
        intent.putExtra("isSearchMove", this.f27009e);
        intent.putExtra("canSelectHeji", true);
        startActivityForResult(intent, 662);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: X4 */
    public void mo69655X4(Note note) {
        this.f64043i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
        startActivityForResult(intent, 662);
    }

    /* renamed from: aa */
    public final void m69657aa() {
        if (this.f64048n.m69690D()) {
            this.f64035C.setVisibility(8);
        } else {
            this.f64035C.setVisibility(0);
        }
    }

    /* renamed from: ea */
    public void m69659ea(InterfaceC17837q onSearchDataListener) {
        this.f64033A = onSearchDataListener;
    }

    /* renamed from: fa */
    public final void m69661fa() {
        if (this.f64048n.m69695I()) {
            return;
        }
        if (this.f64048n.m69741x() > 20) {
            C6518a.m23606k(getActivity(), "一次最多可转发20条笔记").m23623s();
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        C13449m.m51821K(getActivity(), 1, sourceData, this.f64048n.m69738u(), 680);
    }

    /* renamed from: ga */
    public final void m69663ga(NoteBook noteBook) {
        if (this.f64034B == null) {
            this.f64034B = new ViewOnClickListenerC18493b0(getActivity());
        }
        this.f64034B.m72525a("加同级单元");
        this.f64034B.m72528d("加子级笔记");
        this.f64034B.m72527c(new C17825e(noteBook));
        this.f64034B.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f64034B);
    }

    /* renamed from: ha */
    public void m69665ha() {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_batch_edit_delete_notice)).m24864I(getString(C8207R.string.cancel), null).m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC17826f()).show();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64048n.m69689C()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
            return true;
        }
        m69641I9();
        return false;
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: k2 */
    public void mo69669k2(NoteBook noteBook) {
        this.f64043i.m107220N();
        this.f64048n.m69723h0(noteBook).observe(this, new C17823c(noteBook));
    }

    /* renamed from: la */
    public final void m69670la() {
        if (this.f64048n.m69743z()) {
            this.f64038F.setVisibility(0);
            this.f64039G.setVisibility(0);
            this.f64051q.setClickable(false);
            this.f64052r.setClickable(false);
        } else {
            this.f64038F.setVisibility(8);
            this.f64039G.setVisibility(8);
            this.f64051q.setClickable(true);
            this.f64052r.setClickable(true);
        }
        this.f64040H.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.note.widget.MoveHeJiNoteItem.InterfaceC18789b
    /* renamed from: o4 */
    public void mo69671o4(NoteInfo note) {
        MoveHeJiToNoteListViewModel moveHeJiToNoteListViewModel = this.f64048n;
        if (moveHeJiToNoteListViewModel == null) {
            return;
        }
        moveHeJiToNoteListViewModel.m69700N(note).observe(this, new C17827g());
    }

    /* renamed from: oa */
    public void m69672oa() {
        int iM69739v = this.f64048n.m69739v();
        if (iM69739v < 0) {
            return;
        }
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(iM69739v);
        } else {
            ActionView actionView = this.f64056v;
            if (actionView != null && actionView != null) {
                if (iM69739v == 0) {
                    actionView.setTextColor(Color.parseColor("#999999"));
                    this.f64056v.setClickable(false);
                } else {
                    actionView.setTextColor(Color.parseColor("#0099ff"));
                    this.f64056v.setClickable(true);
                }
            }
        }
        m69614ca();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, final int resultCode, Intent data) {
        if (requestCode == 662 && resultCode == -1) {
            C6518a.m23606k(getContext(), "移出成功").m23618n(17, 0, 0).m23623s();
            this.f64043i.m107220N();
            this.f64048n.m69699M();
            m69619ma();
            m69657aa();
            m69621na();
            m69614ca();
            this.f64037E = true;
            this.f64043i.setHasMoreData(false);
            InterfaceC17837q interfaceC17837q = this.f64033A;
            if (interfaceC17837q != null) {
                interfaceC17837q.m69682e(true ^ this.f64048n.m69690D());
            }
            getActivity().setResult(-1, data);
            getActivity().finish();
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else if (resultCode == 3) {
                if (this.f27009e || this.f64048n.m69732o() != null) {
                    getActivity().setResult(resultCode);
                    getActivity().finish();
                    return;
                }
            } else if (data != null) {
                data.getStringExtra("_heji_data_holder_id");
                return;
            }
        } else if (requestCode == 636) {
            if (resultCode == -1) {
                m69610V9();
                return;
            }
            return;
        } else if (requestCode == 62226) {
            if (resultCode == -1) {
                m69610V9();
            }
        } else if (requestCode == 680 && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
            return;
        }
        m69613Z9();
    }

    /* renamed from: pa */
    public final void m69674pa(String cid, boolean needReload) {
        this.f64048n.m69727j0(cid).observe(this, new C17824d(needReload));
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: s3 */
    public void mo69675s3(NoteBook noteBook) {
        NoteBookEditActivity.m69964a5(this, null, noteBook, this.f64048n.m69737t(noteBook), this.f64048n.m69732o(), 636);
        this.f64043i.m107220N();
    }

    /* renamed from: S9 */
    private void m69608S9() {
        NoteBook noteBook;
        Bundle arguments = getArguments();
        if (arguments != null) {
            noteBook = (NoteBook) arguments.getParcelable("noteBook");
        } else {
            noteBook = null;
        }
        if (noteBook == null) {
            getActivity().finish();
            return;
        }
        String string = arguments.getString("_heji_data_holder_id");
        String string2 = arguments.getString(NoteHeJiInfoFragment.f64441M);
        this.f64048n.m69702P(arguments.getBoolean("choiceModel"));
        this.f64048n.m69715c0(this.f27009e);
        this.f64048n.m69712Z(noteBook);
        this.f64048n.m69707U(string);
        this.f64048n.m69705S(string2);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: J */
    public void mo69642J(NoteBook noteBook) {
        m69658ba(noteBook);
    }

    /* renamed from: J9 */
    public void m69643J9(NoteBook noteBook) {
        if (C33960f.m137133i() || !C16758f.m64957a(getContext(), false)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("useNewEditor", true);
        if (C18586d.m73064c(getContext()) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra("isSaveDraft", true);
        intent.putExtra("canChangeFolder", false);
        startActivityForResult(intent, CreateNoteFragment.f63269f2);
    }

    /* renamed from: L9 */
    public final void m69645L9() {
        m69665ha();
    }

    @Override // com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: N0 */
    public void mo69647N0(NoteBook noteBook) {
        m69663ga(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        MoveHeJiToNoteListViewModel moveHeJiToNoteListViewModel = this.f64048n;
        if (moveHeJiToNoteListViewModel == null) {
            return;
        }
        moveHeJiToNoteListViewModel.m69708V(keyword);
        this.f64048n.clear();
        this.f64043i.setRlWaitMoreVisibility(8);
        if (!this.f64048n.m69689C() && this.f64044j != null) {
            this.f64048n.m69716d();
        }
        notifyDataSetChanged();
        m69610V9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        MoveHeJiToNoteListViewModel moveHeJiToNoteListViewModel = this.f64048n;
        if (moveHeJiToNoteListViewModel != null) {
            moveHeJiToNoteListViewModel.m69715c0(this.f27009e);
        }
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17352g
    /* renamed from: W6 */
    public void mo67393W6(NoteBook noteBook) {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.putParcelable("noteBook", noteBook);
        bundle.putString("_heji_data_holder_id", m69648N9().m31237g());
        C8107h.m31050e(this, MoveHeJiToNoteListFragment.class, bundle, 588);
    }

    /* renamed from: ia */
    public final void m69666ia(Note note) {
        C32825f.m133578j().m133594m(getContext().getApplicationContext(), note.getNotebookCid()).observe(this, new C17835o(note));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m69608S9();
        m69609T9();
        m69612Y9();
        m69610V9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64049o) {
            m69616ka();
        } else if (v11 == this.f64060z) {
            m69605O9();
        } else if (v11 == this.f64052r) {
            m69654W9();
        } else if (v11 == this.f64051q) {
            m69645L9();
        } else if (v11 == this.f64053s) {
            m69661fa();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64048n = (MoveHeJiToNoteListViewModel) new ViewModelProvider(this).get(MoveHeJiToNoteListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_move_heji_info_list, container, false);
        View viewInflate2 = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f64059y = viewInflate2;
        this.f64060z = (SearchBar) viewInflate2.findViewById(C8207R.id.searchBar);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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
        m69668ja();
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

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: T8 */
    public void mo69651T8(NoteBook noteBook) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: V1 */
    public void mo69653V1(NoteInfo note) {
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: Z7 */
    public void mo69656Z7(NoteBook noteBook) {
    }

    /* renamed from: ba */
    public final void m69658ba(NoteBook selNoteBook) {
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
    /* renamed from: p3 */
    public void mo69673p3(NoteBook noteBook) {
    }

    /* renamed from: Z9 */
    private void m69613Z9() {
    }

    /* renamed from: ja */
    public final void m69668ja() {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View view) {
    }
}
