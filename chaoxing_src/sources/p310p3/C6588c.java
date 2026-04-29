package p310p3;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import p028c4.C2658a;
import p275m3.C6226e;
import p275m3.InterfaceC6222a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: p3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C6588c implements InterfaceC6222a<ByteBuffer> {

    /* renamed from: a */
    public static final String f19893a = "ByteBufferEncoder";

    @Override // p275m3.InterfaceC6222a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14695a(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull C6226e c6226e) throws Throwable {
        try {
            C2658a.m2108f(byteBuffer, file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable(f19893a, 3)) {
                Log.d(f19893a, "Failed to write data", e10);
                return false;
            }
            return false;
        }
    }
}
