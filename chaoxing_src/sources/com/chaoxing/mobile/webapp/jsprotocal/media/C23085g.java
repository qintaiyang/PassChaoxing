package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.C12267f;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.voicelive.C16725h;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.live.voicelive.InterfaceC16718a;
import com.chaoxing.mobile.live.voicelive.VoiceParams;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import ga.C33328b;
import ng.C37952a;
import p1063wv.C41243d;
import p20.C38876c;
import p774n2.C37850f;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CONTROL_VOICE_LIVE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23085g extends AbstractC22898a {

    /* renamed from: n */
    public static final int f85202n = 16535;

    /* renamed from: k */
    public Activity f85203k;

    /* renamed from: l */
    public String f85204l;

    /* renamed from: m */
    public C38876c f85205m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.g$a */
    public class a implements InterfaceC16718a {
        public a() {
        }

        @Override // com.chaoxing.mobile.live.voicelive.InterfaceC16718a
        /* renamed from: a */
        public void mo64847a(int status) {
            if (C23085g.this.f84533d != null) {
                C23085g.this.f84533d.m106555y(C23085g.this.f84532c, "{\"pushStatus\":" + status + C37850f.f139769d);
            }
        }
    }

    /* renamed from: L */
    public final void m92594L() {
        C16729l.m64894i(this.f85203k).m64901p(new a());
    }

    /* renamed from: M */
    public final void m92595M(VoiceParams params) {
        if (this.f85204l.equals(params.getPlayUrl())) {
            return;
        }
        this.f85204l = params.getPlayUrl();
        C16725h.m64874e().m64876f(this.f85203k, params.getLiveId());
        C16725h.m64874e().m64880j(this.f85204l);
    }

    /* renamed from: N */
    public final void m92596N(final VoiceParams params) throws InterruptedException {
        if ("0".equals(params.getStatus())) {
            C16729l.m64894i(this.f85203k).m64905t();
            return;
        }
        C16729l.m64894i(this.f85203k).m64900o(params.getLiveId());
        if (C33328b.m135101a(this.f85203k)) {
            this.f85205m.m158743q("android.permission.RECORD_AUDIO").subscribe(new InterfaceC39432g() { // from class: com.chaoxing.mobile.webapp.jsprotocal.media.e
                @Override // r40.InterfaceC39432g
                public final void accept(Object obj) throws InterruptedException {
                    C23085g.m92590H(this.f85199a, params, (Boolean) obj);
                }
            });
            return;
        }
        C16729l.m64894i(this.f85203k).m64904s(params);
        C16729l.m64894i(this.f85203k).m64899n();
        new AlertDialog.Builder(this.f85203k).setTitle(C8207R.string.alert_title_float_window_permission).setMessage(C8207R.string.alert_message_float_window_permission).setPositiveButton(C8207R.string.alert_ok_float_window_permission, new DialogInterface.OnClickListener() { // from class: com.chaoxing.mobile.webapp.jsprotocal.media.f
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                C23085g c23085g = this.f85201a;
                c23085g.f85203k.startActivity(C33328b.m135102b(c23085g.f85203k));
            }
        }).setNegativeButton(C8207R.string.alert_cancel_float_window_permission, (DialogInterface.OnClickListener) null).setCancelable(false).show();
    }

    public C23085g(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85204l = "";
        this.f85203k = activity;
        this.f85205m = new C38876c((FragmentActivity) this.f85203k);
        this.f84532c = "CLIENT_CONTROL_VOICE_LIVE";
    }

    /* renamed from: H */
    public static /* synthetic */ void m92590H(C23085g c23085g, VoiceParams voiceParams, Boolean bool) throws InterruptedException {
        c23085g.getClass();
        if (bool.booleanValue()) {
            if ("1".equals(voiceParams.getStatus())) {
                C12267f.m47335l().m47341D(voiceParams.getFunConfigs().getIclassuid());
                if (voiceParams.getFunConfigs() != null && voiceParams.getFunConfigs().getFunTag() == 1) {
                    C12267f.m47335l().m47340C(c23085g.f85203k, C12267f.m47336o(voiceParams.getFunConfig()));
                }
                C6518a.m23605j(c23085g.f85203k, C8207R.string.vl_start_voice_live).m23623s();
                C16729l.m64894i(c23085g.f85203k).m64903r(voiceParams);
                c23085g.m92594L();
                return;
            }
            return;
        }
        C16729l.m64894i(c23085g.f85203k).m64904s(voiceParams);
        C16729l.m64894i(c23085g.f85203k).m64899n();
        C6518a.m23605j(c23085g.f85203k, C8207R.string.public_permission_record_audio).m23623s();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        C16729l.m64894i(this.f85203k).m64899n();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws InterruptedException {
        if (!C26117w.m106865q(value) && !this.f85203k.isFinishing()) {
            if (C16621d3.m64609c()) {
                C6518a.m23605j(this.f85203k, C8207R.string.vl_is_living).m23623s();
                return;
            }
            if (C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                C6518a.m23605j(this.f85203k, C8207R.string.vl_is_recording).m23623s();
                return;
            }
            VoiceParams voiceParams = (VoiceParams) C41243d.m166798a().m107935r(value, VoiceParams.class);
            if (voiceParams != null) {
                C37952a.m156319a().m156325g(this.f85203k, "");
                if (1 == voiceParams.getAudioLiveType()) {
                    m92596N(voiceParams);
                } else if (2 == voiceParams.getAudioLiveType()) {
                    m92595M(voiceParams);
                }
            }
        }
    }
}
