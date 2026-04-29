package p1007v3;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.InterfaceC5482s;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.IOException;
import p058c4.C3103a;
import p758m3.C37615e;
import p758m3.InterfaceC37617g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40628c implements InterfaceC37617g<GifDrawable> {

    /* renamed from: a */
    public static final String f148212a = "GifEncoder";

    @Override // p758m3.InterfaceC37617g
    @NonNull
    /* renamed from: b */
    public EncodeStrategy mo17966b(@NonNull C37615e c37615e) {
        return EncodeStrategy.SOURCE;
    }

    @Override // p758m3.InterfaceC37611a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo17965a(@NonNull InterfaceC5482s<GifDrawable> interfaceC5482s, @NonNull File file, @NonNull C37615e c37615e) throws Throwable {
        try {
            C3103a.m5039f(interfaceC5482s.get().m18092c(), file);
            return true;
        } catch (IOException e11) {
            if (Log.isLoggable(f148212a, 5)) {
                Log.w(f148212a, "Failed to encode GIF drawable data", e11);
                return false;
            }
            return false;
        }
    }
}
