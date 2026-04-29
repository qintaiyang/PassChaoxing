package cn.fly.verify;

import android.os.SystemClock;
import android.util.Log;
import cn.fly.FlySDK;
import cn.fly.tools.utils.C3479DH;
import cn.fly.verify.C3566aj;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.util.C3616e;
import cn.fly.verify.util.C3619h;
import cn.fly.verify.util.C3622k;
import cn.fly.verify.util.C3623l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: cn.fly.verify.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3589n {

    /* renamed from: a */
    public static AtomicBoolean f6701a = new AtomicBoolean(false);

    /* renamed from: a */
    private static Integer m8922a(HashMap map, String str, Integer num) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
        }
        return num;
    }

    /* renamed from: a */
    private static String m8923a(HashMap map, String str, String str2) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof String) {
                return (String) obj;
            }
        }
        return str2;
    }

    /* renamed from: a */
    private static ArrayList m8924a(HashMap map, String str, ArrayList arrayList) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof ArrayList) {
                return (ArrayList) obj;
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public static HashMap<String, Object> m8925a(C3596u c3596u) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        HashMap<String, Object> mapM8933a = null;
        try {
            f6701a.set(false);
            mapM8933a = C3591p.m8934a(C3579e.m8823b(), c3596u);
            if (c3596u != null) {
                C3595t c3595tM9011b = c3596u.m9011b("init");
                c3595tM9011b.m8972c(true);
                c3595tM9011b.m8965b(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                c3595tM9011b.m8955a(200);
                c3596u.m9005a(c3595tM9011b);
                c3596u.m9013b();
            }
        } catch (Throwable th2) {
            try {
                C3634v.m9148a(th2);
                if (c3596u != null) {
                    C3595t c3595tM9011b2 = c3596u.m9011b("cdn_failure");
                    c3595tM9011b2.m8965b(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                    if (th2 instanceof VerifyException) {
                        VerifyException verifyException = th2;
                        c3595tM9011b2.m8962b(verifyException.getCode());
                        c3595tM9011b2.m8971c(verifyException.getMessage());
                    }
                    c3596u.m9005a(c3595tM9011b2);
                }
                jUptimeMillis = SystemClock.uptimeMillis();
                mapM8933a = C3591p.m8933a(c3596u);
                if (c3596u != null) {
                    c3596u.m9007a(String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                }
            } catch (Throwable th3) {
                C3634v.m9148a(th3);
                if (c3596u != null && (th3 instanceof VerifyException)) {
                    c3596u.m9003a(new VerifyException(EnumC3588m.C_INIT_UNEXPECTED_ERROR.m8920a(), String.valueOf(SystemClock.uptimeMillis() - jUptimeMillis)), th3);
                }
            }
        }
        f6701a.set(mapM8933a != null);
        return mapM8933a;
    }

    /* renamed from: a */
    private static HashMap m8926a(HashMap map, String str, HashMap map2) {
        if (map != null && map.containsKey(str)) {
            Object obj = map.get(str);
            if (obj instanceof HashMap) {
                return (HashMap) obj;
            }
        }
        return map2;
    }

    /* renamed from: a */
    public static void m8927a() {
        C3622k.f6773a.execute(new C3622k.a() { // from class: cn.fly.verify.n.1
            @Override // cn.fly.verify.util.C3622k.a
            /* renamed from: a */
            public void mo8918a() {
                String str;
                String str2;
                synchronized (C3589n.f6701a) {
                    try {
                        if (!C3589n.f6701a.get() || C3579e.m8817a(null, false) == null) {
                            if (FlySDK.isForb()) {
                                str = "[FlyVerify] ==>%s";
                                str2 = "privacy is forb";
                            } else if (C3479DH.SyncMtd.isInMainProcess()) {
                                final C3596u c3596u = new C3596u(EnumC3581g.INIT);
                                c3596u.m9009a((String) null, (String) null, "start");
                                C3616e.m9031a(new C3622k.a() { // from class: cn.fly.verify.n.1.1
                                    @Override // cn.fly.verify.util.C3622k.a
                                    /* renamed from: a */
                                    public void mo8918a() {
                                        if (!C3623l.m9093d()) {
                                            C3596u c3596u2 = c3596u;
                                            if (c3596u2 != null) {
                                                EnumC3588m enumC3588m = EnumC3588m.C_INIT_NO_NET;
                                                c3596u2.m9003a(new VerifyException(enumC3588m), new VerifyException(enumC3588m));
                                                return;
                                            }
                                            return;
                                        }
                                        C3634v.m9147a("cdn start");
                                        HashMap<String, Object> mapM8925a = C3589n.m8925a(c3596u);
                                        if (mapM8925a != null) {
                                            C3634v.m9147a("init end " + mapM8925a);
                                            C3589n.m8929a(mapM8925a);
                                        }
                                    }

                                    @Override // cn.fly.verify.util.C3622k.a
                                    /* renamed from: a */
                                    public void mo8919a(Throwable th2) {
                                        C3634v.m9148a(th2);
                                        C3596u c3596u2 = c3596u;
                                        if (c3596u2 != null) {
                                            EnumC3588m enumC3588m = EnumC3588m.C_INIT_SERVER_ERROR;
                                            c3596u2.m9003a(new VerifyException(enumC3588m), new VerifyException(enumC3588m.m8920a(), C3623l.m9082a(th2)));
                                        }
                                    }
                                }, c3596u);
                            } else {
                                str = "[FlyVerify] ==>%s";
                                str2 = "not main process";
                            }
                            Log.e(str, str2);
                        } else {
                            C3634v.m9147a("already init, return");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    /* renamed from: a */
    public static void m8928a(int i11) throws InterruptedException {
        C3634v.m9147a("init in " + i11 + " seconds");
        m8927a();
        int i12 = (int) ((((long) i11) * 1000) / 50);
        int i13 = 0;
        while (C3579e.m8815a() == null) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
            i13++;
            if (i13 >= i12) {
                break;
            }
        }
        C3634v.m9147a("wait " + (i13 * 50) + "seconds");
    }

    /* renamed from: a */
    public static void m8929a(HashMap<String, Object> map) {
        Integer num;
        String str;
        Integer num2;
        String str2;
        String str3;
        int i11;
        String str4;
        int i12;
        C3566aj.a aVar;
        C3566aj.a aVar2;
        C3566aj.a aVar3;
        C3566aj.a aVar4;
        int i13;
        String str5;
        String str6;
        int i14;
        C3566aj.a aVar5;
        C3566aj.a aVar6;
        C3566aj.a aVar7;
        HashMap mapM8926a;
        HashMap mapM8926a2;
        HashMap mapM8926a3;
        String str7;
        String str8;
        String str9;
        int i15;
        C3566aj.a aVar8;
        String strM8923a = m8923a(map, "cdnKey", "LphSZLqaUeFdyaQq");
        HashMap mapM8926a4 = m8926a(map, "clientConfig", new HashMap());
        if (m8922a(mapM8926a4, "oppoNet", (Integer) 0).intValue() == 0) {
            C3619h.m9065a();
        }
        ArrayList arrayListM8924a = m8924a(mapM8926a4, "notUpload", new ArrayList());
        int iIntValue = m8922a(mapM8926a4, "openTimeOut", (Integer) 4000).intValue();
        int iIntValue2 = m8922a(mapM8926a4, "preTimeOut", (Integer) 4000).intValue();
        int iIntValue3 = m8922a(mapM8926a4, "verifyTimeOut", (Integer) 4000).intValue();
        C3579e.m8821a(m8922a(mapM8926a4, "unknownTry", (Integer) 0).intValue() == 1);
        int iIntValue4 = m8922a(mapM8926a4, "preVerifyWay", (Integer) 0).intValue();
        int iIntValue5 = m8922a(mapM8926a4, "verifyWay", (Integer) 0).intValue();
        Integer numM8922a = m8922a(mapM8926a4, "subIdEnable", (Integer) 1);
        numM8922a.intValue();
        Integer numM8922a2 = m8922a(mapM8926a4, "subIdsEnable", (Integer) 0);
        numM8922a2.intValue();
        Integer numM8922a3 = m8922a(mapM8926a4, "slotsEnable", (Integer) 1);
        numM8922a3.intValue();
        String strM8923a2 = m8923a(mapM8926a4, "factoryBlst", (String) null);
        HashMap mapM8926a5 = m8926a(map, "loginSwitch", (HashMap) null);
        int iIntValue6 = m8922a(mapM8926a5, "cucc", (Integer) 0).intValue();
        int iIntValue7 = m8922a(mapM8926a5, "ctcc", (Integer) 0).intValue();
        int iIntValue8 = m8922a(mapM8926a5, "cmcc", (Integer) 0).intValue();
        HashMap mapM8926a6 = m8926a(map, "multiLogin", (HashMap) null);
        if (mapM8926a6 != null && mapM8926a6.containsKey("clientId") && mapM8926a6.containsKey("clientSecret")) {
            String strM8923a3 = m8923a(mapM8926a6, "clientId", (String) null);
            String strM8923a4 = m8923a(mapM8926a6, "clientSecret", (String) null);
            Integer numM8922a4 = m8922a(mapM8926a6, "channel", (Integer) null);
            String strM8923a5 = m8923a(mapM8926a6, "channelAccount", (String) null);
            str2 = "channelAccount";
            if (iIntValue6 == 1) {
                str7 = strM8923a3;
                str9 = strM8923a5;
                num2 = numM8922a2;
                str3 = "clientSecret";
                strM8923a = strM8923a;
                i12 = iIntValue7;
                str = strM8923a2;
                i11 = iIntValue6;
                str8 = strM8923a4;
                str4 = "channel";
                num = numM8922a;
                i15 = 1;
                C3566aj.a aVar9 = new C3566aj.a(2, str7, str8, strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 1, numM8922a4, str9, iIntValue4, iIntValue5);
                C3634v.m9147a("cu multilogin");
                aVar8 = aVar9;
            } else {
                num2 = numM8922a2;
                str3 = "clientSecret";
                i11 = iIntValue6;
                str7 = strM8923a3;
                strM8923a = strM8923a;
                str8 = strM8923a4;
                i12 = iIntValue7;
                num = numM8922a;
                str = strM8923a2;
                str9 = strM8923a5;
                str4 = "channel";
                i15 = 1;
                aVar8 = null;
            }
            if (iIntValue8 == i15) {
                C3566aj.a aVar10 = new C3566aj.a(1, str7, str8, strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 1, numM8922a4, str9, iIntValue4, iIntValue5);
                C3634v.m9147a("cm multilogin");
                aVar3 = aVar10;
            } else {
                aVar3 = null;
            }
            if (i12 == i15) {
                C3566aj.a aVar11 = new C3566aj.a(3, str7, str8, strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 1, numM8922a4, str9, iIntValue4, iIntValue5);
                C3634v.m9147a("ct multilogin");
                aVar = aVar11;
                aVar2 = aVar8;
            } else {
                aVar2 = aVar8;
                aVar = null;
            }
        } else {
            num = numM8922a;
            str = strM8923a2;
            num2 = numM8922a2;
            str2 = "channelAccount";
            str3 = "clientSecret";
            i11 = iIntValue6;
            str4 = "channel";
            i12 = iIntValue7;
            aVar = null;
            aVar2 = null;
            aVar3 = null;
        }
        if (i11 == 0 && (mapM8926a3 = m8926a(map, "cuccLogin", (HashMap) null)) != null && mapM8926a3.containsKey("clientId")) {
            String str10 = str3;
            if (mapM8926a3.containsKey(str10)) {
                i13 = iIntValue8;
                str6 = str10;
                aVar4 = aVar;
                str5 = str2;
                aVar2 = new C3566aj.a(2, m8923a(mapM8926a3, "clientId", (String) null), m8923a(mapM8926a3, str10, (String) null), strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 0, m8922a(mapM8926a3, str4, (Integer) null), m8923a(mapM8926a3, str2, (String) null), iIntValue4, iIntValue5);
            } else {
                aVar4 = aVar;
                i13 = iIntValue8;
                str6 = str10;
                str5 = str2;
            }
        } else {
            aVar4 = aVar;
            i13 = iIntValue8;
            str5 = str2;
            str6 = str3;
        }
        if (i13 == 0 && (mapM8926a2 = m8926a(map, "cmccLogin", (HashMap) null)) != null && mapM8926a2.containsKey("clientId") && mapM8926a2.containsKey(str6)) {
            i14 = i12;
            aVar5 = aVar2;
            aVar3 = new C3566aj.a(1, m8923a(mapM8926a2, "clientId", (String) null), m8923a(mapM8926a2, str6, (String) null), strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 0, m8922a(mapM8926a2, str4, (Integer) null), m8923a(mapM8926a2, str5, (String) null), iIntValue4, iIntValue5);
        } else {
            i14 = i12;
            aVar5 = aVar2;
        }
        if (i14 == 0 && (mapM8926a = m8926a(map, "ctccLogin", (HashMap) null)) != null && mapM8926a.containsKey("clientId") && mapM8926a.containsKey(str6)) {
            String strM8923a6 = m8923a(mapM8926a, "clientId", (String) null);
            String strM8923a7 = m8923a(mapM8926a, str6, (String) null);
            Integer numM8922a5 = m8922a(mapM8926a, str4, (Integer) null);
            String strM8923a8 = m8923a(mapM8926a, str5, (String) null);
            aVar6 = aVar3;
            aVar7 = new C3566aj.a(3, strM8923a6, strM8923a7, strM8923a, arrayListM8924a, iIntValue2, iIntValue, iIntValue3, 0, numM8922a5, strM8923a8, iIntValue4, iIntValue5);
        } else {
            aVar6 = aVar3;
            aVar7 = aVar4;
        }
        C3566aj c3566aj = new C3566aj(aVar6, aVar5, aVar7);
        c3566aj.m8765a(str);
        c3566aj.m8764a(num);
        c3566aj.m8766b(num2);
        c3566aj.m8767c(numM8922a3);
        C3579e.m8820a(c3566aj);
    }
}
