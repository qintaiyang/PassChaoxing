package cn.fly.verify;

import android.os.SystemClock;
import android.util.Log;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C2963DH;
import cn.fly.verify.C3050aj;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3100e;
import cn.fly.verify.util.C3103h;
import cn.fly.verify.util.C3106k;
import cn.fly.verify.util.C3107l;
import com.arthenica.ffmpegkit.C4023g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.verify.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3073n {

    /* renamed from: a */
    public static AtomicBoolean f4994a = new AtomicBoolean(false);

    /* renamed from: a */
    private static Integer m5631a(HashMap map, String str, Integer num) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
        }
        return num;
    }

    /* renamed from: a */
    private static String m5632a(HashMap map, String str, String str2) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return str2;
    }

    /* renamed from: a */
    private static ArrayList m5633a(HashMap map, String str, ArrayList arrayList) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof ArrayList) {
                return (ArrayList) obj;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static HashMap<String, Object> m5634a(C3080u c3080u) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        HashMap<String, Object> mapM5642a = null;
        try {
            f4994a.set(false);
            mapM5642a = C3075p.m5643a(C3063e.m5532b(), c3080u);
            if (c3080u != null) {
                C3079t c3079tM5720b = c3080u.m5720b("init");
                c3079tM5720b.m5681c(true);
                c3079tM5720b.m5674b(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                c3079tM5720b.m5664a(200);
                c3080u.m5714a(c3079tM5720b);
                c3080u.m5722b();
            }
        } catch (Throwable th) {
            try {
                C3118v.m5857a(th);
                if (c3080u != null) {
                    C3079t c3079tM5720b2 = c3080u.m5720b("cdn_failure");
                    c3079tM5720b2.m5674b(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                    if (th instanceof VerifyException) {
                        VerifyException verifyException = th;
                        c3079tM5720b2.m5671b(verifyException.getCode());
                        c3079tM5720b2.m5680c(verifyException.getMessage());
                    }
                    c3080u.m5714a(c3079tM5720b2);
                }
                jUptimeMillis = SystemClock.uptimeMillis();
                mapM5642a = C3075p.m5642a(c3080u);
                if (c3080u != null) {
                    c3080u.m5716a(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                }
            } catch (Throwable th2) {
                C3118v.m5857a(th2);
                if (c3080u != null && (th2 instanceof VerifyException)) {
                    c3080u.m5712a(new VerifyException(EnumC3072m.C_INIT_UNEXPECTED_ERROR.m5629a(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)), th2);
                }
            }
        }
        f4994a.set(mapM5642a != null);
        return mapM5642a;
    }

    /* renamed from: a */
    private static HashMap m5635a(HashMap map, String str, HashMap map2) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof HashMap) {
                return (HashMap) obj;
            }
        }
        return map2;
    }

    /* renamed from: a */
    public static void m5636a() {
        C3106k.f5066a.execute(new C3106k.a() { // from class: cn.fly.verify.n.1
            @Override // cn.fly.verify.util.C3106k.a
            /* renamed from: a */
            public void mo5627a() {
                String str;
                String str2;
                synchronized (C3073n.f4994a) {
                    try {
                        if (!C3073n.f4994a.get() || C3063e.m5526a(null, false) == null) {
                            if (FlySDK.isForb()) {
                                str = "[FlyVerify] ==>%s";
                                str2 = "privacy is forb";
                            } else if (C2963DH.SyncMtd.isInMainProcess()) {
                                final C3080u c3080u = new C3080u(EnumC3065g.INIT);
                                c3080u.m5718a((String) null, (String) null, C4023g.f8162d);
                                C3100e.m5740a(new C3106k.a() { // from class: cn.fly.verify.n.1.1
                                    @Override // cn.fly.verify.util.C3106k.a
                                    /* renamed from: a */
                                    public void mo5627a() {
                                        if (!C3107l.m5802d()) {
                                            C3080u c3080u2 = c3080u;
                                            if (c3080u2 != null) {
                                                EnumC3072m enumC3072m = EnumC3072m.C_INIT_NO_NET;
                                                c3080u2.m5712a(new VerifyException(enumC3072m), new VerifyException(enumC3072m));
                                                return;
                                            }
                                            return;
                                        }
                                        C3118v.m5856a("cdn start");
                                        HashMap<String, Object> mapM5634a = C3073n.m5634a(c3080u);
                                        if (mapM5634a != null) {
                                            C3118v.m5856a("init end " + mapM5634a);
                                            C3073n.m5638a(mapM5634a);
                                        }
                                    }

                                    @Override // cn.fly.verify.util.C3106k.a
                                    /* renamed from: a */
                                    public void mo5628a(Throwable th) {
                                        C3118v.m5857a(th);
                                        C3080u c3080u2 = c3080u;
                                        if (c3080u2 != null) {
                                            EnumC3072m enumC3072m = EnumC3072m.C_INIT_SERVER_ERROR;
                                            c3080u2.m5712a(new VerifyException(enumC3072m), new VerifyException(enumC3072m.m5629a(), C3107l.m5791a(th)));
                                        }
                                    }
                                }, c3080u);
                            } else {
                                str = "[FlyVerify] ==>%s";
                                str2 = "not main process";
                            }
                            Log.e(str, str2);
                        } else {
                            C3118v.m5856a("already init, return");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static void m5637a(int i9) throws InterruptedException {
        C3118v.m5856a("init in " + i9 + " seconds");
        m5636a();
        int i10 = (int) ((((long) i9) * 1000) / 50);
        int i11 = 0;
        while (C3063e.m5524a() == null) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            i11++;
            if (i11 >= i10) {
                break;
            }
        }
        C3118v.m5856a("wait " + (i11 * 50) + "seconds");
    }

    /* renamed from: a */
    public static void m5638a(HashMap<String, Object> map) {
        Integer num;
        String str;
        Integer num2;
        String str2;
        String str3;
        int i9;
        String str4;
        int i10;
        C3050aj.a aVar;
        C3050aj.a aVar2;
        C3050aj.a aVar3;
        C3050aj.a aVar4;
        int i11;
        String str5;
        String str6;
        int i12;
        C3050aj.a aVar5;
        C3050aj.a aVar6;
        C3050aj.a aVar7;
        HashMap mapM5635a;
        HashMap mapM5635a2;
        HashMap mapM5635a3;
        String str7;
        String str8;
        String str9;
        int i13;
        C3050aj.a aVar8;
        String strM5632a = m5632a(map, "cdnKey", "LphSZLqaUeFdyaQq");
        HashMap mapM5635a4 = m5635a(map, "clientConfig", new HashMap());
        if (m5631a(mapM5635a4, "oppoNet", (Integer) 0).intValue() == 0) {
            C3103h.m5774a();
        }
        ArrayList arrayListM5633a = m5633a(mapM5635a4, "notUpload", new ArrayList());
        int iIntValue = m5631a(mapM5635a4, "openTimeOut", (Integer) 4000).intValue();
        int iIntValue2 = m5631a(mapM5635a4, "preTimeOut", (Integer) 4000).intValue();
        int iIntValue3 = m5631a(mapM5635a4, "verifyTimeOut", (Integer) 4000).intValue();
        C3063e.m5530a(m5631a(mapM5635a4, "unknownTry", (Integer) 0).intValue() == 1);
        int iIntValue4 = m5631a(mapM5635a4, "preVerifyWay", (Integer) 0).intValue();
        int iIntValue5 = m5631a(mapM5635a4, "verifyWay", (Integer) 0).intValue();
        Integer numM5631a = m5631a(mapM5635a4, "subIdEnable", (Integer) 1);
        numM5631a.intValue();
        Integer numM5631a2 = m5631a(mapM5635a4, "subIdsEnable", (Integer) 0);
        numM5631a2.intValue();
        Integer numM5631a3 = m5631a(mapM5635a4, "slotsEnable", (Integer) 1);
        numM5631a3.intValue();
        String strM5632a2 = m5632a(mapM5635a4, "factoryBlst", (String) null);
        HashMap mapM5635a5 = m5635a(map, "loginSwitch", (HashMap) null);
        int iIntValue6 = m5631a(mapM5635a5, "cucc", (Integer) 0).intValue();
        int iIntValue7 = m5631a(mapM5635a5, "ctcc", (Integer) 0).intValue();
        int iIntValue8 = m5631a(mapM5635a5, "cmcc", (Integer) 0).intValue();
        HashMap mapM5635a6 = m5635a(map, "multiLogin", (HashMap) null);
        if (mapM5635a6 != null && mapM5635a6.containsKey("clientId") && mapM5635a6.containsKey("clientSecret")) {
            String strM5632a3 = m5632a(mapM5635a6, "clientId", (String) null);
            String strM5632a4 = m5632a(mapM5635a6, "clientSecret", (String) null);
            Integer numM5631a4 = m5631a(mapM5635a6, "channel", (Integer) null);
            String strM5632a5 = m5632a(mapM5635a6, "channelAccount", (String) null);
            str2 = "channelAccount";
            if (iIntValue6 == 1) {
                str7 = strM5632a3;
                str9 = strM5632a5;
                num2 = numM5631a2;
                str3 = "clientSecret";
                strM5632a = strM5632a;
                i10 = iIntValue7;
                str = strM5632a2;
                i9 = iIntValue6;
                str8 = strM5632a4;
                str4 = "channel";
                num = numM5631a;
                i13 = 1;
                C3050aj.a aVar9 = new C3050aj.a(2, str7, str8, strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 1, numM5631a4, str9, iIntValue4, iIntValue5);
                C3118v.m5856a("cu multilogin");
                aVar8 = aVar9;
            } else {
                num2 = numM5631a2;
                str3 = "clientSecret";
                i9 = iIntValue6;
                str7 = strM5632a3;
                strM5632a = strM5632a;
                str8 = strM5632a4;
                i10 = iIntValue7;
                num = numM5631a;
                str = strM5632a2;
                str9 = strM5632a5;
                str4 = "channel";
                i13 = 1;
                aVar8 = null;
            }
            if (iIntValue8 == i13) {
                C3050aj.a aVar10 = new C3050aj.a(1, str7, str8, strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 1, numM5631a4, str9, iIntValue4, iIntValue5);
                C3118v.m5856a("cm multilogin");
                aVar3 = aVar10;
            } else {
                aVar3 = null;
            }
            if (i10 == i13) {
                C3050aj.a aVar11 = new C3050aj.a(3, str7, str8, strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 1, numM5631a4, str9, iIntValue4, iIntValue5);
                C3118v.m5856a("ct multilogin");
                aVar = aVar11;
                aVar2 = aVar8;
            } else {
                aVar2 = aVar8;
                aVar = null;
            }
        } else {
            num = numM5631a;
            str = strM5632a2;
            num2 = numM5631a2;
            str2 = "channelAccount";
            str3 = "clientSecret";
            i9 = iIntValue6;
            str4 = "channel";
            i10 = iIntValue7;
            aVar = null;
            aVar2 = null;
            aVar3 = null;
        }
        if (i9 == 0 && (mapM5635a3 = m5635a(map, "cuccLogin", (HashMap) null)) != null && mapM5635a3.containsKey("clientId")) {
            String str10 = str3;
            if (mapM5635a3.containsKey(str10)) {
                i11 = iIntValue8;
                str6 = str10;
                aVar4 = aVar;
                str5 = str2;
                aVar2 = new C3050aj.a(2, m5632a(mapM5635a3, "clientId", (String) null), m5632a(mapM5635a3, str10, (String) null), strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 0, m5631a(mapM5635a3, str4, (Integer) null), m5632a(mapM5635a3, str2, (String) null), iIntValue4, iIntValue5);
            } else {
                aVar4 = aVar;
                i11 = iIntValue8;
                str6 = str10;
                str5 = str2;
            }
        } else {
            aVar4 = aVar;
            i11 = iIntValue8;
            str5 = str2;
            str6 = str3;
        }
        if (i11 == 0 && (mapM5635a2 = m5635a(map, "cmccLogin", (HashMap) null)) != null && mapM5635a2.containsKey("clientId") && mapM5635a2.containsKey(str6)) {
            i12 = i10;
            aVar5 = aVar2;
            aVar3 = new C3050aj.a(1, m5632a(mapM5635a2, "clientId", (String) null), m5632a(mapM5635a2, str6, (String) null), strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 0, m5631a(mapM5635a2, str4, (Integer) null), m5632a(mapM5635a2, str5, (String) null), iIntValue4, iIntValue5);
        } else {
            i12 = i10;
            aVar5 = aVar2;
        }
        if (i12 == 0 && (mapM5635a = m5635a(map, "ctccLogin", (HashMap) null)) != null && mapM5635a.containsKey("clientId") && mapM5635a.containsKey(str6)) {
            String strM5632a6 = m5632a(mapM5635a, "clientId", (String) null);
            String strM5632a7 = m5632a(mapM5635a, str6, (String) null);
            Integer numM5631a5 = m5631a(mapM5635a, str4, (Integer) null);
            String strM5632a8 = m5632a(mapM5635a, str5, (String) null);
            aVar6 = aVar3;
            aVar7 = new C3050aj.a(3, strM5632a6, strM5632a7, strM5632a, arrayListM5633a, iIntValue2, iIntValue, iIntValue3, 0, numM5631a5, strM5632a8, iIntValue4, iIntValue5);
        } else {
            aVar6 = aVar3;
            aVar7 = aVar4;
        }
        C3050aj c3050aj = new C3050aj(aVar6, aVar5, aVar7);
        c3050aj.m5474a(str);
        c3050aj.m5473a(num);
        c3050aj.m5475b(num2);
        c3050aj.m5476c(numM5631a3);
        C3063e.m5529a(c3050aj);
    }
}
