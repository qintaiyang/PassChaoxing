package com.chaoxing.fanya.common.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.fanya.aphone.C6929b;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Course extends BaseGearBean implements Parcelable {
    public static final Parcelable.Creator<Course> CREATOR = new C7405b();
    private static final long serialVersionUID = -7256814249329496276L;
    public int app;
    public String appinfo;
    public ArrayList<Article> articleList;
    public ArrayList<Attachment> attachmentOtherList;
    public String bbsid;
    public String beginDate;
    public String belongschoolid;
    public String bulletformat;
    public boolean canStudy;
    public int chapterCount;
    public ArrayList<Knowledge> chapterList;
    public HashMap<String, Knowledge> chapterMap;
    public ArrayList<Knowledge> chapterRootList;
    public int chaptertype;
    public int charge;
    public int classscore;
    public ArrayList<Clazz> clazzList;
    public String courseSquareUrl;
    public CourseSetting coursesetting;
    public int coursestate;
    public String cpi;
    public String createrid;
    public long createtime;
    public String creator;
    public String department;
    public String description;
    public String endDate;
    public String fid;
    public String imageurl;
    public String infocontent;
    public int isCourseSquare;
    public int isMirror;
    public int isfiled;
    public int jobFinishCount;
    public int jobcount;
    public long lastedittime;
    public long lastmodifytime;
    public String major;
    public int mappingcourseid;
    public String name;
    public String objectid;
    public int origincourseid;
    public String personid;
    public int privately;
    public String provideschool;
    public long recomtime;
    public int role;
    public String roleid;
    public int roletype;
    public String schools;
    private boolean selected;
    public boolean showExam;
    public boolean showWork;
    public int smartCourseState;
    public String state;
    public int studycount;
    public String studymoudle;
    public ArrayList<Teacher> teacherList;
    public String teacherfactor;
    private int totalCountJobs;
    public int unfinishedJobcount;
    public int viewtimes;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.Course$b */
    public class C7405b implements Parcelable.Creator<Course> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Course createFromParcel(Parcel source) {
            return new Course(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Course[] newArray(int size) {
            return new Course[size];
        }
    }

    public Course() {
        this.selected = false;
        this.unfinishedJobcount = 0;
        this.jobFinishCount = 0;
        this.teacherList = new ArrayList<>();
        this.articleList = new ArrayList<>();
        this.attachmentOtherList = new ArrayList<>();
        this.chapterList = new ArrayList<>();
        this.chapterRootList = new ArrayList<>();
        this.chapterMap = new HashMap<>();
        this.clazzList = new ArrayList<>();
        this.totalCountJobs = -1;
        this.canStudy = false;
    }

    public void calShowStatus(Clazz clazz) {
        boolean z11 = false;
        this.unfinishedJobcount = 0;
        this.jobcount = 0;
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (next.layer > 1) {
                this.jobcount += next.jobcount;
                if (z11) {
                    int i11 = next.finishcount;
                    if (i11 > 0) {
                        this.jobFinishCount += i11;
                    }
                    if (clazz.isfiled == 1) {
                        next.setShowStatus(KnowledgeShowStatus.OPEN);
                    } else {
                        next.setShowStatus(KnowledgeShowStatus.LOCK);
                    }
                } else if ("close".equals(next.status) || "time".equals(next.status)) {
                    if (clazz.isfiled == 1) {
                        next.setShowStatus(KnowledgeShowStatus.OPEN);
                    } else {
                        next.setShowStatus(KnowledgeShowStatus.LOCK);
                        this.jobFinishCount += next.jobcount - next.unfinishcount;
                    }
                } else if ("open".equals(next.status) || C6929b.f21816b.equals(next.status)) {
                    if (next.unfinishcount > 0) {
                        next.setShowStatus(KnowledgeShowStatus.JOB_NOT_OVER);
                        int i12 = this.unfinishedJobcount;
                        int i13 = next.unfinishcount;
                        this.unfinishedJobcount = i12 + i13;
                        this.jobFinishCount += next.jobcount - i13;
                        if (C6929b.f21816b.equals(next.status) && next.openlock == 0) {
                            z11 = true;
                        }
                    } else if (next.clickcount == 0) {
                        next.setShowStatus(KnowledgeShowStatus.OPEN);
                        if (C6929b.f21816b.equals(next.status) && next.openlock == 0) {
                            z11 = true;
                        }
                    } else {
                        next.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                        this.jobFinishCount += next.jobcount;
                    }
                }
            }
        }
    }

    public void calShowStatusNew(Clazz clazz) {
        this.unfinishedJobcount = 0;
        this.jobcount = 0;
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (next.layer > 1) {
                this.jobcount += next.jobcount;
                if ("close".equals(next.status) || "time".equals(next.status) || C6929b.f21816b.equals(next.status)) {
                    if (clazz.isfiled == 1 || clazz.state == 1) {
                        next.setShowStatus(KnowledgeShowStatus.OPEN);
                    } else {
                        next.setShowStatus(KnowledgeShowStatus.LOCK);
                        int i11 = next.unfinishcount;
                        if (i11 > 0) {
                            this.unfinishedJobcount += i11;
                        }
                        this.jobFinishCount += next.jobcount - i11;
                    }
                } else if ("open".equals(next.status)) {
                    if (next.unfinishcount > 0) {
                        next.setShowStatus(KnowledgeShowStatus.JOB_NOT_OVER);
                        int i12 = this.unfinishedJobcount;
                        int i13 = next.unfinishcount;
                        this.unfinishedJobcount = i12 + i13;
                        this.jobFinishCount += next.jobcount - i13;
                    } else if (next.clickcount == 0) {
                        next.setShowStatus(KnowledgeShowStatus.OPEN);
                    } else {
                        next.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                        this.jobFinishCount += next.jobcount;
                    }
                }
            }
        }
    }

    public synchronized int countJobs() {
        try {
            if (this.totalCountJobs == -1) {
                this.totalCountJobs = countJobs(this.chapterRootList);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.totalCountJobs;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void sortKnowledge() {
        this.chapterMap.clear();
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            this.chapterMap.put(next.f23564id, next);
        }
        Iterator<Knowledge> it2 = this.chapterList.iterator();
        while (it2.hasNext()) {
            Knowledge next2 = it2.next();
            if (!"0".equals(next2.parentnodeid)) {
                Knowledge knowledge = this.chapterMap.get(next2.parentnodeid);
                if (knowledge == null) {
                    C6335d.m22919d().mo22907e("Course", "sortKnowledge error!parentnode not exist!parentnodeid=" + next2.parentnodeid);
                } else {
                    next2.parentKnowledge = knowledge;
                    knowledge.childList.add(next2);
                }
            }
        }
        this.chapterRootList.clear();
        Iterator<Knowledge> it3 = this.chapterList.iterator();
        while (it3.hasNext()) {
            Knowledge next3 = it3.next();
            if ("0".equals(next3.parentnodeid)) {
                this.chapterRootList.add(next3);
            }
        }
        sortKnowledge(this.chapterRootList);
        this.chapterList.clear();
        listKnowledge(this.chapterRootList, this.chapterList);
        Iterator<Knowledge> it4 = this.chapterList.iterator();
        int i11 = 0;
        while (it4.hasNext()) {
            Knowledge next4 = it4.next();
            for (Knowledge knowledge2 = next4.parentKnowledge; knowledge2 != null; knowledge2 = knowledge2.parentKnowledge) {
            }
            next4.listPosition = i11;
            i11++;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.common.model.Course$a */
    public class C7404a implements Comparator<Knowledge> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Knowledge lhs, Knowledge rhs) {
            return lhs.compareTo(rhs);
        }
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String appendUrlParms() {
        return ",person.fields(username),knowledge.fields(" + new C7428a(Knowledge.class).m27552a() + "),staticarticle.fields(" + new C7428a(Article.class).m27552a() + "),clazz.fields(" + new C7428a(Clazz.class).m27552a() + ")";
    }

    public void closeStatus() {
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (next.layer > 1) {
                next.setShowStatus(KnowledgeShowStatus.CAN_NOT_LOOK);
            }
        }
    }

    public boolean containsAppInfo(int appInfoCode) {
        if (TextUtils.isEmpty(this.appinfo)) {
            return false;
        }
        for (String str : this.appinfo.split(",")) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (appInfoCode == Integer.parseInt(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean isSelected() {
        return this.selected;
    }

    public void justSeeStatus() {
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (next.layer > 1) {
                if (C26117w.m106852d("close", next.status)) {
                    next.setShowStatus(KnowledgeShowStatus.CAN_NOT_LOOK);
                } else {
                    next.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                }
            }
        }
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        C7428a c7428a = new C7428a(Knowledge.class);
        C7428a c7428a2 = new C7428a(Article.class);
        C7428a c7428a3 = new C7428a(Clazz.class);
        C7428a c7428a4 = new C7428a(Teacher.class);
        JSONObject jsonData = getJsonData();
        ArrayList<Knowledge> arrayListM27558g = c7428a.m27558g(jsonData, "knowledge");
        this.chapterList = arrayListM27558g;
        if (arrayListM27558g != null && !arrayListM27558g.isEmpty()) {
            sortKnowledge();
        }
        if (jsonData != null && jsonData.has("coursesetting")) {
            this.coursesetting = (CourseSetting) C41243d.m166798a().m107935r(jsonData.optString("coursesetting").toString(), CourseSetting.class);
        }
        this.articleList = c7428a2.m27558g(jsonData, "staticarticle");
        ArrayList<Teacher> arrayListM27558g2 = c7428a4.m27558g(jsonData, "teamteacher");
        this.teacherList = arrayListM27558g2;
        if (arrayListM27558g2 != null && !arrayListM27558g2.isEmpty()) {
            this.creator = this.teacherList.get(0).personname;
            if (this.teacherList.size() > 1) {
                this.creator += "等";
            }
        }
        this.clazzList = c7428a3.m27558g(jsonData, "clazz");
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.name);
        parcel.writeString(this.schools);
        parcel.writeString(this.imageurl);
        parcel.writeString(this.state);
        parcel.writeString(this.provideschool);
        parcel.writeLong(this.lastmodifytime);
        parcel.writeLong(this.createtime);
        parcel.writeLong(this.recomtime);
        parcel.writeInt(this.studycount);
        parcel.writeString(this.department);
        parcel.writeString(this.studymoudle);
        parcel.writeString(this.major);
        parcel.writeString(this.description);
        parcel.writeInt(this.chapterCount);
        parcel.writeLong(this.lastedittime);
        parcel.writeInt(this.viewtimes);
        parcel.writeString(this.belongschoolid);
        parcel.writeInt(this.origincourseid);
        parcel.writeInt(this.charge);
        parcel.writeString(this.teacherfactor);
        parcel.writeByte(this.selected ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showWork ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showExam ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isMirror);
        parcel.writeString(this.fid);
        parcel.writeString(this.createrid);
        parcel.writeInt(this.mappingcourseid);
        parcel.writeString(this.bulletformat);
        parcel.writeString(this.creator);
        parcel.writeInt(this.classscore);
        parcel.writeInt(this.jobcount);
        parcel.writeInt(this.unfinishedJobcount);
        parcel.writeInt(this.jobFinishCount);
        parcel.writeList(this.teacherList);
        parcel.writeList(this.articleList);
        parcel.writeList(this.attachmentOtherList);
        parcel.writeList(this.chapterList);
        parcel.writeList(this.chapterRootList);
        parcel.writeSerializable(this.chapterMap);
        parcel.writeTypedList(this.clazzList);
        parcel.writeInt(this.totalCountJobs);
        parcel.writeInt(this.privately);
        parcel.writeByte(this.canStudy ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isfiled);
        parcel.writeString(this.bbsid);
        parcel.writeString(this.f23564id);
        parcel.writeInt(this.roletype);
        parcel.writeInt(this.chaptertype);
        parcel.writeInt(this.role);
        parcel.writeString(this.objectid);
        parcel.writeInt(this.app);
        parcel.writeString(this.infocontent);
        parcel.writeString(this.roleid);
        parcel.writeString(this.personid);
        parcel.writeInt(this.isCourseSquare);
        parcel.writeString(this.courseSquareUrl);
        parcel.writeParcelable(this.coursesetting, i11);
        parcel.writeInt(this.coursestate);
        parcel.writeString(this.appinfo);
        parcel.writeInt(this.smartCourseState);
        parcel.writeString(this.beginDate);
        parcel.writeString(this.endDate);
    }

    public static void listKnowledge(ArrayList<Knowledge> list, ArrayList<Knowledge> allList) {
        Iterator<Knowledge> it = list.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            allList.add(next);
            if (!next.childList.isEmpty()) {
                listKnowledge(next.childList, allList);
            }
        }
    }

    public Knowledge getKnowledgeById(String id2) {
        if (C26117w.m106867s(id2)) {
            return null;
        }
        Iterator<Knowledge> it = this.chapterList.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            if (id2.equals(next.f23564id)) {
                return next;
            }
        }
        return null;
    }

    private int countJobs(ArrayList<Knowledge> list) {
        int i11 = 0;
        if (list == null) {
            return 0;
        }
        Iterator<Knowledge> it = list.iterator();
        while (it.hasNext()) {
            Knowledge next = it.next();
            int iCountJobs = next.unfinishcount;
            ArrayList<Knowledge> arrayList = next.childList;
            if (arrayList != null) {
                iCountJobs += countJobs(arrayList);
            }
            next.unfinishcount = iCountJobs;
            i11 += iCountJobs;
        }
        return i11;
    }

    public Course(Parcel in2) {
        this.selected = false;
        this.unfinishedJobcount = 0;
        this.jobFinishCount = 0;
        this.teacherList = new ArrayList<>();
        this.articleList = new ArrayList<>();
        this.attachmentOtherList = new ArrayList<>();
        this.chapterList = new ArrayList<>();
        this.chapterRootList = new ArrayList<>();
        this.chapterMap = new HashMap<>();
        this.clazzList = new ArrayList<>();
        this.totalCountJobs = -1;
        this.canStudy = false;
        this.name = in2.readString();
        this.schools = in2.readString();
        this.imageurl = in2.readString();
        this.state = in2.readString();
        this.provideschool = in2.readString();
        this.lastmodifytime = in2.readLong();
        this.createtime = in2.readLong();
        this.recomtime = in2.readLong();
        this.studycount = in2.readInt();
        this.department = in2.readString();
        this.studymoudle = in2.readString();
        this.major = in2.readString();
        this.description = in2.readString();
        this.chapterCount = in2.readInt();
        this.lastedittime = in2.readLong();
        this.viewtimes = in2.readInt();
        this.belongschoolid = in2.readString();
        this.origincourseid = in2.readInt();
        this.charge = in2.readInt();
        this.teacherfactor = in2.readString();
        this.selected = in2.readByte() != 0;
        this.showWork = in2.readByte() != 0;
        this.showExam = in2.readByte() != 0;
        this.isMirror = in2.readInt();
        this.fid = in2.readString();
        this.createrid = in2.readString();
        this.mappingcourseid = in2.readInt();
        this.bulletformat = in2.readString();
        this.creator = in2.readString();
        this.classscore = in2.readInt();
        this.jobcount = in2.readInt();
        this.unfinishedJobcount = in2.readInt();
        this.jobFinishCount = in2.readInt();
        ArrayList<Teacher> arrayList = new ArrayList<>();
        this.teacherList = arrayList;
        in2.readList(arrayList, Teacher.class.getClassLoader());
        ArrayList<Article> arrayList2 = new ArrayList<>();
        this.articleList = arrayList2;
        in2.readList(arrayList2, Article.class.getClassLoader());
        ArrayList<Attachment> arrayList3 = new ArrayList<>();
        this.attachmentOtherList = arrayList3;
        in2.readList(arrayList3, Attachment.class.getClassLoader());
        ArrayList<Knowledge> arrayList4 = new ArrayList<>();
        this.chapterList = arrayList4;
        in2.readList(arrayList4, Knowledge.class.getClassLoader());
        ArrayList<Knowledge> arrayList5 = new ArrayList<>();
        this.chapterRootList = arrayList5;
        in2.readList(arrayList5, Knowledge.class.getClassLoader());
        this.chapterMap = (HashMap) in2.readSerializable();
        this.clazzList = in2.createTypedArrayList(Clazz.CREATOR);
        this.totalCountJobs = in2.readInt();
        this.privately = in2.readInt();
        this.canStudy = in2.readByte() != 0;
        this.isfiled = in2.readInt();
        this.bbsid = in2.readString();
        this.f23564id = in2.readString();
        this.roletype = in2.readInt();
        this.chaptertype = in2.readInt();
        this.role = in2.readInt();
        this.objectid = in2.readString();
        this.app = in2.readInt();
        this.infocontent = in2.readString();
        this.roleid = in2.readString();
        this.personid = in2.readString();
        this.isCourseSquare = in2.readInt();
        this.courseSquareUrl = in2.readString();
        this.coursesetting = (CourseSetting) in2.readParcelable(CourseSetting.class.getClassLoader());
        this.coursestate = in2.readInt();
        this.appinfo = in2.readString();
        this.smartCourseState = in2.readInt();
        this.beginDate = in2.readString();
        this.endDate = in2.readString();
    }

    private static void sortKnowledge(ArrayList<Knowledge> list) {
        Collections.sort(list, new C7404a());
        Iterator<Knowledge> it = list.iterator();
        while (it.hasNext()) {
            sortKnowledge(it.next().childList);
        }
    }
}
