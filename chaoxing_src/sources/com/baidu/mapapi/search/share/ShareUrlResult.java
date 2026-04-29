package com.baidu.mapapi.search.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.search.core.SearchResult;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShareUrlResult extends SearchResult implements Parcelable {
    public static final Parcelable.Creator<ShareUrlResult> CREATOR = new C4948a();

    /* renamed from: a */
    private String f13693a;

    /* renamed from: b */
    private int f13694b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.share.ShareUrlResult$a */
    public static class C4948a implements Parcelable.Creator<ShareUrlResult> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareUrlResult createFromParcel(Parcel parcel) {
            return new ShareUrlResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ShareUrlResult[] newArray(int i11) {
            return new ShareUrlResult[i11];
        }
    }

    public ShareUrlResult() {
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ShareUrlResult(Parcel parcel) {
        this.f13693a = parcel.readString();
        this.f13694b = parcel.readInt();
    }

    public String getUrl() {
        return this.f13693a;
    }

    public void setType(int i11) {
        this.f13694b = i11;
    }

    public void setUrl(String str) {
        this.f13693a = str;
    }

    @Override // com.baidu.mapapi.search.core.SearchResult, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13693a);
        parcel.writeInt(this.f13694b);
    }
}
