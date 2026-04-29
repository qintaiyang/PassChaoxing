package com.chaoxing.mobile.group.topic;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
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
import androidx.fragment.app.Fragment;
import com.android.common.utils.CommonUtils;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6782k;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.manager.VoiceCallManager;
import com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3;
import com.chaoxing.mobile.chat.p217ui.SmileFragment;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.group.AtToInfo;
import com.chaoxing.mobile.group.p230ui.ReplyEditorActivity;
import com.chaoxing.mobile.group.p230ui.TopicOperationFragment;
import com.chaoxing.mobile.group.topic.ReplySelectImageFragment;
import com.chaoxing.mobile.group.widget.AtToInBlueEditText;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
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
import p578fh.C33065c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class NewReplyEditorFragment extends BaseFragment implements InterfaceC32467c {

    /* renamed from: B */
    public View f49326B;

    /* renamed from: C */
    public View f49327C;

    /* renamed from: D */
    public boolean f49328D;

    /* renamed from: E */
    public RecordVoiceFragment f49329E;

    /* renamed from: F */
    public View f49330F;

    /* renamed from: H */
    public boolean f49332H;

    /* renamed from: I */
    public boolean f49333I;

    /* renamed from: J */
    public boolean f49334J;

    /* renamed from: K */
    public String f49335K;

    /* renamed from: L */
    public boolean f49336L;

    /* renamed from: W */
    public InterfaceC14302m f49347W;

    /* renamed from: e */
    public Activity f49348e;

    /* renamed from: f */
    public String f49349f;

    /* renamed from: g */
    public String f49350g;

    /* renamed from: h */
    public int f49351h;

    /* renamed from: i */
    public ArrayList<AlbumItem> f49352i;

    /* renamed from: j */
    public int f49353j;

    /* renamed from: k */
    public int f49354k;

    /* renamed from: l */
    public View f49355l;

    /* renamed from: m */
    public ImageView f49356m;

    /* renamed from: n */
    public TextView f49357n;

    /* renamed from: o */
    public AtToInBlueEditText f49358o;

    /* renamed from: p */
    public TextView f49359p;

    /* renamed from: q */
    public TextView f49360q;

    /* renamed from: r */
    public ReplySelectImageFragment f49361r;

    /* renamed from: s */
    public View f49362s;

    /* renamed from: u */
    public TopicOperationFragment f49364u;

    /* renamed from: v */
    public SmileFragment f49365v;

    /* renamed from: w */
    public C22758b f49366w;

    /* renamed from: x */
    public View f49367x;

    /* renamed from: y */
    public ImageView f49368y;

    /* renamed from: z */
    public AlbumItem f49369z;

    /* renamed from: t */
    public int f49363t = 0;

    /* renamed from: A */
    public String f49325A = "tag_voice";

    /* renamed from: G */
    public List<Attachment> f49331G = new ArrayList();

    /* renamed from: M */
    public Handler f49337M = new Handler();

    /* renamed from: N */
    public String f49338N = "";

    /* renamed from: O */
    public int f49339O = 0;

    /* renamed from: P */
    public ReplySelectImageFragment.InterfaceC14333m f49340P = new C14292c();

    /* renamed from: Q */
    public InterfaceC9915k3 f49341Q = new C14293d();

    /* renamed from: R */
    public boolean f49342R = false;

    /* renamed from: S */
    public boolean f49343S = false;

    /* renamed from: T */
    public RecordVoiceFragment.InterfaceC23926j f49344T = new C14298i();

    /* renamed from: U */
    public View.OnTouchListener f49345U = new ViewOnTouchListenerC14299j();

    /* renamed from: V */
    public TextWatcher f49346V = new C14300k();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$a */
    public class DialogInterfaceOnClickListenerC14290a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ boolean f49370a;

        public DialogInterfaceOnClickListenerC14290a(final boolean val$isSubmit) {
            this.f49370a = val$isSubmit;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            C23913a.m97464F0();
            if (this.f49370a) {
                NewReplyEditorFragment.this.m55241va();
            } else {
                NewReplyEditorFragment.this.m55251ha();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$b */
    public class C14291b implements C22784o.j {
        public C14291b() {
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: x */
        public void mo46807x(Attachment attachment) {
            NewReplyEditorFragment.this.f49331G.add(attachment);
            NewReplyEditorFragment.this.m55241va();
        }

        @Override // com.chaoxing.mobile.util.C22784o.j
        /* renamed from: a */
        public void mo46806a(String errorMsg) {
            if (!TextUtils.isEmpty(errorMsg)) {
                C6518a.m23606k(NewReplyEditorFragment.this.f49348e, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$c */
    public class C14292c implements ReplySelectImageFragment.InterfaceC14333m {
        public C14292c() {
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: a */
        public void mo55260a() {
            if (NewReplyEditorFragment.this.f49341Q != null) {
                NewReplyEditorFragment.this.f49341Q.mo29754F1(C8207R.string.attach_voice_input);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: b */
        public void mo55261b() {
            if (NewReplyEditorFragment.this.f49341Q != null) {
                NewReplyEditorFragment.this.f49341Q.mo29754F1(C8207R.string.attach_voice);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: c */
        public void mo55262c(Uri videoUri) throws IllegalArgumentException {
            if (NewReplyEditorFragment.this.isAdded()) {
                NewReplyEditorFragment.this.m55243wa(videoUri);
            }
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: d */
        public boolean mo55263d() {
            return NewReplyEditorFragment.this.f49334J;
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: e */
        public void mo55264e(int count) {
            NewReplyEditorFragment.this.f49339O = count;
            if (count != 0) {
                NewReplyEditorFragment newReplyEditorFragment = NewReplyEditorFragment.this;
                newReplyEditorFragment.m55256qa(newReplyEditorFragment.f49361r);
                NewReplyEditorFragment.this.f49357n.setText(count + "");
                NewReplyEditorFragment.this.f49357n.setVisibility(0);
            } else {
                if (NewReplyEditorFragment.this.f49354k != 0) {
                    NewReplyEditorFragment newReplyEditorFragment2 = NewReplyEditorFragment.this;
                    newReplyEditorFragment2.m55230na(newReplyEditorFragment2.f49363t);
                }
                NewReplyEditorFragment.this.f49357n.setVisibility(8);
            }
            NewReplyEditorFragment.this.m55226la();
        }

        @Override // com.chaoxing.mobile.group.topic.ReplySelectImageFragment.InterfaceC14333m
        /* renamed from: f */
        public Activity mo55265f() {
            if (NewReplyEditorFragment.this.isAdded()) {
                return NewReplyEditorFragment.this.f49348e;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$d */
    public class C14293d extends C41637d {
        public C14293d() {
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: F1 */
        public void mo29754F1(int operation) {
            if (NewReplyEditorFragment.this.isAdded()) {
                boolean zBooleanValue = ((Boolean) C22775j0.m91366e(NewReplyEditorFragment.this.f49348e, C22784o.f84163e, Boolean.FALSE)).booleanValue();
                if (operation == C8207R.string.attach_video) {
                    if (zBooleanValue) {
                        C22784o.m91400F(NewReplyEditorFragment.this.f49348e, NewReplyEditorFragment.this.f49360q);
                        return;
                    } else {
                        C22784o.m91417q(NewReplyEditorFragment.this.f49348e);
                        return;
                    }
                }
                if (zBooleanValue) {
                    C6518a.m23606k(NewReplyEditorFragment.this.f49348e, "视频上传中,请稍后...").m23623s();
                    return;
                }
                if (VoiceCallManager.m32820i0() && (operation == C8207R.string.attach_voice || operation == C8207R.string.attach_live)) {
                    C6518a.m23606k(NewReplyEditorFragment.this.f49348e, "正在语音通话，请稍后再试").m23623s();
                    return;
                }
                if (NewReplyEditorFragment.this.f49367x.getVisibility() == 0) {
                    NewReplyEditorFragment.this.f49367x.setVisibility(8);
                }
                if (operation == C8207R.string.attach_take_pic) {
                    ReplySelectImageFragment replySelectImageFragment = NewReplyEditorFragment.this.f49361r;
                    Activity activity = NewReplyEditorFragment.this.f49348e;
                    NewReplyEditorFragment newReplyEditorFragment = NewReplyEditorFragment.this;
                    replySelectImageFragment.m55407ga(activity, newReplyEditorFragment, newReplyEditorFragment.f49342R);
                    return;
                }
                if (operation == C8207R.string.attach_picture) {
                    ReplySelectImageFragment replySelectImageFragment2 = NewReplyEditorFragment.this.f49361r;
                    Activity activity2 = NewReplyEditorFragment.this.f49348e;
                    NewReplyEditorFragment newReplyEditorFragment2 = NewReplyEditorFragment.this;
                    replySelectImageFragment2.m55400Z9(activity2, newReplyEditorFragment2, newReplyEditorFragment2.f49353j, 0);
                    return;
                }
                if (operation == C8207R.string.attach_voice) {
                    NewReplyEditorFragment.this.m55239ua();
                } else if (NewReplyEditorFragment.this.f49347W != null) {
                    NewReplyEditorFragment.this.f49347W.mo55268a(operation, NewReplyEditorFragment.this.m55248Y9(), NewReplyEditorFragment.this.m55247X9(), NewReplyEditorFragment.this.f49358o.getRemindList(), NewReplyEditorFragment.this.m55249Z9(), NewReplyEditorFragment.this.f49331G);
                }
            }
        }

        @Override // p1122yh.C41637d, com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
        /* renamed from: N3 */
        public void mo29768N3(SmileUtils.C10002a smileData) {
            NewReplyEditorFragment.this.m55213T9(smileData);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$e */
    public class C14294e implements InterfaceC40499d<AlbumItem> {
        public C14294e() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(AlbumItem imageItem) {
            String mediaPath;
            if (NewReplyEditorFragment.this.isAdded() && imageItem != null) {
                NewReplyEditorFragment.this.f49369z = imageItem;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long tokenTime = imageItem.getTokenTime();
                if (jCurrentTimeMillis - tokenTime >= C27107a.f102060h) {
                    NewReplyEditorFragment.this.f49367x.setVisibility(8);
                    return;
                }
                SharedPreferences sharedPreferences = NewReplyEditorFragment.this.f49348e.getSharedPreferences("recent_picture", 0);
                if (tokenTime <= sharedPreferences.getLong("last_picture_time", 0L)) {
                    NewReplyEditorFragment.this.f49367x.setVisibility(8);
                    return;
                }
                NewReplyEditorFragment.this.f49367x.setVisibility(0);
                String thumbPath = imageItem.getThumbPath();
                if (C6782k.m24737l(thumbPath)) {
                    mediaPath = imageItem.getMediaPath();
                } else {
                    if (!new File(thumbPath).exists()) {
                        thumbPath = imageItem.getMediaPath();
                    }
                    mediaPath = thumbPath;
                }
                ComponentCallbacks2C5403c.m17352C(NewReplyEditorFragment.this.f49348e).load("file://" + mediaPath).m17547m1(NewReplyEditorFragment.this.f49368y);
                sharedPreferences.edit().putLong("last_picture_time", tokenTime).commit();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$f */
    public class C14295f implements InterfaceC40498c<AlbumItem> {
        public C14295f() {
        }

        /* renamed from: a */
        public AlbumItem m55267a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlbumItem albumItemM91292e = NewReplyEditorFragment.this.f49366w.m91292e(NewReplyEditorFragment.this.getActivity());
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItemM91292e;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ AlbumItem doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            AlbumItem albumItemM55267a = m55267a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return albumItemM55267a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$g */
    public class RunnableC14296g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14296g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment.this.f49362s.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$h */
    public class RunnableC14297h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC14297h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewReplyEditorFragment.this.f49362s.setVisibility(0);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$i */
    public class C14298i implements RecordVoiceFragment.InterfaceC23926j {
        public C14298i() {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: B */
        public void mo29747B() {
            NewReplyEditorFragment.this.f49342R = true;
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: C */
        public void mo29749C() {
            NewReplyEditorFragment.this.f49326B.setVisibility(0);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: G0 */
        public void mo29756G0() {
            NewReplyEditorFragment.this.m55250ba();
            NewReplyEditorFragment.this.m55258sa(0);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: Y */
        public void mo29777Y() {
            NewReplyEditorFragment.this.f49342R = false;
            NewReplyEditorFragment.this.f49343S = false;
            NewReplyEditorFragment.this.f49326B.setVisibility(8);
            NewReplyEditorFragment.this.f49327C.setVisibility(8);
            NewReplyEditorFragment newReplyEditorFragment = NewReplyEditorFragment.this;
            newReplyEditorFragment.m55230na(newReplyEditorFragment.f49363t);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: j1 */
        public void mo29785j1() {
            NewReplyEditorFragment.this.f49342R = false;
            NewReplyEditorFragment newReplyEditorFragment = NewReplyEditorFragment.this;
            newReplyEditorFragment.m55230na(newReplyEditorFragment.f49363t);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: v */
        public void mo29800v() {
            NewReplyEditorFragment.this.f49342R = false;
            NewReplyEditorFragment.this.f49326B.setVisibility(8);
            NewReplyEditorFragment.this.f49327C.setVisibility(8);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: w2 */
        public void mo29803w2() {
            NewReplyEditorFragment.this.f49343S = true;
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
        /* renamed from: x */
        public void mo29805x(Attachment attachment) {
            if (attachment != null) {
                NewReplyEditorFragment.this.f49331G.add(attachment);
            }
            NewReplyEditorFragment.this.m55241va();
            NewReplyEditorFragment.this.f49342R = false;
            NewReplyEditorFragment.this.f49343S = false;
            NewReplyEditorFragment.this.f49326B.setVisibility(8);
            NewReplyEditorFragment.this.f49327C.setVisibility(8);
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: Q1 */
        public void mo29772Q1(boolean remove) {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: A */
        public void mo29745A() {
        }

        @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
        /* renamed from: S0 */
        public void mo29775S0() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$j */
    public class ViewOnTouchListenerC14299j implements View.OnTouchListener {
        public ViewOnTouchListenerC14299j() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0) {
                NewReplyEditorFragment.this.f49362s.setVisibility(8);
                NewReplyEditorFragment.this.m55258sa(8);
                NewReplyEditorFragment.this.f49367x.setVisibility(8);
                return false;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$k */
    public class C14300k implements TextWatcher {
        public C14300k() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            NewReplyEditorFragment.this.m55226la();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$l */
    public class ViewOnClickListenerC14301l implements View.OnClickListener {
        public ViewOnClickListenerC14301l() {
        }

        public /* synthetic */ ViewOnClickListenerC14301l(NewReplyEditorFragment newReplyEditorFragment, C14292c c14292c) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnSubmit) {
                NewReplyEditorFragment.this.m55216W9();
            } else if (id2 == C8207R.id.rlClickContainer) {
                if (!NewReplyEditorFragment.this.f49342R && !NewReplyEditorFragment.this.f49343S) {
                    NewReplyEditorFragment.this.m55251ha();
                } else {
                    NewReplyEditorFragment.this.m55259ta(false);
                }
            } else if (id2 == C8207R.id.btnSelectImage) {
                NewReplyEditorFragment.this.m55215V9();
            } else if (id2 == C8207R.id.btn_smilies) {
                NewReplyEditorFragment newReplyEditorFragment = NewReplyEditorFragment.this;
                newReplyEditorFragment.m55257ra(newReplyEditorFragment.f49365v);
            } else if (id2 == C8207R.id.ll_new_picture) {
                NewReplyEditorFragment.this.m55214U9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.NewReplyEditorFragment$m */
    public interface InterfaceC14302m {
        /* renamed from: a */
        void mo55268a(int opt, String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);

        /* renamed from: b */
        void mo55269b(String replyText, String atContent, List<AtToInfo> atList, List<AlbumItem> selectedImages, List<Attachment> attachments);
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m55213T9(SmileUtils.C10002a smileData) {
        try {
            if ("[del]".equals(smileData.f33455a)) {
                this.f49358o.onKeyDown(67, new KeyEvent(0, 67));
                return;
            }
            int selectionStart = this.f49358o.getSelectionStart();
            Spannable smiledText = SmileUtils.getSmiledText(this.f49348e, smileData);
            Editable editableText = this.f49358o.getEditableText();
            if (selectionStart >= 0 && selectionStart < editableText.length()) {
                editableText.insert(selectionStart, smiledText);
                return;
            }
            editableText.append((CharSequence) smiledText);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m55214U9() {
        this.f49367x.setVisibility(8);
        if (this.f49369z == null) {
            return;
        }
        m55256qa(this.f49361r);
        this.f49361r.m55390H9(this.f49369z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V9 */
    public void m55215V9() {
        if (this.f49342R || this.f49343S) {
            m55250ba();
            m55258sa(0);
        } else if (this.f49339O > 0 || !this.f49334J) {
            m55257ra(this.f49361r);
        } else {
            m55257ra(this.f49364u);
        }
    }

    /* renamed from: aa */
    private boolean m55217aa() {
        return this.f49339O != 0;
    }

    /* renamed from: ca */
    private void m55218ca() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("historyImages", this.f49352i);
        bundle.putInt("canChooseOriginalImg", this.f49353j);
        bundle.putInt("imageMaxCount", this.f49351h);
        bundle.putString("from", this.f49338N);
        this.f49361r = ReplySelectImageFragment.m55369X9(bundle);
        TopicOperationFragment topicOperationFragment = new TopicOperationFragment();
        this.f49364u = topicOperationFragment;
        topicOperationFragment.m60368q9(true);
        this.f49364u.m60366o9(this.f49333I);
        this.f49364u.m60370s9(this.f49332H);
        this.f49364u.m60365n9(this.f49336L);
        this.f49365v = new SmileFragment();
        this.f49361r.m55405ea(this.f49340P);
    }

    /* renamed from: da */
    private void m55219da() {
        this.f49358o.setHint(this.f49349f);
        if (!C26117w.m106865q(this.f49350g)) {
            Spannable smiledText = SmileUtils.getSmiledText(getActivity(), this.f49350g, 0);
            this.f49358o.setText(smiledText);
            this.f49358o.setSelection(smiledText.length());
        }
        m55226la();
    }

    /* renamed from: ea */
    private void m55220ea() {
        C14292c c14292c = null;
        this.f49355l.setOnClickListener(new ViewOnClickListenerC14301l(this, c14292c));
        this.f49356m.setOnClickListener(new ViewOnClickListenerC14301l(this, c14292c));
        this.f49359p.setOnClickListener(new ViewOnClickListenerC14301l(this, c14292c));
        this.f49360q.setOnClickListener(new ViewOnClickListenerC14301l(this, c14292c));
        this.f49367x.setOnClickListener(new ViewOnClickListenerC14301l(this, c14292c));
        this.f49358o.addTextChangedListener(this.f49346V);
        this.f49358o.setOnTouchListener(this.f49345U);
        this.f49364u.m60367p9(this.f49341Q);
        this.f49365v.m37896q9(this.f49341Q);
    }

    /* renamed from: ga */
    public static NewReplyEditorFragment m55222ga(Bundle args) {
        NewReplyEditorFragment newReplyEditorFragment = new NewReplyEditorFragment();
        newReplyEditorFragment.setArguments(args);
        return newReplyEditorFragment;
    }

    private void initView(View view) {
        this.f49355l = view.findViewById(C8207R.id.rlClickContainer);
        this.f49356m = (ImageView) view.findViewById(C8207R.id.btnSelectImage);
        this.f49357n = (TextView) view.findViewById(C8207R.id.tvImageCount);
        this.f49358o = (AtToInBlueEditText) view.findViewById(C8207R.id.etReplyText);
        this.f49359p = (TextView) view.findViewById(C8207R.id.btn_smilies);
        TextView textView = (TextView) view.findViewById(C8207R.id.btnSubmit);
        this.f49360q = textView;
        textView.setEnabled(false);
        this.f49362s = view.findViewById(C8207R.id.rlOperaPanel);
        this.f49367x = view.findViewById(C8207R.id.ll_new_picture);
        this.f49368y = (ImageView) view.findViewById(C8207R.id.img_new_picture);
        View viewFindViewById = view.findViewById(C8207R.id.tvUploading);
        this.f49326B = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.cover);
        this.f49327C = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f49330F = view.findViewById(C8207R.id.rlOperaRecodePanel);
        if (this.f49352i.size() > 0) {
            this.f49357n.setText(this.f49352i.size() + "");
            this.f49357n.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: la */
    public void m55226la() {
        if (C26117w.m106865q(this.f49358o.getText().toString()) && this.f49339O <= 0 && this.f49331G.isEmpty()) {
            this.f49360q.setEnabled(false);
        } else {
            this.f49360q.setEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: na */
    public void m55230na(int type) {
        this.f49330F.setVisibility(8);
        if (type == 0) {
            this.f49362s.setVisibility(8);
            m55255oa();
            return;
        }
        if (type == 1) {
            if (!this.f49334J || m55217aa()) {
                m55256qa(this.f49361r);
                return;
            } else {
                m55256qa(this.f49364u);
                return;
            }
        }
        if (type != 2) {
            if (type != 3) {
                return;
            }
            m55256qa(this.f49365v);
        } else {
            this.f49362s.setVisibility(8);
            m55255oa();
            this.f49356m.setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: va */
    public void m55241va() {
        if (this.f49347W != null) {
            this.f49360q.setEnabled(false);
            this.f49347W.mo55269b(m55248Y9(), m55247X9(), this.f49358o.getRemindList(), m55249Z9(), this.f49331G);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: wa */
    public void m55243wa(Uri uri) throws IllegalArgumentException {
        C22784o.m91425z(this.f49348e, uri, new C14291b(), this.f49360q);
    }

    /* renamed from: X9 */
    public String m55247X9() {
        return this.f49358o.getAtToNameJsonString();
    }

    /* renamed from: Y9 */
    public String m55248Y9() {
        return this.f49358o.getReplyContent().trim();
    }

    /* renamed from: Z9 */
    public List<AlbumItem> m55249Z9() {
        return (this.f49361r.m55398S9().size() != 0 || this.f49339O == 0) ? this.f49361r.m55398S9() : this.f49352i;
    }

    /* renamed from: ba */
    public void m55250ba() {
        ((InputMethodManager) this.f49348e.getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f49358o.getWindowToken(), 0);
    }

    /* renamed from: ia */
    public void m55252ia() {
        this.f49360q.setEnabled(true);
        m55226la();
    }

    /* renamed from: ja */
    public void m55253ja() {
        this.f49361r.m55393K9();
        this.f49358o.setText("");
        this.f49358o.setHint(this.f49349f);
        m55226la();
        m55250ba();
    }

    /* renamed from: ka */
    public void m55254ka(InterfaceC14302m onReplyListener) {
        this.f49347W = onReplyListener;
    }

    /* renamed from: oa */
    public void m55255oa() {
        this.f49358o.requestFocus();
        ((InputMethodManager) this.f49348e.getApplicationContext().getSystemService("input_method")).showSoftInput(this.f49358o, 2);
    }

    /* renamed from: sa */
    public void m55258sa(int showType) {
        this.f49330F.setVisibility(showType);
        if (!this.f49342R || this.f49343S) {
            return;
        }
        boolean z11 = showType == 0;
        if (z11) {
            EventBus.getDefault().post(new C33065c(z11));
            this.f49328D = false;
        } else {
            if (this.f49328D) {
                return;
            }
            EventBus.getDefault().post(new C33065c(z11));
            this.f49328D = true;
        }
    }

    /* renamed from: ta */
    public void m55259ta(final boolean isSubmit) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        if (this.f49343S) {
            customerDialog.m24858C("录音未上传，是否放弃上传？");
        } else {
            customerDialog.m24883z(C7662R.string.recode_not_finish_message);
        }
        customerDialog.m24862G(C8207R.string.cancel, null).m24867L(C8207R.string.f26861ok, new DialogInterfaceOnClickListenerC14290a(isSubmit));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W9 */
    public void m55216W9() {
        if (CommonUtils.isFastClick()) {
            return;
        }
        if (((Boolean) C22775j0.m91366e(this.f49348e, C22784o.f84163e, Boolean.FALSE)).booleanValue()) {
            C22784o.m91400F(this.f49348e, this.f49360q);
        } else if (!this.f49342R && !this.f49343S) {
            m55241va();
        } else {
            m55259ta(true);
        }
    }

    /* renamed from: fa */
    private boolean m55221fa() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f49349f = arguments.getString("hintText");
        this.f49350g = arguments.getString("historyText");
        this.f49351h = arguments.getInt("imageMaxCount");
        ArrayList<AlbumItem> parcelableArrayList = arguments.getParcelableArrayList("historyImages");
        this.f49352i = parcelableArrayList;
        if (parcelableArrayList == null) {
            this.f49352i = new ArrayList<>();
        }
        this.f49339O = this.f49352i.size();
        this.f49353j = arguments.getInt("canChooseOriginalImg");
        this.f49354k = arguments.getInt(RemoteMessageConst.INPUT_TYPE);
        this.f49332H = arguments.getBoolean("showExam", false);
        this.f49333I = arguments.getBoolean("isManager", false);
        this.f49336L = arguments.getBoolean("isCourseGroup", false);
        this.f49334J = arguments.getBoolean("isFromMain", false);
        this.f49338N = arguments.getString("from");
        ArrayList parcelableArrayList2 = arguments.getParcelableArrayList("attachments");
        if (parcelableArrayList2 != null && !parcelableArrayList2.isEmpty()) {
            this.f49331G.addAll(parcelableArrayList2);
        }
        this.f49363t = this.f49354k;
        return true;
    }

    /* renamed from: ma */
    private void m55228ma() {
        m55219da();
        m55230na(this.f49363t);
        if (this.f49363t == 1) {
            m55233pa();
        }
    }

    /* renamed from: pa */
    private void m55233pa() {
        C40496a.m164886b().mo31222a(new C14295f()).mo31205b(new C14294e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ua */
    public void m55239ua() {
        m55250ba();
        this.f49367x.setVisibility(8);
        this.f49362s.setVisibility(8);
        RecordVoiceFragment recordVoiceFragment = new RecordVoiceFragment();
        Bundle bundle = new Bundle();
        bundle.putString("record_uuid", this.f49335K);
        recordVoiceFragment.setArguments(bundle);
        recordVoiceFragment.m97603p9(this.f49344T);
        getActivity().getSupportFragmentManager().beginTransaction().replace(C8207R.id.flRooterRecodePanel, recordVoiceFragment, this.f49325A).commitAllowingStateLoss();
        this.f49330F.setVisibility(0);
    }

    /* renamed from: ha */
    public void m55251ha() {
        if (getActivity() instanceof ReplyEditorActivity) {
            ((ReplyEditorActivity) getActivity()).mo59085f5(this.f49358o.getReplyContent(), m55249Z9());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m55228ma();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        if (requestCode == 65331) {
            if (resultCode == -1 && data != null) {
                m55243wa(data.getData());
                return;
            }
            return;
        }
        if (requestCode == 65332) {
            if (resultCode == -1 && data != null) {
                String stringExtra = data.getStringExtra("video_uri");
                if (!C26117w.m106867s(stringExtra)) {
                    m55243wa(Uri.fromFile(new File(stringExtra)));
                    return;
                }
                return;
            }
            return;
        }
        ReplySelectImageFragment replySelectImageFragment = this.f49361r;
        if (replySelectImageFragment != null) {
            replySelectImageFragment.onActivityResult(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f49366w = new C22758b(getContext());
        this.f49348e = activity;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean onBackPressed() {
        m55251ha();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        if (!m55221fa()) {
            this.f49348e.finish();
            NBSFragmentSession.fragmentOnCreateViewEnd(this);
            return null;
        }
        this.f49335K = UUID.randomUUID().toString();
        View viewInflate = inflater.inflate(C8207R.layout.fragment_new_reply_editor, container, false);
        initView(viewInflate);
        m55218ca();
        m55220ea();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C23913a.m97466G0(this.f49335K);
        this.f49366w.m91288a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        if (this.f49362s.getVisibility() == 0) {
            this.f49362s.setVisibility(8);
        }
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
    public final void m55256qa(Fragment fragment) {
        m55250ba();
        getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_footer_panel, fragment).commitAllowingStateLoss();
        this.f49337M.postDelayed(new RunnableC14297h(), 100L);
        m55258sa(8);
        this.f49367x.setVisibility(8);
    }

    /* renamed from: ra */
    public final void m55257ra(Fragment fragment) {
        if (fragment.isAdded()) {
            if (this.f49362s.getVisibility() == 0) {
                this.f49362s.setVisibility(8);
                return;
            }
            m55250ba();
            m55258sa(8);
            this.f49337M.postDelayed(new RunnableC14296g(), 100L);
            return;
        }
        m55256qa(fragment);
    }
}
