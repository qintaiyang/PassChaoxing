package com.chaoxing.mobile.study.home.config.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MicroConfig implements Parcelable {
    public static final Parcelable.Creator<MicroConfig> CREATOR = new C22123a();
    private WeiServer weiSever;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class WeiServer implements Parcelable {
        public static final Parcelable.Creator<WeiServer> CREATOR = new C22122a();
        public static final int ID_1_RESOURCE = 1;
        public static final int ID_2_LIBRARY = 2;

        /* renamed from: id */
        private int f81594id;
        private String imageName;
        private String link;
        private int source;
        private String title;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.study.home.config.bean.MicroConfig$WeiServer$a */
        public class C22122a implements Parcelable.Creator<WeiServer> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public WeiServer createFromParcel(Parcel in2) {
                return new WeiServer(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public WeiServer[] newArray(int size) {
                return new WeiServer[size];
            }
        }

        public WeiServer() {
            this.f81594id = 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getId() {
            return this.f81594id;
        }

        public String getImageName() {
            return this.imageName;
        }

        public String getLink() {
            return this.link;
        }

        public int getSource() {
            return this.source;
        }

        public String getTitle() {
            return this.title;
        }

        public void setId(int id2) {
            this.f81594id = id2;
        }

        public void setImageName(String imageName) {
            this.imageName = imageName;
        }

        public void setLink(String link) {
            this.link = link;
        }

        public void setSource(int source) {
            this.source = source;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeString(this.title);
            dest.writeString(this.link);
            dest.writeString(this.imageName);
            dest.writeInt(this.f81594id);
            dest.writeInt(this.source);
        }

        public WeiServer(Parcel in2) {
            this.f81594id = 0;
            this.title = in2.readString();
            this.link = in2.readString();
            this.imageName = in2.readString();
            this.f81594id = in2.readInt();
            this.source = in2.readInt();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.config.bean.MicroConfig$a */
    public class C22123a implements Parcelable.Creator<MicroConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MicroConfig createFromParcel(Parcel in2) {
            return new MicroConfig(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MicroConfig[] newArray(int size) {
            return new MicroConfig[size];
        }
    }

    public MicroConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MicroConfig(Parcel in2) {
        this.weiSever = (WeiServer) in2.readParcelable(WeiServer.class.getClassLoader());
    }

    public WeiServer getWeiSever() {
        return this.weiSever;
    }

    public void setWeiSever(WeiServer weiSever) {
        this.weiSever = weiSever;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.weiSever, flags);
    }
}
