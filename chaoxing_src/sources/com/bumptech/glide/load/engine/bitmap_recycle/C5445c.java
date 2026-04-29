package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5445c implements InterfaceC5455m {

    /* renamed from: a */
    public final b f15880a = new b();

    /* renamed from: b */
    public final C5450h<a, Bitmap> f15881b = new C5450h<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c$a */
    public static class a implements InterfaceC5456n {

        /* renamed from: a */
        public final b f15882a;

        /* renamed from: b */
        public int f15883b;

        /* renamed from: c */
        public int f15884c;

        /* renamed from: d */
        public Bitmap.Config f15885d;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5456n
        /* renamed from: a */
        public void mo17705a() {
            this.f15882a.m17711c(this);
        }

        /* renamed from: b */
        public void m17706b(int i11, int i12, Bitmap.Config config) {
            this.f15883b = i11;
            this.f15884c = i12;
            this.f15885d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f15883b == aVar.f15883b && this.f15884c == aVar.f15884c && this.f15885d == aVar.f15885d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i11 = ((this.f15883b * 31) + this.f15884c) * 31;
            Bitmap.Config config = this.f15885d;
            return i11 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C5445c.m17698e(this.f15883b, this.f15884c, this.f15885d);
        }

        public a(b bVar) {
            this.f15882a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c$b */
    public static class b extends AbstractC5446d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC5446d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo17707a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m17709e(int i11, int i12, Bitmap.Config config) {
            a aVarM17710b = m17710b();
            aVarM17710b.m17706b(i11, i12, config);
            return aVarM17710b;
        }
    }

    /* renamed from: e */
    public static String m17698e(int i11, int i12, Bitmap.Config config) {
        return "[" + i11 + "x" + i12 + "], " + config;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: d */
    public void mo17703d(Bitmap bitmap) {
        this.f15881b.m17726d(this.f15880a.m17709e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: f */
    public Bitmap mo17704f(int i11, int i12, Bitmap.Config config) {
        return this.f15881b.m17723a(this.f15880a.m17709e(i11, i12, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    public Bitmap removeLast() {
        return this.f15881b.m17727f();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f15881b;
    }

    /* renamed from: g */
    public static String m17699g(Bitmap bitmap) {
        return m17698e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: a */
    public String mo17700a(int i11, int i12, Bitmap.Config config) {
        return m17698e(i11, i12, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: b */
    public int mo17701b(Bitmap bitmap) {
        return C3116n.m5091h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5455m
    /* renamed from: c */
    public String mo17702c(Bitmap bitmap) {
        return m17699g(bitmap);
    }
}
