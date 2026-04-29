package cn.fly.commons.p031cc;

import cn.fly.commons.C2798x;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import java.io.OutputStream;
import java.util.HashMap;

/* renamed from: cn.fly.commons.cc.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2751d implements InterfaceC2766s<C2751d> {

    /* renamed from: a */
    private static final NetworkHelper f2996a = new NetworkHelper();

    /* renamed from: a */
    public static String m3080a(String str, HashMap<String, Object> map, HashMap<String, String> map2) throws Throwable {
        return f2996a.httpGet(str, map, map2);
    }

    /* renamed from: a */
    public static String m3081a(String str, HashMap<String, Object> map, HashMap<String, String> map2, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        return f2996a.httpPostNew(str, map, map2, networkTimeOut);
    }

    /* renamed from: a */
    public static void m3082a(String str, OutputStream outputStream, NetworkHelper.NetworkTimeOut networkTimeOut) throws Throwable {
        f2996a.download(str, outputStream, networkTimeOut);
    }

    /* renamed from: a */
    public static <T> T m3079a(NetCommunicator netCommunicator, HashMap<String, String> map, HashMap<String, Object> map2, String str, boolean z) throws Throwable {
        return (T) netCommunicator.requestSynchronized(false, map, map2, str, z);
    }

    @Override // cn.fly.commons.p031cc.InterfaceC2766s
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public boolean mo3078a(C2751d c2751d, Class<C2751d> cls, String str, Object[] objArr, boolean[] zArr, Object[] objArr2, Throwable[] thArr) {
        if ("hGet".equals(str)) {
            try {
                objArr2[0] = m3080a((String) objArr[0], (HashMap<String, Object>) objArr[1], (HashMap<String, String>) objArr[2]);
            } catch (Throwable th) {
                thArr[0] = th;
                objArr2[0] = null;
            }
            return true;
        }
        if ("pst".equals(str)) {
            try {
                objArr2[0] = m3081a((String) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (NetworkHelper.NetworkTimeOut) objArr[3]);
            } catch (Throwable th2) {
                thArr[0] = th2;
                objArr2[0] = null;
            }
            return true;
        }
        if (C2798x.m3412b("008Xcbcjef_df0cj>c!cb").equals(str)) {
            try {
                m3082a((String) objArr[0], (OutputStream) objArr[1], (NetworkHelper.NetworkTimeOut) objArr[2]);
            } catch (Throwable th3) {
                thArr[0] = th3;
                objArr2[0] = null;
            }
            return true;
        }
        if (!C2798x.m3412b("007:ciOe6cddkdb2db").equals(str)) {
            return false;
        }
        try {
            objArr2[0] = m3079a((NetCommunicator) objArr[0], (HashMap) objArr[1], (HashMap) objArr[2], (String) objArr[3], ((Boolean) objArr[4]).booleanValue());
        } catch (Throwable th4) {
            thArr[0] = th4;
            objArr2[0] = null;
        }
        return true;
    }
}
