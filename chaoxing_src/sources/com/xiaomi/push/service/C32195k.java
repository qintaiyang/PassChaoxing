package com.xiaomi.push.service;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.C31897bb;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.service.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32195k {

    /* renamed from: a */
    private static final Map<String, Long> f124132a = new HashMap();

    /* renamed from: a */
    public static boolean m131005a(byte[] bArr, String str) throws NoSuchAlgorithmException {
        boolean z11 = false;
        if (bArr != null && bArr.length > 0 && !TextUtils.isEmpty(str)) {
            String strM128764a = C31897bb.m128764a(bArr);
            if (!TextUtils.isEmpty(strM128764a)) {
                Map<String, Long> map = f124132a;
                synchronized (map) {
                    if (map.get(strM128764a + str) != null) {
                        z11 = true;
                    } else {
                        map.put(strM128764a + str, Long.valueOf(SystemClock.elapsedRealtime()));
                    }
                    m131004a();
                }
                return z11;
            }
        }
        return false;
    }

    /* renamed from: a */
    private static void m131004a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, Long> map = f124132a;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            if (jElapsedRealtime - entry.getValue().longValue() > 60000) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            f124132a.remove((String) it.next());
        }
    }
}
