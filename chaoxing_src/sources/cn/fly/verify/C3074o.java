package cn.fly.verify;

import android.os.SystemClock;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3107l;
import java.util.HashMap;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: cn.fly.verify.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3074o {

    /* renamed from: a */
    private static C3074o f4997a;

    /* renamed from: b */
    private final NetCommunicator f4998b = new NetCommunicator(1024, "d008219b14c84872559aaf9e69d1348175289c186912da64b2393bab376bb0d6b471220cb29cbc9875b148b593eb9d7c4c359549a1aff22f6de9d18d22f0b6cb", "1f228b2b8fbb7317674db20bab1d4b0f0ddb3e1f3a93177f1821c026ffd7c6b782be720a308ab69bf6c631c3c0c4d68bf9d92ddaaf712a032d591ba1c296df13332a23e37b281e5fd9b93ab016dd3efc5de45e264ed692ac63ac40013f507cd272b7aeeb85be9fe2f31f11b8c55d904b5331932c70c7cf3f2b05cb802f6b89a7");

    /* renamed from: a */
    public static C3074o m5639a() {
        if (f4997a == null) {
            synchronized (C3074o.class) {
                try {
                    if (f4997a == null) {
                        f4997a = new C3074o();
                    }
                } finally {
                }
            }
        }
        return f4997a;
    }

    /* renamed from: a */
    public HashMap<String, Object> m5640a(String str, String str2, C3080u c3080u) throws VerifyException {
        HashMap<String, Object> mapFromJson;
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("appkey", FlySDK.getAppkey());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.connectionTimeout = 3000;
            networkTimeOut.readTimout = 5000;
            String strHttpGetNew = new NetworkHelper().httpGetNew(str, null, map, networkTimeOut);
            if (c3080u != null) {
                c3080u.m5718a((String) null, (String) null, "cdn_request");
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean z9 = false;
            JSONObject jSONObject = new JSONObject(Data.AES128Decode(str2, Base64.decode(strHttpGetNew, 0)));
            boolean z10 = true;
            try {
                mapFromJson = HashonHelper.fromJson(jSONObject.optString("res"));
            } catch (Throwable unused) {
                mapFromJson = null;
                z9 = true;
            }
            int iOptInt = jSONObject.optInt("status");
            String strOptString = jSONObject.optString(IjkMediaPlayer.OnNativeInvokeListener.ARG_ERROR);
            if (c3080u != null) {
                c3080u.m5719a((String) null, (String) null, "config_decode", String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
            }
            if (iOptInt == 200 && !z9) {
                z10 = z9;
            }
            if (z10) {
                throw new VerifyException(EnumC3072m.C_INIT_SERVER_ERROR.m5629a(), strOptString);
            }
            if (mapFromJson != null) {
                return mapFromJson;
            }
            throw new VerifyException(EnumC3072m.C_INIT_SERVER_ERROR.m5629a(), strOptString);
        } catch (Throwable th) {
            if (th instanceof VerifyException) {
                throw th;
            }
            throw new VerifyException(EnumC3072m.C_INIT_UNEXPECTED_ERROR.m5629a(), C3107l.m5791a(th));
        }
    }

    private C3074o() {
    }

    /* renamed from: a */
    public HashMap<String, Object> m5641a(HashMap<String, Object> map, String str) throws VerifyException {
        try {
            HashMap<String, String> map2 = new HashMap<>();
            map2.put("appkey", FlySDK.getAppkey());
            return (HashMap) this.f4998b.requestSynchronized(map2, map, str, false);
        } catch (Throwable th) {
            throw new VerifyException(EnumC3072m.C_INIT_UNEXPECTED_ERROR.m5629a(), C3107l.m5791a(th));
        }
    }
}
