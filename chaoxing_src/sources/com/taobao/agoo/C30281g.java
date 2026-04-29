package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.InterfaceC30178b;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30257l;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.p442a.C30275b;
import com.taobao.agoo.p442a.p443a.C30273c;
import java.util.Map;
import org.android.agoo.common.Config;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30281g implements IAgooAppReceiver {

    /* renamed from: a */
    final /* synthetic */ Context f115225a;

    /* renamed from: b */
    final /* synthetic */ Context f115226b;

    /* renamed from: c */
    final /* synthetic */ IRegister f115227c;

    /* renamed from: d */
    final /* synthetic */ String f115228d;

    /* renamed from: e */
    final /* synthetic */ String f115229e;

    /* renamed from: f */
    final /* synthetic */ InterfaceC30178b f115230f;

    @Override // com.taobao.accs.IAppReceiver
    public Map<String, String> getAllServices() {
        return null;
    }

    @Override // com.taobao.accs.IAppReceiver
    public String getService(String str) {
        return null;
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onBindApp(int i11) {
    }

    public C30281g(Context context, Context context2, IRegister iRegister, String str, String str2, InterfaceC30178b interfaceC30178b) {
        this.f115225a = context;
        this.f115226b = context2;
        this.f115227c = iRegister;
        this.f115228d = str;
        this.f115229e = str2;
        this.f115230f = interfaceC30178b;
    }

    @Override // com.taobao.accs.IAgooAppReceiver
    public String getAppkey() {
        return this.f115228d;
    }

    @Override // com.taobao.accs.IAppReceiverV1
    public void onBindApp(int i11, String str) {
        try {
            ALog.m122468i("TaobaoRegister", "onBindApp", Constants.KEY_ERROR_CODE, Integer.valueOf(i11));
            if (i11 != 200) {
                IRegister iRegister = this.f115227c;
                if (iRegister != null) {
                    iRegister.onFailure(String.valueOf(i11), "accs bindapp error!");
                    return;
                }
                return;
            }
            if (TaobaoRegister.mRequestListener == null) {
                C30275b unused = TaobaoRegister.mRequestListener = new C30275b(this.f115225a);
            }
            GlobalClientInfo.getInstance(this.f115226b).registerListener("AgooDeviceCmd", TaobaoRegister.mRequestListener);
            if (!Config.m158023a() && C30275b.f115223b.m122581b(this.f115225a.getPackageName()) && !UtilityImpl.m122496b(Constants.SP_CHANNEL_FILE_NAME, this.f115226b)) {
                String strM158032g = Config.m158032g(this.f115225a);
                if (!TextUtils.isEmpty(strM158032g)) {
                    boolean unused2 = TaobaoRegister.isRegisterSuccess = true;
                    C30257l.m122539a().m122544b();
                    ALog.m122468i("TaobaoRegister", "agoo already Registered return ", new Object[0]);
                    IRegister iRegister2 = this.f115227c;
                    if (iRegister2 != null) {
                        iRegister2.onSuccess(strM158032g);
                        return;
                    }
                    return;
                }
            }
            byte[] bArrM122589a = C30273c.m122589a(this.f115225a, this.f115228d, this.f115229e);
            if (bArrM122589a == null) {
                IRegister iRegister3 = this.f115227c;
                if (iRegister3 != null) {
                    iRegister3.onFailure("503.1", "req data null");
                    return;
                }
                return;
            }
            String strMo122221b = this.f115230f.mo122221b(this.f115225a, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", bArrM122589a, null));
            if (!TextUtils.isEmpty(strMo122221b)) {
                if (this.f115227c != null) {
                    TaobaoRegister.mRequestListener.f115224a.put(strMo122221b, this.f115227c);
                }
            } else {
                IRegister iRegister4 = this.f115227c;
                if (iRegister4 != null) {
                    iRegister4.onFailure("503.1", "accs channel disabled!");
                }
            }
        } catch (Throwable th2) {
            ALog.m122466e("TaobaoRegister", "register onBindApp", th2, new Object[0]);
        }
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onUnbindApp(int i11) {
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onUnbindUser(int i11) {
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onBindUser(String str, int i11) {
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onSendData(String str, int i11) {
    }

    @Override // com.taobao.accs.IAppReceiver
    public void onData(String str, String str2, byte[] bArr) {
    }
}
