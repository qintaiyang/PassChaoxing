package p371v3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC4956s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;
import p028c4.C2658a;
import p275m3.C6226e;
import p275m3.InterfaceC6228g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7424c implements InterfaceC6228g<GifDrawable> {

    /* renamed from: a */
    public static final String f23103a = "GifEncoder";

    @Override // p275m3.InterfaceC6228g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo14696b(@NonNull C6226e c6226e) {
        return EncodeStrategy.SOURCE;
    }

    @Override // p275m3.InterfaceC6222a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo14695a(@NonNull InterfaceC4956s<GifDrawable> interfaceC4956s, @NonNull File file, @NonNull C6226e c6226e) throws Throwable {
        try {
            C2658a.m2108f(interfaceC4956s.get().m14822c(), file);
            return true;
        } catch (IOException e10) {
            if (Log.isLoggable(f23103a, 5)) {
                Log.w(f23103a, "Failed to encode GIF drawable data", e10);
                return false;
            }
            return false;
        }
    }
}
