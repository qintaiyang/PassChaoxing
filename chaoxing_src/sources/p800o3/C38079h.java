package p800o3;

import android.content.Context;
import java.io.File;
import p800o3.C38075d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38079h extends C38075d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.h$a */
    public class a implements C38075d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f140626a;

        /* renamed from: b */
        public final /* synthetic */ String f140627b;

        public a(Context context, String str) {
            this.f140626a = context;
            this.f140627b = str;
        }

        @Override // p800o3.C38075d.c
        /* renamed from: a */
        public File mo156781a() {
            File cacheDir = this.f140626a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f140627b != null ? new File(cacheDir, this.f140627b) : cacheDir;
        }
    }

    public C38079h(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C38079h(Context context, long j11) {
        this(context, "image_manager_disk_cache", j11);
    }

    public C38079h(Context context, String str, long j11) {
        super(new a(context, str), j11);
    }
}
