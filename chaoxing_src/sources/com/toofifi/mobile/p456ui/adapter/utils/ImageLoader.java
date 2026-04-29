package com.toofifi.mobile.p456ui.adapter.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.ThumbnailUtils;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LruCache;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageLoader {

    /* renamed from: j */
    public static ImageLoader f117292j;

    /* renamed from: a */
    public LruCache<String, Bitmap> f117293a;

    /* renamed from: b */
    public ExecutorService f117294b;

    /* renamed from: d */
    public LinkedList<Runnable> f117296d;

    /* renamed from: e */
    public Thread f117297e;

    /* renamed from: f */
    public Handler f117298f;

    /* renamed from: g */
    public Handler f117299g;

    /* renamed from: i */
    public volatile Semaphore f117301i;

    /* renamed from: c */
    public Type f117295c = Type.LIFO;

    /* renamed from: h */
    public volatile Semaphore f117300h = new Semaphore(0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        FIFO,
        LIFO
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$a */
    public class C30673a extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$a$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImageLoader.this.f117294b.execute(ImageLoader.m124401g(ImageLoader.this));
                try {
                    ImageLoader.this.f117301i.acquire();
                } catch (InterruptedException unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C30673a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            ImageLoader.this.f117298f = new a();
            ImageLoader.this.f117300h.release();
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$b */
    public class C30674b extends LruCache<String, Bitmap> {
        @Override // android.util.LruCache
        public int sizeOf(String str, Bitmap bitmap) {
            Bitmap bitmap2 = bitmap;
            return bitmap2.getRowBytes() * bitmap2.getHeight();
        }

        public C30674b(ImageLoader imageLoader, int i11) {
            super(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$c */
    public class HandlerC30675c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC30675c(ImageLoader imageLoader) {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30680h c30680h = (C30680h) message.obj;
            ImageView imageView = c30680h.f117314b;
            Bitmap bitmap = c30680h.f117313a;
            if (imageView.getTag().toString().equals(c30680h.f117315c)) {
                imageView.setImageBitmap(bitmap);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$d */
    public class RunnableC30676d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ImageView f117305a;

        /* renamed from: a */
        final /* synthetic */ String f117307a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30676d(ImageView imageView, String str) {
            this.f117305a = imageView;
            this.f117307a = str;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchFieldException, SecurityException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30679g c30679gM124399e = ImageLoader.m124399e(ImageLoader.this, this.f117305a);
            int i11 = c30679gM124399e.f117311a;
            int i12 = c30679gM124399e.f117312b;
            ImageLoader imageLoader = ImageLoader.this;
            String str = this.f117307a;
            C30673a c30673a = null;
            if (imageLoader != null) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                int iMax = 1;
                options.inJustDecodeBounds = true;
                NBSBitmapFactoryInstrumentation.decodeFile(str, options);
                int i13 = options.outWidth;
                int i14 = options.outHeight;
                if (i13 > i11 && i14 > i12) {
                    float f11 = i13 / i11;
                    iMax = Math.max(Math.round(f11), Math.round(f11));
                }
                options.inSampleSize = iMax;
                options.inJustDecodeBounds = false;
                ImageLoader.m124404k(ImageLoader.this, this.f117307a, NBSBitmapFactoryInstrumentation.decodeFile(str, options));
                C30680h c30680h = new C30680h(ImageLoader.this, c30673a);
                c30680h.f117313a = ImageLoader.m124396b(ImageLoader.this, this.f117307a);
                c30680h.f117314b = this.f117305a;
                c30680h.f117315c = this.f117307a;
                Message messageObtain = Message.obtain();
                messageObtain.obj = c30680h;
                ImageLoader.this.f117299g.sendMessage(messageObtain);
                ImageLoader.this.f117301i.release();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$e */
    public class HandlerC30677e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC30677e(ImageLoader imageLoader) {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C30680h c30680h = (C30680h) message.obj;
            ImageView imageView = c30680h.f117314b;
            Bitmap bitmap = c30680h.f117313a;
            if (imageView.getTag().toString().equals(c30680h.f117315c)) {
                imageView.setImageBitmap(bitmap);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$f */
    public class RunnableC30678f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ ImageView f117308a;

        /* renamed from: a */
        final /* synthetic */ String f117310a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC30678f(String str, ImageView imageView) {
            this.f117310a = str;
            this.f117308a = imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageLoader.m124404k(ImageLoader.this, this.f117310a, ThumbnailUtils.createVideoThumbnail(this.f117310a, 1));
            C30680h c30680h = new C30680h(ImageLoader.this, null);
            c30680h.f117313a = ImageLoader.m124396b(ImageLoader.this, this.f117310a);
            c30680h.f117314b = this.f117308a;
            c30680h.f117315c = this.f117310a;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c30680h;
            ImageLoader.this.f117299g.sendMessage(messageObtain);
            ImageLoader.this.f117301i.release();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$g */
    public class C30679g {

        /* renamed from: a */
        public int f117311a;

        /* renamed from: b */
        public int f117312b;

        public C30679g(ImageLoader imageLoader) {
        }

        public /* synthetic */ C30679g(ImageLoader imageLoader, C30673a c30673a) {
            this(imageLoader);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.toofifi.mobile.ui.adapter.utils.ImageLoader$h */
    public class C30680h {

        /* renamed from: a */
        public Bitmap f117313a;

        /* renamed from: b */
        public ImageView f117314b;

        /* renamed from: c */
        public String f117315c;

        public C30680h(ImageLoader imageLoader) {
        }

        public /* synthetic */ C30680h(ImageLoader imageLoader, C30673a c30673a) {
            this(imageLoader);
        }
    }

    /* renamed from: g */
    public static Runnable m124401g(ImageLoader imageLoader) {
        Runnable runnableRemoveLast;
        synchronized (imageLoader) {
            try {
                Type type = imageLoader.f117295c;
                if (type == Type.FIFO) {
                    runnableRemoveLast = imageLoader.f117296d.removeFirst();
                } else {
                    if (type != Type.LIFO) {
                        return null;
                    }
                    runnableRemoveLast = imageLoader.f117296d.removeLast();
                }
                return runnableRemoveLast;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: l */
    public final synchronized void m124407l(Runnable runnable) {
        try {
            if (this.f117298f == null) {
                this.f117300h.acquire();
            }
        } catch (InterruptedException unused) {
        }
        this.f117296d.add(runnable);
        this.f117298f.sendEmptyMessage(272);
    }

    /* renamed from: a */
    public static int m124395a(Object obj, String str) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = ImageView.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(obj)).intValue();
            if (iIntValue > 0 && iIntValue < Integer.MAX_VALUE) {
                try {
                    Log.e("TAG", iIntValue + "");
                    return iIntValue;
                } catch (Exception unused) {
                    return iIntValue;
                }
            }
        } catch (Exception unused2) {
        }
        return 0;
    }

    /* renamed from: b */
    public static Bitmap m124396b(ImageLoader imageLoader, String str) {
        return imageLoader.f117293a.get(str);
    }

    /* renamed from: f */
    public static ImageLoader m124400f(int i11, Type type) {
        if (f117292j == null) {
            synchronized (ImageLoader.class) {
                try {
                    if (f117292j == null) {
                        f117292j = new ImageLoader(i11, type);
                    }
                } finally {
                }
            }
        }
        return f117292j;
    }

    /* renamed from: k */
    public static void m124404k(ImageLoader imageLoader, String str, Bitmap bitmap) {
        if (imageLoader.f117293a.get(str) != null || bitmap == null) {
            return;
        }
        imageLoader.f117293a.put(str, bitmap);
    }

    /* renamed from: j */
    public final void m124406j(int i11, Type type) {
        C30673a c30673a = new C30673a();
        this.f117297e = c30673a;
        c30673a.start();
        this.f117293a = new C30674b(this, ((int) Runtime.getRuntime().maxMemory()) / 8);
        this.f117294b = Executors.newFixedThreadPool(i11);
        this.f117301i = new Semaphore(i11);
        this.f117296d = new LinkedList<>();
        if (type == null) {
            type = Type.LIFO;
        }
        this.f117295c = type;
    }

    public ImageLoader(int i11, Type type) {
        m124406j(i11, type);
    }

    /* renamed from: e */
    public static C30679g m124399e(ImageLoader imageLoader, ImageView imageView) throws NoSuchFieldException, SecurityException {
        int width;
        imageLoader.getClass();
        C30679g c30679g = new C30679g(imageLoader, null);
        DisplayMetrics displayMetrics = imageView.getContext().getResources().getDisplayMetrics();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iM124395a = 0;
        if (layoutParams.width == -2) {
            width = 0;
        } else {
            width = imageView.getWidth();
        }
        if (width <= 0) {
            width = layoutParams.width;
        }
        if (width <= 0) {
            width = m124395a(imageView, "mMaxWidth");
        }
        if (width <= 0) {
            width = displayMetrics.widthPixels;
        }
        if (layoutParams.height != -2) {
            iM124395a = imageView.getHeight();
        }
        if (iM124395a <= 0) {
            iM124395a = layoutParams.height;
        }
        if (iM124395a <= 0) {
            iM124395a = m124395a(imageView, "mMaxHeight");
        }
        if (iM124395a <= 0) {
            iM124395a = displayMetrics.heightPixels;
        }
        c30679g.f117311a = width;
        c30679g.f117312b = iM124395a;
        return c30679g;
    }

    /* renamed from: m */
    public void m124408m(String str, ImageView imageView) {
        imageView.setTag(str);
        if (this.f117299g == null) {
            this.f117299g = new HandlerC30675c(this);
        }
        Bitmap bitmap = this.f117293a.get(str);
        if (bitmap != null) {
            C30680h c30680h = new C30680h(this, null);
            c30680h.f117313a = bitmap;
            c30680h.f117314b = imageView;
            c30680h.f117315c = str;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c30680h;
            this.f117299g.sendMessage(messageObtain);
            return;
        }
        m124407l(new RunnableC30676d(imageView, str));
    }

    /* renamed from: o */
    public void m124409o(String str, ImageView imageView) {
        imageView.setTag(str);
        if (this.f117299g == null) {
            this.f117299g = new HandlerC30677e(this);
        }
        Bitmap bitmap = this.f117293a.get(str);
        if (bitmap != null) {
            C30680h c30680h = new C30680h(this, null);
            c30680h.f117313a = bitmap;
            c30680h.f117314b = imageView;
            c30680h.f117315c = str;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c30680h;
            this.f117299g.sendMessage(messageObtain);
            return;
        }
        m124407l(new RunnableC30678f(str, imageView));
    }
}
