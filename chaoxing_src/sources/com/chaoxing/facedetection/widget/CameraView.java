package com.chaoxing.facedetection.widget;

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
import com.chaoxing.facedetection.C6868R;
import com.chaoxing.facedetection.widget.AbstractC6917c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Set;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraView extends FrameLayout {

    /* renamed from: f */
    public static final int f21730f = 0;

    /* renamed from: g */
    public static final int f21731g = 1;

    /* renamed from: h */
    public static final int f21732h = 0;

    /* renamed from: i */
    public static final int f21733i = 1;

    /* renamed from: j */
    public static final int f21734j = 2;

    /* renamed from: k */
    public static final int f21735k = 3;

    /* renamed from: l */
    public static final int f21736l = 4;

    /* renamed from: m */
    public static final /* synthetic */ boolean f21737m = false;

    /* renamed from: a */
    public AbstractC6917c f21738a;

    /* renamed from: b */
    public final C6912c f21739b;

    /* renamed from: c */
    public boolean f21740c;

    /* renamed from: d */
    public boolean f21741d;

    /* renamed from: e */
    public final AbstractC6919e f21742e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.CameraView$a */
    public class C6910a extends AbstractC6919e {
        public C6910a(Context context) {
            super(context);
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6919e
        /* renamed from: e */
        public void mo25493e(int i11) {
            CameraView.this.f21738a.mo25532m(i11);
            CameraView.this.mo25485d(i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.CameraView$c */
    public class C6912c implements AbstractC6917c.a {

        /* renamed from: a */
        public final ArrayList<AbstractC6911b> f21744a = new ArrayList<>();

        /* renamed from: b */
        public boolean f21745b;

        /* renamed from: j */
        public void m25504j() {
            this.f21745b = true;
        }

        public C6912c() {
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: a */
        public void mo25495a() {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25336g(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: b */
        public void mo25496b(byte[] bArr) {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.m25494e(CameraView.this, bArr);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: c */
        public void mo25497c() {
            if (this.f21745b) {
                this.f21745b = false;
                CameraView.this.requestLayout();
            }
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25301c(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: d */
        public void mo25498d(byte[] bArr) {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25302f(CameraView.this, bArr);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: e */
        public void mo25499e() {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25335d(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: f */
        public void mo25500f() {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25337h(CameraView.this);
                }
            }
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        /* renamed from: g */
        public void mo25501g(Exception exc) {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25256b(exc);
                }
            }
        }

        /* renamed from: h */
        public void m25502h(AbstractC6911b abstractC6911b) {
            this.f21744a.add(abstractC6911b);
        }

        /* renamed from: i */
        public void m25503i(AbstractC6911b abstractC6911b) {
            this.f21744a.remove(abstractC6911b);
        }

        @Override // com.chaoxing.facedetection.widget.AbstractC6917c.a
        public void onCameraClosed() {
            ListIterator<AbstractC6911b> listIterator = this.f21744a.listIterator();
            while (listIterator.hasNext()) {
                AbstractC6911b next = listIterator.next();
                if (next != null) {
                    next.mo25255a(CameraView.this);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chaoxing.facedetection.widget.CameraView$d */
    public @interface InterfaceC6913d {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.CameraView$e */
    public @interface InterfaceC6914e {
    }

    public CameraView(Context context) {
        this(context, null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C6909a();
        boolean autoFocus;
        int facing;

        @InterfaceC6914e
        int flash;
        AspectRatio ratio;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.facedetection.widget.CameraView$SavedState$a */
        public class C6909a implements Parcelable.ClassLoaderCreator<SavedState> {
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

    /* renamed from: a */
    public void mo25482a(@NonNull AbstractC6911b abstractC6911b) {
        this.f21739b.m25502h(abstractC6911b);
    }

    @NonNull
    /* renamed from: b */
    public final AbstractC6920f m25483b(Context context) {
        return new C6923i(context, this);
    }

    /* renamed from: c */
    public boolean m25484c() {
        return this.f21738a.mo25529j();
    }

    /* renamed from: e */
    public void mo25486e(@NonNull AbstractC6911b abstractC6911b) {
        this.f21739b.m25503i(abstractC6911b);
    }

    /* renamed from: f */
    public void m25487f() {
        if (this.f21738a.mo25539t()) {
            return;
        }
        Parcelable parcelableOnSaveInstanceState = onSaveInstanceState();
        this.f21738a = new C6915a(this.f21739b, m25483b(getContext()));
        onRestoreInstanceState(parcelableOnSaveInstanceState);
        this.f21738a.mo25539t();
    }

    /* renamed from: g */
    public void m25488g() {
        this.f21738a.mo25540u();
    }

    public boolean getAdjustViewBounds() {
        return this.f21740c;
    }

    @Nullable
    public AspectRatio getAspectRatio() {
        return this.f21738a.mo25521a();
    }

    public boolean getAutoFocus() {
        return this.f21738a.mo25522b();
    }

    public Camera getCamera() {
        return this.f21738a.mo25523c();
    }

    public int getCameraDisplayOrientation() {
        return this.f21738a.mo25524d();
    }

    public int getCameraRotation() {
        return this.f21738a.mo25525e();
    }

    public int getFacing() {
        return this.f21738a.mo25526f();
    }

    @InterfaceC6914e
    public int getFlash() {
        return this.f21738a.mo25527g();
    }

    public Set<AspectRatio> getSupportedAspectRatios() {
        return this.f21738a.mo25528h();
    }

    public TextureView getTextureView() {
        return (TextureView) this.f21738a.m25552i();
    }

    /* renamed from: h */
    public void mo25489h() {
        this.f21738a.mo25541v();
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
        if (this.f21740c != z11) {
            this.f21740c = z11;
            requestLayout();
        }
    }

    public void setAspectRatio(@NonNull AspectRatio aspectRatio) {
        if (this.f21738a.mo25530k(aspectRatio)) {
            requestLayout();
        }
    }

    public void setAutoFocus(boolean z11) {
        this.f21738a.mo25531l(z11);
    }

    public void setEnablePreviewFrame(boolean z11) {
        AbstractC6917c abstractC6917c = this.f21738a;
        if (abstractC6917c != null) {
            abstractC6917c.mo25533n(z11);
        }
    }

    public void setFacing(int i11) {
        this.f21738a.mo25534o(i11);
    }

    public void setFlash(@InterfaceC6914e int i11) {
        this.f21738a.mo25535p(i11);
    }

    public void setPictureAutoRotate(boolean z11) {
        this.f21738a.mo25536q(z11);
    }

    public void setPictureSize(C6921g c6921g) {
        this.f21738a.mo25537r(c6921g);
    }

    public void setPreviewSize(C6921g c6921g) {
        this.f21738a.mo25538s(c6921g);
    }

    public CameraView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (isInEditMode()) {
            this.f21739b = null;
            this.f21742e = null;
            return;
        }
        AbstractC6920f abstractC6920fM25483b = m25483b(context);
        C6912c c6912c = new C6912c();
        this.f21739b = c6912c;
        this.f21738a = new C6915a(c6912c, abstractC6920fM25483b);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C6868R.styleable.face_CameraView, i11, C6868R.style.face_Widget_CameraView);
        this.f21740c = typedArrayObtainStyledAttributes.getBoolean(C6868R.styleable.face_CameraView_android_adjustViewBounds, false);
        this.f21741d = typedArrayObtainStyledAttributes.getBoolean(C6868R.styleable.face_CameraView_face_adjust_preview, true);
        setFacing(typedArrayObtainStyledAttributes.getInt(C6868R.styleable.face_CameraView_face_facing, 0));
        String string = typedArrayObtainStyledAttributes.getString(C6868R.styleable.face_CameraView_face_aspectRatio);
        if (string != null) {
            setAspectRatio(AspectRatio.parse(string));
        } else {
            setAspectRatio(InterfaceC6918d.f21778a);
        }
        setAutoFocus(typedArrayObtainStyledAttributes.getBoolean(C6868R.styleable.face_CameraView_face_autoFocus, true));
        setFlash(typedArrayObtainStyledAttributes.getInt(C6868R.styleable.face_CameraView_face_flash, 3));
        typedArrayObtainStyledAttributes.recycle();
        this.f21742e = new C6910a(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            this.f21742e.m25555c(ViewCompat.getDisplay(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.f21742e.m25553a();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (isInEditMode()) {
            super.onMeasure(i11, i12);
            return;
        }
        if (this.f21740c) {
            if (!m25484c()) {
                this.f21739b.m25504j();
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
        if (this.f21741d) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            AspectRatio aspectRatio = getAspectRatio();
            if (this.f21742e.m25556d() % 180 == 0) {
                aspectRatio = aspectRatio.inverse();
            }
            if (measuredHeight < (aspectRatio.getY() * measuredWidth) / aspectRatio.getX()) {
                this.f21738a.m25552i().measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec((measuredWidth * aspectRatio.getY()) / aspectRatio.getX(), 1073741824));
            } else {
                this.f21738a.m25552i().measure(View.MeasureSpec.makeMeasureSpec((aspectRatio.getX() * measuredHeight) / aspectRatio.getY(), 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.facedetection.widget.CameraView$b */
    public static abstract class AbstractC6911b {
        /* renamed from: a */
        public void mo25255a(CameraView cameraView) {
        }

        /* renamed from: b */
        public void mo25256b(Exception exc) {
        }

        /* renamed from: c */
        public void mo25301c(CameraView cameraView) {
        }

        /* renamed from: d */
        public void mo25335d(CameraView cameraView) {
        }

        /* renamed from: g */
        public void mo25336g(CameraView cameraView) {
        }

        /* renamed from: h */
        public void mo25337h(CameraView cameraView) {
        }

        /* renamed from: e */
        public void m25494e(CameraView cameraView, byte[] bArr) {
        }

        /* renamed from: f */
        public void mo25302f(CameraView cameraView, byte[] bArr) {
        }
    }

    /* renamed from: d */
    public void mo25485d(int i11) {
    }
}
