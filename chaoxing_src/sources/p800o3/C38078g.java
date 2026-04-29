package p800o3;

import android.content.Context;
import androidx.annotation.Nullable;
import java.io.File;
import p800o3.C38075d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38078g extends C38075d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.g$a */
    public class a implements C38075d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f140624a;

        /* renamed from: b */
        public final /* synthetic */ String f140625b;

        public a(Context context, String str) {
            this.f140624a = context;
            this.f140625b = str;
        }

        @Nullable
        /* renamed from: b */
        public final File m156786b() {
            File cacheDir = this.f140624a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f140625b != null ? new File(cacheDir, this.f140625b) : cacheDir;
        }

        @Override // p800o3.C38075d.c
        /* renamed from: a */
        public File mo156781a() {
            File externalCacheDir;
            File fileM156786b = m156786b();
            if ((fileM156786b == null || !fileM156786b.exists()) && (externalCacheDir = this.f140624a.getExternalCacheDir()) != null && externalCacheDir.canWrite()) {
                if (this.f140625b != null) {
                    return new File(externalCacheDir, this.f140625b);
                }
                return externalCacheDir;
            }
            return fileM156786b;
        }
    }

    public C38078g(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C38078g(Context context, long j11) {
        this(context, "image_manager_disk_cache", j11);
    }

    public C38078g(Context context, String str, long j11) {
        super(new a(context, str), j11);
    }
}
