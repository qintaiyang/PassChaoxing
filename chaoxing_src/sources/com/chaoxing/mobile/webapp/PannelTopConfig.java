package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class PannelTopConfig implements Parcelable {
    public static final Parcelable.Creator<PannelTopConfig> CREATOR = new C22860a();
    private int showA;
    private int showAudio;
    private int showCamera;
    private int showOl;
    private ArrayList<PannelTopBntInfo> topBntInfos;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.PannelTopConfig$a */
    public class C22860a implements Parcelable.Creator<PannelTopConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PannelTopConfig createFromParcel(Parcel in2) {
            return new PannelTopConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PannelTopConfig[] newArray(int size) {
            return new PannelTopConfig[size];
        }
    }

    public PannelTopConfig(Parcel in2) {
        this.showAudio = in2.readInt();
        this.showCamera = in2.readInt();
        this.showOl = in2.readInt();
        this.showA = in2.readInt();
        this.topBntInfos = in2.createTypedArrayList(PannelTopBntInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getShowA() {
        return this.showA;
    }

    public int getShowAudio() {
        return this.showAudio;
    }

    public int getShowCamera() {
        return this.showCamera;
    }

    public int getShowOl() {
        return this.showOl;
    }

    public ArrayList<PannelTopBntInfo> getTopBntInfos() {
        return this.topBntInfos;
    }

    public void setShowA(int showA) {
        this.showA = showA;
    }

    public void setShowAudio(int showAudio) {
        this.showAudio = showAudio;
    }

    public void setShowCamera(int showCamera) {
        this.showCamera = showCamera;
    }

    public void setShowOl(int showOl) {
        this.showOl = showOl;
    }

    public void setTopBntInfos(ArrayList<PannelTopBntInfo> topBntInfos) {
        this.topBntInfos = topBntInfos;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.showAudio);
        dest.writeInt(this.showCamera);
        dest.writeInt(this.showOl);
        dest.writeInt(this.showA);
        dest.writeTypedList(this.topBntInfos);
    }

    public PannelTopConfig() {
    }

    public PannelTopConfig(int showAudio, int showCamera, int showOl, int showA, ArrayList topBntInfos) {
        this.showAudio = showAudio;
        this.showCamera = showCamera;
        this.showOl = showOl;
        this.showA = showA;
        this.topBntInfos = topBntInfos;
    }
}
