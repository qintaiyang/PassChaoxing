package com.chaoxing.mobile.group.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.camera.JCameraView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class JCameraConfig implements Parcelable {
    public static final Parcelable.Creator<JCameraConfig> CREATOR = new C13696a();
    public static final String TAG_CONFIG = "JCameraConfig";
    private int cameraId;
    private int captureQuality;
    private int captureType;
    private int clickRecord;
    private CutImageConfig cutImageConfig;
    private int duration;
    private String imageHome;
    private int maxImage;
    private int maxPreviewWith;
    private int recordType;
    private int saveToGallery;
    private int saveVideoToGallery;
    private boolean showEditButton;
    private int showMode;
    private String singleOptMessage;
    private int status;
    private String videoHome;
    private boolean videoNeedCompress;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CutImageConfig implements Parcelable {
        public static final Parcelable.Creator<CutImageConfig> CREATOR = new C13695a();
        public int aspectX;
        public int aspectY;
        public int fitScreenWidth;
        public int maxPx;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$CutImageConfig$a */
        public class C13695a implements Parcelable.Creator<CutImageConfig> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public CutImageConfig createFromParcel(Parcel in2) {
                return new CutImageConfig(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public CutImageConfig[] newArray(int size) {
                return new CutImageConfig[size];
            }
        }

        public CutImageConfig() {
            this.aspectX = 5;
            this.aspectY = 3;
            this.maxPx = 1024;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.aspectX);
            dest.writeInt(this.aspectY);
            dest.writeInt(this.maxPx);
            dest.writeInt(this.fitScreenWidth);
        }

        public CutImageConfig(Parcel in2) {
            this.aspectX = 5;
            this.aspectY = 3;
            this.maxPx = 1024;
            this.aspectX = in2.readInt();
            this.aspectY = in2.readInt();
            this.maxPx = in2.readInt();
            this.fitScreenWidth = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$a */
    public class C13696a implements Parcelable.Creator<JCameraConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public JCameraConfig createFromParcel(Parcel in2) {
            return new JCameraConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public JCameraConfig[] newArray(int size) {
            return new JCameraConfig[size];
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$b */
    public static class C13697b {

        /* renamed from: a */
        public int f46918a;

        /* renamed from: b */
        public int f46919b;

        /* renamed from: c */
        public int f46920c;

        /* renamed from: d */
        public String f46921d;

        /* renamed from: e */
        public boolean f46922e;

        /* renamed from: f */
        public int f46923f;

        /* renamed from: g */
        public int f46924g;

        /* renamed from: h */
        public int f46925h;

        /* renamed from: j */
        public CutImageConfig f46927j;

        /* renamed from: l */
        public int f46929l;

        /* renamed from: m */
        public int f46930m;

        /* renamed from: i */
        public boolean f46926i = true;

        /* renamed from: k */
        public int f46928k = 100;

        /* renamed from: n */
        public int f46931n = 1;

        /* renamed from: o */
        public int f46932o = 1;

        /* renamed from: p */
        public int f46933p = 0;

        /* renamed from: a */
        public JCameraConfig m52626a() {
            JCameraConfig jCameraConfig = new JCameraConfig();
            jCameraConfig.setMaxImage(this.f46918a);
            jCameraConfig.setDuration(this.f46919b);
            jCameraConfig.setStatus(this.f46920c);
            jCameraConfig.setSingleOptMessage(this.f46921d);
            jCameraConfig.setVideoNeedCompress(this.f46922e);
            jCameraConfig.setCaptureType(this.f46923f);
            jCameraConfig.setCutImageConfig(this.f46927j);
            jCameraConfig.setRecordType(this.f46924g);
            jCameraConfig.setCameraId(this.f46925h);
            jCameraConfig.setShowEditButton(this.f46926i);
            jCameraConfig.setCaptureQuality(this.f46928k);
            jCameraConfig.setMaxPreviewWith(this.f46929l);
            jCameraConfig.setShowMode(this.f46930m);
            jCameraConfig.setSaveToGallery(this.f46931n);
            jCameraConfig.setSaveVideoToGallery(this.f46932o);
            jCameraConfig.setClickRecord(this.f46933p);
            return jCameraConfig;
        }

        /* renamed from: b */
        public C13697b m52627b(int cameraId) {
            this.f46925h = cameraId;
            return this;
        }

        /* renamed from: c */
        public C13697b m52628c(int quality) {
            this.f46928k = quality;
            return this;
        }

        /* renamed from: d */
        public C13697b m52629d(int captureType) {
            this.f46923f = captureType;
            return this;
        }

        /* renamed from: e */
        public C13697b m52630e(int clickRecord1) {
            this.f46933p = clickRecord1;
            return this;
        }

        /* renamed from: f */
        public C13697b m52631f(CutImageConfig cutImageConfig) {
            this.f46927j = cutImageConfig;
            return this;
        }

        /* renamed from: g */
        public C13697b m52632g(int duration) {
            this.f46919b = duration;
            return this;
        }

        /* renamed from: h */
        public C13697b m52633h(int maxImage) {
            this.f46918a = maxImage;
            return this;
        }

        /* renamed from: i */
        public C13697b m52634i(int maxPreviewWith) {
            this.f46929l = maxPreviewWith;
            return this;
        }

        /* renamed from: j */
        public C13697b m52635j(int recordType) {
            this.f46924g = recordType;
            return this;
        }

        /* renamed from: k */
        public C13697b m52636k(int saveToGallery) {
            this.f46931n = saveToGallery;
            return this;
        }

        /* renamed from: l */
        public C13697b m52637l(int saveToGallery) {
            this.f46932o = saveToGallery;
            return this;
        }

        /* renamed from: m */
        public C13697b m52638m(boolean showEditButton) {
            this.f46926i = showEditButton;
            return this;
        }

        /* renamed from: n */
        public C13697b m52639n(int showMode) {
            this.f46930m = showMode;
            return this;
        }

        /* renamed from: o */
        public C13697b m52640o(String singleOptMessage) {
            this.f46921d = singleOptMessage;
            return this;
        }

        /* renamed from: p */
        public C13697b m52641p(int status) {
            this.f46920c = status;
            return this;
        }

        /* renamed from: q */
        public C13697b m52642q(boolean needCompress) {
            this.f46922e = needCompress;
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$c */
    public static class C13698c {

        /* renamed from: a */
        public static final int f46934a = 0;

        /* renamed from: b */
        public static final int f46935b = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$d */
    public static class C13699d {

        /* renamed from: a */
        public static final int f46936a = 1;

        /* renamed from: b */
        public static final int f46937b = 2;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$e */
    public static class C13700e {

        /* renamed from: a */
        public static final int f46938a = 0;

        /* renamed from: b */
        public static final int f46939b = 1;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.bean.JCameraConfig$f */
    public static class C13701f {

        /* renamed from: a */
        public static final int f46940a = 257;

        /* renamed from: b */
        public static final int f46941b = 258;

        /* renamed from: c */
        public static final int f46942c = 259;

        /* renamed from: d */
        public static final int f46943d = 260;
    }

    public JCameraConfig() {
        this.showEditButton = true;
        this.showMode = JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal();
        this.saveToGallery = 1;
        this.saveVideoToGallery = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCameraId() {
        return this.cameraId;
    }

    public int getCaptureQuality() {
        return this.captureQuality;
    }

    public int getCaptureType() {
        return this.captureType;
    }

    public int getClickRecord() {
        return this.clickRecord;
    }

    public CutImageConfig getCutImageConfig() {
        return this.cutImageConfig;
    }

    public int getDuration() {
        return this.duration;
    }

    public String getImageHome() {
        return this.imageHome;
    }

    public int getMaxImage() {
        return this.maxImage;
    }

    public int getMaxPreviewWith() {
        return this.maxPreviewWith;
    }

    public int getRecordType() {
        return this.recordType;
    }

    public int getSaveToGallery() {
        return this.saveToGallery;
    }

    public int getSaveVideoToGallery() {
        return this.saveVideoToGallery;
    }

    public int getShowMode() {
        return this.showMode;
    }

    public String getSingleOptMessage() {
        return this.singleOptMessage;
    }

    public int getStatus() {
        return this.status;
    }

    public String getVideoHome() {
        return this.videoHome;
    }

    public boolean isShowEditButton() {
        return this.showEditButton;
    }

    public boolean isVideoNeedCompress() {
        return this.videoNeedCompress;
    }

    public void setCameraId(int cameraId) {
        this.cameraId = cameraId;
    }

    public void setCaptureQuality(int captureQuality) {
        this.captureQuality = captureQuality;
    }

    public void setCaptureType(int captureType) {
        this.captureType = captureType;
    }

    public void setClickRecord(int clickRecord) {
        this.clickRecord = clickRecord;
    }

    public void setCutImageConfig(CutImageConfig cutImageConfig) {
        this.cutImageConfig = cutImageConfig;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void setImageHome(String imageHome) {
        this.imageHome = imageHome;
    }

    public void setMaxImage(int maxImage) {
        this.maxImage = maxImage;
    }

    public void setMaxPreviewWith(int maxPreviewWith) {
        this.maxPreviewWith = maxPreviewWith;
    }

    public void setRecordType(int recordType) {
        this.recordType = recordType;
    }

    public void setSaveToGallery(int saveToGallery) {
        this.saveToGallery = saveToGallery;
    }

    public void setSaveVideoToGallery(int saveVideoToGallery) {
        this.saveVideoToGallery = saveVideoToGallery;
    }

    public void setShowEditButton(boolean showEditButton) {
        this.showEditButton = showEditButton;
    }

    public void setShowMode(int showMode) {
        this.showMode = showMode;
    }

    public void setSingleOptMessage(String singleOptMessage) {
        this.singleOptMessage = singleOptMessage;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setVideoHome(String videoHome) {
        this.videoHome = videoHome;
    }

    public void setVideoNeedCompress(boolean videoNeedCompress) {
        this.videoNeedCompress = videoNeedCompress;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.imageHome);
        parcel.writeString(this.videoHome);
        parcel.writeInt(this.maxImage);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.status);
        parcel.writeByte(this.videoNeedCompress ? (byte) 1 : (byte) 0);
        parcel.writeString(this.singleOptMessage);
        parcel.writeInt(this.captureType);
        parcel.writeParcelable(this.cutImageConfig, i11);
        parcel.writeInt(this.recordType);
        parcel.writeInt(this.cameraId);
        parcel.writeByte(this.showEditButton ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.captureQuality);
        parcel.writeInt(this.maxPreviewWith);
        parcel.writeInt(this.showMode);
        parcel.writeInt(this.saveToGallery);
        parcel.writeInt(this.clickRecord);
    }

    public JCameraConfig(Parcel in2) {
        this.showEditButton = true;
        this.showMode = JCameraView.CameraSupportType.SHOW_MODE_DEFAULT.ordinal();
        this.saveToGallery = 1;
        this.saveVideoToGallery = 1;
        this.imageHome = in2.readString();
        this.videoHome = in2.readString();
        this.maxImage = in2.readInt();
        this.duration = in2.readInt();
        this.status = in2.readInt();
        this.videoNeedCompress = in2.readByte() != 0;
        this.singleOptMessage = in2.readString();
        this.captureType = in2.readInt();
        this.cutImageConfig = (CutImageConfig) in2.readParcelable(CutImageConfig.class.getClassLoader());
        this.recordType = in2.readInt();
        this.cameraId = in2.readInt();
        this.showEditButton = in2.readByte() != 0;
        this.captureQuality = in2.readInt();
        this.maxPreviewWith = in2.readInt();
        this.showMode = in2.readInt();
        this.saveToGallery = in2.readInt();
        this.clickRecord = in2.readInt();
    }
}
