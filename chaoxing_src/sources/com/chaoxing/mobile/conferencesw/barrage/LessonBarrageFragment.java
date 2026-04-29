package com.chaoxing.mobile.conferencesw.barrage;

import android.os.Bundle;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.p217ui.SmileFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import com.chaoxing.mobile.conferencesw.barrage.C11235a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.hyphenate.EMCallBack;
import com.hyphenate.EMMessageListener;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessagePinInfo;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.Iterator;
import java.util.List;
import p638hy.C33716a;
import p638hy.C33720e;
import p740le.C37443h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class LessonBarrageFragment extends BaseFragment2 implements View.OnClickListener {

    /* renamed from: A */
    public static final String f38044A = "LessonBarrageFragment";

    /* renamed from: B */
    public static final String f38045B = "message_form_name";

    /* renamed from: C */
    public static final String f38046C = "chat_id";

    /* renamed from: D */
    public static final int f38047D = 6;

    /* renamed from: i */
    public ImageView f38048i;

    /* renamed from: j */
    public ImageView f38049j;

    /* renamed from: k */
    public ImageView f38050k;

    /* renamed from: l */
    public TextView f38051l;

    /* renamed from: m */
    public TextView f38052m;

    /* renamed from: n */
    public LinearLayout f38053n;

    /* renamed from: o */
    public LinearLayout f38054o;

    /* renamed from: p */
    public RelativeLayout f38055p;

    /* renamed from: q */
    public EditText f38056q;

    /* renamed from: r */
    public View f38057r;

    /* renamed from: s */
    public SmileFragment f38058s;

    /* renamed from: t */
    public LinearLayout f38059t;

    /* renamed from: u */
    public NestedScrollView f38060u;

    /* renamed from: v */
    public EMMessageListener f38061v = new C11228b();

    /* renamed from: w */
    public C11235a f38062w;

    /* renamed from: x */
    public boolean f38063x;

    /* renamed from: y */
    public InterfaceC11234h f38064y;

    /* renamed from: z */
    public boolean f38065z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$a */
    public class ViewOnTouchListenerC11227a implements View.OnTouchListener {
        public ViewOnTouchListenerC11227a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view1, MotionEvent motionEvent) {
            return LessonBarrageFragment.this.m42975M9(view1, motionEvent);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$b */
    public class C11228b implements EMMessageListener {
        public C11228b() {
        }

        @Override // com.hyphenate.EMMessageListener
        public void onCmdMessageReceived(List<EMMessage> messages) {
            Iterator<EMMessage> it = messages.iterator();
            while (it.hasNext()) {
                LessonBarrageFragment.this.m42965A9(it.next());
            }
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
        public void onMessageReceived(List<EMMessage> messages) {
            for (EMMessage eMMessage : messages) {
                if (LessonBarrageFragment.this.m42968E9(eMMessage)) {
                    LessonBarrageFragment.this.m42982w9(eMMessage);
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
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$c */
    public class RunnableC11229c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ EMMessage val$message;

        public RunnableC11229c(final EMMessage val$message) {
            this.val$message = val$message;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!LessonBarrageFragment.this.isAdded()) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int childCount = LessonBarrageFragment.this.f38059t.getChildCount();
            if (childCount >= 6) {
                LessonBarrageFragment.this.f38059t.removeViews(0, childCount - 6);
            }
            LessonBarrageFragment.this.f38059t.addView(LessonBarrageFragment.this.m42984y9(this.val$message));
            C6784m.m24779o(LessonBarrageFragment.this.f38059t, true);
            LessonBarrageFragment.this.f38060u.post(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.barrage.f
                @Override // java.lang.Runnable
                public final void run() {
                    LessonBarrageFragment.this.f38060u.fullScroll(130);
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$d */
    public class AnimationAnimationListenerC11230d implements Animation.AnimationListener {

        /* renamed from: a */
        public final /* synthetic */ View f38068a;

        public AnimationAnimationListenerC11230d(final View val$inflate) {
            this.f38068a = val$inflate;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            LessonBarrageFragment.this.f38059t.removeView(this.f38068a);
            if (LessonBarrageFragment.this.f38059t.getChildCount() == 0) {
                C6784m.m24779o(LessonBarrageFragment.this.f38059t, false);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$e */
    public class RunnableC11231e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC11231e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LessonBarrageFragment.this.m42972J9(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$f */
    public class C11232f implements EMCallBack {

        /* renamed from: a */
        public final /* synthetic */ EMMessage f38070a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$f$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                LessonBarrageFragment.this.f38056q.setText("");
                LessonBarrageFragment.this.f38056q.setEnabled(true);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C11232f(final EMMessage val$message) {
            this.f38070a = val$message;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            LessonBarrageFragment.this.f38056q.setEnabled(true);
            if (code == 602) {
                LessonBarrageFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.barrage.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        C6518a.m23606k(LessonBarrageFragment.this.getContext(), "你不在该群聊").m23623s();
                    }
                });
            }
            C6335d.m22919d().m23008u().mo22907e(LessonBarrageFragment.f38044A, code + "sendText onError = " + error);
        }

        @Override // com.hyphenate.EMCallBack
        public /* synthetic */ void onProgress(int i11, String str) {
            C33716a.m136556a(this, i11, str);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(LessonBarrageFragment.f38044A, "sendText onSuccess");
            LessonBarrageFragment.this.m42982w9(this.f38070a);
            LessonBarrageFragment.this.m22178i9().postDelayed(new a(), 100L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$g */
    public class C11233g implements InterfaceC9915k3 {
        public C11233g() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: D4 */
        public C9922m mo29751D4() {
            return new C9922m(PageType.DEFAULT, null);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            LessonBarrageFragment.this.m42971I9(smileData);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: F1 */
        public void mo29754F1(int operation) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: i3 */
        public void mo29784i3(ExpressionInfo expressionInfo) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: K */
        public void mo29763K() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: f6 */
        public void mo29781f6(CharSequence text, ChatMsgReply chatMsgReply, InterfaceC24110v operable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.barrage.LessonBarrageFragment$h */
    public interface InterfaceC11234h {
        /* renamed from: a */
        void mo42736a(boolean show);
    }

    /* renamed from: B9 */
    private void m42953B9() {
        m42976N9(false);
        m42955T9(C8717g0.m33290k1(EMClient.getInstance().groupManager().getGroup(m42983x9())));
    }

    /* renamed from: K9 */
    public final void m42973K9() {
        boolean z11 = true;
        try {
            if (getActivity().getResources().getConfiguration().orientation != 1) {
                z11 = false;
            }
        } catch (Exception unused) {
        }
        if (isAdded()) {
            C6784m.m24778n(this.f38053n, this.f38065z ? z11 ? 4 : 8 : 0);
        }
    }

    /* renamed from: F9 */
    public static LessonBarrageFragment m42954F9(String chatID) {
        LessonBarrageFragment lessonBarrageFragment = new LessonBarrageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("chat_id", chatID);
        lessonBarrageFragment.setArguments(bundle);
        return lessonBarrageFragment;
    }

    private void initView(View view) {
        this.f38054o = (LinearLayout) view.findViewById(C8207R.id.ll_input_content);
        this.f38048i = (ImageView) view.findViewById(C8207R.id.iv_check_input);
        this.f38051l = (TextView) view.findViewById(C8207R.id.tv_input);
        this.f38053n = (LinearLayout) view.findViewById(C8207R.id.ll_input);
        this.f38055p = (RelativeLayout) view.findViewById(C8207R.id.rl_input);
        this.f38050k = (ImageView) view.findViewById(C8207R.id.iv_emoji1);
        this.f38049j = (ImageView) view.findViewById(C8207R.id.iv_emoji);
        this.f38056q = (EditText) view.findViewById(C8207R.id.et_input);
        this.f38059t = (LinearLayout) view.findViewById(C8207R.id.ll_message);
        this.f38057r = view.findViewById(C8207R.id.emoji_view);
        this.f38060u = (NestedScrollView) view.findViewById(C8207R.id.scrollView);
        this.f38052m = (TextView) view.findViewById(C8207R.id.tv_send);
        this.f38049j.setOnClickListener(this);
        this.f38050k.setOnClickListener(this);
        this.f38051l.setOnClickListener(this);
        this.f38052m.setOnClickListener(this);
        this.f38048i.setOnClickListener(this);
        this.f38060u.setOnTouchListener(new ViewOnTouchListenerC11227a());
        this.f38056q.setOnTouchListener(new View.OnTouchListener() { // from class: com.chaoxing.mobile.conferencesw.barrage.d
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return LessonBarrageFragment.m42959q9(this.f38086a, view2, motionEvent);
            }
        });
        EMClient.getInstance().chatManager().addMessageListener(this.f38061v);
    }

    /* renamed from: C9 */
    public final void m42966C9() {
        if (this.f38058s == null) {
            SmileFragment smileFragment = new SmileFragment();
            this.f38058s = smileFragment;
            smileFragment.m37896q9(new C11233g());
            getChildFragmentManager().beginTransaction().replace(C8207R.id.emoji_view, this.f38058s).commitAllowingStateLoss();
        }
    }

    /* renamed from: D9 */
    public boolean m42967D9() {
        LinearLayout linearLayout = this.f38053n;
        return linearLayout != null && linearLayout.getVisibility() == 0;
    }

    /* renamed from: I9 */
    public void m42971I9(SmileUtils.C10002a smileData) {
        try {
            if ("[del]".equals(smileData.f33455a)) {
                this.f38056q.onKeyDown(67, new KeyEvent(0, 67));
                return;
            }
            int selectionStart = this.f38056q.getSelectionStart();
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(this.f26984e, smileData, 20);
            Editable editableText = this.f38056q.getEditableText();
            if (selectionStart >= 0 && selectionStart < editableText.length()) {
                editableText.insert(selectionStart, smiledTextByIconSize);
                return;
            }
            editableText.append((CharSequence) smiledTextByIconSize);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22935D("clickSmile = " + e11);
        }
    }

    /* renamed from: L9 */
    public void m42974L9(boolean show) {
        if (this.f38063x == show) {
            return;
        }
        this.f38063x = show;
        C6784m.m24779o(this.f38057r, false);
        if (!show) {
            C6784m.m24779o(this.f38053n, true);
            C6784m.m24779o(this.f38055p, false);
            C37443h.m153810a(this.f38056q);
            InterfaceC11234h interfaceC11234h = this.f38064y;
            if (interfaceC11234h != null) {
                interfaceC11234h.mo42736a(false);
                return;
            }
            return;
        }
        C6784m.m24779o(this.f38053n, false);
        C6784m.m24779o(this.f38055p, true);
        C37443h.m153811b(this.f38056q);
        EditText editText = this.f38056q;
        if (editText != null) {
            editText.requestFocus();
        }
        InterfaceC11234h interfaceC11234h2 = this.f38064y;
        if (interfaceC11234h2 != null) {
            interfaceC11234h2.mo42736a(true);
        }
    }

    /* renamed from: N9 */
    public final void m42976N9(boolean open) {
        if (this.f38054o == null) {
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f38044A, "openCloseInputTip = " + open);
        if (open) {
            C6784m.m24779o(this.f38054o, false);
            this.f38048i.setImageResource(C25727R.drawable.arrow_right);
        } else {
            C6784m.m24779o(this.f38054o, true);
            this.f38048i.setImageResource(C25727R.drawable.arrow_left);
        }
    }

    /* renamed from: O9 */
    public final void m42977O9(EMMessage message) {
        if (message == null) {
            return;
        }
        message.setUnread(false);
        EMClient.getInstance().chatManager().updateMessage(message);
    }

    /* renamed from: P9 */
    public final void m42978P9() {
        if (this.f38061v != null) {
            C6335d.m22919d().m23008u().mo22909i(f38044A, "removeMessageListener");
            EMClient.getInstance().chatManager().removeMessageListener(this.f38061v);
        }
    }

    /* renamed from: R9 */
    public void m42980R9(InterfaceC11234h listener) {
        this.f38064y = listener;
    }

    /* renamed from: S9 */
    public void m42981S9(boolean isFullScreen) {
        this.f38065z = isFullScreen;
        m42973K9();
    }

    /* renamed from: z9 */
    public final SpannableStringBuilder m42985z9(String tag, @ColorInt int color) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tag);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, tag.length(), 33);
        return spannableStringBuilder;
    }

    /* renamed from: T9 */
    private void m42955T9(final boolean isSilent) {
        C6335d.m22919d().m23008u().mo22909i(f38044A, "silentTalk = " + isSilent);
        final UserStatusData userStatusDataM43568B = C11350s1.m43545A().m43568B();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.conferencesw.barrage.e
                @Override // java.lang.Runnable
                public final void run() {
                    LessonBarrageFragment.m42958p9(this.f38087a, isSilent, userStatusDataM43568B);
                }
            });
        }
    }

    /* renamed from: n9 */
    public static /* synthetic */ void m42956n9(LessonBarrageFragment lessonBarrageFragment, SmileUtils.C10002a c10002a) {
        lessonBarrageFragment.m42971I9(c10002a);
        lessonBarrageFragment.m42970H9();
    }

    /* renamed from: o9 */
    public static /* synthetic */ void m42957o9(LessonBarrageFragment lessonBarrageFragment, View view) {
        lessonBarrageFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        lessonBarrageFragment.m42974L9(false);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: p9 */
    public static /* synthetic */ void m42958p9(LessonBarrageFragment lessonBarrageFragment, boolean z11, UserStatusData userStatusData) {
        lessonBarrageFragment.getClass();
        if (z11 && userStatusData != null && C11350s1.m43553V(userStatusData.getRole())) {
            C6784m.m24779o(lessonBarrageFragment.f38049j, false);
            C6784m.m24777m(lessonBarrageFragment.f38051l, lessonBarrageFragment.getString(C8207R.string.message_has_silent));
            lessonBarrageFragment.f38051l.setOnClickListener(null);
            lessonBarrageFragment.f38051l.setTextColor(lessonBarrageFragment.getResources().getColor(C8207R.color.color_4dffffff));
            lessonBarrageFragment.m42974L9(false);
            return;
        }
        C6784m.m24779o(lessonBarrageFragment.f38049j, true);
        lessonBarrageFragment.f38051l.setOnClickListener(lessonBarrageFragment);
        lessonBarrageFragment.f38051l.setTextColor(lessonBarrageFragment.getResources().getColor(C8207R.color.color_bfffffff));
        C6784m.m24776l(lessonBarrageFragment.f38051l, lessonBarrageFragment.getText(C8207R.string.course_online_say_something));
    }

    /* renamed from: q9 */
    public static /* synthetic */ boolean m42959q9(LessonBarrageFragment lessonBarrageFragment, View view, MotionEvent motionEvent) {
        lessonBarrageFragment.getClass();
        if (motionEvent.getAction() == 0) {
            C6335d.m22919d().m23008u().mo22909i(f38044A, "setOnTouchListener = " + view);
            if (view == lessonBarrageFragment.f38056q) {
                lessonBarrageFragment.m42974L9(true);
                return false;
            }
            return false;
        }
        return false;
    }

    /* renamed from: A9 */
    public void m42965A9(EMMessage message) {
        if (C8560b.f28096d.equals(((EMCmdMessageBody) message.getBody()).action()) && message.getChatType() == EMMessage.ChatType.GroupChat) {
            try {
                String to2 = message.getTo();
                int intAttribute = message.getIntAttribute(NotificationCompat.GROUP_KEY_SILENT);
                if (TextUtils.equals(to2, m42983x9())) {
                    boolean z11 = true;
                    if (intAttribute != 1) {
                        z11 = false;
                    }
                    m42955T9(z11);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: E9 */
    public boolean m42968E9(EMMessage emMessage) {
        if (TextUtils.equals(m42983x9(), C8717g0.m33271e0(emMessage))) {
            return true;
        }
        return false;
    }

    /* renamed from: G9 */
    public final void m42969G9() {
        C6335d.m22919d().m23008u().mo22909i(f38044A, "onClickEmojiTip = ");
        if (this.f38062w == null) {
            C11235a c11235a = new C11235a(getContext());
            this.f38062w = c11235a;
            c11235a.m42992e(new C11235a.c() { // from class: com.chaoxing.mobile.conferencesw.barrage.b
                @Override // com.chaoxing.mobile.conferencesw.barrage.C11235a.c
                /* renamed from: a */
                public final void mo42995a(SmileUtils.C10002a c10002a) {
                    LessonBarrageFragment.m42956n9(this.f38084a, c10002a);
                }
            });
        }
        this.f38062w.m42993f(this.f38053n);
    }

    /* renamed from: H9 */
    public final void m42970H9() {
        C6335d.m22919d().m23008u().mo22909i(f38044A, "onClickSend = ");
        m42979Q9(this.f38056q.getText());
    }

    /* renamed from: J9 */
    public void m42972J9(boolean show) {
        C6335d.m22919d().m23008u().mo22909i(f38044A, "onEmojiViewSHowHide = " + show);
        m42966C9();
        C6784m.m24779o(this.f38053n, false);
        if (show) {
            this.f38063x = true;
            C6784m.m24779o(this.f38055p, true);
            InterfaceC11234h interfaceC11234h = this.f38064y;
            if (interfaceC11234h != null) {
                interfaceC11234h.mo42736a(true);
            }
            C6784m.m24779o(this.f38057r, true);
            return;
        }
        C6784m.m24779o(this.f38057r, false);
    }

    /* renamed from: M9 */
    public boolean m42975M9(View view1, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && view1 != this.f38055p && view1 != this.f38050k && view1 != this.f38056q && view1 != this.f38052m) {
            m42974L9(false);
        }
        return false;
    }

    /* renamed from: Q9 */
    public void m42979Q9(CharSequence content) {
        String string = content.toString();
        if (TextUtils.isEmpty(string.trim())) {
            C6518a.m23606k(getContext(), "不能发送空白消息").m23623s();
            return;
        }
        if (TextUtils.isEmpty(m42983x9())) {
            C6335d.m22919d().m23008u().mo22907e(f38044A, "sendText isEmpty mChatId");
            return;
        }
        m42974L9(false);
        this.f38056q.setEnabled(false);
        EMMessage eMMessageCreateTextSendMessage = EMMessage.createTextSendMessage(string, m42983x9());
        eMMessageCreateTextSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        eMMessageCreateTextSendMessage.setAttribute(f38045B, AccountManager.m97946E().m97969F().getName());
        eMMessageCreateTextSendMessage.setMessageStatusCallback(new C11232f(eMMessageCreateTextSendMessage));
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateTextSendMessage);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int id2 = view.getId();
        if (id2 == C8207R.id.tv_send) {
            m42970H9();
        } else {
            boolean z11 = true;
            if (id2 == C8207R.id.tv_input) {
                m42974L9(true);
            } else if (id2 == C8207R.id.iv_check_input) {
                if (this.f38054o.getVisibility() != 0) {
                    z11 = false;
                }
                m42976N9(z11);
            } else if (id2 == C8207R.id.iv_emoji) {
                m42969G9();
            } else if (id2 == C8207R.id.iv_emoji1) {
                C37443h.m153810a(this.f38056q);
                m22178i9().postDelayed(new RunnableC11231e(), 100L);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getArguments();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_lesson_barrage, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m42978P9();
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
        m42953B9();
    }

    /* renamed from: w9 */
    public final void m42982w9(EMMessage message) {
        try {
            if (getActivity() == null) {
                m42978P9();
            } else {
                getActivity().runOnUiThread(new RunnableC11229c(message));
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f38044A, "addMessageToView e= " + e11);
        }
    }

    /* renamed from: x9 */
    public String m42983x9() {
        return LessonOnlineManager.m41732W3(getContext()).m42167p3();
    }

    /* renamed from: y9 */
    public final View m42984y9(EMMessage emMessage) {
        View viewInflate = getActivity().getLayoutInflater().inflate(C8207R.layout.item_lesson_barrage_adapter, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(C8207R.id.tv_message);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String stringAttribute = emMessage.getStringAttribute(f38045B, "");
        if (TextUtils.isEmpty(stringAttribute)) {
            ContactPersonInfo contactPersonInfoM33861Y0 = C8768q1.m33733O0(getContext()).m33861Y0(emMessage.getFrom(), true);
            if (contactPersonInfoM33861Y0 != null) {
                stringAttribute = contactPersonInfoM33861Y0.getName();
            } else {
                stringAttribute = emMessage.getFrom();
            }
        }
        if (!TextUtils.isEmpty(stringAttribute)) {
            spannableStringBuilder = m42985z9(stringAttribute + "：", getContext().getResources().getColor(C8207R.color.blue_0099ff));
        }
        C6784m.m24776l(viewFindViewById, spannableStringBuilder.append((CharSequence) SmileUtils.getSmiledText(getContext(), (CharSequence) C8768q1.m33732N0().m33843R0(emMessage, null, false), true)));
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(3000L);
        alphaAnimation.setStartOffset(5000L);
        alphaAnimation.setAnimationListener(new AnimationAnimationListenerC11230d(viewInflate));
        viewInflate.startAnimation(alphaAnimation);
        viewInflate.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.conferencesw.barrage.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LessonBarrageFragment.m42957o9(this.f38085a, view);
            }
        });
        return viewInflate;
    }
}
