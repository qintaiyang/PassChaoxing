package com.chaoxing.libhtmleditor.p215ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7687d;
import com.chaoxing.libhtmleditor.manager.C7695l;
import com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.bean.ChatMsgReply;
import com.chaoxing.mobile.chat.bean.ExpressionInfo;
import com.chaoxing.mobile.chat.p217ui.C9874d4;
import com.chaoxing.mobile.chat.p217ui.C9922m;
import com.chaoxing.mobile.chat.p217ui.PageType;
import com.chaoxing.mobile.chat.util.SmileUtils;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.util.C22758b;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.p264ui.RecordVoiceFragment;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.C25727R;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32605c;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p571fa.HandlerC33023b;
import p629hj.C33646i;
import p810od.C38134a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorOperationBottomFragment extends BaseFragment implements View.OnClickListener, RecordVoiceFragment.InterfaceC23926j, InterfaceC8031y1, C23913a.s, C23913a.p, EditorRecordVoiceFragment.InterfaceC7833a {

    /* renamed from: P0 */
    public static final int f25438P0 = 0;

    /* renamed from: V0 */
    public static final int f25439V0 = 2;

    /* renamed from: W0 */
    public static final int f25440W0 = 3;

    /* renamed from: X0 */
    public static final int f25441X0 = 4;

    /* renamed from: Y0 */
    public static String f25442Y0 = "operation";

    /* renamed from: Z0 */
    public static final String f25443Z0 = "TAG_FONTSELECT";

    /* renamed from: a1 */
    public static final String f25444a1 = "TAG_RECORD_VOICE";

    /* renamed from: b1 */
    public static final int f25445b1 = 40976;

    /* renamed from: c1 */
    public static final int f25446c1 = 40977;

    /* renamed from: d1 */
    public static final int f25447d1 = 40978;

    /* renamed from: e1 */
    public static String f25448e1 = "caogao_";

    /* renamed from: A */
    public View f25449A;

    /* renamed from: B */
    public View f25450B;

    /* renamed from: C */
    public View f25451C;

    /* renamed from: C0 */
    public InterfaceC7830n f25452C0;

    /* renamed from: D */
    public View f25453D;

    /* renamed from: E */
    public View f25454E;

    /* renamed from: F */
    public InterfaceC7829m f25455F;

    /* renamed from: G */
    public String f25456G;

    /* renamed from: H */
    public View f25457H;

    /* renamed from: I */
    public ImageView f25458I;

    /* renamed from: J */
    public ImageView f25459J;

    /* renamed from: K */
    public View f25460K;

    /* renamed from: L */
    public View f25461L;

    /* renamed from: M */
    public ImageView f25462M;

    /* renamed from: N */
    public View f25463N;

    /* renamed from: O */
    public View f25464O;

    /* renamed from: P */
    public View f25465P;

    /* renamed from: Q */
    public int f25466Q;

    /* renamed from: R */
    public boolean f25467R;

    /* renamed from: S */
    public String f25468S;

    /* renamed from: V */
    public int[] f25471V;

    /* renamed from: W */
    public View f25472W;

    /* renamed from: X */
    public AppCompatTextView f25473X;

    /* renamed from: Y */
    public boolean f25474Y;

    /* renamed from: Z */
    public Group f25475Z;

    /* renamed from: a0 */
    public RelativeLayout f25476a0;

    /* renamed from: b0 */
    public ImageView f25477b0;

    /* renamed from: e */
    public ImageView f25479e;

    /* renamed from: f */
    public RelativeLayout f25480f;

    /* renamed from: g */
    public ImageView f25481g;

    /* renamed from: h */
    public TextView f25482h;

    /* renamed from: i */
    public LinearLayout f25483i;

    /* renamed from: j */
    public LinearLayout f25484j;

    /* renamed from: k */
    public View f25485k;

    /* renamed from: l */
    public EditorOperationFragment f25486l;

    /* renamed from: m */
    public EditorFontSelectFragment f25487m;

    /* renamed from: n */
    public EditorRecordVoiceFragment f25488n;

    /* renamed from: q */
    public C22758b f25491q;

    /* renamed from: r */
    public SharedPreferences f25492r;

    /* renamed from: s */
    public C9874d4 f25493s;

    /* renamed from: v */
    public ImageView f25496v;

    /* renamed from: w */
    public ImageView f25497w;

    /* renamed from: x */
    public ImageView f25498x;

    /* renamed from: y */
    public ImageView f25499y;

    /* renamed from: z */
    public View f25500z;

    /* renamed from: o */
    public Handler f25489o = new HandlerC33023b(this);

    /* renamed from: p */
    public int f25490p = 0;

    /* renamed from: t */
    public boolean f25494t = false;

    /* renamed from: u */
    public boolean f25495u = false;

    /* renamed from: T */
    public boolean f25469T = true;

    /* renamed from: U */
    public boolean f25470U = true;

    /* renamed from: c0 */
    public boolean f25478c0 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$a */
    public class RunnableC7817a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7817a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorOperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorOperationBottomFragment.this.f25493s.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$b */
    public class RunnableC7818b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7818b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7829m interfaceC7829m = EditorOperationBottomFragment.this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29627q0(true);
                EditorOperationBottomFragment.this.f25455F.mo29621p0();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$c */
    public class RunnableC7819c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ byte[] val$data;
        final /* synthetic */ double val$volume;

        public RunnableC7819c(byte[] bArr, double d11) {
            this.val$data = bArr;
            this.val$volume = d11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7829m interfaceC7829m = EditorOperationBottomFragment.this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29653w(this.val$data, this.val$volume);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$d */
    public class ViewOnClickListenerC7820d implements View.OnClickListener {
        public ViewOnClickListenerC7820d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (EditorOperationBottomFragment.this.f25474Y) {
                EditorOperationBottomFragment.this.f25474Y = false;
                EditorOperationBottomFragment.this.m29757G9(C25727R.drawable.icon_anonymity_unchecked);
                EditorOperationBottomFragment.this.f25473X.setTextColor(EditorOperationBottomFragment.this.getResources().getColor(C25727R.color.gray_b3b3b3));
                InterfaceC7829m interfaceC7829m = EditorOperationBottomFragment.this.f25455F;
                if (interfaceC7829m != null) {
                    interfaceC7829m.mo29583g(false);
                }
            } else {
                EditorOperationBottomFragment editorOperationBottomFragment = EditorOperationBottomFragment.this;
                if (editorOperationBottomFragment.f25490p != 2) {
                    editorOperationBottomFragment.mo29765L9();
                }
                EditorOperationBottomFragment.this.m29764K9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$e */
    public class C7821e implements C9874d4.b {
        public C7821e() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String str) {
            InterfaceC7829m interfaceC7829m = EditorOperationBottomFragment.this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29521R(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$f */
    public class DialogInterfaceOnClickListenerC7822f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f25503a;

        public DialogInterfaceOnClickListenerC7822f(CustomerDialog customerDialog) {
            this.f25503a = customerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) throws Resources.NotFoundException {
            this.f25503a.dismiss();
            EditorOperationBottomFragment.this.f25474Y = false;
            EditorOperationBottomFragment.this.m29757G9(C25727R.drawable.icon_anonymity_unchecked);
            EditorOperationBottomFragment.this.f25473X.setTextColor(EditorOperationBottomFragment.this.getResources().getColor(C25727R.color.gray_b3b3b3));
            InterfaceC7829m interfaceC7829m = EditorOperationBottomFragment.this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29583g(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$g */
    public class DialogInterfaceOnClickListenerC7823g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f25505a;

        public DialogInterfaceOnClickListenerC7823g(CustomerDialog customerDialog) {
            this.f25505a = customerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) throws Resources.NotFoundException {
            this.f25505a.dismiss();
            EditorOperationBottomFragment.this.f25474Y = true;
            EditorOperationBottomFragment.this.m29757G9(C25727R.drawable.icon_anonymity_checked);
            EditorOperationBottomFragment.this.f25473X.setTextColor(EditorOperationBottomFragment.this.getResources().getColor(C25727R.color.blue_0099ff));
            EditorOperationBottomFragment editorOperationBottomFragment = EditorOperationBottomFragment.this;
            InterfaceC7829m interfaceC7829m = editorOperationBottomFragment.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29583g(editorOperationBottomFragment.f25474Y);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$h */
    public class RunnableC7824h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7824h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (EditorOperationBottomFragment.this.f25455F != null && C23913a.m97492h0() != null) {
                EditorOperationBottomFragment.this.f25455F.mo29663z(C23913a.m97492h0().m97566p0());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$i */
    public class C7825i implements C23913a.q {
        public C7825i() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            EditorOperationBottomFragment.this.m29801v9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$j */
    public class C7826j implements C23913a.q {
        public C7826j() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            EditorOperationBottomFragment.this.m29801v9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$k */
    public class C7827k implements C23913a.q {
        public C7827k() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            if (z11) {
                C23913a.m97492h0().m97548b1(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$l */
    public class RunnableC7828l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7828l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorOperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int height = (int) (EditorOperationBottomFragment.this.f25457H.getHeight() + C6514d.m23592a(EditorOperationBottomFragment.this.getActivity(), 136.0f));
            EditorOperationBottomFragment editorOperationBottomFragment = EditorOperationBottomFragment.this;
            editorOperationBottomFragment.f25493s.showAsDropDown(editorOperationBottomFragment.f25457H, 0, -height, 83);
            C6778g.m24682d().m24684b(EditorOperationBottomFragment.this.f25493s);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$m */
    public interface InterfaceC7829m {
        /* renamed from: A */
        void mo29455A();

        /* renamed from: A0 */
        void mo29456A0(boolean z11);

        /* renamed from: D */
        void mo29466D();

        /* renamed from: H */
        void mo29483H(boolean z11);

        /* renamed from: I */
        void mo29488I(boolean z11);

        /* renamed from: L */
        void mo29497L(boolean z11);

        /* renamed from: M */
        void mo29501M();

        /* renamed from: R */
        void mo29521R(String str);

        /* renamed from: R0 */
        void mo29522R0(long j11);

        /* renamed from: U1 */
        void mo29536U1();

        /* renamed from: X0 */
        void mo29550X0();

        /* renamed from: Y1 */
        void mo29553Y1();

        /* renamed from: f0 */
        void mo29578f0(int i11);

        /* renamed from: f1 */
        void mo29579f1();

        /* renamed from: g */
        void mo29583g(boolean z11);

        /* renamed from: k */
        void mo29598k();

        /* renamed from: k0 */
        void mo29599k0();

        /* renamed from: n */
        void mo29610n();

        /* renamed from: o */
        void mo29616o();

        /* renamed from: o1 */
        void mo29617o1(Attachment attachment);

        /* renamed from: p0 */
        void mo29621p0();

        /* renamed from: p1 */
        void mo29622p1(boolean z11);

        /* renamed from: q */
        void mo29626q();

        /* renamed from: q0 */
        void mo29627q0(boolean z11);

        /* renamed from: r1 */
        void mo29631r1(int i11, boolean z11);

        /* renamed from: t */
        void mo29638t(Throwable th2);

        /* renamed from: u */
        void mo29643u(int i11);

        /* renamed from: u0 */
        void mo29644u0();

        /* renamed from: w */
        void mo29653w(byte[] bArr, double d11);

        /* renamed from: z */
        void mo29663z(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.EditorOperationBottomFragment$n */
    public interface InterfaceC7830n {
        /* renamed from: a */
        void mo29717a();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f25494t = true;
        this.f25495u = false;
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29579f1();
            this.f25455F.mo29644u0();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int i11) {
        m29792r1(i11, false);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        this.f25494t = false;
        m29797t9();
    }

    /* renamed from: v9 */
    public void m29801v9(boolean z11) {
        if (z11) {
            C23913a.m97492h0().m97548b1(true);
            mo29772Q1(false);
            InterfaceC7829m interfaceC7829m = this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29627q0(true);
                return;
            }
            return;
        }
        if (C23913a.m97511v0()) {
            mo29772Q1(false);
            InterfaceC7829m interfaceC7829m2 = this.f25455F;
            if (interfaceC7829m2 != null) {
                interfaceC7829m2.mo29627q0(true);
                return;
            }
            return;
        }
        mo29772Q1(true);
        InterfaceC7829m interfaceC7829m3 = this.f25455F;
        if (interfaceC7829m3 != null) {
            interfaceC7829m3.mo29627q0(false);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f25495u = true;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        this.f25495u = false;
        m29797t9();
        this.f25457H.setVisibility(0);
        this.f25463N.setVisibility(0);
        this.f25465P.setVisibility(0);
        this.f25464O.setVisibility(8);
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29617o1(attachment);
        }
    }

    /* renamed from: q9 */
    private void m29744q9() {
        this.f25496v.setSelected(false);
    }

    /* renamed from: B9 */
    public void m29748B9(long j11) {
        SharedPreferences.Editor editorEdit = this.f25492r.edit();
        editorEdit.putLong("last_picture_time", j11);
        editorEdit.commit();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29578f0(0);
        }
    }

    /* renamed from: C9 */
    public void m29750C9(InterfaceC7829m interfaceC7829m) {
        this.f25455F = interfaceC7829m;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    /* renamed from: E9 */
    public void m29753E9(boolean z11) {
        EditorRecordVoiceFragment editorRecordVoiceFragment = this.f25488n;
        if (editorRecordVoiceFragment != null) {
            editorRecordVoiceFragment.m29821k9(z11);
        }
    }

    /* renamed from: F9 */
    public void m29755F9(InterfaceC7830n interfaceC7830n) {
        this.f25452C0 = interfaceC7830n;
    }

    /* renamed from: H9 */
    public void m29758H9(int[] iArr) {
        this.f25471V = iArr;
        EditorOperationFragment editorOperationFragment = this.f25486l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29818q9(iArr);
        } else {
            getArguments().putIntArray("list_tools", iArr);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: I0 */
    public void mo29759I0() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29455A();
        }
    }

    /* renamed from: I9 */
    public void m29760I9(int i11) {
        this.f25481g.setImageResource(i11);
    }

    /* renamed from: J9 */
    public void m29762J9() {
        this.f25485k.getLayoutParams().height = (int) C6514d.m23592a(getContext(), 100.0f);
    }

    /* renamed from: K9 */
    public final void m29764K9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C7662R.string.topic_anonymity_post));
        customerDialog.m24864I(getString(C7662R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC7822f(customerDialog));
        customerDialog.m24869N(getString(C7662R.string.cc_confirm), new DialogInterfaceOnClickListenerC7823g(customerDialog));
        customerDialog.show();
    }

    /* renamed from: L9 */
    public void mo29765L9() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29488I(false);
        }
        this.f25457H.setVisibility(0);
        this.f25463N.setVisibility(0);
        this.f25465P.setVisibility(0);
        this.f25464O.setVisibility(8);
        this.f25485k.setVisibility(0);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f25442Y0);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25486l, "TAG_FONTSELECT").commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        this.f25479e.setImageResource(C25727R.drawable.icon_note_down);
        this.f25490p = 2;
        m29746A9(true);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean z11) {
        if (z11) {
            this.f25494t = false;
        }
    }

    /* renamed from: Q9 */
    public void m29773Q9(boolean z11) {
        if (z11) {
            this.f25496v.setImageResource(C7662R.drawable.note_font_select_unable);
            this.f25497w.setImageResource(C7662R.drawable.note_richtext_compose_unable);
            this.f25498x.setImageResource(C7662R.drawable.note_richtext_style_unable);
            this.f25500z.setClickable(false);
            this.f25449A.setClickable(false);
            this.f25450B.setClickable(false);
            return;
        }
        this.f25496v.setImageResource(C7662R.drawable.note_font_select);
        this.f25497w.setImageResource(C7662R.drawable.note_compose_select);
        this.f25498x.setImageResource(C7662R.drawable.note_style_select);
        this.f25500z.setClickable(true);
        this.f25449A.setClickable(true);
        this.f25450B.setClickable(true);
    }

    /* renamed from: R9 */
    public void m29774R9() {
        EditorFontSelectFragment editorFontSelectFragment = this.f25487m;
        if (editorFontSelectFragment != null) {
            editorFontSelectFragment.m29738q9();
        }
    }

    /* renamed from: S9 */
    public final void m29776S9(EditingItemStatus editingItemStatus) {
        this.f25498x.setSelected(editingItemStatus.getOrderedListType() == 1);
        this.f25497w.setSelected(editingItemStatus.getOrderedListType() == 2);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29626q();
            this.f25455F.mo29627q0(false);
        }
        this.f25457H.setVisibility(0);
        this.f25463N.setVisibility(0);
        this.f25465P.setVisibility(0);
        this.f25464O.setVisibility(8);
        m29797t9();
        this.f25494t = false;
        this.f25495u = false;
    }

    /* renamed from: Y1 */
    public void mo29778Y1() throws Resources.NotFoundException {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29488I(false);
            this.f25455F.mo29553Y1();
        }
        this.f25457H.setVisibility(0);
        this.f25463N.setVisibility(0);
        this.f25465P.setVisibility(0);
        this.f25464O.setVisibility(8);
        this.f25485k.setVisibility(0);
        if (this.f25478c0) {
            if (C7695l.m29279c(getContext()).m29283e() == null) {
                C7695l.m29279c(getContext()).m29285g();
            }
        } else if (C7687d.m29162c(getContext()).m29166e() == null) {
            C7687d.m29162c(getContext()).m29167f();
        }
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25487m, "TAG_FONTSELECT").commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(f25442Y0);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        this.f25486l.setCurrentItem(0);
        this.f25479e.setImageResource(C7662R.drawable.note_panel_open);
        this.f25485k.setVisibility(0);
        this.f25490p = 3;
        m29746A9(true);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z */
    public void mo29779Z() {
        this.f25489o.post(new RunnableC7818b());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: k */
    public void mo29786k() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29598k();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: n */
    public void mo29787n() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29610n();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: o */
    public void mo29789o() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29616o();
        }
    }

    /* renamed from: o9 */
    public void m29790o9() {
        if (this.f25469T) {
            m29771P9();
        } else {
            C6518a.m23605j(getActivity(), C7662R.string.note_video_limite_voice).m23623s();
        }
    }

    @Subscribe
    public void onPauseRecordVoice(C33646i c33646i) {
        if (this.f25494t && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            C23913a.m97492h0().m97520D0();
        }
    }

    /* renamed from: r1 */
    public void m29792r1(int i11, boolean z11) {
        if (i11 == C7662R.string.attach_voice) {
            m29790o9();
            return;
        }
        if (i11 == C7662R.string.attach_voice_input) {
            mo29791p9();
            return;
        }
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29631r1(i11, z11);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: s0 */
    public void mo29794s0(long j11) {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29522R0(j11);
        }
    }

    /* renamed from: s9 */
    public long m29795s9() {
        return this.f25492r.getLong("last_picture_time", 0L);
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: t */
    public void mo29796t(Throwable th2) {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29638t(th2);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8031y1
    /* renamed from: u */
    public void mo29798u(int i11) {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29643u(i11);
        }
    }

    /* renamed from: u9 */
    public void m29799u9() {
        AlbumItem albumItemM91292e = this.f25491q.m91292e(getActivity());
        if (albumItemM91292e == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m29795s9() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m29748B9(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(getActivity()).load(mediaPath).m17547m1(this.f25493s.f33024a);
            this.f25493s.m37962c(mediaPath);
            this.f25489o.postDelayed(new RunnableC7828l(), 300L);
            this.f25489o.postDelayed(new RunnableC7817a(), 5300L);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29578f0(8);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: w */
    public void mo29802w(byte[] bArr, double d11) {
        this.f25489o.post(new RunnableC7819c(bArr, d11));
    }

    /* renamed from: w9 */
    public void m29804w9(boolean z11) {
        if (z11) {
            this.f25457H.setVisibility(0);
            this.f25464O.setVisibility(8);
            this.f25463N.setVisibility(0);
            this.f25465P.setVisibility(0);
        } else if (this.f25494t && this.f25490p == 0) {
            m29766M9();
        }
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29466D();
        }
    }

    /* renamed from: x9 */
    public void m29806x9(boolean z11) {
        this.f25478c0 = z11;
    }

    /* renamed from: y9 */
    public void m29807y9(String str) {
        this.f25456G = str;
    }

    /* renamed from: z9 */
    public void m29808z9() {
        EditorOperationFragment editorOperationFragment = this.f25486l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29817p9(this);
        }
        EditorFontSelectFragment editorFontSelectFragment = this.f25487m;
        if (editorFontSelectFragment != null) {
            editorFontSelectFragment.m29734m9(this);
        }
        EditorRecordVoiceFragment editorRecordVoiceFragment = this.f25488n;
        if (editorRecordVoiceFragment != null) {
            editorRecordVoiceFragment.m29820j9(this);
        }
    }

    private void initView(View view) {
        this.f25468S = UUID.randomUUID().toString();
        this.f25479e = (ImageView) view.findViewById(C7662R.id.iv_operation);
        this.f25453D = view.findViewById(C7662R.id.rl_operation);
        this.f25485k = view.findViewById(C7662R.id.fl_footer_panel);
        this.f25457H = view.findViewById(C7662R.id.vg_bottom);
        this.f25463N = view.findViewById(C7662R.id.line1);
        this.f25465P = view.findViewById(C7662R.id.line2);
        View viewFindViewById = view.findViewById(C7662R.id.voiceline);
        this.f25464O = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C7662R.id.rl_camera);
        this.f25454E = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f25480f = (RelativeLayout) view.findViewById(C7662R.id.rlBtnOperaPanel);
        this.f25481g = (ImageView) view.findViewById(C7662R.id.iv_voice);
        this.f25480f.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(C7662R.id.tv_unread_count);
        this.f25482h = textView;
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C7662R.id.llkeyboard);
        this.f25483i = linearLayout;
        linearLayout.setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(C7662R.id.iv_keyboard_hidden);
        this.f25462M = imageView;
        imageView.setImageResource(C7662R.drawable.note_open_keyboard);
        this.f25484j = (LinearLayout) view.findViewById(C7662R.id.ll_operation);
        this.f25496v = (ImageView) view.findViewById(C7662R.id.iv_font_sel);
        View viewFindViewById3 = view.findViewById(C7662R.id.rl_font_sel);
        this.f25500z = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        this.f25497w = (ImageView) view.findViewById(C7662R.id.iv_compose_sel);
        View viewFindViewById4 = view.findViewById(C7662R.id.rl_compose_select);
        this.f25449A = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this);
        this.f25498x = (ImageView) view.findViewById(C7662R.id.iv_style_sel);
        View viewFindViewById5 = view.findViewById(C7662R.id.rl_style_select);
        this.f25450B = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this);
        this.f25476a0 = (RelativeLayout) view.findViewById(C7662R.id.rl_reply_mode);
        this.f25477b0 = (ImageView) view.findViewById(C7662R.id.iv_reply_mode);
        this.f25476a0.setOnClickListener(this);
        this.f25499y = (ImageView) view.findViewById(C7662R.id.iv_checkbox_sel);
        View viewFindViewById6 = view.findViewById(C7662R.id.rl_checkbox_sel);
        this.f25451C = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f25451C.setOnClickListener(this);
        this.f25459J = (ImageView) view.findViewById(C7662R.id.iv_undo);
        View viewFindViewById7 = view.findViewById(C7662R.id.rl_undo);
        this.f25461L = viewFindViewById7;
        viewFindViewById7.setOnClickListener(this);
        this.f25458I = (ImageView) view.findViewById(C7662R.id.iv_redo);
        View viewFindViewById8 = view.findViewById(C7662R.id.rl_redo);
        this.f25460K = viewFindViewById8;
        viewFindViewById8.setOnClickListener(this);
        this.f25472W = view.findViewById(C7662R.id.il_anonymity);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(C7662R.id.cb_selector);
        this.f25473X = appCompatTextView;
        appCompatTextView.setOnClickListener(new ViewOnClickListenerC7820d());
    }

    /* renamed from: A9 */
    public void m29746A9(boolean z11) {
        if (isAdded() && !C26119y.m106919e0(getContext())) {
            if (z11) {
                this.f25462M.setImageResource(C7662R.drawable.note_open_keyboard);
            } else {
                this.f25462M.setImageResource(C7662R.drawable.note_open_keyboard_icon);
            }
        }
    }

    /* renamed from: D9 */
    public void m29752D9(int i11) {
        C6335d.m22919d().mo22935D("EditorOperationBottomFragment----setPanelHeight----height---" + i11);
        View view = this.f25485k;
        if (view != null) {
            view.getLayoutParams().height = i11;
        }
        EditorOperationFragment editorOperationFragment = this.f25486l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29819r9(i11);
        }
        EditorFontSelectFragment editorFontSelectFragment = this.f25487m;
        if (editorFontSelectFragment != null) {
            editorFontSelectFragment.m29735n9(i11);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        m29790o9();
    }

    /* renamed from: G9 */
    public final void m29757G9(int i11) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i11);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f25473X.setCompoundDrawables(drawable, null, null, null);
        }
    }

    /* renamed from: N9 */
    public void m29769N9() {
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        if (iM97565n0 == 0) {
            C23913a.m97492h0().m97570x0(this, true, 40977, new C7825i());
        } else if (iM97565n0 == 4) {
            C23913a.m97492h0().m97570x0(this, true, 40977, new C7826j());
        }
    }

    /* renamed from: O9 */
    public void m29770O9() {
        if (!C26119y.m106919e0(getActivity())) {
            if (C23913a.m97492h0() == null) {
                C23913a.m97492h0();
                C23913a.m97479V(getActivity(), C23913a.f89921Y);
            }
            C23913a.m97492h0().m97523I0(this);
            if (C23913a.m97492h0().m97565n0() == 1) {
                return;
            }
            C23913a.m97492h0().m97570x0(this, true, 40978, new C7827k());
        }
    }

    /* renamed from: P9 */
    public void m29771P9() {
        if (C23913a.m97492h0() != null && ((C23913a.m97492h0().m97565n0() == 1 || C23913a.m97492h0().m97565n0() == 4) && !TextUtils.equals(this.f25468S, C23913a.m97504q0()))) {
            C6518a.m23606k(getActivity(), "有其他录音正在进行......").m23623s();
            return;
        }
        if (!this.f25494t) {
            if (C40307a.m163720n().mo63326c()) {
                C6518a.m23606k(getActivity(), "正在直播请稍后再试").m23623s();
                return;
            }
        } else if (C40307a.m163720n().mo63326c() && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4) {
            C6518a.m23606k(getActivity(), "正在直播请稍后再试").m23623s();
            return;
        }
        if (this.f25494t) {
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C6518a.m23606k(getActivity(), "正在录音，请稍后再试").m23623s();
                return;
            } else {
                if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4) {
                    m29769N9();
                    return;
                }
                return;
            }
        }
        if (C40307a.m163710d().mo63242c()) {
            C6518a.m23606k(getContext(), "正在语音通话，请稍后再试").m23623s();
            return;
        }
        if (C23913a.m97492h0() == null) {
            C23913a.m97492h0();
            C23913a.m97479V(getActivity(), C23913a.f89921Y);
            C23913a.m97492h0().m97527N0(true);
            C23913a.m97492h0().m97533S0(this.f25456G);
            this.f25489o.postDelayed(new RunnableC7824h(), 1000L);
        }
        C23913a.m97492h0().m97535T0(this);
        C23913a.m97492h0().m97523I0(this);
        C23913a.m97481W0(this.f25468S);
        m29769N9();
        this.f25494t = true;
        this.f25495u = false;
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29622p1(true);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() {
        m29797t9();
        InterfaceC7829m interfaceC7829m = this.f25455F;
        if (interfaceC7829m != null) {
            interfaceC7829m.mo29550X0();
        }
    }

    @Subscribe
    public void directUpload(C32605c c32605c) {
        if (C23913a.m97492h0() != null && TextUtils.equals(this.f25468S, C23913a.m97504q0())) {
            if (C23913a.m97492h0().m97565n0() == 1) {
                C23913a.m97492h0().m97520D0();
            }
            if (c32605c.m132551a()) {
                C23913a.m97492h0().m97557h1();
            } else {
                C23913a.m97492h0().m97558i1();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        EventBus.getDefault().register(this);
        this.f25492r = getActivity().getSharedPreferences("recent_picture", 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f25466Q = arguments.getInt(C10883e.f36843a);
            this.f25469T = arguments.getBoolean("canRecord", true);
            this.f25470U = arguments.getBoolean(CommonHtmlEditorFragment.f25131l3, true);
            this.f25467R = arguments.getBoolean("isFromFloatView", false);
            this.f25475Z = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        Group group = this.f25475Z;
        if (group != null && group.getGroupAuth() != null && this.f25475Z.getGroupAuth().getAnonymousAddTopic() == 1) {
            this.f25472W.setVisibility(0);
        } else {
            this.f25472W.setVisibility(8);
        }
        Group group2 = this.f25475Z;
        if (group2 != null && group2.getDeptId() == 10000 && this.f25475Z.getGroupAuth().getAddMem() == 1) {
            this.f25476a0.setVisibility(0);
        } else {
            this.f25476a0.setVisibility(8);
        }
        if (this.f25470U) {
            if (this.f25469T) {
                this.f25480f.setClickable(true);
                m29760I9(C7662R.drawable.note_richtext_pic_voice);
            } else {
                this.f25480f.setClickable(false);
                m29760I9(C7662R.drawable.note_richtext_pic_voice_gray);
            }
            this.f25480f.setVisibility(0);
        } else {
            this.f25480f.setVisibility(8);
        }
        this.f25493s = new C9874d4(getActivity());
        EditorOperationFragment editorOperationFragment = new EditorOperationFragment();
        this.f25486l = editorOperationFragment;
        editorOperationFragment.setArguments(getArguments());
        this.f25487m = new EditorFontSelectFragment();
        this.f25488n = new EditorRecordVoiceFragment();
        m29808z9();
        getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25486l, f25442Y0).commitAllowingStateLoss();
        this.f25453D.setOnClickListener(this);
        this.f25485k.setVisibility(8);
        this.f25493s.m37963d(new C7821e());
        if (this.f25467R && C23913a.m97492h0() != null && TextUtils.equals(C23913a.m97494i0(), this.f25456G)) {
            this.f25468S = C23913a.m97504q0();
            C23913a.m97492h0().m97535T0(this);
            C23913a.m97492h0().m97523I0(this);
            this.f25494t = true;
            this.f25495u = false;
            InterfaceC7829m interfaceC7829m = this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29622p1(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 40976) {
            m29790o9();
            return;
        }
        boolean z11 = false;
        if (i11 == 40977 && Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(getActivity())) {
                z11 = true;
            } else {
                if (!C23913a.m97511v0()) {
                    C23913a.m97464F0();
                }
                C6518a.m23606k(getActivity(), getString(C7662R.string.alert_window_permission_denied)).m23623s();
            }
            m29801v9(z11);
            return;
        }
        if (i11 == 40978 && Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(getActivity())) {
                C23913a.m97492h0().m97548b1(false);
                return;
            }
            if (!C23913a.m97511v0()) {
                C23913a.m97464F0();
            }
            C6518a.m23606k(getActivity(), getString(C7662R.string.alert_window_permission_denied)).m23623s();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        InterfaceC7830n interfaceC7830n;
        InterfaceC7829m interfaceC7829m;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f25453D) {
            m29744q9();
            m29799u9();
            int i11 = this.f25490p;
            if (i11 != 2) {
                mo29765L9();
            } else if (i11 == 2 && (interfaceC7829m = this.f25455F) != null) {
                interfaceC7829m.mo29550X0();
            }
        } else if (view == this.f25454E) {
            InterfaceC7829m interfaceC7829m2 = this.f25455F;
            if (interfaceC7829m2 != null) {
                interfaceC7829m2.mo29631r1(C7662R.string.attach_take_pic, true);
            }
        } else if (view == this.f25480f) {
            m29744q9();
            if (this.f25490p != 4) {
                if (this.f25494t) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m29790o9();
            }
        } else if (view == this.f25483i) {
            InterfaceC7829m interfaceC7829m3 = this.f25455F;
            if (interfaceC7829m3 != null) {
                interfaceC7829m3.mo29501M();
            }
        } else if (view == this.f25500z) {
            this.f25496v.setSelected(true);
            if (this.f25490p != 3) {
                mo29778Y1();
            } else {
                InterfaceC7829m interfaceC7829m4 = this.f25455F;
                if (interfaceC7829m4 != null) {
                    interfaceC7829m4.mo29550X0();
                }
            }
        } else if (view == this.f25449A) {
            InterfaceC7829m interfaceC7829m5 = this.f25455F;
            if (interfaceC7829m5 != null) {
                interfaceC7829m5.mo29483H(this.f25497w.isSelected());
            }
        } else if (view == this.f25450B) {
            InterfaceC7829m interfaceC7829m6 = this.f25455F;
            if (interfaceC7829m6 != null) {
                interfaceC7829m6.mo29497L(this.f25498x.isSelected());
            }
        } else if (view == this.f25451C) {
            if (this.f25499y.isSelected()) {
                this.f25499y.setSelected(false);
            } else {
                this.f25499y.setSelected(true);
            }
            InterfaceC7829m interfaceC7829m7 = this.f25455F;
            if (interfaceC7829m7 != null) {
                interfaceC7829m7.mo29456A0(this.f25499y.isSelected());
            }
        } else if (view == this.f25460K) {
            InterfaceC7829m interfaceC7829m8 = this.f25455F;
            if (interfaceC7829m8 != null) {
                interfaceC7829m8.mo29536U1();
            }
        } else if (view == this.f25461L) {
            InterfaceC7829m interfaceC7829m9 = this.f25455F;
            if (interfaceC7829m9 != null) {
                interfaceC7829m9.mo29599k0();
            }
        } else if (view == this.f25476a0 && (interfaceC7830n = this.f25452C0) != null) {
            interfaceC7830n.mo29717a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fra_richtext_operation_bottom, viewGroup, false);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        if (this.f25466Q != C10883e.f36851e) {
            C23913a.m97466G0(this.f25468S);
        }
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEditingItemStatusChanged(C38134a c38134a) {
        if (c38134a.m157004a() == getContext()) {
            m29776S9(c38134a.m157005b());
            this.f25487m.m29738q9();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f25491q.m91288a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f25491q = new C22758b(getContext());
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: r9 */
    public void m29793r9() {
        if (C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97519C0();
        }
    }

    /* renamed from: t9 */
    public void m29797t9() {
        if (isAdded()) {
            this.f25485k.setVisibility(8);
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
            if (fragmentFindFragmentByTag != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(f25442Y0);
            if (fragmentFindFragmentByTag2 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
            if (fragmentFindFragmentByTag3 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
            }
            this.f25479e.setImageResource(C7662R.drawable.note_panel_open);
            m29744q9();
            this.f25490p = 0;
            InterfaceC7829m interfaceC7829m = this.f25455F;
            if (interfaceC7829m != null) {
                interfaceC7829m.mo29466D();
            }
            if (this.f25493s.isShowing()) {
                this.f25493s.dismiss();
            }
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8031y1
    /* renamed from: N1 */
    public void mo29767N1(int i11) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: N3 */
    public void mo29768N3(SmileUtils.C10002a c10002a) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: i3 */
    public void mo29784i3(ExpressionInfo expressionInfo) {
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: A */
    public void mo29745A() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: J1 */
    public void mo29761J1() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: K */
    public void mo29763K() {
    }

    /* renamed from: M9 */
    public void m29766M9() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z0 */
    public void mo29780Z0() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: g1 */
    public void mo29782g1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: i1 */
    public void mo29783i1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: n0 */
    public void mo29788n0() {
    }

    /* renamed from: p9 */
    public void mo29791p9() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence charSequence, ChatMsgReply chatMsgReply, InterfaceC24110v interfaceC24110v) {
    }
}
