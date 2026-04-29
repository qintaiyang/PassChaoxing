package p295o3;

import android.content.Context;
import java.io.File;
import p295o3.C6318d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6322h extends C6318d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.h$a */
    public class a implements C6318d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f19505a;

        /* renamed from: b */
        public final /* synthetic */ String f19506b;

        public a(Context context, String str) {
            this.f19505a = context;
            this.f19506b = str;
        }

        @Override // p295o3.C6318d.c
        /* renamed from: a */
        public File mo21078a() {
            File cacheDir = this.f19505a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f19506b != null ? new File(cacheDir, this.f19506b) : cacheDir;
        }
    }

    public C6322h(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C6322h(Context context, long j9) {
        this(context, "image_manager_disk_cache", j9);
    }

    public C6322h(Context context, String str, long j9) {
        super(new a(context, str), j9);
    }
}
