package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC5424e;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5430k implements InterfaceC5424e<InputStream> {

    /* renamed from: b */
    public static final int f15832b = 5242880;

    /* renamed from: a */
    public final RecyclableBufferedInputStream f15833a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC5424e.a<InputStream> {

        /* renamed from: a */
        public final InterfaceC5444b f15834a;

        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo17625a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC5424e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC5424e<InputStream> mo17626b(InputStream inputStream) {
            return new C5430k(inputStream, this.f15834a);
        }

        public a(InterfaceC5444b interfaceC5444b) {
            this.f15834a = interfaceC5444b;
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    /* renamed from: b */
    public void mo17623b() {
        this.f15833a.m17943h();
    }

    /* renamed from: c */
    public void m17655c() {
        this.f15833a.m17942g();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5424e
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo17622a() throws IOException {
        this.f15833a.reset();
        return this.f15833a;
    }

    public C5430k(InputStream inputStream, InterfaceC5444b interfaceC5444b) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, interfaceC5444b);
        this.f15833a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }
}
