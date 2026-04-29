package p849p3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import p758m3.C37615e;
import p849p3.InterfaceC38890n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38895s<Data> implements InterfaceC38890n<Integer, Data> {

    /* renamed from: c */
    public static final String f141866c = "ResourceLoader";

    /* renamed from: a */
    public final InterfaceC38890n<Uri, Data> f141867a;

    /* renamed from: b */
    public final Resources f141868b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$a */
    public static final class a implements InterfaceC38891o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        public final Resources f141869a;

        @Override // p849p3.InterfaceC38891o
        /* renamed from: b */
        public InterfaceC38890n<Integer, AssetFileDescriptor> mo105584b(C38894r c38894r) {
            return new C38895s(this.f141869a, c38894r.m158826d(Uri.class, AssetFileDescriptor.class));
        }

        public a(Resources resources) {
            this.f141869a = resources;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$b */
    public static class b implements InterfaceC38891o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        public final Resources f141870a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Integer, ParcelFileDescriptor> mo105584b(C38894r c38894r) {
            return new C38895s(this.f141870a, c38894r.m158826d(Uri.class, ParcelFileDescriptor.class));
        }

        public b(Resources resources) {
            this.f141870a = resources;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$c */
    public static class c implements InterfaceC38891o<Integer, InputStream> {

        /* renamed from: a */
        public final Resources f141871a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Integer, InputStream> mo105584b(C38894r c38894r) {
            return new C38895s(this.f141871a, c38894r.m158826d(Uri.class, InputStream.class));
        }

        public c(Resources resources) {
            this.f141871a = resources;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$d */
    public static class d implements InterfaceC38891o<Integer, Uri> {

        /* renamed from: a */
        public final Resources f141872a;

        @Override // p849p3.InterfaceC38891o
        @NonNull
        /* renamed from: b */
        public InterfaceC38890n<Integer, Uri> mo105584b(C38894r c38894r) {
            return new C38895s(this.f141872a, C38898v.m158844c());
        }

        public d(Resources resources) {
            this.f141872a = resources;
        }

        @Override // p849p3.InterfaceC38891o
        /* renamed from: c */
        public void mo105585c() {
        }
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo105580b(@NonNull Integer num) {
        return true;
    }

    @Nullable
    /* renamed from: d */
    public final Uri m158837d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f141868b.getResourcePackageName(num.intValue()) + '/' + this.f141868b.getResourceTypeName(num.intValue()) + '/' + this.f141868b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e11) {
            if (!Log.isLoggable(f141866c, 5)) {
                return null;
            }
            Log.w(f141866c, "Received invalid resource id: " + num, e11);
            return null;
        }
    }

    public C38895s(Resources resources, InterfaceC38890n<Uri, Data> interfaceC38890n) {
        this.f141868b = resources;
        this.f141867a = interfaceC38890n;
    }

    @Override // p849p3.InterfaceC38890n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC38890n.a<Data> mo105579a(@NonNull Integer num, int i11, int i12, @NonNull C37615e c37615e) {
        Uri uriM158837d = m158837d(num);
        if (uriM158837d == null) {
            return null;
        }
        return this.f141867a.mo105579a(uriM158837d, i11, i12, c37615e);
    }
}
