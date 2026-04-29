package com.chaoxing.mobile.librarys.common;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.note.service.RecordNotificationService;
import com.fanzhou.util.C26119y;
import p990uj.InterfaceC40520c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16362b implements InterfaceC40520c {
    @Override // p990uj.InterfaceC40520c
    /* renamed from: a */
    public void mo63184a(Context context) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        context.startService(new Intent(context, (Class<?>) RecordNotificationService.class));
    }

    @Override // p990uj.InterfaceC40520c
    /* renamed from: b */
    public void mo63185b(Context context) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        context.stopService(new Intent(context, (Class<?>) RecordNotificationService.class));
    }
}
