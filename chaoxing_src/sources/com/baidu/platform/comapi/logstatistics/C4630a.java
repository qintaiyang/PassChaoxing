package com.baidu.platform.comapi.logstatistics;

import com.alibaba.android.arouter.utils.C3209b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.logstatistics.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4630a {
    public String appendLogTag(String str, String str2, String str3) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0 || str3 == null || str3.length() <= 0) {
            return "";
        }
        return str + C3209b.f5673h + str2 + C3209b.f5673h + str3;
    }
}
