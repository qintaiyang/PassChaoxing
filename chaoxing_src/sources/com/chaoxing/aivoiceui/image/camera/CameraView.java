package com.chaoxing.aivoiceui.image.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.hardware.Camera;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.chaoxing.aivoiceui.C5947R;
import com.chaoxing.aivoiceui.image.camera.AbstractC5966c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CameraView extends FrameLayout {

    /* renamed from: e */
    public static final int f17521e = 0;

    /* renamed from: f */
    public static final int f17522f = 1;

    /* renamed from: g */
    public static final int f17523g = 0;

    /* renamed from: h */
    public static final int f17524h = 1;

    /* renamed from: i */
    public static final int f17525i = 2;

    /* renamed from: j */
    public static final int f17526j = 3;

    /* renamed from: k */
    public static final int f17527k = 4;

    /* renamed from: l */
    public static final /* synthetic */ boolean f17528l = false;

    /* renamed from: a */
    public AbstractC5966c f17529a;

    /* renamed from: b */
    public final C5961c f17530b;

    /* renamed from: c */
    public boolean f17531c;

    /* renamed from: d */
    public final AbstractC5968e f17532d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$a */
    public class C5959a extends AbstractC5968e {
        public C5959a(Context context) {
            super(context);
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5968e
        /* renamed from: f */
        public void mo20348f(int i11) {
            CameraView.this.f17529a.mo20394m(i11);
            CameraView.this.m20340e(i11);
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5968e
        /* renamed from: g */
        public void mo20349g(int i11) {
            CameraView.this.f17530b.mo20366n0(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$c */
    public class C5961c implements AbstractC5966c.a {

        /* renamed from: a */
        public final ArrayList<AbstractC5960b> f17534a = new ArrayList<>();

        /* renamed from: b */
        public boolean f17535b;

        /* renamed from: j */
        public void m20365j() {
            this.f17535b = true;
        }

        public C5961c() {
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: a */
        public void mo20356a() {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20354h(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: b */
        public void mo20357b(byte[] bArr) {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.mo20318e(CameraView.this, bArr);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: c */
        public void mo20358c() {
            if (this.f17535b) {
                this.f17535b = false;
                CameraView.this.requestLayout();
            }
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20351c(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: d */
        public void mo20359d(byte[] bArr) {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20353f(CameraView.this, bArr);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: e */
        public void mo20360e() {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20352d(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: f */
        public void mo20361f() {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20355i(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: g */
        public void mo20362g(Exception exc) {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.mo20317b(exc);
                }
            }
        }

        /* renamed from: h */
        public void m20363h(AbstractC5960b abstractC5960b) {
            this.f17534a.add(abstractC5960b);
        }

        /* renamed from: i */
        public void m20364i(AbstractC5960b abstractC5960b) {
            this.f17534a.remove(abstractC5960b);
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        /* renamed from: n0 */
        public void mo20366n0(int i11) {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.mo20319g(i11);
                }
            }
        }

        @Override // com.chaoxing.aivoiceui.image.camera.AbstractC5966c.a
        public void onCameraClosed() {
            ListIterator<AbstractC5960b> listIterator = this.f17534a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC5960b next = listIterator.next();
                if (next != null) {
                    next.m20350a(CameraView.this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$d */
    public @interface InterfaceC5962d {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$e */
    public @interface InterfaceC5963e {
    }

    public CameraView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C5958a();
        boolean autoFocus;
        int facing;

        @InterfaceC5963e
        int flash;
        AspectRatio ratio;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$SavedState$a */
        public class C5958a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return createFromParcel(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel);
            this.facing = parcel.readInt();
            this.ratio = (AspectRatio) parcel.readParcelable(classLoader);
            this.autoFocus = parcel.readByte() != 0;
            this.flash = parcel.readInt();
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.facing);
            parcel.writeParcelable(this.ratio, 0);
            parcel.writeByte(this.autoFocus ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.flash);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public CameraView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public void m20337b(@NonNull AbstractC5960b abstractC5960b) {
        this.f17530b.m20363h(abstractC5960b);
    }

    @NonNull
    /* renamed from: c */
    public final AbstractC5969f m20338c(Context context) {
        return new C5972i(context, this);
    }

    /* renamed from: d */
    public boolean m20339d() {
        return this.f17529a.mo20391j();
    }

    /* renamed from: f */
    public void m20341f(@NonNull AbstractC5960b abstractC5960b) {
        this.f17530b.m20364i(abstractC5960b);
    }

    /* renamed from: g */
    public void m20342g() {
        if (this.f17529a.mo20401t()) {
            return;
        }
        Parcelable parcelableOnSaveInstanceState = onSaveInstanceState();
        this.f17529a = new C5964a(this.f17530b, m20338c(getContext()));
        onRestoreInstanceState(parcelableOnSaveInstanceState);
        this.f17529a.mo20401t();
    }

    public boolean getAdjustViewBounds() {
        return this.f17531c;
    }

    @Nullable
    public AspectRatio getAspectRatio() {
        return this.f17529a.mo20383a();
    }

    public boolean getAutoFocus() {
        return this.f17529a.mo20384b();
    }

    public Camera getCamera() {
        return this.f17529a.mo20385c();
    }

    public int getCameraDisplayOrientation() {
        return this.f17529a.mo20386d();
    }

    public int getCameraRotation() {
        return this.f17529a.mo20387e();
    }

    public int getFacing() {
        return this.f17529a.mo20388f();
    }

    @InterfaceC5963e
    public int getFlash() {
        return this.f17529a.mo20389g();
    }

    public Set<AspectRatio> getSupportedAspectRatios() {
        return this.f17529a.mo20390h();
    }

    public TextureView getTextureView() {
        return (TextureView) this.f17529a.m20414i();
    }

    /* renamed from: h */
    public void m20343h() {
        this.f17529a.mo20402u();
    }

    /* renamed from: i */
    public void m20344i() {
        this.f17529a.mo20403v();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setFacing(savedState.facing);
        setAspectRatio(savedState.ratio);
        setAutoFocus(savedState.autoFocus);
        setFlash(savedState.flash);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.facing = getFacing();
        savedState.ratio = getAspectRatio();
        savedState.autoFocus = getAutoFocus();
        savedState.flash = getFlash();
        return savedState;
    }

    public void setAdjustViewBounds(boolean z11) {
        if (this.f17531c != z11) {
            this.f17531c = z11;
            requestLayout();
        }
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        if (this.f17529a.mo20392k(aspectRatio)) {
            requestLayout();
        }
    }

    public void setAutoFocus(boolean z11) {
        this.f17529a.mo20393l(z11);
    }

    public void setEnablePreviewFrame(boolean z11) {
        AbstractC5966c abstractC5966c = this.f17529a;
        if (abstractC5966c != null) {
            abstractC5966c.mo20395n(z11);
        }
    }

    public void setFacing(int i11) {
        this.f17529a.mo20396o(i11);
    }

    public void setFlash(@InterfaceC5963e int i11) {
        this.f17529a.mo20397p(i11);
    }

    public void setPictureAutoRotate(boolean z11) {
        this.f17529a.mo20398q(z11);
    }

    public void setPictureSize(C5970g c5970g) {
        this.f17529a.mo20399r(c5970g);
    }

    public void setPreviewSize(C5970g c5970g) {
        this.f17529a.mo20400s(c5970g);
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (isInEditMode()) {
            this.f17530b = null;
            this.f17532d = null;
            return;
        }
        AbstractC5969f abstractC5969fM20338c = m20338c(context);
        C5961c c5961c = new C5961c();
        this.f17530b = c5961c;
        this.f17529a = new C5964a(c5961c, abstractC5969fM20338c);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5947R.styleable.cxai_camera_view, i11, C5947R.style.cxai_camera_widget);
        this.f17531c = typedArrayObtainStyledAttributes.getBoolean(C5947R.styleable.cxai_camera_view_android_adjustViewBounds, false);
        setFacing(typedArrayObtainStyledAttributes.getInt(C5947R.styleable.cxai_camera_view_facing, 0));
        String string = typedArrayObtainStyledAttributes.getString(C5947R.styleable.cxai_camera_view_aspectRatio);
        if (string != null) {
            setAspectRatio(AspectRatio.parse(string));
        } else {
            setAspectRatio(InterfaceC5967d.f17568a);
        }
        setAutoFocus(typedArrayObtainStyledAttributes.getBoolean(C5947R.styleable.cxai_camera_view_autoFocus, true));
        setFlash(typedArrayObtainStyledAttributes.getInt(C5947R.styleable.cxai_camera_view_flash, 3));
        typedArrayObtainStyledAttributes.recycle();
        this.f17532d = new C5959a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            this.f17532d.m20418d(ViewCompat.getDisplay(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.f17532d.m20415a();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (isInEditMode()) {
            super.onMeasure(i11, i12);
            return;
        }
        if (this.f17531c) {
            if (!m20339d()) {
                this.f17530b.m20365j();
                super.onMeasure(i11, i12);
                return;
            }
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            if (mode == 1073741824 && mode2 != 1073741824) {
                int size = (int) (View.MeasureSpec.getSize(i11) * getAspectRatio().toFloat());
                if (mode2 == Integer.MIN_VALUE) {
                    size = Math.min(size, View.MeasureSpec.getSize(i12));
                }
                super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
            } else if (mode != 1073741824 && mode2 == 1073741824) {
                int size2 = (int) (View.MeasureSpec.getSize(i12) * getAspectRatio().toFloat());
                if (mode == Integer.MIN_VALUE) {
                    size2 = Math.min(size2, View.MeasureSpec.getSize(i11));
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), i12);
            } else {
                super.onMeasure(i11, i12);
            }
        } else {
            super.onMeasure(i11, i12);
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        AspectRatio aspectRatio = getAspectRatio();
        if (this.f17532d.m20419e() % 180 == 0) {
            aspectRatio = aspectRatio.inverse();
        }
        if (measuredHeight < (aspectRatio.getY() * measuredWidth) / aspectRatio.getX()) {
            this.f17529a.m20414i().measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec((measuredWidth * aspectRatio.getY()) / aspectRatio.getX(), 1073741824));
        } else {
            this.f17529a.m20414i().measure(View.MeasureSpec.makeMeasureSpec((aspectRatio.getX() * measuredHeight) / aspectRatio.getY(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.image.camera.CameraView$b */
    public static abstract class AbstractC5960b {
        /* renamed from: a */
        public void m20350a(CameraView cameraView) {
        }

        /* renamed from: b */
        public void mo20317b(Exception exc) {
        }

        /* renamed from: c */
        public void m20351c(CameraView cameraView) {
        }

        /* renamed from: d */
        public void m20352d(CameraView cameraView) {
        }

        /* renamed from: g */
        public void mo20319g(int i11) {
        }

        /* renamed from: h */
        public void m20354h(CameraView cameraView) {
        }

        /* renamed from: i */
        public void m20355i(CameraView cameraView) {
        }

        /* renamed from: e */
        public void mo20318e(CameraView cameraView, byte[] bArr) {
        }

        /* renamed from: f */
        public void m20353f(CameraView cameraView, byte[] bArr) {
        }
    }

    /* renamed from: e */
    public void m20340e(int i11) {
    }
}
