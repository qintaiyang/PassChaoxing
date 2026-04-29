package p1007v3;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.load.C5418a;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p058c4.C3110h;
import p058c4.C3116n;
import p732l3.C37312c;
import p732l3.C37313d;
import p732l3.C37315f;
import p732l3.InterfaceC37310a;
import p758m3.C37615e;
import p758m3.InterfaceC37616f;
import p908r3.C39397l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C40626a implements InterfaceC37616f<ByteBuffer, GifDrawable> {

    /* renamed from: f */
    public static final String f148201f = "BufferGifDecoder";

    /* renamed from: g */
    public static final a f148202g = new a();

    /* renamed from: h */
    public static final b f148203h = new b();

    /* renamed from: a */
    public final Context f148204a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f148205b;

    /* renamed from: c */
    public final b f148206c;

    /* renamed from: d */
    public final a f148207d;

    /* renamed from: e */
    public final C40627b f148208e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: v3.a$a */
    public static class a {
        /* renamed from: a */
        public InterfaceC37310a m165305a(InterfaceC37310a.a aVar, C37312c c37312c, ByteBuffer byteBuffer, int i11) {
            return new C37315f(aVar, c37312c, byteBuffer, i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: v3.a$b */
    public static class b {

        /* renamed from: a */
        public final Queue<C37313d> f148209a = C3116n.m5089f(0);

        /* renamed from: a */
        public synchronized C37313d m165306a(ByteBuffer byteBuffer) {
            C37313d c37313dPoll;
            try {
                c37313dPoll = this.f148209a.poll();
                if (c37313dPoll == null) {
                    c37313dPoll = new C37313d();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return c37313dPoll.m153551q(byteBuffer);
        }

        /* renamed from: b */
        public synchronized void m165307b(C37313d c37313d) {
            c37313d.m153535a();
            this.f148209a.offer(c37313d);
        }
    }

    public C40626a(Context context) {
        this(context, ComponentCallbacks2C5403c.m17360e(context).m17380n().m17327g(), ComponentCallbacks2C5403c.m17360e(context).m17376h(), ComponentCallbacks2C5403c.m17360e(context).m17375g());
    }

    @Nullable
    /* renamed from: c */
    public final C40629d m165302c(ByteBuffer byteBuffer, int i11, int i12, C37313d c37313d, C37615e c37615e) {
        StringBuilder sb2;
        long jM5062b = C3110h.m5062b();
        try {
            C37312c c37312cM153538d = c37313d.m153538d();
            if (c37312cM153538d.m153532b() > 0 && c37312cM153538d.m153533c() == 0) {
                Bitmap.Config config = c37615e.m154617c(C40632g.f148215a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC37310a interfaceC37310aM165305a = this.f148207d.m165305a(this.f148208e, c37312cM153538d, byteBuffer, m165301e(c37312cM153538d, i11, i12));
                interfaceC37310aM165305a.mo153512b(config);
                interfaceC37310aM165305a.advance();
                Bitmap nextFrame = interfaceC37310aM165305a.getNextFrame();
                if (nextFrame == null) {
                    if (Log.isLoggable(f148201f, 2)) {
                        sb2 = new StringBuilder();
                    }
                    return null;
                }
                C40629d c40629d = new C40629d(new GifDrawable(this.f148204a, interfaceC37310aM165305a, C39397l.m160183c(), i11, i12, nextFrame));
                if (Log.isLoggable(f148201f, 2)) {
                    Log.v(f148201f, "Decoded GIF from stream in " + C3110h.m5061a(jM5062b));
                }
                return c40629d;
            }
            if (!Log.isLoggable(f148201f, 2)) {
                return null;
            }
            sb2 = new StringBuilder();
            sb2.append("Decoded GIF from stream in ");
            sb2.append(C3110h.m5061a(jM5062b));
            Log.v(f148201f, sb2.toString());
            return null;
        } catch (Throwable th2) {
            if (Log.isLoggable(f148201f, 2)) {
                Log.v(f148201f, "Decoded GIF from stream in " + C3110h.m5061a(jM5062b));
            }
            throw th2;
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C40629d mo17955b(@NonNull ByteBuffer byteBuffer, int i11, int i12, @NonNull C37615e c37615e) {
        C37313d c37313dM165306a = this.f148206c.m165306a(byteBuffer);
        try {
            return m165302c(byteBuffer, i11, i12, c37313dM165306a, c37615e);
        } finally {
            this.f148206c.m165307b(c37313dM165306a);
        }
    }

    @Override // p758m3.InterfaceC37616f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo17954a(@NonNull ByteBuffer byteBuffer, @NonNull C37615e c37615e) throws IOException {
        return !((Boolean) c37615e.m154617c(C40632g.f148216b)).booleanValue() && C5418a.m17617g(this.f148205b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: e */
    public static int m165301e(C37312c c37312c, int i11, int i12) {
        int iHighestOneBit;
        int iMin = Math.min(c37312c.m153531a() / i12, c37312c.m153534d() / i11);
        if (iMin == 0) {
            iHighestOneBit = 0;
        } else {
            iHighestOneBit = Integer.highestOneBit(iMin);
        }
        int iMax = Math.max(1, iHighestOneBit);
        if (Log.isLoggable(f148201f, 2) && iMax > 1) {
            Log.v(f148201f, "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i11 + "x" + i12 + "], actual dimens: [" + c37312c.m153534d() + "x" + c37312c.m153531a() + "]");
        }
        return iMax;
    }

    public C40626a(Context context, List<ImageHeaderParser> list, InterfaceC5447e interfaceC5447e, InterfaceC5444b interfaceC5444b) {
        this(context, list, interfaceC5447e, interfaceC5444b, f148203h, f148202g);
    }

    @VisibleForTesting
    public C40626a(Context context, List<ImageHeaderParser> list, InterfaceC5447e interfaceC5447e, InterfaceC5444b interfaceC5444b, b bVar, a aVar) {
        this.f148204a = context.getApplicationContext();
        this.f148205b = list;
        this.f148207d = aVar;
        this.f148208e = new C40627b(interfaceC5447e, interfaceC5444b);
        this.f148206c = bVar;
    }
}
