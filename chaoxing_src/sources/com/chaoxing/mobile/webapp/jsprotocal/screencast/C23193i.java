package com.chaoxing.mobile.webapp.jsprotocal.screencast;

import android.app.Activity;
import android.os.PowerManager;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import ie.C33968n;
import ie.InterfaceC33958d;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SCREEN_LOCK")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23193i extends AbstractC22898a {

    /* renamed from: k */
    public int f85595k;

    /* renamed from: l */
    public PowerManager.WakeLock f85596l;

    /* renamed from: m */
    public String f85597m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.screencast.i$a */
    public class a implements InterfaceC33958d {
        public a() {
        }

        @Override // ie.InterfaceC33958d
        public void run() throws Throwable {
            if (C23193i.this.f85596l.isHeld()) {
                C23193i.this.f85596l.release();
            }
        }
    }

    /* renamed from: H */
    private void m93001H(String value) {
        try {
            this.f85595k = new JSONObject(value).optInt("forbiddenFlag", 0);
            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) this.f84530a.getSystemService("power")).newWakeLock(536870922, "chaoxing:" + this.f85597m);
            this.f85596l = wakeLockNewWakeLock;
            if (this.f85595k != 1 || wakeLockNewWakeLock == null) {
                return;
            }
            wakeLockNewWakeLock.acquire();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: o */
    public void mo91914o() {
        if (this.f85596l != null) {
            C33968n.m137221b(new a());
        }
        super.mo91914o();
    }

    public C23193i(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f85595k = 0;
        this.f85597m = "ScreenLockJsExecutor";
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m93001H(value);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a
    /* renamed from: p */
    public void mo91915p() {
        PowerManager.WakeLock wakeLock;
        super.mo91915p();
        if (this.f85595k == 1 && (wakeLock = this.f85596l) != null) {
            wakeLock.acquire();
        }
    }
}
