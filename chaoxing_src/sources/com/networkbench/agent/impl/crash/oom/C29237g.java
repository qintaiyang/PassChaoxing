package com.networkbench.agent.impl.crash.oom;

import android.text.TextUtils;
import com.networkbench.agent.impl.util.Logger;
import java.text.SimpleDateFormat;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.networkbench.agent.impl.crash.oom.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C29237g {

    /* renamed from: a */
    private static final String f110301a = "NBSAgent.OOMFileUtil";

    /* renamed from: b */
    private static long m117425b(String str) {
        try {
            return new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS").parse(str).getTime();
        } catch (Throwable th2) {
            Logger.error(f110301a, "parse happenedTime error:" + str, th2);
            return System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    public static long m117424a(String str) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && (strArrSplit = str.split("_", 2)) != null && strArrSplit.length > 1) {
            return m117425b(strArrSplit[1]);
        }
        return System.currentTimeMillis();
    }
}
