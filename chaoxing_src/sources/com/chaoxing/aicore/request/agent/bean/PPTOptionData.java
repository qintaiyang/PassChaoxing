package com.chaoxing.aicore.request.agent.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTOptionData implements Parcelable {
    public static final Parcelable.Creator<PPTOptionData> CREATOR = new C5886a();
    private List<PPTOption> colour;
    private List<PPTOption> suit_scene;
    private List<PPTOption> suit_style;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.bean.PPTOptionData$a */
    public class C5886a implements Parcelable.Creator<PPTOptionData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PPTOptionData createFromParcel(Parcel in2) {
            return new PPTOptionData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PPTOptionData[] newArray(int size) {
            return new PPTOptionData[size];
        }
    }

    public PPTOptionData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PPTOptionData(Parcel in2) {
        Parcelable.Creator<PPTOption> creator = PPTOption.CREATOR;
        this.colour = in2.createTypedArrayList(creator);
        this.suit_style = in2.createTypedArrayList(creator);
        this.suit_scene = in2.createTypedArrayList(creator);
    }

    public List<PPTOption> getColour() {
        return this.colour;
    }

    public List<PPTOption> getSuit_scene() {
        return this.suit_scene;
    }

    public List<PPTOption> getSuit_style() {
        return this.suit_style;
    }

    public void setColour(List<PPTOption> colour) {
        this.colour = colour;
    }

    public void setSuit_scene(List<PPTOption> suit_scene) {
        this.suit_scene = suit_scene;
    }

    public void setSuit_style(List<PPTOption> suit_style) {
        this.suit_style = suit_style;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.colour);
        dest.writeTypedList(this.suit_style);
        dest.writeTypedList(this.suit_scene);
    }
}
