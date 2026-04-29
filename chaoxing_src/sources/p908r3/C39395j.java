package p908r3;

import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.PreferredColorSpace;
import com.bumptech.glide.load.resource.bitmap.C5506b0;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import p758m3.C37614d;
import p758m3.C37615e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(api = 28)
/* renamed from: r3.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C39395j implements ImageDecoder.OnHeaderDecodedListener {

    /* renamed from: h */
    public static final String f143127h = "ImageDecoder";

    /* renamed from: a */
    public final C5506b0 f143128a = C5506b0.m17968d();

    /* renamed from: b */
    public final int f143129b;

    /* renamed from: c */
    public final int f143130c;

    /* renamed from: d */
    public final DecodeFormat f143131d;

    /* renamed from: e */
    public final DownsampleStrategy f143132e;

    /* renamed from: f */
    public final boolean f143133f;

    /* renamed from: g */
    public final PreferredColorSpace f143134g;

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
        if (this.f143128a.m17977g(this.f143129b, this.f143130c, this.f143133f, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f143131d == DecodeFormat.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new a());
        Size size = imageInfo.getSize();
        int width = this.f143129b;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f143130c;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fMo17939b = this.f143132e.mo17939b(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fMo17939b);
        int iRound2 = Math.round(size.getHeight() * fMo17939b);
        if (Log.isLoggable(f143127h, 2)) {
            Log.v(f143127h, "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fMo17939b);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        PreferredColorSpace preferredColorSpace = this.f143134g;
        if (preferredColorSpace != null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((preferredColorSpace == PreferredColorSpace.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i11 >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }

    public C39395j(int i11, int i12, @NonNull C37615e c37615e) {
        boolean z11;
        this.f143129b = i11;
        this.f143130c = i12;
        this.f143131d = (DecodeFormat) c37615e.m154617c(C5539v.f16294g);
        this.f143132e = (DownsampleStrategy) c37615e.m154617c(DownsampleStrategy.f16178h);
        C37614d<Boolean> c37614d = C5539v.f16298k;
        if (c37615e.m154617c(c37614d) != null && ((Boolean) c37615e.m154617c(c37614d)).booleanValue()) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f143133f = z11;
        this.f143134g = (PreferredColorSpace) c37615e.m154617c(C5539v.f16295h);
    }
}
