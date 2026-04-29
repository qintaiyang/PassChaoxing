package p632hp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.chat.p217ui.VoiceInputActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.record.manager.C23913a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_VOICE_INPUT")
/* renamed from: hp.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33681i extends AbstractC22898a {

    /* renamed from: k */
    public static final int f128780k = 100;

    /* renamed from: G */
    public void m136220G() {
        if (C23913a.m97508t0(this.f84530a, null)) {
            return;
        }
        this.f84531b.startActivityForResult(new Intent(this.f84530a, (Class<?>) VoiceInputActivity.class), 100);
    }

    public C33681i(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 100 && resultCode == -1 && data != null) {
            m91916q(data.getStringExtra("result"));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m136220G();
    }
}
