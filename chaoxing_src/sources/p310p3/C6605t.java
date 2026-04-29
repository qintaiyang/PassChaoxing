package p310p3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import p275m3.C6226e;
import p275m3.InterfaceC6222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6605t implements InterfaceC6222a<InputStream> {

    /* renamed from: b */
    public static final String f19973b = "StreamEncoder";

    /* renamed from: a */
    public final InterfaceC4918b f19974a;

    @Override // p275m3.InterfaceC6222a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14695a(@NonNull InputStream inputStream, @NonNull File file, @NonNull C6226e c6226e) throws Throwable {
        byte[] bArr = (byte[]) this.f19974a.mo14425c(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i9 = inputStream.read(bArr);
                        if (i9 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i9);
                    } catch (IOException e10) {
                        e = e10;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable(f19973b, 3)) {
                            Log.d(f19973b, "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f19974a.put(bArr);
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f19974a.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f19974a.put(bArr);
                return true;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        }
    }

    public C6605t(InterfaceC4918b interfaceC4918b) {
        this.f19974a = interfaceC4918b;
    }
}
