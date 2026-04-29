package com.chaoxing.mobile.live;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.manager.C8695c;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.C10256w;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.live.C16612c;
import com.chaoxing.mobile.live.C16617d;
import com.chaoxing.mobile.live.LiveChatBaseHeader;
import com.chaoxing.mobile.live.LiveChatView;
import com.chaoxing.mobile.main.p235ui.C17116d;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.refresh.PullToRefreshBase;
import com.fanzhou.refresh.PullToRefreshListView;
import com.fanzhou.util.C26117w;
import com.google.gson.Gson;
import com.ndk.cxim.CXIMDefines;
import com.ndk.cxim.CXIMException;
import com.ndk.cxim.CXIMMessage;
import com.ndk.cxim.messageBody.CXIMCmdMessageBody;
import com.ndk.cxim.messageBody.CXIMMessageBody;
import com.ndk.cxim.messageBody.CXIMTextMessageBody;
import com.ndk.cxim.room.CXIMChatRoom;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p540e9.C32778a;
import p603gj.InterfaceC33361a;
import p629hj.C33638a;
import p629hj.C33639b;
import p629hj.C33641d;
import p629hj.C33642e;
import p629hj.C33644g;
import p629hj.C33647j;
import p629hj.C33648k;
import p629hj.C33649l;
import p629hj.C33650m;
import p629hj.C33651n;
import p753lz.InterfaceC37575a;
import p774n2.C37850f;
import wf.C41199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class LiveCXIMFragment extends BaseFragment implements InterfaceC37575a, C16617d.c {

    /* renamed from: C0 */
    public static final int f58591C0 = 52340;

    /* renamed from: P0 */
    public static final int f58592P0 = 52341;

    /* renamed from: V0 */
    public static final int f58593V0 = 52342;

    /* renamed from: W0 */
    public static final int f58594W0 = 52343;

    /* renamed from: X0 */
    public static final int f58595X0 = 52344;

    /* renamed from: Y0 */
    public static final int f58596Y0 = 52345;

    /* renamed from: Z0 */
    public static final int f58597Z0 = 52352;

    /* renamed from: a1 */
    public static final int f58598a1 = 52353;

    /* renamed from: b0 */
    public static final int f58599b0 = 52337;

    /* renamed from: b1 */
    public static final int f58600b1 = 20;

    /* renamed from: c0 */
    public static final int f58601c0 = 52339;

    /* renamed from: c1 */
    public static final int f58602c1 = -1;

    /* renamed from: d1 */
    public static final long f58603d1 = 300000;

    /* renamed from: e1 */
    public static final int f58604e1 = 1;

    /* renamed from: f1 */
    public static final int f58605f1 = 2;

    /* renamed from: g1 */
    public static final int f58606g1 = 3;

    /* renamed from: C */
    public boolean f58609C;

    /* renamed from: J */
    public InterfaceC16424j0 f58616J;

    /* renamed from: O */
    public final C16420h0 f58621O;

    /* renamed from: P */
    public final C16426k0 f58622P;

    /* renamed from: U */
    public final RunnableC16428l0 f58627U;

    /* renamed from: W */
    public final C16422i0 f58629W;

    /* renamed from: X */
    public final C16432n0 f58630X;

    /* renamed from: Y */
    public RunnableC16430m0 f58631Y;

    /* renamed from: Z */
    public CXIMMessage f58632Z;

    /* renamed from: a0 */
    public LiveChatMessage f58633a0;

    /* renamed from: e */
    public volatile Context f58634e;

    /* renamed from: g */
    public View f58636g;

    /* renamed from: h */
    public PullToRefreshListView f58637h;

    /* renamed from: i */
    public ListView f58638i;

    /* renamed from: j */
    public LiveChatView f58639j;

    /* renamed from: k */
    public LinearLayout f58640k;

    /* renamed from: l */
    public TextView f58641l;

    /* renamed from: m */
    public LinearLayout f58642m;

    /* renamed from: n */
    public TextView f58643n;

    /* renamed from: o */
    public LinearLayout f58644o;

    /* renamed from: p */
    public TextView f58645p;

    /* renamed from: q */
    public LinearLayout f58646q;

    /* renamed from: r */
    public TextView f58647r;

    /* renamed from: s */
    public CXIMChatRoom f58648s;

    /* renamed from: u */
    public C16667n f58650u;

    /* renamed from: v */
    public volatile LiveParams f58651v;

    /* renamed from: w */
    public int f58652w;

    /* renamed from: x */
    public boolean f58653x;

    /* renamed from: y */
    public boolean f58654y;

    /* renamed from: z */
    public C16418g0 f58655z;

    /* renamed from: f */
    public final Object f58635f = new Object();

    /* renamed from: t */
    public final List<LiveChatMessage> f58649t = new ArrayList();

    /* renamed from: A */
    public String f58607A = "0";

    /* renamed from: B */
    public boolean f58608B = true;

    /* renamed from: D */
    public final AtomicBoolean f58610D = new AtomicBoolean();

    /* renamed from: E */
    public final AtomicInteger f58611E = new AtomicInteger();

    /* renamed from: F */
    public boolean f58612F = false;

    /* renamed from: G */
    public long f58613G = 0;

    /* renamed from: H */
    public final Handler f58614H = new Handler();

    /* renamed from: I */
    public final C16617d f58615I = new C16617d();

    /* renamed from: K */
    public final AtomicBoolean f58617K = new AtomicBoolean();

    /* renamed from: L */
    public final AtomicBoolean f58618L = new AtomicBoolean();

    /* renamed from: M */
    public boolean f58619M = false;

    /* renamed from: N */
    public boolean f58620N = true;

    /* renamed from: Q */
    public final AtomicBoolean f58623Q = new AtomicBoolean();

    /* renamed from: R */
    public String f58624R = "";

    /* renamed from: S */
    public AtomicInteger f58625S = new AtomicInteger(0);

    /* renamed from: T */
    public final Handler f58626T = new Handler();

    /* renamed from: V */
    public CharSequence f58628V = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ChatHeaderAction {
        DEFAULT,
        EDIT,
        EMOJI,
        KEYBOARD
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$a */
    public class RunnableC16405a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16405a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().mo22907e(C16669n1.f59435a, "正在连接聊天室...");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$a0 */
    public class C16406a0 implements AdapterView.OnItemLongClickListener {
        public C16406a0() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i11, long l11) {
            LiveCXIMFragment.this.m63525Ya(view, (LiveChatMessage) adapterView.getItemAtPosition(i11));
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$b */
    public class RunnableC16407b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16407b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.tip_join_chat_room_error).m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$b0 */
    public class C16408b0 implements AbsListView.OnScrollListener {
        public C16408b0() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView view, int scrollState) {
            if (scrollState == 0) {
                LiveCXIMFragment liveCXIMFragment = LiveCXIMFragment.this;
                liveCXIMFragment.f58620N = liveCXIMFragment.m63517Ra();
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$c */
    public class RunnableC16409c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16409c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63459Va();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$c0 */
    public class C16410c0 extends LiveChatBaseHeader.C16446b {
        public C16410c0() {
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: b */
        public void mo63563b() {
            LiveCXIMFragment.this.f58639j.m63700U().m63617q();
            LiveCXIMFragment.this.m63539mb();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: c */
        public void mo63564c() {
            String str = LiveCXIMFragment.this.f58651v.getStreamName() + "_" + LiveCXIMFragment.this.f58651v.getVdoid();
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(C13449m.m51865z(new Gson().m107913D(LiveCXIMFragment.this.f58651v), LiveCXIMFragment.this.f58651v.getLiveTitle()));
            C18599q.m73234w(LiveCXIMFragment.this.f58634e, LiveCXIMFragment.this, 11, str, arrayList, false, true, true, false, true, null, false, 0);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: d */
        public void mo63565d() {
            LiveCXIMFragment.this.m63553ub(ChatHeaderAction.KEYBOARD);
            LiveCXIMFragment.this.f58619M = false;
            LiveCXIMFragment.this.f58639j.m63699T();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: e */
        public void mo63566e(CharSequence msg) {
            LiveCXIMFragment.this.m63533gb(msg);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: f */
        public void mo63567f() {
            LiveCXIMFragment.this.m63553ub(ChatHeaderAction.EMOJI);
            LiveCXIMFragment.this.f58619M = true;
            LiveCXIMFragment.this.f58639j.m63698S();
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: h */
        public void mo63569h() {
            LiveCXIMFragment.this.f58617K.set(!LiveCXIMFragment.this.f58617K.get());
            LiveCXIMFragment.this.getLoaderManager().destroyLoader(LiveCXIMFragment.f58597Z0);
            LiveCXIMFragment.this.getLoaderManager().initLoader(LiveCXIMFragment.f58597Z0, null, LiveCXIMFragment.this.f58621O);
        }

        @Override // com.chaoxing.mobile.live.LiveChatBaseHeader.C16446b, com.chaoxing.mobile.live.LiveChatBaseHeader.InterfaceC16445a
        /* renamed from: g */
        public void mo63568g(CharSequence cs2) {
            super.mo63568g(cs2);
            LiveCXIMFragment.this.m63553ub(ChatHeaderAction.EDIT);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$d */
    public class RunnableC16411d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16411d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!LiveCXIMFragment.this.f58653x) {
                LiveCXIMFragment.this.f58639j.m63700U().m63602b().m64760i(true).m64761j(true).m64762k(true).m64758g().m64759h(C8207R.drawable.bg_live_chat_input);
                EventBus.getDefault().post(new C33642e());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$d0 */
    public class C16412d0 implements C8162a.d {
        public C16412d0() {
        }

        @Override // com.chaoxing.library.helper.C8162a.d
        /* renamed from: Y0 */
        public boolean mo31060Y0(Activity activity, boolean isKeyboardVisibile, int i11) {
            if (isKeyboardVisibile || LiveCXIMFragment.this.f58619M) {
                return false;
            }
            LiveCXIMFragment.this.m63553ub(ChatHeaderAction.DEFAULT);
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$e */
    public class RunnableC16413e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$chatRoomDesc;

        public RunnableC16413e(final String val$chatRoomDesc) {
            this.val$chatRoomDesc = val$chatRoomDesc;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                JSONObject jSONObject = new JSONObject(this.val$chatRoomDesc);
                if (jSONObject.has(NotificationCompat.GROUP_KEY_SILENT) && jSONObject.optInt(NotificationCompat.GROUP_KEY_SILENT) == 1) {
                    LiveCXIMFragment.this.f58617K.set(true);
                } else {
                    LiveCXIMFragment.this.f58617K.set(false);
                }
                if (!LiveCXIMFragment.this.f58653x) {
                    LiveCXIMFragment.this.f58639j.m63700U().m63602b().m64760i(true).m64761j(true).m64762k(true).m64758g().m64759h(C8207R.drawable.bg_live_chat_input);
                    EventBus.getDefault().post(new C33642e());
                }
                LiveCXIMFragment.this.m63559xb();
                if (!LiveCXIMFragment.this.f58617K.get()) {
                    if (jSONObject.has("verifiable") && jSONObject.optInt("verifiable") == 1) {
                        LiveCXIMFragment.this.m63561yb(true);
                    } else if (jSONObject.has("verifiable") && jSONObject.optInt("verifiable") == 0) {
                        LiveCXIMFragment.this.m63561yb(false);
                    }
                }
            } catch (JSONException e11) {
                C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.get_chat_forbidden_info_error).m23623s();
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$e0 */
    public class RunnableC16414e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16414e0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63526Za();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$f */
    public class RunnableC16415f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16415f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.tip_connect_chat_error).m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$f0 */
    public class RunnableC16416f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ArrayList val$cximMessages;

        public RunnableC16416f0(final ArrayList val$cximMessages) {
            this.val$cximMessages = val$cximMessages;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63543pa(this.val$cximMessages);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$g */
    public class RunnableC16417g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16417g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment liveCXIMFragment = LiveCXIMFragment.this;
            liveCXIMFragment.m63537kb(liveCXIMFragment.f58628V);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$g0 */
    public class C16418g0 extends BroadcastReceiver {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$g0$a */
        public class a implements C16612c.c {
            public a() {
            }

            @Override // com.chaoxing.mobile.live.C16612c.c
            /* renamed from: a */
            public void mo63570a() {
                LiveCXIMFragment.this.m63519Ta();
            }
        }

        public C16418g0() {
        }

        public /* synthetic */ C16418g0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("success".equals(intent.getAction())) {
                C16612c.m64597d(context, new a());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$h */
    public class RunnableC16419h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16419h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.f58624R = "";
            LiveCXIMFragment.this.f58625S.set(0);
            LiveCXIMFragment.this.f58617K.set(!LiveCXIMFragment.this.f58617K.get());
            C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.tip_connect_chat_error).m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$h0 */
    public class C16420h0 implements LoaderManager.LoaderCallbacks<Result> {
        public C16420h0() {
        }

        public /* synthetic */ C16420h0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            LiveCXIMFragment.this.getLoaderManager().destroyLoader(loader.getId());
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(LiveCXIMFragment.this.f58634e, args);
            dataLoader.setOnLoadingListener(LiveCXIMFragment.this.f58622P);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$i */
    public class RunnableC16421i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$isSuccess;

        public RunnableC16421i(final boolean val$isSuccess) {
            this.val$isSuccess = val$isSuccess;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!this.val$isSuccess) {
                LiveCXIMFragment.this.f58624R = "";
                LiveCXIMFragment.this.f58625S.set(0);
                LiveCXIMFragment.this.f58617K.set(!LiveCXIMFragment.this.f58617K.get());
                C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.chat_forbidden_error).m23623s();
            } else {
                LiveCXIMFragment.this.m63540nb();
            }
            EventBus.getDefault().post(new C33644g(LiveCXIMFragment.this.f58617K.get()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$i0 */
    public class C16422i0 implements DataLoader.OnCompleteListener {
        public C16422i0() {
        }

        public /* synthetic */ C16422i0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            if (!C26117w.m106865q(result.getRawData())) {
                LiveCXIMFragment.this.m63523Xa(result);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$j */
    public class RunnableC16423j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$delMsgId;
        final /* synthetic */ boolean val$isSuccess;

        public RunnableC16423j(final boolean val$isSuccess, final String val$delMsgId) {
            this.val$isSuccess = val$isSuccess;
            this.val$delMsgId = val$delMsgId;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$isSuccess) {
                LiveCXIMFragment.this.m63492ta();
                LiveCXIMFragment.this.m63536jb(this.val$delMsgId);
            } else {
                C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.chat_delete_error).m23623s();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$j0 */
    public interface InterfaceC16424j0 {
        String getDanMuTime();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$k */
    public class RunnableC16425k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16425k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63528ab();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$k0 */
    public class C16426k0 implements DataLoader.OnLoadingListener {
        public C16426k0() {
        }

        public /* synthetic */ C16426k0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnLoadingListener
        public void onLoadingInBackground(DataLoader loader, Result result) {
            int id2 = loader.getId();
            if (id2 != 52345) {
                switch (id2) {
                    case LiveCXIMFragment.f58591C0 /* 52340 */:
                        LiveCXIMFragment.this.m63505Ga();
                        break;
                    case LiveCXIMFragment.f58592P0 /* 52341 */:
                        LiveCXIMFragment.this.m63503Ea();
                        break;
                    case LiveCXIMFragment.f58593V0 /* 52342 */:
                        LiveCXIMFragment.this.m63510Ka();
                        break;
                    case LiveCXIMFragment.f58594W0 /* 52343 */:
                        LiveCXIMFragment.this.m63504Fa();
                        break;
                    default:
                        switch (id2) {
                            case LiveCXIMFragment.f58597Z0 /* 52352 */:
                                LiveCXIMFragment.this.m63499Aa();
                                break;
                            case LiveCXIMFragment.f58598a1 /* 52353 */:
                                LiveCXIMFragment.this.m63502Da();
                                break;
                        }
                }
                return;
            }
            LiveCXIMFragment.this.m63508Ja();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$l */
    public class C16427l implements C16612c.c {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$l$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LiveCXIMFragment.this.m63519Ta();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16427l() {
        }

        @Override // com.chaoxing.mobile.live.C16612c.c
        /* renamed from: a */
        public void mo63570a() {
            if (!LiveCXIMFragment.this.isAdded() || LiveCXIMFragment.this.isDetached()) {
                return;
            }
            LiveCXIMFragment.this.m22178i9().postDelayed(new a(), 300L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$l0 */
    public final class RunnableC16428l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC16428l0() {
        }

        public /* synthetic */ RunnableC16428l0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63529bb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$m */
    public class RunnableC16429m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16429m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.f58637h.mo105658j();
            if (LiveCXIMFragment.this.f58610D.get()) {
                LiveCXIMFragment.this.f58637h.getLoadingLayoutProxy().setRefreshingLabel("没有更多了");
                LiveCXIMFragment.this.f58637h.getLoadingLayoutProxy().setPullLabel("没有更多了");
                LiveCXIMFragment.this.f58637h.getLoadingLayoutProxy().setReleaseLabel("没有更多了");
            }
            LiveCXIMFragment.this.f58608B = false;
            if (LiveCXIMFragment.this.f58609C) {
                LiveCXIMFragment.this.f58638i.setSelection(LiveCXIMFragment.this.f58638i.getBottom());
                LiveCXIMFragment.this.f58609C = false;
            } else {
                LiveCXIMFragment.this.f58638i.setSelectionFromTop(LiveCXIMFragment.this.f58611E.get() + LiveCXIMFragment.this.f58638i.getHeaderViewsCount(), (int) C6514d.m23592a(LiveCXIMFragment.this.f58634e, new Random().nextInt(5) + 20));
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$m0 */
    public class RunnableC16430m0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        private RunnableC16430m0() {
        }

        public /* synthetic */ RunnableC16430m0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63528ab();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$n */
    public class RunnableC16431n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16431n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (LiveCXIMFragment.this.f58638i != null) {
                LiveCXIMFragment.this.f58638i.setSelection(LiveCXIMFragment.this.f58638i.getBottom());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$n0 */
    public class C16432n0 implements LoaderManager.LoaderCallbacks<Result> {
        public C16432n0() {
        }

        public /* synthetic */ C16432n0(LiveCXIMFragment liveCXIMFragment, RunnableC16425k runnableC16425k) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) throws NumberFormatException {
            LiveCXIMFragment.this.getLoaderManager().destroyLoader(loader.getId());
            LiveCXIMFragment.this.m63442Ia(loader.getId(), data);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(LiveCXIMFragment.this.f58634e, args);
            dataLoader.setOnCompleteListener(LiveCXIMFragment.this.f58629W);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$o */
    public class C16433o implements C24197p.h {

        /* renamed from: a */
        public final /* synthetic */ CXIMMessage f58667a;

        /* renamed from: b */
        public final /* synthetic */ CXIMMessageBody f58668b;

        /* renamed from: c */
        public final /* synthetic */ long f58669c;

        public C16433o(final CXIMMessage val$cximMessage, final CXIMMessageBody val$body, final long val$barrageDelay) {
            this.f58667a = val$cximMessage;
            this.f58668b = val$body;
            this.f58669c = val$barrageDelay;
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: a */
        public void mo40633a() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.f58667a.getSendUid()).append((CharSequence) "：").append((CharSequence) SmileUtils.getSmiledText(LiveCXIMFragment.this.f58634e, ((CXIMTextMessageBody) this.f58668b).getTextContent()));
            EventBus.getDefault().post(new C33638a(spannableStringBuilder, this.f58667a.getSendUid(), this.f58667a.getMessageId(), this.f58669c));
        }

        @Override // com.chaoxing.study.contacts.manager.C24197p.h
        /* renamed from: b */
        public void mo40634b(final ContactPersonInfo personInfo) {
            String name = personInfo.getName();
            if (C26117w.m106865q(name)) {
                name = this.f58667a.getSendUid();
            }
            Spannable smiledText = SmileUtils.getSmiledText(LiveCXIMFragment.this.f58634e, ((CXIMTextMessageBody) this.f58668b).getTextContent());
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(name);
            Spannable spannableNewSpannable2 = Spannable.Factory.getInstance().newSpannable("：");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) spannableNewSpannable2).append((CharSequence) smiledText);
            EventBus.getDefault().post(new C33638a(spannableStringBuilder, this.f58667a.getSendUid(), this.f58667a.getMessageId(), this.f58669c));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$p */
    public class C16434p implements Observer<C32518b<String>> {
        public C16434p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> stringApiResponse) {
            if (stringApiResponse != null && stringApiResponse.m132376g()) {
                String str = stringApiResponse.f125855c;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                try {
                    int iOptInt = new JSONObject(Objects.toString(str, "")).optInt("data");
                    CXIMMessage cXIMMessage = new CXIMMessage();
                    cXIMMessage.setMessageType(CXIMDefines.CXMessagetype.MT_Chat);
                    cXIMMessage.setAttribute("isCheckWatchCount", true);
                    cXIMMessage.setAttribute(C41199a.f149530c, AccountManager.m97946E().m97969F().getName());
                    cXIMMessage.setAttribute("puid", AccountManager.m97946E().m97969F().getPuid());
                    CXIMTextMessageBody cXIMTextMessageBody = new CXIMTextMessageBody();
                    cXIMTextMessageBody.setTextContent(LiveCXIMFragment.this.getResources().getString(C8207R.string.live_watch_count, Integer.valueOf(iOptInt)));
                    cXIMMessage.addBody(cXIMTextMessageBody);
                    LiveCXIMFragment.this.m63548ra(cXIMMessage);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$q */
    public class RunnableC16435q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16435q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C6518a.m23605j(LiveCXIMFragment.this.f58634e, C8207R.string.chat_forbidden_error).m23623s();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$r */
    public class RunnableC16436r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16436r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63559xb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$s */
    public class RunnableC16437s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC16437s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63559xb();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$t */
    public class RunnableC16438t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$verifiable;

        public RunnableC16438t(final boolean val$verifiable) {
            this.val$verifiable = val$verifiable;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveCXIMFragment.this.m63561yb(this.val$verifiable);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$u */
    public class RunnableC16439u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public RunnableC16439u(final String val$id) {
            this.val$id = val$id;
        }

        @Override // java.lang.Runnable
        public void run() {
            LiveChatMessage liveChatMessage;
            NBSRunnableInstrumentation.preRunMethod(this);
            Iterator it = LiveCXIMFragment.this.f58649t.iterator();
            while (true) {
                if (it.hasNext()) {
                    liveChatMessage = (LiveChatMessage) it.next();
                    if (liveChatMessage.getCximMessage().getMessageId().equals(this.val$id)) {
                        break;
                    }
                } else {
                    liveChatMessage = null;
                    break;
                }
            }
            if (liveChatMessage != null) {
                LiveCXIMFragment.this.f58649t.remove(liveChatMessage);
                LiveCXIMFragment.this.f58650u.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$v */
    public class C16440v implements PullToRefreshBase.InterfaceC25857g<ListView> {
        public C16440v() {
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25857g
        /* renamed from: a */
        public void mo63574a(PullToRefreshBase<ListView> refreshView) {
            if (LiveCXIMFragment.this.f58608B) {
                return;
            }
            LiveCXIMFragment.this.f58608B = true;
            LiveCXIMFragment.this.m63459Va();
        }

        @Override // com.fanzhou.refresh.PullToRefreshBase.InterfaceC25857g
        /* renamed from: b */
        public void mo63575b(PullToRefreshBase<ListView> refreshView) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$w */
    public class ViewOnClickListenerC16441w implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f58673a;

        /* renamed from: b */
        public final /* synthetic */ View f58674b;

        public ViewOnClickListenerC16441w(final PopupWindow val$pw, final View val$anchor) {
            this.f58673a = val$pw;
            this.f58674b = val$anchor;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f58673a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f58673a.dismiss();
            }
            View view = this.f58674b;
            if (view instanceof RelativeLayout) {
                View viewFindViewById = view.findViewById(C8207R.id.content);
                if (viewFindViewById instanceof TextView) {
                    LiveCXIMFragment.this.m63550sa(((TextView) viewFindViewById).getText());
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$x */
    public class ViewOnClickListenerC16442x implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f58676a;

        /* renamed from: b */
        public final /* synthetic */ LiveChatMessage f58677b;

        public ViewOnClickListenerC16442x(final PopupWindow val$pw, final LiveChatMessage val$liveChatMessage) {
            this.f58676a = val$pw;
            this.f58677b = val$liveChatMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f58676a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f58676a.dismiss();
            }
            synchronized (LiveCXIMFragment.this.f58635f) {
                try {
                    LiveCXIMFragment.this.f58633a0 = this.f58677b;
                } catch (Throwable th2) {
                    NBSActionInstrumentation.onClickEventExit();
                    throw th2;
                }
            }
            LiveCXIMFragment.this.getLoaderManager().destroyLoader(LiveCXIMFragment.f58598a1);
            LiveCXIMFragment.this.getLoaderManager().initLoader(LiveCXIMFragment.f58598a1, null, LiveCXIMFragment.this.f58621O);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$y */
    public class ViewOnClickListenerC16443y implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ PopupWindow f58679a;

        /* renamed from: b */
        public final /* synthetic */ CXIMMessage f58680b;

        public ViewOnClickListenerC16443y(final PopupWindow val$pw, final CXIMMessage val$cximMessage) {
            this.f58679a = val$pw;
            this.f58680b = val$cximMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            PopupWindow popupWindow = this.f58679a;
            if (popupWindow != null && popupWindow.isShowing()) {
                this.f58679a.dismiss();
            }
            LiveCXIMFragment.this.m63531eb(this.f58680b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.live.LiveCXIMFragment$z */
    public class ViewOnTouchListenerC16444z implements View.OnTouchListener {
        public ViewOnTouchListenerC16444z() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                LiveCXIMFragment.this.m63532fb();
                return false;
            }
            return false;
        }
    }

    /* renamed from: fb */
    public final void m63532fb() {
        this.f58619M = false;
        m63553ub(ChatHeaderAction.DEFAULT);
        this.f58639j.m63682E0();
    }

    /* renamed from: za */
    public final JSONObject m63562za(CXIMMessage msg) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("sendUid", msg.getSendUid());
                jSONObject2.put("messageId", msg.getMessageId());
                CXIMMessageBody[] messageBodys = msg.getMessageBodys();
                if (messageBodys == null) {
                    jSONObject2.put("message", "");
                    return jSONObject2;
                }
                CXIMMessageBody cXIMMessageBody = messageBodys[0];
                if (cXIMMessageBody instanceof CXIMTextMessageBody) {
                    jSONObject2.put("message", ((CXIMTextMessageBody) cXIMMessageBody).getTextContent());
                    return jSONObject2;
                }
                jSONObject2.put("message", "");
                return jSONObject2;
            } catch (Exception e11) {
                e = e11;
                jSONObject = jSONObject2;
                e.printStackTrace();
                return jSONObject;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: Pa */
    private void m63450Pa() {
        this.f58638i.setOnTouchListener(new ViewOnTouchListenerC16444z());
        this.f58638i.setOnItemLongClickListener(new C16406a0());
        this.f58638i.setOnScrollListener(new C16408b0());
        this.f58615I.m64604e(this);
        this.f58639j.setOnLiveChatHeaderListener(new C16410c0());
        C8162a.m31304d(getActivity(), new C16412d0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Va */
    public void m63459Va() {
        if (this.f58607A == null) {
            m63526Za();
        } else {
            getLoaderManager().destroyLoader(f58591C0);
            getLoaderManager().initLoader(f58591C0, null, this.f58621O);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ta */
    public void m63492ta() {
        synchronized (this.f58635f) {
            this.f58649t.remove(this.f58633a0);
        }
        this.f58650u.notifyDataSetChanged();
    }

    /* renamed from: Aa */
    public final void m63499Aa() {
        if (!C8695c.m32979h(this.f58634e).m32987j()) {
            m22178i9().post(new RunnableC16419h());
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{\"silent\":");
        sb2.append(this.f58617K.get() ? "1" : "0");
        sb2.append(C37850f.f139769d);
        String string = sb2.toString();
        synchronized (this.f58635f) {
            try {
                CXIMChatRoom cXIMChatRoom = this.f58648s;
                if (cXIMChatRoom != null) {
                    m22178i9().post(new RunnableC16421i(cXIMChatRoom.SetChatRoomDesc(string)));
                    return;
                }
                this.f58624R = "";
                this.f58625S.set(0);
                this.f58617K.set(!r0.get());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Ba */
    public final void m63500Ba(String action, String value) {
        if (NotificationCompat.GROUP_KEY_SILENT.equals(action) && "1".equals(value)) {
            m63513Ma(true);
        } else if (NotificationCompat.GROUP_KEY_SILENT.equals(action) && "0".equals(value)) {
            m63513Ma(false);
        }
        if (!this.f58617K.get()) {
            if ("verifiable".equals(action) && "1".equals(value)) {
                this.f58618L.set(true);
                m63514Na(true);
            } else if ("verifiable".equals(action) && "0".equals(value)) {
                this.f58618L.set(false);
                m63514Na(false);
            }
        }
        if ("delMsg".equals(action)) {
            m63501Ca(value);
        }
    }

    /* renamed from: Da */
    public final void m63502Da() {
        synchronized (this.f58635f) {
            try {
                if (this.f58648s == null) {
                    return;
                }
                String messageId = this.f58633a0.getCximMessage().getMessageId();
                m22178i9().post(new RunnableC16423j(this.f58648s.deleteMessageById(messageId), messageId));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Ea */
    public final void m63503Ea() {
        if (!C8695c.m32979h(this.f58634e).m32987j()) {
            m22178i9().post(new RunnableC16405a());
            return;
        }
        synchronized (this.f58635f) {
            try {
                CXIMChatRoom cXIMChatRoomJoinChatRoom = C8695c.m32979h(this.f58634e).m32984f().JoinChatRoom(String.valueOf(this.f58651v.getChatRoomId()));
                this.f58648s = cXIMChatRoomJoinChatRoom;
                if (cXIMChatRoomJoinChatRoom == null) {
                    m22178i9().post(new RunnableC16407b());
                } else {
                    if (!this.f58623Q.get()) {
                        this.f58623Q.set(true);
                        m22178i9().post(new RunnableC16409c());
                    }
                    String strGetChatRoomDesc = this.f58648s.GetChatRoomDesc();
                    if (TextUtils.isEmpty(strGetChatRoomDesc)) {
                        m22178i9().post(new RunnableC16411d());
                        return;
                    }
                    m22178i9().post(new RunnableC16413e(strGetChatRoomDesc));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: Fa */
    public final void m63504Fa() {
        if (C8695c.m32979h(this.f58634e).m32987j()) {
            if (C8695c.m32979h(this.f58634e).m32984f().LeaveChatRoom(String.valueOf(this.f58651v.getChatRoomId()))) {
                C6335d.m22919d().mo22909i(C16669n1.f59435a, "=======leaveRoom success");
            } else {
                C6335d.m22919d().mo22909i(C16669n1.f59435a, "=======leaveRoom failure");
            }
        }
    }

    /* renamed from: Ga */
    public final void m63505Ga() {
        ArrayList<CXIMMessage> arrayListLoadNumbersChatroomOfMessages = C8695c.m32979h(this.f58634e).m32984f().LoadNumbersChatroomOfMessages(String.valueOf(this.f58651v.getChatRoomId()), 20, this.f58607A);
        if (arrayListLoadNumbersChatroomOfMessages != null && arrayListLoadNumbersChatroomOfMessages.size() != 0) {
            this.f58611E.set(arrayListLoadNumbersChatroomOfMessages.size());
            m22178i9().post(new RunnableC16416f0(arrayListLoadNumbersChatroomOfMessages));
        } else {
            this.f58607A = null;
            this.f58610D.set(true);
            this.f58611E.set(0);
            m22178i9().post(new RunnableC16414e0());
        }
    }

    /* renamed from: Ja */
    public final void m63508Ja() {
        synchronized (this.f58635f) {
            C8695c.m32979h(this.f58634e).m32983e().sendMessage(this.f58632Z);
        }
    }

    /* renamed from: Ka */
    public final void m63510Ka() {
        if (C8695c.m32979h(this.f58634e).m32987j()) {
            m22178i9().post(new RunnableC16417g());
        } else {
            m22178i9().post(new RunnableC16415f());
        }
    }

    /* renamed from: Ma */
    public final void m63513Ma(boolean isSilent) {
        this.f58617K.set(isSilent);
        m22178i9().post(new RunnableC16437s());
    }

    /* renamed from: Oa */
    public final void m63515Oa() {
        C8695c.m32979h(this.f58634e).m32983e().addDelegate(this);
    }

    /* renamed from: Ra */
    public final boolean m63517Ra() {
        if (this.f58638i.getLastVisiblePosition() == this.f58638i.getCount() - 1) {
            ListView listView = this.f58638i;
            View childAt = listView.getChildAt(listView.getLastVisiblePosition() - this.f58638i.getFirstVisiblePosition());
            if (childAt != null && this.f58638i.getHeight() >= childAt.getBottom()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Ta */
    public final void m63519Ta() {
        if (this.f58651v.getChatRoomId() == Integer.MIN_VALUE) {
            C6518a.m23605j(this.f58634e, C8207R.string.tip_not_support_chat).m23623s();
        } else {
            if (this.f58651v.getChatRoomId() == -1) {
                return;
            }
            getLoaderManager().destroyLoader(f58592P0);
            getLoaderManager().initLoader(f58592P0, null, this.f58621O);
        }
    }

    /* renamed from: Ua */
    public final void m63520Ua() {
        if (this.f58651v.getChatRoomId() == -1) {
            return;
        }
        getLoaderManager().destroyLoader(f58594W0);
        getLoaderManager().initLoader(f58594W0, null, this.f58621O);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004d  */
    /* renamed from: Ya */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m63525Ya(final View anchor, final LiveChatMessage liveChatMessage) {
        TextView textView;
        Button button;
        Button button2;
        Button button3 = null;
        View viewInflate = getLayoutInflater().inflate(C8207R.layout.pw_toolbar_3, (ViewGroup) null);
        PopupWindow popupWindow = new PopupWindow(viewInflate, -2, -2, true);
        popupWindow.setBackgroundDrawable(new ColorDrawable(getResources().getColor(R.color.transparent)));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setFocusable(false);
        CharSequence text = "";
        if (anchor instanceof RelativeLayout) {
            View viewFindViewById = anchor.findViewById(C8207R.id.content);
            if (viewFindViewById instanceof TextView) {
                textView = (TextView) viewFindViewById;
                if (textView.getText() != null) {
                    text = textView.getText();
                }
            } else {
                textView = null;
            }
        }
        CXIMMessage cximMessage = liveChatMessage.getCximMessage();
        if (cximMessage.getMessageType() == CXIMDefines.CXMessagetype.MT_Chat) {
            Button button4 = (Button) viewInflate.findViewById(C8207R.id.btn0);
            View viewFindViewById2 = viewInflate.findViewById(C8207R.id.line0);
            button = (Button) viewInflate.findViewById(C8207R.id.btn1);
            button2 = (Button) viewInflate.findViewById(C8207R.id.btn2);
            View viewFindViewById3 = viewInflate.findViewById(C8207R.id.line1);
            button4.setVisibility(C16605b.m64568e(text.toString()) ? 8 : 0);
            button.setVisibility((C17116d.m66319d().m66322f() == 1 || this.f58653x) ? 0 : 8);
            button2.setVisibility(AccountManager.m97946E().m97969F().getUid().equals(String.valueOf(cximMessage.getSendUid())) ? 8 : 0);
            m63552ua(viewFindViewById2, viewFindViewById3, button4, button, button2);
            viewInflate.setVisibility((button4.getVisibility() == 0 || button.getVisibility() == 0 || button2.getVisibility() == 0) ? 0 : 8);
            button3 = button4;
        } else {
            button = null;
            button2 = null;
        }
        if (button3 != null) {
            button3.setText("复制");
            button3.setOnClickListener(new ViewOnClickListenerC16441w(popupWindow, anchor));
        }
        if (button != null) {
            button.setText("删除");
            button.setOnClickListener(new ViewOnClickListenerC16442x(popupWindow, liveChatMessage));
        }
        if (button2 != null) {
            button2.setText("举报");
            button2.setOnClickListener(new ViewOnClickListenerC16443y(popupWindow, cximMessage));
        }
        viewInflate.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = viewInflate.getMeasuredWidth();
        int measuredHeight = viewInflate.getMeasuredHeight();
        if (textView != null) {
            popupWindow.showAsDropDown(textView, (textView.getWidth() / 2) - (measuredWidth / 2), (int) (((-measuredHeight) - textView.getHeight()) - C6514d.m23592a(this.f58634e, 6.0f)));
        } else {
            popupWindow.showAsDropDown(anchor, (anchor.getWidth() / 2) - (measuredWidth / 2), (int) (((-measuredHeight) - anchor.getHeight()) - C6514d.m23592a(this.f58634e, 6.0f)));
        }
    }

    /* renamed from: Za */
    public final void m63526Za() {
        this.f58637h.postDelayed(new RunnableC16429m(), 300L);
    }

    /* renamed from: bb */
    public final void m63529bb() {
        if (this.f58651v == null || this.f58653x || this.f58652w == 3 || !this.f58654y) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135212i(this.f58651v.getStreamName(), this.f58651v.getVdoid()).observe(getViewLifecycleOwner(), new Observer() { // from class: com.chaoxing.mobile.live.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveCXIMFragment.m63474j9(this.f59445a, (C32518b) obj);
            }
        });
    }

    /* renamed from: cb */
    public final void m63530cb() {
        this.f58655z = new C16418g0(this, null);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("success");
        intentFilter.addAction(C10256w.f34831j);
        LocalBroadcastManager.getInstance(getActivity()).registerReceiver(this.f58655z, intentFilter);
    }

    /* renamed from: eb */
    public final void m63531eb(CXIMMessage msg) {
        Intent intent = new Intent(getContext(), (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("type", "danmaku");
        bundle.putString("sourceIdstr", msg.getMessageId());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("liveParams", new JSONObject(C41243d.m166798a().m107914E(this.f58651v, LiveParams.class)));
            jSONObject.putOpt("message", m63562za(msg));
            bundle.putString("sourceContent", jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        intent.putExtra("args", bundle);
        startActivity(intent);
    }

    /* renamed from: gb */
    public final void m63533gb(final CharSequence cs2) {
        this.f58628V = cs2;
        getLoaderManager().destroyLoader(f58593V0);
        getLoaderManager().initLoader(f58593V0, null, this.f58621O);
    }

    /* renamed from: jb */
    public final void m63536jb(String delMsgId) {
        synchronized (this.f58635f) {
            try {
                CXIMChatRoom cXIMChatRoom = this.f58648s;
                if (cXIMChatRoom == null) {
                    return;
                }
                String strGetChatRoomId = cXIMChatRoom.GetChatRoomId();
                CXIMMessage cXIMMessage = new CXIMMessage();
                this.f58632Z = cXIMMessage;
                cXIMMessage.setRecvUid(strGetChatRoomId);
                this.f58632Z.setConversationType(CXIMDefines.CXIMConversationType.CT_CHATROOM);
                this.f58632Z.setMessageType(CXIMDefines.CXMessagetype.MT_cmd);
                CXIMCmdMessageBody cXIMCmdMessageBody = new CXIMCmdMessageBody();
                cXIMCmdMessageBody.setAction("delMsg");
                cXIMCmdMessageBody.setValue(delMsgId);
                this.f58632Z.addBody(cXIMCmdMessageBody);
                getLoaderManager().destroyLoader(f58596Y0);
                getLoaderManager().initLoader(f58596Y0, null, this.f58621O);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: kb */
    public final void m63537kb(CharSequence msg) {
        if ("/在线人数".equals(msg == null ? "" : msg.toString())) {
            m63538lb();
            return;
        }
        if ("/观看次数".equals(msg != null ? msg.toString() : "")) {
            m63541ob();
        } else {
            m63534hb(msg);
        }
    }

    /* renamed from: lb */
    public final void m63538lb() {
        if (this.f58651v == null) {
            return;
        }
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135212i(this.f58651v.getStreamName(), this.f58651v.getVdoid()).observe(this, new Observer() { // from class: com.chaoxing.mobile.live.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LiveCXIMFragment.m63476k9(this.f59439a, (C32518b) obj);
            }
        });
    }

    /* renamed from: nb */
    public final void m63540nb() {
        synchronized (this.f58635f) {
            try {
                CXIMChatRoom cXIMChatRoom = this.f58648s;
                if (cXIMChatRoom == null) {
                    return;
                }
                String strGetChatRoomId = cXIMChatRoom.GetChatRoomId();
                CXIMMessage cXIMMessage = new CXIMMessage();
                this.f58632Z = cXIMMessage;
                cXIMMessage.setRecvUid(strGetChatRoomId);
                this.f58632Z.setConversationType(CXIMDefines.CXIMConversationType.CT_CHATROOM);
                this.f58632Z.setMessageType(CXIMDefines.CXMessagetype.MT_cmd);
                CXIMCmdMessageBody cXIMCmdMessageBody = new CXIMCmdMessageBody();
                cXIMCmdMessageBody.setAction(NotificationCompat.GROUP_KEY_SILENT);
                cXIMCmdMessageBody.setValue(this.f58617K.get() ? "1" : "0");
                this.f58632Z.addBody(cXIMCmdMessageBody);
                this.f58624R = this.f58632Z.getMessageLocalId();
                this.f58625S.incrementAndGet();
                getLoaderManager().destroyLoader(f58596Y0);
                getLoaderManager().initLoader(f58596Y0, null, this.f58621O);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: ob */
    public final void m63541ob() {
        ((InterfaceC33361a) C32535s.m132431c("https://zhibo.chaoxing.com/").m160426g(InterfaceC33361a.class)).m135221r(this.f58651v.getLiveId()).observe(this, new C16434p());
    }

    /* renamed from: pb */
    public void m63544pb(InterfaceC16424j0 onDanMuTimeListener) {
        this.f58616J = onDanMuTimeListener;
    }

    /* renamed from: qb */
    public final void m63547qb() {
        this.f58615I.m64605f();
    }

    /* renamed from: ra */
    public final void m63548ra(CXIMMessage cximMessage) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(cximMessage);
        this.f58649t.addAll(m63560ya(arrayList));
        this.f58650u.notifyDataSetChanged();
        CXIMMessageBody[] messageBodys = cximMessage.getMessageBodys();
        boolean zM64568e = false;
        if (messageBodys != null && messageBodys.length > 0) {
            CXIMMessageBody cXIMMessageBody = messageBodys[0];
            if (cXIMMessageBody instanceof CXIMTextMessageBody) {
                zM64568e = C16605b.m64568e(((CXIMTextMessageBody) cXIMMessageBody).getTextContent());
            }
        }
        if (!zM64568e && AccountManager.m97946E().m97969F().getUid().equals(cximMessage.getSendUid())) {
            this.f58639j.getEditText().setText("");
            m63532fb();
        }
        if (this.f58620N) {
            this.f58637h.postDelayed(new RunnableC16431n(), 300L);
        }
        m63546qa(cximMessage);
    }

    /* renamed from: sa */
    public final void m63550sa(CharSequence text) {
        C32778a.m133243c(this.f58634e).m133251i(ClipData.newPlainText(null, text));
        C6518a.m23606k(this.f58634e, "内容已成功复制到粘贴板").m23623s();
    }

    /* renamed from: tb */
    public final void m63551tb() {
        if (this.f58655z != null) {
            LocalBroadcastManager.getInstance(getActivity()).unregisterReceiver(this.f58655z);
        }
    }

    @Subscribe
    public void updateChatForbidden(C33639b event) {
        this.f58617K.set(event.m136008a());
        getLoaderManager().destroyLoader(f58597Z0);
        getLoaderManager().initLoader(f58597Z0, null, this.f58621O);
    }

    /* renamed from: vb */
    public final void m63555vb() {
        if (this.f58649t.size() > 0) {
            this.f58607A = this.f58649t.get(0).getCximMessage().getMessageId();
        }
    }

    /* renamed from: wa */
    public final long m63556wa(CXIMMessage cximMessage) {
        String stringAttribute;
        try {
            stringAttribute = cximMessage.getStringAttribute("BarrageDelay");
        } catch (CXIMException e11) {
            C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
            stringAttribute = "";
        }
        if (TextUtils.isEmpty(stringAttribute)) {
            return 0L;
        }
        return (long) (Float.parseFloat(stringAttribute) * 1000.0f);
    }

    /* renamed from: xb */
    public final void m63559xb() {
        if (this.f58617K.get()) {
            if (this.f58653x) {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PUSH_CHAT_FORBIDDEN);
            } else {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_FORBIDDEN);
                this.f58639j.m63682E0();
            }
        } else if (this.f58653x) {
            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PUSH_CHAT_NOT_FORBIDDEN);
        } else {
            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PULL_CHAT_NOT_FORBIDDEN);
        }
        EventBus.getDefault().post(new C33644g(this.f58617K.get()));
    }

    /* renamed from: ya */
    public final List<LiveChatMessage> m63560ya(List<CXIMMessage> cximMessages) {
        ArrayList arrayList = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        for (CXIMMessage cXIMMessage : cximMessages) {
            LiveChatMessage liveChatMessage = new LiveChatMessage();
            liveChatMessage.setCximMessage(cXIMMessage);
            if (this.f58612F || cXIMMessage.getMessageTimestamp() <= timeInMillis) {
                long j11 = this.f58613G;
                if (j11 == 0 || j11 > cXIMMessage.getMessageTimestamp() || cXIMMessage.getMessageTimestamp() - this.f58613G > 300000) {
                    liveChatMessage.setShowTime(true);
                } else {
                    liveChatMessage.setShowTime(false);
                }
            } else {
                this.f58612F = true;
                liveChatMessage.setShowTime(true);
                liveChatMessage.setFirstTimeToday(true);
            }
            try {
                if (cXIMMessage.getBooleanAttribute("isCheckOnLineCount")) {
                    liveChatMessage.setShowTime(false);
                }
            } catch (CXIMException unused) {
            }
            try {
                if (cXIMMessage.getBooleanAttribute("isCheckWatchCount")) {
                    liveChatMessage.setShowTime(false);
                }
            } catch (CXIMException unused2) {
            }
            this.f58613G = cXIMMessage.getMessageTimestamp();
            arrayList.add(liveChatMessage);
        }
        return arrayList;
    }

    /* renamed from: yb */
    public final void m63561yb(boolean verifiable) {
        this.f58618L.set(verifiable);
        this.f58639j.m63695Q0(verifiable ? LiveChatView.HeaderStatus.CHAT_VERIFIABLE : LiveChatView.HeaderStatus.CHAT_NOT_VERIFIABLE);
        EventBus.getDefault().post(new C33647j(verifiable));
    }

    public LiveCXIMFragment() {
        RunnableC16425k runnableC16425k = null;
        this.f58621O = new C16420h0(this, runnableC16425k);
        this.f58622P = new C16426k0(this, runnableC16425k);
        this.f58627U = new RunnableC16428l0(this, runnableC16425k);
        this.f58629W = new C16422i0(this, runnableC16425k);
        this.f58630X = new C16432n0(this, runnableC16425k);
        this.f58631Y = new RunnableC16430m0(this, runnableC16425k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ia */
    public void m63442Ia(int id2, Result result) throws NumberFormatException {
        if (id2 != 52337) {
            if (id2 != 52344) {
                return;
            }
            m63507Ha(result);
            return;
        }
        m63512La(result);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Qa */
    private void m63452Qa() {
        this.f58634e = getActivity();
        PullToRefreshListView pullToRefreshListView = (PullToRefreshListView) this.f58636g.findViewById(C8207R.id.live_cxim_list);
        this.f58637h = pullToRefreshListView;
        pullToRefreshListView.setMode(PullToRefreshBase.Mode.PULL_FROM_START);
        this.f58637h.setOnRefreshListener(new C16440v());
        ListView listView = (ListView) this.f58637h.getRefreshableView();
        this.f58638i = listView;
        listView.setDivider(new ColorDrawable(getResources().getColor(C8207R.color.transparent)));
        this.f58638i.setDividerHeight((int) C6514d.m23592a(getContext(), 15.0f));
        this.f58638i.setPadding(0, 0, 0, (int) C6514d.m23592a(getContext(), 5.0f));
        C16667n c16667n = new C16667n(this.f58634e, this.f58649t);
        this.f58650u = c16667n;
        this.f58638i.setAdapter((ListAdapter) c16667n);
        this.f58640k = (LinearLayout) this.f58636g.findViewById(C8207R.id.llo_streamer_praise_count);
        this.f58641l = (TextView) this.f58636g.findViewById(C8207R.id.streamer_praise_count);
        this.f58642m = (LinearLayout) this.f58636g.findViewById(C8207R.id.lyt_online_count);
        this.f58643n = (TextView) this.f58636g.findViewById(C8207R.id.online_count);
        this.f58646q = (LinearLayout) this.f58636g.findViewById(C8207R.id.lyt_online_count_player);
        this.f58647r = (TextView) this.f58636g.findViewById(C8207R.id.player_online_count);
        this.f58644o = (LinearLayout) this.f58636g.findViewById(C8207R.id.llo_player_praise_count);
        this.f58645p = (TextView) this.f58636g.findViewById(C8207R.id.player_praise_count);
        int i11 = 8;
        if (this.f58653x) {
            this.f58640k.setVisibility(0);
            this.f58644o.setVisibility(8);
            this.f58642m.setVisibility(8);
            this.f58646q.setVisibility(8);
        } else {
            this.f58640k.setVisibility(8);
            this.f58642m.setVisibility(8);
            this.f58644o.setVisibility(0);
            if (this.f58652w == 3) {
                this.f58646q.setVisibility(8);
            } else {
                LinearLayout linearLayout = this.f58646q;
                if (this.f58654y) {
                    i11 = 0;
                }
                linearLayout.setVisibility(i11);
            }
        }
        LiveChatView liveChatView = (LiveChatView) this.f58636g.findViewById(C8207R.id.live_chat_view);
        this.f58639j = liveChatView;
        liveChatView.setBackgroundColor(getResources().getColor(C8207R.color.bg_note_linker));
        m63553ub(ChatHeaderAction.DEFAULT);
        if (!this.f58653x) {
            this.f58639j.m63700U().m63602b().m64760i(false).m64761j(false).m64759h(C8207R.drawable.bg_live_chat_input2);
        }
    }

    /* renamed from: Sa */
    private boolean m63455Sa(Context context, LiveParams params) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (params != null) {
            if (TextUtils.equals(params.getPuid() + "", puid)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* renamed from: db */
    private void m63468db() {
        EventBus.getDefault().register(this);
    }

    /* renamed from: j9 */
    public static /* synthetic */ void m63474j9(LiveCXIMFragment liveCXIMFragment, C32518b c32518b) {
        liveCXIMFragment.getClass();
        if (c32518b != null) {
            if (c32518b.m132376g()) {
                try {
                    try {
                        JSONObject jSONObject = new JSONObject(Objects.toString(c32518b.f125855c, ""));
                        int iOptInt = jSONObject.optInt("result");
                        if (iOptInt == 1) {
                            int iOptInt2 = jSONObject.optInt("data");
                            liveCXIMFragment.f58646q.setVisibility(0);
                            liveCXIMFragment.f58647r.setText("在线: " + iOptInt2);
                        } else if (iOptInt == -1) {
                            liveCXIMFragment.f58646q.setVisibility(8);
                        }
                    } catch (JSONException e11) {
                        e11.printStackTrace();
                    }
                    liveCXIMFragment.f58626T.removeCallbacksAndMessages(null);
                    liveCXIMFragment.f58626T.postDelayed(liveCXIMFragment.f58627U, 10000L);
                } catch (Throwable th2) {
                    liveCXIMFragment.f58626T.removeCallbacksAndMessages(null);
                    liveCXIMFragment.f58626T.postDelayed(liveCXIMFragment.f58627U, 10000L);
                    throw th2;
                }
            } else if (c32518b.m132373d()) {
                liveCXIMFragment.f58626T.removeCallbacksAndMessages(null);
                liveCXIMFragment.f58626T.postDelayed(liveCXIMFragment.f58627U, 10000L);
            }
            if (c32518b.f125854b == 403) {
                liveCXIMFragment.f58646q.setVisibility(8);
                liveCXIMFragment.f58626T.removeCallbacksAndMessages(null);
                liveCXIMFragment.f58626T.postDelayed(liveCXIMFragment.f58627U, 10000L);
            }
        }
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m63476k9(LiveCXIMFragment liveCXIMFragment, C32518b c32518b) {
        liveCXIMFragment.getClass();
        if (c32518b != null && c32518b.m132376g()) {
            try {
                JSONObject jSONObject = new JSONObject(Objects.toString(c32518b.f125855c, ""));
                if (jSONObject.optInt("result") == 1) {
                    int iOptInt = jSONObject.optInt("data");
                    CXIMMessage cXIMMessage = new CXIMMessage();
                    cXIMMessage.setMessageType(CXIMDefines.CXMessagetype.MT_Chat);
                    cXIMMessage.setAttribute("isCheckOnLineCount", true);
                    cXIMMessage.setAttribute(C41199a.f149530c, AccountManager.m97946E().m97969F().getName());
                    cXIMMessage.setAttribute("puid", AccountManager.m97946E().m97969F().getPuid());
                    CXIMTextMessageBody cXIMTextMessageBody = new CXIMTextMessageBody();
                    cXIMTextMessageBody.setTextContent(liveCXIMFragment.getResources().getString(C8207R.string.live_online_count, Integer.valueOf(iOptInt)));
                    cXIMMessage.addBody(cXIMTextMessageBody);
                    liveCXIMFragment.m63548ra(cXIMMessage);
                }
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: sb */
    private void m63490sb() {
        EventBus.getDefault().unregister(this);
    }

    /* renamed from: Ca */
    public final void m63501Ca(String id2) {
        m22178i9().post(new RunnableC16439u(id2));
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: H5 */
    public void mo63506H5(CXIMMessage message) {
        C6335d.m22919d().mo22909i(C16669n1.f59435a, "=======did recv message");
        if (!isAdded()) {
            return;
        }
        synchronized (this.f58635f) {
            if (this.f58648s != null && message != null && message.getConversationChatter().equals(this.f58648s.GetChatRoomId())) {
                try {
                    this.f58615I.m64603d(message);
                } catch (InterruptedException e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
        }
    }

    /* renamed from: Ha */
    public final void m63507Ha(Result result) throws NumberFormatException {
        int i11;
        if (result.getStatus() == 1) {
            String rawData = result.getRawData();
            if (!TextUtils.isEmpty(rawData)) {
                try {
                    JSONObject jSONObject = new JSONObject(rawData);
                    if (jSONObject.optInt("status") == 0) {
                        String strOptString = jSONObject.optString("count");
                        if (TextUtils.isEmpty(strOptString)) {
                            i11 = 0;
                        } else {
                            i11 = Integer.parseInt(strOptString);
                        }
                        m63557wb(i11);
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
        }
        this.f58614H.removeCallbacksAndMessages(null);
        this.f58614H.postDelayed(this.f58631Y, 3000L);
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: L2 */
    public void mo63511L2(CXIMMessage cmdMessage) {
        CXIMMessageBody[] messageBodys;
        if (isAdded() && cmdMessage != null && cmdMessage.getMessageType() == CXIMDefines.CXMessagetype.MT_cmd && (messageBodys = cmdMessage.getMessageBodys()) != null && messageBodys.length != 0) {
            CXIMCmdMessageBody cXIMCmdMessageBody = (CXIMCmdMessageBody) messageBodys[0];
            m63500Ba(cXIMCmdMessageBody.getAction(), cXIMCmdMessageBody.getValue());
        }
    }

    /* renamed from: La */
    public final void m63512La(Result result) throws NumberFormatException {
        int i11;
        if (result.getStatus() == 1) {
            String rawData = result.getRawData();
            if (!TextUtils.isEmpty(rawData)) {
                try {
                    JSONObject jSONObject = new JSONObject(rawData);
                    if (jSONObject.optInt("status") == 0) {
                        String strOptString = jSONObject.optString("count");
                        if (TextUtils.isEmpty(strOptString)) {
                            i11 = 0;
                        } else {
                            i11 = Integer.parseInt(strOptString);
                        }
                        m63557wb(i11);
                    }
                } catch (Exception e11) {
                    C6335d.m22919d().mo22908e(C16669n1.f59435a, (String) null, e11);
                }
            }
        }
    }

    /* renamed from: Na */
    public final void m63514Na(boolean verifiable) {
        m22178i9().post(new RunnableC16438t(verifiable));
    }

    /* renamed from: Wa */
    public final void m63522Wa() {
        C16612c.m64597d(getActivity(), new C16427l());
    }

    /* renamed from: Xa */
    public final void m63523Xa(Result result) {
        if (!C26117w.m106865q(result.getRawData())) {
            result.setStatus(1);
        } else {
            result.setStatus(0);
        }
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: Y2 */
    public void mo63524Y2(CXIMMessage message, int state) {
        if (isAdded() && message != null) {
            C6335d.m22919d().mo22909i(C16669n1.f59435a, "======sendMessage | state" + state + " msgid: " + message.getMessageId());
            if (this.f58624R.equals(message.getMessageLocalId()) && state == CXIMDefines.SendMessageState.SENDMESSAGESTATE_FAILED.ordinal()) {
                if (this.f58625S.get() < 2) {
                    getLoaderManager().destroyLoader(f58597Z0);
                    getLoaderManager().initLoader(f58597Z0, null, this.f58621O);
                    return;
                }
                this.f58624R = "";
                this.f58625S.set(0);
                this.f58617K.set(!r4.get());
                m22178i9().post(new RunnableC16435q());
                return;
            }
            if (this.f58624R.equals(message.getMessageLocalId()) && state == CXIMDefines.SendMessageState.SENDMESSAGESTATE_SUCCESS.ordinal()) {
                this.f58624R = "";
                this.f58625S.set(0);
                m22178i9().post(new RunnableC16436r());
            }
        }
    }

    @Override // com.chaoxing.mobile.live.C16617d.c
    /* renamed from: a3 */
    public void mo63527a3(CXIMMessage message) {
        m63548ra(message);
    }

    /* renamed from: ab */
    public final void m63528ab() {
        getLoaderManager().destroyLoader(f58595X0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87066g5(this.f58651v.getStreamName(), this.f58651v.getVdoid()));
        getLoaderManager().initLoader(f58595X0, bundle, this.f58630X);
    }

    /* renamed from: hb */
    public final void m63534hb(CharSequence content) {
        m63535ib(content);
    }

    /* renamed from: ib */
    public final void m63535ib(CharSequence content) {
        String str;
        if (TextUtils.isEmpty(content)) {
            C6518a.m23605j(this.f58634e, C8207R.string.topic_not_empty).m23623s();
            return;
        }
        synchronized (this.f58635f) {
            try {
                CXIMChatRoom cXIMChatRoom = this.f58648s;
                if (cXIMChatRoom == null) {
                    return;
                }
                String strGetChatRoomId = cXIMChatRoom.GetChatRoomId();
                String strM63554va = m63554va(content);
                synchronized (this.f58635f) {
                    try {
                        CXIMMessage cXIMMessage = new CXIMMessage();
                        this.f58632Z = cXIMMessage;
                        cXIMMessage.setRecvUid(strGetChatRoomId);
                        InterfaceC16424j0 interfaceC16424j0 = this.f58616J;
                        if (interfaceC16424j0 != null) {
                            this.f58632Z.setAttribute("BarrageDelay", interfaceC16424j0.getDanMuTime());
                        } else {
                            this.f58632Z.setAttribute("BarrageDelay", "0");
                        }
                        CXIMMessage cXIMMessage2 = this.f58632Z;
                        if (this.f58618L.get()) {
                            str = "1";
                        } else {
                            str = "0";
                        }
                        cXIMMessage2.setAttribute("version", str);
                        this.f58632Z.setAttribute(C41199a.f149530c, AccountManager.m97946E().m97969F().getName());
                        this.f58632Z.setAttribute("puid", AccountManager.m97946E().m97969F().getPuid());
                        this.f58632Z.setConversationType(CXIMDefines.CXIMConversationType.CT_CHATROOM);
                        this.f58632Z.setMessageType(CXIMDefines.CXMessagetype.MT_Chat);
                        CXIMTextMessageBody cXIMTextMessageBody = new CXIMTextMessageBody();
                        cXIMTextMessageBody.setTextContent(strM63554va);
                        this.f58632Z.addBody(cXIMTextMessageBody);
                        if (!this.f58618L.get()) {
                            m63548ra(this.f58632Z);
                        } else {
                            this.f58639j.getEditText().setText("");
                            m63532fb();
                        }
                    } finally {
                    }
                }
                getLoaderManager().destroyLoader(f58596Y0);
                getLoaderManager().initLoader(f58596Y0, null, this.f58621O);
                m63549rb(strM63554va);
            } finally {
            }
        }
    }

    /* renamed from: mb */
    public final void m63539mb() {
        getLoaderManager().destroyLoader(f58599b0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87081h5(this.f58651v.getStreamName(), this.f58651v.getVdoid(), String.valueOf(this.f58651v.getPuid())));
        getLoaderManager().initLoader(f58599b0, bundle, this.f58630X);
    }

    @Subscribe
    public void onClosePanelEvent(C33641d event) {
        m63532fb();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f58636g = inflater.inflate(C8207R.layout.fragment_live_cxim, container, false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f58651v = (LiveParams) arguments.getParcelable("liveParams");
            this.f58652w = arguments.getInt("type");
            this.f58654y = arguments.getBoolean(LiveActivity.f58546F, false);
        }
        boolean zM63455Sa = m63455Sa(getActivity(), this.f58651v);
        this.f58653x = zM63455Sa;
        if (zM63455Sa) {
            this.f58654y = false;
        }
        this.f58609C = true;
        m63452Qa();
        m63450Pa();
        m63515Oa();
        m63468db();
        m63522Wa();
        m63547qb();
        m63529bb();
        m22178i9().postDelayed(new RunnableC16425k(), 3000L);
        View view = this.f58636g;
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m22178i9().removeCallbacksAndMessages(null);
        this.f58614H.removeCallbacksAndMessages(null);
        m63490sb();
        C8695c.m32979h(this.f58634e).m32983e().removeDelegate(this);
        this.f58615I.m64606g();
        m63520Ua();
        this.f58626T.removeCallbacksAndMessages(null);
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m63551tb();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m63530cb();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Subscribe
    public void onSendCXIMMessageEvent(C33648k event) {
        m63533gb(event.m136014a());
    }

    @Subscribe
    public void onSendPraiseCountEvent(C33649l event) {
        m63539mb();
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
    public void onWatchingCountEvent(C33651n event) {
        boolean zM136017b = event.m136017b();
        int iM136016a = event.m136016a();
        int i11 = 8;
        if (this.f58652w == 1) {
            LinearLayout linearLayout = this.f58642m;
            if (zM136017b) {
                i11 = 0;
            }
            linearLayout.setVisibility(i11);
            if (iM136016a >= 0) {
                this.f58643n.setText("在线: " + iM136016a);
                return;
            }
            return;
        }
        this.f58642m.setVisibility(8);
    }

    /* renamed from: pa */
    public final void m63543pa(ArrayList<CXIMMessage> cximMessages) {
        this.f58649t.addAll(0, m63560ya(cximMessages));
        m63555vb();
        this.f58650u.notifyDataSetInvalidated();
        m63526Za();
    }

    /* renamed from: qa */
    public final void m63546qa(CXIMMessage cximMessage) {
        String stringAttribute;
        long jM63556wa = m63556wa(cximMessage);
        CXIMMessageBody[] messageBodys = cximMessage.getMessageBodys();
        if (messageBodys != null) {
            CXIMMessageBody cXIMMessageBody = messageBodys[0];
            if (cXIMMessageBody instanceof CXIMTextMessageBody) {
                try {
                    stringAttribute = cximMessage.getStringAttribute(C41199a.f149530c);
                } catch (CXIMException e11) {
                    e11.printStackTrace();
                    stringAttribute = "";
                }
                if (!TextUtils.isEmpty(stringAttribute)) {
                    Spannable smiledText = SmileUtils.getSmiledText(this.f58634e, ((CXIMTextMessageBody) cXIMMessageBody).getTextContent());
                    Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(stringAttribute);
                    Spannable spannableNewSpannable2 = Spannable.Factory.getInstance().newSpannable("：");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append((CharSequence) spannableNewSpannable).append((CharSequence) spannableNewSpannable2).append((CharSequence) smiledText);
                    EventBus.getDefault().post(new C33638a(spannableStringBuilder, cximMessage.getSendUid(), cximMessage.getMessageId(), jM63556wa));
                    return;
                }
                C24197p.m98584k(this.f58634e).m98588m(InterfaceC24198n.f91166u, cximMessage.getSendUid(), new C16433o(cximMessage, cXIMMessageBody, jM63556wa));
            }
        }
    }

    /* renamed from: rb */
    public final void m63549rb(final String content) {
        getLoaderManager().destroyLoader(f58601c0);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87189o8(AccountManager.m97946E().m97969F().getPuid(), AccountManager.m97946E().m97969F().getName(), content, this.f58651v.getStreamName()));
        getLoaderManager().initLoader(f58601c0, bundle, this.f58630X);
    }

    /* renamed from: ua */
    public final void m63552ua(View line0, View line1, Button copy, Button delete, Button report) {
        if (copy.getVisibility() == 0 && delete.getVisibility() == 0 && report.getVisibility() == 0) {
            line0.setVisibility(0);
            line1.setVisibility(0);
            return;
        }
        if (delete.getVisibility() == 0 && report.getVisibility() == 0) {
            line0.setVisibility(8);
            line1.setVisibility(0);
            return;
        }
        if (copy.getVisibility() == 0 && delete.getVisibility() == 0) {
            line0.setVisibility(0);
            line1.setVisibility(8);
        } else if (copy.getVisibility() == 0 && report.getVisibility() == 0) {
            line0.setVisibility(0);
            line1.setVisibility(8);
        } else {
            line0.setVisibility(8);
            line1.setVisibility(8);
        }
    }

    /* renamed from: ub */
    public final void m63553ub(ChatHeaderAction action) {
        int iOrdinal = action.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    int i11 = this.f58652w;
                    if (i11 == 1) {
                        this.f58639j.m63695Q0(LiveChatView.HeaderStatus.STREAM_DEFAULT_HEADER_STATUS);
                        return;
                    }
                    if (i11 == 2) {
                        this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PLAY_DEFAULT_HEADER_STATUS);
                        return;
                    } else {
                        if (i11 == 3) {
                            if (this.f58653x) {
                                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_DEFAULT_HEADER_STATUS);
                                return;
                            } else {
                                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_DEFAULT_HEADER_STATUS);
                                return;
                            }
                        }
                        return;
                    }
                }
                int i12 = this.f58652w;
                if (i12 == 1) {
                    this.f58639j.m63695Q0(LiveChatView.HeaderStatus.STREAM_KEYBOARD_HEADER_STATUS);
                    return;
                }
                if (i12 == 2) {
                    this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PLAY_KEYBOARD_HEADER_STATUS);
                    return;
                } else {
                    if (i12 == 3) {
                        if (this.f58653x) {
                            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_KEYBOARD_HEADER_STATUS);
                            return;
                        } else {
                            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_KEYBOARD_HEADER_STATUS);
                            return;
                        }
                    }
                    return;
                }
            }
            int i13 = this.f58652w;
            if (i13 == 1) {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.STREAM_EMOJI_HEADER_STATUS);
                return;
            }
            if (i13 == 2) {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PLAY_EMOJI_HEADER_STATUS);
                return;
            } else {
                if (i13 == 3) {
                    if (this.f58653x) {
                        this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_EMOJI_HEADER_STATUS);
                        return;
                    } else {
                        this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_EMOJI_HEADER_STATUS);
                        return;
                    }
                }
                return;
            }
        }
        int i14 = this.f58652w;
        if (i14 == 1) {
            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.STREAM_EDIT_HEADER_STATUS);
            return;
        }
        if (i14 == 2) {
            this.f58639j.m63695Q0(LiveChatView.HeaderStatus.PLAY_EDIT_HEADER_STATUS);
        } else if (i14 == 3) {
            if (this.f58653x) {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PUSH_EDIT_HEADER_STATUS);
            } else {
                this.f58639j.m63695Q0(LiveChatView.HeaderStatus.REPLAY_PULL_EDIT_HEADER_STATUS);
            }
        }
    }

    /* renamed from: va */
    public final String m63554va(CharSequence text) {
        if (TextUtils.isEmpty(text)) {
            return "";
        }
        String string = text.toString();
        int iLastIndexOf = string.lastIndexOf("[");
        int iLastIndexOf2 = string.lastIndexOf("]");
        if (iLastIndexOf2 > iLastIndexOf || iLastIndexOf2 == iLastIndexOf) {
            return string;
        }
        return string.substring(0, iLastIndexOf);
    }

    /* renamed from: wb */
    public final void m63557wb(int count) {
        String strM63558xa = m63558xa(count);
        if (this.f58653x) {
            this.f58641l.setText("点赞: " + strM63558xa);
        } else {
            this.f58645p.setText("点赞: " + strM63558xa);
        }
        EventBus.getDefault().post(new C33650m(strM63558xa));
    }

    /* renamed from: xa */
    public final String m63558xa(int count) {
        return String.valueOf(count);
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: S3 */
    public void mo63518S3(ArrayList<CXIMMessage> offlineMessages) {
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: p2 */
    public void mo63542p2(CXIMMessage message) {
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: K5 */
    public void mo63509K5() {
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: R7 */
    public void mo63516R7(CXIMMessage message, boolean isSuccess) {
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: W2 */
    public void mo63521W2(CXIMMessage message, float progress) {
    }

    @Override // p753lz.InterfaceC37575a
    /* renamed from: q5 */
    public void mo63545q5(CXIMMessage message, boolean isSuccess) {
    }
}
