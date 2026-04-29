package p663iv;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import java.io.FileDescriptor;
import java.io.FileNotFoundException;
import p635hv.InterfaceC33698b;
import p663iv.InterfaceC34961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iv.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34964d implements InterfaceC34961a {

    /* renamed from: b */
    public static final String f132322b = "d";

    /* renamed from: a */
    public FileDescriptor f132323a;

    @Override // p663iv.InterfaceC34961a
    @NonNull
    /* renamed from: a */
    public FileDescriptor mo138866a() {
        return this.f132323a;
    }

    public C34964d(@NonNull Uri uri, @NonNull Context context, @NonNull InterfaceC33698b interfaceC33698b, @NonNull InterfaceC34961a.a aVar) {
        try {
            this.f132323a = context.getContentResolver().openFileDescriptor(uri, "r").getFileDescriptor();
        } catch (FileNotFoundException e11) {
            interfaceC33698b.error(f132322b, "Unable to find file", e11);
            aVar.mo103813a(e11);
        }
    }
}
