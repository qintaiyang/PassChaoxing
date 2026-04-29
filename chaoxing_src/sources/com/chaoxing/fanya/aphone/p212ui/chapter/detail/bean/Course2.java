package com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.CourseSetting;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Course2 implements Parcelable {
    public static final Parcelable.Creator<Course2> CREATOR = new C6953b();
    public String bbsid;
    public String bulletformat;
    public List<Knowledge2> chapterList;
    public Clazz2 clazz;
    public ArrayList<Clazz2> clazzList;
    public CourseSetting coursesetting;

    /* renamed from: id */
    public String f21927id;
    public String imageurl;
    public int mappingcourseid;
    public String name;
    public String personid;
    public int role;
    public String teacherfactor;
    public int unfinishedJobcount;
    private transient HashMap<String, Knowledge2> chapterMap = new HashMap<>();
    private transient List<Knowledge2> chapterRootList = new ArrayList();
    private Comparator<Knowledge2> comparator = new C6952a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.Course2$a */
    public class C6952a implements Comparator<Knowledge2> {
        public C6952a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Knowledge2 lhs, Knowledge2 rhs) {
            return lhs.compareTo(rhs);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.chapter.detail.bean.Course2$b */
    public class C6953b implements Parcelable.Creator<Course2> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Course2 createFromParcel(Parcel in2) {
            return new Course2(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Course2[] newArray(int size) {
            return new Course2[size];
        }
    }

    public Course2() {
    }

    public void calShowStatus() {
        boolean z11 = false;
        this.unfinishedJobcount = 0;
        for (Knowledge2 knowledge2 : this.chapterList) {
            if (knowledge2.layer > 1) {
                if (z11) {
                    Clazz2 clazz2 = this.clazz;
                    if (clazz2 == null || !(clazz2.state == 1 || clazz2.isfiled == 1)) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.LOCK);
                    } else {
                        knowledge2.setShowStatus(KnowledgeShowStatus.OPEN);
                    }
                } else if ("close".equals(knowledge2.status) || "time".equals(knowledge2.status)) {
                    Clazz2 clazz22 = this.clazz;
                    if (clazz22 == null || !(clazz22.state == 1 || clazz22.isfiled == 1)) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.LOCK);
                    } else {
                        knowledge2.setShowStatus(KnowledgeShowStatus.OPEN);
                    }
                } else if ("open".equals(knowledge2.status) || C6929b.f21816b.equals(knowledge2.status)) {
                    if (knowledge2.unfinishcount > 0) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.JOB_NOT_OVER);
                        this.unfinishedJobcount += knowledge2.unfinishcount;
                        if (C6929b.f21816b.equals(knowledge2.status) && knowledge2.openlock == 0) {
                            z11 = true;
                        }
                    } else if (knowledge2.clickcount == 0) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.OPEN);
                        if (C6929b.f21816b.equals(knowledge2.status) && knowledge2.openlock == 0) {
                            z11 = true;
                        }
                    } else {
                        knowledge2.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                    }
                }
            }
        }
    }

    public void calShowStatusNew() {
        this.unfinishedJobcount = 0;
        for (Knowledge2 knowledge2 : this.chapterList) {
            if (knowledge2.layer > 1) {
                if ("close".equals(knowledge2.status) || "time".equals(knowledge2.status) || C6929b.f21816b.equals(knowledge2.status)) {
                    Clazz2 clazz2 = this.clazz;
                    if (clazz2 == null || !(clazz2.state == 1 || clazz2.isfiled == 1)) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.LOCK);
                        int i11 = knowledge2.unfinishcount;
                        if (i11 > 0) {
                            this.unfinishedJobcount += i11;
                        }
                    } else {
                        knowledge2.setShowStatus(KnowledgeShowStatus.OPEN);
                    }
                } else if ("open".equals(knowledge2.status)) {
                    if (knowledge2.unfinishcount > 0) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.JOB_NOT_OVER);
                        this.unfinishedJobcount += knowledge2.unfinishcount;
                    } else if (knowledge2.clickcount == 0) {
                        knowledge2.setShowStatus(KnowledgeShowStatus.OPEN);
                    } else {
                        knowledge2.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                    }
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void sortKnowledge() {
        Knowledge2 knowledge2;
        List<Knowledge2> list = this.chapterList;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.chapterMap.clear();
        for (Knowledge2 knowledge22 : this.chapterList) {
            this.chapterMap.put(knowledge22.f21929id, knowledge22);
        }
        for (Knowledge2 knowledge23 : this.chapterList) {
            if (!"0".equals(knowledge23.parentnodeid) && (knowledge2 = this.chapterMap.get(knowledge23.parentnodeid)) != null) {
                knowledge23.parentChapter = knowledge2;
                knowledge2.childList.add(knowledge23);
            }
        }
        this.chapterRootList.clear();
        for (Knowledge2 knowledge24 : this.chapterList) {
            if ("0".equals(knowledge24.parentnodeid)) {
                this.chapterRootList.add(knowledge24);
            }
        }
        sortKnowledge(this.chapterRootList);
        this.chapterList.clear();
        listKnowledge(this.chapterRootList, this.chapterList);
        int i11 = 0;
        for (Knowledge2 knowledge25 : this.chapterList) {
            for (Knowledge2 knowledge26 = knowledge25.parentChapter; knowledge26 != null; knowledge26 = knowledge26.parentChapter) {
            }
            knowledge25.listPosition = i11;
            i11++;
        }
    }

    public void closeStatus() {
        for (Knowledge2 knowledge2 : this.chapterList) {
            if (knowledge2.layer > 1) {
                knowledge2.setShowStatus(KnowledgeShowStatus.CAN_NOT_LOOK);
            }
        }
    }

    public List<Knowledge2> getChapterList() {
        return this.chapterList;
    }

    public ArrayList<Clazz2> getClazzList() {
        return this.clazzList;
    }

    public String getCourseId() {
        String str = this.f21927id;
        return str == null ? "" : str;
    }

    public ArrayList<Clazz> getOldClazzList() {
        ArrayList<Clazz> arrayList = new ArrayList<>();
        ArrayList<Clazz2> arrayList2 = this.clazzList;
        if (arrayList2 != null) {
            Iterator<Clazz2> it = arrayList2.iterator();
            while (it.hasNext()) {
                Clazz2 next = it.next();
                Clazz clazz = new Clazz();
                clazz.f23564id = next.f21925id;
                clazz.name = next.name;
                clazz.state = next.state;
                clazz.isstart = next.isstart;
                clazz.isfiled = next.isfiled;
                clazz.chatid = next.chatid;
                clazz.bbsid = next.bbsid;
                clazz.studentcount = next.studentcount;
                clazz.invitecode = next.invitecode;
                arrayList.add(clazz);
            }
        }
        return arrayList;
    }

    public boolean isChapterListExist() {
        List<Knowledge2> list = this.chapterList;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void justSeeStatus() {
        for (Knowledge2 knowledge2 : this.chapterList) {
            if (knowledge2.layer > 1) {
                if (C26117w.m106852d("close", knowledge2.status)) {
                    knowledge2.setShowStatus(KnowledgeShowStatus.CAN_NOT_LOOK);
                } else {
                    knowledge2.setShowStatus(KnowledgeShowStatus.ALREADY_READ);
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f21927id);
        dest.writeString(this.personid);
        dest.writeString(this.name);
        dest.writeString(this.bbsid);
        dest.writeString(this.imageurl);
        dest.writeString(this.teacherfactor);
        dest.writeInt(this.mappingcourseid);
        dest.writeInt(this.role);
        dest.writeTypedList(this.chapterList);
        dest.writeString(this.bulletformat);
        dest.writeInt(this.unfinishedJobcount);
        dest.writeParcelable(this.clazz, flags);
        dest.writeTypedList(this.clazzList);
    }

    private void listKnowledge(List<Knowledge2> list, List<Knowledge2> allList) {
        for (Knowledge2 knowledge2 : list) {
            allList.add(knowledge2);
            if (!knowledge2.childList.isEmpty()) {
                listKnowledge(knowledge2.childList, allList);
            }
        }
    }

    public Course2(Parcel in2) {
        this.f21927id = in2.readString();
        this.personid = in2.readString();
        this.name = in2.readString();
        this.bbsid = in2.readString();
        this.imageurl = in2.readString();
        this.teacherfactor = in2.readString();
        this.mappingcourseid = in2.readInt();
        this.role = in2.readInt();
        this.chapterList = in2.createTypedArrayList(Knowledge2.CREATOR);
        this.bulletformat = in2.readString();
        this.unfinishedJobcount = in2.readInt();
        this.clazz = (Clazz2) in2.readParcelable(Clazz2.class.getClassLoader());
        this.clazzList = in2.createTypedArrayList(Clazz2.CREATOR);
    }

    private void sortKnowledge(List<Knowledge2> list) {
        Collections.sort(list, this.comparator);
        Iterator<Knowledge2> it = list.iterator();
        while (it.hasNext()) {
            sortKnowledge(it.next().childList);
        }
    }
}
