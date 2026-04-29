package com.xiaomi.push;

import android.system.Os;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.ca */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31923ca {
    /* renamed from: a */
    public static long m128908a(String str) {
        try {
            if (new File(str).exists()) {
                return Os.stat(str).st_size;
            }
            return 0L;
        } catch (Exception e11) {
            AbstractC31818b.m128231a(e11);
            return 0L;
        }
    }
}
