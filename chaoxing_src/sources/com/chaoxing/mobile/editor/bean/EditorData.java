package com.chaoxing.mobile.editor.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.attachment.Attachment;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditorData implements Parcelable {
    public static final Parcelable.Creator<EditorData> CREATOR = new C12148b();
    private String additionCoopResource;
    private String attachTitles;
    private ArrayList<Attachment> attachmentList;
    private String attachmentListStr;
    private String content;
    private String coopResource;
    private String describe;

    /* renamed from: id */
    private String f41841id;
    private ArrayList<String> imgList;
    private String noteContent;
    private String resultData;
    private String text;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.bean.EditorData$a */
    public class C12147a extends C2815a<ArrayList<Attachment>> {
        public C12147a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.bean.EditorData$b */
    public class C12148b implements Parcelable.Creator<EditorData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public EditorData createFromParcel(Parcel source) {
            return new EditorData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public EditorData[] newArray(int size) {
            return new EditorData[size];
        }
    }

    public EditorData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setAttachmentList(ArrayList<Attachment> attachmentList) {
        this.attachmentListStr = null;
        this.attachmentList = attachmentList;
    }

    public void setAttachmentListStr(String attachmentListStr) {
        this.attachmentList = null;
        this.attachmentListStr = attachmentListStr;
    }

    public EditorData(Parcel in2) {
        this.f41841id = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.describe = in2.readString();
        this.imgList = in2.createStringArrayList();
        this.attachmentList = in2.createTypedArrayList(Attachment.CREATOR);
        this.attachmentListStr = in2.readString();
        this.noteContent = in2.readString();
        this.text = in2.readString();
        this.attachTitles = in2.readString();
        this.coopResource = in2.readString();
        this.resultData = in2.readString();
        this.additionCoopResource = in2.readString();
    }

    public String getAdditionCoopResource() {
        return this.additionCoopResource;
    }

    public String getAttachTitles() {
        return this.attachTitles;
    }

    public ArrayList<Attachment> getAttachmentList() {
        if (this.attachmentList == null && !C26117w.m106867s(this.attachmentListStr)) {
            try {
                this.attachmentList = (ArrayList) C41243d.m166798a().m107936s(this.attachmentListStr, new C12147a().m2969g());
            } catch (Exception unused) {
                return null;
            }
        }
        return this.attachmentList;
    }

    public String getAttachmentListStr() {
        if (C26117w.m106867s(this.attachmentListStr) && this.attachmentList != null) {
            this.attachmentListStr = C41243d.m166798a().m107913D(this.attachmentList);
        }
        return this.attachmentListStr;
    }

    public String getContent() {
        return TextUtils.isEmpty(this.content) ? "" : this.content;
    }

    public String getCoopResource() {
        return this.coopResource;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getId() {
        return this.f41841id;
    }

    public ArrayList<String> getImgList() {
        return this.imgList;
    }

    public String getNoteContent() {
        return this.noteContent;
    }

    public String getResultData() {
        return this.resultData;
    }

    public String getText() {
        return this.text;
    }

    public String getTitle() {
        return TextUtils.isEmpty(this.title) ? "" : this.title;
    }

    public void setAdditionCoopResource(String additionCoopResource) {
        this.additionCoopResource = additionCoopResource;
    }

    public void setAttachTitles(String attachTitles) {
        this.attachTitles = attachTitles;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCoopResource(String coopResource) {
        this.coopResource = coopResource;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public void setId(String id2) {
        this.f41841id = id2;
    }

    public void setImgList(ArrayList<String> imgList) {
        this.imgList = imgList;
    }

    public void setNoteContent(String noteContent) {
        this.noteContent = noteContent;
    }

    public void setResultData(String resultData) {
        this.resultData = resultData;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f41841id);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeString(this.describe);
        dest.writeStringList(this.imgList);
        dest.writeTypedList(this.attachmentList);
        dest.writeString(this.attachmentListStr);
        dest.writeString(this.noteContent);
        dest.writeString(this.text);
        dest.writeString(this.attachTitles);
        dest.writeString(this.coopResource);
        dest.writeString(this.resultData);
        dest.writeString(this.additionCoopResource);
    }
}
