package jp.wasabeef.blurry;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Blurry {
    private static final String TAG = "Blurry";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class BitmapComposer {
        private final boolean async;
        private final Bitmap bitmap;
        private final Context context;
        private final BlurFactor factor;

        public void into(final ImageView imageView) {
            this.factor.width = this.bitmap.getWidth();
            this.factor.height = this.bitmap.getHeight();
            if (this.async) {
                new BlurTask(imageView.getContext(), this.bitmap, this.factor).execute().observe((LifecycleOwner) imageView.getContext(), new Observer<Bitmap>() { // from class: jp.wasabeef.blurry.Blurry.BitmapComposer.1
                    @Override // androidx.lifecycle.Observer
                    public void onChanged(@Nullable Bitmap bitmap) {
                        imageView.setImageDrawable(new BitmapDrawable(BitmapComposer.this.context.getResources(), bitmap));
                    }
                });
            } else {
                imageView.setImageDrawable(new BitmapDrawable(this.context.getResources(), Blur.m139779of(imageView.getContext(), this.bitmap, this.factor)));
            }
        }

        public BitmapComposer(Context context, Bitmap bitmap, BlurFactor blurFactor, boolean z11) {
            this.context = context;
            this.bitmap = bitmap;
            this.factor = blurFactor;
            this.async = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Composer {
        private boolean animate;
        private boolean async;
        private final View blurredView;
        private final Context context;
        private int duration = 300;
        private final BlurFactor factor;

        public Composer animate() {
            this.animate = true;
            return this;
        }

        public Composer async() {
            this.async = true;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addView(ViewGroup viewGroup, Drawable drawable) {
            this.blurredView.setBackground(drawable);
            viewGroup.addView(this.blurredView);
            if (this.animate) {
                Helper.animate(this.blurredView, this.duration);
            }
        }

        public Composer animate(int i11) {
            this.animate = true;
            this.duration = i11;
            return this;
        }

        public ImageComposer capture(View view) {
            return new ImageComposer(this.context, view, this.factor, this.async);
        }

        public Composer color(int i11) {
            this.factor.color = i11;
            return this;
        }

        public BitmapComposer from(Bitmap bitmap) {
            return new BitmapComposer(this.context, bitmap, this.factor, this.async);
        }

        public void onto(final ViewGroup viewGroup) {
            this.factor.width = viewGroup.getMeasuredWidth();
            this.factor.height = viewGroup.getMeasuredHeight();
            if (this.async) {
                new BlurTask(viewGroup, this.factor).execute().observe((LifecycleOwner) viewGroup.getContext(), new Observer<Bitmap>() { // from class: jp.wasabeef.blurry.Blurry.Composer.1
                    @Override // androidx.lifecycle.Observer
                    public void onChanged(@Nullable Bitmap bitmap) {
                        Composer.this.addView(viewGroup, new BitmapDrawable(viewGroup.getResources(), Blur.m139779of(Composer.this.context, bitmap, Composer.this.factor)));
                    }
                });
            } else {
                addView(viewGroup, new BitmapDrawable(this.context.getResources(), Blur.m139780of(viewGroup, this.factor)));
            }
        }

        public Composer radius(int i11) {
            this.factor.radius = i11;
            return this;
        }

        public Composer sampling(int i11) {
            this.factor.sampling = i11;
            return this;
        }

        public Composer(Context context) {
            this.context = context;
            View view = new View(context);
            this.blurredView = view;
            view.setTag(Blurry.TAG);
            this.factor = new BlurFactor();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ImageComposer {
        private final boolean async;
        private final View capture;
        private final Context context;
        private final BlurFactor factor;

        public Bitmap get() {
            if (this.async) {
                throw new IllegalArgumentException("Use getAsync() instead of async().");
            }
            this.factor.width = this.capture.getMeasuredWidth();
            this.factor.height = this.capture.getMeasuredHeight();
            return Blur.m139780of(this.capture, this.factor);
        }

        public LiveData<Bitmap> getAsync() {
            this.factor.width = this.capture.getMeasuredWidth();
            this.factor.height = this.capture.getMeasuredHeight();
            return new BlurTask(this.capture, this.factor).execute();
        }

        public void into(final ImageView imageView) {
            this.factor.width = this.capture.getMeasuredWidth();
            this.factor.height = this.capture.getMeasuredHeight();
            if (this.async) {
                new BlurTask(this.capture, this.factor).execute().observe((LifecycleOwner) imageView.getContext(), new Observer<Bitmap>() { // from class: jp.wasabeef.blurry.Blurry.ImageComposer.1
                    @Override // androidx.lifecycle.Observer
                    public void onChanged(@Nullable Bitmap bitmap) {
                        imageView.setImageDrawable(new BitmapDrawable(ImageComposer.this.context.getResources(), bitmap));
                    }
                });
            } else {
                imageView.setImageDrawable(new BitmapDrawable(this.context.getResources(), Blur.m139780of(this.capture, this.factor)));
            }
        }

        public ImageComposer(Context context, View view, BlurFactor blurFactor, boolean z11) {
            this.context = context;
            this.capture = view;
            this.factor = blurFactor;
            this.async = z11;
        }
    }

    public static void delete(ViewGroup viewGroup) {
        View viewFindViewWithTag = viewGroup.findViewWithTag(TAG);
        if (viewFindViewWithTag != null) {
            viewGroup.removeView(viewFindViewWithTag);
        }
    }

    public static Composer with(Context context) {
        return new Composer(context);
    }
}
