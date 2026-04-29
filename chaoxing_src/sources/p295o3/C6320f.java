package p295o3;

import android.content.Context;
import java.io.File;
import p295o3.C6318d;
import p295o3.InterfaceC6315a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* renamed from: o3.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6320f extends C6318d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.f$a */
    public class a implements C6318d.c {

        /* renamed from: a */
        public final /* synthetic */ Context f19501a;

        /* renamed from: b */
        public final /* synthetic */ String f19502b;

        public a(Context context, String str) {
            this.f19501a = context;
            this.f19502b = str;
        }

        @Override // p295o3.C6318d.c
        /* renamed from: a */
        public File mo21078a() {
            File externalCacheDir = this.f19501a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            return this.f19502b != null ? new File(externalCacheDir, this.f19502b) : externalCacheDir;
        }
    }

    public C6320f(Context context) {
        this(context, "image_manager_disk_cache", InterfaceC6315a.a.f19479a);
    }

    public C6320f(Context context, int i9) {
        this(context, "image_manager_disk_cache", i9);
    }

    public C6320f(Context context, String str, int i9) {
        super(new a(context, str), i9);
    }
}
