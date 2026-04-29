package com.baidu.mshield.p169x0.p179k;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p169x0.p170c.C5075a;
import com.baidu.mshield.p169x0.p170c.C5077c;
import com.baidu.mshield.p169x0.p171d.C5079b;
import com.baidu.mshield.p169x0.p171d.C5081d;
import com.baidu.mshield.p169x0.p178j.C5098a;
import com.baidu.mshield.p169x0.p180l.C5100a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5099a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.k.a$a */
    public static class a implements C5098a.b {

        /* renamed from: a */
        public final /* synthetic */ Context f14442a;

        public a(Context context) {
            this.f14442a = context;
        }

        @Override // com.baidu.mshield.p169x0.p178j.C5098a.b
        /* renamed from: a */
        public void mo15699a(int i11) {
            C5079b.m15573a(this.f14442a, (C5100a) null);
            C5075a.m15564a(this.f14442a);
        }
    }

    /* renamed from: a */
    public static void m15701a(Context context, Intent intent) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m15702a(Context context, String str) {
        char c11;
        if (str == null) {
            return;
        }
        try {
            C5036a.m15291b("secac=" + str);
            int iHashCode = str.hashCode();
            if (iHashCode != 1083937949) {
                c11 = (iHashCode == 1278732294 && str.equals("com.baidu.mshield.x0.detect.app.fr")) ? (char) 1 : (char) 65535;
            } else if (str.equals("com.baidu.mshield.x0.timer.pp.action")) {
                c11 = 0;
            }
            if (c11 == 0) {
                m15700a(context);
            } else {
                if (c11 != 1) {
                    return;
                }
                C5077c.m15570a(context);
                C5079b.m15577c(context);
            }
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }

    /* renamed from: a */
    public static void m15700a(Context context) {
        try {
            C5098a.m15689a(context).m15691a((C5098a.b) new a(context), true);
        } catch (Throwable th2) {
            C5081d.m15594a(th2);
        }
    }
}
