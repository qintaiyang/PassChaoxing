package com.fanzhou.image.loader;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.fanzhou.image.loader.LoadingException;
import com.fanzhou.util.C26117w;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.assist.ImageSize;
import com.nostra13.universalimageloader.core.display.BitmapDisplayer;
import com.nostra13.universalimageloader.core.display.FadeInBitmapDisplayer;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import com.nostra13.universalimageloader.core.listener.ImageLoadingProgressListener;
import java.io.File;
import p1135yv.C41774a;
import p1135yv.C41775b;
import p1135yv.C41778e;
import p1135yv.C41782i;
import p1135yv.InterfaceC41776c;
import p1135yv.InterfaceC41779f;
import p1135yv.InterfaceC41780g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.image.loader.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25836a {

    /* renamed from: b */
    public static C25836a f98878b;

    /* renamed from: a */
    public ImageLoader f98879a = ImageLoader.getInstance();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.image.loader.a$a */
    public class a implements ImageLoadingListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC41779f f98880a;

        public a(final InterfaceC41779f val$onLoadingListener) {
            this.f98880a = val$onLoadingListener;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingCancelled(String imageUri, View view) {
            this.f98880a.onCancelled(imageUri, view);
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingComplete(String imageUri, View view, Bitmap loadedImage) {
            this.f98880a.onComplete(imageUri, view, loadedImage);
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingFailed(String imageUri, View view, FailReason failReason) {
            this.f98880a.onFailed(imageUri, view, C25836a.this.m105602f(failReason));
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
        public void onLoadingStarted(String imageUri, View view) {
            this.f98880a.onStarted(imageUri, view);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.image.loader.a$b */
    public class b implements ImageLoadingProgressListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC41780g f98882a;

        public b(final InterfaceC41780g val$onProgressUpdateListener) {
            this.f98882a = val$onProgressUpdateListener;
        }

        @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingProgressListener
        public void onProgressUpdate(String imageUri, View view, int current, int total) {
            this.f98882a.onUpdate(imageUri, view, current, total);
        }
    }

    /* renamed from: e */
    public final DisplayImageOptions m105601e(C41774a displayOptions) {
        BitmapDisplayer roundedBitmapDisplayer = null;
        if (displayOptions == null) {
            return null;
        }
        if (displayOptions.m168997d() != null) {
            InterfaceC41776c interfaceC41776cM168997d = displayOptions.m168997d();
            if (C41775b.class.isInstance(interfaceC41776cM168997d)) {
                roundedBitmapDisplayer = new FadeInBitmapDisplayer(((C41775b) interfaceC41776cM168997d).m169030b());
            } else if (C41782i.class.isInstance(interfaceC41776cM168997d)) {
                C41782i c41782i = (C41782i) interfaceC41776cM168997d;
                roundedBitmapDisplayer = new RoundedBitmapDisplayer(c41782i.m169038b(), c41782i.m169039c());
            }
        }
        return roundedBitmapDisplayer != null ? new DisplayImageOptions.Builder().showImageOnLoading(displayOptions.m169003j()).showImageOnLoading(displayOptions.m169000g()).showImageForEmptyUri(displayOptions.m169001h()).showImageForEmptyUri(displayOptions.m168998e()).showImageOnFail(displayOptions.m169002i()).showImageOnFail(displayOptions.m168999f()).delayBeforeLoading(displayOptions.m168996c()).decodingOptions(displayOptions.m168995b()).cacheInMemory(displayOptions.m169004m()).cacheOnDisk(displayOptions.m169005n()).displayer(roundedBitmapDisplayer).build() : new DisplayImageOptions.Builder().showImageOnLoading(displayOptions.m169003j()).showImageOnLoading(displayOptions.m169000g()).showImageForEmptyUri(displayOptions.m169001h()).showImageForEmptyUri(displayOptions.m168998e()).showImageOnFail(displayOptions.m169002i()).showImageOnFail(displayOptions.m168999f()).delayBeforeLoading(displayOptions.m168996c()).decodingOptions(displayOptions.m168995b()).cacheInMemory(displayOptions.m169004m()).cacheOnDisk(displayOptions.m169005n()).build();
    }

    /* renamed from: f */
    public final LoadingException m105602f(FailReason failReason) {
        LoadingException.ExceptionType exceptionType = null;
        if (failReason == null) {
            return null;
        }
        int i11 = c.f98884a[failReason.getType().ordinal()];
        if (i11 == 1) {
            exceptionType = LoadingException.ExceptionType.IO_ERROR;
        } else if (i11 == 2) {
            exceptionType = LoadingException.ExceptionType.DECODING_ERROR;
        } else if (i11 == 3) {
            exceptionType = LoadingException.ExceptionType.NETWORK_DENIED;
        } else if (i11 == 4) {
            exceptionType = LoadingException.ExceptionType.OUT_OF_MEMORY;
        } else if (i11 == 5) {
            exceptionType = LoadingException.ExceptionType.UNKNOWN;
        }
        return new LoadingException(exceptionType, failReason.getCause());
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.image.loader.a$c */
    public static /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f98884a;

        static {
            int[] iArr = new int[FailReason.FailType.values().length];
            f98884a = iArr;
            try {
                iArr[FailReason.FailType.IO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98884a[FailReason.FailType.DECODING_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f98884a[FailReason.FailType.NETWORK_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f98884a[FailReason.FailType.OUT_OF_MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f98884a[FailReason.FailType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: h */
    public static synchronized C25836a m105597h() {
        try {
            if (f98878b == null) {
                f98878b = new C25836a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f98878b;
    }

    /* renamed from: b */
    public void m105598b(String uri, ImageView imageView) {
        this.f98879a.displayImage(uri, imageView);
    }

    /* renamed from: c */
    public void m105599c(String uri, ImageView imageView, C41774a displayOptions) {
        this.f98879a.displayImage(uri, imageView, m105601e(displayOptions));
    }

    /* renamed from: d */
    public void m105600d(String uri, ImageView imageView, C41774a displayOptions, InterfaceC41779f onLoadingListener, InterfaceC41780g onProgressUpdateListener) {
        this.f98879a.displayImage(uri, imageView, m105601e(displayOptions), m105616u(onLoadingListener), m105617v(onProgressUpdateListener));
    }

    /* renamed from: g */
    public ImageLoader m105603g() {
        return this.f98879a;
    }

    /* renamed from: i */
    public void m105604i(String uri, C41774a displayOptions, InterfaceC41779f onLoadingListener) {
        this.f98879a.loadImage(uri, m105601e(displayOptions), m105616u(onLoadingListener));
    }

    /* renamed from: j */
    public void m105605j(String uri, C41774a displayOptions, InterfaceC41779f onLoadingListener, InterfaceC41780g onProgressUpdateListener) {
        this.f98879a.loadImage(uri, null, m105601e(displayOptions), m105616u(onLoadingListener), m105617v(onProgressUpdateListener));
    }

    /* renamed from: k */
    public void m105606k(String uri, C41778e imageSize, C41774a displayOptions, InterfaceC41779f onLoadingListener, InterfaceC41780g onProgressUpdateListener) {
        this.f98879a.loadImage(uri, m105619x(imageSize), m105601e(displayOptions), m105616u(onLoadingListener), m105617v(onProgressUpdateListener));
    }

    /* renamed from: l */
    public void m105607l(String uri, InterfaceC41779f onLoadingListener) {
        this.f98879a.loadImage(uri, m105616u(onLoadingListener));
    }

    /* renamed from: m */
    public Bitmap m105608m(String uri) {
        return this.f98879a.loadImageSync(uri);
    }

    /* renamed from: n */
    public Bitmap m105609n(String uri, C41774a displayOptions) {
        return this.f98879a.loadImageSync(uri, m105601e(displayOptions));
    }

    /* renamed from: o */
    public Bitmap m105610o(String uri, C41778e imageSize) {
        return this.f98879a.loadImageSync(uri, m105619x(imageSize));
    }

    /* renamed from: p */
    public Bitmap m105611p(String uri, C41778e imageSize, C41774a displayOptions) {
        return this.f98879a.loadImageSync(uri, m105619x(imageSize), m105601e(displayOptions));
    }

    /* renamed from: u */
    public final ImageLoadingListener m105616u(final InterfaceC41779f onLoadingListener) {
        if (onLoadingListener == null) {
            return null;
        }
        return new a(onLoadingListener);
    }

    /* renamed from: v */
    public final ImageLoadingProgressListener m105617v(final InterfaceC41780g onProgressUpdateListener) {
        if (onProgressUpdateListener == null) {
            return null;
        }
        return new b(onProgressUpdateListener);
    }

    /* renamed from: w */
    public void m105618w(String imageUri) {
        this.f98879a.getMemoryCache().remove(imageUri);
        this.f98879a.getDiskCache().remove(imageUri);
    }

    /* renamed from: x */
    public final ImageSize m105619x(C41778e imageSize) {
        if (imageSize == null) {
            return null;
        }
        return new ImageSize(imageSize.m169034c(), imageSize.m169032a(), imageSize.m169033b());
    }

    /* renamed from: q */
    public Bitmap m105612q(String path) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        return this.f98879a.loadImageSync(Uri.fromFile(file).toString());
    }

    /* renamed from: r */
    public Bitmap m105613r(String path, C41774a displayOptions) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        return this.f98879a.loadImageSync(Uri.fromFile(file).toString(), m105601e(displayOptions));
    }

    /* renamed from: s */
    public Bitmap m105614s(String path, C41778e imageSize) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        return this.f98879a.loadImageSync(Uri.fromFile(file).toString(), m105619x(imageSize));
    }

    /* renamed from: t */
    public Bitmap m105615t(String path, C41778e imageSize, C41774a displayOptions) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (!file.exists()) {
            return null;
        }
        return this.f98879a.loadImageSync(Uri.fromFile(file).toString(), m105619x(imageSize), m105601e(displayOptions));
    }
}
