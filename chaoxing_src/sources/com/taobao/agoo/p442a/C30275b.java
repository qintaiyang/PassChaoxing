package com.taobao.agoo.p442a;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.base.AccsDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.C30257l;
import com.taobao.accs.utl.C30261p;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.agoo.ICallback;
import com.taobao.agoo.IRegister;
import com.taobao.agoo.TaobaoRegister;
import com.taobao.agoo.p442a.p443a.AbstractC30272b;
import com.taobao.agoo.p442a.p443a.C30271a;
import com.taobao.agoo.p442a.p443a.C30274d;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.Config;
import org.json.JSONException;
import org.json.JSONObject;
import p064cb.C3171b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.agoo.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30275b implements AccsDataListener {

    /* renamed from: b */
    public static C30270a f115223b;

    /* renamed from: a */
    public Map<String, ICallback> f115224a = new HashMap();

    /* renamed from: a */
    private void m122593a(JSONObject jSONObject, ICallback iCallback) throws JSONException {
        String strM122546a = C30261p.m122546a(jSONObject, C30271a.JSON_PUSH_USER_TOKEN, null);
        if (TextUtils.isEmpty(strM122546a)) {
            if (iCallback != null) {
                iCallback.onFailure("", "agoo server error-pushtoken null");
            }
        } else {
            Config.m158028c(GlobalClientInfo.getContext(), strM122546a);
            if (iCallback != null) {
                iCallback.onSuccess();
                f115223b.m122582c(iCallback.extra);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    @Override // com.taobao.accs.base.AccsDataListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(String str, String str2, int i11, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        boolean zEquals;
        try {
            if ("AgooDeviceCmd".equals(str)) {
                ICallback iCallback = this.f115224a.get(str2);
                if (i11 == 200) {
                    String str3 = new String(bArr, "utf-8");
                    ALog.m122468i("RequestListener", "RequestListener onResponse", "dataId", str2, C3171b.f3830i, iCallback, "json", str3);
                    JSONObject jSONObject = new JSONObject(str3);
                    String strM122546a = C30261p.m122546a(jSONObject, AbstractC30272b.JSON_ERRORCODE, null);
                    String strM122546a2 = C30261p.m122546a(jSONObject, "cmd", null);
                    if (!"success".equals(strM122546a)) {
                        if (iCallback != null) {
                            iCallback.onFailure(String.valueOf(strM122546a), "agoo server error");
                        }
                        if (!zEquals) {
                            return;
                        }
                    } else if ("register".equals(strM122546a2)) {
                        String strM122546a3 = C30261p.m122546a(jSONObject, "deviceId", null);
                        if (!TextUtils.isEmpty(strM122546a3)) {
                            TaobaoRegister.setIsRegisterSuccess(true);
                            C30257l.m122539a().m122544b();
                            Config.m158025b(GlobalClientInfo.getContext(), strM122546a3);
                            f115223b.m122580a(GlobalClientInfo.getContext().getPackageName());
                            if (iCallback instanceof IRegister) {
                                UtilityImpl.m122497c(Config.PREFERENCES, GlobalClientInfo.getContext());
                                ((IRegister) iCallback).onSuccess(strM122546a3);
                            }
                        } else if (iCallback != null) {
                            iCallback.onFailure("", "agoo server error deviceid null");
                        }
                        if (!"AgooDeviceCmd".equals(str)) {
                            return;
                        }
                    } else if (C30271a.JSON_CMD_SETALIAS.equals(strM122546a2)) {
                        m122593a(jSONObject, iCallback);
                        if (!"AgooDeviceCmd".equals(str)) {
                            return;
                        }
                    } else if (C30271a.JSON_CMD_REMOVEALIAS.equals(strM122546a2)) {
                        Config.m158028c(GlobalClientInfo.getContext(), null);
                        if (iCallback != null) {
                            iCallback.onSuccess();
                        }
                        f115223b.m122579a();
                        if (!"AgooDeviceCmd".equals(str)) {
                            return;
                        }
                    } else if ((C30274d.JSON_CMD_ENABLEPUSH.equals(strM122546a2) || C30274d.JSON_CMD_DISABLEPUSH.equals(strM122546a2)) && iCallback != null) {
                        iCallback.onSuccess();
                    }
                } else if (iCallback != null) {
                    iCallback.onFailure(String.valueOf(i11), "accs channel error");
                }
                if (!"AgooDeviceCmd".equals(str)) {
                }
            } else if (!"AgooDeviceCmd".equals(str)) {
            }
        } catch (Throwable th2) {
            try {
                ALog.m122466e("RequestListener", "onResponse", th2, new Object[0]);
                if ("AgooDeviceCmd".equals(str)) {
                    this.f115224a.remove(str2);
                }
            } finally {
                if ("AgooDeviceCmd".equals(str)) {
                    this.f115224a.remove(str2);
                }
            }
        }
    }

    public C30275b(Context context) {
        if (f115223b == null) {
            f115223b = new C30270a(context.getApplicationContext());
        }
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onConnected(TaoBaseService.ConnectInfo connectInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onDisconnected(TaoBaseService.ConnectInfo connectInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onAntiBrush(boolean z11, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onBind(String str, int i11, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onUnbind(String str, int i11, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i11, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
    }
}
