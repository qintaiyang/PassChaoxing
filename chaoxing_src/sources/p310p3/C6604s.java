package p310p3;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.InputStream;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6604s<Data> implements InterfaceC6599n<Integer, Data> {

    /* renamed from: c */
    public static final String f19966c = "ResourceLoader";

    /* renamed from: a */
    public final InterfaceC6599n<Uri, Data> f19967a;

    /* renamed from: b */
    public final Resources f19968b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$a */
    public static final class a implements InterfaceC6600o<Integer, AssetFileDescriptor> {

        /* renamed from: a */
        public final Resources f19969a;

        @Override // p310p3.InterfaceC6600o
        /* renamed from: b */
        public InterfaceC6599n<Integer, AssetFileDescriptor> mo21650b(C6603r c6603r) {
            return new C6604s(this.f19969a, c6603r.m21720d(Uri.class, AssetFileDescriptor.class));
        }

        public a(Resources resources) {
            this.f19969a = resources;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$b */
    public static class b implements InterfaceC6600o<Integer, ParcelFileDescriptor> {

        /* renamed from: a */
        public final Resources f19970a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Integer, ParcelFileDescriptor> mo21650b(C6603r c6603r) {
            return new C6604s(this.f19970a, c6603r.m21720d(Uri.class, ParcelFileDescriptor.class));
        }

        public b(Resources resources) {
            this.f19970a = resources;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$c */
    public static class c implements InterfaceC6600o<Integer, InputStream> {

        /* renamed from: a */
        public final Resources f19971a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Integer, InputStream> mo21650b(C6603r c6603r) {
            return new C6604s(this.f19971a, c6603r.m21720d(Uri.class, InputStream.class));
        }

        public c(Resources resources) {
            this.f19971a = resources;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.s$d */
    public static class d implements InterfaceC6600o<Integer, Uri> {

        /* renamed from: a */
        public final Resources f19972a;

        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<Integer, Uri> mo21650b(C6603r c6603r) {
            return new C6604s(this.f19972a, C6607v.m21738c());
        }

        public d(Resources resources) {
            this.f19972a = resources;
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull Integer num) {
        return true;
    }

    @Nullable
    /* renamed from: d */
    public final Uri m21731d(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.f19968b.getResourcePackageName(num.intValue()) + '/' + this.f19968b.getResourceTypeName(num.intValue()) + '/' + this.f19968b.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException e10) {
            if (!Log.isLoggable(f19966c, 5)) {
                return null;
            }
            Log.w(f19966c, "Received invalid resource id: " + num, e10);
            return null;
        }
    }

    public C6604s(Resources resources, InterfaceC6599n<Uri, Data> interfaceC6599n) {
        this.f19968b = resources;
        this.f19967a = interfaceC6599n;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull Integer num, int i9, int i10, @NonNull C6226e c6226e) {
        Uri uriM21731d = m21731d(num);
        if (uriM21731d == null) {
            return null;
        }
        return this.f19967a.mo21645a(uriM21731d, i9, i10, c6226e);
    }
}
