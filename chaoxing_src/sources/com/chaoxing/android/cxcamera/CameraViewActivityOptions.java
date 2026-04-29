package com.chaoxing.android.cxcamera;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.android.cxcamera.CameraOptions;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CameraViewActivityOptions implements Parcelable {
    public static final Parcelable.Creator<CameraViewActivityOptions> CREATOR = new C6183a();
    public final CameraOptions cameraOptions;
    public final boolean cameraViewCrop;
    public final boolean canFocus;
    public final boolean canZoom;
    public final boolean expandView;
    public final Uri pictureOutputUri;
    public final boolean reviewCapture;
    public final boolean showCaptureOrientation;
    public final boolean showFlashControl;
    public final boolean showFlipControl;
    public final Uri videoOutputUri;
    public final VideoTakeMode videoTakeMode;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivityOptions$a */
    public class C6183a implements Parcelable.Creator<CameraViewActivityOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CameraViewActivityOptions createFromParcel(Parcel parcel) {
            return new CameraViewActivityOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CameraViewActivityOptions[] newArray(int i11) {
            return new CameraViewActivityOptions[i11];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CameraViewActivityOptions$b */
    public static class C6184b {

        /* renamed from: a */
        public CameraOptions f19016a;

        /* renamed from: b */
        public boolean f19017b;

        /* renamed from: c */
        public boolean f19018c;

        /* renamed from: d */
        public boolean f19019d;

        /* renamed from: e */
        public boolean f19020e;

        /* renamed from: f */
        public boolean f19021f;

        /* renamed from: g */
        public boolean f19022g;

        /* renamed from: h */
        public boolean f19023h;

        /* renamed from: i */
        public boolean f19024i;

        /* renamed from: j */
        public VideoTakeMode f19025j;

        /* renamed from: k */
        public Uri f19026k;

        /* renamed from: l */
        public Uri f19027l;

        public /* synthetic */ C6184b(CameraViewActivityOptions cameraViewActivityOptions, C6183a c6183a) {
            this(cameraViewActivityOptions);
        }

        public C6184b() {
            this.f19016a = new CameraOptions.C6162e().m22219o();
            this.f19017b = true;
            this.f19018c = true;
            this.f19019d = true;
            this.f19020e = true;
            this.f19021f = true;
            this.f19022g = true;
            this.f19023h = true;
            this.f19025j = VideoTakeMode.PRESS;
        }

        /* renamed from: m */
        public CameraViewActivityOptions m22333m() {
            return new CameraViewActivityOptions(this, null);
        }

        /* renamed from: n */
        public C6184b m22334n(@NonNull CameraOptions cameraOptions) {
            this.f19016a = cameraOptions;
            return this;
        }

        /* renamed from: o */
        public C6184b m22335o(boolean z11) {
            this.f19023h = z11;
            return this;
        }

        /* renamed from: p */
        public C6184b m22336p(boolean z11) {
            this.f19020e = z11;
            return this;
        }

        /* renamed from: q */
        public C6184b m22337q(boolean z11) {
            this.f19021f = z11;
            return this;
        }

        /* renamed from: r */
        public C6184b m22338r(boolean z11) {
            this.f19024i = z11;
            return this;
        }

        /* renamed from: s */
        public C6184b m22339s(Uri uri) {
            this.f19026k = uri;
            return this;
        }

        /* renamed from: t */
        public C6184b m22340t(boolean z11) {
            this.f19022g = z11;
            return this;
        }

        /* renamed from: u */
        public C6184b m22341u(boolean z11) {
            this.f19017b = z11;
            return this;
        }

        /* renamed from: v */
        public C6184b m22342v(boolean z11) {
            this.f19018c = z11;
            return this;
        }

        /* renamed from: w */
        public C6184b m22343w(boolean z11) {
            this.f19019d = z11;
            return this;
        }

        /* renamed from: x */
        public C6184b m22344x(Uri uri) {
            this.f19027l = uri;
            return this;
        }

        /* renamed from: y */
        public C6184b m22345y(@NonNull VideoTakeMode videoTakeMode) {
            this.f19025j = videoTakeMode;
            return this;
        }

        public C6184b(CameraViewActivityOptions cameraViewActivityOptions) {
            this.f19016a = new CameraOptions.C6162e().m22219o();
            this.f19017b = true;
            this.f19018c = true;
            this.f19019d = true;
            this.f19020e = true;
            this.f19021f = true;
            this.f19022g = true;
            this.f19023h = true;
            this.f19025j = VideoTakeMode.PRESS;
            this.f19016a = cameraViewActivityOptions.cameraOptions;
            this.f19017b = cameraViewActivityOptions.showCaptureOrientation;
            this.f19018c = cameraViewActivityOptions.showFlashControl;
            this.f19019d = cameraViewActivityOptions.showFlipControl;
            this.f19020e = cameraViewActivityOptions.canFocus;
            this.f19021f = cameraViewActivityOptions.canZoom;
            this.f19022g = cameraViewActivityOptions.reviewCapture;
            this.f19023h = cameraViewActivityOptions.cameraViewCrop;
            this.f19024i = cameraViewActivityOptions.expandView;
            this.f19025j = cameraViewActivityOptions.videoTakeMode;
            this.f19026k = cameraViewActivityOptions.pictureOutputUri;
            this.f19027l = cameraViewActivityOptions.videoOutputUri;
        }
    }

    public /* synthetic */ CameraViewActivityOptions(C6184b c6184b, C6183a c6183a) {
        this(c6184b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CameraViewActivityOptions(C6184b c6184b) {
        this.cameraOptions = c6184b.f19016a;
        this.showCaptureOrientation = c6184b.f19017b;
        this.showFlashControl = c6184b.f19018c;
        this.showFlipControl = c6184b.f19019d;
        this.canFocus = c6184b.f19020e;
        this.canZoom = c6184b.f19021f;
        this.reviewCapture = c6184b.f19022g;
        this.cameraViewCrop = c6184b.f19023h;
        this.expandView = c6184b.f19024i;
        this.videoTakeMode = c6184b.f19025j;
        this.pictureOutputUri = c6184b.f19026k;
        this.videoOutputUri = c6184b.f19027l;
    }

    public C6184b newBuilder() {
        return new C6184b(this, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.cameraOptions, i11);
        parcel.writeByte(this.showCaptureOrientation ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showFlashControl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showFlipControl ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canFocus ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.canZoom ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.reviewCapture ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.cameraViewCrop ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.expandView ? (byte) 1 : (byte) 0);
        parcel.writeString(this.videoTakeMode.name());
        parcel.writeParcelable(this.pictureOutputUri, i11);
        parcel.writeParcelable(this.videoOutputUri, i11);
    }

    public CameraViewActivityOptions(Parcel parcel) {
        this.cameraOptions = (CameraOptions) parcel.readParcelable(CameraOptions.class.getClassLoader());
        this.showCaptureOrientation = parcel.readByte() != 0;
        this.showFlashControl = parcel.readByte() != 0;
        this.showFlipControl = parcel.readByte() != 0;
        this.canFocus = parcel.readByte() != 0;
        this.canZoom = parcel.readByte() != 0;
        this.reviewCapture = parcel.readByte() != 0;
        this.cameraViewCrop = parcel.readByte() != 0;
        this.expandView = parcel.readByte() != 0;
        this.videoTakeMode = VideoTakeMode.valueOf(parcel.readString());
        this.pictureOutputUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.videoOutputUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
    }
}
