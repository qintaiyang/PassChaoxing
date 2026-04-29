package com.chaoxing.mobile.webapp.jsprotocal.group;

import android.app.Activity;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Vibrator;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.p230ui.CreateNewGroupActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CREATE_GROUP")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.group.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23050b extends AbstractC22898a {

    /* renamed from: k */
    public SensorManager f85107k;

    /* renamed from: l */
    public Sensor f85108l;

    /* renamed from: m */
    public Vibrator f85109m;

    /* renamed from: n */
    public int f85110n;

    /* renamed from: G */
    private void m92509G() {
        Intent intent = new Intent(m91909j(), (Class<?>) CreateNewGroupActivity.class);
        intent.putExtra(JoinGroupWithDialogHelper.f46537m, "0");
        this.f84530a.startActivity(intent);
    }

    public C23050b(Activity activity, WebClient webClient) {
        super(activity, webClient);
    }

    /* renamed from: H */
    private void m92510H(String value) {
        m92509G();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92510H(value);
    }
}
