package com.alibaba.sdk.android.httpdns.p100i;

import com.alibaba.sdk.android.httpdns.RequestIpType;
import java.net.UnknownHostException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.sdk.android.httpdns.i.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4343g extends AbstractC4342f implements InterfaceC4341e {
    @Override // com.alibaba.sdk.android.httpdns.p100i.AbstractC4342f, com.alibaba.sdk.android.httpdns.p100i.InterfaceC4341e
    /* renamed from: a */
    public int mo11507a() {
        return ((AbstractC4342f) this).f9205b;
    }

    @Override // com.alibaba.sdk.android.httpdns.p100i.InterfaceC4341e
    /* renamed from: a */
    public /* synthetic */ void mo11511a(String str) throws UnknownHostException {
        C4346j.m11533a(this, str);
    }

    public C4343g() {
        ((AbstractC4342f) this).f9202a = 3;
        ((AbstractC4342f) this).f9211e = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m11530a(boolean z11, RequestIpType requestIpType, boolean z12, boolean z13) {
        int i11;
        int i12 = z11 ? 16 : 0;
        ((AbstractC4342f) this).f9205b = i12;
        if (requestIpType == RequestIpType.v4) {
            i11 = i12 | 1;
        } else {
            if (requestIpType != RequestIpType.v6) {
                if (requestIpType == RequestIpType.both) {
                    i11 = i12 | 3;
                }
                if (!z12) {
                    ((AbstractC4342f) this).f9205b |= 4;
                }
                if (z13) {
                    return;
                }
                ((AbstractC4342f) this).f9205b |= 8;
                return;
            }
            i11 = i12 | 2;
        }
        ((AbstractC4342f) this).f9205b = i11;
        if (!z12) {
        }
        if (z13) {
        }
    }
}
