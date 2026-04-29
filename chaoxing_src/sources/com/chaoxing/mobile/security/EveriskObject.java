package com.chaoxing.mobile.security;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class EveriskObject implements Parcelable {
    public static final Parcelable.Creator<EveriskObject> CREATOR = new C21902a();
    private NameValuePairsObject nameValuePairs;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class NameValuePairsObject implements Parcelable {
        public static final Parcelable.Creator<NameValuePairsObject> CREATOR = new C21901a();
        private String action;
        private String body;
        private String protolType;
        private String title;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.security.EveriskObject$NameValuePairsObject$a */
        public class C21901a implements Parcelable.Creator<NameValuePairsObject> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public NameValuePairsObject createFromParcel(Parcel in2) {
                return new NameValuePairsObject(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public NameValuePairsObject[] newArray(int size) {
                return new NameValuePairsObject[size];
            }
        }

        public NameValuePairsObject() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public NameValuePairsObject(Parcel in2) {
            this.title = in2.readString();
            this.body = in2.readString();
            this.action = in2.readString();
            this.protolType = in2.readString();
        }

        public String getAction() {
            return this.action;
        }

        public String getBody() {
            return this.body;
        }

        public String getProtolType() {
            return this.protolType;
        }

        public String getTitle() {
            return this.title;
        }

        public void setAction(String action) {
            this.action = action;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public void setProtolType(String protolType) {
            this.protolType = protolType;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.title);
            dest.writeString(this.body);
            dest.writeString(this.action);
            dest.writeString(this.protolType);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.security.EveriskObject$a */
    public class C21902a implements Parcelable.Creator<EveriskObject> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EveriskObject createFromParcel(Parcel in2) {
            return new EveriskObject(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EveriskObject[] newArray(int size) {
            return new EveriskObject[size];
        }
    }

    public EveriskObject() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public EveriskObject(Parcel in2) {
        this.nameValuePairs = (NameValuePairsObject) in2.readParcelable(NameValuePairsObject.class.getClassLoader());
    }

    public NameValuePairsObject getNameValuePairs() {
        return this.nameValuePairs;
    }

    public void setNameValuePairs(NameValuePairsObject nameValuePairs) {
        this.nameValuePairs = nameValuePairs;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.nameValuePairs, flags);
    }
}
