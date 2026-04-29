package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.tracing.Trace;
import com.bumptech.glide.C4878d;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C4904k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4918b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC4921e;
import com.bumptech.glide.load.resource.bitmap.C4977a;
import com.bumptech.glide.load.resource.bitmap.C4979b;
import com.bumptech.glide.load.resource.bitmap.C4984d0;
import com.bumptech.glide.load.resource.bitmap.C4985e;
import com.bumptech.glide.load.resource.bitmap.C4988f0;
import com.bumptech.glide.load.resource.bitmap.C4990g0;
import com.bumptech.glide.load.resource.bitmap.C4996j0;
import com.bumptech.glide.load.resource.bitmap.C4997k;
import com.bumptech.glide.load.resource.bitmap.C5000l0;
import com.bumptech.glide.load.resource.bitmap.C5001m;
import com.bumptech.glide.load.resource.bitmap.C5013v;
import com.bumptech.glide.load.resource.bitmap.C5016y;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import p028c4.C2664g;
import p265l3.InterfaceC6122a;
import p275m3.InterfaceC6227f;
import p310p3.C6586a;
import p310p3.C6587b;
import p310p3.C6588c;
import p310p3.C6589d;
import p310p3.C6590e;
import p310p3.C6591f;
import p310p3.C6592g;
import p310p3.C6596k;
import p310p3.C6604s;
import p310p3.C6605t;
import p310p3.C6606u;
import p310p3.C6607v;
import p310p3.C6608w;
import p310p3.C6609x;
import p320q3.C6674b;
import p320q3.C6676d;
import p320q3.C6677e;
import p320q3.C6678f;
import p320q3.C6681i;
import p341s3.C7177a;
import p351t3.C7247g;
import p351t3.C7252l;
import p351t3.C7253m;
import p361u3.C7365a;
import p371v3.C7422a;
import p371v3.C7424c;
import p371v3.C7427f;
import p371v3.C7429h;
import p381w3.C7671a;
import p381w3.C7672b;
import p381w3.C7673c;
import p381w3.C7674d;
import p391x3.AbstractC7745a;
import p391x3.InterfaceC7747c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4887i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.i$a */
    public class a implements C2664g.b<Registry> {

        /* renamed from: a */
        public boolean f14024a;

        /* renamed from: b */
        public final /* synthetic */ ComponentCallbacks2C4877c f14025b;

        /* renamed from: c */
        public final /* synthetic */ List f14026c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC7745a f14027d;

        public a(ComponentCallbacks2C4877c componentCallbacks2C4877c, List list, AbstractC7745a abstractC7745a) {
            this.f14025b = componentCallbacks2C4877c;
            this.f14026c = list;
            this.f14027d = abstractC7745a;
        }

        @Override // p028c4.C2664g.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f14024a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            this.f14024a = true;
            Trace.beginSection("Glide registry");
            try {
                return C4887i.m14243a(this.f14025b, this.f14026c, this.f14027d);
            } finally {
                Trace.endSection();
            }
        }
    }

    /* renamed from: b */
    public static void m14244b(Context context, Registry registry, InterfaceC4921e interfaceC4921e, InterfaceC4918b interfaceC4918b, C4884f c4884f) {
        InterfaceC6227f c4997k;
        InterfaceC6227f c4996j0;
        String str;
        Registry registry2;
        registry.m14070t(new DefaultImageHeaderParser());
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 27) {
            registry.m14070t(new C5016y());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listM14057g = registry.m14057g();
        C7422a c7422a = new C7422a(context, listM14057g, interfaceC4921e, interfaceC4918b);
        InterfaceC6227f<ParcelFileDescriptor, Bitmap> interfaceC6227fM14683l = VideoDecoder.m14683l(interfaceC4921e);
        C5013v c5013v = new C5013v(registry.m14057g(), resources.getDisplayMetrics(), interfaceC4921e, interfaceC4918b);
        if (i9 < 28 || !c4884f.m14216b(C4878d.c.class)) {
            c4997k = new C4997k(c5013v);
            c4996j0 = new C4996j0(c5013v, interfaceC4918b);
        } else {
            c4996j0 = new C4984d0();
            c4997k = new C5001m();
        }
        if (i9 >= 28) {
            registry.m14055e("Animation", InputStream.class, Drawable.class, C7247g.m24233f(listM14057g, interfaceC4918b));
            registry.m14055e("Animation", ByteBuffer.class, Drawable.class, C7247g.m24232a(listM14057g, interfaceC4918b));
        }
        C7252l c7252l = new C7252l(context);
        C6604s.c cVar = new C6604s.c(resources);
        C6604s.d dVar = new C6604s.d(resources);
        C6604s.b bVar = new C6604s.b(resources);
        C6604s.a aVar = new C6604s.a(resources);
        C4985e c4985e = new C4985e(interfaceC4918b);
        C7671a c7671a = new C7671a();
        C7674d c7674d = new C7674d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.m14053c(ByteBuffer.class, new C6588c()).m14053c(InputStream.class, new C6605t(interfaceC4918b)).m14055e(Registry.f13896m, ByteBuffer.class, Bitmap.class, c4997k).m14055e(Registry.f13896m, InputStream.class, Bitmap.class, c4996j0);
        if (ParcelFileDescriptorRewinder.m14351c()) {
            str = "Animation";
            registry.m14055e(Registry.f13896m, ParcelFileDescriptor.class, Bitmap.class, new C4988f0(c5013v));
        } else {
            str = "Animation";
        }
        String str2 = str;
        registry.m14055e(Registry.f13896m, ParcelFileDescriptor.class, Bitmap.class, interfaceC6227fM14683l).m14055e(Registry.f13896m, AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m14674c(interfaceC4921e)).m14052b(Bitmap.class, Bitmap.class, C6607v.a.m21739a()).m14055e(Registry.f13896m, Bitmap.class, Bitmap.class, new C5000l0()).m14054d(Bitmap.class, c4985e).m14055e(Registry.f13897n, ByteBuffer.class, BitmapDrawable.class, new C4977a(resources, c4997k)).m14055e(Registry.f13897n, InputStream.class, BitmapDrawable.class, new C4977a(resources, c4996j0)).m14055e(Registry.f13897n, ParcelFileDescriptor.class, BitmapDrawable.class, new C4977a(resources, interfaceC6227fM14683l)).m14054d(BitmapDrawable.class, new C4979b(interfaceC4921e, c4985e)).m14055e(str2, InputStream.class, GifDrawable.class, new C7429h(listM14057g, c7422a, interfaceC4918b)).m14055e(str2, ByteBuffer.class, GifDrawable.class, c7422a).m14054d(GifDrawable.class, new C7424c()).m14052b(InterfaceC6122a.class, InterfaceC6122a.class, C6607v.a.m21739a()).m14055e(Registry.f13896m, InterfaceC6122a.class, Bitmap.class, new C7427f(interfaceC4921e)).m14051a(Uri.class, Drawable.class, c7252l).m14051a(Uri.class, Bitmap.class, new C4990g0(c7252l, interfaceC4921e)).m14071u(new C7177a.a()).m14052b(File.class, ByteBuffer.class, new C6589d.b()).m14052b(File.class, InputStream.class, new C6591f.e()).m14051a(File.class, File.class, new C7365a()).m14052b(File.class, ParcelFileDescriptor.class, new C6591f.b()).m14052b(File.class, File.class, C6607v.a.m21739a()).m14071u(new C4904k.a(interfaceC4918b));
        if (ParcelFileDescriptorRewinder.m14351c()) {
            registry2 = registry;
            registry2.m14071u(new ParcelFileDescriptorRewinder.C4893a());
        } else {
            registry2 = registry;
        }
        Class cls = Integer.TYPE;
        registry2.m14052b(cls, InputStream.class, cVar).m14052b(cls, ParcelFileDescriptor.class, bVar).m14052b(Integer.class, InputStream.class, cVar).m14052b(Integer.class, ParcelFileDescriptor.class, bVar).m14052b(Integer.class, Uri.class, dVar).m14052b(cls, AssetFileDescriptor.class, aVar).m14052b(Integer.class, AssetFileDescriptor.class, aVar).m14052b(cls, Uri.class, dVar).m14052b(String.class, InputStream.class, new C6590e.c()).m14052b(Uri.class, InputStream.class, new C6590e.c()).m14052b(String.class, InputStream.class, new C6606u.c()).m14052b(String.class, ParcelFileDescriptor.class, new C6606u.b()).m14052b(String.class, AssetFileDescriptor.class, new C6606u.a()).m14052b(Uri.class, InputStream.class, new C6586a.c(context.getAssets())).m14052b(Uri.class, AssetFileDescriptor.class, new C6586a.b(context.getAssets())).m14052b(Uri.class, InputStream.class, new C6676d.a(context)).m14052b(Uri.class, InputStream.class, new C6677e.a(context));
        if (i9 >= 29) {
            registry2.m14052b(Uri.class, InputStream.class, new C6678f.c(context));
            registry2.m14052b(Uri.class, ParcelFileDescriptor.class, new C6678f.b(context));
        }
        registry2.m14052b(Uri.class, InputStream.class, new C6608w.d(contentResolver)).m14052b(Uri.class, ParcelFileDescriptor.class, new C6608w.b(contentResolver)).m14052b(Uri.class, AssetFileDescriptor.class, new C6608w.a(contentResolver)).m14052b(Uri.class, InputStream.class, new C6609x.a()).m14052b(URL.class, InputStream.class, new C6681i.a()).m14052b(Uri.class, File.class, new C6596k.a(context)).m14052b(C6592g.class, InputStream.class, new C6674b.a()).m14052b(byte[].class, ByteBuffer.class, new C6587b.a()).m14052b(byte[].class, InputStream.class, new C6587b.d()).m14052b(Uri.class, Uri.class, C6607v.a.m21739a()).m14052b(Drawable.class, Drawable.class, C6607v.a.m21739a()).m14051a(Drawable.class, Drawable.class, new C7253m()).m14072v(Bitmap.class, BitmapDrawable.class, new C7672b(resources)).m14072v(Bitmap.class, byte[].class, c7671a).m14072v(Drawable.class, byte[].class, new C7673c(interfaceC4921e, c7671a, c7674d)).m14072v(GifDrawable.class, byte[].class, c7674d);
        if (i9 >= 23) {
            InterfaceC6227f<ByteBuffer, Bitmap> interfaceC6227fM14675d = VideoDecoder.m14675d(interfaceC4921e);
            registry2.m14051a(ByteBuffer.class, Bitmap.class, interfaceC6227fM14675d);
            registry2.m14051a(ByteBuffer.class, BitmapDrawable.class, new C4977a(resources, interfaceC6227fM14675d));
        }
    }

    /* renamed from: d */
    public static C2664g.b<Registry> m14246d(ComponentCallbacks2C4877c componentCallbacks2C4877c, List<InterfaceC7747c> list, @Nullable AbstractC7745a abstractC7745a) {
        return new a(componentCallbacks2C4877c, list, abstractC7745a);
    }

    /* renamed from: a */
    public static Registry m14243a(ComponentCallbacks2C4877c componentCallbacks2C4877c, List<InterfaceC7747c> list, @Nullable AbstractC7745a abstractC7745a) {
        InterfaceC4921e interfaceC4921eM14106h = componentCallbacks2C4877c.m14106h();
        InterfaceC4918b interfaceC4918bM14105g = componentCallbacks2C4877c.m14105g();
        Context applicationContext = componentCallbacks2C4877c.m14109k().getApplicationContext();
        C4884f c4884fM14212g = componentCallbacks2C4877c.m14109k().m14212g();
        Registry registry = new Registry();
        m14244b(applicationContext, registry, interfaceC4921eM14106h, interfaceC4918bM14105g, c4884fM14212g);
        m14245c(applicationContext, componentCallbacks2C4877c, registry, list, abstractC7745a);
        return registry;
    }

    /* renamed from: c */
    public static void m14245c(Context context, ComponentCallbacks2C4877c componentCallbacks2C4877c, Registry registry, List<InterfaceC7747c> list, @Nullable AbstractC7745a abstractC7745a) {
        for (InterfaceC7747c interfaceC7747c : list) {
            try {
                interfaceC7747c.mo14048b(context, componentCallbacks2C4877c, registry);
            } catch (AbstractMethodError e10) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + interfaceC7747c.getClass().getName(), e10);
            }
        }
        if (abstractC7745a != null) {
            abstractC7745a.mo14048b(context, componentCallbacks2C4877c, registry);
        }
    }
}
