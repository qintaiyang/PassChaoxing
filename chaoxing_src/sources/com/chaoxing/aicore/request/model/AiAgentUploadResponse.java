package com.chaoxing.aicore.request.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentUploadResponse implements Parcelable {
    public static final Parcelable.Creator<AiAgentUploadResponse> CREATOR = new C5918a();
    private int code;
    private Data data;
    private String msg;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Data implements Parcelable {
        public static final Parcelable.Creator<Data> CREATOR = new C5917a();
        private String file_id;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.request.model.AiAgentUploadResponse$Data$a */
        public class C5917a implements Parcelable.Creator<Data> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Data createFromParcel(Parcel in2) {
                return new Data(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Data[] newArray(int size) {
                return new Data[size];
            }
        }

        public Data() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Data(Parcel in2) {
            this.file_id = in2.readString();
        }

        public String getFile_id() {
            return this.file_id;
        }

        public void setFile_id(String file_id) {
            this.file_id = file_id;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeString(this.file_id);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.model.AiAgentUploadResponse$a */
    public class C5918a implements Parcelable.Creator<AiAgentUploadResponse> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiAgentUploadResponse createFromParcel(Parcel in2) {
            return new AiAgentUploadResponse(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiAgentUploadResponse[] newArray(int size) {
            return new AiAgentUploadResponse[size];
        }
    }

    public AiAgentUploadResponse() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiAgentUploadResponse(Parcel in2) {
        this.code = in2.readInt();
        this.msg = in2.readString();
        this.data = (Data) in2.readParcelable(Data.class.getClassLoader());
    }

    public int getCode() {
        return this.code;
    }

    public Data getData() {
        return this.data;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeInt(this.code);
        dest.writeString(this.msg);
        dest.writeParcelable(this.data, flags);
    }
}
