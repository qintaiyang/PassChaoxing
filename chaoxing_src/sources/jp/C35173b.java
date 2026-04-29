package jp;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import com.chaoxing.android.crypto.Plaintext;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.listener.OnGetOaidListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.regex.Pattern;
import mm.C37784b;
import org.json.JSONObject;
import p011aa.C0117a;
import p1096xr.C41467h;
import p570f9.C32996b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_DEVICE_FLAG")
/* renamed from: jp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C35173b extends AbstractC22898a {

    /* renamed from: k */
    public String f132798k;

    /* renamed from: l */
    public Handler f132799l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: jp.b$a */
    public class a implements OnGetOaidListener {
        public a() {
        }

        @Override // com.umeng.commonsdk.listener.OnGetOaidListener
        public void onGetOaid(String s11) {
            C35173b.this.m139778J(s11);
        }
    }

    /* renamed from: I */
    public final byte[] m139777I() {
        return "QrCbNY@MuK1X8HGw".getBytes();
    }

    public C35173b(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f132798k = "DeviceInfoJsExecutor";
        this.f132799l = new Handler(Looper.getMainLooper());
    }

    /* renamed from: G */
    public static /* synthetic */ void m139775G(C35173b c35173b, String str) {
        c35173b.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("flagInfo", new C32996b(c35173b.m139777I()).mo134099a(new Plaintext(str)).getBytes_Base64(2));
            c35173b.m91916q(jSONObject.toString());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J */
    public final void m139778J(final String uniqueId) {
        if (C0117a.m582d(uniqueId) || Pattern.compile("^(0{16,64})$").matcher(uniqueId.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "")).find()) {
            uniqueId = C37784b.m155438d();
        }
        this.f132799l.post(new Runnable() { // from class: jp.a
            @Override // java.lang.Runnable
            public final void run() {
                C35173b.m139775G(this.f132796a, uniqueId);
            }
        });
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        String strM167843l = C41467h.m167839j().m167843l();
        if (C0117a.m582d(strM167843l)) {
            UMConfigure.getOaid(m91909j(), new a());
            return;
        }
        try {
            m139778J(strM167843l);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }
}
