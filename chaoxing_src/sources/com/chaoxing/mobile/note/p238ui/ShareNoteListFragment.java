package com.chaoxing.mobile.note.p238ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.C17357l;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.ShareNoteBook;
import com.chaoxing.mobile.note.bean.TShareNoteDataList;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.viewmodel.ShareNoteListViewModel;
import com.chaoxing.mobile.note.widget.NoteListTitleBar;
import com.chaoxing.mobile.note.widget.ShareNoteItemView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import de.C32518b;
import dk.C32610h;
import dk.C32617o;
import dk.C32625w;
import dk.C32626x;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p548ek.C32825f;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareNoteListFragment extends BaseSearchFragment implements AdapterView.OnItemClickListener, View.OnClickListener {

    /* renamed from: Y */
    public static final int f65565Y = 20;

    /* renamed from: Z */
    public static final int f65566Z = 66;

    /* renamed from: A */
    public TextView f65567A;

    /* renamed from: B */
    public int f65568B;

    /* renamed from: C */
    public View f65569C;

    /* renamed from: D */
    public String f65570D;

    /* renamed from: E */
    public View f65571E;

    /* renamed from: F */
    public Activity f65572F;

    /* renamed from: G */
    public C17337i f65573G;

    /* renamed from: I */
    public Account f65575I;

    /* renamed from: J */
    public int f65576J;

    /* renamed from: K */
    public Account f65577K;

    /* renamed from: L */
    public int f65578L;

    /* renamed from: M */
    public View f65579M;

    /* renamed from: N */
    public ImageView f65580N;

    /* renamed from: O */
    public TextView f65581O;

    /* renamed from: P */
    public ImageView f65582P;

    /* renamed from: Q */
    public String f65583Q;

    /* renamed from: R */
    public String f65584R;

    /* renamed from: S */
    public NoteBook f65585S;

    /* renamed from: T */
    public int f65586T;

    /* renamed from: V */
    public String f65588V;

    /* renamed from: W */
    public ShareNoteListViewModel f65589W;

    /* renamed from: j */
    public SwipeListView f65593j;

    /* renamed from: k */
    public View f65594k;

    /* renamed from: l */
    public View f65595l;

    /* renamed from: m */
    public Button f65596m;

    /* renamed from: n */
    public Button f65597n;

    /* renamed from: o */
    public TextView f65598o;

    /* renamed from: p */
    public RelativeLayout f65599p;

    /* renamed from: q */
    public TextView f65600q;

    /* renamed from: r */
    public boolean f65601r;

    /* renamed from: s */
    public String f65602s;

    /* renamed from: t */
    public NoteListTitleBar f65603t;

    /* renamed from: u */
    public String f65604u;

    /* renamed from: v */
    public String f65605v;

    /* renamed from: w */
    public String f65606w;

    /* renamed from: x */
    public String f65607x;

    /* renamed from: y */
    public ShareNoteListAdapter f65608y;

    /* renamed from: z */
    public int f65609z;

    /* renamed from: h */
    public List<NoteInfo> f65591h = new ArrayList();

    /* renamed from: i */
    public List<Parcelable> f65592i = new ArrayList();

    /* renamed from: H */
    public Handler f65574H = new Handler();

    /* renamed from: U */
    public int f65587U = 0;

    /* renamed from: X */
    public int f65590X = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$a */
    public class C18209a implements InterfaceC40498c<NoteBook> {
        public C18209a() {
        }

        /* renamed from: a */
        public NoteBook m71374a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM67444b = new C17357l(ShareNoteListFragment.this.f65572F.getApplicationContext()).m67444b();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM67444b;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoteBook doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteBook noteBookM71374a = m71374a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noteBookM71374a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$b */
    public class C18210b implements PullToRefreshListView.InterfaceC26152c {
        public C18210b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ShareNoteListFragment.this.f65590X = 1;
            ShareNoteListFragment.this.m71369U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$c */
    public class C18211c implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C18211c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(ShareNoteListFragment.this.f65572F)) {
                return;
            }
            ShareNoteListFragment.this.m71369U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$d */
    public class C18212d implements ShareNoteItemView.InterfaceC18927h {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$d$a */
        public class a implements Observer<Note> {

            /* renamed from: a */
            public final /* synthetic */ NoteInfo f65614a;

            public a(final NoteInfo val$noteInfo) {
                this.f65614a = val$noteInfo;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(Note note) {
                if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                    ShareNoteListFragment.this.m71346Z9(this.f65614a);
                } else {
                    C6518a.m23606k(ShareNoteListFragment.this.f65572F, "笔记未同步，请同步后再转发").m23623s();
                }
            }
        }

        public C18212d() {
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: B1 */
        public void mo70692B1(NoteInfo noteInfo) {
            ShareNoteListFragment.this.m71345Y9(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: a */
        public void mo70694a(String notebookCid, String notebookName) {
            ShareNoteListFragment.this.m71364O9(notebookCid, notebookName);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: b */
        public void mo70695b(NoteInfo noteInfo) {
            LastReply lastReply;
            if (C33960f.m137134j(1000L) || (lastReply = noteInfo.getLastReply()) == null) {
                return;
            }
            Intent intent = new Intent(ShareNoteListFragment.this.f65572F, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent.putExtra("from", C10883e.f36823G);
            intent.putExtra(C33668q.f128739i, lastReply.getReplyId());
            intent.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent.putExtra("createrId", noteInfo.getCreaterId());
            intent.putExtra("notebookCid", noteInfo.getNotebookCid());
            intent.putExtra("notebookName", noteInfo.getNotebookName());
            ShareNoteListFragment.this.f65572F.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: j0 */
        public void mo70697j0(NoteInfo noteInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            Intent intent = new Intent(ShareNoteListFragment.this.getContext(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent.putExtra("edit", true);
            ShareNoteListFragment.this.getContext().startActivity(intent);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: g0 */
        public void mo70696g0(NoteInfo noteInfo) {
            try {
                C32825f.m133578j().m133593l(ShareNoteListFragment.this.getContext().getApplicationContext(), noteInfo.getCid()).observe(ShareNoteListFragment.this.getViewLifecycleOwner(), new a(noteInfo));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: V1 */
        public void mo70693V1(NoteInfo noteInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$e */
    public class DialogInterfaceOnClickListenerC18213e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65616a;

        public DialogInterfaceOnClickListenerC18213e(final NoteInfo val$mNote) {
            this.f65616a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareNoteListFragment.this.m71347aa(this.f65616a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$f */
    public class ViewOnClickListenerC18214f implements View.OnClickListener {
        public ViewOnClickListenerC18214f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareNoteListFragment.this.f65593j.setSelection(0);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$g */
    public class C18215g implements Observer<C32518b<TShareNoteDataList>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$g$a */
        public class a implements View.OnClickListener {
            public a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                ShareNoteListFragment.this.m71369U9();
                NBSActionInstrumentation.onClickEventExit();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$g$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!ShareNoteListFragment.this.f65593j.m107071v() && !ShareNoteListFragment.this.f65593j.m107070u()) {
                    ShareNoteListFragment.this.f65593j.m107074y();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18215g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TShareNoteDataList> tShareNoteDataListApiResponse) {
            String str;
            List<ShareNoteBook> folderList;
            if (!tShareNoteDataListApiResponse.m132375f()) {
                ShareNoteListFragment.this.f65594k.setVisibility(8);
                ShareNoteListFragment.this.f65593j.m107074y();
                ShareNoteListFragment.this.f65593j.m107125i();
                ShareNoteListFragment.this.f65567A.setVisibility(8);
                ShareNoteListFragment.this.f65579M.setVisibility(8);
                TShareNoteDataList tShareNoteDataList = tShareNoteDataListApiResponse.f125855c;
                if (tShareNoteDataList == null) {
                    tShareNoteDataList = new TShareNoteDataList();
                }
                if (tShareNoteDataList.getResult() == 1) {
                    if (tShareNoteDataList.getData() != null) {
                        ShareNoteListFragment.this.f65609z = tShareNoteDataList.getData().getAllCount();
                    }
                    if (ShareNoteListFragment.this.f65590X == 1) {
                        ShareNoteListFragment.this.f65592i.clear();
                        ShareNoteListFragment.this.f65591h.clear();
                    }
                    if (ShareNoteListFragment.this.f65592i.isEmpty() && tShareNoteDataList.getData() != null && !ShareNoteListFragment.this.f27009e && (folderList = tShareNoteDataList.getData().getFolderList()) != null) {
                        ShareNoteListFragment.this.f65592i.addAll(folderList);
                    }
                    if (ShareNoteListFragment.this.f65587U == 3 && tShareNoteDataList.getData() != null && tShareNoteDataList.getData().getOpenedState() == 0 && !C26117w.m106852d(tShareNoteDataList.getData().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                        C6518a.m23605j(ShareNoteListFragment.this.f65572F, C8207R.string.notebook_detail_private_preview_tip).m23623s();
                        if (!C26117w.m106867s(ShareNoteListFragment.this.f65588V)) {
                            Note note = new Note();
                            note.setCid(ShareNoteListFragment.this.f65588V);
                            EventBus.getDefault().post(new C32625w(note));
                        }
                        ShareNoteListFragment.this.f65572F.finish();
                        return;
                    }
                    if (tShareNoteDataList.getData() != null && tShareNoteDataList.getData().getList() != null) {
                        ShareNoteListFragment.this.f65591h.addAll(tShareNoteDataList.getData().getList());
                        ShareNoteListFragment.this.f65592i.addAll(tShareNoteDataList.getData().getList());
                    }
                    ShareNoteListFragment.this.f65608y.notifyDataSetChanged();
                    if (ShareNoteListFragment.this.f65591h.size() >= ShareNoteListFragment.this.f65609z) {
                        ShareNoteListFragment.this.f65593j.setHasMoreData(false);
                    } else {
                        ShareNoteListFragment.this.f65593j.setHasMoreData(true);
                        ShareNoteListFragment.this.f65590X++;
                    }
                    if (ShareNoteListFragment.this.f65592i.isEmpty()) {
                        if (ShareNoteListFragment.this.f65585S != null && (TextUtils.equals(ShareNoteListFragment.this.f65583Q, ShareNoteListFragment.this.f65585S.getCid()) || TextUtils.equals(ShareNoteListFragment.this.f65584R, ShareNoteListFragment.this.f65585S.getCid()))) {
                            ShareNoteListFragment.this.f65579M.setVisibility(0);
                            ShareNoteListFragment.this.f65567A.setVisibility(8);
                        } else {
                            ShareNoteListFragment.this.f65579M.setVisibility(8);
                            ShareNoteListFragment.this.f65567A.setVisibility(0);
                            if (tShareNoteDataList.getData() != null && tShareNoteDataList.getData().getNotebookDeleted() == 1) {
                                if (!C26117w.m106867s(ShareNoteListFragment.this.f65604u)) {
                                    ShareNoteListFragment.this.f65597n.setVisibility(8);
                                }
                            } else if (!C26117w.m106867s(ShareNoteListFragment.this.f65604u)) {
                                ShareNoteListFragment.this.f65597n.setVisibility(0);
                            }
                            if (C26117w.m106867s(tShareNoteDataList.getMsg())) {
                                TextView textView = ShareNoteListFragment.this.f65567A;
                                if (ShareNoteListFragment.this.f27009e) {
                                    str = "暂无搜索结果";
                                } else {
                                    str = "亲，小伙伴还没有共享笔记哦";
                                }
                                textView.setText(str);
                            } else {
                                ShareNoteListFragment.this.f65567A.setText(tShareNoteDataList.getMsg());
                            }
                        }
                    } else {
                        ShareNoteListFragment.this.m71368T9();
                    }
                } else {
                    if (ShareNoteListFragment.this.f65592i.isEmpty()) {
                        ShareNoteListFragment.this.f65595l.setVisibility(0);
                        ShareNoteListFragment.this.f65595l.setOnClickListener(new a());
                    }
                    String errorMsg = tShareNoteDataList.getErrorMsg();
                    if (C26117w.m106865q(errorMsg)) {
                        errorMsg = "加载失败";
                    }
                    C6518a.m23606k(ShareNoteListFragment.this.f65572F, errorMsg).m23623s();
                }
                ShareNoteListFragment.this.f65593j.m107075z(true, null);
                ShareNoteListFragment.this.f65574H.post(new b());
                ShareNoteListFragment.this.m71371X9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$h */
    public class RunnableC18216h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18216h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShareNoteListFragment.this.f65599p.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$i */
    public class C18217i implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65621a;

        public C18217i(final NoteInfo val$noteInfo) {
            this.f65621a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData != null && pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                ShareNoteListFragment.this.f65608y.notifyDataSetChanged();
                C17355j.m67430a().m67433d(this.f65621a, NotifyFrom.TOPICBODY);
            }
            this.f65621a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f65621a.isPraiseing(), NotifyFrom.TOPICBODY, this.f65621a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareNoteListFragment$j */
    public class C18218j implements InterfaceC40499d<NoteBook> {
        public C18218j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoteBook noteBook) {
            Intent intent = new Intent(ShareNoteListFragment.this.getActivity(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", noteBook);
            if (C18586d.m73064c(ShareNoteListFragment.this.getContext())) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra("useNewEditor", true);
            intent.putExtra("isSaveDraft", true);
            ShareNoteListFragment.this.startActivityForResult(intent, CreateNoteFragment.f63269f2);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable t11) {
        }
    }

    /* renamed from: S9 */
    private void m71343S9(View view) {
        this.f65601r = true;
        this.f65599p = (RelativeLayout) view.findViewById(C8207R.id.rlPersonnalNote);
        this.f65600q = (TextView) view.findViewById(C8207R.id.tvPersonnalNote);
        View viewFindViewById = view.findViewById(C8207R.id.viewTitleBar);
        this.f65571E = viewFindViewById;
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC18214f());
        this.f65603t = (NoteListTitleBar) this.f65571E;
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.listView);
        this.f65593j = swipeListView;
        swipeListView.setFooterBackground(-657672);
        this.f65593j.setFooterPaddingBottom((int) C6514d.m23592a(this.f65572F, 8.0f));
        this.f65593j.setOnItemClickListener(this);
        this.f65594k = view.findViewById(C8207R.id.viewLoading);
        this.f65595l = view.findViewById(C8207R.id.viewReload);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f65567A = textView;
        textView.setText("亲，小伙伴还没有共享笔记哦");
        this.f65595l.setOnClickListener(this);
        this.f65579M = view.findViewById(C8207R.id.viewNoData);
        this.f65580N = (ImageView) view.findViewById(C8207R.id.iv_img);
        this.f65581O = (TextView) view.findViewById(C8207R.id.tvTip);
        this.f65582P = (ImageView) view.findViewById(C8207R.id.tvCreate);
        this.f65569C.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f65596m = button;
        button.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f65597n = button2;
        button2.setOnClickListener(this);
        this.f65598o = (TextView) view.findViewById(C8207R.id.tvTitle);
    }

    /* renamed from: V9 */
    public static ShareNoteListFragment m71344V9(String noteBookCid, String noteBookName, String kw2) {
        ShareNoteListFragment shareNoteListFragment = new ShareNoteListFragment();
        if (!C26117w.m106867s(noteBookCid)) {
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", noteBookCid);
            bundle.putString("noteBookName", noteBookName);
            bundle.putString("kw", kw2);
            shareNoteListFragment.setArguments(bundle);
        }
        return shareNoteListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m71346Z9(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m71347aa(mNote);
        } else {
            m71348ba(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m71347aa(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f65572F, mNote));
        C13449m.m51823M(this.f65572F, sourceData);
    }

    /* renamed from: ba */
    private void m71348ba(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f65572F);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18213e(mNote));
        customerDialog.show();
    }

    /* renamed from: O9 */
    public final void m71364O9(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f65572F, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        startActivity(intent);
    }

    /* renamed from: Q9 */
    public void m71366Q9(String title) {
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra("noteBook", this.f65585S);
        intent.putExtra("canChangeFolder", false);
        if (C18586d.m73064c(getContext())) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra("title", title);
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        startActivity(intent);
    }

    /* renamed from: R9 */
    public final void m71367R9(String noteBookCid, String noteBookName) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(10);
        NoteBook noteBook = new NoteBook();
        noteBook.setCid(noteBookCid);
        noteBook.setName(noteBookName);
        sourceData.setNoteBook(noteBook);
        C13449m.m51823M(this.f65572F, sourceData);
    }

    /* renamed from: W9 */
    public final void m71370W9(NoteInfo noteInfo) {
        Intent intent = new Intent(this.f65572F, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", noteInfo.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
        intent.putExtra(C10883e.f36843a, C10883e.f36814A);
        if (this.f65586T == C10883e.f36826J) {
            intent.putExtra("isShowSign", false);
            intent.putExtra("isShowTitleLeft", false);
        }
        startActivity(intent);
    }

    /* renamed from: X9 */
    public void m71371X9() {
        int i11;
        if ("fromFlowers".equals(this.f65602s) && this.f65601r && (i11 = this.f65578L) > 0 && i11 - this.f65609z > 0 && !this.f65577K.getUid().equals(this.f65575I.getUid())) {
            this.f65599p.setVisibility(0);
            this.f65576J = this.f65575I.getSex();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("其中有");
            sb2.append(this.f65578L - this.f65609z);
            sb2.append("条为");
            sb2.append(this.f65576J == 1 ? "他" : "她");
            sb2.append("的私有笔记，您不能看到哦");
            SpannableString spannableString = new SpannableString(sb2.toString());
            spannableString.setSpan(new ForegroundColorSpan(SupportMenu.CATEGORY_MASK), 3, String.valueOf(this.f65578L).length() + 4, 33);
            this.f65600q.append(spannableString);
            this.f65574H.postDelayed(new RunnableC18216h(), 5000L);
        }
        this.f65601r = false;
    }

    /* renamed from: da */
    public final void m71373da(List<UserFlower> list) {
        List<NoteInfo> list2 = this.f65591h;
        if (list2 == null || list == null) {
            return;
        }
        for (NoteInfo noteInfo : list2) {
            if (noteInfo.getFlowerData() == null) {
                for (int i11 = 0; i11 < list.size(); i11++) {
                    UserFlower userFlower = list.get(i11);
                    if (noteInfo.getCreaterId().equals(userFlower.getUid()) || noteInfo.getCreaterPuid().equals(userFlower.getPuid())) {
                        noteInfo.setFlowerData(userFlower);
                        break;
                    }
                }
            }
        }
        this.f65608y.notifyDataSetChanged();
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        if (C26119y.m106919e0(this.f65572F) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5) {
            return;
        }
        List<NoteInfo> list = this.f65591h;
        if (list != null && !list.isEmpty()) {
            Iterator<NoteInfo> it = this.f65591h.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NoteInfo next = it.next();
                if (C26117w.m106852d(noteM132613a.getCid(), next.getCid())) {
                    this.f65591h.remove(next);
                    this.f65592i.remove(next);
                    break;
                }
            }
        }
        if (this.f65592i.isEmpty()) {
            NoteBook noteBook = this.f65585S;
            if (noteBook == null || !(TextUtils.equals(this.f65583Q, noteBook.getCid()) || TextUtils.equals(this.f65584R, this.f65585S.getCid()))) {
                this.f65579M.setVisibility(8);
                this.f65567A.setVisibility(0);
                this.f65567A.setText("亲，小伙伴还没有共享笔记哦");
            } else {
                this.f65579M.setVisibility(0);
                this.f65567A.setVisibility(8);
            }
        } else {
            this.f65579M.setVisibility(8);
            this.f65567A.setVisibility(8);
        }
        this.f65608y.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m71345Y9(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f65572F, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f65572F, noteInfo.getCid());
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
        this.f65608y.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f65572F);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C18217i(noteInfo));
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f65591h.clear();
        this.f65592i.clear();
        this.f65590X = 1;
        this.f65570D = keyword;
        this.f65608y.notifyDataSetChanged();
        m71369U9();
    }

    /* renamed from: P9 */
    public void m71365P9() {
        C40496a.m164886b().mo31222a(new C18209a()).mo31204a(this, new C18218j());
    }

    /* renamed from: U9 */
    public final void m71369U9() {
        try {
            if (!AccountManager.m97946E().m98013d0()) {
                this.f65572F.finish();
                return;
            }
            if (this.f65608y.getCount() == 0) {
                this.f65594k.setVisibility(0);
            }
            this.f65595l.setVisibility(8);
            this.f65595l.setOnClickListener(null);
            this.f65589W.m73933a(AccountManager.m97946E().m97969F().getPuid(), this.f65606w, this.f65604u, null, this.f65570D, 128, this.f65568B, this.f65590X, 20).observe(getViewLifecycleOwner(), new C18215g());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ca */
    public final void m71372ca(final NoteInfo dynamicDataInfo) {
        m71370W9(dynamicDataInfo);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        EventBus.getDefault().register(this);
        NoteBook noteBook = this.f65585S;
        if (noteBook != null && TextUtils.equals(this.f65583Q, noteBook.getCid())) {
            this.f65580N.setImageResource(C8207R.drawable.icon_my_resume);
            this.f65581O.setText("您暂时还没有上传简历哦～");
            this.f65582P.setBackgroundResource(C8207R.drawable.icon_upload_resume);
            this.f65582P.setOnClickListener(this);
        } else {
            NoteBook noteBook2 = this.f65585S;
            if (noteBook2 != null && TextUtils.equals(this.f65584R, noteBook2.getCid())) {
                this.f65580N.setImageResource(C8207R.drawable.icon_my_works);
                this.f65581O.setText("快上传自己创作的各种作品吧");
                this.f65582P.setBackgroundResource(C8207R.drawable.icon_upload_works);
                this.f65582P.setOnClickListener(this);
            }
        }
        this.f65593j.mo107119c();
        this.f65593j.setOnRefreshListener(new C18210b());
        this.f65593j.setLoadNextPageListener(new C18211c());
        if (!this.f27009e) {
            this.f65593j.addHeaderView(this.f65569C);
            if (C26117w.m106867s(this.f65604u) && TextUtils.isEmpty(this.f65606w)) {
                this.f65597n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
                this.f65597n.setVisibility(0);
                this.f65598o.setText("好友笔记");
                this.f65598o.setVisibility(8);
            } else {
                this.f65603t.f68844b.setVisibility(8);
                this.f65598o.setVisibility(0);
                this.f65596m.setVisibility(0);
                if (!C26117w.m106867s(this.f65604u)) {
                    this.f65598o.setText(this.f65605v);
                    this.f65597n.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.group_shared, 0, 0, 0);
                    this.f65597n.setVisibility(0);
                } else if (!C26117w.m106867s(this.f65606w)) {
                    if (!C26117w.m106867s(this.f65607x)) {
                        this.f65598o.setText(this.f65607x);
                    } else {
                        this.f65598o.setText(this.f65572F.getString(C8207R.string.tab_note));
                    }
                    this.f65597n.setVisibility(8);
                }
            }
            NoteBook noteBook3 = this.f65585S;
            if (noteBook3 != null && TextUtils.equals(this.f65583Q, noteBook3.getCid())) {
                this.f65598o.setText(this.f65605v);
                this.f65597n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
                this.f65597n.setVisibility(0);
            } else {
                NoteBook noteBook4 = this.f65585S;
                if (noteBook4 != null && TextUtils.equals(this.f65584R, noteBook4.getCid())) {
                    this.f65598o.setText(this.f65605v);
                    this.f65597n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
                    this.f65597n.setVisibility(0);
                }
            }
        } else {
            this.f65571E.setVisibility(8);
        }
        this.f65608y.m71320g(new C18212d());
        this.f65593j.setAdapter((BaseAdapter) this.f65608y);
        m71369U9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f65572F = activity;
        this.f65589W = (ShareNoteListViewModel) new ViewModelProvider(this).get(ShareNoteListViewModel.class);
        this.f65573G = C17337i.m67293t(this.f65572F);
        this.f65583Q = C22775j0.m91367f(this.f65572F, NoteBook.MY_RESUME_CID, "");
        this.f65584R = C22775j0.m91367f(this.f65572F, NoteBook.MY_WORKS_CID, "");
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f65604u = arguments.getString("noteBookCid");
            this.f65605v = arguments.getString("noteBookName");
            this.f65606w = arguments.getString("fpuid");
            this.f65607x = arguments.getString("title");
            this.f65602s = arguments.getString("fromFlowers");
            this.f65575I = (Account) arguments.getParcelable(Constants.KEY_USER_ID);
            this.f65577K = (Account) arguments.getParcelable("curUser");
            this.f65578L = arguments.getInt("noteAllCount");
            this.f65585S = (NoteBook) arguments.getParcelable("noteBook");
            this.f65587U = arguments.getInt("enterMarkType", 0);
            this.f65588V = arguments.getString("noteCid");
            this.f65586T = arguments.getInt(C10883e.f36843a);
        }
        NoteBook noteBook = this.f65585S;
        if (noteBook != null) {
            this.f65604u = noteBook.getCid();
            this.f65605v = this.f65585S.getName();
        }
        ShareNoteListAdapter shareNoteListAdapter = new ShareNoteListAdapter(this.f65572F);
        this.f65608y = shareNoteListAdapter;
        shareNoteListAdapter.m71322i(this.f65592i);
        this.f65608y.m71321h(!C26117w.m106867s(this.f65604u));
        this.f65568B = (int) (C6515e.m23596a(activity).getWidth() - C6514d.m23592a(activity, 30.0f));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (v11 == this.f65596m) {
            this.f65572F.finish();
        } else if (v11 == this.f65569C) {
            Intent intent = new Intent(this.f65572F, (Class<?>) ShareNoteSearchActivity.class);
            intent.putExtras(getArguments());
            startActivity(intent);
        } else {
            String str = "上传作品";
            if (v11 == this.f65597n) {
                if (!C26117w.m106867s(this.f65604u) && !C26117w.m106852d(this.f65583Q, this.f65604u) && !C26117w.m106852d(this.f65584R, this.f65604u)) {
                    m71367R9(this.f65604u, this.f65605v);
                } else if (!C26117w.m106852d(this.f65583Q, this.f65604u) && !C26117w.m106852d(this.f65584R, this.f65604u)) {
                    m71365P9();
                } else {
                    if (C26117w.m106852d(this.f65583Q, this.f65604u)) {
                        str = "上传简历";
                    } else if (!C26117w.m106852d(this.f65584R, this.f65604u)) {
                        str = "";
                    }
                    m71366Q9(str);
                }
            } else if (v11 == this.f65582P && (C26117w.m106852d(this.f65583Q, this.f65604u) || C26117w.m106852d(this.f65584R, this.f65604u))) {
                if (C26117w.m106852d(this.f65583Q, this.f65604u)) {
                    str = "上传简历";
                } else if (!C26117w.m106852d(this.f65584R, this.f65604u)) {
                    str = "";
                }
                m71366Q9(str);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        this.f65569C = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_share_note_list, (ViewGroup) null);
        m71343S9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
        NBSActionInstrumentation.onItemClickEnter(view, position);
        if (C33960f.m137134j(1000L)) {
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        Object itemAtPosition = parent.getItemAtPosition(position);
        if (itemAtPosition instanceof NoteInfo) {
            m71372ca((NoteInfo) itemAtPosition);
        } else if (itemAtPosition instanceof ShareNoteBook) {
            ShareNoteBook shareNoteBook = (ShareNoteBook) itemAtPosition;
            Intent intent = new Intent(this.f65572F, (Class<?>) ShareNoteListActivity.class);
            intent.putExtra("noteBookCid", shareNoteBook.getCid());
            intent.putExtra("noteBookName", shareNoteBook.getName());
            startActivity(intent);
        }
        NBSActionInstrumentation.onItemClickExit();
    }

    @Subscribe
    public void onNewNote(C32610h event) {
        NoteInfo next;
        NoteInfo noteInfoM132560a = event.m132560a();
        if (noteInfoM132560a == null) {
            return;
        }
        if (event.m132561b()) {
            this.f65591h.add(0, noteInfoM132560a);
            this.f65592i.add(0, noteInfoM132560a);
        } else {
            Iterator<NoteInfo> it = this.f65591h.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (noteInfoM132560a.getCid().equals(next.getCid())) {
                        next.setContent(noteInfoM132560a.getContent());
                        next.setImgs(noteInfoM132560a.getImgs());
                        next.setAttachment(noteInfoM132560a.getAttachment());
                        next.setTitle(noteInfoM132560a.getTitle());
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            int i11 = 0;
            while (true) {
                if (i11 >= this.f65592i.size()) {
                    break;
                }
                Parcelable parcelable = this.f65592i.get(i11);
                if ((parcelable instanceof NoteInfo) && noteInfoM132560a.getCid().equals(((NoteInfo) parcelable).getCid())) {
                    this.f65592i.remove(i11);
                    this.f65592i.add(i11, next);
                    break;
                }
                i11++;
            }
        }
        if (this.f65592i.isEmpty()) {
            NoteBook noteBook = this.f65585S;
            if (noteBook != null && (TextUtils.equals(this.f65583Q, noteBook.getCid()) || TextUtils.equals(this.f65584R, this.f65585S.getCid()))) {
                this.f65579M.setVisibility(0);
                this.f65567A.setVisibility(8);
            } else {
                this.f65579M.setVisibility(8);
                this.f65567A.setVisibility(0);
                this.f65567A.setText("亲，小伙伴还没有共享笔记哦");
            }
        } else {
            this.f65579M.setVisibility(8);
            this.f65567A.setVisibility(8);
        }
        m71368T9();
        this.f65608y.notifyDataSetChanged();
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        NoteInfo noteInfoM132614a = shareNoteOpenEvent.m132614a();
        for (NoteInfo noteInfo : this.f65591h) {
            if (noteInfo.getCid().equals(noteInfoM132614a.getCid())) {
                noteInfo.setReadPersonCount(noteInfoM132614a.getReadPersonCount());
                noteInfo.setReadCount(noteInfoM132614a.getReadCount());
                noteInfo.setPraise_count(noteInfoM132614a.getPraise_count());
                noteInfo.setPraise_users(noteInfoM132614a.getPraise_users());
                noteInfo.setIsPraise(noteInfoM132614a.getIsPraise());
                noteInfo.setReply_count(noteInfoM132614a.getReply_count());
                noteInfo.setS_readcount(noteInfoM132614a.getS_readcount());
                noteInfo.setS_replycount(noteInfoM132614a.getS_replycount());
                noteInfo.setS_praisecount(noteInfoM132614a.getS_praisecount());
                noteInfo.setCanClickReadCount(noteInfoM132614a.getCanClickReadCount());
                noteInfo.setShowFloor(noteInfoM132614a.getShowFloor());
                noteInfo.setShowRead(noteInfoM132614a.getShowRead());
                noteInfo.setShowPraise(noteInfoM132614a.getShowPraise());
                noteInfo.setShowReplyPart(noteInfoM132614a.getShowReplyPart());
                noteInfo.setClickPraise(noteInfoM132614a.getClickPraise());
                ShareNoteListAdapter shareNoteListAdapter = this.f65608y;
                if (shareNoteListAdapter != null) {
                    shareNoteListAdapter.notifyDataSetChanged();
                    return;
                }
                return;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        if (C26117w.m106867s(this.f65604u) && C26117w.m106867s(this.f65606w) && !this.f27009e) {
            this.f65603t.mo74162h();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Subscribe
    public void onSyncFinish(C32617o noteSyncFinishEvent) {
    }

    /* renamed from: T9 */
    public void m71368T9() {
    }
}
