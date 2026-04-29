package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.common.utils.CommonUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C16351k;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.C14133d0;
import com.chaoxing.mobile.group.C14168f0;
import com.chaoxing.mobile.group.C14183l;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicGroup;
import com.chaoxing.mobile.group.DynamicNote;
import com.chaoxing.mobile.group.DynamicPersonInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.DynamicRecommendList;
import com.chaoxing.mobile.group.DynamicSubject;
import com.chaoxing.mobile.group.DynamicTopic;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Group4Newest;
import com.chaoxing.mobile.group.LastReply;
import com.chaoxing.mobile.group.NotifyFrom;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.group.TDynamicRecommendList;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.dao.C14164z;
import com.chaoxing.mobile.group.p230ui.C15859d2;
import com.chaoxing.mobile.group.p230ui.C15935u2;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17328d;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17336h;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.dao.C17345q;
import com.chaoxing.mobile.note.manager.C17365g;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18564t1;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.widget.DynamicListTitleBar;
import com.chaoxing.mobile.note.widget.NoteListTitleBar;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment;
import com.chaoxing.mobile.study.home.mainpage2.widget.LinearLayoutManagerCompat;
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import dk.C32602a;
import dk.C32603a0;
import dk.C32606d;
import dk.C32607e;
import dk.C32610h;
import dk.C32621s;
import dk.C32624v;
import dk.C32625w;
import dk.C32626x;
import dk.C32627y;
import e20.InterfaceC32703g;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p010a9.C0112b;
import p1021vm.InterfaceC40765d;
import p1119yd.C41628a;
import p548ek.C32825f;
import p551en.C32856b;
import p578fh.C33064b;
import p790ns.C38006a;
import p816oj.C38152b;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AttentionDynamicListFragment extends MainPageBaseFragment implements View.OnClickListener, NoteListTitleBar.InterfaceC18877j, C16970h.a, InterfaceC0165e, ShareDynamicRecommendItemView.InterfaceC18916a, C18564t1.c, SwipeRecyclerView.InterfaceC32249g {

    /* renamed from: A1 */
    public static final int f62433A1 = 65059;

    /* renamed from: B1 */
    public static final int f62434B1 = 5;

    /* renamed from: C1 */
    public static final int f62435C1 = 18;

    /* renamed from: D1 */
    public static final int f62436D1 = 19;

    /* renamed from: E1 */
    public static final int f62437E1 = 6;

    /* renamed from: F1 */
    public static final int f62438F1 = 2;

    /* renamed from: G1 */
    public static final int f62439G1 = 68;

    /* renamed from: H1 */
    public static final int f62440H1 = 33;

    /* renamed from: I1 */
    public static final int f62441I1 = 34;

    /* renamed from: J1 */
    public static String f62442J1 = "dynamic_lastest_insert_note";

    /* renamed from: K1 */
    public static String f62443K1 = "recommend_groupid";

    /* renamed from: L1 */
    public static int f62444L1 = 88;

    /* renamed from: M1 */
    public static Executor f62445M1 = C10881c.m41487g();

    /* renamed from: l1 */
    public static final int f62446l1 = 3;

    /* renamed from: m1 */
    public static final int f62447m1 = 1;

    /* renamed from: n1 */
    public static final int f62448n1 = 62227;

    /* renamed from: o1 */
    public static final int f62449o1 = 62228;

    /* renamed from: p1 */
    public static final int f62450p1 = 1085;

    /* renamed from: q1 */
    public static final int f62451q1 = 1004;

    /* renamed from: r1 */
    public static final int f62452r1 = 65320;

    /* renamed from: s1 */
    public static final int f62453s1 = 62241;

    /* renamed from: t1 */
    public static final int f62454t1 = 662;

    /* renamed from: u1 */
    public static final int f62455u1 = 65289;

    /* renamed from: v1 */
    public static final String f62456v1 = "AttentionDynamicListFragment";

    /* renamed from: w1 */
    public static final int f62457w1 = 20;

    /* renamed from: x1 */
    public static final int f62458x1 = 66;

    /* renamed from: y1 */
    public static final int f62459y1 = 88;

    /* renamed from: z1 */
    public static final int f62460z1 = 99;

    /* renamed from: C */
    public C8784t2 f62463C;

    /* renamed from: C0 */
    public CustomerDialog f62464C0;

    /* renamed from: G */
    public String f62468G;

    /* renamed from: I */
    public View f62470I;

    /* renamed from: J */
    public View f62471J;

    /* renamed from: M */
    public int f62474M;

    /* renamed from: N */
    public C24207u f62475N;

    /* renamed from: P0 */
    public SmartRefreshLayout f62478P0;

    /* renamed from: R */
    public Activity f62480R;

    /* renamed from: S */
    public InterfaceC0162b f62481S;

    /* renamed from: V0 */
    public String f62485V0;

    /* renamed from: W0 */
    public String f62487W0;

    /* renamed from: X0 */
    public View f62489X0;

    /* renamed from: Y */
    public ArrayList<DynamicDataInfo> f62490Y;

    /* renamed from: Y0 */
    public View f62491Y0;

    /* renamed from: Z0 */
    public C17336h f62493Z0;

    /* renamed from: a1 */
    public LoadMoreFooter f62495a1;

    /* renamed from: b0 */
    public int f62496b0;

    /* renamed from: b1 */
    public InterfaceC40765d f62497b1;

    /* renamed from: c0 */
    public List<String> f62498c0;

    /* renamed from: c1 */
    public View f62499c1;

    /* renamed from: d1 */
    public View f62500d1;

    /* renamed from: e1 */
    public TextView f62501e1;

    /* renamed from: f1 */
    public int f62502f1;

    /* renamed from: g1 */
    public LinearLayoutManagerCompat f62503g1;

    /* renamed from: i */
    public List<Parcelable> f62505i;

    /* renamed from: j */
    public DynamicSwipeRecyclerView f62507j;

    /* renamed from: k */
    public View f62509k;

    /* renamed from: l */
    public View f62511l;

    /* renamed from: m */
    public Button f62512m;

    /* renamed from: n */
    public Button f62513n;

    /* renamed from: o */
    public Button f62514o;

    /* renamed from: p */
    public TextView f62515p;

    /* renamed from: q */
    public ImageView f62516q;

    /* renamed from: r */
    public LoaderManager f62517r;

    /* renamed from: s */
    public ShareDynamicListAdapterNew f62518s;

    /* renamed from: t */
    public TextView f62519t;

    /* renamed from: u */
    public C17334f f62520u;

    /* renamed from: v */
    public String f62521v;

    /* renamed from: w */
    public DynamicListTitleBar f62522w;

    /* renamed from: x */
    public C17337i f62523x;

    /* renamed from: y */
    public Boolean f62524y = Boolean.FALSE;

    /* renamed from: z */
    public int f62525z = 1;

    /* renamed from: A */
    public int f62461A = 0;

    /* renamed from: B */
    public Handler f62462B = new Handler();

    /* renamed from: D */
    public String f62465D = "shareDynamicFriendGroup";

    /* renamed from: E */
    public int f62466E = 21;

    /* renamed from: F */
    public int f62467F = 1;

    /* renamed from: H */
    public long f62469H = 0;

    /* renamed from: K */
    public String f62472K = "";

    /* renamed from: L */
    public String f62473L = "";

    /* renamed from: O */
    public boolean f62476O = false;

    /* renamed from: P */
    public boolean f62477P = false;

    /* renamed from: Q */
    public String f62479Q = "";

    /* renamed from: T */
    public boolean f62482T = true;

    /* renamed from: U */
    public TDynamicRecommendList<DynamicRecommend> f62483U = null;

    /* renamed from: V */
    public boolean f62484V = false;

    /* renamed from: W */
    public boolean f62486W = false;

    /* renamed from: X */
    public int f62488X = 200000001;

    /* renamed from: Z */
    public int f62492Z = 1;

    /* renamed from: a0 */
    public int f62494a0 = 1;

    /* renamed from: h1 */
    public InterfaceC24057a f62504h1 = new C17429k();

    /* renamed from: i1 */
    public C17328d f62506i1 = new C17431l();

    /* renamed from: j1 */
    public InterfaceC33815h f62508j1 = new C17445t();

    /* renamed from: k1 */
    public C18593k.x<TDataDynamicList<DynamicDataInfo>> f62510k1 = new C17447v();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$a */
    public class C17409a implements BaseQuickAdapter.InterfaceC5636l {
        public C17409a() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5636l
        /* renamed from: a */
        public boolean mo18646a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
            DynamicDataInfo dynamicDataInfo;
            int type;
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R)) {
                return false;
            }
            Parcelable parcelable = (Parcelable) baseQuickAdapter.getItem(i11);
            if (parcelable != null && (parcelable instanceof DynamicDataInfo) && ((type = (dynamicDataInfo = (DynamicDataInfo) parcelable).getType()) == 1 || type == 2)) {
                AttentionDynamicListFragment.this.m67836Gb(dynamicDataInfo, view, type);
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$a0 */
    public class C17410a0 implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f62527a;

        public C17410a0(final NoteInfo val$noteInfo) {
            this.f62527a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> data) {
            if (data.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f62527a, NotifyFrom.TOPICBODY);
            }
            this.f62527a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f62527a.isPraiseing(), NotifyFrom.TOPICBODY, this.f62527a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$b */
    public class C17411b implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f62529a;

        public C17411b(final View val$cover) {
            this.f62529a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f62529a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$b0 */
    public class C17412b0 implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f62531a;

        public C17412b0(final Topic4Newest val$topic4Newest) {
            this.f62531a = val$topic4Newest;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C14133d0.m54344a().m54347d(this.f62531a, NotifyFrom.TOPICBODY);
            }
            AttentionDynamicListFragment.this.f62524y = Boolean.FALSE;
            C14133d0.m54344a().m54350g(AttentionDynamicListFragment.this.f62524y.booleanValue(), NotifyFrom.TOPICBODY, this.f62531a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$c */
    public class ViewOnClickListenerC17413c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62533a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f62534b;

        public ViewOnClickListenerC17413c(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f62533a = val$pw;
            this.f62534b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62533a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62533a.dismiss();
            }
            AttentionDynamicListFragment.this.m67953Va(this.f62534b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$c0 */
    public class C17414c0 implements Observer<NoteBook> {

        /* renamed from: a */
        public final /* synthetic */ String f62536a;

        /* renamed from: b */
        public final /* synthetic */ ArrayList f62537b;

        /* renamed from: c */
        public final /* synthetic */ ArrayList f62538c;

        public C17414c0(final String val$action, final ArrayList val$attachmentArrayList, final ArrayList val$pictureList) {
            this.f62536a = val$action;
            this.f62537b = val$attachmentArrayList;
            this.f62538c = val$pictureList;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            Intent intent = new Intent(AttentionDynamicListFragment.this.f62480R, (Class<?>) CreateNoteActivity.class);
            intent.putExtra("noteBook", noteBook);
            intent.putExtra("action", this.f62536a);
            intent.putExtra("useNewEditor", true);
            if (C18586d.m73064c(AttentionDynamicListFragment.this.f62480R) || C0112b.m563d()) {
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
            }
            intent.putExtra("isSaveDraft", true);
            ArrayList arrayList = this.f62537b;
            if (arrayList != null) {
                intent.putExtra("listAttachment", arrayList);
            }
            ArrayList arrayList2 = this.f62538c;
            if (arrayList2 != null) {
                intent.putExtra("pictureList", arrayList2);
            }
            intent.putExtra(C10883e.f36843a, C10883e.f36814A);
            int i11 = AttentionDynamicListFragment.this.f62467F;
            if (i11 != 3) {
                intent.putExtra("loadType", i11);
                AttentionDynamicListFragment.this.startActivityForResult(intent, CreateNoteFragment.f63269f2);
            } else {
                intent.putExtra("showNoteDetail", true);
                intent.putExtra("loadType", 3);
                AttentionDynamicListFragment.this.startActivity(intent);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$d */
    public class ViewOnClickListenerC17415d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62540a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f62541b;

        public ViewOnClickListenerC17415d(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f62540a = val$pw;
            this.f62541b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62540a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62540a.dismiss();
            }
            AttentionDynamicListFragment.this.m67818Ab(this.f62541b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$d0 */
    public class C17416d0 implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f62543a;

        public C17416d0(final NoteInfo val$noteInfo) {
            this.f62543a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3)) {
                AttentionDynamicListFragment.this.m67878Yb(this.f62543a);
            } else {
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, AttentionDynamicListFragment.this.getString(C8207R.string.forward_note_sync_message)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$e */
    public class ViewOnClickListenerC17417e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62545a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f62546b;

        public ViewOnClickListenerC17417e(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f62545a = val$pw;
            this.f62546b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f62545a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f62545a.dismiss();
            }
            AttentionDynamicListFragment.this.m67939zb(this.f62546b.getNote());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$e0 */
    public class DialogInterfaceOnClickListenerC17418e0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f62548a;

        public DialogInterfaceOnClickListenerC17418e0(final Topic4Newest val$topic4Newest) {
            this.f62548a = val$topic4Newest;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AttentionDynamicListFragment.this.m67886bc(this.f62548a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$f */
    public class ViewOnTouchListenerC17419f implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f62550a;

        /* renamed from: b */
        public final /* synthetic */ int f62551b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f62552c;

        public ViewOnTouchListenerC17419f(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f62550a = val$finalW;
            this.f62551b = val$finalH;
            this.f62552c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f62550a;
            int i12 = this.f62551b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f62552c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f62552c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f62552c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f62552c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$f0 */
    public class DialogInterfaceOnClickListenerC17420f0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f62554a;

        public DialogInterfaceOnClickListenerC17420f0(final NoteInfo val$mNote) {
            this.f62554a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AttentionDynamicListFragment.this.m67881Zb(this.f62554a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$g */
    public class C17421g implements Observer<Note> {
        public C17421g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note != null) {
                Intent intent = new Intent(AttentionDynamicListFragment.this.f62480R, (Class<?>) MoveFolderActivity.class);
                intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
                AttentionDynamicListFragment.this.startActivityForResult(intent, 662);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$g0 */
    public class ViewOnClickListenerC17422g0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f62557a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f62558b;

        public ViewOnClickListenerC17422g0(final DynamicDataInfo val$mNoteInfo, final PopupWindow val$popupWindow) {
            this.f62557a = val$mNoteInfo;
            this.f62558b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttentionDynamicListFragment.this.m67934xb(this.f62557a);
            this.f62558b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$h */
    public class DialogInterfaceOnClickListenerC17423h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f62560a;

        public DialogInterfaceOnClickListenerC17423h(final DynamicDataInfo val$dynamicDataInfo) {
            this.f62560a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AttentionDynamicListFragment.this.m67894fb(this.f62560a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$h0 */
    public class ViewOnClickListenerC17424h0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62562a;

        public ViewOnClickListenerC17424h0(final PopupWindow val$popupWindow) {
            this.f62562a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f62562a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$i */
    public class DialogInterfaceOnClickListenerC17425i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f62564a;

        public DialogInterfaceOnClickListenerC17425i(final DynamicDataInfo val$dynamicDataInfo) {
            this.f62564a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            AttentionDynamicListFragment.this.m67892eb(this.f62564a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$i0 */
    public class ViewOnClickListenerC17426i0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f62566a;

        public ViewOnClickListenerC17426i0(final PopupWindow val$popupWindow) {
            this.f62566a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f62566a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$j */
    public class DialogInterfaceOnClickListenerC17427j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f62568a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f62569b;

        public DialogInterfaceOnClickListenerC17427j(final int val$type, final DynamicDataInfo val$dynamicDataInfo) {
            this.f62568a = val$type;
            this.f62569b = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f62568a != 1) {
                if (AttentionDynamicListFragment.this.f62475N.m98823k0(this.f62569b.getCreateId())) {
                    AttentionDynamicListFragment.this.m67955Wb(this.f62569b.getCreateId(), false);
                    return;
                } else {
                    AttentionDynamicListFragment.this.m67910nb(this.f62569b);
                    return;
                }
            }
            Group4Newest circle = this.f62569b.getCircle();
            if (circle == null || circle.getAttention() != 1) {
                AttentionDynamicListFragment.this.m67866Ta(this.f62569b);
            } else {
                AttentionDynamicListFragment.this.m67871Vb(this.f62569b, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$j0 */
    public class C17428j0 implements BaseQuickAdapter.InterfaceC5635k {
        public C17428j0() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5635k
        /* renamed from: a */
        public void mo18645a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
            Parcelable parcelable;
            if (CommonUtils.isFastClick(1000L) || C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R) || (parcelable = (Parcelable) baseQuickAdapter.getItem(i11)) == null) {
                return;
            }
            if (parcelable instanceof DynamicDataInfo) {
                AttentionDynamicListFragment.this.m67890dc((DynamicDataInfo) parcelable, 1);
            } else if (parcelable instanceof DynamicRecommend) {
                AttentionDynamicListFragment.this.m67833Fb((DynamicRecommend) parcelable);
            } else if (parcelable instanceof DynamicRecommendList) {
                return;
            }
            if (!C26117w.m106867s(AttentionDynamicListFragment.this.f62521v)) {
                EventBus.getDefault().post(new C33064b(AttentionDynamicListFragment.this.f62480R));
            }
            if (AttentionDynamicListFragment.this.f62481S != null) {
                AttentionDynamicListFragment.this.f62481S.mo914w8();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$k */
    public class C17429k extends C24062c0 {
        public C17429k() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            AttentionDynamicListFragment.this.m67942Lb();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            AttentionDynamicListFragment.this.m67942Lb();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$k0 */
    public class C17430k0 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f62573a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(AttentionDynamicListFragment.this.f62480R, args, String.class);
            }
            return null;
        }

        public C17430k0(DynamicDataInfo dynamicDataInfo) {
            this.f62573a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            AttentionDynamicListFragment.this.f62517r.destroyLoader(6);
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            String errorMsg = "";
            if (data == null || data.getResult() != 1) {
                if (data != null && !C26117w.m106867s(data.getErrorMsg())) {
                    errorMsg = data.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，关闭动态中该内容失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < AttentionDynamicListFragment.this.f62505i.size()) {
                Parcelable parcelable = (Parcelable) AttentionDynamicListFragment.this.f62505i.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && C26117w.m106852d(dynamicDataInfo.getCircle().getId(), this.f62573a.getCircle().getId())) {
                        AttentionDynamicListFragment.this.f62505i.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!AttentionDynamicListFragment.this.f62505i.isEmpty()) {
                AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
                return;
            }
            AttentionDynamicListFragment.this.f62505i = new ArrayList();
            AttentionDynamicListFragment.this.f62518s.m18528E1(AttentionDynamicListFragment.this.f62505i);
            AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
            attentionDynamicListFragment.f62525z = 1;
            attentionDynamicListFragment.f62461A = 0;
            AttentionDynamicListFragment.this.f62492Z = 1;
            AttentionDynamicListFragment.this.f62518s.m71089e2(true);
            AttentionDynamicListFragment.this.f62473L = "";
            AttentionDynamicListFragment.this.f62472K = "";
            AttentionDynamicListFragment.this.m67945Pb("--------CancelGroupVisibleCallback-----------");
            AttentionDynamicListFragment.this.m67922tb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$l */
    public class C17431l extends C17328d {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$l$a */
        public class a implements Observer<NoteBook> {

            /* renamed from: a */
            public final /* synthetic */ DynamicDataInfo f62576a;

            public a(final DynamicDataInfo val$mNoteInfo) {
                this.f62576a = val$mNoteInfo;
            }

            @Override // androidx.lifecycle.Observer
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(NoteBook noteBook) {
                if (noteBook == null) {
                    AttentionDynamicListFragment.this.m67874Xa(this.f62576a);
                } else if (noteBook.getCategory() == 5) {
                    AttentionDynamicListFragment.this.m67827Db(this.f62576a);
                } else {
                    NoteListResultFragment.m70746Ya(AttentionDynamicListFragment.this.f62480R, noteBook);
                }
            }
        }

        public C17431l() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: A */
        public void mo67080A(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67839Hb(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: B */
        public void mo67081B(NoteInfo noteInfo) {
            AttentionDynamicListFragment.this.m67842Ib(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: b */
        public void mo67083b(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67943Oa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: c */
        public void mo67084c(DynamicDataInfo dynamicDataInfo, boolean isFocus) {
            AttentionDynamicListFragment.this.m67946Qa(dynamicDataInfo, isFocus);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: d */
        public void mo67085d(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67946Qa(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: e */
        public void mo67086e(DynamicDataInfo mNoteInfo) {
            AttentionDynamicListFragment.this.m67931wb(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: f */
        public void mo67087f(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67874Xa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: g */
        public void mo67088g(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            AttentionDynamicListFragment.this.m67954Wa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: h */
        public void mo67089h(String notebookCid, String notebookName) {
            AttentionDynamicListFragment.this.m67877Ya(notebookCid, notebookName);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: m */
        public void mo67094m(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            AttentionDynamicListFragment.this.m67883ab(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: n */
        public void mo67095n(DynamicDataInfo mNoteInfo) {
            AttentionDynamicListFragment.this.m67971yb(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: o */
        public void mo67096o(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67818Ab(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: r */
        public void mo67099r(DynamicDataInfo mNoteInfo, View view) {
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R)) {
                return;
            }
            int type = mNoteInfo.getType();
            if (type == 1 || type == 2) {
                AttentionDynamicListFragment.this.m67836Gb(mNoteInfo, view, type);
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: x */
        public void mo67105x(DynamicDataInfo mNoteInfo, View v11) {
            AttentionDynamicListFragment.this.m67821Bb(mNoteInfo, v11);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: z */
        public void mo67107z(DynamicDataInfo dynamicDataInfo) {
            AttentionDynamicListFragment.this.m67875Xb(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: w */
        public void mo67104w(DynamicDataInfo mNoteInfo) {
            String notebookCid;
            if (mNoteInfo.getNote() != null && mNoteInfo.getNote().getParent() != null && mNoteInfo.getNote().getParent().getCategory() == 5) {
                AttentionDynamicListFragment.this.m67827Db(mNoteInfo);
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
                AttentionDynamicListFragment.this.m67830Eb();
            } else {
                C32825f.m133578j().m133594m(AttentionDynamicListFragment.this.getContext().getApplicationContext(), notebookCid).observe(AttentionDynamicListFragment.this, new a(mNoteInfo));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$l0 */
    public class C17432l0 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f62578a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(AttentionDynamicListFragment.this.f62480R, args, String.class);
            }
            return null;
        }

        public C17432l0(DynamicDataInfo dynamicDataInfo) {
            this.f62578a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            AttentionDynamicListFragment.this.f62517r.destroyLoader(5);
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, data.getMsg()).m23623s();
            AttentionDynamicListFragment.this.f62505i.remove(this.f62578a);
            AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
            AttentionDynamicListFragment.this.m67899hc();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$m */
    public class C17433m implements C15859d2.b {

        /* renamed from: a */
        public final /* synthetic */ DynamicGroup f62580a;

        public C17433m(final DynamicGroup val$dynamicGroup) {
            this.f62580a = val$dynamicGroup;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() {
            this.f62580a.setJoin(true);
            AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
            GroupManager.m53092I(AttentionDynamicListFragment.this.getActivity()).m53128Y(AttentionDynamicListFragment.this.getActivity(), GroupManager.LoadMode.REFRESH);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
            if (!C26117w.m106867s(failedMessage)) {
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, failedMessage).m23623s();
            }
            if (failedMessage.equals("已加入过该小组") && !this.f62580a.isJoin()) {
                this.f62580a.setJoin(true);
                AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: a */
        public void mo53604a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onFinish() {
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$m0 */
    public class C17434m0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public ContactPersonInfo f62582a;

        public C17434m0(ContactPersonInfo personInfo) {
            this.f62582a = personInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            AttentionDynamicListFragment.this.f62517r.destroyLoader(33);
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            String errorMsg = "";
            if (data == null || data.getResult() != 1) {
                if (data != null && !C26117w.m106867s(data.getErrorMsg())) {
                    errorMsg = data.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, errorMsg).m23623s();
                return;
            }
            if (this.f62582a.getTopsign() == 1) {
                AttentionDynamicListFragment.this.f62475N.m98845z(this.f62582a.getUid());
            } else {
                AttentionDynamicListFragment.this.f62475N.m98775D0(this.f62582a.getUid());
            }
            AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
            int i11 = attentionDynamicListFragment.f62467F;
            if (i11 != 6 && i11 != 7) {
                attentionDynamicListFragment.f62518s.notifyDataSetChanged();
                return;
            }
            attentionDynamicListFragment.f62505i = new ArrayList();
            AttentionDynamicListFragment.this.f62518s.m18528E1(AttentionDynamicListFragment.this.f62505i);
            AttentionDynamicListFragment attentionDynamicListFragment2 = AttentionDynamicListFragment.this;
            attentionDynamicListFragment2.f62525z = 1;
            attentionDynamicListFragment2.f62518s.m71089e2(true);
            AttentionDynamicListFragment.this.f62461A = 0;
            AttentionDynamicListFragment.this.f62472K = "";
            AttentionDynamicListFragment.this.f62473L = "";
            AttentionDynamicListFragment.this.m67945Pb("--------SetSpecialFocusCallBack-----------");
            AttentionDynamicListFragment.this.m67922tb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 33) {
                return new MsgLoader(AttentionDynamicListFragment.this.f62480R, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$n */
    public class C17435n implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f62584a;

        public C17435n(final DynamicDataInfo val$dynamicDataInfo) {
            this.f62584a = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object object) {
            EventBus.getDefault().post(new C32625w(this.f62584a.getNote()));
            C17373o.m67576n(AttentionDynamicListFragment.this.f62480R).m67579j(this.f62584a.getNote().getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$n0 */
    public class C17436n0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f62586a;

        /* renamed from: b */
        public Boolean f62587b;

        public C17436n0(DynamicDataInfo dynamicDataInfo, Boolean add) {
            this.f62586a = dynamicDataInfo;
            this.f62587b = add;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> tMsg) {
            AttentionDynamicListFragment.this.f62517r.destroyLoader(34);
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            String errorMsg = "";
            if (tMsg == null || tMsg.getResult() != 1) {
                if (tMsg != null && !C26117w.m106867s(tMsg.getErrorMsg())) {
                    errorMsg = tMsg.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "加载失败了，稍候再试吧";
                }
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, errorMsg).m23623s();
                return;
            }
            boolean zBooleanValue = this.f62587b.booleanValue();
            for (Parcelable parcelable : AttentionDynamicListFragment.this.f62505i) {
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && dynamicDataInfo.getCircle().getId().equals(this.f62586a.getCircle().getId())) {
                        dynamicDataInfo.getCircle().setAttention(zBooleanValue ? 1 : 0);
                    }
                }
            }
            AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
            int i11 = attentionDynamicListFragment.f62467F;
            if (i11 != 6 && i11 != 7) {
                attentionDynamicListFragment.f62518s.notifyDataSetChanged();
                return;
            }
            attentionDynamicListFragment.f62505i = new ArrayList();
            AttentionDynamicListFragment.this.f62518s.m18528E1(AttentionDynamicListFragment.this.f62505i);
            AttentionDynamicListFragment attentionDynamicListFragment2 = AttentionDynamicListFragment.this;
            attentionDynamicListFragment2.f62525z = 1;
            attentionDynamicListFragment2.f62518s.m71089e2(true);
            AttentionDynamicListFragment.this.f62461A = 0;
            AttentionDynamicListFragment.this.f62473L = "";
            AttentionDynamicListFragment.this.f62472K = "";
            AttentionDynamicListFragment.this.m67945Pb("--------SetSpecialFocusGroupCallBack-----------");
            AttentionDynamicListFragment.this.m67922tb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 34) {
                return new MsgLoader(AttentionDynamicListFragment.this.f62480R, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$o */
    public class RunnableC17437o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Uri val$videoUri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$o$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Attachment val$attachment;

            public a(final Attachment val$attachment) {
                this.val$attachment = val$attachment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (this.val$attachment != null) {
                    ArrayList<Attachment> arrayList = new ArrayList<>();
                    arrayList.add(this.val$attachment);
                    AttentionDynamicListFragment.this.m67956bb("camera", arrayList, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC17437o(final Uri val$videoUri) {
            this.val$videoUri = val$videoUri;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            AttentionDynamicListFragment.this.f62462B.post(new a(C22795t0.m91471a(AttentionDynamicListFragment.this.getContext(), this.val$videoUri)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$o0 */
    public class C17438o0 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f62589a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new MsgLoader(AttentionDynamicListFragment.this.f62480R, args, String.class);
            }
            return null;
        }

        public C17438o0(DynamicDataInfo dynamicDataInfo) {
            this.f62589a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            AttentionDynamicListFragment.this.f62517r.destroyLoader(2);
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            String errorMsg = "";
            if (data == null || data.getResult() != 1) {
                if (data != null && !C26117w.m106867s(data.getErrorMsg())) {
                    errorMsg = data.getErrorMsg();
                }
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "关闭失败了,请重试";
                }
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < AttentionDynamicListFragment.this.f62505i.size()) {
                Parcelable parcelable = (Parcelable) AttentionDynamicListFragment.this.f62505i.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), this.f62589a.getNote().getCreaterPuid())) {
                        AttentionDynamicListFragment.this.f62505i.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!AttentionDynamicListFragment.this.f62505i.isEmpty()) {
                AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
                return;
            }
            AttentionDynamicListFragment.this.f62505i = new ArrayList();
            AttentionDynamicListFragment.this.f62518s.m18528E1(AttentionDynamicListFragment.this.f62505i);
            AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
            attentionDynamicListFragment.f62525z = 1;
            attentionDynamicListFragment.f62492Z = 1;
            AttentionDynamicListFragment.this.f62518s.m71089e2(true);
            AttentionDynamicListFragment.this.f62461A = 0;
            AttentionDynamicListFragment.this.f62473L = "";
            AttentionDynamicListFragment.this.f62472K = "";
            AttentionDynamicListFragment.this.m67945Pb("--------ShieldHisNoteCallBack-----------");
            AttentionDynamicListFragment.this.m67922tb();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$p */
    public class C17439p implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ String f62591a;

        public C17439p(final String val$cid) {
            this.f62591a = val$cid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null) {
                return;
            }
            Iterator it = AttentionDynamicListFragment.this.f62505i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable parcelable = (Parcelable) it.next();
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 2) {
                        NoteInfo note2 = dynamicDataInfo.getNote();
                        if (C26117w.m106852d(note2.getCid(), this.f62591a)) {
                            note2.setEditorData(note.getEditorData());
                            note2.setAttachment(note.getAttachment());
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$p0 */
    public final class C17440p0 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {
        public C17440p0() {
        }

        public /* synthetic */ C17440p0(AttentionDynamicListFragment attentionDynamicListFragment, C17429k c17429k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            NoteInfo note;
            AttentionDynamicListFragment.this.f62517r.destroyLoader(18);
            if (data == null || data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            int type = msg.getType();
            for (Parcelable parcelable : AttentionDynamicListFragment.this.f62505i) {
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 2 && dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && msg.getNote() != null && C26117w.m106852d(note.getCid(), msg.getNote().getCid())) {
                        msg.getNote().setFlowerData(dynamicDataInfo.getNote().getFlowerData());
                        msg.getNote().setOpenedState(dynamicDataInfo.getNote().getOpenedState());
                        dynamicDataInfo.setNote(msg.getNote());
                        if (AttentionDynamicListFragment.this.f62518s != null) {
                            AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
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
                return new MsgLoader(AttentionDynamicListFragment.this.f62480R, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$q */
    public class ViewOnClickListenerC17441q implements View.OnClickListener {
        public ViewOnClickListenerC17441q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttentionDynamicListFragment.this.m67961fc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$q0 */
    public final class C17442q0 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {

        /* renamed from: a */
        public String f62595a;

        public C17442q0(String id2) {
            this.f62595a = id2;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            Topic4Newest topic;
            AttentionDynamicListFragment.this.f62517r.destroyLoader(19);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null || msg.getTopic() == null || msg.getCircle() == null) {
                return;
            }
            int type = msg.getType();
            for (int i11 = 0; i11 < AttentionDynamicListFragment.this.f62505i.size(); i11++) {
                Parcelable parcelable = (Parcelable) AttentionDynamicListFragment.this.f62505i.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 1 && dynamicDataInfo.getType() == 1 && (topic = dynamicDataInfo.getTopic()) != null) {
                        if (C26117w.m106852d(this.f62595a, topic.getId() + "")) {
                            AttentionDynamicListFragment.this.f62505i.remove(parcelable);
                            AttentionDynamicListFragment.this.f62505i.add(i11, msg);
                            if (AttentionDynamicListFragment.this.f62518s != null) {
                                AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<DynamicDataInfo>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 19) {
                return new MsgLoader(AttentionDynamicListFragment.this.f62480R, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$r */
    public class C17443r extends RecyclerView.OnScrollListener {
        public C17443r() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            AttentionDynamicListFragment.this.m67928vb();
            if (newState == 1) {
                C6414o.m23258P();
            }
            if (AttentionDynamicListFragment.this.f62481S != null && newState != 0) {
                C8162a.m31301a(AttentionDynamicListFragment.this.getActivity().getCurrentFocus());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            if (AttentionDynamicListFragment.this.f62503g1.mo90271i(AttentionDynamicListFragment.this.f62474M)) {
                if (AttentionDynamicListFragment.this.f62502f1 == 0) {
                    AttentionDynamicListFragment.this.f62502f1 = 1;
                    EventBus.getDefault().post(new C32856b(true));
                    return;
                }
                return;
            }
            if (AttentionDynamicListFragment.this.f62502f1 == 1) {
                AttentionDynamicListFragment.this.f62502f1 = 0;
                EventBus.getDefault().post(new C32856b(false));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$s */
    public class ViewOnClickListenerC17444s implements View.OnClickListener {
        public ViewOnClickListenerC17444s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AttentionDynamicListFragment.this.m67961fc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$t */
    public class C17445t implements InterfaceC33815h {
        public C17445t() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            AttentionDynamicListFragment.this.m67941Kb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$u */
    public class C17446u implements C18593k.x<TDynamicRecommendData<DynamicRecommend>> {
        public C17446u() {
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: a */
        public void mo67987a(String tag) {
            if (C26117w.m106852d(AttentionDynamicListFragment.this.f62487W0, tag)) {
                AttentionDynamicListFragment.this.f62484V = false;
            }
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo67989c(@Nullable TDynamicRecommendData<DynamicRecommend> data, String tag, int mPage) throws InterruptedException {
            if (!C26117w.m106852d(AttentionDynamicListFragment.this.f62487W0, tag) || data == null || C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R)) {
                return;
            }
            AttentionDynamicListFragment.this.f62484V = true;
            if (data.getResult() == 1 && data.getData() != null) {
                String strM163454g = C40262a.m163454g(data);
                if (AttentionDynamicListFragment.f62444L1 != -1 && data.getData().getList() != null && !data.getData().getList().isEmpty() && !C26117w.m106867s(AttentionDynamicListFragment.f62443K1) && !C26117w.m106867s(AccountManager.m97946E().m97969F().getPuid()) && !C26117w.m106867s(strM163454g)) {
                    C17365g.m67503b(AttentionDynamicListFragment.this.f62480R).m67507e(AttentionDynamicListFragment.f62444L1, AttentionDynamicListFragment.f62443K1, 1, AccountManager.m97946E().m97969F().getPuid(), strM163454g);
                }
                AttentionDynamicListFragment.this.f62483U = data.getData();
                AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
                attentionDynamicListFragment.f62494a0 = attentionDynamicListFragment.f62483U.getPageCount();
                AttentionDynamicListFragment.this.m67862Ra();
                AttentionDynamicListFragment.m67865T9(AttentionDynamicListFragment.this);
                if (AttentionDynamicListFragment.this.f62492Z > AttentionDynamicListFragment.this.f62494a0) {
                    AttentionDynamicListFragment.this.f62492Z = 1;
                }
            }
            AttentionDynamicListFragment.this.f62518s.m71089e2(false);
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: b */
        public void mo67988b(Throwable t11, String tag) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$v */
    public class C17447v implements C18593k.x<TDataDynamicList<DynamicDataInfo>> {
        public C17447v() {
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: a */
        public void mo67987a(String tag) {
            if (C26117w.m106852d(AttentionDynamicListFragment.this.f62485V0, tag)) {
                AttentionDynamicListFragment.this.f62486W = false;
            }
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: b */
        public void mo67988b(Throwable t11, String tag) {
            if (C26117w.m106852d(AttentionDynamicListFragment.this.f62485V0, tag)) {
                AttentionDynamicListFragment.this.f62478P0.mo121849V();
                if (AttentionDynamicListFragment.this.f62497b1 != null) {
                    AttentionDynamicListFragment.this.f62497b1.mo89099b(true);
                }
                AttentionDynamicListFragment.this.f62519t.setVisibility(8);
                AttentionDynamicListFragment.this.m67928vb();
                C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, C41628a.m168537a(t11)).m23623s();
                AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                if (AttentionDynamicListFragment.this.f62518s == null || AttentionDynamicListFragment.this.f62518s.getItemCount() != 0) {
                    return;
                }
                AttentionDynamicListFragment.this.f62511l.setVisibility(0);
            }
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo67989c(@Nullable TDataDynamicList<DynamicDataInfo> data, String tag, int mPage) {
            if (C26117w.m106852d(AttentionDynamicListFragment.this.f62485V0, tag)) {
                if (data == null) {
                    AttentionDynamicListFragment.this.m67928vb();
                    AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                    if (AttentionDynamicListFragment.this.f62505i.size() == 0) {
                        AttentionDynamicListFragment.this.f62511l.setVisibility(0);
                    }
                    if (AttentionDynamicListFragment.this.f62476O || AttentionDynamicListFragment.this.f62505i.isEmpty()) {
                        C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, "加载失败").m23623s();
                        return;
                    }
                    return;
                }
                AttentionDynamicListFragment.this.f62478P0.mo121849V();
                if (AttentionDynamicListFragment.this.f62497b1 != null) {
                    AttentionDynamicListFragment.this.f62497b1.mo89099b(true);
                }
                AttentionDynamicListFragment.this.f62519t.setVisibility(8);
                AttentionDynamicListFragment.this.f62511l.setVisibility(8);
                int result = data.getResult();
                if (result == 1 && data.getData() != null) {
                    AttentionDynamicListFragment.this.m67945Pb("-----onChanged---------loadType==" + AttentionDynamicListFragment.this.f62467F + "----index_updateTime---" + AttentionDynamicListFragment.this.f62472K + "-------index_Id----" + AttentionDynamicListFragment.this.f62473L);
                    AttentionDynamicListFragment.this.m67958db(data, mPage);
                    return;
                }
                if (result == -2) {
                    AttentionDynamicListFragment.this.m67928vb();
                    AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                    if (AttentionDynamicListFragment.this.f62505i.size() == 0) {
                        AttentionDynamicListFragment.this.f62511l.setVisibility(0);
                        return;
                    }
                    return;
                }
                AttentionDynamicListFragment.this.m67928vb();
                AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                if (AttentionDynamicListFragment.this.f62505i.size() == 0) {
                    AttentionDynamicListFragment.this.f62511l.setVisibility(0);
                }
                String errorMsg = data.getErrorMsg();
                String str = C26117w.m106865q(errorMsg) ? "加载失败" : errorMsg;
                if (AttentionDynamicListFragment.this.f62476O || AttentionDynamicListFragment.this.f62505i.isEmpty()) {
                    C6518a.m23606k(AttentionDynamicListFragment.this.f62480R, str).m23623s();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$w */
    public class C17448w implements InterfaceC40499d<List<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f62602a;

        /* renamed from: b */
        public final /* synthetic */ TDataDynamicList f62603b;

        public C17448w(final int val$mPage, final TDataDynamicList val$data) {
            this.f62602a = val$mPage;
            this.f62603b = val$data;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<DynamicDataInfo> list) {
            if (C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R)) {
                return;
            }
            if (this.f62602a == 1) {
                AttentionDynamicListFragment.this.m67945Pb("-----onChanged----------------mNoteList.clear2();--------------");
                AttentionDynamicListFragment.this.f62505i.clear();
                if (AttentionDynamicListFragment.this.f62467F == 1 && this.f62603b.getData().getJudgeAttention() == 1 && !C26117w.m106867s(this.f62603b.getData().getMsg()) && AttentionDynamicListFragment.this.f62481S == null) {
                    AttentionDynamicListFragment.this.f62501e1.setText(this.f62603b.getData().getMsg());
                    AttentionDynamicListFragment.this.f62500d1.setVisibility(0);
                    AttentionDynamicListFragment.this.f62518s.m71095k2(true);
                } else {
                    AttentionDynamicListFragment.this.f62518s.m71095k2(false);
                    AttentionDynamicListFragment.this.f62500d1.setVisibility(8);
                }
            }
            AttentionDynamicListFragment.this.f62509k.setVisibility(8);
            AttentionDynamicListFragment.this.f62476O = true;
            AttentionDynamicListFragment.this.f62472K = this.f62603b.getData().getIndex_updateTime() + "";
            AttentionDynamicListFragment.this.f62498c0 = this.f62603b.getData().getWordSegmentation();
            AttentionDynamicListFragment.this.f62473L = this.f62603b.getData().getIndex_Id() + "";
            if (AttentionDynamicListFragment.this.f62481S == null) {
                AttentionDynamicListFragment.this.m67855Nb(list);
            } else if (list != null && !list.isEmpty()) {
                AttentionDynamicListFragment.this.f62505i.addAll(list);
            }
            AttentionDynamicListFragment.this.f62486W = true;
            if (this.f62602a == 3) {
                AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
                attentionDynamicListFragment.f62461A = attentionDynamicListFragment.f62505i.size();
            }
            AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
            AttentionDynamicListFragment attentionDynamicListFragment2 = AttentionDynamicListFragment.this;
            if (attentionDynamicListFragment2.f62467F == 12) {
                if (attentionDynamicListFragment2.f62481S == null) {
                    if (AttentionDynamicListFragment.this.f62505i.size() >= this.f62603b.getData().getAllCount()) {
                        AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                        AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                    } else {
                        AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                        AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
                    }
                } else if (this.f62603b.getData().getPage() >= this.f62603b.getData().getPageCount()) {
                    AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                    AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                } else {
                    AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                    AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
                }
            } else if (attentionDynamicListFragment2.f62472K.equals("-1")) {
                AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
            } else {
                AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
            }
            AttentionDynamicListFragment.this.m67928vb();
            if (AttentionDynamicListFragment.this.f62505i.isEmpty()) {
                AttentionDynamicListFragment.this.f62519t.setVisibility(0);
                if (C26117w.m106867s(this.f62603b.getMsg())) {
                    AttentionDynamicListFragment.this.f62519t.setText(C8207R.string.has_no_data);
                } else {
                    AttentionDynamicListFragment.this.m67863Rb(this.f62603b.getMsg());
                }
            } else {
                AttentionDynamicListFragment.this.f62519t.setVisibility(8);
            }
            if (AttentionDynamicListFragment.this.f62481S == null) {
                AttentionDynamicListFragment.this.m67862Ra();
            }
            AttentionDynamicListFragment.this.f62525z = this.f62602a + 1;
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$x */
    public class C17449x implements InterfaceC40498c<List<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ TDataDynamicList f62605a;

        /* renamed from: b */
        public final /* synthetic */ int f62606b;

        public C17449x(final TDataDynamicList val$data, final int val$mPage) {
            this.f62605a = val$data;
            this.f62606b = val$mPage;
        }

        /* renamed from: a */
        public List<DynamicDataInfo> m67993a() {
            NoteInfo note;
            ArrayList<NoteImage> imgs;
            NoteImage noteImageM163666m;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<DynamicDataInfo> arrayList = new ArrayList<>();
            try {
                String strM163454g = C40262a.m163454g(this.f62605a);
                if (this.f62606b != -1 && AttentionDynamicListFragment.this.f62467F != -1 && this.f62605a.getData().getList() != null && !this.f62605a.getData().getList().isEmpty() && this.f62606b < 25 && AttentionDynamicListFragment.this.f62481S == null && !C26117w.m106867s(strM163454g)) {
                    C17365g c17365gM67503b = C17365g.m67503b(AttentionDynamicListFragment.this.f62480R);
                    AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
                    c17365gM67503b.m67507e(attentionDynamicListFragment.f62467F, attentionDynamicListFragment.f62468G, this.f62606b, AccountManager.m97946E().m97969F().getPuid(), strM163454g);
                }
                arrayList = this.f62605a.getData().getList();
                if (AttentionDynamicListFragment.this.f62481S == null && arrayList != null && !arrayList.isEmpty()) {
                    for (DynamicDataInfo dynamicDataInfo : arrayList) {
                        if (dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && C26117w.m106852d(note.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) && (imgs = note.getImgs()) != null && !imgs.isEmpty()) {
                            Iterator<NoteImage> it = imgs.iterator();
                            while (it.hasNext()) {
                                NoteImage next = it.next();
                                if (C26117w.m106867s(next.getLocalPath()) && (noteImageM163666m = C40302u.m163653k(AttentionDynamicListFragment.this.f62480R).m163666m(next.getCode())) != null) {
                                    next.setLocalPath(noteImageM163666m.getLocalPath());
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<DynamicDataInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<DynamicDataInfo> listM67993a = m67993a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67993a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$y */
    public class C17450y implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f62608a;

        /* renamed from: b */
        public final /* synthetic */ Class f62609b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C17450y(final Type[] val$args, final Class val$raw) {
            this.f62608a = val$args;
            this.f62609b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f62608a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f62609b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.AttentionDynamicListFragment$z */
    public class C17451z implements InterfaceC40499d<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f62610a;

        public C17451z(final int val$dynamicType) {
            this.f62610a = val$dynamicType;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataDynamicList<DynamicDataInfo> dynamicList) {
            if (C26119y.m106919e0(AttentionDynamicListFragment.this.f62480R)) {
                return;
            }
            AttentionDynamicListFragment.this.f62478P0.mo121849V();
            if (AttentionDynamicListFragment.this.f62497b1 != null) {
                AttentionDynamicListFragment.this.f62497b1.mo89099b(true);
            }
            if (AttentionDynamicListFragment.this.f62476O && C33960f.m137136l(AttentionDynamicListFragment.this.f62480R)) {
                return;
            }
            AttentionDynamicListFragment attentionDynamicListFragment = AttentionDynamicListFragment.this;
            if (attentionDynamicListFragment.f62525z > 25) {
                return;
            }
            if (dynamicList == null) {
                attentionDynamicListFragment.f62507j.m131332o(false, false);
                AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                AttentionDynamicListFragment.this.m67928vb();
                if (AttentionDynamicListFragment.this.f62505i.isEmpty() && !C33960f.m137136l(AttentionDynamicListFragment.this.f62480R)) {
                    AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                    AttentionDynamicListFragment.this.f62511l.setVisibility(0);
                    return;
                }
                return;
            }
            if (dynamicList.getResult() == 1) {
                AttentionDynamicListFragment.this.f62509k.setVisibility(8);
                AttentionDynamicListFragment.this.f62511l.setVisibility(8);
                AttentionDynamicListFragment attentionDynamicListFragment2 = AttentionDynamicListFragment.this;
                if (attentionDynamicListFragment2.f62525z == 1) {
                    attentionDynamicListFragment2.f62505i.clear();
                    if (AttentionDynamicListFragment.this.f62467F == 1 && dynamicList.getData().getJudgeAttention() == 1 && !C26117w.m106867s(dynamicList.getData().getMsg()) && AttentionDynamicListFragment.this.f62481S == null) {
                        AttentionDynamicListFragment.this.f62501e1.setText(dynamicList.getData().getMsg());
                        AttentionDynamicListFragment.this.f62500d1.setVisibility(0);
                        AttentionDynamicListFragment.this.f62518s.m71095k2(true);
                    } else {
                        AttentionDynamicListFragment.this.f62500d1.setVisibility(8);
                        AttentionDynamicListFragment.this.f62518s.m71095k2(false);
                    }
                }
                List<DynamicDataInfo> list = dynamicList.getData().getList();
                AttentionDynamicListFragment.this.m67944Ob(list);
                AttentionDynamicListFragment attentionDynamicListFragment3 = AttentionDynamicListFragment.this;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("-----loadLocalCache---------tempList==");
                sb2.append(list == null ? 0 : list.size());
                attentionDynamicListFragment3.m67945Pb(sb2.toString());
                AttentionDynamicListFragment attentionDynamicListFragment4 = AttentionDynamicListFragment.this;
                if (attentionDynamicListFragment4.f62525z == 3) {
                    attentionDynamicListFragment4.f62461A = attentionDynamicListFragment4.f62505i.size();
                }
                TDynamicRecommendData<DynamicRecommend> tDynamicRecommendData = dynamicList.gettDynamicRecommendData();
                if (tDynamicRecommendData != null && this.f62610a == 1 && AttentionDynamicListFragment.this.f62525z == 1 && tDynamicRecommendData.getData() != null) {
                    AttentionDynamicListFragment.this.m67949Sb(tDynamicRecommendData.getData());
                }
                AttentionDynamicListFragment.this.f62518s.notifyDataSetChanged();
                AttentionDynamicListFragment.this.f62472K = dynamicList.getData().getIndex_updateTime() + "";
                AttentionDynamicListFragment.this.f62473L = dynamicList.getData().getIndex_Id() + "";
                AttentionDynamicListFragment.this.m67945Pb("-----loadLocalCache---------loadType==" + AttentionDynamicListFragment.this.f62467F + "----index_updateTime---" + AttentionDynamicListFragment.this.f62472K + "-------index_Id----" + AttentionDynamicListFragment.this.f62473L);
                AttentionDynamicListFragment attentionDynamicListFragment5 = AttentionDynamicListFragment.this;
                if (attentionDynamicListFragment5.f62467F == 12) {
                    if (attentionDynamicListFragment5.f62481S == null) {
                        if (AttentionDynamicListFragment.this.f62505i.size() >= dynamicList.getData().getAllCount()) {
                            AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                            AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                        } else {
                            AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                            AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
                        }
                    } else if (dynamicList.getData().getPage() >= dynamicList.getData().getPageCount()) {
                        AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                        AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                    } else {
                        AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                        AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
                    }
                } else if (attentionDynamicListFragment5.f62472K.equals("-1")) {
                    AttentionDynamicListFragment.this.f62507j.m131332o(false, false);
                    AttentionDynamicListFragment.this.f62495a1.mo31685g(false, false);
                } else {
                    AttentionDynamicListFragment.this.f62507j.m131332o(false, true);
                    AttentionDynamicListFragment.this.f62495a1.mo31685g(false, true);
                }
                AttentionDynamicListFragment.this.m67928vb();
                AttentionDynamicListFragment.this.f62525z++;
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* renamed from: Kb */
    public void m67941Kb() {
        this.f62525z = 1;
        this.f62461A = 0;
        this.f62472K = "";
        this.f62473L = "";
        this.f62492Z = 1;
        this.f62518s.m71089e2(true);
        if (this.f62488X == 200000001) {
            this.f62488X = 5;
        } else {
            this.f62488X = 200000001;
        }
        this.f62517r.destroyLoader(88);
        this.f62483U = null;
        m67945Pb("--------refreshData-----------");
        m67922tb();
    }

    /* renamed from: ob */
    public void m67969ob() {
        NoteGroup noteGroup;
        this.f62467F = 1;
        if (getArguments() == null || (noteGroup = (NoteGroup) getArguments().getParcelable(C17345q.f61972d)) == null) {
            return;
        }
        this.f62467F = noteGroup.getId();
        this.f62468G = noteGroup.getGroupId();
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Bb */
    public void m67821Bb(final DynamicDataInfo mNoteInfo, View v11) {
        View viewInflate = LayoutInflater.from(this.f62480R).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -1, -1);
        TextView textView = (TextView) viewInflate.findViewById(C8207R.id.tvAddAttention);
        TextView textView2 = (TextView) viewInflate.findViewById(C8207R.id.tvShield);
        TextView textView3 = (TextView) viewInflate.findViewById(C8207R.id.tvCancel);
        viewInflate.findViewById(C8207R.id.llReport);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.rlpop);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.llShield);
        textView.setVisibility(8);
        if (mNoteInfo.getType() == 1) {
            textView2.setText("不显示该小组动态");
        } else {
            textView2.setText("不显示Ta的动态");
        }
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC17422g0(mNoteInfo, popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC17424h0(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC17426i0(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: Cb */
    private void m67824Cb(DynamicDataInfo noteInfo, int openType) {
        NoteInfo note;
        LastReply lastReply;
        String str;
        String str2;
        int type = noteInfo.getType();
        if (openType == 1) {
            if (type == 2) {
                C16351k.m63141b("openNote", "点击笔记，开始初始化页面");
                NoteInfo note2 = noteInfo.getNote();
                Intent intent = new Intent(this.f62480R, (Class<?>) ShowNoteActivity.class);
                intent.putExtra("enterMarkType", 3);
                intent.putExtra("noteId", note2.getCid());
                intent.putExtra("canClickTitle", true);
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note2.isCooperateNote());
                if (noteInfo.getIsRecom() == 1) {
                    intent.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent.putExtra("createrId", note2.getCreaterId());
                intent.putExtra("createrPuId", note2.getCreaterPuid());
                intent.putExtra("notebookCid", note2.getNotebookCid());
                if (TextUtils.isEmpty(note2.getNotebookName())) {
                    note2.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                if (this.f62467F == 3) {
                    intent.putExtra("showNoteDetail", true);
                }
                intent.putExtra("loadType", this.f62467F);
                intent.putExtra("notebookName", note2.getNotebookName());
                startActivity(intent);
                return;
            }
            if (type == 1) {
                Topic4Newest topic = noteInfo.getTopic();
                Group group = new Group();
                group.setId(topic.getCircleId() + "");
                group.setName(topic.getCircleName());
                if (noteInfo.getCircle() != null) {
                    group.setBbsid(topic.getBbsid());
                }
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                if (noteInfo.getIsRecom() == 1) {
                    topicArgsBean.setExtraFrom(C10883e.f36893z);
                } else {
                    topicArgsBean.setExtraFrom(C10883e.f36814A);
                }
                C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
                Bundle bundle = new Bundle();
                C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
                bundle.putLong("topicId", noteInfo.getTopic().getId());
                bundle.putString("groupId", noteInfo.getTopic().getCircleId() + "");
                bundle.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
                if (noteInfo.getCircle() != null) {
                    bundle.putString("groupBBSId", noteInfo.getCircle().getBbsid());
                }
                bundle.putInt("from", 5);
                if (noteInfo.getIsRecom() == 1) {
                    bundle.putInt(C10883e.f36843a, C10883e.f36893z);
                } else {
                    bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                }
                Intent intent2 = new Intent(this.f62480R, (Class<?>) TopicBodyActivity.class);
                intent2.putExtra("args", bundle);
                startActivityForResult(intent2, 62228);
                return;
            }
            return;
        }
        if (openType == 2) {
            if (type != 1) {
                if (type == 2) {
                    NoteInfo note3 = noteInfo.getNote();
                    Intent intent3 = new Intent(this.f62480R, (Class<?>) ShowNoteActivity.class);
                    intent3.putExtra("enterMarkType", 3);
                    intent3.putExtra("noteId", note3.getCid());
                    intent3.putExtra("canClickTitle", true);
                    intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, note3.isCooperateNote());
                    if (noteInfo.getIsRecom() == 1) {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36893z);
                    } else {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36814A);
                    }
                    if (this.f62467F == 3) {
                        intent3.putExtra("showNoteDetail", true);
                        str2 = "loadType";
                        intent3.putExtra(str2, 3);
                    } else {
                        str2 = "loadType";
                    }
                    intent3.putExtra(str2, this.f62467F);
                    intent3.putExtra("createrPuId", note3.getCreaterPuid());
                    intent3.putExtra("createrId", note3.getCreaterId());
                    intent3.putExtra("notebookCid", note3.getNotebookCid());
                    intent3.putExtra("notebookName", note3.getNotebookName());
                    intent3.putExtra("isScrollToReply", true);
                    this.f62480R.startActivity(intent3);
                    return;
                }
                return;
            }
            Topic4Newest topic2 = noteInfo.getTopic();
            Group group2 = new Group();
            group2.setId(topic2.getCircleId() + "");
            group2.setName(topic2.getCircleName());
            if (noteInfo.getCircle() != null) {
                group2.setBbsid(topic2.getBbsid());
            }
            TopicArgsBean topicArgsBean2 = new TopicArgsBean(group2, topic2, 9);
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean2.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean2.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean2);
            Bundle bundle2 = new Bundle();
            C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
            bundle2.putLong("topicId", noteInfo.getTopic().getId());
            bundle2.putString("groupId", noteInfo.getTopic().getCircleId() + "");
            bundle2.putString(C14164z.f48667f, noteInfo.getTopic().getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle2.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle2.putInt("from", 9);
            if (noteInfo.getIsRecom() == 1) {
                bundle2.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle2.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent4 = new Intent(this.f62480R, (Class<?>) TopicBodyActivity.class);
            intent4.putExtra("args", bundle2);
            this.f62480R.startActivity(intent4);
            return;
        }
        if (openType == 3) {
            if (type != 1) {
                if (type != 2 || (lastReply = (note = noteInfo.getNote()).getLastReply()) == null) {
                    return;
                }
                Intent intent5 = new Intent(this.f62480R, (Class<?>) ShowNoteActivity.class);
                intent5.putExtra("enterMarkType", 3);
                intent5.putExtra("noteId", note.getCid());
                intent5.putExtra("canClickTitle", true);
                intent5.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
                intent5.putExtra("from", C10883e.f36823G);
                intent5.putExtra(C33668q.f128739i, lastReply.getReplyId());
                if (noteInfo.getIsRecom() == 1) {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                if (this.f62467F == 3) {
                    intent5.putExtra("showNoteDetail", true);
                    str = "loadType";
                    intent5.putExtra(str, 3);
                } else {
                    str = "loadType";
                }
                intent5.putExtra(str, this.f62467F);
                intent5.putExtra("createrPuId", note.getCreaterPuid());
                intent5.putExtra("createrId", note.getCreaterId());
                intent5.putExtra("notebookCid", note.getNotebookCid());
                intent5.putExtra("notebookName", note.getNotebookName());
                this.f62480R.startActivity(intent5);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f62456v1, "openDynamicInfo...openType 31");
            Topic4Newest topic3 = noteInfo.getTopic();
            LastReply lastReply2 = topic3.getLastReply();
            if (lastReply2 == null) {
                return;
            }
            Group group3 = new Group();
            group3.setId(topic3.getCircleId() + "");
            group3.setName(topic3.getCircleName());
            if (noteInfo.getCircle() != null) {
                group3.setBbsid(topic3.getBbsid());
            }
            TopicArgsBean topicArgsBean3 = new TopicArgsBean(group3, topic3, 3);
            topicArgsBean3.setReplyId(lastReply2.getReplyId());
            if (noteInfo.getIsRecom() == 1) {
                topicArgsBean3.setExtraFrom(C10883e.f36893z);
            } else {
                topicArgsBean3.setExtraFrom(C10883e.f36814A);
            }
            C14108f0.m54197h().m54217p(getActivity(), topicArgsBean3);
            Topic4Newest topic4 = noteInfo.getTopic();
            LastReply lastReply3 = topic4.getLastReply();
            if (lastReply3 == null) {
                return;
            }
            Bundle bundle3 = new Bundle();
            C12265d.m47318b().m47322e("topic", noteInfo.getTopic());
            bundle3.putLong("topicId", topic4.getId());
            bundle3.putString("groupId", topic4.getCircleId() + "");
            bundle3.putString(C14164z.f48667f, topic4.getCircleName());
            if (noteInfo.getCircle() != null) {
                bundle3.putString("groupBBSId", noteInfo.getCircle().getBbsid());
            }
            bundle3.putInt("from", 3);
            bundle3.putLong(C33668q.f128739i, lastReply3.getReplyId());
            if (noteInfo.getIsRecom() == 1) {
                bundle3.putInt(C10883e.f36843a, C10883e.f36893z);
            } else {
                bundle3.putInt(C10883e.f36843a, C10883e.f36814A);
            }
            Intent intent6 = new Intent(this.f62480R, (Class<?>) TopicBodyActivity.class);
            intent6.putExtra("args", bundle3);
            this.f62480R.startActivity(intent6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Db */
    public void m67827Db(DynamicDataInfo dynamicDataInfo) {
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
        startActivityForResult(intent, 65289);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Eb */
    public void m67830Eb() {
        C8107h.m31050e(this, NoteListResultFragment.class, new Bundle(), 1085);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gb */
    public void m67836Gb(final DynamicDataInfo dataInfo, View item, int type) {
        if (dataInfo == null) {
            return;
        }
        if (type != 1 || this.f62467F == 21) {
            View viewFindViewById = item.findViewById(C8207R.id.cover);
            viewFindViewById.setVisibility(0);
            View viewInflate = LayoutInflater.from(this.f62480R).inflate(C8207R.layout.pw_toolbar_3, (ViewGroup) null);
            PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setTouchable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable(this.f62480R.getResources().getColor(R.color.transparent)));
            popupWindow.setOnDismissListener(new C17411b(viewFindViewById));
            Button button = (Button) viewInflate.findViewById(C8207R.id.btn0);
            button.setText(getString(C8207R.string.common_move));
            button.setOnClickListener(new ViewOnClickListenerC17413c(popupWindow, dataInfo));
            View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0);
            View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line1);
            Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn1);
            button2.setText(getString(C25727R.string.common_delete));
            button2.setOnClickListener(new ViewOnClickListenerC17415d(popupWindow, dataInfo));
            Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn2);
            button3.setText(getString(C8207R.string.pcenter_notice_daiban));
            button3.setOnClickListener(new ViewOnClickListenerC17417e(popupWindow, dataInfo));
            if (type == 2) {
                button.setVisibility(0);
                button2.setVisibility(0);
                viewFindViewById2.setVisibility(0);
                button3.setVisibility(0);
                viewFindViewById3.setVisibility(0);
                NoteInfo note = dataInfo.getNote();
                if (note != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), note.getCreaterPuid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), note.getCreaterId())) {
                    button.setVisibility(8);
                    button2.setVisibility(8);
                    viewFindViewById2.setVisibility(8);
                    viewFindViewById3.setVisibility(8);
                }
            } else if (type == 1) {
                button.setVisibility(8);
                button2.setVisibility(0);
                viewFindViewById2.setVisibility(8);
                button3.setVisibility(8);
                viewFindViewById3.setVisibility(8);
            }
            viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int measuredWidth = viewInflate.getMeasuredWidth();
            int measuredHeight = viewInflate.getMeasuredHeight();
            popupWindow.setTouchInterceptor(new ViewOnTouchListenerC17419f(measuredWidth, measuredHeight, popupWindow));
            Rect rect = new Rect();
            if (item.getVisibility() == 0) {
                item.getGlobalVisibleRect(rect);
            }
            int i11 = (-measuredHeight) + rect.top;
            int iM23592a = (int) C6514d.m23592a(getContext(), 30.0f);
            if (i11 < iM23592a) {
                i11 = iM23592a;
            }
            popupWindow.showAtLocation(item, 48, 0, i11);
            C6778g.m24682d().m24684b(popupWindow);
        }
    }

    /* renamed from: Mb */
    private void m67852Mb(List<DynamicRecommend> lis_third, int recommendType) {
        if (lis_third == null || lis_third.isEmpty()) {
            return;
        }
        int i11 = 0;
        if (recommendType != 200000001) {
            if (recommendType == 5) {
                int i12 = 0;
                while (i12 < lis_third.size()) {
                    DynamicGroup dynamicGroup = lis_third.get(i12).getDynamicGroup();
                    if (dynamicGroup == null) {
                        lis_third.remove(i12);
                    } else {
                        if (GroupManager.m53092I(this.f62480R).m53124T(dynamicGroup.getId() + "")) {
                            lis_third.remove(i12);
                        } else {
                            dynamicGroup.setJoin(false);
                            i12++;
                        }
                    }
                    i12--;
                    i12++;
                }
                return;
            }
            return;
        }
        while (i11 < lis_third.size()) {
            DynamicPersonInfo dynamicPersonInfo = lis_third.get(i11).getDynamicPersonInfo();
            if (dynamicPersonInfo == null) {
                lis_third.remove(i11);
            } else {
                String str = dynamicPersonInfo.getPuid() + "";
                if (C26117w.m106867s(str) || this.f62475N.m98820h0(str) < 1) {
                    String str2 = dynamicPersonInfo.getUid() + "";
                    if (C26117w.m106867s(str2) || this.f62475N.m98819g0(str2) < 1) {
                        i11++;
                    } else {
                        lis_third.remove(i11);
                    }
                } else {
                    lis_third.remove(i11);
                }
            }
            i11--;
            i11++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nb */
    public void m67855Nb(List<DynamicDataInfo> tempList) {
        if (tempList == null) {
            return;
        }
        for (int i11 = 0; i11 < tempList.size(); i11++) {
            DynamicDataInfo dynamicDataInfo = tempList.get(i11);
            int type = dynamicDataInfo.getType();
            int i12 = 0;
            while (true) {
                if (i12 < this.f62505i.size()) {
                    Parcelable parcelable = this.f62505i.get(i12);
                    if (parcelable instanceof DynamicDataInfo) {
                        DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) parcelable;
                        if (type == dynamicDataInfo2.getType()) {
                            if (type != 1) {
                                if (type != 2) {
                                    if ((type == 3 || type == 4) && C26117w.m106852d(dynamicDataInfo.getData().getResUrl(), dynamicDataInfo2.getData().getResUrl())) {
                                        this.f62505i.remove(dynamicDataInfo2);
                                        break;
                                    }
                                } else {
                                    if (C26117w.m106852d(dynamicDataInfo.getNote().getCid(), dynamicDataInfo2.getNote().getCid())) {
                                        this.f62505i.remove(dynamicDataInfo2);
                                        break;
                                    }
                                }
                            } else {
                                if (dynamicDataInfo.getTopic().getId() == dynamicDataInfo2.getTopic().getId()) {
                                    this.f62505i.remove(dynamicDataInfo2);
                                    break;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    i12++;
                }
            }
        }
        if (tempList.isEmpty()) {
            return;
        }
        this.f62505i.addAll(tempList);
    }

    /* renamed from: Pa */
    private void m67858Pa() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f62495a1 = loadMoreFooter;
        this.f62507j.m131320b(loadMoreFooter);
        this.f62507j.setLoadMoreView(this.f62495a1);
        this.f62507j.setAutoLoadMore(true);
        this.f62495a1.mo31679a(this);
        this.f62507j.setLoadMoreListener(this);
        this.f62495a1.m31681c();
    }

    /* renamed from: Qb */
    private void m67860Qb() {
        this.f62518s.m18543J1(new C17428j0());
        this.f62518s.m18549L1(new C17409a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m67862Ra() {
        TDynamicRecommendList<DynamicRecommend> tDynamicRecommendList;
        if (this.f62484V && this.f62486W && (tDynamicRecommendList = this.f62483U) != null) {
            m67949Sb(tDynamicRecommendList);
            this.f62518s.notifyDataSetChanged();
            this.f62483U = null;
        }
    }

    /* renamed from: T9 */
    public static /* synthetic */ int m67865T9(AttentionDynamicListFragment attentionDynamicListFragment) {
        int i11 = attentionDynamicListFragment.f62492Z;
        attentionDynamicListFragment.f62492Z = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m67866Ta(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f62517r.destroyLoader(6);
            this.f62509k.setVisibility(0);
            String strM86774M = C21883s.m86774M(dynamicDataInfo.getTopic().getCircleId(), AccountManager.m97946E().m97969F().getUid(), 0);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86774M);
            this.f62517r.initLoader(6, bundle, new C17430k0(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ua */
    private void m67868Ua() {
        this.f62470I.setBackgroundResource(C16970h.m65785g(this.f62480R, C8207R.color.background));
        this.f62507j.setBackgroundResource(C16970h.m65785g(this.f62480R, C8207R.color.background));
        this.f62515p.setTextColor(C16970h.m65782d(this.f62480R, C8207R.color.CommentTextColor));
        this.f62522w.f68845c.setTextColor(C16970h.m65782d(this.f62480R, C8207R.color.CommentTextColor));
    }

    /* renamed from: Ub */
    private void m67869Ub(DynamicDataInfo dynamicDataInfo, String puid, int status) {
        this.f62517r.destroyLoader(2);
        this.f62509k.setVisibility(0);
        String strM86979a8 = C21883s.m86979a8(AccountManager.m97946E().m97969F().getPuid(), puid, status);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86979a8);
        this.f62517r.initLoader(2, bundle, new C17438o0(dynamicDataInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vb */
    public void m67871Vb(DynamicDataInfo dynamicDataInfo, boolean z11) {
        this.f62517r.destroyLoader(34);
        String strM86930X1 = C21883s.m86930X1(dynamicDataInfo.getCircle().getId(), AccountManager.m97946E().m97969F().getUid(), z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86930X1);
        this.f62509k.setVisibility(0);
        this.f62517r.initLoader(34, bundle, new C17436n0(dynamicDataInfo, Boolean.valueOf(z11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xb */
    public void m67875Xb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        if (dynamicDataInfo.getType() != 1) {
            NoteInfo note = dynamicDataInfo.getNote();
            C32825f.m133578j().m133593l(getContext().getApplicationContext(), note.getCid()).observe(this, new C17416d0(note));
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        Group4Newest circle = dynamicDataInfo.getCircle();
        Group group = new Group();
        group.setId(circle.getId());
        group.setLogo(circle.getLogo());
        group.setName(circle.getName());
        group.setIsCheck(circle.getIsCheck());
        topic.setGroup(group);
        if (circle.getIsCheck() == 1) {
            m67888cc(topic);
        } else {
            m67886bc(topic);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ya */
    public void m67877Ya(String notebookCid, String notebookName) {
        Intent intent = new Intent(this.f62480R, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Yb */
    public void m67878Yb(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m67881Zb(mNote);
        } else {
            m67884ac(mNote);
        }
    }

    /* renamed from: Za */
    private void m67880Za(String notebookCid, String notebookName, String noteCid) {
        Intent intent = new Intent(this.f62480R, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        intent.putExtra("noteCid", noteCid);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Zb */
    public void m67881Zb(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51839b(this.f62480R, mNote));
        C13449m.m51823M(this.f62480R, sourceData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m67883ab(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m67890dc(dynamicDataInfo, 2);
    }

    /* renamed from: ac */
    private void m67884ac(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f62480R);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17420f0(mNote));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m67886bc(Topic mTopic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(C13449m.m51853n(mTopic));
        C13449m.m51823M(this.f62480R, sourceData);
    }

    /* renamed from: cc */
    private void m67888cc(final Topic4Newest topic4Newest) {
        CustomerDialog customerDialog = new CustomerDialog(this.f62480R);
        customerDialog.m24858C(getString(C8207R.string.forward_topic_share_message));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC17418e0(topic4Newest));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: eb */
    public void m67892eb(DynamicDataInfo dynamicDataInfo) {
        this.f62505i.remove(dynamicDataInfo);
        this.f62518s.notifyDataSetChanged();
        this.f62469H = System.currentTimeMillis();
        m67899hc();
        C32825f.m133578j().m133603v(dynamicDataInfo.getNote(), getContext().getApplicationContext()).observe(this, new C17435n(dynamicDataInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m67894fb(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f62517r.destroyLoader(5);
            this.f62509k.setVisibility(0);
            Topic4Newest topic = dynamicDataInfo.getTopic();
            String strM87227r1 = C21883s.m87227r1(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(topic.getCircleId()), topic.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()));
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87227r1);
            this.f62517r.initLoader(5, bundle, new C17432l0(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: gc */
    public static ParameterizedType m67896gc(final Class raw, final Type... args) {
        return new C17450y(args, raw);
    }

    /* renamed from: hb */
    private int m67898hb(int firstVisibleItem) {
        View childAt = this.f62507j.getChildAt(firstVisibleItem);
        if (childAt == null) {
            return -1;
        }
        return childAt.getHeight() * firstVisibleItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hc */
    public void m67899hc() {
        if (!this.f62505i.isEmpty()) {
            this.f62519t.setVisibility(8);
            m67928vb();
        } else {
            this.f62519t.setVisibility(0);
            m67928vb();
            m67863Rb("");
        }
    }

    /* renamed from: jb */
    private void m67903jb(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f62517r.destroyLoader(18);
        String strM86909V8 = C21883s.m86909V8(this.f62480R, mNote.getCid(), 1, 200);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86909V8);
        this.f62517r.initLoader(18, bundle, new C17440p0(this, null));
    }

    /* renamed from: mb */
    private void m67908mb(DynamicSubject dynamicSubject) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(dynamicSubject.getResUrl());
        webViewerParams.setTitle(dynamicSubject.getResTitle());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f62480R, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f62480R.startActivity(intent);
    }

    /* renamed from: pb */
    private void m67913pb(View view) {
        DynamicListTitleBar dynamicListTitleBar = (DynamicListTitleBar) view.findViewById(C8207R.id.viewTitleBar);
        this.f62522w = dynamicListTitleBar;
        dynamicListTitleBar.setOnClickListener(new ViewOnClickListenerC17441q());
        this.f62522w.setVisibility(8);
        this.f62500d1 = this.f62499c1.findViewById(C8207R.id.ll_tv);
        this.f62501e1 = (TextView) this.f62499c1.findViewById(C8207R.id.tv_header);
        this.f62478P0 = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f62478P0.mo121881n0(getArguments() == null || getArguments().getBoolean("enable_refresh", true));
        this.f62507j = (DynamicSwipeRecyclerView) view.findViewById(C8207R.id.listView);
        LinearLayoutManagerCompat linearLayoutManagerCompat = new LinearLayoutManagerCompat(this.f62480R, 1, false);
        this.f62503g1 = linearLayoutManagerCompat;
        this.f62507j.setLayoutManager(linearLayoutManagerCompat);
        this.f62507j.setFocusableInTouchMode(false);
        this.f62507j.setFocusable(false);
        this.f62507j.setHasFixedSize(true);
        this.f62507j.setPreLoadCount(5);
        this.f62507j.getItemAnimator().setAddDuration(0L);
        this.f62507j.getItemAnimator().setChangeDuration(0L);
        this.f62507j.getItemAnimator().setMoveDuration(0L);
        this.f62507j.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f62507j.getItemAnimator()).setSupportsChangeAnimations(false);
        m67858Pa();
        this.f62505i = new ArrayList();
        this.f62518s = new ShareDynamicListAdapterNew(this.f62505i);
        View view2 = new View(getContext());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        layoutParams.height = (int) C6514d.m23592a(getContext(), 8.0f);
        view2.setBackgroundColor(Color.parseColor("#f5f6f8"));
        view2.setLayoutParams(layoutParams);
        this.f62518s.m18517B(view2);
        this.f62518s.setHasStableIds(true);
        this.f62509k = view.findViewById(C8207R.id.viewLoading);
        this.f62511l = view.findViewById(C8207R.id.viewReload);
        View viewFindViewById = view.findViewById(C8207R.id.viewReload2);
        this.f62471J = viewFindViewById;
        viewFindViewById.setClickable(false);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f62519t = textView;
        textView.setText("亲，小伙伴还没有共享笔记哦");
        this.f62511l.setOnClickListener(this);
        this.f62507j.addOnScrollListener(new C17443r());
        this.f62518s.m18517B(this.f62499c1);
        this.f62500d1.setVisibility(8);
        this.f62518s.m71087c2(this.f62506i1);
        this.f62518s.m71090f2(this);
        this.f62518s.m18558O1(5);
        this.f62518s.m71092h2(this);
        this.f62518s.m71089e2(true);
        this.f62507j.setAdapter(this.f62518s);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f62512m = button;
        button.setOnClickListener(this);
        this.f62512m.setText("");
        this.f62512m.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.navigation_img_back, 0, 0, 0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f62513n = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f62514o = button3;
        button3.setOnClickListener(this);
        this.f62515p = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f62516q = (ImageView) view.findViewById(C8207R.id.ivBackTop);
        this.f62470I = view.findViewById(C8207R.id.container);
        this.f62516q.setOnClickListener(new ViewOnClickListenerC17444s());
        C16970h.m65788k(this);
        m67868Ua();
    }

    /* renamed from: qb */
    private boolean m67915qb(NoteInfo note) {
        NoteInfo note2;
        for (Parcelable parcelable : this.f62505i) {
            if ((parcelable instanceof DynamicDataInfo) && (note2 = ((DynamicDataInfo) parcelable).getNote()) != null && C26117w.m106852d(note.getCid(), note2.getCid())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tb */
    public void m67922tb() {
        int i11;
        if (!C26117w.m106867s(this.f62521v) || this.f62481S == null) {
            m67969ob();
            this.f62518s.m71097m2(this.f62467F + "");
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            if (this.f62505i.size() == 0) {
                this.f62509k.setVisibility(0);
                this.f62519t.setVisibility(8);
            }
            this.f62511l.setVisibility(8);
            if (this.f62481S == null) {
                if (this.f62525z <= 25) {
                    m67970sb(this.f62467F, this.f62468G);
                }
                if (!C33960f.m137136l(this.f62480R)) {
                    return;
                }
            }
            if (this.f62525z == 1 && C26117w.m106867s(this.f62521v) && this.f62481S == null && ((i11 = this.f62467F) == 1 || i11 == 12)) {
                m67965ib();
            }
            this.f62486W = false;
            m67917rb(this.f62525z);
        }
    }

    /* renamed from: ub */
    public static AttentionDynamicListFragment m67925ub(NoteGroup noteGroup, boolean enableRefresh) {
        AttentionDynamicListFragment attentionDynamicListFragment = new AttentionDynamicListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable(C17345q.f61972d, noteGroup);
        bundle.putBoolean("enable_refresh", enableRefresh);
        attentionDynamicListFragment.setArguments(bundle);
        return attentionDynamicListFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vb */
    public void m67928vb() {
        if (this.f62495a1.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f62507j.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if ((this.f62507j.getAdapter().getItemCount() - this.f62507j.getHeaderCount()) - this.f62507j.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f62495a1.m31681c();
        } else {
            this.f62495a1.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wb */
    public void m67931wb(final DynamicDataInfo dynamicDataInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f62480R);
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                Group4Newest circle = dynamicDataInfo.getCircle();
                if (circle == null || circle.getAttention() != 1) {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
                } else {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
                }
            } else if (type == 2) {
                if (this.f62475N.m98823k0(dynamicDataInfo.getCreateId())) {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
                } else {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
                }
            }
            customerDialog.m24864I(getString(C8207R.string.Timeline_code_Cancel), null);
            customerDialog.m24869N(getString(C8207R.string.Timeline_code_Sure), new DialogInterfaceOnClickListenerC17427j(type, dynamicDataInfo));
            customerDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zb */
    public void m67939zb(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f62480R, 1, new Gson().m107913D(C13449m.m51839b(this.f62480R, noteInfo)));
    }

    /* renamed from: Lb */
    public void m67942Lb() {
        ArrayList arrayList = new ArrayList();
        this.f62505i = arrayList;
        this.f62518s.m18528E1(arrayList);
        if (this.f62507j == null) {
            return;
        }
        this.f62495a1.m31681c();
        this.f62509k.setVisibility(0);
        this.f62525z = 1;
        this.f62472K = "";
        this.f62473L = "";
        this.f62461A = 0;
        this.f62492Z = 1;
        this.f62517r.destroyLoader(88);
        this.f62483U = null;
        this.f62518s.m71089e2(true);
        m67945Pb("--------refreshList-----------");
        m67922tb();
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        this.f62521v = keyword;
        ArrayList arrayList = new ArrayList();
        this.f62505i = arrayList;
        this.f62518s.m18528E1(arrayList);
        this.f62518s.m71089e2(true);
        this.f62525z = 1;
        this.f62461A = 0;
        this.f62473L = "";
        this.f62472K = "";
        m67945Pb("--------updateKeyword-----------");
        m67922tb();
    }

    /* renamed from: Ob */
    public final void m67944Ob(List<DynamicDataInfo> tempList) {
        DynamicDataInfo dynamicDataInfo;
        int type;
        if (tempList == null) {
            return;
        }
        int i11 = 0;
        while (i11 < tempList.size()) {
            DynamicDataInfo dynamicDataInfo2 = tempList.get(i11);
            int type2 = dynamicDataInfo2.getType();
            for (int i12 = 0; i12 < this.f62505i.size(); i12++) {
                Parcelable parcelable = this.f62505i.get(i12);
                if ((parcelable instanceof DynamicDataInfo) && type2 == (type = (dynamicDataInfo = (DynamicDataInfo) parcelable).getType())) {
                    if (type != 1) {
                        if (type != 2) {
                            if ((type == 3 || type == 4) && C26117w.m106852d(dynamicDataInfo2.getData().getResUrl(), dynamicDataInfo.getData().getResUrl())) {
                                tempList.remove(dynamicDataInfo2);
                                i11--;
                                break;
                                break;
                            }
                        } else {
                            if (C26117w.m106852d(dynamicDataInfo2.getNote().getCid(), dynamicDataInfo.getNote().getCid())) {
                                tempList.remove(dynamicDataInfo2);
                                i11--;
                                break;
                                break;
                            }
                        }
                    } else {
                        if (dynamicDataInfo2.getTopic().getId() == dynamicDataInfo.getTopic().getId()) {
                            tempList.remove(dynamicDataInfo2);
                            i11--;
                            break;
                        }
                    }
                }
            }
            i11++;
        }
        if (tempList.isEmpty()) {
            return;
        }
        this.f62505i.addAll(tempList);
    }

    /* renamed from: Qa */
    public void m67946Qa(DynamicDataInfo dynamicDataInfo, boolean add) {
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
            ValidateFriendActivity.m100023s5(this.f62480R, 65059, createrPuid, !add);
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        if (topic == null) {
            return;
        }
        String str = topic.getCreaterId() + "";
        String create_puid = topic.getCreate_puid();
        if (!C26117w.m106867s(str)) {
            ValidateFriendActivity.m100022q5(this.f62480R, 65059, str, !add);
        } else {
            if (C26117w.m106867s(create_puid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f62480R, 65059, create_puid, !add);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: R6 */
    public void mo67947R6(final DynamicGroup dynamicGroup) {
        Group group = new Group();
        group.setId(dynamicGroup.getId() + "");
        group.setName(dynamicGroup.getName());
        C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f62480R, group, this.f62517r, 99);
        c15859d2M61111h.m61116j(new C17433m(dynamicGroup));
        c15859d2M61111h.m61113e();
    }

    /* renamed from: Sa */
    public void m67948Sa(PersonGroup personGroup) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("pid", "");
        bundle.putString("from", "addGroupMember");
        bundle.putInt(C10883e.f36843a, C10883e.f36863k);
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putParcelableArrayList("selectedItems", new ArrayList<>());
        bundle.putParcelable("personGroup", personGroup);
        bundle.putInt("falg", 101);
        C38006a.m156581c(new ArrayList());
        C8107h.m31050e(this, AllContactNewFragment2.class, bundle, 1004);
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: T3 */
    public void mo67950T3(DynamicPersonInfo dynamicPersonInfo) {
        ValidateFriendActivity.m100023s5(this.f62480R, 65059, dynamicPersonInfo.getPuid() + "", false);
    }

    /* renamed from: Tb */
    public void m67951Tb(InterfaceC40765d refreshFinishListener) {
        this.f62497b1 = refreshFinishListener;
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f62481S = listener;
    }

    /* renamed from: Wa */
    public void m67954Wa(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m67890dc(dynamicDataInfo, 3);
    }

    /* renamed from: Wb */
    public void m67955Wb(String str, boolean z11) {
        this.f62517r.destroyLoader(33);
        String strM86922W7 = C21883s.m86922W7(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), "", str, z11 ? 1 : 0);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86922W7);
        this.f62509k.setVisibility(0);
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(str);
        contactPersonInfo.setTopsign(z11 ? 1 : 0);
        this.f62517r.initLoader(33, bundle, new C17434m0(contactPersonInfo));
    }

    /* renamed from: bb */
    public void m67956bb(String action, ArrayList<Attachment> attachmentArrayList, ArrayList<ForwardPictureInfo> pictureList) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        C32825f.m133578j().m133591i(getContext().getApplicationContext(), NoteBook.SHARE_TO_PERSONAL).observe(this, new C17414c0(action, attachmentArrayList, pictureList));
    }

    /* renamed from: ec */
    public void m67960ec() {
        DynamicSwipeRecyclerView dynamicSwipeRecyclerView = this.f62507j;
        if (dynamicSwipeRecyclerView != null) {
            dynamicSwipeRecyclerView.scrollToPosition(0);
            this.f62516q.setVisibility(8);
        }
    }

    /* renamed from: fc */
    public void m67961fc() {
        InterfaceC40765d interfaceC40765d = this.f62497b1;
        if (interfaceC40765d != null) {
            interfaceC40765d.mo89098a();
        }
        m67960ec();
    }

    /* renamed from: gb */
    public int m67962gb() {
        return C8207R.layout.fragment_share_dynamic_list2;
    }

    /* renamed from: lb */
    public List<String> m67966lb() {
        return this.f62498c0;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        CustomerDialog customerDialog = this.f62464C0;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f62464C0.dismiss();
        }
        EventBus.getDefault().unregister(this);
        C16970h.m65790m(this);
        AccountManager.m97946E().m97972G0(this.f62504h1);
        super.onDestroy();
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        List<Parcelable> list;
        NoteInfo note;
        if (C26119y.m106919e0(this.f62480R) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5 || (list = this.f62505i) == null || list.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f62505i.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                if (dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && C26117w.m106852d(noteM132613a.getCid(), note.getCid())) {
                    this.f62505i.remove(dynamicDataInfo);
                    break;
                }
            }
        }
        this.f62518s.notifyDataSetChanged();
        m67899hc();
    }

    /* renamed from: sb */
    public final void m67970sb(final int dynamicType, String groupId) {
        if (!(this.f62476O && C33960f.m137136l(this.f62480R)) && this.f62525z <= 25) {
            C17365g.m67503b(this.f62480R).m67506d((LifecycleOwner) this.f62480R, dynamicType, groupId, AccountManager.m97946E().m97969F().getPuid(), this.f62525z, new C17451z(dynamicType));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void showUploadingSign(C32603a0 uploadNoteEvent) {
        ShareDynamicListAdapterNew shareDynamicListAdapterNew = this.f62518s;
        if (shareDynamicListAdapterNew != null) {
            shareDynamicListAdapterNew.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ab */
    public void m67818Ab(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            new CustomerDialog(this.f62480R).m24858C("话题删除后将无法恢复！\n确认删除？").m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17423h(dynamicDataInfo)).show();
        } else if (type == 2) {
            new CustomerDialog(this.f62480R).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC17425i(dynamicDataInfo)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fb */
    public void m67833Fb(DynamicRecommend dynamicRecommend) {
        int id2;
        int type = dynamicRecommend.getType();
        if (type == 1) {
            DynamicTopic dynamicTopic = dynamicRecommend.getDynamicTopic();
            if (dynamicTopic != null) {
                Topic topic = new Topic();
                topic.setId(dynamicTopic.getId());
                Group group = new Group();
                group.setId(dynamicTopic.getCircleId() + "");
                group.setName(dynamicTopic.getCircleName());
                TopicArgsBean topicArgsBean = new TopicArgsBean(group, topic, 5);
                topicArgsBean.setExtraFrom(C10883e.f36814A);
                C14108f0.m54197h().m54217p(getActivity(), topicArgsBean);
                Bundle bundle = new Bundle();
                bundle.putLong("topicId", dynamicTopic.getId());
                bundle.putString("groupId", dynamicTopic.getCircleId() + "");
                bundle.putString(C14164z.f48667f, dynamicTopic.getCircleName());
                bundle.putInt("from", 5);
                bundle.putInt(C10883e.f36843a, C10883e.f36814A);
                Intent intent = new Intent(this.f62480R, (Class<?>) TopicBodyActivity.class);
                intent.putExtra("args", bundle);
                startActivityForResult(intent, 62228);
                return;
            }
            return;
        }
        if (type == 4) {
            DynamicNote dynamicNote = dynamicRecommend.getDynamicNote();
            if (dynamicNote != null) {
                Intent intent2 = new Intent(this.f62480R, (Class<?>) ShowNoteActivity.class);
                intent2.putExtra("enterMarkType", 3);
                intent2.putExtra("noteId", dynamicNote.getCid() + "");
                intent2.putExtra(C10883e.f36843a, C10883e.f36814A);
                intent2.putExtra("createrPuId", dynamicRecommend.getPuid());
                intent2.putExtra("canClickTitle", true);
                intent2.putExtra("notebookCid", dynamicNote.getNotebookCid());
                if (TextUtils.isEmpty(dynamicNote.getNotebookName())) {
                    dynamicNote.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                if (this.f62467F == 3) {
                    intent2.putExtra("showNoteDetail", true);
                }
                intent2.putExtra("loadType", this.f62467F);
                intent2.putExtra("notebookName", dynamicNote.getNotebookName());
                startActivity(intent2);
                return;
            }
            return;
        }
        if (type == 5) {
            DynamicGroup dynamicGroup = dynamicRecommend.getDynamicGroup();
            if (dynamicGroup != null && (id2 = dynamicGroup.getId()) > 0) {
                C14125v.m54296k(getActivity(), id2 + "", null, dynamicGroup.getName());
                return;
            }
            return;
        }
        if (type == 100000001) {
            DynamicSubject dynamicSubject = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject != null) {
                m67908mb(dynamicSubject);
                return;
            }
            return;
        }
        if (type == 100000006) {
            DynamicSubject dynamicSubject2 = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject2 != null) {
                m67908mb(dynamicSubject2);
                return;
            }
            return;
        }
        if (type == 200000001) {
            DynamicPersonInfo dynamicPersonInfo = dynamicRecommend.getDynamicPersonInfo();
            startActivity(C24702w.m101054a(getContext(), dynamicPersonInfo.getPuid() + ""));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hb */
    public void m67839Hb(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m67845Jb(dynamicDataInfo.getTopic());
        } else if (type == 2) {
            m67842Ib(dynamicDataInfo.getNote());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ib */
    public void m67842Ib(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f62480R, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f62480R, noteInfo.getCid());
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
        this.f62518s.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f62480R);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C17410a0(noteInfo));
    }

    /* renamed from: Jb */
    private void m67845Jb(Topic4Newest topic4Newest) {
        String strM86858S;
        if (topic4Newest.getIsPraise() == 0) {
            strM86858S = C21883s.m86883Ta(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        } else {
            strM86858S = C21883s.m86858S(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        }
        if (topic4Newest.getIsPraise() == 0) {
            topic4Newest.setIsPraise(1);
            topic4Newest.setPraise_count(topic4Newest.getPraise_count() + 1);
        } else {
            topic4Newest.setIsPraise(0);
            topic4Newest.setPraise_count(topic4Newest.getPraise_count() - 1);
        }
        this.f62518s.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f62480R);
        this.f62524y = Boolean.TRUE;
        C14133d0.m54344a().m54350g(this.f62524y.booleanValue(), NotifyFrom.TOPICBODY, topic4Newest);
        c14168f0.m54600d((LifecycleOwner) this.f62480R, strM86858S, new C17412b0(topic4Newest));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Rb */
    public void m67863Rb(String tip) {
        if (C26117w.m106867s(tip)) {
            this.f62519t.setText("暂无动态");
        } else {
            this.f62519t.setText(tip);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m67874Xa(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            int circleId = dynamicDataInfo.getTopic().getCircleId();
            if (circleId > 0) {
                C14125v.m54296k(getActivity(), circleId + "", null, dynamicDataInfo.getTopic().getCircleName());
                return;
            }
            return;
        }
        if (type == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            if (note.getParent() != null && note.getParent().getCategory() == 5) {
                m67827Db(dynamicDataInfo);
                return;
            }
            m67880Za(note.getNotebookCid(), note.getNotebookName() + "(" + note.getCreaterName() + ")", note.getCid());
            return;
        }
        if (type == 5) {
            NoteBook notebook = dynamicDataInfo.getNotebook();
            if (notebook.getParent() != null) {
                m67880Za(notebook.getParent().getCid(), notebook.getParent().getName() + "(" + notebook.getCreaterName() + ")", "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dc */
    public void m67890dc(final DynamicDataInfo dynamicDataInfo, final int openType) {
        int type = dynamicDataInfo.getType();
        if (type != 3 && type != 4) {
            if (type != 1 && type != 2) {
                if (type == 5) {
                    m67827Db(dynamicDataInfo);
                    return;
                }
                return;
            }
            m67824Cb(dynamicDataInfo, openType);
            return;
        }
        m67908mb(dynamicDataInfo.getData());
    }

    /* renamed from: ic */
    private void m67901ic() {
        C8162a.m31301a(getActivity().getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        if (C40307a.m163710d().mo63242c()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52629d(2);
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 62241);
    }

    /* renamed from: kb */
    private void m67905kb(String topic_id, String uuid, String bbsid) {
        if (C26117w.m106867s(topic_id)) {
            return;
        }
        this.f62517r.destroyLoader(19);
        String strM86923W8 = C21883s.m86923W8(uuid, topic_id, 200, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86923W8);
        this.f62517r.initLoader(19, bundle, new C17442q0(topic_id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: nb */
    public void m67910nb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getNote() == null) {
            return;
        }
        m67869Ub(dynamicDataInfo, dynamicDataInfo.getNote().getCreaterPuid(), 1);
    }

    /* renamed from: rb */
    private void m67917rb(int mPage) {
        int unitPrivate;
        this.f62485V0 = UUID.randomUUID().toString();
        m67945Pb("-----loadData---------loadType==" + this.f62467F + "----index_updateTime---" + this.f62472K + "-------index_Id----" + this.f62473L);
        int i11 = this.f62467F;
        if (i11 == 21) {
            C18593k.m73123t(this.f62480R, AccountManager.m97946E().m97969F().getPuid(), 20, this.f62521v, 720, this.f62472K, this.f62473L, this.f62485V0, mPage, this.f62510k1);
            return;
        }
        if (i11 == 10) {
            C18593k.m73120q(this.f62480R, AccountManager.m97946E().m97969F().getPuid(), 20, this.f62521v, 720, this.f62472K, this.f62473L, this.f62485V0, mPage, this.f62510k1);
            return;
        }
        if (i11 == 1) {
            Activity activity = this.f62480R;
            String puid = AccountManager.m97946E().m97969F().getPuid();
            String str = this.f62521v;
            String str2 = this.f62472K;
            String str3 = this.f62473L;
            String str4 = this.f62485V0;
            if (AccountManager.m97946E().m97969F().getUnitConfigInfo() == null) {
                unitPrivate = 0;
            } else {
                unitPrivate = AccountManager.m97946E().m97969F().getUnitConfigInfo().getUnitPrivate();
            }
            C18593k.m73121r(activity, puid, 20, str, 720, str2, str3, str4, mPage, 0, unitPrivate, this.f62510k1);
            return;
        }
        if (i11 == 13) {
            C18593k.m73124u(this.f62480R, AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getFid(), 20, this.f62521v, 720, this.f62472K, this.f62473L, this.f62485V0, mPage, this.f62510k1);
            return;
        }
        if (i11 == 12) {
            if (this.f62481S == null) {
                C18593k.m73129z(this.f62480R, "1,4,100000001,100000006", "0", "20", "", "1", 1, 720, this.f62485V0, mPage, this.f62510k1);
                return;
            } else {
                C18593k.m73125v(this.f62480R, "", "", 20, mPage, this.f62521v, 720, "1,4,100000001,100000006", "", "", this.f62485V0, this.f62510k1);
                return;
            }
        }
        C18593k.m73122s(this.f62480R, AccountManager.m97946E().m97969F().getPuid(), this.f62468G, 20, this.f62521v, 720, this.f62472K, this.f62473L, this.f62485V0, mPage, this.f62510k1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public void m67934xb(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                m67866Ta(dynamicDataInfo);
            } else if (type == 2) {
                m67910nb(dynamicDataInfo);
            }
        }
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: H8 */
    public void mo67940H8(DynamicPersonInfo dynamicPersonInfo) {
        startActivity(C24702w.m101054a(getContext(), dynamicPersonInfo.getPuid() + ""));
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m67868Ua();
        this.f62518s.notifyDataSetChanged();
    }

    /* renamed from: Oa */
    public void m67943Oa(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m67871Vb(dynamicDataInfo, true);
        } else if (type == 2) {
            m67955Wb(dynamicDataInfo.getCreateId(), true);
        }
    }

    /* renamed from: Pb */
    public void m67945Pb(String msg) {
        C6335d.m22917b().m22960c(msg);
    }

    /* renamed from: Sb */
    public final void m67949Sb(TDynamicRecommendList<DynamicRecommend> tDynamicRecommendList) {
        int type;
        DynamicRecommendList dynamicRecommendList;
        List<DynamicDataInfo> listTag = tDynamicRecommendList.getListTag();
        List<DynamicRecommend> list = tDynamicRecommendList.getList();
        int i11 = 0;
        if (list != null && !list.isEmpty()) {
            type = list.get(0).getType();
        } else {
            type = 0;
        }
        if (type != 0) {
            m67852Mb(list, type);
            if (this.f62525z == 1) {
                if (!list.isEmpty() && !this.f62505i.isEmpty()) {
                    DynamicRecommendList dynamicRecommendList2 = new DynamicRecommendList();
                    dynamicRecommendList2.setType(type);
                    dynamicRecommendList2.setList(list);
                    if (this.f62505i.size() >= 10) {
                        this.f62505i.add(9, dynamicRecommendList2);
                    } else {
                        this.f62505i.add(dynamicRecommendList2);
                    }
                }
                if (listTag != null && !listTag.isEmpty() && !this.f62505i.isEmpty()) {
                    Iterator<DynamicDataInfo> it = listTag.iterator();
                    while (it.hasNext()) {
                        it.next().setIsActivity(1);
                    }
                    this.f62505i.addAll(0, listTag);
                    return;
                }
                return;
            }
            int i12 = 0;
            while (true) {
                if (i12 < this.f62505i.size()) {
                    Parcelable parcelable = this.f62505i.get(i12);
                    if (parcelable instanceof DynamicRecommendList) {
                        dynamicRecommendList = (DynamicRecommendList) parcelable;
                        i11 = i12;
                        break;
                    }
                    i12++;
                } else {
                    dynamicRecommendList = null;
                    break;
                }
            }
            if (dynamicRecommendList != null) {
                List<DynamicRecommend> list2 = dynamicRecommendList.getList();
                if (!list2.isEmpty() && !list.isEmpty()) {
                    list2.addAll(list);
                    dynamicRecommendList.setList(list2);
                    this.f62505i.remove(i11);
                    this.f62505i.add(i11, dynamicRecommendList);
                    this.f62518s.notifyDataSetChanged();
                }
            }
        }
    }

    /* renamed from: Va */
    public void m67953Va(DynamicDataInfo dataInfo) {
        if (dataInfo.getNote() == null) {
            return;
        }
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), dataInfo.getNote().getCid()).observe(this, new C17421g());
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m67922tb();
    }

    /* renamed from: cb */
    public void m67957cb(String action) {
        if (!C16758f.m64957a(getContext(), false)) {
            return;
        }
        m67956bb(action, null, null);
    }

    /* renamed from: db */
    public final void m67958db(TDataDynamicList<DynamicDataInfo> data, int mPage) {
        C40496a.m164886b().mo31222a(new C17449x(data, mPage)).mo31204a(this, new C17448w(mPage, data));
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: h2 */
    public void mo67963h2(DynamicGroup dynamicGroup) {
        int id2 = dynamicGroup.getId();
        if (id2 <= 0) {
            return;
        }
        C14125v.m54296k(getActivity(), id2 + "", null, dynamicGroup.getName());
    }

    @Subscribe
    public void hideOtherNoteList(C32606d event) {
        String strM132554b = event.m132554b();
        String strM132553a = event.m132553a();
        for (int size = this.f62505i.size() - 1; size >= 0; size--) {
            Parcelable parcelable = this.f62505i.get(size);
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    if (C26117w.m106852d(note.getCreaterId(), strM132554b) || C26117w.m106852d(note.getCreaterPuid(), strM132553a)) {
                        this.f62505i.remove(parcelable);
                    }
                }
            }
        }
        this.f62518s.notifyDataSetChanged();
        m67899hc();
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18564t1.c
    /* renamed from: i */
    public void mo67964i() {
        m67965ib();
    }

    /* renamed from: ib */
    public final void m67965ib() {
        this.f62487W0 = UUID.randomUUID().toString();
        C18593k.m73126w(this.f62480R, "", "", 100, this.f62492Z, "", 320, this.f62488X + "", "", "", this.f62487W0, new C17446u());
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment
    /* renamed from: m9 */
    public void mo67968m9() {
        AccountManager.m97946E().m98021l(this, this.f62504h1);
        if (this.f62481S != null) {
            this.f62522w.setVisibility(8);
        } else {
            this.f62513n.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
            this.f62513n.setVisibility(0);
            this.f62512m.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_dynamic_notebook, 0, 0, 0);
            this.f62512m.setVisibility(8);
            this.f62515p.setText("好友");
            this.f62515p.setVisibility(8);
            if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
                this.f62515p.setClickable(true);
            } else {
                this.f62515p.setClickable(false);
            }
        }
        m67860Qb();
        m67945Pb("-----onActivityCreated---------------------");
        m67922tb();
        this.f62482T = false;
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<Attachment> parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65059) {
            if (resultCode == -1) {
                this.f62518s.notifyDataSetChanged();
                if (this.f62467F == 12 && C16969g.m65746l().m65753G()) {
                    C16969g.m65746l().m65767n(1);
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 62228) {
            return;
        }
        if (requestCode == 1004) {
            if (resultCode == -1) {
                m67942Lb();
                return;
            }
            return;
        }
        if (requestCode != 1085) {
            if (requestCode == 65320) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m67956bb("live", parcelableArrayListExtra, null);
                    return;
                }
                return;
            }
            if (requestCode == 62241 && resultCode == -1) {
                JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                ArrayList<ForwardPictureInfo> arrayList = new ArrayList<>();
                if (jCameraResult != null) {
                    int optMode = jCameraResult.getOptMode();
                    if (optMode == 1) {
                        List<Uri> imageUris = jCameraResult.getImageUris();
                        if (imageUris != null && !imageUris.isEmpty()) {
                            Iterator<Uri> it = imageUris.iterator();
                            while (it.hasNext()) {
                                String schemeSpecificPart = it.next().getSchemeSpecificPart();
                                ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
                                forwardPictureInfo.setLocalPath(schemeSpecificPart);
                                arrayList.add(forwardPictureInfo);
                            }
                            new File(imageUris.get(imageUris.size() - 1).getSchemeSpecificPart());
                            m67956bb("camera", null, arrayList);
                            return;
                        }
                        return;
                    }
                    if (optMode == 2) {
                        f62445M1.execute(new RunnableC17437o(jCameraResult.getVideoUri()));
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f62480R = activity;
        this.f62517r = getLoaderManager();
        C8784t2 c8784t2M34122d = C8784t2.m34122d(activity);
        this.f62463C = c8784t2M34122d;
        c8784t2M34122d.m34132l();
        this.f62463C.m34134n();
        this.f62520u = C17334f.m67173u(this.f62480R);
        this.f62523x = C17337i.m67293t(this.f62480R);
        this.f62493Z0 = C17336h.m67278h(this.f62480R);
        this.f62475N = C24207u.m98746M(this.f62480R);
        this.f62490Y = new ArrayList<>();
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        DynamicSwipeRecyclerView dynamicSwipeRecyclerView;
        if (event.m157074a() == 1 && (dynamicSwipeRecyclerView = this.f62507j) != null) {
            dynamicSwipeRecyclerView.scrollToPosition(0);
            this.f62516q.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f62512m) {
            this.f62480R.finish();
        } else if (v11 != this.f62522w.f68845c) {
            if (v11 == this.f62513n) {
                m67957cb("");
            } else if (v11 == this.f62511l) {
                m67945Pb("--------mViewReload-----------");
                m67922tb();
            } else if (v11 == this.f62489X0) {
                m67901ic();
            } else if (v11 == this.f62491Y0) {
                m67957cb("voice");
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        this.f62474M = C6515e.m23596a(requireActivity()).getHeight();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        super.onCreateView(inflater, container, savedInstanceState);
        View viewInflate = inflater.inflate(m67962gb(), (ViewGroup) null);
        this.f62499c1 = LayoutInflater.from(this.f62480R).inflate(C8207R.layout.header_textview, (ViewGroup) null);
        m67913pb(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMoveNote(C32607e event) {
        List<Parcelable> list;
        ArrayList<NoteInfo> arrayListM132555a = event.m132555a();
        if (arrayListM132555a != null && !arrayListM132555a.isEmpty() && (list = this.f62505i) != null && !list.isEmpty()) {
            Iterator<NoteInfo> it = arrayListM132555a.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                int i11 = 0;
                while (true) {
                    if (i11 < this.f62505i.size()) {
                        Parcelable parcelable = this.f62505i.get(i11);
                        if (parcelable instanceof DynamicDataInfo) {
                            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                            if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCid(), next.getCid())) {
                                NoteInfo note = dynamicDataInfo.getNote();
                                note.setNotebookCid(next.getNotebookCid());
                                note.setNotebookName(next.getNotebookName());
                                note.setParent(next.getParent());
                                note.setOpenedState(next.getOpenedState());
                                if (C26117w.m106867s(next.getNotebookCid()) || C26117w.m106852d(next.getNotebookCid(), "-1")) {
                                    note.setNotebookName(getString(C8207R.string.comment_root_folder));
                                    note.setOpenedState(0);
                                    note.setNotebookCid("");
                                }
                            }
                        }
                        i11++;
                    }
                }
            }
        }
        ArrayList<NoteBook> arrayListM132556b = event.m132556b();
        if (arrayListM132556b != null && !arrayListM132556b.isEmpty()) {
            Iterator<NoteBook> it2 = arrayListM132556b.iterator();
            while (it2.hasNext()) {
                NoteBook next2 = it2.next();
                int i12 = 0;
                while (true) {
                    if (i12 < this.f62505i.size()) {
                        Parcelable parcelable2 = this.f62505i.get(i12);
                        if (parcelable2 instanceof DynamicDataInfo) {
                            DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) parcelable2;
                            if (dynamicDataInfo2.getType() == 5 && dynamicDataInfo2.getNotebook() != null && C26117w.m106852d(dynamicDataInfo2.getNotebook().getCid(), next2.getCid())) {
                                dynamicDataInfo2.getNotebook().setParent(next2.getParent());
                                dynamicDataInfo2.getNotebook().setPcid(next2.getPcid());
                                dynamicDataInfo2.getNotebook().setOpenedState(next2.getOpenedState());
                                break;
                            }
                        }
                        i12++;
                    }
                }
            }
        }
        this.f62518s.notifyDataSetChanged();
    }

    @Subscribe
    public void onNewNote(C32610h event) {
        DynamicDataInfo dynamicDataInfo;
        NoteInfo note;
        NoteGroup selNoteGroup;
        NoteInfo noteInfoM132560a = event.m132560a();
        boolean zM132561b = event.m132561b();
        if ((this.f62467F != 3 || ((selNoteGroup = this.f62522w.getSelNoteGroup()) != null && C24207u.m98746M(this.f62480R).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(selNoteGroup.getGroupId())) != null)) && this.f62467F != 12 && this.f62481S == null) {
            if (noteInfoM132560a != null) {
                if (zM132561b) {
                    if (m67915qb(noteInfoM132560a)) {
                        return;
                    }
                } else {
                    Iterator<Parcelable> it = this.f62505i.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Parcelable next = it.next();
                            if ((next instanceof DynamicDataInfo) && (note = (dynamicDataInfo = (DynamicDataInfo) next).getNote()) != null && C26117w.m106852d(noteInfoM132560a.getCid(), note.getCid())) {
                                note.setContent(noteInfoM132560a.getContent());
                                note.setImgs(noteInfoM132560a.getImgs());
                                note.setAttachment(noteInfoM132560a.getAttachment());
                                note.setTitle(noteInfoM132560a.getTitle());
                                note.setNotebookCid(noteInfoM132560a.getNotebookCid());
                                note.setNotebookName(noteInfoM132560a.getNotebookName());
                                note.setOpenedState(noteInfoM132560a.getOpenedState());
                                note.setEditStatus(noteInfoM132560a.getEditStatus());
                                dynamicDataInfo.setNote(note);
                                break;
                            }
                        } else {
                            DynamicDataInfo dynamicDataInfo2 = new DynamicDataInfo();
                            dynamicDataInfo2.setType(2);
                            noteInfoM132560a.setReadPersonCount(1);
                            noteInfoM132560a.setS_readcount("1");
                            dynamicDataInfo2.setNote(noteInfoM132560a);
                            this.f62505i.add(0, dynamicDataInfo2);
                            break;
                        }
                    }
                }
                this.f62505i.isEmpty();
                this.f62518s.notifyDataSetChanged();
                m67899hc();
                return;
            }
            return;
        }
        if (zM132561b && this.f62467F == 12 && C16969g.m65746l().m65752F()) {
            C16969g.m65746l().m65767n(0);
        }
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        NoteInfo noteInfoM132614a = shareNoteOpenEvent.m132614a();
        boolean zM132615b = shareNoteOpenEvent.m132615b();
        String cid = noteInfoM132614a.getCid();
        if (zM132615b) {
            m67903jb(noteInfoM132614a);
            return;
        }
        for (Parcelable parcelable : this.f62505i) {
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    if (C26117w.m106852d(note.getCid(), cid)) {
                        note.setPraise_count(noteInfoM132614a.getPraise_count());
                        note.setReadPersonCount(noteInfoM132614a.getReadPersonCount());
                        note.setReply_count(noteInfoM132614a.getReply_count());
                        note.setS_readcount(noteInfoM132614a.getS_readcount());
                        note.setS_replycount(noteInfoM132614a.getS_replycount());
                        note.setS_praisecount(noteInfoM132614a.getS_praisecount());
                        note.setCanClickReadCount(noteInfoM132614a.getCanClickReadCount());
                        note.setShowFloor(noteInfoM132614a.getShowFloor());
                        note.setShowRead(noteInfoM132614a.getShowRead());
                        note.setShowPraise(noteInfoM132614a.getShowPraise());
                        note.setShowReplyPart(noteInfoM132614a.getShowReplyPart());
                        note.setClickPraise(noteInfoM132614a.getClickPraise());
                        if (noteInfoM132614a.getReply_count() == 0) {
                            note.setLastReply(null);
                        }
                        if (!C26117w.m106867s(noteInfoM132614a.getNotebookName())) {
                            note.setNotebookName(noteInfoM132614a.getNotebookName());
                        }
                        note.setIsPraise(noteInfoM132614a.getIsPraise());
                        dynamicDataInfo.setNote(note);
                    }
                }
            }
        }
        this.f62518s.notifyDataSetChanged();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f62463C.m34132l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f62463C.m34133m();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage.p253ui.MainPageBaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Subscribe
    public void onTopicDel(C32627y event) {
        Topic4Newest topic;
        Topic topicM132616a = event.m132616a();
        int size = this.f62505i.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            Parcelable parcelable = this.f62505i.get(size);
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 1 && (topic = dynamicDataInfo.getTopic()) != null && topicM132616a.getId() == topic.getId()) {
                    this.f62505i.remove(parcelable);
                    break;
                }
            }
            size--;
        }
        this.f62518s.notifyDataSetChanged();
        m67899hc();
    }

    @Subscribe
    public void onTopicOpend(C15935u2 shareTopicOpenEvent) {
        boolean zM61564b = shareTopicOpenEvent.m61564b();
        Topic topicM61563a = shareTopicOpenEvent.m61563a();
        if (zM61564b) {
            m67905kb(topicM61563a.getId() + "", topicM61563a.getUuid() + "", topicM61563a.getBbsid());
        } else {
            for (int i11 = 0; i11 < this.f62505i.size(); i11++) {
                Parcelable parcelable = this.f62505i.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1) {
                        Topic4Newest topic = dynamicDataInfo.getTopic();
                        if (topic.getId() == topicM61563a.getId()) {
                            topic.setPraise_count(topicM61563a.getPraise_count());
                            topic.setReadPersonCount(topicM61563a.getReadPersonCount());
                            topic.setReply_count(topicM61563a.getReply_count());
                            topic.setIsPraise(topicM61563a.getIsPraise());
                            dynamicDataInfo.setTopic(topic);
                        }
                    }
                }
            }
        }
        this.f62518s.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
    }

    @Subscribe
    public void refreshDynamicReadCount(C32621s event) {
        String strM132604b = event.m132604b();
        int iM132603a = event.m132603a();
        int iM132606d = event.m132606d();
        if (!C26117w.m106867s(strM132604b) && iM132603a > 0) {
            Iterator<Parcelable> it = this.f62505i.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                    if (iM132606d == 2) {
                        if (dynamicDataInfo.getType() == 2) {
                            NoteInfo note = dynamicDataInfo.getNote();
                            if (C26117w.m106852d(note.getCid(), strM132604b)) {
                                note.setReadPersonCount(iM132603a);
                                note.setS_readcount(event.m132605c());
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else if (iM132606d == 1 && dynamicDataInfo.getType() == 1) {
                        Topic4Newest topic = dynamicDataInfo.getTopic();
                        if (C26117w.m106852d(topic.getId() + "", strM132604b)) {
                            topic.setReadPersonCount(iM132603a);
                            topic.setS_readcount(event.m132605c());
                            break;
                        }
                    }
                }
            }
            this.f62518s.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void refreshFakeDynamic(C32602a noteListRefreshEvent) {
        String strM132541a = noteListRefreshEvent.m132541a();
        C32825f.m133578j().m133593l(getContext().getApplicationContext(), strM132541a).observe(this, new C17439p(strM132541a));
    }

    @Subscribe
    public void refreshNoteList(C32624v event) {
        if (System.currentTimeMillis() - this.f62469H > 7000) {
            m67942Lb();
        }
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: e5 */
    public void mo67959e5(List<NoteGroup> noteGroups) {
    }

    /* renamed from: yb */
    public void m67971yb(DynamicDataInfo mNoteInfo) {
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: z0 */
    public void mo67972z0(NoteGroup noteGroup) {
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: U4 */
    public void mo67952U4() {
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: m3 */
    public void mo67967m3() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
