package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import androidx.annotation.VisibleForTesting;
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4919c implements InterfaceC4929m {

    /* renamed from: a */
    public final b f14153a = new b();

    /* renamed from: b */
    public final C4924h<a, Bitmap> f14154b = new C4924h<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c$a */
    public static class a implements InterfaceC4930n {

        /* renamed from: a */
        public final b f14155a;

        /* renamed from: b */
        public int f14156b;

        /* renamed from: c */
        public int f14157c;

        /* renamed from: d */
        public Bitmap.Config f14158d;

        @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4930n
        /* renamed from: a */
        public void mo14435a() {
            this.f14155a.m14441c(this);
        }

        /* renamed from: b */
        public void m14436b(int i9, int i10, Bitmap.Config config) {
            this.f14156b = i9;
            this.f14157c = i10;
            this.f14158d = config;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f14156b == aVar.f14156b && this.f14157c == aVar.f14157c && this.f14158d == aVar.f14158d) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i9 = ((this.f14156b * 31) + this.f14157c) * 31;
            Bitmap.Config config = this.f14158d;
            return i9 + (config != null ? config.hashCode() : 0);
        }

        public String toString() {
            return C4919c.m14428e(this.f14156b, this.f14157c, this.f14158d);
        }

        public a(b bVar) {
            this.f14155a = bVar;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.engine.bitmap_recycle.c$b */
    public static class b extends AbstractC4920d<a> {
        @Override // com.bumptech.glide.load.engine.bitmap_recycle.AbstractC4920d
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public a mo14437a() {
            return new a(this);
        }

        /* renamed from: e */
        public a m14439e(int i9, int i10, Bitmap.Config config) {
            a aVarM14440b = m14440b();
            aVarM14440b.m14436b(i9, i10, config);
            return aVarM14440b;
        }
    }

    /* renamed from: e */
    public static String m14428e(int i9, int i10, Bitmap.Config config) {
        return "[" + i9 + "x" + i10 + "], " + config;
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: d */
    public void mo14433d(Bitmap bitmap) {
        this.f14154b.m14456d(this.f14153a.m14439e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig()), bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: f */
    public Bitmap mo14434f(int i9, int i10, Bitmap.Config config) {
        return this.f14154b.m14453a(this.f14153a.m14439e(i9, i10, config));
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    public Bitmap removeLast() {
        return this.f14154b.m14457f();
    }

    public String toString() {
        return "AttributeStrategy:\n  " + this.f14154b;
    }

    /* renamed from: g */
    public static String m14429g(Bitmap bitmap) {
        return m14428e(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: a */
    public String mo14430a(int i9, int i10, Bitmap.Config config) {
        return m14428e(i9, i10, config);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: b */
    public int mo14431b(Bitmap bitmap) {
        return C2671n.m2160h(bitmap);
    }

    @Override // com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4929m
    /* renamed from: c */
    public String mo14432c(Bitmap bitmap) {
        return m14429g(bitmap);
    }
}
