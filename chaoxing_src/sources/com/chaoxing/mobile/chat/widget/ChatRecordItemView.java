package com.chaoxing.mobile.chat.widget;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import ax.C2815a;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.android.file.UriFile;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.C6759c;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.ChatMessageTip;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.PlaceText;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.bean.ChatMsgBody;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.CxAiBean;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.bean.JieLongBean;
import com.chaoxing.mobile.chat.bean.MsgMarkInfo;
import com.chaoxing.mobile.chat.bean.TextMixingBean;
import com.chaoxing.mobile.chat.manager.C8683a;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8727i0;
import com.chaoxing.mobile.chat.manager.C8729i2;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8775r3;
import com.chaoxing.mobile.chat.manager.C8782t0;
import com.chaoxing.mobile.chat.manager.C8799w2;
import com.chaoxing.mobile.chat.manager.C8804x2;
import com.chaoxing.mobile.chat.manager.C8815z3;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.p217ui.ChatMessageBigTextActivity;
import com.chaoxing.mobile.chat.p217ui.GroupMsgReadersActivity;
import com.chaoxing.mobile.chat.util.C10006b0;
import com.chaoxing.mobile.chat.util.C10012e0;
import com.chaoxing.mobile.chat.util.C10013f;
import com.chaoxing.mobile.chat.util.C10025l;
import com.chaoxing.mobile.chat.util.C10031p;
import com.chaoxing.mobile.chat.util.C10032q;
import com.chaoxing.mobile.chat.util.C10033r;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.chat.widget.AutoVideoView;
import com.chaoxing.mobile.chat.widget.ChatRecordItemView;
import com.chaoxing.mobile.chat.widget.textview.C10249e;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeSettingsActivity;
import com.chaoxing.mobile.util.C22764e;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.mobile.util.C22789q0;
import com.chaoxing.mobile.util.C22799v0;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24067f;
import com.chaoxing.study.contacts.C24201q;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMImageMessageBody;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMessageBody;
import com.hyphenate.chat.EMTextMessageBody;
import com.hyphenate.chat.EMVoiceMessageBody;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.greenrobot.eventbus.EventBus;
import p005a4.InterfaceC0070f;
import p1062wu.C41236a;
import p1063wv.C41243d;
import p1144z3.AbstractC41861n;
import p514df.C32553h0;
import p693js.C35189c;
import p899qv.C39327a;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChatRecordItemView extends LinearLayout {

    /* renamed from: Q */
    public static final String f33644Q = "ChatRecordItemView";

    /* renamed from: R */
    public static final String f33645R = "LONG_CLICK_FOR_NO_VALID";

    /* renamed from: S */
    public static Executor f33646S = C10881c.m41482b(5, 8, 10);

    /* renamed from: A */
    public ViewStub f33647A;

    /* renamed from: B */
    public View f33648B;

    /* renamed from: C */
    public View f33649C;

    /* renamed from: D */
    public Context f33650D;

    /* renamed from: E */
    public CheckBox f33651E;

    /* renamed from: F */
    public boolean f33652F;

    /* renamed from: G */
    public MsgMarkInfo f33653G;

    /* renamed from: H */
    public InterfaceC8612c f33654H;

    /* renamed from: I */
    public boolean f33655I;

    /* renamed from: J */
    public View f33656J;

    /* renamed from: K */
    public boolean f33657K;

    /* renamed from: L */
    public final View.OnLayoutChangeListener f33658L;

    /* renamed from: M */
    public final C22789q0.b f33659M;

    /* renamed from: N */
    public C10249e f33660N;

    /* renamed from: O */
    public TextView f33661O;

    /* renamed from: P */
    public InterfaceC10072i0 f33662P;

    /* renamed from: a */
    public C8559a f33663a;

    /* renamed from: b */
    public EMMessage f33664b;

    /* renamed from: c */
    public Attachment f33665c;

    /* renamed from: d */
    public ViewGroup f33666d;

    /* renamed from: e */
    public TextView f33667e;

    /* renamed from: f */
    public TextView f33668f;

    /* renamed from: g */
    public TextView f33669g;

    /* renamed from: h */
    public TextView f33670h;

    /* renamed from: i */
    public TextView f33671i;

    /* renamed from: j */
    public ImageView f33672j;

    /* renamed from: k */
    public ImageView f33673k;

    /* renamed from: l */
    public TextView f33674l;

    /* renamed from: m */
    public TextView f33675m;

    /* renamed from: n */
    public TextView f33676n;

    /* renamed from: o */
    public ImageView f33677o;

    /* renamed from: p */
    public ProgressBar f33678p;

    /* renamed from: q */
    public RobotAnswerMessageView f33679q;

    /* renamed from: r */
    public TextMessageView f33680r;

    /* renamed from: s */
    public TextListMessageView f33681s;

    /* renamed from: t */
    public ImageTextMessageView f33682t;

    /* renamed from: u */
    public VoiceMessageView f33683u;

    /* renamed from: v */
    public VoiceTextMessageView f33684v;

    /* renamed from: w */
    public ImageMessageView f33685w;

    /* renamed from: x */
    public VideoMessageView f33686x;

    /* renamed from: y */
    public AttachmentMessageView f33687y;

    /* renamed from: z */
    public ViewGroup f33688z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$a */
    public class C10055a extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ PlaceText f33689a;

        public C10055a(final PlaceText val$placeText) {
            this.f33689a = val$placeText;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            HashMap<String, String> mapMo32472G2;
            NBSActionInstrumentation.onClickEventEnter(widget);
            widget.setBackgroundColor(ChatRecordItemView.this.getContext().getResources().getColor(R.color.transparent));
            C22789q0.b bVar = ChatRecordItemView.this.f33659M;
            if (bVar.f84203a) {
                bVar.f84203a = false;
            } else {
                HashMap map = new HashMap();
                if (ChatRecordItemView.this.f33654H != null && (mapMo32472G2 = ChatRecordItemView.this.f33654H.mo32472G2(ChatRecordItemView.this.f33664b, this.f33689a.getUrl())) != null) {
                    map.putAll(mapMo32472G2);
                }
                C22799v0.m91525g(ChatRecordItemView.this.getContext(), this.f33689a.getUrl(), ChatRecordItemView.this.f33659M.mo38477a(), map);
            }
            ChatRecordItemView.this.f33659M.mo38480d(this.f33689a.getUrl());
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setColor(-16776961);
            ds2.setUnderlineText(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$a0 */
    public class ViewOnClickListenerC10056a0 implements View.OnClickListener {
        public ViewOnClickListenerC10056a0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (!"course_user_id".equals(ChatRecordItemView.this.f33664b.getFrom())) {
                if (ChatRecordItemView.this.f33654H != null) {
                    ChatRecordItemView.this.f33654H.mo32488j8(ChatRecordItemView.this.f33664b.getFrom());
                } else {
                    ChatRecordItemView.this.getContext().startActivity(C24702w.m101055b(ChatRecordItemView.this.getContext(), null, ChatRecordItemView.this.f33664b.getFrom()));
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$b */
    public class C10057b extends C22789q0.b {
        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: a */
        public boolean mo38477a() {
            return true;
        }

        public C10057b() {
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: b */
        public void mo38478b(String email) {
            C10012e0.m38214f(ChatRecordItemView.this.getContext(), email);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: c */
        public void mo38479c(String phone) throws Resources.NotFoundException {
            C10012e0.m38215g(ChatRecordItemView.this.getRootView(), phone);
        }

        @Override // com.chaoxing.mobile.util.C22789q0.b
        /* renamed from: d */
        public void mo38480d(String url) {
            C6335d.m22919d().mo22935D("onClickUrl...");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$b0 */
    public class ViewOnClickListenerC10058b0 implements View.OnClickListener {
        public ViewOnClickListenerC10058b0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRecordItemView.this.getContext().startActivity(C24702w.m101055b(ChatRecordItemView.this.getContext(), null, ChatRecordItemView.this.f33664b.getFrom()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$c */
    public class C10059c implements C10249e.j {
        public C10059c() {
        }

        /* renamed from: g */
        public final String m38487g() {
            if (ChatRecordItemView.this.f33661O != null) {
                return ChatRecordItemView.this.f33661O.getText().toString();
            }
            return null;
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        public void onDismiss() {
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32474M5();
            }
            ChatRecordItemView.this.f33659M.f84204b = false;
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: a */
        public void mo38481a() {
            C6335d.m22919d().mo22909i(ChatRecordItemView.f33644Q, "--onDismissCustomPop-");
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32474M5();
            }
            ChatRecordItemView.this.f33659M.f84204b = false;
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: b */
        public void mo38482b(String url) {
            C6335d.m22919d().mo22935D("--onClickUrl-");
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: d */
        public void mo38484d() {
            C6335d.m22919d().mo22909i(ChatRecordItemView.f33644Q, "--onSelectAllShowCustomPop-");
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(ChatRecordItemView.this.f33680r, ChatRecordItemView.this.f33664b, null);
            }
            ChatRecordItemView.this.f33659M.f84204b = true;
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: e */
        public void mo38485e(CharSequence content) {
            C6335d.m22919d().mo22909i(ChatRecordItemView.f33644Q, "--onTextSelected-");
            if (ChatRecordItemView.this.f33664b != null && content != null) {
                ChatRecordItemView.this.f33664b.setAttribute(C10217h.f34604p, content.toString());
                ChatRecordItemView.this.f33664b.setAttribute(C10217h.f34605q, m38487g());
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: f */
        public void mo38486f() {
            C6335d.m22919d().mo22909i(ChatRecordItemView.f33644Q, "--onReset-");
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32474M5();
            }
            ChatRecordItemView.this.f33659M.f84204b = false;
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        public void onLongClick(View v11) {
        }

        @Override // com.chaoxing.mobile.chat.widget.textview.C10249e.j
        /* renamed from: c */
        public void mo38483c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$c0 */
    public class C10060c0 extends C2815a<ArrayList<AtToInfo>> {
        public C10060c0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$d */
    public class RunnableC10061d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC10061d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.notifyDataSetChanged();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$d0 */
    public class ViewOnClickListenerC10062d0 implements View.OnClickListener {
        public ViewOnClickListenerC10062d0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(ChatRecordItemView.this.getContext(), (Class<?>) GroupMsgReadersActivity.class);
            intent.putExtra("groupId", ChatRecordItemView.this.f33664b.getTo());
            intent.putExtra(RemoteMessageConst.MSGID, ChatRecordItemView.this.f33664b.getMsgId());
            ChatRecordItemView.this.getContext().startActivity(intent);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$e */
    public class ViewOnClickListenerC10063e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33697a;

        public ViewOnClickListenerC10063e(final String val$msgId) {
            this.f33697a = val$msgId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32477R1(this.f33697a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$e0 */
    public class ViewOnClickListenerC10064e0 implements View.OnClickListener {
        public ViewOnClickListenerC10064e0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRecordItemView.this.m38455b0();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$f */
    public class ViewOnClickListenerC10065f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33700a;

        public ViewOnClickListenerC10065f(final String val$msgId) {
            this.f33700a = val$msgId;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32477R1(this.f33700a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$f0 */
    public class DialogInterfaceOnClickListenerC10066f0 implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC10066f0() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C6784m.m24778n(ChatRecordItemView.this.f33678p, 0);
            C6784m.m24778n(ChatRecordItemView.this.f33672j, 8);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33664b.setMsgTime(System.currentTimeMillis());
                ChatRecordItemView.this.f33664b.setAttribute("isReSend", true);
                if (ChatRecordItemView.this.f33664b.getType() != EMMessage.Type.IMAGE) {
                    ChatRecordItemView.this.f33654H.mo32473I6(ChatRecordItemView.this.f33664b, true);
                } else {
                    ChatRecordItemView.this.f33664b.setStatus(EMMessage.Status.INPROGRESS);
                    ChatRecordItemView.this.f33654H.mo32484b4(null, ChatRecordItemView.this.f33664b, true);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$g */
    public class ViewOnClickListenerC10067g implements View.OnClickListener {
        public ViewOnClickListenerC10067g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            EventBus.getDefault().post(new C32553h0(ChatRecordItemView.this.getContext()));
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$g0 */
    public class ViewOnClickListenerC10068g0 implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f33704a;

        public ViewOnClickListenerC10068g0(final boolean val$isCustomerServiceMessage) {
            this.f33704a = val$isCustomerServiceMessage;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (C22764e.m91327a(v11)) {
                if (this.f33704a) {
                    ChatRecordItemView chatRecordItemView = ChatRecordItemView.this;
                    ChatRecordItemView.this.m38454a0(chatRecordItemView.m38475y(chatRecordItemView.f33664b));
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                ChatRecordItemView chatRecordItemView2 = ChatRecordItemView.this;
                chatRecordItemView2.m38454a0(chatRecordItemView2.f33680r.f34290a.getText().toString());
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$h */
    public class ViewOnLongClickListenerC10069h implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10069h() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(ChatRecordItemView.this.f33680r, ChatRecordItemView.this.f33664b, null);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$h0 */
    public class C10070h0 implements EMCallBack {

        /* renamed from: a */
        public EMMessage f33707a;

        /* renamed from: b */
        public String f33708b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$h0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRecordItemView.this.f33678p.setVisibility(8);
                ChatRecordItemView.this.f33654H.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$h0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ int val$code;

            public b(final int val$code) {
                this.val$code = val$code;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRecordItemView.this.f33678p.setVisibility(8);
                if (this.val$code != 403) {
                    ChatRecordItemView.this.f33654H.notifyDataSetChanged();
                } else {
                    File file = new File(C3030c.m4697f(C10070h0.this.f33708b));
                    C10070h0 c10070h0 = C10070h0.this;
                    ChatRecordItemView.this.m38457d0(file, c10070h0.f33708b);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10070h0(EMMessage emMessage, String url) {
            this.f33707a = emMessage;
            this.f33708b = url;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(final int code, String message) {
            this.f33707a.setStatus(EMMessage.Status.FAIL);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.getHandler().post(new b(code));
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            this.f33707a.setStatus(EMMessage.Status.SUCCESS);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.getHandler().post(new a());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$i */
    public class C10071i extends ClickableSpan {

        /* renamed from: a */
        public final /* synthetic */ String f33710a;

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            ds2.setUnderlineText(false);
        }

        public C10071i(final String val$dragonPreviewUrl) {
            this.f33710a = val$dragonPreviewUrl;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            if (!TextUtils.isEmpty(this.f33710a) && ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32482Z2(2, "", this.f33710a);
            } else {
                ChatRecordItemView chatRecordItemView = ChatRecordItemView.this;
                InterfaceC10072i0 interfaceC10072i0 = chatRecordItemView.f33662P;
                if (interfaceC10072i0 != null) {
                    interfaceC10072i0.mo38021b(chatRecordItemView.f33664b.getMsgId());
                }
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$i0 */
    public interface InterfaceC10072i0 {
        /* renamed from: a */
        boolean mo38020a(String magId);

        /* renamed from: b */
        void mo38021b(String magId);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$j */
    public class C10073j extends C2815a<List<TextMixingBean>> {
        public C10073j() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$j0 */
    public class C10074j0 implements EMCallBack {

        /* renamed from: a */
        public EMMessage f33713a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$j0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRecordItemView.this.f33678p.setVisibility(8);
                ChatRecordItemView.this.f33654H.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$j0$b */
        public class b implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                ChatRecordItemView.this.f33678p.setVisibility(8);
                ChatRecordItemView.this.f33654H.notifyDataSetChanged();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C10074j0(EMMessage emMessage) {
            this.f33713a = emMessage;
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String message) {
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.getHandler().post(new b());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.getHandler().post(new a());
            }
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$k */
    public class C10075k implements ChatMessageTip.InterfaceC8546n {
        public C10075k() {
        }

        @Override // com.chaoxing.mobile.chat.ChatMessageTip.InterfaceC8546n
        /* renamed from: a */
        public void mo32310a() {
            if (ChatRecordItemView.this.f33654H != null) {
                ContactPersonInfo contactPersonInfoM32635D0 = ChatRecordItemView.this.f33654H.mo32492o5() != null ? ChatRecordItemView.this.f33654H.mo32492o5().m32635D0(ChatRecordItemView.this.f33664b.getFrom()) : C24201q.m98625c().m98629e(ChatRecordItemView.this.f33664b.getFrom());
                if (contactPersonInfoM32635D0 == null) {
                    C6335d.m22919d().mo22954v("setTipMsg onClickReportUser error");
                } else {
                    ChatRecordItemView chatRecordItemView = ChatRecordItemView.this;
                    chatRecordItemView.m38456c0(chatRecordItemView.f33650D, "user", contactPersonInfoM32635D0.getPuid());
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$l */
    public class ViewOnLongClickListenerC10076l implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10076l() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, null);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$m */
    public class ViewOnClickListenerC10077m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33717a;

        public ViewOnClickListenerC10077m(final String val$temp_video_path) {
            this.f33717a = val$temp_video_path;
        }

        /* renamed from: a */
        public static /* synthetic */ void m38489a(ViewOnClickListenerC10077m viewOnClickListenerC10077m, String str, UriFile uriFile) {
            Uri uri;
            if (uriFile == null) {
                viewOnClickListenerC10077m.getClass();
                return;
            }
            ChatRecordItemView.this.f33674l.setVisibility(8);
            ChatRecordItemView.this.f33672j.setVisibility(8);
            if (ChatRecordItemView.this.f33654H == null || (uri = Uri.parse(str)) == null) {
                return;
            }
            ChatRecordItemView.this.f33654H.mo32484b4(uri, ChatRecordItemView.this.f33664b, true);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            LiveData<UriFile> liveDataMo22828a = UriFile.factory().mo22841d().mo22828a(C8104e.m30969l().m30979m(), Uri.parse(this.f33717a));
            LifecycleOwner lifecycleOwner = (LifecycleOwner) ChatRecordItemView.this.f33650D;
            final String str = this.f33717a;
            liveDataMo22828a.observe(lifecycleOwner, new Observer() { // from class: com.chaoxing.mobile.chat.widget.u
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    ChatRecordItemView.ViewOnClickListenerC10077m.m38489a(this.f34782a, str, (UriFile) obj);
                }
            });
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$n */
    public class ViewOnLongClickListenerC10078n implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f33719a;

        public ViewOnLongClickListenerC10078n(final Attachment val$attachment) {
            this.f33719a = val$attachment;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, this.f33719a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$o */
    public class ViewOnClickListenerC10079o implements View.OnClickListener {
        public ViewOnClickListenerC10079o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C8815z3.m34339x(ChatRecordItemView.this.getContext(), ChatRecordItemView.this.f33664b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$p */
    public class ViewOnLongClickListenerC10080p implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10080p() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, null);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$q */
    public class ViewOnLongClickListenerC10081q implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33723a;

        public ViewOnLongClickListenerC10081q(final String val$text) {
            this.f33723a = val$text;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            if (ChatRecordItemView.this.f33654H != null) {
                if ("LONG_CLICK_FOR_NO_VALID".equals(this.f33723a)) {
                    ChatRecordItemView.this.f33654H.mo32497x4(ChatRecordItemView.this.f33683u.f34417f, ChatRecordItemView.this.f33664b, "");
                } else {
                    ChatRecordItemView.this.f33654H.mo32497x4(ChatRecordItemView.this.f33683u.f34417f, ChatRecordItemView.this.f33664b, this.f33723a);
                }
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$r */
    public class ViewOnClickListenerC10082r implements View.OnClickListener {
        public ViewOnClickListenerC10082r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C8815z3.m34339x(ChatRecordItemView.this.getContext(), ChatRecordItemView.this.f33664b);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$s */
    public class ViewOnLongClickListenerC10083s implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10083s() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, null);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$t */
    public class ViewOnLongClickListenerC10084t implements View.OnLongClickListener {
        public ViewOnLongClickListenerC10084t() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, null);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$u */
    public class ViewOnClickListenerC10085u implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f33728a;

        /* renamed from: b */
        public final /* synthetic */ String f33729b;

        /* renamed from: c */
        public final /* synthetic */ EMImageMessageBody f33730c;

        public ViewOnClickListenerC10085u(final String val$imageId, final String val$fImagePath, final EMImageMessageBody val$imgBody) {
            this.f33728a = val$imageId;
            this.f33729b = val$fImagePath;
            this.f33730c = val$imgBody;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRecordItemView.this.f33685w.f34157c.setVisibility(8);
            ChatRecordItemView.this.f33685w.f34158d.setVisibility(0);
            C8804x2.m34256h().m34257g(this.f33728a, EMMessage.Status.INPROGRESS.ordinal());
            ChatRecordItemView.this.m38472v(this.f33728a, this.f33729b, this.f33730c.getRemoteUrl());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$v */
    public class ViewOnClickListenerC10086v implements View.OnClickListener {
        public ViewOnClickListenerC10086v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            ChatRecordItemView.this.m38453Z();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$w */
    public class C10087w implements Observer<File> {

        /* renamed from: a */
        public final /* synthetic */ String f33733a;

        public C10087w(final String val$imageId) {
            this.f33733a = val$imageId;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable File file) {
            C8804x2.m34256h().m34257g(this.f33733a, EMMessage.Status.SUCCESS.ordinal());
            if (file != null && ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$x */
    public class ViewOnLongClickListenerC10088x implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ Attachment f33735a;

        public ViewOnLongClickListenerC10088x(final Attachment val$attachment) {
            this.f33735a = val$attachment;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v11) {
            NBSActionInstrumentation.onLongClickEventEnter(v11);
            if (ChatRecordItemView.this.f33654H != null) {
                ChatRecordItemView.this.f33654H.mo32471D2(v11, ChatRecordItemView.this.f33664b, this.f33735a);
                NBSActionInstrumentation.onLongClickEventExit();
                return true;
            }
            NBSActionInstrumentation.onLongClickEventExit();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$y */
    public class C10089y extends AbstractC41861n<Bitmap> {

        /* renamed from: d */
        public final /* synthetic */ File f33737d;

        public C10089y(final File val$filePath) {
            this.f33737d = val$filePath;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(Bitmap resource, InterfaceC0070f<? super Bitmap> transition) throws IOException {
            if (this.f33737d.isFile()) {
                return;
            }
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(this.f33737d));
                resource.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable errorDrawable) {
            super.mo5114o(errorDrawable);
        }
    }

    public ChatRecordItemView(Context context) {
        this(context, null);
        this.f33650D = context;
    }

    /* renamed from: b */
    public static /* synthetic */ void m38408b(ChatRecordItemView chatRecordItemView, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        if (i14 - i12 == i18 - i16) {
            chatRecordItemView.getClass();
            return;
        }
        InterfaceC8612c interfaceC8612c = chatRecordItemView.f33654H;
        if (interfaceC8612c == null || interfaceC8612c.mo32492o5() == null) {
            return;
        }
        chatRecordItemView.f33654H.mo32492o5().m32674Y(chatRecordItemView.f33664b.getMsgId());
    }

    /* renamed from: A */
    public CharSequence m38428A(EMMessage message) {
        String strM24571b;
        if (message == null || message.getChatType() != EMMessage.ChatType.Chat) {
            return null;
        }
        String from = message.getFrom();
        String to2 = message.getTo();
        if (message.direct() == EMMessage.Direct.SEND) {
            strM24571b = C6759c.m24571b(C8207R.string.pcenter_wechat_invate_tag1);
            ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(to2);
            if (contactPersonInfoM98629e != null) {
                to2 = C8768q1.m33759m0(contactPersonInfoM98629e);
            }
        } else {
            ContactPersonInfo contactPersonInfoM98629e2 = C24201q.m98625c().m98629e(from);
            if (contactPersonInfoM98629e2 != null) {
                from = C8768q1.m33759m0(contactPersonInfoM98629e2);
            }
            to2 = C6759c.m24571b(C8207R.string.pcenter_wechat_invate_tag1);
            strM24571b = from;
        }
        return new SpannableString(strM24571b + this.f33650D.getString(C8207R.string.chat_message_shake) + to2);
    }

    /* renamed from: D */
    public final boolean m38431D() {
        try {
            AnswerInfoBean answerInfoBean = (AnswerInfoBean) C41243d.m166798a().m107935r(this.f33664b.ext().get("QAData").toString(), AnswerInfoBean.class);
            if (answerInfoBean == null) {
                return true;
            }
            if (!TextUtils.equals(answerInfoBean.getAnswerType(), C5807m.f17077f) || answerInfoBean.getItems() == null) {
                return false;
            }
            C6335d.m22919d().mo22935D("answerType = MENU");
            this.f33681s.m38861g(this.f33664b.getFrom(), C8717g0.m33298n0(this.f33664b.conversationId()));
            this.f33681s.setVisibility(0);
            this.f33681s.f34290a.setText(answerInfoBean.getAnswer());
            this.f33681s.setChatRecordCallback(this.f33654H);
            this.f33681s.setEMMessage(this.f33664b);
            this.f33681s.setData(answerInfoBean.getItems());
            return true;
        } catch (Exception unused) {
            TextListMessageView textListMessageView = this.f33681s;
            if (textListMessageView != null) {
                textListMessageView.setVisibility(8);
            }
            return false;
        }
    }

    /* renamed from: O */
    public final boolean m38442O() {
        List<TextMixingBean> list;
        try {
            Object obj = this.f33664b.ext().get(C8560b.f28125r0);
            if (obj == null || (list = (List) C41243d.m166798a().m107936s(obj.toString(), new C10073j().m2969g())) == null) {
                return false;
            }
            this.f33682t.setVisibility(0);
            this.f33682t.setChatRecordCallback(this.f33654H);
            this.f33682t.setEMMessage(this.f33664b);
            this.f33682t.setData(list);
            return true;
        } catch (Exception unused) {
            ImageTextMessageView imageTextMessageView = this.f33682t;
            if (imageTextMessageView != null) {
                imageTextMessageView.setVisibility(8);
            }
            return false;
        }
    }

    /* renamed from: Y */
    public final void m38452Y() {
        setTag(null);
        if (this.f33664b == null) {
            return;
        }
        m38451X();
        int i11 = C10090z.f33739a[this.f33664b.getType().ordinal()];
        if (i11 == 1) {
            Attachment attachment = this.f33663a.f28057b;
            if (attachment == null) {
                m38441N();
            } else {
                m38429B(attachment);
            }
        } else if (i11 == 2) {
            m38435H(this.f33664b);
        } else if (i11 == 3) {
            m38434G();
        } else if (i11 == 4) {
            m38444Q();
        }
        if (this.f33652F) {
            this.f33651E.setVisibility(0);
            if (C8799w2.m34224r().m34247y(this.f33664b.getMsgId())) {
                this.f33651E.setChecked(true);
            } else {
                this.f33651E.setChecked(false);
            }
            setOnClickListener(new ViewOnClickListenerC10086v());
            return;
        }
        if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            this.f33677o.setOnClickListener(new ViewOnClickListenerC10056a0());
        } else {
            this.f33677o.setOnClickListener(new ViewOnClickListenerC10058b0());
            m38470q0();
        }
    }

    /* renamed from: m0 */
    public final boolean m38466m0(final ImageMessageView imv, final String url, final String localPath) {
        imv.setOnClickListener(null);
        imv.setChatRecordCallback(this.f33654H);
        return imv.m38786j(this.f33664b, url, localPath, false);
    }

    public void setTipMsg(CharSequence msg) {
        this.f33668f.setMovementMethod(LinkMovementMethod.getInstance());
        if (TextUtils.isEmpty(msg)) {
            this.f33668f.setVisibility(8);
        } else {
            this.f33668f.setText(msg);
            this.f33668f.setVisibility(0);
        }
    }

    /* renamed from: x */
    public final SpannableStringBuilder m38474x(Context context, String dragonPreviewUrl, float lineHeight, float lineSpacingExtra) {
        SpannableStringBuilder spannableStringBuilderM32568I1 = ChatRecordManager.m32568I1(context, "... 展开", 5, lineHeight, lineSpacingExtra);
        if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            ChatRecordManager.m32577M1(spannableStringBuilderM32568I1, context.getResources().getColor(C8207R.color.blue_0099ff), "... 展开");
        } else {
            ChatRecordManager.m32577M1(spannableStringBuilderM32568I1, context.getResources().getColor(C8207R.color.color_0d6eec), "... 展开");
        }
        spannableStringBuilderM32568I1.setSpan(new C10071i(dragonPreviewUrl), 0, 6, 33);
        return spannableStringBuilderM32568I1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.ChatRecordItemView$z */
    public static /* synthetic */ class C10090z {

        /* renamed from: a */
        public static final /* synthetic */ int[] f33739a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f33740b;

        static {
            int[] iArr = new int[EMMessage.Status.values().length];
            f33740b = iArr;
            try {
                iArr[EMMessage.Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33740b[EMMessage.Status.FAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33740b[EMMessage.Status.INPROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[EMMessage.Type.values().length];
            f33739a = iArr2;
            try {
                iArr2[EMMessage.Type.TXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33739a[EMMessage.Type.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33739a[EMMessage.Type.FILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33739a[EMMessage.Type.VOICE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ boolean m38409c(ChatRecordItemView chatRecordItemView, View view) {
        if (chatRecordItemView.f33654H == null) {
            return false;
        }
        C10249e c10249e = chatRecordItemView.f33660N;
        if (c10249e != null) {
            c10249e.m39144Y();
        }
        chatRecordItemView.f33654H.mo32471D2(chatRecordItemView.f33680r, chatRecordItemView.f33664b, null);
        return true;
    }

    private String getAtToInfoStr() {
        try {
            String stringAttribute = this.f33664b.getStringAttribute("atToInfo");
            if (TextUtils.isEmpty(stringAttribute)) {
                return "";
            }
            Type typeM2969g = new C10060c0().m2969g();
            StringBuilder sb2 = new StringBuilder();
            Iterator it = ((ArrayList) C41243d.m166798a().m107936s(stringAttribute, typeM2969g)).iterator();
            while (it.hasNext()) {
                AtToInfo atToInfo = (AtToInfo) it.next();
                if (atToInfo != null) {
                    String name = atToInfo.getName();
                    if (!TextUtils.isEmpty(name)) {
                        sb2.append("@");
                        sb2.append(name);
                        sb2.append("：");
                    }
                }
            }
            return sb2.toString();
        } catch (HyphenateException unused) {
            return "";
        }
    }

    private String getDirect() {
        EMMessage eMMessage = this.f33664b;
        return (eMMessage != null && eMMessage.direct() == EMMessage.Direct.SEND) ? "发出了" : "发来了";
    }

    private EMConversation getEMConversation() {
        InterfaceC8612c interfaceC8612c = this.f33654H;
        if (interfaceC8612c == null) {
            return null;
        }
        return interfaceC8612c.mo32493r4();
    }

    private void setContentDescriptionVideo(AttVideo videoInfo) {
        String str;
        if (videoInfo != null) {
            StringBuffer stringBuffer = new StringBuffer();
            long videoLength = videoInfo.getVideoLength();
            if (videoLength > 60) {
                str = (videoLength / 60) + "分" + (videoLength % 60) + "秒";
            } else {
                str = videoLength + "秒";
            }
            stringBuffer.append(m38476z(this.f33664b));
            stringBuffer.append(getDirect());
            stringBuffer.append("一段视频时长");
            stringBuffer.append(str);
            VideoMessageView videoMessageView = this.f33686x;
            if (videoMessageView != null) {
                videoMessageView.setContentDescription(stringBuffer);
            }
        }
    }

    /* renamed from: B */
    public final void m38429B(final Attachment attachment) {
        this.f33665c = attachment;
        if (!C39327a.f143035m && attachment.getAtt_red_packet() != null) {
            m38448U();
            this.f33680r.setVisibility(0);
            this.f33680r.f34290a.setText("[你所属单位不支持红包]");
        } else {
            if (attachment.getAtt_video() != null) {
                m38443P(this.f33664b, attachment);
                return;
            }
            AttachmentMessageView attachmentMessageView = this.f33687y;
            attachmentMessageView.setVisibility(0);
            attachmentMessageView.m38388f(attachment, this.f33664b);
            attachmentMessageView.setOnLongClickListener(new ViewOnLongClickListenerC10078n(attachment));
        }
    }

    /* renamed from: C */
    public final boolean m38430C() {
        if (!this.f33664b.getBooleanAttribute(C8560b.f28094c, false)) {
            return false;
        }
        m38448U();
        this.f33680r.setVisibility(0);
        String str = m38475y(this.f33664b) + "  ";
        SpannableString spannableString = new SpannableString(str + "[语音聊天]");
        spannableString.setSpan(new ImageSpan(getContext(), C8207R.drawable.icon_message_call), str.length(), spannableString.length(), 33);
        this.f33680r.f34290a.setText(spannableString);
        if (this.f33652F) {
            return true;
        }
        this.f33680r.f34290a.setOnClickListener(new ViewOnClickListenerC10067g());
        ViewOnLongClickListenerC10069h viewOnLongClickListenerC10069h = new ViewOnLongClickListenerC10069h();
        this.f33680r.setOnLongClickListener(viewOnLongClickListenerC10069h);
        this.f33680r.f34291b.setOnLongClickListener(viewOnLongClickListenerC10069h);
        this.f33680r.f34290a.setOnLongClickListener(viewOnLongClickListenerC10069h);
        return true;
    }

    /* renamed from: E */
    public final void m38432E(ExpressionInfo expressionInfo) {
        this.f33685w.setGifIconVisibility(8);
        this.f33685w.setVisibility(0);
        this.f33685w.setTag(expressionInfo.getResName());
        this.f33685w.setClickable(false);
        if (!this.f33652F) {
            this.f33685w.setOnLongClickListener(new ViewOnLongClickListenerC10076l());
        }
        ViewGroup.LayoutParams layoutParams = this.f33685w.f34155a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        this.f33685w.f34155a.setLayoutParams(layoutParams);
        this.f33685w.f34155a.setImageResource(expressionInfo.getResId());
        this.f33685w.f34159e.setVisibility(8);
        m38467n0(expressionInfo);
    }

    /* renamed from: F */
    public final boolean m38433F() {
        ExpressionInfo expressionInfoM33470c;
        String stringAttribute = this.f33664b.getStringAttribute("expression_id", null);
        if (TextUtils.isEmpty(stringAttribute) || (expressionInfoM33470c = C8729i2.m33467d(this.f33650D).m33470c(stringAttribute)) == null) {
            return false;
        }
        m38432E(expressionInfoM33470c);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x009b A[PHI: r3
  0x009b: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v11 java.lang.String) binds: [B:23:0x0089, B:25:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m38435H(final EMMessage message) {
        this.f33685w.setVisibility(0);
        EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) message.getBody();
        if (TextUtils.isEmpty(eMImageMessageBody.getThumbnailUrl())) {
            eMImageMessageBody.setThumbnailUrl(eMImageMessageBody.getRemoteUrl());
        }
        String thumbnailUrl = eMImageMessageBody.getThumbnailUrl();
        m38460g0();
        if (message.direct() != EMMessage.Direct.RECEIVE) {
            if (!m38463j0(message, eMImageMessageBody)) {
                String strThumbnailLocalPath = eMImageMessageBody.thumbnailLocalPath();
                if (!TextUtils.isEmpty(strThumbnailLocalPath) && !new File(strThumbnailLocalPath).isFile()) {
                    strThumbnailLocalPath = null;
                }
                if (TextUtils.isEmpty(strThumbnailLocalPath)) {
                    strThumbnailLocalPath = eMImageMessageBody.getLocalUrl();
                    String strM38218b = new File(strThumbnailLocalPath).isFile() ? strThumbnailLocalPath : null;
                    if (TextUtils.isEmpty(strM38218b) && !TextUtils.isEmpty(eMImageMessageBody.getRemoteUrl())) {
                        strM38218b = C10013f.m38218b(getEMConversation(), eMImageMessageBody.getRemoteUrl());
                        eMImageMessageBody.setLocalUrl(strM38218b);
                        eMImageMessageBody.setThumbnailLocalPath(C10013f.m38219c(getEMConversation(), eMImageMessageBody.getRemoteUrl()));
                    }
                    if (!TextUtils.equals(strM38218b, (String) this.f33685w.getTag())) {
                        m38466m0(this.f33685w, thumbnailUrl, strM38218b);
                    }
                }
            }
            int i11 = C10090z.f33740b[message.status().ordinal()];
            if (i11 == 1 || i11 == 2) {
                this.f33678p.setVisibility(8);
                this.f33672j.setVisibility(8);
            } else if (i11 == 3) {
                this.f33672j.setVisibility(8);
                this.f33678p.setVisibility(0);
            }
        } else if (!m38463j0(message, eMImageMessageBody)) {
            message.setMessageStatusCallback(new C10070h0(message, thumbnailUrl));
            this.f33678p.setVisibility(8);
            String strThumbnailLocalPath2 = eMImageMessageBody.thumbnailLocalPath();
            if (TextUtils.isEmpty(strThumbnailLocalPath2)) {
                strThumbnailLocalPath2 = C10032q.m38317b(thumbnailUrl);
            }
            if (!TextUtils.equals(strThumbnailLocalPath2, (String) this.f33685w.getTag())) {
                m38466m0(this.f33685w, eMImageMessageBody.getThumbnailUrl(), strThumbnailLocalPath2);
            }
        }
        if (this.f33652F) {
            return;
        }
        this.f33685w.setOnLongClickListener(new ViewOnLongClickListenerC10084t());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1 A[Catch: Exception -> 0x00b9, TRY_ENTER, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0 A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d0 A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0119 A[Catch: Exception -> 0x00b9, TRY_ENTER, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0124 A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0138 A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x013f A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0162 A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x016a A[Catch: Exception -> 0x00b9, TryCatch #4 {Exception -> 0x00b9, blocks: (B:18:0x00a3, B:21:0x00b1, B:26:0x00ca, B:28:0x00d0, B:30:0x00f2, B:33:0x0119, B:36:0x012d, B:41:0x0138, B:43:0x0144, B:45:0x0162, B:47:0x0171, B:46:0x016a, B:42:0x013f, B:34:0x0124, B:25:0x00c0), top: B:75:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018f  */
    /* renamed from: J */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableStringBuilder m38437J(Context context, EMMessage emMessage, float lineHeight, float lineSpacingExtra) {
        SpannableStringBuilder spannableStringBuilder;
        String stringAttribute;
        JieLongBean jieLongBean;
        final String messageDragonId;
        List<JieLongBean.Items> items;
        SpannableStringBuilder spannableStringBuilderM32568I1;
        EMMessage.Direct direct;
        EMMessage.Direct direct2;
        String str;
        boolean z11;
        final ChatRecordItemView chatRecordItemView;
        if (!emMessage.getBooleanAttribute("groupChain", false)) {
            return null;
        }
        try {
            stringAttribute = emMessage.getStringAttribute("groupChainData");
            try {
                C6335d.m22919d().mo22909i(f33644Q, "groupChainData = " + stringAttribute);
                jieLongBean = (JieLongBean) C41243d.m166798a().m107935r(stringAttribute, JieLongBean.class);
            } catch (Exception e11) {
                e = e11;
                spannableStringBuilder = null;
            }
        } catch (Exception e12) {
            e = e12;
            spannableStringBuilder = null;
            stringAttribute = null;
        }
        if (jieLongBean == null) {
            return null;
        }
        String title = jieLongBean.getTitle();
        String description = jieLongBean.getDescription();
        String example = jieLongBean.getExample();
        if (TextUtils.isEmpty(example)) {
            messageDragonId = jieLongBean.getMessageDragonId();
            String dragonPreviewUrl = jieLongBean.getDragonPreviewUrl();
            int startNum = jieLongBean.getStartNum();
            int endNum = jieLongBean.getEndNum();
            items = jieLongBean.getItems();
            spannableStringBuilder = null;
            spannableStringBuilderM32568I1 = ChatRecordManager.m32568I1(context, title, 6, lineHeight, lineSpacingExtra);
            spannableStringBuilderM32568I1.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 18.0f)), 0, title.length(), 33);
            direct = emMessage.direct();
            direct2 = EMMessage.Direct.RECEIVE;
            if (direct != direct2) {
            }
            if (Build.VERSION.SDK_INT < 28) {
            }
            SpannableStringBuilder spannableStringBuilderM32568I12 = ChatRecordManager.m32568I1(context, description, 10, lineHeight, lineSpacingExtra);
            spannableStringBuilderM32568I12.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 16.0f)), 0, description.length(), 33);
            if (emMessage.direct() != direct2) {
            }
            if (items == null) {
                if (!z11) {
                }
                spannableStringBuilderM32568I1.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 16.0f)), 0, example.length(), 33);
                if (emMessage.direct() != direct2) {
                }
                spannableStringBuilderM32568I1.append((CharSequence) spannableStringBuilderM32568I12).append((CharSequence) spannableStringBuilderM32568I1);
                if (z11) {
                }
                C6784m.m24774j(chatRecordItemView.f33676n, new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatRecordItemView.m38412f(this.f34644a, messageDragonId, view);
                    }
                });
                return spannableStringBuilderM32568I1;
            }
        } else {
            try {
                example = "例 " + example;
                messageDragonId = jieLongBean.getMessageDragonId();
                String dragonPreviewUrl2 = jieLongBean.getDragonPreviewUrl();
                int startNum2 = jieLongBean.getStartNum();
                int endNum2 = jieLongBean.getEndNum();
                items = jieLongBean.getItems();
                spannableStringBuilder = null;
                try {
                    spannableStringBuilderM32568I1 = ChatRecordManager.m32568I1(context, title, 6, lineHeight, lineSpacingExtra);
                    try {
                        spannableStringBuilderM32568I1.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 18.0f)), 0, title.length(), 33);
                        direct = emMessage.direct();
                        direct2 = EMMessage.Direct.RECEIVE;
                        if (direct != direct2) {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I1, Color.parseColor("#333333"), title);
                        } else {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I1, Color.parseColor("#FFFFFF"), title);
                        }
                        if (Build.VERSION.SDK_INT < 28) {
                            Typeface typefaceCreate = Typeface.create(Typeface.defaultFromStyle(0), 500, false);
                            C10229n.m39064a();
                            str = "#333333";
                            spannableStringBuilderM32568I1.setSpan(C10227m.m39063a(typefaceCreate), 0, title.length(), 33);
                        } else {
                            str = "#333333";
                        }
                        SpannableStringBuilder spannableStringBuilderM32568I122 = ChatRecordManager.m32568I1(context, description, 10, lineHeight, lineSpacingExtra);
                        spannableStringBuilderM32568I122.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 16.0f)), 0, description.length(), 33);
                        if (emMessage.direct() != direct2) {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I122, Color.parseColor("#666666"), description);
                        } else {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I122, Color.parseColor("#B3FFFFFF"), description);
                        }
                        z11 = items == null && items.size() > 0;
                        SpannableStringBuilder spannableStringBuilderM32568I13 = !z11 ? ChatRecordManager.m32568I1(context, example, 15, lineHeight, lineSpacingExtra) : new SpannableStringBuilder(example);
                        spannableStringBuilderM32568I13.setSpan(new AbsoluteSizeSpan((int) C6514d.m23592a(context, 16.0f)), 0, example.length(), 33);
                        if (emMessage.direct() != direct2) {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I13, Color.parseColor(str), example);
                        } else {
                            ChatRecordManager.m32577M1(spannableStringBuilderM32568I13, Color.parseColor("#B3FFFFFF"), example);
                        }
                        spannableStringBuilderM32568I1.append((CharSequence) spannableStringBuilderM32568I122).append((CharSequence) spannableStringBuilderM32568I13);
                        if (z11) {
                            chatRecordItemView = this;
                        } else {
                            chatRecordItemView = this;
                            try {
                                spannableStringBuilderM32568I1.append((CharSequence) chatRecordItemView.m38473w(context, items, dragonPreviewUrl2, lineHeight, lineSpacingExtra, startNum2, endNum2));
                            } catch (Exception e13) {
                                e = e13;
                                stringAttribute = stringAttribute;
                                C6335d.m22919d().m23008u().mo22903b(f33644Q, "handleJieLongMessage...e = " + stringAttribute, e);
                                return spannableStringBuilder;
                            }
                        }
                        C6784m.m24774j(chatRecordItemView.f33676n, new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.o
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ChatRecordItemView.m38412f(this.f34644a, messageDragonId, view);
                            }
                        });
                        return spannableStringBuilderM32568I1;
                    } catch (Exception e14) {
                        e = e14;
                    }
                } catch (Exception e15) {
                    e = e15;
                    C6335d.m22919d().m23008u().mo22903b(f33644Q, "handleJieLongMessage...e = " + stringAttribute, e);
                    return spannableStringBuilder;
                }
            } catch (Exception e16) {
                e = e16;
                spannableStringBuilder = null;
            }
        }
        C6335d.m22919d().m23008u().mo22903b(f33644Q, "handleJieLongMessage...e = " + stringAttribute, e);
        return spannableStringBuilder;
    }

    /* renamed from: K */
    public final void m38438K() {
        MsgMarkInfo msgMarkInfo = this.f33653G;
        if (msgMarkInfo == null || msgMarkInfo.isMarkShow() || !TextUtils.equals(this.f33653G.getMsgId(), this.f33664b.getMsgId())) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f33680r.f34290a.getText());
            String keyword = this.f33653G.getKeyword();
            int iIndexOf = spannableStringBuilder.toString().indexOf(keyword);
            spannableStringBuilder.setSpan(new BackgroundColorSpan(Color.parseColor("#99007aff")), iIndexOf, keyword.length() + iIndexOf, 33);
            this.f33680r.f34290a.setText(spannableStringBuilder);
        } catch (IndexOutOfBoundsException e11) {
            C6335d.m22919d().m23008u().mo22905d(f33644Q, "handleMsgMarkInfo ex=" + e11);
        }
        postDelayed(new RunnableC10061d(), C23470c.f86893b);
        this.f33653G.setMarkShow(true);
    }

    /* renamed from: L */
    public final void m38439L() {
        String messageTo;
        String stringAttribute = this.f33664b.getStringAttribute("replyInfo", null);
        if (TextUtils.isEmpty(stringAttribute)) {
            m38448U();
            return;
        }
        ChatMsgReply chatMsgReplyM153793e = C8727i0.m33466g().m153793e(this.f33664b.getMsgId());
        if (chatMsgReplyM153793e == null) {
            chatMsgReplyM153793e = (ChatMsgReply) C41243d.m166798a().m107935r(stringAttribute, ChatMsgReply.class);
        }
        if (chatMsgReplyM153793e == null) {
            m38448U();
            return;
        }
        C8727i0.m33466g().mo38185a(this.f33664b.getMsgId(), chatMsgReplyM153793e);
        this.f33680r.f34291b.setVisibility(0);
        this.f33680r.f34296g.setVisibility(0);
        ContactPersonInfo contactPersonInfoM98629e = C24201q.m98625c().m98629e(chatMsgReplyM153793e.getUid());
        InterfaceC8612c interfaceC8612c = this.f33654H;
        if (interfaceC8612c != null && interfaceC8612c.mo32492o5() != null) {
            contactPersonInfoM98629e = this.f33654H.mo32492o5().m32635D0(chatMsgReplyM153793e.getUid());
        }
        String strM33759m0 = contactPersonInfoM98629e != null ? C8768q1.m33759m0(contactPersonInfoM98629e) : null;
        if (TextUtils.isEmpty(strM33759m0)) {
            strM33759m0 = chatMsgReplyM153793e.getName();
        }
        this.f33680r.f34292c.setText(strM33759m0);
        this.f33680r.f34293d.setText(C22785o0.m91434a(chatMsgReplyM153793e.getTimestamp()));
        ChatMsgBody body = chatMsgReplyM153793e.getBody();
        this.f33680r.f34294e.setVisibility(8);
        this.f33680r.f34295f.setVisibility(8);
        if (!this.f33652F) {
            this.f33680r.f34291b.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.chaoxing.mobile.chat.widget.q
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return ChatRecordItemView.m38409c(this.f34655a, view);
                }
            });
        }
        if (body.isText()) {
            this.f33680r.f34294e.setText(SmileUtils.getSmiledText(getContext(), chatMsgReplyM153793e.getBody().getContent(), 1));
            this.f33680r.f34294e.setVisibility(0);
            this.f33680r.f34291b.setOnClickListener(new ViewOnClickListenerC10063e(chatMsgReplyM153793e.getMessageId()));
            return;
        }
        if (chatMsgReplyM153793e.isGroup()) {
            messageTo = chatMsgReplyM153793e.getMessageGroupId();
        } else {
            String uid = AccountManager.m97946E().m97969F().getUid();
            String messageFrom = chatMsgReplyM153793e.getMessageFrom();
            messageTo = !TextUtils.equals(uid, messageFrom) ? messageFrom : chatMsgReplyM153793e.getMessageTo();
        }
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(messageTo);
        if (conversation == null) {
            this.f33680r.f34294e.setText(SmileUtils.getSmiledText(getContext(), chatMsgReplyM153793e.getBody().getContent(), 1));
            this.f33680r.f34294e.setVisibility(0);
            this.f33680r.f34291b.setOnClickListener(null);
            return;
        }
        EMMessage message = conversation.getMessage(chatMsgReplyM153793e.getMessageId(), true);
        if (message == null) {
            this.f33680r.f34294e.setText(SmileUtils.getSmiledText(getContext(), body.getContent(), 1));
            this.f33680r.f34294e.setVisibility(0);
            this.f33680r.f34291b.setOnClickListener(null);
            return;
        }
        if (message.getType() == EMMessage.Type.IMAGE) {
            this.f33680r.f34295f.setVisibility(0);
            if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
                this.f33680r.f34295f.f34159e.setBackgroundResource(C8207R.drawable.chat_im_att_bg_white);
            } else {
                this.f33680r.f34295f.f34159e.setBackgroundResource(C8207R.drawable.chat_im_att_bg_blue);
            }
            m38436I(message);
        } else {
            this.f33680r.f34294e.setText(SmileUtils.getSmiledText(getContext(), body.getContent(), 1));
            this.f33680r.f34294e.setVisibility(0);
        }
        this.f33680r.f34291b.setOnClickListener(new ViewOnClickListenerC10065f(chatMsgReplyM153793e.getMessageId()));
    }

    /* renamed from: M */
    public final boolean m38440M() {
        String stringAttribute = this.f33664b.getStringAttribute("temp_video_path", null);
        if (TextUtils.isEmpty(stringAttribute) || this.f33686x == null) {
            return false;
        }
        if (this.f33652F) {
            this.f33651E.setVisibility(8);
        }
        this.f33686x.setClickable(false);
        this.f33686x.setLongClickable(false);
        this.f33686x.setVisibility(0);
        this.f33686x.f34307a.f33625b.setVisibility(8);
        C8775r3.n nVarM33980x = C8775r3.m33954v(getContext()).m33980x(stringAttribute);
        this.f33686x.f34307a.setType(AutoVideoView.TYPE.TYPE_CHAT_RIGHT);
        ViewGroup.LayoutParams layoutParams = this.f33686x.f34307a.getLayoutParams();
        if (nVarM33980x == null) {
            this.f33678p.setVisibility(8);
            TextView textView = this.f33674l;
            if (textView != null) {
                textView.setVisibility(0);
                this.f33674l.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_message_send_failed, 0, 0, 0);
                this.f33674l.setCompoundDrawablePadding((int) C6514d.m23592a(getContext(), 2.0f));
                this.f33674l.setTextColor(-10066330);
                this.f33674l.setText(this.f33650D.getString(C8207R.string.groupchat_Resend));
                this.f33674l.setOnClickListener(new ViewOnClickListenerC10077m(stringAttribute));
            }
            nVarM33980x = C8775r3.m33954v(getContext()).m33979w(stringAttribute);
            if (nVarM33980x == null) {
                layoutParams.width = (int) C6514d.m23592a(getContext(), 148.0f);
                layoutParams.height = (int) C6514d.m23592a(getContext(), 88.0f);
                this.f33686x.f34307a.setLayoutParams(layoutParams);
                return true;
            }
        } else if (TextUtils.equals(nVarM33980x.m33997g(), this.f33664b.getMsgId()) && (this.f33664b.status() == EMMessage.Status.INPROGRESS || this.f33664b.status() == EMMessage.Status.CREATE)) {
            this.f33678p.setVisibility(0);
        }
        if (nVarM33980x.m34002l() < nVarM33980x.m33995e()) {
            layoutParams.width = (int) C6514d.m23592a(getContext(), 88.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 148.0f);
        } else {
            layoutParams.width = (int) C6514d.m23592a(getContext(), 148.0f);
            layoutParams.height = (int) C6514d.m23592a(getContext(), 88.0f);
        }
        this.f33686x.f34307a.setVideoInfo(nVarM33980x);
        this.f33686x.f34307a.setLayoutParams(layoutParams);
        return true;
    }

    /* renamed from: Q */
    public final void m38444Q() {
        String stringAttribute = this.f33664b.getStringAttribute("voiceToText", null);
        if (stringAttribute != null) {
            m38445R(stringAttribute);
            return;
        }
        this.f33683u.m38931d(this.f33664b, this.f33652F, this.f33654H);
        this.f33683u.setVisibility(0);
        m38462i0();
        if (!this.f33652F) {
            this.f33683u.setOnClickListener(new ViewOnClickListenerC10079o());
            this.f33683u.setOnLongClickListener(new ViewOnLongClickListenerC10080p());
            String text = this.f33683u.getText();
            if (TextUtils.isEmpty(text)) {
                this.f33683u.f34417f.setLongClickable(false);
            } else {
                this.f33683u.f34417f.setOnLongClickListener(new ViewOnLongClickListenerC10081q(text));
            }
        }
        String str = C8815z3.f29575c;
        if (str != null && str.equals(this.f33664b.getMsgId())) {
            if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
                this.f33683u.f34412a.setImageResource(C8207R.drawable.voice_from_icon);
            } else {
                this.f33683u.f34412a.setImageResource(C8207R.drawable.voice_to_icon);
            }
            ((AnimationDrawable) this.f33683u.f34412a.getDrawable()).start();
        } else if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            this.f33683u.f34412a.setImageResource(C8207R.drawable.chatfrom_voice_playing_f3);
        } else {
            this.f33683u.f34412a.setImageResource(C8207R.drawable.chatto_voice_playing_f3);
        }
        if (this.f33664b.direct() != EMMessage.Direct.RECEIVE) {
            int i11 = C10090z.f33740b[this.f33664b.status().ordinal()];
            if (i11 == 1) {
                this.f33678p.setVisibility(8);
                this.f33672j.setVisibility(8);
                return;
            } else if (i11 == 2) {
                this.f33678p.setVisibility(8);
                this.f33672j.setVisibility(8);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                this.f33678p.setVisibility(0);
                this.f33672j.setVisibility(8);
                return;
            }
        }
        if (this.f33664b.isListened()) {
            this.f33672j.setVisibility(4);
            if (!this.f33664b.isAcked()) {
                if (this.f33664b.getChatType() == EMMessage.ChatType.Chat) {
                    try {
                        EMClient.getInstance().chatManager().ackMessageRead(this.f33664b.getFrom(), this.f33664b.getMsgId());
                    } catch (HyphenateException e11) {
                        e11.printStackTrace();
                    }
                } else {
                    ChatRecordManager.m32622u1(getContext(), this.f33664b);
                }
            }
        } else {
            this.f33672j.setVisibility(8);
        }
        if (this.f33664b.status() != EMMessage.Status.INPROGRESS) {
            this.f33678p.setVisibility(8);
            return;
        }
        this.f33678p.setVisibility(0);
        EMMessage eMMessage = this.f33664b;
        eMMessage.setMessageStatusCallback(new C10074j0(eMMessage));
    }

    /* renamed from: R */
    public final void m38445R(String text) {
        this.f33664b.setListened(true);
        this.f33684v.m38935a(this.f33664b, text);
        this.f33684v.setVisibility(0);
        if (!this.f33652F) {
            this.f33684v.setOnClickListener(new ViewOnClickListenerC10082r());
            this.f33684v.setOnLongClickListener(new ViewOnLongClickListenerC10083s());
        }
        String str = C8815z3.f29575c;
        if (str != null && str.equals(this.f33664b.getMsgId())) {
            if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
                this.f33684v.f34428b.setImageResource(C8207R.drawable.voice_from_icon);
            } else {
                this.f33684v.f34428b.setImageResource(C8207R.drawable.voice_to_icon);
            }
            ((AnimationDrawable) this.f33684v.f34428b.getDrawable()).start();
        } else if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            this.f33684v.f34428b.setImageResource(C8207R.drawable.chatfrom_voice_playing_f3);
        } else {
            this.f33684v.f34428b.setImageResource(C8207R.drawable.chatto_voice_playing_f3);
        }
        if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            if (this.f33664b.status() != EMMessage.Status.INPROGRESS) {
                this.f33678p.setVisibility(8);
                return;
            }
            this.f33678p.setVisibility(0);
            EMMessage eMMessage = this.f33664b;
            eMMessage.setMessageStatusCallback(new C10074j0(eMMessage));
        }
    }

    /* renamed from: U */
    public final void m38448U() {
        this.f33680r.f34291b.setVisibility(8);
        this.f33680r.f34296g.setVisibility(8);
    }

    /* renamed from: V */
    public final void m38449V(ViewStub viewStub) {
        if (viewStub != null) {
            viewStub.inflate();
        }
    }

    /* renamed from: W */
    public final void m38450W(View view) {
        if (view == null) {
            return;
        }
        m38449V((ViewStub) view.findViewById(C8207R.id.view_text_message));
        if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            m38449V((ViewStub) view.findViewById(C8207R.id.view_text_list_message));
        }
        m38449V((ViewStub) view.findViewById(C8207R.id.view_voice_message));
        m38449V((ViewStub) view.findViewById(C8207R.id.view_voice_text_message));
        m38449V((ViewStub) view.findViewById(C8207R.id.view_image_message));
        m38449V((ViewStub) view.findViewById(C8207R.id.view_video_message));
        m38449V((ViewStub) view.findViewById(C8207R.id.view_attachment_message));
        m38449V((ViewStub) view.findViewById(C8207R.id.view_image_text_message));
        this.f33672j = (ImageView) m38471r0(view, C8207R.id.iv_status);
        this.f33673k = (ImageView) m38471r0(view, C8207R.id.iv_jielong);
        this.f33674l = (TextView) m38471r0(view, C8207R.id.tv_status);
        this.f33675m = (TextView) m38471r0(view, C8207R.id.tv_status2);
        this.f33676n = (TextView) m38471r0(view, C8207R.id.tv_jielong);
        this.f33680r = (TextMessageView) m38471r0(view, C8207R.id.v_text_message);
        RobotAnswerMessageView robotAnswerMessageView = this.f33679q;
        if (robotAnswerMessageView != null && robotAnswerMessageView.getVisibility() != 8) {
            this.f33679q.removeOnLayoutChangeListener(this.f33658L);
            this.f33679q.setVisibility(8);
        }
        this.f33685w = (ImageMessageView) m38471r0(view, C8207R.id.v_image_message);
        AttachmentMessageView attachmentMessageView = (AttachmentMessageView) m38471r0(view, C8207R.id.v_attachment_message);
        this.f33687y = attachmentMessageView;
        attachmentMessageView.onFinishInflate();
        this.f33686x = (VideoMessageView) m38471r0(view, C8207R.id.v_video_message);
        ImageView imageView = (ImageView) m38471r0(view, C8207R.id.iv_icon_avatar);
        this.f33677o = imageView;
        imageView.setContentDescription(m38476z(this.f33664b) + "的头像");
        ViewGroup viewGroup = (ViewGroup) m38471r0(view, C8207R.id.vg_message);
        this.f33666d = viewGroup;
        viewGroup.setVisibility(0);
        this.f33683u = (VoiceMessageView) m38471r0(view, C8207R.id.v_voice_message);
        this.f33684v = (VoiceTextMessageView) m38471r0(view, C8207R.id.v_voice_text_message);
        this.f33681s = (TextListMessageView) m38471r0(view, C8207R.id.v_text_list_message);
        ImageTextMessageView imageTextMessageView = (ImageTextMessageView) m38471r0(view, C8207R.id.v_image_text_message);
        this.f33682t = imageTextMessageView;
        if (imageTextMessageView != null) {
            imageTextMessageView.setVisibility(8);
        }
        this.f33678p = (ProgressBar) m38471r0(view, C8207R.id.pb_status);
        this.f33677o.setVisibility(0);
        this.f33671i = (TextView) m38471r0(view, C8207R.id.tv_user_name);
        view.setVisibility(0);
        this.f33688z.setVisibility(0);
    }

    /* renamed from: X */
    public final void m38451X() {
        if (!this.f33663a.f28058c) {
            this.f33667e.setVisibility(8);
            return;
        }
        this.f33667e.setVisibility(0);
        TextView textView = this.f33667e;
        C8559a c8559a = this.f33663a;
        textView.setText(C10025l.m38269b(c8559a.f28062g, c8559a.f28059d));
    }

    /* renamed from: Z */
    public void m38453Z() {
        if (this.f33652F && this.f33651E.getVisibility() != 8) {
            if (!TextUtils.isEmpty(this.f33664b.getStringAttribute("temp_video_path", null))) {
                C6518a.m23606k(getContext(), "视频上传中，请稍后再试").m23623s();
                return;
            }
            if (this.f33651E.isChecked()) {
                C8799w2.m34224r().m34248z(this.f33664b.getMsgId());
                this.f33651E.setChecked(false);
            } else if (C8799w2.m34224r().m34226c(getEMConversation(), this.f33664b, this.f33665c)) {
                this.f33651E.setChecked(true);
            }
        }
    }

    /* renamed from: a0 */
    public final void m38454a0(String text) {
        Intent intent = new Intent(this.f33650D, (Class<?>) ChatMessageBigTextActivity.class);
        intent.putExtra("MessageText", text);
        getContext().startActivity(intent);
    }

    /* renamed from: b0 */
    public final void m38455b0() {
        new CustomerDialog(getContext()).m24858C(getContext().getString(C8207R.string.resend_the_message)).m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.groupchat_Resend, new DialogInterfaceOnClickListenerC10066f0()).show();
    }

    /* renamed from: c0 */
    public final void m38456c0(Context context, String type, String uid) {
        Intent intent = new Intent(context, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        if (!TextUtils.isEmpty(uid)) {
            bundle.putLong("sourceId", Long.valueOf(uid).longValue());
        }
        bundle.putString("type", type);
        intent.putExtra("args", bundle);
        context.startActivity(intent);
    }

    /* renamed from: d0 */
    public void m38457d0(final File filePath, String url) {
        ComponentCallbacks2C5403c.m17354E(this.f33650D.getApplicationContext()).mo17592t().load(url).m17544j1(new C10089y(filePath));
    }

    /* renamed from: e0 */
    public final void m38458e0(TextView text) {
        this.f33661O = text;
        C10249e c10249eM39172p = new C10249e.g(text).m39181y(getContext().getResources().getColor(C8207R.color.color_661F6EC2)).m39173q(getContext().getResources().getColor(C8207R.color.color_1F6EC2)).m39172p();
        this.f33660N = c10249eM39172p;
        c10249eM39172p.m39152g0(new C10059c());
    }

    /* renamed from: f0 */
    public boolean m38459f0(C8559a chatMessage) {
        this.f33663a = chatMessage;
        this.f33664b = chatMessage.f28056a;
        this.f33665c = null;
        this.f33657K = false;
        this.f33688z.setVisibility(8);
        this.f33648B.setVisibility(8);
        this.f33649C.setVisibility(8);
        this.f33667e.setVisibility(8);
        setTipMsg(chatMessage.f28060e);
        setTipMsg2(chatMessage.f28061f);
        this.f33670h.setVisibility(8);
        this.f33651E.setVisibility(8);
        C6784m.m24779o(this.f33647A, false);
        EMMessage eMMessage = this.f33664b;
        if (eMMessage == null) {
            return true;
        }
        String stringAttribute = eMMessage.getStringAttribute(C8560b.f28090a, null);
        if (!TextUtils.isEmpty(stringAttribute) && this.f33650D != null) {
            setTipMsg((ChatMessageTip) C10033r.m38320g().m38325h(stringAttribute, ChatMessageTip.class));
            m38451X();
            return true;
        }
        if (C8717g0.m33296m1(this.f33664b)) {
            CharSequence charSequenceM38428A = m38428A(this.f33664b);
            if (!TextUtils.isEmpty(charSequenceM38428A)) {
                setTipMsg(charSequenceM38428A);
                m38451X();
            }
            return true;
        }
        if (this.f33664b.getBooleanAttribute(C8560b.f28121p0, false)) {
            try {
                this.f33647A.inflate();
            } catch (Exception unused) {
            }
            this.f33647A.setVisibility(0);
            m38451X();
            findViewById(C8207R.id.v_evaluate).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRecordItemView.m38410d(this.f34660a, view);
                }
            });
            m38468o0((TextView) findViewById(C8207R.id.tv_status_v));
            return true;
        }
        if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
            this.f33656J = this.f33648B;
        } else {
            this.f33656J = this.f33649C;
        }
        m38450W(this.f33656J);
        try {
            m38452Y();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22903b(f33644Q, "setChatMessage = ", e11);
        }
        return false;
    }

    /* renamed from: g0 */
    public final void m38460g0() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m38476z(this.f33664b));
        stringBuffer.append(getDirect());
        stringBuffer.append("一张图片");
        ImageMessageView imageMessageView = this.f33685w;
        if (imageMessageView != null) {
            imageMessageView.setContentDescription(stringBuffer);
        }
    }

    /* renamed from: h0 */
    public final void m38461h0() {
        TextMessageView textMessageView;
        if (this.f33664b == null || (textMessageView = this.f33680r) == null || textMessageView.f34290a == null) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(m38476z(this.f33664b));
        stringBuffer.append("说");
        stringBuffer.append(this.f33680r.f34290a.getText());
        this.f33680r.f34290a.setContentDescription(stringBuffer);
    }

    /* renamed from: i0 */
    public final void m38462i0() {
        String str;
        EMMessage eMMessage = this.f33664b;
        if (eMMessage == null) {
            return;
        }
        EMMessageBody body = eMMessage.getBody();
        if (body instanceof EMVoiceMessageBody) {
            int length = ((EMVoiceMessageBody) body).getLength();
            if (length > 3600) {
                str = (length / 60) + "分" + (length % 60) + "秒";
            } else {
                str = length + "秒";
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(m38476z(this.f33664b));
            stringBuffer.append(getDirect());
            stringBuffer.append("一段语音音频长度");
            stringBuffer.append(str);
            VoiceMessageView voiceMessageView = this.f33683u;
            if (voiceMessageView != null) {
                voiceMessageView.setContentDescription(stringBuffer);
            }
        }
    }

    /* renamed from: j0 */
    public final boolean m38463j0(EMMessage message, EMImageMessageBody imgBody) {
        this.f33685w.setClickable(false);
        this.f33685w.setGifIconVisibility(8);
        long longAttribute = message.getLongAttribute("gifFileSize", 0L);
        if (longAttribute > 0) {
            String localUrl = imgBody.getLocalUrl();
            File file = !TextUtils.isEmpty(localUrl) ? new File(localUrl) : null;
            if (file == null || !file.isFile()) {
                localUrl = C10013f.m38218b(getEMConversation(), imgBody.getRemoteUrl());
                if (!TextUtils.isEmpty(localUrl)) {
                    file = new File(localUrl);
                }
            }
            if (file != null && file.isFile()) {
                if (localUrl.equals(this.f33685w.getTag())) {
                    return true;
                }
                m38466m0(this.f33685w, imgBody.getThumbnailUrl(), localUrl);
                return true;
            }
            this.f33685w.setGifIconVisibility(0);
            String str = "gif_" + this.f33664b.getMsgId();
            if (longAttribute < 1048576) {
                m38472v(str, localUrl, imgBody.getRemoteUrl());
            } else {
                C8804x2.a aVarM153793e = C8804x2.m34256h().m153793e(str);
                if (aVarM153793e == null || System.currentTimeMillis() - aVarM153793e.f29506b > C24067f.f90655b) {
                    this.f33685w.f34157c.setVisibility(0);
                    this.f33685w.setOnClickListener(new ViewOnClickListenerC10085u(str, localUrl, imgBody));
                } else {
                    this.f33685w.f34158d.setVisibility(0);
                }
            }
        }
        return false;
    }

    /* renamed from: k0 */
    public final boolean m38464k0(EMMessage message, EMImageMessageBody imgBody) {
        this.f33680r.f34295f.setGifIconVisibility(8);
        long longAttribute = message.getLongAttribute("gifFileSize", 0L);
        if (longAttribute > 0) {
            String localUrl = imgBody.getLocalUrl();
            File file = !TextUtils.isEmpty(localUrl) ? new File(localUrl) : null;
            if (file == null || !file.isFile()) {
                localUrl = C10013f.m38218b(getEMConversation(), imgBody.getRemoteUrl());
                if (!TextUtils.isEmpty(localUrl)) {
                    file = new File(localUrl);
                }
            }
            if (file != null && file.isFile()) {
                if (localUrl.equals(this.f33680r.f34295f.getTag())) {
                    return true;
                }
                m38465l0(message, imgBody.getThumbnailUrl(), localUrl);
                return true;
            }
            this.f33680r.f34295f.setGifIconVisibility(0);
            String str = "gif_" + this.f33664b.getMsgId();
            if (longAttribute < 1048576) {
                m38472v(str, localUrl, imgBody.getRemoteUrl());
            }
        }
        return false;
    }

    /* renamed from: l0 */
    public final boolean m38465l0(final EMMessage message, final String url, final String localPath) {
        this.f33680r.f34295f.setOnClickListener(null);
        this.f33680r.f34295f.setChatRecordCallback(this.f33654H);
        return this.f33680r.f34295f.m38786j(message, url, localPath, true);
    }

    /* renamed from: n0 */
    public final void m38467n0(final Object data) {
        C8559a c8559a;
        if (this.f33664b.status() != EMMessage.Status.SUCCESS || (c8559a = this.f33663a) == null || !c8559a.f28063h || this.f33664b.getChatType() != EMMessage.ChatType.GroupChat) {
            C6784m.m24779o(this.f33673k, false);
        } else {
            C6784m.m24779o(this.f33673k, true);
            C6784m.m24774j(this.f33673k, new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.s
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChatRecordItemView.m38411e(this.f34667a, data, view);
                }
            });
        }
    }

    /* renamed from: o0 */
    public final void m38468o0(TextView tv_status) {
        if (tv_status == null) {
            return;
        }
        tv_status.setVisibility(8);
        if (this.f33664b.direct() == EMMessage.Direct.SEND) {
            if (this.f33664b.status() == EMMessage.Status.FAIL) {
                tv_status.setVisibility(0);
                tv_status.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_message_send_failed, 0, 0, 0);
                tv_status.setText("");
                tv_status.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ChatRecordItemView.m38407a(this.f34673a, view);
                    }
                });
                return;
            }
            if (this.f33664b.status() == EMMessage.Status.SUCCESS) {
                tv_status.setVisibility(0);
                tv_status.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                if (this.f33664b.isAcked()) {
                    tv_status.setText(this.f33650D.getString(C8207R.string.groupchat_read));
                    tv_status.setTextColor(-6710887);
                } else {
                    tv_status.setText(this.f33650D.getString(C8207R.string.groupchat_unread));
                    tv_status.setTextColor(-16737793);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (this.f33652F) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    /* renamed from: q0 */
    public final void m38470q0() {
        if (!this.f33652F && TextUtils.isEmpty(this.f33664b.getStringAttribute("temp_video_path", null))) {
            TextView textView = this.f33674l;
            if (textView != null) {
                textView.setClickable(false);
                this.f33674l.setVisibility(8);
            }
            if (this.f33664b.direct() == EMMessage.Direct.SEND) {
                InterfaceC8612c interfaceC8612c = this.f33654H;
                boolean z11 = interfaceC8612c != null && interfaceC8612c.mo32469A7();
                TextView textView2 = this.f33675m;
                if (textView2 != null) {
                    if (!z11 || this.f33657K) {
                        textView2.setVisibility(8);
                    } else {
                        textView2.setVisibility(4);
                    }
                }
                if (this.f33664b.status() == EMMessage.Status.INPROGRESS) {
                    long msgTime = this.f33664b.getMsgTime();
                    if (System.currentTimeMillis() - msgTime >= 60000 || msgTime <= C8717g0.f28745C) {
                        this.f33664b.setStatus(EMMessage.Status.FAIL);
                    } else {
                        this.f33678p.setVisibility(0);
                    }
                } else if (this.f33664b.status() == EMMessage.Status.SUCCESS) {
                    if (this.f33664b.getChatType() == EMMessage.ChatType.GroupChat) {
                        int intAttribute = this.f33664b.getIntAttribute(NoticeSettingsActivity.f70937C0, 0);
                        if (!this.f33657K && (z11 || intAttribute == 1)) {
                            String strMo32494t4 = this.f33654H.mo32494t4(this.f33664b);
                            TextView textView3 = this.f33675m;
                            if (textView3 != null) {
                                textView3.setVisibility(0);
                                this.f33675m.setTextSize(14.0f);
                                this.f33675m.setText(strMo32494t4);
                                this.f33675m.setTextColor(-16737793);
                                this.f33675m.setOnClickListener(new ViewOnClickListenerC10062d0());
                            }
                        }
                    } else if (this.f33674l != null) {
                        if (TextUtils.equals(this.f33664b.getFrom(), this.f33664b.getTo())) {
                            this.f33674l.setVisibility(8);
                        } else {
                            this.f33674l.setVisibility(0);
                            this.f33674l.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                            if (this.f33664b.getChatType() == EMMessage.ChatType.Chat && this.f33664b.status() != EMMessage.Status.CREATE) {
                                if (this.f33664b.isAcked()) {
                                    this.f33674l.setText(this.f33650D.getString(C8207R.string.groupchat_read));
                                    this.f33674l.setTextColor(-6710887);
                                } else {
                                    this.f33674l.setText(this.f33650D.getString(C8207R.string.groupchat_unread));
                                    this.f33674l.setTextColor(-16737793);
                                }
                            }
                        }
                    }
                    this.f33678p.setVisibility(8);
                }
            }
            if (this.f33664b.status() == EMMessage.Status.FAIL || this.f33664b.status() == EMMessage.Status.CREATE) {
                this.f33678p.setVisibility(8);
                TextView textView4 = this.f33674l;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                    this.f33674l.setCompoundDrawablesWithIntrinsicBounds(C8207R.drawable.icon_message_send_failed, 0, 0, 0);
                    this.f33674l.setText("");
                    this.f33674l.setOnClickListener(new ViewOnClickListenerC10064e0());
                }
            }
        }
    }

    public void setChatRecordCallback(InterfaceC8612c chatRecordCallback) {
        this.f33654H = chatRecordCallback;
    }

    public void setChoiceModel(boolean choiceModel) {
        this.f33652F = choiceModel;
    }

    public void setFromChatRoom(boolean fromChatRoom) {
        this.f33655I = fromChatRoom;
    }

    public void setMsgMarkInfo(MsgMarkInfo msgMarkInfo) {
        this.f33653G = msgMarkInfo;
    }

    public void setOpenJieLongObserver(InterfaceC10072i0 observer) {
        this.f33662P = observer;
    }

    public void setUserName(String userName) {
        TextView textView = this.f33671i;
        if (textView != null) {
            textView.setVisibility(0);
            this.f33671i.setText(userName);
        }
    }

    /* renamed from: w */
    public final SpannableStringBuilder m38473w(Context context, List<JieLongBean.Items> users, String dragonPreviewUrl, float lineHeight, float lineSpacingExtra, int startNum, int endNum) {
        SpannableStringBuilder spannableStringBuilder;
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        if (users != null && !users.isEmpty()) {
            InterfaceC10072i0 interfaceC10072i0 = this.f33662P;
            int i11 = 0;
            boolean z11 = interfaceC10072i0 != null && interfaceC10072i0.mo38020a(this.f33664b.getMsgId());
            while (i11 < users.size()) {
                JieLongBean.Items items = users.get(i11);
                String str = items.getIndex() + C3734b.f7400h + items.getContent();
                if (z11) {
                    spannableStringBuilder = i11 == users.size() - 1 ? new SpannableStringBuilder(str) : ChatRecordManager.m32568I1(context, str, 5, lineHeight, lineSpacingExtra);
                } else if (i11 < startNum) {
                    spannableStringBuilder = i11 == users.size() - 1 ? new SpannableStringBuilder(str) : ChatRecordManager.m32568I1(context, str, 5, lineHeight, lineSpacingExtra);
                } else {
                    if (i11 == startNum && users.size() > startNum + endNum) {
                        spannableStringBuilder2.append((CharSequence) m38474x(context, dragonPreviewUrl, lineHeight, lineSpacingExtra));
                    }
                    if (users.size() - i11 > endNum) {
                        i11++;
                    } else {
                        spannableStringBuilder = i11 == users.size() - 1 ? new SpannableStringBuilder(str) : ChatRecordManager.m32568I1(context, str, 5, lineHeight, lineSpacingExtra);
                    }
                }
                if (spannableStringBuilder != null) {
                    spannableStringBuilder2.append((CharSequence) spannableStringBuilder);
                }
                i11++;
            }
        }
        return spannableStringBuilder2;
    }

    /* renamed from: y */
    public final String m38475y(EMMessage emMessage) {
        Object obj;
        if (emMessage == null) {
            C6335d.m22919d().m23008u().mo22907e(f33644Q, "getTextMessageBody null");
            return "";
        }
        if (emMessage.getBody() == null) {
            C6335d.m22919d().m23008u().mo22907e(f33644Q, "getTextMessageBody null body = " + emMessage.getMsgId());
            return "";
        }
        if (!(emMessage.getBody() instanceof EMTextMessageBody)) {
            C6335d.m22919d().m23008u().mo22907e(f33644Q, "getTextMessageBody= " + emMessage);
            return "";
        }
        try {
            Map<String, Object> mapExt = emMessage.ext();
            if (mapExt != null && (obj = mapExt.get(C8683a.f28430c)) != null) {
                String content = ((CxAiBean) C41243d.m166798a().m107935r(obj.toString(), CxAiBean.class)).getChoices().get(r0.getChoices().size() - 1).getMessage().getContent();
                if (!TextUtils.isEmpty(content)) {
                    return content;
                }
            }
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22907e(f33644Q, "CxAiBean = e" + e11);
        }
        return ((EMTextMessageBody) emMessage.getBody()).getMessage();
    }

    /* renamed from: z */
    public final String m38476z(EMMessage emMessage) {
        if (emMessage == null) {
            return "";
        }
        String from = emMessage.getFrom();
        if (TextUtils.equals(AccountManager.m97946E().m97969F().getUid(), from)) {
            return "我";
        }
        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this.f33650D).m139874Q(from);
        return contactPersonInfoM139874Q != null ? C8768q1.m33759m0(contactPersonInfoM139874Q) : from;
    }

    public ChatRecordItemView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f33655I = false;
        this.f33657K = false;
        this.f33658L = new View.OnLayoutChangeListener() { // from class: com.chaoxing.mobile.chat.widget.p
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                ChatRecordItemView.m38408b(this.f34651a, view, i11, i12, i13, i14, i15, i16, i17, i18);
            }
        };
        this.f33659M = new C10057b();
        this.f33650D = context;
    }

    /* renamed from: a */
    public static /* synthetic */ void m38407a(ChatRecordItemView chatRecordItemView, View view) {
        chatRecordItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chatRecordItemView.m38455b0();
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: d */
    public static /* synthetic */ void m38410d(ChatRecordItemView chatRecordItemView, View view) {
        chatRecordItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC8612c interfaceC8612c = chatRecordItemView.f33654H;
        if (interfaceC8612c != null) {
            interfaceC8612c.mo32489n4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: e */
    public static /* synthetic */ void m38411e(ChatRecordItemView chatRecordItemView, Object obj, View view) {
        chatRecordItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC8612c interfaceC8612c = chatRecordItemView.f33654H;
        if (interfaceC8612c != null) {
            interfaceC8612c.mo32480Y4(obj);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: f */
    public static /* synthetic */ void m38412f(ChatRecordItemView chatRecordItemView, String str, View view) {
        chatRecordItemView.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC8612c interfaceC8612c = chatRecordItemView.f33654H;
        if (interfaceC8612c != null) {
            interfaceC8612c.mo32482Z2(1, str, "");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: G */
    public final void m38434G() {
        m38448U();
        this.f33680r.setVisibility(0);
        this.f33680r.f34290a.setText("日志文件：" + this.f33664b.getFrom());
    }

    /* renamed from: I */
    public final void m38436I(final EMMessage message) {
        EMMessageBody body = message.getBody();
        if (body instanceof EMImageMessageBody) {
            EMImageMessageBody eMImageMessageBody = (EMImageMessageBody) body;
            String thumbnailUrl = eMImageMessageBody.getThumbnailUrl();
            if (message.direct() == EMMessage.Direct.RECEIVE) {
                if (!m38464k0(message, eMImageMessageBody)) {
                    message.setMessageStatusCallback(new C10070h0(message, thumbnailUrl));
                    String strThumbnailLocalPath = eMImageMessageBody.thumbnailLocalPath();
                    if (TextUtils.isEmpty(strThumbnailLocalPath)) {
                        strThumbnailLocalPath = C10032q.m38317b(thumbnailUrl);
                    }
                    if (!strThumbnailLocalPath.equals(this.f33680r.f34295f.getTag())) {
                        m38465l0(message, eMImageMessageBody.getThumbnailUrl(), strThumbnailLocalPath);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!m38464k0(message, eMImageMessageBody)) {
                String strThumbnailLocalPath2 = eMImageMessageBody.thumbnailLocalPath();
                if (!TextUtils.isEmpty(strThumbnailLocalPath2) && !new File(strThumbnailLocalPath2).isFile()) {
                    strThumbnailLocalPath2 = null;
                }
                if (TextUtils.isEmpty(strThumbnailLocalPath2)) {
                    strThumbnailLocalPath2 = eMImageMessageBody.getLocalUrl();
                }
                if (TextUtils.isEmpty(strThumbnailLocalPath2)) {
                    strThumbnailLocalPath2 = C3030c.m4697f(thumbnailUrl);
                }
                if (!strThumbnailLocalPath2.equals(this.f33680r.f34295f.getTag())) {
                    m38465l0(message, thumbnailUrl, strThumbnailLocalPath2);
                }
            }
        }
    }

    /* renamed from: N */
    public final void m38441N() {
        boolean zM38442O;
        ImageTextMessageView imageTextMessageView;
        boolean z11;
        PlaceText placeText;
        HashMap<String, String> mapMo32472G2;
        int i11;
        ImageTextMessageView imageTextMessageView2;
        if (m38447T() || m38433F() || m38430C() || m38440M()) {
            return;
        }
        boolean zM38431D = m38431D();
        if (zM38431D) {
            this.f33680r = this.f33681s;
            zM38442O = false;
        } else {
            zM38442O = m38442O();
            if (zM38442O && (imageTextMessageView = this.f33682t) != null) {
                this.f33680r = imageTextMessageView;
            }
        }
        if (!zM38442O && (imageTextMessageView2 = this.f33682t) != null) {
            imageTextMessageView2.setVisibility(8);
        }
        m38439L();
        this.f33680r.setVisibility(0);
        this.f33680r.setChatRecordCallback(this.f33654H);
        String strM38475y = m38475y(this.f33664b);
        Spannable smiledText = SmileUtils.getSmiledText(getContext(), strM38475y, 1);
        try {
            String stringAttribute = this.f33664b.getStringAttribute("atToInfo");
            if (!TextUtils.isEmpty(stringAttribute)) {
                if (this.f33664b.direct() == EMMessage.Direct.RECEIVE) {
                    i11 = -13421773;
                } else {
                    i11 = -1;
                }
                smiledText = C10031p.m38314a(smiledText, stringAttribute, i11);
            }
        } catch (HyphenateException unused) {
        }
        Spannable spannable = smiledText;
        SpannableStringBuilder spannableStringBuilderM38437J = m38437J(this.f33650D, this.f33664b, this.f33680r.f34290a.getLineHeight(), this.f33680r.f34290a.getLineSpacingExtra());
        TextView textView = this.f33676n;
        if (spannableStringBuilderM38437J != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        C6784m.m24779o(textView, z11);
        if (!zM38431D) {
            if (!TextUtils.isEmpty(spannableStringBuilderM38437J)) {
                this.f33657K = true;
                C6784m.m24776l(this.f33680r.f34290a, spannableStringBuilderM38437J);
                this.f33680r.f34290a.setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                HashMap map = new HashMap();
                InterfaceC8612c interfaceC8612c = this.f33654H;
                if (interfaceC8612c != null && (mapMo32472G2 = interfaceC8612c.mo32472G2(this.f33664b, strM38475y)) != null) {
                    map.putAll(mapMo32472G2);
                }
                C22789q0.m91455h(getContext(), this.f33680r.f34290a, spannable, this.f33659M, -16776961, map);
            }
        }
        if (!this.f33652F) {
            m38458e0(this.f33680r.f34290a);
            this.f33680r.f34290a.setOnClickListener(new ViewOnClickListenerC10068g0(zM38431D));
            m38467n0(strM38475y);
        }
        String stringAttribute2 = this.f33664b.getStringAttribute("placeText", "");
        if (!this.f33652F && !TextUtils.isEmpty(stringAttribute2) && (placeText = (PlaceText) C41243d.m166798a().m107935r(stringAttribute2, PlaceText.class)) != null && placeText.getText() != null) {
            this.f33680r.f34290a.append("\n");
            SpannableString spannableString = new SpannableString(placeText.getText());
            spannableString.setSpan(new C10055a(placeText), 0, spannableString.length(), 33);
            this.f33680r.f34290a.append(spannableString);
        }
        m38461h0();
        m38438K();
    }

    /* renamed from: P */
    public final void m38443P(final EMMessage message, final Attachment attachment) {
        AttVideo att_video = attachment.getAtt_video();
        if (att_video != null) {
            this.f33686x.setVisibility(0);
            setContentDescriptionVideo(att_video);
            m38469p0(this.f33686x, att_video.getCoverUrl(), att_video);
            if (message.direct() == EMMessage.Direct.RECEIVE) {
                this.f33678p.setVisibility(8);
            } else {
                int i11 = C10090z.f33740b[message.status().ordinal()];
                if (i11 != 1 && i11 != 2) {
                    if (i11 == 3) {
                        this.f33672j.setVisibility(8);
                        this.f33678p.setVisibility(0);
                    }
                } else {
                    this.f33678p.setVisibility(8);
                    this.f33672j.setVisibility(8);
                }
            }
            if (!this.f33652F) {
                this.f33686x.setOnLongClickListener(new ViewOnLongClickListenerC10088x(attachment));
            }
        }
    }

    /* renamed from: S */
    public final boolean m38446S(AbstractC40454m aiMessage) {
        String strM166774i = C41236a.m166774i(aiMessage);
        if (!TextUtils.isEmpty(strM166774i)) {
            AttWebPage attWebPage = new AttWebPage();
            attWebPage.setUrl(strM166774i);
            attWebPage.setTitle("图文消息");
            Attachment attachment = new Attachment();
            attachment.setAtt_web(attWebPage);
            attachment.setAttachmentType(25);
            C10006b0.m38164f().m38170g(this.f33664b.getMsgId(), attachment);
            this.f33663a.f28057b = attachment;
            m38429B(attachment);
            return true;
        }
        return false;
    }

    /* renamed from: T */
    public final boolean m38447T() {
        AbstractC40454m abstractC40454mM34085e = C8782t0.m34083d().m34085e(this.f33664b.getMsgId());
        if (abstractC40454mM34085e == null) {
            abstractC40454mM34085e = ChatRecordManager.m32607o0(this.f33664b);
        }
        if (abstractC40454mM34085e == null) {
            abstractC40454mM34085e = ChatRecordManager.m32609p0(this.f33664b);
        }
        if (abstractC40454mM34085e != null) {
            try {
                if (m38446S(abstractC40454mM34085e)) {
                    return true;
                }
                abstractC40454mM34085e.m164449O(getAtToInfoStr());
                m38449V((ViewStub) this.f33656J.findViewById(C8207R.id.view_robot_message));
                RobotAnswerMessageView robotAnswerMessageView = (RobotAnswerMessageView) this.f33656J.findViewById(C8207R.id.v_robot_answer_message);
                this.f33679q = robotAnswerMessageView;
                if (robotAnswerMessageView != null) {
                    robotAnswerMessageView.setVisibility(0);
                    AiMessageView aiMessageView = (AiMessageView) this.f33679q.findViewById(C8207R.id.view_ai_message);
                    aiMessageView.addOnLayoutChangeListener(this.f33658L);
                    aiMessageView.m21076b(abstractC40454mM34085e, null);
                    this.f33680r = this.f33679q;
                    m38439L();
                    C6784m.m24779o(this.f33680r.f34290a, false);
                }
                return true;
            } catch (Exception unused) {
            }
        }
        this.f33680r = (TextMessageView) m38471r0(this.f33680r, C8207R.id.v_text_message);
        C6784m.m24779o(this.f33679q, false);
        return false;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f33667e = (TextView) m38471r0(this, C8207R.id.tv_time);
        this.f33668f = (TextView) m38471r0(this, C8207R.id.tv_tip);
        this.f33669g = (TextView) m38471r0(this, C8207R.id.tv_tip2);
        this.f33670h = (TextView) m38471r0(this, C8207R.id.tv_tip3);
        this.f33688z = (ViewGroup) m38471r0(this, C8207R.id.view_item);
        this.f33647A = (ViewStub) m38471r0(this, C8207R.id.layout_evaluate);
        this.f33648B = m38471r0(this, C8207R.id.view_item_from);
        this.f33649C = m38471r0(this, C8207R.id.view_item_to);
        this.f33651E = (CheckBox) findViewById(C8207R.id.cb_selected);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    /* renamed from: p0 */
    public final boolean m38469p0(final VideoMessageView vmv, String url, AttVideo attVideo) {
        vmv.setTag(url);
        this.f33686x.setOnClickListener(null);
        this.f33686x.f34308b.setVisibility(0);
        return vmv.m38872p(this.f33664b, url, attVideo);
    }

    /* renamed from: r0 */
    public <T extends View> T m38471r0(View view, int i11) {
        T t11 = (T) C6783l.m24761k(view, i11);
        if (t11 != null) {
            t11.setVisibility(8);
        }
        return t11;
    }

    public void setPicUrl(String picUrl) {
        if (!TextUtils.isEmpty(picUrl)) {
            C26119y.m106942q(getContext(), picUrl, this.f33677o, C25727R.drawable.ic_group_head_item);
        } else {
            this.f33677o.setImageResource(C25727R.drawable.ic_group_head_item);
        }
    }

    public void setTipMsg2(String tipMsg2) {
        if (!TextUtils.isEmpty(tipMsg2)) {
            this.f33669g.setVisibility(0);
            this.f33669g.setText(tipMsg2);
        } else {
            this.f33669g.setVisibility(8);
        }
    }

    /* renamed from: v */
    public final void m38472v(String imageId, String imagePath, String remoteUrl) {
        LiveData<File> liveDataM91550o = C22802x.m91550o(getContext(), imagePath, remoteUrl);
        if (liveDataM91550o != null) {
            liveDataM91550o.observeForever(new C10087w(imageId));
        }
    }

    public void setTipMsg(ChatMessageTip chatMessageTip) {
        if (chatMessageTip.getType() == 9) {
            this.f33670h.setMovementMethod(LinkMovementMethod.getInstance());
            CharSequence showMsgChatRecord = chatMessageTip.getShowMsgChatRecord(this.f33654H, getContext());
            if (!TextUtils.isEmpty(showMsgChatRecord)) {
                this.f33670h.setText(showMsgChatRecord);
                this.f33670h.setVisibility(0);
            } else {
                this.f33670h.setVisibility(8);
            }
            chatMessageTip.setChatReportCallback(new C10075k());
            return;
        }
        this.f33668f.setMovementMethod(LinkMovementMethod.getInstance());
        CharSequence showMsgChatRecord2 = chatMessageTip.getShowMsgChatRecord(this.f33654H, getContext());
        if (!TextUtils.isEmpty(showMsgChatRecord2)) {
            int textColor = chatMessageTip.getTextColor();
            if (textColor != 0) {
                try {
                    this.f33668f.setTextColor(textColor);
                } catch (Exception unused) {
                }
            }
            this.f33668f.setText(showMsgChatRecord2);
            this.f33668f.setVisibility(0);
            return;
        }
        this.f33668f.setVisibility(8);
    }

    public void setTipMsg(String tipMsg) {
        if (!TextUtils.isEmpty(tipMsg)) {
            this.f33668f.setVisibility(0);
            this.f33668f.setText(tipMsg);
        } else {
            this.f33668f.setVisibility(8);
        }
    }
}
