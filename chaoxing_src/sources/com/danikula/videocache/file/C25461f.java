package com.danikula.videocache.file;

import android.text.TextUtils;
import com.alibaba.android.arouter.utils.C3734b;
import com.danikula.videocache.C25474p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.file.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25461f implements InterfaceC25458c {

    /* renamed from: a */
    public static final int f97019a = 4;

    /* renamed from: a */
    public final String m104129a(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        return (iLastIndexOf == -1 || iLastIndexOf <= str.lastIndexOf(47) || iLastIndexOf + 6 <= str.length()) ? "" : str.substring(iLastIndexOf + 1);
    }

    @Override // com.danikula.videocache.file.InterfaceC25458c
    public String generate(String str) {
        String strM104129a = m104129a(str);
        String strM104227d = C25474p.m104227d(str);
        if (TextUtils.isEmpty(strM104129a)) {
            return strM104227d;
        }
        return strM104227d + C3734b.f7400h + strM104129a;
    }
}
