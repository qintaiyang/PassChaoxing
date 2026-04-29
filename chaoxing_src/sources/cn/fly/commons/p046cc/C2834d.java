package cn.fly.commons.p046cc;

import cn.fly.commons.C2881x;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import java.io.OutputStream;
import java.util.HashMap;

/* renamed from: cn.fly.commons.cc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2834d implements InterfaceC2849s<C2834d> {

    /* renamed from: a */
    private static final NetworkHelper f3238a = new NetworkHelper();

    /* renamed from: a */
    public static String m3359a(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        return f3238a.httpGet(str, map, map2);
    }

    /* renamed from: a */
    public static String m3360a(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        return f3238a.httpPostNew(str, map, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m3361a(String str, OutputStream outputStream, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        f3238a.download(str, outputStream, networkTimeOut);
    }

    /* renamed from: a */
    public static <T> T m3358a(NetCommunicator netCommunicator, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z9) throws Throwable {
        return (T) netCommunicator.requestSynchronized(false, map, map2, str, z9);
    }

    @Override // cn.fly.commons.p046cc.InterfaceC2849s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3357a(C2834d c2834d, Class<C2834d> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("hGet".equals(str)) {
            try {
                objArr2[0] = m3359a((String) objArr[0], (HashMap<String, Object>) objArr[1], (HashMap<String, String>) objArr[2]);
            } catch (Throwable th) {
                thArr[0] = th;
                objArr2[0] = null;
            }
            return true;
        }
        if ("pst".equals(str)) {
            try {
                objArr2[0] = m3360a((String) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (NetworkHelper.NetworkTimeOut) objArr[3]);
            } catch (Throwable th2) {
                thArr[0] = th2;
                objArr2[0] = null;
            }
            return true;
        }
        if (C2881x.m3681b("008Xcbcjef_df0cj>c!cb").equals(str)) {
            try {
                m3361a((String) objArr[0], (OutputStream) objArr[1], (NetworkHelper.NetworkTimeOut) objArr[2]);
            } catch (Throwable th3) {
                thArr[0] = th3;
                objArr2[0] = null;
            }
            return true;
        }
        if (!C2881x.m3681b("007:ciOe6cddkdb2db").equals(str)) {
            return false;
        }
        try {
            objArr2[0] = m3358a((NetCommunicator) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (String) objArr[3], ((Boolean) objArr[4]).booleanValue());
        } catch (Throwable th4) {
            thArr[0] = th4;
            objArr2[0] = null;
        }
        return true;
    }
}
