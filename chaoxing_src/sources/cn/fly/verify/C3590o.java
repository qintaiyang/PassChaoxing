package cn.fly.verify;

import android.os.SystemClock;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3623l;
import com.taobao.accs.common.Constants;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: cn.fly.verify.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3590o {

    /* renamed from: a */
    private static C3590o f6704a;

    /* renamed from: b */
    private final NetCommunicator f6705b = new NetCommunicator(1024, "d008219b14c84872559aaf9e69d1348175289c186912da64b2393bab376bb0d6b471220cb29cbc9875b148b593eb9d7c4c359549a1aff22f6de9d18d22f0b6cb", "1f228b2b8fbb7317674db20bab1d4b0f0ddb3e1f3a93177f1821c026ffd7c6b782be720a308ab69bf6c631c3c0c4d68bf9d92ddaaf712a032d591ba1c296df13332a23e37b281e5fd9b93ab016dd3efc5de45e264ed692ac63ac40013f507cd272b7aeeb85be9fe2f31f11b8c55d904b5331932c70c7cf3f2b05cb802f6b89a7");

    /* renamed from: a */
    public static C3590o m8930a() {
        if (f6704a == null) {
            synchronized (C3590o.class) {
                try {
                    if (f6704a == null) {
                        f6704a = new C3590o();
                    }
                } finally {
                }
            }
        }
        return f6704a;
    }

    /* renamed from: a */
    public HashMap<String, Object> m8931a(String str, String str2, C3596u c3596u) throws VerifyException {
        HashMap<String, Object> mapFromJson;
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("appkey", FlySDK.getAppkey());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            String strHttpGetNew = new NetworkHelper().httpGetNew(str, null, map, networkTimeOut);
            if (c3596u != null) {
                c3596u.m9009a((String) null, (String) null, "cdn_request");
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean z11 = false;
            JSONObject jSONObject = new JSONObject(Data.AES128Decode(str2, Base64.decode(strHttpGetNew, 0)));
            boolean z12 = true;
            try {
                mapFromJson = HashonHelper.fromJson(jSONObject.optString(Constants.SEND_TYPE_RES));
            } catch (Throwable unused) {
                mapFromJson = null;
                z11 = true;
            }
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString("error");
            if (c3596u != null) {
                c3596u.m9010a((String) null, (String) null, "config_decode", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
            if (iOptInt == 200 && !z11) {
                z12 = z11;
            }
            if (z12) {
                throw new VerifyException(EnumC3588m.C_INIT_SERVER_ERROR.m8920a(), strOptString);
            }
            if (mapFromJson != null) {
                return mapFromJson;
            }
            throw new VerifyException(EnumC3588m.C_INIT_SERVER_ERROR.m8920a(), strOptString);
        } catch (Throwable th2) {
            if (th2 instanceof VerifyException) {
                throw th2;
            }
            throw new VerifyException(EnumC3588m.C_INIT_UNEXPECTED_ERROR.m8920a(), C3623l.m9082a(th2));
        }
    }

    private C3590o() {
    }

    /* renamed from: a */
    public HashMap<String, Object> m8932a(HashMap<String, Object> map, String str) throws VerifyException {
        try {
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("appkey", FlySDK.getAppkey());
            return (HashMap) this.f6705b.requestSynchronized(map2, map, str, false);
        } catch (Throwable th2) {
            throw new VerifyException(EnumC3588m.C_INIT_UNEXPECTED_ERROR.m8920a(), C3623l.m9082a(th2));
        }
    }
}
