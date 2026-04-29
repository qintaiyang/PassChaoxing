package p879qb;

import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.KnowledgeShowStatus;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.CourseList;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import p951t.C40111a;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qb.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39267b {

    /* renamed from: a */
    public String f142734a;

    /* renamed from: b */
    public String f142735b;

    /* renamed from: c */
    public String f142736c;

    /* renamed from: d */
    public String f142737d;

    /* renamed from: e */
    public String f142738e;

    /* renamed from: f */
    public int f142739f;

    /* renamed from: g */
    public boolean f142740g;

    /* renamed from: h */
    public Course2 f142741h;

    /* renamed from: i */
    public Knowledge2 f142742i;

    /* renamed from: j */
    public int f142743j = 0;

    /* renamed from: k */
    public int f142744k = 1;

    /* renamed from: l */
    public int f142745l = -1;

    /* renamed from: m */
    public int f142746m = -1;

    /* renamed from: n */
    public String f142747n;

    /* renamed from: A */
    public boolean m159767A() {
        return "teacher".equals(this.f142738e) || ChapterDetailActivity.f21981R.equals(this.f142738e) || ChapterDetailActivity.f21982S.equals(this.f142738e);
    }

    /* renamed from: B */
    public void m159768B(Knowledge2 knowledge2) {
        this.f142742i = knowledge2;
    }

    /* renamed from: C */
    public void m159769C(int pos) {
        Course2 course2;
        List<Knowledge2> list;
        if (pos < 0 || (course2 = this.f142741h) == null || (list = course2.chapterList) == null || pos >= list.size()) {
            return;
        }
        this.f142745l = pos;
        this.f142734a = this.f142741h.getChapterList().get(pos).f21929id;
    }

    /* renamed from: D */
    public void m159770D(int chapterState) {
        this.f142746m = chapterState;
    }

    /* renamed from: E */
    public void m159771E(String clazzId) {
        this.f142735b = clazzId;
    }

    /* renamed from: F */
    public void m159772F(String mComeFrom) {
        this.f142738e = mComeFrom;
    }

    /* renamed from: G */
    public void m159773G(Course2 course2) {
        this.f142741h = course2;
        if (course2 != null) {
            this.f142736c = course2.f21927id;
        }
    }

    /* renamed from: H */
    public void m159774H(String courseId) {
        this.f142736c = courseId;
    }

    /* renamed from: I */
    public void m159775I(int discuss) {
        this.f142744k = discuss;
    }

    /* renamed from: J */
    public void m159776J(int mEditMode) {
        this.f142743j = mEditMode;
    }

    /* renamed from: K */
    public void m159777K(String fid) {
        this.f142747n = fid;
    }

    /* renamed from: L */
    public void m159778L(int isMirror) {
        this.f142739f = isMirror;
    }

    /* renamed from: M */
    public void m159779M(String knowledgeId) {
        this.f142734a = knowledgeId;
    }

    /* renamed from: N */
    public void m159780N(String personId) {
        this.f142737d = personId;
    }

    /* renamed from: O */
    public void m159781O(boolean singleBrowse) {
        this.f142740g = singleBrowse;
    }

    /* renamed from: a */
    public int m159782a() {
        if (C26117w.m106865q(this.f142734a) || !m159805x()) {
            return -1;
        }
        for (int i11 = 0; i11 < this.f142741h.getChapterList().size(); i11++) {
            if (this.f142734a.equals(this.f142741h.getChapterList().get(i11).f21929id)) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: b */
    public List<Attachment> m159783b() {
        if (this.f142741h == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(17);
        ForwardCourse forwardCourse = new ForwardCourse();
        forwardCourse.setId(this.f142741h.getCourseId());
        forwardCourse.setName(this.f142741h.name);
        forwardCourse.setImageurl(this.f142741h.imageurl);
        forwardCourse.setTeacherfactor(this.f142741h.teacherfactor);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(forwardCourse);
        CourseList courseList = new CourseList();
        courseList.setData(arrayList2);
        ForwardSetting forwardSetting = new ForwardSetting();
        forwardSetting.setCourse(courseList);
        forwardSetting.setChapterid(this.f142742i.f21929id);
        AttCourse attCourse = new AttCourse();
        attCourse.setforwardCourse(forwardSetting);
        attCourse.setKnowledgeId(this.f142742i.f21929id);
        attCourse.setKnowledgeLogo(this.f142741h.imageurl);
        attCourse.setKnowledgeLabel(this.f142742i.label + this.f142742i.name);
        List<KnowledgeCard> list = this.f142742i.cardList;
        if (list != null && !list.isEmpty()) {
            attCourse.setCardId(this.f142742i.cardList.get(0).f21930id);
        }
        attCourse.setKnowledgeUrl(String.format(C40267b.f146614d + "phone/nodedetailcontroller/visitnodedetail?courseId=%s&knowledgeId=%s", this.f142741h.getCourseId(), this.f142742i.f21929id));
        attCourse.setCourseName(this.f142741h.name);
        attachment.setAtt_course(attCourse);
        arrayList.add(attachment);
        return arrayList;
    }

    /* renamed from: c */
    public String m159784c() {
        return this.f142741h.bbsid;
    }

    /* renamed from: d */
    public Knowledge2 m159785d() {
        return this.f142742i;
    }

    /* renamed from: g */
    public int m159788g() {
        return this.f142745l;
    }

    /* renamed from: j */
    public int m159791j() {
        return this.f142746m;
    }

    /* renamed from: k */
    public String m159792k() {
        String str = this.f142735b;
        return str == null ? "" : str;
    }

    /* renamed from: l */
    public String m159793l() {
        return this.f142738e;
    }

    /* renamed from: n */
    public Course2 m159795n() {
        return this.f142741h;
    }

    /* renamed from: o */
    public String m159796o() {
        String str = this.f142736c;
        return str == null ? "" : str;
    }

    /* renamed from: p */
    public int m159797p() {
        return this.f142744k;
    }

    /* renamed from: q */
    public int m159798q() {
        return this.f142743j;
    }

    /* renamed from: r */
    public String m159799r() {
        return this.f142747n;
    }

    /* renamed from: s */
    public String m159800s() {
        List<Knowledge2> list;
        Course2 course2 = this.f142741h;
        if (course2 == null || (list = course2.chapterList) == null) {
            return "";
        }
        for (Knowledge2 knowledge2 : list) {
            if (knowledge2.layer > 1) {
                return knowledge2.f21929id;
            }
        }
        return "";
    }

    /* renamed from: t */
    public int m159801t() {
        return this.f142739f;
    }

    /* renamed from: u */
    public String m159802u() {
        return this.f142734a;
    }

    /* renamed from: v */
    public String m159803v() {
        List<Knowledge2> list;
        Course2 course2 = this.f142741h;
        if (course2 == null || (list = course2.chapterList) == null) {
            return "";
        }
        for (int size = list.size(); size > 0; size--) {
            Knowledge2 knowledge2 = this.f142741h.chapterList.get(size - 1);
            if (knowledge2.layer > 1) {
                return knowledge2.f21929id;
            }
        }
        return "";
    }

    /* renamed from: w */
    public String m159804w() {
        return this.f142737d;
    }

    /* renamed from: x */
    public boolean m159805x() {
        Course2 course2 = this.f142741h;
        return course2 != null && course2.isChapterListExist();
    }

    /* renamed from: y */
    public boolean m159806y() {
        return ChapterDetailActivity.f21979P.equals(this.f142738e) || ChapterDetailActivity.f21982S.equals(this.f142738e);
    }

    /* renamed from: z */
    public boolean m159807z() {
        return this.f142740g;
    }

    /* renamed from: e */
    public Knowledge2 m159786e(int pos) {
        if (m159805x()) {
            return this.f142741h.chapterList.get(pos);
        }
        return null;
    }

    /* renamed from: f */
    public int m159787f(int curPos) {
        int i11;
        if (m159805x() && (i11 = curPos + 1) < this.f142741h.getChapterList().size()) {
            Knowledge2 knowledge2 = this.f142741h.getChapterList().get(i11);
            if (knowledge2.layer == 1 && knowledge2.showStatus == KnowledgeShowStatus.LOCK) {
                return m159787f(i11);
            }
            return i11;
        }
        return -1;
    }

    /* renamed from: h */
    public int m159789h(int curPos) {
        int i11;
        if (m159805x() && (i11 = curPos - 1) >= 0) {
            Knowledge2 knowledge2 = this.f142741h.getChapterList().get(i11);
            if (knowledge2.layer == 1 && knowledge2.showStatus == KnowledgeShowStatus.LOCK) {
                return m159789h(i11);
            }
            return i11;
        }
        return -1;
    }

    /* renamed from: i */
    public String m159790i() {
        int i11;
        Knowledge2 knowledge2;
        if (m159805x() && (i11 = this.f142745l) > 0 && i11 < this.f142741h.getChapterList().size() && (knowledge2 = this.f142741h.getChapterList().get(this.f142745l)) != null) {
            return knowledge2.label;
        }
        return "";
    }

    /* renamed from: m */
    public String m159794m() {
        if (m159767A()) {
            return "false";
        }
        return C40111a.f146200j;
    }
}
