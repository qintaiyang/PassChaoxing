package com.chaoxing.mobile.note.p238ui;

import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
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
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.android.common.utils.CommonUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.media.audioplayer.p210ui.C6414o;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.camera.JCameraView;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.manager.C7685b;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.data.DataHolder;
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
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.PraiseResult;
import com.chaoxing.mobile.group.ReplyAuth;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.group.TDynamicRecommendList;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.Topic4Newest;
import com.chaoxing.mobile.group.UserAuth;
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
import com.chaoxing.mobile.note.C17351f;
import com.chaoxing.mobile.note.C17355j;
import com.chaoxing.mobile.note.ContentItems;
import com.chaoxing.mobile.note.EditRecord;
import com.chaoxing.mobile.note.InterfaceC17382p;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.NoteGroup;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.SelectNoteData;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.dao.C17334f;
import com.chaoxing.mobile.note.dao.C17335g;
import com.chaoxing.mobile.note.dao.C17337i;
import com.chaoxing.mobile.note.manager.C17365g;
import com.chaoxing.mobile.note.manager.C17371m;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.C18564t1;
import com.chaoxing.mobile.note.util.C18586d;
import com.chaoxing.mobile.note.util.C18588f;
import com.chaoxing.mobile.note.util.C18592j;
import com.chaoxing.mobile.note.util.C18593k;
import com.chaoxing.mobile.note.viewmodel.DynamicNoteViewModel;
import com.chaoxing.mobile.note.widget.DynamicListTitleBar;
import com.chaoxing.mobile.note.widget.NoteListTitleBar;
import com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView;
import com.chaoxing.mobile.office.widget.OffsetLinearLayoutManager;
import com.chaoxing.mobile.resource.p246ui.C21572l;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.mobile.study.bean.ServiceAppConfig;
import com.chaoxing.mobile.study.home.mainpage2.widget.NestedScrollLayout;
import com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator;
import com.chaoxing.mobile.util.C22765e0;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22795t0;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.p267ui.AllContactNewFragment2;
import com.chaoxing.study.contacts.p267ui.PersonGroupFragment;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.MsgLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.yanzhenjie.recyclerview.DynamicSwipeRecyclerView;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import de.C32518b;
import dk.C32602a;
import dk.C32603a0;
import dk.C32606d;
import dk.C32607e;
import dk.C32610h;
import dk.C32611i;
import dk.C32621s;
import dk.C32624v;
import dk.C32625w;
import dk.C32626x;
import dk.C32627y;
import dk.C32628z;
import e20.InterfaceC32703g;
import hk.C33668q;
import i20.InterfaceC33815h;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.Executor;
import jm.C35167g;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p010a9.C0112b;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p1063wv.C41243d;
import p548ek.C32825f;
import p578fh.C33064b;
import p723ks.C37258c;
import p790ns.C38006a;
import p816oj.C38152b;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ShareDynamicListFragmentNew extends BaseFragment implements View.OnClickListener, NoteListTitleBar.InterfaceC18877j, C16970h.a, InterfaceC0165e, ShareDynamicRecommendItemView.InterfaceC18916a, C18564t1.c, SwipeRecyclerView.InterfaceC32249g, InterfaceC17382p, DynamicListTitleBar.InterfaceC18782a, ShareNotePageIndicator.InterfaceC22583c {

    /* renamed from: A1 */
    public static final int f65329A1 = 65320;

    /* renamed from: B1 */
    public static final int f65330B1 = 62241;

    /* renamed from: C1 */
    public static final int f65331C1 = 662;

    /* renamed from: D1 */
    public static final int f65332D1 = 62247;

    /* renamed from: E1 */
    public static final int f65333E1 = 65289;

    /* renamed from: F1 */
    public static final int f65334F1 = 65296;

    /* renamed from: G1 */
    public static final int f65335G1 = 65297;

    /* renamed from: H1 */
    public static final int f65336H1 = 65298;

    /* renamed from: I1 */
    public static final int f65337I1 = 65299;

    /* renamed from: J1 */
    public static final int f65338J1 = 65300;

    /* renamed from: K1 */
    public static final String f65339K1 = "ShareDynamicListFragmentNew";

    /* renamed from: L1 */
    public static final int f65340L1 = 66;

    /* renamed from: M1 */
    public static final int f65341M1 = 88;

    /* renamed from: N1 */
    public static final int f65342N1 = 99;

    /* renamed from: O1 */
    public static final int f65343O1 = 65059;

    /* renamed from: P1 */
    public static final int f65344P1 = 5;

    /* renamed from: Q1 */
    public static final int f65345Q1 = 18;

    /* renamed from: R1 */
    public static final int f65346R1 = 19;

    /* renamed from: S1 */
    public static final int f65347S1 = 6;

    /* renamed from: T1 */
    public static final int f65348T1 = 2;

    /* renamed from: U1 */
    public static final int f65349U1 = 68;

    /* renamed from: V1 */
    public static final int f65350V1 = 33;

    /* renamed from: W1 */
    public static final int f65351W1 = 34;

    /* renamed from: X1 */
    public static String f65352X1 = "dynamic_note_check_pos";

    /* renamed from: Y1 */
    public static String f65353Y1 = "sp_dynamic_check_friend_group";

    /* renamed from: Z1 */
    public static String f65354Z1 = "sp_dynamic_check_friend_group_name";

    /* renamed from: a2 */
    public static final String f65355a2 = "sp_new_dynamic_note_book";

    /* renamed from: b2 */
    public static String f65356b2 = "dynamic_lastest_insert_note";

    /* renamed from: c2 */
    public static String f65357c2 = "recommend_groupid";

    /* renamed from: d2 */
    public static int f65358d2 = 88;

    /* renamed from: e2 */
    public static Executor f65359e2 = C10881c.m41487g();

    /* renamed from: s1 */
    public static final int f65360s1 = 3;

    /* renamed from: t1 */
    public static final int f65361t1 = 1;

    /* renamed from: u1 */
    public static final int f65362u1 = 62227;

    /* renamed from: v1 */
    public static final int f65363v1 = 62228;

    /* renamed from: w1 */
    public static final int f65364w1 = 1085;

    /* renamed from: x1 */
    public static final int f65365x1 = 1004;

    /* renamed from: y1 */
    public static final int f65366y1 = 1096;

    /* renamed from: z1 */
    public static final int f65367z1 = 1097;

    /* renamed from: A */
    public View f65368A;

    /* renamed from: B */
    public C8784t2 f65369B;

    /* renamed from: E */
    public View f65373E;

    /* renamed from: F */
    public View f65374F;

    /* renamed from: G */
    public int f65375G;

    /* renamed from: H */
    public C24207u f65376H;

    /* renamed from: K */
    public View f65379K;

    /* renamed from: M */
    public Activity f65381M;

    /* renamed from: N */
    public InterfaceC0162b f65382N;

    /* renamed from: P0 */
    public LoadMoreFooter f65385P0;

    /* renamed from: T */
    public ArrayList<DynamicDataInfo> f65389T;

    /* renamed from: V */
    public int f65391V;

    /* renamed from: V0 */
    public View f65392V0;

    /* renamed from: W */
    public List<String> f65393W;

    /* renamed from: W0 */
    public View f65394W0;

    /* renamed from: X */
    public CustomerDialog f65395X;

    /* renamed from: X0 */
    public View f65396X0;

    /* renamed from: Y */
    public SmartRefreshLayout f65397Y;

    /* renamed from: Y0 */
    public View f65398Y0;

    /* renamed from: Z */
    public String f65399Z;

    /* renamed from: Z0 */
    public View f65400Z0;

    /* renamed from: a0 */
    public String f65401a0;

    /* renamed from: a1 */
    public View f65402a1;

    /* renamed from: b0 */
    public View f65403b0;

    /* renamed from: b1 */
    public View f65404b1;

    /* renamed from: c0 */
    public View f65405c0;

    /* renamed from: c1 */
    public View f65406c1;

    /* renamed from: d1 */
    public View f65407d1;

    /* renamed from: e */
    public List<Parcelable> f65408e;

    /* renamed from: e1 */
    public TextView f65409e1;

    /* renamed from: f */
    public DynamicSwipeRecyclerView f65410f;

    /* renamed from: f1 */
    public boolean f65411f1;

    /* renamed from: g */
    public View f65412g;

    /* renamed from: g1 */
    public boolean f65413g1;

    /* renamed from: h */
    public View f65414h;

    /* renamed from: h1 */
    public InterfaceC18163f1 f65415h1;

    /* renamed from: i */
    public Button f65416i;

    /* renamed from: i1 */
    public DynamicNoteViewModel f65417i1;

    /* renamed from: j */
    public Button f65418j;

    /* renamed from: j1 */
    public OffsetLinearLayoutManager f65419j1;

    /* renamed from: k */
    public Button f65420k;

    /* renamed from: k1 */
    public int f65421k1;

    /* renamed from: l */
    public TextView f65422l;

    /* renamed from: l1 */
    public int f65423l1;

    /* renamed from: m */
    public ImageView f65424m;

    /* renamed from: m1 */
    public ShareNotePageIndicator f65425m1;

    /* renamed from: n */
    public LoaderManager f65426n;

    /* renamed from: n1 */
    public NestedScrollLayout f65427n1;

    /* renamed from: o */
    public ShareDynamicListAdapterNew f65428o;

    /* renamed from: o1 */
    public View f65429o1;

    /* renamed from: p */
    public TextView f65430p;

    /* renamed from: q */
    public C17334f f65432q;

    /* renamed from: r */
    public SearchBar f65434r;

    /* renamed from: s */
    public DynamicListTitleBar f65436s;

    /* renamed from: t */
    public C17337i f65437t;

    /* renamed from: w */
    public View f65440w;

    /* renamed from: x */
    public View f65441x;

    /* renamed from: y */
    public View f65442y;

    /* renamed from: z */
    public AppBarLayout f65443z;

    /* renamed from: u */
    public Boolean f65438u = Boolean.FALSE;

    /* renamed from: v */
    public Handler f65439v = new Handler();

    /* renamed from: C */
    public String f65370C = "shareDynamicFriendGroup";

    /* renamed from: D */
    public long f65372D = 0;

    /* renamed from: I */
    public boolean f65377I = false;

    /* renamed from: J */
    public boolean f65378J = false;

    /* renamed from: L */
    public String f65380L = "";

    /* renamed from: O */
    public boolean f65383O = true;

    /* renamed from: P */
    public TDynamicRecommendList<DynamicRecommend> f65384P = null;

    /* renamed from: Q */
    public boolean f65386Q = false;

    /* renamed from: R */
    public boolean f65387R = false;

    /* renamed from: S */
    public int f65388S = 200000001;

    /* renamed from: U */
    public int f65390U = 1;

    /* renamed from: C0 */
    public ArrayList<DynamicDataInfo> f65371C0 = new ArrayList<>();

    /* renamed from: p1 */
    public InterfaceC24057a f65431p1 = new C18151b1();

    /* renamed from: q1 */
    public C17328d f65433q1 = new C18154c1();

    /* renamed from: r1 */
    public InterfaceC33815h f65435r1 = new C18178l0();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$a */
    public class C18146a implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65444a;

        public C18146a(final NoteInfo val$noteInfo) {
            this.f65444a = val$noteInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null || !(note.getEditStatus() == 5 || note.getEditStatus() == 3 || note.getEditStatus() == 1)) {
                ShareDynamicListFragmentNew.this.m71233xc(this.f65444a);
            } else {
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, ShareDynamicListFragmentNew.this.getString(C8207R.string.forward_note_sync_message)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$a0 */
    public class C18147a0 implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65446a;

        public C18147a0(final DynamicDataInfo val$dynamicDataInfo) {
            this.f65446a = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            if (!((o11 == null || !(o11 instanceof Boolean)) ? false : ((Boolean) o11).booleanValue())) {
                ShareDynamicListFragmentNew.this.m71275kb(this.f65446a.getNote());
            }
            ShareDynamicListFragmentNew.this.f65408e.remove(this.f65446a);
            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
            EventBus.getDefault().post(new C32625w(this.f65446a.getNote()));
            ShareDynamicListFragmentNew.this.f65372D = System.currentTimeMillis();
            ShareDynamicListFragmentNew.this.m71128Ic();
            C17373o.m67576n(ShareDynamicListFragmentNew.this.f65381M).m67579j(this.f65446a.getNote().getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$a1 */
    public class C18148a1 implements InterfaceC24110v {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$a1$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ShareDynamicListFragmentNew.this.f65419j1.scrollToPositionWithOffset(ShareDynamicListFragmentNew.this.f65421k1 - 1, ShareDynamicListFragmentNew.this.f65423l1);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C18148a1() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (ShareDynamicListFragmentNew.this.f65382N == null && ShareDynamicListFragmentNew.this.f65413g1) {
                ShareDynamicListFragmentNew.this.f65408e.addAll(DynamicNoteViewModel.m73320e());
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                ShareDynamicListFragmentNew.this.m71270hb(DynamicNoteViewModel.m73321h());
                ShareDynamicListFragmentNew.this.f65439v.postDelayed(new a(), 500L);
            }
            if (ShareDynamicListFragmentNew.this.f65413g1) {
                ShareDynamicListFragmentNew.this.f65383O = false;
                return;
            }
            ShareDynamicListFragmentNew.this.m71123Hb(false);
            ShareDynamicListFragmentNew.this.f65383O = false;
            if (ShareDynamicListFragmentNew.this.f65382N == null) {
                ShareDynamicListFragmentNew.this.m71120Gc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$b */
    public class DialogInterfaceOnClickListenerC18149b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f65449a;

        public DialogInterfaceOnClickListenerC18149b(final Topic4Newest val$topic4Newest) {
            this.f65449a = val$topic4Newest;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareDynamicListFragmentNew.this.m71100Ac(this.f65449a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$b0 */
    public class C18150b0 implements Observer<C32518b<TData<String>>> {
        public C18150b0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<String>> tDataApiResponse) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$b1 */
    public class C18151b1 extends C24062c0 {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$b1$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                ShareDynamicListFragmentNew.this.m71267fc();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$b1$b */
        public class b implements InterfaceC24110v {
            public b() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                ShareDynamicListFragmentNew.this.m71267fc();
            }
        }

        public C18151b1() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            ShareDynamicListFragmentNew.this.m71241Ab(new a());
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            ShareDynamicListFragmentNew.this.m71241Ab(new b());
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$c */
    public class DialogInterfaceOnClickListenerC18152c implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65455a;

        public DialogInterfaceOnClickListenerC18152c(final NoteInfo val$mNote) {
            this.f65455a = val$mNote;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareDynamicListFragmentNew.this.m71237yc(this.f65455a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$c0 */
    public class RunnableC18153c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Uri val$videoUri;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$c0$a */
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
                    ShareDynamicListFragmentNew.this.m71264eb("camera", arrayList, null, null);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC18153c0(final Uri val$videoUri) {
            this.val$videoUri = val$videoUri;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            ShareDynamicListFragmentNew.this.f65439v.post(new a(C22795t0.m91471a(ShareDynamicListFragmentNew.this.getContext(), this.val$videoUri)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$c1 */
    public class C18154c1 extends C17328d {
        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: y */
        public void mo67106y(DynamicDataInfo mNoteInfo) {
            int i11 = 0;
            while (true) {
                if (i11 >= ShareDynamicListFragmentNew.this.f65371C0.size()) {
                    i11 = -1;
                    break;
                }
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) ShareDynamicListFragmentNew.this.f65371C0.get(i11);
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
                ShareDynamicListFragmentNew.this.f65371C0.remove(i11);
            } else {
                ShareDynamicListFragmentNew.this.f65371C0.add(mNoteInfo);
            }
            ShareDynamicListFragmentNew.this.m71278nc(ShareDynamicListFragmentNew.this.m71232xb(), ShareDynamicListFragmentNew.this.m71156Ua());
            ShareDynamicListFragmentNew.this.m71195lc();
            if (ShareDynamicListFragmentNew.this.f65428o != null) {
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
            }
        }

        public C18154c1() {
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: A */
        public void mo67080A(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71170ac(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: B */
        public void mo67081B(NoteInfo noteInfo) {
            ShareDynamicListFragmentNew.this.m71173bc(noteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: b */
        public void mo67083b(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71251Oa(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: c */
        public void mo67084c(DynamicDataInfo dynamicDataInfo, boolean isFocus) {
            ShareDynamicListFragmentNew.this.m71255Ra(dynamicDataInfo, isFocus);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: d */
        public void mo67085d(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71255Ra(dynamicDataInfo, true);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: e */
        public void mo67086e(DynamicDataInfo mNoteInfo) {
            ShareDynamicListFragmentNew.this.m71140Mb(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: f */
        public void mo67087f(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71169ab(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: g */
        public void mo67088g(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ShareDynamicListFragmentNew.this.m71262Za(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: h */
        public void mo67089h(String notebookCid, String notebookName) {
            ShareDynamicListFragmentNew.this.m71172bb(notebookCid, notebookName, "");
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: m */
        public void mo67094m(DynamicDataInfo dynamicDataInfo) {
            if (C33960f.m137134j(1000L)) {
                return;
            }
            ShareDynamicListFragmentNew.this.m71175cb(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: n */
        public void mo67095n(DynamicDataInfo mNoteInfo) {
            ShareDynamicListFragmentNew.this.m71252Ob(mNoteInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: o */
        public void mo67096o(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71149Qb(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: r */
        public void mo67099r(DynamicDataInfo mNoteInfo, View view) {
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(ShareDynamicListFragmentNew.this.f65381M)) {
                return;
            }
            int type = mNoteInfo.getType();
            if (type == 1 || type == 2 || type == 5) {
                ShareDynamicListFragmentNew.this.m71261Yb(mNoteInfo, view, type);
            }
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: x */
        public void mo67105x(DynamicDataInfo mNoteInfo, View v11) {
            ShareDynamicListFragmentNew.this.m71152Sb(mNoteInfo, v11);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: z */
        public void mo67107z(DynamicDataInfo dynamicDataInfo) {
            ShareDynamicListFragmentNew.this.m71229wc(dynamicDataInfo);
        }

        @Override // com.chaoxing.mobile.note.C17328d
        /* renamed from: w */
        public void mo67104w(DynamicDataInfo mNoteInfo) {
            String notebookCid;
            if (mNoteInfo.getNote() != null && mNoteInfo.getNote().getParent() != null && mNoteInfo.getNote().getParent().getCategory() == 5) {
                ShareDynamicListFragmentNew.this.m71160Vb(mNoteInfo);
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
                ShareDynamicListFragmentNew.this.m71163Wb();
                return;
            }
            NoteBook noteBookM67176C = C17334f.m67173u(ShareDynamicListFragmentNew.this.f65381M).m67176C(notebookCid);
            if (noteBookM67176C == null) {
                ShareDynamicListFragmentNew.this.m71169ab(mNoteInfo);
            } else if (noteBookM67176C.getCategory() == 5) {
                ShareDynamicListFragmentNew.this.m71160Vb(mNoteInfo);
            } else {
                NoteListResultFragment.m70744Xa(ShareDynamicListFragmentNew.this.f65381M, notebookCid);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$d */
    public class ViewOnClickListenerC18155d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65458a;

        /* renamed from: b */
        public final /* synthetic */ PopupWindow f65459b;

        public ViewOnClickListenerC18155d(final DynamicDataInfo val$mNoteInfo, final PopupWindow val$popupWindow) {
            this.f65458a = val$mNoteInfo;
            this.f65459b = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicListFragmentNew.this.m71143Nb(this.f65458a);
            this.f65459b.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$d0 */
    public class RunnableC18156d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$offsetY;
        final /* synthetic */ int val$scrollPosition;

        public RunnableC18156d0(final int val$scrollPosition, final int val$offsetY) {
            this.val$scrollPosition = val$scrollPosition;
            this.val$offsetY = val$offsetY;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$scrollPosition == 0 && this.val$offsetY == 0) {
                ShareDynamicListFragmentNew.this.f65419j1.scrollToPositionWithOffset(this.val$scrollPosition, this.val$offsetY);
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                ShareDynamicListFragmentNew.this.f65419j1.scrollToPositionWithOffset(this.val$scrollPosition + 1, this.val$offsetY);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$d1 */
    public class C18157d1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f65461a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 6) {
                return new DepDataLoader(ShareDynamicListFragmentNew.this.f65381M, args, String.class);
            }
            return null;
        }

        public C18157d1(DynamicDataInfo dynamicDataInfo) {
            this.f65461a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ShareDynamicListFragmentNew.this.f65426n.destroyLoader(6);
            ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，关闭动态中该内容失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < ShareDynamicListFragmentNew.this.f65408e.size()) {
                Parcelable parcelable = ShareDynamicListFragmentNew.this.f65408e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 1 && C26117w.m106852d(dynamicDataInfo.getCircle().getId(), this.f65461a.getCircle().getId())) {
                        ShareDynamicListFragmentNew.this.f65408e.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!ShareDynamicListFragmentNew.this.f65408e.isEmpty()) {
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                return;
            }
            ShareDynamicListFragmentNew.this.f65408e = new ArrayList();
            ShareDynamicListFragmentNew.this.f65428o.m18528E1(ShareDynamicListFragmentNew.this.f65408e);
            ShareDynamicListFragmentNew.this.f65428o.m71089e2(true);
            ShareDynamicListFragmentNew.this.f65417i1.m73335q();
            ShareDynamicListFragmentNew.this.m71274jc("--------CancelGroupVisibleCallback-----------");
            ShareDynamicListFragmentNew.this.m71123Hb(false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$e */
    public class ViewOnClickListenerC18158e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65463a;

        public ViewOnClickListenerC18158e(final PopupWindow val$popupWindow) {
            this.f65463a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f65463a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$e0 */
    public class C18159e0 implements Observer<Note> {

        /* renamed from: a */
        public final /* synthetic */ String f65465a;

        public C18159e0(final String val$cid) {
            this.f65465a = val$cid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null) {
                return;
            }
            Iterator<Parcelable> it = ShareDynamicListFragmentNew.this.f65408e.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Parcelable next = it.next();
                if (next instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                    if (dynamicDataInfo.getType() == 2) {
                        NoteInfo note2 = dynamicDataInfo.getNote();
                        if (C26117w.m106852d(note2.getCid(), this.f65465a)) {
                            note2.setEditorData(note.getEditorData());
                            note2.setAttachment(note.getAttachment());
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$e1 */
    public class C18160e1 implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public DynamicDataInfo f65467a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 5) {
                return new DepDataLoader(ShareDynamicListFragmentNew.this.f65381M, args, String.class);
            }
            return null;
        }

        public C18160e1(DynamicDataInfo dynamicDataInfo) {
            this.f65467a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ShareDynamicListFragmentNew.this.f65426n.destroyLoader(5);
            ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，话题删除失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, errorMsg).m23623s();
                return;
            }
            C14183l.m54785a().m54786b();
            C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, data.getMsg()).m23623s();
            ShareDynamicListFragmentNew.this.f65408e.remove(this.f65467a);
            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
            ShareDynamicListFragmentNew.this.m71128Ic();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$f */
    public class ViewOnClickListenerC18161f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65469a;

        public ViewOnClickListenerC18161f(final PopupWindow val$popupWindow) {
            this.f65469a = val$popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            this.f65469a.dismiss();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$f0 */
    public class ViewOnClickListenerC18162f0 implements View.OnClickListener {
        public ViewOnClickListenerC18162f0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicListFragmentNew.this.m71117Fc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$f1 */
    public interface InterfaceC18163f1 {
        /* renamed from: e */
        void mo71292e(boolean has);

        /* renamed from: z2 */
        void mo71293z2();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$g */
    public class C18164g implements Observer<C32518b<TMsg<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65472a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65473b;

        public C18164g(final boolean val$add, final DynamicDataInfo val$dynamicDataInfo) {
            this.f65472a = val$add;
            this.f65473b = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<String>> c32518b) {
            String errorMsg;
            if (c32518b.m132375f()) {
                return;
            }
            ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
            TMsg<String> tMsg = c32518b.f125855c;
            if (tMsg == null) {
                tMsg = new TMsg<>();
            }
            if (tMsg.getResult() == 1) {
                boolean z11 = this.f65472a;
                for (Parcelable parcelable : ShareDynamicListFragmentNew.this.f65408e) {
                    if (parcelable instanceof DynamicDataInfo) {
                        DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                        if (dynamicDataInfo.getType() == 1 && dynamicDataInfo.getCircle().getId().equals(this.f65473b.getCircle().getId())) {
                            dynamicDataInfo.getCircle().setAttention(z11 ? 1 : 0);
                        }
                    }
                }
                if (ShareDynamicListFragmentNew.this.f65417i1.f67647j != 6 && ShareDynamicListFragmentNew.this.f65417i1.f67647j != 7) {
                    ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                    return;
                }
                ShareDynamicListFragmentNew.this.f65408e = new ArrayList();
                ShareDynamicListFragmentNew.this.f65428o.m18528E1(ShareDynamicListFragmentNew.this.f65408e);
                ShareDynamicListFragmentNew.this.f65428o.m71089e2(true);
                ShareDynamicListFragmentNew.this.f65417i1.m73335q();
                ShareDynamicListFragmentNew.this.m71274jc("--------SetSpecialFocusGroupCallBack-----------");
                ShareDynamicListFragmentNew.this.m71123Hb(false);
                return;
            }
            if (!C26117w.m106867s(tMsg.getErrorMsg())) {
                errorMsg = tMsg.getErrorMsg();
            } else {
                errorMsg = "";
            }
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "加载失败了，稍候再试吧";
            }
            C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$g0 */
    public class C18165g0 implements InterfaceC40498c<List<Note>> {
        public C18165g0() {
        }

        /* renamed from: a */
        public List<Note> m71295a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM67273x = C17335g.m67238p(ShareDynamicListFragmentNew.this.getContext()).m67273x();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM67273x;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<Note> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Note> listM71295a = m71295a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM71295a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$g1 */
    public class C18166g1 implements LoaderManager.LoaderCallbacks<TMsg<String>> {

        /* renamed from: a */
        public DynamicDataInfo f65476a;

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TMsg<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 2) {
                return new MsgLoader(ShareDynamicListFragmentNew.this.f65381M, args, String.class);
            }
            return null;
        }

        public C18166g1(DynamicDataInfo dynamicDataInfo) {
            this.f65476a = dynamicDataInfo;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<String>> loader, TMsg<String> data) {
            ShareDynamicListFragmentNew.this.f65426n.destroyLoader(2);
            ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
            if (data == null || data.getResult() != 1) {
                String errorMsg = (data == null || C26117w.m106867s(data.getErrorMsg())) ? "" : data.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "关闭失败了,请重试";
                }
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, errorMsg).m23623s();
                return;
            }
            C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, data.getMsg()).m23623s();
            int i11 = 0;
            while (i11 < ShareDynamicListFragmentNew.this.f65408e.size()) {
                Parcelable parcelable = ShareDynamicListFragmentNew.this.f65408e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (dynamicDataInfo.getType() == 2 && C26117w.m106852d(dynamicDataInfo.getNote().getCreaterPuid(), this.f65476a.getNote().getCreaterPuid())) {
                        ShareDynamicListFragmentNew.this.f65408e.remove(dynamicDataInfo);
                        i11--;
                    }
                }
                i11++;
            }
            if (!ShareDynamicListFragmentNew.this.f65408e.isEmpty()) {
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                return;
            }
            ShareDynamicListFragmentNew.this.f65408e = new ArrayList();
            ShareDynamicListFragmentNew.this.f65428o.m18528E1(ShareDynamicListFragmentNew.this.f65408e);
            ShareDynamicListFragmentNew.this.f65428o.m71089e2(true);
            ShareDynamicListFragmentNew.this.f65417i1.m73335q();
            ShareDynamicListFragmentNew.this.m71274jc("--------ShieldHisNoteCallBack-----------");
            ShareDynamicListFragmentNew.this.m71123Hb(false);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<String>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$h */
    public class C18167h implements BaseQuickAdapter.InterfaceC5635k {
        public C18167h() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5635k
        /* renamed from: a */
        public void mo18645a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
            Parcelable parcelable;
            if (CommonUtils.isFastClick(1000L) || C26119y.m106919e0(ShareDynamicListFragmentNew.this.f65381M) || (parcelable = (Parcelable) baseQuickAdapter.getItem(i11)) == null) {
                return;
            }
            if (parcelable instanceof DynamicDataInfo) {
                ShareDynamicListFragmentNew.this.m71112Dc((DynamicDataInfo) parcelable, 1);
            } else if (parcelable instanceof DynamicRecommend) {
                ShareDynamicListFragmentNew.this.m71165Xb((DynamicRecommend) parcelable);
            } else if (parcelable instanceof DynamicRecommendList) {
                return;
            }
            if (!C26117w.m106867s(ShareDynamicListFragmentNew.this.f65417i1.f67649l)) {
                EventBus.getDefault().post(new C33064b(ShareDynamicListFragmentNew.this.f65381M));
            }
            if (ShareDynamicListFragmentNew.this.f65382N != null) {
                ShareDynamicListFragmentNew.this.f65382N.mo914w8();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$h0 */
    public class DialogInterfaceOnClickListenerC18168h0 implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Note f65479a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$h0$a */
        public class a implements C7685b.f {
            public a() {
            }

            @Override // com.chaoxing.libhtmleditor.manager.C7685b.f
            /* renamed from: a */
            public void mo29145a() {
                Intent intent = new Intent(ShareDynamicListFragmentNew.this.f65381M, (Class<?>) CreateNoteActivity.class);
                intent.putExtra("editMode", true);
                intent.putExtra("editPos", -1);
                intent.putExtra("noteId", DialogInterfaceOnClickListenerC18168h0.this.f65479a.getCid());
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, DialogInterfaceOnClickListenerC18168h0.this.f65479a.isCooperateNote());
                intent.putExtra("useNewEditor", DialogInterfaceOnClickListenerC18168h0.this.f65479a.getIsRtf() == 1);
                intent.putExtra("isSaveDraft", true);
                intent.putExtra("isShowSaveDraftPmt", true);
                intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                if (ShareDynamicListFragmentNew.this.f65417i1.f67647j != 3) {
                    ShareDynamicListFragmentNew.this.startActivity(intent);
                } else {
                    intent.putExtra("showNoteDetail", true);
                    ShareDynamicListFragmentNew.this.f65381M.startActivity(intent);
                }
            }
        }

        public DialogInterfaceOnClickListenerC18168h0(final Note val$note) {
            this.f65479a = val$note;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (ShareDynamicListFragmentNew.this.isAdded()) {
                C7685b.m29117f(ShareDynamicListFragmentNew.this.getContext()).m29130d(ShareDynamicListFragmentNew.this.f65381M, new a());
                dialog.dismiss();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$h1 */
    public final class C18169h1 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {
        public C18169h1() {
        }

        public /* synthetic */ C18169h1(ShareDynamicListFragmentNew shareDynamicListFragmentNew, C18175k c18175k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            NoteInfo note;
            ShareDynamicListFragmentNew.this.f65426n.destroyLoader(18);
            if (data == null || data.getResult() != 1 || (msg = data.getMsg()) == null) {
                return;
            }
            int type = msg.getType();
            for (Parcelable parcelable : ShareDynamicListFragmentNew.this.f65408e) {
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 2 && dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && msg.getNote() != null && C26117w.m106852d(note.getCid(), msg.getNote().getCid())) {
                        msg.getNote().setFlowerData(dynamicDataInfo.getNote().getFlowerData());
                        msg.getNote().setOpenedState(dynamicDataInfo.getNote().getOpenedState());
                        dynamicDataInfo.setNote(msg.getNote());
                        if (ShareDynamicListFragmentNew.this.f65428o != null) {
                            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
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
                return new MsgLoader(ShareDynamicListFragmentNew.this.f65381M, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$i */
    public class C18170i implements BaseQuickAdapter.InterfaceC5636l {
        public C18170i() {
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter.InterfaceC5636l
        /* renamed from: a */
        public boolean mo18646a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
            DynamicDataInfo dynamicDataInfo;
            int type;
            if (CommonUtils.isFastClick(500L) || C26119y.m106919e0(ShareDynamicListFragmentNew.this.f65381M)) {
                return false;
            }
            Parcelable parcelable = (Parcelable) baseQuickAdapter.getItem(i11);
            if (parcelable != null && (parcelable instanceof DynamicDataInfo) && ((type = (dynamicDataInfo = (DynamicDataInfo) parcelable).getType()) == 1 || type == 2 || type == 5)) {
                ShareDynamicListFragmentNew.this.m71261Yb(dynamicDataInfo, view, type);
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$i0 */
    public class ViewOnClickListenerC18171i0 implements View.OnClickListener {
        public ViewOnClickListenerC18171i0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicListFragmentNew.this.m71163Wb();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$i1 */
    public final class C18172i1 implements LoaderManager.LoaderCallbacks<TMsg<DynamicDataInfo>> {

        /* renamed from: a */
        public String f65485a;

        public C18172i1(String id2) {
            this.f65485a = id2;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TMsg<DynamicDataInfo>> loader, TMsg<DynamicDataInfo> data) {
            DynamicDataInfo msg;
            Topic4Newest topic;
            ShareDynamicListFragmentNew.this.f65426n.destroyLoader(19);
            if (data.getResult() != 1 || (msg = data.getMsg()) == null || msg.getTopic() == null || msg.getCircle() == null) {
                return;
            }
            int type = msg.getType();
            for (int i11 = 0; i11 < ShareDynamicListFragmentNew.this.f65408e.size(); i11++) {
                Parcelable parcelable = ShareDynamicListFragmentNew.this.f65408e.get(i11);
                if (parcelable instanceof DynamicDataInfo) {
                    DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                    if (type == 1 && dynamicDataInfo.getType() == 1 && (topic = dynamicDataInfo.getTopic()) != null) {
                        if (C26117w.m106852d(this.f65485a, topic.getId() + "")) {
                            ShareDynamicListFragmentNew.this.f65408e.remove(parcelable);
                            ShareDynamicListFragmentNew.this.f65408e.add(i11, msg);
                            if (ShareDynamicListFragmentNew.this.f65428o != null) {
                                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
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
                return new MsgLoader(ShareDynamicListFragmentNew.this.f65381M, args, DynamicDataInfo.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TMsg<DynamicDataInfo>> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$j */
    public class C18173j implements PopupWindow.OnDismissListener {

        /* renamed from: a */
        public final /* synthetic */ View f65487a;

        public C18173j(final View val$cover) {
            this.f65487a = val$cover;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.f65487a.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$j0 */
    public class C18174j0 extends RecyclerView.OnScrollListener {
        public C18174j0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            super.onScrollStateChanged(recyclerView, newState);
            ShareDynamicListFragmentNew.this.m71134Kb();
            if (newState == 1) {
                C6414o.m23258P();
            }
            if (ShareDynamicListFragmentNew.this.f65382N != null && newState != 0) {
                C8162a.m31301a(ShareDynamicListFragmentNew.this.getActivity().getCurrentFocus());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            if (ShareDynamicListFragmentNew.this.f65419j1 == null) {
                return;
            }
            int iComputeVerticalScrollOffset = ShareDynamicListFragmentNew.this.f65419j1.computeVerticalScrollOffset(null);
            C6335d.m22919d().mo22905d("ShareDynamicNote", "----height----" + iComputeVerticalScrollOffset);
            if (iComputeVerticalScrollOffset > ShareDynamicListFragmentNew.this.f65375G * 3) {
                if (C16969g.m65746l().m65750D(ShareDynamicListFragmentNew.this.f65381M)) {
                    C16969g.m65746l().m65747A(0);
                    C16969g.m65746l().m65766m();
                }
                ShareDynamicListFragmentNew.this.f65424m.setVisibility(0);
                return;
            }
            ShareDynamicListFragmentNew.this.f65424m.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$k */
    public class C18175k implements InterfaceC40499d<Void> {
        public C18175k() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ShareDynamicListFragmentNew.this.f65381M)) {
                return;
            }
            ShareDynamicListFragmentNew.this.m71245Ec();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$k0 */
    public class ViewOnClickListenerC18176k0 implements View.OnClickListener {
        public ViewOnClickListenerC18176k0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ShareDynamicListFragmentNew.this.m71117Fc();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$l */
    public class ViewOnClickListenerC18177l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65492a;

        /* renamed from: b */
        public final /* synthetic */ int f65493b;

        /* renamed from: c */
        public final /* synthetic */ DynamicDataInfo f65494c;

        public ViewOnClickListenerC18177l(final PopupWindow val$pw, final int val$type, final DynamicDataInfo val$dataInfo) {
            this.f65492a = val$pw;
            this.f65493b = val$type;
            this.f65494c = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65492a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65492a.dismiss();
            }
            int i11 = this.f65493b;
            if (i11 == 1) {
                Topic4Newest topic = this.f65494c.getTopic();
                Group4Newest circle = this.f65494c.getCircle();
                Group group = new Group();
                group.setId(circle.getId());
                group.setLogo(circle.getLogo());
                group.setName(circle.getName());
                group.setIsCheck(circle.getIsCheck());
                topic.setGroup(group);
                C17351f.m67369e(ShareDynamicListFragmentNew.this.f65381M, C13449m.m51853n(topic));
            } else if (i11 == 2) {
                C17351f.m67369e(ShareDynamicListFragmentNew.this.f65381M, C13449m.m51839b(ShareDynamicListFragmentNew.this.f65381M, this.f65494c.getNote()));
            } else if (i11 == 5) {
                C17351f.m67369e(ShareDynamicListFragmentNew.this.f65381M, C13449m.m51855p(this.f65494c.getNotebook()));
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$l0 */
    public class C18178l0 implements InterfaceC33815h {
        public C18178l0() {
        }

        @Override // i20.InterfaceC33815h
        /* renamed from: Q7 */
        public void mo26508Q7(@NonNull InterfaceC32703g refreshLayout) {
            ShareDynamicListFragmentNew.this.m71179dc();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$m */
    public class ViewOnClickListenerC18179m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65497a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65498b;

        public ViewOnClickListenerC18179m(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f65497a = val$pw;
            this.f65498b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65497a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65497a.dismiss();
            }
            ShareDynamicListFragmentNew.this.m71259Xa(this.f65498b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$m0 */
    public class C18180m0 extends ClickableSpan {
        public C18180m0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            PersonGroup personGroupM98803T;
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (!C26117w.m106867s(ShareDynamicListFragmentNew.this.f65417i1.f67648k) && (personGroupM98803T = ShareDynamicListFragmentNew.this.f65376H.m98803T(ShareDynamicListFragmentNew.this.f65417i1.f67648k)) != null) {
                ShareDynamicListFragmentNew.this.m71258Ta(personGroupM98803T);
            }
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$n */
    public class ViewOnClickListenerC18181n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65501a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65502b;

        public ViewOnClickListenerC18181n(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f65501a = val$pw;
            this.f65502b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65501a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65501a.dismiss();
            }
            ShareDynamicListFragmentNew.this.m71149Qb(this.f65502b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$n0 */
    public class C18182n0 extends ClickableSpan {
        public C18182n0() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            ShareDynamicListFragmentNew.this.m71264eb("", null, null, null);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16737793);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$o */
    public class ViewOnClickListenerC18183o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65505a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65506b;

        public ViewOnClickListenerC18183o(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f65505a = val$pw;
            this.f65506b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65505a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65505a.dismiss();
            }
            ShareDynamicListFragmentNew.this.m71147Pb(this.f65506b.getNote());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$o0 */
    public class C18184o0 implements Observer<NoteGroup> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f65508a;

        public C18184o0(final InterfaceC24110v val$operable) {
            this.f65508a = val$operable;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteGroup noteGroup) throws NumberFormatException {
            int id2;
            String groupId;
            String name;
            if (noteGroup != null) {
                id2 = noteGroup.getId();
                groupId = noteGroup.getGroupId();
                name = noteGroup.getName();
            } else {
                id2 = 0;
                groupId = null;
                name = null;
            }
            if (id2 == 0) {
                id2 = ShareDynamicListFragmentNew.this.f65417i1.f67646i;
            }
            if (id2 == 21) {
                C35167g.m139755u();
            } else if (id2 == 3) {
                C35167g.m139742h();
            }
            ShareDynamicListFragmentNew.this.f65436s.m74166z(id2, groupId, name);
            InterfaceC24110v interfaceC24110v = this.f65508a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$p */
    public class ViewOnClickListenerC18185p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f65510a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65511b;

        public ViewOnClickListenerC18185p(final PopupWindow val$pw, final DynamicDataInfo val$dataInfo) {
            this.f65510a = val$pw;
            this.f65511b = val$dataInfo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f65510a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f65510a.dismiss();
            }
            ShareDynamicListFragmentNew.this.m71250Lb(this.f65511b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$p0 */
    public class C18186p0 implements Observer<TDataDynamicList<DynamicDataInfo>> {
        public C18186p0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(TDataDynamicList<DynamicDataInfo> data) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (C26117w.m106852d(ShareDynamicListFragmentNew.this.f65399Z, data.getRequest_tag())) {
                ShareDynamicListFragmentNew.this.f65397Y.mo121849V();
                ShareDynamicListFragmentNew.this.f65430p.setVisibility(8);
                ShareDynamicListFragmentNew.this.f65414h.setVisibility(8);
                ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
                int page = data.getPage();
                int result = data.getResult();
                if (result != 1 || data.getData() == null) {
                    if (result == -2) {
                        C6335d.m22919d().mo22909i("DynamicNote", "------observer------onChanged-----=result == -2");
                        ShareDynamicListFragmentNew.this.m71134Kb();
                        ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
                        if (ShareDynamicListFragmentNew.this.f65408e.size() == 0) {
                            ShareDynamicListFragmentNew.this.f65414h.setVisibility(0);
                            return;
                        } else {
                            ShareDynamicListFragmentNew.this.f65385P0.m31682d();
                            return;
                        }
                    }
                    C6335d.m22919d().mo22909i("DynamicNote", "------observer------onChanged-----=result != -2");
                    ShareDynamicListFragmentNew.this.m71134Kb();
                    ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
                    if (ShareDynamicListFragmentNew.this.f65408e.size() == 0) {
                        ShareDynamicListFragmentNew.this.f65414h.setVisibility(0);
                        return;
                    } else {
                        ShareDynamicListFragmentNew.this.f65385P0.m31682d();
                        return;
                    }
                }
                List<DynamicDataInfo> list = data.getData().getList();
                C6335d.m22919d().mo22909i("DynamicNote", "---------observer-----onChanged---------loadType==" + ShareDynamicListFragmentNew.this.f65417i1.f67647j + "----index_updateTime---" + ShareDynamicListFragmentNew.this.f65417i1.f67640c + "-------index_Id----" + ShareDynamicListFragmentNew.this.f65417i1.f67641d);
                ShareDynamicListFragmentNew.this.m71274jc("-----onChanged---------loadType==" + ShareDynamicListFragmentNew.this.f65417i1.f67647j + "----index_updateTime---" + ShareDynamicListFragmentNew.this.f65417i1.f67640c + "-------index_Id----" + ShareDynamicListFragmentNew.this.f65417i1.f67641d);
                if (page == 1) {
                    C6335d.m22919d().mo22909i("dynamicNote", "-----dealData----------------mNoteList.clear2();--------------");
                    ShareDynamicListFragmentNew.this.m71274jc("-----dealData----------------mNoteList.clear2();--------------");
                    ShareDynamicListFragmentNew.this.f65408e.clear();
                    if (ShareDynamicListFragmentNew.this.f65417i1.f67647j == 1 && data.getData().getJudgeAttention() == 1 && !C26117w.m106867s(data.getData().getMsg()) && ShareDynamicListFragmentNew.this.f65382N == null) {
                        ShareDynamicListFragmentNew.this.f65409e1.setText(data.getData().getMsg());
                        ShareDynamicListFragmentNew.this.f65368A.setVisibility(0);
                        ShareDynamicListFragmentNew.this.f65428o.m71094j2(true);
                    } else {
                        ShareDynamicListFragmentNew.this.f65368A.setVisibility(8);
                        ShareDynamicListFragmentNew.this.f65428o.m71094j2(false);
                    }
                }
                ShareDynamicListFragmentNew.this.f65417i1.f67640c = data.getData().getIndex_updateTime() + "";
                ShareDynamicListFragmentNew.this.f65393W = data.getData().getWordSegmentation();
                ShareDynamicListFragmentNew.this.f65417i1.f67641d = data.getData().getIndex_Id() + "";
                if (ShareDynamicListFragmentNew.this.f65382N == null) {
                    ShareDynamicListFragmentNew.this.m71271hc(list);
                    ShareDynamicListFragmentNew.this.m71254Qa(page);
                } else if (list != null && !list.isEmpty()) {
                    ShareDynamicListFragmentNew.this.f65408e.addAll(list);
                }
                ShareDynamicListFragmentNew.this.f65387R = data.isLoadServer();
                if (page == 3) {
                    ShareDynamicListFragmentNew.this.f65417i1.f67642e = ShareDynamicListFragmentNew.this.f65408e.size();
                }
                C6335d.m22919d().mo22909i("dynamicNote", "-----------dealData--------====" + ShareDynamicListFragmentNew.this.f65408e.size());
                if (ShareDynamicListFragmentNew.this.f65415h1 != null) {
                    ShareDynamicListFragmentNew.this.f65415h1.mo71292e(!ShareDynamicListFragmentNew.this.f65408e.isEmpty());
                }
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                if (ShareDynamicListFragmentNew.this.f65417i1.f67647j == 12) {
                    if (ShareDynamicListFragmentNew.this.f65382N == null) {
                        if (ShareDynamicListFragmentNew.this.f65408e.size() >= data.getData().getAllCount()) {
                            ShareDynamicListFragmentNew.this.f65410f.m131332o(false, false);
                            ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, false);
                        } else {
                            ShareDynamicListFragmentNew.this.f65410f.m131332o(false, true);
                            ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, true);
                        }
                    } else if (page >= data.getData().getPageCount()) {
                        ShareDynamicListFragmentNew.this.f65410f.m131332o(false, false);
                        ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, false);
                    } else {
                        ShareDynamicListFragmentNew.this.f65410f.m131332o(false, true);
                        ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, true);
                    }
                } else if (ShareDynamicListFragmentNew.this.f65417i1.f67640c.equals("-1")) {
                    ShareDynamicListFragmentNew.this.f65410f.m131332o(false, false);
                    ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, false);
                } else {
                    ShareDynamicListFragmentNew.this.f65410f.m131332o(false, true);
                    ShareDynamicListFragmentNew.this.f65385P0.mo31685g(false, true);
                }
                ShareDynamicListFragmentNew.this.m71134Kb();
                if (ShareDynamicListFragmentNew.this.f65408e.isEmpty()) {
                    ShareDynamicListFragmentNew.this.f65430p.setVisibility(0);
                    if (C26117w.m106867s(data.getMsg())) {
                        ShareDynamicListFragmentNew.this.f65430p.setText(C8207R.string.has_no_data);
                    } else {
                        ShareDynamicListFragmentNew.this.m71207pc(data.getMsg());
                    }
                } else {
                    ShareDynamicListFragmentNew.this.f65430p.setVisibility(8);
                }
                if (ShareDynamicListFragmentNew.this.f65382N == null) {
                    ShareDynamicListFragmentNew.this.m71257Sa(page);
                }
                ShareDynamicListFragmentNew.this.f65417i1.f67639b = page + 1;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$q */
    public class ViewOnTouchListenerC18187q implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ int f65514a;

        /* renamed from: b */
        public final /* synthetic */ int f65515b;

        /* renamed from: c */
        public final /* synthetic */ PopupWindow f65516c;

        public ViewOnTouchListenerC18187q(final int val$finalW, final int val$finalH, final PopupWindow val$pw) {
            this.f65514a = val$finalW;
            this.f65515b = val$finalH;
            this.f65516c = val$pw;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int x11 = (int) event.getX();
            int y11 = (int) event.getY();
            int i11 = this.f65514a;
            int i12 = this.f65515b;
            if (event.getAction() == 0 && (x11 < 0 || x11 >= i11 || y11 < 0 || y11 >= i12)) {
                PopupWindow popupWindow = this.f65516c;
                if (popupWindow != null && popupWindow.isShowing()) {
                    this.f65516c.dismiss();
                }
                return true;
            }
            if (event.getAction() == 4) {
                PopupWindow popupWindow2 = this.f65516c;
                if (popupWindow2 != null && popupWindow2.isShowing()) {
                    this.f65516c.dismiss();
                }
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$q0 */
    public class C18188q0 implements C18593k.x<TDynamicRecommendData<DynamicRecommend>> {

        /* renamed from: a */
        public final /* synthetic */ int f65518a;

        public C18188q0(final int val$page) {
            this.f65518a = val$page;
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: a */
        public void mo67987a(String tag) {
            if (C26117w.m106852d(ShareDynamicListFragmentNew.this.f65401a0, tag)) {
                ShareDynamicListFragmentNew.this.f65386Q = false;
            }
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo67989c(@Nullable TDynamicRecommendData<DynamicRecommend> data, String tag, int mPage) throws InterruptedException {
            if (!C26117w.m106852d(ShareDynamicListFragmentNew.this.f65401a0, tag) || data == null || C26119y.m106919e0(ShareDynamicListFragmentNew.this.f65381M)) {
                return;
            }
            ShareDynamicListFragmentNew.this.f65386Q = true;
            if (data.getResult() == 1 && data.getData() != null) {
                new ArrayList();
                String strM163454g = C40262a.m163454g(data);
                if (ShareDynamicListFragmentNew.f65358d2 != -1 && data.getData().getList() != null && !data.getData().getList().isEmpty() && !C26117w.m106867s(ShareDynamicListFragmentNew.f65357c2) && !C26117w.m106867s(AccountManager.m97946E().m97969F().getPuid()) && !C26117w.m106867s(strM163454g)) {
                    C17365g.m67503b(ShareDynamicListFragmentNew.this.f65381M).m67507e(ShareDynamicListFragmentNew.f65358d2, ShareDynamicListFragmentNew.f65357c2, 1, AccountManager.m97946E().m97969F().getPuid(), strM163454g);
                }
                ShareDynamicListFragmentNew.this.f65384P = data.getData();
                ShareDynamicListFragmentNew shareDynamicListFragmentNew = ShareDynamicListFragmentNew.this;
                shareDynamicListFragmentNew.f65390U = shareDynamicListFragmentNew.f65384P.getPageCount();
                ShareDynamicListFragmentNew.this.m71257Sa(this.f65518a);
                ShareDynamicListFragmentNew.this.f65417i1.f67643f++;
                if (ShareDynamicListFragmentNew.this.f65417i1.f67643f > ShareDynamicListFragmentNew.this.f65390U) {
                    ShareDynamicListFragmentNew.this.f65417i1.f67643f = 1;
                }
            }
            ShareDynamicListFragmentNew.this.f65428o.m71089e2(false);
        }

        @Override // com.chaoxing.mobile.note.util.C18593k.x
        /* renamed from: b */
        public void mo67988b(Throwable t11, String tag) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$r */
    public class C18189r implements Observer<Note> {
        public C18189r() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(Note note) {
            if (note == null) {
                C17373o.m67576n(ShareDynamicListFragmentNew.this.f65381M).m67591w();
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, ShareDynamicListFragmentNew.this.getString(C8207R.string.dynamic_move_note_failed_tip)).m23623s();
            } else {
                Intent intent = new Intent(ShareDynamicListFragmentNew.this.f65381M, (Class<?>) MoveFolderActivity.class);
                intent.putExtra("selNote", C32825f.m133578j().m133584b(note));
                ShareDynamicListFragmentNew.this.startActivityForResult(intent, 662);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$r0 */
    public class C18190r0 implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f65521a;

        /* renamed from: b */
        public final /* synthetic */ Class f65522b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public C18190r0(final Type[] val$args, final Class val$raw) {
            this.f65521a = val$args;
            this.f65522b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f65521a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f65522b;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$s */
    public class C18191s implements Observer<NoteBook> {
        public C18191s() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(NoteBook noteBook) {
            if (noteBook == null) {
                C17373o.m67576n(ShareDynamicListFragmentNew.this.f65381M).m67592x();
                return;
            }
            Intent intent = new Intent(ShareDynamicListFragmentNew.this.getActivity(), (Class<?>) MoveFolderActivity.class);
            intent.putExtra("selNoteBook", noteBook);
            ShareDynamicListFragmentNew.this.startActivityForResult(intent, 662);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$s0 */
    public class C18192s0 implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ NoteInfo f65524a;

        public C18192s0(final NoteInfo val$noteInfo) {
            this.f65524a = val$noteInfo;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData.getResult() == 1) {
                C14183l.m54785a().m54786b();
                C17355j.m67430a().m67433d(this.f65524a, NotifyFrom.TOPICBODY);
            }
            this.f65524a.setPraiseing(false);
            C17355j.m67430a().m67436g(this.f65524a.isPraiseing(), NotifyFrom.TOPICBODY, this.f65524a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$t */
    public class DialogInterfaceOnClickListenerC18193t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65526a;

        public DialogInterfaceOnClickListenerC18193t(final DynamicDataInfo val$dynamicDataInfo) {
            this.f65526a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareDynamicListFragmentNew.this.m71198mb(this.f65526a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$t0 */
    public class C18194t0 implements Observer<C32518b<TData<PraiseResult>>> {
        public C18194t0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            ShareDynamicListFragmentNew.this.f65438u = Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$u */
    public class DialogInterfaceOnClickListenerC18195u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65529a;

        public DialogInterfaceOnClickListenerC18195u(final DynamicDataInfo val$dynamicDataInfo) {
            this.f65529a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareDynamicListFragmentNew.this.m71186ib(this.f65529a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$u0 */
    public class C18196u0 implements Observer<C32518b<TData<PraiseResult>>> {
        public C18196u0() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<TData<PraiseResult>> tDataApiResponse) {
            if (tDataApiResponse.m132375f()) {
                return;
            }
            ShareDynamicListFragmentNew.this.f65438u = Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$v */
    public class C18197v implements InterfaceC40499d<List<Note>> {
        public C18197v() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<Note> notes) {
            if (notes != null && !notes.isEmpty()) {
                if (ShareDynamicListFragmentNew.this.isResumed()) {
                    ShareDynamicListFragmentNew.this.m71108Cc(notes.get(0));
                }
                ShareDynamicListFragmentNew.this.m71249Kc(notes);
            } else {
                if (ShareDynamicListFragmentNew.this.f65395X == null || !ShareDynamicListFragmentNew.this.f65395X.isShowing()) {
                    return;
                }
                ShareDynamicListFragmentNew.this.f65395X.dismiss();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$v0 */
    public class C18198v0 implements InterfaceC40499d<TData<PraiseResult>> {

        /* renamed from: a */
        public final /* synthetic */ Topic4Newest f65533a;

        public C18198v0(final Topic4Newest val$topic4Newest) {
            this.f65533a = val$topic4Newest;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TData<PraiseResult> pPraiseResultTData) {
            if (pPraiseResultTData != null && pPraiseResultTData.getResult() == 1) {
                if (this.f65533a.getIsPraise() == 0) {
                    this.f65533a.setIsPraise(1);
                    Topic4Newest topic4Newest = this.f65533a;
                    topic4Newest.setPraise_count(topic4Newest.getPraise_count() + 1);
                } else {
                    this.f65533a.setIsPraise(0);
                    Topic4Newest topic4Newest2 = this.f65533a;
                    topic4Newest2.setPraise_count(topic4Newest2.getPraise_count() - 1);
                }
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                C14183l.m54785a().m54786b();
                C14133d0.m54344a().m54347d(this.f65533a, NotifyFrom.TOPICBODY);
            } else if (pPraiseResultTData != null && !C26117w.m106867s(pPraiseResultTData.getErrorMsg())) {
                C6518a.m23606k(ShareDynamicListFragmentNew.this.getActivity(), pPraiseResultTData.getErrorMsg()).m23623s();
            }
            ShareDynamicListFragmentNew.this.f65438u = Boolean.FALSE;
            C14133d0.m54344a().m54350g(ShareDynamicListFragmentNew.this.f65438u.booleanValue(), NotifyFrom.TOPICBODY, this.f65533a);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$w */
    public class DialogInterfaceOnClickListenerC18199w implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65535a;

        public DialogInterfaceOnClickListenerC18199w(final DynamicDataInfo val$dynamicDataInfo) {
            this.f65535a = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ShareDynamicListFragmentNew.this.m71273jb(this.f65535a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$w0 */
    public class DialogInterfaceOnClickListenerC18200w0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC18200w0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) throws InterruptedException {
            ShareDynamicListFragmentNew.this.m71194lb();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$x */
    public class C18201x implements Observer<Object> {

        /* renamed from: a */
        public final /* synthetic */ DynamicDataInfo f65538a;

        public C18201x(final DynamicDataInfo val$dynamicDataInfo) {
            this.f65538a = val$dynamicDataInfo;
        }

        @Override // androidx.lifecycle.Observer
        public void onChanged(Object o11) {
            ShareDynamicListFragmentNew.this.f65408e.remove(this.f65538a);
            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
            ShareDynamicListFragmentNew.this.m71128Ic();
            C17373o.m67576n(ShareDynamicListFragmentNew.this.f65381M).m67579j(this.f65538a.getNotebook().getCid(), null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$x0 */
    public class C18202x0 implements Observer<C32518b<TMsg<String>>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f65540a;

        /* renamed from: b */
        public final /* synthetic */ String f65541b;

        public C18202x0(final boolean val$add, final String val$uid) {
            this.f65540a = val$add;
            this.f65541b = val$uid;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<String>> tMsgApiResponse) {
            if (tMsgApiResponse.m132375f()) {
                return;
            }
            TMsg<String> tMsg = tMsgApiResponse.f125855c;
            if (tMsg == null) {
                tMsg = new TMsg<>();
            }
            ShareDynamicListFragmentNew.this.f65412g.setVisibility(8);
            if (tMsg.getResult() == 1) {
                if (this.f65540a) {
                    ShareDynamicListFragmentNew.this.f65376H.m98845z(this.f65541b);
                } else {
                    ShareDynamicListFragmentNew.this.f65376H.m98775D0(this.f65541b);
                }
                if (ShareDynamicListFragmentNew.this.f65417i1.f67647j != 6 && ShareDynamicListFragmentNew.this.f65417i1.f67647j != 7) {
                    ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
                    return;
                }
                ShareDynamicListFragmentNew.this.f65408e = new ArrayList();
                ShareDynamicListFragmentNew.this.f65428o.m18528E1(ShareDynamicListFragmentNew.this.f65408e);
                ShareDynamicListFragmentNew.this.f65428o.m71089e2(true);
                ShareDynamicListFragmentNew.this.f65417i1.m73335q();
                ShareDynamicListFragmentNew.this.m71274jc("--------SetSpecialFocusCallBack-----------");
                ShareDynamicListFragmentNew.this.m71123Hb(false);
                return;
            }
            String errorMsg = tMsg.getErrorMsg();
            if (C26117w.m106865q(errorMsg)) {
                errorMsg = "加载失败了，稍候再试吧";
            }
            C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, errorMsg).m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$y */
    public class DialogInterfaceOnClickListenerC18203y implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ int f65543a;

        /* renamed from: b */
        public final /* synthetic */ DynamicDataInfo f65544b;

        public DialogInterfaceOnClickListenerC18203y(final int val$type, final DynamicDataInfo val$dynamicDataInfo) {
            this.f65543a = val$type;
            this.f65544b = val$dynamicDataInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (this.f65543a != 1) {
                if (ShareDynamicListFragmentNew.this.f65376H.m98823k0(this.f65544b.getCreateId())) {
                    ShareDynamicListFragmentNew.this.m71284uc(this.f65544b.getCreateId(), false);
                    return;
                } else {
                    ShareDynamicListFragmentNew.this.m71236yb(this.f65544b);
                    return;
                }
            }
            Group4Newest circle = this.f65544b.getCircle();
            if (circle == null || circle.getAttention() != 1) {
                ShareDynamicListFragmentNew.this.m71159Va(this.f65544b);
            } else {
                ShareDynamicListFragmentNew.this.m71219tc(this.f65544b, false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$y0 */
    public class RunnableC18204y0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$list;

        public RunnableC18204y0(final List val$list) {
            this.val$list = val$list;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (Note note : this.val$list) {
                note.getEditorData();
                note.setIsNormalSave(0);
                C17335g.m67238p(ShareDynamicListFragmentNew.this.f65381M).m67243F(note);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$z */
    public class C18205z implements C15859d2.b {

        /* renamed from: a */
        public final /* synthetic */ DynamicGroup f65546a;

        public C18205z(final DynamicGroup val$dynamicGroup) {
            this.f65546a = val$dynamicGroup;
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        public void onSuccess() {
            this.f65546a.setJoin(true);
            ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
            GroupManager.m53092I(ShareDynamicListFragmentNew.this.getActivity()).m53128Y(ShareDynamicListFragmentNew.this.getActivity(), GroupManager.LoadMode.REFRESH);
        }

        @Override // com.chaoxing.mobile.group.p230ui.C15859d2.b
        /* renamed from: b */
        public void mo53605b(String failedMessage) {
            if (!C26117w.m106867s(failedMessage)) {
                C6518a.m23606k(ShareDynamicListFragmentNew.this.f65381M, failedMessage).m23623s();
            }
            if (failedMessage.equals("已加入过该小组") && !this.f65546a.isJoin()) {
                this.f65546a.setJoin(true);
                ShareDynamicListFragmentNew.this.f65428o.notifyDataSetChanged();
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
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.ui.ShareDynamicListFragmentNew$z0 */
    public class ViewOnClickListenerC18206z0 implements View.OnClickListener {
        public ViewOnClickListenerC18206z0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.InterfaceC32249g
    /* renamed from: b */
    public void mo26576b() {
        m71123Hb(false);
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ac */
    public void m71100Ac(Topic mTopic) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51853n(mTopic));
        C13449m.m51830T(this.f65381M, sourceData, this.f65417i1.f67647j);
    }

    /* renamed from: Bb */
    private void m71103Bb() {
        if (this.f65382N == null) {
            C18592j.m73088c().m73090b(this.f65381M);
        }
    }

    /* renamed from: Bc */
    private void m71104Bc(final Topic4Newest topic4Newest) {
        CustomerDialog customerDialog = new CustomerDialog(this.f65381M);
        customerDialog.m24858C(getString(C8207R.string.forward_topic_share_message));
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18149b(topic4Newest));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cc */
    public void m71108Cc(Note note) {
        CustomerDialog customerDialog = this.f65395X;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f65395X.dismiss();
        }
        CustomerDialog customerDialog2 = new CustomerDialog(this.f65381M);
        this.f65395X = customerDialog2;
        customerDialog2.m24858C("你有一篇未完成的笔记已保存至草稿箱，是否继续编辑？");
        this.f65395X.m24864I("暂不编辑", null).m24869N("继续编辑", new DialogInterfaceOnClickListenerC18168h0(note));
        this.f65395X.show();
    }

    /* renamed from: Db */
    private void m71111Db(View view) {
        this.f65434r = (SearchBar) view.findViewById(C8207R.id.search_main_page);
        this.f65440w = view.findViewById(C8207R.id.notebook_bar);
        this.f65443z = (AppBarLayout) view.findViewById(C8207R.id.ab_layout_share_page);
        this.f65441x = view.findViewById(C8207R.id.indicator_share_page);
        this.f65434r.setMode(C16970h.m65784f());
        DynamicListTitleBar dynamicListTitleBar = (DynamicListTitleBar) view.findViewById(C8207R.id.viewTitleBar);
        this.f65436s = dynamicListTitleBar;
        dynamicListTitleBar.setOnClickListener(new ViewOnClickListenerC18162f0());
        this.f65442y = view.findViewById(C8207R.id.pageIndicatorContainer);
        ShareNotePageIndicator shareNotePageIndicator = (ShareNotePageIndicator) view.findViewById(C8207R.id.pageIndicator);
        this.f65425m1 = shareNotePageIndicator;
        this.f65436s.setPageIndicator(shareNotePageIndicator);
        this.f65425m1.setOnIndicatorCallback(this);
        NestedScrollLayout nestedScrollLayout = (NestedScrollLayout) view.findViewById(C8207R.id.view_nested_scroll);
        this.f65427n1 = nestedScrollLayout;
        nestedScrollLayout.setMode(1);
        ((TextView) view.findViewById(C8207R.id.tv_content)).setText(this.f65381M.getString(C8207R.string.dynamic_my_note));
        ((CircleImageView) view.findViewById(C8207R.id.iv_icon)).setImageResource(C8207R.drawable.icon_dynamic_notebook);
        this.f65440w.setOnClickListener(new ViewOnClickListenerC18171i0());
        this.f65409e1 = (TextView) this.f65368A.findViewById(C8207R.id.tv_header);
        View viewFindViewById = view.findViewById(C8207R.id.ivCamera);
        this.f65403b0 = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        View viewFindViewById2 = view.findViewById(C8207R.id.ivVoice);
        this.f65405c0 = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f65405c0.setOnClickListener(this);
        this.f65392V0 = view.findViewById(C8207R.id.edit_container);
        m71195lc();
        this.f65394W0 = view.findViewById(C8207R.id.rl_delete);
        this.f65396X0 = view.findViewById(C8207R.id.rl_move);
        this.f65398Y0 = view.findViewById(C8207R.id.rl_Share);
        this.f65400Z0 = view.findViewById(C8207R.id.rl_subject);
        this.f65402a1 = view.findViewById(C8207R.id.deleteCover);
        this.f65404b1 = view.findViewById(C8207R.id.moveCover);
        this.f65406c1 = view.findViewById(C8207R.id.shareCover);
        this.f65407d1 = view.findViewById(C8207R.id.subCover);
        view.findViewById(C8207R.id.ivRec).setVisibility(8);
        view.findViewById(C8207R.id.ivRec).setOnClickListener(this);
        this.f65396X0.setOnClickListener(this);
        this.f65394W0.setOnClickListener(this);
        this.f65398Y0.setOnClickListener(this);
        this.f65400Z0.setOnClickListener(this);
        SmartRefreshLayout smartRefreshLayout = (SmartRefreshLayout) view.findViewById(C8207R.id.refresh_layout);
        this.f65397Y = smartRefreshLayout;
        smartRefreshLayout.mo121848U(this.f65435r1);
        this.f65410f = (DynamicSwipeRecyclerView) view.findViewById(C8207R.id.listView);
        OffsetLinearLayoutManager offsetLinearLayoutManager = new OffsetLinearLayoutManager(this.f65381M, 1, false);
        this.f65419j1 = offsetLinearLayoutManager;
        this.f65410f.setLayoutManager(offsetLinearLayoutManager);
        this.f65410f.setFocusableInTouchMode(false);
        this.f65410f.setFocusable(false);
        this.f65410f.setHasFixedSize(true);
        this.f65410f.setPreLoadCount(5);
        this.f65410f.getItemAnimator().setAddDuration(0L);
        this.f65410f.getItemAnimator().setChangeDuration(0L);
        this.f65410f.getItemAnimator().setMoveDuration(0L);
        this.f65410f.getItemAnimator().setRemoveDuration(0L);
        ((SimpleItemAnimator) this.f65410f.getItemAnimator()).setSupportsChangeAnimations(false);
        m71146Pa();
        this.f65408e = new ArrayList();
        ShareDynamicListAdapterNew shareDynamicListAdapterNew = new ShareDynamicListAdapterNew(this.f65408e);
        this.f65428o = shareDynamicListAdapterNew;
        shareDynamicListAdapterNew.setHasStableIds(true);
        this.f65412g = view.findViewById(C8207R.id.viewLoading);
        this.f65414h = view.findViewById(C8207R.id.viewReload);
        View viewFindViewById3 = view.findViewById(C8207R.id.viewReload2);
        this.f65374F = viewFindViewById3;
        viewFindViewById3.setClickable(false);
        TextView textView = (TextView) view.findViewById(C8207R.id.tvNoDataTip);
        this.f65430p = textView;
        textView.setText("亲，小伙伴还没有共享笔记哦");
        this.f65414h.setOnClickListener(this);
        this.f65410f.addOnScrollListener(new C18174j0());
        this.f65434r.setOnClickListener(this);
        Button button = (Button) view.findViewById(C8207R.id.btnLeft);
        this.f65416i = button;
        button.setOnClickListener(this);
        this.f65416i.setText("");
        this.f65416i.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.navigation_img_back, 0, 0, 0);
        Button button2 = (Button) view.findViewById(C8207R.id.btnRight);
        this.f65418j = button2;
        button2.setOnClickListener(this);
        Button button3 = (Button) view.findViewById(C8207R.id.btnRight2);
        this.f65420k = button3;
        button3.setOnClickListener(this);
        this.f65422l = (TextView) view.findViewById(C8207R.id.tvTitle);
        this.f65424m = (ImageView) view.findViewById(C8207R.id.ivBackTop);
        this.f65373E = view.findViewById(C8207R.id.container);
        this.f65424m.setOnClickListener(new ViewOnClickListenerC18176k0());
        C16970h.m65788k(this);
        m71162Wa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Gc */
    public void m71120Gc() {
        C17371m.m67556j(this.f65381M).m67557k(new C18175k());
    }

    /* renamed from: Hc */
    public static ParameterizedType m71124Hc(final Class raw, final Type... args) {
        return new C18190r0(args, raw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ic */
    public void m71128Ic() {
        if (!this.f65408e.isEmpty()) {
            this.f65430p.setVisibility(8);
            m71134Kb();
        } else {
            this.f65430p.setVisibility(0);
            m71134Kb();
            m71207pc("");
        }
    }

    /* renamed from: Jb */
    public static ShareDynamicListFragmentNew m71131Jb(String noteBookCid, String noteBookName, String kw2) {
        ShareDynamicListFragmentNew shareDynamicListFragmentNew = new ShareDynamicListFragmentNew();
        if (!C26117w.m106867s(noteBookCid)) {
            Bundle bundle = new Bundle();
            bundle.putString("noteBookCid", noteBookCid);
            bundle.putString("noteBookName", noteBookName);
            shareDynamicListFragmentNew.setArguments(bundle);
        }
        return shareDynamicListFragmentNew;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kb */
    public void m71134Kb() {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f65410f.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if ((this.f65410f.getAdapter().getItemCount() - this.f65410f.getHeaderCount()) - this.f65410f.getFooterCount() <= iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition || iFindLastVisibleItemPosition <= 1) {
            this.f65385P0.m31681c();
        } else {
            this.f65385P0.m31683e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Mb */
    public void m71140Mb(final DynamicDataInfo dynamicDataInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f65381M);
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
                if (this.f65376H.m98823k0(dynamicDataInfo.getCreateId())) {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshowatta));
                } else {
                    customerDialog.m24858C(getString(C8207R.string.Timeline_Donotshow));
                }
            }
            customerDialog.m24864I(getString(C8207R.string.Timeline_code_Cancel), null);
            customerDialog.m24869N(getString(C8207R.string.Timeline_code_Sure), new DialogInterfaceOnClickListenerC18203y(type, dynamicDataInfo));
            customerDialog.show();
        }
    }

    /* renamed from: Pa */
    private void m71146Pa() {
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(getContext());
        this.f65385P0 = loadMoreFooter;
        this.f65410f.m131320b(loadMoreFooter);
        this.f65410f.setLoadMoreView(this.f65385P0);
        this.f65410f.setAutoLoadMore(true);
        this.f65385P0.mo31679a(this);
        this.f65410f.setLoadMoreListener(this);
        this.f65385P0.m31681c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pb */
    public void m71147Pb(NoteInfo noteInfo) {
        if (noteInfo == null) {
            return;
        }
        C17267s.m66914h(this.f65381M, 1, new Gson().m107913D(C13449m.m51839b(this.f65381M, noteInfo)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sb */
    public void m71152Sb(final DynamicDataInfo mNoteInfo, View v11) {
        View viewInflate = LayoutInflater.from(this.f65381M).inflate(C8207R.layout.dynamic_popwindow_view, (ViewGroup) null);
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
        viewFindViewById2.setOnClickListener(new ViewOnClickListenerC18155d(mNoteInfo, popupWindow));
        textView3.setOnClickListener(new ViewOnClickListenerC18158e(popupWindow));
        viewFindViewById.setOnClickListener(new ViewOnClickListenerC18161f(popupWindow));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(new BitmapDrawable());
        popupWindow.setFocusable(true);
        popupWindow.showAtLocation(v11, 80, 0, 0);
        C6778g.m24682d().m24684b(popupWindow);
    }

    /* renamed from: Tb */
    private void m71154Tb() {
        Bundle bundle = new Bundle();
        NoteBook noteBook = new NoteBook();
        noteBook.setCid("-4");
        noteBook.setName(getContext().getString(C8207R.string.comment_cooperate_note));
        noteBook.setOpenedState(0);
        bundle.putParcelable("noteBook", noteBook);
        C8107h.m31050e(this, NoteListCooperateFragment.class, bundle, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public boolean m71156Ua() {
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 5 || next.getType() == 1) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: Ub */
    private void m71157Ub(DynamicDataInfo noteInfo, int openType) {
        NoteInfo note;
        LastReply lastReply;
        int type = noteInfo.getType();
        if (openType == 1) {
            if (type == 2) {
                C16351k.m63141b("openNote", "点击笔记，开始初始化页面");
                NoteInfo note2 = noteInfo.getNote();
                Intent intent = new Intent(this.f65381M, (Class<?>) ShowNoteActivity.class);
                intent.putExtra("enterMarkType", 3);
                intent.putExtra("noteId", note2.getCid());
                intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note2.isCooperateNote());
                if (noteInfo.getIsRecom() == 1) {
                    intent.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent.putExtra("canClickTitle", true);
                intent.putExtra("createrId", note2.getCreaterId());
                intent.putExtra("createrPuId", note2.getCreaterPuid());
                intent.putExtra("notebookCid", note2.getNotebookCid());
                if (TextUtils.isEmpty(note2.getNotebookName())) {
                    note2.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                intent.putExtra("canOpenDirect", this.f65417i1.f67647j == 22);
                if (this.f65417i1.f67647j == 3) {
                    intent.putExtra("showNoteDetail", true);
                }
                intent.putExtra("loadType", this.f65417i1.f67647j);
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
                Intent intent2 = new Intent(this.f65381M, (Class<?>) TopicBodyActivity.class);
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
                    Intent intent3 = new Intent(this.f65381M, (Class<?>) ShowNoteActivity.class);
                    intent3.putExtra("enterMarkType", 3);
                    intent3.putExtra("noteId", note3.getCid());
                    intent3.putExtra(NewCommonHtmlEditorFragment.f25548R1, note3.isCooperateNote());
                    if (noteInfo.getIsRecom() == 1) {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36893z);
                    } else {
                        intent3.putExtra(C10883e.f36843a, C10883e.f36814A);
                    }
                    intent3.putExtra("canClickTitle", true);
                    intent3.putExtra("canOpenDirect", this.f65417i1.f67647j == 22);
                    if (this.f65417i1.f67647j == 3) {
                        intent3.putExtra("showNoteDetail", true);
                    }
                    intent3.putExtra("loadType", this.f65417i1.f67647j);
                    intent3.putExtra("createrPuId", note3.getCreaterPuid());
                    intent3.putExtra("createrId", note3.getCreaterId());
                    intent3.putExtra("notebookCid", note3.getNotebookCid());
                    intent3.putExtra("notebookName", note3.getNotebookName());
                    intent3.putExtra("isScrollToReply", true);
                    this.f65381M.startActivity(intent3);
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
            Intent intent4 = new Intent(this.f65381M, (Class<?>) TopicBodyActivity.class);
            intent4.putExtra("args", bundle2);
            this.f65381M.startActivity(intent4);
            return;
        }
        if (openType == 3) {
            if (type != 1) {
                if (type != 2 || (lastReply = (note = noteInfo.getNote()).getLastReply()) == null) {
                    return;
                }
                Intent intent5 = new Intent(this.f65381M, (Class<?>) ShowNoteActivity.class);
                intent5.putExtra("enterMarkType", 3);
                intent5.putExtra("noteId", note.getCid());
                intent5.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
                intent5.putExtra("from", C10883e.f36823G);
                intent5.putExtra(C33668q.f128739i, lastReply.getReplyId());
                if (noteInfo.getIsRecom() == 1) {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36893z);
                } else {
                    intent5.putExtra(C10883e.f36843a, C10883e.f36814A);
                }
                intent5.putExtra("canClickTitle", true);
                intent5.putExtra("canOpenDirect", this.f65417i1.f67647j == 22);
                if (this.f65417i1.f67647j == 3) {
                    intent5.putExtra("showNoteDetail", true);
                }
                intent5.putExtra("loadType", this.f65417i1.f67647j);
                intent5.putExtra("createrPuId", note.getCreaterPuid());
                intent5.putExtra("createrId", note.getCreaterId());
                intent5.putExtra("notebookCid", note.getNotebookCid());
                intent5.putExtra("notebookName", note.getNotebookName());
                this.f65381M.startActivity(intent5);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f65339K1, "openDynamicInfo...");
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
            Intent intent6 = new Intent(this.f65381M, (Class<?>) TopicBodyActivity.class);
            intent6.putExtra("args", bundle3);
            this.f65381M.startActivity(intent6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m71159Va(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f65426n.destroyLoader(6);
            this.f65412g.setVisibility(0);
            String strM86774M = C21883s.m86774M(dynamicDataInfo.getTopic().getCircleId(), AccountManager.m97946E().m97969F().getUid(), 0);
            Bundle bundle = new Bundle();
            bundle.putString("url", strM86774M);
            this.f65426n.initLoader(6, bundle, new C18157d1(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Vb */
    public void m71160Vb(DynamicDataInfo dynamicDataInfo) {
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

    /* renamed from: Wa */
    private void m71162Wa() {
        this.f65373E.setBackgroundResource(C16970h.m65785g(this.f65381M, C8207R.color.background));
        this.f65410f.setBackgroundResource(C16970h.m65785g(this.f65381M, C8207R.color.background));
        this.f65422l.setTextColor(C16970h.m65782d(this.f65381M, C8207R.color.CommentTextColor));
        this.f65436s.f68845c.setTextColor(C16970h.m65782d(this.f65381M, C8207R.color.CommentTextColor));
        this.f65434r.m87451a(C16970h.m65784f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wb */
    public void m71163Wb() {
        Bundle bundle = new Bundle();
        ComponentCallbacks2 componentCallbacks2 = this.f65381M;
        if (componentCallbacks2 == null) {
            return;
        }
        if (!(componentCallbacks2 instanceof InterfaceC2923f) || !(componentCallbacks2 instanceof InterfaceC2922e)) {
            C6335d.m22919d().m23008u().mo22909i(f65339K1, "toNoteListResultActivity...");
            C8107h.m31050e(this, NoteListResultFragment.class, bundle, 1085);
            return;
        }
        HubFragment hubFragmentMo4108a1 = ((InterfaceC2923f) componentCallbacks2).mo4108a1();
        if (hubFragmentMo4108a1 == null) {
            C6335d.m22919d().m23008u().mo22909i(f65339K1, "---hubFragment == null...");
            C8107h.m31050e(this, NoteListResultFragment.class, bundle, 1085);
        } else {
            C6335d.m22919d().m23008u().mo22909i(f65339K1, "toNoteListResultFragment...");
            hubFragmentMo4108a1.m22179j9(NoteListResultFragment.m70737Sa(bundle));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m71172bb(String notebookCid, String notebookName, String noteCid) {
        Intent intent = new Intent(this.f65381M, (Class<?>) ShareNoteListActivity.class);
        intent.putExtra("noteBookCid", notebookCid);
        intent.putExtra("noteBookName", notebookName);
        intent.putExtra("enterMarkType", 3);
        intent.putExtra("noteCid", noteCid);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: cb */
    public void m71175cb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        int i11 = this.f65417i1.f67647j;
        if (i11 == 21) {
            C35167g.m139724G();
        } else if (i11 == 3) {
            C35167g.m139754t();
        }
        m71112Dc(dynamicDataInfo, 2);
    }

    /* renamed from: cc */
    private void m71176cc(Topic4Newest topic4Newest) {
        int i11 = this.f65417i1.f67647j;
        if (i11 == 21) {
            C35167g.m139723F();
        } else if (i11 == 3) {
            C35167g.m139753s();
        }
        String strM86883Ta = topic4Newest.getIsPraise() == 0 ? C21883s.m86883Ta(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid()) : C21883s.m86858S(topic4Newest.getUuid(), AccountManager.m97946E().m97969F().getPuid(), topic4Newest.getBbsid());
        C14168f0 c14168f0 = new C14168f0(this.f65381M);
        this.f65438u = Boolean.TRUE;
        C14133d0.m54344a().m54350g(this.f65438u.booleanValue(), NotifyFrom.TOPICBODY, topic4Newest);
        c14168f0.m54600d(this, strM86883Ta, new C18198v0(topic4Newest));
    }

    /* renamed from: db */
    private void m71178db() {
        NoteBook noteBook;
        Intent intent = new Intent(getContext(), (Class<?>) CreateNoteHeJiActivity.class);
        EditRecord editRecordM73073a = C18588f.m73073a(this.f65381M, 1);
        NoteBook noteBook2 = null;
        if (editRecordM73073a != null) {
            String info_json = editRecordM73073a.getInfo_json();
            if (C26117w.m106867s(info_json)) {
                String cid = editRecordM73073a.getCid();
                if ("-1".equals(cid) || TextUtils.isEmpty(cid)) {
                    noteBook = new NoteBook();
                    noteBook.setCid("");
                } else {
                    noteBook = C17334f.m67173u(this.f65381M).m67176C(cid);
                }
            } else {
                try {
                    noteBook = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                    if (noteBook == null) {
                        String cid2 = editRecordM73073a.getCid();
                        if ("-1".equals(cid2) || TextUtils.isEmpty(cid2)) {
                            noteBook = new NoteBook();
                            try {
                                noteBook.setCid("");
                            } catch (Exception unused) {
                            }
                        } else {
                            noteBook = C17334f.m67173u(this.f65381M).m67176C(cid2);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        } else {
            noteBook = null;
        }
        if (noteBook == null || (noteBook.getCategory() != 5 && noteBook.getCategory() != 6)) {
            noteBook2 = noteBook;
        }
        intent.putExtra("_note_data_holder_id", m71214sb().m31237g());
        intent.putExtra("pNoteBook", noteBook2);
        startActivityForResult(intent, 65299);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: dc */
    public void m71179dc() {
        int i11 = this.f65417i1.f67647j;
        if (i11 != 12 && this.f65382N == null) {
            if (i11 == 3) {
                NoteGroup selNoteGroup = this.f65436s.getSelNoteGroup();
                if (selNoteGroup != null && C24207u.m98746M(this.f65381M).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(selNoteGroup.getGroupId())) != null) {
                    m71272ic();
                }
            } else {
                m71272ic();
            }
        }
        this.f65417i1.m73335q();
        this.f65428o.m71089e2(true);
        if (this.f65388S == 200000001) {
            this.f65388S = 5;
        } else {
            this.f65388S = 200000001;
        }
        this.f65426n.destroyLoader(88);
        this.f65384P = null;
        m71274jc("--------refreshData-----------");
        m71123Hb(true);
    }

    /* renamed from: gb */
    private void m71183gb() {
        ArrayList arrayList = new ArrayList();
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2) {
                if (next.getNote() != null) {
                    arrayList.add(next.getNote());
                }
            } else if (next.getType() == 5) {
                C6518a.m23606k(this.f65381M, "暂不支持").m23623s();
                return;
            }
        }
        C21572l.m85065c(this.f65381M, null, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ib */
    public void m71186ib(DynamicDataInfo dynamicDataInfo) {
        this.f65417i1.m73333o(dynamicDataInfo.getNote()).observe(this, new C18147a0(dynamicDataInfo));
    }

    /* renamed from: kc */
    private void m71191kc() {
        View view;
        AppBarLayout appBarLayout = this.f65443z;
        if (appBarLayout != null) {
            CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams()).getBehavior();
            if (behavior instanceof AppBarLayout.Behavior) {
                AppBarLayout.Behavior behavior2 = (AppBarLayout.Behavior) behavior;
                if (behavior2.getTopAndBottomOffset() != 0) {
                    behavior2.setTopAndBottomOffset(0);
                }
            }
        }
        if (this.f65427n1 == null || (view = this.f65441x) == null) {
            return;
        }
        if (view.getVisibility() == 0) {
            this.f65427n1.m90306b();
        } else {
            this.f65427n1.m90305a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lc */
    public void m71195lc() {
        if (this.f65371C0.isEmpty()) {
            this.f65392V0.setVisibility(8);
        } else {
            this.f65392V0.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: mb */
    public void m71198mb(DynamicDataInfo dynamicDataInfo) {
        try {
            this.f65426n.destroyLoader(5);
            this.f65412g.setVisibility(0);
            Topic4Newest topic = dynamicDataInfo.getTopic();
            String strM87227r1 = C21883s.m87227r1(AccountManager.m97946E().m97969F().getPuid(), String.valueOf(topic.getCircleId()), topic.getBbsid(), topic.getUuid(), String.valueOf(topic.getId()));
            Bundle bundle = new Bundle();
            bundle.putString("url", strM87227r1);
            this.f65426n.initLoader(5, bundle, new C18160e1(dynamicDataInfo));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: oc */
    private void m71203oc() {
        this.f65428o.m18543J1(new C18167h());
        this.f65428o.m18549L1(new C18170i());
    }

    /* renamed from: pb */
    private int m71206pb(int firstVisibleItem) {
        View childAt = this.f65410f.getChildAt(firstVisibleItem);
        if (childAt == null) {
            return -1;
        }
        return childAt.getHeight() * firstVisibleItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: pc */
    public void m71207pc(String tip) {
        NoteGroup selNoteGroup = this.f65436s.getSelNoteGroup();
        if (C26117w.m106867s(tip) && selNoteGroup != null && 21 != selNoteGroup.getId()) {
            this.f65430p.setText("亲，小伙伴还没有共享笔记哦");
            return;
        }
        if (selNoteGroup != null && 3 == selNoteGroup.getId()) {
            int iIndexOf = tip.indexOf("添加");
            if (iIndexOf < 0) {
                this.f65430p.setText(tip);
                return;
            }
            SpannableString spannableString = new SpannableString(tip);
            spannableString.setSpan(new C18180m0(), iIndexOf, iIndexOf + 2, 33);
            this.f65430p.setText(spannableString);
            this.f65430p.setMovementMethod(LinkMovementMethod.getInstance());
            return;
        }
        if (selNoteGroup == null || 21 != selNoteGroup.getId()) {
            this.f65430p.setText(tip);
            return;
        }
        if (C26117w.m106867s(tip)) {
            tip = getString(C8207R.string.timeline_dynamic_page_nodata_tip);
        }
        String string = getString(C8207R.string.timeline_dynamic_page_write_note);
        int iIndexOf2 = tip.indexOf(string);
        if (iIndexOf2 < 0) {
            this.f65430p.setText(tip);
            return;
        }
        SpannableString spannableString2 = new SpannableString(tip);
        spannableString2.setSpan(new C18182n0(), iIndexOf2, string.length() + iIndexOf2, 33);
        this.f65430p.setText(spannableString2);
        this.f65430p.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* renamed from: sb */
    private DataHolder m71214sb() {
        return DataHolder.m31235r(this, SelectNoteData.class).m31239k(m71282rb()).m31238j(true);
    }

    /* renamed from: sc */
    private void m71215sc(DynamicDataInfo dynamicDataInfo, String puid, int status) {
        this.f65426n.destroyLoader(2);
        this.f65412g.setVisibility(0);
        String strM86979a8 = C21883s.m86979a8(AccountManager.m97946E().m97969F().getPuid(), puid, status);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86979a8);
        this.f65426n.initLoader(2, bundle, new C18166g1(dynamicDataInfo));
    }

    /* renamed from: tb */
    private void m71218tb(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        this.f65426n.destroyLoader(18);
        String strM86909V8 = C21883s.m86909V8(this.f65381M, mNote.getCid(), 1, 200);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86909V8);
        this.f65426n.initLoader(18, bundle, new C18169h1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: tc */
    public void m71219tc(DynamicDataInfo dynamicDataInfo, boolean z11) {
        this.f65412g.setVisibility(0);
        this.f65417i1.m73324d(dynamicDataInfo.getCircle().getId(), AccountManager.m97946E().m97969F().getUid(), z11 ? 1 : 0).observe(this, new C18164g(z11, dynamicDataInfo));
    }

    /* renamed from: vc */
    private void m71225vc() {
        Attachment attachmentM51855p;
        ArrayList arrayList = new ArrayList();
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2 && next.getNote() != null) {
                Attachment attachmentM51839b = C13449m.m51839b(this.f65381M, next.getNote());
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
        C13449m.m51822L(this.f65381M, 1, sourceData, arrayList, 65297, this.f65417i1.f67647j);
    }

    /* renamed from: wb */
    private void m71228wb(DynamicSubject dynamicSubject) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(dynamicSubject.getResUrl());
        webViewerParams.setTitle(dynamicSubject.getResTitle());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setShowCloseBtnOnForwardPage(1);
        Intent intent = new Intent(this.f65381M, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        this.f65381M.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wc */
    public void m71229wc(DynamicDataInfo dynamicDataInfo) {
        NoteBook notebook;
        if (dynamicDataInfo == null) {
            return;
        }
        int i11 = this.f65417i1.f67647j;
        if (i11 == 21) {
            C35167g.m139756v();
        } else if (i11 == 3) {
            C35167g.m139743i();
        }
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            Topic4Newest topic = dynamicDataInfo.getTopic();
            Group4Newest circle = dynamicDataInfo.getCircle();
            Group group = new Group();
            group.setId(circle.getId());
            group.setLogo(circle.getLogo());
            group.setName(circle.getName());
            group.setIsCheck(circle.getIsCheck());
            topic.setGroup(group);
            if (circle.getIsCheck() == 1) {
                m71104Bc(topic);
                return;
            } else {
                m71100Ac(topic);
                return;
            }
        }
        if (type == 2) {
            NoteInfo note = dynamicDataInfo.getNote();
            try {
                this.f65417i1.m73330l(note.getCid()).observe(getViewLifecycleOwner(), new C18146a(note));
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        if (type != 5 || (notebook = dynamicDataInfo.getNotebook()) == null) {
            return;
        }
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51855p(notebook));
        C13449m.m51830T(this.f65381M, sourceData, this.f65417i1.f67647j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xb */
    public boolean m71232xb() {
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xc */
    public void m71233xc(NoteInfo mNote) {
        if (mNote == null) {
            return;
        }
        if (C26117w.m106852d(mNote.getCreaterPuid(), AccountManager.m97946E().m97969F().getPuid()) || !(mNote.getOpenedState() == 0 || mNote.getOpenedState() == 2)) {
            m71237yc(mNote);
        } else {
            m71240zc(mNote);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yc */
    public void m71237yc(NoteInfo mNote) {
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(2);
        sourceData.setChatAttachment(C13449m.m51839b(this.f65381M, mNote));
        C13449m.m51831U(this.f65381M, sourceData, 65296, this.f65417i1.f67647j);
    }

    /* renamed from: zc */
    private void m71240zc(final NoteInfo mNote) {
        CustomerDialog customerDialog = new CustomerDialog(this.f65381M);
        if (mNote.getOpenedState() == 0) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_private_message));
        } else if (mNote.getOpenedState() == 2) {
            customerDialog.m24858C(getString(C8207R.string.pcenter_notes_share_limit_message));
        }
        customerDialog.m24862G(C8207R.string.cancel, null);
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC18152c(mNote));
        customerDialog.show();
    }

    /* renamed from: Ab */
    public void m71241Ab(InterfaceC24110v operable) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (this.f65382N != null || this.f65413g1) {
            if (operable != null) {
                operable.mo30046a();
                return;
            }
            return;
        }
        this.f65436s.setType(0);
        this.f65436s.mo74162h();
        if (!C22775j0.m91363b(this.f65381M, f65352X1)) {
            try {
                this.f65417i1.m73332n(AccountManager.m97946E().m97969F().getPuid()).observe(getViewLifecycleOwner(), new C18184o0(operable));
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
        int iM91364c = C22775j0.m91364c(this.f65381M, f65352X1, 0);
        String strM91367f = C22775j0.m91367f(this.f65381M, f65353Y1, "");
        String strM91367f2 = C22775j0.m91367f(this.f65381M, f65354Z1, "");
        NoteGroup noteGroup = new NoteGroup();
        noteGroup.setId(iM91364c);
        noteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
        noteGroup.setGroupId(strM91367f);
        noteGroup.setName(strM91367f2);
        this.f65417i1.m73327i(noteGroup);
        C22775j0.m91372k(this.f65381M, f65352X1);
        C22775j0.m91372k(this.f65381M, f65353Y1);
        C22775j0.m91372k(this.f65381M, f65354Z1);
        if (iM91364c == 0) {
            iM91364c = this.f65417i1.f67646i;
        }
        if (iM91364c == 21) {
            C35167g.m139755u();
        } else if (iM91364c == 3) {
            C35167g.m139742h();
        }
        this.f65436s.m74166z(iM91364c, strM91367f, strM91367f2);
        if (operable != null) {
            operable.mo30046a();
        }
    }

    @Override // com.chaoxing.mobile.note.widget.DynamicListTitleBar.InterfaceC18782a
    /* renamed from: D8 */
    public void mo71242D8(int noteGroupType) {
        if (noteGroupType != 21) {
            this.f65436s.setSelFriendGroupNew(this.f65425m1.getCurrentNoteGroup());
            this.f65436s.m74425o();
            this.f65440w.setVisibility(8);
            this.f65441x.setVisibility(0);
            this.f65441x.requestLayout();
            this.f65427n1.m90306b();
            return;
        }
        NoteGroup noteGroupM74422k = this.f65436s.m74422k(21, "");
        if (noteGroupM74422k == null) {
            this.f65436s.m74425o();
            noteGroupM74422k = this.f65436s.m74422k(21, "");
        }
        this.f65436s.setSelFriendGroupNew(noteGroupM74422k);
        this.f65440w.setVisibility(0);
        this.f65427n1.m90305a();
        this.f65441x.setVisibility(8);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator.InterfaceC22583c
    /* renamed from: E */
    public void mo71243E(View view) {
        this.f65436s.m74431u();
    }

    /* renamed from: Eb */
    public boolean m71244Eb() {
        return this.f65413g1;
    }

    /* renamed from: Fb */
    public boolean m71246Fb() {
        return this.f65411f1;
    }

    /* renamed from: Gb */
    public final boolean m71247Gb(NoteInfo note) {
        NoteInfo note2;
        for (Parcelable parcelable : this.f65408e) {
            if ((parcelable instanceof DynamicDataInfo) && (note2 = ((DynamicDataInfo) parcelable).getNote()) != null && C26117w.m106852d(note.getCid(), note2.getCid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Kc */
    public final void m71249Kc(List<Note> list) {
        f65359e2.execute(new RunnableC18204y0(list));
    }

    /* renamed from: Lb */
    public final void m71250Lb(DynamicDataInfo dataInfo) {
        if (this.f65382N != null) {
            InterfaceC18163f1 interfaceC18163f1 = this.f65415h1;
            if (interfaceC18163f1 != null) {
                interfaceC18163f1.mo71293z2();
                return;
            }
            return;
        }
        Intent intent = new Intent(this.f65381M, (Class<?>) ShareDynamicBatchEditActivity.class);
        Bundle bundle = new Bundle();
        bundle.putBoolean("isBatchEdit", true);
        bundle.putInt("shareDynamicType", this.f65417i1.f67647j);
        bundle.putString(this.f65370C, this.f65417i1.f67648k);
        bundle.putInt("page", this.f65417i1.f67639b);
        bundle.putString("index_Id", this.f65417i1.f67641d);
        bundle.putString("index_updateTime", this.f65417i1.f67640c);
        bundle.putInt("recommendPage", this.f65417i1.f67643f);
        bundle.putInt("recommendType", this.f65388S);
        bundle.putInt("recommendPageCount", this.f65390U);
        if (dataInfo != null) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.add(dataInfo);
            bundle.putParcelableArrayList("listSelected", arrayList);
        }
        int iFindFirstVisibleItemPosition = this.f65419j1.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f65419j1.findViewByPosition(iFindFirstVisibleItemPosition);
        int top2 = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
        C6335d.m22919d().mo22909i("offsetY", "offsetY====" + top2 + "-----vSearch.getHeight()===" + this.f65434r.getHeight() + "-----vItemMyNote.getHeight()====" + this.f65440w.getHeight());
        DynamicNoteViewModel.m73320e().clear();
        DynamicNoteViewModel.m73320e().addAll(this.f65408e);
        bundle.putInt("scrollPosition", iFindFirstVisibleItemPosition);
        bundle.putInt("offsetY", top2);
        intent.putExtras(bundle);
        startActivityForResult(intent, f65366y1);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (C26117w.m106852d(keyword, "testscorevoice")) {
            return;
        }
        this.f65417i1.f67649l = keyword;
        this.f65371C0.clear();
        this.f65408e = new ArrayList();
        C6335d.m22919d().mo22909i("dynamic", "-----------keyword--------====" + keyword);
        InterfaceC18163f1 interfaceC18163f1 = this.f65415h1;
        if (interfaceC18163f1 != null) {
            interfaceC18163f1.mo71292e(false);
        }
        this.f65385P0.m31681c();
        this.f65428o.m18528E1(this.f65408e);
        this.f65428o.m71089e2(true);
        this.f65417i1.m73335q();
        m71274jc("--------updateKeyword-----------");
        m71123Hb(false);
    }

    @Override // com.chaoxing.mobile.study.home.mainpage2.widget.ShareNotePageIndicator.InterfaceC22583c
    /* renamed from: P7 */
    public void mo71253P7(NoteGroup noteGroup) {
        this.f65436s.setSelFriendGroupNew(noteGroup);
    }

    /* renamed from: Qa */
    public final void m71254Qa(int page) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Note noteM67335w;
        NoteGroup selNoteGroup;
        int i11 = this.f65417i1.f67647j;
        if (i11 != 12 && this.f65382N == null && page == 1) {
            if (i11 == 3 && ((selNoteGroup = this.f65436s.getSelNoteGroup()) == null || C24207u.m98746M(this.f65381M).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(selNoteGroup.getGroupId())) == null)) {
                return;
            }
            String strM91367f = C22775j0.m91367f(this.f65381M, f65356b2, "");
            StringBuilder sb2 = new StringBuilder();
            this.f65389T.clear();
            if (!C26117w.m106867s(strM91367f)) {
                for (String str : strM91367f.split(",")) {
                    if (!C26117w.m106867s(str) && (noteM67335w = this.f65437t.m67335w(str)) != null) {
                        NoteInfo noteInfoConvertFromNote = NoteInfo.convertFromNote(noteM67335w);
                        if (!m71247Gb(noteInfoConvertFromNote)) {
                            ContentItems contentItems = new ContentItems(this.f65381M);
                            contentItems.setContentText(noteM67335w.getContent());
                            noteInfoConvertFromNote.setImgs(contentItems.getNoteImages());
                            noteInfoConvertFromNote.setContent(contentItems.getTxtContentText());
                            noteInfoConvertFromNote.setCreaterName(AccountManager.m97946E().m97969F().getName());
                            noteInfoConvertFromNote.setCreaterId(AccountManager.m97946E().m97969F().getUid());
                            noteInfoConvertFromNote.setCreaterPuid(AccountManager.m97946E().m97969F().getPuid());
                            NoteBook noteBookM67176C = this.f65432q.m67176C(noteInfoConvertFromNote.getNotebookCid());
                            if (noteBookM67176C == null) {
                                noteInfoConvertFromNote.setOpenedState(0);
                                noteInfoConvertFromNote.setNotebookName(getString(C8207R.string.comment_root_folder));
                            } else {
                                noteInfoConvertFromNote.setOpenedState(noteBookM67176C.getOpenedState());
                                noteInfoConvertFromNote.setNotebookName(noteBookM67176C.getName());
                            }
                            noteInfoConvertFromNote.setSchoolname(AccountManager.m97946E().m97969F().getSchoolname());
                            noteInfoConvertFromNote.setCreaterPic(AccountManager.m97946E().m97969F().getPic());
                            UserAuth userAuth = new UserAuth();
                            OperationAuth operationAuth = new OperationAuth();
                            operationAuth.setDelete(0);
                            userAuth.setOperationAuth(operationAuth);
                            ReplyAuth replyAuth = new ReplyAuth();
                            replyAuth.setDelete(1);
                            replyAuth.setAdd(1);
                            replyAuth.setTopSet(1);
                            replyAuth.setUpdate(0);
                            userAuth.setReplyAuth(replyAuth);
                            noteInfoConvertFromNote.setUserAuth(userAuth);
                            noteInfoConvertFromNote.setReadPersonCount(1);
                            noteInfoConvertFromNote.setS_readcount("1");
                            DynamicDataInfo dynamicDataInfo = new DynamicDataInfo();
                            dynamicDataInfo.setType(2);
                            dynamicDataInfo.setNote(noteInfoConvertFromNote);
                            if (noteM67335w.getVersion() == 0 && noteM67335w.getEditStatus() != 5 && noteM67335w.getEditStatus() != 2) {
                                if (noteInfoConvertFromNote.getOpenedState() != 0 || this.f65417i1.f67647j == 21) {
                                    this.f65389T.add(dynamicDataInfo);
                                }
                                sb2.append(str);
                                sb2.append(",");
                            }
                        }
                    }
                }
            }
            String string = sb2.toString();
            if (C26117w.m106867s(string)) {
                C22775j0.m91372k(this.f65381M, f65356b2);
            } else {
                C22775j0.m91371j(this.f65381M, f65356b2, string);
            }
            ArrayList<DynamicDataInfo> arrayList = this.f65389T;
            if (arrayList == null || arrayList.isEmpty()) {
                return;
            }
            this.f65408e.addAll(0, this.f65389T);
        }
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: R6 */
    public void mo67947R6(final DynamicGroup dynamicGroup) {
        Group group = new Group();
        group.setId(dynamicGroup.getId() + "");
        group.setName(dynamicGroup.getName());
        C15859d2 c15859d2M61111h = C15859d2.m61111h(this.f65381M, group, this.f65426n, 99);
        c15859d2M61111h.m61116j(new C18205z(dynamicGroup));
        c15859d2M61111h.m61113e();
    }

    /* renamed from: Ra */
    public void m71255Ra(DynamicDataInfo dynamicDataInfo, boolean add) {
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
            ValidateFriendActivity.m100023s5(this.f65381M, 65059, createrPuid, !add);
            return;
        }
        Topic4Newest topic = dynamicDataInfo.getTopic();
        if (topic == null) {
            return;
        }
        String str = topic.getCreaterId() + "";
        String create_puid = topic.getCreate_puid();
        if (!C26117w.m106867s(str)) {
            ValidateFriendActivity.m100022q5(this.f65381M, 65059, str, !add);
        } else {
            if (C26117w.m106867s(create_puid)) {
                return;
            }
            ValidateFriendActivity.m100023s5(this.f65381M, 65059, create_puid, !add);
        }
    }

    /* renamed from: Rb */
    public void m71256Rb(boolean hasFocus) {
        if (hasFocus) {
            m71103Bb();
            m71265ec();
        }
    }

    /* renamed from: Sa */
    public final void m71257Sa(int page) {
        TDynamicRecommendList<DynamicRecommend> tDynamicRecommendList;
        if (this.f65386Q && this.f65387R && (tDynamicRecommendList = this.f65384P) != null) {
            m71283rc(tDynamicRecommendList, page);
            this.f65428o.notifyDataSetChanged();
            this.f65384P = null;
        }
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: T3 */
    public void mo67950T3(DynamicPersonInfo dynamicPersonInfo) {
        ValidateFriendActivity.m100023s5(this.f65381M, 65059, dynamicPersonInfo.getPuid() + "", false);
    }

    /* renamed from: Ta */
    public void m71258Ta(PersonGroup personGroup) {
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

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: U4 */
    public void mo67952U4() {
        Bundle bundle = new Bundle();
        bundle.putString("title", getContext().getString(C8207R.string.pcenter_message_my_Persongroup));
        C8107h.m31050e(this, PersonGroupFragment.class, bundle, f65367z1);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
        this.f65382N = listener;
    }

    /* renamed from: Ya */
    public void m71260Ya() {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87331y0(this.f65381M, 2));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f65381M, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, 65320);
    }

    /* renamed from: Yb */
    public final void m71261Yb(final DynamicDataInfo dataInfo, View item, int type) {
        if (dataInfo == null || this.f65413g1) {
            return;
        }
        View viewFindViewById = item.findViewById(C8207R.id.cover);
        viewFindViewById.setVisibility(0);
        View viewInflate = LayoutInflater.from(this.f65381M).inflate(C8207R.layout.pw_toolbar_3_2, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchable(true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(this.f65381M.getResources().getColor(R.color.transparent)));
        popupWindow.setOnDismissListener(new C18173j(viewFindViewById));
        Button button = (Button) viewInflate.findViewById(C8207R.id.btn0_0);
        button.setVisibility(0);
        View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0_0);
        viewFindViewById2.setVisibility(0);
        button.setText(getString(C8207R.string.forward_copy));
        button.setOnClickListener(new ViewOnClickListenerC18177l(popupWindow, type, dataInfo));
        Button button2 = (Button) viewInflate.findViewById(C8207R.id.btn0);
        button2.setText(getString(C8207R.string.common_move));
        button2.setOnClickListener(new ViewOnClickListenerC18179m(popupWindow, dataInfo));
        View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line0);
        View viewFindViewById4 = viewInflate.findViewById(C8207R.id.line1);
        Button button3 = (Button) viewInflate.findViewById(C8207R.id.btn1);
        button3.setText(getString(C25727R.string.common_delete));
        button3.setOnClickListener(new ViewOnClickListenerC18181n(popupWindow, dataInfo));
        Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn2);
        button4.setText(getString(C8207R.string.pcenter_notice_daiban));
        button4.setOnClickListener(new ViewOnClickListenerC18183o(popupWindow, dataInfo));
        View viewFindViewById5 = viewInflate.findViewById(C8207R.id.line2);
        Button button5 = (Button) viewInflate.findViewById(C8207R.id.btn3);
        button5.setText(getString(C8207R.string.common_batch_edit));
        button5.setOnClickListener(new ViewOnClickListenerC18185p(popupWindow, dataInfo));
        if (type == 2) {
            button2.setVisibility(0);
            button3.setVisibility(0);
            viewFindViewById3.setVisibility(0);
            button4.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            button5.setVisibility(8);
            viewFindViewById5.setVisibility(8);
            if (this.f65382N == null) {
                button5.setVisibility(0);
                viewFindViewById5.setVisibility(0);
            }
            NoteInfo note = dataInfo.getNote();
            if (note != null && !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), note.getCreaterPuid()) && !C26117w.m106852d(AccountManager.m97946E().m97969F().getUid(), note.getCreaterId())) {
                button2.setVisibility(8);
                button3.setVisibility(8);
                viewFindViewById3.setVisibility(8);
                viewFindViewById4.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            }
        } else if (type == 1) {
            button2.setVisibility(8);
            if (this.f65417i1.f67647j != 21) {
                button3.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            } else {
                button3.setVisibility(0);
            }
            viewFindViewById3.setVisibility(8);
            button4.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            button5.setVisibility(8);
            viewFindViewById5.setVisibility(8);
        } else if (type == 5) {
            button2.setVisibility(0);
            button3.setVisibility(0);
            viewFindViewById3.setVisibility(0);
            button4.setVisibility(8);
            viewFindViewById4.setVisibility(8);
            button5.setVisibility(8);
            viewFindViewById5.setVisibility(8);
            if (this.f65382N == null) {
                button5.setVisibility(0);
                viewFindViewById5.setVisibility(0);
            }
            NoteBook notebook = dataInfo.getNotebook();
            if (notebook == null || !C26117w.m106852d(AccountManager.m97946E().m97969F().getPuid(), notebook.getCreaterPuid())) {
                button2.setVisibility(8);
                button3.setVisibility(8);
                viewFindViewById3.setVisibility(8);
                viewFindViewById4.setVisibility(8);
                viewFindViewById2.setVisibility(8);
            }
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        popupWindow.setTouchInterceptor(new ViewOnTouchListenerC18187q(measuredWidth, measuredHeight, popupWindow));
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

    /* renamed from: Za */
    public void m71262Za(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null) {
            return;
        }
        m71112Dc(dynamicDataInfo, 3);
    }

    /* renamed from: Zb */
    public final void m71263Zb(NoteBook notebook) {
        if (this.f65438u.booleanValue() || notebook == null) {
            return;
        }
        if (notebook.getIsPraise() == 0) {
            notebook.setIsPraise(1);
            notebook.setPraiseCount(notebook.getPraiseCount() + 1);
            notebook.addS_praisecount(1);
            this.f65438u = Boolean.TRUE;
            try {
                this.f65417i1.m73322b(notebook).observe(getViewLifecycleOwner(), new C18194t0());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            notebook.setIsPraise(0);
            if (notebook.getPraiseCount() > 0) {
                notebook.setPraiseCount(notebook.getPraiseCount() - 1);
                notebook.delS_praisecount(1);
            }
            try {
                this.f65417i1.m73323c(notebook).observe(getViewLifecycleOwner(), new C18196u0());
            } catch (Exception e12) {
                e12.printStackTrace();
            }
        }
        this.f65428o.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: e5 */
    public void mo67959e5(List<NoteGroup> noteGroups) {
        this.f65425m1.setNoteGroups(noteGroups);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    /* renamed from: eb */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m71264eb(String action, ArrayList<Attachment> attachmentArrayList, ArrayList<ForwardPictureInfo> pictureList, String ocr_text) {
        NoteBook noteBookM67177D;
        if (C33960f.m137134j(1000L)) {
            return;
        }
        Intent intent = new Intent(this.f65381M, (Class<?>) CreateNoteActivity.class);
        EditRecord editRecordM73073a = C18588f.m73073a(this.f65381M, 1);
        NoteBook noteBook = null;
        if (editRecordM73073a != null) {
            String info_json = editRecordM73073a.getInfo_json();
            if (C26117w.m106867s(info_json)) {
                String cid = editRecordM73073a.getCid();
                if ("-1".equals(cid) || TextUtils.isEmpty(cid)) {
                    noteBookM67177D = new NoteBook();
                    noteBookM67177D.setCid("");
                } else {
                    noteBookM67177D = C17334f.m67173u(this.f65381M).m67176C(cid);
                }
            } else {
                try {
                    noteBookM67177D = (NoteBook) C41243d.m166798a().m107935r(info_json, NoteBook.class);
                    if (noteBookM67177D == null) {
                        String cid2 = editRecordM73073a.getCid();
                        if ("-1".equals(cid2) || TextUtils.isEmpty(cid2)) {
                            noteBookM67177D = new NoteBook();
                            try {
                                noteBookM67177D.setCid("");
                            } catch (Exception unused) {
                                noteBook = noteBookM67177D;
                                noteBookM67177D = noteBook;
                                intent.putExtra("noteBook", noteBookM67177D);
                                intent.putExtra("action", action);
                                if (!C26117w.m106867s(ocr_text)) {
                                }
                                intent.putExtra("useNewEditor", true);
                                intent.putExtra("isSaveDraft", true);
                                if (attachmentArrayList != null) {
                                }
                                if (pictureList != null) {
                                }
                                if (!C18586d.m73064c(getContext())) {
                                    intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
                                }
                                intent.putExtra(C10883e.f36843a, C10883e.f36814A);
                                intent.putExtra("loadType", this.f65417i1.f67647j);
                                if (this.f65417i1.f67647j == 3) {
                                }
                            }
                        } else {
                            noteBookM67177D = C17334f.m67173u(this.f65381M).m67176C(cid2);
                        }
                    }
                } catch (Exception unused2) {
                }
            }
        } else {
            noteBookM67177D = this.f65432q.m67177D(null, NoteBook.SHARE_TO_PERSONAL);
        }
        intent.putExtra("noteBook", noteBookM67177D);
        intent.putExtra("action", action);
        if (!C26117w.m106867s(ocr_text)) {
            intent.putExtra("ocr_text", ocr_text);
        }
        intent.putExtra("useNewEditor", true);
        intent.putExtra("isSaveDraft", true);
        if (attachmentArrayList != null) {
            intent.putExtra("listAttachment", attachmentArrayList);
        }
        if (pictureList != null) {
            intent.putExtra("pictureList", pictureList);
        }
        if (!C18586d.m73064c(getContext()) || C0112b.m563d()) {
            intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, true);
        }
        intent.putExtra(C10883e.f36843a, C10883e.f36814A);
        intent.putExtra("loadType", this.f65417i1.f67647j);
        if (this.f65417i1.f67647j == 3) {
            startActivityForResult(intent, CreateNoteFragment.f63269f2);
        } else {
            intent.putExtra("showNoteDetail", true);
            startActivity(intent);
        }
    }

    /* renamed from: ec */
    public void m71265ec() {
        if (this.f65436s.f68844b.getVisibility() != 8) {
            this.f65436s.mo74162h();
            this.f65428o.notifyDataSetChanged();
            return;
        }
        this.f65428o.m71089e2(true);
        this.f65417i1.m73335q();
        this.f65426n.destroyLoader(88);
        this.f65384P = null;
        m71274jc("--------refreshFragmentData-----------");
        m71123Hb(false);
    }

    /* renamed from: fc */
    public void m71267fc() {
        this.f65408e.clear();
        this.f65428o.notifyDataSetChanged();
        this.f65385P0.m31681c();
        this.f65412g.setVisibility(0);
        this.f65417i1.m73335q();
        this.f65426n.destroyLoader(88);
        this.f65384P = null;
        this.f65428o.m71089e2(true);
        m71274jc("--------refreshList-----------");
        m71123Hb(false);
    }

    /* renamed from: gc */
    public final void m71268gc(List<DynamicRecommend> lis_third, int recommendType) {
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
                        if (GroupManager.m53092I(this.f65381M).m53124T(dynamicGroup.getId() + "")) {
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
                if (C26117w.m106867s(str) || this.f65376H.m98820h0(str) < 1) {
                    String str2 = dynamicPersonInfo.getUid() + "";
                    if (C26117w.m106867s(str2) || this.f65376H.m98819g0(str2) < 1) {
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

    @Override // com.chaoxing.mobile.note.widget.DynamicListTitleBar.InterfaceC18782a
    /* renamed from: h3 */
    public void mo71269h3(int noteGroupType) {
        if (noteGroupType == 21) {
            this.f65440w.setVisibility(0);
            this.f65441x.setVisibility(8);
        } else {
            this.f65440w.setVisibility(8);
            this.f65425m1.setNoteGroups(this.f65436s.getListGroup());
            this.f65441x.setVisibility(0);
            this.f65441x.requestLayout();
        }
    }

    /* renamed from: hb */
    public final void m71270hb(TDataDynamicList<DynamicDataInfo> data) {
        if (data == null) {
            return;
        }
        int page = data.getPage();
        int result = data.getResult();
        if (result != 1 || data.getData() == null) {
            if (result == -2) {
                m71134Kb();
                this.f65412g.setVisibility(8);
                if (this.f65408e.size() == 0) {
                    this.f65414h.setVisibility(0);
                    return;
                }
                return;
            }
            m71134Kb();
            this.f65412g.setVisibility(8);
            if (this.f65408e.size() == 0) {
                this.f65414h.setVisibility(0);
                return;
            }
            return;
        }
        if (page == 1) {
            if (this.f65417i1.f67647j == 1 && data.getData().getJudgeAttention() == 1 && !C26117w.m106867s(data.getData().getMsg()) && this.f65382N == null) {
                this.f65409e1.setText(data.getData().getMsg());
                this.f65368A.setVisibility(0);
                this.f65428o.m71094j2(true);
            } else {
                this.f65368A.setVisibility(8);
                this.f65428o.m71094j2(false);
            }
        }
        this.f65412g.setVisibility(8);
        this.f65417i1.f67640c = data.getData().getIndex_updateTime() + "";
        this.f65393W = data.getData().getWordSegmentation();
        this.f65417i1.f67641d = data.getData().getIndex_Id() + "";
        if (page == 3) {
            this.f65417i1.f67642e = this.f65408e.size();
        }
        InterfaceC18163f1 interfaceC18163f1 = this.f65415h1;
        if (interfaceC18163f1 != null) {
            interfaceC18163f1.mo71292e(!this.f65408e.isEmpty());
        }
        this.f65428o.notifyDataSetChanged();
        DynamicNoteViewModel dynamicNoteViewModel = this.f65417i1;
        if (dynamicNoteViewModel.f67647j == 12) {
            if (this.f65382N == null) {
                if (this.f65408e.size() >= data.getData().getAllCount()) {
                    this.f65410f.m131332o(false, false);
                    this.f65385P0.mo31685g(false, false);
                } else {
                    this.f65410f.m131332o(false, true);
                    this.f65385P0.mo31685g(false, true);
                }
            } else if (data.getData().getPage() >= data.getData().getPageCount()) {
                this.f65410f.m131332o(false, false);
                this.f65385P0.mo31685g(false, false);
            } else {
                this.f65410f.m131332o(false, true);
                this.f65385P0.mo31685g(false, true);
            }
        } else if (dynamicNoteViewModel.f67640c.equals("-1")) {
            this.f65410f.m131332o(false, false);
            this.f65385P0.mo31685g(false, false);
        } else {
            this.f65410f.m131332o(false, true);
            this.f65385P0.mo31685g(false, true);
        }
        m71134Kb();
        if (this.f65408e.isEmpty()) {
            this.f65430p.setVisibility(0);
            if (C26117w.m106867s(data.getMsg())) {
                this.f65430p.setText(C8207R.string.has_no_data);
            } else {
                m71207pc(data.getMsg());
            }
        } else {
            this.f65430p.setVisibility(8);
        }
        this.f65417i1.f67639b = page + 1;
    }

    /* renamed from: hc */
    public final void m71271hc(List<DynamicDataInfo> tempList) {
        if (tempList == null) {
            return;
        }
        for (int i11 = 0; i11 < tempList.size(); i11++) {
            DynamicDataInfo dynamicDataInfo = tempList.get(i11);
            int type = dynamicDataInfo.getType();
            int i12 = 0;
            while (true) {
                if (i12 < this.f65408e.size()) {
                    Parcelable parcelable = this.f65408e.get(i12);
                    if (parcelable instanceof DynamicDataInfo) {
                        DynamicDataInfo dynamicDataInfo2 = (DynamicDataInfo) parcelable;
                        if (type == dynamicDataInfo2.getType()) {
                            if (type != 1) {
                                if (type != 2) {
                                    if ((type == 3 || type == 4) && C26117w.m106852d(dynamicDataInfo.getData().getResUrl(), dynamicDataInfo2.getData().getResUrl())) {
                                        this.f65408e.remove(dynamicDataInfo2);
                                        break;
                                    }
                                } else {
                                    if (C26117w.m106852d(dynamicDataInfo.getNote().getCid(), dynamicDataInfo2.getNote().getCid())) {
                                        this.f65408e.remove(dynamicDataInfo2);
                                        break;
                                    }
                                }
                            } else {
                                if (dynamicDataInfo.getTopic().getId() == dynamicDataInfo2.getTopic().getId()) {
                                    this.f65408e.remove(dynamicDataInfo2);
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
        this.f65408e.addAll(tempList);
    }

    @Override // com.chaoxing.mobile.note.p238ui.C18564t1.c
    /* renamed from: i */
    public void mo67964i() {
        m71280qb(this.f65417i1.f67639b);
    }

    /* renamed from: jb */
    public final void m71273jb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo == null || dynamicDataInfo.getNotebook() == null) {
            return;
        }
        C32825f.m133578j().m133605x(dynamicDataInfo.getNotebook(), getActivity()).observe(this, new C18201x(dynamicDataInfo));
    }

    /* renamed from: kb */
    public final void m71275kb(Note note) {
        if (note == null) {
            return;
        }
        this.f65417i1.m73334p(note).observe(this, new C18150b0());
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: m3 */
    public void mo67967m3() {
        m71266fb("");
    }

    /* renamed from: mc */
    public void m71276mc(boolean choiceModel) {
        if (choiceModel == this.f65411f1) {
            return;
        }
        if (!choiceModel) {
            this.f65371C0.clear();
            m71195lc();
        }
        this.f65411f1 = choiceModel;
        ShareDynamicListAdapterNew shareDynamicListAdapterNew = this.f65428o;
        if (shareDynamicListAdapterNew != null) {
            shareDynamicListAdapterNew.m71086b2(choiceModel);
            this.f65428o.notifyDataSetChanged();
        }
    }

    /* renamed from: nb */
    public Bundle m71277nb() {
        Bundle bundle = new Bundle();
        int iFindFirstVisibleItemPosition = this.f65419j1.findFirstVisibleItemPosition();
        View viewFindViewByPosition = this.f65419j1.findViewByPosition(iFindFirstVisibleItemPosition);
        int top2 = viewFindViewByPosition != null ? viewFindViewByPosition.getTop() : 0;
        DynamicNoteViewModel.m73320e().clear();
        DynamicNoteViewModel.m73320e().addAll(this.f65408e);
        bundle.putInt("scrollPosition", iFindFirstVisibleItemPosition);
        bundle.putInt("offsetY", top2);
        return bundle;
    }

    /* renamed from: nc */
    public final void m71278nc(boolean has, boolean canCreateHeji) {
        if (!has) {
            this.f65402a1.setVisibility(8);
            this.f65404b1.setVisibility(8);
            this.f65394W0.setClickable(true);
            this.f65396X0.setClickable(true);
            this.f65400Z0.setVisibility(8);
            return;
        }
        this.f65402a1.setVisibility(0);
        this.f65404b1.setVisibility(0);
        this.f65394W0.setClickable(false);
        this.f65396X0.setClickable(false);
        this.f65400Z0.setClickable(false);
        this.f65400Z0.setVisibility(8);
    }

    /* renamed from: ob */
    public int m71279ob() {
        return C8207R.layout.fragment_share_dynamic_list_new;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        CustomerDialog customerDialog = this.f65395X;
        if (customerDialog != null && customerDialog.isShowing()) {
            this.f65395X.dismiss();
        }
        EventBus.getDefault().unregister(this);
        C16970h.m65790m(this);
        C22775j0.m91372k(this.f65381M, f65356b2);
        AccountManager.m97946E().m97972G0(this.f65431p1);
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17382p
    public void onFinish() {
        this.f65381M.finish();
    }

    @Subscribe
    public void onNoteDel(C32625w event) {
        Note noteM132613a;
        List<Parcelable> list;
        NoteInfo note;
        if (C26119y.m106919e0(this.f65381M) || (noteM132613a = event.m132613a()) == null || noteM132613a.getEditStatus() == 5 || (list = this.f65408e) == null || list.isEmpty()) {
            return;
        }
        Iterator<Parcelable> it = this.f65408e.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Parcelable next = it.next();
            if (next instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) next;
                if (dynamicDataInfo.getType() == 2 && (note = dynamicDataInfo.getNote()) != null && C26117w.m106852d(noteM132613a.getCid(), note.getCid())) {
                    this.f65408e.remove(dynamicDataInfo);
                    break;
                }
            }
        }
        this.f65428o.notifyDataSetChanged();
        m71128Ic();
    }

    @Subscribe
    public void onNoteOpend(C32626x shareNoteOpenEvent) {
        NoteInfo noteInfoM132614a;
        if (this.f65382N == null && (noteInfoM132614a = shareNoteOpenEvent.m132614a()) != null) {
            boolean zM132615b = shareNoteOpenEvent.m132615b();
            String cid = noteInfoM132614a.getCid();
            if (zM132615b) {
                m71218tb(noteInfoM132614a);
                return;
            }
            for (Parcelable parcelable : this.f65408e) {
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
                            note.setParent(noteInfoM132614a.getParent());
                            dynamicDataInfo.setNote(note);
                        }
                    }
                }
            }
            this.f65428o.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void onTopicOpend(C15935u2 shareTopicOpenEvent) {
        if (this.f65382N != null) {
            return;
        }
        boolean zM61564b = shareTopicOpenEvent.m61564b();
        Topic topicM61563a = shareTopicOpenEvent.m61563a();
        if (zM61564b) {
            m71222ub(topicM61563a.getId() + "", topicM61563a.getUuid() + "", topicM61563a.getBbsid());
        } else {
            for (int i11 = 0; i11 < this.f65408e.size(); i11++) {
                Parcelable parcelable = this.f65408e.get(i11);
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
        this.f65428o.notifyDataSetChanged();
    }

    /* renamed from: qc */
    public void m71281qc(InterfaceC18163f1 onSearchDataListener) {
        this.f65415h1 = onSearchDataListener;
    }

    /* renamed from: rb */
    public SelectNoteData m71282rb() {
        SelectNoteData selectNoteData = new SelectNoteData();
        ArrayList arrayList = new ArrayList();
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2 && next.getNote() != null) {
                arrayList.add(next.getNote());
            }
        }
        selectNoteData.addAll(arrayList);
        return selectNoteData;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void showUploadingSign(C32603a0 uploadNoteEvent) {
        ShareDynamicListAdapterNew shareDynamicListAdapterNew = this.f65428o;
        if (shareDynamicListAdapterNew != null) {
            shareDynamicListAdapterNew.notifyDataSetChanged();
        }
    }

    /* renamed from: uc */
    public void m71284uc(String str, boolean z11) {
        this.f65412g.setVisibility(0);
        this.f65417i1.m73326g(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getUid(), "", str, z11 ? 1 : 0).observe(this, new C18202x0(z11, str));
    }

    /* renamed from: vb */
    public List<String> m71285vb() {
        return this.f65393W;
    }

    @Override // com.chaoxing.mobile.note.widget.NoteListTitleBar.InterfaceC18877j
    /* renamed from: z0 */
    public void mo67972z0(NoteGroup noteGroup) {
        if (this.f65383O) {
            this.f65383O = false;
            return;
        }
        int i11 = this.f65417i1.f67647j;
        if (i11 != 12 && this.f65382N == null) {
            if (i11 == 3) {
                NoteGroup lastNoteGroup = this.f65436s.getLastNoteGroup();
                if (lastNoteGroup != null && C24207u.m98746M(this.f65381M).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(lastNoteGroup.getGroupId())) != null) {
                    m71272ic();
                }
            } else {
                m71272ic();
            }
        }
        int i12 = this.f65417i1.f67647j;
        if (i12 == 21) {
            C35167g.m139755u();
        } else if (i12 == 3) {
            C35167g.m139742h();
        }
        this.f65430p.setVisibility(8);
        m71267fc();
    }

    /* renamed from: zb */
    public void m71286zb() {
        int i11;
        int iM91364c;
        if (this.f65413g1) {
            return;
        }
        if (this.f65382N == null) {
            NoteGroup selNoteGroup = this.f65436s.getSelNoteGroup();
            iM91364c = selNoteGroup.getId();
            this.f65417i1.f67648k = selNoteGroup.getGroupId();
            selNoteGroup.setPuid(AccountManager.m97946E().m97969F().getPuid());
            this.f65417i1.m73327i(selNoteGroup);
        } else {
            Bundle arguments = getArguments();
            if (arguments != null) {
                i11 = arguments.getInt("shareDynamicType", -1);
                this.f65417i1.f67648k = arguments.getString(this.f65370C, null);
            } else {
                i11 = -1;
            }
            if (i11 == -1) {
                iM91364c = C22775j0.m91364c(this.f65381M, f65352X1, this.f65417i1.f67646i);
                this.f65417i1.f67648k = C22775j0.m91367f(this.f65381M, f65353Y1, "");
            } else {
                iM91364c = i11;
            }
        }
        this.f65417i1.f67647j = iM91364c;
    }

    /* renamed from: Cb */
    private void m71107Cb() {
        ArrayList parcelableArrayList;
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f65413g1 = arguments.getBoolean("isBatchEdit", false);
        }
        if (this.f65413g1) {
            this.f65411f1 = true;
            this.f65436s.m74428r();
            this.f65428o.m71086b2(true);
            if (arguments.containsKey("listSelected") && (parcelableArrayList = arguments.getParcelableArrayList("listSelected")) != null && parcelableArrayList.size() > 0) {
                this.f65371C0.addAll(parcelableArrayList);
                m71278nc(m71232xb(), m71156Ua());
                m71195lc();
            }
            this.f65428o.m71091g2(this.f65371C0);
            this.f65417i1.f67639b = arguments.getInt("page");
            this.f65417i1.f67647j = arguments.getInt("shareDynamicType");
            this.f65417i1.f67648k = arguments.getString(this.f65370C);
            this.f65417i1.f67641d = arguments.getString("index_Id");
            this.f65417i1.f67640c = arguments.getString("index_updateTime");
            this.f65388S = arguments.getInt("recommendType");
            this.f65417i1.f67643f = arguments.getInt("recommendPage");
            this.f65390U = arguments.getInt("recommendPageCount");
            this.f65421k1 = arguments.getInt("scrollPosition");
            this.f65423l1 = arguments.getInt("offsetY");
            C6335d.m22919d().mo22909i("offsetY", "------scrollPosition-----=" + this.f65421k1 + "------offsetY----=" + this.f65423l1);
        }
        if (this.f65382N == null) {
            this.f65434r.setVisibility(0);
            this.f65377I = true;
            this.f65428o.m71093i2(false);
        } else {
            this.f65434r.setVisibility(8);
            this.f65428o.m71093i2(true);
            this.f65428o.m71091g2(this.f65371C0);
        }
        this.f65436s.setOnSelectAllListener(this);
        if (this.f65382N == null && !this.f65413g1) {
            this.f65428o.m18517B(this.f65429o1);
            this.f65440w.setVisibility(0);
            this.f65425m1.setNoteGroups(this.f65436s.getListGroup());
            this.f65441x.setVisibility(0);
            this.f65441x.requestLayout();
            this.f65428o.m18517B(this.f65368A);
        } else {
            this.f65440w.setVisibility(8);
            this.f65441x.setVisibility(8);
        }
        this.f65368A.setVisibility(8);
        this.f65428o.m71087c2(this.f65433q1);
        this.f65428o.m71090f2(this);
        this.f65428o.m18558O1(5);
        this.f65428o.m71092h2(this);
        this.f65428o.m71089e2(true);
        this.f65410f.setAdapter(this.f65428o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc */
    public void m71112Dc(final DynamicDataInfo dynamicDataInfo, final int openType) {
        int type = dynamicDataInfo.getType();
        if (type != 3 && type != 4) {
            if (type != 1 && type != 2) {
                if (type == 5) {
                    m71160Vb(dynamicDataInfo);
                    return;
                }
                return;
            }
            m71157Ub(dynamicDataInfo, openType);
            return;
        }
        m71228wb(dynamicDataInfo.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fc */
    public void m71117Fc() {
        m71191kc();
        DynamicSwipeRecyclerView dynamicSwipeRecyclerView = this.f65410f;
        if (dynamicSwipeRecyclerView != null) {
            dynamicSwipeRecyclerView.scrollToPosition(0);
            this.f65397Y.mo121840M();
            this.f65424m.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Hb */
    public void m71123Hb(boolean isRefresh) {
        boolean z11;
        DynamicNoteViewModel dynamicNoteViewModel;
        int i11;
        this.f65399Z = UUID.randomUUID().toString();
        if (!C26117w.m106867s(this.f65417i1.f67649l) || this.f65382N == null) {
            m71286zb();
            this.f65428o.m71097m2(this.f65417i1.f67647j + "");
            if (AccountManager.m97946E().m98012c0()) {
                return;
            }
            if (this.f65408e.size() == 0) {
                this.f65412g.setVisibility(0);
                this.f65430p.setVisibility(8);
            }
            this.f65414h.setVisibility(8);
            this.f65387R = false;
            DynamicNoteViewModel dynamicNoteViewModel2 = this.f65417i1;
            if (dynamicNoteViewModel2.f67639b == 1 && C26117w.m106867s(dynamicNoteViewModel2.f67649l) && this.f65382N == null && ((i11 = (dynamicNoteViewModel = this.f65417i1).f67647j) == 1 || i11 == 12)) {
                this.f65384P = null;
                m71280qb(dynamicNoteViewModel.f67639b);
            }
            DynamicNoteViewModel dynamicNoteViewModel3 = this.f65417i1;
            int i12 = dynamicNoteViewModel3.f67647j;
            String str = dynamicNoteViewModel3.f67648k;
            String puid = AccountManager.m97946E().m97969F().getPuid();
            int i13 = this.f65417i1.f67639b;
            if (this.f65382N != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            dynamicNoteViewModel3.m73328j(isRefresh, i12, str, puid, i13, z11, this.f65399Z).observe(this, new C18186p0());
        }
    }

    /* renamed from: Ib */
    private void m71127Ib() {
        if (m71232xb()) {
            return;
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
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
        Intent intent = new Intent(this.f65381M, (Class<?>) MoveFolderActivity.class);
        intent.putExtra("args", bundle);
        startActivityForResult(intent, 65298);
    }

    /* renamed from: Lc */
    private void m71137Lc() {
        C8162a.m31301a(getActivity().getCurrentFocus());
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        c13697b.m52633h(9);
        c13697b.m52642q(true);
        if (C40307a.m163710d().mo63242c()) {
            c13697b.m52641p(257);
            c13697b.m52640o("正在语音通话，请稍后再试");
        }
        c13697b.m52629d(2);
        c13697b.m52639n(JCameraView.CameraSupportType.SHOW_MODE_WITH_CAPTURE_OCR.ordinal());
        JCameraActivity.m58701k6(this, c13697b.m52626a(), 62241);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Nb */
    public void m71143Nb(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1 || type == 2) {
            if (type == 1) {
                m71159Va(dynamicDataInfo);
            } else if (type == 2) {
                m71236yb(dynamicDataInfo);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qb */
    public void m71149Qb(final DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            new CustomerDialog(this.f65381M).m24858C("话题删除后将无法恢复！\n确认删除？").m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC18193t(dynamicDataInfo)).show();
        } else if (type == 2) {
            new CustomerDialog(this.f65381M).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC18195u(dynamicDataInfo)).show();
        } else if (type == 5) {
            new CustomerDialog(this.f65381M).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC18199w(dynamicDataInfo)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xb */
    public void m71165Xb(DynamicRecommend dynamicRecommend) {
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
                Intent intent = new Intent(this.f65381M, (Class<?>) TopicBodyActivity.class);
                intent.putExtra("args", bundle);
                startActivityForResult(intent, 62228);
                return;
            }
            return;
        }
        if (type == 4) {
            DynamicNote dynamicNote = dynamicRecommend.getDynamicNote();
            if (dynamicNote != null) {
                Intent intent2 = new Intent(this.f65381M, (Class<?>) ShowNoteActivity.class);
                intent2.putExtra("enterMarkType", 3);
                intent2.putExtra("noteId", dynamicNote.getCid() + "");
                intent2.putExtra(C10883e.f36843a, C10883e.f36814A);
                intent2.putExtra("createrPuId", dynamicRecommend.getPuid());
                intent2.putExtra("notebookCid", dynamicNote.getNotebookCid());
                if (TextUtils.isEmpty(dynamicNote.getNotebookName())) {
                    dynamicNote.setNotebookName(getString(C8207R.string.comment_root_folder));
                }
                if (this.f65417i1.f67647j == 3) {
                    intent2.putExtra("showNoteDetail", true);
                }
                intent2.putExtra("canClickTitle", true);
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
                m71228wb(dynamicSubject);
                return;
            }
            return;
        }
        if (type == 100000006) {
            DynamicSubject dynamicSubject2 = dynamicRecommend.getDynamicSubject();
            if (dynamicSubject2 != null) {
                m71228wb(dynamicSubject2);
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
    /* renamed from: ab */
    public void m71169ab(DynamicDataInfo dynamicDataInfo) {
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
                m71160Vb(dynamicDataInfo);
                return;
            }
            if (C26117w.m106852d(note.getJumpType(), NewCommonHtmlEditorFragment.f25582e2)) {
                m71154Tb();
                return;
            }
            m71172bb(note.getNotebookCid(), note.getNotebookName() + "(" + note.getCreaterName() + ")", note.getCid());
            return;
        }
        if (type == 5) {
            NoteBook notebook = dynamicDataInfo.getNotebook();
            if (notebook.getParent() != null) {
                m71172bb(notebook.getParent().getCid(), notebook.getParent().getName() + "(" + notebook.getCreaterName() + ")", "");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public void m71170ac(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m71176cc(dynamicDataInfo.getTopic());
        } else if (type == 2) {
            m71173bc(dynamicDataInfo.getNote());
        } else if (type == 5) {
            m71263Zb(dynamicDataInfo.getNotebook());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bc */
    public void m71173bc(NoteInfo noteInfo) {
        String strM86830Q;
        if (noteInfo.isPraiseing()) {
            return;
        }
        int i11 = this.f65417i1.f67647j;
        if (i11 == 21) {
            C35167g.m139723F();
        } else if (i11 == 3) {
            C35167g.m139753s();
        }
        if (noteInfo.getIsPraise() == 0) {
            strM86830Q = C21883s.m86827Pa(this.f65381M, noteInfo.getCid());
        } else {
            strM86830Q = C21883s.m86830Q(this.f65381M, noteInfo.getCid());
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
        this.f65428o.notifyDataSetChanged();
        C14168f0 c14168f0 = new C14168f0(this.f65381M);
        noteInfo.setPraiseing(true);
        C17355j.m67430a().m67436g(noteInfo.isPraiseing(), NotifyFrom.TOPICBODY, noteInfo);
        c14168f0.m54600d(this, strM86830Q, new C18192s0(noteInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: lb */
    public void m71194lb() throws InterruptedException {
        if (m71232xb()) {
            return;
        }
        Iterator<DynamicDataInfo> it = this.f65371C0.iterator();
        while (it.hasNext()) {
            DynamicDataInfo next = it.next();
            if (next.getType() == 2 && next.getNote() != null) {
                this.f65437t.m67305P(next.getNote());
                this.f65408e.remove(next);
                this.f65428o.notifyDataSetChanged();
                EventBus.getDefault().post(new C32625w(next.getNote()));
            } else if (next.getType() == 5 && next.getNotebook() != null) {
                this.f65432q.m67196Z(next.getNotebook());
                this.f65408e.remove(next);
                this.f65428o.notifyDataSetChanged();
            }
        }
        this.f65372D = System.currentTimeMillis();
        m71128Ic();
        C17373o.m67576n(this.f65381M).m67591w();
        getActivity().setResult(-1);
        getActivity().finish();
    }

    /* renamed from: ub */
    private void m71222ub(String topic_id, String uuid, String bbsid) {
        if (C26117w.m106867s(topic_id)) {
            return;
        }
        this.f65426n.destroyLoader(19);
        String strM86923W8 = C21883s.m86923W8(uuid, topic_id, 200, bbsid);
        Bundle bundle = new Bundle();
        bundle.putString("url", strM86923W8);
        this.f65426n.initLoader(19, bundle, new C18172i1(topic_id));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: yb */
    public void m71236yb(DynamicDataInfo dynamicDataInfo) {
        if (dynamicDataInfo.getNote() == null) {
            return;
        }
        m71215sc(dynamicDataInfo, dynamicDataInfo.getNote().getCreaterPuid(), 1);
    }

    /* renamed from: Ec */
    public final void m71245Ec() {
        C40496a.m164886b().mo31222a(new C18165g0()).mo31204a(this, new C18197v());
    }

    @Override // com.chaoxing.mobile.note.widget.ShareDynamicRecommendItemView.InterfaceC18916a
    /* renamed from: H8 */
    public void mo67940H8(DynamicPersonInfo dynamicPersonInfo) {
        startActivity(C24702w.m101054a(getContext(), dynamicPersonInfo.getPuid() + ""));
    }

    /* renamed from: Jc */
    public final void m71248Jc() {
        if (isAdded()) {
            C26119y.m106919e0(this.f65381M);
        }
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
        m71162Wa();
        this.f65428o.notifyDataSetChanged();
    }

    /* renamed from: Oa */
    public void m71251Oa(DynamicDataInfo dynamicDataInfo) {
        int type = dynamicDataInfo.getType();
        if (type == 1) {
            m71219tc(dynamicDataInfo, true);
        } else if (type == 2) {
            m71284uc(dynamicDataInfo.getCreateId(), true);
        }
    }

    /* renamed from: Xa */
    public void m71259Xa(DynamicDataInfo dataInfo) {
        if (dataInfo.getNote() != null && dataInfo.getType() == 2) {
            this.f65417i1.m73330l(dataInfo.getNote().getCid()).observe(this, new C18189r());
            return;
        }
        if (dataInfo.getNotebook() != null && dataInfo.getType() == 5) {
            try {
                this.f65417i1.m73331m(dataInfo.getNotebook().getCid()).observe(getViewLifecycleOwner(), new C18191s());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: fb */
    public void m71266fb(String action) {
        if (!C16758f.m64957a(getContext(), false)) {
            return;
        }
        m71264eb(action, null, null, null);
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
        for (int size = this.f65408e.size() - 1; size >= 0; size--) {
            Parcelable parcelable = this.f65408e.get(size);
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 2) {
                    NoteInfo note = dynamicDataInfo.getNote();
                    if (C26117w.m106852d(note.getCreaterId(), strM132554b) || C26117w.m106852d(note.getCreaterPuid(), strM132553a)) {
                        this.f65408e.remove(parcelable);
                    }
                }
            }
        }
        this.f65428o.notifyDataSetChanged();
        m71128Ic();
    }

    /* renamed from: jc */
    public void m71274jc(String msg) {
        C6335d.m22919d().m23008u().mo22909i(f65339K1, msg);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        super.onActivityCreated(savedInstanceState);
        this.f65417i1 = (DynamicNoteViewModel) new ViewModelProvider(getActivity()).get(DynamicNoteViewModel.class);
        C6335d.m22919d().mo22909i("DynamicNoteViewModel", this.f65417i1.toString());
        this.f65375G = getResources().getDisplayMetrics().heightPixels;
        m71107Cb();
        AccountManager.m97946E().m98021l(this, this.f65431p1);
        if (this.f65382N != null) {
            this.f65436s.setVisibility(8);
        } else if (!this.f65413g1) {
            this.f65418j.setCompoundDrawablesWithIntrinsicBounds(C8096R.drawable.cl_ic_write_topic_24dp, 0, 0, 0);
            this.f65418j.setVisibility(0);
            this.f65416i.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_dynamic_notebook, 0, 0, 0);
            this.f65416i.setVisibility(8);
            this.f65422l.setText("好友");
            this.f65422l.setVisibility(8);
            this.f65436s.setNoteGroupListener(this);
            this.f65436s.setRadioGroupCheckedListener(this);
            this.f65422l.setOnClickListener(new ViewOnClickListenerC18206z0());
            if (ServiceAppConfig.getCurConfig().getNoNoteOptions() == 0) {
                this.f65422l.setClickable(true);
            } else {
                this.f65422l.setClickable(false);
            }
        }
        m71203oc();
        m71241Ab(new C18148a1());
        m71274jc("-----onActivityCreated---------------------");
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ArrayList<Attachment> parcelableArrayListExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65059) {
            this.f65428o.notifyDataSetChanged();
            if (resultCode == -1 && this.f65417i1.f67647j == 12 && C16969g.m65746l().m65753G()) {
                C16969g.m65746l().m65767n(1);
                return;
            }
            return;
        }
        if (requestCode == 62228) {
            return;
        }
        if (requestCode == 1004) {
            if (resultCode == -1) {
                m71267fc();
                return;
            }
            return;
        }
        if (requestCode != 1085) {
            if (requestCode == 65320) {
                if (resultCode == -1 && data != null && (parcelableArrayListExtra = data.getParcelableArrayListExtra("attachmentList")) != null) {
                    m71264eb("live", parcelableArrayListExtra, null, null);
                    return;
                }
                return;
            }
            if (requestCode == 62241) {
                if (resultCode == -1) {
                    JCameraResult jCameraResult = (JCameraResult) data.getParcelableExtra("data");
                    ArrayList<ForwardPictureInfo> arrayList = new ArrayList<>();
                    if (jCameraResult != null) {
                        int optMode = jCameraResult.getOptMode();
                        if (optMode == 1) {
                            List<Uri> imageUris = jCameraResult.getImageUris();
                            if (imageUris != null && !imageUris.isEmpty()) {
                                String ocrResult = jCameraResult.getOcrResult();
                                Iterator<Uri> it = imageUris.iterator();
                                while (it.hasNext()) {
                                    String schemeSpecificPart = it.next().getSchemeSpecificPart();
                                    ForwardPictureInfo forwardPictureInfo = new ForwardPictureInfo();
                                    forwardPictureInfo.setLocalPath(schemeSpecificPart);
                                    arrayList.add(forwardPictureInfo);
                                }
                                new File(imageUris.get(imageUris.size() - 1).getSchemeSpecificPart());
                                m71264eb("camera", null, arrayList, ocrResult);
                                return;
                            }
                            return;
                        }
                        if (optMode == 2) {
                            f65359e2.execute(new RunnableC18153c0(jCameraResult.getVideoUri()));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            if (requestCode != 662 || resultCode != -1) {
                if (requestCode == 1096) {
                    if (resultCode == -1 && data != null) {
                        int intExtra = data.getIntExtra("scrollPosition", 0);
                        int intExtra2 = data.getIntExtra("offsetY", 0);
                        C6335d.m22919d().mo22909i("offsetY", "------scrollPosition-----=" + intExtra + "------offsetY----=" + intExtra2);
                        this.f65408e.clear();
                        this.f65408e.addAll(DynamicNoteViewModel.m73320e());
                        this.f65428o.notifyDataSetChanged();
                        m71270hb(DynamicNoteViewModel.m73321h());
                        this.f65439v.postDelayed(new RunnableC18156d0(intExtra, intExtra2), 500L);
                        return;
                    }
                    return;
                }
                if (requestCode == 65289 && resultCode == -1 && data != null) {
                    NoteBook noteBook = (NoteBook) data.getParcelableExtra("hejiNoteBook");
                    if (noteBook != null) {
                        Iterator<Parcelable> it2 = this.f65408e.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) it2.next();
                            if (dynamicDataInfo.getType() == 5 && dynamicDataInfo.getNotebook() != null && C26117w.m106852d(noteBook.getCid(), dynamicDataInfo.getNotebook().getCid())) {
                                dynamicDataInfo.getNotebook().setLogo(noteBook.getLogo());
                                dynamicDataInfo.getNotebook().setName(noteBook.getName());
                                dynamicDataInfo.getNotebook().setAuthorName(noteBook.getAuthorName());
                                break;
                            }
                        }
                        this.f65428o.notifyDataSetChanged();
                        return;
                    }
                    return;
                }
                if (requestCode == 1097) {
                    this.f65436s.m74425o();
                    return;
                }
                if (requestCode != 65296) {
                    if (requestCode == 65297) {
                        if (resultCode == -1) {
                            getActivity().setResult(-1, data);
                            getActivity().finish();
                            return;
                        }
                        return;
                    }
                    if (requestCode == 65298) {
                        if (resultCode == -1) {
                            getActivity().setResult(-1, data);
                            getActivity().finish();
                            return;
                        }
                        return;
                    }
                    if (requestCode == 65299) {
                        if (resultCode == -1) {
                            getActivity().setResult(-1, data);
                            getActivity().finish();
                            return;
                        }
                        return;
                    }
                    if (requestCode == 65300 && resultCode == -1 && this.f65413g1) {
                        getActivity().setResult(-1, data);
                        getActivity().finish();
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f65381M = activity;
        this.f65426n = getLoaderManager();
        C8784t2 c8784t2M34122d = C8784t2.m34122d(activity);
        this.f65369B = c8784t2M34122d;
        c8784t2M34122d.m34132l();
        this.f65369B.m34134n();
        this.f65432q = C17334f.m67173u(this.f65381M);
        this.f65437t = C17337i.m67293t(this.f65381M);
        this.f65376H = C24207u.m98746M(this.f65381M);
        this.f65389T = new ArrayList<>();
    }

    @Subscribe
    public void onBackTop(C38152b event) {
        if (event.m157074a() == 1) {
            m71117Fc();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f65416i) {
            this.f65381M.finish();
        } else if (v11 != this.f65436s.f68845c) {
            if (v11 == this.f65434r) {
                Intent intent = new Intent(this.f65381M, (Class<?>) ShareDynamicSearchActivity.class);
                Bundle arguments = getArguments();
                if (arguments == null) {
                    arguments = new Bundle();
                    arguments.putInt("shareDynamicType", this.f65417i1.f67647j);
                    arguments.putString(this.f65370C, this.f65417i1.f67648k);
                }
                intent.putExtras(arguments);
                startActivityForResult(intent, 65300);
            } else if (v11 == this.f65418j) {
                m71266fb("");
            } else if (v11 == this.f65414h) {
                m71274jc("--------mViewReload-----------");
                m71123Hb(false);
            } else if (v11 == this.f65403b0) {
                m71137Lc();
            } else if (v11 == this.f65405c0) {
                m71266fb("voice");
            } else if (v11 == this.f65396X0) {
                m71127Ib();
            } else if (v11 == this.f65394W0) {
                new CustomerDialog(this.f65381M).m24858C(getString(C8207R.string.note_deletenoteinfo)).m24864I(getString(C8207R.string.Timeline_code_Cancel), null).m24869N(getString(C8207R.string.gTimeline_Delete), new DialogInterfaceOnClickListenerC18200w0()).show();
            } else if (v11 == this.f65398Y0) {
                m71225vc();
            } else if (v11 == this.f65400Z0) {
                m71178db();
            } else {
                v11.getId();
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
        this.f65368A = LayoutInflater.from(this.f65381M).inflate(C8207R.layout.header_textview, (ViewGroup) null);
        this.f65429o1 = LayoutInflater.from(this.f65381M).inflate(C8207R.layout.header_dynamic_note_top_divide, (ViewGroup) null);
        View viewInflate = inflater.inflate(m71279ob(), (ViewGroup) null);
        m71111Db(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMoveNote(C32607e event) {
        List<Parcelable> list;
        ArrayList<NoteInfo> arrayListM132555a = event.m132555a();
        if (arrayListM132555a != null && !arrayListM132555a.isEmpty() && (list = this.f65408e) != null && !list.isEmpty()) {
            Iterator<NoteInfo> it = arrayListM132555a.iterator();
            while (it.hasNext()) {
                NoteInfo next = it.next();
                int i11 = 0;
                while (true) {
                    if (i11 < this.f65408e.size()) {
                        Parcelable parcelable = this.f65408e.get(i11);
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
                    if (i12 < this.f65408e.size()) {
                        Parcelable parcelable2 = this.f65408e.get(i12);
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
        this.f65371C0.clear();
        this.f65428o.notifyDataSetChanged();
    }

    @Subscribe
    public void onNewNote(C32610h event) {
        DynamicDataInfo dynamicDataInfo;
        NoteInfo note;
        NoteGroup selNoteGroup;
        NoteInfo noteInfoM132560a = event.m132560a();
        boolean zM132561b = event.m132561b();
        if (zM132561b && !m71247Gb(noteInfoM132560a)) {
            String strM91367f = C22775j0.m91367f(this.f65381M, f65356b2, "");
            String cid = noteInfoM132560a.getCid();
            if (!C26117w.m106867s(cid) && !strM91367f.contains(cid)) {
                C22775j0.m91371j(this.f65381M, f65356b2, cid + "," + strM91367f);
            }
        }
        if ((this.f65417i1.f67647j != 3 || ((selNoteGroup = this.f65436s.getSelNoteGroup()) != null && C24207u.m98746M(this.f65381M).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(selNoteGroup.getGroupId())) != null)) && this.f65417i1.f67647j != 12 && this.f65382N == null) {
            if (noteInfoM132560a != null) {
                if (zM132561b) {
                    if (!m71247Gb(noteInfoM132560a)) {
                        if (noteInfoM132560a.getOpenedState() != 0 || this.f65417i1.f67647j == 21) {
                            DynamicDataInfo dynamicDataInfo2 = new DynamicDataInfo();
                            dynamicDataInfo2.setType(2);
                            noteInfoM132560a.setReadPersonCount(1);
                            noteInfoM132560a.setS_readcount("1");
                            dynamicDataInfo2.setNote(noteInfoM132560a);
                            this.f65408e.add(0, dynamicDataInfo2);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    Iterator<Parcelable> it = this.f65408e.iterator();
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
                                note.setParent(noteInfoM132560a.getParent());
                                dynamicDataInfo.setNote(note);
                                break;
                            }
                        } else {
                            DynamicDataInfo dynamicDataInfo3 = new DynamicDataInfo();
                            dynamicDataInfo3.setType(2);
                            noteInfoM132560a.setReadPersonCount(1);
                            noteInfoM132560a.setS_readcount("1");
                            dynamicDataInfo3.setNote(noteInfoM132560a);
                            if (noteInfoM132560a.getOpenedState() != 0 || this.f65417i1.f67647j == 21) {
                                this.f65408e.add(0, dynamicDataInfo3);
                            } else {
                                return;
                            }
                        }
                    }
                }
                this.f65428o.notifyDataSetChanged();
                m71128Ic();
                return;
            }
            return;
        }
        if (zM132561b && this.f65417i1.f67647j == 12 && C16969g.m65746l().m65752F()) {
            C16969g.m65746l().m65767n(0);
        }
    }

    @Subscribe
    public void onNewNoteHeJi(C32611i event) {
        DynamicDataInfo dynamicDataInfo;
        NoteBook notebook;
        NoteGroup selNoteGroup;
        NoteBook noteBookM132564a = event.m132564a();
        if ((this.f65417i1.f67647j != 3 || ((selNoteGroup = this.f65436s.getSelNoteGroup()) != null && C24207u.m98746M(this.f65381M).m98790L(AccountManager.m97946E().m97969F().getPuid(), Integer.parseInt(selNoteGroup.getGroupId())) != null)) && this.f65417i1.f67647j != 12 && this.f65382N == null && noteBookM132564a != null) {
            Iterator<Parcelable> it = this.f65408e.iterator();
            while (true) {
                if (it.hasNext()) {
                    Parcelable next = it.next();
                    if ((next instanceof DynamicDataInfo) && (notebook = (dynamicDataInfo = (DynamicDataInfo) next).getNotebook()) != null && C26117w.m106852d(notebook.getCid(), noteBookM132564a.getCid())) {
                        notebook.setLogo(noteBookM132564a.getLogo());
                        notebook.setParent(noteBookM132564a.getParent());
                        notebook.setAuthorName(noteBookM132564a.getAuthorName());
                        notebook.setCategory(noteBookM132564a.getCategory());
                        notebook.setCreaterName(noteBookM132564a.getCreaterName());
                        notebook.setCreaterPuid(noteBookM132564a.getCreaterPuid());
                        notebook.setOpenedState(noteBookM132564a.getOpenedState());
                        notebook.setEditStatus(noteBookM132564a.getEditStatus());
                        dynamicDataInfo.setNotebook(notebook);
                        break;
                    }
                } else {
                    DynamicDataInfo dynamicDataInfo2 = new DynamicDataInfo();
                    dynamicDataInfo2.setType(5);
                    dynamicDataInfo2.setNotebook(noteBookM132564a);
                    this.f65408e.add(0, dynamicDataInfo2);
                    break;
                }
            }
            this.f65428o.notifyDataSetChanged();
            m71128Ic();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f65369B.m34132l();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f65369B.m34133m();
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

    @Subscribe
    public void onTimeChange(C32628z event) {
        int iM132617a = event.m132617a();
        if (iM132617a != this.f65391V) {
            this.f65391V = iM132617a;
            if (!C26117w.m106867s(this.f65417i1.f67649l)) {
                m71267fc();
            }
        }
    }

    @Subscribe
    public void onTopicDel(C32627y event) {
        Topic4Newest topic;
        Topic topicM132616a = event.m132616a();
        int size = this.f65408e.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            Parcelable parcelable = this.f65408e.get(size);
            if (parcelable instanceof DynamicDataInfo) {
                DynamicDataInfo dynamicDataInfo = (DynamicDataInfo) parcelable;
                if (dynamicDataInfo.getType() == 1 && (topic = dynamicDataInfo.getTopic()) != null && topicM132616a.getId() == topic.getId()) {
                    this.f65408e.remove(parcelable);
                    break;
                }
            }
            size--;
        }
        this.f65428o.notifyDataSetChanged();
        m71128Ic();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
    }

    /* renamed from: qb */
    public final void m71280qb(int page) {
        this.f65401a0 = UUID.randomUUID().toString();
        C18593k.m73126w(this.f65381M, "", "", 100, this.f65417i1.f67643f, "", 320, this.f65388S + "", "", "", this.f65401a0, new C18188q0(page));
    }

    /* renamed from: rc */
    public final void m71283rc(TDynamicRecommendList<DynamicRecommend> tDynamicRecommendList, int page) {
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
            m71268gc(list, type);
            if (page == 1) {
                if (!list.isEmpty() && !this.f65408e.isEmpty()) {
                    DynamicRecommendList dynamicRecommendList2 = new DynamicRecommendList();
                    dynamicRecommendList2.setType(type);
                    dynamicRecommendList2.setList(list);
                    if (this.f65408e.size() >= 10) {
                        this.f65408e.add(9, dynamicRecommendList2);
                    } else {
                        this.f65408e.add(dynamicRecommendList2);
                    }
                }
                if (listTag != null && !listTag.isEmpty() && !this.f65408e.isEmpty()) {
                    Iterator<DynamicDataInfo> it = listTag.iterator();
                    while (it.hasNext()) {
                        it.next().setIsActivity(1);
                    }
                    this.f65408e.addAll(0, listTag);
                    return;
                }
                return;
            }
            int i12 = 0;
            while (true) {
                if (i12 < this.f65408e.size()) {
                    Parcelable parcelable = this.f65408e.get(i12);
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
                    this.f65408e.remove(i11);
                    this.f65408e.add(i11, dynamicRecommendList);
                    this.f65428o.notifyDataSetChanged();
                }
            }
        }
    }

    @Subscribe
    public void refreshDynamicReadCount(C32621s event) {
        String strM132604b = event.m132604b();
        int iM132603a = event.m132603a();
        int iM132606d = event.m132606d();
        if (!C26117w.m106867s(strM132604b) && iM132603a > 0) {
            Iterator<Parcelable> it = this.f65408e.iterator();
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
            this.f65428o.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void refreshFakeDynamic(C32602a noteListRefreshEvent) {
        String strM132541a = noteListRefreshEvent.m132541a();
        if (!C26117w.m106867s(strM132541a) && !C26119y.m106919e0(getActivity())) {
            this.f65417i1.m73330l(strM132541a).observe(this, new C18159e0(strM132541a));
        }
    }

    @Subscribe
    public void refreshGroupTab(C37258c event) {
        ShareDynamicListAdapterNew shareDynamicListAdapterNew;
        if (isAdded() && (shareDynamicListAdapterNew = this.f65428o) != null) {
            shareDynamicListAdapterNew.notifyDataSetChanged();
        }
    }

    @Subscribe
    public void refreshNoteList(C32624v event) {
        if (System.currentTimeMillis() - this.f65372D > 7000) {
            m71267fc();
        }
    }

    @Override // com.chaoxing.mobile.note.InterfaceC17382p
    /* renamed from: I2 */
    public void mo67680I2(boolean checked) {
    }

    /* renamed from: Ob */
    public void m71252Ob(DynamicDataInfo mNoteInfo) {
    }

    /* renamed from: ic */
    public final void m71272ic() {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
