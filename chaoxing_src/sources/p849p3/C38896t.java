package p849p3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p758m3.C37615e;
import p758m3.InterfaceC37611a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38896t implements InterfaceC37611a<InputStream> {

    /* renamed from: b */
    public static final String f141873b = "StreamEncoder";

    /* renamed from: a */
    public final InterfaceC5444b f141874a;

    @Override // p758m3.InterfaceC37611a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo17965a(@NonNull InputStream inputStream, @NonNull File file, @NonNull C37615e c37615e) throws Throwable {
        byte[] bArr = (byte[]) this.f141874a.mo17695c(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i11 = inputStream.read(bArr);
                        if (i11 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i11);
                    } catch (IOException e11) {
                        e = e11;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable(f141873b, 3)) {
                            Log.d(f141873b, "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f141874a.put(bArr);
                        return false;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f141874a.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f141874a.put(bArr);
                return true;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e12) {
            e = e12;
        }
    }

    public C38896t(InterfaceC5444b interfaceC5444b) {
        this.f141874a = interfaceC5444b;
    }
}
