package com.huawei.hms.hmsscankit;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DetailRect implements Parcelable {
    public static final String CP_PACKAGE = "PackageName";
    public static final Parcelable.Creator<DetailRect> CREATOR = new C27470a();
    public static final String CUSTOMED_FLAG = "CustomedFlag";
    public static final String DEEPLINK_BACK_COLOR = "DeepLinkColor";
    public static final String DEEPLINK_JUMP_FLAG = "DeepLinkJumpFlag";
    public static final String DEEPLINK_VALUE = "DeepLinkValue";
    public static final int DEFALT_HMS_SCAN_VERSIONU = 0;
    public static final String FORMAT_FLAG = "FormatValue";
    public static int HMSSCAN_SDK_VALUE = 3;
    public static final String NEW_VERSION = "NewVersion";
    public static final String PARSE_RESULT = "ParseResult";
    public static final String PHOTO_MODE = "PhotoMode";
    public static final String RECT_FLAG = "RectValue";
    public static final String RETURN_BITMAP = "return_bitmap";
    public static final String SCAN_CAMERA_PERMISSION = "ScanCameraPermission";
    public static final String SCAN_LOCAL_DECODER = "localdecoder";
    public static final String SCAN_NEW_UI = "localui";
    public static final String SCAN_OFFSCEEN_FLAG = "ScanOffSceenFlag";
    public static final String SCAN_VIEWTYPE_FLAG = "ScanViewTypeFlag";
    public static final String SUPPORT_ROLLBACK = "ROLLBACK";
    public static final String TYPE_TRANS = "TransType";
    public static final String USE_APK = "USEAPK";
    public static final int VALUE_HMS_SCAN_VERSION = 3;
    public int height;
    public int width;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.huawei.hms.hmsscankit.DetailRect$a */
    public class C27470a implements Parcelable.Creator<DetailRect> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DetailRect createFromParcel(Parcel parcel) {
            return new DetailRect(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DetailRect[] newArray(int i11) {
            return new DetailRect[i11];
        }
    }

    public DetailRect() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DetailRect(int i11, int i12) {
        this.width = i11;
        this.height = i12;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
    }

    public DetailRect(Parcel parcel) {
        this.width = parcel.readInt();
        this.height = parcel.readInt();
    }
}
