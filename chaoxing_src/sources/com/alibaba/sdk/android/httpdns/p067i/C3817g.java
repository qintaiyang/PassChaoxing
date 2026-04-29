package com.alibaba.sdk.android.httpdns.p067i;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3817g extends AbstractC3816f implements InterfaceC3815e {
    @Override // com.alibaba.sdk.android.httpdns.p067i.AbstractC3816f, com.alibaba.sdk.android.httpdns.p067i.InterfaceC3815e
    /* renamed from: a */
    public int mo8225a() {
        return ((AbstractC3816f) this).f7478b;
    }

    @Override // com.alibaba.sdk.android.httpdns.p067i.InterfaceC3815e
    /* renamed from: a */
    public /* synthetic */ void mo8229a(String str) throws UnknownHostException {
        C3820j.m8251a(this, str);
    }

    public C3817g() {
        ((AbstractC3816f) this).f7475a = 3;
        ((AbstractC3816f) this).f7484e = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m8248a(boolean z9, RequestIpType requestIpType, boolean z10, boolean z11) {
        int i9;
        int i10 = z9 ? 16 : 0;
        ((AbstractC3816f) this).f7478b = i10;
        if (requestIpType == RequestIpType.v4) {
            i9 = i10 | 1;
        } else {
            if (requestIpType != RequestIpType.v6) {
                if (requestIpType == RequestIpType.both) {
                    i9 = i10 | 3;
                }
                if (!z10) {
                    ((AbstractC3816f) this).f7478b |= 4;
                }
                if (z11) {
                    return;
                }
                ((AbstractC3816f) this).f7478b |= 8;
                return;
            }
            i9 = i10 | 2;
        }
        ((AbstractC3816f) this).f7478b = i9;
        if (!z10) {
        }
        if (z11) {
        }
    }
}
