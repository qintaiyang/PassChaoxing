package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.io.File;
import p758m3.C37615e;
import p758m3.InterfaceC37611a;
import p800o3.InterfaceC38072a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5461d<DataType> implements InterfaceC38072a.b {

    /* renamed from: a */
    public final InterfaceC37611a<DataType> f15942a;

    /* renamed from: b */
    public final DataType f15943b;

    /* renamed from: c */
    public final C37615e f15944c;

    @Override // p800o3.InterfaceC38072a.b
    /* renamed from: a */
    public boolean mo17782a(@NonNull File file) {
        return this.f15942a.mo17965a(this.f15943b, file, this.f15944c);
    }

    public C5461d(InterfaceC37611a<DataType> interfaceC37611a, DataType datatype, C37615e c37615e) {
        this.f15942a = interfaceC37611a;
        this.f15943b = datatype;
        this.f15944c = c37615e;
    }
}
