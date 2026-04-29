package com.chaoxing.mobile.main.p235ui;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TabHost;
import androidx.activity.result.ActivityResultCaller;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.android.common.utils.CommonUtils;
import com.chaoxing.aicore.account.AiAccount;
import com.chaoxing.aivoiceui.C5949b;
import com.chaoxing.android.app.HubFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.PPTActiveController;
import com.chaoxing.library.C8096R;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.library.helper.C8163b;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.C8528c;
import com.chaoxing.mobile.activity.AgreeConfig;
import com.chaoxing.mobile.activity.C8251b;
import com.chaoxing.mobile.activity.C8252c;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.activity.PrivacyPolicyUpgradeDialogFragment;
import com.chaoxing.mobile.activity.PrivacyPolicyUpgradeDialogFragment2;
import com.chaoxing.mobile.activity.PromotionData;
import com.chaoxing.mobile.chat.manager.C8692b2;
import com.chaoxing.mobile.chat.manager.C8713f1;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8789u2;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.p217ui.ConversationParentFragment;
import com.chaoxing.mobile.chat.util.C10010d0;
import com.chaoxing.mobile.chat.util.C10019i;
import com.chaoxing.mobile.chat.util.C10030o;
import com.chaoxing.mobile.chat.widget.TabNumberView;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.intelligentclassroomfeitu.C16221b0;
import com.chaoxing.mobile.login.C16758f;
import com.chaoxing.mobile.login.p231ui.InvitationCodeActivity;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.main.C16969g;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.main.LastLiveHelper;
import com.chaoxing.mobile.main.branch.C16961r;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.NoteParentFragment;
import com.chaoxing.mobile.note.util.C18592j;
import com.chaoxing.mobile.notify.C19073m;
import com.chaoxing.mobile.notify.widget.C19726b;
import com.chaoxing.mobile.office.C20155v1;
import com.chaoxing.mobile.office.utils.C20131s1;
import com.chaoxing.mobile.pay.manager.C20277a;
import com.chaoxing.mobile.push.C20714f;
import com.chaoxing.mobile.resource.C21093d;
import com.chaoxing.mobile.resource.C21586v;
import com.chaoxing.mobile.resource.MineParentFragment;
import com.chaoxing.mobile.resource.home.C21221b;
import com.chaoxing.mobile.resource.home.HomeFragment;
import com.chaoxing.mobile.resource.home.HomeHubFragment;
import com.chaoxing.mobile.settings.C22002o;
import com.chaoxing.mobile.settings.about.download.DownloadInfo;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.mainpage2.active.CourseStateManager;
import com.chaoxing.mobile.study.util.C22673b;
import com.chaoxing.mobile.util.C22761c0;
import com.chaoxing.mobile.util.DraggableFlagView;
import com.chaoxing.mobile.webapp.ReadSubjectController;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.InterfaceC24744a;
import com.fanzhou.p295ui.InterfaceC26088d;
import com.fanzhou.util.AnimationAnimationListenerC26094a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.FragmentTabHost;
import com.fanzhou.widget.TabButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.rongkecloud.chat.RKCloudChatErrorCode;
import com.toofifi.mobile.base.C30496d;
import com.toofifi.mobile.base.HandlerC30494b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.message.PushAgent;
import fm.C33105g;
import ga.C33328b;
import hk.C33659h;
import ie.C33960f;
import java.io.IOException;
import java.util.Calendar;
import java.util.Objects;
import java.util.concurrent.Executor;
import jm.C35165e;
import jm.C35166f;
import jm.C35167g;
import jo.C35171a;
import me.C37737b;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p006a5.C0094d;
import p011aa.C0117a;
import p043b7.C2897h;
import p045b9.InterfaceC2922e;
import p045b9.InterfaceC2923f;
import p051bu.C3022e;
import p051bu.C3023f;
import p1082xd.C41380a;
import p1156zg.C41932a;
import p509d9.InterfaceC32467c;
import p514df.C32552h;
import p514df.C32561l0;
import p514df.C32566o;
import p514df.C32577t0;
import p515dg.C32589a;
import p550em.C32844p;
import p571fa.HandlerC33023b;
import p583fs.C33140i;
import p787nm.C37970a;
import p816oj.C38151a;
import p816oj.C38152b;
import p816oj.C38153c;
import p899qv.C39327a;
import p923rj.C39574b;
import p923rj.C39575c;
import p923rj.C39577e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import pk.C39006b2;
import ro.C39590a;
import u70.C40483d;
import ug.C40507a;
import y20.C41515b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MainTabActivity extends BaseActivity implements InterfaceC2922e, InterfaceC2923f, InterfaceC26088d, View.OnClickListener, DraggableFlagView.InterfaceC22754c, C16970h.a, C16969g.a, C16969g.b {

    /* renamed from: C0 */
    public static final String f60728C0 = "Collections";

    /* renamed from: O */
    public static final long f60729O = 86400000;

    /* renamed from: P */
    public static final String f60730P = "switchToHomeTab";

    /* renamed from: Q */
    public static final String f60732Q = "switchToMineTab";

    /* renamed from: R */
    public static final String f60733R = "switchToMessageTab";

    /* renamed from: S */
    public static final String f60734S = "tabHome";

    /* renamed from: T */
    public static final String f60735T = "tabActive";

    /* renamed from: U */
    public static final String f60736U = "tabMessage";

    /* renamed from: V */
    public static final String f60737V = "tabGroup";

    /* renamed from: W */
    public static final String f60739W = "tabNote";

    /* renamed from: W0 */
    public static boolean f60740W0 = false;

    /* renamed from: X */
    public static final String f60741X = "tabMine";

    /* renamed from: Y */
    public static final int f60742Y = 1001;

    /* renamed from: Z */
    public static final String f60743Z = "Home";

    /* renamed from: a0 */
    public static final String f60744a0 = "Messages";

    /* renamed from: b0 */
    public static final String f60745b0 = "Courses";

    /* renamed from: c0 */
    public static final String f60746c0 = "Notes";

    /* renamed from: A */
    public int f60747A;

    /* renamed from: B */
    public MainTabViewModel f60748B;

    /* renamed from: H */
    public InterfaceC17033a0 f60754H;

    /* renamed from: I */
    public boolean f60755I;

    /* renamed from: K */
    public boolean f60757K;

    /* renamed from: N */
    public String f60760N;

    /* renamed from: a */
    public FragmentTabHost f60761a;

    /* renamed from: b */
    public TabNumberView f60762b;

    /* renamed from: c */
    public TabNumberView f60763c;

    /* renamed from: d */
    public TabNumberView f60764d;

    /* renamed from: e */
    public TabNumberView f60765e;

    /* renamed from: f */
    public TabButton f60766f;

    /* renamed from: g */
    public TabButton f60767g;

    /* renamed from: h */
    public TabButton f60768h;

    /* renamed from: i */
    public TabButton f60769i;

    /* renamed from: j */
    public C17118f f60770j;

    /* renamed from: l */
    public Button f60772l;

    /* renamed from: m */
    public C8768q1 f60773m;

    /* renamed from: n */
    public C8814z2 f60774n;

    /* renamed from: o */
    public C24207u f60775o;

    /* renamed from: p */
    public ConversationFolderManager f60776p;

    /* renamed from: r */
    public MainTabFlagRoomView f60778r;

    /* renamed from: s */
    public RelativeLayout f60779s;

    /* renamed from: t */
    public RelativeLayout f60780t;

    /* renamed from: u */
    public ImageView f60781u;

    /* renamed from: v */
    public View f60782v;

    /* renamed from: w */
    public View f60783w;

    /* renamed from: x */
    public View f60784x;

    /* renamed from: y */
    public ImageView f60785y;

    /* renamed from: P0 */
    public static Executor f60731P0 = C10881c.m41487g();

    /* renamed from: V0 */
    public static int f60738V0 = 1;

    /* renamed from: k */
    public C17058z f60771k = new C17058z(this, null);

    /* renamed from: q */
    public final Handler f60777q = new HandlerC33023b(this);

    /* renamed from: z */
    public int f60786z = -1;

    /* renamed from: C */
    public int f60749C = 0;

    /* renamed from: D */
    public boolean f60750D = false;

    /* renamed from: E */
    public final DefaultLifecycleObserver f60751E = new DefaultLifecycleObserver() { // from class: com.chaoxing.mobile.main.ui.MainTabActivity.15
        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            C1715c.m2023a(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onDestroy(@NonNull LifecycleOwner owner) {
            owner.getLifecycle().removeObserver(this);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            C1715c.m2025c(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public void onResume(@NonNull LifecycleOwner owner) {
            owner.getLifecycle().removeObserver(this);
            MainTabActivity.this.m66047C5();
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            C1715c.m2027e(this, lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
            C1715c.m2028f(this, lifecycleOwner);
        }
    };

    /* renamed from: F */
    public TabHost.OnTabChangeListener f60752F = new C17039g();

    /* renamed from: G */
    public BroadcastReceiver f60753G = new C17044l();

    /* renamed from: J */
    public final InterfaceC8103d f60756J = new C17045m();

    /* renamed from: L */
    public InterfaceC24057a f60758L = new C17046n();

    /* renamed from: M */
    public HandlerC30494b f60759M = new HandlerC17049q(this);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$a */
    public class DialogInterfaceOnClickListenerC17032a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f60788a;

        public DialogInterfaceOnClickListenerC17032a(final InterfaceC24110v val$operable) {
            this.f60788a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f60788a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$a0 */
    public interface InterfaceC17033a0 {
        boolean onTouch(MotionEvent event);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$b */
    public class ViewOnTouchListenerC17034b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ String f60790a;

        /* renamed from: b */
        public final /* synthetic */ int f60791b;

        public ViewOnTouchListenerC17034b(final String val$tag, final int val$type) {
            this.f60790a = val$tag;
            this.f60791b = val$type;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                if (this.f60790a.equals(MainTabActivity.this.f60761a.getCurrentTabTag())) {
                    if (C26117w.m106852d(this.f60790a, MainTabActivity.f60736U)) {
                        EventBus.getDefault().post(new C32566o());
                    } else {
                        C26117w.m106852d(this.f60790a, MainTabActivity.f60735T);
                    }
                    EventBus.getDefault().post(new C38152b(this.f60791b));
                } else if (C26117w.m106852d(this.f60790a, MainTabActivity.f60736U)) {
                    C19073m.m75081t(MainTabActivity.this).m75106x();
                    C8717g0.m33312u0(MainTabActivity.this).m33338N();
                }
            }
            MainTabActivity.this.m66072Y5();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$c */
    public class RunnableC17035c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FragmentTabHost.InterfaceC26127c val$childTabFragment;

        public RunnableC17035c(final FragmentTabHost.InterfaceC26127c val$childTabFragment) {
            this.val$childTabFragment = val$childTabFragment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$childTabFragment.mo36086L5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$d */
    public class RunnableC17036d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ FragmentTabHost.InterfaceC26127c val$childTabFragment;

        public RunnableC17036d(final FragmentTabHost.InterfaceC26127c val$childTabFragment) {
            this.val$childTabFragment = val$childTabFragment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$childTabFragment.mo36086L5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$e */
    public class C17037e extends AnimationAnimationListenerC26094a {

        /* renamed from: a */
        public final /* synthetic */ View f60793a;

        public C17037e(final View val$view) {
            this.f60793a = val$view;
        }

        @Override // com.fanzhou.util.AnimationAnimationListenerC26094a, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            MainTabActivity.this.f60761a.removeView(this.f60793a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$f */
    public class RunnableC17038f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17038f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16758f.m64957a(MainTabActivity.this, true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$g */
    public class C17039g implements TabHost.OnTabChangeListener {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$g$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ FragmentTabHost.InterfaceC26127c val$childTabFragment;

            public a(final FragmentTabHost.InterfaceC26127c val$childTabFragment) {
                this.val$childTabFragment = val$childTabFragment;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.val$childTabFragment.mo36086L5();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C17039g() {
        }

        @Override // android.widget.TabHost.OnTabChangeListener
        public void onTabChanged(String tabId) {
            HomeFragment homeFragmentM83592n9;
            NBSActionInstrumentation.onTabChangedEnter(tabId);
            MainTabChangeManager.m66106g().m66114k(tabId);
            C21221b.m83781a(MainTabActivity.this);
            if (tabId.equals(MainTabActivity.f60736U)) {
                C8528c.m32295b();
                C17121i.m66350d().m66355f(MainTabActivity.this, MainTabActivity.f60744a0);
                C24204b.m98729m();
            } else if (tabId.equals(MainTabActivity.f60734S)) {
                EventBus.getDefault().post(new C38153c());
                C17121i.m66350d().m66355f(MainTabActivity.this, MainTabActivity.f60743Z);
                C35165e.m139667d();
            } else if (tabId.equals(MainTabActivity.f60739W)) {
                MobclickAgent.onEvent(MainTabActivity.this, "openAttention");
                C17121i.m66350d().m66355f(MainTabActivity.this, MainTabActivity.f60746c0);
                C35167g.m139725H();
            } else if (tabId.equals(MainTabActivity.f60741X)) {
                C8528c.m32295b();
                C17121i.m66350d().m66355f(MainTabActivity.this, MainTabActivity.f60728C0);
                C35166f.m139692a();
            } else if (tabId.equals(MainTabActivity.f60735T)) {
                ActivityResultCaller activityResultCallerM106979g = MainTabActivity.this.f60761a.m106979g(MainTabActivity.f60735T);
                if (activityResultCallerM106979g != null && (activityResultCallerM106979g instanceof FragmentTabHost.InterfaceC26127c)) {
                    MainTabActivity.this.f60777q.post(new a((FragmentTabHost.InterfaceC26127c) activityResultCallerM106979g));
                }
                C17121i.m66350d().m66355f(MainTabActivity.this, MainTabActivity.f60745b0);
            }
            if (tabId.equals(MainTabActivity.f60734S)) {
                Fragment fragmentM106979g = MainTabActivity.this.f60761a.m106979g(MainTabActivity.f60734S);
                if ((fragmentM106979g instanceof HomeHubFragment) && (homeFragmentM83592n9 = ((HomeHubFragment) fragmentM106979g).m83592n9()) != null && homeFragmentM83592n9.isAdded()) {
                    homeFragmentM83592n9.m83570N9();
                }
            } else {
                MainTabActivity.this.setStatusBarColor();
            }
            NBSActionInstrumentation.onTabChangedExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$h */
    public class RunnableC17040h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17040h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainTabActivity.this.f60761a.clearAllTabs();
            MainTabActivity.this.f60761a.m106974b();
            MainTabActivity.this.m66087u6();
            MainTabActivity.this.m66076d6(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$i */
    public class RunnableC17041i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17041i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainTabActivity.this.m66062L6();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$j */
    public class C17042j implements InterfaceC40499d<C24169d> {
        public C17042j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(C24169d contactManager) {
            if (contactManager != null) {
                contactManager.m98373q0();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$k */
    public class C17043k implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ C32577t0 f60797a;

        public C17043k(final C32577t0 val$event) {
            this.f60797a = val$event;
        }

        /* renamed from: a */
        public Boolean m66099a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                C40483d.m164576b(MainTabActivity.this.getApplicationContext(), this.f60797a.m132480b());
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e("MainTabActivity", "updateShortCutBadger error", e11);
            }
            Boolean bool = Boolean.TRUE;
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bool;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM66099a = m66099a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM66099a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$l */
    public class C17044l extends BroadcastReceiver {
        public C17044l() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(final Context context, Intent intent) {
            if (intent.getAction().equals("android.net.conn.CONNECTIVITY_CHANGE") && C33960f.m137136l(context) && !CommonUtils.isFastClick(10000L)) {
                C18592j.m73088c().m73090b(context);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$m */
    public class C17045m extends C8115p {
        public C17045m() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            C41932a.m169673f();
            if (C26119y.m106919e0(activity) && PrivacyPolicyHelper.m31548e(activity)) {
                return;
            }
            C20131s1.m79433v(activity.getApplicationContext()).m79440G();
            C8717g0.f28754y.m38303h();
            C22761c0.m91311a(activity);
            MainTabActivity.this.m66057I5();
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            C41932a.m169671a();
            MainTabActivity.this.m66094y5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$n */
    public class C17046n extends C24062c0 {
        public C17046n() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            MainTabActivity.this.m66070W5();
            MainTabActivity.this.f60748B.m66123e(MainTabActivity.this);
            MainTabActivity.this.m66074a6();
            C21093d.m83207h().m83214k(MainTabActivity.this);
            MainTabActivity.this.m66089w5();
            MainTabActivity.this.m66049E5();
            MainTabActivity.this.m66059K5();
            MainTabActivity.this.m66097z6();
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: c */
        public void mo25594c() {
            MainTabActivity.this.f60757K = false;
            C8252c.m31639b().m31644f(MainTabActivity.this, "");
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: b */
        public void mo25593b() {
            C17116d.m66319d().m66323g(null);
            C16961r.f60296a = 0;
            C16961r.f60297b = 1;
            C16961r.f60298c = 0;
            C40483d.m164575a(MainTabActivity.this.getApplicationContext(), 0);
            C21093d.m83207h().m83220q();
            C8768q1.f29109H.clear();
            C19726b.m77693f(MainTabActivity.this).m77696g();
            MainTabActivity.this.m66054G6();
            C24184c.m98451m(MainTabActivity.this).m98457F();
            C19073m.m75081t(MainTabActivity.this).m75091J();
            C32589a.f125944b = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$o */
    public class RunnableC17047o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17047o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!MainTabActivity.this.f60757K) {
                MainTabActivity.this.f60757K = true;
                if (MainTabActivity.this.isFinishing()) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                if (AccountManager.m97946E().m97969F().getNeedInputCode() == 1) {
                    Intent intent = new Intent(MainTabActivity.this, (Class<?>) InvitationCodeActivity.class);
                    intent.putExtra("fromWhere", InvitationCodeFragment.f59880r);
                    intent.putExtra("mustBindHome", 1);
                    MainTabActivity.this.startActivityForResult(intent, C17118f.f61098j);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$p */
    public class C17048p implements InterfaceC24744a {
        public C17048p() {
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: a */
        public void mo33693a(int status) {
            MainTabActivity.this.f60755I = false;
            if (status != 1) {
                ClassCastScreenManager.m101093h().m101119X(MainTabActivity.this, "");
                return;
            }
            String strM101132p = ClassCastScreenManager.m101093h().m101132p(MainTabActivity.this);
            if (!C26117w.m106867s(strM101132p)) {
                if (C33328b.m135101a(MainTabActivity.this)) {
                    PPTActiveController.m25585e().m25590i(strM101132p, ClassCastScreenManager.m101093h().m101127k(MainTabActivity.this), 0, 1);
                    return;
                }
                return;
            }
            C6335d.m22919d().m23008u().mo22909i("MainTabActivity", "checkPptFloatView = " + status);
            ClassCastScreenManager.m101093h().m101121Z(status);
            PPTActiveController.m25585e().m25589h();
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        public void onError(String s11) {
            MainTabActivity.this.f60755I = false;
        }

        @Override // com.chaoxing.study.screencast.InterfaceC24744a
        /* renamed from: f */
        public void mo33694f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$q */
    public class HandlerC17049q extends HandlerC30494b {
        public HandlerC17049q(Activity arg0) {
            super(arg0);
        }

        @Override // com.toofifi.mobile.base.HandlerC30494b, com.toofifi.mobile.base.AbstractHandlerC30493a
        public void handleMessage(Message msg, int what) {
            super.handleMessage(msg, what);
            if (what == 4206) {
                C6518a.m23606k(MainTabActivity.this, "断开连接").m23623s();
                C41515b.m167933g().m167957X();
                C16221b0.m62769b(MainTabActivity.this).m62771d();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$r */
    public class C17050r implements InterfaceC40498c<C24169d> {
        public C17050r() {
        }

        /* renamed from: a */
        public C24169d m66100a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24169d c24169dM98307S = C24169d.m98307S(MainTabActivity.this);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c24169dM98307S;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ C24169d doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C24169d c24169dM66100a = m66100a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return c24169dM66100a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$s */
    public class RunnableC17051s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C17373o val$noteManager;

        public RunnableC17051s(final C17373o val$noteManager) {
            this.val$noteManager = val$noteManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$noteManager.m67592x();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$t */
    public class RunnableC17052t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17052t() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MainTabActivity.this.f60775o.m98829q0(null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$u */
    public class C17053u implements TabNumberView.InterfaceC10173c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$u$a */
        public class a implements InterfaceC24110v {
            public a() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MainTabActivity.this.clearAllNoReadMessage(null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$u$b */
        public class b implements InterfaceC24110v {
            public b() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MainTabActivity.this.clearAllNoReadMessage(null);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$u$c */
        public class c implements InterfaceC24110v {

            /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
            /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$u$c$a */
            public class a implements InterfaceC24110v {
                public a() {
                }

                @Override // com.chaoxing.study.account.InterfaceC24110v
                /* renamed from: a */
                public void mo30046a() {
                    MainTabActivity.this.clearAllNoReadMessage(null);
                }
            }

            public c() {
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MainTabActivity mainTabActivity = MainTabActivity.this;
                mainTabActivity.m66048C6(mainTabActivity.getString(C8207R.string.message_tip_clear_year_notice_unread), new a());
            }
        }

        public C17053u() {
        }

        @Override // com.chaoxing.mobile.chat.widget.TabNumberView.InterfaceC10173c
        /* renamed from: a */
        public void mo38851a() {
            int iM136149w = C33659h.m136085t(MainTabActivity.this).m136149w();
            MainTabActivity mainTabActivity = MainTabActivity.this;
            int i11 = mainTabActivity.f60749C;
            if (i11 > 0) {
                if (iM136149w == 0) {
                    mainTabActivity.m66018D6(mainTabActivity.getString(C8207R.string.message_tip_clear_all_unread), new a());
                } else if (iM136149w == i11) {
                    mainTabActivity.m66018D6(mainTabActivity.getString(C8207R.string.message_tip_clear_notice_unread), new b());
                } else {
                    mainTabActivity.m66018D6(mainTabActivity.getString(C8207R.string.message_tip_clear_all_unread), new c());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$v */
    public class RunnableC17054v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC17054v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bundle bundleExtra = MainTabActivity.this.getIntent().getBundleExtra("args");
            if (bundleExtra != null) {
                String string = bundleExtra.getString("setCurrentTabTag");
                if (C26117w.m106852d(MainTabActivity.f60741X, string)) {
                    MainTabActivity.this.f60761a.setCurrentTabByTag(string);
                    bundleExtra.remove("setCurrentTabTag");
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$w */
    public class DialogInterfaceOnClickListenerC17055w implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17055w() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            MainTabActivity.this.f60773m.m33848T();
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$x */
    public class DialogInterfaceOnClickListenerC17056x implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f60810a;

        public DialogInterfaceOnClickListenerC17056x(final InterfaceC24110v val$operable) {
            this.f60810a = val$operable;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            InterfaceC24110v interfaceC24110v = this.f60810a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$y */
    public class DialogInterfaceOnClickListenerC17057y implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC17057y() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EventBus.getDefault().post(new C32561l0());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$z */
    public class C17058z implements FragmentTabHost.InterfaceC26126b {

        /* renamed from: a */
        public String f60813a;

        /* renamed from: b */
        public String f60814b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.main.ui.MainTabActivity$z$a */
        public class a implements InterfaceC24110v {

            /* renamed from: a */
            public final /* synthetic */ String f60816a;

            public a(final String val$tabId) {
                this.f60816a = val$tabId;
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                MainTabActivity.this.f60761a.setCurrentTabByTag(this.f60816a);
                C17058z.this.f60814b = this.f60816a;
            }
        }

        public C17058z() {
        }

        public /* synthetic */ C17058z(MainTabActivity mainTabActivity, C17042j c17042j) {
            this();
        }

        @Override // com.fanzhou.widget.FragmentTabHost.InterfaceC26126b
        /* renamed from: a */
        public boolean mo66102a(final String tabId) {
            if ((MainTabActivity.f60736U.equals(tabId) || MainTabActivity.f60739W.equals(tabId)) && !Objects.equals(this.f60813a, tabId) && AccountManager.m97946E().m98012c0()) {
                AccountManager.m97946E().m98008Y0(MainTabActivity.this, new a(tabId));
                MainTabActivity.this.f60761a.setCurrentTabByTag(this.f60813a);
                this.f60814b = tabId;
                return false;
            }
            MainTabActivity.this.m66072Y5();
            if (!Objects.equals(this.f60813a, tabId)) {
                MainTabActivity.this.m66083q6(tabId);
            }
            this.f60813a = tabId;
            return true;
        }

        /* renamed from: c */
        public String m66103c() {
            return this.f60814b;
        }
    }

    /* renamed from: P5 */
    private void m66019P5() {
        moveTaskToBack(true);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws IOException {
        f60740W0 = false;
        super.onDestroy();
        EventBus.getDefault().unregister(this);
        BroadcastReceiver broadcastReceiver = this.f60753G;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        m66091x5();
        C8789u2.m34167b().m34168a();
        GroupManager.m53092I(this).m53143m0(null);
        C20155v1.m79548a().m79550c();
        C16970h.m65790m(this);
        C16969g.m65746l().m65778y(null);
        C16969g.m65746l().m65779z(null);
        C8104e.m30969l().m30988v(this.f60756J);
        C30496d.m123640d().m123644e(this.f60759M);
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.POSTING)
    public void updateUnReadMsgCount(C32561l0 event) {
        this.f60777q.post(new RunnableC17041i());
    }

    /* renamed from: y6 */
    public final void m66095y6(TabButton tabBtn, int drawableId) {
        tabBtn.setCompoundDrawablesWithIntrinsicBounds(0, drawableId, 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D6 */
    public void m66018D6(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.cancel, new DialogInterfaceOnClickListenerC17057y());
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC17032a(operable));
        customerDialog.show();
    }

    /* renamed from: e6 */
    private void m66029e6() {
        MainTabFlagRoomView mainTabFlagRoomView = (MainTabFlagRoomView) findViewById(C8207R.id.rlFlagRoom);
        this.f60778r = mainTabFlagRoomView;
        mainTabFlagRoomView.setOnClickListener(this);
        this.f60778r.setVisibility(8);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlNewVersion);
        this.f60779s = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.f60779s.setVisibility(8);
        View viewFindViewById = findViewById(C8207R.id.newNoteCoverView);
        this.f60784x = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f60784x.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.mainCoverView);
        this.f60782v = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        View viewFindViewById3 = findViewById(C8207R.id.firstComeCourseView);
        this.f60783w = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(C8207R.id.rlShowCreateNote);
        this.f60780t = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        C16969g.m65746l().m65778y(this);
        C16969g.m65746l().m65779z(this);
        ImageView imageView = (ImageView) findViewById(C8207R.id.ivTag);
        this.f60781u = imageView;
        imageView.setOnClickListener(this);
        this.f60785y = (ImageView) findViewById(C8207R.id.ivNoteTag);
        Button button = (Button) findViewById(C8207R.id.btnDone);
        this.f60772l = button;
        button.setOnClickListener(this);
    }

    private void init() {
        this.f60748B = (MainTabViewModel) new ViewModelProvider(this).get(MainTabViewModel.class);
        this.f60773m = C8768q1.m33733O0(this);
        this.f60774n = new C8814z2(this);
        this.f60776p = ConversationFolderManager.m32731F(this);
        this.f60775o = C24207u.m98746M(this);
    }

    /* renamed from: j6 */
    public static boolean m66035j6() {
        return f60740W0;
    }

    /* renamed from: o6 */
    private void m66038o6() {
        new LastLiveHelper(this).m65379i();
    }

    @Override // com.chaoxing.mobile.main.C16969g.b
    /* renamed from: A1 */
    public void mo65781A1(int type) {
        this.f60786z = type;
        if (type == 0) {
            this.f60785y.setBackgroundResource(C8207R.drawable.img_coverview_note_mynote);
            this.f60784x.setVisibility(0);
        } else if (type == 1) {
            this.f60785y.setBackgroundResource(C8207R.drawable.img_coverview_note_othernote);
            this.f60784x.setVisibility(0);
        }
    }

    /* renamed from: A6 */
    public final void m66045A6(int state) {
        HomeFragment homeFragmentM83592n9;
        Fragment fragmentM106979g = this.f60761a.m106979g(f60734S);
        if ((fragmentM106979g instanceof HomeHubFragment) && (homeFragmentM83592n9 = ((HomeHubFragment) fragmentM106979g).m83592n9()) != null && homeFragmentM83592n9.isAdded()) {
            homeFragmentM83592n9.m83575T9(state);
        }
    }

    /* renamed from: B6 */
    public final void m66046B6(int state) {
        HomeFragment homeFragmentM83592n9;
        Fragment fragmentM106979g = this.f60761a.m106979g(f60734S);
        if ((fragmentM106979g instanceof HomeHubFragment) && (homeFragmentM83592n9 = ((HomeHubFragment) fragmentM106979g).m83592n9()) != null && homeFragmentM83592n9.isAdded()) {
            homeFragmentM83592n9.m83576U9(state);
        }
    }

    /* renamed from: C6 */
    public void m66048C6(String msg, InterfaceC24110v operable) {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24858C(msg);
        customerDialog.setCancelable(false);
        customerDialog.m24862G(C8207R.string.message_btn_no_clear, new DialogInterfaceOnClickListenerC17055w());
        customerDialog.m24867L(C8207R.string.message_btn_clear, new DialogInterfaceOnClickListenerC17056x(operable));
        customerDialog.show();
    }

    /* renamed from: E6 */
    public void m66050E6(boolean reverse, int logId, int arrowId, View view) {
        if (view == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        if (this.f60779s.getVisibility() == 0) {
            this.f60779s.setVisibility(8);
        }
        this.f60778r.m66116a(this, reverse, logId, arrowId, view);
        this.f60778r.setVisibility(0);
    }

    /* renamed from: F6 */
    public void m66052F6() {
        FragmentTabHost fragmentTabHost = this.f60761a;
        if (fragmentTabHost != null) {
            String currentTabTag = fragmentTabHost.getCurrentTabTag();
            View currentTabView = this.f60761a.getCurrentTabView();
            if (currentTabView == null) {
                return;
            }
            if (f60736U.equals(currentTabTag) || f60735T.equals(currentTabTag)) {
                m66050E6(false, C8207R.drawable.img_gototop_text_new, C8207R.drawable.img_gototop_arrow, currentTabView);
            } else {
                m66050E6(true, C8207R.drawable.img_gototop_text_new, C8207R.drawable.img_gototop_arrow_reverse, currentTabView);
            }
        }
    }

    /* renamed from: H5 */
    public final void m66055H5() {
        if (this.f60755I) {
            C6335d.m22919d().m23008u().mo22909i("MainTabActivity", "checkPptFloatView isScreenFetching");
        } else {
            this.f60755I = true;
            ClassCastScreenManager.m101093h().m101122a0(this, "", true, -1, new C17048p());
        }
    }

    /* renamed from: J5 */
    public final void m66058J5() {
        this.f60777q.post(new Runnable() { // from class: com.chaoxing.mobile.main.ui.g
            @Override // java.lang.Runnable
            public final void run() throws NumberFormatException {
                MainTabActivity.m66020T4(this.f61107a);
            }
        });
    }

    /* renamed from: L6 */
    public void m66062L6() {
        this.f60773m.m33837P1();
    }

    /* renamed from: R5 */
    public String m66065R5() {
        FragmentTabHost fragmentTabHost = this.f60761a;
        if (fragmentTabHost != null) {
            return fragmentTabHost.getCurrentTabTag();
        }
        return null;
    }

    @Override // com.fanzhou.p295ui.InterfaceC26088d
    /* renamed from: U1 */
    public void mo66067U1(final View view, int animId) throws Resources.NotFoundException {
        if (m66077g6(this.f60761a, view)) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), animId);
            animationLoadAnimation.setAnimationListener(new C17037e(view));
            view.startAnimation(animationLoadAnimation);
        }
    }

    /* renamed from: V5 */
    public void m66069V5() {
        Intent intent = new Intent(this, (Class<?>) BookShelf.class);
        intent.setFlags(67108864);
        startActivity(intent);
    }

    /* renamed from: W5 */
    public void m66070W5() {
        this.f60777q.postDelayed(new RunnableC17047o(), 500L);
    }

    /* renamed from: X5 */
    public final void m66071X5() {
        if (this.f60783w.getVisibility() == 0) {
            this.f60783w.setVisibility(8);
            C16969g.m65746l().m65769p(this);
        }
    }

    /* renamed from: Y5 */
    public void m66072Y5() {
        if (this.f60779s.getVisibility() == 0) {
            this.f60779s.setVisibility(8);
            C16969g.m65746l().m65772s(this);
        } else if (this.f60778r.getVisibility() == 0) {
            this.f60778r.setVisibility(8);
            C16969g.m65746l().m65771r(this);
        } else if (this.f60782v.getVisibility() == 0) {
            this.f60782v.setVisibility(8);
            C16969g.m65746l().m65773t(this);
        }
    }

    /* renamed from: Z5 */
    public final void m66073Z5() {
        int i11 = this.f60786z;
        if (i11 == 0) {
            C16969g.m65746l().m65774u(this);
            this.f60784x.setVisibility(8);
        } else if (i11 == 1) {
            C16969g.m65746l().m65775v(this);
            this.f60784x.setVisibility(8);
        }
    }

    @Override // p045b9.InterfaceC2923f
    /* renamed from: a1 */
    public HubFragment mo4108a1() {
        return (HubFragment) getSupportFragmentManager().findFragmentByTag(this.f60761a.getCurrentTabTag());
    }

    @Subscribe
    public void clearAllNoReadMessage(C32552h event) {
        this.f60773m.m33845S();
        EventBus.getDefault().post(new C32561l0());
    }

    /* renamed from: i6 */
    public boolean m66078i6() {
        FragmentTabHost fragmentTabHost = this.f60761a;
        return Objects.equals(fragmentTabHost != null ? fragmentTabHost.getCurrentTabTag() : null, f60734S);
    }

    /* renamed from: k6 */
    public final void m66079k6() {
        this.f60748B.m66125g(this);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        InviteCode inviteCode;
        try {
            if (requestCode == 1001) {
                if (resultCode == -1 && data != null && data.getBooleanExtra("isLoginSuccess", false)) {
                    this.f60761a.setCurrentTabByTag(this.f60771k.m66103c());
                    return;
                }
                return;
            }
            if (requestCode != 889 && requestCode != 886 && requestCode != 885) {
                if (requestCode != 884 && requestCode != 992) {
                    C17118f c17118f = this.f60770j;
                    if (c17118f == null || c17118f.m66349d(requestCode, resultCode, data)) {
                        return;
                    }
                    super.onActivityResult(requestCode, resultCode, data);
                    return;
                }
                if (resultCode == -1) {
                    C16861a.m65272a(this);
                    this.f60775o.m98829q0(null);
                    m66084r6();
                    return;
                }
                return;
            }
            if (resultCode != -1 || data == null) {
                return;
            }
            boolean booleanExtra = data.getBooleanExtra("refreshTabHost", false);
            boolean booleanExtra2 = data.getBooleanExtra("isQuiteInviteCode", false);
            boolean booleanExtra3 = data.getBooleanExtra("isSwitchAccount", false);
            if (!booleanExtra && !booleanExtra2) {
                if (booleanExtra3) {
                    m66084r6();
                    return;
                }
                return;
            }
            if (booleanExtra && (inviteCode = (InviteCode) data.getParcelableExtra(InviteCodeManager.f81663c)) != null && inviteCode.getIsActive() == 1) {
                m66045A6(1);
            } else {
                m66045A6(0);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ActivityResultCaller activityResultCallerFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(this.f60761a.getCurrentTabTag());
        if (activityResultCallerFindFragmentByTag instanceof DefaultFragment) {
            DefaultFragment defaultFragment = (DefaultFragment) activityResultCallerFindFragmentByTag;
            if (defaultFragment.mo24544i9()) {
                defaultFragment.mo24536n9();
                return;
            }
        } else if ((activityResultCallerFindFragmentByTag instanceof InterfaceC32467c) && ((InterfaceC32467c) activityResultCallerFindFragmentByTag).onBackPressed()) {
            return;
        }
        m66019P5();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        FragmentTabHost fragmentTabHost;
        try {
            m66082p6(intent);
        } catch (Exception unused) {
        }
        try {
            super.onNewIntent(intent);
            boolean booleanExtra = intent.getBooleanExtra(f60730P, false);
            boolean booleanExtra2 = intent.getBooleanExtra(f60732Q, false);
            boolean booleanExtra3 = intent.getBooleanExtra(f60733R, false);
            if (booleanExtra) {
                FragmentTabHost fragmentTabHost2 = this.f60761a;
                if (fragmentTabHost2 == null || Objects.equals(fragmentTabHost2.getCurrentTabTag(), f60734S)) {
                    return;
                }
                this.f60761a.setCurrentTabByTag(f60734S);
                return;
            }
            if (booleanExtra2) {
                FragmentTabHost fragmentTabHost3 = this.f60761a;
                if (fragmentTabHost3 == null || Objects.equals(fragmentTabHost3.getCurrentTabTag(), f60741X)) {
                    return;
                }
                this.f60761a.setCurrentTabByTag(f60741X);
                return;
            }
            if (!booleanExtra3 || (fragmentTabHost = this.f60761a) == null || Objects.equals(fragmentTabHost.getCurrentTabTag(), f60736U)) {
                return;
            }
            this.f60761a.setCurrentTabByTag(f60736U);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUpdateConfig(C37970a event) {
        if (!C39327a.f143005K) {
            C39590a.m160590n(getApplicationContext()).m160601u();
        }
        TabNumberView tabNumberView = this.f60764d;
        if (tabNumberView != null) {
            if (C39327a.f143003I) {
                tabNumberView.setVisibility(0);
            } else {
                tabNumberView.setVisibility(8);
            }
        }
    }

    /* renamed from: p6 */
    public void m66082p6(Intent intent) throws NumberFormatException {
        NumberFormatException numberFormatException;
        int i11;
        int i12;
        try {
            Uri data = intent.getData();
            if (data == null) {
                C6335d.m22919d().m23008u().mo22907e("MainTabActivity", "parseShowScreenProtocol data null2");
                return;
            }
            String queryParameter = data.getQueryParameter(C37737b.f139172f);
            String queryParameter2 = data.getQueryParameter("rtcToken");
            String queryParameter3 = data.getQueryParameter("channelCode");
            String queryParameter4 = data.getQueryParameter("type");
            try {
                i11 = Integer.parseInt(data.getQueryParameter("uid"));
            } catch (NumberFormatException e11) {
                numberFormatException = e11;
                i11 = 0;
            }
            try {
                i12 = Integer.parseInt(data.getQueryParameter("sdkType"));
            } catch (NumberFormatException e12) {
                numberFormatException = e12;
                C6335d.m22919d().m23008u().mo22955z("MainTabActivity", numberFormatException);
                i12 = 0;
                int i13 = i11;
                LessonOnlineManager.m41729V3().f37283s = LessonOnlineManager.f37147e2;
                C8713f1.m33124J().m33168V(queryParameter, queryParameter2, queryParameter3, queryParameter4, i13 + "", i12);
                C6335d.m22919d().m23008u().mo22905d("MainTabActivity", "parseShowScreenProtocol:" + queryParameter + " " + queryParameter2 + " " + queryParameter3 + " " + queryParameter4 + " " + i13);
            }
            int i132 = i11;
            LessonOnlineManager.m41729V3().f37283s = LessonOnlineManager.f37147e2;
            C8713f1.m33124J().m33168V(queryParameter, queryParameter2, queryParameter3, queryParameter4, i132 + "", i12);
            C6335d.m22919d().m23008u().mo22905d("MainTabActivity", "parseShowScreenProtocol:" + queryParameter + " " + queryParameter2 + " " + queryParameter3 + " " + queryParameter4 + " " + i132);
        } catch (Exception unused) {
            C6335d.m22919d().m23008u().mo22907e("MainTabActivity", "parseShowScreenProtocol data null1");
        }
    }

    /* renamed from: r6 */
    public final void m66084r6() {
        this.f60777q.post(new RunnableC17040h());
    }

    /* renamed from: s6 */
    public void m66085s6(View view, final String tag, final int type) {
        view.setOnTouchListener(new ViewOnTouchListenerC17034b(tag, type));
    }

    @Override // com.chaoxing.library.app.BaseActivity
    public void setStatusBarColor() {
        FragmentTabHost fragmentTabHost = this.f60761a;
        if (fragmentTabHost == null) {
            super.setStatusBarColor();
            return;
        }
        if (!Objects.equals(fragmentTabHost.getCurrentTabTag(), f60734S)) {
            super.setStatusBarColor();
            return;
        }
        if (!C8104e.m30969l().m30986t()) {
            Window window = getWindow();
            int i11 = this.f60747A;
            C8163b.m31317j(window, i11, i11 == -1);
        } else {
            Window window2 = getWindow();
            int iM30982p = C8104e.m30969l().m30982p();
            int i12 = this.f60747A;
            C8163b.m31316i(window2, iM30982p, i12, i12 == -1);
        }
    }

    /* renamed from: u6 */
    public final void m66087u6() {
        m66086t6(f60734S);
        m66086t6(f60736U);
        m66086t6(f60739W);
        m66086t6(f60741X);
    }

    @Subscribe(priority = 0, threadMode = ThreadMode.MAIN)
    public void updateUnReadMsgCount(final C32577t0 event) {
        if (AccountManager.m97946E().m98012c0()) {
            C10030o.f33533u = 0;
            this.f60762b.setNumText(this.f60748B.m66124f(0));
            this.f60765e.setNumText(this.f60748B.m66124f(0));
            return;
        }
        if (event == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i("MainTabActivity", "updateUnRead = " + event.m132480b() + " ;Tag = " + event.m132479a());
        C10030o.f33533u = event.m132480b();
        int iM132480b = event.m132480b();
        this.f60749C = iM132480b;
        C10019i.m38253m(iM132480b);
        this.f60762b.setNumText(this.f60748B.m66124f(event.m132480b()));
        m66060K6(event);
    }

    /* renamed from: v6 */
    public void m66088v6(int selectedIndex) {
        if (this.f60761a.getCurrentTab() != selectedIndex) {
            ActivityResultCaller activityResultCallerM106978f = this.f60761a.m106978f(selectedIndex);
            if (activityResultCallerM106978f instanceof FragmentTabHost.InterfaceC26127c) {
                this.f60777q.post(new RunnableC17036d((FragmentTabHost.InterfaceC26127c) activityResultCallerM106978f));
            }
        }
        this.f60761a.setCurrentTab(selectedIndex);
    }

    /* renamed from: w6 */
    public void m66090w6(int color) {
        this.f60747A = color;
        setStatusBarColor();
    }

    /* renamed from: x5 */
    public final void m66091x5() {
        ((NotificationManager) getSystemService("notification")).cancelAll();
    }

    /* renamed from: x6 */
    public void m66092x6(InterfaceC17033a0 onTouchEventListener) {
        this.f60754H = onTouchEventListener;
    }

    @Override // com.fanzhou.p295ui.InterfaceC26088d
    /* renamed from: y2 */
    public void mo66093y2(View view, int animId) {
        if (m66077g6(this.f60761a, view)) {
            return;
        }
        this.f60761a.addView(view);
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), animId));
    }

    /* renamed from: y5 */
    public void m66094y5() {
        if (C0117a.m582d(this.f60760N)) {
            m66044A5();
        } else if ("-1".equals(this.f60760N) || "-2".equals(this.f60760N)) {
            m66044A5();
        } else {
            m66096z5();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* renamed from: T4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m66020T4(MainTabActivity mainTabActivity) throws NumberFormatException {
        AgreeConfig agreeConfig;
        long j11;
        DialogFragment privacyPolicyUpgradeDialogFragment2;
        mainTabActivity.getClass();
        Application applicationM30979m = C8104e.m30969l().m30979m();
        PromotionData promotionDataM31637a = C8251b.m31637a(applicationM30979m);
        if (promotionDataM31637a != null) {
            agreeConfig = promotionDataM31637a.getAgreeConfig();
        } else {
            agreeConfig = null;
        }
        if (agreeConfig != null) {
            String agreeVersion = agreeConfig.getAgreeVersion();
            int agreeLevel = agreeConfig.getAgreeLevel();
            if (!C0117a.m582d(agreeVersion)) {
                String strM31547d = PrivacyPolicyHelper.m31547d(applicationM30979m);
                if (!C0117a.m582d(strM31547d) && agreeLevel != 0) {
                    if (!Objects.equals(agreeVersion, strM31547d)) {
                        long j12 = 0;
                        try {
                            j11 = Long.parseLong(agreeVersion);
                        } catch (Exception e11) {
                            e = e11;
                            j11 = 0;
                        }
                        try {
                            j12 = Long.parseLong(strM31547d);
                        } catch (Exception e12) {
                            e = e12;
                            e.printStackTrace();
                            if (j11 <= j12) {
                            }
                        }
                        if (j11 <= j12) {
                            if (agreeLevel == 1) {
                                privacyPolicyUpgradeDialogFragment2 = new PrivacyPolicyUpgradeDialogFragment();
                            } else {
                                privacyPolicyUpgradeDialogFragment2 = new PrivacyPolicyUpgradeDialogFragment2();
                            }
                            privacyPolicyUpgradeDialogFragment2.setCancelable(false);
                            privacyPolicyUpgradeDialogFragment2.show(mainTabActivity.getSupportFragmentManager(), "PrivacyPolicyUpgradeDialogFragment");
                            return;
                        }
                        return;
                    }
                    return;
                }
                PrivacyPolicyHelper.m31554k(applicationM30979m, agreeVersion);
            }
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m66021U4(MainTabActivity mainTabActivity, Long l11) {
        mainTabActivity.getClass();
        DownloadInfo downloadInfoM133652i = C32844p.m133652i(mainTabActivity);
        if (downloadInfoM133652i != null && downloadInfoM133652i.downloadId == l11.longValue()) {
            C32844p.m133662s(mainTabActivity, downloadInfoM133652i);
        }
    }

    /* renamed from: c6 */
    private void m66027c6() {
        AccountManager.m97946E().m98021l(this, this.f60758L);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        registerReceiver(this.f60753G, intentFilter, C41380a.m167629a(this), null);
        EventBus.getDefault().register(this);
        C16970h.m65788k(this);
        C8104e.m30969l().m30971d(this.f60756J);
    }

    private void initData() {
        m66079k6();
        if (!AccountManager.m97946E().m98012c0()) {
            m66074a6();
            C24184c.m98451m(getApplicationContext());
            m66049E5();
            C33140i.m134546m(getApplicationContext()).m134553o(this, true);
        }
        m66047C5();
        m66051F5();
        m66091x5();
        C17118f c17118f = new C17118f(this);
        this.f60770j = c17118f;
        c17118f.m66346a();
        m66075b6();
    }

    /* renamed from: A5 */
    public final void m66044A5() {
        String strM31642d = C8252c.m31639b().m31642d(this);
        Calendar calendar = Calendar.getInstance();
        calendar.set(RKCloudChatErrorCode.CHAT_GROUP_COUNT_EXCEED_LIMIT, 8, 29, 0, 0);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(RKCloudChatErrorCode.CHAT_GROUP_COUNT_EXCEED_LIMIT, 9, 7, 0, 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis >= calendar.getTimeInMillis() && jCurrentTimeMillis < calendar2.getTimeInMillis()) {
            if (!"-2".equals(strM31642d)) {
                PackageManager packageManager = getPackageManager();
                for (String str : C8252c.m31639b().m31643e().keySet()) {
                    if ("-2".equals(str)) {
                        packageManager.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a("-2")), 1, 1);
                        C8252c.m31639b().m31644f(this, "-2");
                    } else {
                        packageManager.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a(str)), 2, 1);
                    }
                }
                return;
            }
            return;
        }
        PackageManager packageManager2 = getPackageManager();
        for (String str2 : C8252c.m31639b().m31643e().keySet()) {
            if (!"-1".equals(strM31642d)) {
                if ("-1".equals(str2)) {
                    packageManager2.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a("-1")), 1, 1);
                    C8252c.m31639b().m31644f(this, "-1");
                } else {
                    packageManager2.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a(str2)), 2, 1);
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: C5 */
    public final void m66047C5() {
        if (!AccountManager.m97946E().m98012c0() && C26117w.m106867s(AccountManager.m97946E().m97969F().getName())) {
            this.f60777q.post(new RunnableC17038f());
        }
    }

    /* renamed from: E5 */
    public final void m66049E5() {
        if (!AccountManager.m97946E().m98012c0()) {
            C8104e.m30969l().m30971d(this.f60756J);
            String strM31642d = C8252c.m31639b().m31642d(this);
            this.f60760N = strM31642d;
            if (C0117a.m582d(strM31642d)) {
                if (!C0117a.m582d(AccountManager.m97946E().m97969F().getFid()) && C8252c.m31639b().m31643e().containsKey(AccountManager.m97946E().m97969F().getFid())) {
                    this.f60760N = AccountManager.m97946E().m97969F().getFid();
                    return;
                }
                return;
            }
            if (!C0117a.m582d(AccountManager.m97946E().m97969F().getFid()) && C8252c.m31639b().m31643e().containsKey(AccountManager.m97946E().m97969F().getFid()) && !Objects.equals(strM31642d, AccountManager.m97946E().m97969F().getFid())) {
                this.f60760N = AccountManager.m97946E().m97969F().getFid();
            }
        }
    }

    /* renamed from: F5 */
    public final void m66051F5() {
        C33105g.m134491y(this).m134492e(this);
    }

    /* renamed from: G5 */
    public final void m66053G5() {
        if (!PrivacyPolicyHelper.m31548e(this) && AccountManager.m97946E().m98012c0()) {
            return;
        }
        C40507a.m164902e(this);
    }

    /* renamed from: G6 */
    public final void m66054G6() {
        C2897h.m4022a().m4024c(null);
        C2897h.m4022a().m4026e();
    }

    /* renamed from: H6 */
    public final void m66056H6() {
        C40496a.m164886b().mo31222a(new C17050r()).mo31205b(new C17042j());
    }

    /* renamed from: I5 */
    public final void m66057I5() {
        if (ClassCastScreenManager.m101093h().m101129m() == 1) {
            C6335d.m22919d().m23008u().mo22909i("MainTabActivity", "checkPptFloatViewOnAppForeground");
            m66055H5();
        }
    }

    /* renamed from: K5 */
    public final void m66059K5() {
        if (getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        if (getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            m66047C5();
        } else {
            getLifecycle().addObserver(this.f60751E);
        }
    }

    /* renamed from: K6 */
    public final void m66060K6(C32577t0 event) {
        C40496a.m164887c().mo31222a(new C17043k(event)).execute();
    }

    /* renamed from: L5 */
    public final void m66061L5() {
        C39006b2.m159040a().m159042c();
    }

    /* renamed from: O5 */
    public final void m66064O5() {
        C3023f.m4653j();
        C3022e.m4615j();
    }

    /* renamed from: T5 */
    public final TabNumberView m66066T5(int textId, int drawableId) {
        return m66068U5(getString(textId), drawableId);
    }

    /* renamed from: U5 */
    public final TabNumberView m66068U5(String text, int drawableId) {
        TabNumberView tabNumberView = (TabNumberView) LayoutInflater.from(this).inflate(C8207R.layout.tab_main_bottom_button_view, (ViewGroup) null);
        m66095y6(tabNumberView.getTabButton(), drawableId);
        tabNumberView.getTabButton().setText(text);
        return tabNumberView;
    }

    /* renamed from: a6 */
    public void m66074a6() {
        String uid = AccountManager.m97946E().m97969F().getUid();
        C16961r.f60296a = C16961r.m65660c(this, C16961r.f60303h + uid, 0);
        C16961r.f60297b = C16961r.m65660c(this, C16961r.f60301f + uid, 1);
        C16961r.f60298c = C16961r.m65660c(this, C16961r.f60302g + uid, 0);
        C16961r.f60299d = C20714f.m81886n().m81912o();
        C32589a.m132492h();
        m66080m6();
        C17116d.m66319d().m66320a();
        C21586v.m85231G(this).m85282k0(this, null);
        if (!C39327a.f143038p) {
            C20277a.m80301b(getApplicationContext()).m80302c();
        }
        C35171a.m139765e(getApplicationContext()).m139771j();
        m66038o6();
        m66061L5();
        GroupManager.m53092I(this).m53129Z(this);
        C17121i.m66350d().m66355f(this, f60743Z);
        ReadSubjectController.m91825h().m91833o(this);
        m66055H5();
        C20155v1.m79548a().m79550c();
        C20131s1.m79433v(this).m79440G();
        C16861a.m65274c();
        m66056H6();
        CourseStateManager.m89269d().m89276j();
    }

    /* renamed from: b6 */
    public final void m66075b6() {
        C39590a.m160590n(this).m160596p();
        C39590a.m160590n(this).m160597q();
    }

    /* renamed from: d6 */
    public final void m66076d6(boolean isHasUnitInvitecode) {
        m66087u6();
        if (this.f60761a == null) {
            FragmentTabHost fragmentTabHost = (FragmentTabHost) findViewById(R.id.tabhost);
            this.f60761a = fragmentTabHost;
            fragmentTabHost.m106982j(this, getSupportFragmentManager(), C8207R.id.realtabcontent);
            this.f60761a.setmBeforeTabChangeListener(this.f60771k);
            this.f60761a.setOnTabChangedListener(this.f60752F);
        }
        if (isHasUnitInvitecode) {
            this.f60763c = m66066T5(C8207R.string.tab_home, C8207R.drawable.tab_discovery);
            FragmentTabHost fragmentTabHost2 = this.f60761a;
            fragmentTabHost2.m106973a(fragmentTabHost2.newTabSpec(f60734S).setIndicator(this.f60763c), HomeHubFragment.class, null);
            TabButton tabButton = this.f60763c.getTabButton();
            this.f60767g = tabButton;
            m66085s6(tabButton, f60734S, 0);
        }
        this.f60762b = m66066T5(C8207R.string.tab_message, C8207R.drawable.tab_message);
        FragmentTabHost fragmentTabHost3 = this.f60761a;
        fragmentTabHost3.m106973a(fragmentTabHost3.newTabSpec(f60736U).setIndicator(this.f60762b), ConversationParentFragment.class, null);
        TabButton tabButton2 = this.f60762b.getTabButton();
        this.f60766f = tabButton2;
        m66085s6(tabButton2, f60736U, 4);
        if (C39327a.f143003I) {
            Bundle bundle = new Bundle();
            bundle.putString("title", getString(C8207R.string.tab_note));
            this.f60764d = m66066T5(C8207R.string.tab_note, C8207R.drawable.tab_note);
            FragmentTabHost fragmentTabHost4 = this.f60761a;
            fragmentTabHost4.m106973a(fragmentTabHost4.newTabSpec(f60739W).setIndicator(this.f60764d), NoteParentFragment.class, bundle);
            TabButton tabButton3 = this.f60764d.getTabButton();
            this.f60768h = tabButton3;
            m66085s6(tabButton3, f60739W, 1);
        }
        this.f60765e = m66068U5(getString(C8207R.string.tab_my), C8207R.drawable.tab_my);
        FragmentTabHost fragmentTabHost5 = this.f60761a;
        fragmentTabHost5.m106973a(fragmentTabHost5.newTabSpec(f60741X).setIndicator(this.f60765e), MineParentFragment.class, null);
        TabButton tabButton4 = this.f60765e.getTabButton();
        this.f60769i = tabButton4;
        m66085s6(tabButton4, f60741X, 2);
        this.f60762b.setOnDragViewListener(new C17053u());
        this.f60777q.post(new RunnableC17054v());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        NBSGestureInstrument.dispatchTouchEvent(ev2);
        InterfaceC17033a0 interfaceC17033a0 = this.f60754H;
        if (interfaceC17033a0 != null) {
            interfaceC17033a0.onTouch(ev2);
        }
        return super.dispatchTouchEvent(ev2);
    }

    /* renamed from: g6 */
    public final boolean m66077g6(ViewGroup parent, View child) {
        for (int childCount = parent.getChildCount() - 1; childCount >= 0; childCount--) {
            if (child.equals(parent.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.chaoxing.mobile.main.C16969g.a
    /* renamed from: m5 */
    public void mo65780m5() {
        m66052F6();
    }

    /* renamed from: m6 */
    public final void m66080m6() {
        this.f60777q.post(new RunnableC17051s(C17373o.m67576n(this)));
        this.f60774n.m34269B(true);
        ConversationFolderManager.m32731F(this).m32756Q();
        this.f60777q.postDelayed(new RunnableC17052t(), 10L);
        C10010d0.f33492a.clear();
        C8692b2.m32942s(this).m32965z();
    }

    /* renamed from: n6 */
    public final void m66081n6() {
        C32844p.m133661r(this);
        C32844p.m133651h().observe(this, new Observer() { // from class: com.chaoxing.mobile.main.ui.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MainTabActivity.m66021U4(this.f61108a, (Long) obj);
            }
        });
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnDone) {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(this.f60761a.getCurrentTabTag());
            if (fragmentFindFragmentByTag != null && (fragmentFindFragmentByTag instanceof SubscriptionParentFragment)) {
                ((SubscriptionParentFragment) fragmentFindFragmentByTag).m66294F9(false);
            }
        } else if (v11.getId() == C8207R.id.rlFlagRoom || v11.getId() == C8207R.id.rlNewVersion || v11.getId() == C8207R.id.mainCoverView) {
            m66072Y5();
        } else if (v11.getId() == C8207R.id.firstComeCourseView) {
            m66071X5();
        } else if (v11.getId() == C8207R.id.newNoteCoverView) {
            m66073Z5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onClickBottomMenu(C39575c event) {
        if (!C26117w.m106867s(event.m160548a())) {
            setCurTab(event.m160548a());
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NonNull Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int iM87793j = C22002o.m87784a().m87793j(this);
        int i11 = newConfig.uiMode & 48;
        if (C22002o.m87784a().m87787c(this) && i11 != iM87793j) {
            AppCompatDelegate.setDefaultNightMode(-1);
            C22002o.m87784a();
            C22002o.m87785g();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws IOException, NumberFormatException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        this.f60747A = getResources().getColor(C8096R.color.cl_lightStatusBarColor);
        super.onCreate(savedInstanceState);
        f60740W0 = true;
        setContentView(C8207R.layout.activity_main_tab);
        C22673b.m90869h(this);
        C8121c.m31110c(this).m31129n(false);
        init();
        m66029e6();
        m66076d6(true);
        m66027c6();
        initData();
        m66053G5();
        m66089w5();
        m66058J5();
        C30496d.m123640d().m123641a(C30496d.m123640d().m123642b(3), this.f60759M);
        m66097z6();
        m66082p6(getIntent());
        m66081n6();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C0094d.m406i().m423s();
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        if (!this.f60750D) {
            this.f60750D = true;
        }
        m66062L6();
        String stringExtra = getIntent().getStringExtra("tabTag");
        getIntent().removeExtra("tabTag");
        if (!C26117w.m106867s(stringExtra)) {
            setCurTab(stringExtra);
        }
        m66064O5();
        C5949b.m20255a(this);
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSelectBottomMenu(C39574b event) {
        m66088v6(event.m160547a());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003d  */
    /* renamed from: q6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m66083q6(final String tabId) {
        int i11;
        try {
            if (!C33960f.m137127c(tabId)) {
                switch (tabId.hashCode()) {
                    case -1553967596:
                        if (tabId.equals(f60734S)) {
                            i11 = 0;
                            break;
                        } else {
                            i11 = -1;
                            break;
                        }
                    case -1553824376:
                        if (tabId.equals(f60741X)) {
                            i11 = 3;
                            break;
                        }
                        break;
                    case -1553788633:
                        if (tabId.equals(f60739W)) {
                            i11 = 2;
                            break;
                        }
                        break;
                    case 1066145458:
                        if (tabId.equals(f60736U)) {
                            i11 = 1;
                            break;
                        }
                        break;
                    default:
                        i11 = -1;
                        break;
                }
                if (i11 >= 0) {
                    EventBus.getDefault().post(new C39577e(i11));
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setCurTab(String tag) {
        if (!C26117w.m106867s(tag) && tag.equals(this.f60761a.getCurrentTabTag())) {
            ActivityResultCaller activityResultCallerM106979g = this.f60761a.m106979g(tag);
            if (activityResultCallerM106979g instanceof FragmentTabHost.InterfaceC26127c) {
                this.f60777q.post(new RunnableC17035c((FragmentTabHost.InterfaceC26127c) activityResultCallerM106979g));
            }
        }
        this.f60761a.setCurrentTabByTag(tag);
    }

    @Subscribe
    public void setHomepage(C38151a message) {
        if (!isFinishing()) {
            this.f60761a.setCurrentTab(0);
            int i11 = message.f140941a;
            if (i11 == 0) {
                m66045A6(1);
            } else if (i11 == 1) {
                m66046B6(1);
            }
        }
    }

    /* renamed from: t6 */
    public final void m66086t6(String tag) {
        try {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag(tag);
            if (fragmentFindFragmentByTag != null) {
                getSupportFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: w5 */
    public final void m66089w5() {
        if (!PrivacyPolicyHelper.m31548e(this) && AccountManager.m97946E().m98012c0()) {
            return;
        }
        PushAgent.getInstance(this).onAppStart();
    }

    /* renamed from: z5 */
    public final void m66096z5() {
        String strM31642d = C8252c.m31639b().m31642d(this);
        PackageManager packageManager = getPackageManager();
        if (!Objects.equals(this.f60760N, strM31642d)) {
            for (String str : C8252c.m31639b().m31643e().keySet()) {
                if (Objects.equals(this.f60760N, str)) {
                    packageManager.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a(this.f60760N)), 1, 1);
                    C8252c.m31639b().m31644f(this, this.f60760N);
                } else {
                    packageManager.setComponentEnabledSetting(new ComponentName(this, C8252c.m31639b().m31640a(str)), 2, 1);
                }
            }
        }
    }

    /* renamed from: z6 */
    public final void m66097z6() {
        if (!AccountManager.m97946E().m98012c0()) {
            Account accountM97969F = AccountManager.m97946E().m97969F();
            AiAccount aiAccount = new AiAccount();
            aiAccount.setUid(accountM97969F.getPuid());
            aiAccount.setFid(accountM97969F.getFid());
            aiAccount.setIndustry(accountM97969F.getIndustry());
            aiAccount.setAvatar(accountM97969F.getPic());
            aiAccount.setCopyRight(accountM97969F.getCopyRight());
            C2897h.m4022a().m4024c(aiAccount);
            C5949b.m20255a(this);
        }
    }

    @Override // com.chaoxing.mobile.util.DraggableFlagView.InterfaceC22754c
    /* renamed from: M3 */
    public void mo66063M3(DraggableFlagView view) {
    }

    @Override // com.chaoxing.mobile.main.C16970h.a
    /* renamed from: O1 */
    public void mo36092O1() {
    }
}
