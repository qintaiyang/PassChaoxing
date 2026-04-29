package p632hp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.fanzhou.p295ui.SpeechActivity;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86098B)
/* renamed from: hp.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33680h extends AbstractC22898a {

    /* renamed from: k */
    public static final int f128779k = 2;

    /* renamed from: G */
    public void m136219G() {
        m91910k().startActivityForResult(new Intent(m91909j(), (Class<?>) SpeechActivity.class), 2);
    }

    public C33680h(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 2 && resultCode == -1 && data != null) {
            m91916q(String.format("{\"message\" : \"%s\"}", data.getStringExtra("result")));
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m136219G();
    }
}
