package com.chaoxing.aicore.platform.robot.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RobotRefSource implements Parcelable {
    public static final Parcelable.Creator<RobotRefSource> CREATOR = new C5857a();
    private String content;
    private String documentName;
    private String fileId;
    private String relevancy;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.platform.robot.model.RobotRefSource$a */
    public class C5857a implements Parcelable.Creator<RobotRefSource> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RobotRefSource createFromParcel(Parcel in2) {
            return new RobotRefSource(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RobotRefSource[] newArray(int size) {
            return new RobotRefSource[size];
        }
    }

    public RobotRefSource() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RobotRefSource(Parcel in2) {
        this.fileId = in2.readString();
        this.documentName = in2.readString();
        this.content = in2.readString();
        this.relevancy = in2.readString();
    }

    public String getContent() {
        return this.content;
    }

    public String getDocumentName() {
        return this.documentName;
    }

    public String getFileId() {
        return this.fileId;
    }

    public String getRelevancy() {
        return this.relevancy;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public void setFileId(String fileId) {
        this.fileId = fileId;
    }

    public void setRelevancy(String relevancy) {
        this.relevancy = relevancy;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeString(this.fileId);
        dest.writeString(this.documentName);
        dest.writeString(this.content);
        dest.writeString(this.relevancy);
    }
}
