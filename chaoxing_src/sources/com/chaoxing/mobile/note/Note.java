package com.chaoxing.mobile.note;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttNote;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.util.C22765e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class Note implements Parcelable, Comparable<Note> {
    private long _id;
    private int action;
    private String additionCoopResource;
    private String attachTitles;
    private ArrayList<Attachment> attachment;
    private String attachments;
    private int category;
    private String cid;
    private String content;
    private String coopResource;
    private long createTime;
    private int delete;
    private String draftCid;
    private int editStatus;
    private EditorData editorData;
    private String editorId;
    private String extension;
    private String hejiCid;
    private int hejiLevel;
    private ArrayList<NoteImage> imgs;
    private String imgsStr;
    private int isCover;
    private int isNewNote;
    private int isNormalSave;
    private int isRtf;
    private int isSync;
    private String note_uuid;
    private String notebookCid;
    private int picture_uploaded;
    private String readStatisticUrl;
    private String relationId;
    private String resourcesId;
    private int resourcesType;
    private String resultData;
    private String shareUrl;
    private double sort;
    private String tag;
    private Attachment tempAttachment;
    private String tempAttachment_str;
    private String textContent;
    private String title;

    /* renamed from: top, reason: collision with root package name */
    private int f152684top;
    private String transInfo;
    private int type;
    private long updateTime;
    private String userId;
    private int version;
    public static final Pattern IMAGE_PATTEN = Pattern.compile("\\（№♂◎┟ξψ┽(\\w|-){32,39}(\\.\\w{2,4})?\\）");
    public static final Parcelable.Creator<Note> CREATOR = new C17282d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.Note$a */
    public class C17279a extends C2815a<Attachment> {
        public C17279a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.Note$b */
    public class C17280b extends C2815a<ArrayList<Attachment>> {
        public C17280b() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.Note$c */
    public class C17281c extends C2815a<ArrayList<Attachment>> {
        public C17281c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.Note$d */
    public class C17282d implements Parcelable.Creator<Note> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Note createFromParcel(Parcel source) {
            return new Note(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Note[] newArray(int size) {
            return new Note[size];
        }
    }

    public Note() {
        this.f152684top = 0;
        this.type = 0;
        this.version = 0;
        this.editStatus = 0;
        this.picture_uploaded = 1;
        this.hejiLevel = 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void setAttachment2(ArrayList<Attachment> attachment) {
        AttNote att_note;
        this.attachments = null;
        this.attachment = attachment;
        if (attachment != null) {
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next != null && (att_note = next.getAtt_note()) != null) {
                    String contentTxt = att_note.getContentTxt();
                    if (!TextUtils.isEmpty(contentTxt) && contentTxt.length() > 50) {
                        att_note.setContentTxt(contentTxt.substring(0, 48));
                    }
                }
            }
        }
    }

    public void setAttachments(String attachments) {
        this.attachment = null;
        this.attachments = attachments;
    }

    public void setTempAttachment(Attachment tempAttachment) {
        this.tempAttachment_str = null;
        this.tempAttachment = tempAttachment;
    }

    public void setTempAttachment_str(String tempAttachment_str) {
        this.tempAttachment = null;
        this.tempAttachment_str = tempAttachment_str;
    }

    @Override // java.lang.Comparable
    public int compareTo(Note another) {
        int i11 = this.f152684top;
        return i11 == another.f152684top ? sortExcludeTop(another) : i11 == 1 ? -1 : 1;
    }

    public boolean equals(Object o11) {
        String strM107913D;
        String strM107913D2 = "";
        if (this == o11) {
            return true;
        }
        if (o11 != null && getClass() == o11.getClass()) {
            Note note = (Note) o11;
            if (this.f152684top != note.f152684top || this.transInfo != note.transInfo || this.category != note.category || this.resourcesType != note.resourcesType || this.resourcesId != note.resourcesId || this.extension != note.extension || this.isNormalSave != note.isNormalSave || this.editStatus != note.editStatus || Double.compare(note.sort, this.sort) != 0) {
                return false;
            }
            String str = this.cid;
            if (str == null ? note.cid != null : !str.equals(note.cid)) {
                return false;
            }
            String str2 = this.coopResource;
            if (str2 == null ? note.coopResource != null : !str2.equals(note.coopResource)) {
                return false;
            }
            String str3 = this.notebookCid;
            if (str3 == null ? note.notebookCid != null : !str3.equals(note.notebookCid)) {
                return false;
            }
            String str4 = this.hejiCid;
            if (str4 == null ? note.hejiCid != null : !str4.equals(note.hejiCid)) {
                return false;
            }
            String str5 = this.title;
            if (str5 == null ? note.title != null : !str5.equals(note.title)) {
                return false;
            }
            String str6 = this.content;
            if (str6 == null ? note.content != null : !str6.equals(note.content)) {
                return false;
            }
            if (TextUtils.isEmpty(this.tempAttachment_str) && this.tempAttachment != null) {
                try {
                    setTempAttachment_str(C41243d.m166798a().m107913D(this.tempAttachment));
                } catch (Exception unused) {
                }
            }
            if (TextUtils.isEmpty(note.tempAttachment_str) && note.tempAttachment != null) {
                try {
                    note.setTempAttachment_str(C41243d.m166798a().m107913D(note.tempAttachment));
                } catch (Exception unused2) {
                }
            }
            if (!TextUtils.equals(this.tempAttachment_str, note.tempAttachment_str)) {
                return false;
            }
            EditorData editorData = getEditorData();
            EditorData editorData2 = note.editorData;
            if (editorData != null && editorData2 != null && !TextUtils.equals(editorData.getContent(), editorData2.getContent())) {
                return false;
            }
            ArrayList<Attachment> arrayList = this.attachment;
            if (arrayList == null && note.attachment == null) {
                return true;
            }
            if (arrayList != null && note.attachment != null) {
                try {
                    strM107913D = C41243d.m166798a().m107913D(this.attachment);
                } catch (Exception unused3) {
                    strM107913D = "";
                }
                try {
                    strM107913D2 = C41243d.m166798a().m107913D(note.attachment);
                } catch (Exception unused4) {
                }
                return strM107913D.equals(strM107913D2);
            }
        }
        return false;
    }

    public int getAction() {
        return this.action;
    }

    public String getAdditionCoopResource() {
        return this.additionCoopResource;
    }

    public ArrayList<NoteImage> getAllImgsFromContent(Context context) {
        ContentItems contentItems = new ContentItems(context);
        contentItems.setContentText(this.content);
        return contentItems.getAllNoteImages();
    }

    public String getAttachTitles() {
        return this.attachTitles;
    }

    public Attachment getAttachment0() {
        ArrayList<Attachment> arrayList = this.attachment;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return this.attachment.get(0);
    }

    public ArrayList<Attachment> getAttachment2() {
        if (this.attachment == null && !TextUtils.isEmpty(this.attachments)) {
            try {
                this.attachment = (ArrayList) C41243d.m166798a().m107936s(this.attachments, new C17281c().m2969g());
            } catch (Exception unused) {
            }
        }
        return this.attachment;
    }

    public String getAttachments() {
        ArrayList<Attachment> arrayList;
        if (TextUtils.isEmpty(this.attachments) && (arrayList = this.attachment) != null && !arrayList.isEmpty()) {
            try {
                this.attachments = C41243d.m166798a().m107913D(this.attachment);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return this.attachments;
    }

    public int getCategory() {
        return this.category;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public String getCoopResource() {
        return this.coopResource;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public int getDelete() {
        return this.delete;
    }

    public String getDraftCid() {
        return this.draftCid;
    }

    public int getEditStatus() {
        return this.editStatus;
    }

    public EditorData getEditorData() {
        if (this.editorData == null && !TextUtils.isEmpty(this.editorId)) {
            this.editorData = C40307a.m163722p().mo63335d(this.editorId, this.editStatus == 5);
        }
        return this.editorData;
    }

    public String getEditorId() {
        return this.editorId;
    }

    public String getExtension() {
        return this.extension;
    }

    public String getHejiCid() {
        return this.hejiCid;
    }

    public int getHejiLevel() {
        return this.hejiLevel;
    }

    public int getImageCount() {
        ArrayList<NoteImage> arrayList = this.imgs;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    public ArrayList<NoteImage> getImgs() {
        return this.imgs;
    }

    public String getImgsStr() {
        return this.imgsStr;
    }

    public int getIsCover() {
        return this.isCover;
    }

    public int getIsNewNote() {
        return this.isNewNote;
    }

    public int getIsNormalSave() {
        return this.isNormalSave;
    }

    public int getIsRtf() {
        return this.isRtf;
    }

    public int getIsSync() {
        return this.isSync;
    }

    public String getNoteTitle(Context context) {
        if (!TextUtils.isEmpty(this.title)) {
            return this.title;
        }
        if (!TextUtils.isEmpty(this.content)) {
            ContentItems contentItems = new ContentItems(context);
            contentItems.setContentText(this.content);
            String strCreateTitle = contentItems.createTitle();
            if (!TextUtils.isEmpty(strCreateTitle)) {
                return strCreateTitle;
            }
        }
        ArrayList<Attachment> arrayList = this.attachment;
        if (arrayList == null || arrayList.isEmpty()) {
            return "";
        }
        Iterator<Attachment> it = this.attachment.iterator();
        while (it.hasNext()) {
            if (it.next().getAtt_red_packet() == null) {
                return "[附件]";
            }
        }
        return "[红包]";
    }

    public String getNote_uuid() {
        return this.note_uuid;
    }

    public String getNotebookCid() {
        return this.notebookCid;
    }

    public int getPicture_uploaded() {
        return this.picture_uploaded;
    }

    public String getReadStatisticUrl() {
        return this.readStatisticUrl;
    }

    public String getRelationId() {
        return this.relationId;
    }

    public String getResourcesId() {
        return this.resourcesId;
    }

    public int getResourcesType() {
        return this.resourcesType;
    }

    public String getResultData() {
        return this.resultData;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public double getSort() {
        return this.sort;
    }

    public String getTag() {
        return this.tag;
    }

    public Attachment getTempAttachment() {
        if (this.tempAttachment == null && !TextUtils.isEmpty(this.tempAttachment_str)) {
            try {
                this.tempAttachment = (Attachment) C41243d.m166798a().m107936s(this.tempAttachment_str, new C17279a().m2969g());
            } catch (Exception unused) {
            }
        }
        return this.tempAttachment;
    }

    public String getTempAttachment_str() {
        if (this.tempAttachment != null) {
            try {
                this.tempAttachment_str = C41243d.m166798a().m107913D(this.tempAttachment);
            } catch (Exception unused) {
            }
        }
        return this.tempAttachment_str;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTop() {
        return this.f152684top;
    }

    public String getTransInfo() {
        return this.transInfo;
    }

    public int getType() {
        return this.type;
    }

    public long getUpdateTime() {
        if (this.updateTime == 0) {
            this.updateTime = this.createTime;
        }
        return this.updateTime;
    }

    public String getUserId() {
        return this.userId;
    }

    public int getVersion() {
        return this.version;
    }

    public long get_id() {
        return this._id;
    }

    public int hashCode() {
        String str = this.cid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.notebookCid;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.hejiCid;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.title;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.content;
        int iHashCode5 = ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.f152684top;
        long jDoubleToLongBits = Double.doubleToLongBits(this.sort);
        int i11 = ((iHashCode5 * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        ArrayList<Attachment> arrayList = this.attachment;
        return i11 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public boolean isCooperate() {
        if (!TextUtils.isEmpty(this.extension)) {
            try {
                return new JSONObject(this.extension).optBoolean(NewCommonHtmlEditorFragment.f25582e2);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        return false;
    }

    public boolean isCooperateNote() {
        if (TextUtils.isEmpty(this.extension)) {
            return false;
        }
        try {
            return new JSONObject(this.extension).optInt("cooperateVersion") > 0;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    public void setAction(int action) {
        this.action = action;
    }

    public void setAdditionCoopResource(String additionCoopResource) {
        this.additionCoopResource = additionCoopResource;
    }

    public void setAttachTitles(String attachTitles) {
        this.attachTitles = attachTitles;
    }

    public void setAttachment0(Attachment attachment0) {
        if (this.attachment == null) {
            this.attachment = new ArrayList<>();
        }
        if (!this.attachment.isEmpty()) {
            this.attachment.remove(0);
        }
        this.attachment.add(0, attachment0);
    }

    public void setCategory(int category) {
        this.category = category;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCoopResource(String coopResource) {
        this.coopResource = coopResource;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setDelete(int delete) {
        this.delete = delete;
    }

    public void setDraftCid(String draftCid) {
        this.draftCid = draftCid;
    }

    public void setEditStatus(int editStatus) {
        this.editStatus = editStatus;
    }

    public void setEditorData(EditorData editorData) {
        this.editorData = editorData;
        if (editorData != null) {
            this.editorId = editorData.getId();
        }
    }

    public void setEditorId(String editorId) {
        this.editorId = editorId;
    }

    public void setExtension(String extension) {
        this.extension = extension;
    }

    public void setHejiCid(String hejiCid) {
        this.hejiCid = hejiCid;
    }

    public void setHejiLevel(int hejiLevel) {
        this.hejiLevel = hejiLevel;
    }

    public void setImgs(ArrayList<NoteImage> imgs) {
        this.imgs = imgs;
    }

    public void setImgsStr(String imgsStr) {
        this.imgsStr = imgsStr;
    }

    public void setIsCover(int isCover) {
        this.isCover = isCover;
    }

    public void setIsNewNote(int isNewNote) {
        this.isNewNote = isNewNote;
    }

    public void setIsNormalSave(int isNormalSave) {
        this.isNormalSave = isNormalSave;
    }

    public void setIsRtf(int isRtf) {
        this.isRtf = isRtf;
    }

    public void setIsSync(int isSync) {
        this.isSync = isSync;
    }

    public void setNote_uuid(String note_uuid) {
        this.note_uuid = note_uuid;
    }

    public void setNotebookCid(String notebookCid) {
        this.notebookCid = notebookCid;
    }

    public void setPicture_uploaded(int picture_uploaded) {
        this.picture_uploaded = picture_uploaded;
    }

    public void setReadStatisticUrl(String readStatisticUrl) {
        this.readStatisticUrl = readStatisticUrl;
    }

    public void setRelationId(String relationId) {
        this.relationId = relationId;
    }

    public void setResourcesId(String resourcesId) {
        this.resourcesId = resourcesId;
    }

    public void setResourcesType(int resourcesType) {
        this.resourcesType = resourcesType;
    }

    public void setResultData(String resultData) {
        this.resultData = resultData;
    }

    public void setShareUrl(String shareUrl) {
        this.shareUrl = shareUrl;
    }

    public void setSort(double sort) {
        this.sort = sort;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setTop(int top2) {
        this.f152684top = top2;
    }

    public void setTransInfo(String transInfo) {
        this.transInfo = transInfo;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setUpdateTime(long updateTime) {
        this.updateTime = updateTime;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public void set_id(long _id) {
        this._id = _id;
    }

    public int sortExcludeTop(Note another) {
        double d11 = this.sort;
        double d12 = another.sort;
        if (d11 != d12) {
            return d11 > d12 ? 1 : -1;
        }
        long j11 = this.updateTime;
        long j12 = another.updateTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 > j12 ? -1 : 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeString(this.notebookCid);
        dest.writeString(this.title);
        dest.writeString(this.content);
        dest.writeLong(this.createTime);
        dest.writeLong(this.updateTime);
        dest.writeTypedList(this.imgs);
        dest.writeString(this.imgsStr);
        dest.writeInt(this.f152684top);
        dest.writeInt(this.type);
        dest.writeDouble(this.sort);
        dest.writeInt(this.version);
        dest.writeInt(this.editStatus);
        dest.writeTypedList(this.attachment);
        dest.writeString(this.shareUrl);
        dest.writeString(this.attachments);
        dest.writeInt(this.picture_uploaded);
        dest.writeParcelable(this.tempAttachment, flags);
        dest.writeString(this.tempAttachment_str);
        dest.writeString(this.relationId);
        dest.writeString(this.tag);
        dest.writeString(this.editorId);
        dest.writeParcelable(this.editorData, flags);
        dest.writeInt(this.isRtf);
        dest.writeInt(this.action);
        dest.writeInt(this.isNormalSave);
        dest.writeInt(this.resourcesType);
        dest.writeString(this.resourcesId);
        dest.writeString(this.extension);
        dest.writeString(this.note_uuid);
        dest.writeInt(this.delete);
        dest.writeInt(this.isSync);
        dest.writeInt(this.category);
        dest.writeString(this.draftCid);
        dest.writeString(this.readStatisticUrl);
        dest.writeString(this.transInfo);
        dest.writeString(this.attachTitles);
        dest.writeString(this.textContent);
        dest.writeString(this.hejiCid);
        dest.writeString(this.coopResource);
        dest.writeInt(this.isNewNote);
        dest.writeInt(this.isCover);
        dest.writeString(this.resultData);
        dest.writeString(this.additionCoopResource);
        dest.writeLong(this._id);
        dest.writeInt(this.hejiLevel);
    }

    public Object clone() {
        return C22765e0.m91329a(this);
    }

    public ArrayList<Attachment> getAttachment() {
        if (getEditorData() != null) {
            return this.editorData.getAttachmentList();
        }
        if (this.attachment == null && !TextUtils.isEmpty(this.attachments)) {
            try {
                this.attachment = (ArrayList) C41243d.m166798a().m107936s(this.attachments, new C17280b().m2969g());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return this.attachment;
    }

    public void setAttachment(ArrayList<Attachment> attachment) {
        AttNote att_note;
        if (getEditorData() != null) {
            this.editorData.setAttachmentList(attachment);
        }
        this.attachments = null;
        this.attachment = attachment;
        if (attachment != null) {
            Iterator<Attachment> it = attachment.iterator();
            while (it.hasNext()) {
                Attachment next = it.next();
                if (next != null && (att_note = next.getAtt_note()) != null) {
                    String contentTxt = att_note.getContentTxt();
                    if (!TextUtils.isEmpty(contentTxt) && contentTxt.length() > 50) {
                        att_note.setContentTxt(contentTxt.substring(0, 48));
                    }
                }
            }
        }
    }

    public Note(Parcel in2) {
        this.f152684top = 0;
        this.type = 0;
        this.version = 0;
        this.editStatus = 0;
        this.picture_uploaded = 1;
        this.hejiLevel = 1;
        this.cid = in2.readString();
        this.notebookCid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.createTime = in2.readLong();
        this.updateTime = in2.readLong();
        this.imgs = in2.createTypedArrayList(NoteImage.CREATOR);
        this.imgsStr = in2.readString();
        this.f152684top = in2.readInt();
        this.type = in2.readInt();
        this.sort = in2.readDouble();
        this.version = in2.readInt();
        this.editStatus = in2.readInt();
        this.attachment = in2.createTypedArrayList(Attachment.CREATOR);
        this.shareUrl = in2.readString();
        this.attachments = in2.readString();
        this.picture_uploaded = in2.readInt();
        this.tempAttachment = (Attachment) in2.readParcelable(Attachment.class.getClassLoader());
        this.tempAttachment_str = in2.readString();
        this.relationId = in2.readString();
        this.tag = in2.readString();
        this.editorId = in2.readString();
        this.editorData = (EditorData) in2.readParcelable(EditorData.class.getClassLoader());
        this.isRtf = in2.readInt();
        this.action = in2.readInt();
        this.isNormalSave = in2.readInt();
        this.resourcesType = in2.readInt();
        this.resourcesId = in2.readString();
        this.extension = in2.readString();
        this.note_uuid = in2.readString();
        this.delete = in2.readInt();
        this.isSync = in2.readInt();
        this.category = in2.readInt();
        this.draftCid = in2.readString();
        this.readStatisticUrl = in2.readString();
        this.transInfo = in2.readString();
        this.attachTitles = in2.readString();
        this.textContent = in2.readString();
        this.hejiCid = in2.readString();
        this.coopResource = in2.readString();
        this.isNewNote = in2.readInt();
        this.isCover = in2.readInt();
        this.resultData = in2.readString();
        this.additionCoopResource = in2.readString();
        this._id = in2.readLong();
        this.hejiLevel = in2.readInt();
    }
}
