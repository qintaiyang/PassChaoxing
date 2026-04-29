package p663iv;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import p635hv.InterfaceC33698b;
import p663iv.InterfaceC34961a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: iv.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C34963c implements InterfaceC34961a {

    /* renamed from: b */
    public static final String f132320b = "c";

    /* renamed from: a */
    public FileDescriptor f132321a;

    @Override // p663iv.InterfaceC34961a
    @NonNull
    /* renamed from: a */
    public FileDescriptor mo138866a() {
        return this.f132321a;
    }

    public C34963c(@NonNull String str, @NonNull InterfaceC33698b interfaceC33698b, @NonNull InterfaceC34961a.a aVar) {
        try {
            try {
                this.f132321a = new FileInputStream(new File(str)).getFD();
            } catch (IOException e11) {
                interfaceC33698b.error(f132320b, "Unable to read input file", e11);
                aVar.mo103813a(e11);
            }
        } catch (FileNotFoundException e12) {
            interfaceC33698b.error(f132320b, "Unable to find file", e12);
            aVar.mo103813a(e12);
        }
    }
}
