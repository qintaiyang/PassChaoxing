package p310p3;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.InputStream;
import p275m3.C6226e;
import p310p3.InterfaceC6599n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6606u<Data> implements InterfaceC6599n<String, Data> {

    /* renamed from: a */
    public final InterfaceC6599n<Uri, Data> f19975a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$a */
    public static final class a implements InterfaceC6600o<String, AssetFileDescriptor> {
        @Override // p310p3.InterfaceC6600o
        /* renamed from: b */
        public InterfaceC6599n<String, AssetFileDescriptor> mo21650b(@NonNull C6603r c6603r) {
            return new C6606u(c6603r.m21720d(Uri.class, AssetFileDescriptor.class));
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$b */
    public static class b implements InterfaceC6600o<String, ParcelFileDescriptor> {
        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<String, ParcelFileDescriptor> mo21650b(@NonNull C6603r c6603r) {
            return new C6606u(c6603r.m21720d(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: p3.u$c */
    public static class c implements InterfaceC6600o<String, InputStream> {
        @Override // p310p3.InterfaceC6600o
        @NonNull
        /* renamed from: b */
        public InterfaceC6599n<String, InputStream> mo21650b(@NonNull C6603r c6603r) {
            return new C6606u(c6603r.m21720d(Uri.class, InputStream.class));
        }

        @Override // p310p3.InterfaceC6600o
        /* renamed from: c */
        public void mo21651c() {
        }
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo21646b(@NonNull String str) {
        return true;
    }

    /* renamed from: f */
    public static Uri m21735f(String str) {
        return Uri.fromFile(new File(str));
    }

    public C6606u(InterfaceC6599n<Uri, Data> interfaceC6599n) {
        this.f19975a = interfaceC6599n;
    }

    @Nullable
    /* renamed from: e */
    public static Uri m21734e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.charAt(0) == '/') {
            return m21735f(str);
        }
        Uri uri = Uri.parse(str);
        if (uri.getScheme() == null) {
            return m21735f(str);
        }
        return uri;
    }

    @Override // p310p3.InterfaceC6599n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC6599n.a<Data> mo21645a(@NonNull String str, int i9, int i10, @NonNull C6226e c6226e) {
        Uri uriM21734e = m21734e(str);
        if (uriM21734e != null && this.f19975a.mo21646b(uriM21734e)) {
            return this.f19975a.mo21645a(uriM21734e, i9, i10, c6226e);
        }
        return null;
    }
}
