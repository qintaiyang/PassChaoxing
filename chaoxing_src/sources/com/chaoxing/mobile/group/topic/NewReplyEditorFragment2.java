package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseFragment2;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.SmileFragment;
import com.chaoxing.mobile.chat.p217ui.VoiceInputFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.OperationAuth;
import com.chaoxing.mobile.group.ReplySetting;
import com.chaoxing.mobile.group.TopicReply;
import com.chaoxing.mobile.group.p230ui.TopicOperationFragment;
import com.chaoxing.mobile.group.topic.ReplySelectImageFragment;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.heytap.mcssdk.constant.C27107a;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import p1122yh.C41637d;
import p509d9.InterfaceC32467c;
import p571fa.HandlerC33023b;
import p578fh.C33065c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewReplyEditorFragment2 extends BaseFragment2 implements InterfaceC32467c {

    /* renamed from: A */
    public View f49381A;

    /* renamed from: B */
    public ImageView f49382B;

    /* renamed from: C */
    public AlbumItem f49383C;

    /* renamed from: C0 */
    public TopicReply f49384C0;

    /* renamed from: J */
    public View f49391J;

    /* renamed from: K */
    public View f49392K;

    /* renamed from: L */
    public boolean f49393L;

    /* renamed from: N */
    public boolean f49395N;

    /* renamed from: O */
    public boolean f49396O;

    /* renamed from: P */
    public boolean f49397P;

    /* renamed from: P0 */
    public Group f49398P0;

    /* renamed from: Q */
    public boolean f49399Q;

    /* renamed from: R */
    public boolean f49400R;

    /* renamed from: S */
    public boolean f49401S;

    /* renamed from: V */
    public String f49404V;

    /* renamed from: V0 */
    public ReplySetting f49405V0;

    /* renamed from: W */
    public View f49406W;

    /* renamed from: W0 */
    public OperationAuth f49407W0;

    /* renamed from: a0 */
    public View f49414a0;

    /* renamed from: b0 */
    public AppCompatTextView f49416b0;

    /* renamed from: c0 */
    public boolean f49418c0;

    /* renamed from: e1 */
    public InterfaceC14320r f49421e1;

    /* renamed from: i */
    public Activity f49422i;

    /* renamed from: j */
    public String f49423j;

    /* renamed from: k */
    public String f49424k;

    /* renamed from: l */
    public int f49425l;

    /* renamed from: m */
    public ArrayList<AlbumItem> f49426m;

    /* renamed from: n */
    public int f49427n;

    /* renamed from: o */
    public int f49428o;

    /* renamed from: p */
    public ImageView f49429p;

    /* renamed from: q */
    public TextView f49430q;

    /* renamed from: r */
    public AtToInBlueEditText f49431r;

    /* renamed from: s */
    public TextView f49432s;

    /* renamed from: t */
    public TextView f49433t;

    /* renamed from: u */
    public ReplySelectImageFragment f49434u;

    /* renamed from: v */
    public View f49435v;

    /* renamed from: x */
    public TopicOperationFragment f49437x;

    /* renamed from: y */
    public SmileFragment f49438y;

    /* renamed from: z */
    public C22758b f49439z;

    /* renamed from: w */
    public int f49436w = 0;

    /* renamed from: D */
    public String f49385D = "tag_voice";

    /* renamed from: E */
    public String f49386E = "tag_image";

    /* renamed from: F */
    public String f49387F = "tag_operation";

    /* renamed from: G */
    public String f49388G = "tag_smile";

    /* renamed from: H */
    public String f49389H = "tag_none";

    /* renamed from: I */
    public String f49390I = "tag_voice_input";

    /* renamed from: M */
    public List<Attachment> f49394M = new ArrayList();

    /* renamed from: T */
    public Handler f49402T = new HandlerC33023b(this);

    /* renamed from: U */
    public String f49403U = "";

    /* renamed from: X */
    public String f49408X = this.f49389H;

    /* renamed from: Y */
    public String f49410Y = "";

    /* renamed from: Z */
    public int f49412Z = 0;

    /* renamed from: X0 */
    public ReplySelectImageFragment.InterfaceC14333m f49409X0 = new C14313k();

    /* renamed from: Y0 */
    public InterfaceC9915k3 f49411Y0 = new C14314l();

    /* renamed from: Z0 */
    public boolean f49413Z0 = false;

    /* renamed from: a1 */
    public boolean f49415a1 = false;

    /* renamed from: b1 */
    public VoiceInputFragment.InterfaceC9849g f49417b1 = new C14305c();

    /* renamed from: c1 */
    public View.OnTouchListener f49419c1 = new ViewOnTouchListenerC14306d();

    /* renamed from: d1 */
    public TextWatcher f49420d1 = new C14307e();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$a */
    public class RunnableC14303a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14303a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment2.this.f49435v.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$b */
    public class RunnableC14304b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14304b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment2.this.f49435v.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$c */
    public class C14305c implements VoiceInputFragment.InterfaceC9849g {
        public C14305c() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: B */
        public void mo34557B() {
            NewReplyEditorFragment2.this.f49413Z0 = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: C */
        public void mo34558C() {
            NewReplyEditorFragment2.this.f49391J.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: G0 */
        public void mo34559G0() {
            NewReplyEditorFragment2.this.m55340la();
            NewReplyEditorFragment2.this.m55322Ia(0);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: I */
        public void mo34560I(boolean show) {
            NewReplyEditorFragment2.this.f49406W.setVisibility(show ? 8 : 0);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: R1 */
        public void mo34562R1(Attachment attachment, String recognizeResult) {
            if (attachment != null) {
                NewReplyEditorFragment2.this.f49394M.add(attachment);
            }
            if (C26117w.m106867s(recognizeResult)) {
                recognizeResult = "";
            }
            String replyContent = NewReplyEditorFragment2.this.f49431r.getReplyContent();
            if (!C26117w.m106867s(replyContent)) {
                recognizeResult = replyContent.concat(recognizeResult);
            }
            NewReplyEditorFragment2.this.m55327Na(recognizeResult);
            NewReplyEditorFragment2.this.f49413Z0 = false;
            NewReplyEditorFragment2.this.f49415a1 = false;
            NewReplyEditorFragment2.this.f49391J.setVisibility(8);
            NewReplyEditorFragment2.this.f49392K.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S1 */
        public void mo34564S1(int recordMode, File recordFile, String result, long soundLength) {
            NewReplyEditorFragment2.this.f49415a1 = true;
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Y */
        public void mo34565Y() {
            NewReplyEditorFragment2.this.f49413Z0 = false;
            NewReplyEditorFragment2.this.f49415a1 = false;
            NewReplyEditorFragment2.this.f49391J.setVisibility(8);
            NewReplyEditorFragment2.this.f49392K.setVisibility(8);
            NewReplyEditorFragment2 newReplyEditorFragment2 = NewReplyEditorFragment2.this;
            newReplyEditorFragment2.m55316Aa(newReplyEditorFragment2.f49436w);
            NewReplyEditorFragment2.this.f49406W.setVisibility(0);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: j1 */
        public void mo34566j1() {
            NewReplyEditorFragment2.this.f49413Z0 = false;
            NewReplyEditorFragment2 newReplyEditorFragment2 = NewReplyEditorFragment2.this;
            newReplyEditorFragment2.m55316Aa(newReplyEditorFragment2.f49436w);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: v */
        public void mo34567v() {
            NewReplyEditorFragment2.this.f49413Z0 = false;
            NewReplyEditorFragment2.this.f49391J.setVisibility(8);
            NewReplyEditorFragment2.this.f49392K.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: Q1 */
        public void mo34561Q1(boolean remove) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: A */
        public void mo34556A() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.VoiceInputFragment.InterfaceC9849g
        /* renamed from: S0 */
        public void mo34563S0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$d */
    public class ViewOnTouchListenerC14306d implements View.OnTouchListener {

        /* renamed from: a */
        public PointF f49441a = new PointF();

        public ViewOnTouchListenerC14306d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() != 0) {
                PointF pointF = this.f49441a;
                float f11 = pointF.x;
                if (f11 >= 0.0f) {
                    event.setLocation(f11, pointF.y);
                    return false;
                }
                return false;
            }
            if (NewReplyEditorFragment2.this.f49435v.getVisibility() == 0) {
                this.f49441a.set(event.getX(), event.getY());
            } else {
                this.f49441a.set(-1.0f, -1.0f);
            }
            NewReplyEditorFragment2.this.f49435v.setVisibility(8);
            NewReplyEditorFragment2.this.m55322Ia(8);
            NewReplyEditorFragment2.this.f49381A.setVisibility(8);
            NewReplyEditorFragment2.this.m55319Ea();
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$e */
    public class C14307e implements TextWatcher {
        public C14307e() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            if (s11 != null && s11.length() > 10000) {
                String string = s11.subSequence(start, count + start).toString();
                if (string.contains("LExif")) {
                    NewReplyEditorFragment2.this.f49431r.setText(s11.toString().replace(string, "[图片]"));
                    NewReplyEditorFragment2.this.f49431r.setSelection(NewReplyEditorFragment2.this.f49431r.getText().length());
                }
            }
            NewReplyEditorFragment2.this.m55349xa();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$f */
    public class DialogInterfaceOnClickListenerC14308f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f49444a;

        public DialogInterfaceOnClickListenerC14308f(final boolean val$isSubmit) {
            this.f49444a = val$isSubmit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23913a.m97464F0();
            if (this.f49444a) {
                NewReplyEditorFragment2.this.m55326Ma();
            } else {
                NewReplyEditorFragment2.this.m55343ra();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$g */
    public class C14309g implements C22784o.j {
        public C14309g() {
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: x */
        public void mo46807x(Attachment attachment) {
            NewReplyEditorFragment2.this.f49394M.add(attachment);
            NewReplyEditorFragment2.this.m55326Ma();
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: a */
        public void mo46806a(String errorMsg) {
            if (!TextUtils.isEmpty(errorMsg)) {
                C6518a.m23606k(NewReplyEditorFragment2.this.f49422i, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$h */
    public class ViewOnClickListenerC14310h implements View.OnClickListener {
        public ViewOnClickListenerC14310h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (NewReplyEditorFragment2.this.f49418c0) {
                NewReplyEditorFragment2.this.f49418c0 = false;
                NewReplyEditorFragment2.this.m55313ya(C25727R.drawable.icon_anonymity_unchecked);
                if (NewReplyEditorFragment2.this.isAdded()) {
                    NewReplyEditorFragment2.this.f49416b0.setTextColor(NewReplyEditorFragment2.this.getResources().getColor(C25727R.color.gray_b3b3b3));
                }
                if (NewReplyEditorFragment2.this.f49421e1 != null) {
                    NewReplyEditorFragment2.this.f49421e1.mo55356g(false);
                }
            } else if (NewReplyEditorFragment2.this.isAdded()) {
                NewReplyEditorFragment2.this.m55272Ba();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$i */
    public class DialogInterfaceOnClickListenerC14311i implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49448a;

        public DialogInterfaceOnClickListenerC14311i(final CustomerDialog val$cd) {
            this.f49448a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49448a.dismiss();
            NewReplyEditorFragment2.this.f49418c0 = false;
            NewReplyEditorFragment2.this.m55313ya(C25727R.drawable.icon_anonymity_unchecked);
            if (NewReplyEditorFragment2.this.isAdded()) {
                NewReplyEditorFragment2.this.f49416b0.setTextColor(NewReplyEditorFragment2.this.getResources().getColor(C25727R.color.gray_b3b3b3));
            }
            if (NewReplyEditorFragment2.this.f49421e1 != null) {
                NewReplyEditorFragment2.this.f49421e1.mo55356g(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$j */
    public class DialogInterfaceOnClickListenerC14312j implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f49450a;

        public DialogInterfaceOnClickListenerC14312j(final CustomerDialog val$cd) {
            this.f49450a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f49450a.dismiss();
            NewReplyEditorFragment2.this.f49418c0 = true;
            NewReplyEditorFragment2.this.m55313ya(C25727R.drawable.icon_anonymity_checked);
            if (NewReplyEditorFragment2.this.isAdded()) {
                NewReplyEditorFragment2.this.f49416b0.setTextColor(NewReplyEditorFragment2.this.getResources().getColor(C25727R.color.blue_0099ff));
            }
            if (NewReplyEditorFragment2.this.f49421e1 != null) {
                NewReplyEditorFragment2.this.f49421e1.mo55356g(NewReplyEditorFragment2.this.f49418c0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$k */
    public class C14313k implements ReplySelectImageFragment.InterfaceC14333m {
        public C14313k() {
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: a */
        public void mo55260a() {
            if (NewReplyEditorFragment2.this.f49411Y0 != null) {
                NewReplyEditorFragment2.this.f49411Y0.mo29754F1(C8207R.string.attach_voice_input);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: b */
        public void mo55261b() {
            if (NewReplyEditorFragment2.this.f49411Y0 != null) {
                NewReplyEditorFragment2.this.f49411Y0.mo29754F1(C8207R.string.attach_voice);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: c */
        public void mo55262c(Uri videoUri) throws IllegalArgumentException {
            if (NewReplyEditorFragment2.this.isAdded()) {
                NewReplyEditorFragment2.this.m55287Oa(videoUri);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: d */
        public boolean mo55263d() {
            return NewReplyEditorFragment2.this.f49397P;
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: e */
        public void mo55264e(int count) {
            NewReplyEditorFragment2.this.m55318Da(count);
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: f */
        public Activity mo55265f() {
            if (NewReplyEditorFragment2.this.isAdded()) {
                return NewReplyEditorFragment2.this.f49422i;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$l */
    public class C14314l extends C41637d {
        public C14314l() {
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: F1 */
        public void mo29754F1(int operation) {
            if (NewReplyEditorFragment2.this.isAdded()) {
                boolean zBooleanValue = ((Boolean) C22775j0.m91366e(NewReplyEditorFragment2.this.f49422i, C22784o.f84163e, Boolean.FALSE)).booleanValue();
                if (operation == C8207R.string.attach_video) {
                    if (zBooleanValue) {
                        C22784o.m91400F(NewReplyEditorFragment2.this.f49422i, NewReplyEditorFragment2.this.f49433t);
                        return;
                    } else {
                        C22784o.m91418r(NewReplyEditorFragment2.this);
                        return;
                    }
                }
                if (zBooleanValue) {
                    C6518a.m23606k(NewReplyEditorFragment2.this.f49422i, "视频上传中,请稍后...").m23623s();
                    return;
                }
                if (VoiceCallManager.m32820i0() && (operation == C8207R.string.attach_voice || operation == C8207R.string.attach_live)) {
                    C6518a.m23606k(NewReplyEditorFragment2.this.f49422i, "正在语音通话，请稍后再试").m23623s();
                    return;
                }
                if (NewReplyEditorFragment2.this.f49381A.getVisibility() == 0) {
                    NewReplyEditorFragment2.this.f49381A.setVisibility(8);
                }
                if (operation == C8207R.string.attach_take_pic) {
                    ReplySelectImageFragment replySelectImageFragment = NewReplyEditorFragment2.this.f49434u;
                    Activity activity = NewReplyEditorFragment2.this.f49422i;
                    NewReplyEditorFragment2 newReplyEditorFragment2 = NewReplyEditorFragment2.this;
                    replySelectImageFragment.m55407ga(activity, newReplyEditorFragment2, newReplyEditorFragment2.f49413Z0);
                    return;
                }
                if (operation == C8207R.string.attach_picture) {
                    ReplySelectImageFragment replySelectImageFragment2 = NewReplyEditorFragment2.this.f49434u;
                    Activity activity2 = NewReplyEditorFragment2.this.f49422i;
                    NewReplyEditorFragment2 newReplyEditorFragment22 = NewReplyEditorFragment2.this;
                    replySelectImageFragment2.m55400Z9(activity2, newReplyEditorFragment22, newReplyEditorFragment22.f49427n, 0);
                    return;
                }
                if (operation == C8207R.string.attach_voice_input) {
                    NewReplyEditorFragment2.this.m55324Ka();
                    return;
                }
                if (operation != C8207R.string.attach_aubum) {
                    if (NewReplyEditorFragment2.this.f49421e1 != null) {
                        NewReplyEditorFragment2.this.f49421e1.mo55352a(operation, NewReplyEditorFragment2.this.m55335ga(), NewReplyEditorFragment2.this.m55334fa(), NewReplyEditorFragment2.this.f49431r.getRemindList(), NewReplyEditorFragment2.this.m55336ha(), NewReplyEditorFragment2.this.f49394M);
                    }
                } else {
                    ReplySelectImageFragment replySelectImageFragment3 = NewReplyEditorFragment2.this.f49434u;
                    Activity activity3 = NewReplyEditorFragment2.this.f49422i;
                    NewReplyEditorFragment2 newReplyEditorFragment23 = NewReplyEditorFragment2.this;
                    replySelectImageFragment3.m55400Z9(activity3, newReplyEditorFragment23, newReplyEditorFragment23.f49427n, 2);
                }
            }
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            NewReplyEditorFragment2.this.m55328Z9(smileData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$m */
    public class C14315m implements InterfaceC40499d<AlbumItem> {
        public C14315m() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AlbumItem imageItem) {
            String mediaPath;
            if (NewReplyEditorFragment2.this.isAdded() && imageItem != null) {
                NewReplyEditorFragment2.this.f49383C = imageItem;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long tokenTime = imageItem.getTokenTime();
                if (jCurrentTimeMillis - tokenTime >= C27107a.f102060h) {
                    NewReplyEditorFragment2.this.f49381A.setVisibility(8);
                    return;
                }
                SharedPreferences sharedPreferences = NewReplyEditorFragment2.this.f49422i.getSharedPreferences("recent_picture", 0);
                if (tokenTime <= sharedPreferences.getLong("last_picture_time", 0L)) {
                    NewReplyEditorFragment2.this.f49381A.setVisibility(8);
                    return;
                }
                NewReplyEditorFragment2.this.f49381A.setVisibility(0);
                String thumbPath = imageItem.getThumbPath();
                if (C6782k.m24737l(thumbPath)) {
                    mediaPath = imageItem.getMediaPath();
                } else {
                    if (!new File(thumbPath).exists()) {
                        thumbPath = imageItem.getMediaPath();
                    }
                    mediaPath = thumbPath;
                }
                ComponentCallbacks2C5403c.m17352C(NewReplyEditorFragment2.this.f49422i).load("file://" + mediaPath).m17547m1(NewReplyEditorFragment2.this.f49382B);
                sharedPreferences.edit().putLong("last_picture_time", tokenTime).commit();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$n */
    public class C14316n implements InterfaceC40498c<AlbumItem> {
        public C14316n() {
        }

        /* renamed from: a */
        public AlbumItem m55351a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                AlbumItem albumItemM91292e = NewReplyEditorFragment2.this.f49439z.m91292e(NewReplyEditorFragment2.this.getActivity());
                NBSRunnableInstrumentation.sufRunMethod(this);
                return albumItemM91292e;
            } catch (Exception e11) {
                e11.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ AlbumItem doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlbumItem albumItemM55351a = m55351a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItemM55351a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$o */
    public class RunnableC14317o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14317o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment2.this.f49435v.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$p */
    public class RunnableC14318p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14318p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment2.this.f49435v.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$q */
    public class ViewOnClickListenerC14319q implements View.OnClickListener {
        public ViewOnClickListenerC14319q() {
        }

        public /* synthetic */ ViewOnClickListenerC14319q(NewReplyEditorFragment2 newReplyEditorFragment2, ViewOnClickListenerC14310h viewOnClickListenerC14310h) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnSubmit) {
                NewReplyEditorFragment2.this.m55333ea();
            } else if (id2 == C8207R.id.btnSelectImage) {
                NewReplyEditorFragment2.this.m55332da();
            } else if (id2 == C8207R.id.btn_smilies) {
                NewReplyEditorFragment2 newReplyEditorFragment2 = NewReplyEditorFragment2.this;
                newReplyEditorFragment2.m55321Ha(newReplyEditorFragment2.f49388G);
            } else if (id2 == C8207R.id.ll_new_picture) {
                NewReplyEditorFragment2.this.m55329aa();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment2$r */
    public interface InterfaceC14320r {
        /* renamed from: a */
        void mo55352a(int opt, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);

        /* renamed from: b */
        void mo55353b(String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);

        /* renamed from: c */
        void mo55354c(int recordMode, File recordFile, String result, long soundLength, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);

        /* renamed from: d */
        void mo55355d(String replyText, List<AlbumItem> images);

        /* renamed from: g */
        void mo55356g(boolean state);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m55272Ba() {
        if (this.f49435v.getVisibility() == 8) {
            m55321Ha(this.f49387F);
        }
        CustomerDialog customerDialog = new CustomerDialog(this.f49422i);
        ReplySetting replySetting = this.f49405V0;
        if (replySetting == null || replySetting.getRecordAnonymousScore() != 1) {
            customerDialog.m24858C(getString(C8207R.string.topic_anonymity_post));
        } else {
            customerDialog.m24858C(getString(C8207R.string.topic_anonymity_add));
        }
        customerDialog.m24864I(getString(C8207R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC14311i(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.cc_confirm), new DialogInterfaceOnClickListenerC14312j(customerDialog));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m55287Oa(Uri uri) throws IllegalArgumentException {
        C22784o.m91425z(this.f49422i, uri, new C14309g(), this.f49433t);
    }

    private void initView(View view) {
        ImageView imageView = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f49429p = imageView;
        imageView.setImportantForAccessibility(2);
        this.f49430q = (TextView) view.findViewById(C8207R.id.tvImageCount);
        this.f49431r = (AtToInBlueEditText) view.findViewById(C8207R.id.etReplyText);
        TextView textView = (TextView) view.findViewById(C8207R.id.btn_smilies);
        this.f49432s = textView;
        textView.setContentDescription("表情按钮");
        TextView textView2 = (TextView) view.findViewById(C8207R.id.btnSubmit);
        this.f49433t = textView2;
        textView2.setEnabled(false);
        this.f49435v = view.findViewById(C8207R.id.rlOperaPanel);
        this.f49381A = view.findViewById(C8207R.id.ll_new_picture);
        this.f49382B = (ImageView) view.findViewById(C8207R.id.img_new_picture);
        View viewFindViewById = view.findViewById(C8207R.id.tvUploading);
        this.f49391J = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.cover);
        this.f49392K = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f49406W = view.findViewById(C8207R.id.rlTextPanel);
        if (this.f49426m.size() > 0) {
            this.f49430q.setText(this.f49426m.size() + "");
            this.f49430q.setVisibility(0);
        }
        this.f49414a0 = view.findViewById(C8207R.id.il_anonymity);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(C8207R.id.cb_selector);
        this.f49416b0 = appCompatTextView;
        appCompatTextView.setOnClickListener(new ViewOnClickListenerC14310h());
        if (this.f49399Q) {
            this.f49418c0 = true;
            m55313ya(C25727R.drawable.icon_anonymity_checked);
            if (isAdded()) {
                this.f49416b0.setTextColor(getResources().getColor(C25727R.color.blue_0099ff));
            }
        } else {
            this.f49418c0 = false;
            m55313ya(C25727R.drawable.icon_anonymity_unchecked);
            if (isAdded()) {
                this.f49416b0.setTextColor(getResources().getColor(C25727R.color.gray_b3b3b3));
            }
        }
        InterfaceC14320r interfaceC14320r = this.f49421e1;
        if (interfaceC14320r != null) {
            interfaceC14320r.mo55356g(this.f49399Q);
        }
        OperationAuth operationAuth = this.f49407W0;
        if (operationAuth == null || operationAuth.getCanAnonymousAddReply() != 1) {
            Group group = this.f49398P0;
            if (group == null || group.getGroupAuth() == null || this.f49398P0.getGroupAuth().getAnonymousAddReply() != 1 || this.f49384C0 != null) {
                this.f49414a0.setVisibility(8);
            } else {
                this.f49414a0.setVisibility(0);
            }
        } else {
            this.f49414a0.setVisibility(0);
        }
        Group group2 = this.f49398P0;
        if (group2 != null) {
            int prohibitReplyPasting = group2.getProhibitReplyPasting();
            AtToInBlueEditText atToInBlueEditText = this.f49431r;
            if (atToInBlueEditText != null) {
                atToInBlueEditText.setProhibitReplyPasting(prohibitReplyPasting);
                this.f49431r.setUserRole(this.f49400R);
            }
        }
    }

    /* renamed from: ma */
    private void m55298ma() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("historyImages", this.f49426m);
        bundle.putInt("canChooseOriginalImg", this.f49427n);
        bundle.putInt("imageMaxCount", this.f49425l);
        bundle.putBoolean("isFromMain", this.f49397P);
        bundle.putString("from", this.f49403U);
        this.f49434u = ReplySelectImageFragment.m55369X9(bundle);
        TopicOperationFragment topicOperationFragment = new TopicOperationFragment();
        this.f49437x = topicOperationFragment;
        topicOperationFragment.m60368q9(true);
        this.f49437x.m60366o9(this.f49396O);
        this.f49437x.m60370s9(this.f49395N);
        this.f49437x.m60365n9(this.f49401S);
        this.f49438y = new SmileFragment();
        this.f49434u.m55405ea(this.f49409X0);
    }

    /* renamed from: qa */
    public static NewReplyEditorFragment2 m55304qa(Bundle args) {
        NewReplyEditorFragment2 newReplyEditorFragment2 = new NewReplyEditorFragment2();
        newReplyEditorFragment2.setArguments(args);
        return newReplyEditorFragment2;
    }

    /* renamed from: Ea */
    public void m55319Ea() {
        C8162a.m31306f(this.f49431r, 50);
    }

    /* renamed from: Ha */
    public final void m55321Ha(String stag) {
        if (this.f49435v.getVisibility() != 8 && C26117w.m106852d(stag, this.f49408X)) {
            onBackPressed();
            return;
        }
        if (stag == this.f49388G) {
            m55325La();
            return;
        }
        if (stag == this.f49385D) {
            m55324Ka();
        } else if (stag == this.f49387F) {
            m55320Ga();
        } else if (stag == this.f49386E) {
            m55317Ca();
        }
    }

    /* renamed from: Ia */
    public void m55322Ia(int showType) {
        if (showType == 0) {
            m55324Ka();
        } else {
            m55339ka();
        }
        if (!this.f49413Z0 || this.f49415a1) {
            return;
        }
        boolean z11 = showType == 0;
        if (z11) {
            EventBus.getDefault().post(new C33065c(z11));
            this.f49393L = false;
        } else {
            if (this.f49393L) {
                return;
            }
            EventBus.getDefault().post(new C33065c(z11));
            this.f49393L = true;
        }
    }

    /* renamed from: Ja */
    public void m55323Ja(final boolean isSubmit) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        if (this.f49415a1) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC14308f(isSubmit));
        customerDialog.show();
    }

    /* renamed from: Ma */
    public final void m55326Ma() {
        if (this.f49421e1 != null) {
            this.f49433t.setEnabled(false);
            this.f49421e1.mo55353b(m55335ga(), m55334fa(), this.f49431r.getRemindList(), m55336ha(), this.f49394M);
        }
    }

    /* renamed from: Na */
    public final void m55327Na(String result) {
        if (this.f49421e1 != null) {
            this.f49433t.setEnabled(false);
            this.f49421e1.mo55353b(result, m55334fa(), this.f49431r.getRemindList(), m55336ha(), this.f49394M);
        }
    }

    /* renamed from: Z9 */
    public final void m55328Z9(SmileUtils.C10002a smileData) {
        try {
            if ("[del]".equals(smileData.f33455a)) {
                this.f49431r.onKeyDown(67, new KeyEvent(0, 67));
                return;
            }
            int selectionStart = this.f49431r.getSelectionStart();
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(this.f49422i, smileData.f33455a, 20);
            Editable editableText = this.f49431r.getEditableText();
            if (selectionStart >= 0 && selectionStart < editableText.length()) {
                editableText.insert(selectionStart, smiledTextByIconSize);
                return;
            }
            editableText.append((CharSequence) smiledTextByIconSize);
        } catch (Exception unused) {
        }
    }

    /* renamed from: aa */
    public final void m55329aa() {
        this.f49381A.setVisibility(8);
        if (this.f49383C == null) {
            return;
        }
        m55317Ca();
        this.f49434u.m55390H9(this.f49383C);
    }

    /* renamed from: ba */
    public final AlbumItem m55330ba(Attachment attachment) {
        AlbumItem albumItem = new AlbumItem();
        AttVideo att_video = attachment.getAtt_video();
        if (!C26117w.m106867s(att_video.getObjectId2())) {
            albumItem.setId(att_video.getObjectId2());
        } else {
            if (C26117w.m106867s(att_video.getObjectId())) {
                return null;
            }
            albumItem.setId(att_video.getObjectId());
        }
        albumItem.setMediaPath(null);
        albumItem.setOtherTag(att_video.getResid());
        albumItem.setSize(att_video.getFileLength());
        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_VIDEO.ordinal());
        albumItem.setHeight(att_video.getVideoHeight());
        albumItem.setWidth(att_video.getVideoWidth());
        albumItem.setDuration(att_video.getVideoLength());
        albumItem.setSuffix(att_video.getType());
        albumItem.setFileTitle(att_video.getFileTitle());
        albumItem.setThumbPath(att_video.getCoverUrl());
        return albumItem;
    }

    /* renamed from: da */
    public void m55332da() {
        if (this.f49413Z0 || this.f49415a1) {
            m55340la();
            m55322Ia(0);
        } else if (this.f49412Z > 0 || !this.f49397P) {
            m55321Ha(this.f49386E);
        } else {
            m55321Ha(this.f49387F);
        }
    }

    /* renamed from: fa */
    public String m55334fa() {
        return this.f49431r.getAtToNameJsonString();
    }

    /* renamed from: ga */
    public String m55335ga() {
        return this.f49431r.getReplyContent().trim();
    }

    /* renamed from: ha */
    public ArrayList<AlbumItem> m55336ha() {
        return (this.f49434u.m55398S9().size() != 0 || this.f49412Z == 0) ? this.f49434u.m55398S9() : this.f49426m;
    }

    /* renamed from: ia */
    public final boolean m55337ia() {
        return this.f49412Z != 0;
    }

    /* renamed from: ja */
    public boolean m55338ja() {
        return this.f49435v.getVisibility() == 8 && this.f49381A.getVisibility() == 8;
    }

    /* renamed from: ka */
    public void m55339ka() {
        this.f49435v.setVisibility(8);
        this.f49408X = this.f49389H;
        if (isAdded()) {
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49385D);
            if (fragmentFindFragmentByTag != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(this.f49387F);
            if (fragmentFindFragmentByTag2 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(this.f49386E);
            if (fragmentFindFragmentByTag3 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag4 = getChildFragmentManager().findFragmentByTag(this.f49388G);
            if (fragmentFindFragmentByTag4 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag4).commitAllowingStateLoss();
            }
        }
    }

    /* renamed from: la */
    public void m55340la() {
        ((InputMethodManager) this.f49422i.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f49431r.getWindowToken(), 0);
    }

    /* renamed from: na */
    public final void m55341na() {
        this.f49431r.setHint(this.f49423j);
        if (!C26117w.m106865q(this.f49424k)) {
            Spannable smiledTextByIconSize = SmileUtils.getSmiledTextByIconSize(getActivity(), this.f49424k, 20);
            this.f49431r.setText(smiledTextByIconSize);
            this.f49431r.setSelection(smiledTextByIconSize.length());
        }
        m55349xa();
    }

    /* renamed from: oa */
    public final void m55342oa() {
        ViewOnClickListenerC14310h viewOnClickListenerC14310h = null;
        this.f49429p.setOnClickListener(new ViewOnClickListenerC14319q(this, viewOnClickListenerC14310h));
        this.f49432s.setOnClickListener(new ViewOnClickListenerC14319q(this, viewOnClickListenerC14310h));
        this.f49433t.setOnClickListener(new ViewOnClickListenerC14319q(this, viewOnClickListenerC14310h));
        this.f49381A.setOnClickListener(new ViewOnClickListenerC14319q(this, viewOnClickListenerC14310h));
        this.f49431r.addTextChangedListener(this.f49420d1);
        this.f49431r.setOnTouchListener(this.f49419c1);
        this.f49437x.m60367p9(this.f49411Y0);
        this.f49438y.m37896q9(this.f49411Y0);
    }

    /* renamed from: ra */
    public void m55343ra() {
        InterfaceC14320r interfaceC14320r = this.f49421e1;
        if (interfaceC14320r != null) {
            interfaceC14320r.mo55355d(this.f49431r.getReplyContent(), m55336ha());
        }
    }

    /* renamed from: sa */
    public void m55344sa() {
        this.f49433t.setEnabled(true);
        m55349xa();
    }

    /* renamed from: ua */
    public void m55346ua() {
        if (this.f49413Z0 || this.f49415a1) {
            m55323Ja(false);
        } else {
            m55343ra();
        }
    }

    /* renamed from: va */
    public final void m55347va() {
        if (C26117w.m106852d(this.f49408X, this.f49385D)) {
            this.f49408X = this.f49389H;
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49385D);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
    }

    /* renamed from: wa */
    public void m55348wa(InterfaceC14320r onReplyListener) {
        this.f49421e1 = onReplyListener;
    }

    /* renamed from: xa */
    public final void m55349xa() {
        if (C26117w.m106865q(this.f49431r.getText().toString()) && this.f49412Z <= 0 && this.f49394M.isEmpty()) {
            this.f49433t.setEnabled(false);
        } else {
            this.f49433t.setEnabled(true);
        }
    }

    /* renamed from: Fa */
    private void m55277Fa() {
        C40496a.m164886b().mo31222a(new C14316n()).mo31205b(new C14315m());
    }

    /* renamed from: pa */
    private boolean m55302pa() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49398P0 = (Group) arguments.getParcelable("group");
        this.f49405V0 = (ReplySetting) arguments.getParcelable("replySetting");
        this.f49407W0 = (OperationAuth) arguments.getParcelable("operationAuth");
        this.f49399Q = arguments.getBoolean("anonymousOpenState", false);
        this.f49423j = arguments.getString("hintText");
        this.f49424k = arguments.getString("historyText");
        this.f49425l = arguments.getInt("imageMaxCount");
        ArrayList<AlbumItem> parcelableArrayList = arguments.getParcelableArrayList("historyImages");
        this.f49426m = parcelableArrayList;
        if (parcelableArrayList == null) {
            this.f49426m = new ArrayList<>();
        }
        this.f49412Z = this.f49426m.size();
        this.f49427n = arguments.getInt("canChooseOriginalImg");
        this.f49428o = arguments.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f49395N = arguments.getBoolean("showExam", false);
        this.f49396O = arguments.getBoolean("isManager", false);
        this.f49401S = arguments.getBoolean("isCourseGroup", false);
        this.f49397P = arguments.getBoolean("isFromMain", false);
        this.f49400R = arguments.getBoolean("isRoleStudent", false);
        this.f49384C0 = (TopicReply) arguments.getParcelable("editReply");
        this.f49403U = arguments.getString("from");
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachments");
        if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
            m55331ca(parcelableArrayList2);
        }
        this.f49436w = this.f49428o;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m55313ya(int id2) {
        Drawable drawable;
        if (isAdded() && (drawable = getResources().getDrawable(id2)) != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f49416b0.setCompoundDrawables(drawable, null, null, null);
        }
    }

    /* renamed from: za */
    private void m55315za() {
        m55341na();
        m55316Aa(this.f49436w);
        if (this.f49436w == 1) {
            m55277Fa();
        }
    }

    /* renamed from: Aa */
    public final void m55316Aa(int type) {
        C6335d.m22919d().mo22909i("NewReplyEditorFragment2", "------setupPane-----type====" + type);
        m55347va();
        this.f49435v.setVisibility(8);
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        return;
                    }
                    m55325La();
                    return;
                } else {
                    m55339ka();
                    m55319Ea();
                    this.f49429p.setClickable(false);
                    return;
                }
            }
            C6335d.m22919d().mo22909i("NewReplyEditorFragment2", "------setupPane-----isMainReply====" + this.f49397P + "----!hasImages()==" + (true ^ m55337ia()));
            if (this.f49397P && !m55337ia()) {
                m55320Ga();
                return;
            } else {
                m55317Ca();
                return;
            }
        }
        m55339ka();
        m55319Ea();
    }

    /* renamed from: Ca */
    public final void m55317Ca() {
        if (!isAdded()) {
            return;
        }
        m55340la();
        String str = this.f49386E;
        this.f49408X = str;
        this.f49410Y = str;
        this.f49381A.setVisibility(8);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49386E);
        if (fragmentFindFragmentByTag == null) {
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f49434u, this.f49386E).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(this.f49385D);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(this.f49387F);
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag4 = getChildFragmentManager().findFragmentByTag(this.f49388G);
        if (fragmentFindFragmentByTag4 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag4).commitAllowingStateLoss();
        }
        this.f49402T.postDelayed(new RunnableC14318p(), 100L);
    }

    /* renamed from: Da */
    public final void m55318Da(int count) {
        C6335d.m22919d().mo22909i("NewReplyEditorFragment2", "------showImagePanel-----count====" + count);
        this.f49412Z = count;
        if (count != 0) {
            this.f49436w = 1;
            m55317Ca();
            this.f49430q.setText(count + "");
            this.f49430q.setVisibility(0);
        } else {
            C6335d.m22919d().mo22909i("NewReplyEditorFragment2", "------showImagePanel-----mInputType====" + this.f49428o);
            int i11 = this.f49436w;
            if (i11 != 0) {
                m55316Aa(i11);
            }
            this.f49430q.setVisibility(8);
        }
        m55349xa();
    }

    /* renamed from: Ga */
    public final void m55320Ga() {
        m55340la();
        this.f49381A.setVisibility(8);
        String str = this.f49387F;
        this.f49408X = str;
        this.f49410Y = str;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49387F);
        if (fragmentFindFragmentByTag == null) {
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f49437x, this.f49387F).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(this.f49386E);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(this.f49385D);
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag4 = getChildFragmentManager().findFragmentByTag(this.f49388G);
        if (fragmentFindFragmentByTag4 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag4).commitAllowingStateLoss();
        }
        this.f49402T.postDelayed(new RunnableC14304b(), 100L);
    }

    /* renamed from: Ka */
    public final void m55324Ka() {
        m55340la();
        this.f49381A.setVisibility(8);
        String str = this.f49385D;
        this.f49408X = str;
        this.f49410Y = str;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49385D);
        if (fragmentFindFragmentByTag == null) {
            VoiceInputFragment voiceInputFragment = new VoiceInputFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("type", 1);
            bundle.putString("record_uuid", this.f49404V);
            voiceInputFragment.setArguments(bundle);
            voiceInputFragment.m37936E9(this.f49417b1);
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, voiceInputFragment, this.f49385D).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(this.f49386E);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(this.f49387F);
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag4 = getChildFragmentManager().findFragmentByTag(this.f49388G);
        if (fragmentFindFragmentByTag4 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag4).commitAllowingStateLoss();
        }
        this.f49402T.postDelayed(new RunnableC14317o(), 100L);
    }

    /* renamed from: La */
    public final void m55325La() {
        m55340la();
        this.f49381A.setVisibility(8);
        String str = this.f49388G;
        this.f49408X = str;
        this.f49410Y = str;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(this.f49388G);
        if (fragmentFindFragmentByTag == null) {
            getChildFragmentManager().beginTransaction().add(C8207R.id.fl_footer_panel, this.f49438y, this.f49388G).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(this.f49385D);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag(this.f49387F);
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag4 = getChildFragmentManager().findFragmentByTag(this.f49386E);
        if (fragmentFindFragmentByTag4 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag4).commitAllowingStateLoss();
        }
        this.f49402T.postDelayed(new RunnableC14303a(), 100L);
    }

    /* renamed from: ca */
    public final void m55331ca(List<Attachment> list) {
        for (Attachment attachment : list) {
            if (attachment.getAttachmentType() == 29 && attachment.getAtt_video() != null) {
                AlbumItem albumItemM55330ba = m55330ba(attachment);
                if (albumItemM55330ba != null) {
                    this.f49426m.add(albumItemM55330ba);
                }
            } else {
                this.f49394M.add(attachment);
            }
        }
    }

    /* renamed from: ea */
    public final void m55333ea() {
        if (CommonUtils.isFastClick()) {
            return;
        }
        if (((Boolean) C22775j0.m91366e(this.f49422i, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this.f49422i, this.f49433t);
        } else if (!this.f49413Z0 && !this.f49415a1) {
            m55326Ma();
        } else {
            m55323Ja(true);
        }
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: l9 */
    public void mo29604l9() {
        super.mo29604l9();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2
    /* renamed from: m9 */
    public void mo29607m9() {
        super.mo29607m9();
    }

    @Override // com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m55315za();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        if (requestCode == 65331) {
            if (resultCode == -1 && data != null) {
                m55287Oa(data.getData());
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("video_uri");
                if (!C26117w.m106867s(stringExtra)) {
                    m55287Oa(Uri.fromFile(new File(stringExtra)));
                    return;
                }
                return;
            }
            return;
        }
        ReplySelectImageFragment replySelectImageFragment = this.f49434u;
        if (replySelectImageFragment != null) {
            replySelectImageFragment.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f49439z = new C22758b(getContext());
        this.f49422i = activity;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m55346ua();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m55302pa()) {
            this.f49422i.finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f49404V = UUID.randomUUID().toString();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_new_reply_editor2, container, false);
        initView(viewInflate);
        m55298ma();
        m55342oa();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C23913a.m97466G0(this.f49404V);
        this.f49439z.m91288a();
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

    /* renamed from: ta */
    public void m55345ta() {
        if (!isAdded()) {
            return;
        }
        m55339ka();
        this.f49434u.m55393K9();
        this.f49431r.setText("");
        this.f49431r.setHint(this.f49423j);
        m55349xa();
        m55340la();
    }
}
