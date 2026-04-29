package com.chaoxing.imageeditlibrary;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.imageeditlibrary.editimage.view.BottomItem;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EditorParams implements Parcelable {
    public static final Parcelable.Creator<EditorParams> CREATOR = new C7488a();
    private String backgroundColor;
    private int compressQuality;
    private String coverColor;
    private Uri imageUri;
    private boolean insertGallery;
    private ArrayList<BottomItem> menuList;
    private String outputPath;
    private int outputType;
    private boolean showCancelDialog;
    private int showMenu;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.imageeditlibrary.EditorParams$a */
    public class C7488a implements Parcelable.Creator<EditorParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditorParams createFromParcel(Parcel parcel) {
            return new EditorParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditorParams[] newArray(int i11) {
            return new EditorParams[i11];
        }
    }

    public EditorParams() {
        this.insertGallery = true;
        this.showCancelDialog = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBackgroundColor() {
        return this.backgroundColor;
    }

    public int getCompressQuality() {
        return this.compressQuality;
    }

    public String getCoverColor() {
        return this.coverColor;
    }

    public Uri getImageUri() {
        return this.imageUri;
    }

    public ArrayList<BottomItem> getMenuList() {
        return this.menuList;
    }

    public String getOutputPath() {
        return this.outputPath;
    }

    public int getOutputType() {
        return this.outputType;
    }

    public int getShowMenu() {
        return this.showMenu;
    }

    public boolean isInsertGallery() {
        return this.insertGallery;
    }

    public boolean isShowCancelDialog() {
        return this.showCancelDialog;
    }

    public void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public void setCompressQuality(int i11) {
        this.compressQuality = i11;
    }

    public void setCoverColor(String str) {
        this.coverColor = str;
    }

    public void setImageUri(Uri uri) {
        this.imageUri = uri;
    }

    public void setInsertGallery(boolean z11) {
        this.insertGallery = z11;
    }

    public void setMenuList(ArrayList<BottomItem> arrayList) {
        this.menuList = arrayList;
    }

    public void setOutputPath(String str) {
        this.outputPath = str;
    }

    public void setOutputType(int i11) {
        this.outputType = i11;
    }

    public void setShowCancelDialog(boolean z11) {
        this.showCancelDialog = z11;
    }

    public void setShowMenu(int i11) {
        this.showMenu = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.imageUri, i11);
        parcel.writeString(this.outputPath);
        parcel.writeInt(this.outputType);
        parcel.writeInt(this.compressQuality);
        parcel.writeInt(this.showMenu);
        parcel.writeTypedList(this.menuList);
        parcel.writeString(this.backgroundColor);
        parcel.writeString(this.coverColor);
        parcel.writeByte(this.insertGallery ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showCancelDialog ? (byte) 1 : (byte) 0);
    }

    public EditorParams(Parcel parcel) {
        this.insertGallery = true;
        this.showCancelDialog = true;
        this.imageUri = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.outputPath = parcel.readString();
        this.outputType = parcel.readInt();
        this.compressQuality = parcel.readInt();
        this.showMenu = parcel.readInt();
        this.menuList = parcel.createTypedArrayList(BottomItem.CREATOR);
        this.backgroundColor = parcel.readString();
        this.coverColor = parcel.readString();
        this.insertGallery = parcel.readByte() != 0;
        this.showCancelDialog = parcel.readByte() != 0;
    }
}
