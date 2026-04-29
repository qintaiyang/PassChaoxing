package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.CommonHtmlEditorFragment;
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
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.CooperateNoteReply;
import com.chaoxing.mobile.group.InterfaceC14132d;
import com.chaoxing.mobile.group.PraiseReplyResult;
import com.chaoxing.mobile.group.PraiseUser;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.C16694s1;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.note.InterfaceC17352g;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.NoteReplyOrder;
import com.chaoxing.mobile.note.bean.HeJiResult;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.bean.TDataPageOffListNew;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder;
import com.chaoxing.mobile.note.widget.HeJiListAddNoteView;
import com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem;
import com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem;
import com.chaoxing.mobile.office.widget.OffsetLinearLayoutManager;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import dk.C32603a0;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import m30.C37624f;
import m30.C37625g;
import m30.C37627i;
import m30.InterfaceC37621c;
import m30.InterfaceC37623e;
import m30.InterfaceC37626h;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p509d9.InterfaceC32467c;
import p548ek.C32825f;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteHeJiInfoListFragment extends BaseSearchFragment implements InterfaceC32467c, InterfaceC17352g, View.OnClickListener, NoteBookHeJiInfoListItem.InterfaceC18815f, NoteHeJiInfoListItem.InterfaceC18860d, HeJiListAddNoteView.InterfaceC18783a, InterfaceC14132d, SwipeRecyclerView.InterfaceC32249g, NoteHeJiPraiseViewHolder.InterfaceC18694c {

    /* renamed from: M */
    public static final String f64550M = "_note_data_holder_id";

    /* renamed from: N */
    public static final String f64551N = "_note_heji_data_holder_id";

    /* renamed from: O */
    public static final int f64552O = 588;

    /* renamed from: P */
    public static final int f64553P = 599;

    /* renamed from: Q */
    public static final int f64554Q = 662;

    /* renamed from: R */
    public static final int f64555R = 636;

    /* renamed from: S */
    public static final int f64556S = 678;

    /* renamed from: T */
    public static final int f64557T = 679;

    /* renamed from: U */
    public static final int f64558U = 680;

    /* renamed from: V */
    public static final int f64559V = 688;

    /* renamed from: W */
    public static final int f64560W = 65288;

    /* renamed from: X */
    public static final int f64561X = 6;

    /* renamed from: Y */
    public static final int f64562Y = 65289;

    /* renamed from: Z */
    public static final int f64563Z = 65317;

    /* renamed from: a0 */
    public static final int f64564a0 = 13;

    /* renamed from: b0 */
    public static final int f64565b0 = 20;

    /* renamed from: c0 */
    public static final int f64566c0 = 720;

    /* renamed from: B */
    public C16694s1 f64568B;

    /* renamed from: D */
    public CooperateNoteReply f64570D;

    /* renamed from: E */
    public CooperateNoteReply f64571E;

    /* renamed from: F */
    public InterfaceC17958z f64572F;

    /* renamed from: G */
    public boolean f64573G;

    /* renamed from: H */
    public LoaderManager f64574H;

    /* renamed from: I */
    public LoadMoreFooter f64575I;

    /* renamed from: h */
    public View f64579h;

    /* renamed from: i */
    public SwipeRecyclerView f64580i;

    /* renamed from: j */
    public NoteHeJiInfoListAdapter f64581j;

    /* renamed from: k */
    public View f64582k;

    /* renamed from: l */
    public View f64583l;

    /* renamed from: m */
    public TextView f64584m;

    /* renamed from: n */
    public HeJiInfoListViewModel f64585n;

    /* renamed from: o */
    public CToolbar f64586o;

    /* renamed from: p */
    public ActionView f64587p;

    /* renamed from: q */
    public ActionView f64588q;

    /* renamed from: r */
    public ActionView f64589r;

    /* renamed from: s */
    public AppCompatTextView f64590s;

    /* renamed from: t */
    public InterfaceC17957y f64591t;

    /* renamed from: u */
    public ViewOnClickListenerC18565u f64592u;

    /* renamed from: v */
    public View f64593v;

    /* renamed from: w */
    public OffsetLinearLayoutManager f64594w;

    /* renamed from: y */
    public int f64596y;

    /* renamed from: x */
    public String f64595x = "";

    /* renamed from: z */
    public int f64597z = 1;

    /* renamed from: A */
    public List<CooperateNoteReply> f64567A = new ArrayList();

    /* renamed from: C */
    public C17956x f64569C = new C17956x();

    /* renamed from: J */
    public InterfaceC37626h f64576J = new C17948p();

    /* renamed from: K */
    public InterfaceC37623e f64577K = new C17949q();

    /* renamed from: L */
    public Paint f64578L = new Paint();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$a */
    public class C17932a implements Observer<C32518b<TDataPageOffListNew<CooperateNoteReply>>> {
        public C17932a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TDataPageOffListNew<CooperateNoteReply>> tDataListApiResponse) {
            String str = "评论加载失败";
            if (tDataListApiResponse.m132376g()) {
                TDataPageOffListNew<CooperateNoteReply> tDataPageOffListNew = tDataListApiResponse.f125855c;
                String errorMsg = "";
                if (tDataPageOffListNew != null && tDataPageOffListNew.getData() != null && tDataPageOffListNew.getResult() == 1) {
                    if (tDataPageOffListNew.getData().getPoff() != null) {
                        NoteHeJiInfoListFragment.this.f64595x = tDataPageOffListNew.getData().getPoff().getLastValue() + "";
                        NoteHeJiInfoListFragment.this.f64596y = tDataPageOffListNew.getData().getPoff().getLastPage();
                    }
                    if (NoteHeJiInfoListFragment.this.f64596y == 1) {
                        NoteHeJiInfoListFragment.this.f64580i.m131417o(false, false);
                        NoteHeJiInfoListFragment.this.f64575I.mo31685g(false, false);
                    } else {
                        NoteHeJiInfoListFragment.this.f64580i.m131417o(false, true);
                        NoteHeJiInfoListFragment.this.f64575I.mo31685g(false, true);
                    }
                    List<CooperateNoteReply> data = tDataPageOffListNew.getData().getData();
                    if (data != null) {
                        for (int i11 = 0; i11 < NoteHeJiInfoListFragment.this.f64567A.size(); i11++) {
                            CooperateNoteReply cooperateNoteReply = (CooperateNoteReply) NoteHeJiInfoListFragment.this.f64567A.get(i11);
                            int i12 = 0;
                            while (true) {
                                if (i12 < data.size()) {
                                    if (cooperateNoteReply.getId() == data.get(i12).getId()) {
                                        data.remove(i12);
                                        break;
                                    }
                                    i12++;
                                }
                            }
                        }
                        if (NoteHeJiInfoListFragment.this.f64567A.isEmpty() && !NoteHeJiInfoListFragment.this.f64585n.m69479a0()) {
                            if (!data.isEmpty() && data.size() > 1) {
                                NoteHeJiInfoListFragment.this.f64585n.m69489m();
                            } else {
                                NoteHeJiInfoListFragment.this.f64585n.m69508v0();
                            }
                        }
                        for (CooperateNoteReply cooperateNoteReply2 : data) {
                            NoteHeJiInfoListFragment.this.f64585n.m69464Q().add(cooperateNoteReply2);
                            List<CooperateNoteReply> second_data = cooperateNoteReply2.getSecond_data();
                            if (second_data != null && !second_data.isEmpty()) {
                                NoteHeJiInfoListFragment.this.f64585n.m69464Q().addAll(second_data);
                            }
                        }
                        NoteHeJiInfoListFragment.this.m70245T9(data);
                        NoteHeJiInfoListFragment.this.f64567A.addAll(data);
                    }
                    NoteHeJiInfoListFragment.this.m70248Va();
                    if (!NoteHeJiInfoListFragment.this.f64567A.isEmpty() && NoteHeJiInfoListFragment.this.f64567A.size() > 1) {
                        NoteHeJiInfoListFragment.this.f64581j.m70196N(true);
                    } else {
                        NoteHeJiInfoListFragment.this.f64581j.m70196N(false);
                    }
                    NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
                    NoteHeJiInfoListFragment.this.m70284xa();
                    NoteHeJiInfoListFragment.m70226F9(NoteHeJiInfoListFragment.this);
                } else {
                    NoteHeJiInfoListFragment.this.f64580i.m131417o(false, true);
                    NoteHeJiInfoListFragment.this.f64575I.m31682d();
                    if (tDataPageOffListNew != null && !C26117w.m106867s(tDataPageOffListNew.getErrorMsg())) {
                        errorMsg = tDataPageOffListNew.getErrorMsg();
                    }
                    if (!C26117w.m106865q(errorMsg)) {
                        str = errorMsg;
                    }
                    C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), str).m23623s();
                }
                NoteHeJiInfoListFragment.this.m70284xa();
                return;
            }
            if (tDataListApiResponse.m132373d()) {
                NoteHeJiInfoListFragment.this.f64580i.m131417o(false, true);
                NoteHeJiInfoListFragment.this.f64575I.m31682d();
                String strM168537a = C41628a.m168537a(tDataListApiResponse.f125856d);
                if (!C26117w.m106865q(strM168537a)) {
                    str = strM168537a;
                }
                C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), str).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$a0 */
    public final class C17933a0 implements LoaderManager.LoaderCallbacks<TData<PraiseReplyResult>> {

        /* renamed from: a */
        public CooperateNoteReply f64599a;

        public C17933a0(CooperateNoteReply cooperateNoteReply) {
            this.f64599a = cooperateNoteReply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<PraiseReplyResult>> loader, TData<PraiseReplyResult> data) {
            NoteHeJiInfoListFragment.this.f64574H.destroyLoader(13);
            NoteHeJiInfoListFragment.this.f64579h.setVisibility(8);
            if (data.getResult() != 1 || this.f64599a == null) {
                return;
            }
            Iterator it = NoteHeJiInfoListFragment.this.f64567A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CooperateNoteReply cooperateNoteReply = (CooperateNoteReply) it.next();
                if (cooperateNoteReply != null && C26117w.m106852d(cooperateNoteReply.getUuid(), this.f64599a.getUuid())) {
                    if (cooperateNoteReply.getIsPraise() == 0) {
                        cooperateNoteReply.setIsPraise(1);
                        cooperateNoteReply.setPraiseCount(cooperateNoteReply.getPraiseCount() + 1);
                    } else {
                        cooperateNoteReply.setIsPraise(0);
                        cooperateNoteReply.setPraiseCount(cooperateNoteReply.getPraiseCount() - 1);
                    }
                }
            }
            if (NoteHeJiInfoListFragment.this.f64581j != null) {
                NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<PraiseReplyResult>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 13) {
                return new DepDataLoader(NoteHeJiInfoListFragment.this.getContext(), args, PraiseReplyResult.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<PraiseReplyResult>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$b */
    public class C17934b implements Comparator<CooperateNoteReply> {
        public C17934b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(CooperateNoteReply lhs, CooperateNoteReply rhs) {
            if (lhs.getTop() == rhs.getTop()) {
                if (NoteHeJiInfoListFragment.this.f64585n.m69472U() == 2) {
                    return Long.compare(lhs.getCreate_time(), rhs.getCreate_time());
                }
                return Long.compare(rhs.getCreate_time(), lhs.getCreate_time());
            }
            return Integer.compare(rhs.getTop(), lhs.getTop());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$c */
    public class C17935c implements Observer<Note> {
        public C17935c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (!NoteHeJiInfoListFragment.this.f64585n.m69481c0(note) || NoteHeJiInfoListFragment.this.f64585n.m69483f0()) {
                return;
            }
            if (NoteHeJiInfoListFragment.this.f64585n.m69480b0()) {
                NoteHeJiInfoListFragment.this.m70323sa(true);
            } else {
                NoteHeJiInfoListFragment.this.m70326ua(true);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$d */
    public class C17936d implements Observer<Boolean> {
        public C17936d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Boolean aBoolean) {
            if (aBoolean == null || !aBoolean.booleanValue()) {
                C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), "移入失败").m23618n(17, 0, 0).m23623s();
            } else {
                C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), "移入成功").m23618n(17, 0, 0).m23623s();
                NoteHeJiInfoListFragment.this.m70294Ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$e */
    public class C17937e implements Observer<TData<String>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64604a;

        public C17937e(final boolean val$needReload) {
            this.f64604a = val$needReload;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> data) {
            if (data != null && data.getResult() == 1 && this.f64604a) {
                NoteHeJiInfoListFragment.this.m70294Ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$f */
    public class C17938f implements ViewOnClickListenerC18565u.a {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64606a;

        public C17938f(final NoteBook val$noteBook) {
            this.f64606a = val$noteBook;
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u.a
        /* renamed from: a */
        public void mo70335a() {
            if (NoteHeJiInfoListFragment.this.f64592u != null) {
                NoteHeJiInfoListFragment.this.f64592u.dismiss();
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u.a
        /* renamed from: f */
        public void mo70338f() {
            double dM69436C = NoteHeJiInfoListFragment.this.f64585n.m69436C(this.f64606a);
            NoteHeJiInfoListFragment noteHeJiInfoListFragment = NoteHeJiInfoListFragment.this;
            noteHeJiInfoListFragment.m70309X9(noteHeJiInfoListFragment.f64585n.m69466R(this.f64606a), dM69436C);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u.a
        /* renamed from: e */
        public void mo70337e() {
            if (C33960f.m137133i()) {
                return;
            }
            double dM69434B = NoteHeJiInfoListFragment.this.f64585n.m69434B(this.f64606a);
            if (this.f64606a.getHejiLevel() >= 3) {
                NoteHeJiInfoListFragment.this.m70308W9(this.f64606a, dM69434B, false);
            } else {
                NoteHeJiInfoListFragment.this.m70309X9(this.f64606a, dM69434B);
            }
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u.a
        /* renamed from: g */
        public void mo70339g() {
            if (C33960f.m137133i()) {
                return;
            }
            NoteHeJiInfoListFragment.this.m70308W9(this.f64606a, NoteHeJiInfoListFragment.this.f64585n.m69434B(this.f64606a), false);
        }

        @Override // com.chaoxing.mobile.note.p238ui.ViewOnClickListenerC18565u.a
        /* renamed from: d */
        public void mo70336d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$g */
    public class DialogInterfaceOnClickListenerC17939g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64608a;

        public DialogInterfaceOnClickListenerC17939g(final NoteBook val$noteBook) {
            this.f64608a = val$noteBook;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiInfoListFragment.this.m70312aa(this.f64608a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$h */
    public class C17940h implements Observer<Integer> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64610a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$h$a */
        public class a implements Observer<Object> {
            public a() {
            }

            @Override // androidx.lifecycle.Observer
            public void onChanged(Object o11) {
                C17940h c17940h = C17940h.this;
                NoteHeJiInfoListFragment.this.m70296Ja(c17940h.f64610a);
            }
        }

        public C17940h(final NoteBook val$noteBook) {
            this.f64610a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Integer integer) {
            if (integer == null || integer.intValue() <= 1) {
                C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), "得保留一个目录").m23623s();
            } else {
                C32825f.m133578j().m133605x(this.f64610a, NoteHeJiInfoListFragment.this.getContext()).observe(NoteHeJiInfoListFragment.this.getViewLifecycleOwner(), new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$i */
    public class C17941i implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ NoteBook f64613a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$i$a */
        public class a implements InterfaceC40499d<TData<String>> {
            public a() {
            }

            @Override // p985ud.InterfaceC40499d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onComplete(TData<String> stringTData) {
                if (C26119y.m106919e0(NoteHeJiInfoListFragment.this.getActivity())) {
                    return;
                }
                NoteHeJiInfoListFragment.this.m70294Ha();
            }

            @Override // p985ud.InterfaceC40499d
            public void onError(Throwable tr2) {
            }
        }

        public C17941i(final NoteBook val$noteBook) {
            this.f64613a = val$noteBook;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
            NoteHeJiInfoListFragment.this.m70284xa();
            C17373o.m67576n(NoteHeJiInfoListFragment.this.getActivity()).m67580k(this.f64613a.getCid(), new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$j */
    public class C17942j implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64616a;

        public C17942j(final NoteInfo val$note) {
            this.f64616a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
            TData<String> tData;
            if (!tDataApiResponse.m132375f() && tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                NoteHeJiInfoListFragment.this.f64585n.m69502s0(this.f64616a);
                NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
                NoteHeJiInfoListFragment.this.m70284xa();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$k */
    public class C17943k implements Observer<C32518b<TData<HashMap<String, Integer>>>> {
        public C17943k() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<HashMap<String, Integer>>> tDataApiResponse) {
            TData<HashMap<String, Integer>> tData;
            if (tDataApiResponse.m132376g() && (tData = tDataApiResponse.f125855c) != null && tData.getResult() == 1) {
                NoteHeJiInfoListFragment.this.m70251Y9(tData.getData());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$l */
    public class DialogInterfaceOnClickListenerC17944l implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f64619a;

        public DialogInterfaceOnClickListenerC17944l(final NoteInfo val$note) {
            this.f64619a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiInfoListFragment.this.m70328za(this.f64619a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$m */
    public class DialogInterfaceOnClickListenerC17945m implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f64621a;

        public DialogInterfaceOnClickListenerC17945m(final Note val$note) {
            this.f64621a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NoteHeJiInfoListFragment.this.m70311Z9(this.f64621a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$n */
    public class C17946n implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f64623a;

        public C17946n(final Note val$note) {
            this.f64623a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            C17373o.m67576n(NoteHeJiInfoListFragment.this.getActivity()).m67579j(this.f64623a.getCid(), null);
            NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
            NoteHeJiInfoListFragment.this.m70253Za();
            NoteHeJiInfoListFragment.this.m70284xa();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$o */
    public class C17947o implements Observer<ArrayList<Parcelable>> {
        public C17947o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(ArrayList<Parcelable> noteBooks) {
            if (NoteHeJiInfoListFragment.this.f64581j != null) {
                NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$p */
    public class C17948p implements InterfaceC37626h {
        public C17948p() {
        }

        @Override // m30.InterfaceC37626h
        /* renamed from: a */
        public void mo23860a(C37624f leftMenu, C37624f rightMenu, int position) {
            Parcelable parcelableM70197n = NoteHeJiInfoListFragment.this.f64581j.m70197n(position);
            if (!(parcelableM70197n instanceof NoteInfo)) {
                if ((parcelableM70197n instanceof NoteBook) && NoteHeJiInfoListFragment.this.f64585n.m69484g0()) {
                    int iM70198o = NoteHeJiInfoListFragment.this.f64581j.m70198o();
                    NoteHeJiInfoListFragment noteHeJiInfoListFragment = NoteHeJiInfoListFragment.this;
                    rightMenu.m154641a(noteHeJiInfoListFragment.m70260ha(noteHeJiInfoListFragment.getResources().getString(C8207R.string.note_Edit), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.color_commen_stick)));
                    if (iM70198o > 1) {
                        NoteHeJiInfoListFragment noteHeJiInfoListFragment2 = NoteHeJiInfoListFragment.this;
                        rightMenu.m154641a(noteHeJiInfoListFragment2.m70260ha(noteHeJiInfoListFragment2.getResources().getString(C8207R.string.move_out), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                        return;
                    }
                    return;
                }
                return;
            }
            if (NoteHeJiInfoListFragment.this.f64585n.m69484g0()) {
                NoteHeJiInfoListFragment noteHeJiInfoListFragment3 = NoteHeJiInfoListFragment.this;
                rightMenu.m154641a(noteHeJiInfoListFragment3.m70260ha(noteHeJiInfoListFragment3.getResources().getString(C8207R.string.comment_insert), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.color_commen_move)));
                NoteHeJiInfoListFragment noteHeJiInfoListFragment4 = NoteHeJiInfoListFragment.this;
                rightMenu.m154641a(noteHeJiInfoListFragment4.m70260ha(noteHeJiInfoListFragment4.getResources().getString(C8207R.string.move_out), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                return;
            }
            if (NoteHeJiInfoListFragment.this.f64585n.m69480b0()) {
                NoteHeJiInfoListFragment noteHeJiInfoListFragment5 = NoteHeJiInfoListFragment.this;
                rightMenu.m154641a(noteHeJiInfoListFragment5.m70260ha(noteHeJiInfoListFragment5.getResources().getString(C8207R.string.comment_insert), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.color_commen_move)));
                if (TextUtils.equals(((NoteInfo) parcelableM70197n).getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
                    NoteHeJiInfoListFragment noteHeJiInfoListFragment6 = NoteHeJiInfoListFragment.this;
                    rightMenu.m154641a(noteHeJiInfoListFragment6.m70260ha(noteHeJiInfoListFragment6.getResources().getString(C8207R.string.move_out), NoteHeJiInfoListFragment.this.getResources().getColor(C8207R.color.common_delete)));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$q */
    public class C17949q implements InterfaceC37623e {
        public C17949q() {
        }

        @Override // m30.InterfaceC37623e
        /* renamed from: a7 */
        public void mo23861a7(C37625g menuBridge, int position) {
            Parcelable parcelableM70197n = NoteHeJiInfoListFragment.this.f64581j.m70197n(position);
            int iM154651c = menuBridge.m154651c();
            if (parcelableM70197n instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) parcelableM70197n;
                if (iM154651c == 0) {
                    NoteHeJiInfoListFragment.this.mo70300P8(noteInfo, position);
                } else if (iM154651c == 1) {
                    NoteHeJiInfoListFragment.this.m70307Ua(noteInfo);
                }
            } else if (parcelableM70197n instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) parcelableM70197n;
                if (iM154651c == 0) {
                    NoteHeJiInfoListFragment.this.mo70298M3(noteBook);
                } else if (iM154651c == 1) {
                    NoteHeJiInfoListFragment.this.m70288Aa(noteBook);
                }
            }
            NoteHeJiInfoListFragment.this.f64580i.m131421s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$r */
    public class RunnableC17950r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17950r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteHeJiInfoListFragment.this.f64580i.smoothScrollToPosition(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$s */
    public class C17951s implements InterfaceC37621c {
        public C17951s() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View view, int position) {
            if (!C33960f.m137133i() && position >= NoteHeJiInfoListFragment.this.f64580i.getHeaderCount()) {
                if (NoteHeJiInfoListFragment.this.f27009e) {
                    NoteHeJiInfoListFragment.this.m31678w8();
                }
                Parcelable parcelableM70197n = NoteHeJiInfoListFragment.this.f64581j.m70197n(position);
                if (parcelableM70197n != null) {
                    if (parcelableM70197n instanceof NoteBook) {
                        NoteHeJiInfoListFragment.this.mo70295J((NoteBook) parcelableM70197n);
                    } else if (parcelableM70197n instanceof Note) {
                        NoteHeJiInfoListFragment.this.m70246Ta((Note) parcelableM70197n);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$t */
    public class C17952t extends RecyclerView.OnScrollListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView view, int scrollState) {
            if (scrollState == 1) {
                C6414o.m23258P();
            }
            if (NoteHeJiInfoListFragment.this.f27010f != null && scrollState != 0) {
                C8162a.m31301a(NoteHeJiInfoListFragment.this.getActivity().getCurrentFocus());
            }
            NoteHeJiInfoListFragment.this.m70284xa();
        }

        public C17952t() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$u */
    public class C17953u implements Observer<TData<HeJiResult>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64630a;

        public C17953u(final boolean val$isOnlyRefreshNote) {
            this.f64630a = val$isOnlyRefreshNote;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(TData<HeJiResult> data) {
            if (data == null || data.getResult() != 1) {
                NoteHeJiInfoListFragment.this.f64579h.setVisibility(8);
                if (data != null) {
                    String errorMsg = data.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "获取专题失败";
                    }
                    C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), errorMsg).m23623s();
                    NoteHeJiInfoListFragment.this.f64593v.setVisibility(0);
                }
            } else {
                NoteHeJiInfoListFragment.this.m70253Za();
                boolean z11 = this.f64630a;
                if (!z11) {
                    NoteHeJiInfoListFragment.this.m70323sa(z11);
                }
            }
            NoteHeJiInfoListFragment.this.m70252Ya();
            NoteHeJiInfoListFragment.this.m70231Ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$v */
    public class C17954v implements Observer<TData<HeJiResult>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f64632a;

        public C17954v(final boolean val$isOnlyRefreshNote) {
            this.f64632a = val$isOnlyRefreshNote;
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onChanged(TData<HeJiResult> data) {
            NoteHeJiInfoListFragment.this.f64579h.setVisibility(8);
            if (NoteHeJiInfoListFragment.this.f64591t != null) {
                NoteHeJiInfoListFragment.this.f64591t.m70348e(!NoteHeJiInfoListFragment.this.f64585n.m69482d0());
            }
            if (data != null && data.getResult() == 1) {
                if (NoteHeJiInfoListFragment.this.f64572F != null) {
                    NoteHeJiInfoListFragment.this.f64572F.mo70172y0(NoteHeJiInfoListFragment.this.f64585n.m69456M());
                }
                NoteHeJiInfoListFragment.this.m70253Za();
                if (!NoteHeJiInfoListFragment.this.f64585n.m69486i0() && !this.f64632a) {
                    NoteHeJiInfoListFragment.this.f64567A.clear();
                    NoteHeJiInfoListFragment.this.m70325ta();
                }
            } else if (!NoteHeJiInfoListFragment.this.f64585n.m69484g0() || this.f64632a) {
                if (NoteHeJiInfoListFragment.this.f64572F != null) {
                    NoteHeJiInfoListFragment.this.f64572F.mo70172y0(null);
                }
                if (data != null) {
                    String errorMsg = data.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "获取专题失败";
                    }
                    C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), errorMsg).m23623s();
                    NoteHeJiInfoListFragment.this.f64593v.setVisibility(0);
                }
            } else {
                NoteHeJiInfoListFragment.this.m70325ta();
            }
            NoteHeJiInfoListFragment.this.m70252Ya();
            NoteHeJiInfoListFragment.this.m70231Ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$w */
    public class C17955w implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public CooperateNoteReply f64634a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(NoteHeJiInfoListFragment.this.getContext(), args, String.class);
            }
            return null;
        }

        public C17955w(CooperateNoteReply cooperateNoteReply) {
            this.f64634a = cooperateNoteReply;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            NoteHeJiInfoListFragment.this.f64574H.destroyLoader(6);
            NoteHeJiInfoListFragment.this.f64579h.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，回复删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(NoteHeJiInfoListFragment.this.getContext(), data.getMsg()).m23623s();
            CooperateNoteReply cooperateNoteReply = this.f64634a;
            if (cooperateNoteReply != null) {
                if (cooperateNoteReply != null) {
                    Iterator it = NoteHeJiInfoListFragment.this.f64567A.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        CooperateNoteReply cooperateNoteReply2 = (CooperateNoteReply) it.next();
                        CooperateNoteReply cooperateNoteReply3 = this.f64634a;
                        if (cooperateNoteReply3 == null || cooperateNoteReply3.getParent_id() != -1) {
                            CooperateNoteReply cooperateNoteReply4 = this.f64634a;
                            if (cooperateNoteReply4 != null && cooperateNoteReply4.getParent_id() != -1 && this.f64634a.getParent_id() == cooperateNoteReply2.getId()) {
                                List<CooperateNoteReply> second_data = cooperateNoteReply2.getSecond_data();
                                Iterator<CooperateNoteReply> it2 = second_data.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    CooperateNoteReply next = it2.next();
                                    if (next != null && C26117w.m106852d(next.getUuid(), this.f64634a.getUuid())) {
                                        second_data.remove(next);
                                        cooperateNoteReply2.setSecond_data(second_data);
                                        break;
                                    }
                                }
                            }
                        } else if (C26117w.m106852d(cooperateNoteReply2.getUuid(), this.f64634a.getUuid())) {
                            NoteHeJiInfoListFragment.this.f64567A.remove(cooperateNoteReply2);
                            break;
                        }
                    }
                    ArrayList<Parcelable> arrayListM69464Q = NoteHeJiInfoListFragment.this.f64585n.m69464Q();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= arrayListM69464Q.size()) {
                            break;
                        }
                        Parcelable parcelable = arrayListM69464Q.get(i11);
                        if (parcelable instanceof CooperateNoteReply) {
                            CooperateNoteReply cooperateNoteReply5 = (CooperateNoteReply) parcelable;
                            if (this.f64634a != null && C26117w.m106852d(cooperateNoteReply5.getUuid(), this.f64634a.getUuid()) && C26117w.m106852d(cooperateNoteReply5.getUuid(), this.f64634a.getUuid())) {
                                arrayListM69464Q.remove(parcelable);
                                break;
                            }
                        }
                        i11++;
                    }
                }
                CooperateNoteReply cooperateNoteReply6 = this.f64634a;
                if (cooperateNoteReply6 != null && cooperateNoteReply6.getParent_id() == -1) {
                    NoteHeJiInfoListFragment.this.f64585n.m69471T0(NoteHeJiInfoListFragment.this.f64567A.size());
                    if (NoteHeJiInfoListFragment.this.f64567A.size() <= 1 && NoteHeJiInfoListFragment.this.f64581j != null) {
                        NoteHeJiInfoListFragment.this.f64581j.m70196N(false);
                    }
                }
                if (NoteHeJiInfoListFragment.this.f64581j != null) {
                    NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$x */
    public class C17956x implements C16694s1.c {
        public C17956x() {
        }

        @Override // com.chaoxing.mobile.live.C16694s1.c
        public void onUpdate() {
            if (NoteHeJiInfoListFragment.this.f64581j != null) {
                NoteHeJiInfoListFragment.this.f64581j.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$y */
    public interface InterfaceC17957y {
        /* renamed from: e */
        void m70348e(boolean has);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.NoteHeJiInfoListFragment$z */
    public interface InterfaceC17958z {
        /* renamed from: r0 */
        void mo70170r0(int inputType, int position, CooperateNoteReply editReply, CooperateNoteReply mParentReply);

        /* renamed from: s6 */
        void mo70171s6(boolean isCooperate);

        /* renamed from: y0 */
        void mo70172y0(NoteBook noteBook);

        /* renamed from: y1 */
        void mo70173y1(String text);
    }

    /* renamed from: Ca */
    private void m70222Ca(CooperateNoteReply parent) {
        m70224Da(parent, -1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y9 */
    public void m70251Y9(HashMap<String, Integer> map) {
        if (map == null || map.size() == 0) {
            this.f64585n.m69433A0(false);
            return;
        }
        if (map.containsValue(1)) {
            this.f64585n.m69433A0(true);
        } else {
            this.f64585n.m69433A0(false);
        }
        this.f64585n.m69506u0();
        InterfaceC17958z interfaceC17958z = this.f64572F;
        if (interfaceC17958z != null) {
            interfaceC17958z.mo70171s6(this.f64585n.m69480b0());
        }
        this.f64581j.m70204u(this.f64585n.m69480b0());
        NoteHeJiInfoListAdapter noteHeJiInfoListAdapter = this.f64581j;
        if (noteHeJiInfoListAdapter != null) {
            noteHeJiInfoListAdapter.notifyDataSetChanged();
        }
    }

    /* renamed from: ca */
    private void m70255ca(CooperateNoteReply reply, CooperateNoteReply parentReply) {
        m70257da(reply, parentReply, -1);
    }

    /* renamed from: da */
    private void m70257da(CooperateNoteReply reply, CooperateNoteReply parentReply, int position) {
        m70239Na(true);
        this.f64571E = reply;
        this.f64570D = parentReply;
        List<TopicImage> img_data = reply.getImg_data();
        if (img_data == null || img_data.size() <= 0) {
            InterfaceC17958z interfaceC17958z = this.f64572F;
            if (interfaceC17958z != null) {
                interfaceC17958z.mo70170r0(0, position, this.f64571E, this.f64570D);
                return;
            }
            return;
        }
        InterfaceC17958z interfaceC17958z2 = this.f64572F;
        if (interfaceC17958z2 != null) {
            interfaceC17958z2.mo70170r0(1, position, this.f64571E, this.f64570D);
        }
    }

    /* renamed from: Ba */
    public void m70291Ba() {
        this.f64596y = 0;
        this.f64595x = "";
        this.f64597z = 1;
        m70326ua(false);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: S */
    public View mo54329S() {
        return null;
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: Y3 */
    public void mo54334Y3(CooperateNoteReply reply) {
        m70314ba(null, reply);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[LOOP:0: B:17:0x0040->B:56:?, LOOP_END, SYNTHETIC] */
    /* renamed from: Z8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m70310Z8(Bundle bundle) {
        CooperateNoteReply next;
        if (bundle == null) {
            this.f64571E = null;
            this.f64570D = null;
            return;
        }
        TopicReply topicReply = (TopicReply) bundle.getParcelable("reply");
        if (topicReply == null) {
            this.f64570D = null;
            return;
        }
        CooperateNoteReply cooperateNoteReplyConverReply = topicReply.converReply();
        CooperateNoteReply cooperateNoteReply = this.f64571E;
        if (cooperateNoteReply != null) {
            cooperateNoteReply.setContent(cooperateNoteReplyConverReply.getContent());
            this.f64571E.setImg_data(cooperateNoteReplyConverReply.getImg_data());
            if (cooperateNoteReplyConverReply.getAttachment() != null && cooperateNoteReplyConverReply.getAttachment().size() > 0) {
                this.f64571E.setAttachment(cooperateNoteReplyConverReply.getAttachment());
            }
            NoteHeJiInfoListAdapter noteHeJiInfoListAdapter = this.f64581j;
            if (noteHeJiInfoListAdapter != null) {
                noteHeJiInfoListAdapter.notifyDataSetChanged();
            }
            this.f64571E = null;
            this.f64570D = null;
            return;
        }
        if (this.f64570D != null) {
            Iterator<CooperateNoteReply> it = this.f64567A.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CooperateNoteReply next2 = it.next();
                List<CooperateNoteReply> second_data = next2.getSecond_data();
                if (next2.getId() == this.f64570D.getId() || second_data == null) {
                    next = next2;
                    if (next.getId() != this.f64570D.getId()) {
                        if (!next.equals(next2)) {
                            CooperateNoteReply cooperateNoteReply2 = new CooperateNoteReply();
                            cooperateNoteReply2.setReplyToPuid(this.f64570D.getCreaterPuid());
                            cooperateNoteReply2.setReplyToName(this.f64570D.getCreater_name());
                            cooperateNoteReplyConverReply.setReplyTo(cooperateNoteReply2);
                        }
                        if (next2.getSecond_data() == null) {
                            next2.setSecond_data(new ArrayList());
                        }
                        next2.getSecond_data().add(cooperateNoteReplyConverReply);
                    }
                } else {
                    Iterator<CooperateNoteReply> it2 = second_data.iterator();
                    while (it2.hasNext()) {
                        next = it2.next();
                        if (next.getId() == this.f64570D.getId()) {
                            break;
                        }
                    }
                    next = next2;
                    if (next.getId() != this.f64570D.getId()) {
                    }
                }
            }
        } else {
            cooperateNoteReplyConverReply.setParent_id(-1L);
            if (this.f64585n.m69472U() == 2) {
                this.f64567A.add(cooperateNoteReplyConverReply);
            } else {
                this.f64567A.add(0, cooperateNoteReplyConverReply);
            }
        }
        m70248Va();
        m70254bb();
        this.f64570D = null;
        NoteHeJiInfoListAdapter noteHeJiInfoListAdapter2 = this.f64581j;
        if (noteHeJiInfoListAdapter2 != null) {
            noteHeJiInfoListAdapter2.notifyDataSetChanged();
        }
    }

    /* renamed from: Da */
    private void m70224Da(CooperateNoteReply parent, int position) {
        this.f64570D = parent;
        InterfaceC17958z interfaceC17958z = this.f64572F;
        if (interfaceC17958z != null) {
            interfaceC17958z.mo70173y1(getString(C8207R.string.topic_review) + " " + parent.getCreater_name());
        }
        if (this.f64573G) {
            m70239Na(false);
            this.f64571E = null;
        }
        InterfaceC17958z interfaceC17958z2 = this.f64572F;
        if (interfaceC17958z2 != null) {
            interfaceC17958z2.mo70170r0(0, position, this.f64571E, parent);
        }
    }

    /* renamed from: F9 */
    public static /* synthetic */ int m70226F9(NoteHeJiInfoListFragment noteHeJiInfoListFragment) {
        int i11 = noteHeJiInfoListFragment.f64597z;
        noteHeJiInfoListFragment.f64597z = i11 + 1;
        return i11;
    }

    /* renamed from: La */
    private void m70235La(String type, long sourceId, String cid) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", type);
        bundle.putLong("sourceId", sourceId);
        bundle.putString("sourceIdstr", cid);
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: Na */
    private void m70239Na(boolean isEdit) {
        this.f64573G = isEdit;
    }

    /* renamed from: Oa */
    private void m70241Oa() {
        this.f64580i.setOnItemClickListener(new C17951s());
        this.f64580i.addOnScrollListener(new C17952t());
    }

    /* renamed from: Sa */
    private void m70244Sa(NoteBook noteBook) {
        if (this.f64592u == null) {
            this.f64592u = new ViewOnClickListenerC18565u(getActivity());
        }
        if (this.f64585n.m69484g0()) {
            this.f64592u.m72960a("加同级单元");
            if (noteBook.getHejiLevel() >= 3) {
                this.f64592u.m72963d("加子级笔记");
                this.f64592u.m72965f("");
            } else {
                this.f64592u.m72963d("加子级单元");
                this.f64592u.m72965f("加子级笔记");
            }
        } else {
            this.f64592u.m72960a("");
            this.f64592u.m72963d("");
            this.f64592u.m72965f("加子级笔记");
        }
        this.f64592u.m72962c(new C17938f(noteBook));
        this.f64592u.showAtLocation(getView(), 80, 0, 0);
        C6778g.m24682d().m24684b(this.f64592u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m70245T9(List<CooperateNoteReply> topicReplyList) {
        if (topicReplyList != null) {
            Iterator<CooperateNoteReply> it = topicReplyList.iterator();
            while (it.hasNext()) {
                this.f64568B.m64782h(it.next().getAttachment());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m70246Ta(Note note) {
        Intent intent = new Intent(getActivity(), (Class<?>) ShowNoteHeJiActivity.class);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        NoteBook noteBookM69456M = this.f64585n.m69456M();
        if (noteBookM69456M != null) {
            intent.putExtra("notebookCid", noteBookM69456M.getCid());
            intent.putExtra("notebookName", noteBookM69456M.getName());
        } else {
            intent.putExtra("notebookCid", "");
            intent.putExtra("notebookName", "根目录");
        }
        intent.putExtra("hejiNoteBook", noteBookM69456M);
        intent.putExtra("_note_heji_data_holder_id", m70261ia().m31237g());
        intent.putExtra("canClickTitle", true);
        startActivityForResult(intent, 65289);
    }

    /* renamed from: V9 */
    private void m70247V9() {
        if (this.f64585n.m69456M() == null || TextUtils.equals(this.f64585n.m69456M().getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", this.f64585n.m69456M().getCid());
            jSONObject.put("resourceType", 3);
            jSONArray.put(jSONObject);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        String string = jSONArray.toString();
        if (C26117w.m106867s(string)) {
            return;
        }
        try {
            C18593k.m73107d(getViewLifecycleOwner(), AccountManager.m97946E().m97969F().getPuid(), string, new C17943k());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m70248Va() {
        if (this.f64567A == null) {
            return;
        }
        Collections.sort(this.f64567A, new C17934b());
    }

    /* renamed from: Wa */
    private void m70249Wa() {
        ArrayList<NoteBook> arrayListM69476X = this.f64585n.m69476X();
        NoteBook noteBook = (arrayListM69476X == null || arrayListM69476X.isEmpty()) ? null : arrayListM69476X.get(0);
        Intent intent = new Intent();
        intent.putExtra("hejiNoteBook", noteBook);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* renamed from: Xa */
    private void m70250Xa() {
        SwipeRecyclerView swipeRecyclerView = this.f64580i;
        if (swipeRecyclerView != null) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) swipeRecyclerView.getLayoutManager();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition == 0) {
                return;
            }
            if (iFindLastVisibleItemPosition > 10) {
                this.f64580i.scrollToPosition(10);
            }
            this.f64580i.postDelayed(new RunnableC17950r(), 20L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Za */
    public void m70253Za() {
        if (!this.f64585n.m69482d0()) {
            this.f64582k.setVisibility(8);
            return;
        }
        if (this.f64585n.m69486i0() || this.f64585n.m69478Z() || this.f64585n.m69456M() != null) {
            this.f64583l.setVisibility(8);
        } else {
            this.f64583l.setVisibility(8);
        }
        this.f64582k.setVisibility(0);
    }

    /* renamed from: bb */
    private void m70254bb() {
        ArrayList<Parcelable> arrayListM69464Q = this.f64585n.m69464Q();
        if (arrayListM69464Q != null && !arrayListM69464Q.isEmpty()) {
            for (int size = arrayListM69464Q.size() - 1; size >= 0; size--) {
                if (arrayListM69464Q.get(size) instanceof CooperateNoteReply) {
                    arrayListM69464Q.remove(size);
                }
            }
        }
        m70258ea();
    }

    /* renamed from: cb */
    private void m70256cb(String cid, boolean needReload) {
        this.f64585n.m69473U0(cid).observe(this, new C17937e(needReload));
    }

    /* renamed from: ea */
    private void m70258ea() {
        List<CooperateNoteReply> list = this.f64567A;
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList<Parcelable> arrayListM69464Q = this.f64585n.m69464Q();
        ArrayList arrayList = new ArrayList();
        for (CooperateNoteReply cooperateNoteReply : this.f64567A) {
            arrayList.clear();
            arrayList.add(cooperateNoteReply);
            List<CooperateNoteReply> second_data = cooperateNoteReply.getSecond_data();
            if (second_data == null || second_data.isEmpty()) {
                arrayListM69464Q.addAll(arrayList);
            } else {
                arrayList.addAll(second_data);
                arrayListM69464Q.addAll(arrayList);
            }
        }
    }

    /* renamed from: ga */
    private CooperateNoteReply m70259ga(long parent_id) {
        for (CooperateNoteReply cooperateNoteReply : this.f64567A) {
            if (cooperateNoteReply.getId() == parent_id) {
                return cooperateNoteReply;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public C37627i m70260ha(String menu, int backgroundColor) {
        this.f64578L.setTextSize(C6514d.m23595d(getContext(), 16.0f));
        return new C37627i(getContext()).m154664m(backgroundColor).m154670s(menu).m154672u(-1).m154674w(16).m154677z((int) (((int) this.f64578L.measureText(menu)) + C6514d.m23592a(getContext(), 24.0f))).m154666o(-1);
    }

    /* renamed from: ia */
    private DataHolder m70261ia() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64585n.m69505u()).m31238j(true);
    }

    private void initView(View view) {
        CToolbar cToolbar = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f64586o = cToolbar;
        cToolbar.setVisibility(8);
        this.f64590s = this.f64586o.getTitleView();
        this.f64587p = this.f64586o.getLeftAction();
        this.f64588q = this.f64586o.getRightAction();
        this.f64589r = this.f64586o.getRightAction2();
        this.f64580i = (SwipeRecyclerView) view.findViewById(C8207R.id.lvTopic);
        this.f64593v = view.findViewById(C8207R.id.viewReload);
        this.f64579h = view.findViewById(C8207R.id.viewLoading);
        this.f64582k = view.findViewById(C8207R.id.vg_no_list_tip);
        this.f64583l = view.findViewById(C8207R.id.tv_no_data_arrow);
        this.f64584m = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getActivity());
        this.f64575I = loadMoreFooter;
        loadMoreFooter.setBackgroundColor(getResources().getColor(C25727R.color.bg_color_f5f6f8));
        this.f64575I.mo31685g(false, false);
        this.f64575I.m31681c();
        this.f64575I.mo31679a(this);
        this.f64593v.setOnClickListener(this);
        m70241Oa();
    }

    /* renamed from: ka */
    private DataHolder m70262ka() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(this.f64585n.m69475W()).m31238j(true);
    }

    /* renamed from: ma */
    private void m70265ma() {
        NoteHeJiInfoListAdapter noteHeJiInfoListAdapter = new NoteHeJiInfoListAdapter(getActivity());
        this.f64581j = noteHeJiInfoListAdapter;
        noteHeJiInfoListAdapter.m70185B(this.f64585n.m69464Q());
        this.f64581j.m70184A(this.f64585n.m69456M());
        this.f64581j.m70202s(this.f64585n.m69478Z());
        this.f64581j.m70207x(this.f64585n.m69444G());
        this.f64581j.m70187D(this);
        this.f64581j.m70188E(this);
        this.f64581j.m70186C(this);
        this.f64581j.m70192I(this);
        this.f64581j.m70193J(this.f64585n.m69472U());
        this.f64581j.m70208y(8);
        this.f64581j.m70194K(true);
        this.f64581j.m70189F(this);
        this.f64580i.setAdapter(this.f64581j);
        this.f64581j.m70195L(this.f64585n.m69486i0());
    }

    /* renamed from: na */
    private void m70267na() {
        this.f64580i.m131409b(this.f64575I);
        this.f64580i.setLoadMoreView(this.f64575I);
        this.f64580i.setAutoLoadMore(true);
        this.f64580i.setLoadMoreListener(this);
        if (this.f64585n.m69484g0()) {
            this.f64580i.setSwipeItemMenuEnabled(true);
        }
        this.f64580i.setSwipeMenuCreator(this.f64576J);
        this.f64580i.setOnItemMenuClickListener(this.f64577K);
        OffsetLinearLayoutManager offsetLinearLayoutManager = new OffsetLinearLayoutManager(getActivity(), 1, false);
        this.f64594w = offsetLinearLayoutManager;
        this.f64580i.setLayoutManager(offsetLinearLayoutManager);
        this.f64580i.setFocusableInTouchMode(false);
        this.f64580i.setFocusable(false);
        this.f64580i.setHasFixedSize(true);
        this.f64580i.getItemAnimator().setAddDuration(0L);
        this.f64580i.getItemAnimator().setChangeDuration(0L);
        this.f64580i.getItemAnimator().setMoveDuration(0L);
        this.f64580i.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f64580i.getItemAnimator()).setSupportsChangeAnimations(false);
    }

    /* renamed from: oa */
    private void m70269oa() {
        if (this.f27009e) {
            this.f64584m.setText(getString(C25727R.string.common_no_search_result));
        } else {
            this.f64584m.setText("还没有任何笔记哦");
        }
    }

    /* renamed from: ra */
    private void m70275ra(ArrayList<Parcelable> listSelected) {
        try {
            this.f64585n.m69494o0(listSelected).observe(getViewLifecycleOwner(), new C17936d());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: s3 */
    private void m70276s3(NoteBook noteBook) {
        NoteBookEditActivity.m69964a5(this, null, noteBook, this.f64585n.m69466R(noteBook), this.f64585n.m69456M(), 636);
        this.f64580i.m131421s();
    }

    /* renamed from: wa */
    public static NoteHeJiInfoListFragment m70282wa(Bundle args) {
        NoteHeJiInfoListFragment noteHeJiInfoListFragment = new NoteHeJiInfoListFragment();
        noteHeJiInfoListFragment.setArguments(args);
        return noteHeJiInfoListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m70284xa() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f64580i.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int footerCount = this.f64580i.getFooterCount();
        if ((this.f64580i.getAdapter().getItemCount() - footerCount) - this.f64580i.getHeaderCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition == -1 || iFindFirstVisibleItemPosition == -1) {
            this.f64575I.m31681c();
        } else {
            this.f64575I.m31683e();
        }
    }

    /* renamed from: ya */
    private void m70286ya() {
        try {
            this.f64585n.m69460O().observe(getViewLifecycleOwner(), new C17947o());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Aa */
    public void m70288Aa(NoteBook noteBook) {
        this.f64580i.m131421s();
        Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
        intent.putExtra("selNoteBook", noteBook);
        startActivityForResult(intent, 662);
    }

    /* renamed from: B4 */
    public void m70289B4(Note note) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24862G(C8207R.string.comment_cancle, null).m24867L(C25727R.string.common_delete, new DialogInterfaceOnClickListenerC17945m(note)).show();
    }

    @Override // com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem.InterfaceC18860d
    /* renamed from: B6 */
    public void mo70290B6(Note note) {
        this.f64580i.m131421s();
    }

    /* renamed from: Ha */
    public void m70294Ha() {
        if (this.f64585n.m69480b0()) {
            m70323sa(true);
        } else {
            m70326ua(true);
        }
    }

    /* renamed from: Ja */
    public final void m70296Ja(NoteBook noteBook) {
        try {
            this.f64585n.m69504t0(noteBook).observe(getViewLifecycleOwner(), new C17941i(noteBook));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ka */
    public void m70297Ka(String puid) {
        this.f64585n.m69510w0(puid, this.f64567A.size());
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem.InterfaceC18815f
    /* renamed from: M3 */
    public void mo70298M3(NoteBook noteBook) {
        this.f64580i.m131421s();
        m70276s3(noteBook);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: M6 */
    public void mo54327M6(CooperateNoteReply reply) {
        if (reply == null) {
            return;
        }
        m70235La("commonReply", reply.getId(), "");
    }

    @Override // com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem.InterfaceC18860d
    /* renamed from: P8 */
    public void mo70300P8(Note note, int position) {
        this.f64580i.m131421s();
        double dM69438D = this.f64585n.m69438D(note, position);
        NoteBook noteBookM69468S = this.f64585n.m69468S(note);
        if (noteBookM69468S == null) {
            C6518a.m23606k(getContext(), "未获取到子单元,请稍后再试").m23623s();
        } else {
            m70308W9(noteBookM69468S, dM69438D, false);
        }
    }

    /* renamed from: Pa */
    public void m70301Pa(InterfaceC17957y onSearchDataListener) {
        this.f64591t = onSearchDataListener;
    }

    /* renamed from: Qa */
    public void m70302Qa(List<PraiseUser> praiseUsers) {
        HeJiInfoListViewModel heJiInfoListViewModel = this.f64585n;
        if (heJiInfoListViewModel == null) {
            return;
        }
        heJiInfoListViewModel.m69453K0(praiseUsers);
    }

    /* renamed from: R9 */
    public void m70303R9() {
        NoteBook noteBookM69448I = this.f64585n.m69448I();
        if (noteBookM69448I != null) {
            m70308W9(noteBookM69448I, this.f64585n.m69434B(noteBookM69448I), true);
        } else {
            C6518a.m23606k(getContext(), "未获取到子单元").m23623s();
        }
    }

    /* renamed from: Ra */
    public void m70304Ra(InterfaceC17958z updateRootUiListener) {
        this.f64572F = updateRootUiListener;
    }

    /* renamed from: S9 */
    public void m70305S9(PraiseUser praiseUser) {
        this.f64585n.m69491n(praiseUser);
    }

    /* renamed from: U9 */
    public void m70306U9() {
        Intent intent = new Intent();
        intent.putExtra("_note_data_holder_id", m70262ka().m31237g());
        getActivity().setResult(0, intent);
    }

    /* renamed from: Ua */
    public void m70307Ua(NoteInfo note) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_move_from_subject)).m24862G(C8207R.string.comment_cancle, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17944l(note)).show();
    }

    /* renamed from: X9 */
    public void m70309X9(NoteBook noteBook, double sort) {
        NoteBookEditActivity.m69962W4(this, null, noteBook, this.f64585n.m69456M(), sort, 636);
    }

    /* renamed from: Z9 */
    public final void m70311Z9(Note note) {
        try {
            this.f64585n.m69495p(note).observe(getViewLifecycleOwner(), new C17946n(note));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: aa */
    public final void m70312aa(NoteBook noteBook) {
        try {
            this.f64585n.m69515z(noteBook).observe(getViewLifecycleOwner(), new C17940h(noteBook));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ab */
    public void m70313ab() {
        int iM69474V = this.f64585n.m69474V();
        if (this.f64585n.m69456M() == null || iM69474V != 0) {
            if (iM69474V < 0) {
                return;
            }
            m31677k9(this.f64588q, iM69474V);
        } else {
            this.f64588q.setTextColor(Color.parseColor("#0099ff"));
            this.f64588q.setText(getString(C8207R.string.comment_done));
            this.f64588q.setClickable(true);
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        this.f64575I.mo31684f();
        m70325ta();
    }

    /* renamed from: ba */
    public void m70314ba(TopicReply reply, CooperateNoteReply cooperateNoteReply) {
        try {
            this.f64574H.destroyLoader(6);
            this.f64579h.setVisibility(0);
            String strM86943Y0 = cooperateNoteReply != null ? C21883s.m86943Y0(cooperateNoteReply.getUuid(), this.f64585n.m69456M().getCid(), "notebook") : C21883s.m86943Y0(reply.getUuid(), this.f64585n.m69456M().getCid(), "notebook");
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86943Y0);
            this.f64574H.initLoader(6, bundle, new C17955w(cooperateNoteReply));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: fa */
    public ArrayList<Parcelable> m70315fa() {
        HeJiInfoListViewModel heJiInfoListViewModel = this.f64585n;
        if (heJiInfoListViewModel != null) {
            return heJiInfoListViewModel.m69507v();
        }
        return null;
    }

    @Override // com.chaoxing.mobile.note.views.NoteHeJiPraiseViewHolder.InterfaceC18694c
    /* renamed from: g3 */
    public void mo70316g3() {
        HeJiInfoListViewModel heJiInfoListViewModel = this.f64585n;
        if (heJiInfoListViewModel == null) {
            return;
        }
        if (heJiInfoListViewModel.m69472U() == 2) {
            this.f64585n.m69455L0(1);
        } else {
            this.f64585n.m69455L0(2);
        }
        m70248Va();
        this.f64585n.m69498q0();
        for (CooperateNoteReply cooperateNoteReply : this.f64567A) {
            this.f64585n.m69464Q().add(cooperateNoteReply);
            List<CooperateNoteReply> second_data = cooperateNoteReply.getSecond_data();
            if (second_data != null && !second_data.isEmpty()) {
                this.f64585n.m69464Q().addAll(second_data);
            }
        }
        NoteHeJiInfoListAdapter noteHeJiInfoListAdapter = this.f64581j;
        if (noteHeJiInfoListAdapter != null) {
            noteHeJiInfoListAdapter.m70193J(this.f64585n.m69472U());
            this.f64581j.notifyDataSetChanged();
        }
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        if (this.f64585n.m69478Z()) {
            Intent intent = new Intent();
            intent.putExtras(getArguments());
            getActivity().setResult(12, intent);
        }
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && fragmentManager.getBackStackEntryCount() > 0) {
            return true;
        }
        m70306U9();
        return false;
    }

    /* renamed from: ja */
    public List<PraiseUser> m70317ja() {
        HeJiInfoListViewModel heJiInfoListViewModel = this.f64585n;
        if (heJiInfoListViewModel == null) {
            return null;
        }
        return heJiInfoListViewModel.m69470T();
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem.InterfaceC18815f
    /* renamed from: m6 */
    public void mo70319m6(NoteBook noteBook) {
        this.f64585n.m69501s(noteBook);
        this.f64581j.notifyDataSetChanged();
        m70284xa();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, final int resultCode, Intent data) {
        if (requestCode == 662 && resultCode == -1) {
            this.f64580i.m131421s();
            m70294Ha();
            return;
        }
        if (requestCode == 588) {
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            } else if (resultCode == 3) {
                if (this.f27009e || this.f64585n.m69456M() != null) {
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
                m70294Ha();
                return;
            }
        } else {
            if (requestCode == 679) {
                m70294Ha();
                return;
            }
            if (requestCode == 636) {
                if (resultCode == -1) {
                    m70294Ha();
                    return;
                }
            } else if (requestCode == 62226) {
                if (resultCode == -1) {
                    m70294Ha();
                    return;
                }
            } else if (requestCode == 65288) {
                if (resultCode == -1) {
                    m70294Ha();
                    return;
                }
            } else if (requestCode == 65289) {
                if (resultCode == -1) {
                    m70294Ha();
                    return;
                }
            } else if (requestCode == 65317) {
                if (resultCode == -1) {
                    if (data != null) {
                        ArrayList<Parcelable> arrayList = (ArrayList) C40307a.m163713g().mo63281a(data);
                        if (arrayList == null || arrayList.isEmpty()) {
                            return;
                        } else {
                            m70275ra(arrayList);
                        }
                    } else {
                        C6518a.m23606k(getContext(), "移入成功").m23618n(17, 0, 0).m23623s();
                        m70294Ha();
                    }
                } else if (resultCode == 1) {
                    C6518a.m23606k(getContext(), "移入失败").m23618n(17, 0, 0).m23623s();
                }
            }
        }
        m70228Ga();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUploadNoteEvent(C32603a0 event) {
        HeJiInfoListViewModel heJiInfoListViewModel = this.f64585n;
        if (heJiInfoListViewModel == null || heJiInfoListViewModel.m69483f0() || event == null) {
            return;
        }
        int iM132544b = event.m132544b();
        String strM132543a = event.m132543a();
        if (iM132544b != 1 || TextUtils.isEmpty(strM132543a) || C26119y.m106919e0(getContext())) {
            return;
        }
        this.f64585n.m69454L(strM132543a).observe(this, new C17935c());
    }

    /* renamed from: p3 */
    public void m70320p3(NoteBook noteBook) {
        new CustomerDialog(getActivity()).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.something_xuexitong_cancle), null).m24869N(getString(C8207R.string.something_xuexitong_delete), new DialogInterfaceOnClickListenerC17939g(noteBook)).show();
    }

    /* renamed from: sa */
    public final void m70323sa(boolean isOnlyRefreshNote) {
        try {
            this.f64585n.m69492n0(isOnlyRefreshNote).observe(getViewLifecycleOwner(), new C17954v(isOnlyRefreshNote));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem.InterfaceC18815f
    /* renamed from: t5 */
    public void mo70324t5(NoteBook noteBook) {
        this.f64580i.m131421s();
    }

    /* renamed from: ta */
    public final void m70325ta() {
        try {
            C18593k.m73115l(this.f64585n.m69456M().getCid(), "", this.f64595x, this.f64597z, 20, this.f64585n.m69472U(), 0, "notebook", 720, 0).observe(getViewLifecycleOwner(), new C17932a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ua */
    public void m70326ua(boolean isOnlyRefreshNote) {
        this.f64593v.setVisibility(8);
        if (this.f64585n.m69486i0() && TextUtils.isEmpty(this.f64585n.m69440E())) {
            InterfaceC17957y interfaceC17957y = this.f64591t;
            if (interfaceC17957y != null) {
                interfaceC17957y.m70348e(!this.f64585n.m69482d0());
                return;
            }
            return;
        }
        if (this.f64585n.m69483f0()) {
            return;
        }
        if (this.f64585n.m69482d0()) {
            this.f64579h.setVisibility(0);
        }
        if (!this.f64585n.m69484g0()) {
            m70323sa(isOnlyRefreshNote);
            return;
        }
        try {
            this.f64585n.m69490m0(isOnlyRefreshNote).observe(getViewLifecycleOwner(), new C17953u(isOnlyRefreshNote));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: va */
    public void m70327va() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("choiceModel", true);
        bundle.putBoolean("canSelectOperateNote", false);
        bundle.putBoolean("canSelectHeJiNote", false);
        bundle.putParcelable("hejiNoteBook", this.f64585n.m69456M());
        NoteBook noteBookM69432A = this.f64585n.m69432A();
        if (noteBookM69432A != null) {
            bundle.putParcelable("hejiChildNoteBook", noteBookM69432A);
        }
        bundle.putInt(C10883e.f36843a, C10883e.f36878r0);
        C8107h.m31050e(this, NoteListResultFragment.class, bundle, 65317);
    }

    /* renamed from: za */
    public void m70328za(NoteInfo note) {
        this.f64580i.m131421s();
        if (TextUtils.equals(note.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid())) {
            Intent intent = new Intent(getActivity(), (Class<?>) MoveFolderActivity.class);
            intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
            startActivityForResult(intent, 662);
            return;
        }
        LiveData<C32518b<TData<String>>> liveDataM69496p0 = this.f64585n.m69496p0(note);
        if (liveDataM69496p0 != null) {
            try {
                liveDataM69496p0.observe(getViewLifecycleOwner(), new C17942j(note));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m70252Ya() {
        m70284xa();
    }

    /* renamed from: pa */
    private void m70271pa() {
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
        this.f64585n.m69451J0(noteReplyOrder);
        this.f64585n.m69514y0(arguments.getBoolean("choiceModel"));
        this.f64585n.m69447H0(noteBook);
    }

    /* renamed from: qa */
    private void m70273qa() {
        m70267na();
        m70265ma();
        m70269oa();
    }

    /* renamed from: Ea */
    public void m70292Ea(String uId, String puid) {
        startActivity(C24702w.m101055b(getContext(), puid, uId));
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: F7 */
    public CooperateNoteReply mo54324F7(long parent_id) {
        return m70259ga(parent_id);
    }

    /* renamed from: Fa */
    public final void m70293Fa(CooperateNoteReply cooperateNoteReply) {
        String strM87015d;
        if (CommonUtils.isFastClick()) {
            return;
        }
        this.f64574H.destroyLoader(13);
        this.f64579h.setVisibility(0);
        if (cooperateNoteReply.getIsPraise() == 1) {
            strM87015d = C21883s.m86760L(cooperateNoteReply.getUuid(), this.f64585n.m69456M().getCid());
        } else {
            strM87015d = C21883s.m87015d(cooperateNoteReply.getUuid(), this.f64585n.m69456M().getCid());
        }
        Bundle bundle = new Bundle();
        bundle.putString("url", strM87015d);
        this.f64574H.initLoader(13, bundle, new C17933a0(cooperateNoteReply));
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem.InterfaceC18815f
    /* renamed from: J */
    public void mo70295J(NoteBook noteBook) {
        m70237Ma(noteBook);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: J7 */
    public void mo54325J7(CooperateNoteReply reply) {
        m70222Ca(reply);
    }

    @Override // com.chaoxing.mobile.note.widget.NoteBookHeJiInfoListItem.InterfaceC18815f
    /* renamed from: N0 */
    public void mo70299N0(NoteBook noteBook) {
        m70244Sa(noteBook);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: T4 */
    public void mo54330T4(CooperateNoteReply reply, int position) {
        m70224Da(reply, position);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: U6 */
    public void mo54331U6(CooperateNoteReply editReply, CooperateNoteReply parentReply, int position) {
        m70257da(editReply, parentReply, position);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        super.mo926V0(listener);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: W4 */
    public void mo54333W4(CooperateNoteReply reply) {
        m70293Fa(reply);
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
        bundle.putString("_note_data_holder_id", m70262ka().m31237g());
        C8107h.m31050e(this, NoteHeJiInfoListFragment.class, bundle, 588);
    }

    /* renamed from: W9 */
    public void m70308W9(NoteBook noteBook, double sort, boolean canChangeFolder) {
        if (!C16758f.m64957a(getContext(), false)) {
            return;
        }
        Intent intent = new Intent(getActivity(), (Class<?>) CreateNoteActivity.class);
        intent.putExtra(CommonHtmlEditorFragment.f25067A3, noteBook);
        intent.putExtra(CommonHtmlEditorFragment.f25159z3, this.f64585n.m69456M());
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        if (C18586d.m73064c(getContext())) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra("hejiSort", sort);
        intent.putExtra("canChangeFolder", canChangeFolder);
        startActivityForResult(intent, CreateNoteFragment.f63269f2);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: f3 */
    public void mo54336f3(CooperateNoteReply editReply, CooperateNoteReply parentReply) {
        m70255ca(editReply, parentReply);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment
    /* renamed from: j9 */
    public void mo31676j9(Button btnSubmit, int selCount) {
        super.mo31676j9(btnSubmit, selCount);
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: l */
    public void mo54339l(String userId, String puid) {
        m70318la();
        m70292Ea(userId, puid);
    }

    /* renamed from: la */
    public void m70318la() {
        C8162a.m31301a(getActivity().getCurrentFocus());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f64574H = getLoaderManager();
        this.f64568B = new C16694s1(getContext(), this.f64569C);
        m70271pa();
        m70273qa();
        m70286ya();
        m70247V9();
        m70326ua(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        EventBus.getDefault().register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f64586o) {
            m70250Xa();
        } else if (v11 == this.f64593v) {
            m70291Ba();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f64585n = (HeJiInfoListViewModel) new ViewModelProvider(this).get(HeJiInfoListViewModel.class);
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
        EventBus.getDefault().unregister(this);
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

    @Override // com.chaoxing.mobile.note.widget.HeJiListAddNoteView.InterfaceC18783a
    /* renamed from: q1 */
    public void mo70321q1() {
        m70303R9();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        m70249Wa();
    }

    /* renamed from: Ma */
    private void m70237Ma(NoteBook selNoteBook) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: F */
    public void mo54323F(PopupWindow popupWindow) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: K3 */
    public void mo54326K3(CooperateNoteReply reply) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: O2 */
    public void mo54328O2(CooperateNoteReply reply) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: f4 */
    public void mo54337f4(CooperateNoteReply reply) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: f7 */
    public void mo54338f7(CooperateNoteReply reply) {
    }

    @Override // com.chaoxing.mobile.note.widget.NoteHeJiInfoListItem.InterfaceC18860d
    /* renamed from: q3 */
    public void mo70322q3(Note note) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: w6 */
    public void mo54342w6(CooperateNoteReply reply) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: x6 */
    public void mo54343x6(CooperateNoteReply reply) {
    }

    /* renamed from: Ga */
    private void m70228Ga() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m70231Ia() {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: r */
    public void mo54341r() {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: C5 */
    public void mo54322C5(CooperateNoteReply editReply, long parentId) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: V8 */
    public void mo54332V8(CooperateNoteReply reply, int postion) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: d8 */
    public void mo54335d8(int position, CooperateNoteReply item, boolean isSelect) {
    }

    @Override // com.chaoxing.mobile.group.InterfaceC14132d
    /* renamed from: o8 */
    public void mo54340o8(CooperateNoteReply editReply, long parentId, int position) {
    }
}
