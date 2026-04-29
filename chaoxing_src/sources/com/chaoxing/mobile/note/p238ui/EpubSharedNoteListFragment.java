package com.chaoxing.mobile.note.p238ui;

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
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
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
import com.chaoxing.mobile.activity.EpubSharedNoteActivity;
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
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.widget.CommomLogListTitleBar;
import com.chaoxing.mobile.note.widget.FloatListView;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataListLoaderNew;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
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
import p816oj.C38152b;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class EpubSharedNoteListFragment extends BaseFragment implements View.OnClickListener, CommomLogListTitleBar.InterfaceC18741c, C16970h.a {

    /* renamed from: G */
    public static final int f63579G = 3;

    /* renamed from: H */
    public static final int f63580H = 1085;

    /* renamed from: I */
    public static final int f63581I = 1004;

    /* renamed from: J */
    public static final int f63582J = 65320;

    /* renamed from: K */
    public static final int f63583K = 66;

    /* renamed from: L */
    public static final int f63584L = 65059;

    /* renamed from: M */
    public static final int f63585M = 18;

    /* renamed from: N */
    public static final int f63586N = 33;

    /* renamed from: O */
    public static final int f63587O = 20;

    /* renamed from: A */
    public String f63588A;

    /* renamed from: B */
    public String f63589B;

    /* renamed from: C */
    public String f63590C;

    /* renamed from: D */
    public String[] f63591D;

    /* renamed from: e */
    public List<Parcelable> f63594e;

    /* renamed from: f */
    public FloatListView f63595f;

    /* renamed from: g */
    public View f63596g;

    /* renamed from: h */
    public View f63597h;

    /* renamed from: i */
    public View f63598i;

    /* renamed from: j */
    public Button f63599j;

    /* renamed from: k */
    public Button f63600k;

    /* renamed from: l */
    public Button f63601l;

    /* renamed from: m */
    public TextView f63602m;

    /* renamed from: n */
    public TextView f63603n;

    /* renamed from: o */
    public ImageView f63604o;

    /* renamed from: p */
    public LoaderManager f63605p;

    /* renamed from: q */
    public C18538m1 f63606q;

    /* renamed from: r */
    public int f63607r;

    /* renamed from: s */
    public CommomLogListTitleBar f63608s;

    /* renamed from: t */
    public List<UserFlower> f63609t;

    /* renamed from: u */
    public C17337i f63610u;

    /* renamed from: y */
    public C24207u f63614y;

    /* renamed from: z */
    public Activity f63615z;

    /* renamed from: v */
    public int f63611v = 1;

    /* renamed from: w */
    public int f63612w = 0;

    /* renamed from: x */
    public Handler f63613x = new Handler();

    /* renamed from: E */
    public int f63592E = 1;

    /* renamed from: F */
    public C17327c f63593F = new C17711h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$a */
    public class ViewOnClickListenerC17704a implements View.OnClickListener {
        public ViewOnClickListenerC17704a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EpubSharedNoteListFragment.this.m69142ra();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$b */
    public class C17705b implements PullToRefreshListView.InterfaceC26152c {
        public C17705b() {
        }

        @Override // com.fanzhou.widget.PullToRefreshListView.InterfaceC26152c
        public void onRefresh() {
            EpubSharedNoteListFragment.this.m69129ia();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$c */
    public class C17706c implements PullToRefreshAndLoadListView.InterfaceC26141b {
        public C17706c() {
        }

        @Override // com.fanzhou.widget.PullToRefreshAndLoadListView.InterfaceC26141b
        /* renamed from: a */
        public void mo34648a() {
            if (C26119y.m106919e0(EpubSharedNoteListFragment.this.f63615z)) {
                return;
            }
            EpubSharedNoteListFragment.this.m69157U9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$d */
    public class C17707d implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
            if (firstVisibleItem + visibleItemCount <= EpubSharedNoteListFragment.this.f63612w || totalItemCount <= 0 || EpubSharedNoteListFragment.this.f63612w <= 0) {
                EpubSharedNoteListFragment.this.f63604o.setVisibility(8);
            } else {
                EpubSharedNoteListFragment.this.f63604o.setVisibility(0);
            }
        }

        public C17707d() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$e */
    public class ViewOnClickListenerC17708e implements View.OnClickListener {
        public ViewOnClickListenerC17708e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EpubSharedNoteListFragment.this.m69142ra();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$f */
    public class RunnableC17709f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17709f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EpubSharedNoteListFragment.this.f63595f.smoothScrollToPosition(0);
            EpubSharedNoteListFragment.this.m69129ia();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$g */
    public class C17710g implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63621a;

        public C17710g(final NoteInfo val$noteInfo) {
            this.f63621a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f63621a, NotifyFrom.TOPICBODY);
            }
            this.f63621a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f63621a.isPraiseing(), NotifyFrom.TOPICBODY, this.f63621a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$h */
    public class C17711h extends C17327c {
        public C17711h() {
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: b */
        public void mo67057b(NoteInfo dynamicDataInfo) {
            EpubSharedNoteListFragment.this.m69151L9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: c */
        public void mo67058c(NoteInfo dynamicDataInfo) {
            EpubSharedNoteListFragment.this.m69152M9(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: e */
        public void mo67060e(NoteInfo dynamicDataInfo) {
            EpubSharedNoteListFragment.this.m69154P9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: f */
        public void mo67061f(NoteInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            EpubSharedNoteListFragment.this.m69153O9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: g */
        public void mo67062g(String notebookCid, String notebookName) {
            EpubSharedNoteListFragment.this.m69120Q9(notebookCid, notebookName);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: k */
        public void mo67066k(NoteInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            EpubSharedNoteListFragment.this.m69155R9(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: m */
        public void mo67068m(NoteInfo dynamicDataInfo) {
            EpubSharedNoteListFragment.this.m69161da(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: u */
        public void mo67076u(NoteInfo mNoteInfo, View v11) {
            EpubSharedNoteListFragment.this.m69162ea(mNoteInfo, v11);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: v */
        public void mo67077v(NoteInfo dynamicDataInfo) {
            EpubSharedNoteListFragment.this.m69167ma(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: w */
        public void mo67078w(NoteInfo noteInfo) {
            EpubSharedNoteListFragment.this.m69128ha(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: t */
        public void mo67075t(NoteInfo mNoteInfo) {
            String notebookCid = mNoteInfo.getNotebookCid();
            if (C26117w.m106867s(notebookCid)) {
                EpubSharedNoteListFragment.this.m69127ga();
            } else {
                NoteListResultFragment.m70744Xa(EpubSharedNoteListFragment.this.f63615z, notebookCid);
            }
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: d */
        public void mo67059d(NoteInfo mNoteInfo) {
        }

        @Override // com.chaoxing.mobile.note.C17327c
        /* renamed from: l */
        public void mo67067l(NoteInfo mNoteInfo) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$i */
    public class C17712i implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63624a;

        public C17712i(final NoteInfo val$noteInfo) {
            this.f63624a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                EpubSharedNoteListFragment.this.m69135na(this.f63624a);
            } else {
                C6518a.m23606k(EpubSharedNoteListFragment.this.f63615z, EpubSharedNoteListFragment.this.f63615z.getResources().getString(C8207R.string.forward_note_sync_message)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$j */
    public class DialogInterfaceOnClickListenerC17713j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63626a;

        public DialogInterfaceOnClickListenerC17713j(final NoteInfo val$mNote) {
            this.f63626a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EpubSharedNoteListFragment.this.m69137oa(this.f63626a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$k */
    public class ViewOnClickListenerC17714k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63628a;

        public ViewOnClickListenerC17714k(final PopupWindow val$popupWindow) {
            this.f63628a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f63628a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$l */
    public class ViewOnClickListenerC17715l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63630a;

        public ViewOnClickListenerC17715l(final PopupWindow val$popupWindow) {
            this.f63630a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f63630a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$m */
    public class ViewOnClickListenerC17716m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f63632a;

        public ViewOnClickListenerC17716m(final PopupWindow val$popupWindow) {
            this.f63632a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f63632a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$n */
    public class C17717n implements AdapterView.OnItemClickListener {
        public C17717n() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (!CommonUtils.isFastClick(1000L) && !C26119y.m106919e0(EpubSharedNoteListFragment.this.f63615z)) {
                Parcelable parcelable = (Parcelable) parent.getItemAtPosition(position);
                if (parcelable == null) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                if (parcelable instanceof NoteInfo) {
                    EpubSharedNoteListFragment.this.m69168qa((NoteInfo) parcelable, 1);
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$o */
    public class DialogInterfaceOnClickListenerC17718o implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f63635a;

        public DialogInterfaceOnClickListenerC17718o(final NoteInfo val$dynamicDataInfo) {
            this.f63635a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EpubSharedNoteListFragment.this.m69121S9(this.f63635a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$p */
    public class C17719p implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ Note f63637a;

        public C17719p(final Note val$note) {
            this.f63637a = val$note;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            C17373o.m67576n(EpubSharedNoteListFragment.this.f63615z).m67579j(this.f63637a.getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$q */
    public class C17720q implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f63639a;

        public C17720q(ContactPersonInfo personInfo) {
            this.f63639a = personInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            EpubSharedNoteListFragment.this.f63605p.destroyLoader(33);
            EpubSharedNoteListFragment.this.f63596g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(EpubSharedNoteListFragment.this.f63615z, errorMsg).m23623s();
                return;
            }
            if (this.f63639a.getTopsign() == 1) {
                EpubSharedNoteListFragment.this.f63614y.m98845z(this.f63639a.getUid());
            } else {
                EpubSharedNoteListFragment.this.f63614y.m98775D0(this.f63639a.getUid());
            }
            EpubSharedNoteListFragment.this.f63606q.notifyDataSetChanged();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 33) {
                return new MsgLoader(EpubSharedNoteListFragment.this.f63615z, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$r */
    public final class C17721r implements LoaderManager.LoaderCallbacks<TDataListNew<NoteInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$r$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EpubSharedNoteListFragment.this.f63596g.setVisibility(8);
                if (EpubSharedNoteListFragment.this.f63606q != null && EpubSharedNoteListFragment.this.f63606q.getCount() == 0) {
                    EpubSharedNoteListFragment.this.f63603n.setVisibility(0);
                    EpubSharedNoteListFragment.this.m69165ka();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$r$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (EpubSharedNoteListFragment.this.f63595f.m107071v() && !EpubSharedNoteListFragment.this.f63595f.m107070u()) {
                    EpubSharedNoteListFragment.this.f63595f.m107074y();
                } else {
                    EpubSharedNoteListFragment.this.f63595f.m107075z(true, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17721r() {
        }

        public /* synthetic */ C17721r(EpubSharedNoteListFragment epubSharedNoteListFragment, C17711h c17711h) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TDataListNew<NoteInfo>> loader, final TDataListNew<NoteInfo> data) {
            EpubSharedNoteListFragment.this.f63605p.destroyLoader(66);
            EpubSharedNoteListFragment.this.f63595f.m107125i();
            EpubSharedNoteListFragment.this.f63603n.setVisibility(8);
            EpubSharedNoteListFragment.this.f63597h.setVisibility(8);
            if (data.getResult() == 1) {
                EpubSharedNoteListFragment.this.f63596g.setVisibility(8);
                EpubSharedNoteListFragment epubSharedNoteListFragment = EpubSharedNoteListFragment.this;
                if (epubSharedNoteListFragment.f63611v == 1) {
                    epubSharedNoteListFragment.f63594e.clear();
                }
                if (EpubSharedNoteListFragment.this.f63594e.isEmpty()) {
                    EpubSharedNoteListFragment.this.f63606q.m72798d(EpubSharedNoteListFragment.this.f63594e);
                }
                List<NoteInfo> data2 = data.getData();
                if (data2 != null && !data2.isEmpty()) {
                    EpubSharedNoteListFragment.this.f63594e.addAll(data2);
                }
                EpubSharedNoteListFragment epubSharedNoteListFragment2 = EpubSharedNoteListFragment.this;
                if (epubSharedNoteListFragment2.f63611v == 3) {
                    epubSharedNoteListFragment2.f63612w = epubSharedNoteListFragment2.f63594e.size();
                }
                EpubSharedNoteListFragment.this.f63606q.notifyDataSetChanged();
                if (EpubSharedNoteListFragment.this.f63594e.isEmpty()) {
                    EpubSharedNoteListFragment.this.f63603n.setVisibility(0);
                    EpubSharedNoteListFragment.this.m69165ka();
                } else {
                    EpubSharedNoteListFragment.this.m69160aa();
                }
                EpubSharedNoteListFragment epubSharedNoteListFragment3 = EpubSharedNoteListFragment.this;
                if (epubSharedNoteListFragment3.f63611v < epubSharedNoteListFragment3.f63592E) {
                    EpubSharedNoteListFragment.this.f63595f.setHasMoreData(true);
                } else {
                    EpubSharedNoteListFragment.this.f63595f.setHasMoreData(false);
                }
            } else {
                EpubSharedNoteListFragment.this.f63613x.postDelayed(new a(), 1000L);
            }
            EpubSharedNoteListFragment.this.f63613x.post(new b());
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TDataListNew<NoteInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 66) {
                return new DataListLoaderNew(EpubSharedNoteListFragment.this.f63615z, args, NoteInfo.class, false);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TDataListNew<NoteInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.EpubSharedNoteListFragment$s */
    public final class C17722s implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {
        public C17722s() {
        }

        public /* synthetic */ C17722s(EpubSharedNoteListFragment epubSharedNoteListFragment, C17711h c17711h) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            EpubSharedNoteListFragment.this.f63605p.destroyLoader(18);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            for (Parcelable parcelable : EpubSharedNoteListFragment.this.f63594e) {
                if (parcelable instanceof NoteInfo) {
                    NoteInfo noteInfo = (NoteInfo) parcelable;
                    if (C26117w.m106852d(noteInfo.getCid(), msg.getNote().getCid())) {
                        noteInfo.setTitle(msg.getNote().getTitle());
                        noteInfo.setContent(msg.getNote().getContent());
                        noteInfo.setImgs(msg.getNote().getImgs());
                        noteInfo.setImgs_size(msg.getNote().getImgs_size());
                        noteInfo.setAttachment(msg.getNote().getAttachment());
                        if (EpubSharedNoteListFragment.this.f63606q != null) {
                            EpubSharedNoteListFragment.this.f63606q.notifyDataSetChanged();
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
                return new MsgLoader(EpubSharedNoteListFragment.this.f63615z, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* renamed from: N9 */
    private void m69119N9() {
        this.f63598i.setBackgroundResource(C16970h.m65785g(this.f63615z, C8207R.color.background));
        this.f63595f.setBackgroundResource(C16970h.m65785g(this.f63615z, C8207R.color.background));
        this.f63602m.setTextColor(C16970h.m65782d(this.f63615z, C8207R.color.CommentTextColor));
        this.f63608s.f68255c.setTextColor(C16970h.m65782d(this.f63615z, C8207R.color.CommentTextColor));
        this.f63595f.setThemeMode(C16970h.m65784f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m69120Q9(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f63615z, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S9 */
    public void m69121S9(Note note) {
        Iterator<Parcelable> it = this.f63594e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) next;
                if (C26117w.m106852d(note.getCid(), noteInfo.getCid())) {
                    this.f63594e.remove(noteInfo);
                    break;
                }
            }
        }
        this.f63606q.notifyDataSetChanged();
        C32825f.m133578j().m133603v(note, getContext().getApplicationContext()).observe(this, new C17719p(note));
    }

    /* renamed from: W9 */
    private void m69122W9(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f63605p.destroyLoader(18);
        String strM86909V8 = C21883s.m86909V8(this.f63615z, mNote.getCid(), 1, 200);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86909V8);
        this.f63605p.initLoader(18, bundle, new C17722s(this, null));
    }

    /* renamed from: X9 */
    private void m69123X9() {
        this.f63608s.setNoteGroupListener(this);
        this.f63595f.setOnItemClickListener(new C17717n());
    }

    /* renamed from: Z9 */
    private void m69124Z9(View view) {
        CommomLogListTitleBar commomLogListTitleBar = (CommomLogListTitleBar) view.findViewById(C8207R.id.viewTitleBar);
        this.f63608s = commomLogListTitleBar;
        commomLogListTitleBar.m74039h(this.f63615z.getResources().getString(C8207R.string.readbook_note));
        this.f63608s.setOnClickListener(new ViewOnClickListenerC17704a());
        this.f63595f = (FloatListView) view.findViewById(C8207R.id.listView);
        this.f63596g = view.findViewById(C8207R.id.viewLoading);
        this.f63597h = view.findViewById(C8207R.id.viewReload);
        view.findViewById(C8207R.id.viewReload2).setClickable(false);
        this.f63603n = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f63597h.setOnClickListener(this);
        this.f63595f.mo107119c();
        this.f63595f.setOnRefreshListener(new C17705b());
        this.f63595f.setLoadNextPageListener(new C17706c());
        this.f63595f.setOnScrollListener(new C17707d());
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f63599j = button;
        button.setOnClickListener(this);
        this.f63599j.setText("");
        this.f63599j.setVisibility(0);
        this.f63599j.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.navigation_img_back, 0, 0, 0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f63600k = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f63601l = button3;
        button3.setOnClickListener(this);
        this.f63600k.setVisibility(8);
        this.f63601l.setVisibility(8);
        this.f63602m = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f63604o = (ImageView) view.findViewById(C8207R.id.ivBackTop);
        this.f63598i = view.findViewById(C8207R.id.container);
        this.f63604o.setOnClickListener(new ViewOnClickListenerC17708e());
        C16970h.m65788k(this);
        m69119N9();
    }

    /* renamed from: ca */
    public static EpubSharedNoteListFragment m69126ca(String noteCids) {
        EpubSharedNoteListFragment epubSharedNoteListFragment = new EpubSharedNoteListFragment();
        Bundle bundle = new Bundle();
        bundle.putString(EpubSharedNoteActivity.f26865a, noteCids);
        epubSharedNoteListFragment.setArguments(bundle);
        return epubSharedNoteListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ga */
    public void m69127ga() {
        C8107h.m31050e(this, NoteListResultFragment.class, new Bundle(), 1085);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ia */
    public void m69129ia() {
        this.f63594e = new ArrayList();
        this.f63611v = 1;
        this.f63612w = 0;
        m69158V9();
        m69125ba();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m69135na(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m69137oa(mNote);
        } else {
            m69139pa(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oa */
    public void m69137oa(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f63615z, mNote));
        C13449m.m51823M(this.f63615z, sourceData);
    }

    /* renamed from: pa */
    private void m69139pa(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f63615z);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17713j(mNote));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ra */
    public void m69142ra() {
        FloatListView floatListView = this.f63595f;
        if (floatListView != null) {
            int firstVisiblePosition = floatListView.getFirstVisiblePosition();
            int lastVisiblePosition = this.f63595f.getLastVisiblePosition();
            if (firstVisiblePosition != 0 && lastVisiblePosition > 10) {
                this.f63595f.setSelection(10);
            }
            this.f63595f.postDelayed(new RunnableC17709f(), 20L);
            this.f63604o.setVisibility(8);
        }
    }

    /* renamed from: M9 */
    public void m69152M9(NoteInfo noteInfo, boolean add) {
        if (noteInfo == null) {
            return;
        }
        String createrPuid = noteInfo.getCreaterPuid();
        if (C26117w.m106867s(createrPuid)) {
            return;
        }
        ValidateFriendActivity.m100023s5(this.f63615z, 65059, createrPuid, !add);
    }

    /* renamed from: O9 */
    public void m69153O9(NoteInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m69168qa(dynamicDataInfo, 3);
    }

    /* renamed from: R9 */
    public final void m69155R9(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        m69168qa(noteInfo, 2);
    }

    /* renamed from: T9 */
    public String m69156T9() {
        if (C26117w.m106865q(this.f63588A)) {
            return null;
        }
        return C21883s.m86767L6(this.f63589B, this.f63590C, 125, this.f63607r);
    }

    /* renamed from: U9 */
    public final void m69157U9() {
        this.f63611v++;
        m69158V9();
        m69125ba();
    }

    /* renamed from: V9 */
    public final void m69158V9() {
        if (this.f63592E <= 1) {
            this.f63590C = this.f63588A;
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i11 = this.f63611v;
        int i12 = (i11 * 20) - 1;
        int i13 = (i11 - 1) * 20;
        while (true) {
            String[] strArr = this.f63591D;
            if (i13 >= strArr.length) {
                this.f63590C = sb2.toString();
                return;
            }
            if (i13 <= i12) {
                sb2.append(strArr[i13]);
            }
            int i14 = this.f63611v;
            int i15 = this.f63592E;
            if (i14 < i15 && i13 < i12) {
                sb2.append(",");
            } else if (i14 == i15 && i13 != this.f63591D.length - 1) {
                sb2.append(",");
            }
            i13++;
        }
    }

    /* renamed from: Y9 */
    public void m69159Y9() {
        if (this.f63608s.f68254b.getVisibility() == 8) {
            return;
        }
        this.f63608s.m74033b();
    }

    /* renamed from: da */
    public final void m69161da(final NoteInfo dynamicDataInfo) {
        new CustomerDialog(this.f63615z).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17718o(dynamicDataInfo)).show();
    }

    /* renamed from: ea */
    public final void m69162ea(final NoteInfo mNoteInfo, View v11) {
        View viewInflate = LayoutInflater.from(this.f63615z).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAddAttention);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvShield);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.llShield);
        textView.setVisibility(8);
        textView2.setText(this.f63615z.getResources().getString(C8207R.string.dont_show_ta_dynamic));
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC17714k(popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC17715l(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC17716m(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: fa */
    public final void m69163fa(NoteInfo noteInfo, int openType) {
        LastReply lastReply;
        if (openType == 1) {
            Intent intent = new Intent(this.f63615z, (Class<?>) ShowNoteActivity.class);
            intent.putExtra("noteId", noteInfo.getCid());
            intent.putExtra(C10883e.f36843a, C10883e.f36814A);
            intent.putExtra("createrId", noteInfo.getCreaterId());
            intent.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent.putExtra("notebookCid", noteInfo.getNotebookCid());
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            if (TextUtils.isEmpty(noteInfo.getNotebookName())) {
                noteInfo.setNotebookName(getString(C8207R.string.comment_root_folder));
            }
            intent.putExtra("canClickTitle", true);
            intent.putExtra("notebookName", noteInfo.getNotebookName());
            startActivity(intent);
            return;
        }
        if (openType == 2) {
            Intent intent2 = new Intent(this.f63615z, (Class<?>) ShowNoteActivity.class);
            intent2.putExtra("noteId", noteInfo.getCid());
            intent2.putExtra(C10883e.f36843a, C10883e.f36814A);
            intent2.putExtra("createrPuId", noteInfo.getCreaterPuid());
            intent2.putExtra("createrId", noteInfo.getCreaterId());
            intent2.putExtra("notebookCid", noteInfo.getNotebookCid());
            intent2.putExtra("notebookName", noteInfo.getNotebookName());
            intent2.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
            intent2.putExtra("edit", true);
            intent2.putExtra("canClickTitle", true);
            intent2.putExtra("isScrollToReply", true);
            this.f63615z.startActivity(intent2);
            return;
        }
        if (openType != 3 || (lastReply = noteInfo.getLastReply()) == null) {
            return;
        }
        Intent intent3 = new Intent(this.f63615z, (Class<?>) ShowNoteActivity.class);
        intent3.putExtra("noteId", noteInfo.getCid());
        intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, noteInfo.isCooperateNote());
        intent3.putExtra("from", C10883e.f36823G);
        intent3.putExtra("canClickTitle", true);
        intent3.putExtra(C33668q.f128739i, lastReply.getReplyId());
        intent3.putExtra(C10883e.f36843a, C10883e.f36814A);
        intent3.putExtra("createrPuId", noteInfo.getCreaterPuid());
        intent3.putExtra("createrId", noteInfo.getCreaterId());
        intent3.putExtra("notebookCid", noteInfo.getNotebookCid());
        intent3.putExtra("notebookName", noteInfo.getNotebookName());
        this.f63615z.startActivity(intent3);
    }

    /* renamed from: ja */
    public void m69164ja() {
        this.f63594e.clear();
        this.f63606q.notifyDataSetChanged();
        FloatListView floatListView = this.f63595f;
        if (floatListView == null) {
            return;
        }
        floatListView.setSelection(0);
        this.f63596g.setVisibility(0);
        this.f63611v = 1;
        this.f63612w = 0;
        m69125ba();
    }

    /* renamed from: ka */
    public final void m69165ka() {
        this.f63603n.setText(this.f63615z.getResources().getString(C8207R.string.wf_no_data));
    }

    /* renamed from: la */
    public void m69166la(String str, boolean z11) {
        this.f63605p.destroyLoader(33);
        AccountManager accountManagerM97946E = AccountManager.m97946E();
        String strM86922W7 = C21883s.m86922W7(accountManagerM97946E.m97969F().getPuid(), accountManagerM97946E.m97969F().getUid(), "", str, z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86922W7);
        this.f63596g.setVisibility(0);
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(str);
        contactPersonInfo.setTopsign(z11 ? 1 : 0);
        this.f63605p.initLoader(33, bundle, new C17720q(contactPersonInfo));
    }

    /* renamed from: ma */
    public final void m69167ma(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), noteInfo.getCid()).observe(this, new C17712i(noteInfo));
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        List<Parcelable> list;
        if (C26119y.m106919e0(this.f63615z) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5 || (list = this.f63594e) == null || list.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f63594e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) next;
                if (C26117w.m106852d(noteM132613a.getCid(), noteInfo.getCid())) {
                    this.f63594e.remove(noteInfo);
                    break;
                }
            }
        }
        this.f63606q.notifyDataSetChanged();
    }

    /* renamed from: sa */
    public final void m69169sa() {
        List<Parcelable> list = this.f63594e;
        if (list == null || this.f63609t == null) {
            return;
        }
        for (Parcelable parcelable : list) {
            if (parcelable instanceof NoteInfo) {
                NoteInfo noteInfo = (NoteInfo) parcelable;
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f63609t.size()) {
                        break;
                    }
                    UserFlower userFlower = this.f63609t.get(i11);
                    if (userFlower != null && C26117w.m106852d(noteInfo.getCreaterPuid(), userFlower.getPuid())) {
                        noteInfo.setFlowerData(userFlower);
                        break;
                    }
                    i11++;
                }
            }
        }
        this.f63606q.notifyDataSetChanged();
    }

    /* renamed from: ta */
    public final void m69170ta(List<UserFlower> list) {
        if (this.f63609t == null) {
            this.f63609t = new ArrayList();
        }
        for (int size = this.f63609t.size() - 1; size >= 0; size--) {
            UserFlower userFlower = this.f63609t.get(size);
            for (UserFlower userFlower2 : list) {
                if (C26117w.m106852d(userFlower.getUid(), userFlower2.getUid()) || C26117w.m106852d(userFlower.getPuid(), userFlower2.getPuid())) {
                    this.f63609t.remove(size);
                    break;
                }
            }
        }
        this.f63609t.addAll(list);
        m69169sa();
    }

    /* renamed from: ba */
    private void m69125ba() {
        if (!AccountManager.m97946E().m98012c0()) {
            this.f63605p.destroyLoader(66);
            if (this.f63606q.getCount() == 0) {
                this.f63596g.setVisibility(0);
                this.f63603n.setVisibility(8);
            }
            this.f63597h.setVisibility(8);
            String strM69156T9 = m69156T9();
            Bundle bundle = new Bundle();
            bundle.putString("url", strM69156T9);
            if (!C33960f.m137136l(this.f63615z)) {
                return;
            }
            this.f63605p.initLoader(66, bundle, new C17721r(this, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ha */
    public void m69128ha(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f63615z, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f63615z, noteInfo.getCid());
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
        this.f63606q.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f63615z);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C17710g(noteInfo));
    }

    /* renamed from: L9 */
    public void m69151L9(NoteInfo noteInfo) {
        m69166la(noteInfo.getCreaterId(), true);
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m69119N9();
        this.f63606q.notifyDataSetChanged();
    }

    /* renamed from: P9 */
    public final void m69154P9(NoteInfo noteInfo) {
        m69120Q9(noteInfo.getNotebookCid(), noteInfo.getNotebookName() + "(" + noteInfo.getCreaterName() + ")");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f63594e = new ArrayList();
        this.f63606q = new C18538m1(this.f63615z);
        this.f63607r = (int) ((C6515e.m23596a(this.f63615z).getWidth() - C6514d.m23592a(this.f63615z, 36.0f)) / 3.0f);
        this.f63601l.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f63615z, C8096R.drawable.cl_ic_write_topic_24dp), 0, 0, 0);
        this.f63601l.setVisibility(8);
        this.f63600k.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f63615z, C8207R.drawable.icon_common_log_add_person), 0, 0, 0);
        this.f63600k.setVisibility(8);
        this.f63606q.m72797c(this.f63593F);
        this.f63595f.setAdapter((BaseAdapter) this.f63606q);
        m69123X9();
        m69159Y9();
        m69129ia();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65059) {
            if (resultCode == -1) {
                this.f63606q.notifyDataSetChanged();
            }
        } else if (requestCode == 1004) {
            if (resultCode == -1) {
                m69164ja();
            }
        } else if (requestCode == 62226 && resultCode == -1) {
            m69164ja();
        }
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        if (event.m157074a() == 1) {
            m69142ra();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f63599j) {
            this.f63615z.finish();
        } else if (v11 == this.f63597h) {
            m69125ba();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.f63615z = getActivity();
        this.f63605p = getLoaderManager();
        this.f63610u = C17337i.m67293t(this.f63615z);
        this.f63614y = C24207u.m98746M(this.f63615z);
        this.f63589B = AccountManager.m97946E().m97969F().getPuid();
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(EpubSharedNoteActivity.f26865a);
            this.f63588A = string;
            if (!C26117w.m106867s(string) && this.f63588A.contains(",")) {
                this.f63591D = this.f63588A.split(",");
                this.f63592E = ((r2.length - 1) / 20) + 1;
            }
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_epub_opend_note_list, container, false);
        m69124Z9(viewInflate);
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
            m69122W9(noteInfoM132614a);
            return;
        }
        for (Parcelable parcelable : this.f63594e) {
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
        this.f63606q.notifyDataSetChanged();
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

    /* renamed from: qa */
    public final void m69168qa(final NoteInfo noteInfo, final int openType) {
        m69163fa(noteInfo, openType);
    }

    @Override // com.chaoxing.mobile.note.widget.CommomLogListTitleBar.InterfaceC18741c
    /* renamed from: w3 */
    public void mo69171w3(CommonLog commonLog) {
        m69164ja();
    }

    /* renamed from: aa */
    public void m69160aa() {
    }
}
