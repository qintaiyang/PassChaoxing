package com.heytap.mcssdk.p300e;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.constant.C27108b;
import com.heytap.mcssdk.p298c.C27106b;
import com.heytap.mcssdk.utils.C27122b;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.msp.push.mode.BaseMode;

/* renamed from: com.heytap.mcssdk.e.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27113a extends AbstractC27115c {

    /* renamed from: a */
    private static final String f102145a = "a";

    @Override // com.heytap.mcssdk.p300e.InterfaceC27116d
    /* renamed from: a */
    public BaseMode mo109150a(Context context, int i11, Intent intent) {
        if (4105 == i11) {
            return mo109151a(intent, i11);
        }
        return null;
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x00b6: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:11:0x00b5 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.heytap.mcssdk.p300e.AbstractC27115c
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BaseMode mo109151a(Intent intent, int i11) {
        C27106b c27106b;
        Exception e11;
        C27106b c27106b2;
        C27106b c27106b3 = null;
        try {
            try {
                c27106b = new C27106b();
                try {
                    c27106b.m109107a(Integer.parseInt(C27122b.m109170d(intent.getStringExtra("command"))));
                    c27106b.m109110b(Integer.parseInt(C27122b.m109170d(intent.getStringExtra("code"))));
                    c27106b.m109117e(C27122b.m109170d(intent.getStringExtra("content")));
                    c27106b.m109108a(C27122b.m109170d(intent.getStringExtra("appKey")));
                    c27106b.m109111b(C27122b.m109170d(intent.getStringExtra(C27108b.f102090A)));
                    c27106b.m109121g(C27122b.m109170d(intent.getStringExtra(C27108b.f102098e)));
                    String str = f102145a;
                    C27124d.m109180b(str, "parseMessageByIntent() finally will get miniProgramPkg");
                    try {
                        C27124d.m109180b(str, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                        c27106b.m109119f(intent.getStringExtra("miniProgramPkg"));
                        C27124d.m109179b("OnHandleIntent-message:" + c27106b.toString());
                        return c27106b;
                    } catch (Exception e12) {
                        C27124d.m109179b("OnHandleIntent--" + e12.getMessage() + " ");
                        return c27106b;
                    }
                } catch (Exception e13) {
                    e11 = e13;
                    C27124d.m109179b("OnHandleIntent--" + e11.getMessage());
                    String str2 = f102145a;
                    C27124d.m109180b(str2, "parseMessageByIntent() finally will get miniProgramPkg");
                    if (c27106b != null) {
                        try {
                            C27124d.m109180b(str2, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                            c27106b.m109119f(intent.getStringExtra("miniProgramPkg"));
                            C27124d.m109179b("OnHandleIntent-message:" + c27106b.toString());
                        } catch (Exception e14) {
                            C27124d.m109179b("OnHandleIntent--" + e14.getMessage() + " ");
                        }
                    }
                    return c27106b;
                }
            } catch (Throwable unused) {
                c27106b3 = c27106b2;
                String str3 = f102145a;
                C27124d.m109180b(str3, "parseMessageByIntent() finally will get miniProgramPkg");
                if (c27106b3 != null) {
                    try {
                        C27124d.m109180b(str3, "parseMessageByIntent() miniProgramPkg : message is not null and will get miniProgramPkg from intent .");
                        c27106b3.m109119f(intent.getStringExtra("miniProgramPkg"));
                        C27124d.m109179b("OnHandleIntent-message:" + c27106b3.toString());
                    } catch (Exception e15) {
                        C27124d.m109179b("OnHandleIntent--" + e15.getMessage() + " ");
                    }
                }
                return c27106b3;
            }
        } catch (Exception e16) {
            c27106b = null;
            e11 = e16;
        } catch (Throwable unused2) {
            String str32 = f102145a;
            C27124d.m109180b(str32, "parseMessageByIntent() finally will get miniProgramPkg");
            if (c27106b3 != null) {
            }
            return c27106b3;
        }
    }
}
