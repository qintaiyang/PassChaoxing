package com.davemorrissey.labs.subscaleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.internal.view.SupportMenu;
import androidx.exifinterface.media.ExifInterface;
import com.davemorrissey.labs.subscaleview.decoder.CompatDecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.DecoderFactory;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.ImageRegionDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageDecoder;
import com.davemorrissey.labs.subscaleview.decoder.SkiaImageRegionDecoder;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookSubsamplingScaleImageView extends View {
    public static final int EASE_IN_OUT_QUAD = 2;
    public static final int EASE_OUT_QUAD = 1;
    private static final int MESSAGE_LONG_CLICK = 1;
    public static final int ORIENTATION_0 = 0;
    public static final int ORIENTATION_180 = 180;
    public static final int ORIENTATION_270 = 270;
    public static final int ORIENTATION_90 = 90;
    public static final int ORIENTATION_USE_EXIF = -1;
    public static final int ORIGIN_ANIM = 1;
    public static final int ORIGIN_DOUBLE_TAP_ZOOM = 4;
    public static final int ORIGIN_FLING = 3;
    public static final int ORIGIN_TOUCH = 2;
    public static final int PAN_LIMIT_CENTER = 3;
    public static final int PAN_LIMIT_INSIDE = 1;
    public static final int PAN_LIMIT_OUTSIDE = 2;
    public static final int SCALE_TYPE_CENTER_CROP = 2;
    public static final int SCALE_TYPE_CENTER_INSIDE = 1;
    public static final int SCALE_TYPE_CUSTOM = 3;
    public static final int SCALE_TYPE_START = 4;
    public static final int TILE_SIZE_AUTO = Integer.MAX_VALUE;
    public static final int ZOOM_FOCUS_CENTER = 2;
    public static final int ZOOM_FOCUS_CENTER_IMMEDIATE = 3;
    public static final int ZOOM_FOCUS_FIXED = 1;
    private static Bitmap.Config preferredBitmapConfig;
    private Anim anim;
    private Bitmap bitmap;
    private DecoderFactory<? extends ImageDecoder> bitmapDecoderFactory;
    private boolean bitmapIsCached;
    private boolean bitmapIsPreview;
    private Paint bitmapPaint;
    private boolean debug;
    private Paint debugLinePaint;
    private Paint debugTextPaint;
    private ImageRegionDecoder decoder;
    private final ReadWriteLock decoderLock;
    private final float density;
    private GestureDetector detector;
    private int doubleTapZoomDuration;
    private float doubleTapZoomScale;
    private int doubleTapZoomStyle;
    private final float[] dstArray;
    private boolean eagerLoadingEnabled;
    private Executor executor;
    private int fullImageSampleSize;
    private final Handler handler;
    private boolean imageLoadedSent;
    private boolean isPanning;
    private boolean isQuickScaling;
    private boolean isZooming;
    private OnHandleErrorListener mOnHandleErrorListener;
    private Matrix matrix;
    private float maxScale;
    private int maxTileHeight;
    private int maxTileWidth;
    private int maxTouchCount;
    private float minScale;
    private int minimumScaleType;
    private int minimumTileDpi;
    private OnImageEventListener onImageEventListener;
    private View.OnLongClickListener onLongClickListener;
    private OnStateChangedListener onStateChangedListener;
    private int orientation;
    private Rect pRegion;
    private boolean panEnabled;
    private int panLimit;
    private Float pendingScale;
    private boolean quickScaleEnabled;
    private float quickScaleLastDistance;
    private boolean quickScaleMoved;
    private PointF quickScaleSCenter;
    private final float quickScaleThreshold;
    private PointF quickScaleVLastPoint;
    private PointF quickScaleVStart;
    private boolean readySent;
    private DecoderFactory<? extends ImageRegionDecoder> regionDecoderFactory;
    private int sHeight;
    private int sOrientation;
    private PointF sPendingCenter;
    private RectF sRect;
    private Rect sRegion;
    private PointF sRequestedCenter;
    private int sWidth;
    private ScaleAndTranslate satTemp;
    private float scale;
    private float scaleStart;
    private GestureDetector singleDetector;
    private final float[] srcArray;
    private Paint tileBgPaint;
    private Map<Integer, List<Tile>> tileMap;
    private Uri uri;
    private PointF vCenterStart;
    private float vDistStart;
    private PointF vTranslate;
    private PointF vTranslateBefore;
    private PointF vTranslateStart;
    private boolean zoomEnabled;
    private static final String TAG = SubsamplingScaleImageView.class.getSimpleName();
    private static final List<Integer> VALID_ORIENTATIONS = Arrays.asList(0, 90, 180, 270, -1);
    private static final List<Integer> VALID_ZOOM_STYLES = Arrays.asList(1, 2, 3);
    private static final List<Integer> VALID_EASING_STYLES = Arrays.asList(2, 1);
    private static final List<Integer> VALID_PAN_LIMITS = Arrays.asList(1, 2, 3);
    private static final List<Integer> VALID_SCALE_TYPES = Arrays.asList(2, 1, 3, 4);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Anim {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private PointF sCenterEnd;
        private PointF sCenterEndRequested;
        private PointF sCenterStart;
        private float scaleEnd;
        private float scaleStart;
        private long time;
        private PointF vFocusEnd;
        private PointF vFocusStart;

        private Anim() {
            this.duration = 500L;
            this.interruptible = true;
            this.easing = 2;
            this.origin = 1;
            this.time = System.currentTimeMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class AnimationBuilder {
        private long duration;
        private int easing;
        private boolean interruptible;
        private OnAnimationEventListener listener;
        private int origin;
        private boolean panLimited;
        private final PointF targetSCenter;
        private final float targetScale;
        private final PointF vFocus;

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public AnimationBuilder withOrigin(int origin) {
            this.origin = origin;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public AnimationBuilder withPanLimited(boolean panLimited) {
            this.panLimited = panLimited;
            return this;
        }

        public void start() {
            PointF pointFLimitedSCenter;
            if (BookSubsamplingScaleImageView.this.anim != null && BookSubsamplingScaleImageView.this.anim.listener != null) {
                try {
                    BookSubsamplingScaleImageView.this.anim.listener.onInterruptedByNewAnim();
                } catch (Exception e11) {
                    Log.w(BookSubsamplingScaleImageView.TAG, "Error thrown by animation listener", e11);
                }
            }
            int paddingLeft = BookSubsamplingScaleImageView.this.getPaddingLeft() + (((BookSubsamplingScaleImageView.this.getWidth() - BookSubsamplingScaleImageView.this.getPaddingRight()) - BookSubsamplingScaleImageView.this.getPaddingLeft()) / 2);
            int paddingTop = BookSubsamplingScaleImageView.this.getPaddingTop() + (((BookSubsamplingScaleImageView.this.getHeight() - BookSubsamplingScaleImageView.this.getPaddingBottom()) - BookSubsamplingScaleImageView.this.getPaddingTop()) / 2);
            float fLimitedScale = BookSubsamplingScaleImageView.this.limitedScale(this.targetScale);
            if (this.panLimited) {
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView = BookSubsamplingScaleImageView.this;
                PointF pointF = this.targetSCenter;
                pointFLimitedSCenter = bookSubsamplingScaleImageView.limitedSCenter(pointF.x, pointF.y, fLimitedScale, new PointF());
            } else {
                pointFLimitedSCenter = this.targetSCenter;
            }
            BookSubsamplingScaleImageView.this.anim = new Anim();
            BookSubsamplingScaleImageView.this.anim.scaleStart = BookSubsamplingScaleImageView.this.scale;
            BookSubsamplingScaleImageView.this.anim.scaleEnd = fLimitedScale;
            BookSubsamplingScaleImageView.this.anim.time = System.currentTimeMillis();
            BookSubsamplingScaleImageView.this.anim.sCenterEndRequested = pointFLimitedSCenter;
            BookSubsamplingScaleImageView.this.anim.sCenterStart = BookSubsamplingScaleImageView.this.getCenter();
            BookSubsamplingScaleImageView.this.anim.sCenterEnd = pointFLimitedSCenter;
            BookSubsamplingScaleImageView.this.anim.vFocusStart = BookSubsamplingScaleImageView.this.sourceToViewCoord(pointFLimitedSCenter);
            BookSubsamplingScaleImageView.this.anim.vFocusEnd = new PointF(paddingLeft, paddingTop);
            BookSubsamplingScaleImageView.this.anim.duration = this.duration;
            BookSubsamplingScaleImageView.this.anim.interruptible = this.interruptible;
            BookSubsamplingScaleImageView.this.anim.easing = this.easing;
            BookSubsamplingScaleImageView.this.anim.origin = this.origin;
            BookSubsamplingScaleImageView.this.anim.time = System.currentTimeMillis();
            BookSubsamplingScaleImageView.this.anim.listener = this.listener;
            PointF pointF2 = this.vFocus;
            if (pointF2 != null) {
                float f11 = pointF2.x - (BookSubsamplingScaleImageView.this.anim.sCenterStart.x * fLimitedScale);
                float f12 = this.vFocus.y - (BookSubsamplingScaleImageView.this.anim.sCenterStart.y * fLimitedScale);
                ScaleAndTranslate scaleAndTranslate = new ScaleAndTranslate(fLimitedScale, new PointF(f11, f12));
                BookSubsamplingScaleImageView.this.fitToBounds(true, scaleAndTranslate);
                BookSubsamplingScaleImageView.this.anim.vFocusEnd = new PointF(this.vFocus.x + (scaleAndTranslate.vTranslate.x - f11), this.vFocus.y + (scaleAndTranslate.vTranslate.y - f12));
            }
            BookSubsamplingScaleImageView.this.invalidate();
        }

        @NonNull
        public AnimationBuilder withDuration(long duration) {
            this.duration = duration;
            return this;
        }

        @NonNull
        public AnimationBuilder withInterruptible(boolean interruptible) {
            this.interruptible = interruptible;
            return this;
        }

        @NonNull
        public AnimationBuilder withOnAnimationEventListener(OnAnimationEventListener listener) {
            this.listener = listener;
            return this;
        }

        @NonNull
        public AnimationBuilder withEasing(int easing) {
            if (BookSubsamplingScaleImageView.VALID_EASING_STYLES.contains(Integer.valueOf(easing))) {
                this.easing = easing;
                return this;
            }
            throw new IllegalArgumentException("Unknown easing type: " + easing);
        }

        private AnimationBuilder(PointF sCenter) {
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = BookSubsamplingScaleImageView.this.scale;
            this.targetSCenter = sCenter;
            this.vFocus = null;
        }

        private AnimationBuilder(float scale) {
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = scale;
            this.targetSCenter = BookSubsamplingScaleImageView.this.getCenter();
            this.vFocus = null;
        }

        private AnimationBuilder(float scale, PointF sCenter) {
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = scale;
            this.targetSCenter = sCenter;
            this.vFocus = null;
        }

        private AnimationBuilder(float scale, PointF sCenter, PointF vFocus) {
            this.duration = 500L;
            this.easing = 2;
            this.origin = 1;
            this.interruptible = true;
            this.panLimited = true;
            this.targetScale = scale;
            this.targetSCenter = sCenter;
            this.vFocus = vFocus;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class BitmapLoadTask extends AsyncTask<Void, Void, Integer> {
        private Bitmap bitmap;
        private final WeakReference<Context> contextRef;
        private final WeakReference<DecoderFactory<? extends ImageDecoder>> decoderFactoryRef;
        private Exception exception;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final boolean preview;
        private final Uri source;
        private final WeakReference<BookSubsamplingScaleImageView> viewRef;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Integer doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Integer numDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return numDoInBackground2;
        }

        public BitmapLoadTask(BookSubsamplingScaleImageView view, Context context, DecoderFactory<? extends ImageDecoder> decoderFactory, Uri source, boolean preview) {
            this.viewRef = new WeakReference<>(view);
            this.contextRef = new WeakReference<>(context);
            this.decoderFactoryRef = new WeakReference<>(decoderFactory);
            this.source = source;
            this.preview = preview;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Integer doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String string = this.source.toString();
                Context context = this.contextRef.get();
                DecoderFactory<? extends ImageDecoder> decoderFactory = this.decoderFactoryRef.get();
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
                if (context != null && decoderFactory != null && bookSubsamplingScaleImageView != null) {
                    bookSubsamplingScaleImageView.debug("BitmapLoadTask.doInBackground", new Object[0]);
                    this.bitmap = decoderFactory.make().decode(context, this.source);
                    Integer numValueOf = Integer.valueOf(bookSubsamplingScaleImageView.getExifOrientation(context, string));
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return numValueOf;
                }
            } catch (Exception e11) {
                Log.e(BookSubsamplingScaleImageView.TAG, "Failed to load bitmap", e11);
                this.exception = e11;
            } catch (OutOfMemoryError e12) {
                Log.e(BookSubsamplingScaleImageView.TAG, "Failed to load bitmap - OutOfMemoryError", e12);
                this.exception = new RuntimeException(e12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Integer orientation) {
            BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
            if (bookSubsamplingScaleImageView != null) {
                Bitmap bitmap = this.bitmap;
                if (bitmap != null && orientation != null) {
                    if (this.preview) {
                        bookSubsamplingScaleImageView.onPreviewLoaded(bitmap);
                        return;
                    } else {
                        bookSubsamplingScaleImageView.onImageLoaded(bitmap, orientation.intValue(), false);
                        return;
                    }
                }
                if (this.exception == null || bookSubsamplingScaleImageView.onImageEventListener == null) {
                    return;
                }
                if (this.preview) {
                    bookSubsamplingScaleImageView.onImageEventListener.onPreviewLoadError(this.exception);
                } else {
                    bookSubsamplingScaleImageView.onImageEventListener.onImageLoadError(this.exception);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnAnimationEventListener {
        void onComplete();

        void onInterruptedByNewAnim();

        void onInterruptedByUser();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnHandleErrorListener {
        void onBitmapError();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnImageEventListener {
        void onImageLoadError(Exception e11);

        void onImageLoaded();

        void onPreviewLoadError(Exception e11);

        void onPreviewReleased();

        void onReady();

        void onTileLoadError(Exception e11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnStateChangedListener {
        void onCenterChanged(PointF newCenter, int origin);

        void onScaleChanged(float newScale, int origin);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ScaleAndTranslate {
        private float scale;
        private final PointF vTranslate;

        private ScaleAndTranslate(float scale, PointF vTranslate) {
            this.scale = scale;
            this.vTranslate = vTranslate;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Tile {
        private Bitmap bitmap;
        private Rect fileSRect;
        private boolean loading;
        private Rect sRect;
        private int sampleSize;
        private Rect vRect;
        private boolean visible;

        private Tile() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class TileLoadTask extends AsyncTask<Void, Void, Bitmap> {
        private final WeakReference<ImageRegionDecoder> decoderRef;
        private Exception exception;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final WeakReference<Tile> tileRef;
        private final WeakReference<BookSubsamplingScaleImageView> viewRef;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ Bitmap doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            Bitmap bitmapDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return bitmapDoInBackground2;
        }

        public TileLoadTask(BookSubsamplingScaleImageView view, ImageRegionDecoder decoder, Tile tile) {
            this.viewRef = new WeakReference<>(view);
            this.decoderRef = new WeakReference<>(decoder);
            this.tileRef = new WeakReference<>(tile);
            tile.loading = true;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public Bitmap doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
                ImageRegionDecoder imageRegionDecoder = this.decoderRef.get();
                Tile tile = this.tileRef.get();
                if (imageRegionDecoder != null && tile != null && bookSubsamplingScaleImageView != null && imageRegionDecoder.isReady() && tile.visible) {
                    bookSubsamplingScaleImageView.debug("TileLoadTask.doInBackground, tile.sRect=%s, tile.sampleSize=%d", tile.sRect, Integer.valueOf(tile.sampleSize));
                    bookSubsamplingScaleImageView.decoderLock.readLock().lock();
                    try {
                        if (imageRegionDecoder.isReady()) {
                            bookSubsamplingScaleImageView.fileSRect(tile.sRect, tile.fileSRect);
                            if (bookSubsamplingScaleImageView.sRegion != null) {
                                tile.fileSRect.offset(bookSubsamplingScaleImageView.sRegion.left, bookSubsamplingScaleImageView.sRegion.top);
                            }
                            Bitmap bitmapDecodeRegion = imageRegionDecoder.decodeRegion(tile.fileSRect, tile.sampleSize);
                            bookSubsamplingScaleImageView.decoderLock.readLock().unlock();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return bitmapDecodeRegion;
                        }
                        tile.loading = false;
                        bookSubsamplingScaleImageView.decoderLock.readLock().unlock();
                    } catch (Throwable th2) {
                        bookSubsamplingScaleImageView.decoderLock.readLock().unlock();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                } else if (tile != null) {
                    tile.loading = false;
                }
            } catch (Exception e11) {
                Log.e(BookSubsamplingScaleImageView.TAG, "Failed to decode tile", e11);
                this.exception = e11;
            } catch (OutOfMemoryError e12) {
                Log.e(BookSubsamplingScaleImageView.TAG, "Failed to decode tile - OutOfMemoryError", e12);
                this.exception = new RuntimeException(e12);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(Bitmap bitmap) {
            BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
            Tile tile = this.tileRef.get();
            if (bookSubsamplingScaleImageView == null || tile == null) {
                return;
            }
            if (bitmap != null) {
                tile.bitmap = bitmap;
                tile.loading = false;
                bookSubsamplingScaleImageView.onTileLoaded();
            } else {
                if (this.exception == null || bookSubsamplingScaleImageView.onImageEventListener == null) {
                    return;
                }
                bookSubsamplingScaleImageView.onImageEventListener.onTileLoadError(this.exception);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class TilesInitTask extends AsyncTask<Void, Void, int[]> {
        private final WeakReference<Context> contextRef;
        private ImageRegionDecoder decoder;
        private final WeakReference<DecoderFactory<? extends ImageRegionDecoder>> decoderFactoryRef;
        private Exception exception;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private final Uri source;
        private final WeakReference<BookSubsamplingScaleImageView> viewRef;

        @Override // android.os.AsyncTask
        public /* bridge */ /* synthetic */ int[] doInBackground(Void[] params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int[] iArrDoInBackground2 = doInBackground2(params);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return iArrDoInBackground2;
        }

        public TilesInitTask(BookSubsamplingScaleImageView view, Context context, DecoderFactory<? extends ImageRegionDecoder> decoderFactory, Uri source) {
            this.viewRef = new WeakReference<>(view);
            this.contextRef = new WeakReference<>(context);
            this.decoderFactoryRef = new WeakReference<>(decoderFactory);
            this.source = source;
        }

        /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
        public int[] doInBackground2(Void... params) {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                String string = this.source.toString();
                Context context = this.contextRef.get();
                DecoderFactory<? extends ImageRegionDecoder> decoderFactory = this.decoderFactoryRef.get();
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
                if (context != null && decoderFactory != null && bookSubsamplingScaleImageView != null) {
                    bookSubsamplingScaleImageView.debug("TilesInitTask.doInBackground", new Object[0]);
                    ImageRegionDecoder imageRegionDecoderMake = decoderFactory.make();
                    this.decoder = imageRegionDecoderMake;
                    Point pointInit = imageRegionDecoderMake.init(context, this.source);
                    int iWidth = pointInit.x;
                    int iHeight = pointInit.y;
                    int exifOrientation = bookSubsamplingScaleImageView.getExifOrientation(context, string);
                    if (bookSubsamplingScaleImageView.sRegion != null) {
                        bookSubsamplingScaleImageView.sRegion.left = Math.max(0, bookSubsamplingScaleImageView.sRegion.left);
                        bookSubsamplingScaleImageView.sRegion.top = Math.max(0, bookSubsamplingScaleImageView.sRegion.top);
                        bookSubsamplingScaleImageView.sRegion.right = Math.min(iWidth, bookSubsamplingScaleImageView.sRegion.right);
                        bookSubsamplingScaleImageView.sRegion.bottom = Math.min(iHeight, bookSubsamplingScaleImageView.sRegion.bottom);
                        iWidth = bookSubsamplingScaleImageView.sRegion.width();
                        iHeight = bookSubsamplingScaleImageView.sRegion.height();
                    }
                    int[] iArr = {iWidth, iHeight, exifOrientation};
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return iArr;
                }
            } catch (Exception e11) {
                Log.e(BookSubsamplingScaleImageView.TAG, "Failed to initialise bitmap decoder", e11);
                this.exception = e11;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(int[] xyo) {
            BookSubsamplingScaleImageView bookSubsamplingScaleImageView = this.viewRef.get();
            if (bookSubsamplingScaleImageView != null) {
                ImageRegionDecoder imageRegionDecoder = this.decoder;
                if (imageRegionDecoder != null && xyo != null && xyo.length == 3) {
                    bookSubsamplingScaleImageView.onTilesInited(imageRegionDecoder, xyo[0], xyo[1], xyo[2]);
                } else {
                    if (this.exception == null || bookSubsamplingScaleImageView.onImageEventListener == null) {
                        return;
                    }
                    bookSubsamplingScaleImageView.onImageEventListener.onImageLoadError(this.exception);
                }
            }
        }
    }

    public BookSubsamplingScaleImageView(Context context, AttributeSet attr) {
        int resourceId;
        String string;
        super(context, attr);
        this.orientation = 0;
        this.maxScale = 2.0f;
        this.minScale = minScale();
        this.minimumTileDpi = -1;
        this.panLimit = 1;
        this.minimumScaleType = 1;
        this.maxTileWidth = Integer.MAX_VALUE;
        this.maxTileHeight = Integer.MAX_VALUE;
        this.executor = AsyncTask.THREAD_POOL_EXECUTOR;
        this.eagerLoadingEnabled = true;
        this.panEnabled = true;
        this.zoomEnabled = true;
        this.quickScaleEnabled = true;
        this.doubleTapZoomScale = 1.0f;
        this.doubleTapZoomStyle = 1;
        this.doubleTapZoomDuration = 500;
        this.decoderLock = new ReentrantReadWriteLock(true);
        this.bitmapDecoderFactory = new CompatDecoderFactory(SkiaImageDecoder.class);
        this.regionDecoderFactory = new CompatDecoderFactory(SkiaImageRegionDecoder.class);
        this.srcArray = new float[8];
        this.dstArray = new float[8];
        this.density = getResources().getDisplayMetrics().density;
        setMinimumDpi(160);
        setDoubleTapZoomDpi(160);
        setMinimumTileDpi(320);
        setGestureDetector(context);
        this.handler = new Handler(new Handler.Callback() { // from class: com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1 && BookSubsamplingScaleImageView.this.onLongClickListener != null) {
                    BookSubsamplingScaleImageView.this.maxTouchCount = 0;
                    BookSubsamplingScaleImageView bookSubsamplingScaleImageView = BookSubsamplingScaleImageView.this;
                    BookSubsamplingScaleImageView.super.setOnLongClickListener(bookSubsamplingScaleImageView.onLongClickListener);
                    BookSubsamplingScaleImageView.this.performLongClick();
                    BookSubsamplingScaleImageView.super.setOnLongClickListener(null);
                }
                return true;
            }
        });
        if (attr != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attr, C25482R.styleable.SubsamplingScaleImageView);
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_assetName) && (string = typedArrayObtainStyledAttributes.getString(C25482R.styleable.SubsamplingScaleImageView_assetName)) != null && string.length() > 0) {
                setImage(ImageSource.asset(string).tilingEnabled());
            }
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_src) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(C25482R.styleable.SubsamplingScaleImageView_src, 0)) > 0) {
                setImage(ImageSource.resource(resourceId).tilingEnabled());
            }
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_panEnabled)) {
                setPanEnabled(typedArrayObtainStyledAttributes.getBoolean(C25482R.styleable.SubsamplingScaleImageView_panEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_zoomEnabled)) {
                setZoomEnabled(typedArrayObtainStyledAttributes.getBoolean(C25482R.styleable.SubsamplingScaleImageView_zoomEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_quickScaleEnabled)) {
                setQuickScaleEnabled(typedArrayObtainStyledAttributes.getBoolean(C25482R.styleable.SubsamplingScaleImageView_quickScaleEnabled, true));
            }
            if (typedArrayObtainStyledAttributes.hasValue(C25482R.styleable.SubsamplingScaleImageView_tileBackgroundColor)) {
                setTileBackgroundColor(typedArrayObtainStyledAttributes.getColor(C25482R.styleable.SubsamplingScaleImageView_tileBackgroundColor, Color.argb(0, 0, 0, 0)));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.quickScaleThreshold = TypedValue.applyDimension(1, 20.0f, context.getResources().getDisplayMetrics());
    }

    private float distance(float x02, float x12, float y02, float y12) {
        float f11 = x02 - x12;
        float f12 = y02 - y12;
        return (float) Math.sqrt((f11 * f11) + (f12 * f12));
    }

    private float ease(int type, long time, float from, float change, long duration) {
        if (type == 1) {
            return easeOutQuad(time, from, change, duration);
        }
        if (type == 2) {
            return easeInOutQuad(time, from, change, duration);
        }
        throw new IllegalStateException("Unexpected easing type: " + type);
    }

    private float easeInOutQuad(long time, float from, float change, long duration) {
        float f11;
        float f12 = time / (duration / 2.0f);
        if (f12 < 1.0f) {
            f11 = (change / 2.0f) * f12;
        } else {
            float f13 = f12 - 1.0f;
            f11 = (-change) / 2.0f;
            f12 = (f13 * (f13 - 2.0f)) - 1.0f;
        }
        return (f11 * f12) + from;
    }

    private float easeOutQuad(long time, float from, float change, long duration) {
        float f11 = time / duration;
        return ((-change) * f11 * (f11 - 2.0f)) + from;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fitToBounds(boolean center, ScaleAndTranslate sat) {
        float fMax;
        int iMax;
        float fMax2;
        if (this.panLimit == 2 && isReady()) {
            center = false;
        }
        PointF pointF = sat.vTranslate;
        float fLimitedScale = limitedScale(sat.scale);
        float fSWidth = sWidth() * fLimitedScale;
        float fSHeight = sHeight() * fLimitedScale;
        if (this.panLimit == 3 && isReady()) {
            pointF.x = Math.max(pointF.x, (getWidth() / 2) - fSWidth);
            pointF.y = Math.max(pointF.y, (getHeight() / 2) - fSHeight);
        } else if (center) {
            pointF.x = Math.max(pointF.x, getWidth() - fSWidth);
            pointF.y = Math.max(pointF.y, getHeight() - fSHeight);
        } else {
            pointF.x = Math.max(pointF.x, -fSWidth);
            pointF.y = Math.max(pointF.y, -fSHeight);
        }
        float paddingLeft = (getPaddingLeft() > 0 || getPaddingRight() > 0) ? getPaddingLeft() / (getPaddingLeft() + getPaddingRight()) : 0.5f;
        float paddingTop = (getPaddingTop() > 0 || getPaddingBottom() > 0) ? getPaddingTop() / (getPaddingTop() + getPaddingBottom()) : 0.5f;
        if (this.panLimit == 3 && isReady()) {
            fMax = Math.max(0, getWidth() / 2);
            iMax = Math.max(0, getHeight() / 2);
        } else {
            if (center) {
                fMax = Math.max(0.0f, (getWidth() - fSWidth) * paddingLeft);
                fMax2 = Math.max(0.0f, (getHeight() - fSHeight) * paddingTop);
                pointF.x = Math.min(pointF.x, fMax);
                pointF.y = Math.min(pointF.y, fMax2);
                sat.scale = fLimitedScale;
            }
            fMax = Math.max(0, getWidth());
            iMax = Math.max(0, getHeight());
        }
        fMax2 = iMax;
        pointF.x = Math.min(pointF.x, fMax);
        pointF.y = Math.min(pointF.y, fMax2);
        sat.scale = fLimitedScale;
    }

    private synchronized void initialiseBaseLayer(@NonNull Point maxTileDimensions) throws Throwable {
        Throwable th2;
        try {
            try {
                debug("initialiseBaseLayer maxTileDimensions=%dx%d", Integer.valueOf(maxTileDimensions.x), Integer.valueOf(maxTileDimensions.y));
                ScaleAndTranslate scaleAndTranslate = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f));
                this.satTemp = scaleAndTranslate;
                fitToBounds(true, scaleAndTranslate);
                int iCalculateInSampleSize = calculateInSampleSize(this.satTemp.scale);
                this.fullImageSampleSize = iCalculateInSampleSize;
                if (iCalculateInSampleSize > 1) {
                    try {
                        this.fullImageSampleSize = iCalculateInSampleSize / 2;
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                if (this.fullImageSampleSize != 1 || this.sRegion != null || sWidth() >= maxTileDimensions.x || sHeight() >= maxTileDimensions.y) {
                    initialiseTileMap(maxTileDimensions);
                    Iterator<Tile> it = this.tileMap.get(Integer.valueOf(this.fullImageSampleSize)).iterator();
                    while (it.hasNext()) {
                        execute(new TileLoadTask(this, this.decoder, it.next()));
                    }
                    refreshRequiredTiles(true);
                } else {
                    this.decoder.recycle();
                    this.decoder = null;
                    execute(new BitmapLoadTask(this, getContext(), this.bitmapDecoderFactory, this.uri, false));
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onPreviewLoaded(Bitmap previewBitmap) {
        try {
            debug("onPreviewLoaded", new Object[0]);
            if (this.bitmap == null && !this.imageLoadedSent) {
                Rect rect = this.pRegion;
                if (rect != null) {
                    this.bitmap = Bitmap.createBitmap(previewBitmap, rect.left, rect.top, rect.width(), this.pRegion.height());
                } else {
                    this.bitmap = previewBitmap;
                }
                this.bitmapIsPreview = true;
                if (checkReady()) {
                    invalidate();
                    requestLayout();
                }
                return;
            }
            previewBitmap.recycle();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onTileLoaded() {
        Bitmap bitmap;
        try {
            debug("onTileLoaded", new Object[0]);
            checkReady();
            checkImageLoaded();
            if (isBaseLayerReady() && (bitmap = this.bitmap) != null) {
                if (!this.bitmapIsCached && !bitmap.isRecycled()) {
                    this.bitmap.recycle();
                }
                this.bitmap = null;
                OnImageEventListener onImageEventListener = this.onImageEventListener;
                if (onImageEventListener != null && this.bitmapIsCached) {
                    onImageEventListener.onPreviewReleased();
                }
                this.bitmapIsPreview = false;
                this.bitmapIsCached = false;
            }
            invalidate();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onTilesInited(ImageRegionDecoder decoder, int sWidth, int sHeight, int sOrientation) {
        int i11;
        int i12;
        int i13;
        try {
            debug("onTilesInited sWidth=%d, sHeight=%d, sOrientation=%d", Integer.valueOf(sWidth), Integer.valueOf(sHeight), Integer.valueOf(this.orientation));
            int i14 = this.sWidth;
            if (i14 > 0 && (i13 = this.sHeight) > 0 && (i14 != sWidth || i13 != sHeight)) {
                reset(false);
                Bitmap bitmap = this.bitmap;
                if (bitmap != null) {
                    if (!this.bitmapIsCached && !bitmap.isRecycled()) {
                        this.bitmap.recycle();
                    }
                    this.bitmap = null;
                    OnImageEventListener onImageEventListener = this.onImageEventListener;
                    if (onImageEventListener != null && this.bitmapIsCached) {
                        onImageEventListener.onPreviewReleased();
                    }
                    this.bitmapIsPreview = false;
                    this.bitmapIsCached = false;
                }
            }
            this.decoder = decoder;
            this.sWidth = sWidth;
            this.sHeight = sHeight;
            this.sOrientation = sOrientation;
            checkReady();
            if (!checkImageLoaded() && (i11 = this.maxTileWidth) > 0 && i11 != Integer.MAX_VALUE && (i12 = this.maxTileHeight) > 0 && i12 != Integer.MAX_VALUE && getWidth() > 0 && getHeight() > 0) {
                initialiseBaseLayer(new Point(this.maxTileWidth, this.maxTileHeight));
            }
            invalidate();
            requestLayout();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void setMatrixArray(float[] array, float f02, float f12, float f22, float f32, float f42, float f52, float f62, float f72) {
        array[0] = f02;
        array[1] = f12;
        array[2] = f22;
        array[3] = f32;
        array[4] = f42;
        array[5] = f52;
        array[6] = f62;
        array[7] = f72;
    }

    private boolean tileVisible(Tile tile) {
        return viewToSourceX(0.0f) <= ((float) tile.sRect.right) && ((float) tile.sRect.left) <= viewToSourceX((float) getWidth()) && viewToSourceY(0.0f) <= ((float) tile.sRect.bottom) && ((float) tile.sRect.top) <= viewToSourceY((float) getHeight());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) throws Throwable {
        int i11;
        char c11;
        float height;
        int i12;
        super.onDraw(canvas);
        createPaints();
        if (this.sWidth == 0 || this.sHeight == 0 || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        if (this.tileMap == null && this.decoder != null) {
            initialiseBaseLayer(getMaxBitmapDimensions(canvas));
        }
        if (checkReady()) {
            preDraw();
            Anim anim = this.anim;
            if (anim != null && anim.vFocusStart != null) {
                float f11 = this.scale;
                if (this.vTranslateBefore == null) {
                    this.vTranslateBefore = new PointF(0.0f, 0.0f);
                }
                this.vTranslateBefore.set(this.vTranslate);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.anim.time;
                boolean z11 = jCurrentTimeMillis > this.anim.duration;
                long jMin = Math.min(jCurrentTimeMillis, this.anim.duration);
                this.scale = ease(this.anim.easing, jMin, this.anim.scaleStart, this.anim.scaleEnd - this.anim.scaleStart, this.anim.duration);
                float fEase = ease(this.anim.easing, jMin, this.anim.vFocusStart.x, this.anim.vFocusEnd.x - this.anim.vFocusStart.x, this.anim.duration);
                float fEase2 = ease(this.anim.easing, jMin, this.anim.vFocusStart.y, this.anim.vFocusEnd.y - this.anim.vFocusStart.y, this.anim.duration);
                this.vTranslate.x -= sourceToViewX(this.anim.sCenterEnd.x) - fEase;
                this.vTranslate.y -= sourceToViewY(this.anim.sCenterEnd.y) - fEase2;
                fitToBounds(z11 || this.anim.scaleStart == this.anim.scaleEnd);
                sendStateChanged(f11, this.vTranslateBefore, this.anim.origin);
                refreshRequiredTiles(z11);
                if (z11) {
                    if (this.anim.listener != null) {
                        try {
                            this.anim.listener.onComplete();
                        } catch (Exception e11) {
                            Log.w(TAG, "Error thrown by animation listener", e11);
                        }
                    }
                    this.anim = null;
                }
                invalidate();
            }
            if (this.tileMap == null || !isBaseLayerReady()) {
                i11 = 5;
                c11 = 0;
                if (this.bitmap != null) {
                    float width = this.scale;
                    if (this.bitmapIsPreview) {
                        width *= this.sWidth / r0.getWidth();
                        height = this.scale * (this.sHeight / this.bitmap.getHeight());
                    } else {
                        height = width;
                    }
                    if (this.matrix == null) {
                        this.matrix = new Matrix();
                    }
                    this.matrix.reset();
                    this.matrix.postScale(width, height);
                    this.matrix.postRotate(getRequiredRotation());
                    Matrix matrix = this.matrix;
                    PointF pointF = this.vTranslate;
                    matrix.postTranslate(pointF.x, pointF.y);
                    if (getRequiredRotation() == 180) {
                        Matrix matrix2 = this.matrix;
                        float f12 = this.scale;
                        matrix2.postTranslate(this.sWidth * f12, f12 * this.sHeight);
                    } else if (getRequiredRotation() == 90) {
                        this.matrix.postTranslate(this.scale * this.sHeight, 0.0f);
                    } else if (getRequiredRotation() == 270) {
                        this.matrix.postTranslate(0.0f, this.scale * this.sWidth);
                    }
                    if (this.tileBgPaint != null) {
                        if (this.sRect == null) {
                            this.sRect = new RectF();
                        }
                        this.sRect.set(0.0f, 0.0f, this.bitmapIsPreview ? this.bitmap.getWidth() : this.sWidth, this.bitmapIsPreview ? this.bitmap.getHeight() : this.sHeight);
                        this.matrix.mapRect(this.sRect);
                        canvas.drawRect(this.sRect, this.tileBgPaint);
                    }
                    Bitmap bitmap = this.bitmap;
                    if (bitmap != null && !bitmap.isRecycled()) {
                        canvas.drawBitmap(this.bitmap, this.matrix, this.bitmapPaint);
                    } else if (this.mOnHandleErrorListener != null) {
                        Log.d(TAG, "onBitmapError2");
                        this.mOnHandleErrorListener.onBitmapError();
                    }
                }
            } else {
                int iMin = Math.min(this.fullImageSampleSize, calculateInSampleSize(this.scale));
                boolean z12 = false;
                for (Map.Entry<Integer, List<Tile>> entry : this.tileMap.entrySet()) {
                    if (entry.getKey().intValue() == iMin) {
                        for (Tile tile : entry.getValue()) {
                            if (tile.visible && (tile.loading || tile.bitmap == null)) {
                                z12 = true;
                            }
                        }
                    }
                }
                for (Map.Entry<Integer, List<Tile>> entry2 : this.tileMap.entrySet()) {
                    if (entry2.getKey().intValue() == iMin || z12) {
                        for (Tile tile2 : entry2.getValue()) {
                            sourceToViewRect(tile2.sRect, tile2.vRect);
                            if (tile2.loading || tile2.bitmap == null) {
                                i12 = 5;
                                if (tile2.loading && this.debug) {
                                    canvas.drawText("LOADING", tile2.vRect.left + m104237px(5), tile2.vRect.top + m104237px(35), this.debugTextPaint);
                                }
                            } else {
                                if (this.tileBgPaint != null) {
                                    canvas.drawRect(tile2.vRect, this.tileBgPaint);
                                }
                                if (this.matrix == null) {
                                    this.matrix = new Matrix();
                                }
                                this.matrix.reset();
                                i12 = 5;
                                setMatrixArray(this.srcArray, 0.0f, 0.0f, tile2.bitmap.getWidth(), 0.0f, tile2.bitmap.getWidth(), tile2.bitmap.getHeight(), 0.0f, tile2.bitmap.getHeight());
                                if (getRequiredRotation() == 0) {
                                    setMatrixArray(this.dstArray, tile2.vRect.left, tile2.vRect.top, tile2.vRect.right, tile2.vRect.top, tile2.vRect.right, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.bottom);
                                } else if (getRequiredRotation() == 90) {
                                    setMatrixArray(this.dstArray, tile2.vRect.right, tile2.vRect.top, tile2.vRect.right, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.top);
                                } else if (getRequiredRotation() == 180) {
                                    setMatrixArray(this.dstArray, tile2.vRect.right, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.top, tile2.vRect.right, tile2.vRect.top);
                                } else if (getRequiredRotation() == 270) {
                                    setMatrixArray(this.dstArray, tile2.vRect.left, tile2.vRect.bottom, tile2.vRect.left, tile2.vRect.top, tile2.vRect.right, tile2.vRect.top, tile2.vRect.right, tile2.vRect.bottom);
                                }
                                this.matrix.setPolyToPoly(this.srcArray, 0, this.dstArray, 0, 4);
                                if (tile2.bitmap != null && !tile2.bitmap.isRecycled()) {
                                    canvas.drawBitmap(tile2.bitmap, this.matrix, this.bitmapPaint);
                                } else if (this.mOnHandleErrorListener != null) {
                                    Log.d(TAG, "onBitmapError1");
                                    this.mOnHandleErrorListener.onBitmapError();
                                }
                                if (this.debug) {
                                    canvas.drawRect(tile2.vRect, this.debugLinePaint);
                                }
                            }
                            if (tile2.visible && this.debug) {
                                canvas.drawText("ISS " + tile2.sampleSize + " RECT " + tile2.sRect.top + "," + tile2.sRect.left + "," + tile2.sRect.bottom + "," + tile2.sRect.right, tile2.vRect.left + m104237px(i12), tile2.vRect.top + m104237px(15), this.debugTextPaint);
                            }
                        }
                    }
                }
                i11 = 5;
                c11 = 0;
            }
            if (this.debug) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scale: ");
                Locale locale = Locale.ENGLISH;
                Object[] objArr = new Object[1];
                objArr[c11] = Float.valueOf(this.scale);
                sb2.append(String.format(locale, "%.2f", objArr));
                sb2.append(" (");
                Object[] objArr2 = new Object[1];
                objArr2[c11] = Float.valueOf(minScale());
                sb2.append(String.format(locale, "%.2f", objArr2));
                sb2.append(" - ");
                Object[] objArr3 = new Object[1];
                objArr3[c11] = Float.valueOf(this.maxScale);
                sb2.append(String.format(locale, "%.2f", objArr3));
                sb2.append(")");
                canvas.drawText(sb2.toString(), m104237px(i11), m104237px(15), this.debugTextPaint);
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Translate: ");
                Object[] objArr4 = new Object[1];
                objArr4[c11] = Float.valueOf(this.vTranslate.x);
                sb3.append(String.format(locale, "%.2f", objArr4));
                sb3.append(Constants.COLON_SEPARATOR);
                Object[] objArr5 = new Object[1];
                objArr5[c11] = Float.valueOf(this.vTranslate.y);
                sb3.append(String.format(locale, "%.2f", objArr5));
                canvas.drawText(sb3.toString(), m104237px(i11), m104237px(30), this.debugTextPaint);
                PointF center = getCenter();
                StringBuilder sb4 = new StringBuilder();
                sb4.append("Source center: ");
                Object[] objArr6 = new Object[1];
                objArr6[c11] = Float.valueOf(center.x);
                sb4.append(String.format(locale, "%.2f", objArr6));
                sb4.append(Constants.COLON_SEPARATOR);
                Object[] objArr7 = new Object[1];
                objArr7[c11] = Float.valueOf(center.y);
                sb4.append(String.format(locale, "%.2f", objArr7));
                canvas.drawText(sb4.toString(), m104237px(i11), m104237px(45), this.debugTextPaint);
                Anim anim2 = this.anim;
                if (anim2 != null) {
                    PointF pointFSourceToViewCoord = sourceToViewCoord(anim2.sCenterStart);
                    PointF pointFSourceToViewCoord2 = sourceToViewCoord(this.anim.sCenterEndRequested);
                    PointF pointFSourceToViewCoord3 = sourceToViewCoord(this.anim.sCenterEnd);
                    canvas.drawCircle(pointFSourceToViewCoord.x, pointFSourceToViewCoord.y, m104237px(10), this.debugLinePaint);
                    this.debugLinePaint.setColor(SupportMenu.CATEGORY_MASK);
                    canvas.drawCircle(pointFSourceToViewCoord2.x, pointFSourceToViewCoord2.y, m104237px(20), this.debugLinePaint);
                    this.debugLinePaint.setColor(-16776961);
                    canvas.drawCircle(pointFSourceToViewCoord3.x, pointFSourceToViewCoord3.y, m104237px(25), this.debugLinePaint);
                    this.debugLinePaint.setColor(-16711681);
                    canvas.drawCircle(getWidth() / 2, getHeight() / 2, m104237px(30), this.debugLinePaint);
                }
                if (this.vCenterStart != null) {
                    this.debugLinePaint.setColor(SupportMenu.CATEGORY_MASK);
                    PointF pointF2 = this.vCenterStart;
                    canvas.drawCircle(pointF2.x, pointF2.y, m104237px(20), this.debugLinePaint);
                }
                if (this.quickScaleSCenter != null) {
                    this.debugLinePaint.setColor(-16776961);
                    canvas.drawCircle(sourceToViewX(this.quickScaleSCenter.x), sourceToViewY(this.quickScaleSCenter.y), m104237px(35), this.debugLinePaint);
                }
                if (this.quickScaleVStart != null && this.isQuickScaling) {
                    this.debugLinePaint.setColor(-16711681);
                    PointF pointF3 = this.quickScaleVStart;
                    canvas.drawCircle(pointF3.x, pointF3.y, m104237px(30), this.debugLinePaint);
                }
                this.debugLinePaint.setColor(-65281);
            }
        }
    }

    public void onImageLoaded() {
    }

    public void recycle() {
        reset(true);
        this.bitmapPaint = null;
        this.debugTextPaint = null;
        this.debugLinePaint = null;
        this.tileBgPaint = null;
    }

    public final void resetScaleAndCenter() {
        this.anim = null;
        this.pendingScale = Float.valueOf(limitedScale(0.0f));
        if (isReady()) {
            this.sPendingCenter = new PointF(sWidth() / 2, sHeight() / 2);
        } else {
            this.sPendingCenter = new PointF(0.0f, 0.0f);
        }
        invalidate();
    }

    public final void setDoubleTapZoomDuration(int durationMs) {
        this.doubleTapZoomDuration = Math.max(0, durationMs);
    }

    public final void setImage(@NonNull ImageSource imageSource) {
        setImage(imageSource, null, null);
    }

    public void setMaxTileSize(int maxPixels) {
        this.maxTileWidth = maxPixels;
        this.maxTileHeight = maxPixels;
    }

    public final void setScaleAndCenter(float scale, @Nullable PointF sCenter) {
        this.anim = null;
        this.pendingScale = Float.valueOf(scale);
        this.sPendingCenter = sCenter;
        this.sRequestedCenter = sCenter;
        invalidate();
    }

    @Nullable
    public final PointF sourceToViewCoord(PointF sxy) {
        return sourceToViewCoord(sxy.x, sxy.y, new PointF());
    }

    @Nullable
    public final PointF viewToSourceCoord(PointF vxy) {
        return viewToSourceCoord(vxy.x, vxy.y, new PointF());
    }

    private int calculateInSampleSize(float scale) {
        int iRound;
        if (this.minimumTileDpi > 0) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            scale *= this.minimumTileDpi / ((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f);
        }
        int iSWidth = (int) (sWidth() * scale);
        int iSHeight = (int) (sHeight() * scale);
        if (iSWidth == 0 || iSHeight == 0) {
            return 32;
        }
        int i11 = 1;
        if (sHeight() > iSHeight || sWidth() > iSWidth) {
            iRound = Math.round(sHeight() / iSHeight);
            int iRound2 = Math.round(sWidth() / iSWidth);
            if (iRound >= iRound2) {
                iRound = iRound2;
            }
        } else {
            iRound = 1;
        }
        while (true) {
            int i12 = i11 * 2;
            if (i12 >= iRound) {
                return i11;
            }
            i11 = i12;
        }
    }

    private void createPaints() {
        if (this.bitmapPaint == null) {
            Paint paint = new Paint();
            this.bitmapPaint = paint;
            paint.setAntiAlias(true);
            this.bitmapPaint.setFilterBitmap(true);
            this.bitmapPaint.setDither(true);
        }
        if ((this.debugTextPaint == null || this.debugLinePaint == null) && this.debug) {
            Paint paint2 = new Paint();
            this.debugTextPaint = paint2;
            paint2.setTextSize(m104237px(12));
            this.debugTextPaint.setColor(-65281);
            this.debugTextPaint.setStyle(Paint.Style.FILL);
            Paint paint3 = new Paint();
            this.debugLinePaint = paint3;
            paint3.setColor(-65281);
            this.debugLinePaint.setStyle(Paint.Style.STROKE);
            this.debugLinePaint.setStrokeWidth(m104237px(1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void debug(String message, Object... args) {
        if (this.debug) {
            Log.d(TAG, String.format(message, args));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doubleTapZoom(PointF sCenter, PointF vFocus) {
        if (!this.panEnabled) {
            PointF pointF = this.sRequestedCenter;
            if (pointF != null) {
                sCenter.x = pointF.x;
                sCenter.y = pointF.y;
            } else {
                sCenter.x = sWidth() / 2;
                sCenter.y = sHeight() / 2;
            }
        }
        float fMin = Math.min(this.maxScale, this.doubleTapZoomScale);
        float f11 = this.scale;
        boolean z11 = ((double) f11) <= ((double) fMin) * 0.9d || f11 == this.minScale;
        if (!z11) {
            fMin = minScale();
        }
        int i11 = this.doubleTapZoomStyle;
        if (i11 == 3) {
            setScaleAndCenter(fMin, sCenter);
        } else if (i11 == 2 || !z11 || !this.panEnabled) {
            new AnimationBuilder(fMin, sCenter).withInterruptible(false).withDuration(this.doubleTapZoomDuration).withOrigin(4).start();
        } else if (i11 == 1) {
            new AnimationBuilder(fMin, sCenter, vFocus).withInterruptible(false).withDuration(this.doubleTapZoomDuration).withOrigin(4).start();
        }
        invalidate();
    }

    private void execute(AsyncTask<Void, Void, ?> asyncTask) {
        asyncTask.executeOnExecutor(this.executor, new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public int getExifOrientation(Context context, String sourceUri) {
        int i11 = 0;
        if (sourceUri.startsWith("content")) {
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = context.getContentResolver().query(Uri.parse(sourceUri), new String[]{"orientation"}, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        int i12 = cursorQuery.getInt(0);
                        if (!VALID_ORIENTATIONS.contains(Integer.valueOf(i12)) || i12 == -1) {
                            Log.w(TAG, "Unsupported orientation: " + i12);
                        } else {
                            i11 = i12;
                        }
                    }
                } catch (Exception unused) {
                    Log.w(TAG, "Could not get orientation of image from media store");
                    if (cursorQuery != null) {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } finally {
            }
        } else if (sourceUri.startsWith("file:///") && !sourceUri.startsWith("file:///android_asset/")) {
            try {
                int attributeInt = new ExifInterface(sourceUri.substring(7)).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                if (attributeInt != 1 && attributeInt != 0) {
                    if (attributeInt == 6) {
                        return 90;
                    }
                    if (attributeInt == 3) {
                        return 180;
                    }
                    if (attributeInt == 8) {
                        return 270;
                    }
                    Log.w(TAG, "Unsupported EXIF orientation: " + attributeInt);
                }
                return 0;
            } catch (Exception unused2) {
                Log.w(TAG, "Could not get EXIF orientation of image");
            }
        }
        return i11;
    }

    @NonNull
    private Point getMaxBitmapDimensions(Canvas canvas) {
        return new Point(Math.min(canvas.getMaximumBitmapWidth(), this.maxTileWidth), Math.min(canvas.getMaximumBitmapHeight(), this.maxTileHeight));
    }

    public static Bitmap.Config getPreferredBitmapConfig() {
        return preferredBitmapConfig;
    }

    @AnyThread
    private int getRequiredRotation() {
        int i11 = this.orientation;
        return i11 == -1 ? this.sOrientation : i11;
    }

    private void initialiseTileMap(Point maxTileDimensions) {
        int i11 = 1;
        debug("initialiseTileMap maxTileDimensions=%dx%d", Integer.valueOf(maxTileDimensions.x), Integer.valueOf(maxTileDimensions.y));
        this.tileMap = new LinkedHashMap();
        int i12 = this.fullImageSampleSize;
        int i13 = 1;
        int i14 = 1;
        while (true) {
            int iSWidth = sWidth() / i13;
            int iSHeight = sHeight() / i14;
            int i15 = iSWidth / i12;
            int i16 = iSHeight / i12;
            while (true) {
                if (i15 + i13 + i11 <= maxTileDimensions.x && (i15 <= getWidth() * 1.25d || i12 >= this.fullImageSampleSize)) {
                    break;
                }
                i13++;
                iSWidth = sWidth() / i13;
                i15 = iSWidth / i12;
            }
            while (true) {
                if (i16 + i14 + i11 <= maxTileDimensions.y && (i16 <= getHeight() * 1.25d || i12 >= this.fullImageSampleSize)) {
                    break;
                }
                i14++;
                iSHeight = sHeight() / i14;
                i16 = iSHeight / i12;
            }
            ArrayList arrayList = new ArrayList(i13 * i14);
            int i17 = 0;
            while (i17 < i13) {
                int i18 = 0;
                while (i18 < i14) {
                    Tile tile = new Tile();
                    tile.sampleSize = i12;
                    tile.visible = i12 == this.fullImageSampleSize;
                    tile.sRect = new Rect(i17 * iSWidth, i18 * iSHeight, i17 == i13 + (-1) ? sWidth() : (i17 + 1) * iSWidth, i18 == i14 + (-1) ? sHeight() : (i18 + 1) * iSHeight);
                    tile.vRect = new Rect(0, 0, 0, 0);
                    tile.fileSRect = new Rect(tile.sRect);
                    arrayList.add(tile);
                    i18++;
                }
                i17++;
            }
            this.tileMap.put(Integer.valueOf(i12), arrayList);
            i11 = 1;
            if (i12 == 1) {
                return;
            } else {
                i12 /= 2;
            }
        }
    }

    private boolean isBaseLayerReady() {
        boolean z11 = true;
        if (this.bitmap != null && !this.bitmapIsPreview) {
            return true;
        }
        Map<Integer, List<Tile>> map = this.tileMap;
        if (map == null) {
            return false;
        }
        for (Map.Entry<Integer, List<Tile>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == this.fullImageSampleSize) {
                for (Tile tile : entry.getValue()) {
                    if (tile.loading || tile.bitmap == null) {
                        z11 = false;
                    }
                }
            }
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void onImageLoaded(Bitmap bitmap, int sOrientation, boolean bitmapIsCached) {
        OnImageEventListener onImageEventListener;
        try {
            debug("onImageLoaded", new Object[0]);
            int i11 = this.sWidth;
            if (i11 > 0 && this.sHeight > 0 && (i11 != bitmap.getWidth() || this.sHeight != bitmap.getHeight())) {
                reset(false);
            }
            Bitmap bitmap2 = this.bitmap;
            if (bitmap2 != null && !bitmap2.isRecycled() && !this.bitmapIsCached) {
                this.bitmap.recycle();
            }
            if (this.bitmap != null && this.bitmapIsCached && (onImageEventListener = this.onImageEventListener) != null) {
                onImageEventListener.onPreviewReleased();
            }
            this.bitmapIsPreview = false;
            this.bitmapIsCached = bitmapIsCached;
            this.bitmap = bitmap;
            this.sWidth = bitmap.getWidth();
            this.sHeight = bitmap.getHeight();
            this.sOrientation = sOrientation;
            boolean zCheckReady = checkReady();
            boolean zCheckImageLoaded = checkImageLoaded();
            if (zCheckReady || zCheckImageLoaded) {
                invalidate();
                requestLayout();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: px */
    private int m104237px(int px2) {
        return (int) (this.density * px2);
    }

    private void refreshRequiredTiles(boolean load) {
        if (this.decoder == null || this.tileMap == null) {
            return;
        }
        int iMin = Math.min(this.fullImageSampleSize, calculateInSampleSize(this.scale));
        Iterator<Map.Entry<Integer, List<Tile>>> it = this.tileMap.entrySet().iterator();
        while (it.hasNext()) {
            for (Tile tile : it.next().getValue()) {
                if (tile.sampleSize < iMin || (tile.sampleSize > iMin && tile.sampleSize != this.fullImageSampleSize)) {
                    tile.visible = false;
                    if (tile.bitmap != null && !tile.bitmap.isRecycled()) {
                        tile.bitmap.recycle();
                        tile.bitmap = null;
                    }
                }
                if (tile.sampleSize == iMin) {
                    if (tileVisible(tile)) {
                        tile.visible = true;
                        if (!tile.loading && tile.bitmap == null && load) {
                            execute(new TileLoadTask(this, this.decoder, tile));
                        }
                    } else if (tile.sampleSize != this.fullImageSampleSize) {
                        tile.visible = false;
                        if (tile.bitmap != null && !tile.bitmap.isRecycled()) {
                            tile.bitmap.recycle();
                            tile.bitmap = null;
                        }
                    }
                } else if (tile.sampleSize == this.fullImageSampleSize) {
                    tile.visible = true;
                }
            }
        }
    }

    private void reset(boolean newImage) {
        OnImageEventListener onImageEventListener;
        debug("reset newImage=" + newImage, new Object[0]);
        this.scale = 0.0f;
        this.scaleStart = 0.0f;
        this.vTranslate = null;
        this.vTranslateStart = null;
        this.vTranslateBefore = null;
        this.pendingScale = Float.valueOf(0.0f);
        this.sPendingCenter = null;
        this.sRequestedCenter = null;
        this.isZooming = false;
        this.isPanning = false;
        this.isQuickScaling = false;
        this.maxTouchCount = 0;
        this.fullImageSampleSize = 0;
        this.vCenterStart = null;
        this.vDistStart = 0.0f;
        this.quickScaleLastDistance = 0.0f;
        this.quickScaleMoved = false;
        this.quickScaleSCenter = null;
        this.quickScaleVLastPoint = null;
        this.quickScaleVStart = null;
        this.anim = null;
        this.satTemp = null;
        this.matrix = null;
        this.sRect = null;
        if (newImage) {
            this.uri = null;
            this.decoderLock.writeLock().lock();
            try {
                ImageRegionDecoder imageRegionDecoder = this.decoder;
                if (imageRegionDecoder != null) {
                    imageRegionDecoder.recycle();
                    this.decoder = null;
                }
                this.decoderLock.writeLock().unlock();
                Bitmap bitmap = this.bitmap;
                if (bitmap != null && !bitmap.isRecycled() && !this.bitmapIsCached) {
                    this.bitmap.recycle();
                }
                if (this.bitmap != null && this.bitmapIsCached && (onImageEventListener = this.onImageEventListener) != null) {
                    onImageEventListener.onPreviewReleased();
                }
                this.sWidth = 0;
                this.sHeight = 0;
                this.sOrientation = 0;
                this.sRegion = null;
                this.pRegion = null;
                this.readySent = false;
                this.imageLoadedSent = false;
                this.bitmap = null;
                this.bitmapIsPreview = false;
                this.bitmapIsCached = false;
            } catch (Throwable th2) {
                this.decoderLock.writeLock().unlock();
                throw th2;
            }
        }
        Map<Integer, List<Tile>> map = this.tileMap;
        if (map != null) {
            Iterator<Map.Entry<Integer, List<Tile>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                for (Tile tile : it.next().getValue()) {
                    tile.visible = false;
                    if (tile.bitmap != null && !tile.bitmap.isRecycled()) {
                        tile.bitmap.recycle();
                        tile.bitmap = null;
                    }
                }
            }
            this.tileMap = null;
        }
        setGestureDetector(getContext());
    }

    private void restoreState(ImageViewState state) {
        if (state == null || !VALID_ORIENTATIONS.contains(Integer.valueOf(state.getOrientation()))) {
            return;
        }
        this.orientation = state.getOrientation();
        this.pendingScale = Float.valueOf(state.getScale());
        this.sPendingCenter = state.getCenter();
        invalidate();
    }

    private void sendStateChanged(float oldScale, PointF oldVTranslate, int origin) {
        OnStateChangedListener onStateChangedListener = this.onStateChangedListener;
        if (onStateChangedListener != null) {
            float f11 = this.scale;
            if (f11 != oldScale) {
                onStateChangedListener.onScaleChanged(f11, origin);
            }
        }
        if (this.onStateChangedListener == null || this.vTranslate.equals(oldVTranslate)) {
            return;
        }
        this.onStateChangedListener.onCenterChanged(getCenter(), origin);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGestureDetector(final Context context) {
        this.detector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.2
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent e11) {
                if (!BookSubsamplingScaleImageView.this.zoomEnabled || !BookSubsamplingScaleImageView.this.readySent || BookSubsamplingScaleImageView.this.vTranslate == null) {
                    return super.onDoubleTapEvent(e11);
                }
                BookSubsamplingScaleImageView.this.setGestureDetector(context);
                if (!BookSubsamplingScaleImageView.this.quickScaleEnabled) {
                    BookSubsamplingScaleImageView bookSubsamplingScaleImageView = BookSubsamplingScaleImageView.this;
                    bookSubsamplingScaleImageView.doubleTapZoom(bookSubsamplingScaleImageView.viewToSourceCoord(new PointF(e11.getX(), e11.getY())), new PointF(e11.getX(), e11.getY()));
                    return true;
                }
                BookSubsamplingScaleImageView.this.vCenterStart = new PointF(e11.getX(), e11.getY());
                BookSubsamplingScaleImageView.this.vTranslateStart = new PointF(BookSubsamplingScaleImageView.this.vTranslate.x, BookSubsamplingScaleImageView.this.vTranslate.y);
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView2 = BookSubsamplingScaleImageView.this;
                bookSubsamplingScaleImageView2.scaleStart = bookSubsamplingScaleImageView2.scale;
                BookSubsamplingScaleImageView.this.isQuickScaling = true;
                BookSubsamplingScaleImageView.this.isZooming = true;
                BookSubsamplingScaleImageView.this.quickScaleLastDistance = -1.0f;
                BookSubsamplingScaleImageView bookSubsamplingScaleImageView3 = BookSubsamplingScaleImageView.this;
                bookSubsamplingScaleImageView3.quickScaleSCenter = bookSubsamplingScaleImageView3.viewToSourceCoord(bookSubsamplingScaleImageView3.vCenterStart);
                BookSubsamplingScaleImageView.this.quickScaleVStart = new PointF(e11.getX(), e11.getY());
                BookSubsamplingScaleImageView.this.quickScaleVLastPoint = new PointF(BookSubsamplingScaleImageView.this.quickScaleSCenter.x, BookSubsamplingScaleImageView.this.quickScaleSCenter.y);
                BookSubsamplingScaleImageView.this.quickScaleMoved = false;
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent e12, MotionEvent e22, float velocityX, float velocityY) {
                if (!BookSubsamplingScaleImageView.this.panEnabled || !BookSubsamplingScaleImageView.this.readySent || BookSubsamplingScaleImageView.this.vTranslate == null || e12 == null || e22 == null || ((Math.abs(e12.getX() - e22.getX()) <= 50.0f && Math.abs(e12.getY() - e22.getY()) <= 50.0f) || ((Math.abs(velocityX) <= 500.0f && Math.abs(velocityY) <= 500.0f) || BookSubsamplingScaleImageView.this.isZooming))) {
                    return super.onFling(e12, e22, velocityX, velocityY);
                }
                PointF pointF = new PointF(BookSubsamplingScaleImageView.this.vTranslate.x + (velocityX * 0.25f), BookSubsamplingScaleImageView.this.vTranslate.y + (velocityY * 0.25f));
                new AnimationBuilder(new PointF(((BookSubsamplingScaleImageView.this.getWidth() / 2) - pointF.x) / BookSubsamplingScaleImageView.this.scale, ((BookSubsamplingScaleImageView.this.getHeight() / 2) - pointF.y) / BookSubsamplingScaleImageView.this.scale)).withEasing(1).withPanLimited(false).withOrigin(3).start();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e11) {
                BookSubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
        this.singleDetector = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent e11) {
                BookSubsamplingScaleImageView.this.performClick();
                return true;
            }
        });
    }

    public static void setPreferredBitmapConfig(Bitmap.Config preferredBitmapConfig2) {
        preferredBitmapConfig = preferredBitmapConfig2;
    }

    private void sourceToViewRect(@NonNull Rect sRect, @NonNull Rect vTarget) {
        vTarget.set((int) sourceToViewX(sRect.left), (int) sourceToViewY(sRect.top), (int) sourceToViewX(sRect.right), (int) sourceToViewY(sRect.bottom));
    }

    private float sourceToViewX(float sx2) {
        PointF pointF = this.vTranslate;
        if (pointF == null) {
            return Float.NaN;
        }
        return (sx2 * this.scale) + pointF.x;
    }

    private float sourceToViewY(float sy2) {
        PointF pointF = this.vTranslate;
        if (pointF == null) {
            return Float.NaN;
        }
        return (sy2 * this.scale) + pointF.y;
    }

    private float viewToSourceX(float vx2) {
        PointF pointF = this.vTranslate;
        if (pointF == null) {
            return Float.NaN;
        }
        return (vx2 - pointF.x) / this.scale;
    }

    private float viewToSourceY(float vy2) {
        PointF pointF = this.vTranslate;
        if (pointF == null) {
            return Float.NaN;
        }
        return (vy2 - pointF.y) / this.scale;
    }

    public float getMaxScale() {
        return this.maxScale;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getSHeight() {
        return this.sHeight;
    }

    public final int getSWidth() {
        return this.sWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    @Nullable
    public final ImageViewState getState() {
        if (this.vTranslate == null || this.sWidth <= 0 || this.sHeight <= 0) {
            return null;
        }
        return new ImageViewState(getScale(), getCenter(), getOrientation());
    }

    public boolean hasImage() {
        return (this.uri == null && this.bitmap == null) ? false : true;
    }

    public final boolean isImageLoaded() {
        return this.imageLoadedSent;
    }

    public final boolean isPanEnabled() {
        return this.panEnabled;
    }

    public final boolean isQuickScaleEnabled() {
        return this.quickScaleEnabled;
    }

    public final boolean isReady() {
        return this.readySent;
    }

    public final boolean isZoomEnabled() {
        return this.zoomEnabled;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@NonNull MotionEvent event) {
        GestureDetector gestureDetector;
        Anim anim = this.anim;
        if (anim != null && !anim.interruptible) {
            requestDisallowInterceptTouchEvent(true);
            return true;
        }
        Anim anim2 = this.anim;
        if (anim2 != null && anim2.listener != null) {
            try {
                this.anim.listener.onInterruptedByUser();
            } catch (Exception e11) {
                Log.w(TAG, "Error thrown by animation listener", e11);
            }
        }
        this.anim = null;
        if (this.vTranslate == null) {
            GestureDetector gestureDetector2 = this.singleDetector;
            if (gestureDetector2 != null) {
                gestureDetector2.onTouchEvent(event);
            }
            return true;
        }
        if (!this.isQuickScaling && ((gestureDetector = this.detector) == null || gestureDetector.onTouchEvent(event))) {
            this.isZooming = false;
            this.isPanning = false;
            this.maxTouchCount = 0;
            return true;
        }
        if (this.vTranslateStart == null) {
            this.vTranslateStart = new PointF(0.0f, 0.0f);
        }
        if (this.vTranslateBefore == null) {
            this.vTranslateBefore = new PointF(0.0f, 0.0f);
        }
        if (this.vCenterStart == null) {
            this.vCenterStart = new PointF(0.0f, 0.0f);
        }
        float f11 = this.scale;
        this.vTranslateBefore.set(this.vTranslate);
        boolean zOnTouchEventInternal = onTouchEventInternal(event);
        sendStateChanged(f11, this.vTranslateBefore, 2);
        return zOnTouchEventInternal || super.onTouchEvent(event);
    }

    public final void setBitmapDecoderClass(@NonNull Class<? extends ImageDecoder> bitmapDecoderClass) {
        if (bitmapDecoderClass == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.bitmapDecoderFactory = new CompatDecoderFactory(bitmapDecoderClass);
    }

    public final void setBitmapDecoderFactory(@NonNull DecoderFactory<? extends ImageDecoder> bitmapDecoderFactory) {
        if (bitmapDecoderFactory == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.bitmapDecoderFactory = bitmapDecoderFactory;
    }

    public final void setDebug(boolean debug) {
        this.debug = debug;
    }

    public final void setDoubleTapZoomScale(float doubleTapZoomScale) {
        this.doubleTapZoomScale = doubleTapZoomScale;
    }

    public final void setDoubleTapZoomStyle(int doubleTapZoomStyle) {
        if (VALID_ZOOM_STYLES.contains(Integer.valueOf(doubleTapZoomStyle))) {
            this.doubleTapZoomStyle = doubleTapZoomStyle;
            return;
        }
        throw new IllegalArgumentException("Invalid zoom style: " + doubleTapZoomStyle);
    }

    public void setEagerLoadingEnabled(boolean eagerLoadingEnabled) {
        this.eagerLoadingEnabled = eagerLoadingEnabled;
    }

    public void setExecutor(@NonNull Executor executor) {
        if (executor == null) {
            throw new NullPointerException("Executor must not be null");
        }
        this.executor = executor;
    }

    public final void setImage(@NonNull ImageSource imageSource, ImageViewState state) {
        setImage(imageSource, null, state);
    }

    public final void setMaxScale(float maxScale) {
        this.maxScale = maxScale;
    }

    public final void setMinScale(float minScale) {
        this.minScale = minScale;
    }

    public final void setMinimumScaleType(int scaleType) {
        if (!VALID_SCALE_TYPES.contains(Integer.valueOf(scaleType))) {
            throw new IllegalArgumentException("Invalid scale type: " + scaleType);
        }
        this.minimumScaleType = scaleType;
        if (isReady()) {
            fitToBounds(true);
            invalidate();
        }
    }

    public void setOnHandleErrorListener(OnHandleErrorListener onHandleErrorListener) {
        this.mOnHandleErrorListener = onHandleErrorListener;
    }

    public void setOnImageEventListener(OnImageEventListener onImageEventListener) {
        this.onImageEventListener = onImageEventListener;
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.onLongClickListener = onLongClickListener;
    }

    public void setOnStateChangedListener(OnStateChangedListener onStateChangedListener) {
        this.onStateChangedListener = onStateChangedListener;
    }

    public final void setOrientation(int orientation) {
        if (!VALID_ORIENTATIONS.contains(Integer.valueOf(orientation))) {
            throw new IllegalArgumentException("Invalid orientation: " + orientation);
        }
        this.orientation = orientation;
        reset(false);
        invalidate();
        requestLayout();
    }

    public final void setPanEnabled(boolean panEnabled) {
        PointF pointF;
        this.panEnabled = panEnabled;
        if (panEnabled || (pointF = this.vTranslate) == null) {
            return;
        }
        pointF.x = (getWidth() / 2) - (this.scale * (sWidth() / 2));
        this.vTranslate.y = (getHeight() / 2) - (this.scale * (sHeight() / 2));
        if (isReady()) {
            refreshRequiredTiles(true);
            invalidate();
        }
    }

    public final void setPanLimit(int panLimit) {
        if (!VALID_PAN_LIMITS.contains(Integer.valueOf(panLimit))) {
            throw new IllegalArgumentException("Invalid pan limit: " + panLimit);
        }
        this.panLimit = panLimit;
        if (isReady()) {
            fitToBounds(true);
            invalidate();
        }
    }

    public final void setQuickScaleEnabled(boolean quickScaleEnabled) {
        this.quickScaleEnabled = quickScaleEnabled;
    }

    public final void setRegionDecoderClass(@NonNull Class<? extends ImageRegionDecoder> regionDecoderClass) {
        if (regionDecoderClass == null) {
            throw new IllegalArgumentException("Decoder class cannot be set to null");
        }
        this.regionDecoderFactory = new CompatDecoderFactory(regionDecoderClass);
    }

    public final void setRegionDecoderFactory(@NonNull DecoderFactory<? extends ImageRegionDecoder> regionDecoderFactory) {
        if (regionDecoderFactory == null) {
            throw new IllegalArgumentException("Decoder factory cannot be set to null");
        }
        this.regionDecoderFactory = regionDecoderFactory;
    }

    public final void setZoomEnabled(boolean zoomEnabled) {
        this.zoomEnabled = zoomEnabled;
    }

    @Nullable
    public final PointF sourceToViewCoord(float sx2, float sy2) {
        return sourceToViewCoord(sx2, sy2, new PointF());
    }

    public void viewToFileRect(Rect vRect, Rect fRect) {
        if (this.vTranslate == null || !this.readySent) {
            return;
        }
        fRect.set((int) viewToSourceX(vRect.left), (int) viewToSourceY(vRect.top), (int) viewToSourceX(vRect.right), (int) viewToSourceY(vRect.bottom));
        fileSRect(fRect, fRect);
        fRect.set(Math.max(0, fRect.left), Math.max(0, fRect.top), Math.min(this.sWidth, fRect.right), Math.min(this.sHeight, fRect.bottom));
        Rect rect = this.sRegion;
        if (rect != null) {
            fRect.offset(rect.left, rect.top);
        }
    }

    @Nullable
    public final PointF viewToSourceCoord(float vx2, float vy2) {
        return viewToSourceCoord(vx2, vy2, new PointF());
    }

    public void visibleFileRect(Rect fRect) {
        if (this.vTranslate == null || !this.readySent) {
            return;
        }
        fRect.set(0, 0, getWidth(), getHeight());
        viewToFileRect(fRect, fRect);
    }

    private boolean checkImageLoaded() {
        boolean zIsBaseLayerReady = isBaseLayerReady();
        if (!this.imageLoadedSent && zIsBaseLayerReady) {
            preDraw();
            this.imageLoadedSent = true;
            onImageLoaded();
            OnImageEventListener onImageEventListener = this.onImageEventListener;
            if (onImageEventListener != null) {
                onImageEventListener.onImageLoaded();
            }
        }
        return zIsBaseLayerReady;
    }

    private boolean checkReady() {
        boolean z11;
        if (getWidth() > 0 && getHeight() > 0 && this.sWidth > 0 && this.sHeight > 0 && (this.bitmap != null || isBaseLayerReady())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!this.readySent && z11) {
            preDraw();
            this.readySent = true;
            onReady();
            OnImageEventListener onImageEventListener = this.onImageEventListener;
            if (onImageEventListener != null) {
                onImageEventListener.onReady();
            }
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AnyThread
    public void fileSRect(Rect sRect, Rect target) {
        if (getRequiredRotation() == 0) {
            target.set(sRect);
            return;
        }
        if (getRequiredRotation() == 90) {
            int i11 = sRect.top;
            int i12 = this.sHeight;
            target.set(i11, i12 - sRect.right, sRect.bottom, i12 - sRect.left);
        } else {
            if (getRequiredRotation() == 180) {
                int i13 = this.sWidth;
                int i14 = i13 - sRect.right;
                int i15 = this.sHeight;
                target.set(i14, i15 - sRect.bottom, i13 - sRect.left, i15 - sRect.top);
                return;
            }
            int i16 = this.sWidth;
            target.set(i16 - sRect.bottom, sRect.left, i16 - sRect.top, sRect.right);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public PointF limitedSCenter(float sCenterX, float sCenterY, float scale, @NonNull PointF sTarget) {
        PointF pointFVTranslateForSCenter = vTranslateForSCenter(sCenterX, sCenterY, scale);
        sTarget.set(((getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2)) - pointFVTranslateForSCenter.x) / scale, ((getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2)) - pointFVTranslateForSCenter.y) / scale);
        return sTarget;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float limitedScale(float targetScale) {
        return Math.min(this.maxScale, Math.max(minScale(), targetScale));
    }

    private float minScale() {
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int i11 = this.minimumScaleType;
        if (i11 != 2 && i11 != 4) {
            if (i11 == 3) {
                float f11 = this.minScale;
                if (f11 > 0.0f) {
                    return f11;
                }
            }
            return Math.min((getWidth() - paddingLeft) / sWidth(), (getHeight() - paddingBottom) / sHeight());
        }
        return Math.max((getWidth() - paddingLeft) / sWidth(), (getHeight() - paddingBottom) / sHeight());
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001f, code lost:
    
        if (r1 != 262) goto L133;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean onTouchEventInternal(@NonNull MotionEvent event) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int pointerCount = event.getPointerCount();
        int action = event.getAction();
        boolean z17 = false;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 5) {
                        if (action != 6) {
                            if (action != 261) {
                            }
                        }
                    }
                } else if (this.maxTouchCount > 0) {
                    if (pointerCount >= 2) {
                        float fDistance = distance(event.getX(0), event.getX(1), event.getY(0), event.getY(1));
                        float x11 = (event.getX(0) + event.getX(1)) / 2.0f;
                        float y11 = (event.getY(0) + event.getY(1)) / 2.0f;
                        if (this.zoomEnabled) {
                            PointF pointF = this.vCenterStart;
                            if (distance(pointF.x, x11, pointF.y, y11) > 5.0f || Math.abs(fDistance - this.vDistStart) > 5.0f || this.isPanning) {
                                this.isZooming = true;
                                this.isPanning = true;
                                double d11 = this.scale;
                                float fMin = Math.min(this.maxScale, (fDistance / this.vDistStart) * this.scaleStart);
                                this.scale = fMin;
                                if (fMin <= minScale()) {
                                    this.vDistStart = fDistance;
                                    this.scaleStart = minScale();
                                    this.vCenterStart.set(x11, y11);
                                    this.vTranslateStart.set(this.vTranslate);
                                } else if (this.panEnabled) {
                                    PointF pointF2 = this.vCenterStart;
                                    float f11 = pointF2.x;
                                    PointF pointF3 = this.vTranslateStart;
                                    float f12 = f11 - pointF3.x;
                                    float f13 = pointF2.y - pointF3.y;
                                    float f14 = this.scale;
                                    float f15 = this.scaleStart;
                                    float f16 = f12 * (f14 / f15);
                                    float f17 = f13 * (f14 / f15);
                                    PointF pointF4 = this.vTranslate;
                                    pointF4.x = x11 - f16;
                                    pointF4.y = y11 - f17;
                                    if ((sHeight() * d11 < getHeight() && this.scale * sHeight() >= getHeight()) || (d11 * sWidth() < getWidth() && this.scale * sWidth() >= getWidth())) {
                                        fitToBounds(true);
                                        this.vCenterStart.set(x11, y11);
                                        this.vTranslateStart.set(this.vTranslate);
                                        this.scaleStart = this.scale;
                                        this.vDistStart = fDistance;
                                    }
                                } else if (this.sRequestedCenter != null) {
                                    this.vTranslate.x = (getWidth() / 2) - (this.scale * this.sRequestedCenter.x);
                                    this.vTranslate.y = (getHeight() / 2) - (this.scale * this.sRequestedCenter.y);
                                } else {
                                    this.vTranslate.x = (getWidth() / 2) - (this.scale * (sWidth() / 2));
                                    this.vTranslate.y = (getHeight() / 2) - (this.scale * (sHeight() / 2));
                                }
                                fitToBounds(true);
                                refreshRequiredTiles(this.eagerLoadingEnabled);
                                this.handler.removeMessages(1);
                                invalidate();
                                return true;
                            }
                        }
                    } else {
                        if (this.isQuickScaling) {
                            float fAbs = (Math.abs(this.quickScaleVStart.y - event.getY()) * 2.0f) + this.quickScaleThreshold;
                            if (this.quickScaleLastDistance == -1.0f) {
                                this.quickScaleLastDistance = fAbs;
                            }
                            float y12 = event.getY();
                            PointF pointF5 = this.quickScaleVLastPoint;
                            if (y12 > pointF5.y) {
                                z17 = true;
                            }
                            pointF5.set(0.0f, event.getY());
                            float f18 = 1.0f;
                            float fAbs2 = Math.abs(1.0f - (fAbs / this.quickScaleLastDistance)) * 0.5f;
                            if (fAbs2 > 0.03f || this.quickScaleMoved) {
                                this.quickScaleMoved = true;
                                if (this.quickScaleLastDistance > 0.0f) {
                                    if (z17) {
                                        f18 = fAbs2 + 1.0f;
                                    } else {
                                        f18 = 1.0f - fAbs2;
                                    }
                                }
                                double d12 = this.scale;
                                float fMax = Math.max(minScale(), Math.min(this.maxScale, this.scale * f18));
                                this.scale = fMax;
                                if (this.panEnabled) {
                                    PointF pointF6 = this.vCenterStart;
                                    float f19 = pointF6.x;
                                    PointF pointF7 = this.vTranslateStart;
                                    float f21 = f19 - pointF7.x;
                                    float f22 = pointF6.y;
                                    float f23 = f22 - pointF7.y;
                                    float f24 = this.scaleStart;
                                    float f25 = f21 * (fMax / f24);
                                    float f26 = f23 * (fMax / f24);
                                    PointF pointF8 = this.vTranslate;
                                    pointF8.x = f19 - f25;
                                    pointF8.y = f22 - f26;
                                    if ((sHeight() * d12 < getHeight() && this.scale * sHeight() >= getHeight()) || (d12 * sWidth() < getWidth() && this.scale * sWidth() >= getWidth())) {
                                        fitToBounds(true);
                                        this.vCenterStart.set(sourceToViewCoord(this.quickScaleSCenter));
                                        this.vTranslateStart.set(this.vTranslate);
                                        this.scaleStart = this.scale;
                                        fAbs = 0.0f;
                                    }
                                } else if (this.sRequestedCenter != null) {
                                    this.vTranslate.x = (getWidth() / 2) - (this.scale * this.sRequestedCenter.x);
                                    this.vTranslate.y = (getHeight() / 2) - (this.scale * this.sRequestedCenter.y);
                                } else {
                                    this.vTranslate.x = (getWidth() / 2) - (this.scale * (sWidth() / 2));
                                    this.vTranslate.y = (getHeight() / 2) - (this.scale * (sHeight() / 2));
                                }
                            }
                            this.quickScaleLastDistance = fAbs;
                            fitToBounds(true);
                            refreshRequiredTiles(this.eagerLoadingEnabled);
                        } else if (!this.isZooming) {
                            float fAbs3 = Math.abs(event.getX() - this.vCenterStart.x);
                            float fAbs4 = Math.abs(event.getY() - this.vCenterStart.y);
                            float f27 = this.density * 5.0f;
                            if (fAbs3 > f27 || fAbs4 > f27 || this.isPanning) {
                                this.vTranslate.x = this.vTranslateStart.x + (event.getX() - this.vCenterStart.x);
                                this.vTranslate.y = this.vTranslateStart.y + (event.getY() - this.vCenterStart.y);
                                PointF pointF9 = this.vTranslate;
                                float f28 = pointF9.x;
                                float f29 = pointF9.y;
                                fitToBounds(true);
                                PointF pointF10 = this.vTranslate;
                                if (f28 != pointF10.x) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                float f31 = pointF10.y;
                                if (f29 != f31) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (z12 && fAbs3 > fAbs4 && !this.isPanning) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z13 && fAbs4 > fAbs3 && !this.isPanning) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (f29 == f31 && fAbs4 > 3.0f * f27) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (!z14 && !z15 && (!z12 || !z13 || z16 || this.isPanning)) {
                                    this.isPanning = true;
                                } else if (fAbs3 > f27 || fAbs4 > f27) {
                                    this.maxTouchCount = 0;
                                    this.handler.removeMessages(1);
                                    requestDisallowInterceptTouchEvent(false);
                                }
                                if (!this.panEnabled) {
                                    PointF pointF11 = this.vTranslate;
                                    PointF pointF12 = this.vTranslateStart;
                                    pointF11.x = pointF12.x;
                                    pointF11.y = pointF12.y;
                                    requestDisallowInterceptTouchEvent(false);
                                }
                                refreshRequiredTiles(this.eagerLoadingEnabled);
                            }
                        }
                        this.handler.removeMessages(1);
                        invalidate();
                        return true;
                    }
                }
                return false;
            }
            this.handler.removeMessages(1);
            if (this.isQuickScaling) {
                this.isQuickScaling = false;
                if (!this.quickScaleMoved) {
                    doubleTapZoom(this.quickScaleSCenter, this.vCenterStart);
                }
            }
            if (this.maxTouchCount > 0 && ((z11 = this.isZooming) || this.isPanning)) {
                if (z11 && pointerCount == 2) {
                    this.isPanning = true;
                    PointF pointF13 = this.vTranslateStart;
                    PointF pointF14 = this.vTranslate;
                    pointF13.set(pointF14.x, pointF14.y);
                    if (event.getActionIndex() == 1) {
                        this.vCenterStart.set(event.getX(0), event.getY(0));
                    } else {
                        this.vCenterStart.set(event.getX(1), event.getY(1));
                    }
                }
                if (pointerCount < 3) {
                    this.isZooming = false;
                }
                if (pointerCount < 2) {
                    this.isPanning = false;
                    this.maxTouchCount = 0;
                }
                refreshRequiredTiles(true);
                return true;
            }
            if (pointerCount == 1) {
                this.isZooming = false;
                this.isPanning = false;
                this.maxTouchCount = 0;
            }
            return true;
        }
        this.anim = null;
        requestDisallowInterceptTouchEvent(true);
        this.maxTouchCount = Math.max(this.maxTouchCount, pointerCount);
        if (pointerCount >= 2) {
            if (this.zoomEnabled) {
                float fDistance2 = distance(event.getX(0), event.getX(1), event.getY(0), event.getY(1));
                this.scaleStart = this.scale;
                this.vDistStart = fDistance2;
                PointF pointF15 = this.vTranslateStart;
                PointF pointF16 = this.vTranslate;
                pointF15.set(pointF16.x, pointF16.y);
                this.vCenterStart.set((event.getX(0) + event.getX(1)) / 2.0f, (event.getY(0) + event.getY(1)) / 2.0f);
            } else {
                this.maxTouchCount = 0;
            }
            this.handler.removeMessages(1);
        } else if (!this.isQuickScaling) {
            PointF pointF17 = this.vTranslateStart;
            PointF pointF18 = this.vTranslate;
            pointF17.set(pointF18.x, pointF18.y);
            this.vCenterStart.set(event.getX(), event.getY());
            this.handler.sendEmptyMessageDelayed(1, 600L);
        }
        return true;
    }

    private void preDraw() {
        Float f11;
        if (getWidth() != 0 && getHeight() != 0 && this.sWidth > 0 && this.sHeight > 0) {
            if (this.sPendingCenter != null && (f11 = this.pendingScale) != null) {
                this.scale = f11.floatValue();
                if (this.vTranslate == null) {
                    this.vTranslate = new PointF();
                }
                this.vTranslate.x = (getWidth() / 2) - (this.scale * this.sPendingCenter.x);
                this.vTranslate.y = (getHeight() / 2) - (this.scale * this.sPendingCenter.y);
                this.sPendingCenter = null;
                this.pendingScale = null;
                fitToBounds(true);
                refreshRequiredTiles(true);
            }
            fitToBounds(false);
        }
    }

    private void requestDisallowInterceptTouchEvent(boolean disallowIntercept) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(disallowIntercept);
        }
    }

    private int sHeight() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation != 90 && requiredRotation != 270) {
            return this.sHeight;
        }
        return this.sWidth;
    }

    private int sWidth() {
        int requiredRotation = getRequiredRotation();
        if (requiredRotation != 90 && requiredRotation != 270) {
            return this.sWidth;
        }
        return this.sHeight;
    }

    @NonNull
    private PointF vTranslateForSCenter(float sCenterX, float sCenterY, float scale) {
        int paddingLeft = getPaddingLeft() + (((getWidth() - getPaddingRight()) - getPaddingLeft()) / 2);
        int paddingTop = getPaddingTop() + (((getHeight() - getPaddingBottom()) - getPaddingTop()) / 2);
        if (this.satTemp == null) {
            this.satTemp = new ScaleAndTranslate(0.0f, new PointF(0.0f, 0.0f));
        }
        this.satTemp.scale = scale;
        this.satTemp.vTranslate.set(paddingLeft - (sCenterX * scale), paddingTop - (sCenterY * scale));
        fitToBounds(true, this.satTemp);
        return this.satTemp.vTranslate;
    }

    @Nullable
    public AnimationBuilder animateCenter(PointF sCenter) {
        if (!isReady()) {
            return null;
        }
        return new AnimationBuilder(sCenter);
    }

    @Nullable
    public AnimationBuilder animateScale(float scale) {
        if (!isReady()) {
            return null;
        }
        return new AnimationBuilder(scale);
    }

    @Nullable
    public AnimationBuilder animateScaleAndCenter(float scale, PointF sCenter) {
        if (!isReady()) {
            return null;
        }
        return new AnimationBuilder(scale, sCenter);
    }

    public final int getAppliedOrientation() {
        return getRequiredRotation();
    }

    @Nullable
    public final PointF getCenter() {
        return viewToSourceCoord(getWidth() / 2, getHeight() / 2);
    }

    public final float getMinScale() {
        return minScale();
    }

    public final void getPanRemaining(RectF vTarget) {
        if (!isReady()) {
            return;
        }
        float fSWidth = this.scale * sWidth();
        float fSHeight = this.scale * sHeight();
        int i11 = this.panLimit;
        if (i11 == 3) {
            vTarget.top = Math.max(0.0f, -(this.vTranslate.y - (getHeight() / 2)));
            vTarget.left = Math.max(0.0f, -(this.vTranslate.x - (getWidth() / 2)));
            vTarget.bottom = Math.max(0.0f, this.vTranslate.y - ((getHeight() / 2) - fSHeight));
            vTarget.right = Math.max(0.0f, this.vTranslate.x - ((getWidth() / 2) - fSWidth));
            return;
        }
        if (i11 == 2) {
            vTarget.top = Math.max(0.0f, -(this.vTranslate.y - getHeight()));
            vTarget.left = Math.max(0.0f, -(this.vTranslate.x - getWidth()));
            vTarget.bottom = Math.max(0.0f, this.vTranslate.y + fSHeight);
            vTarget.right = Math.max(0.0f, this.vTranslate.x + fSWidth);
            return;
        }
        vTarget.top = Math.max(0.0f, -this.vTranslate.y);
        vTarget.left = Math.max(0.0f, -this.vTranslate.x);
        vTarget.bottom = Math.max(0.0f, (fSHeight + this.vTranslate.y) - getHeight());
        vTarget.right = Math.max(0.0f, (fSWidth + this.vTranslate.x) - getWidth());
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        boolean z11;
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        int size = View.MeasureSpec.getSize(widthMeasureSpec);
        int size2 = View.MeasureSpec.getSize(heightMeasureSpec);
        boolean z12 = false;
        if (mode != 1073741824) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (mode2 != 1073741824) {
            z12 = true;
        }
        if (this.sWidth > 0 && this.sHeight > 0) {
            if (z11 && z12) {
                size = sWidth();
                size2 = sHeight();
            } else if (z12) {
                size2 = (int) ((sHeight() / sWidth()) * size);
            } else if (z11) {
                size = (int) ((sWidth() / sHeight()) * size2);
            }
        }
        setMeasuredDimension(Math.max(size, getSuggestedMinimumWidth()), Math.max(size2, getSuggestedMinimumHeight()));
    }

    @Override // android.view.View
    public void onSizeChanged(int w11, int h11, int oldw, int oldh) {
        debug("onSizeChanged %dx%d -> %dx%d", Integer.valueOf(oldw), Integer.valueOf(oldh), Integer.valueOf(w11), Integer.valueOf(h11));
        PointF center = getCenter();
        if (this.readySent && center != null) {
            this.anim = null;
            this.pendingScale = Float.valueOf(this.scale);
            this.sPendingCenter = center;
        }
    }

    public final void setDoubleTapZoomDpi(int dpi) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setDoubleTapZoomScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / dpi);
    }

    public final void setImage(@NonNull ImageSource imageSource, ImageSource previewSource) {
        setImage(imageSource, previewSource, null);
    }

    public void setMaxTileSize(int maxPixelsX, int maxPixelsY) {
        this.maxTileWidth = maxPixelsX;
        this.maxTileHeight = maxPixelsY;
    }

    public final void setMaximumDpi(int dpi) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMinScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / dpi);
    }

    public final void setMinimumDpi(int dpi) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        setMaxScale(((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f) / dpi);
    }

    public void setMinimumTileDpi(int minimumTileDpi) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.minimumTileDpi = (int) Math.min((displayMetrics.xdpi + displayMetrics.ydpi) / 2.0f, minimumTileDpi);
        if (isReady()) {
            reset(false);
            invalidate();
        }
    }

    public final void setTileBackgroundColor(int tileBgColor) {
        if (Color.alpha(tileBgColor) == 0) {
            this.tileBgPaint = null;
        } else {
            Paint paint = new Paint();
            this.tileBgPaint = paint;
            paint.setStyle(Paint.Style.FILL);
            this.tileBgPaint.setColor(tileBgColor);
        }
        invalidate();
    }

    @Nullable
    public final PointF sourceToViewCoord(PointF sxy, @NonNull PointF vTarget) {
        return sourceToViewCoord(sxy.x, sxy.y, vTarget);
    }

    @Nullable
    public final PointF viewToSourceCoord(PointF vxy, @NonNull PointF sTarget) {
        return viewToSourceCoord(vxy.x, vxy.y, sTarget);
    }

    public final void setImage(@NonNull ImageSource imageSource, ImageSource previewSource, ImageViewState state) {
        if (imageSource != null) {
            reset(true);
            if (state != null) {
                restoreState(state);
            }
            if (previewSource != null) {
                if (imageSource.getBitmap() == null) {
                    if (imageSource.getSWidth() > 0 && imageSource.getSHeight() > 0) {
                        this.sWidth = imageSource.getSWidth();
                        this.sHeight = imageSource.getSHeight();
                        this.pRegion = previewSource.getSRegion();
                        if (previewSource.getBitmap() != null) {
                            this.bitmapIsCached = previewSource.isCached();
                            onPreviewLoaded(previewSource.getBitmap());
                        } else {
                            Uri uri = previewSource.getUri();
                            if (uri == null && previewSource.getResource() != null) {
                                uri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + previewSource.getResource());
                            }
                            execute(new BitmapLoadTask(this, getContext(), this.bitmapDecoderFactory, uri, true));
                        }
                    } else {
                        throw new IllegalArgumentException("Preview image cannot be used unless dimensions are provided for the main image");
                    }
                } else {
                    throw new IllegalArgumentException("Preview image cannot be used when a bitmap is provided for the main image");
                }
            }
            if (imageSource.getBitmap() != null && imageSource.getSRegion() != null) {
                onImageLoaded(Bitmap.createBitmap(imageSource.getBitmap(), imageSource.getSRegion().left, imageSource.getSRegion().top, imageSource.getSRegion().width(), imageSource.getSRegion().height()), 0, false);
                return;
            }
            if (imageSource.getBitmap() != null) {
                onImageLoaded(imageSource.getBitmap(), 0, imageSource.isCached());
                return;
            }
            this.sRegion = imageSource.getSRegion();
            Uri uri2 = imageSource.getUri();
            this.uri = uri2;
            if (uri2 == null && imageSource.getResource() != null) {
                this.uri = Uri.parse("android.resource://" + getContext().getPackageName() + "/" + imageSource.getResource());
            }
            if (!imageSource.getTile() && this.sRegion == null) {
                execute(new BitmapLoadTask(this, getContext(), this.bitmapDecoderFactory, this.uri, false));
                return;
            } else {
                execute(new TilesInitTask(this, getContext(), this.regionDecoderFactory, this.uri));
                return;
            }
        }
        throw new NullPointerException("imageSource must not be null");
    }

    @Nullable
    public final PointF sourceToViewCoord(float sx2, float sy2, @NonNull PointF vTarget) {
        if (this.vTranslate == null) {
            return null;
        }
        vTarget.set(sourceToViewX(sx2), sourceToViewY(sy2));
        return vTarget;
    }

    @Nullable
    public final PointF viewToSourceCoord(float vx2, float vy2, @NonNull PointF sTarget) {
        if (this.vTranslate == null) {
            return null;
        }
        sTarget.set(viewToSourceX(vx2), viewToSourceY(vy2));
        return sTarget;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultOnImageEventListener implements OnImageEventListener {
        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onImageLoadError(Exception e11) {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onPreviewLoadError(Exception e11) {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onTileLoadError(Exception e11) {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onImageLoaded() {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onPreviewReleased() {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnImageEventListener
        public void onReady() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultOnAnimationEventListener implements OnAnimationEventListener {
        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnAnimationEventListener
        public void onComplete() {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnAnimationEventListener
        public void onInterruptedByNewAnim() {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnAnimationEventListener
        public void onInterruptedByUser() {
        }
    }

    public void onReady() {
    }

    private void fitToBounds(boolean center) {
        boolean z11;
        float f11 = 0.0f;
        if (this.vTranslate == null) {
            this.vTranslate = new PointF(0.0f, 0.0f);
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.satTemp == null) {
            this.satTemp = new ScaleAndTranslate(f11, new PointF(0.0f, 0.0f));
        }
        this.satTemp.scale = this.scale;
        this.satTemp.vTranslate.set(this.vTranslate);
        fitToBounds(center, this.satTemp);
        this.scale = this.satTemp.scale;
        this.vTranslate.set(this.satTemp.vTranslate);
        if (!z11 || this.minimumScaleType == 4) {
            return;
        }
        this.vTranslate.set(vTranslateForSCenter(sWidth() / 2, sHeight() / 2, this.scale));
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class DefaultOnStateChangedListener implements OnStateChangedListener {
        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnStateChangedListener
        public void onCenterChanged(PointF newCenter, int origin) {
        }

        @Override // com.davemorrissey.labs.subscaleview.BookSubsamplingScaleImageView.OnStateChangedListener
        public void onScaleChanged(float newScale, int origin) {
        }
    }

    public BookSubsamplingScaleImageView(Context context) {
        this(context, null);
    }
}
