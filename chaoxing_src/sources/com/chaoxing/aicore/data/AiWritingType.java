package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiWritingType implements Parcelable {
    public static final Parcelable.Creator<AiWritingType> CREATOR = new C5747a();
    private String hint;

    /* renamed from: id */
    private String f16991id;
    private transient boolean isSelected;
    private List<AiWritingRequire> requires;
    private String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiWritingType$a */
    public class C5747a implements Parcelable.Creator<AiWritingType> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiWritingType createFromParcel(Parcel in2) {
            return new AiWritingType(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiWritingType[] newArray(int size) {
            return new AiWritingType[size];
        }
    }

    public AiWritingType() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiWritingType(Parcel in2) {
        this.f16991id = in2.readString();
        this.type = in2.readString();
        this.hint = in2.readString();
        this.requires = in2.createTypedArrayList(AiWritingRequire.CREATOR);
    }

    public String getHint() {
        return this.hint;
    }

    public String getId() {
        return this.f16991id;
    }

    public List<AiWritingRequire> getRequires() {
        return this.requires;
    }

    public String getType() {
        return this.type;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }

    public void setId(String id2) {
        this.f16991id = id2;
    }

    public void setRequires(List<AiWritingRequire> requires) {
        this.requires = requires;
    }

    public void setSelected(boolean selected) {
        this.isSelected = selected;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.f16991id);
        dest.writeString(this.type);
        dest.writeString(this.hint);
        dest.writeTypedList(this.requires);
    }
}
