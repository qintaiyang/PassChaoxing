package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.RequiresApi;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import p054c0.C3043d;
import p641i0.C33735f;
import p641i0.C33739j;
import p669j0.C34999b;
import p669j0.C35007j;
import p669j0.InterfaceC35009l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: o */
    public static final String f6904o = "LottieAnimationView";

    /* renamed from: p */
    public static final InterfaceC3692p0<Throwable> f6905p = new InterfaceC3692p0() { // from class: com.airbnb.lottie.i
        @Override // com.airbnb.lottie.InterfaceC3692p0
        public final void onResult(Object obj) {
            LottieAnimationView.m9199b((Throwable) obj);
        }
    };

    /* renamed from: a */
    public final InterfaceC3692p0<C3677k> f6906a;

    /* renamed from: b */
    public final InterfaceC3692p0<Throwable> f6907b;

    /* renamed from: c */
    @Nullable
    public InterfaceC3692p0<Throwable> f6908c;

    /* renamed from: d */
    @DrawableRes
    public int f6909d;

    /* renamed from: e */
    public final LottieDrawable f6910e;

    /* renamed from: f */
    public String f6911f;

    /* renamed from: g */
    @RawRes
    public int f6912g;

    /* renamed from: h */
    public boolean f6913h;

    /* renamed from: i */
    public boolean f6914i;

    /* renamed from: j */
    public boolean f6915j;

    /* renamed from: k */
    public final Set<UserActionTaken> f6916k;

    /* renamed from: l */
    public final Set<InterfaceC3706r0> f6917l;

    /* renamed from: m */
    @Nullable
    public C3714v0<C3677k> f6918m;

    /* renamed from: n */
    @Nullable
    public C3677k f6919n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C3648a();
        String animationName;
        int animationResId;
        String imageAssetsFolder;
        boolean isAnimating;
        float progress;
        int repeatCount;
        int repeatMode;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C3648a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C3649a c3649a) {
            this(parcel);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        private SavedState(Parcel parcel) {
            super(parcel);
            this.animationName = parcel.readString();
            this.progress = parcel.readFloat();
            this.isAnimating = parcel.readInt() == 1;
            this.imageAssetsFolder = parcel.readString();
            this.repeatMode = parcel.readInt();
            this.repeatCount = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.animationName);
            parcel.writeFloat(this.progress);
            parcel.writeInt(this.isAnimating ? 1 : 0);
            parcel.writeString(this.imageAssetsFolder);
            parcel.writeInt(this.repeatMode);
            parcel.writeInt(this.repeatCount);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum UserActionTaken {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public class C3649a implements InterfaceC3692p0<Throwable> {
        public C3649a() {
        }

        @Override // com.airbnb.lottie.InterfaceC3692p0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th2) {
            if (LottieAnimationView.this.f6909d != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f6909d);
            }
            (LottieAnimationView.this.f6908c == null ? LottieAnimationView.f6905p : LottieAnimationView.this.f6908c).onResult(th2);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public class C3650b<T> extends C35007j<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35009l f6921d;

        public C3650b(InterfaceC35009l interfaceC35009l) {
            this.f6921d = interfaceC35009l;
        }

        @Override // p669j0.C35007j
        /* renamed from: a */
        public T mo47a(C34999b<T> c34999b) {
            return (T) this.f6921d.m139023a(c34999b);
        }
    }

    public LottieAnimationView(Context context) {
        super(context);
        this.f6906a = new InterfaceC3692p0() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.InterfaceC3692p0
            public final void onResult(Object obj) {
                this.f6999a.setComposition((C3677k) obj);
            }
        };
        this.f6907b = new C3649a();
        this.f6909d = 0;
        this.f6910e = new LottieDrawable();
        this.f6913h = false;
        this.f6914i = false;
        this.f6915j = true;
        this.f6916k = new HashSet();
        this.f6917l = new HashSet();
        m9240x(null, C3655R.attr.lottieAnimationViewStyle);
    }

    @MainThread
    /* renamed from: B */
    public void m9205B() {
        this.f6914i = false;
        this.f6910e.m9336p0();
    }

    /* renamed from: q */
    public final void m9233q() {
        this.f6919n = null;
        this.f6910e.m9354z();
    }

    public void setAnimation(@RawRes int i11) {
        this.f6912g = i11;
        this.f6911f = null;
        setCompositionTask(m9237u(i11));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m9218O(str, null);
    }

    public void setMaxFrame(int i11) {
        this.f6910e.m9284K0(i11);
    }

    public void setMinFrame(int i11) {
        this.f6910e.m9298R0(i11);
    }

    /* renamed from: a */
    public static /* synthetic */ C3710t0 m9198a(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f6915j ? C3717x.m9620q(lottieAnimationView.getContext(), str) : C3717x.m9621r(lottieAnimationView.getContext(), str, null);
    }

    /* renamed from: c */
    public static /* synthetic */ C3710t0 m9200c(LottieAnimationView lottieAnimationView, int i11) {
        return lottieAnimationView.f6915j ? C3717x.m9591E(lottieAnimationView.getContext(), i11) : C3717x.m9592F(lottieAnimationView.getContext(), i11, null);
    }

    private void setCompositionTask(C3714v0<C3677k> c3714v0) {
        this.f6916k.add(UserActionTaken.SET_ANIMATION);
        m9233q();
        m9232p();
        this.f6918m = c3714v0.m9579d(this.f6906a).m9578c(this.f6907b);
    }

    @Deprecated
    /* renamed from: A */
    public void m9204A(boolean z11) {
        this.f6910e.m9312Y0(z11 ? -1 : 0);
    }

    @MainThread
    /* renamed from: C */
    public void m9206C() {
        this.f6916k.add(UserActionTaken.PLAY_OPTION);
        this.f6910e.m9337q0();
    }

    /* renamed from: D */
    public void m9207D() {
        this.f6910e.m9339r0();
    }

    /* renamed from: E */
    public void m9208E() {
        this.f6917l.clear();
    }

    /* renamed from: F */
    public void m9209F() {
        this.f6910e.m9341s0();
    }

    /* renamed from: G */
    public void m9210G(Animator.AnimatorListener animatorListener) {
        this.f6910e.m9343t0(animatorListener);
    }

    @RequiresApi(api = 19)
    /* renamed from: H */
    public void m9211H(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f6910e.m9345u0(animatorPauseListener);
    }

    /* renamed from: I */
    public boolean m9212I(@NonNull InterfaceC3706r0 interfaceC3706r0) {
        return this.f6917l.remove(interfaceC3706r0);
    }

    /* renamed from: J */
    public void m9213J(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f6910e.m9347v0(animatorUpdateListener);
    }

    /* renamed from: K */
    public List<C3043d> m9214K(C3043d c3043d) {
        return this.f6910e.m9351x0(c3043d);
    }

    @MainThread
    /* renamed from: L */
    public void m9215L() {
        this.f6916k.add(UserActionTaken.PLAY_OPTION);
        this.f6910e.m9353y0();
    }

    /* renamed from: M */
    public void m9216M() {
        this.f6910e.m9355z0();
    }

    /* renamed from: O */
    public void m9218O(String str, @Nullable String str2) {
        m9217N(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* renamed from: R */
    public void m9221R(int i11, int i12) {
        this.f6910e.m9290N0(i11, i12);
    }

    /* renamed from: S */
    public void m9222S(String str, String str2, boolean z11) {
        this.f6910e.m9294P0(str, str2, z11);
    }

    /* renamed from: T */
    public void m9223T(@FloatRange(from = 0.0d, m969to = 1.0d) float f11, @FloatRange(from = 0.0d, m969to = 1.0d) float f12) {
        this.f6910e.m9296Q0(f11, f12);
    }

    @Nullable
    /* renamed from: U */
    public Bitmap m9224U(String str, @Nullable Bitmap bitmap) {
        return this.f6910e.m9324e1(str, bitmap);
    }

    public boolean getClipToCompositionBounds() {
        return this.f6910e.m9287M();
    }

    @Nullable
    public C3677k getComposition() {
        return this.f6919n;
    }

    public long getDuration() {
        C3677k c3677k = this.f6919n;
        if (c3677k != null) {
            return (long) c3677k.m9371d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f6910e.m9295Q();
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.f6910e.m9301T();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f6910e.m9305V();
    }

    public float getMaxFrame() {
        return this.f6910e.m9307W();
    }

    public float getMinFrame() {
        return this.f6910e.m9309X();
    }

    @Nullable
    public C3718x0 getPerformanceTracker() {
        return this.f6910e.m9311Y();
    }

    @FloatRange(from = 0.0d, m969to = 1.0d)
    public float getProgress() {
        return this.f6910e.m9313Z();
    }

    public RenderMode getRenderMode() {
        return this.f6910e.m9315a0();
    }

    public int getRepeatCount() {
        return this.f6910e.m9317b0();
    }

    public int getRepeatMode() {
        return this.f6910e.m9319c0();
    }

    public float getSpeed() {
        return this.f6910e.m9321d0();
    }

    /* renamed from: i */
    public void m9225i(Animator.AnimatorListener animatorListener) {
        this.f6910e.m9338r(animatorListener);
    }

    @RequiresApi(api = 19)
    /* renamed from: j */
    public void m9226j(Animator.AnimatorPauseListener animatorPauseListener) {
        this.f6910e.m9340s(animatorPauseListener);
    }

    /* renamed from: k */
    public void m9227k(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f6910e.m9342t(animatorUpdateListener);
    }

    /* renamed from: l */
    public boolean m9228l(@NonNull InterfaceC3706r0 interfaceC3706r0) {
        C3677k c3677k = this.f6919n;
        if (c3677k != null) {
            interfaceC3706r0.m9573a(c3677k);
        }
        return this.f6917l.add(interfaceC3706r0);
    }

    /* renamed from: m */
    public <T> void m9229m(C3043d c3043d, T t11, C35007j<T> c35007j) {
        this.f6910e.m9344u(c3043d, t11, c35007j);
    }

    /* renamed from: n */
    public <T> void m9230n(C3043d c3043d, T t11, InterfaceC35009l<T> interfaceC35009l) {
        this.f6910e.m9344u(c3043d, t11, new C3650b(interfaceC35009l));
    }

    @MainThread
    /* renamed from: o */
    public void m9231o() {
        this.f6916k.add(UserActionTaken.PLAY_OPTION);
        this.f6910e.m9352y();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i11;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f6911f = savedState.animationName;
        Set<UserActionTaken> set = this.f6916k;
        UserActionTaken userActionTaken = UserActionTaken.SET_ANIMATION;
        if (!set.contains(userActionTaken) && !TextUtils.isEmpty(this.f6911f)) {
            setAnimation(this.f6911f);
        }
        this.f6912g = savedState.animationResId;
        if (!this.f6916k.contains(userActionTaken) && (i11 = this.f6912g) != 0) {
            setAnimation(i11);
        }
        if (!this.f6916k.contains(UserActionTaken.SET_PROGRESS)) {
            setProgress(savedState.progress);
        }
        if (!this.f6916k.contains(UserActionTaken.PLAY_OPTION) && savedState.isAnimating) {
            m9206C();
        }
        if (!this.f6916k.contains(UserActionTaken.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.imageAssetsFolder);
        }
        if (!this.f6916k.contains(UserActionTaken.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.repeatMode);
        }
        if (this.f6916k.contains(UserActionTaken.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.repeatCount);
    }

    /* renamed from: p */
    public final void m9232p() {
        C3714v0<C3677k> c3714v0 = this.f6918m;
        if (c3714v0 != null) {
            c3714v0.m9584i(this.f6906a);
            this.f6918m.m9583h(this.f6907b);
        }
    }

    @Deprecated
    /* renamed from: r */
    public void m9234r() {
        this.f6910e.m9269D();
    }

    /* renamed from: s */
    public void m9235s(boolean z11) {
        this.f6910e.m9275G(z11);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f6915j ? C3717x.m9593G(getContext(), str) : C3717x.m9594H(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z11) {
        this.f6910e.m9266B0(z11);
    }

    public void setCacheComposition(boolean z11) {
        this.f6915j = z11;
    }

    public void setClipToCompositionBounds(boolean z11) {
        this.f6910e.m9268C0(z11);
    }

    public void setComposition(@NonNull C3677k c3677k) {
        if (C3665e.f6983a) {
            Log.v(f6904o, "Set Composition \n" + c3677k);
        }
        this.f6910e.setCallback(this);
        this.f6919n = c3677k;
        this.f6913h = true;
        boolean zM9270D0 = this.f6910e.m9270D0(c3677k);
        this.f6913h = false;
        if (getDrawable() != this.f6910e || zM9270D0) {
            if (!zM9270D0) {
                m9220Q();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<InterfaceC3706r0> it = this.f6917l.iterator();
            while (it.hasNext()) {
                it.next().m9573a(c3677k);
            }
        }
    }

    public void setFailureListener(@Nullable InterfaceC3692p0<Throwable> interfaceC3692p0) {
        this.f6908c = interfaceC3692p0;
    }

    public void setFallbackResource(@DrawableRes int i11) {
        this.f6909d = i11;
    }

    public void setFontAssetDelegate(C3661c c3661c) {
        this.f6910e.m9272E0(c3661c);
    }

    public void setFrame(int i11) {
        this.f6910e.m9274F0(i11);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z11) {
        this.f6910e.m9276G0(z11);
    }

    public void setImageAssetDelegate(InterfaceC3663d interfaceC3663d) {
        this.f6910e.m9278H0(interfaceC3663d);
    }

    public void setImageAssetsFolder(String str) {
        this.f6910e.m9280I0(str);
    }

    public void setMaintainOriginalImageBounds(boolean z11) {
        this.f6910e.m9282J0(z11);
    }

    public void setMaxFrame(String str) {
        this.f6910e.m9286L0(str);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        this.f6910e.m9288M0(f11);
    }

    public void setMinAndMaxFrame(String str) {
        this.f6910e.m9292O0(str);
    }

    public void setMinFrame(String str) {
        this.f6910e.m9300S0(str);
    }

    public void setMinProgress(float f11) {
        this.f6910e.m9302T0(f11);
    }

    public void setOutlineMasksAndMattes(boolean z11) {
        this.f6910e.m9304U0(z11);
    }

    public void setPerformanceTrackingEnabled(boolean z11) {
        this.f6910e.m9306V0(z11);
    }

    public void setProgress(@FloatRange(from = 0.0d, m969to = 1.0d) float f11) {
        this.f6916k.add(UserActionTaken.SET_PROGRESS);
        this.f6910e.m9308W0(f11);
    }

    public void setRenderMode(RenderMode renderMode) {
        this.f6910e.m9310X0(renderMode);
    }

    public void setRepeatCount(int i11) {
        this.f6916k.add(UserActionTaken.SET_REPEAT_COUNT);
        this.f6910e.m9312Y0(i11);
    }

    public void setRepeatMode(int i11) {
        this.f6916k.add(UserActionTaken.SET_REPEAT_MODE);
        this.f6910e.m9314Z0(i11);
    }

    public void setSafeMode(boolean z11) {
        this.f6910e.m9316a1(z11);
    }

    public void setSpeed(float f11) {
        this.f6910e.m9318b1(f11);
    }

    public void setTextDelegate(C3722z0 c3722z0) {
        this.f6910e.m9322d1(c3722z0);
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f6913h && drawable == (lottieDrawable = this.f6910e) && lottieDrawable.m9330j0()) {
            m9205B();
        } else if (!this.f6913h && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m9330j0()) {
                lottieDrawable2.m9336p0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* renamed from: v */
    public boolean m9238v() {
        return this.f6910e.m9327g0();
    }

    /* renamed from: w */
    public boolean m9239w() {
        return this.f6910e.m9328h0();
    }

    /* renamed from: y */
    public boolean m9241y() {
        return this.f6910e.m9330j0();
    }

    /* renamed from: z */
    public boolean m9242z() {
        return this.f6910e.m9334n0();
    }

    /* renamed from: b */
    public static /* synthetic */ void m9199b(Throwable th2) {
        if (C33739j.m136678k(th2)) {
            C33735f.m136629f("Unable to load composition.", th2);
            return;
        }
        throw new IllegalStateException("Unable to parse composition", th2);
    }

    /* renamed from: N */
    public void m9217N(InputStream inputStream, @Nullable String str) {
        setCompositionTask(C3717x.m9623t(inputStream, str));
    }

    /* renamed from: P */
    public void m9219P(String str, @Nullable String str2) {
        setCompositionTask(C3717x.m9594H(getContext(), str, str2));
    }

    /* renamed from: Q */
    public final void m9220Q() {
        boolean zM9241y = m9241y();
        setImageDrawable(null);
        setImageDrawable(this.f6910e);
        if (zM9241y) {
            this.f6910e.m9353y0();
        }
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).m9315a0() == RenderMode.SOFTWARE) {
            this.f6910e.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f6910e;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode() && this.f6914i) {
            this.f6910e.m9337q0();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.animationName = this.f6911f;
        savedState.animationResId = this.f6912g;
        savedState.progress = this.f6910e.m9313Z();
        savedState.isAnimating = this.f6910e.m9331k0();
        savedState.imageAssetsFolder = this.f6910e.m9301T();
        savedState.repeatMode = this.f6910e.m9319c0();
        savedState.repeatCount = this.f6910e.m9317b0();
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m9232p();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m9232p();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i11) {
        m9232p();
        super.setImageResource(i11);
    }

    /* renamed from: t */
    public final C3714v0<C3677k> m9236t(final String str) {
        if (isInEditMode()) {
            return new C3714v0<>(new Callable() { // from class: com.airbnb.lottie.h
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m9198a(this.f7004a, str);
                }
            }, true);
        }
        if (this.f6915j) {
            return C3717x.m9618o(getContext(), str);
        }
        return C3717x.m9619p(getContext(), str, null);
    }

    /* renamed from: u */
    public final C3714v0<C3677k> m9237u(@RawRes final int i11) {
        if (isInEditMode()) {
            return new C3714v0<>(new Callable() { // from class: com.airbnb.lottie.j
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LottieAnimationView.m9200c(this.f7010a, i11);
                }
            }, true);
        }
        if (this.f6915j) {
            return C3717x.m9589C(getContext(), i11);
        }
        return C3717x.m9590D(getContext(), i11, null);
    }

    /* renamed from: x */
    public final void m9240x(@Nullable AttributeSet attributeSet, @AttrRes int i11) {
        String string;
        boolean z11 = false;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3655R.styleable.LottieAnimationView, i11, 0);
        this.f6915j = typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C3655R.styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C3655R.styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C3655R.styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C3655R.styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f6914i = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.f6910e.m9312Y0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C3655R.styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C3655R.styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C3655R.styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C3655R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(C3655R.styleable.LottieAnimationView_lottie_progress, 0.0f));
        m9235s(typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_colorFilter)) {
            m9229m(new C3043d("**"), InterfaceC3708s0.f7278K, new C35007j(new C3720y0(AppCompatResources.getColorStateList(getContext(), typedArrayObtainStyledAttributes.getResourceId(C3655R.styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C3655R.styleable.LottieAnimationView_lottie_renderMode)) {
            int i12 = C3655R.styleable.LottieAnimationView_lottie_renderMode;
            RenderMode renderMode = RenderMode.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i12, renderMode.ordinal());
            if (iOrdinal >= RenderMode.values().length) {
                iOrdinal = renderMode.ordinal();
            }
            setRenderMode(RenderMode.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C3655R.styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        typedArrayObtainStyledAttributes.recycle();
        LottieDrawable lottieDrawable = this.f6910e;
        if (C33739j.m136673f(getContext()) != 0.0f) {
            z11 = true;
        }
        lottieDrawable.m9320c1(Boolean.valueOf(z11));
    }

    public void setAnimation(String str) {
        this.f6911f = str;
        this.f6912g = 0;
        setCompositionTask(m9236t(str));
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6906a = new InterfaceC3692p0() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.InterfaceC3692p0
            public final void onResult(Object obj) {
                this.f6999a.setComposition((C3677k) obj);
            }
        };
        this.f6907b = new C3649a();
        this.f6909d = 0;
        this.f6910e = new LottieDrawable();
        this.f6913h = false;
        this.f6914i = false;
        this.f6915j = true;
        this.f6916k = new HashSet();
        this.f6917l = new HashSet();
        m9240x(attributeSet, C3655R.attr.lottieAnimationViewStyle);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f6906a = new InterfaceC3692p0() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.InterfaceC3692p0
            public final void onResult(Object obj) {
                this.f6999a.setComposition((C3677k) obj);
            }
        };
        this.f6907b = new C3649a();
        this.f6909d = 0;
        this.f6910e = new LottieDrawable();
        this.f6913h = false;
        this.f6914i = false;
        this.f6915j = true;
        this.f6916k = new HashSet();
        this.f6917l = new HashSet();
        m9240x(attributeSet, i11);
    }
}
