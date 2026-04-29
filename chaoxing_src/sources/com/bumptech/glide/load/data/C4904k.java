package com.bumptech.glide.load.data;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.data.InterfaceC4898e;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.resource.bitmap.RecyclableBufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4904k implements InterfaceC4898e<InputStream> {

    /* renamed from: b */
    public static final int f14105b = 5242880;

    /* renamed from: a */
    public final RecyclableBufferedInputStream f14106a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.data.k$a */
    public static final class a implements InterfaceC4898e.a<InputStream> {

        /* renamed from: a */
        public final InterfaceC4918b f14107a;

        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: a */
        public Class<InputStream> mo14355a() {
            return InputStream.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC4898e.a
        @NonNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public InterfaceC4898e<InputStream> mo14356b(InputStream inputStream) {
            return new C4904k(inputStream, this.f14107a);
        }

        public a(InterfaceC4918b interfaceC4918b) {
            this.f14107a = interfaceC4918b;
        }
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4898e
    /* renamed from: b */
    public void mo14353b() {
        this.f14106a.m14673h();
    }

    /* renamed from: c */
    public void m14385c() {
        this.f14106a.m14672g();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC4898e
    @NonNull
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public InputStream mo14352a() throws IOException {
        this.f14106a.reset();
        return this.f14106a;
    }

    public C4904k(InputStream inputStream, InterfaceC4918b interfaceC4918b) {
        RecyclableBufferedInputStream recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, interfaceC4918b);
        this.f14106a = recyclableBufferedInputStream;
        recyclableBufferedInputStream.mark(5242880);
    }
}
