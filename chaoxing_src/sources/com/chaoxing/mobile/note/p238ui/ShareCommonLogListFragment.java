package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.C17327c;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.CommonLog;
import com.chaoxing.mobile.note.CommonLogList;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.note.widget.CommomLogListTitleBar;
import com.chaoxing.mobile.note.widget.FloatListRelativeLayout;
import com.chaoxing.mobile.note.widget.FloatListView;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoader;
import com.fanzhou.loader.DataListLoaderNew;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.PullToRefreshAndLoadListView;
import com.fanzhou.widget.PullToRefreshListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.AnalyticsConfig;
import dk.C32625w;
import dk.C32626x;
import hk.C33668q;
import ie.C33960f;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import l30.C37317b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p548ek.C32825f;
import p578fh.C33064b;
import p816oj.C38152b;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareCommonLogListFragment extends BaseFragment implements View.OnClickListener, CommomLogListTitleBar.InterfaceC18741c, C16970h.a, InterfaceC0165e {

    /* renamed from: C0 */
    public static final int f65207C0 = 1009;

    /* renamed from: P0 */
    public static final int f65208P0 = 65320;

    /* renamed from: V0 */
    public static final int f65209V0 = 662;

    /* renamed from: W0 */
    public static final int f65210W0 = 20;

    /* renamed from: X0 */
    public static final int f65211X0 = 66;

    /* renamed from: Y */
    public static final int f65212Y = 3;

    /* renamed from: Y0 */
    public static final int f65213Y0 = 77;

    /* renamed from: Z */
    public static final int f65214Z = 62228;

    /* renamed from: Z0 */
    public static final int f65215Z0 = 65059;

    /* renamed from: a0 */
    public static final int f65216a0 = 1085;

    /* renamed from: a1 */
    public static final int f65217a1 = 18;

    /* renamed from: b0 */
    public static final int f65218b0 = 1004;

    /* renamed from: b1 */
    public static final int f65219b1 = 33;

    /* renamed from: c0 */
    public static final int f65220c0 = 1008;

    /* renamed from: c1 */
    public static final int f65221c1 = 34;

    /* renamed from: d1 */
    public static final String f65222d1 = "sp_new_dynamic_note_book";

    /* renamed from: e1 */
    public static final String f65223e1 = "sp_new_dynamic_type";

    /* renamed from: A */
    public View f65224A;

    /* renamed from: B */
    public View f65225B;

    /* renamed from: C */
    public int f65226C;

    /* renamed from: D */
    public C24207u f65227D;

    /* renamed from: E */
    public C2994b f65228E;

    /* renamed from: F */
    public FloatListRelativeLayout f65229F;

    /* renamed from: G */
    public Activity f65230G;

    /* renamed from: I */
    public CommonLogList f65232I;

    /* renamed from: J */
    public boolean f65233J;

    /* renamed from: K */
    public int f65234K;

    /* renamed from: L */
    public View f65235L;

    /* renamed from: M */
    public SearchBar f65236M;

    /* renamed from: N */
    public String f65237N;

    /* renamed from: O */
    public View f65238O;

    /* renamed from: P */
    public InterfaceC0162b f65239P;

    /* renamed from: R */
    public Date f65241R;

    /* renamed from: S */
    public Date f65242S;

    /* renamed from: T */
    public ImageView f65243T;

    /* renamed from: V */
    public ImageView f65245V;

    /* renamed from: e */
    public List<Parcelable> f65248e;

    /* renamed from: f */
    public FloatListView f65249f;

    /* renamed from: g */
    public View f65250g;

    /* renamed from: h */
    public View f65251h;

    /* renamed from: i */
    public Button f65252i;

    /* renamed from: j */
    public Button f65253j;

    /* renamed from: k */
    public Button f65254k;

    /* renamed from: l */
    public TextView f65255l;

    /* renamed from: m */
    public ImageView f65256m;

    /* renamed from: n */
    public LoaderManager f65257n;

    /* renamed from: o */
    public C18538m1 f65258o;

    /* renamed from: p */
    public TextView f65259p;

    /* renamed from: q */
    public C17334f f65260q;

    /* renamed from: r */
    public int f65261r;

    /* renamed from: s */
    public CommomLogListTitleBar f65262s;

    /* renamed from: t */
    public C17337i f65263t;

    /* renamed from: y */
    public String f65268y;

    /* renamed from: u */
    public int f65264u = 1;

    /* renamed from: v */
    public int f65265v = 0;

    /* renamed from: w */
    public Handler f65266w = new Handler();

    /* renamed from: x */
    public String f65267x = "shareDynamicFriendGroup";

    /* renamed from: z */
    public long f65269z = 0;

    /* renamed from: H */
    public boolean f65231H = true;

    /* renamed from: Q */
    public boolean f65240Q = false;

    /* renamed from: U */
    public boolean f65244U = false;

    /* renamed from: W */
    public String f65246W = "";

    /* renamed from: X */
    public C17327c f65247X = new C18134l();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$a */
    public class DialogInterfaceOnClickListenerC18123a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65270a;

        public DialogInterfaceOnClickListenerC18123a(final NoteInfo val$dynamicDataInfo) {
            this.f65270a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareCommonLogListFragment.this.m71024da(this.f65270a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$b */
    public class C18124b implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f65272a;

        public C18124b(final Note val$note) {
            this.f65272a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            C17373o.m67576n(ShareCommonLogListFragment.this.f65230G).m67579j(this.f65272a.getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$c */
    public class ViewOnClickListenerC18125c implements View.OnClickListener {
        public ViewOnClickListenerC18125c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommonLogListFragment.this.m71003Ea();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$d */
    public class C18126d implements PullToRefreshListView.InterfaceC26152c {
        public C18126d() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            ShareCommonLogListFragment.this.m71045ua();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$e */
    public class C18127e implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C18127e() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(ShareCommonLogListFragment.this.f65230G)) {
                return;
            }
            ShareCommonLogListFragment.this.m71061ka();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$f */
    public class C18128f implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem + visibleItemCount <= ShareCommonLogListFragment.this.f65265v || totalItemCount <= 0 || ShareCommonLogListFragment.this.f65265v <= 0) {
                ShareCommonLogListFragment.this.f65256m.setVisibility(8);
            } else {
                ShareCommonLogListFragment.this.f65256m.setVisibility(0);
            }
        }

        public C18128f() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$g */
    public class ViewOnClickListenerC18129g implements View.OnClickListener {
        public ViewOnClickListenerC18129g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommonLogListFragment.this.m71003Ea();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$h */
    public class RunnableC18130h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC18130h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShareCommonLogListFragment.this.f65249f.smoothScrollToPosition(0);
            ShareCommonLogListFragment.this.m71045ua();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$i */
    public class C18131i implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65279a;

        public C18131i(final NoteInfo val$noteInfo) {
            this.f65279a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f65279a, NotifyFrom.TOPICBODY);
            }
            this.f65279a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f65279a.isPraiseing(), NotifyFrom.TOPICBODY, this.f65279a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$j */
    public class C18132j implements Observer<NoteBook> {
        public C18132j() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable NoteBook noteBook) {
            if (C26119y.m106919e0(ShareCommonLogListFragment.this.f65230G)) {
                return;
            }
            ShareCommonLogListFragment.this.m71057ca(noteBook);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$k */
    public class ViewOnClickListenerC18133k implements View.OnClickListener {
        public ViewOnClickListenerC18133k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommonLogListFragment.this.f65262s.m74036e();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$l */
    public class C18134l extends C17327c {
        public C18134l() {
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: b */
        public void mo67057b(NoteInfo dynamicDataInfo) {
            ShareCommonLogListFragment.this.m71054V9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: c */
        public void mo67058c(NoteInfo dynamicDataInfo) {
            ShareCommonLogListFragment.this.m71055W9(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: e */
        public void mo67060e(NoteInfo dynamicDataInfo) {
            ShareCommonLogListFragment.this.m71021Z9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: f */
        public void mo67061f(NoteInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ShareCommonLogListFragment.this.m71056Y9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: g */
        public void mo67062g(String notebookCid, String notebookName) {
            ShareCommonLogListFragment.this.m71022aa(notebookCid, notebookName);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: k */
        public void mo67066k(NoteInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ShareCommonLogListFragment.this.m71023ba(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: l */
        public void mo67067l(NoteInfo mNoteInfo) {
            ShareCommonLogListFragment.this.m71064na(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: m */
        public void mo67068m(NoteInfo dynamicDataInfo) {
            ShareCommonLogListFragment.this.m71034oa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: u */
        public void mo67076u(NoteInfo mNoteInfo, View v11) {
            ShareCommonLogListFragment.this.m71036pa(mNoteInfo, v11);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: v */
        public void mo67077v(NoteInfo dynamicDataInfo) {
            ShareCommonLogListFragment.this.m71053za(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: w */
        public void mo67078w(NoteInfo noteInfo) {
            ShareCommonLogListFragment.this.m71043ta(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: t */
        public void mo67075t(NoteInfo mNoteInfo) {
            String notebookCid = mNoteInfo.getNotebookCid();
            if (C26117w.m106867s(notebookCid)) {
                ShareCommonLogListFragment.this.m71040ra();
            } else {
                NoteListResultFragment.m70744Xa(ShareCommonLogListFragment.this.f65230G, notebookCid);
            }
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: d */
        public void mo67059d(NoteInfo mNoteInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$m */
    public class C18135m implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65284a;

        public C18135m(final NoteInfo val$noteInfo) {
            this.f65284a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                ShareCommonLogListFragment.this.m70995Aa(this.f65284a);
            } else {
                C6518a.m23606k(ShareCommonLogListFragment.this.f65230G, "笔记未同步，请同步后再转发").m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$n */
    public class DialogInterfaceOnClickListenerC18136n implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65286a;

        public DialogInterfaceOnClickListenerC18136n(final NoteInfo val$mNote) {
            this.f65286a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareCommonLogListFragment.this.m70997Ba(this.f65286a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$o */
    public class ViewOnClickListenerC18137o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65288a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f65289b;

        public ViewOnClickListenerC18137o(final NoteInfo val$mNoteInfo, final PopupWindow val$popupWindow) {
            this.f65288a = val$mNoteInfo;
            this.f65289b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareCommonLogListFragment.this.m71063ma(this.f65288a);
            this.f65289b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$p */
    public class ViewOnClickListenerC18138p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65291a;

        public ViewOnClickListenerC18138p(final PopupWindow val$popupWindow) {
            this.f65291a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f65291a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$q */
    public class ViewOnClickListenerC18139q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65293a;

        public ViewOnClickListenerC18139q(final PopupWindow val$popupWindow) {
            this.f65293a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f65293a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$r */
    public class C18140r implements AdapterView.OnItemClickListener {
        public C18140r() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (!CommonUtils.isFastClick(1000L) && !C26119y.m106919e0(ShareCommonLogListFragment.this.f65230G)) {
                Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
                if (parcelable == null) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (parcelable instanceof NoteInfo) {
                    ShareCommonLogListFragment.this.m71001Da((NoteInfo) parcelable, 1);
                }
                if (!C26117w.m106867s(ShareCommonLogListFragment.this.f65237N)) {
                    EventBus.getDefault().post(new C33064b(ShareCommonLogListFragment.this.f65230G));
                }
                if (ShareCommonLogListFragment.this.f65239P != null) {
                    ShareCommonLogListFragment.this.f65239P.mo914w8();
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$s */
    public class C18141s implements AdapterView.OnItemLongClickListener {
        public C18141s() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(ShareCommonLogListFragment.this.f65230G)) {
                return false;
            }
            Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
            if (parcelable == null || !(parcelable instanceof NoteInfo)) {
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$t */
    public class C18142t implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f65297a;

        public C18142t(ContactPersonInfo personInfo) {
            this.f65297a = personInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            ShareCommonLogListFragment.this.f65257n.destroyLoader(33);
            ShareCommonLogListFragment.this.f65250g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(ShareCommonLogListFragment.this.f65230G, errorMsg).m23623s();
                return;
            }
            if (this.f65297a.getTopsign() == 1) {
                ShareCommonLogListFragment.this.f65227D.m98845z(this.f65297a.getUid());
            } else {
                ShareCommonLogListFragment.this.f65227D.m98775D0(this.f65297a.getUid());
            }
            ShareCommonLogListFragment.this.f65258o.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 33) {
                return new MsgLoader(ShareCommonLogListFragment.this.f65230G, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$u */
    public final class C18143u implements LoaderManager.LoaderCallbacks<TDataList<String>> {

        /* renamed from: a */
        public String f65299a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$u$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, C18143u.this.f65299a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!ShareCommonLogListFragment.this.f65249f.m107071v() && !ShareCommonLogListFragment.this.f65249f.m107070u()) {
                    ShareCommonLogListFragment.this.f65249f.m107074y();
                } else {
                    ShareCommonLogListFragment.this.f65249f.m107075z(true, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$u$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TDataList val$data;

            public b(final TDataList val$data) {
                this.val$data = val$data;
            }

            @Override // java.lang.Runnable
            public void run() {
                String errorMsg;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, C18143u.this.f65299a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ShareCommonLogListFragment.this.f65250g.setVisibility(8);
                if (ShareCommonLogListFragment.this.f65258o != null && ShareCommonLogListFragment.this.f65258o.getCount() == 0) {
                    ShareCommonLogListFragment.this.f65251h.setVisibility(0);
                }
                TDataList tDataList = this.val$data;
                if (tDataList != null && !C26117w.m106867s(tDataList.getErrorMsg())) {
                    errorMsg = this.val$data.getErrorMsg();
                } else {
                    errorMsg = "";
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                if (ShareCommonLogListFragment.this.f65248e.isEmpty()) {
                    C6518a.m23606k(ShareCommonLogListFragment.this.f65230G, errorMsg).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$u$c */
        public class c implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, C18143u.this.f65299a)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!ShareCommonLogListFragment.this.f65249f.m107071v() && !ShareCommonLogListFragment.this.f65249f.m107070u()) {
                    ShareCommonLogListFragment.this.f65249f.m107074y();
                } else {
                    ShareCommonLogListFragment.this.f65249f.m107075z(true, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18143u(String requestUuid) {
            this.f65299a = requestUuid;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataList<String>> loader, final TDataList<String> data) {
            String str = this.f65299a;
            if (C26117w.m106852d(str, str)) {
                ShareCommonLogListFragment.this.f65257n.destroyLoader(77);
                ShareCommonLogListFragment.this.f65249f.m107125i();
                ShareCommonLogListFragment.this.f65259p.setVisibility(8);
                ShareCommonLogListFragment.this.f65245V.setVisibility(8);
                ShareCommonLogListFragment.this.f65251h.setVisibility(8);
                if (data == null || data.getResult() != 1) {
                    ShareCommonLogListFragment.this.f65231H = true;
                    ShareCommonLogListFragment.this.f65266w.postDelayed(new b(data), 1000L);
                    ShareCommonLogListFragment.this.f65266w.post(new c());
                    return;
                }
                List<String> list = data.getData().getList();
                if (list != null && !list.isEmpty()) {
                    if (C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, this.f65299a)) {
                        ShareCommonLogListFragment.this.m71062la(list, list.size() >= 20, this.f65299a);
                        return;
                    }
                    return;
                }
                ShareCommonLogListFragment.this.f65250g.setVisibility(8);
                if (ShareCommonLogListFragment.this.f65244U) {
                    ShareCommonLogListFragment.this.f65245V.setVisibility(0);
                } else {
                    ShareCommonLogListFragment.this.f65259p.setVisibility(0);
                    if (C26117w.m106867s(data.getMsg())) {
                        ShareCommonLogListFragment.this.f65259p.setText(C8207R.string.has_no_data);
                    } else {
                        ShareCommonLogListFragment.this.m71050xa(data.getMsg());
                    }
                }
                ShareCommonLogListFragment.this.f65258o.notifyDataSetChanged();
                ShareCommonLogListFragment.this.f65249f.setHasMoreData(false);
                ShareCommonLogListFragment.this.f65231H = true;
                ShareCommonLogListFragment.this.f65266w.post(new a());
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataList<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 77) {
                return new DataListLoader(ShareCommonLogListFragment.this.f65230G, args, String.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataList<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$v */
    public final class C18144v implements LoaderManager.LoaderCallbacks<TDataListNew<NoteInfo>> {

        /* renamed from: a */
        public boolean f65301a;

        /* renamed from: b */
        public String f65302b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$v$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ TDataListNew val$data;

            public a(final TDataListNew val$data) {
                this.val$data = val$data;
            }

            @Override // java.lang.Runnable
            public void run() {
                String errorMsg;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, C18144v.this.f65302b)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ShareCommonLogListFragment.this.f65250g.setVisibility(8);
                if (ShareCommonLogListFragment.this.f65258o != null && ShareCommonLogListFragment.this.f65258o.getCount() == 0) {
                    ShareCommonLogListFragment.this.f65251h.setVisibility(0);
                }
                TDataListNew tDataListNew = this.val$data;
                if (tDataListNew != null && !C26117w.m106867s(tDataListNew.getErrorMsg())) {
                    errorMsg = this.val$data.getErrorMsg();
                } else {
                    errorMsg = "";
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败";
                }
                if (ShareCommonLogListFragment.this.f65248e.isEmpty()) {
                    C6518a.m23606k(ShareCommonLogListFragment.this.f65230G, errorMsg).m23623s();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$v$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, C18144v.this.f65302b)) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (!ShareCommonLogListFragment.this.f65249f.m107071v() && !ShareCommonLogListFragment.this.f65249f.m107070u()) {
                    ShareCommonLogListFragment.this.f65249f.m107074y();
                } else {
                    ShareCommonLogListFragment.this.f65249f.m107075z(true, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18144v(boolean hasMoreData, String requestUuid) {
            this.f65301a = hasMoreData;
            this.f65302b = requestUuid;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataListNew<NoteInfo>> loader, final TDataListNew<NoteInfo> data) {
            if (C26117w.m106852d(ShareCommonLogListFragment.this.f65246W, this.f65302b)) {
                ShareCommonLogListFragment.this.f65257n.destroyLoader(66);
                ShareCommonLogListFragment.this.f65249f.m107125i();
                ShareCommonLogListFragment.this.f65259p.setVisibility(8);
                ShareCommonLogListFragment.this.f65245V.setVisibility(8);
                ShareCommonLogListFragment.this.f65251h.setVisibility(8);
                ShareCommonLogListFragment.this.f65231H = true;
                if (data == null || data.getResult() != 1) {
                    ShareCommonLogListFragment.this.f65266w.postDelayed(new a(data), 1000L);
                } else {
                    ShareCommonLogListFragment.this.f65250g.setVisibility(8);
                    ShareCommonLogListFragment shareCommonLogListFragment = ShareCommonLogListFragment.this;
                    if (shareCommonLogListFragment.f65264u == 1) {
                        shareCommonLogListFragment.f65248e.clear();
                    }
                    if (ShareCommonLogListFragment.this.f65248e.isEmpty()) {
                        ShareCommonLogListFragment.this.f65258o.m72798d(ShareCommonLogListFragment.this.f65248e);
                    }
                    List<NoteInfo> data2 = data.getData();
                    if (data2 != null && !data2.isEmpty()) {
                        ShareCommonLogListFragment.this.f65248e.addAll(data2);
                    }
                    ShareCommonLogListFragment shareCommonLogListFragment2 = ShareCommonLogListFragment.this;
                    if (shareCommonLogListFragment2.f65264u == 3) {
                        shareCommonLogListFragment2.f65265v = shareCommonLogListFragment2.f65248e.size();
                    }
                    ShareCommonLogListFragment.this.f65258o.notifyDataSetChanged();
                    if (ShareCommonLogListFragment.this.f65248e.isEmpty()) {
                        if (ShareCommonLogListFragment.this.f65244U) {
                            ShareCommonLogListFragment.this.f65245V.setVisibility(0);
                        } else {
                            ShareCommonLogListFragment.this.f65259p.setVisibility(0);
                            if (C26117w.m106867s(data.getMsg())) {
                                ShareCommonLogListFragment.this.f65259p.setText(C8207R.string.has_no_data);
                            } else {
                                ShareCommonLogListFragment.this.m71050xa(data.getMsg());
                            }
                        }
                    }
                    if (ShareCommonLogListFragment.this.f65248e.isEmpty() || !ShareCommonLogListFragment.this.f65240Q) {
                        ShareCommonLogListFragment.this.f65238O.setVisibility(8);
                    } else {
                        ShareCommonLogListFragment.this.f65238O.setVisibility(0);
                    }
                    if (this.f65301a) {
                        ShareCommonLogListFragment shareCommonLogListFragment3 = ShareCommonLogListFragment.this;
                        shareCommonLogListFragment3.f65264u++;
                        shareCommonLogListFragment3.f65249f.setHasMoreData(true);
                    } else {
                        ShareCommonLogListFragment.this.f65249f.setHasMoreData(false);
                    }
                }
                ShareCommonLogListFragment.this.f65266w.post(new b());
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataListNew<NoteInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 66) {
                return new DataListLoaderNew(ShareCommonLogListFragment.this.f65230G, args, NoteInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataListNew<NoteInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareCommonLogListFragment$w */
    public final class C18145w implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {
        public C18145w() {
        }

        public /* synthetic */ C18145w(ShareCommonLogListFragment shareCommonLogListFragment, ViewOnClickListenerC18133k viewOnClickListenerC18133k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            ShareCommonLogListFragment.this.f65257n.destroyLoader(18);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            for (Parcelable parcelable : ShareCommonLogListFragment.this.f65248e) {
                if (parcelable instanceof NoteInfo) {
                    NoteInfo noteInfo = (NoteInfo) parcelable;
                    if (C26117w.m106852d(noteInfo.getCid(), msg.getNote().getCid())) {
                        noteInfo.setTitle(msg.getNote().getTitle());
                        noteInfo.setContent(msg.getNote().getContent());
                        noteInfo.setImgs(msg.getNote().getImgs());
                        noteInfo.setImgs_size(msg.getNote().getImgs_size());
                        noteInfo.setAttachment(msg.getNote().getAttachment());
                        if (ShareCommonLogListFragment.this.f65258o != null) {
                            ShareCommonLogListFragment.this.f65258o.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 18) {
                return new MsgLoader(ShareCommonLogListFragment.this.f65230G, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public void m70995Aa(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m70997Ba(mNote);
        } else {
            m70999Ca(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m70997Ba(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f65230G, mNote));
        C13449m.m51823M(this.f65230G, sourceData);
    }

    /* renamed from: Ca */
    private void m70999Ca(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f65230G);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18136n(mNote));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ea */
    public void m71003Ea() {
        FloatListView floatListView = this.f65249f;
        if (floatListView != null) {
            int firstVisiblePosition = floatListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f65249f.getLastVisiblePosition();
            if (firstVisiblePosition != 0 && lastVisiblePosition > 10) {
                this.f65249f.setSelection(10);
            }
            this.f65249f.postDelayed(new RunnableC18130h(), 20L);
            this.f65256m.setVisibility(8);
        }
    }

    /* renamed from: X9 */
    private void m71020X9() {
        this.f65224A.setBackgroundResource(C16970h.m65785g(this.f65230G, C8207R.color.background));
        this.f65249f.setBackgroundResource(C16970h.m65785g(this.f65230G, C8207R.color.background));
        this.f65255l.setTextColor(C16970h.m65782d(this.f65230G, C8207R.color.CommentTextColor));
        this.f65262s.f68255c.setTextColor(C16970h.m65782d(this.f65230G, C8207R.color.CommentTextColor));
        this.f65236M.m87451a(C16970h.m65784f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public void m71022aa(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f65230G, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ba */
    public void m71023ba(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        m71001Da(noteInfo, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: da */
    public void m71024da(Note note) {
        Iterator<Parcelable> it = this.f65248e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) next;
                if (C26117w.m106852d(note.getCid(), noteInfo.getCid())) {
                    this.f65248e.remove(noteInfo);
                    break;
                }
            }
        }
        this.f65258o.notifyDataSetChanged();
        EventBus.getDefault().post(new C32625w(note));
        C32825f.m133578j().m133603v(note, getContext().getApplicationContext()).observe(this, new C18124b(note));
    }

    /* renamed from: ga */
    private void m71025ga() {
        C18599q.m73206J(this.f65232I.getType(), this.f65230G, new C18132j());
    }

    /* renamed from: ha */
    private void m71026ha(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f65257n.destroyLoader(18);
        String strM86909V8 = C21883s.m86909V8(this.f65230G, mNote.getCid(), 1, 200);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86909V8);
        this.f65257n.initLoader(18, bundle, new C18145w(this, null));
    }

    /* renamed from: ja */
    private void m71028ja(View view) {
        CommonLogList commonLogList;
        this.f65238O = this.f65235L.findViewById(C8207R.id.rlcontainer);
        ImageView imageView = (ImageView) this.f65235L.findViewById(C8207R.id.iv_calander);
        this.f65243T = imageView;
        imageView.setOnClickListener(this);
        SearchBar searchBar = (SearchBar) this.f65235L.findViewById(C8207R.id.searchBar);
        this.f65236M = searchBar;
        searchBar.m87451a(C16970h.m65784f());
        CommomLogListTitleBar commomLogListTitleBar = (CommomLogListTitleBar) view.findViewById(C8207R.id.viewTitleBar);
        this.f65262s = commomLogListTitleBar;
        if (!this.f65244U && (commonLogList = this.f65232I) != null) {
            commomLogListTitleBar.setGroupList(commonLogList.getGroupList());
            this.f65262s.setSelCommonLog(this.f65232I.getGroupList().get(0));
        }
        this.f65262s.setOnClickListener(new ViewOnClickListenerC18125c());
        this.f65229F = (FloatListRelativeLayout) view.findViewById(C8207R.id.vgFloat);
        FloatListView floatListView = (FloatListView) view.findViewById(C8207R.id.listView);
        this.f65249f = floatListView;
        floatListView.setFooterBackground(-657672);
        this.f65249f.setFooterPaddingBottom((int) C6514d.m23592a(this.f65230G, 8.0f));
        this.f65250g = view.findViewById(C8207R.id.viewLoading);
        this.f65251h = view.findViewById(C8207R.id.viewReload);
        View viewFindViewById = view.findViewById(C8207R.id.viewReload2);
        this.f65225B = viewFindViewById;
        viewFindViewById.setClickable(false);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f65259p = textView;
        textView.setText("亲，小伙伴还没有共享笔记哦");
        this.f65245V = (ImageView) view.findViewById(C8207R.id.ivNoNote);
        this.f65251h.setOnClickListener(this);
        this.f65249f.mo107119c();
        this.f65249f.setOnRefreshListener(new C18126d());
        if (this.f65239P == null && !this.f65244U) {
            this.f65249f.addHeaderView(this.f65235L);
            this.f65240Q = true;
        }
        this.f65236M.setOnClickListener(this);
        this.f65249f.setLoadNextPageListener(new C18127e());
        this.f65249f.setOnScrollListener(new C18128f());
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f65252i = button;
        button.setOnClickListener(this);
        this.f65252i.setText("");
        this.f65252i.setVisibility(0);
        this.f65252i.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.navigation_img_back, 0, 0, 0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f65253j = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f65254k = button3;
        button3.setOnClickListener(this);
        this.f65255l = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f65256m = (ImageView) view.findViewById(C8207R.id.ivBackTop);
        this.f65224A = view.findViewById(C8207R.id.container);
        this.f65256m.setOnClickListener(new ViewOnClickListenerC18129g());
        C16970h.m65788k(this);
        m71020X9();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m71034oa(final NoteInfo dynamicDataInfo) {
        new CustomerDialog(this.f65230G).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC18123a(dynamicDataInfo)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pa */
    public void m71036pa(final NoteInfo mNoteInfo, View v11) {
        View viewInflate = LayoutInflater.from(this.f65230G).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAddAttention);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvShield);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        viewInflate.findViewById(C8207R.id.llReport);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.llShield);
        textView.setVisibility(8);
        mNoteInfo.getType();
        textView2.setText("不显示Ta的动态");
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC18137o(mNoteInfo, popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC18138p(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC18139q(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: qa */
    private void m71038qa(NoteInfo noteInfo, int openType) {
        LastReply lastReply;
        NoteInfo noteInfo2;
        if (openType == 1) {
            Intent intent = new Intent(this.f65230G, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent.putExtra(C10883e.f36843a, C10883e.f36846b0);
            intent.putExtra("createrId", noteInfo.getCreaterId());
            intent.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent.putExtra("notebookCid", noteInfo.getNotebookCid());
            if (TextUtils.isEmpty(noteInfo.getNotebookName())) {
                noteInfo2 = noteInfo;
                noteInfo2.setNotebookName(getString(C8207R.string.comment_root_folder));
            } else {
                noteInfo2 = noteInfo;
            }
            intent.putExtra("proIdStr", this.f65232I.getProIdStr());
            intent.putExtra("noteSyncUrl", this.f65232I.getNoteSyncMethod());
            intent.putExtra("showNoteDetail", true);
            intent.putExtra("canClickTitle", true);
            intent.putExtra("notebookName", noteInfo2.getNotebookName());
            startActivityForResult(intent, 1009);
            return;
        }
        if (openType == 2) {
            Intent intent2 = new Intent(this.f65230G, (Class<?>) ShowNoteActivity.class);
            intent2.putExtra("noteId", noteInfo.getCid());
            intent2.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent2.putExtra(C10883e.f36843a, C10883e.f36846b0);
            intent2.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent2.putExtra("createrId", noteInfo.getCreaterId());
            intent2.putExtra("notebookCid", noteInfo.getNotebookCid());
            intent2.putExtra("notebookName", noteInfo.getNotebookName());
            intent2.putExtra("canClickTitle", true);
            intent2.putExtra("proIdStr", this.f65232I.getProIdStr());
            intent2.putExtra("noteSyncUrl", this.f65232I.getNoteSyncMethod());
            intent2.putExtra("showNoteDetail", true);
            intent2.putExtra("isScrollToReply", true);
            startActivityForResult(intent2, 1009);
            return;
        }
        if (openType != 3 || (lastReply = noteInfo.getLastReply()) == null) {
            return;
        }
        Intent intent3 = new Intent(this.f65230G, (Class<?>) ShowNoteActivity.class);
        intent3.putExtra("noteId", noteInfo.getCid());
        intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
        intent3.putExtra("from", C10883e.f36823G);
        intent3.putExtra(C33668q.f128739i, lastReply.getReplyId());
        intent3.putExtra(C10883e.f36843a, C10883e.f36846b0);
        intent3.putExtra("showNoteDetail", true);
        intent3.putExtra("canClickTitle", true);
        intent3.putExtra("proIdStr", this.f65232I.getProIdStr());
        intent3.putExtra("createrPuId", noteInfo.getCreaterPuid());
        intent3.putExtra("createrId", noteInfo.getCreaterId());
        intent3.putExtra("notebookCid", noteInfo.getNotebookCid());
        intent3.putExtra("notebookName", noteInfo.getNotebookName());
        intent3.putExtra("noteSyncUrl", this.f65232I.getNoteSyncMethod());
        startActivityForResult(intent3, 1009);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m71040ra() {
        C8107h.m31050e(this, NoteListResultFragment.class, new Bundle(), 1085);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m71045ua() {
        this.f65248e = new ArrayList();
        this.f65264u = 1;
        this.f65265v = 0;
        this.f65231H = true;
        m71061ka();
    }

    /* renamed from: wa */
    private void m71048wa() {
        this.f65249f.setOnItemClickListener(new C18140r());
        this.f65249f.setOnItemLongClickListener(new C18141s());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m71053za(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), noteInfo.getCid()).observe(this, new C18135m(noteInfo));
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f65237N = keyword;
        this.f65248e.clear();
        this.f65258o.notifyDataSetChanged();
        this.f65249f.setHasMoreData(true);
        this.f65249f.m107074y();
        this.f65264u = 1;
        this.f65265v = 0;
        m71061ka();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f65239P = listener;
    }

    /* renamed from: W9 */
    public void m71055W9(NoteInfo noteInfo, boolean add) {
        if (noteInfo == null) {
            return;
        }
        String createrPuid = noteInfo.getCreaterPuid();
        if (C26117w.m106867s(createrPuid)) {
            return;
        }
        ValidateFriendActivity.m100023s5(this.f65230G, 65059, createrPuid, !add);
    }

    /* renamed from: Y9 */
    public void m71056Y9(NoteInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m71001Da(dynamicDataInfo, 3);
    }

    /* renamed from: ca */
    public void m71057ca(NoteBook noteBook) {
        if (noteBook == null) {
            noteBook = new NoteBook();
            noteBook.setCid("");
        }
        Intent intent = new Intent(this.f65230G, (Class<?>) CreateNoteActivity.class);
        intent.putExtra("noteBook", noteBook);
        intent.putExtra("isSaveDraft", true);
        intent.putExtra("isShowSaveDraftPmt", true);
        intent.putExtra("showNoteDetail", true);
        if (C18586d.m73064c(getContext())) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra("noteSyncUrl", this.f65232I.getNoteSyncMethod());
        intent.putExtra("proIdStr", this.f65232I.getProIdStr());
        intent.putExtra("useNewEditor", true);
        intent.putExtra(C10883e.f36843a, C10883e.f36846b0);
        startActivityForResult(intent, CreateNoteFragment.f63269f2);
    }

    /* renamed from: ea */
    public int m71058ea() {
        return C8207R.layout.fragment_share_common_log_list;
    }

    /* renamed from: fa */
    public String m71059fa() {
        String str;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(C37317b.f137893b);
        CommonLogList commonLogList = this.f65232I;
        if (commonLogList == null) {
            return null;
        }
        String logListMethod = commonLogList.getLogListMethod();
        CommonLog selCommonLog = (!this.f65244U || getArguments() == null) ? this.f65262s.getSelCommonLog() : (CommonLog) getArguments().getParcelable("commonLog");
        if (selCommonLog == null) {
            return null;
        }
        if (logListMethod.contains("?")) {
            str = logListMethod + "&page=" + this.f65264u + "&pageSize=20&mark=" + selCommonLog.getMark();
        } else {
            str = logListMethod + "?page=" + this.f65264u + "&pageSize=20&mark=" + selCommonLog.getMark();
        }
        if (this.f65237N != null) {
            str = str + "&parm=" + this.f65237N;
        }
        if (this.f65241R != null) {
            str = str + "&startTime=" + simpleDateFormat.format(this.f65241R);
        }
        if (this.f65242S == null) {
            return str;
        }
        return str + "&endTime=" + simpleDateFormat.format(this.f65242S);
    }

    /* renamed from: ia */
    public void m71060ia() {
        if (this.f65262s.f68254b.getVisibility() == 8 || this.f65244U) {
            return;
        }
        this.f65262s.m74033b();
    }

    /* renamed from: la */
    public final void m71062la(List<String> list, boolean hasMoreData, String requestUuid) {
        if (C26117w.m106852d(this.f65246W, requestUuid)) {
            if (AccountManager.m97946E().m98012c0()) {
                this.f65231H = true;
                return;
            }
            this.f65257n.destroyLoader(66);
            if (this.f65258o.getCount() == 0) {
                this.f65250g.setVisibility(0);
                this.f65259p.setVisibility(8);
                this.f65245V.setVisibility(8);
            }
            this.f65251h.setVisibility(8);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : list) {
                if (!C26117w.m106867s(str)) {
                    stringBuffer.append(str);
                    stringBuffer.append(",");
                }
            }
            if (stringBuffer.length() <= 0) {
                this.f65231H = true;
                this.f65250g.setVisibility(8);
                return;
            }
            String strM86989b3 = C21883s.m86989b3(this.f65230G, stringBuffer.substring(0, stringBuffer.length() - 1), 125, this.f65261r);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86989b3);
            this.f65257n.initLoader(66, bundle, new C18144v(hasMoreData, requestUuid));
        }
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        List<Parcelable> list;
        if (C26119y.m106919e0(this.f65230G) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5 || (list = this.f65248e) == null || list.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f65248e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) next;
                if (C26117w.m106852d(noteM132613a.getCid(), noteInfo.getCid())) {
                    this.f65248e.remove(noteInfo);
                    break;
                }
            }
        }
        this.f65258o.notifyDataSetChanged();
    }

    /* renamed from: va */
    public void m71066va() {
        this.f65248e.clear();
        this.f65258o.notifyDataSetChanged();
        FloatListView floatListView = this.f65249f;
        if (floatListView == null) {
            return;
        }
        floatListView.m107074y();
        this.f65249f.setSelection(0);
        this.f65250g.setVisibility(0);
        this.f65264u = 1;
        this.f65265v = 0;
        this.f65231H = true;
        m71061ka();
    }

    /* renamed from: ya */
    public void m71067ya(String str, boolean z11) {
        this.f65257n.destroyLoader(33);
        String strM86922W7 = C21883s.m86922W7(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), "", str, z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86922W7);
        this.f65250g.setVisibility(0);
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(str);
        contactPersonInfo.setTopsign(z11 ? 1 : 0);
        this.f65257n.initLoader(33, bundle, new C18142t(contactPersonInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Da */
    public void m71001Da(final NoteInfo noteInfo, final int openType) {
        m71038qa(noteInfo, openType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z9 */
    public void m71021Z9(NoteInfo noteInfo) {
        m71022aa(noteInfo.getNotebookCid(), noteInfo.getNotebookName() + "(" + noteInfo.getCreaterName() + ")");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m71043ta(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f65230G, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f65230G, noteInfo.getCid());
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
        this.f65258o.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f65230G);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C18131i(noteInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xa */
    public void m71050xa(String tip) {
        if (C26117w.m106867s(tip)) {
            this.f65259p.setVisibility(0);
            this.f65259p.setText("亲，小伙伴还没有共享笔记哦");
        }
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m71020X9();
        this.f65258o.notifyDataSetChanged();
    }

    /* renamed from: V9 */
    public void m71054V9(NoteInfo noteInfo) {
        m71067ya(noteInfo.getCreaterId(), true);
    }

    /* renamed from: ka */
    public final void m71061ka() {
        this.f65246W = UUID.randomUUID().toString();
        if (!AccountManager.m97946E().m98012c0()) {
            if (C26117w.m106867s(this.f65237N) && this.f65239P != null) {
                return;
            }
            this.f65257n.destroyLoader(77);
            if (this.f65258o.getCount() == 0) {
                this.f65250g.setVisibility(0);
                this.f65259p.setVisibility(8);
                this.f65245V.setVisibility(8);
            }
            this.f65251h.setVisibility(8);
            String strM71059fa = m71059fa();
            Bundle bundle = new Bundle();
            bundle.putString("url", strM71059fa);
            this.f65231H = false;
            this.f65257n.initLoader(77, bundle, new C18143u(this.f65246W));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f65248e = new ArrayList();
        this.f65258o = new C18538m1(this.f65230G);
        this.f65261r = (int) (C6515e.m23596a(this.f65230G).getWidth() - C6514d.m23592a(this.f65230G, 30.0f));
        this.f65226C = getResources().getDisplayMetrics().heightPixels;
        this.f65254k.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f65230G, C8096R.drawable.cl_ic_write_topic_24dp), 0, 0, 0);
        this.f65254k.setVisibility(0);
        this.f65253j.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f65230G, C8207R.drawable.icon_common_log_add_person), 0, 0, 0);
        this.f65253j.setVisibility(0);
        this.f65262s.setNoteGroupListener(this);
        this.f65255l.setOnClickListener(new ViewOnClickListenerC18133k());
        if (this.f65239P != null) {
            this.f65262s.setVisibility(8);
        }
        this.f65258o.m72797c(this.f65247X);
        this.f65249f.setAdapter((BaseAdapter) this.f65258o);
        if (this.f65244U) {
            this.f65254k.setVisibility(8);
            this.f65253j.setVisibility(8);
            this.f65255l.setOnClickListener(null);
            this.f65262s.setNoteGroupListener(null);
            this.f65255l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年MM月dd日");
            this.f65255l.setTextSize(12.0f);
            this.f65262s.m74039h(simpleDateFormat.format(this.f65241R) + "——" + simpleDateFormat.format(this.f65242S));
        }
        m71048wa();
        m71060ia();
        m71061ka();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65059) {
            if (resultCode == -1) {
                this.f65258o.notifyDataSetChanged();
                return;
            }
            return;
        }
        if (requestCode == 1004) {
            if (resultCode == -1) {
                m71066va();
                return;
            }
            return;
        }
        if (requestCode == 62226) {
            if (resultCode == -1) {
                m71066va();
            }
        } else if (requestCode == 1009 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("cid");
            if (!C26117w.m106867s(stringExtra)) {
                NoteInfo noteInfo = new NoteInfo();
                noteInfo.setCid(stringExtra);
                m71026ha(noteInfo);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f65230G = activity;
        this.f65257n = getLoaderManager();
        this.f65260q = C17334f.m67173u(this.f65230G);
        this.f65263t = C17337i.m67293t(this.f65230G);
        this.f65228E = C2994b.m4529l(this.f65230G);
        this.f65227D = C24207u.m98746M(this.f65230G);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f65232I = (CommonLogList) arguments.getParcelable("commonLogList");
            this.f65241R = (Date) arguments.getSerializable(AnalyticsConfig.RTD_START_TIME);
            Date date = (Date) arguments.getSerializable("endTime");
            this.f65242S = date;
            if (this.f65241R != null && date != null) {
                this.f65244U = true;
            }
        }
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        if (event.m157074a() == 1) {
            m71003Ea();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f65252i) {
            this.f65230G.finish();
        } else if (v11 != this.f65262s.f68255c) {
            if (v11 == this.f65254k) {
                if (this.f65232I == null) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m71025ga();
            } else if (v11 == this.f65253j) {
                CommonLogList commonLogList = this.f65232I;
                if (commonLogList != null && !C26117w.m106867s(commonLogList.getManagerMethod())) {
                    Intent intent = new Intent(this.f65230G, (Class<?>) WebAppViewerActivity.class);
                    intent.putExtra("url", this.f65232I.getManagerMethod());
                    intent.putExtra("useClientTool", 1);
                    this.f65230G.startActivity(intent);
                }
            } else if (v11 == this.f65251h) {
                m71061ka();
            } else if (v11 == this.f65243T) {
                Intent intent2 = new Intent(this.f65230G, (Class<?>) CommLogCalanderSelectActivity.class);
                Bundle arguments = getArguments();
                if (arguments != null) {
                    arguments.putParcelable("commonLog", this.f65262s.getSelCommonLog());
                }
                intent2.putExtras(arguments);
                startActivity(intent2);
            } else if (v11 == this.f65236M) {
                Bundle arguments2 = getArguments();
                Intent intent3 = new Intent(this.f65230G, (Class<?>) ShareCommonLogSearchActivity.class);
                intent3.putExtras(arguments2);
                startActivity(intent3);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        this.f65235L = inflater.inflate(C8207R.layout.commonlog_search_bar, (ViewGroup) null);
        View viewInflate = inflater.inflate(m71058ea(), (ViewGroup) null);
        m71028ja(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        C16970h.m65790m(this);
        super.onDestroy();
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        NoteInfo noteInfoM132614a = shareNoteOpenEvent.m132614a();
        boolean zM132615b = shareNoteOpenEvent.m132615b();
        String cid = noteInfoM132614a.getCid();
        if (zM132615b) {
            m71026ha(noteInfoM132614a);
            return;
        }
        for (Parcelable parcelable : this.f65248e) {
            if (parcelable instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) parcelable;
                if (noteInfo.getCid().equals(cid)) {
                    noteInfo.setPraise_count(noteInfoM132614a.getPraise_count());
                    noteInfo.setReadPersonCount(noteInfoM132614a.getReadPersonCount());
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
                    if (noteInfoM132614a.getReply_count() == 0) {
                        noteInfo.setLastReply(null);
                    }
                    if (!C26117w.m106867s(noteInfoM132614a.getNotebookName())) {
                        noteInfo.setNotebookName(noteInfoM132614a.getNotebookName());
                    }
                    noteInfo.setIsPraise(noteInfoM132614a.getIsPraise());
                }
            }
        }
        this.f65258o.notifyDataSetChanged();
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
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
    }

    /* renamed from: sa */
    public final void m71065sa(NoteInfo dynamicDataInfo) {
        m71043ta(dynamicDataInfo);
    }

    @Override // com.chaoxing.mobile.note.widget.CommomLogListTitleBar.InterfaceC18741c
    /* renamed from: w3 */
    public void mo69171w3(CommonLog commonLog) {
        m71066va();
    }

    /* renamed from: ma */
    public final void m71063ma(final NoteInfo dynamicDataInfo) {
    }

    /* renamed from: na */
    public void m71064na(NoteInfo mNoteInfo) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
