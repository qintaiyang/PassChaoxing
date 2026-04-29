package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.viewmodel.NoteListCooperateViewModel;
import com.chaoxing.mobile.note.widget.NewNoteItem;
import com.chaoxing.mobile.note.widget.ShareNoteItemView;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataPageOffList;
import com.fanzhou.p294to.TMsg;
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
import de.C32518b;
import dk.C32626x;
import hk.C33668q;
import ie.C33960f;
import java.util.Iterator;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteListCooperateFragment extends BaseSearchFragment implements InterfaceC32467c, View.OnClickListener, NewNoteItem.InterfaceC18800h {

    /* renamed from: D */
    public static final int f64857D = 65283;

    /* renamed from: E */
    public static final int f64858E = 65282;

    /* renamed from: F */
    public static final int f64859F = 65285;

    /* renamed from: G */
    public static final int f64860G = 65286;

    /* renamed from: H */
    public static final int f64861H = 65314;

    /* renamed from: h */
    public View f64865h;

    /* renamed from: i */
    public SwipeListView f64866i;

    /* renamed from: j */
    public ShareNoteListAdapter f64867j;

    /* renamed from: k */
    public View f64868k;

    /* renamed from: l */
    public View f64869l;

    /* renamed from: m */
    public TextView f64870m;

    /* renamed from: n */
    public View f64871n;

    /* renamed from: o */
    public SearchBar f64872o;

    /* renamed from: p */
    public View f64873p;

    /* renamed from: q */
    public View f64874q;

    /* renamed from: r */
    public View f64875r;

    /* renamed from: s */
    public CToolbar f64876s;

    /* renamed from: t */
    public ActionView f64877t;

    /* renamed from: u */
    public ActionView f64878u;

    /* renamed from: v */
    public ActionView f64879v;

    /* renamed from: w */
    public AppCompatTextView f64880w;

    /* renamed from: y */
    public NoteListCooperateViewModel f64882y;

    /* renamed from: z */
    public NoteBook f64883z;

    /* renamed from: x */
    public Handler f64881x = new Handler();

    /* renamed from: A */
    public InterfaceC24057a f64862A = new C18017g();

    /* renamed from: B */
    public ShareNoteItemView.InterfaceC18927h f64863B = new C18019i();

    /* renamed from: C */
    public CToolbar.InterfaceC8173c f64864C = new C18022l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$a */
    public class C18011a implements AdapterView.OnItemClickListener {
        public C18011a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (position < NoteListCooperateFragment.this.f64866i.getHeaderViewsCount()) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (NoteListCooperateFragment.this.f27009e) {
                NoteListCooperateFragment.this.m31678w8();
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof Note) {
                NoteListCooperateFragment.this.m70665W9((Note) itemAtPosition);
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$b */
    public class C18012b implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ Note f64885a;

        public C18012b(final Note val$note) {
            this.f64885a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            Intent intent = new Intent(NoteListCooperateFragment.this.getActivity(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", this.f64885a.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, this.f64885a.isCooperateNote());
            if (noteBook != null) {
                intent.putExtra("notebookCid", noteBook.getCid());
                intent.putExtra("notebookName", noteBook.getName());
            } else {
                intent.putExtra("notebookCid", "");
                intent.putExtra("notebookName", "根目录");
            }
            intent.putExtra("canClickTitle", true);
            NoteListCooperateFragment.this.startActivityForResult(intent, 65286);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$c */
    public class C18013c implements Observer<TDataPageOffList<NoteInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NoteListCooperateFragment.this.f64866i.m107075z(true, "");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18013c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataPageOffList<NoteInfo> noteInfoTDataPageOffList) {
            NoteListCooperateFragment.this.f64865h.setVisibility(8);
            NoteListCooperateFragment.this.f64866i.m107125i();
            if (noteInfoTDataPageOffList != null && noteInfoTDataPageOffList.getResult() == 1) {
                if (NoteListCooperateFragment.this.f64882y.m73694v()) {
                    NoteListCooperateFragment.this.f64866i.setHasMoreData(false);
                } else {
                    NoteListCooperateFragment.this.f64866i.setHasMoreData(true);
                }
            }
            if (NoteListCooperateFragment.this.f64867j != null) {
                NoteListCooperateFragment.this.f64867j.notifyDataSetChanged();
            }
            if (NoteListCooperateFragment.this.f64882y.m73693u()) {
                NoteListCooperateFragment.this.f64874q.setVisibility(8);
                NoteListCooperateFragment.this.f64866i.m107074y();
            } else {
                NoteListCooperateFragment.this.f64874q.setVisibility(0);
                NoteListCooperateFragment.this.f64881x.postDelayed(new a(), 1000L);
            }
            NoteListCooperateFragment.this.f64875r.setVisibility(8);
            if (noteInfoTDataPageOffList != null && noteInfoTDataPageOffList.getResult() == 1) {
                NoteListCooperateFragment.this.m70667Z9();
                return;
            }
            NoteListCooperateFragment.this.f64866i.setHasMoreData(false);
            if (NoteListCooperateFragment.this.f64882y.m73693u()) {
                NoteListCooperateFragment.this.f64875r.setVisibility(0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$d */
    public class C18014d implements Observer<TData<String>> {
        public C18014d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 0 && !TextUtils.isEmpty(data.getErrorMsg())) {
                C6518a.m23606k(NoteListCooperateFragment.this.getContext(), data.getErrorMsg()).m23623s();
                return;
            }
            if (NoteListCooperateFragment.this.f64867j != null) {
                NoteListCooperateFragment.this.f64867j.notifyDataSetChanged();
            }
            NoteListCooperateFragment.this.m70687aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$e */
    public class C18015e implements Observer<C32518b<TMsg<DynamicDataInfo>>> {
        public C18015e() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TMsg<DynamicDataInfo>> tMsgApiResponse) {
            TMsg<DynamicDataInfo> tMsg;
            DynamicDataInfo msg;
            if (!tMsgApiResponse.m132375f() && (tMsg = tMsgApiResponse.f125855c) != null && tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null && msg.getNote() != null) {
                Iterator<Parcelable> it = NoteListCooperateFragment.this.f64882y.m73687o().iterator();
                while (it.hasNext()) {
                    Parcelable next = it.next();
                    if (next instanceof NoteInfo) {
                        NoteInfo noteInfo = (NoteInfo) next;
                        if (TextUtils.equals(noteInfo.getCid(), msg.getNote().getCid())) {
                            noteInfo.setTitle(msg.getNote().getTitle());
                            noteInfo.setImgs(msg.getNote().getImgs());
                            noteInfo.setImgs_size(msg.getNote().getImgs_size());
                            noteInfo.setAttachment(msg.getNote().getAttachment());
                            noteInfo.setContent(msg.getNote().getContent());
                            noteInfo.setNotebookName(msg.getNote().getNotebookName());
                            noteInfo.setNotebookCid(msg.getNote().getNotebookCid());
                            noteInfo.setOpenedState(msg.getNote().getOpenedState());
                            noteInfo.setIsPraise(msg.getNote().getIsPraise());
                            noteInfo.setPraise_count(msg.getNote().getPraise_count());
                            noteInfo.setReadCount(msg.getNote().getReadCount());
                            noteInfo.setReadPersonCount(msg.getNote().getReadPersonCount());
                            noteInfo.setReply_count(msg.getNote().getReply_count());
                            noteInfo.setS_readcount(msg.getNote().getS_readcount());
                            noteInfo.setS_replycount(msg.getNote().getS_replycount());
                            noteInfo.setS_praisecount(msg.getNote().getS_praisecount());
                            noteInfo.setCanClickReadCount(msg.getNote().getCanClickReadCount());
                            noteInfo.setShowFloor(msg.getNote().getShowFloor());
                            noteInfo.setShowRead(msg.getNote().getShowRead());
                            noteInfo.setShowPraise(msg.getNote().getShowPraise());
                            noteInfo.setShowReplyPart(msg.getNote().getShowReplyPart());
                            noteInfo.setClickPraise(msg.getNote().getClickPraise());
                            noteInfo.setLastReply(msg.getNote().getLastReply());
                            noteInfo.setUrl(msg.getNote().getUrl());
                            noteInfo.setShareUrl(msg.getNote().getShareUrl());
                            noteInfo.setUserAuth(msg.getNote().getUserAuth());
                            noteInfo.setCreateTime(msg.getNote().getCreateTime());
                            noteInfo.setUpdateTime(msg.getNote().getUpdateTime());
                            NoteListCooperateFragment.this.f64867j.notifyDataSetChanged();
                            return;
                        }
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$f */
    public class RunnableC18016f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18016f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListCooperateFragment.this.f64866i.m107075z(true, "");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$g */
    public class C18017g extends C24062c0 {
        public C18017g() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            NoteListCooperateFragment.this.m70659P9();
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
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$h */
    public class C18018h implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C18018h() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(NoteListCooperateFragment.this.getActivity())) {
                return;
            }
            NoteListCooperateFragment.this.m70655L9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$i */
    public class C18019i implements ShareNoteItemView.InterfaceC18927h {
        public C18019i() {
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: B1 */
        public void mo70692B1(NoteInfo noteInfo) {
            NoteListCooperateFragment.this.m70657N9(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: V1 */
        public void mo70693V1(NoteInfo noteInfo) {
            NoteListCooperateFragment.this.m70685Q9(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: b */
        public void mo70695b(NoteInfo noteInfo) {
            LastReply lastReply;
            if (C33960f.m137134j(1000L) || (lastReply = noteInfo.getLastReply()) == null) {
                return;
            }
            Intent intent = new Intent(NoteListCooperateFragment.this.getActivity(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent.putExtra("from", C10883e.f36823G);
            intent.putExtra("canClickTitle", true);
            intent.putExtra(C33668q.f128739i, lastReply.getReplyId());
            intent.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent.putExtra("createrId", noteInfo.getCreaterId());
            intent.putExtra("notebookCid", noteInfo.getNotebookCid());
            intent.putExtra("notebookName", noteInfo.getNotebookName());
            NoteListCooperateFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: g0 */
        public void mo70696g0(NoteInfo noteInfo) {
            NoteListCooperateFragment.this.m70662T9(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: j0 */
        public void mo70697j0(NoteInfo noteInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            Intent intent = new Intent(NoteListCooperateFragment.this.getContext(), (Class<?>) ShowNoteActivity.class);
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra("canClickTitle", true);
            intent.putExtra("edit", true);
            NoteListCooperateFragment.this.getContext().startActivity(intent);
        }

        @Override // com.chaoxing.mobile.note.widget.ShareNoteItemView.InterfaceC18927h
        /* renamed from: a */
        public void mo70694a(String cid, String name) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$j */
    public class DialogInterfaceOnClickListenerC18020j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64893a;

        public DialogInterfaceOnClickListenerC18020j(final NoteInfo val$mNote) {
            this.f64893a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteListCooperateFragment.this.m70663U9(this.f64893a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$k */
    public class C18021k implements Observer<TData<PraiseResult>> {
        public C18021k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<PraiseResult> praiseResultTData) {
            NoteListCooperateFragment.this.f64867j.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$l */
    public class C18022l implements CToolbar.InterfaceC8173c {
        public C18022l() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) {
            if (actionView == NoteListCooperateFragment.this.f64876s.getLeftAction()) {
                NoteListCooperateFragment.this.getActivity().onBackPressed();
                return;
            }
            if (actionView != NoteListCooperateFragment.this.f64876s.getRightAction()) {
                NoteListCooperateFragment.this.f64876s.getRightAction2();
            } else if (NoteListCooperateFragment.this.f64882y.m73692t()) {
                NoteListCooperateFragment.this.m70686X9();
            } else {
                NoteListCooperateFragment.this.m70683G9();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$m */
    public class C18023m implements Observer<NoteBook> {
        public C18023m() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(NoteListCooperateFragment.this.getActivity(), (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", noteBook);
            if (C18586d.m73064c(NoteListCooperateFragment.this.getContext())) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra("useNewEditor", true);
            intent.putExtra("isSaveDraft", true);
            intent.putExtra("isShowSaveDraftPmt", true);
            NoteListCooperateFragment.this.startActivityForResult(intent, CreateNoteFragment.f63269f2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$n */
    public class RunnableC18024n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18024n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteListCooperateFragment.this.f64866i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteListCooperateFragment$o */
    public class C18025o implements PullToRefreshListView.InterfaceC26152c {
        public C18025o() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            NoteListCooperateFragment.this.m70658O9();
        }
    }

    /* renamed from: H9 */
    private DataHolder m70652H9() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64882y.m73689q()).m31238j(true);
    }

    /* renamed from: J9 */
    private void m70653J9() {
        this.f64876s.setOnActionClickListener(this.f64864C);
        this.f64876s.setVisibility(this.f27009e ? 8 : 0);
        this.f64876s.setOnClickListener(this);
        this.f64875r.setOnClickListener(this);
        this.f64873p.setOnClickListener(this);
        this.f64880w.setText(this.f64882y.m73685m());
        this.f64880w.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.cooperate_note_detail_title_icon, 0, 0, 0);
        this.f64880w.setCompoundDrawablePadding(12);
        this.f64866i.setFooterBackground(-657672);
        this.f64866i.setFooterPaddingBottom((int) C6514d.m23592a(getActivity(), 8.0f));
        this.f64866i.mo107119c();
        m70661S9();
        this.f64866i.setHasMoreData(false);
        this.f64866i.m107073x(true);
        this.f64866i.setLoadNextPageListener(new C18018h());
        ShareNoteListAdapter shareNoteListAdapter = new ShareNoteListAdapter(getActivity());
        this.f64867j = shareNoteListAdapter;
        shareNoteListAdapter.m71321h(true);
        this.f64867j.m71322i(this.f64882y.m73687o());
        this.f64867j.m71319f(this.f64882y.m73692t());
        this.f64867j.m71323j(this.f64882y.m73682j());
        this.f64867j.m71326m(true);
        this.f64867j.m71320g(this.f64863B);
        this.f64866i.setAdapter((BaseAdapter) this.f64867j);
        if (!this.f27009e) {
            this.f64866i.addHeaderView(this.f64872o);
            this.f64872o.setOnClickListener(this);
        }
        if (this.f64882y.m73692t()) {
            this.f64878u.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            this.f64878u.setVisibility(0);
            m70687aa();
        } else {
            this.f64878u.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.ic_new_topic, 0, 0, 0);
            this.f64878u.setVisibility(8);
        }
        this.f64879v.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.home_menu_left, 0, 0, 0);
        this.f64879v.setVisibility(8);
        if (this.f27009e) {
            this.f64870m.setText(getString(C25727R.string.common_no_search_result));
        } else if (this.f64882y.m73684l() != null) {
            if (this.f64882y.m73692t()) {
                this.f64870m.setText("还没有任何笔记哦");
            } else {
                this.f64870m.setText("里面空空如也");
            }
        } else if (this.f64882y.m73692t()) {
            this.f64870m.setText("还没有任何笔记哦");
        } else {
            this.f64870m.setText("没有笔记文件夹,新建一个吧");
        }
        this.f64866i.setOpenLongClickMod(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L9 */
    public void m70655L9() {
        if (this.f27009e && TextUtils.isEmpty(this.f64882y.m73680h())) {
            return;
        }
        if (this.f64882y.m73693u()) {
            this.f64865h.setVisibility(0);
        }
        this.f64868k.setVisibility(8);
        this.f64875r.setVisibility(8);
        try {
            this.f64882y.m73697y().observe(getViewLifecycleOwner(), new C18013c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: M9 */
    public static NoteListCooperateFragment m70656M9(Bundle args) {
        NoteListCooperateFragment noteListCooperateFragment = new NoteListCooperateFragment();
        noteListCooperateFragment.setArguments(args);
        return noteListCooperateFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N9 */
    public void m70657N9(NoteInfo noteInfo) {
        this.f64882y.m73661A(noteInfo).observe(this, new C18021k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O9 */
    public void m70658O9() {
        this.f64882y.clear();
        m70655L9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m70659P9() {
        this.f64882y.m73663C();
        m70655L9();
    }

    /* renamed from: S9 */
    private void m70661S9() {
        this.f64866i.setOnRefreshListener(new C18025o());
        this.f64866i.setOnItemClickListener(new C18011a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m70662T9(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m70663U9(mNote);
        } else {
            m70664V9(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m70663U9(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(getActivity(), mNote));
        C13449m.m51823M(getActivity(), sourceData);
    }

    /* renamed from: V9 */
    private void m70664V9(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18020j(mNote));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m70665W9(Note note) {
        this.f64882y.m73698z(note.getNotebookCid()).observe(this, new C18012b(note));
    }

    /* renamed from: Y9 */
    private void m70666Y9() {
        SwipeListView swipeListView = this.f64866i;
        if (swipeListView != null) {
            int firstVisiblePosition = swipeListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f64866i.getLastVisiblePosition();
            if (firstVisiblePosition == 0) {
                return;
            }
            if (lastVisiblePosition > 10) {
                this.f64866i.setSelection(10);
            }
            this.f64866i.postDelayed(new RunnableC18024n(), 20L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m70667Z9() {
        if (!this.f64882y.m73693u()) {
            this.f64868k.setVisibility(8);
            return;
        }
        if (this.f27009e || this.f64882y.m73692t() || this.f64882y.m73684l() != null) {
            this.f64869l.setVisibility(8);
        } else {
            this.f64869l.setVisibility(0);
        }
        this.f64868k.setVisibility(0);
    }

    private void initView(View view) {
        this.f64874q = this.f64872o.findViewById(C8207R.id.container);
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64876s = cToolbar;
        this.f64880w = cToolbar.getTitleView();
        this.f64877t = this.f64876s.getLeftAction();
        this.f64878u = this.f64876s.getRightAction();
        this.f64879v = this.f64876s.getRightAction2();
        this.f64875r = view.findViewById(C8207R.id.viewReload);
        this.f64873p = view.findViewById(C8207R.id.rl_updateHeader);
        this.f64865h = view.findViewById(C8207R.id.viewLoading);
        this.f64868k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64869l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64866i = (SwipeListView) view.findViewById(C8207R.id.lvTopic);
        this.f64870m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
    }

    /* renamed from: I9 */
    public final void m70684I9(NoteInfo shareNoteInfo) {
        NoteListCooperateViewModel noteListCooperateViewModel = this.f64882y;
        if (noteListCooperateViewModel != null) {
            try {
                noteListCooperateViewModel.m73691s(shareNoteInfo.getCid()).observe(getViewLifecycleOwner(), new C18015e());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Q9 */
    public final void m70685Q9(NoteInfo note) {
        NoteListCooperateViewModel noteListCooperateViewModel = this.f64882y;
        if (noteListCooperateViewModel == null) {
            return;
        }
        noteListCooperateViewModel.m73664D(note).observe(this, new C18014d());
    }

    /* renamed from: X9 */
    public final void m70686X9() {
        if (this.f64883z == null || this.f64882y.m73690r() > 0) {
            Intent intent = getActivity().getIntent();
            intent.putExtra("_note_data_holder_id", m70652H9().m31237g());
            getActivity().setResult(-1, intent);
            getActivity().finish();
            return;
        }
        Intent intent2 = new Intent(getContext(), (Class<?>) MoveNoteToHeJiActivity.class);
        intent2.putExtra("noteBook", this.f64883z);
        intent2.putExtra("_note_data_holder_id", m70652H9().m31237g());
        startActivityForResult(intent2, 65314);
    }

    /* renamed from: aa */
    public void m70687aa() {
        int iM73688p = this.f64882y.m73688p();
        if (iM73688p < 0) {
            return;
        }
        if (this.f64883z == null || this.f64882y.m73690r() > 0) {
            m31677k9(this.f64878u, iM73688p);
        } else {
            ActionView actionView = this.f64878u;
            if (actionView != null) {
                if (iM73688p == 0) {
                    actionView.setTextColor(Color.parseColor("#999999"));
                    this.f64878u.setText(getString(C8207R.string.login_regist_next));
                    this.f64878u.setClickable(false);
                } else {
                    actionView.setTextColor(Color.parseColor("#0099ff"));
                    this.f64878u.setText(getString(C8207R.string.login_regist_next) + "(" + iM73688p + ")");
                    this.f64878u.setClickable(true);
                }
            }
        }
        m70660R9();
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64882y.m73692t()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        return fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0;
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        if (this.f27010f != null) {
            return;
        }
        NoteInfo noteInfoM132614a = shareNoteOpenEvent.m132614a();
        boolean zM132615b = shareNoteOpenEvent.m132615b();
        noteInfoM132614a.getCid();
        if (zM132615b) {
            m70684I9(noteInfoM132614a);
        }
    }

    /* renamed from: K9 */
    private void m70654K9() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            NoteBook noteBook = (NoteBook) arguments.getParcelable("noteBook");
            boolean z11 = arguments.getBoolean("choiceModel", false);
            boolean z12 = arguments.getBoolean("onlyCanSelectOne", false);
            int i11 = arguments.getInt("limitCount", 0);
            int i12 = arguments.getInt("notebookType", 0);
            int i13 = arguments.getInt(C10883e.f36843a);
            this.f64883z = (NoteBook) arguments.getParcelable("hejiNoteBook");
            String string = arguments.getString("classId");
            String string2 = arguments.getString("courseId");
            this.f64882y.m73669I(arguments.getString("_note_data_holder_id"));
            this.f64882y.m73673M(noteBook);
            this.f64882y.m73665E(z11);
            this.f64882y.m73671K(i11);
            this.f64882y.m73666F(string);
            this.f64882y.m73667G(string2);
            this.f64882y.m73674N(i12);
            this.f64882y.m73668H(i13);
            this.f64882y.m73675O(z12);
        }
        this.f64882y.m73676P(this.f27009e);
    }

    /* renamed from: G9 */
    public final void m70683G9() {
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), "").observe(this, new C18023m());
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        NoteListCooperateViewModel noteListCooperateViewModel = this.f64882y;
        if (noteListCooperateViewModel == null) {
            return;
        }
        noteListCooperateViewModel.m73670J(keyword);
        m70659P9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
        NoteListCooperateViewModel noteListCooperateViewModel = this.f64882y;
        if (noteListCooperateViewModel != null) {
            noteListCooperateViewModel.m73676P(this.f27009e);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: V1 */
    public void mo69653V1(NoteInfo note) {
        m70685Q9(note);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m70654K9();
        m70653J9();
        AccountManager.m97946E().m98021l(this, this.f64862A);
        m70655L9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 65285) {
            if (resultCode == -1) {
                m70659P9();
                return;
            }
            return;
        }
        if (requestCode == 65286) {
            if (resultCode == -1 && data != null) {
                this.f64882y.m73662B(data.getStringExtra("noteCid"));
                this.f64867j.notifyDataSetChanged();
                if (!this.f64882y.m73693u()) {
                    this.f64874q.setVisibility(0);
                    this.f64881x.postDelayed(new RunnableC18016f(), 1000L);
                } else {
                    this.f64874q.setVisibility(8);
                    this.f64866i.m107074y();
                }
                m70667Z9();
                return;
            }
            return;
        }
        if (requestCode == 62226) {
            m70659P9();
            return;
        }
        if (requestCode == 65314) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 65283 && resultCode == -1) {
            getActivity().setResult(-1, data);
            getActivity().finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64872o) {
            Intent intent = new Intent(getActivity(), (Class<?>) NoteCooperateSearchActivity.class);
            intent.putExtras(getArguments());
            intent.putExtra("_note_data_holder_id", m70652H9().m31237g());
            startActivityForResult(intent, 65283);
        } else if (v11 == this.f64876s) {
            m70666Y9();
        } else if (v11 == this.f64875r) {
            m70655L9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        this.f64882y = (NoteListCooperateViewModel) new ViewModelProvider(this).get(NoteListCooperateViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_notebook_result_list, container, false);
        View viewInflate2 = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        this.f64871n = viewInflate2;
        this.f64872o = (SearchBar) viewInflate2.findViewById(C8207R.id.searchBar);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        AccountManager.m97946E().m97972G0(this.f64862A);
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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
        m70686X9();
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: B1 */
    public void mo69634B1(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: g0 */
    public void mo69662g0(NoteInfo noteInfo) {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: j0 */
    public void mo69667j0(NoteInfo noteInfo) {
    }

    /* renamed from: R9 */
    private void m70660R9() {
    }

    @Override // com.chaoxing.mobile.note.widget.NewNoteItem.InterfaceC18800h
    /* renamed from: F4 */
    public void mo69638F4(Note note, View v11) {
    }
}
