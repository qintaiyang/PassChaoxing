package com.baidu.mshield.p148x6.p152e;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mshield.p122b.p128f.C4522e;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p150c.C4582a;
import com.baidu.mshield.p148x6.p153f.C4599f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.e.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4589d {

    /* renamed from: a */
    public Context f12767a;

    /* renamed from: a */
    public void m12626a() {
        try {
            C4580b c4580b = new C4580b(this.f12767a);
            String strM12585a = C4582a.m12585a(this.f12767a);
            String strM12591b = C4582a.m12591b(this.f12767a);
            String strM12493O = c4580b.m12493O();
            String strM12492N = c4580b.m12492N();
            if (!TextUtils.isEmpty(strM12493O)) {
                strM12493O = C4522e.m12059a(strM12493O);
                c4580b.m12552o(strM12493O);
            }
            if (!TextUtils.isEmpty(strM12492N)) {
                strM12492N = C4522e.m12059a(strM12492N);
                c4580b.m12549n(strM12492N);
            }
            if (TextUtils.isEmpty(strM12585a)) {
                if (TextUtils.isEmpty(strM12591b)) {
                    if (TextUtils.isEmpty(strM12493O)) {
                        return;
                    }
                    c4580b.m12522e(true);
                    c4580b.m12552o("");
                    c4580b.m12549n("");
                    return;
                }
                if (strM12492N.equals(C4522e.m12059a(strM12591b))) {
                    return;
                }
                c4580b.m12522e(true);
                c4580b.m12552o("");
                c4580b.m12549n(C4522e.m12059a(strM12591b));
                return;
            }
            if (TextUtils.isEmpty(strM12591b)) {
                if (strM12493O.equals(C4522e.m12059a(strM12585a))) {
                    return;
                }
                c4580b.m12522e(true);
                c4580b.m12552o(C4522e.m12059a(strM12585a));
                c4580b.m12549n("");
                return;
            }
            if (strM12493O.equals(C4522e.m12059a(strM12585a)) && strM12492N.equals(C4522e.m12059a(strM12591b))) {
                return;
            }
            c4580b.m12522e(true);
            c4580b.m12552o(C4522e.m12059a(strM12585a));
            c4580b.m12549n(C4522e.m12059a(strM12591b));
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    public C4589d(Context context) {
        this.f12767a = context;
    }
}
