package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTTemplateData implements Parcelable {
    public static final Parcelable.Creator<PPTTemplateData> CREATOR = new C5890a();
    private List<PPTTemplate> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTTemplateData$a */
    public class C5890a implements Parcelable.Creator<PPTTemplateData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTTemplateData createFromParcel(Parcel in2) {
            return new PPTTemplateData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTTemplateData[] newArray(int size) {
            return new PPTTemplateData[size];
        }
    }

    public PPTTemplateData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTTemplateData(Parcel in2) {
        this.list = in2.createTypedArrayList(PPTTemplate.CREATOR);
    }

    public List<PPTTemplate> getList() {
        return this.list;
    }

    public void setList(List<PPTTemplate> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
