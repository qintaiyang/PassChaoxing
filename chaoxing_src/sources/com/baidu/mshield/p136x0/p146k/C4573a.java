package com.baidu.mshield.p136x0.p146k;

import android.content.Context;
import android.content.Intent;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p136x0.p137c.C4549a;
import com.baidu.mshield.p136x0.p137c.C4551c;
import com.baidu.mshield.p136x0.p138d.C4553b;
import com.baidu.mshield.p136x0.p138d.C4555d;
import com.baidu.mshield.p136x0.p145j.C4572a;
import com.baidu.mshield.p136x0.p147l.C4574a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x0.k.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4573a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mshield.x0.k.a$a */
    public static class a implements C4572a.b {

        /* renamed from: a */
        public final /* synthetic */ Context f12715a;

        public a(Context context) {
            this.f12715a = context;
        }

        @Override // com.baidu.mshield.p136x0.p145j.C4572a.b
        /* renamed from: a */
        public void mo12418a(int i9) {
            C4553b.m12292a(this.f12715a, (C4574a) null);
            C4549a.m12283a(this.f12715a);
        }
    }

    /* renamed from: a */
    public static void m12420a(Context context, Intent intent) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m12421a(Context context, String str) {
        char c10;
        if (str == null) {
            return;
        }
        try {
            C4510a.m12010b("secac=" + str);
            int iHashCode = str.hashCode();
            if (iHashCode != 1083937949) {
                c10 = (iHashCode == 1278732294 && str.equals("com.baidu.mshield.x0.detect.app.fr")) ? (char) 1 : (char) 65535;
            } else if (str.equals("com.baidu.mshield.x0.timer.pp.action")) {
                c10 = 0;
            }
            if (c10 == 0) {
                m12419a(context);
            } else {
                if (c10 != 1) {
                    return;
                }
                C4551c.m12289a(context);
                C4553b.m12296c(context);
            }
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }

    /* renamed from: a */
    public static void m12419a(Context context) {
        try {
            C4572a.m12408a(context).m12410a((C4572a.b) new a(context), true);
        } catch (Throwable th) {
            C4555d.m12313a(th);
        }
    }
}
