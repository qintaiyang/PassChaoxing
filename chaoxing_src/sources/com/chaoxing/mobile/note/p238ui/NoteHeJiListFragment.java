package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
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
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.p238ui.C18578y0;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.viewmodel.NoteHeJiListViewModel;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.notify.bean.TListNewData;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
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
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p678j9.C35109t;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiListFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, C18578y0.a, View.OnClickListener, NewNoteItem.InterfaceC18800h {

    /* renamed from: M */
    public static final int f64726M = 588;

    /* renamed from: N */
    public static final int f64727N = 599;

    /* renamed from: O */
    public static final int f64728O = 662;

    /* renamed from: P */
    public static final int f64729P = 636;

    /* renamed from: Q */
    public static final int f64730Q = 678;

    /* renamed from: R */
    public static final int f64731R = 679;

    /* renamed from: S */
    public static final int f64732S = 680;

    /* renamed from: T */
    public static final int f64733T = 688;

    /* renamed from: U */
    public static final int f64734U = 65288;

    /* renamed from: V */
    public static final int f64735V = 65289;

    /* renamed from: W */
    public static final int f64736W = 689;

    /* renamed from: A */
    public ActionView f64737A;

    /* renamed from: B */
    public AppCompatTextView f64738B;

    /* renamed from: C */
    public View f64739C;

    /* renamed from: D */
    public View f64740D;

    /* renamed from: E */
    public View f64741E;

    /* renamed from: F */
    public NoteBook f64742F;

    /* renamed from: G */
    public NoteBook f64743G;

    /* renamed from: H */
    public InterfaceC17998v f64744H;

    /* renamed from: I */
    public View f64745I;

    /* renamed from: J */
    public Handler f64746J = new HandlerC33023b(this);

    /* renamed from: K */
    public InterfaceC24057a f64747K = new C17987k();

    /* renamed from: L */
    public CToolbar.InterfaceC8173c f64748L = new C17992p();

    /* renamed from: h */
    public View f64749h;

    /* renamed from: i */
    public SwipeListView f64750i;

    /* renamed from: j */
    public C18560s0 f64751j;

    /* renamed from: k */
    public View f64752k;

    /* renamed from: l */
    public View f64753l;

    /* renamed from: m */
    public TextView f64754m;

    /* renamed from: n */
    public View f64755n;

    /* renamed from: o */
    public SearchBar f64756o;

    /* renamed from: p */
    public ImageView f64757p;

    /* renamed from: q */
    public TextView f64758q;

    /* renamed from: r */
    public View f64759r;

    /* renamed from: s */
    public View f64760s;

    /* renamed from: t */
    public View f64761t;

    /* renamed from: u */
    public AnimationDrawable f64762u;

    /* renamed from: v */
    public CustomerDialog f64763v;

    /* renamed from: w */
    public NoteHeJiListViewModel f64764w;

    /* renamed from: x */
    public CToolbar f64765x;

    /* renamed from: y */
    public ActionView f64766y;

    /* renamed from: z */
    public ActionView f64767z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$a */
    public class C17977a implements Observer<TData<String>> {
        public C17977a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(NoteHeJiListFragment.this.getContext(), data.getErrorMsg()).m23623s();
            } else {
                NoteHeJiListFragment.this.notifyDataSetChanged();
                NoteHeJiListFragment.this.m70530ta();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$b */
    public class C17978b implements Observer<List<NoteBook>> {
        public C17978b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(List<NoteBook> noteBooks) {
            NoteHeJiListFragment.this.f64749h.setVisibility(8);
            if (NoteHeJiListFragment.this.f64750i.m107122f()) {
                NoteHeJiListFragment.this.f64750i.m107125i();
            }
            NoteHeJiListFragment.this.f64750i.setHasMoreData(false);
            if (NoteHeJiListFragment.this.f64744H != null) {
                NoteHeJiListFragment.this.f64744H.mo70540e(!NoteHeJiListFragment.this.f64764w.m73560L());
            }
            NoteHeJiListFragment.this.m70506ra();
            NoteHeJiListFragment.this.m70493ha();
            NoteHeJiListFragment.this.m70508sa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$c */
    public class C17979c implements Observer<TListNewData<NoteBook>> {
        public C17979c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TListNewData<NoteBook> noteBookTDataList) {
            NoteHeJiListFragment.this.f64749h.setVisibility(8);
            if (NoteHeJiListFragment.this.f64750i.m107122f()) {
                NoteHeJiListFragment.this.f64750i.m107125i();
            }
            NoteHeJiListFragment.this.f64750i.setHasMoreData(NoteHeJiListFragment.this.f64764w.m73602u() != 1);
            if (NoteHeJiListFragment.this.f64744H != null) {
                NoteHeJiListFragment.this.f64744H.mo70540e(!NoteHeJiListFragment.this.f64764w.m73560L());
            }
            if (noteBookTDataList == null || noteBookTDataList.getResult() != 1) {
                NoteHeJiListFragment.this.f64750i.setHasMoreData(false);
                if (NoteHeJiListFragment.this.f64764w.m73560L()) {
                    NoteHeJiListFragment.this.f64741E.setVisibility(0);
                } else {
                    NoteHeJiListFragment.this.f64741E.setVisibility(8);
                }
                C6518a.m23606k(NoteHeJiListFragment.this.getContext(), (noteBookTDataList == null || TextUtils.isEmpty(noteBookTDataList.getErrorMsg())) ? "加载失败" : noteBookTDataList.getErrorMsg()).m23623s();
            } else {
                NoteHeJiListFragment.this.m70508sa();
            }
            NoteHeJiListFragment.this.m70506ra();
            NoteHeJiListFragment.this.m70493ha();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$d */
    public class C17980d implements Observer<C35109t<TData<String>>> {
        public C17980d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<TData<String>> tDataResponse) {
            if (tDataResponse.isSuccessful()) {
                TData<String> tDataM139286g = tDataResponse.m139286g();
                if (tDataM139286g != null && tDataM139286g.getResult() == 1) {
                    NoteHeJiListFragment.this.f64745I.setVisibility(0);
                } else {
                    NoteHeJiListFragment.this.f64745I.setVisibility(8);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$e */
    public class RunnableC17981e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17981e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteHeJiListFragment.this.f64750i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$f */
    public class RunnableC17982f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17982f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteHeJiListFragment.this.f64750i.m107074y();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$g */
    public class C17983g implements Observer<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64772a;

        public C17983g(final NoteBook val$noteBook) {
            this.f64772a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Boolean aBoolean) {
            if (!aBoolean.booleanValue()) {
                NoteHeJiListFragment.this.m70511ua(this.f64772a.getCid(), true);
            } else {
                NoteHeJiListFragment.this.f64764w.m73604v0();
            }
            NoteHeJiListFragment.this.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$h */
    public class DialogInterfaceOnClickListenerC17984h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64774a;

        public DialogInterfaceOnClickListenerC17984h(final NoteBook val$noteBook) {
            this.f64774a = val$noteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiListFragment.this.m70519M9(this.f64774a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$i */
    public class C17985i implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64776a;

        public C17985i(final NoteBook val$noteBook) {
            this.f64776a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(@Nullable Object o11) {
            NoteHeJiListFragment.this.m70511ua(this.f64776a.getCid(), false);
            NoteHeJiListFragment.this.m70506ra();
            NoteHeJiListFragment.this.m70493ha();
            NoteHeJiListFragment.this.m70508sa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$j */
    public class C17986j implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64778a;

        public C17986j(final boolean val$needReload) {
            this.f64778a = val$needReload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 1 && this.f64778a) {
                NoteHeJiListFragment.this.m70486aa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$k */
    public class C17987k extends C24062c0 {
        public C17987k() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            NoteHeJiListFragment.this.m70486aa();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$l */
    public class C17988l implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64781a;

        public C17988l(final NoteInfo val$noteInfo) {
            this.f64781a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            this.f64781a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f64781a.isPraiseing(), NotifyFrom.TOPICBODY, this.f64781a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$m */
    public class C17989m implements Observer<NoteBook> {
        public C17989m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(NoteHeJiListFragment.this.getContext(), (Class<?>) CreateNoteHeJiActivity.class);
            if (noteBook != null && (noteBook.getCategory() == 5 || noteBook.getCategory() == 6)) {
                noteBook = null;
            }
            intent.putExtra("pNoteBook", noteBook);
            NoteHeJiListFragment.this.startActivityForResult(intent, 636);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$n */
    public class C17990n implements Observer<ArrayList<NoteBook>> {
        public C17990n() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<NoteBook> noteBooks) {
            if (NoteHeJiListFragment.this.f64751j != null) {
                NoteHeJiListFragment.this.f64751j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$o */
    public class C17991o implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17991o() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (NoteHeJiListFragment.this.f64764w.m73562N() || C26119y.m106919e0(NoteHeJiListFragment.this.getActivity())) {
                return;
            }
            NoteHeJiListFragment.this.m70486aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$p */
    public class C17992p implements CToolbar.InterfaceC8173c {
        public C17992p() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == NoteHeJiListFragment.this.f64765x.getLeftAction()) {
                NoteHeJiListFragment.this.getActivity().onBackPressed();
            } else if (actionView == NoteHeJiListFragment.this.f64765x.getRightAction()) {
                if (NoteHeJiListFragment.this.f64764w.m73559K()) {
                    NoteHeJiListFragment.this.m70499na();
                } else {
                    NoteHeJiListFragment.this.m70478K9();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$q */
    public class RunnableC17993q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17993q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteHeJiListFragment.this.f64750i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$r */
    public class C17994r implements AdapterView.OnItemLongClickListener {
        public C17994r() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (!NoteHeJiListFragment.this.f64764w.m73559K() && position >= NoteHeJiListFragment.this.f64750i.getHeaderViewsCount()) {
                if (NoteHeJiListFragment.this.f64764w.m73549A() == null) {
                    boolean unused = NoteHeJiListFragment.this.f27009e;
                }
                Object itemAtPosition = parent.getItemAtPosition(position);
                if (itemAtPosition instanceof NoteBook) {
                    NoteBook noteBook = (NoteBook) itemAtPosition;
                    if (TextUtils.equals(noteBook.getCid(), "-2") || TextUtils.equals(noteBook.getCid(), "-3") || TextUtils.equals(noteBook.getCid(), "-4")) {
                        return true;
                    }
                }
                if (!NoteHeJiListFragment.this.f27009e) {
                    NoteHeJiListFragment.this.f64750i.m107220N();
                    return true;
                }
                NoteHeJiListFragment.this.f64750i.setSlidePosition(position);
                NoteHeJiListFragment.this.mo69637F3();
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$s */
    public class C17995s implements PullToRefreshListView.InterfaceC26152c {
        public C17995s() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoteHeJiListFragment.this.m70491fa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$t */
    public class C17996t implements AdapterView.OnItemClickListener {
        public C17996t() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137133i()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < NoteHeJiListFragment.this.f64750i.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoteHeJiListFragment.this.f27009e) {
                NoteHeJiListFragment.this.m31678w8();
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) itemAtPosition;
                if (!NoteHeJiListFragment.this.f64764w.m73559K()) {
                    NoteHeJiListFragment.this.m70489da(noteBook);
                } else {
                    NoteHeJiListFragment.this.mo69642J(noteBook);
                }
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$u */
    public class C17997u implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (NoteHeJiListFragment.this.f27010f == null || scrollState == 0) {
                return;
            }
            C8162a.m31301a(NoteHeJiListFragment.this.getActivity().getCurrentFocus());
        }

        public C17997u() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiListFragment$v */
    public interface InterfaceC17998v {
        /* renamed from: e */
        void mo70540e(boolean has);
    }

    /* renamed from: O9 */
    private DataHolder m70479O9() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64764w.m73554F()).m31238j(true);
    }

    /* renamed from: P9 */
    private void m70480P9() {
        Intent intent = new Intent(getActivity(), (Class<?>) NoteHejiSearchActivity.class);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putInt("selCount", this.f64764w.m73607x().size());
        arguments.putString("_note_data_holder_id", m70479O9().m31237g());
        intent.putExtras(arguments);
        startActivityForResult(intent, 588);
    }

    /* renamed from: Q9 */
    private void m70481Q9() {
        C18560s0 c18560s0 = new C18560s0(getActivity());
        this.f64751j = c18560s0;
        c18560s0.m72902d(this);
        this.f64751j.m72908j(this.f64764w.m73552D());
        this.f64751j.m72907i(this.f64764w.m73549A());
        this.f64751j.m72901c(this.f64764w.m73559K());
        this.f64751j.m72905g(false);
        this.f64751j.m72906h(this.f64764w.m73562N());
        this.f64751j.m72904f(this.f64764w.m73607x());
        this.f64751j.m72903e(this.f64764w.m73596r());
        this.f64750i.setAdapter((BaseAdapter) this.f64751j);
        this.f64751j.m72909k(this.f64764w.m73564P());
    }

    /* renamed from: R9 */
    private void m70482R9() {
        this.f64750i.setHasMoreData(false);
        this.f64750i.setFooterBackground(-657672);
        this.f64750i.setFooterPaddingBottom((int) C6514d.m23592a(getActivity(), 8.0f));
        if (!this.f64764w.m73559K() && this.f64764w.m73562N()) {
            this.f64750i.m107217F(SwipeListView.f100641V0);
        }
        this.f64750i.mo107119c();
        if (!this.f64764w.m73564P()) {
            this.f64750i.addHeaderView(this.f64755n);
            if (this.f64764w.m73558J() && this.f64764w.m73562N()) {
                this.f64750i.addHeaderView(this.f64739C);
            }
            if (this.f64764w.m73562N()) {
                this.f64750i.addHeaderView(this.f64740D);
            }
        }
        this.f64750i.setLoadNextPageListener(new C17991o());
        this.f64750i.setOpenLongClickMod(true);
    }

    /* renamed from: S9 */
    private void m70483S9() {
        if (this.f27009e) {
            this.f64754m.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f64754m.setText("还没有任何专题哦");
        }
    }

    /* renamed from: Y9 */
    private void m70485Y9() {
        this.f64765x.setVisibility(!this.f64764w.m73564P() ? 0 : 8);
        this.f64759r.setVisibility(8);
        m70521U9();
        m70522V9();
        m70524X9();
        m70523W9();
        m70482R9();
        m70481Q9();
        m70483S9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m70486aa() {
        if (this.f64764w.m73564P() && TextUtils.isEmpty(this.f64764w.m73600t())) {
            InterfaceC17998v interfaceC17998v = this.f64744H;
            if (interfaceC17998v != null) {
                interfaceC17998v.mo70540e(!this.f64764w.m73560L());
                return;
            }
            return;
        }
        if (this.f64764w.m73560L()) {
            this.f64749h.setVisibility(0);
        }
        this.f64741E.setVisibility(8);
        this.f64752k.setVisibility(8);
        m70529qa();
        if (!this.f64764w.m73562N()) {
            try {
                this.f64764w.m73567S().observe(getViewLifecycleOwner(), new C17979c());
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        try {
            if (!this.f64764w.m73564P()) {
                m70503pa();
            }
            this.f64764w.m73568T().observe(getViewLifecycleOwner(), new C17978b());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: ba */
    public static NoteHeJiListFragment m70487ba(Bundle args) {
        NoteHeJiListFragment noteHeJiListFragment = new NoteHeJiListFragment();
        noteHeJiListFragment.setArguments(args);
        return noteHeJiListFragment;
    }

    /* renamed from: ca */
    private void m70488ca() {
        try {
            this.f64764w.m73550B().observe(getViewLifecycleOwner(), new C17990n());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m70489da(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 65289);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fa */
    public void m70491fa() {
        this.f64764w.m73584k0("");
        this.f64764w.clear();
        this.f64750i.setHasMoreData(false);
        this.f64751j.notifyDataSetChanged();
        m70486aa();
    }

    /* renamed from: ga */
    private void m70492ga() {
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        noteHeJiListViewModel.m73570V(noteHeJiListViewModel.m73552D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m70493ha() {
        if (this.f64764w.m73560L()) {
            this.f64759r.setVisibility(8);
        } else {
            this.f64759r.setVisibility(0);
        }
    }

    /* renamed from: ia */
    private void m70494ia(NoteBook selNoteBook) {
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        if (noteHeJiListViewModel == null) {
            return;
        }
        noteHeJiListViewModel.m73571X(selNoteBook).observe(this, new C17977a());
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64765x = cToolbar;
        this.f64738B = cToolbar.getTitleView();
        this.f64766y = this.f64765x.getLeftAction();
        this.f64767z = this.f64765x.getRightAction();
        this.f64737A = this.f64765x.getRightAction2();
        this.f64750i = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f64757p = (ImageView) view.findViewById(C8207R.id.ivImage);
        this.f64758q = (TextView) view.findViewById(C8207R.id.tv_Notice);
        this.f64749h = view.findViewById(C8207R.id.viewLoading);
        this.f64752k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64753l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64754m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f64741E = view.findViewById(C8207R.id.viewReload);
        this.f64759r = this.f64756o.findViewById(C8207R.id.container);
        this.f64760s = this.f64739C.findViewById(C8207R.id.rl_new_heji);
        this.f64761t = this.f64739C.findViewById(C8207R.id.tvAdd);
        View viewFindViewById = this.f64740D.findViewById(C8207R.id.cooperateContainer);
        this.f64745I = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f64765x.setOnActionClickListener(this.f64748L);
        this.f64756o.setOnClickListener(this);
        this.f64739C.setOnClickListener(this);
        this.f64740D.setOnClickListener(this);
        this.f64765x.setOnClickListener(this);
        this.f64738B.setOnClickListener(this);
        this.f64741E.setOnClickListener(this);
        m70495ka();
    }

    /* renamed from: ka */
    private void m70495ka() {
        this.f64750i.setOnItemLongClickListener(new C17994r());
        this.f64750i.setOnRefreshListener(new C17995s());
        this.f64750i.setOnItemClickListener(new C17996t());
        this.f64750i.setOnScrollListener(new C17997u());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m70499na() {
        if (!this.f64764w.m73556H()) {
            Intent intent = new Intent();
            intent.putExtra("_note_data_holder_id", m70479O9().m31237g());
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        ArrayList<NoteBook> arrayListM73555G = this.f64764w.m73555G();
        NoteBook noteBook = (arrayListM73555G == null || arrayListM73555G.isEmpty()) ? null : arrayListM73555G.get(0);
        Intent intent2 = new Intent();
        intent2.putExtra("hejiNoteBook", noteBook);
        getActivity().setResult(-1, intent2);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSetChanged() {
        this.f64751j.notifyDataSetChanged();
    }

    /* renamed from: oa */
    private void m70501oa() {
        SwipeListView swipeListView = this.f64750i;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f64750i.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f64750i.setSelection(10);
            }
            this.f64750i.postDelayed(new RunnableC17993q(), 20L);
        }
    }

    /* renamed from: pa */
    private void m70503pa() {
        try {
            this.f64764w.m73583k(AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C17980d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m70506ra() {
        if (this.f64764w.m73560L()) {
            this.f64746J.postDelayed(new RunnableC17982f(), 500L);
        } else {
            this.f64746J.postDelayed(new RunnableC17981e(), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sa */
    public void m70508sa() {
        if (!this.f64764w.m73560L()) {
            this.f64752k.setVisibility(8);
            return;
        }
        if (this.f64764w.m73564P() || this.f64764w.m73559K() || this.f64764w.m73549A() != null) {
            this.f64753l.setVisibility(8);
        } else {
            this.f64753l.setVisibility(8);
        }
        this.f64752k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m70511ua(String cid, boolean needReload) {
        this.f64764w.m73612z0(cid).observe(this, new C17986j(needReload));
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: F3 */
    public void mo69637F3() {
        this.f64750i.m107219M();
    }

    /* renamed from: J9 */
    public void m70517J9() {
        Intent intent = new Intent();
        intent.putExtra("_note_data_holder_id", m70479O9().m31237g());
        getActivity().setResult(0, intent);
    }

    /* renamed from: M9 */
    public final void m70519M9(NoteBook noteBook) {
        this.f64750i.m107220N();
        this.f64764w.m73586m(noteBook).observe(this, new C17985i(noteBook));
    }

    /* renamed from: N9 */
    public final void m70520N9(NoteBook noteBook) {
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoteHeJiActivity.class);
        intent.putExtra("noteBook", noteBook);
        startActivityForResult(intent, 636);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: S2 */
    public void mo69650S2(NoteBook noteBook) {
        this.f64750i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBook", noteBook);
        startActivityForResult(intent, 662);
    }

    /* renamed from: U9 */
    public final void m70521U9() {
        if (!this.f64764w.m73559K()) {
            this.f64767z.setActionText("");
            this.f64767z.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.icon_group_add, 0, 0, 0);
            this.f64767z.setVisibility(8);
        } else {
            this.f64767z.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            if (this.f64764w.m73556H()) {
                this.f64767z.setActionText(getString(C8207R.string.f26861ok));
                this.f64767z.setTextColor(getResources().getColor(C25727R.color.color_999999));
            } else {
                m70530ta();
            }
            this.f64767z.setVisibility(0);
        }
    }

    /* renamed from: V9 */
    public final void m70522V9() {
        this.f64737A.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: X4 */
    public void mo69655X4(Note note) {
        this.f64750i.m107220N();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
        startActivityForResult(intent, 662);
    }

    /* renamed from: X9 */
    public final void m70524X9() {
        if (this.f64764w.m73559K() && this.f64764w.m73556H()) {
            this.f64738B.setText("加入专题");
        } else if (this.f64764w.m73562N()) {
            this.f64738B.setText(getString(C8207R.string.comment_note_subject_lib));
        } else {
            this.f64738B.setText(getString(C8207R.string.comment_note_cooperate_subject));
        }
    }

    /* renamed from: Z9 */
    public boolean m70525Z9() {
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        if (noteHeJiListViewModel == null) {
            return false;
        }
        return noteHeJiListViewModel.m73557I();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64764w.m73559K()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
            return true;
        }
        m70517J9();
        return false;
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(selCount);
            return;
        }
        if (btnSubmit != null) {
            if (selCount == 0) {
                btnSubmit.setTextColor(Color.parseColor("#999999"));
                btnSubmit.setText(getString(C8207R.string.comment_done));
                btnSubmit.setClickable(false);
            } else {
                btnSubmit.setTextColor(Color.parseColor("#0099ff"));
                btnSubmit.setText(getString(C8207R.string.comment_done));
                btnSubmit.setClickable(true);
            }
        }
    }

    /* renamed from: ja */
    public void m70526ja(boolean batchEdit) {
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        if (noteHeJiListViewModel == null || batchEdit == noteHeJiListViewModel.m73557I()) {
            return;
        }
        if (!batchEdit) {
            this.f64764w.m73607x().clear();
        }
        this.f64764w.m73573Z(batchEdit);
        C18560s0 c18560s0 = this.f64751j;
        if (c18560s0 != null) {
            c18560s0.m72900b(batchEdit);
            this.f64751j.notifyDataSetChanged();
        }
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: k2 */
    public void mo69669k2(NoteBook noteBook) {
        this.f64750i.m107220N();
        this.f64764w.m73608x0(noteBook).observe(this, new C17983g(noteBook));
    }

    /* renamed from: la */
    public void m70527la(InterfaceC17998v onSearchDataListener) {
        this.f64744H = onSearchDataListener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, final int resultCode, Intent data) {
        if (requestCode == 662 && resultCode == -1) {
            this.f64750i.m107220N();
            m70491fa();
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else if (resultCode == 3) {
                if (this.f27009e || this.f64764w.m73549A() != null) {
                    getActivity().setResult(resultCode);
                    getActivity().finish();
                    return;
                }
            } else if (data != null) {
                data.getStringExtra("_note_data_holder_id");
            }
        } else if (requestCode == 678) {
            if (resultCode == -1) {
                m70491fa();
                return;
            }
        } else {
            if (requestCode == 679) {
                m70491fa();
                return;
            }
            if (requestCode == 636) {
                if (resultCode != -1 || data == null) {
                    return;
                }
                if (!this.f64764w.m73559K() || !this.f64764w.m73556H()) {
                    m70491fa();
                    return;
                } else {
                    getActivity().setResult(-1, data);
                    getActivity().finish();
                    return;
                }
            }
            if (requestCode != 680) {
                if (requestCode == 65288) {
                    if (resultCode == -1) {
                        m70491fa();
                        return;
                    }
                } else if (requestCode == 689 && resultCode == -1) {
                    getActivity().setResult(-1, data);
                    getActivity().finish();
                    return;
                }
            }
        }
        m70492ga();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: p3 */
    public void mo69673p3(NoteBook noteBook) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.something_xuexitong_cancle), null).m24869N(getString(C8207R.string.something_xuexitong_delete), new DialogInterfaceOnClickListenerC17984h(noteBook)).show();
    }

    /* renamed from: qa */
    public final void m70529qa() {
        if (this.f64764w.m73562N()) {
            this.f64761t.setVisibility(0);
        } else {
            this.f64761t.setVisibility(8);
        }
    }

    /* renamed from: ta */
    public void m70530ta() {
        int iM73553E = this.f64764w.m73553E();
        InterfaceC0162b interfaceC0162b = this.f27010f;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(iM73553E);
            return;
        }
        if (!this.f64764w.m73556H()) {
            m31677k9(this.f64767z, iM73553E);
            return;
        }
        if (this.f64742F != null && iM73553E == 0) {
            this.f64767z.setTextColor(Color.parseColor("#0099ff"));
            this.f64767z.setText(getString(C8207R.string.comment_done));
            this.f64767z.setClickable(true);
        } else if (iM73553E > 0) {
            this.f64767z.setTextColor(Color.parseColor("#0099ff"));
            this.f64767z.setText(getString(C8207R.string.comment_done));
            this.f64767z.setClickable(true);
        } else {
            if (iM73553E < 0) {
                return;
            }
            m31677k9(this.f64767z, iM73553E);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m70478K9() {
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17989m());
    }

    /* renamed from: T9 */
    private void m70484T9() {
        NoteBook noteBook;
        Bundle arguments = getArguments();
        if (arguments != null) {
            noteBook = (NoteBook) arguments.getParcelable("noteBook");
            int i11 = arguments.getInt(C10883e.f36843a);
            boolean z11 = arguments.getBoolean("choiceModel", false);
            boolean z12 = arguments.getBoolean("isMy", true);
            int i12 = arguments.getInt("limitCount", 0);
            boolean z13 = arguments.getBoolean("onlyCanSelectOne", false);
            boolean z14 = arguments.getBoolean("canNewHeJi", false);
            boolean z15 = arguments.getBoolean("isAddHeJi", false);
            int i13 = arguments.getInt("notebookType", 0);
            this.f64742F = (NoteBook) arguments.getParcelable("hejiNoteBook");
            this.f64743G = (NoteBook) arguments.getParcelable("pNoteBook");
            String string = arguments.getString("classId");
            String string2 = arguments.getString("courseId");
            String string3 = arguments.getString("_note_data_holder_id");
            this.f64764w.m73593p0(z12);
            this.f64764w.m73580h0(string3);
            this.f64764w.m73576c0(string);
            this.f64764w.m73579g0(this.f64742F);
            this.f64764w.m73577d0(string2);
            this.f64764w.m73597r0(i13);
            this.f64764w.m73575b0(z11);
            this.f64764w.m73587m0(i12);
            this.f64764w.m73574a0(z14);
            this.f64764w.m73572Y(z15);
            this.f64764w.m73578f0(i11);
            this.f64764w.m73601t0(this.f27009e);
            this.f64764w.m73599s0(z13);
        } else {
            noteBook = null;
        }
        this.f64764w.m73595q0(noteBook);
    }

    /* renamed from: ea */
    private void m70490ea(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(getActivity(), noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(getActivity(), noteInfo.getCid());
        }
        if (noteInfo.getIsPraise() == 0) {
            noteInfo.setIsPraise(1);
            noteInfo.setPraise_count(noteInfo.getPraise_count() + 1);
            noteInfo.addS_praisecount(1);
        } else {
            noteInfo.setIsPraise(0);
            noteInfo.setPraise_count(noteInfo.getPraise_count() - 1);
            noteInfo.delS_praisecount(1);
        }
        this.f64751j.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(getActivity());
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C17988l(noteInfo));
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: B1 */
    public void mo69634B1(NoteInfo noteInfo) {
        m70490ea(noteInfo);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a, com.chaoxing.mobile.note.widget.MoveHeJiNoteBookItem.InterfaceC18787c
    /* renamed from: J */
    public void mo69642J(NoteBook noteBook) {
        m70494ia(noteBook);
    }

    /* renamed from: L9 */
    public void m70518L9() {
        if (C33960f.m137133i() || !C16758f.m64957a(getContext(), false)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra("noteBook", this.f64764w.m73549A());
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        if (this.f64764w.m73551C() == 6) {
            intent.putExtra(C10883e.f36843a, C10883e.f36854f0);
        }
        if (C18586d.m73064c(getContext())) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra("classId", this.f64764w.m73592p());
        intent.putExtra("courseId", this.f64764w.m73594q());
        startActivityForResult(intent, CreateNoteFragment.f63269f2);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        if (noteHeJiListViewModel == null) {
            return;
        }
        noteHeJiListViewModel.m73581i0(keyword);
        this.f64764w.m73584k0("");
        this.f64764w.clear();
        this.f64750i.setRlWaitMoreVisibility(8);
        if (!this.f64764w.m73559K() && this.f64751j != null) {
            this.f64764w.m73585l();
        }
        notifyDataSetChanged();
        m70486aa();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        NoteHeJiListViewModel noteHeJiListViewModel = this.f64764w;
        if (noteHeJiListViewModel != null) {
            noteHeJiListViewModel.m73601t0(this.f27009e);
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
        bundle.putString("_note_data_holder_id", m70479O9().m31237g());
        C8107h.m31050e(this, NoteHeJiListFragment.class, bundle, 588);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: f9 */
    public void mo69660f9(NoteInfo noteInfo) {
        m70490ea(noteInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m70484T9();
        m70485Y9();
        AccountManager.m97946E().m98021l(this, this.f64747K);
        m70488ca();
        m70486aa();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64756o) {
            m70480P9();
        } else if (v11 == this.f64765x) {
            m70501oa();
        } else if (v11 == this.f64739C) {
            m70478K9();
        } else if (v11 == this.f64741E) {
            m70486aa();
        } else if (v11 != this.f64738B && v11 == this.f64740D) {
            Bundle bundle = new Bundle(getArguments());
            bundle.putString("_note_data_holder_id", m70479O9().m31237g());
            bundle.putBoolean("isMy", false);
            C8107h.m31050e(this, NoteHeJiListFragment.class, bundle, 689);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64764w = (NoteHeJiListViewModel) new ViewModelProvider(this).get(NoteHeJiListViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_heji_list, container, false);
        this.f64755n = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f64739C = inflater.inflate(C8207R.layout.fragment_note_heji_list_header, (ViewGroup) null);
        this.f64740D = inflater.inflate(C8207R.layout.header_cooperate_subject, (ViewGroup) null);
        this.f64756o = (SearchBar) this.f64755n.findViewById(C8207R.id.searchBar);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        AccountManager.m97946E().m97972G0(this.f64747K);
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

    @Override // com.chaoxing.mobile.note.p238ui.C18578y0.a
    /* renamed from: s3 */
    public void mo69675s3(NoteBook noteBook) {
        if (noteBook.getCategory() == 5) {
            m70520N9(noteBook);
        } else {
            NoteBookEditActivity.m69963X4(this, null, noteBook, this.f64764w.m73549A(), 636);
        }
        this.f64750i.m107220N();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m70499na();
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

    /* renamed from: ma */
    public final void m70528ma(View v11) {
    }

    /* renamed from: W9 */
    public final void m70523W9() {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View view) {
    }
}
