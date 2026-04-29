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
import com.bumptech.glide.C5404d;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C5430k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5444b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC5447e;
import com.bumptech.glide.load.resource.bitmap.C5503a;
import com.bumptech.glide.load.resource.bitmap.C5505b;
import com.bumptech.glide.load.resource.bitmap.C5510d0;
import com.bumptech.glide.load.resource.bitmap.C5511e;
import com.bumptech.glide.load.resource.bitmap.C5514f0;
import com.bumptech.glide.load.resource.bitmap.C5516g0;
import com.bumptech.glide.load.resource.bitmap.C5522j0;
import com.bumptech.glide.load.resource.bitmap.C5523k;
import com.bumptech.glide.load.resource.bitmap.C5526l0;
import com.bumptech.glide.load.resource.bitmap.C5527m;
import com.bumptech.glide.load.resource.bitmap.C5539v;
import com.bumptech.glide.load.resource.bitmap.C5542y;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;
import p058c4.C3109g;
import p1007v3.C40626a;
import p1007v3.C40628c;
import p1007v3.C40631f;
import p1007v3.C40633h;
import p1037w3.C41109a;
import p1037w3.C41110b;
import p1037w3.C41111c;
import p1037w3.C41112d;
import p1072x3.AbstractC41286a;
import p1072x3.InterfaceC41288c;
import p732l3.InterfaceC37310a;
import p758m3.InterfaceC37616f;
import p849p3.C38877a;
import p849p3.C38878b;
import p849p3.C38879c;
import p849p3.C38880d;
import p849p3.C38881e;
import p849p3.C38882f;
import p849p3.C38883g;
import p849p3.C38887k;
import p849p3.C38895s;
import p849p3.C38896t;
import p849p3.C38897u;
import p849p3.C38898v;
import p849p3.C38899w;
import p849p3.C38900x;
import p872q3.C39176b;
import p872q3.C39178d;
import p872q3.C39179e;
import p872q3.C39180f;
import p872q3.C39183i;
import p940s3.C39976a;
import p955t3.C40149g;
import p955t3.C40154l;
import p955t3.C40155m;
import p976u3.C40431a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5413i {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.i$a */
    public class a implements C3109g.b<Registry> {

        /* renamed from: a */
        public boolean f15751a;

        /* renamed from: b */
        public final /* synthetic */ ComponentCallbacks2C5403c f15752b;

        /* renamed from: c */
        public final /* synthetic */ List f15753c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC41286a f15754d;

        public a(ComponentCallbacks2C5403c componentCallbacks2C5403c, List list, AbstractC41286a abstractC41286a) {
            this.f15752b = componentCallbacks2C5403c;
            this.f15753c = list;
            this.f15754d = abstractC41286a;
        }

        @Override // p058c4.C3109g.b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Registry get() {
            if (this.f15751a) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            this.f15751a = true;
            Trace.beginSection("Glide registry");
            try {
                return C5413i.m17513a(this.f15752b, this.f15753c, this.f15754d);
            } finally {
                Trace.endSection();
            }
        }
    }

    /* renamed from: b */
    public static void m17514b(Context context, Registry registry, InterfaceC5447e interfaceC5447e, InterfaceC5444b interfaceC5444b, C5410f c5410f) {
        InterfaceC37616f c5523k;
        InterfaceC37616f c5522j0;
        String str;
        Registry registry2;
        registry.m17340t(new DefaultImageHeaderParser());
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 27) {
            registry.m17340t(new C5542y());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listM17327g = registry.m17327g();
        C40626a c40626a = new C40626a(context, listM17327g, interfaceC5447e, interfaceC5444b);
        InterfaceC37616f<ParcelFileDescriptor, Bitmap> interfaceC37616fM17953l = VideoDecoder.m17953l(interfaceC5447e);
        C5539v c5539v = new C5539v(registry.m17327g(), resources.getDisplayMetrics(), interfaceC5447e, interfaceC5444b);
        if (i11 < 28 || !c5410f.m17486b(C5404d.c.class)) {
            c5523k = new C5523k(c5539v);
            c5522j0 = new C5522j0(c5539v, interfaceC5444b);
        } else {
            c5522j0 = new C5510d0();
            c5523k = new C5527m();
        }
        if (i11 >= 28) {
            registry.m17325e("Animation", InputStream.class, Drawable.class, C40149g.m163133f(listM17327g, interfaceC5444b));
            registry.m17325e("Animation", ByteBuffer.class, Drawable.class, C40149g.m163132a(listM17327g, interfaceC5444b));
        }
        C40154l c40154l = new C40154l(context);
        C38895s.c cVar = new C38895s.c(resources);
        C38895s.d dVar = new C38895s.d(resources);
        C38895s.b bVar = new C38895s.b(resources);
        C38895s.a aVar = new C38895s.a(resources);
        C5511e c5511e = new C5511e(interfaceC5444b);
        C41109a c41109a = new C41109a();
        C41112d c41112d = new C41112d();
        ContentResolver contentResolver = context.getContentResolver();
        registry.m17323c(ByteBuffer.class, new C38879c()).m17323c(InputStream.class, new C38896t(interfaceC5444b)).m17325e(Registry.f15623m, ByteBuffer.class, Bitmap.class, c5523k).m17325e(Registry.f15623m, InputStream.class, Bitmap.class, c5522j0);
        if (ParcelFileDescriptorRewinder.m17621c()) {
            str = "Animation";
            registry.m17325e(Registry.f15623m, ParcelFileDescriptor.class, Bitmap.class, new C5514f0(c5539v));
        } else {
            str = "Animation";
        }
        String str2 = str;
        registry.m17325e(Registry.f15623m, ParcelFileDescriptor.class, Bitmap.class, interfaceC37616fM17953l).m17325e(Registry.f15623m, AssetFileDescriptor.class, Bitmap.class, VideoDecoder.m17944c(interfaceC5447e)).m17322b(Bitmap.class, Bitmap.class, C38898v.a.m158845a()).m17325e(Registry.f15623m, Bitmap.class, Bitmap.class, new C5526l0()).m17324d(Bitmap.class, c5511e).m17325e(Registry.f15624n, ByteBuffer.class, BitmapDrawable.class, new C5503a(resources, c5523k)).m17325e(Registry.f15624n, InputStream.class, BitmapDrawable.class, new C5503a(resources, c5522j0)).m17325e(Registry.f15624n, ParcelFileDescriptor.class, BitmapDrawable.class, new C5503a(resources, interfaceC37616fM17953l)).m17324d(BitmapDrawable.class, new C5505b(interfaceC5447e, c5511e)).m17325e(str2, InputStream.class, GifDrawable.class, new C40633h(listM17327g, c40626a, interfaceC5444b)).m17325e(str2, ByteBuffer.class, GifDrawable.class, c40626a).m17324d(GifDrawable.class, new C40628c()).m17322b(InterfaceC37310a.class, InterfaceC37310a.class, C38898v.a.m158845a()).m17325e(Registry.f15623m, InterfaceC37310a.class, Bitmap.class, new C40631f(interfaceC5447e)).m17321a(Uri.class, Drawable.class, c40154l).m17321a(Uri.class, Bitmap.class, new C5516g0(c40154l, interfaceC5447e)).m17341u(new C39976a.a()).m17322b(File.class, ByteBuffer.class, new C38880d.b()).m17322b(File.class, InputStream.class, new C38882f.e()).m17321a(File.class, File.class, new C40431a()).m17322b(File.class, ParcelFileDescriptor.class, new C38882f.b()).m17322b(File.class, File.class, C38898v.a.m158845a()).m17341u(new C5430k.a(interfaceC5444b));
        if (ParcelFileDescriptorRewinder.m17621c()) {
            registry2 = registry;
            registry2.m17341u(new ParcelFileDescriptorRewinder.C5419a());
        } else {
            registry2 = registry;
        }
        Class cls = Integer.TYPE;
        registry2.m17322b(cls, InputStream.class, cVar).m17322b(cls, ParcelFileDescriptor.class, bVar).m17322b(Integer.class, InputStream.class, cVar).m17322b(Integer.class, ParcelFileDescriptor.class, bVar).m17322b(Integer.class, Uri.class, dVar).m17322b(cls, AssetFileDescriptor.class, aVar).m17322b(Integer.class, AssetFileDescriptor.class, aVar).m17322b(cls, Uri.class, dVar).m17322b(String.class, InputStream.class, new C38881e.c()).m17322b(Uri.class, InputStream.class, new C38881e.c()).m17322b(String.class, InputStream.class, new C38897u.c()).m17322b(String.class, ParcelFileDescriptor.class, new C38897u.b()).m17322b(String.class, AssetFileDescriptor.class, new C38897u.a()).m17322b(Uri.class, InputStream.class, new C38877a.c(context.getAssets())).m17322b(Uri.class, AssetFileDescriptor.class, new C38877a.b(context.getAssets())).m17322b(Uri.class, InputStream.class, new C39178d.a(context)).m17322b(Uri.class, InputStream.class, new C39179e.a(context));
        if (i11 >= 29) {
            registry2.m17322b(Uri.class, InputStream.class, new C39180f.c(context));
            registry2.m17322b(Uri.class, ParcelFileDescriptor.class, new C39180f.b(context));
        }
        registry2.m17322b(Uri.class, InputStream.class, new C38899w.d(contentResolver)).m17322b(Uri.class, ParcelFileDescriptor.class, new C38899w.b(contentResolver)).m17322b(Uri.class, AssetFileDescriptor.class, new C38899w.a(contentResolver)).m17322b(Uri.class, InputStream.class, new C38900x.a()).m17322b(URL.class, InputStream.class, new C39183i.a()).m17322b(Uri.class, File.class, new C38887k.a(context)).m17322b(C38883g.class, InputStream.class, new C39176b.a()).m17322b(byte[].class, ByteBuffer.class, new C38878b.a()).m17322b(byte[].class, InputStream.class, new C38878b.d()).m17322b(Uri.class, Uri.class, C38898v.a.m158845a()).m17322b(Drawable.class, Drawable.class, C38898v.a.m158845a()).m17321a(Drawable.class, Drawable.class, new C40155m()).m17342v(Bitmap.class, BitmapDrawable.class, new C41110b(resources)).m17342v(Bitmap.class, byte[].class, c41109a).m17342v(Drawable.class, byte[].class, new C41111c(interfaceC5447e, c41109a, c41112d)).m17342v(GifDrawable.class, byte[].class, c41112d);
        if (i11 >= 23) {
            InterfaceC37616f<ByteBuffer, Bitmap> interfaceC37616fM17945d = VideoDecoder.m17945d(interfaceC5447e);
            registry2.m17321a(ByteBuffer.class, Bitmap.class, interfaceC37616fM17945d);
            registry2.m17321a(ByteBuffer.class, BitmapDrawable.class, new C5503a(resources, interfaceC37616fM17945d));
        }
    }

    /* renamed from: d */
    public static C3109g.b<Registry> m17516d(ComponentCallbacks2C5403c componentCallbacks2C5403c, List<InterfaceC41288c> list, @Nullable AbstractC41286a abstractC41286a) {
        return new a(componentCallbacks2C5403c, list, abstractC41286a);
    }

    /* renamed from: a */
    public static Registry m17513a(ComponentCallbacks2C5403c componentCallbacks2C5403c, List<InterfaceC41288c> list, @Nullable AbstractC41286a abstractC41286a) {
        InterfaceC5447e interfaceC5447eM17376h = componentCallbacks2C5403c.m17376h();
        InterfaceC5444b interfaceC5444bM17375g = componentCallbacks2C5403c.m17375g();
        Context applicationContext = componentCallbacks2C5403c.m17379k().getApplicationContext();
        C5410f c5410fM17482g = componentCallbacks2C5403c.m17379k().m17482g();
        Registry registry = new Registry();
        m17514b(applicationContext, registry, interfaceC5447eM17376h, interfaceC5444bM17375g, c5410fM17482g);
        m17515c(applicationContext, componentCallbacks2C5403c, registry, list, abstractC41286a);
        return registry;
    }

    /* renamed from: c */
    public static void m17515c(Context context, ComponentCallbacks2C5403c componentCallbacks2C5403c, Registry registry, List<InterfaceC41288c> list, @Nullable AbstractC41286a abstractC41286a) {
        for (InterfaceC41288c interfaceC41288c : list) {
            try {
                interfaceC41288c.mo17318b(context, componentCallbacks2C5403c, registry);
            } catch (AbstractMethodError e11) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + interfaceC41288c.getClass().getName(), e11);
            }
        }
        if (abstractC41286a != null) {
            abstractC41286a.mo17318b(context, componentCallbacks2C5403c, registry);
        }
    }
}
