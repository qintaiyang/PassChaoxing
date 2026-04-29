package p849p3;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p058c4.C3103a;
import p758m3.C37615e;
import p758m3.InterfaceC37611a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C38879c implements InterfaceC37611a<ByteBuffer> {

    /* renamed from: a */
    public static final String f141793a = "ByteBufferEncoder";

    @Override // p758m3.InterfaceC37611a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo17965a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull C37615e c37615e) throws Throwable {
        try {
            C3103a.m5039f(byteBuffer, file);
            return true;
        } catch (IOException e11) {
            if (Log.isLoggable(f141793a, 3)) {
                Log.d(f141793a, "Failed to write data", e11);
                return false;
            }
            return false;
        }
    }
}
