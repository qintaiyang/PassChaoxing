package com.chaoxing.aicore.persistent.guide;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.chaoxing.aicore.data.AiPanelPPTData;
import com.chaoxing.aicore.data.AiTextToImageConfig;
import com.chaoxing.aicore.data.AiTranslationData;
import com.chaoxing.aicore.data.AiWritingType;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiChannelData implements Parcelable {
    public static final Parcelable.Creator<AiChannelData> CREATOR = new C5772a();
    public static final String channel_ppt = "13";
    public static final String channel_text_to_image = "12";
    public static final String channel_translation = "9";
    public static final String channel_writing = "6";
    private List<AiGuideCategory> guideCategories;
    private List<AiGuideQuestion> guideQuestions;
    private AiPanelPPTData pptData;
    private AiTextToImageConfig textToImageConfig;
    private AiTranslationData translationData;
    private Type type;
    private List<AiWritingType> writingTypes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.AiChannelData$a */
    public class C5772a implements Parcelable.Creator<AiChannelData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AiChannelData createFromParcel(Parcel in2) {
            return new AiChannelData(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AiChannelData[] newArray(int size) {
            return new AiChannelData[size];
        }
    }

    public AiChannelData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Type {
        guide_category,
        guide_question,
        writing,
        translation,
        text_to_image,
        ppt_create;

        public static Type create(int index) {
            Type[] typeArrValues = values();
            if (index >= 0 && index < typeArrValues.length) {
                return typeArrValues[index];
            }
            return null;
        }
    }

    public AiChannelData(Parcel in2) {
        this.guideCategories = in2.createTypedArrayList(AiGuideCategory.CREATOR);
        this.guideQuestions = in2.createTypedArrayList(AiGuideQuestion.CREATOR);
        this.writingTypes = in2.createTypedArrayList(AiWritingType.CREATOR);
        this.translationData = (AiTranslationData) in2.readParcelable(AiTranslationData.class.getClassLoader());
        this.textToImageConfig = (AiTextToImageConfig) in2.readParcelable(AiTextToImageConfig.class.getClassLoader());
        this.pptData = (AiPanelPPTData) in2.readParcelable(AiPanelPPTData.class.getClassLoader());
    }

    public static boolean isCardPanel(String channelId) {
        return TextUtils.equals(channelId, "6") || TextUtils.equals(channelId, "9") || TextUtils.equals(channelId, "12") || TextUtils.equals(channelId, "13");
    }

    public List<AiGuideCategory> getGuideCategories() {
        return this.guideCategories;
    }

    public List<AiGuideQuestion> getGuideQuestions() {
        return this.guideQuestions;
    }

    public AiPanelPPTData getPptData() {
        return this.pptData;
    }

    public AiTextToImageConfig getTextToImageConfig() {
        return this.textToImageConfig;
    }

    public AiTranslationData getTranslationData() {
        return this.translationData;
    }

    public Type getType() {
        return this.type;
    }

    public List<AiWritingType> getWritingTypes() {
        return this.writingTypes;
    }

    public void setGuideCategories(List<AiGuideCategory> guideCategories) {
        this.guideCategories = guideCategories;
    }

    public void setGuideQuestions(List<AiGuideQuestion> guideQuestions) {
        this.guideQuestions = guideQuestions;
    }

    public void setPptData(AiPanelPPTData pptData) {
        this.pptData = pptData;
    }

    public void setTextToImageConfig(AiTextToImageConfig textToImageConfig) {
        this.textToImageConfig = textToImageConfig;
    }

    public void setTranslationData(AiTranslationData translationData) {
        this.translationData = translationData;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public void setWritingTypes(List<AiWritingType> writingTypes) {
        this.writingTypes = writingTypes;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        dest.writeTypedList(this.guideCategories);
        dest.writeTypedList(this.guideQuestions);
        dest.writeTypedList(this.writingTypes);
        dest.writeParcelable(this.translationData, flags);
        dest.writeParcelable(this.textToImageConfig, flags);
        dest.writeParcelable(this.pptData, flags);
    }
}
