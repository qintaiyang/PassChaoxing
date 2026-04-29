package u10;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import j10.InterfaceC35026a;
import java.io.IOException;
import l00.C37291c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: u10.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC40416f {
    /* renamed from: a */
    public static int m164287a(Surface surface, final String str, final InterfaceC35026a interfaceC35026a, final Bitmap bitmap, final Handler handler) {
        if (Build.VERSION.SDK_INT >= 24) {
            PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: u10.d
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i11) {
                    AbstractC40416f.m164289c(handler, bitmap, str, interfaceC35026a, i11);
                }
            }, handler);
            return 0;
        }
        C37291c.m153268j("RKCloudSurfaceUtils", "takeScreenshot--: Build.VERSION.SDK_INT  < Build.VERSION_CODES.N");
        interfaceC35026a.mo139049a(0, 0, -1);
        return -1;
    }

    /* renamed from: c */
    public static /* synthetic */ void m164289c(Handler handler, final Bitmap bitmap, final String str, final InterfaceC35026a interfaceC35026a, int i11) {
        C37291c.m153262d("RKCloudSurfaceUtils", "takeScreenshot --onPixelCopyFinished--: copyResult==" + i11);
        if (i11 == 0) {
            handler.post(new Runnable() { // from class: u10.e
                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    AbstractC40412b.m164283f(bitmap, str, interfaceC35026a);
                }
            });
        } else {
            interfaceC35026a.mo139049a(0, 0, i11 * (-1));
        }
    }
}
