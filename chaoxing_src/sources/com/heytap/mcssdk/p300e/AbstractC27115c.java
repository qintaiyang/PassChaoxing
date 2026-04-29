package com.heytap.mcssdk.p300e;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.PushService;
import com.heytap.mcssdk.utils.C27122b;
import com.heytap.mcssdk.utils.C27124d;
import com.heytap.msp.push.mode.BaseMode;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.heytap.mcssdk.e.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class AbstractC27115c implements InterfaceC27116d {
    /* renamed from: a */
    public static List<BaseMode> m109153a(Context context, Intent intent) throws NumberFormatException {
        int i11;
        BaseMode baseModeMo109150a;
        if (intent == null) {
            return null;
        }
        try {
            i11 = Integer.parseInt(C27122b.m109170d(intent.getStringExtra("type")));
        } catch (Exception e11) {
            C27124d.m109191e("MessageParser--getMessageByIntent--Exception:" + e11.getMessage());
            i11 = 4096;
        }
        C27124d.m109179b("MessageParser--getMessageByIntent--type:" + i11);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC27116d interfaceC27116d : PushService.getInstance().getParsers()) {
            if (interfaceC27116d != null && (baseModeMo109150a = interfaceC27116d.mo109150a(context, i11, intent)) != null) {
                arrayList.add(baseModeMo109150a);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public abstract BaseMode mo109151a(Intent intent, int i11);
}
