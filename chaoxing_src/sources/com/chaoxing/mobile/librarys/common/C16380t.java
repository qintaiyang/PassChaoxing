package com.chaoxing.mobile.librarys.common;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.HisSubscripeDataFragment;
import p740le.C37442g;
import p990uj.InterfaceC40537t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16380t implements InterfaceC40537t {
    @Override // p990uj.InterfaceC40537t
    /* renamed from: b */
    public void mo63342b(Context context, Bundle args) {
        Intent intent = new Intent(context, (Class<?>) HisSubscripeDataFragment.class);
        intent.putExtras(args);
        C37442g.m153804b(context, intent);
    }

    @Override // p990uj.InterfaceC40537t
    /* renamed from: a */
    public Object mo63341a(Resource resource) {
        return ResourceClassBridge.m82675A(resource);
    }
}
