package p330r3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.C4980b0;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p275m3.C6225d;
import p275m3.C6226e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: r3.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6754j implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: h */
    public static final String f20306h = "ImageDecoder";

    /* renamed from: a */
    public final C4980b0 f20307a = C4980b0.m14698d();

    /* renamed from: b */
    public final int f20308b;

    /* renamed from: c */
    public final int f20309c;

    /* renamed from: d */
    public final DecodeFormat f20310d;

    /* renamed from: e */
    public final DownsampleStrategy f20311e;

    /* renamed from: f */
    public final boolean f20312f;

    /* renamed from: g */
    public final PreferredColorSpace f20313g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: r3.j$a */
    public class a implements ImageDecoder.OnPartialImageListener {
        @Override // android.graphics.ImageDecoder.OnPartialImageListener
        public boolean onPartialImage(@NonNull ImageDecoder.DecodeException decodeException) {
            return false;
        }

        public a() {
        }
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public void onHeaderDecoded(@NonNull ImageDecoder imageDecoder, @NonNull ImageDecoder.ImageInfo imageInfo, @NonNull ImageDecoder.Source source) {
        if (this.f20307a.m14707g(this.f20308b, this.f20309c, this.f20312f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f20310d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f20308b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f20309c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo14669b = this.f20311e.mo14669b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo14669b);
        int iRound2 = Math.round(size.getHeight() * fMo14669b);
        if (Log.isLoggable(f20306h, 2)) {
            Log.v(f20306h, "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fMo14669b);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f20313g;
        if (preferredColorSpace != null) {
            int i9 = Build.VERSION.SDK_INT;
            if (i9 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i9 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    public C6754j(int i9, int i10, @NonNull C6226e c6226e) {
        boolean z9;
        this.f20308b = i9;
        this.f20309c = i10;
        this.f20310d = (DecodeFormat) c6226e.m20708c(C5013v.f14567g);
        this.f20311e = (DownsampleStrategy) c6226e.m20708c(DownsampleStrategy.f14451h);
        C6225d<Boolean> c6225d = C5013v.f14571k;
        if (c6226e.m20708c(c6225d) != null && ((Boolean) c6226e.m20708c(c6225d)).booleanValue()) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f20312f = z9;
        this.f20313g = (PreferredColorSpace) c6226e.m20708c(C5013v.f14568h);
    }
}
