package cn.fly.commons.p079cc;

import cn.fly.commons.C3397x;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import java.io.OutputStream;
import java.util.HashMap;

/* renamed from: cn.fly.commons.cc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3350d implements InterfaceC3365s<C3350d> {

    /* renamed from: a */
    private static final NetworkHelper f4945a = new NetworkHelper();

    /* renamed from: a */
    public static String m6650a(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        return f4945a.httpGet(str, map, map2);
    }

    /* renamed from: a */
    public static String m6651a(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        return f4945a.httpPostNew(str, map, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m6652a(String str, OutputStream outputStream, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        f4945a.download(str, outputStream, networkTimeOut);
    }

    /* renamed from: a */
    public static <T> T m6649a(NetCommunicator netCommunicator, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z11) throws Throwable {
        return (T) netCommunicator.requestSynchronized(false, map, map2, str, z11);
    }

    @Override // cn.fly.commons.p079cc.InterfaceC3365s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo6648a(C3350d c3350d, Class<C3350d> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("hGet".equals(str)) {
            try {
                objArr2[0] = m6650a((String) objArr[0], (HashMap<String, Object>) objArr[1], (HashMap<String, String>) objArr[2]);
            } catch (Throwable th2) {
                thArr[0] = th2;
                objArr2[0] = null;
            }
            return true;
        }
        if ("pst".equals(str)) {
            try {
                objArr2[0] = m6651a((String) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (NetworkHelper.NetworkTimeOut) objArr[3]);
            } catch (Throwable th3) {
                thArr[0] = th3;
                objArr2[0] = null;
            }
            return true;
        }
        if (C3397x.m6972b("008Xcbcjef_df0cj>c!cb").equals(str)) {
            try {
                m6652a((String) objArr[0], (OutputStream) objArr[1], (NetworkHelper.NetworkTimeOut) objArr[2]);
            } catch (Throwable th4) {
                thArr[0] = th4;
                objArr2[0] = null;
            }
            return true;
        }
        if (!C3397x.m6972b("007:ciOe6cddkdb2db").equals(str)) {
            return false;
        }
        try {
            objArr2[0] = m6649a((NetCommunicator) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (String) objArr[3], ((Boolean) objArr[4]).booleanValue());
        } catch (Throwable th5) {
            thArr[0] = th5;
            objArr2[0] = null;
        }
        return true;
    }
}
