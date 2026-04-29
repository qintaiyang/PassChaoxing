package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.io.File;
import p275m3.C6226e;
import p275m3.InterfaceC6222a;
import p295o3.InterfaceC6315a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4935d<DataType> implements InterfaceC6315a.b {

    /* renamed from: a */
    public final InterfaceC6222a<DataType> f14215a;

    /* renamed from: b */
    public final DataType f14216b;

    /* renamed from: c */
    public final C6226e f14217c;

    @Override // p295o3.InterfaceC6315a.b
    /* renamed from: a */
    public boolean mo14512a(@NonNull File file) {
        return this.f14215a.mo14695a(this.f14216b, file, this.f14217c);
    }

    public C4935d(InterfaceC6222a<DataType> interfaceC6222a, DataType datatype, C6226e c6226e) {
        this.f14215a = interfaceC6222a;
        this.f14216b = datatype;
        this.f14217c = c6226e;
    }
}
