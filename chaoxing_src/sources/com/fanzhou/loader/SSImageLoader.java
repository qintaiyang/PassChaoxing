package com.fanzhou.loader;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import com.fanzhou.loader.LoadingException;
import com.fanzhou.util.C26117w;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.nostra13.universalimageloader.core.assist.FailReason;
import com.nostra13.universalimageloader.core.display.BitmapDisplayer;
import com.nostra13.universalimageloader.core.display.FadeInBitmapDisplayer;
import com.nostra13.universalimageloader.core.display.RoundedBitmapDisplayer;
import com.nostra13.universalimageloader.core.listener.ImageLoadingListener;
import com.nostra13.universalimageloader.core.listener.ImageLoadingProgressListener;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SSImageLoader {
    private static SSImageLoader sImageLoader;
    private ImageLoader mImageLoader = ImageLoader.getInstance();

    private DisplayImageOptions displayOptions2DisplayImageOptions(DisplayOptions displayOptions) {
        BitmapDisplayer roundedBitmapDisplayer = null;
        if (displayOptions == null) {
            return null;
        }
        if (displayOptions.getImageDisplayer() != null) {
            ImageDisplayer imageDisplayer = displayOptions.getImageDisplayer();
            if (FadeInImageDisplayer.class.isInstance(imageDisplayer)) {
                roundedBitmapDisplayer = new FadeInBitmapDisplayer(((FadeInImageDisplayer) imageDisplayer).getDurationMillis());
            } else if (RoundedImageDisplayer.class.isInstance(imageDisplayer)) {
                RoundedImageDisplayer roundedImageDisplayer = (RoundedImageDisplayer) imageDisplayer;
                roundedBitmapDisplayer = new RoundedBitmapDisplayer(roundedImageDisplayer.getCornerRadius(), roundedImageDisplayer.getMargin());
            }
        }
        return roundedBitmapDisplayer != null ? new DisplayImageOptions.Builder().showImageOnLoading(displayOptions.getImageResOnLoading()).showImageOnLoading(displayOptions.getImageOnLoading()).showImageForEmptyUri(displayOptions.getImageResForEmptyUri()).showImageForEmptyUri(displayOptions.getImageForEmptyUri()).showImageOnFail(displayOptions.getImageResOnFail()).showImageOnFail(displayOptions.getImageOnFail()).delayBeforeLoading(displayOptions.getDelayBeforeLoading()).decodingOptions(displayOptions.getDecodingOptions()).cacheInMemory(displayOptions.isCacheInMemory()).cacheOnDisk(displayOptions.isCacheOnDisk()).displayer(roundedBitmapDisplayer).build() : new DisplayImageOptions.Builder().showImageOnLoading(displayOptions.getImageResOnLoading()).showImageOnLoading(displayOptions.getImageOnLoading()).showImageForEmptyUri(displayOptions.getImageResForEmptyUri()).showImageForEmptyUri(displayOptions.getImageForEmptyUri()).showImageOnFail(displayOptions.getImageResOnFail()).showImageOnFail(displayOptions.getImageOnFail()).delayBeforeLoading(displayOptions.getDelayBeforeLoading()).decodingOptions(displayOptions.getDecodingOptions()).cacheInMemory(displayOptions.isCacheInMemory()).cacheOnDisk(displayOptions.isCacheOnDisk()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public LoadingException failReason2loadingException(FailReason failReason) {
        LoadingException.ExceptionType exceptionType = null;
        if (failReason == null) {
            return null;
        }
        int i11 = C258493.f98885x26ace771[failReason.getType().ordinal()];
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

    public void displayImage(String uri, ImageView imageView) {
        this.mImageLoader.displayImage(uri, imageView);
    }

    public void loadImage(String uri, OnLoadingListener onLoadingListener) {
        this.mImageLoader.loadImage(uri, onLoadingListener2ImageLoadingListener(onLoadingListener));
    }

    public Bitmap loadImageSync(String uri) {
        return this.mImageLoader.loadImageSync(uri);
    }

    public Bitmap loadLocalImageSync(String path) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return this.mImageLoader.loadImageSync(Uri.fromFile(file).toString());
        }
        return null;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.loader.SSImageLoader$3 */
    public static /* synthetic */ class C258493 {

        /* renamed from: $SwitchMap$com$nostra13$universalimageloader$core$assist$FailReason$FailType */
        static final /* synthetic */ int[] f98885x26ace771;

        static {
            int[] iArr = new int[FailReason.FailType.values().length];
            f98885x26ace771 = iArr;
            try {
                iArr[FailReason.FailType.IO_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f98885x26ace771[FailReason.FailType.DECODING_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f98885x26ace771[FailReason.FailType.NETWORK_DENIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f98885x26ace771[FailReason.FailType.OUT_OF_MEMORY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f98885x26ace771[FailReason.FailType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static synchronized SSImageLoader getInstance() {
        try {
            if (sImageLoader == null) {
                sImageLoader = new SSImageLoader();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sImageLoader;
    }

    private ImageLoadingListener onLoadingListener2ImageLoadingListener(final OnLoadingListener onLoadingListener) {
        if (onLoadingListener == null) {
            return null;
        }
        return new ImageLoadingListener() { // from class: com.fanzhou.loader.SSImageLoader.1
            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingCancelled(String imageUri, View view) {
                onLoadingListener.onCancelled(imageUri, view);
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingComplete(String imageUri, View view, Bitmap loadedImage) {
                onLoadingListener.onComplete(imageUri, view, loadedImage);
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingFailed(String imageUri, View view, FailReason failReason) {
                onLoadingListener.onFailed(imageUri, view, SSImageLoader.this.failReason2loadingException(failReason));
            }

            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingListener
            public void onLoadingStarted(String imageUri, View view) {
                onLoadingListener.onStarted(imageUri, view);
            }
        };
    }

    private ImageLoadingProgressListener onProgressUpdateListener2ImageLoadingProgressListener(final OnProgressUpdateListener onProgressUpdateListener) {
        if (onProgressUpdateListener == null) {
            return null;
        }
        return new ImageLoadingProgressListener() { // from class: com.fanzhou.loader.SSImageLoader.2
            @Override // com.nostra13.universalimageloader.core.listener.ImageLoadingProgressListener
            public void onProgressUpdate(String imageUri, View view, int current, int total) {
                onProgressUpdateListener.onUpdate(imageUri, view, current, total);
            }
        };
    }

    private com.nostra13.universalimageloader.core.assist.ImageSize ssImageSize2ImageSize(ImageSize imageSize) {
        if (imageSize == null) {
            return null;
        }
        return new com.nostra13.universalimageloader.core.assist.ImageSize(imageSize.getWidth(), imageSize.getHeight(), imageSize.getRotation());
    }

    public void displayImage(String uri, ImageView imageView, DisplayOptions displayOptions) {
        this.mImageLoader.displayImage(uri, imageView, displayOptions2DisplayImageOptions(displayOptions));
    }

    public ImageLoader getImageLoader() {
        return this.mImageLoader;
    }

    public void loadImage(String uri, DisplayOptions displayOptions, OnLoadingListener onLoadingListener) {
        this.mImageLoader.loadImage(uri, displayOptions2DisplayImageOptions(displayOptions), onLoadingListener2ImageLoadingListener(onLoadingListener));
    }

    public Bitmap loadImageSync(String uri, ImageSize imageSize) {
        return this.mImageLoader.loadImageSync(uri, ssImageSize2ImageSize(imageSize));
    }

    public void remove(String imageUri) {
        this.mImageLoader.getMemoryCache().remove(imageUri);
        this.mImageLoader.getDiskCache().remove(imageUri);
    }

    private SSImageLoader() {
    }

    public Bitmap loadImageSync(String uri, DisplayOptions displayOptions) {
        return this.mImageLoader.loadImageSync(uri, displayOptions2DisplayImageOptions(displayOptions));
    }

    public Bitmap loadImageSync(String uri, ImageSize imageSize, DisplayOptions displayOptions) {
        return this.mImageLoader.loadImageSync(uri, ssImageSize2ImageSize(imageSize), displayOptions2DisplayImageOptions(displayOptions));
    }

    public Bitmap loadLocalImageSync(String path, ImageSize imageSize) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return this.mImageLoader.loadImageSync(Uri.fromFile(file).toString(), ssImageSize2ImageSize(imageSize));
        }
        return null;
    }

    public void displayImage(String uri, ImageView imageView, DisplayOptions displayOptions, OnLoadingListener onLoadingListener, OnProgressUpdateListener onProgressUpdateListener) {
        this.mImageLoader.displayImage(uri, imageView, displayOptions2DisplayImageOptions(displayOptions), onLoadingListener2ImageLoadingListener(onLoadingListener), onProgressUpdateListener2ImageLoadingProgressListener(onProgressUpdateListener));
    }

    public void loadImage(String uri, DisplayOptions displayOptions, OnLoadingListener onLoadingListener, OnProgressUpdateListener onProgressUpdateListener) {
        this.mImageLoader.loadImage(uri, null, displayOptions2DisplayImageOptions(displayOptions), onLoadingListener2ImageLoadingListener(onLoadingListener), onProgressUpdateListener2ImageLoadingProgressListener(onProgressUpdateListener));
    }

    public void loadImage(String uri, ImageSize imageSize, DisplayOptions displayOptions, OnLoadingListener onLoadingListener, OnProgressUpdateListener onProgressUpdateListener) {
        this.mImageLoader.loadImage(uri, ssImageSize2ImageSize(imageSize), displayOptions2DisplayImageOptions(displayOptions), onLoadingListener2ImageLoadingListener(onLoadingListener), onProgressUpdateListener2ImageLoadingProgressListener(onProgressUpdateListener));
    }

    public Bitmap loadLocalImageSync(String path, DisplayOptions displayOptions) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return this.mImageLoader.loadImageSync(Uri.fromFile(file).toString(), displayOptions2DisplayImageOptions(displayOptions));
        }
        return null;
    }

    public Bitmap loadLocalImageSync(String path, ImageSize imageSize, DisplayOptions displayOptions) {
        if (C26117w.m106865q(path)) {
            return null;
        }
        File file = new File(path);
        if (file.exists()) {
            return this.mImageLoader.loadImageSync(Uri.fromFile(file).toString(), ssImageSize2ImageSize(imageSize), displayOptions2DisplayImageOptions(displayOptions));
        }
        return null;
    }
}
