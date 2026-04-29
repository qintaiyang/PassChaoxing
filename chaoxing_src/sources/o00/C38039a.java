package o00;

import android.content.Context;
import android.text.TextUtils;
import com.rkcloud.conferenceengine.common.lps.constants.ConnectState;
import java.util.concurrent.atomic.AtomicBoolean;
import l00.InterfaceC37290b;
import q00.InterfaceC39158a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C38039a {

    /* renamed from: a */
    public final InterfaceC37290b f140500a;

    /* renamed from: b */
    public final C38041c f140501b;

    /* renamed from: c */
    public final AtomicBoolean f140502c = new AtomicBoolean(false);

    /* renamed from: d */
    public final Object f140503d = new Object();

    /* renamed from: a */
    public void m156705a() {
        synchronized (this.f140503d) {
            try {
                if (this.f140502c.get()) {
                    return;
                }
                this.f140500a.mo153259d("LPS", "init--begin");
                this.f140502c.set(true);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: b */
    public boolean m156706b(String str, String str2, String str3, String str4) {
        this.f140500a.mo153259d("LPS", "startLPS--begin");
        if (ConnectState.CONNECTED == this.f140501b.m156719k()) {
            this.f140500a.mo153259d("LPS", "startLPS--current status has been connected, so return.");
            return false;
        }
        try {
            this.f140500a.mo153259d("LPS", String.format("startLPS--clientId=%s, url=%s, topic=%s", str, str2, str4));
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str4)) {
                this.f140501b.m156713e(str2, str, str3, str4);
                this.f140500a.mo153259d("LPS", "startLPS--end");
                return true;
            }
            this.f140500a.mo153258c("LPS", "startLPS--some info are empty, can't execute connect function, so return.");
            return false;
        } catch (Exception e11) {
            this.f140500a.mo153258c("LPS", "startLPS--connect exception, info=" + e11.getMessage());
            e11.getStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public final void m156707c() {
        this.f140500a.mo153259d("LPS", "stopLPS--begin");
        this.f140501b.m156717i();
        this.f140500a.mo153259d("LPS", "stopLPS--end");
    }

    /* renamed from: d */
    public void m156708d() {
        synchronized (this.f140503d) {
            try {
                if (this.f140502c.get()) {
                    this.f140500a.mo153259d("LPS", "unInit--begin");
                    m156707c();
                    this.f140500a.mo153259d("LPS", "unInit--end");
                    this.f140502c.set(false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public C38039a(Context context, InterfaceC37290b interfaceC37290b, InterfaceC39158a interfaceC39158a) {
        this.f140500a = interfaceC37290b;
        this.f140501b = new C38041c(context, interfaceC37290b, interfaceC39158a);
    }
}
