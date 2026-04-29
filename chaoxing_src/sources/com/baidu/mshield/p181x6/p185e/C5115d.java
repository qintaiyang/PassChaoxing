package com.baidu.mshield.p181x6.p185e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p161f.C5048e;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p183c.C5108a;
import com.baidu.mshield.p181x6.p186f.C5125f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5115d {

    /* renamed from: a */
    public Context f14494a;

    /* renamed from: a */
    public void m15907a() {
        try {
            C5106b c5106b = new C5106b(this.f14494a);
            String strM15866a = C5108a.m15866a(this.f14494a);
            String strM15872b = C5108a.m15872b(this.f14494a);
            String strM15774O = c5106b.m15774O();
            String strM15773N = c5106b.m15773N();
            if (!TextUtils.isEmpty(strM15774O)) {
                strM15774O = C5048e.m15340a(strM15774O);
                c5106b.m15833o(strM15774O);
            }
            if (!TextUtils.isEmpty(strM15773N)) {
                strM15773N = C5048e.m15340a(strM15773N);
                c5106b.m15830n(strM15773N);
            }
            if (TextUtils.isEmpty(strM15866a)) {
                if (TextUtils.isEmpty(strM15872b)) {
                    if (TextUtils.isEmpty(strM15774O)) {
                        return;
                    }
                    c5106b.m15803e(true);
                    c5106b.m15833o("");
                    c5106b.m15830n("");
                    return;
                }
                if (strM15773N.equals(C5048e.m15340a(strM15872b))) {
                    return;
                }
                c5106b.m15803e(true);
                c5106b.m15833o("");
                c5106b.m15830n(C5048e.m15340a(strM15872b));
                return;
            }
            if (TextUtils.isEmpty(strM15872b)) {
                if (strM15774O.equals(C5048e.m15340a(strM15866a))) {
                    return;
                }
                c5106b.m15803e(true);
                c5106b.m15833o(C5048e.m15340a(strM15866a));
                c5106b.m15830n("");
                return;
            }
            if (strM15774O.equals(C5048e.m15340a(strM15866a)) && strM15773N.equals(C5048e.m15340a(strM15872b))) {
                return;
            }
            c5106b.m15803e(true);
            c5106b.m15833o(C5048e.m15340a(strM15866a));
            c5106b.m15830n(C5048e.m15340a(strM15872b));
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    public C5115d(Context context) {
        this.f14494a = context;
    }
}
