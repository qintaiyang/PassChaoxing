package p371v3;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.bumptech.glide.load.C4892a;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;
import p028c4.C2665h;
import p028c4.C2671n;
import p265l3.C6124c;
import p265l3.C6125d;
import p265l3.C6127f;
import p265l3.InterfaceC6122a;
import p275m3.C6226e;
import p275m3.InterfaceC6227f;
import p330r3.C6756l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: v3.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7422a implements InterfaceC6227f<ByteBuffer, GifDrawable> {

    /* renamed from: f */
    public static final String f23092f = "BufferGifDecoder";

    /* renamed from: g */
    public static final a f23093g = new a();

    /* renamed from: h */
    public static final b f23094h = new b();

    /* renamed from: a */
    public final Context f23095a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f23096b;

    /* renamed from: c */
    public final b f23097c;

    /* renamed from: d */
    public final a f23098d;

    /* renamed from: e */
    public final C7423b f23099e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: v3.a$a */
    public static class a {
        /* renamed from: a */
        public InterfaceC6122a m24866a(InterfaceC6122a.a aVar, C6124c c6124c, ByteBuffer byteBuffer, int i9) {
            return new C6127f(aVar, c6124c, byteBuffer, i9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @VisibleForTesting
    /* renamed from: v3.a$b */
    public static class b {

        /* renamed from: a */
        public final Queue<C6125d> f23100a = C2671n.m2158f(0);

        /* renamed from: a */
        public synchronized C6125d m24867a(ByteBuffer byteBuffer) {
            C6125d c6125dPoll;
            try {
                c6125dPoll = this.f23100a.poll();
                if (c6125dPoll == null) {
                    c6125dPoll = new C6125d();
                }
            } catch (Throwable th) {
                throw th;
            }
            return c6125dPoll.m20582q(byteBuffer);
        }

        /* renamed from: b */
        public synchronized void m24868b(C6125d c6125d) {
            c6125d.m20566a();
            this.f23100a.offer(c6125d);
        }
    }

    public C7422a(Context context) {
        this(context, ComponentCallbacks2C4877c.m14090e(context).m14110n().m14057g(), ComponentCallbacks2C4877c.m14090e(context).m14106h(), ComponentCallbacks2C4877c.m14090e(context).m14105g());
    }

    @Nullable
    /* renamed from: c */
    public final C7425d m24863c(ByteBuffer byteBuffer, int i9, int i10, C6125d c6125d, C6226e c6226e) {
        StringBuilder sb;
        long jM2131b = C2665h.m2131b();
        try {
            C6124c c6124cM20569d = c6125d.m20569d();
            if (c6124cM20569d.m20563b() > 0 && c6124cM20569d.m20564c() == 0) {
                Bitmap.Config config = c6226e.m20708c(C7428g.f23106a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                InterfaceC6122a interfaceC6122aM24866a = this.f23098d.m24866a(this.f23099e, c6124cM20569d, byteBuffer, m24862e(c6124cM20569d, i9, i10));
                interfaceC6122aM24866a.mo20543b(config);
                interfaceC6122aM24866a.advance();
                Bitmap nextFrame = interfaceC6122aM24866a.getNextFrame();
                if (nextFrame == null) {
                    if (Log.isLoggable(f23092f, 2)) {
                        sb = new StringBuilder();
                    }
                    return null;
                }
                C7425d c7425d = new C7425d(new GifDrawable(this.f23095a, interfaceC6122aM24866a, C6756l.m22188c(), i9, i10, nextFrame));
                if (Log.isLoggable(f23092f, 2)) {
                    Log.v(f23092f, "Decoded GIF from stream in " + C2665h.m2130a(jM2131b));
                }
                return c7425d;
            }
            if (!Log.isLoggable(f23092f, 2)) {
                return null;
            }
            sb = new StringBuilder();
            sb.append("Decoded GIF from stream in ");
            sb.append(C2665h.m2130a(jM2131b));
            Log.v(f23092f, sb.toString());
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable(f23092f, 2)) {
                Log.v(f23092f, "Decoded GIF from stream in " + C2665h.m2130a(jM2131b));
            }
            throw th;
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public C7425d mo14685b(@NonNull ByteBuffer byteBuffer, int i9, int i10, @NonNull C6226e c6226e) {
        C6125d c6125dM24867a = this.f23097c.m24867a(byteBuffer);
        try {
            return m24863c(byteBuffer, i9, i10, c6125dM24867a, c6226e);
        } finally {
            this.f23097c.m24868b(c6125dM24867a);
        }
    }

    @Override // p275m3.InterfaceC6227f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean mo14684a(@NonNull ByteBuffer byteBuffer, @NonNull C6226e c6226e) throws IOException {
        return !((Boolean) c6226e.m20708c(C7428g.f23107b)).booleanValue() && C4892a.m14347g(this.f23096b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: e */
    public static int m24862e(C6124c c6124c, int i9, int i10) {
        int iHighestOneBit;
        int iMin = Math.min(c6124c.m20562a() / i10, c6124c.m20565d() / i9);
        if (iMin == 0) {
            iHighestOneBit = 0;
        } else {
            iHighestOneBit = Integer.highestOneBit(iMin);
        }
        int iMax = Math.max(1, iHighestOneBit);
        if (Log.isLoggable(f23092f, 2) && iMax > 1) {
            Log.v(f23092f, "Downsampling GIF, sampleSize: " + iMax + ", target dimens: [" + i9 + "x" + i10 + "], actual dimens: [" + c6124c.m20565d() + "x" + c6124c.m20562a() + "]");
        }
        return iMax;
    }

    public C7422a(Context context, List<ImageHeaderParser> list, InterfaceC4921e interfaceC4921e, InterfaceC4918b interfaceC4918b) {
        this(context, list, interfaceC4921e, interfaceC4918b, f23094h, f23093g);
    }

    @VisibleForTesting
    public C7422a(Context context, List<ImageHeaderParser> list, InterfaceC4921e interfaceC4921e, InterfaceC4918b interfaceC4918b, b bVar, a aVar) {
        this.f23095a = context.getApplicationContext();
        this.f23096b = list;
        this.f23098d = aVar;
        this.f23099e = new C7423b(interfaceC4921e, interfaceC4918b);
        this.f23097c = bVar;
    }
}
