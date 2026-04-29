package com.danikula.videocache.file;

import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.danikula.videocache.file.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25462g extends AbstractC25460e {

    /* renamed from: b */
    public final int f97020b;

    @Override // com.danikula.videocache.file.AbstractC25460e
    /* renamed from: b */
    public boolean mo104125b(File file, long j11, int i11) {
        return i11 <= this.f97020b;
    }

    public C25462g(int i11) {
        if (i11 > 0) {
            this.f97020b = i11;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
