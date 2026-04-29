package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.cz */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31948cz {

    /* renamed from: a */
    private static InterfaceC31947cy f122261a;

    /* renamed from: a */
    public static File m129126a(Context context) {
        if (context == null) {
            AbstractC31818b.m128241d("ERROR: Context cannot be null.");
            return null;
        }
        InterfaceC31947cy interfaceC31947cy = f122261a;
        if (interfaceC31947cy != null) {
            return interfaceC31947cy.m129125a(context);
        }
        AbstractC31818b.m128241d("ERROR: XMSF not configure the instance of LogAgent.");
        return null;
    }
}
