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
public class NewEditorOperationBottomFragment extends BaseFragment implements View.OnClickListener, RecordVoiceFragment.InterfaceC23926j, InterfaceC8031y1, C23913a.s, C23913a.p, EditorRecordVoiceFragment.InterfaceC7833a {

    /* renamed from: P0 */
    public static final int f25782P0 = 0;

    /* renamed from: V0 */
    public static final int f25783V0 = 2;

    /* renamed from: W0 */
    public static final int f25784W0 = 3;

    /* renamed from: X0 */
    public static final int f25785X0 = 4;

    /* renamed from: Y0 */
    public static String f25786Y0 = "operation";

    /* renamed from: Z0 */
    public static final String f25787Z0 = "TAG_FONTSELECT";

    /* renamed from: a1 */
    public static final String f25788a1 = "TAG_RECORD_VOICE";

    /* renamed from: b1 */
    public static final int f25789b1 = 40976;

    /* renamed from: c1 */
    public static final int f25790c1 = 40977;

    /* renamed from: d1 */
    public static final int f25791d1 = 40978;

    /* renamed from: e1 */
    public static String f25792e1 = "caogao_";

    /* renamed from: A */
    public View f25793A;

    /* renamed from: B */
    public View f25794B;

    /* renamed from: C */
    public View f25795C;

    /* renamed from: C0 */
    public InterfaceC7936n f25796C0;

    /* renamed from: D */
    public View f25797D;

    /* renamed from: E */
    public View f25798E;

    /* renamed from: F */
    public InterfaceC7935m f25799F;

    /* renamed from: G */
    public String f25800G;

    /* renamed from: H */
    public View f25801H;

    /* renamed from: I */
    public ImageView f25802I;

    /* renamed from: J */
    public ImageView f25803J;

    /* renamed from: K */
    public View f25804K;

    /* renamed from: L */
    public View f25805L;

    /* renamed from: M */
    public ImageView f25806M;

    /* renamed from: N */
    public View f25807N;

    /* renamed from: O */
    public View f25808O;

    /* renamed from: P */
    public View f25809P;

    /* renamed from: Q */
    public int f25810Q;

    /* renamed from: R */
    public boolean f25811R;

    /* renamed from: S */
    public String f25812S;

    /* renamed from: V */
    public int[] f25815V;

    /* renamed from: W */
    public View f25816W;

    /* renamed from: X */
    public AppCompatTextView f25817X;

    /* renamed from: Y */
    public boolean f25818Y;

    /* renamed from: Z */
    public Group f25819Z;

    /* renamed from: a0 */
    public RelativeLayout f25820a0;

    /* renamed from: b0 */
    public ImageView f25821b0;

    /* renamed from: e */
    public ImageView f25823e;

    /* renamed from: f */
    public RelativeLayout f25824f;

    /* renamed from: g */
    public ImageView f25825g;

    /* renamed from: h */
    public TextView f25826h;

    /* renamed from: i */
    public LinearLayout f25827i;

    /* renamed from: j */
    public LinearLayout f25828j;

    /* renamed from: k */
    public View f25829k;

    /* renamed from: l */
    public EditorOperationFragment f25830l;

    /* renamed from: m */
    public NewEditorFontSelectFragment f25831m;

    /* renamed from: n */
    public EditorRecordVoiceFragment f25832n;

    /* renamed from: q */
    public C22758b f25835q;

    /* renamed from: r */
    public SharedPreferences f25836r;

    /* renamed from: s */
    public C9874d4 f25837s;

    /* renamed from: v */
    public ImageView f25840v;

    /* renamed from: w */
    public ImageView f25841w;

    /* renamed from: x */
    public ImageView f25842x;

    /* renamed from: y */
    public ImageView f25843y;

    /* renamed from: z */
    public View f25844z;

    /* renamed from: o */
    public Handler f25833o = new HandlerC33023b(this);

    /* renamed from: p */
    public int f25834p = 0;

    /* renamed from: t */
    public boolean f25838t = false;

    /* renamed from: u */
    public boolean f25839u = false;

    /* renamed from: T */
    public boolean f25813T = true;

    /* renamed from: U */
    public boolean f25814U = true;

