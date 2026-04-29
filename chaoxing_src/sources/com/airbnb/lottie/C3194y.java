package com.airbnb.lottie;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import p212g0.InterfaceC5886d;
import p212g0.InterfaceC5887e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3194y {

    /* renamed from: a */
    @Nullable
    public final InterfaceC5887e f5605a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC5886d f5606b;

    /* renamed from: c */
    public final boolean f5607c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.y$b */
    public static final class b {

        /* renamed from: a */
        @Nullable
        public InterfaceC5887e f5608a;

        /* renamed from: b */
        @Nullable
        public InterfaceC5886d f5609b;

        /* renamed from: c */
        public boolean f5610c = false;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.y$b$a */
        public class a implements InterfaceC5886d {

            /* renamed from: a */
            public final /* synthetic */ File f5611a;

            public a(File file) {
                this.f5611a = file;
            }

            @Override // p212g0.InterfaceC5886d
            @NonNull
            public File getCacheDir() {
                if (this.f5611a.isDirectory()) {
                    return this.f5611a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.y$b$b, reason: collision with other inner class name */
        public class C7973b implements InterfaceC5886d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC5886d f5613a;

            public C7973b(InterfaceC5886d interfaceC5886d) {
                this.f5613a = interfaceC5886d;
            }

            @Override // p212g0.InterfaceC5886d
            @NonNull
            public File getCacheDir() {
                File cacheDir = this.f5613a.getCacheDir();
                if (cacheDir.isDirectory()) {
                    return cacheDir;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        @NonNull
        /* renamed from: a */
        public C3194y m6351a() {
            return new C3194y(this.f5608a, this.f5609b, this.f5610c);
        }

        @NonNull
        /* renamed from: b */
        public b m6352b(boolean z9) {
            this.f5610c = z9;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public b m6353c(@NonNull File file) {
            if (this.f5609b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f5609b = new a(file);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public b m6354d(@NonNull InterfaceC5886d interfaceC5886d) {
            if (this.f5609b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f5609b = new C7973b(interfaceC5886d);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public b m6355e(@NonNull InterfaceC5887e interfaceC5887e) {
            this.f5608a = interfaceC5887e;
            return this;
        }
    }

    public C3194y(@Nullable InterfaceC5887e interfaceC5887e, @Nullable InterfaceC5886d interfaceC5886d, boolean z9) {
        this.f5605a = interfaceC5887e;
        this.f5606b = interfaceC5886d;
        this.f5607c = z9;
    }
}
