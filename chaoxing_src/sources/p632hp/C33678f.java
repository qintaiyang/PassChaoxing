package p632hp;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.robot.RobotActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_OPEN_AIASSISTANT")
/* renamed from: hp.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33678f extends AbstractC22898a {

    /* renamed from: k */
    public Activity f128774k;

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        this.f128774k.startActivity(new Intent(this.f128774k, (Class<?>) RobotActivity.class));
    }

    public C33678f(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f128774k = activity;
    }
}
