package com.airbnb.lottie;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import p592g0.InterfaceC33200d;
import p592g0.InterfaceC33201e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.airbnb.lottie.y */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3719y {

    /* renamed from: a */
    @Nullable
    public final InterfaceC33201e f7332a;

    /* renamed from: b */
    @Nullable
    public final InterfaceC33200d f7333b;

    /* renamed from: c */
    public final boolean f7334c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.y$b */
    public static final class b {

        /* renamed from: a */
        @Nullable
        public InterfaceC33201e f7335a;

        /* renamed from: b */
        @Nullable
        public InterfaceC33200d f7336b;

        /* renamed from: c */
        public boolean f7337c = false;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.y$b$a */
        public class a implements InterfaceC33200d {

            /* renamed from: a */
            public final /* synthetic */ File f7338a;

            public a(File file) {
                this.f7338a = file;
            }

            @Override // p592g0.InterfaceC33200d
            @NonNull
            public File getCacheDir() {
                if (this.f7338a.isDirectory()) {
                    return this.f7338a;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.y$b$b, reason: collision with other inner class name */
        public class C42040b implements InterfaceC33200d {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC33200d f7340a;

            public C42040b(InterfaceC33200d interfaceC33200d) {
                this.f7340a = interfaceC33200d;
            }

            @Override // p592g0.InterfaceC33200d
            @NonNull
            public File getCacheDir() {
                File cacheDir = this.f7340a.getCacheDir();
                if (cacheDir.isDirectory()) {
                    return cacheDir;
                }
                throw new IllegalArgumentException("cache file must be a directory");
            }
        }

        @NonNull
        /* renamed from: a */
        public C3719y m9639a() {
            return new C3719y(this.f7335a, this.f7336b, this.f7337c);
        }

        @NonNull
        /* renamed from: b */
        public b m9640b(boolean z11) {
            this.f7337c = z11;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public b m9641c(@NonNull File file) {
            if (this.f7336b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f7336b = new a(file);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public b m9642d(@NonNull InterfaceC33200d interfaceC33200d) {
            if (this.f7336b != null) {
                throw new IllegalStateException("There is already a cache provider!");
            }
            this.f7336b = new C42040b(interfaceC33200d);
            return this;
        }

        @NonNull
        /* renamed from: e */
        public b m9643e(@NonNull InterfaceC33201e interfaceC33201e) {
            this.f7335a = interfaceC33201e;
            return this;
        }
    }

    public C3719y(@Nullable InterfaceC33201e interfaceC33201e, @Nullable InterfaceC33200d interfaceC33200d, boolean z11) {
        this.f7332a = interfaceC33201e;
        this.f7333b = interfaceC33200d;
        this.f7334c = z11;
    }
}
