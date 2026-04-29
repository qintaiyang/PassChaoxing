package com.chaoxing.record.p264ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.libhtmleditor.C7662R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.ThirdCloudData;
import com.chaoxing.mobile.mirror.bean.MirrorConfig;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.record.view.VoicePlayProgressView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import dk.C32605c;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p578fh.C33065c;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordVoiceFragment extends BaseFragment implements View.OnClickListener, C23913a.s {

    /* renamed from: G */
    public static final int f90000G = 41009;

    /* renamed from: H */
    public static final int f90001H = 41010;

    /* renamed from: A */
    public String f90002A;

    /* renamed from: B */
    public String f90003B;

    /* renamed from: C */
    public MirrorConfig f90004C;

    /* renamed from: D */
    public InterfaceC23927k f90005D;

    /* renamed from: F */
    public int f90007F;

    /* renamed from: e */
    public TextView f90008e;

    /* renamed from: f */
    public TextView f90009f;

    /* renamed from: g */
    public VoicePlayProgressView f90010g;

    /* renamed from: h */
    public Button f90011h;

    /* renamed from: i */
    public Button f90012i;

    /* renamed from: j */
    public View f90013j;

    /* renamed from: k */
    public View f90014k;

    /* renamed from: l */
    public ImageView f90015l;

    /* renamed from: m */
    public ImageView f90016m;

    /* renamed from: n */
    public TextView f90017n;

    /* renamed from: o */
    public View f90018o;

    /* renamed from: p */
    public AnimationDrawable f90019p;

    /* renamed from: q */
    public AnimationDrawable f90020q;

    /* renamed from: r */
    public InterfaceC23926j f90021r;

    /* renamed from: s */
    public int f90022s;

    /* renamed from: w */
    public String f90026w;

    /* renamed from: x */
    public int f90027x;

    /* renamed from: y */
    public String f90028y;

    /* renamed from: z */
    public boolean f90029z;

    /* renamed from: t */
    public boolean f90023t = false;

    /* renamed from: u */
    public boolean f90024u = false;

    /* renamed from: v */
    public SimpleDateFormat f90025v = new SimpleDateFormat("H:mm:ss");

    /* renamed from: E */
    public boolean f90006E = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$a */
    public class ViewOnClickListenerC23917a implements View.OnClickListener {
        public ViewOnClickListenerC23917a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (RecordVoiceFragment.this.f90005D != null) {
                RecordVoiceFragment.this.f90005D.onClose();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$b */
    public class C23918b implements C23913a.q {
        public C23918b() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            RecordVoiceFragment.this.m97601n9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$c */
    public class C23919c implements C23913a.q {
        public C23919c() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            RecordVoiceFragment.this.m97601n9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$d */
    public class C23920d implements C23913a.r {
        public C23920d() {
        }

        @Override // com.chaoxing.record.manager.C23913a.r
        /* renamed from: a */
        public void mo37946a(File file) {
            RecordVoiceFragment.this.m97609z9(file);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$e */
    public class C23921e implements C23913a.q {
        public C23921e() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            RecordVoiceFragment.this.m97602o9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$f */
    public class C23922f implements C23913a.q {
        public C23922f() {
        }

        @Override // com.chaoxing.record.manager.C23913a.q
        /* renamed from: a */
        public void mo29810a(boolean z11) {
            RecordVoiceFragment.this.m97602o9(z11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$g */
    public class DialogInterfaceOnClickListenerC23923g implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC23923g() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            C23913a.m97464F0();
            if (RecordVoiceFragment.this.f90021r != null) {
                RecordVoiceFragment.this.f90021r.mo29777Y();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$h */
    public class C23924h implements InterfaceC10351d0 {
        public C23924h() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            long jM97553f0;
            ArrayList arrayList;
            if (C23913a.m97492h0() != null) {
                jM97553f0 = C23913a.m97492h0().m97553f0();
            } else {
                jM97553f0 = 0;
            }
            C23913a.m97464F0();
            if (!RecordVoiceFragment.this.isAdded()) {
                return;
            }
            if (result.getStatus() == 1 && (arrayList = (ArrayList) result.getData()) != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                ThirdCloudData thirdCloudData = (ThirdCloudData) arrayList.get(0);
                if (thirdCloudData.getDuration() <= 0) {
                    thirdCloudData.setDuration(jM97553f0);
                }
                bundle.putParcelable("resultData", thirdCloudData);
                Intent intent = new Intent();
                intent.putExtras(bundle);
                RecordVoiceFragment.this.getActivity().setResult(-1, intent);
            }
            RecordVoiceFragment.this.getActivity().finish();
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$i */
    public class C23925i implements C23913a.r {
        public C23925i() {
        }

        @Override // com.chaoxing.record.manager.C23913a.r
        /* renamed from: a */
        public void mo37946a(File file) {
            RecordVoiceFragment.this.m97609z9(file);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$j */
    public interface InterfaceC23926j {
        /* renamed from: A */
        void mo29745A();

        /* renamed from: B */
        void mo29747B();

        /* renamed from: C */
        void mo29749C();

        /* renamed from: G0 */
        void mo29756G0();

        /* renamed from: Q1 */
        void mo29772Q1(boolean z11);

        /* renamed from: S0 */
        void mo29775S0();

        /* renamed from: Y */
        void mo29777Y();

        /* renamed from: j1 */
        void mo29785j1();

        /* renamed from: v */
        void mo29800v();

        /* renamed from: w2 */
        void mo29803w2();

        /* renamed from: x */
        void mo29805x(Attachment attachment);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.record.ui.RecordVoiceFragment$k */
    public interface InterfaceC23927k {
        void onClose();
    }

    /* renamed from: n9 */
    public void m97601n9(boolean z11) {
        InterfaceC23926j interfaceC23926j;
        InterfaceC23926j interfaceC23926j2;
        if (z11) {
            C23913a.m97492h0().m97548b1(true);
            InterfaceC23926j interfaceC23926j3 = this.f90021r;
            if (interfaceC23926j3 != null) {
                interfaceC23926j3.mo29772Q1(false);
            }
            if (this.f90023t || this.f90027x == 1) {
                showFloatView(new C33065c(false));
                this.f90023t = false;
            }
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4 && this.f90024u && (interfaceC23926j2 = this.f90021r) != null) {
                interfaceC23926j2.mo29775S0();
            }
        } else if (C23913a.m97511v0()) {
            InterfaceC23926j interfaceC23926j4 = this.f90021r;
            if (interfaceC23926j4 != null) {
                interfaceC23926j4.mo29772Q1(false);
            }
            if (this.f90023t || this.f90027x == 1) {
                showFloatView(new C33065c(false));
                this.f90023t = false;
            }
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 4 && this.f90024u && (interfaceC23926j = this.f90021r) != null) {
                interfaceC23926j.mo29775S0();
            }
        } else {
            InterfaceC23926j interfaceC23926j5 = this.f90021r;
            if (interfaceC23926j5 != null) {
                interfaceC23926j5.mo29772Q1(true);
            }
        }
        if (this.f90027x == 1) {
            getActivity().finish();
        }
    }

    /* renamed from: o9 */
    public void m97602o9(boolean z11) {
        InterfaceC23926j interfaceC23926j;
        InterfaceC23926j interfaceC23926j2;
        if (z11) {
            C23913a.m97492h0().m97548b1(true);
            InterfaceC23926j interfaceC23926j3 = this.f90021r;
            if (interfaceC23926j3 != null) {
                interfaceC23926j3.mo29772Q1(false);
            }
            if (this.f90023t) {
                showFloatView(new C33065c(false));
                this.f90023t = false;
            }
            if (C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 4 || !this.f90024u || (interfaceC23926j2 = this.f90021r) == null) {
                return;
            }
            interfaceC23926j2.mo29775S0();
            return;
        }
        if (!C23913a.m97511v0()) {
            InterfaceC23926j interfaceC23926j4 = this.f90021r;
            if (interfaceC23926j4 != null) {
                interfaceC23926j4.mo29772Q1(true);
                return;
            }
            return;
        }
        InterfaceC23926j interfaceC23926j5 = this.f90021r;
        if (interfaceC23926j5 != null) {
            interfaceC23926j5.mo29772Q1(false);
        }
        if (this.f90023t) {
            showFloatView(new C33065c(false));
            this.f90023t = false;
        }
        if (C23913a.m97492h0() == null || C23913a.m97492h0().m97565n0() != 4 || !this.f90024u || (interfaceC23926j = this.f90021r) == null) {
            return;
        }
        interfaceC23926j.mo29775S0();
    }

    private void initView(View view) {
        this.f90008e = (TextView) C6783l.m24761k(view, C7662R.id.tvTag);
        this.f90010g = (VoicePlayProgressView) C6783l.m24761k(view, C7662R.id.vPlayProgressView);
        this.f90011h = (Button) C6783l.m24761k(view, C7662R.id.btnCancal);
        this.f90012i = (Button) C6783l.m24761k(view, C7662R.id.btnOk);
        this.f90013j = C6783l.m24761k(view, C7662R.id.llbottom);
        this.f90009f = (TextView) C6783l.m24761k(view, C7662R.id.tvTagRemind);
        this.f90014k = C6783l.m24761k(view, C7662R.id.lltime);
        this.f90017n = (TextView) C6783l.m24761k(view, C7662R.id.tvNotice);
        this.f90015l = (ImageView) C6783l.m24761k(view, C7662R.id.iv1);
        this.f90016m = (ImageView) C6783l.m24761k(view, C7662R.id.iv2);
        View viewM24761k = C6783l.m24761k(view, C7662R.id.rl_audio_close);
        this.f90018o = viewM24761k;
        viewM24761k.setOnClickListener(new ViewOnClickListenerC23917a());
        this.f90013j.setVisibility(8);
        this.f90014k.setVisibility(4);
        this.f90009f.setVisibility(0);
        this.f90010g.setShowProgress(false);
    }

    /* renamed from: t9 */
    private void m97594t9() {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C7662R.string.delete_recode_not_recover);
        customerDialog.m24862G(C25727R.string.cancel, null);
        customerDialog.m24867L(C25727R.string.delete, new DialogInterfaceOnClickListenerC23923g());
        customerDialog.show();
    }

    /* renamed from: w9 */
    private void m97595w9() {
        this.f90015l.setImageResource(C7662R.drawable.voice_recording_animation_left);
        this.f90016m.setImageResource(C7662R.drawable.voice_recording_animation_right);
        AnimationDrawable animationDrawable = (AnimationDrawable) this.f90015l.getDrawable();
        this.f90019p = animationDrawable;
        animationDrawable.start();
        AnimationDrawable animationDrawable2 = (AnimationDrawable) this.f90016m.getDrawable();
        this.f90020q = animationDrawable2;
        animationDrawable2.start();
    }

    /* renamed from: x9 */
    private void m97596x9() {
        AnimationDrawable animationDrawable = this.f90019p;
        if (animationDrawable != null) {
            animationDrawable.stop();
        }
        AnimationDrawable animationDrawable2 = this.f90020q;
        if (animationDrawable2 != null) {
            animationDrawable2.stop();
        }
        this.f90015l.setImageResource(C7662R.drawable.ic_record_voice_pause_left);
        this.f90016m.setImageResource(C7662R.drawable.ic_record_voice_pause_right);
    }

    /* renamed from: B9 */
    public final void m97599B9(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C40307a.m163711e().mo63257f(list, new C23924h());
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: C */
    public void mo29749C() {
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29749C();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: I0 */
    public void mo29759I0() {
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29745A();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: J1 */
    public void mo29761J1() {
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29756G0();
        }
    }

    /* renamed from: m9 */
    public String m97600m9() {
        return this.f90026w;
    }

    /* renamed from: p9 */
    public void m97603p9(InterfaceC23926j interfaceC23926j) {
        this.f90021r = interfaceC23926j;
    }

    /* renamed from: q9 */
    public void m97604q9(boolean z11) {
        this.f90024u = z11;
    }

    /* renamed from: r9 */
    public void m97605r9(String str) {
        this.f90026w = str;
    }

    /* renamed from: s9 */
    public void m97606s9(InterfaceC23927k interfaceC23927k) {
        this.f90005D = interfaceC23927k;
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: v */
    public void mo29800v() {
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29800v();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: x */
    public void mo29805x(Attachment attachment) {
        C23913a.m97466G0(this.f90028y);
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29805x(attachment);
        }
    }

    /* renamed from: z9 */
    public final void m97609z9(File file) {
        if (file != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(file.getAbsolutePath());
            m97599B9(arrayList);
        }
    }

    /* renamed from: y9 */
    private String m97597y9(long j11) {
        if (j11 >= 3600000) {
            this.f90025v.applyPattern("H:mm:ss");
            return this.f90025v.format(Long.valueOf(j11));
        }
        this.f90025v.applyPattern("mm:ss");
        return this.f90025v.format(Long.valueOf(j11));
    }

    /* renamed from: A9 */
    public void m97598A9() {
        int iM97565n0;
        String strM97597y9;
        if (isAdded()) {
            if (C23913a.m97492h0() != null) {
                iM97565n0 = C23913a.m97492h0().m97565n0();
            } else {
                iM97565n0 = 0;
            }
            this.f90013j.setVisibility(8);
            this.f90017n.setVisibility(8);
            this.f90008e.setTextSize(22.0f);
            if (C23913a.m97492h0() == null) {
                strM97597y9 = m97597y9(0L);
            } else {
                strM97597y9 = m97597y9(C23913a.m97492h0().m97553f0());
            }
            this.f90008e.setText(strM97597y9);
            if (iM97565n0 == 0) {
                this.f90010g.setImageResource(C7662R.drawable.icon_record_voice_pause);
                this.f90014k.setVisibility(4);
                m97596x9();
                this.f90009f.setVisibility(0);
                this.f90009f.setText(getString(C7662R.string.record_click_record));
                return;
            }
            if (iM97565n0 == 1) {
                this.f90010g.setImageResource(C7662R.drawable.icon_record_voice_recording);
                m97595w9();
                this.f90014k.setVisibility(0);
                this.f90009f.setText(getString(C7662R.string.record_click_record_pause));
                this.f90009f.setVisibility(0);
                return;
            }
            if (iM97565n0 == 2) {
                this.f90013j.setVisibility(0);
                this.f90010g.setImageResource(C7662R.drawable.icon_voice_play_start);
                m97596x9();
                this.f90014k.setVisibility(0);
                this.f90009f.setVisibility(8);
                return;
            }
            if (iM97565n0 == 3) {
                this.f90010g.setImageResource(C7662R.drawable.icon_record_voice_stop);
                m97595w9();
                this.f90014k.setVisibility(0);
                this.f90009f.setVisibility(8);
                return;
            }
            if (iM97565n0 == 4) {
                this.f90008e.setTextSize(14.0f);
                this.f90013j.setVisibility(0);
                this.f90010g.setImageResource(C7662R.drawable.icon_record_voice_pause);
                m97596x9();
                this.f90017n.setVisibility(0);
                this.f90014k.setVisibility(0);
                this.f90009f.setVisibility(0);
                this.f90009f.setText(getString(C7662R.string.record_click_continue));
            }
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: B */
    public void mo29747B() {
        if (!isAdded()) {
            return;
        }
        InterfaceC23926j interfaceC23926j = this.f90021r;
        if (interfaceC23926j != null) {
            interfaceC23926j.mo29747B();
        }
        m97598A9();
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z */
    public void mo29779Z() {
        m97598A9();
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: Z0 */
    public void mo29780Z0() {
        m97598A9();
        this.f90010g.setShowProgress(false);
        this.f90010g.setMaxLength(1L);
        this.f90010g.setCurLength(0L);
    }

    @Subscribe
    public void directUpload(C32605c c32605c) {
        if (C23913a.m97492h0() == null) {
            return;
        }
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        C23913a.m97492h0().m97522H0();
        if (iM97565n0 == 1) {
            C23913a.m97492h0().m97520D0();
        }
        if (this.f90022s == 1) {
            File fileM97563l0 = C23913a.m97492h0().m97563l0();
            if (fileM97563l0 == null) {
                C23913a.m97492h0().m97552e1(true, new C23925i());
                return;
            } else {
                m97609z9(fileM97563l0);
                return;
            }
        }
        if (c32605c.m132551a()) {
            C23913a.m97492h0().m97557h1();
        } else {
            C23913a.m97492h0().m97558i1();
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: i1 */
    public void mo29783i1() {
        long jM97553f0;
        m97598A9();
        this.f90010g.setShowProgress(true);
        if (C23913a.m97492h0() != null) {
            jM97553f0 = C23913a.m97492h0().m97553f0() / 1000;
        } else {
            jM97553f0 = 1;
        }
        this.f90010g.setMaxLength(jM97553f0);
        this.f90010g.setCurLength(0L);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle bundle) {
        super.onActivityCreated(bundle);
        Bundle arguments = getArguments();
        int i11 = 0;
        if (arguments != null) {
            this.f90022s = arguments.getInt("from");
            this.f90006E = arguments.getBoolean("isShowClear", false);
            this.f90023t = arguments.getBoolean("imedite", false);
            this.f90027x = arguments.getInt("audioType");
            this.f90007F = arguments.getInt("recordFileType", 0);
            this.f90028y = arguments.getString("record_uuid");
            this.f90029z = arguments.getBoolean("needSyncUpload");
            this.f90002A = arguments.getString("uploadConfig");
            this.f90003B = arguments.getString("uploadParams");
            this.f90004C = (MirrorConfig) arguments.getParcelable("mirrorConfig");
        }
        if (C26117w.m106867s(this.f90028y)) {
            this.f90028y = UUID.randomUUID().toString();
        }
        View view = this.f90018o;
        if (!this.f90006E) {
            i11 = 8;
        }
        view.setVisibility(i11);
        this.f90025v.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        EventBus.getDefault().register(this);
        this.f90010g.setOnClickListener(this);
        this.f90011h.setOnClickListener(this);
        this.f90012i.setOnClickListener(this);
        if (!C23913a.m97508t0(getActivity(), this.f90028y)) {
            if (this.f90023t || this.f90027x == 1) {
                m97608v9();
            }
            if (this.f90027x == 1) {
                return;
            }
            m97598A9();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        boolean z11 = false;
        if (i11 == 41009 && Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(getActivity())) {
                z11 = true;
            } else {
                if (!C23913a.m97511v0()) {
                    C23913a.m97464F0();
                }
                C6518a.m23606k(getActivity(), getString(C7662R.string.alert_window_permission_denied)).m23623s();
            }
            m97601n9(z11);
            return;
        }
        if (i11 == 41010 && Build.VERSION.SDK_INT >= 23) {
            if (Settings.canDrawOverlays(getActivity())) {
                z11 = true;
            } else {
                if (!C23913a.m97511v0()) {
                    C23913a.m97464F0();
                }
                C6518a.m23606k(getActivity(), getString(C7662R.string.alert_window_permission_denied)).m23623s();
            }
            m97602o9(z11);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (C23913a.m97508t0(getActivity(), this.f90028y)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (C23913a.m97492h0() != null && C23913a.m97492h0().m97571z0()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        if (view == this.f90012i) {
            if (C23913a.m97492h0() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            int iM97565n0 = C23913a.m97492h0().m97565n0();
            if (iM97565n0 == 1) {
                C23913a.m97492h0().m97520D0();
            }
            if (iM97565n0 == 0) {
                InterfaceC23926j interfaceC23926j = this.f90021r;
                if (interfaceC23926j != null) {
                    interfaceC23926j.mo29785j1();
                }
            } else if (iM97565n0 == 2 || iM97565n0 == 4) {
                if (this.f90022s == 1) {
                    File fileM97563l0 = C23913a.m97492h0().m97563l0();
                    if (fileM97563l0 == null) {
                        C23913a.m97492h0().m97552e1(true, new C23920d());
                    } else {
                        m97609z9(fileM97563l0);
                    }
                } else {
                    C23913a.m97492h0().m97557h1();
                }
            }
        } else if (view == this.f90011h) {
            if (C23913a.m97492h0() == null) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            } else {
                if (C23913a.m97492h0().m97565n0() == 1) {
                    C23913a.m97492h0().m97520D0();
                }
                m97594t9();
            }
        } else if (view == this.f90010g) {
            m97607u9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(C7662R.layout.fragment_record_voice, (ViewGroup) null);
        initView(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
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

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: s0 */
    public void mo29794s0(long j11) {
        this.f90008e.setText(m97597y9(j11));
        if (this.f90010g.m97638a()) {
            this.f90010g.setCurLength(j11 / 1000);
        }
    }

    @Subscribe
    public void showFloatView(C33065c c33065c) {
        if (c33065c.m134336a() && C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97522H0();
        } else if (!C23913a.m97516y0() && C23913a.m97492h0() != null) {
            C23913a.m97492h0().m97539X();
        }
    }

    /* renamed from: u9 */
    public void m97607u9() {
        if (!C23913a.m97508t0(getActivity(), this.f90028y)) {
            if (C23913a.m97492h0() == null) {
                C23913a.m97492h0();
                C23913a.m97480W(getActivity(), C23913a.f89923a0, this.f90007F);
                C23913a.m97492h0().m97527N0(this.f90024u);
                C23913a.m97492h0().m97524J0(this.f90027x);
                C23913a.m97492h0().m97533S0(this.f90026w);
                C23913a.m97481W0(this.f90028y);
            }
            C23913a.m97492h0().m97530Q0(this.f90029z);
            C23913a.m97492h0().m97537U0(this.f90002A);
            C23913a.m97492h0().m97538V0(this.f90003B);
            C23913a.m97492h0().m97529P0(this.f90004C);
            C23913a.m97492h0().m97535T0(this);
            int iM97565n0 = C23913a.m97492h0().m97565n0();
            if (iM97565n0 == 0) {
                C23913a.m97492h0().m97570x0(this, true, 41010, new C23921e());
            } else if (iM97565n0 == 1) {
                C23913a.m97492h0().m97520D0();
            } else if (iM97565n0 == 4) {
                C23913a.m97492h0().m97570x0(this, true, 41010, new C23922f());
            }
        }
    }

    /* renamed from: v9 */
    public void m97608v9() {
        if (C23913a.m97492h0() == null) {
            C23913a.m97492h0();
            C23913a.m97480W(getActivity(), C23913a.f89923a0, this.f90007F);
            C23913a.m97492h0().m97527N0(this.f90024u);
            C23913a.m97492h0().m97524J0(this.f90027x);
            C23913a.m97492h0().m97533S0(this.f90026w);
            C23913a.m97481W0(this.f90028y);
        }
        C23913a.m97492h0().m97530Q0(this.f90029z);
        C23913a.m97492h0().m97537U0(this.f90002A);
        C23913a.m97492h0().m97538V0(this.f90003B);
        C23913a.m97492h0().m97529P0(this.f90004C);
        C23913a.m97492h0().m97535T0(this);
        int iM97565n0 = C23913a.m97492h0().m97565n0();
        if (iM97565n0 == 0) {
            C23913a.m97492h0().m97570x0(this, true, f90000G, new C23918b());
            return;
        }
        if (iM97565n0 == 1) {
            C23913a.m97492h0().m97520D0();
            if (this.f90027x == 1) {
                getActivity().finish();
                return;
            }
            return;
        }
        if (iM97565n0 == 4) {
            C23913a.m97492h0().m97570x0(this, true, f90000G, new C23919c());
        }
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: g1 */
    public void mo29782g1() {
    }

    @Override // com.chaoxing.record.manager.C23913a.s
    /* renamed from: n0 */
    public void mo29788n0() {
    }
}
