package p800o3;

import android.content.Context;
import java.io.File;
import p800o3.C38075d;
import p800o3.InterfaceC38072a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: o3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38077f extends C38075d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.f$a */
    public class a implements C38075d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f140622a;

        /* renamed from: b */
        public final /* synthetic */ String f140623b;

        public a(Context context, String str) {
            this.f140622a = context;
            this.f140623b = str;
        }

        @Override // p800o3.C38075d.c
        /* renamed from: a */
        public File mo156781a() {
            File externalCacheDir = this.f140622a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.f140623b != null ? new File(externalCacheDir, this.f140623b) : externalCacheDir;
        }
    }

    public C38077f(Context context) {
        this(context, "image_manager_disk_cache", InterfaceC38072a.a.f140600a);
    }

    public C38077f(Context context, int i11) {
        this(context, "image_manager_disk_cache", i11);
    }

    public C38077f(Context context, String str, int i11) {
        super(new a(context, str), i11);
    }
}
