package com.chaoxing.mobile.conferencesw;

import af.C0139f;
import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.LiveData;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerCountDownDialog;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.DialogC8106g;
import com.chaoxing.library.app.swipeback.C8121c;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.ChattingFragment;
import com.chaoxing.mobile.chat.p217ui.CourseChatFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.conferencesw.bean.MeetRole;
import com.chaoxing.mobile.conferenceys.C11442b;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessagePinInfo;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p045b9.C2929l;
import p045b9.InterfaceC2930m;
import p1084xf.C41393l;
import p1084xf.C41399r;
import p1084xf.C41400s;
import p638hy.C33720e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LesssonOnlineWaitingRoomActivitySw extends BaseActivity implements InterfaceC2930m, View.OnClickListener {

    /* renamed from: q */
    public static final String f37777q = "LesssonOnlineWaitingRoomActivitySw";

    /* renamed from: a */
    public View f37778a;

    /* renamed from: b */
    public ImageView f37779b;

    /* renamed from: c */
    public TextView f37780c;

    /* renamed from: d */
    public TextView f37781d;

    /* renamed from: e */
    public TextView f37782e;

    /* renamed from: f */
    public RelativeLayout f37783f;

    /* renamed from: g */
    public ViewGroup f37784g;

    /* renamed from: h */
    public TextView f37785h;

    /* renamed from: i */
    public ImageView f37786i;

    /* renamed from: j */
    public String f37787j;

    /* renamed from: n */
    public int f37791n;

    /* renamed from: o */
    public ChattingFragment f37792o;

    /* renamed from: k */
    public boolean f37788k = false;

    /* renamed from: l */
    public int f37789l = 0;

    /* renamed from: m */
    public boolean f37790m = false;

    /* renamed from: p */
    public final ChattingFragment.InterfaceC9144k3 f37793p = new C11175m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$a */
    public class DialogInterfaceOnDismissListenerC11163a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11163a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$b */
    public class DialogInterfaceOnClickListenerC11164b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11164b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$c */
    public class DialogInterfaceOnDismissListenerC11165c implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11165c() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            LessonOnlineManager.m41732W3(LesssonOnlineWaitingRoomActivitySw.this.getApplicationContext()).m41873G5();
            LesssonOnlineWaitingRoomActivitySw.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$d */
    public class DialogInterfaceOnClickListenerC11166d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11166d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$e */
    public class DialogInterfaceOnDismissListenerC11167e implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC11167e() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            LesssonOnlineWaitingRoomActivitySw.this.finish();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$f */
    public class C11168f implements EMMessageListener {
        public C11168f() {
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onCmdMessageReceived(List list) {
            C33720e.m136573a(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onGroupMessageRead(List list) {
            C33720e.m136574b(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageChanged(EMMessage eMMessage, Object obj) {
            C33720e.m136575c(this, eMMessage, obj);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageContentChanged(EMMessage eMMessage, String str, long j11) {
            C33720e.m136576d(this, eMMessage, str, j11);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageDelivered(List list) {
            C33720e.m136577e(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessagePinChanged(String str, String str2, EMMessagePinInfo.PinOperation pinOperation, EMMessagePinInfo eMMessagePinInfo) {
            C33720e.m136578f(this, str, str2, pinOperation, eMMessagePinInfo);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRead(List list) {
            C33720e.m136579g(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRecalled(List list) {
            C33720e.m136580h(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onMessageRecalledWithExt(List list) {
            C33720e.m136581i(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public void onMessageReceived(List<EMMessage> list) {
            Iterator<EMMessage> it = list.iterator();
            while (it.hasNext()) {
                if (LesssonOnlineWaitingRoomActivitySw.this.m42770s5(it.next())) {
                    LesssonOnlineWaitingRoomActivitySw.this.m42769j5();
                }
            }
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReactionChanged(List list) {
            C33720e.m136582j(this, list);
        }

        @Override // com.hyphenate.EMMessageListener
        public /* synthetic */ void onReadAckForGroupMessageUpdated() {
            C33720e.m136583k(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$g */
    public class RunnableC11169g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cnt;

        public RunnableC11169g(final int val$cnt) {
            this.val$cnt = val$cnt;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i11;
            String strValueOf;
            NBSRunnableInstrumentation.preRunMethod(this);
            TextView textView = LesssonOnlineWaitingRoomActivitySw.this.f37780c;
            if (this.val$cnt > 0) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            textView.setVisibility(i11);
            TextView textView2 = LesssonOnlineWaitingRoomActivitySw.this.f37780c;
            int i12 = this.val$cnt;
            if (i12 < 99) {
                strValueOf = String.valueOf(i12);
            } else {
                strValueOf = this.val$cnt + "+";
            }
            textView2.setText(strValueOf);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$h */
    public class C11170h implements OnApplyWindowInsetsListener {

        /* renamed from: a */
        public final /* synthetic */ int f37800a;

        /* renamed from: b */
        public final /* synthetic */ View f37801b;

        /* renamed from: c */
        public final /* synthetic */ int f37802c;

        /* renamed from: d */
        public final /* synthetic */ int f37803d;

        /* renamed from: e */
        public final /* synthetic */ int f37804e;

        /* renamed from: f */
        public final /* synthetic */ int f37805f;

        public C11170h(final int val$rltopPaddingEnd, final View val$mainView, final int val$mainEnd, final int val$rltopPaddingStart, final int val$rltopPaddingTop, final int val$mainBottom) {
            this.f37800a = val$rltopPaddingEnd;
            this.f37801b = val$mainView;
            this.f37802c = val$mainEnd;
            this.f37803d = val$rltopPaddingStart;
            this.f37804e = val$rltopPaddingTop;
            this.f37805f = val$mainBottom;
        }

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        @NonNull
        public WindowInsetsCompat onApplyWindowInsets(@NonNull View v11, @NonNull WindowInsetsCompat insets) {
            Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            if (LesssonOnlineWaitingRoomActivitySw.this.getResources().getConfiguration().orientation == 2) {
                LesssonOnlineWaitingRoomActivitySw.this.f37783f.setPadding(LesssonOnlineWaitingRoomActivitySw.this.f37783f.getPaddingStart(), LesssonOnlineWaitingRoomActivitySw.this.f37783f.getPaddingTop(), this.f37800a + insets2.right, LesssonOnlineWaitingRoomActivitySw.this.f37783f.getPaddingBottom());
                View view = this.f37801b;
                int paddingStart = view.getPaddingStart();
                int paddingTop = this.f37801b.getPaddingTop();
                int i11 = this.f37802c;
                view.setPadding(paddingStart, paddingTop, insets2.right + i11, i11);
            } else {
                int i12 = this.f37803d + insets2.left;
                int i13 = this.f37800a + insets2.right;
                LesssonOnlineWaitingRoomActivitySw.this.f37783f.setPadding(i12, this.f37804e + insets2.f152649top, i13, 0);
                View view2 = this.f37801b;
                view2.setPadding(view2.getPaddingStart(), this.f37801b.getPaddingTop(), this.f37802c, this.f37805f + insets2.bottom);
            }
            LesssonOnlineWaitingRoomActivitySw.this.f37788k = insets.isVisible(WindowInsetsCompat.Type.ime());
            LesssonOnlineWaitingRoomActivitySw lesssonOnlineWaitingRoomActivitySw = LesssonOnlineWaitingRoomActivitySw.this;
            if (!lesssonOnlineWaitingRoomActivitySw.f37788k) {
                lesssonOnlineWaitingRoomActivitySw.f37790m = false;
                LesssonOnlineWaitingRoomActivitySw.this.m42748C5();
                return insets;
            }
            lesssonOnlineWaitingRoomActivitySw.f37789l = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime()).bottom;
            if (!LesssonOnlineWaitingRoomActivitySw.this.f37790m) {
                LesssonOnlineWaitingRoomActivitySw.this.m42748C5();
                LesssonOnlineWaitingRoomActivitySw.this.f37790m = true;
            }
            return insets;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$i */
    public class C11171i implements EMCallBack {
        public C11171i() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            if (code == 206) {
                C8717g0.m33312u0(LesssonOnlineWaitingRoomActivitySw.this).m33349U1(LesssonOnlineWaitingRoomActivitySw.this);
                return;
            }
            C6518a.m23606k(LesssonOnlineWaitingRoomActivitySw.this, "互动连接失败！" + error).m23623s();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
            C6518a.m23606k(LesssonOnlineWaitingRoomActivitySw.this, "互动连接中...").m23623s();
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            LesssonOnlineWaitingRoomActivitySw.this.m42757f5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$j */
    public class C11172j implements InterfaceC40499d<EMGroup> {
        public C11172j() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(EMGroup emGroup) {
            if (emGroup != null && !TextUtils.isEmpty(emGroup.getOwner())) {
                LesssonOnlineWaitingRoomActivitySw.this.m42765v5();
            } else {
                LesssonOnlineWaitingRoomActivitySw lesssonOnlineWaitingRoomActivitySw = LesssonOnlineWaitingRoomActivitySw.this;
                C6518a.m23606k(lesssonOnlineWaitingRoomActivitySw, lesssonOnlineWaitingRoomActivitySw.getString(C8207R.string.course_online_other_class_tip)).m23623s();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$k */
    public class C11173k implements InterfaceC40498c<EMGroup> {
        public C11173k() {
        }

        /* renamed from: a */
        public EMGroup m42774a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMGroup eMGroupM33300o0 = C8717g0.m33300o0(LesssonOnlineWaitingRoomActivitySw.this.f37787j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return eMGroupM33300o0;
            } catch (HyphenateException unused) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ EMGroup doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            EMGroup eMGroupM42774a = m42774a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return eMGroupM42774a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$l */
    public class RunnableC11174l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11174l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LesssonOnlineWaitingRoomActivitySw.this.f37780c.setVisibility(8);
            LesssonOnlineWaitingRoomActivitySw.this.f37780c.setText("0");
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$m */
    public class C11175m implements ChattingFragment.InterfaceC9144k3 {
        public C11175m() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.ChattingFragment.InterfaceC9144k3
        /* renamed from: a */
        public void mo35722a() {
            C6335d.m22919d().m23008u().mo22909i(LesssonOnlineWaitingRoomActivitySw.f37777q, "onCloseClick remove chat");
            LesssonOnlineWaitingRoomActivitySw.this.m42759h5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.LesssonOnlineWaitingRoomActivitySw$n */
    public class DialogInterfaceOnClickListenerC11176n implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC11176n() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWaitRoomChanged(C41399r event) {
        if (C26119y.m106919e0(this)) {
            return;
        }
        CustomerCountDownDialog customerCountDownDialog = new CustomerCountDownDialog(this);
        customerCountDownDialog.m24838u(getString(C8207R.string.course_online_has_finished));
        customerCountDownDialog.m24825N(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11164b(), 3, 1);
        customerCountDownDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11165c());
        customerCountDownDialog.show();
    }

    /* renamed from: A5 */
    public static void m42747A5(Activity activity, String uuid, String channel, String classid, String ext) {
        Bundle bundle = new Bundle();
        bundle.putString("uuid", uuid);
        bundle.putString("channel", channel);
        bundle.putString("classid", classid);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        Intent intent = new Intent(activity, (Class<?>) LesssonOnlineWaitingRoomActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(335544320);
        activity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C5 */
    public void m42748C5() {
        View childAt;
        int iMax;
        getWindow().getDecorView().getWindowVisibleDisplayFrame(new Rect());
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.content);
        if (frameLayout == null || (childAt = frameLayout.getChildAt(0)) == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        Rect rect = new Rect();
        childAt.getWindowVisibleDisplayFrame(rect);
        if (rect.bottom - rect.top == this.f37791n || childAt.getRootView().getHeight() == 0 || childAt.getRootView().getWidth() == 0) {
            return;
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", childAt.getRootView().getHeight() + "----updateRootViewHeight---" + childAt.getRootView().getWidth());
        if (m42763q5()) {
            iMax = m42762n5(childAt.getRootView().getWidth()) ? childAt.getRootView().getHeight() : Math.min(childAt.getRootView().getHeight(), childAt.getRootView().getWidth());
        } else if ("DBY-W09".equals(Build.MODEL)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            iMax = displayMetrics.heightPixels;
        } else {
            iMax = Math.max(childAt.getRootView().getHeight(), childAt.getRootView().getWidth());
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", "----usableHeightPrevious---" + this.f37791n);
        if (this.f37788k) {
            if (layoutParams != null) {
                layoutParams.height = iMax - this.f37789l;
                childAt.requestLayout();
            }
            this.f37791n = iMax - this.f37789l;
            return;
        }
        if (layoutParams != null) {
            layoutParams.height = iMax;
            childAt.requestLayout();
        }
        this.f37791n = iMax;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m42757f5() {
        C0139f c0139fM33295m0 = C8717g0.m33295m0(this.f37787j);
        if (c0139fM33295m0 == null || TextUtils.isEmpty(c0139fM33295m0.m698j())) {
            m42758g5();
        } else {
            m42765v5();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m42759h5() {
        C6784m.m24779o(findViewById(C8207R.id.chat_container), false);
        if (this.f37792o != null) {
            C6335d.m22919d().m23008u().mo22909i(f37777q, "closeChatFragment");
            getSupportFragmentManager().beginTransaction().remove(this.f37792o).commitAllowingStateLoss();
            this.f37792o = null;
        }
    }

    private void initView() {
        this.f37780c = (TextView) findViewById(C8207R.id.tv_badge);
        this.f37779b = (ImageView) findViewById(C8207R.id.iv_back);
        this.f37781d = (TextView) findViewById(C8207R.id.tv_tile);
        this.f37783f = (RelativeLayout) findViewById(C8207R.id.rl_top);
        View viewFindViewById = findViewById(C8207R.id.waitingRoomView);
        this.f37778a = viewFindViewById;
        this.f37785h = (TextView) viewFindViewById.findViewById(C8207R.id.tv_tip);
        this.f37786i = (ImageView) this.f37778a.findViewById(C8207R.id.iv_chat);
        this.f37785h.setText(getString(C8207R.string.course_online_waiting_room_notice));
        this.f37782e = (TextView) this.f37778a.findViewById(C8207R.id.tv_theme);
        ViewGroup viewGroup = (ViewGroup) this.f37778a.findViewById(C8207R.id.rl_leave_class);
        this.f37784g = viewGroup;
        viewGroup.setOnClickListener(this);
        this.f37779b.setOnClickListener(this);
        this.f37786i.setOnClickListener(this);
        if (C26117w.m106867s(LessonOnlineManager.m41732W3(this).m41944P4())) {
            this.f37782e.setVisibility(8);
            return;
        }
        this.f37782e.setText("课堂主题:" + LessonOnlineManager.m41732W3(this).m41944P4());
        this.f37782e.setVisibility(0);
    }

    /* renamed from: n5 */
    private boolean m42762n5(int contentWidth) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        C6335d.m22919d().mo22909i("updateRootViewHeight", displayMetrics.heightPixels + "----isHalfWindowShow---" + displayMetrics.widthPixels + "----contentWidth===" + contentWidth);
        if (iMin - contentWidth <= 200) {
            return false;
        }
        C6335d.m22919d().mo22909i("updateRootViewHeight", "----isHalfWindowShow---true");
        return true;
    }

    /* renamed from: w5 */
    private void m42766w5() {
        DialogC8106g dialogC8106g = new DialogC8106g(this);
        dialogC8106g.m31040u(getString(C8207R.string.course_online_chat_member_limit_tip));
        dialogC8106g.m31026K(C8207R.string.common_dialog_know, new DialogInterfaceOnClickListenerC11176n());
        dialogC8106g.setOnDismissListener(new DialogInterfaceOnDismissListenerC11163a());
        dialogC8106g.show();
    }

    /* renamed from: y5 */
    public static void m42767y5(Activity activity, String uuid, String channel, String classid, String ext) {
        Bundle bundle = new Bundle();
        bundle.putString("uuid", uuid);
        bundle.putString("channel", channel);
        bundle.putString("classid", classid);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        Intent intent = new Intent(activity, (Class<?>) LesssonOnlineWaitingRoomActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(131072);
        activity.startActivity(intent);
    }

    /* renamed from: z5 */
    public static void m42768z5(Application application, String uuid, String channel, String classid, String ext) {
        Bundle bundle = new Bundle();
        bundle.putString("uuid", uuid);
        bundle.putString("channel", channel);
        bundle.putString("classid", classid);
        bundle.putString(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ext);
        Intent intent = new Intent(application, (Class<?>) LesssonOnlineWaitingRoomActivitySw.class);
        intent.putExtras(bundle);
        intent.addFlags(131072);
        intent.addFlags(268435456);
        application.startActivity(intent);
    }

    /* renamed from: x5 */
    public final void m42772x5() {
        CustomerDialog customerDialog = new CustomerDialog(this);
        customerDialog.m24879v(getString(C8207R.string.course_online_has_been_removed_from_class));
        customerDialog.m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC11166d());
        customerDialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC11167e());
        customerDialog.show();
    }

    /* renamed from: g5 */
    private void m42758g5() {
        C40496a.m164887c().mo31222a(new C11173k()).mo31204a(this, new C11172j());
    }

    /* renamed from: i5 */
    private ChatCourseInfo m42760i5(String chatGroupId) {
        ChatCourseInfo chatCourseInfoM32999h = C8698c2.m32992l(this).m32999h(chatGroupId);
        C0139f c0139fM33295m0 = C8717g0.m33295m0(chatGroupId);
        if (chatCourseInfoM32999h == null) {
            chatCourseInfoM32999h = C8768q1.m33733O0(this).m33913y0(c0139fM33295m0);
        }
        if (chatCourseInfoM32999h == null) {
            ChatCourseInfo chatCourseInfo = new ChatCourseInfo();
            chatCourseInfo.setChatid(chatGroupId);
            chatCourseInfo.setClassid(LessonOnlineManager.m41729V3().m42184r3());
            chatCourseInfo.setClazzName(LessonOnlineManager.m41729V3().m42193s3());
            chatCourseInfo.setCourseid(LessonOnlineManager.m41729V3().m42229w3());
            return chatCourseInfo;
        }
        return chatCourseInfoM32999h;
    }

    /* renamed from: l5 */
    private int m42761l5() {
        if (getRequestedOrientation() == 0 || getResources().getConfiguration().orientation == 2) {
            return 2;
        }
        return 1;
    }

    /* renamed from: q5 */
    private boolean m42763q5() {
        if (m42761l5() == 2) {
            return true;
        }
        return false;
    }

    private void setSystemUI() {
        Window window = getWindow();
        mo4116Z1(getWindow().getDecorView());
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            window.setAttributes(attributes);
        }
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        WindowCompat.setDecorFitsSystemWindows(window, false);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        int paddingTop = this.f37783f.getPaddingTop();
        int paddingEnd = this.f37783f.getPaddingEnd();
        int paddingStart = this.f37783f.getPaddingStart();
        View viewFindViewById = findViewById(C8207R.id.main);
        int paddingBottom = viewFindViewById.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new C11170h(paddingEnd, viewFindViewById, viewFindViewById.getPaddingEnd(), paddingStart, paddingTop, paddingBottom));
    }

    /* renamed from: u5 */
    private void m42764u5() {
        C6335d.m22919d().m23008u().mo22909i(f37777q, "onClickChat...");
        UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        if (userStatusDataM43568B != null && userStatusDataM43568B.getRole() == MeetRole.SPECTATOR) {
            C6518a.m23606k(this, getString(C8207R.string.course_online_other_class_tip)).m23623s();
        } else if (C8717g0.m33312u0(this).m33360c1()) {
            m42757f5();
        } else {
            C8717g0.m33312u0(this).m33364r1(new C11171i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v5 */
    public void m42765v5() {
        EMGroup group = EMClient.getInstance().groupManager().getGroup(this.f37787j);
        Bundle bundle = new Bundle();
        bundle.putString("imGroupName", this.f37787j);
        if (group == null) {
            C6335d.m22919d().m23008u().mo22909i(f37777q, "获取群聊信息失败");
            if (!TextUtils.isEmpty(this.f37787j)) {
                ChattingFragment chattingFragment = new ChattingFragment();
                this.f37792o = chattingFragment;
                chattingFragment.setArguments(bundle);
                this.f37792o.m35683qe(this.f37793p);
                getSupportFragmentManager().beginTransaction().replace(C8207R.id.chat_container, this.f37792o).commitAllowingStateLoss();
                C6784m.m24779o(findViewById(C8207R.id.chat_container), true);
                return;
            }
            return;
        }
        if (group.getGroupPermissionType() == EMGroup.EMGroupPermissionType.none && C8717g0.m33289k0(group) >= group.getMaxUserCount()) {
            m42766w5();
            return;
        }
        if (!C8768q1.m33767p1(group) && !C8768q1.m33757l1(group) && !C8768q1.m33775t1(group)) {
            this.f37792o = new ChattingFragment();
        } else {
            bundle.putParcelable("chatCourseInfo", m42760i5(this.f37787j));
            bundle.putInt(C10883e.f36843a, C10883e.f36873p);
            this.f37792o = new CourseChatFragment();
        }
        this.f37792o.setArguments(bundle);
        this.f37792o.m35683qe(this.f37793p);
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.chat_container, this.f37792o).commitAllowingStateLoss();
        C6784m.m24779o(findViewById(C8207R.id.chat_container), true);
        this.f37780c.post(new RunnableC11174l());
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: L0 */
    public /* synthetic */ LiveData mo4115L0() {
        return C2929l.m4112a(this);
    }

    @Override // p045b9.InterfaceC2930m
    /* renamed from: Z1 */
    public /* synthetic */ void mo4116Z1(View view) {
        C2929l.m4113b(this, view);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: j5 */
    public void m42769j5() {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(this.f37787j);
        if (conversation == null) {
            return;
        }
        this.f37780c.post(new RunnableC11169g(conversation.getUnreadMsgCount()));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        LessonOnlineManager.m41732W3(this).m41873G5();
        finish();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f37779b || v11 == this.f37784g) {
            LessonOnlineManager.m41732W3(this).m41873G5();
            finish();
        } else if (v11 == this.f37786i) {
            m42764u5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        C6335d.m22919d().m23008u().mo22909i(f37777q, "onConfigurationChanged =  " + newConfig.orientation);
        this.f37791n = 0;
        m42748C5();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        C8121c.m31110c(this).m31129n(false);
        setContentView(C8207R.layout.activity_lesson_online_waitingroom_sw);
        initView();
        setSystemUI();
        getWindow().addFlags(4194432);
        EventBus.getDefault().register(this);
        if (getIntent().getExtras() == null) {
            onBackPressed();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        this.f37787j = LessonOnlineManager.m41729V3().m42158o3();
        m42771t5();
        m42769j5();
        EMClient.getInstance().chatManager().addMessageListener(new C11168f());
        LessonOnlineManager.m41729V3().m42197s7();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMeetingEnd(C41393l event) {
        finish();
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
        NBSAppInstrumentation.activityResumeEndIns();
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

    /* renamed from: s5 */
    public boolean m42770s5(EMMessage emMessage) {
        if (TextUtils.equals(this.f37787j, C8717g0.m33271e0(emMessage))) {
            return true;
        }
        return false;
    }

    /* renamed from: t5 */
    public final void m42771t5() {
        LessonOnlineManager.m41732W3(this).m42255z2(LessonOnlineManager.m41732W3(this).m41872G4());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onWaitRoomChanged(C41400s event) {
        if (C26119y.m106919e0(this)) {
            return;
        }
        if (LessonOnlineManager.m41732W3(this).m41872G4() == LessonOnlineManager.f37141Y1 || LessonOnlineManager.m41732W3(this).m41872G4() == LessonOnlineManager.f37142Z1) {
            if (event.m167657a()) {
                if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                    return;
                }
                Bundle extras = getIntent().getExtras();
                if (extras != null) {
                    extras.putBoolean("isWaitingAllowed", true);
                    LessonOnlineManager.m41732W3(getApplicationContext()).m41873G5();
                    C11442b.m43899f(this, extras);
                }
                finish();
                return;
            }
            if (C11350s1.m43558b0(AccountManager.m97946E().m97969F().getPuid())) {
                return;
            }
            m42772x5();
        }
    }
}
