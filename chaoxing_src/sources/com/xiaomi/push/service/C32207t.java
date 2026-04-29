package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C32012fi;
import com.xiaomi.push.C32107s;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32207t {

    /* renamed from: a */
    private static final Map<String, byte[]> f124200a = new HashMap();

    /* renamed from: a */
    private static ArrayList<Pair<String, byte[]>> f124199a = new ArrayList<>();

    /* renamed from: a */
    public static void m131124a(String str, byte[] bArr) {
        Map<String, byte[]> map = f124200a;
        synchronized (map) {
            AbstractC31818b.m128227a("pending registration request. " + str);
            map.put(str, bArr);
        }
    }

    /* renamed from: b */
    public static void m131125b(String str, byte[] bArr) {
        synchronized (f124199a) {
            try {
                f124199a.add(new Pair<>(str, bArr));
                if (f124199a.size() > 50) {
                    f124199a.remove(0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m131123a(XMPushService xMPushService, boolean z11) {
        try {
            Map<String, byte[]> map = f124200a;
            synchronized (map) {
                for (String str : map.keySet()) {
                    AbstractC31818b.m128227a("processing pending registration request. " + str);
                    C32210w.m131177a(xMPushService, str, f124200a.get(str));
                    if (z11 && !C32107s.m130608a()) {
                        try {
                            Thread.sleep(200L);
                        } catch (Exception unused) {
                        }
                    }
                }
                f124200a.clear();
            }
        } catch (C32012fi e11) {
            AbstractC31818b.m128241d("fail to deal with pending register request. " + e11);
            xMPushService.m130676a(10, e11);
        }
    }

    /* renamed from: a */
    public static void m131120a(Context context, int i11, String str) {
        Map<String, byte[]> map = f124200a;
        synchronized (map) {
            try {
                for (String str2 : map.keySet()) {
                    AbstractC31818b.m128227a("notify registration error. " + str2);
                    m131121a(context, str2, f124200a.get(str2), i11, str);
                }
                f124200a.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public static void m131122a(XMPushService xMPushService) throws InterruptedException {
        ArrayList<Pair<String, byte[]>> arrayList;
        try {
            synchronized (f124199a) {
                arrayList = f124199a;
                f124199a = new ArrayList<>();
            }
            boolean zM130608a = C32107s.m130608a();
            Iterator<Pair<String, byte[]>> it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<String, byte[]> next = it.next();
                C32210w.m131177a(xMPushService, (String) next.first, (byte[]) next.second);
                if (!zM130608a) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        } catch (C32012fi e11) {
            AbstractC31818b.m128241d("meet error when process pending message. " + e11);
            xMPushService.m130676a(10, e11);
        }
    }

    /* renamed from: a */
    public static void m131121a(Context context, String str, byte[] bArr, int i11, String str2) {
        Intent intent = new Intent("com.xiaomi.mipush.ERROR");
        intent.setPackage(str);
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mipush_error_code", i11);
        intent.putExtra("mipush_error_msg", str2);
        context.sendBroadcast(intent, C32210w.m131172a(str));
    }
}
