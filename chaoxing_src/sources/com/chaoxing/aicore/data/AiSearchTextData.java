package com.chaoxing.aicore.data;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSearchTextData implements Parcelable {
    public static final Parcelable.Creator<AiSearchTextData> CREATOR = new C5742a();
    public Output output;
    public String request_id;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Choice implements Parcelable {
        public static final Parcelable.Creator<Choice> CREATOR = new C5738a();
        public String finish_reason;
        public Message message;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiSearchTextData$Choice$a */
        public class C5738a implements Parcelable.Creator<Choice> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Choice createFromParcel(Parcel in2) {
                return new Choice(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Choice[] newArray(int size) {
                return new Choice[size];
            }
        }

        public Choice() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Choice(Parcel in2) {
            this.message = (Message) in2.readParcelable(Message.class.getClassLoader());
            this.finish_reason = in2.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeParcelable(this.message, flags);
            dest.writeString(this.finish_reason);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Message implements Parcelable {
        public static final Parcelable.Creator<Message> CREATOR = new C5739a();
        public String content;
        public String role;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiSearchTextData$Message$a */
        public class C5739a implements Parcelable.Creator<Message> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Message createFromParcel(Parcel in2) {
                return new Message(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Message[] newArray(int size) {
                return new Message[size];
            }
        }

        public Message() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Message(Parcel in2) {
            this.content = in2.readString();
            this.role = in2.readString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeString(this.content);
            dest.writeString(this.role);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Output implements Parcelable {
        public static final Parcelable.Creator<Output> CREATOR = new C5740a();
        public List<Choice> choices;
        public SearchInfo search_info;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiSearchTextData$Output$a */
        public class C5740a implements Parcelable.Creator<Output> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Output createFromParcel(Parcel in2) {
                return new Output(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Output[] newArray(int size) {
                return new Output[size];
            }
        }

        public Output() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Output(Parcel in2) {
            this.choices = in2.createTypedArrayList(Choice.CREATOR);
            this.search_info = (SearchInfo) in2.readParcelable(SearchInfo.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeTypedList(this.choices);
            dest.writeParcelable(this.search_info, flags);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class SearchInfo implements Parcelable {
        public static final Parcelable.Creator<SearchInfo> CREATOR = new C5741a();
        public List<AiSearchTextResult> search_results;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.aicore.data.AiSearchTextData$SearchInfo$a */
        public class C5741a implements Parcelable.Creator<SearchInfo> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SearchInfo createFromParcel(Parcel in2) {
                return new SearchInfo(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SearchInfo[] newArray(int size) {
                return new SearchInfo[size];
            }
        }

        public SearchInfo() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public SearchInfo(Parcel in2) {
            this.search_results = in2.createTypedArrayList(AiSearchTextResult.CREATOR);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel dest, int flags) {
            dest.writeTypedList(this.search_results);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.data.AiSearchTextData$a */
    public class C5742a implements Parcelable.Creator<AiSearchTextData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiSearchTextData createFromParcel(Parcel in2) {
            return new AiSearchTextData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiSearchTextData[] newArray(int size) {
            return new AiSearchTextData[size];
        }
    }

    public AiSearchTextData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AiSearchTextData(Parcel in2) {
        this.output = (Output) in2.readParcelable(Output.class.getClassLoader());
        this.request_id = in2.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeParcelable(this.output, flags);
        dest.writeString(this.request_id);
    }
}
