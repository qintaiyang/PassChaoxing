package com.umeng.analytics.pro;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import org.android.agoo.xiaomi.MiPushRegistar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.bh */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30765bh {
    @SuppressLint({"SuspiciousIndentation"})
    /* renamed from: a */
    public static InterfaceC30762be m125262a() {
        String str = Build.BRAND;
        C30776bs.m125280a("Device", "Brand", str);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (C30775br.m125275d()) {
            return new C30766bi();
        }
        if (C30775br.m125276e()) {
            return new C30767bj();
        }
        if (str.equalsIgnoreCase("xiaomi") || str.equalsIgnoreCase("redmi") || str.equalsIgnoreCase("meitu") || str.equalsIgnoreCase("小米") || str.equalsIgnoreCase(MiPushRegistar.BLACKSHARK)) {
            return new C30774bq();
        }
        if (str.equalsIgnoreCase("vivo")) {
            return new C30773bp();
        }
        if (str.equalsIgnoreCase("oppo") || str.equalsIgnoreCase("oneplus") || str.equalsIgnoreCase("realme")) {
            return new C30771bn();
        }
        if (str.equalsIgnoreCase("lenovo") || str.equalsIgnoreCase("zuk")) {
            return new C30768bk();
        }
        if (str.equalsIgnoreCase("nubia")) {
            return new C30770bm();
        }
        if (str.equalsIgnoreCase(AndroidReferenceMatchers.SAMSUNG)) {
            return new C30772bo();
        }
        if (str.equalsIgnoreCase("meizu") || str.equalsIgnoreCase("mblu") || C30775br.m125272a()) {
            return new C30769bl();
        }
        if (C30775br.m125277f()) {
            return new C30764bg();
        }
        return null;
    }
}
