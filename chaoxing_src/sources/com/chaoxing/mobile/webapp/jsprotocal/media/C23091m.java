package com.chaoxing.mobile.webapp.jsprotocal.media;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.live.voicelive.C16725h;
import com.chaoxing.mobile.live.voicelive.C16729l;
import com.chaoxing.mobile.live.voicelive.ControlConfig;
import com.chaoxing.mobile.live.voicelive.VoiceActivity;
import com.chaoxing.mobile.live.voicelive.VoiceControl;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOICE_LIVE_CONTROL")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.media.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23091m extends AbstractC22898a {
    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) throws IllegalStateException {
        VoiceControl voiceControl;
        if (this.f84530a.isFinishing() || TextUtils.isEmpty(value) || (voiceControl = (VoiceControl) C41243d.m166798a().m107935r(value, VoiceControl.class)) == null) {
            return;
        }
        String liveId = voiceControl.getLiveId();
        ControlConfig controlConfig = voiceControl.getControlConfig();
        if (controlConfig == null) {
            return;
        }
        int audioLiveType = controlConfig.getAudioLiveType();
        if (audioLiveType == 2 && !C16725h.m64874e().m64877g(liveId)) {
            C6518a.m23605j(this.f84530a, C8207R.string.vl_not_same_live).m23623s();
            return;
        }
        if (audioLiveType == 1 && !C16729l.m64894i(this.f84530a).m64898m(liveId)) {
            C6518a.m23605j(this.f84530a, C8207R.string.vl_not_same_live).m23623s();
            return;
        }
        int controlCode = controlConfig.getControlCode();
        if (audioLiveType == 1) {
            if (C16729l.m64894i(this.f84530a).m64895j() == null || C16729l.m64894i(this.f84530a).m64896k() == null) {
                return;
            }
            Intent intent = new Intent(this.f84530a, (Class<?>) VoiceActivity.class);
            intent.putExtra("voiceParams", C16729l.m64894i(this.f84530a).m64896k());
            this.f84530a.startActivity(intent);
            return;
        }
        if (ControlConfig.CCEnum.PAUSE.ordinal() == controlCode) {
            C16725h.m64874e().m64879i();
            return;
        }
        if (ControlConfig.CCEnum.PLAY.ordinal() == controlCode) {
            C16725h.m64874e().m64882l();
            return;
        }
        if (ControlConfig.CCEnum.RELEASE.ordinal() == controlCode) {
            C16725h.m64874e().m64883m();
            C16725h.m64874e().m64881k();
        } else if (ControlConfig.CCEnum.MUTE.ordinal() == controlCode) {
            C16725h.m64874e().m64878h(true);
        } else if (ControlConfig.CCEnum.NOTE_MUTE.ordinal() == controlCode) {
            C16725h.m64874e().m64878h(false);
        }
    }

    public C23091m(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }
}
