package p295o3;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.File;
import p295o3.C6318d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6321g extends C6318d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.g$a */
    public class a implements C6318d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f19503a;

        /* renamed from: b */
        public final /* synthetic */ String f19504b;

        public a(Context context, String str) {
            this.f19503a = context;
            this.f19504b = str;
        }

        @Nullable
        /* renamed from: b */
        public final File m21083b() {
            File cacheDir = this.f19503a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f19504b != null ? new File(cacheDir, this.f19504b) : cacheDir;
        }

        @Override // p295o3.C6318d.c
        /* renamed from: a */
        public File mo21078a() {
            File externalCacheDir;
            File fileM21083b = m21083b();
            if ((fileM21083b == null || !fileM21083b.exists()) && (externalCacheDir = this.f19503a.getExternalCacheDir()) != null && externalCacheDir.canWrite()) {
                if (this.f19504b != null) {
                    return new File(externalCacheDir, this.f19504b);
                }
                return externalCacheDir;
            }
            return fileM21083b;
        }
    }

    public C6321g(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C6321g(Context context, long j9) {
        this(context, "image_manager_disk_cache", j9);
    }

    public C6321g(Context context, String str, long j9) {
        super(new a(context, str), j9);
    }
}
