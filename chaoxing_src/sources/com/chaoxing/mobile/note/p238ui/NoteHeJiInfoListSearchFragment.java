package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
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
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteReplyOrder;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.office.widget.OffsetLinearLayoutManager;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p571fa.HandlerC33023b;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoListSearchFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, View.OnClickListener, SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: C0 */
    public static final int f64637C0 = 65296;

    /* renamed from: P */
    public static final String f64638P = "_note_data_holder_id";

    /* renamed from: P0 */
    public static final int f64639P0 = 65059;

    /* renamed from: Q */
    public static final String f64640Q = "_note_heji_data_holder_id";

    /* renamed from: R */
    public static final int f64641R = 588;

    /* renamed from: S */
    public static final int f64642S = 599;

    /* renamed from: T */
    public static final int f64643T = 662;

    /* renamed from: U */
    public static final int f64644U = 636;

    /* renamed from: V */
    public static final int f64645V = 678;

    /* renamed from: V0 */
    public static final int f64646V0 = 13;

    /* renamed from: W */
    public static final int f64647W = 679;

    /* renamed from: W0 */
    public static final int f64648W0 = 20;

    /* renamed from: X */
    public static final int f64649X = 680;

    /* renamed from: Y */
    public static final int f64650Y = 688;

    /* renamed from: Z */
    public static final int f64651Z = 65288;

    /* renamed from: a0 */
    public static final int f64652a0 = 6;

    /* renamed from: b0 */
    public static final int f64653b0 = 65289;

    /* renamed from: c0 */
    public static final int f64654c0 = 65317;

    /* renamed from: A */
    public C16694s1 f64655A;

    /* renamed from: C */
    public InterfaceC17971m f64657C;

    /* renamed from: D */
    public LoadMoreFooter f64658D;

    /* renamed from: F */
    public View f64660F;

    /* renamed from: G */
    public View f64661G;

    /* renamed from: H */
    public View f64662H;

    /* renamed from: I */
    public View f64663I;

    /* renamed from: J */
    public View f64664J;

    /* renamed from: K */
    public View f64665K;

    /* renamed from: L */
    public View f64666L;

    /* renamed from: M */
    public View f64667M;

    /* renamed from: h */
    public View f64670h;

    /* renamed from: i */
    public SwipeRecyclerView f64671i;

    /* renamed from: j */
    public NoteHeJiInfoSearchAdapter f64672j;

    /* renamed from: k */
    public View f64673k;

    /* renamed from: l */
    public View f64674l;

    /* renamed from: m */
    public TextView f64675m;

    /* renamed from: n */
    public HeJiInfoListSearchViewModel f64676n;

    /* renamed from: o */
    public CToolbar f64677o;

    /* renamed from: p */
    public ActionView f64678p;

    /* renamed from: q */
    public ActionView f64679q;

    /* renamed from: r */
    public ActionView f64680r;

    /* renamed from: s */
    public AppCompatTextView f64681s;

    /* renamed from: t */
    public InterfaceC17970l f64682t;

    /* renamed from: v */
    public View f64684v;

    /* renamed from: w */
    public OffsetLinearLayoutManager f64685w;

    /* renamed from: y */
    public int f64687y;

    /* renamed from: u */
    public Handler f64683u = new HandlerC33023b(this);

    /* renamed from: x */
    public String f64686x = "";

    /* renamed from: z */
    public List<CooperateNoteReply> f64688z = new ArrayList();

    /* renamed from: B */
    public C17969k f64656B = new C17969k();

    /* renamed from: E */
    public ArrayList<DynamicDataInfo> f64659E = new ArrayList<>();

    /* renamed from: N */
    public ArrayList<String> f64668N = new ArrayList<>();

    /* renamed from: O */
    public C17328d f64669O = new C17959a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$a */
    public class C17959a extends C17328d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$a$a */
        public class a implements Observer<NoteBook> {

            /* renamed from: a */
            public final /* synthetic */ DynamicDataInfo f64690a;

            public a(final DynamicDataInfo val$mNoteInfo) {
                this.f64690a = val$mNoteInfo;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                if (noteBook == null) {
                    NoteHeJiInfoListSearchFragment.this.m70415X9(this.f64690a);
                } else if (noteBook.getCategory() == 5) {
                    NoteHeJiInfoListSearchFragment.this.m70425sa(this.f64690a);
                } else {
                    NoteListResultFragment.m70746Ya(NoteHeJiInfoListSearchFragment.this.getActivity(), noteBook);
                }
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: y */
        public void mo67106y(DynamicDataInfo mNoteInfo) {
            int i11 = 0;
            while (true) {
                if (i11 >= NoteHeJiInfoListSearchFragment.this.f64659E.size()) {
                    i11 = -1;
                    break;
                }
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) NoteHeJiInfoListSearchFragment.this.f64659E.get(i11);
                if (dynamicDataInfo.getType() == mNoteInfo.getType()) {
                    if (dynamicDataInfo.getType() == 1) {
                        Topic4Newest topic = dynamicDataInfo.getTopic();
                        Topic4Newest topic2 = mNoteInfo.getTopic();
                        if (topic != null && topic2 != null && topic.getId() == topic2.getId()) {
                            break;
                        }
                    } else if (dynamicDataInfo.getType() == 2) {
                        NoteInfo note = dynamicDataInfo.getNote();
                        NoteInfo note2 = mNoteInfo.getNote();
                        if (note != null && note2 != null && C26117w.m106852d(note.getCid(), note2.getCid())) {
                            break;
                        }
                    } else if (dynamicDataInfo.getType() == 5) {
                        NoteBook notebook = dynamicDataInfo.getNotebook();
                        NoteBook notebook2 = mNoteInfo.getNotebook();
                        if (notebook != null && notebook2 != null && C26117w.m106852d(notebook.getCid(), notebook2.getCid())) {
                            break;
                        }
                    } else {
                        continue;
                    }
                }
                i11++;
            }
            if (i11 >= 0) {
                NoteHeJiInfoListSearchFragment.this.f64659E.remove(i11);
            } else {
                NoteHeJiInfoListSearchFragment.this.f64659E.add(mNoteInfo);
            }
            NoteHeJiInfoListSearchFragment.this.m70405Ba(NoteHeJiInfoListSearchFragment.this.m70419da());
            NoteHeJiInfoListSearchFragment.this.m70430za();
            if (NoteHeJiInfoListSearchFragment.this.f64672j != null) {
                NoteHeJiInfoListSearchFragment.this.f64672j.notifyDataSetChanged();
            }
        }

        public C17959a() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: A */
        public void mo67080A(DynamicDataInfo dynamicDataInfo) {
            NoteHeJiInfoListSearchFragment.this.m70428va(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: B */
        public void mo67081B(NoteInfo noteInfo) {
            NoteHeJiInfoListSearchFragment.this.m70429wa(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: c */
        public void mo67084c(DynamicDataInfo dynamicDataInfo, boolean isFocus) {
            NoteHeJiInfoListSearchFragment.this.m70412T9(dynamicDataInfo, isFocus);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: d */
        public void mo67085d(DynamicDataInfo dynamicDataInfo) {
            NoteHeJiInfoListSearchFragment.this.m70412T9(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: f */
        public void mo67087f(DynamicDataInfo dynamicDataInfo) {
            NoteHeJiInfoListSearchFragment.this.m70415X9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: h */
        public void mo67089h(String notebookCid, String notebookName) {
            NoteHeJiInfoListSearchFragment.this.m70416Y9(notebookCid, notebookName, "");
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: z */
        public void mo67107z(DynamicDataInfo dynamicDataInfo) {
            NoteHeJiInfoListSearchFragment.this.m70408Ga(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: g */
        public void mo67088g(DynamicDataInfo dynamicDataInfo) {
            if (!C33960f.m137133i()) {
                NoteHeJiInfoListSearchFragment.this.m70375W9(dynamicDataInfo);
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: m */
        public void mo67094m(DynamicDataInfo dynamicDataInfo) {
            if (!C33960f.m137133i()) {
                NoteHeJiInfoListSearchFragment.this.m70417Z9(dynamicDataInfo);
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: w */
        public void mo67104w(DynamicDataInfo mNoteInfo) {
            String notebookCid;
            if (mNoteInfo.getNote() != null && mNoteInfo.getNote().getParent() != null && mNoteInfo.getNote().getParent().getCategory() == 5) {
                NoteHeJiInfoListSearchFragment.this.m70425sa(mNoteInfo);
                return;
            }
            if (mNoteInfo.getNotebook() != null && mNoteInfo.getNotebook().getParent() != null) {
                notebookCid = mNoteInfo.getNotebook().getParent().getCid();
            } else if (mNoteInfo.getNote() != null) {
                notebookCid = mNoteInfo.getNote().getNotebookCid();
            } else {
                notebookCid = null;
            }
            if (C26117w.m106867s(notebookCid)) {
                NoteHeJiInfoListSearchFragment.this.m70426ta();
                return;
            }
            try {
                C32825f.m133578j().m133594m(NoteHeJiInfoListSearchFragment.this.getContext().getApplicationContext(), notebookCid).observe(NoteHeJiInfoListSearchFragment.this, new a(mNoteInfo));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: b */
        public void mo67083b(DynamicDataInfo dynamicDataInfo) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: e */
        public void mo67086e(DynamicDataInfo mNoteInfo) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: n */
        public void mo67095n(DynamicDataInfo mNoteInfo) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: o */
        public void mo67096o(DynamicDataInfo dynamicDataInfo) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: r */
        public void mo67099r(DynamicDataInfo mNoteInfo, View view) {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: x */
        public void mo67105x(DynamicDataInfo mNoteInfo, View v11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$b */
    public class C17960b implements Observer<Void> {
        public C17960b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Void unused) {
            if (NoteHeJiInfoListSearchFragment.this.f64659E != null) {
                Iterator it = NoteHeJiInfoListSearchFragment.this.f64659E.iterator();
                while (it.hasNext()) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) it.next();
                    if (dynamicDataInfo.getType() == 2 && dynamicDataInfo.getNote() != null && !NoteHeJiInfoListSearchFragment.this.f64668N.contains(dynamicDataInfo.getNote().getCid())) {
                        NoteHeJiInfoListSearchFragment.this.f64668N.add(dynamicDataInfo.getNote().getCid());
                    }
                }
            }
            NoteHeJiInfoListSearchFragment.this.f64659E.clear();
            NoteHeJiInfoListSearchFragment.this.m70430za();
            NoteHeJiInfoListSearchFragment.this.f64672j.notifyDataSetChanged();
            NoteHeJiInfoListSearchFragment.this.m70391pa();
            C17373o.m67576n(NoteHeJiInfoListSearchFragment.this.getContext()).m67591w();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$c */
    public class C17961c implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64693a;

        public C17961c(final NoteInfo val$noteInfo) {
            this.f64693a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                NoteHeJiInfoListSearchFragment.this.m70409Ha(this.f64693a);
            } else {
                C6518a.m23606k(NoteHeJiInfoListSearchFragment.this.getContext(), NoteHeJiInfoListSearchFragment.this.getString(C8207R.string.forward_note_sync_message)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$d */
    public class DialogInterfaceOnClickListenerC17962d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64695a;

        public DialogInterfaceOnClickListenerC17962d(final NoteInfo val$mNote) {
            this.f64695a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiInfoListSearchFragment.this.m70410Ia(this.f64695a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$e */
    public class C17963e implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64697a;

        public C17963e(final NoteInfo val$noteInfo) {
            this.f64697a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f64697a, NotifyFrom.TOPICBODY);
            }
            this.f64697a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f64697a.isPraiseing(), NotifyFrom.TOPICBODY, this.f64697a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$f */
    public class RunnableC17964f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17964f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteHeJiInfoListSearchFragment.this.f64671i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$g */
    public class C17965g implements InterfaceC37621c {
        public C17965g() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            if (!C33960f.m137133i() && position >= NoteHeJiInfoListSearchFragment.this.f64671i.getHeaderCount()) {
                if (NoteHeJiInfoListSearchFragment.this.f27009e) {
                    NoteHeJiInfoListSearchFragment.this.m31678w8();
                }
                Object item = NoteHeJiInfoListSearchFragment.this.f64672j.getItem(position);
                if (item != null && (item instanceof Note)) {
                    NoteHeJiInfoListSearchFragment.this.m70362Ka((Note) item);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$h */
    public class C17966h extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (NoteHeJiInfoListSearchFragment.this.f27010f != null && scrollState != 0) {
                C8162a.m31301a(NoteHeJiInfoListSearchFragment.this.getActivity().getCurrentFocus());
            }
            NoteHeJiInfoListSearchFragment.this.m70391pa();
        }

        public C17966h() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$i */
    public class C17967i implements Observer<TDataList<NoteInfo>> {
        public C17967i() {
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00e9  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(TDataList<NoteInfo> data) {
            NoteHeJiInfoListSearchFragment.this.f64670h.setVisibility(8);
            if (NoteHeJiInfoListSearchFragment.this.f64682t != null) {
                NoteHeJiInfoListSearchFragment.this.f64682t.mo70436e(!NoteHeJiInfoListSearchFragment.this.f64676n.m69366A());
            }
            if (data != null && data.getResult() == 1) {
                if (NoteHeJiInfoListSearchFragment.this.f64657C != null) {
                    NoteHeJiInfoListSearchFragment.this.f64657C.m70438y0(NoteHeJiInfoListSearchFragment.this.f64676n.m69404r());
                }
                List<NoteInfo> list = data.getData().getList();
                if (list == null || list.size() < NoteHeJiInfoListSearchFragment.this.f64676n.m69407u()) {
                    NoteHeJiInfoListSearchFragment.this.f64671i.m131417o(!NoteHeJiInfoListSearchFragment.this.f64676n.m69366A(), false);
                    NoteHeJiInfoListSearchFragment.this.f64658D.mo31685g(true ^ NoteHeJiInfoListSearchFragment.this.f64676n.m69366A(), false);
                } else {
                    NoteHeJiInfoListSearchFragment.this.f64671i.m131417o(!NoteHeJiInfoListSearchFragment.this.f64676n.m69366A(), true);
                    NoteHeJiInfoListSearchFragment.this.f64658D.mo31685g(!NoteHeJiInfoListSearchFragment.this.f64676n.m69366A(), true);
                }
                NoteHeJiInfoListSearchFragment.this.f64672j.notifyDataSetChanged();
                NoteHeJiInfoListSearchFragment.this.m70370Oa();
                if (!NoteHeJiInfoListSearchFragment.this.f64676n.m69370E()) {
                    NoteHeJiInfoListSearchFragment.this.f64688z.clear();
                }
            } else if (data != null) {
                String errorMsg = data.getErrorMsg();
                if (TextUtils.isEmpty(errorMsg)) {
                    errorMsg = "获取专题失败";
                }
                C6518a.m23606k(NoteHeJiInfoListSearchFragment.this.getContext(), errorMsg).m23623s();
                NoteHeJiInfoListSearchFragment.this.f64684v.setVisibility(0);
            }
            NoteHeJiInfoListSearchFragment.this.m70368Na();
            NoteHeJiInfoListSearchFragment.this.m70402ya();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$j */
    public class DialogInterfaceOnClickListenerC17968j implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17968j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiInfoListSearchFragment.this.m70376aa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$k */
    public class C17969k implements C16694s1.c {
        public C17969k() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            if (NoteHeJiInfoListSearchFragment.this.f64672j != null) {
                NoteHeJiInfoListSearchFragment.this.f64672j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$l */
    public interface InterfaceC17970l {
        /* renamed from: e */
        void mo70436e(boolean has);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListSearchFragment$m */
    public interface InterfaceC17971m {
        /* renamed from: r0 */
        void m70437r0(int inputType, int position, CooperateNoteReply editReply, CooperateNoteReply mParentReply);

        /* renamed from: y0 */
        void m70438y0(NoteBook noteBook);

        /* renamed from: y1 */
        void m70439y1(String text);
    }

    /* renamed from: qa */
    public void m70423qa() {
        this.f64687y = 0;
        this.f64686x = "";
        m70422ma();
    }

    /* renamed from: Ca */
    private void m70352Ca() {
        this.f64671i.setOnItemClickListener(new C17965g());
        this.f64671i.addOnScrollListener(new C17966h());
    }

    /* renamed from: Fa */
    private void m70356Fa() {
        Attachment attachmentM51855p;
        ArrayList arrayList = new ArrayList();
        Iterator<DynamicDataInfo> it = this.f64659E.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2 && next.getNote() != null) {
                Attachment attachmentM51839b = C13449m.m51839b(getActivity(), next.getNote());
                if (attachmentM51839b != null) {
                    arrayList.add(attachmentM51839b);
                }
            } else if (next.getType() == 1 && next.getTopic() != null) {
                Attachment attachmentM51853n = C13449m.m51853n(next.getTopic());
                if (attachmentM51853n != null) {
                    arrayList.add(attachmentM51853n);
                }
            } else if (next.getType() == 5 && next.getNotebook() != null && (attachmentM51855p = C13449m.m51855p(next.getNotebook())) != null) {
                arrayList.add(attachmentM51855p);
            }
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        C13449m.m51821K(getContext(), 1, sourceData, arrayList, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m70362Ka(Note note) {
        Intent intent = new Intent(getActivity(), (Class<?>) ShowNoteHeJiActivity.class);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        NoteBook noteBookM69404r = this.f64676n.m69404r();
        if (noteBookM69404r != null) {
            intent.putExtra("notebookCid", noteBookM69404r.getCid());
            intent.putExtra("notebookName", noteBookM69404r.getName());
        } else {
            intent.putExtra("notebookCid", "");
            intent.putExtra("notebookName", "根目录");
        }
        intent.putExtra("hejiNoteBook", noteBookM69404r);
        intent.putExtra("_note_heji_data_holder_id", m70377ca().m31237g());
        intent.putExtra("canClickTitle", true);
        startActivityForResult(intent, 65289);
    }

    /* renamed from: Ma */
    private void m70366Ma() {
        SwipeRecyclerView swipeRecyclerView = this.f64671i;
        if (swipeRecyclerView != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) swipeRecyclerView.getLayoutManager();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == 0) {
                return;
            }
            if (iFindLastVisibleItemPosition > 10) {
                this.f64671i.scrollToPosition(10);
            }
            this.f64671i.postDelayed(new RunnableC17964f(), 20L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m70370Oa() {
        if (!this.f64676n.m69366A()) {
            this.f64673k.setVisibility(8);
            return;
        }
        if (this.f64676n.m69370E() || this.f64676n.m69412z() || this.f64676n.m69404r() != null) {
            this.f64674l.setVisibility(8);
        } else {
            this.f64674l.setVisibility(8);
        }
        this.f64673k.setVisibility(0);
    }

    /* renamed from: ca */
    private DataHolder m70377ca() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64676n.m69395i()).m31238j(true);
    }

    /* renamed from: fa */
    private void m70378fa() {
        NoteHeJiInfoSearchAdapter noteHeJiInfoSearchAdapter = new NoteHeJiInfoSearchAdapter(getContext());
        this.f64672j = noteHeJiInfoSearchAdapter;
        noteHeJiInfoSearchAdapter.m70444p(this.f64676n.m69410x());
        this.f64672j.m70445q(this.f64659E);
        this.f64672j.m70443o(this.f64669O);
        this.f64671i.setAdapter(this.f64672j);
    }

    /* renamed from: ga */
    private void m70379ga() {
        this.f64671i.m131409b(this.f64658D);
        this.f64671i.setLoadMoreView(this.f64658D);
        this.f64671i.setAutoLoadMore(true);
        this.f64671i.setLoadMoreListener(this);
        this.f64671i.setSwipeItemMenuEnabled(false);
        OffsetLinearLayoutManager offsetLinearLayoutManager = new OffsetLinearLayoutManager(getActivity(), 1, false);
        this.f64685w = offsetLinearLayoutManager;
        this.f64671i.setLayoutManager(offsetLinearLayoutManager);
        this.f64671i.setFocusableInTouchMode(false);
        this.f64671i.setFocusable(false);
        this.f64671i.setHasFixedSize(true);
        this.f64671i.getItemAnimator().setAddDuration(0L);
        this.f64671i.getItemAnimator().setChangeDuration(0L);
        this.f64671i.getItemAnimator().setMoveDuration(0L);
        this.f64671i.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f64671i.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    /* renamed from: ha */
    private void m70380ha() {
        if (this.f27009e) {
            this.f64675m.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f64675m.setText("还没有任何笔记哦");
        }
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64677o = cToolbar;
        cToolbar.setVisibility(8);
        this.f64681s = this.f64677o.getTitleView();
        this.f64678p = this.f64677o.getLeftAction();
        this.f64679q = this.f64677o.getRightAction();
        this.f64680r = this.f64677o.getRightAction2();
        this.f64671i = (SwipeRecyclerView) view.findViewById(C8207R.id.lvTopic);
        this.f64684v = view.findViewById(C8207R.id.viewReload);
        this.f64670h = view.findViewById(C8207R.id.viewLoading);
        this.f64673k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64674l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64675m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f64660F = view.findViewById(C8207R.id.edit_container);
        m70430za();
        this.f64661G = view.findViewById(C8207R.id.rl_delete);
        this.f64662H = view.findViewById(C8207R.id.rl_move);
        this.f64663I = view.findViewById(C8207R.id.rl_Share);
        this.f64664J = view.findViewById(C8207R.id.rl_subject);
        this.f64665K = view.findViewById(C8207R.id.deleteCover);
        this.f64666L = view.findViewById(C8207R.id.moveCover);
        this.f64667M = view.findViewById(C8207R.id.shareCover);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getActivity());
        this.f64658D = loadMoreFooter;
        loadMoreFooter.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
        this.f64658D.mo31685g(false, false);
        this.f64658D.m31681c();
        this.f64658D.mo31679a(this);
        this.f64684v.setOnClickListener(this);
        m70352Ca();
        this.f64662H.setOnClickListener(this);
        this.f64661G.setOnClickListener(this);
        this.f64663I.setOnClickListener(this);
    }

    /* renamed from: ja */
    private void m70382ja() {
        if (this.f64676n.m69412z()) {
            this.f64677o.setTitle(C8207R.string.common_batch_edit);
            this.f64677o.setVisibility(0);
        } else {
            this.f64677o.setVisibility(8);
        }
        m70379ga();
        m70378fa();
        m70380ha();
    }

    /* renamed from: la */
    private void m70384la() {
        try {
            this.f64676n.m69373H().observe(getViewLifecycleOwner(), new C17967i());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: oa */
    public static NoteHeJiInfoListSearchFragment m70389oa(Bundle args) {
        NoteHeJiInfoListSearchFragment noteHeJiInfoListSearchFragment = new NoteHeJiInfoListSearchFragment();
        noteHeJiInfoListSearchFragment.setArguments(args);
        return noteHeJiInfoListSearchFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m70391pa() {
        if (this.f64658D.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f64671i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f64671i.getFooterCount();
        if ((this.f64671i.getAdapter().getItemCount() - footerCount) - this.f64671i.getHeaderCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition == -1) {
            this.f64658D.m31681c();
        } else {
            this.f64658D.m31683e();
        }
    }

    /* renamed from: Aa */
    public void m70404Aa(boolean choiceModel) {
        if (choiceModel == this.f64676n.m69412z()) {
            return;
        }
        this.f64676n.m69376K(choiceModel);
        if (!choiceModel) {
            this.f64659E.clear();
            m70430za();
        }
        NoteHeJiInfoSearchAdapter noteHeJiInfoSearchAdapter = this.f64672j;
        if (noteHeJiInfoSearchAdapter != null) {
            noteHeJiInfoSearchAdapter.m70442n(choiceModel);
            this.f64672j.notifyDataSetChanged();
        }
    }

    /* renamed from: Ba */
    public final void m70405Ba(boolean has) {
        if (!has) {
            this.f64665K.setVisibility(8);
            this.f64666L.setVisibility(8);
            this.f64661G.setClickable(true);
            this.f64662H.setClickable(true);
            this.f64664J.setVisibility(8);
            return;
        }
        this.f64665K.setVisibility(0);
        this.f64666L.setVisibility(0);
        this.f64661G.setClickable(false);
        this.f64662H.setClickable(false);
        this.f64664J.setClickable(false);
        this.f64664J.setVisibility(8);
    }

    /* renamed from: Da */
    public void m70406Da(InterfaceC17970l onSearchDataListener) {
        this.f64682t = onSearchDataListener;
    }

    /* renamed from: Ea */
    public void m70407Ea(InterfaceC17971m updateRootUiListener) {
        this.f64657C = updateRootUiListener;
    }

    /* renamed from: Ga */
    public final void m70408Ga(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo != null && dynamicDataInfo.getType() == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            try {
                this.f64676n.m69372G(note.getCid()).observe(getViewLifecycleOwner(), new C17961c(note));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: Ha */
    public final void m70409Ha(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m70410Ia(mNote);
        } else {
            m70411Ja(mNote);
        }
    }

    /* renamed from: Ia */
    public final void m70410Ia(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51839b(getContext(), mNote));
        C13449m.m51823M(getContext(), sourceData);
    }

    /* renamed from: Ja */
    public final void m70411Ja(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17962d(mNote));
        customerDialog.show();
    }

    /* renamed from: T9 */
    public void m70412T9(DynamicDataInfo dynamicDataInfo, boolean add) {
        NoteInfo note;
        if (dynamicDataInfo == null) {
            return;
        }
        int type = dynamicDataInfo.getType();
        if (type != 1) {
            if (type != 2 || (note = dynamicDataInfo.getNote()) == null) {
                return;
            }
            String createrPuid = note.getCreaterPuid();
            if (C26117w.m106867s(createrPuid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(getActivity(), 65059, createrPuid, !add);
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        if (topic == null) {
            return;
        }
        String str = topic.getCreaterId() + "";
        String create_puid = topic.getCreate_puid();
        if (!C26117w.m106867s(str)) {
            ValidateFriendActivity.m100022q5(getActivity(), 65059, str, !add);
        } else {
            if (C26117w.m106867s(create_puid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(getActivity(), 65059, create_puid, !add);
        }
    }

    /* renamed from: V9 */
    public final boolean m70414V9() {
        Iterator<DynamicDataInfo> it = this.f64659E.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 5 || next.getType() == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Y9 */
    public final void m70416Y9(String notebookCid, String notebookName, String noteCid) {
        Intent intent = new Intent(getContext(), (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        intent.putExtra("enterMarkType", 3);
        intent.putExtra("noteCid", noteCid);
        startActivity(intent);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        this.f64658D.mo31684f();
        m70422ma();
    }

    /* renamed from: ba */
    public ArrayList<String> m70418ba() {
        return this.f64668N;
    }

    /* renamed from: da */
    public final boolean m70419da() {
        Iterator<DynamicDataInfo> it = this.f64659E.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 1) {
                if (next.getTopic() != null && !C26117w.m106852d(next.getTopic().getCreate_puid(), AccountManager.m97946E().m97969F().getPuid())) {
                    return true;
                }
            } else if (next.getType() == 2) {
                if (next.getNote() != null && !C26117w.m106852d(next.getNote().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    return true;
                }
            } else if (next.getType() == 5 && next.getNotebook() != null && !C26117w.m106852d(next.getNotebook().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                return true;
            }
        }
        return false;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64676n.m69412z()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
            return true;
        }
        m70413U9();
        return false;
    }

    /* renamed from: ka */
    public boolean m70421ka() {
        return this.f64676n.m69412z();
    }

    /* renamed from: ma */
    public void m70422ma() {
        this.f64684v.setVisibility(8);
        if (this.f64676n.m69370E() && TextUtils.isEmpty(this.f64676n.m69399m())) {
            InterfaceC17970l interfaceC17970l = this.f64682t;
            if (interfaceC17970l != null) {
                interfaceC17970l.mo70436e(!this.f64676n.m69366A());
                return;
            }
            return;
        }
        if (this.f64676n.m69367B()) {
            return;
        }
        if (this.f64676n.m69366A()) {
            this.f64670h.setVisibility(0);
        }
        m70384la();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, final int resultCode, Intent data) {
        if (requestCode == 662 && resultCode == -1) {
            this.f64671i.m131421s();
            ArrayList<DynamicDataInfo> arrayList = this.f64659E;
            if (arrayList != null) {
                Iterator<DynamicDataInfo> it = arrayList.iterator();
                while (it.hasNext()) {
                    DynamicDataInfo next = it.next();
                    if (next.getType() == 2 && next.getNote() != null && !this.f64668N.contains(next.getNote().getCid())) {
                        this.f64668N.add(next.getNote().getCid());
                    }
                }
            }
            this.f64659E.clear();
            m70430za();
            this.f64672j.notifyDataSetChanged();
            m70391pa();
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else if (resultCode == 3) {
                if (this.f27009e || this.f64676n.m69404r() != null) {
                    getActivity().setResult(resultCode);
                    getActivity().finish();
                    return;
                }
            } else if (data != null) {
                data.getStringExtra("_note_data_holder_id");
                return;
            }
        } else if (requestCode == 678) {
            if (resultCode == -1) {
                m70422ma();
                return;
            }
        } else {
            if (requestCode == 679) {
                m70422ma();
                return;
            }
            if (requestCode == 636) {
                if (resultCode == -1) {
                    m70422ma();
                    return;
                }
                return;
            } else if (requestCode == 62226) {
                m70422ma();
            } else if (requestCode == 65288) {
                if (resultCode == -1) {
                    m70422ma();
                    return;
                }
            } else if (requestCode == 65289) {
                m70422ma();
            }
        }
        m70400xa();
    }

    /* renamed from: ra */
    public final void m70424ra() {
        Bundle bundle = new Bundle();
        NoteBook noteBook = new NoteBook();
        noteBook.setCid("-4");
        noteBook.setName(getContext().getString(C8207R.string.comment_cooperate_note));
        noteBook.setOpenedState(0);
        bundle.putParcelable("noteBook", noteBook);
        C8107h.m31050e(this, NoteListCooperateFragment.class, bundle, 0);
    }

    /* renamed from: sa */
    public final void m70425sa(DynamicDataInfo dynamicDataInfo) {
        Intent intent = new Intent(getContext(), (Class<?>) NoteHeJiInfoActivity.class);
        if (dynamicDataInfo.getType() == 5) {
            NoteBook notebook = dynamicDataInfo.getNotebook();
            if (C26117w.m106867s(notebook.getPcid()) && notebook.getParent() != null) {
                notebook.setPcid(notebook.getParent().getCid());
            }
            intent.putExtra("noteBook", notebook);
        } else if (dynamicDataInfo.getNote() != null && dynamicDataInfo.getNote().getParent() != null) {
            intent.putExtra("noteBook", dynamicDataInfo.getNote().getParent());
        }
        startActivityForResult(intent, 65296);
    }

    /* renamed from: ta */
    public final void m70426ta() {
        C8107h.m31046a(getContext(), NoteListResultFragment.class, new Bundle());
    }

    /* renamed from: za */
    public final void m70430za() {
        if (this.f64659E.isEmpty()) {
            this.f64660F.setVisibility(8);
        } else {
            this.f64660F.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m70368Na() {
        m70391pa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m70375W9(DynamicDataInfo noteInfo) {
        NoteInfo note = noteInfo.getNote();
        LastReply lastReply = note.getLastReply();
        if (lastReply == null) {
            return;
        }
        Intent intent = new Intent(getContext(), (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        intent.putExtra("from", C10883e.f36823G);
        intent.putExtra(C33668q.f128739i, lastReply.getReplyId());
        intent.putExtra("canClickTitle", true);
        intent.putExtra("canOpenDirect", true);
        intent.putExtra("createrPuId", note.getCreaterPuid());
        intent.putExtra("createrId", note.getCreaterId());
        intent.putExtra("notebookCid", note.getNotebookCid());
        intent.putExtra("notebookName", note.getNotebookName());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m70376aa() {
        if (m70419da()) {
            return;
        }
        try {
            this.f64676n.m69374I(this.f64659E).observe(getViewLifecycleOwner(), new C17960b());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ia */
    private void m70381ia() {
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
        NoteReplyOrder noteReplyOrder = new NoteReplyOrder();
        noteReplyOrder.setCid(noteBook.getCid());
        noteReplyOrder.setType(0);
        noteReplyOrder.setOrders(2);
        this.f64676n.m69385T(noteReplyOrder);
        this.f64676n.m69376K(arguments.getBoolean("choiceModel"));
        this.f64676n.m69389X(true);
        this.f64676n.m69383R(noteBook);
    }

    /* renamed from: na */
    private void m70387na() {
        if (m70419da()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        Iterator<DynamicDataInfo> it = this.f64659E.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2 && next.getNote() != null) {
                Note note = new Note();
                note.setCid(next.getNote().getCid());
                note.setNotebookCid(next.getNote().getNotebookCid());
                arrayList.add(note);
            } else if (next.getType() == 5 && next.getNotebook() != null) {
                arrayList2.add((NoteBook) C22765e0.m91329a(next.getNotebook()));
            }
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selNoteList", arrayList);
        bundle.putParcelableArrayList("selNoteBookList", arrayList2);
        Intent intent = new Intent(getContext(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 662);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        if (this.f64676n == null) {
            return;
        }
        this.f64658D.m31681c();
        this.f64676n.m69386U(1);
        this.f64676n.m69380O(keyword);
        this.f64676n.clear();
        if (!this.f64676n.m69412z() && this.f64672j != null) {
            this.f64659E.clear();
        }
        m70430za();
        this.f64672j.notifyDataSetChanged();
        m70422ma();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
    }

    /* renamed from: X9 */
    public final void m70415X9(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getType() == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            if (note.getParent() != null && note.getParent().getCategory() == 5) {
                m70425sa(dynamicDataInfo);
                return;
            }
            if (C26117w.m106852d(note.getJumpType(), NewCommonHtmlEditorFragment.f25582e2)) {
                m70424ra();
                return;
            }
            m70416Y9(note.getNotebookCid(), note.getNotebookName() + "(" + note.getCreaterName() + ")", note.getCid());
        }
    }

    /* renamed from: Z9 */
    public final void m70417Z9(DynamicDataInfo noteInfo) {
        NoteInfo note = noteInfo.getNote();
        Intent intent = new Intent(getContext(), (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        intent.putExtra("canClickTitle", true);
        intent.putExtra("canOpenDirect", true);
        intent.putExtra("createrPuId", note.getCreaterPuid());
        intent.putExtra("createrId", note.getCreaterId());
        intent.putExtra("notebookCid", note.getNotebookCid());
        intent.putExtra("notebookName", note.getNotebookName());
        intent.putExtra("isScrollToReply", true);
        startActivity(intent);
    }

    /* renamed from: ea */
    public void m70420ea() {
        C8162a.m31301a(getActivity().getCurrentFocus());
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f64655A = new C16694s1(getContext(), this.f64656B);
        m70381ia();
        m70382ja();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64677o) {
            m70366Ma();
        } else if (v11 == this.f64684v) {
            m70423qa();
        } else if (v11 == this.f64662H) {
            m70387na();
        } else if (v11 == this.f64661G) {
            new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17968j()).show();
        } else if (v11 == this.f64663I) {
            m70356Fa();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64676n = (HeJiInfoListSearchViewModel) new ViewModelProvider(this).get(HeJiInfoListSearchViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_note_heji_info_list, container, false);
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
        m70364La();
    }

    /* renamed from: ua */
    public void m70427ua(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    /* renamed from: va */
    public final void m70428va(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getType() == 2) {
            m70429wa(dynamicDataInfo.getNote());
        }
    }

    /* renamed from: wa */
    public final void m70429wa(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(getContext(), noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(getContext(), noteInfo.getCid());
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
        this.f64672j.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(getContext());
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C17963e(noteInfo));
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17352g
    /* renamed from: W6 */
    public void mo67393W6(NoteBook noteBook) {
    }

    /* renamed from: La */
    private void m70364La() {
    }

    /* renamed from: xa */
    private void m70400xa() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m70402ya() {
    }

    /* renamed from: U9 */
    public void m70413U9() {
    }
}