    /* renamed from: c0 */
    public boolean f25822c0 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$a */
    public class RunnableC7923a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7923a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(NewEditorOperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                NewEditorOperationBottomFragment.this.f25837s.dismiss();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$b */
    public class RunnableC7924b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7924b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7935m interfaceC7935m = NewEditorOperationBottomFragment.this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo30013q0(true);
                NewEditorOperationBottomFragment.this.f25799F.mo30009p0();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$c */
    public class RunnableC7925c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ byte[] val$data;
        final /* synthetic */ double val$volume;

        public RunnableC7925c(byte[] bArr, double d11) {
            this.val$data = bArr;
            this.val$volume = d11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC7935m interfaceC7935m = NewEditorOperationBottomFragment.this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo30023w(this.val$data, this.val$volume);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$d */
    public class ViewOnClickListenerC7926d implements View.OnClickListener {
        public ViewOnClickListenerC7926d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (NewEditorOperationBottomFragment.this.f25818Y) {
                NewEditorOperationBottomFragment.this.f25818Y = false;
                NewEditorOperationBottomFragment.this.m30081G9(C25727R.drawable.icon_anonymity_unchecked);
                NewEditorOperationBottomFragment.this.f25817X.setTextColor(NewEditorOperationBottomFragment.this.getResources().getColor(C25727R.color.gray_b3b3b3));
                InterfaceC7935m interfaceC7935m = NewEditorOperationBottomFragment.this.f25799F;
                if (interfaceC7935m != null) {
                    interfaceC7935m.mo29991g(false);
                }
            } else {
                NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewEditorOperationBottomFragment.this;
                if (newEditorOperationBottomFragment.f25834p != 2) {
                    newEditorOperationBottomFragment.m30099L9();
                }
                NewEditorOperationBottomFragment.this.m30082K9();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$e */
    public class C7927e implements C9874d4.b {
        public C7927e() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9874d4.b
        /* renamed from: a */
        public void mo29809a(String str) {
            InterfaceC7935m interfaceC7935m = NewEditorOperationBottomFragment.this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo29971R(str);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$f */
    public class DialogInterfaceOnClickListenerC7928f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f25847a;

        public DialogInterfaceOnClickListenerC7928f(CustomerDialog customerDialog) {
            this.f25847a = customerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) throws Resources.NotFoundException {
            this.f25847a.dismiss();
            NewEditorOperationBottomFragment.this.f25818Y = false;
            NewEditorOperationBottomFragment.this.m30081G9(C25727R.drawable.icon_anonymity_unchecked);
            NewEditorOperationBottomFragment.this.f25817X.setTextColor(NewEditorOperationBottomFragment.this.getResources().getColor(C25727R.color.gray_b3b3b3));
            InterfaceC7935m interfaceC7935m = NewEditorOperationBottomFragment.this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo29991g(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$g */
    public class DialogInterfaceOnClickListenerC7929g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f25849a;

        public DialogInterfaceOnClickListenerC7929g(CustomerDialog customerDialog) {
            this.f25849a = customerDialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) throws Resources.NotFoundException {
            this.f25849a.dismiss();
            NewEditorOperationBottomFragment.this.f25818Y = true;
            NewEditorOperationBottomFragment.this.m30081G9(C25727R.drawable.icon_anonymity_checked);
            NewEditorOperationBottomFragment.this.f25817X.setTextColor(NewEditorOperationBottomFragment.this.getResources().getColor(C25727R.color.blue_0099ff));
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewEditorOperationBottomFragment.this;
            InterfaceC7935m interfaceC7935m = newEditorOperationBottomFragment.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo29991g(newEditorOperationBottomFragment.f25818Y);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$h */
    public class RunnableC7930h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7930h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (NewEditorOperationBottomFragment.this.f25799F != null && C23913a.m97492h0() != null) {
                NewEditorOperationBottomFragment.this.f25799F.mo30026z(C23913a.m97492h0().m97566p0());
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$i */
    public class C7931i implements C23913a.q {
        public C7931i() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            NewEditorOperationBottomFragment.this.m30114v9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$j */
    public class C7932j implements C23913a.q {
        public C7932j() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            NewEditorOperationBottomFragment.this.m30114v9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$k */
    public class C7933k implements C23913a.q {
        public C7933k() {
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
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$l */
    public class RunnableC7934l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC7934l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(NewEditorOperationBottomFragment.this.getActivity())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            int height = (int) (NewEditorOperationBottomFragment.this.f25801H.getHeight() + C6514d.m23592a(NewEditorOperationBottomFragment.this.getActivity(), 136.0f));
            NewEditorOperationBottomFragment newEditorOperationBottomFragment = NewEditorOperationBottomFragment.this;
            newEditorOperationBottomFragment.f25837s.showAsDropDown(newEditorOperationBottomFragment.f25801H, 0, -height, 83);
            C6778g.m24682d().m24684b(NewEditorOperationBottomFragment.this.f25837s);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$m */
    public interface InterfaceC7935m {
        /* renamed from: A */
        void mo29947A();

        /* renamed from: A0 */
        void mo29948A0(boolean z11);

        /* renamed from: D */
        void mo29953D();

        /* renamed from: H */
        void mo29958H(boolean z11);

        /* renamed from: I */
        void mo29960I(boolean z11);

        /* renamed from: L */
        void mo29963L(boolean z11);

        /* renamed from: M */
        void mo29965M();

        /* renamed from: N1 */
        void mo29967N1(int i11);

        /* renamed from: R */
        void mo29971R(String str);

        /* renamed from: R0 */
        void mo29972R0(long j11);

        /* renamed from: U1 */
        void mo29975U1();

        /* renamed from: X0 */
        void mo29977X0();

        /* renamed from: Y1 */
        void mo29978Y1();

        /* renamed from: f0 */
        void mo29988f0(int i11);

        /* renamed from: f1 */
        void mo29989f1();

        /* renamed from: g */
        void mo29991g(boolean z11);

        /* renamed from: k */
        void mo29598k();

        /* renamed from: k0 */
        void mo29998k0();

        /* renamed from: n */
        void mo30003n();

        /* renamed from: o */
        void mo30006o();

        /* renamed from: o1 */
        void mo30007o1(Attachment attachment);

        /* renamed from: p0 */
        void mo30009p0();

        /* renamed from: p1 */
        void mo30010p1(boolean z11);

        /* renamed from: q */
        void mo30012q();

        /* renamed from: q0 */
        void mo30013q0(boolean z11);

        /* renamed from: r1 */
        void mo30016r1(int i11, boolean z11);

        /* renamed from: t */
        void mo30018t(Throwable th2);

        /* renamed from: u */
        void mo30019u(int i11);

        /* renamed from: u0 */
        void mo30020u0();

        /* renamed from: w */
        void mo30023w(byte[] bArr, double d11);

        /* renamed from: z */
        void mo30026z(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.NewEditorOperationBottomFragment$n */
    public interface InterfaceC7936n {
        /* renamed from: a */
        void mo30048a();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        this.f25838t = true;
        this.f25839u = false;
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29989f1();
            this.f25799F.mo30020u0();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: F1 */
    public void mo29754F1(int i11) {
        m30109r1(i11, false);
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: j1 */
    public void mo29785j1() {
        this.f25838t = false;
        m30112t9();
    }

    /* renamed from: v9 */
    public void m30114v9(boolean z11) {
        if (z11) {
            C23913a.m97492h0().m97548b1(true);
            mo29772Q1(false);
            InterfaceC7935m interfaceC7935m = this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo30013q0(true);
                return;
            }
            return;
        }
        if (C23913a.m97511v0()) {
            mo29772Q1(false);
            InterfaceC7935m interfaceC7935m2 = this.f25799F;
            if (interfaceC7935m2 != null) {
                interfaceC7935m2.mo30013q0(true);
                return;
            }
            return;
        }
        mo29772Q1(true);
        InterfaceC7935m interfaceC7935m3 = this.f25799F;
        if (interfaceC7935m3 != null) {
            interfaceC7935m3.mo30013q0(false);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: w2 */
    public void mo29803w2() {
        this.f25839u = true;
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        this.f25839u = false;
        m30112t9();
        this.f25801H.setVisibility(0);
        this.f25807N.setVisibility(0);
        this.f25809P.setVisibility(0);
        this.f25808O.setVisibility(8);
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30007o1(attachment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K9 */
    public void m30082K9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24858C(getString(C7662R.string.topic_anonymity_post));
        customerDialog.m24864I(getString(C7662R.string.topiclist_code_Cancel), new DialogInterfaceOnClickListenerC7928f(customerDialog));
        customerDialog.m24869N(getString(C7662R.string.cc_confirm), new DialogInterfaceOnClickListenerC7929g(customerDialog));
        customerDialog.show();
    }

    /* renamed from: S9 */
    private void m30083S9(EditingItemStatus editingItemStatus) {
        this.f25842x.setSelected(editingItemStatus.getOrderedListType() == 1);
        this.f25841w.setSelected(editingItemStatus.getOrderedListType() == 2);
    }

    /* renamed from: q9 */
    private void m30089q9() {
        this.f25840v.setSelected(false);
    }

    /* renamed from: B9 */
    public void m30091B9(long j11) {
        SharedPreferences.Editor editorEdit = this.f25836r.edit();
        editorEdit.putLong("last_picture_time", j11);
        editorEdit.commit();
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29988f0(0);
        }
    }

    /* renamed from: C9 */
    public void m30092C9(InterfaceC7935m interfaceC7935m) {
        this.f25799F = interfaceC7935m;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: D4 */
    public C9922m mo29751D4() {
        return new C9922m(PageType.DEFAULT, null);
    }

    /* renamed from: E9 */
    public void m30094E9(boolean z11) {
        EditorRecordVoiceFragment editorRecordVoiceFragment = this.f25832n;
        if (editorRecordVoiceFragment != null) {
            editorRecordVoiceFragment.m29821k9(z11);
        }
    }

    /* renamed from: F9 */
    public void m30095F9(InterfaceC7936n interfaceC7936n) {
        this.f25796C0 = interfaceC7936n;
    }

    /* renamed from: H9 */
    public void m30096H9(int[] iArr) throws Resources.NotFoundException {
        this.f25815V = iArr;
        EditorOperationFragment editorOperationFragment = this.f25830l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29818q9(iArr);
        } else {
            getArguments().putIntArray("list_tools", iArr);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: I0 */
    public void mo29759I0() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29947A();
        }
    }

    /* renamed from: I9 */
    public void m30097I9(int i11) {
        this.f25825g.setImageResource(i11);
    }

    /* renamed from: J9 */
    public void m30098J9() {
        this.f25829k.getLayoutParams().height = (int) C6514d.m23592a(getContext(), 100.0f);
    }

    /* renamed from: L9 */
    public void m30099L9() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29960I(false);
        }
        this.f25801H.setVisibility(0);
        this.f25807N.setVisibility(0);
        this.f25809P.setVisibility(0);
        this.f25808O.setVisibility(8);
        this.f25829k.setVisibility(0);
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag(f25786Y0);
        if (fragmentFindFragmentByTag != null) {
            getChildFragmentManager().beginTransaction().show(fragmentFindFragmentByTag).commitAllowingStateLoss();
        } else {
            getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25830l, "TAG_FONTSELECT").commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        this.f25823e.setImageResource(C25727R.drawable.icon_note_down);
        this.f25834p = 2;
        m30090A9(true);
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8031y1
    /* renamed from: N1 */
    public void mo29767N1(int i11) {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29967N1(i11);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Q1 */
    public void mo29772Q1(boolean z11) {
        if (z11) {
            this.f25838t = false;
        }
    }

    /* renamed from: Q9 */
    public void m30104Q9(boolean z11) {
        if (z11) {
            this.f25840v.setImageResource(C7662R.drawable.note_font_select_unable);
            this.f25841w.setImageResource(C7662R.drawable.note_richtext_compose_unable);
            this.f25842x.setImageResource(C7662R.drawable.note_richtext_style_unable);
            this.f25844z.setClickable(false);
            this.f25793A.setClickable(false);
            this.f25794B.setClickable(false);
            return;
        }
        this.f25840v.setImageResource(C7662R.drawable.note_font_select);
        this.f25841w.setImageResource(C7662R.drawable.note_compose_select);
        this.f25842x.setImageResource(C7662R.drawable.note_style_select);
        this.f25844z.setClickable(true);
        this.f25793A.setClickable(true);
        this.f25794B.setClickable(true);
    }

    /* renamed from: R9 */
    public void m30105R9() {
        NewEditorFontSelectFragment newEditorFontSelectFragment = this.f25831m;
        if (newEditorFontSelectFragment != null) {
            newEditorFontSelectFragment.m30080s9();
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: Y */
    public void mo29777Y() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30012q();
            this.f25799F.mo30013q0(false);
        }
        this.f25801H.setVisibility(0);
        this.f25807N.setVisibility(0);
        this.f25809P.setVisibility(0);
        this.f25808O.setVisibility(8);
        m30112t9();
        this.f25838t = false;
        this.f25839u = false;
    }

    /* renamed from: Y1 */
    public void m30106Y1() throws Resources.NotFoundException {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29960I(false);
            this.f25799F.mo29978Y1();
        }
        this.f25801H.setVisibility(0);
        this.f25807N.setVisibility(0);
        this.f25809P.setVisibility(0);
        this.f25808O.setVisibility(8);
        this.f25829k.setVisibility(0);
        if (this.f25822c0) {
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
            getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25831m, "TAG_FONTSELECT").commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(f25786Y0);
        if (fragmentFindFragmentByTag2 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
        }
        Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
        if (fragmentFindFragmentByTag3 != null) {
            getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
        }
        this.f25830l.setCurrentItem(0);
        this.f25823e.setImageResource(C7662R.drawable.note_panel_open);
        this.f25829k.setVisibility(0);
        this.f25834p = 3;
        m30090A9(true);
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z */
    public void mo29779Z() {
        this.f25833o.post(new RunnableC7924b());
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: k */
    public void mo29786k() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29598k();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: n */
    public void mo29787n() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30003n();
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.EditorRecordVoiceFragment.InterfaceC7833a
    /* renamed from: o */
    public void mo29789o() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30006o();
        }
    }

    /* renamed from: o9 */
    public void m30107o9() {
        if (this.f25813T) {
            m30103P9();
        } else {
            C6518a.m23605j(getActivity(), C7662R.string.note_video_limite_voice).m23623s();
        }
    }

    @Subscribe
    public void onPauseRecordVoice(C33646i c33646i) {
        if (this.f25838t && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
            C23913a.m97492h0().m97520D0();
        }
    }

    /* renamed from: r1 */
    public void m30109r1(int i11, boolean z11) {
        if (i11 == C7662R.string.attach_voice) {
            m30107o9();
            return;
        }
        if (i11 == C7662R.string.attach_voice_input) {
            m30108p9();
            return;
        }
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30016r1(i11, z11);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: s0 */
    public void mo29794s0(long j11) {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29972R0(j11);
        }
    }

    /* renamed from: s9 */
    public long m30111s9() {
        return this.f25836r.getLong("last_picture_time", 0L);
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: t */
    public void mo29796t(Throwable th2) {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30018t(th2);
        }
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.InterfaceC8031y1
    /* renamed from: u */
    public void mo29798u(int i11) {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30019u(i11);
        }
    }

    /* renamed from: u9 */
    public void m30113u9() {
        AlbumItem albumItemM91292e = this.f25835q.m91292e(getActivity());
        if (albumItemM91292e == null) {
            return;
        }
        if (albumItemM91292e.getTokenTime() > m30111s9() && System.currentTimeMillis() - albumItemM91292e.getTokenTime() <= 600000) {
            m30091B9(albumItemM91292e.getTokenTime());
            String mediaPath = albumItemM91292e.getMediaPath();
            if (C26117w.m106867s(mediaPath)) {
                mediaPath = albumItemM91292e.getMediaPath();
            }
            if (C26117w.m106867s(mediaPath)) {
                return;
            }
            ComponentCallbacks2C5403c.m17357H(getActivity()).load(mediaPath).m17547m1(this.f25837s.f33024a);
            this.f25837s.m37962c(mediaPath);
            this.f25833o.postDelayed(new RunnableC7934l(), 300L);
            this.f25833o.postDelayed(new RunnableC7923a(), 5300L);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j, com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29988f0(8);
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.p
    /* renamed from: w */
    public void mo29802w(byte[] bArr, double d11) {
        this.f25833o.post(new RunnableC7925c(bArr, d11));
    }

    /* renamed from: w9 */
    public void m30115w9(boolean z11) {
        if (z11) {
            this.f25801H.setVisibility(0);
            this.f25808O.setVisibility(8);
            this.f25807N.setVisibility(0);
            this.f25809P.setVisibility(0);
        } else if (this.f25838t && this.f25834p == 0) {
            m30100M9();
        }
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29953D();
        }
    }

    /* renamed from: x9 */
    public void m30116x9(boolean z11) {
        this.f25822c0 = z11;
    }

    /* renamed from: y9 */
    public void m30117y9(String str) {
        this.f25800G = str;
    }

    /* renamed from: z9 */
    public void m30118z9() {
        EditorOperationFragment editorOperationFragment = this.f25830l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29817p9(this);
        }
        NewEditorFontSelectFragment newEditorFontSelectFragment = this.f25831m;
        if (newEditorFontSelectFragment != null) {
            newEditorFontSelectFragment.m30077n9(this);
        }
        EditorRecordVoiceFragment editorRecordVoiceFragment = this.f25832n;
        if (editorRecordVoiceFragment != null) {
            editorRecordVoiceFragment.m29820j9(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G9 */
    public void m30081G9(int i11) throws Resources.NotFoundException {
        Drawable drawable = getResources().getDrawable(i11);
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            this.f25817X.setCompoundDrawables(drawable, null, null, null);
        }
    }

    private void initView(View view) {
        this.f25812S = UUID.randomUUID().toString();
        this.f25823e = (ImageView) view.findViewById(C7662R.id.iv_operation);
        this.f25797D = view.findViewById(C7662R.id.rl_operation);
        this.f25829k = view.findViewById(C7662R.id.fl_footer_panel);
        this.f25801H = view.findViewById(C7662R.id.vg_bottom);
        this.f25807N = view.findViewById(C7662R.id.line1);
        this.f25809P = view.findViewById(C7662R.id.line2);
        View viewFindViewById = view.findViewById(C7662R.id.voiceline);
        this.f25808O = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C7662R.id.rl_camera);
        this.f25798E = viewFindViewById2;
        viewFindViewById2.setOnClickListener(this);
        this.f25824f = (RelativeLayout) view.findViewById(C7662R.id.rlBtnOperaPanel);
        this.f25825g = (ImageView) view.findViewById(C7662R.id.iv_voice);
        this.f25824f.setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(C7662R.id.tv_unread_count);
        this.f25826h = textView;
        textView.setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(C7662R.id.llkeyboard);
        this.f25827i = linearLayout;
        linearLayout.setOnClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(C7662R.id.iv_keyboard_hidden);
        this.f25806M = imageView;
        imageView.setImageResource(C7662R.drawable.note_open_keyboard);
        this.f25828j = (LinearLayout) view.findViewById(C7662R.id.ll_operation);
        this.f25840v = (ImageView) view.findViewById(C7662R.id.iv_font_sel);
        View viewFindViewById3 = view.findViewById(C7662R.id.rl_font_sel);
        this.f25844z = viewFindViewById3;
        viewFindViewById3.setOnClickListener(this);
        this.f25841w = (ImageView) view.findViewById(C7662R.id.iv_compose_sel);
        View viewFindViewById4 = view.findViewById(C7662R.id.rl_compose_select);
        this.f25793A = viewFindViewById4;
        viewFindViewById4.setOnClickListener(this);
        this.f25842x = (ImageView) view.findViewById(C7662R.id.iv_style_sel);
        View viewFindViewById5 = view.findViewById(C7662R.id.rl_style_select);
        this.f25794B = viewFindViewById5;
        viewFindViewById5.setOnClickListener(this);
        this.f25820a0 = (RelativeLayout) view.findViewById(C7662R.id.rl_reply_mode);
        this.f25821b0 = (ImageView) view.findViewById(C7662R.id.iv_reply_mode);
        this.f25820a0.setOnClickListener(this);
        this.f25843y = (ImageView) view.findViewById(C7662R.id.iv_checkbox_sel);
        View viewFindViewById6 = view.findViewById(C7662R.id.rl_checkbox_sel);
        this.f25795C = viewFindViewById6;
        viewFindViewById6.setVisibility(8);
        this.f25795C.setOnClickListener(this);
        this.f25803J = (ImageView) view.findViewById(C7662R.id.iv_undo);
        View viewFindViewById7 = view.findViewById(C7662R.id.rl_undo);
        this.f25805L = viewFindViewById7;
        viewFindViewById7.setOnClickListener(this);
        this.f25802I = (ImageView) view.findViewById(C7662R.id.iv_redo);
        View viewFindViewById8 = view.findViewById(C7662R.id.rl_redo);
        this.f25804K = viewFindViewById8;
        viewFindViewById8.setOnClickListener(this);
        this.f25816W = view.findViewById(C7662R.id.il_anonymity);
        AppCompatTextView appCompatTextView = (AppCompatTextView) view.findViewById(C7662R.id.cb_selector);
        this.f25817X = appCompatTextView;
        appCompatTextView.setOnClickListener(new ViewOnClickListenerC7926d());
    }

    /* renamed from: A9 */
    public void m30090A9(boolean z11) {
        if (isAdded() && !C26119y.m106919e0(getContext())) {
            if (z11) {
                this.f25806M.setImageResource(C7662R.drawable.note_open_keyboard);
            } else {
                this.f25806M.setImageResource(C7662R.drawable.note_open_keyboard_icon);
            }
        }
    }

    /* renamed from: D9 */
    public void m30093D9(int i11) {
        C6335d.m22919d().mo22935D("EditorOperationBottomFragment----setPanelHeight----height---" + i11);
        View view = this.f25829k;
        if (view != null) {
            view.getLayoutParams().height = i11;
        }
        EditorOperationFragment editorOperationFragment = this.f25830l;
        if (editorOperationFragment != null) {
            editorOperationFragment.m29819r9(i11);
        }
        NewEditorFontSelectFragment newEditorFontSelectFragment = this.f25831m;
        if (newEditorFontSelectFragment != null) {
            newEditorFontSelectFragment.m30079p9(i11);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: G0 */
    public void mo29756G0() {
        m30107o9();
    }

    /* renamed from: N9 */
    public void m30101N9() {
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        if (iM97565n0 == 0) {
            C23913a.m97492h0().m97570x0(this, true, 40977, new C7931i());
        } else if (iM97565n0 == 4) {
            C23913a.m97492h0().m97570x0(this, true, 40977, new C7932j());
        }
    }

    /* renamed from: O9 */
    public void m30102O9() {
        if (!C26119y.m106919e0(getActivity())) {
            if (C23913a.m97492h0() == null) {
                C23913a.m97492h0();
                C23913a.m97479V(getActivity(), C23913a.f89920X);
            }
            C23913a.m97492h0().m97523I0(this);
            if (C23913a.m97492h0().m97565n0() == 1) {
                return;
            }
            C23913a.m97492h0().m97570x0(this, true, 40978, new C7933k());
        }
    }

    /* renamed from: P9 */
    public void m30103P9() {
        if (C23913a.m97492h0() != null && ((C23913a.m97492h0().m97565n0() == 1 || C23913a.m97492h0().m97565n0() == 4) && !TextUtils.equals(this.f25812S, C23913a.m97504q0()))) {
            C6518a.m23606k(getActivity(), "有其他录音正在进行......").m23623s();
            return;
        }
        if (!this.f25838t) {
            if (C40307a.m163720n().mo63326c()) {
                C6518a.m23606k(getActivity(), "正在直播请稍后再试").m23623s();
                return;
            }
        } else if (C40307a.m163720n().mo63326c() && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4) {
            C6518a.m23606k(getActivity(), "正在直播请稍后再试").m23623s();
            return;
        }
        if (this.f25838t) {
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C6518a.m23606k(getActivity(), "正在录音，请稍后再试").m23623s();
                return;
            } else {
                if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4) {
                    m30101N9();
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
            C23913a.m97479V(getActivity(), C23913a.f89920X);
            C23913a.m97492h0().m97527N0(true);
            C23913a.m97492h0().m97533S0(this.f25800G);
            this.f25833o.postDelayed(new RunnableC7930h(), 1000L);
        }
        C23913a.m97492h0().m97535T0(this);
        C23913a.m97492h0().m97523I0(this);
        C23913a.m97481W0(this.f25812S);
        m30101N9();
        this.f25838t = true;
        this.f25839u = false;
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo30010p1(true);
        }
    }

    @Override // com.chaoxing.record.p264ui.RecordVoiceFragment.InterfaceC23926j
    /* renamed from: S0 */
    public void mo29775S0() {
        m30112t9();
        InterfaceC7935m interfaceC7935m = this.f25799F;
        if (interfaceC7935m != null) {
            interfaceC7935m.mo29977X0();
        }
    }

    @Subscribe
    public void directUpload(C32605c c32605c) {
        if (C23913a.m97492h0() != null && TextUtils.equals(this.f25812S, C23913a.m97504q0())) {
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
        this.f25836r = getActivity().getSharedPreferences("recent_picture", 0);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f25810Q = arguments.getInt(C10883e.f36843a);
            this.f25813T = arguments.getBoolean("canRecord", true);
            this.f25814U = arguments.getBoolean(CommonHtmlEditorFragment.f25131l3, true);
            this.f25811R = arguments.getBoolean("isFromFloatView", false);
            this.f25819Z = (Group) arguments.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        Group group = this.f25819Z;
        if (group != null && group.getGroupAuth() != null && this.f25819Z.getGroupAuth().getAnonymousAddTopic() == 1) {
            this.f25816W.setVisibility(0);
        } else {
            this.f25816W.setVisibility(8);
        }
        Group group2 = this.f25819Z;
        if (group2 != null && group2.getDeptId() == 10000 && this.f25819Z.getGroupAuth().getAddMem() == 1) {
            this.f25820a0.setVisibility(0);
        } else {
            this.f25820a0.setVisibility(8);
        }
        if (this.f25814U) {
            if (this.f25813T) {
                this.f25824f.setClickable(true);
                m30097I9(C7662R.drawable.note_richtext_pic_voice);
            } else {
                this.f25824f.setClickable(false);
                m30097I9(C7662R.drawable.note_richtext_pic_voice_gray);
            }
            this.f25824f.setVisibility(0);
        } else {
            this.f25824f.setVisibility(8);
        }
        this.f25837s = new C9874d4(getActivity());
        EditorOperationFragment editorOperationFragment = new EditorOperationFragment();
        this.f25830l = editorOperationFragment;
        editorOperationFragment.setArguments(getArguments());
        this.f25831m = new NewEditorFontSelectFragment();
        this.f25832n = new EditorRecordVoiceFragment();
        m30118z9();
        getChildFragmentManager().beginTransaction().add(C7662R.id.fl_footer_panel, this.f25830l, f25786Y0).commitAllowingStateLoss();
        this.f25797D.setOnClickListener(this);
        this.f25829k.setVisibility(8);
        this.f25837s.m37963d(new C7927e());
        if (this.f25811R && C23913a.m97492h0() != null && TextUtils.equals(C23913a.m97494i0(), this.f25800G)) {
            this.f25812S = C23913a.m97504q0();
            C23913a.m97492h0().m97535T0(this);
            C23913a.m97492h0().m97523I0(this);
            this.f25838t = true;
            this.f25839u = false;
            InterfaceC7935m interfaceC7935m = this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo30010p1(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 40976) {
            m30107o9();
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
            m30114v9(z11);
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
        InterfaceC7936n interfaceC7936n;
        InterfaceC7935m interfaceC7935m;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f25797D) {
            m30089q9();
            m30113u9();
            int i11 = this.f25834p;
            if (i11 != 2) {
                m30099L9();
            } else if (i11 == 2 && (interfaceC7935m = this.f25799F) != null) {
                interfaceC7935m.mo29977X0();
            }
        } else if (view == this.f25798E) {
            InterfaceC7935m interfaceC7935m2 = this.f25799F;
            if (interfaceC7935m2 != null) {
                interfaceC7935m2.mo30016r1(C7662R.string.attach_take_pic, true);
            }
        } else if (view == this.f25824f) {
            m30089q9();
            if (this.f25834p != 4) {
                if (this.f25838t) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                m30107o9();
            }
        } else if (view == this.f25827i) {
            InterfaceC7935m interfaceC7935m3 = this.f25799F;
            if (interfaceC7935m3 != null) {
                interfaceC7935m3.mo29965M();
            }
        } else if (view == this.f25844z) {
            this.f25840v.setSelected(true);
            if (this.f25834p != 3) {
                m30106Y1();
            } else {
                InterfaceC7935m interfaceC7935m4 = this.f25799F;
                if (interfaceC7935m4 != null) {
                    interfaceC7935m4.mo29977X0();
                }
            }
        } else if (view == this.f25793A) {
            InterfaceC7935m interfaceC7935m5 = this.f25799F;
            if (interfaceC7935m5 != null) {
                interfaceC7935m5.mo29958H(this.f25841w.isSelected());
            }
        } else if (view == this.f25794B) {
            InterfaceC7935m interfaceC7935m6 = this.f25799F;
            if (interfaceC7935m6 != null) {
                interfaceC7935m6.mo29963L(this.f25842x.isSelected());
            }
        } else if (view == this.f25795C) {
            if (this.f25843y.isSelected()) {
                this.f25843y.setSelected(false);
            } else {
                this.f25843y.setSelected(true);
            }
            InterfaceC7935m interfaceC7935m7 = this.f25799F;
            if (interfaceC7935m7 != null) {
                interfaceC7935m7.mo29948A0(this.f25843y.isSelected());
            }
        } else if (view == this.f25804K) {
            InterfaceC7935m interfaceC7935m8 = this.f25799F;
            if (interfaceC7935m8 != null) {
                interfaceC7935m8.mo29975U1();
            }
        } else if (view == this.f25805L) {
            InterfaceC7935m interfaceC7935m9 = this.f25799F;
            if (interfaceC7935m9 != null) {
                interfaceC7935m9.mo29998k0();
            }
        } else if (view == this.f25820a0 && (interfaceC7936n = this.f25796C0) != null) {
            interfaceC7936n.mo30048a();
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
        if (this.f25810Q != C10883e.f36851e) {
            C23913a.m97466G0(this.f25812S);
        }
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEditingItemStatusChanged(C38134a c38134a) {
        if (c38134a.m157004a() == getContext()) {
            m30083S9(c38134a.m157005b());
            this.f25831m.m30080s9();
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.f25835q.m91288a();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.f25835q = new C22758b(getContext());
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: r9 */
    public void m30110r9() {
        if (C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97519C0();
        }
    }

    /* renamed from: t9 */
    public void m30112t9() {
        if (isAdded()) {
            this.f25829k.setVisibility(8);
            Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("TAG_FONTSELECT");
            if (fragmentFindFragmentByTag != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag2 = getChildFragmentManager().findFragmentByTag(f25786Y0);
            if (fragmentFindFragmentByTag2 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag2).commitAllowingStateLoss();
            }
            Fragment fragmentFindFragmentByTag3 = getChildFragmentManager().findFragmentByTag("TAG_RECORD_VOICE");
            if (fragmentFindFragmentByTag3 != null) {
                getChildFragmentManager().beginTransaction().hide(fragmentFindFragmentByTag3).commitAllowingStateLoss();
            }
            this.f25823e.setImageResource(C7662R.drawable.note_panel_open);
            m30089q9();
            this.f25834p = 0;
            InterfaceC7935m interfaceC7935m = this.f25799F;
            if (interfaceC7935m != null) {
                interfaceC7935m.mo29953D();
            }
            if (this.f25837s.isShowing()) {
                this.f25837s.dismiss();
            }
        }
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
    public void m30100M9() {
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
    public void m30108p9() {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.InterfaceC9915k3
    /* renamed from: f6 */
    public void mo29781f6(CharSequence charSequence, ChatMsgReply chatMsgReply, InterfaceC24110v interfaceC24110v) {
    }
}
