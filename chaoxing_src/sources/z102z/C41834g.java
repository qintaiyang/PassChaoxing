package z102z;

import android.text.TextUtils;
import com.alibaba.fastjson2.InterfaceC3877j;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z102z.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C41834g {
    /* renamed from: d */
    public static boolean m169189d(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            return jSONObject2.getLong(str) >= jSONObject.getLong(str);
        } catch (JSONException unused) {
            DebugLog.LogE("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m169192g(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            String string = jSONObject.getString(str);
            String string2 = jSONObject2.getString(str);
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                if (string.equalsIgnoreCase(string2)) {
                    return true;
                }
            }
            return false;
        } catch (JSONException unused) {
            DebugLog.LogE("invalid jsonobject,compare " + str + " error");
            return false;
        }
    }

    /* renamed from: h */
    public static byte[] m169193h(String str) throws UnsupportedEncodingException {
        byte[] bArr = null;
        try {
            byte[] bytes = str.getBytes("utf-8");
            int length = bytes.length + 3;
            bArr = new byte[length];
            bArr[0] = InterfaceC3877j.a.f7814V;
            bArr[1] = InterfaceC3877j.a.f7798F;
            bArr[2] = InterfaceC3877j.a.f7802J;
            for (int i11 = 3; i11 < length; i11++) {
                bArr[i11] = bytes[i11 - 3];
            }
            return bArr;
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return bArr;
        }
    }

    /* renamed from: i */
    public static byte[] m169194i(byte[] bArr) {
        byte[] bArr2 = new byte[bArr.length + 3];
        bArr2[0] = InterfaceC3877j.a.f7814V;
        bArr2[1] = InterfaceC3877j.a.f7798F;
        bArr2[2] = InterfaceC3877j.a.f7802J;
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
        return bArr2;
    }

    /* renamed from: a */
    public static String m169186a(long j11) {
        return new SimpleDateFormat("yyyy/MM/dd HH:mm:ss SSS").format(Long.valueOf(j11));
    }

    /* renamed from: b */
    public static String m169187b(byte[] bArr) {
        return m169188c(bArr, "gb2312");
    }

    /* renamed from: c */
    public static String m169188c(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        int i11 = 0;
        while (i11 < bArr.length && bArr[i11] != 0) {
            i11++;
        }
        return new String(bArr, 0, Math.min(i11, bArr.length), Charset.forName(str));
    }

    /* renamed from: e */
    public static byte[] m169190e(String str) throws UnsupportedEncodingException {
        return m169191f(str, "gb2312");
    }

    /* renamed from: f */
    public static byte[] m169191f(String str, String str2) throws UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        if (str.length() <= 0) {
            return new byte[]{0};
        }
        byte[] bytes = str.getBytes(str2);
        byte[] bArr = new byte[bytes.length + 1];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        bArr[bytes.length] = 0;
        return bArr;
    }
}
