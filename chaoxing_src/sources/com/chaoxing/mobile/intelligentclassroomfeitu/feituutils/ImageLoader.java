package com.chaoxing.mobile.intelligentclassroomfeitu.feituutils;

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
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ImageLoader {

    /* renamed from: k */
    public static ImageLoader f58182k;

    /* renamed from: a */
    public LruCache<String, Bitmap> f58183a;

    /* renamed from: b */
    public ExecutorService f58184b;

    /* renamed from: e */
    public LinkedList<Runnable> f58187e;

    /* renamed from: f */
    public Thread f58188f;

    /* renamed from: g */
    public Handler f58189g;

    /* renamed from: h */
    public Handler f58190h;

    /* renamed from: j */
    public volatile Semaphore f58192j;

    /* renamed from: c */
    public int f58185c = 1;

    /* renamed from: d */
    public Type f58186d = Type.LIFO;

    /* renamed from: i */
    public volatile Semaphore f58191i = new Semaphore(0);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        FIFO,
        LIFO
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$a */
    public class C16256a extends Thread {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$a$a */
        public class a extends Handler {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) throws InterruptedException {
                NBSRunnableInstrumentation.preRunMethod(this);
                ImageLoader.this.f58184b.execute(ImageLoader.this.m62915t());
                try {
                    ImageLoader.this.f58192j.acquire();
                } catch (InterruptedException unused) {
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C16256a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            ImageLoader.this.f58189g = new a();
            ImageLoader.this.f58191i.release();
            Looper.loop();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$b */
    public class C16257b extends LruCache<String, Bitmap> {
        public C16257b(int maxSize) {
            super(maxSize);
        }

        @Override // android.util.LruCache
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int sizeOf(String key, Bitmap value) {
            return value.getRowBytes() * value.getHeight();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$c */
    public class HandlerC16258c extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC16258c() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16263h c16263h = (C16263h) msg.obj;
            ImageView imageView = c16263h.f58198b;
            Bitmap bitmap = c16263h.f58197a;
            if (imageView.getTag().toString().equals(c16263h.f58199c)) {
                imageView.setImageBitmap(bitmap);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$d */
    public class RunnableC16259d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ImageView val$imageView;
        final /* synthetic */ String val$path;

        public RunnableC16259d(final ImageView val$imageView, final String val$path) {
            this.val$imageView = val$imageView;
            this.val$path = val$path;
        }

        @Override // java.lang.Runnable
        public void run() throws NoSuchFieldException, SecurityException {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16262g c16262gM62914q = ImageLoader.this.m62914q(this.val$imageView);
            ImageLoader.this.m62909k(this.val$path, ImageLoader.this.m62912n(this.val$path, c16262gM62914q.f58194a, c16262gM62914q.f58195b));
            C16263h c16263h = new C16263h(ImageLoader.this, null);
            c16263h.f58197a = ImageLoader.this.m62913o(this.val$path);
            c16263h.f58198b = this.val$imageView;
            c16263h.f58199c = this.val$path;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c16263h;
            ImageLoader.this.f58190h.sendMessage(messageObtain);
            ImageLoader.this.f58192j.release();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$e */
    public class HandlerC16260e extends Handler {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public HandlerC16260e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            C16263h c16263h = (C16263h) msg.obj;
            ImageView imageView = c16263h.f58198b;
            Bitmap bitmap = c16263h.f58197a;
            if (imageView.getTag().toString().equals(c16263h.f58199c)) {
                imageView.setImageBitmap(bitmap);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$f */
    public class RunnableC16261f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ImageView val$imageView;
        final /* synthetic */ String val$path;

        public RunnableC16261f(final String val$path, final ImageView val$imageView) {
            this.val$path = val$path;
            this.val$imageView = val$imageView;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImageLoader.this.m62909k(this.val$path, ThumbnailUtils.createVideoThumbnail(this.val$path, 1));
            C16263h c16263h = new C16263h(ImageLoader.this, null);
            c16263h.f58197a = ImageLoader.this.m62913o(this.val$path);
            c16263h.f58198b = this.val$imageView;
            c16263h.f58199c = this.val$path;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c16263h;
            ImageLoader.this.f58190h.sendMessage(messageObtain);
            ImageLoader.this.f58192j.release();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$g */
    public class C16262g {

        /* renamed from: a */
        public int f58194a;

        /* renamed from: b */
        public int f58195b;

        public C16262g() {
        }

        public /* synthetic */ C16262g(ImageLoader imageLoader, C16256a c16256a) {
            this();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.feituutils.ImageLoader$h */
    public class C16263h {

        /* renamed from: a */
        public Bitmap f58197a;

        /* renamed from: b */
        public ImageView f58198b;

        /* renamed from: c */
        public String f58199c;

        public C16263h() {
        }

        public /* synthetic */ C16263h(ImageLoader imageLoader, C16256a c16256a) {
            this();
        }
    }

    /* renamed from: p */
    public static int m62906p(Object object, String fieldName) throws NoSuchFieldException, SecurityException {
        try {
            Field declaredField = ImageView.class.getDeclaredField(fieldName);
            declaredField.setAccessible(true);
            int iIntValue = ((Integer) declaredField.get(object)).intValue();
            if (iIntValue <= 0 || iIntValue >= Integer.MAX_VALUE) {
                return 0;
            }
            try {
                Log.e("TAG", iIntValue + "");
                return iIntValue;
            } catch (Exception unused) {
                return iIntValue;
            }
        } catch (Exception unused2) {
            return 0;
        }
    }

    /* renamed from: l */
    public final synchronized void m62910l(Runnable runnable) {
        try {
            if (this.f58189g == null) {
                this.f58191i.acquire();
            }
        } catch (InterruptedException unused) {
        }
        this.f58187e.add(runnable);
        this.f58189g.sendEmptyMessage(272);
    }

    /* renamed from: t */
    public final synchronized Runnable m62915t() {
        Type type = this.f58186d;
        if (type == Type.FIFO) {
            return this.f58187e.removeFirst();
        }
        if (type != Type.LIFO) {
            return null;
        }
        return this.f58187e.removeLast();
    }

    /* renamed from: r */
    public static ImageLoader m62907r() {
        if (f58182k == null) {
            synchronized (ImageLoader.class) {
                try {
                    if (f58182k == null) {
                        f58182k = new ImageLoader(1, Type.LIFO);
                    }
                } finally {
                }
            }
        }
        return f58182k;
    }

    /* renamed from: s */
    public static ImageLoader m62908s(int threadCount, Type type) {
        if (f58182k == null) {
            synchronized (ImageLoader.class) {
                try {
                    if (f58182k == null) {
                        f58182k = new ImageLoader(threadCount, type);
                    }
                } finally {
                }
            }
        }
        return f58182k;
    }

    /* renamed from: m */
    public final int m62911m(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int i11 = options.outWidth;
        int i12 = options.outHeight;
        if (i11 <= reqWidth || i12 <= reqHeight) {
            return 1;
        }
        float f11 = i11 / reqWidth;
        return Math.max(Math.round(f11), Math.round(f11));
    }

    /* renamed from: n */
    public final Bitmap m62912n(String pathName, int reqWidth, int reqHeight) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        NBSBitmapFactoryInstrumentation.decodeFile(pathName, options);
        options.inSampleSize = m62911m(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        return NBSBitmapFactoryInstrumentation.decodeFile(pathName, options);
    }

    /* renamed from: o */
    public final Bitmap m62913o(String key) {
        return this.f58183a.get(key);
    }

    /* renamed from: q */
    public final C16262g m62914q(ImageView imageView) throws NoSuchFieldException, SecurityException {
        C16262g c16262g = new C16262g(this, null);
        DisplayMetrics displayMetrics = imageView.getContext().getResources().getDisplayMetrics();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int width = layoutParams.width == -2 ? 0 : imageView.getWidth();
        if (width <= 0) {
            width = layoutParams.width;
        }
        if (width <= 0) {
            width = m62906p(imageView, "mMaxWidth");
        }
        if (width <= 0) {
            width = displayMetrics.widthPixels;
        }
        int height = layoutParams.height != -2 ? imageView.getHeight() : 0;
        if (height <= 0) {
            height = layoutParams.height;
        }
        if (height <= 0) {
            height = m62906p(imageView, "mMaxHeight");
        }
        if (height <= 0) {
            height = displayMetrics.heightPixels;
        }
        c16262g.f58194a = width;
        c16262g.f58195b = height;
        return c16262g;
    }

    /* renamed from: u */
    public final void m62916u(int threadCount, Type type) {
        C16256a c16256a = new C16256a();
        this.f58188f = c16256a;
        c16256a.start();
        this.f58183a = new C16257b(((int) Runtime.getRuntime().maxMemory()) / 8);
        this.f58184b = Executors.newFixedThreadPool(threadCount);
        this.f58192j = new Semaphore(threadCount);
        this.f58187e = new LinkedList<>();
        if (type == null) {
            type = Type.LIFO;
        }
        this.f58186d = type;
    }

    public ImageLoader(int threadCount, Type type) {
        m62916u(threadCount, type);
    }

    /* renamed from: k */
    public final void m62909k(String key, Bitmap bitmap) {
        if (m62913o(key) == null && bitmap != null) {
            this.f58183a.put(key, bitmap);
        }
    }

    /* renamed from: v */
    public void m62917v(final String path, final ImageView imageView) {
        imageView.setTag(path);
        if (this.f58190h == null) {
            this.f58190h = new HandlerC16258c();
        }
        Bitmap bitmapM62913o = m62913o(path);
        if (bitmapM62913o != null) {
            C16263h c16263h = new C16263h(this, null);
            c16263h.f58197a = bitmapM62913o;
            c16263h.f58198b = imageView;
            c16263h.f58199c = path;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c16263h;
            this.f58190h.sendMessage(messageObtain);
            return;
        }
        m62910l(new RunnableC16259d(imageView, path));
    }

    /* renamed from: w */
    public void m62918w(final String path, final ImageView imageView) {
        imageView.setTag(path);
        if (this.f58190h == null) {
            this.f58190h = new HandlerC16260e();
        }
        Bitmap bitmapM62913o = m62913o(path);
        if (bitmapM62913o != null) {
            C16263h c16263h = new C16263h(this, null);
            c16263h.f58197a = bitmapM62913o;
            c16263h.f58198b = imageView;
            c16263h.f58199c = path;
            Message messageObtain = Message.obtain();
            messageObtain.obj = c16263h;
            this.f58190h.sendMessage(messageObtain);
            return;
        }
        m62910l(new RunnableC16261f(path, imageView));
    }
}
