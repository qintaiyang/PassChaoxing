package com.chaoxing.mobile.librarys.common;

import com.chaoxing.core.C6759c;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.live.C16621d3;
import com.chaoxing.mobile.live.C16689r1;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveParams;
import p990uj.InterfaceC40532o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.librarys.common.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16375o implements InterfaceC40532o {
    @Override // p990uj.InterfaceC40532o
    /* renamed from: a */
    public void mo63324a(LiveParams liveParams, InterfaceC16603a3 lisenter) {
        C8784t2.m34122d(C6759c.m24570a()).m34130j(liveParams, lisenter);
    }

    @Override // p990uj.InterfaceC40532o
    /* renamed from: b */
    public void mo63325b(InterfaceC16603a3 lisenter) {
        C8784t2.m34122d(C6759c.m24570a()).m34135o(lisenter);
    }

    @Override // p990uj.InterfaceC40532o
    /* renamed from: c */
    public boolean mo63326c() {
        return C16621d3.m64609c();
    }

    @Override // p990uj.InterfaceC40532o
    /* renamed from: d */
    public boolean mo63327d(boolean isToast) {
        boolean zM64771c = C16689r1.m64771c();
        if (zM64771c && isToast) {
            C16689r1.m64774f(C6759c.m24570a());
        }
        return zM64771c;
    }
}
