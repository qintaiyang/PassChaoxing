package com.chaoxing.mobile.course.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import com.meizu.cloud.pushsdk.constants.PushConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherFolderResource implements Parcelable {
    public static final Parcelable.Creator<TeacherFolderResource> CREATOR = new C11551a();
    private Object data;
    private String description;

    /* renamed from: id */
    private String f39531id;
    private boolean isSelected;
    private String name;
    private String parentId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.bean.TeacherFolderResource$a */
    public class C11551a implements Parcelable.Creator<TeacherFolderResource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TeacherFolderResource createFromParcel(Parcel in2) {
            return new TeacherFolderResource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TeacherFolderResource[] newArray(int size) {
            return new TeacherFolderResource[size];
        }
    }

    public TeacherFolderResource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TeacherFolderResource(Parcel in2) {
        this.f39531id = in2.readString();
        this.name = in2.readString();
        this.description = in2.readString();
        this.parentId = in2.readString();
        this.isSelected = in2.readByte() != 0;
    }

    public Object getData() {
        return this.data;
    }

    public String getDescription() {
        return this.description;
    }

    public String getId() {
        return this.f39531id;
    }

    public String getIsOpen() {
        if (C26117w.m106867s(this.f39531id)) {
            return null;
        }
        if ("public".equals(this.f39531id)) {
            return "0";
        }
        if ("share".equals(this.f39531id)) {
            return "-1";
        }
        if (PushConstants.MZ_PUSH_MESSAGE_METHOD_ACTION_PRIVATE.equals(this.f39531id)) {
            return "-2";
        }
        return null;
    }

    public String getName() {
        String str = this.name;
        return str == null ? "" : str;
    }

    public String getParentId() {
        return this.parentId;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(String id2) {
        this.f39531id = id2;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParentId(String parentId) {
        this.parentId = parentId;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f39531id);
        parcel.writeString(this.name);
        parcel.writeString(this.description);
        parcel.writeString(this.parentId);
        parcel.writeByte(this.isSelected ? (byte) 1 : (byte) 0);
    }
}
