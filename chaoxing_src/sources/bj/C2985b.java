package bj;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.chaoxing.fanya.aphone.InterfaceC6933f;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Course2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.Knowledge2;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.bean.KnowledgeCard;
import com.chaoxing.fanya.aphone.p212ui.course.InterfaceC7382u;
import com.chaoxing.fanya.common.model.Card;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.fanya.flower.ViewMoocPetal;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.bean.CourseList;
import com.chaoxing.mobile.attachment.bean.ForwardCourse;
import com.chaoxing.mobile.attachment.bean.ForwardSetting;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.CourseChatActivity;
import com.chaoxing.mobile.chat.p217ui.LargeCourseMessageActivity;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.C12265d;
import com.chaoxing.mobile.fanya.p229ui.FanYaLessonWebActivity;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.bean.TopicArgsBean;
import com.chaoxing.mobile.group.branch.C14108f0;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.mobile.group.p230ui.GroupMemberActivity;
import com.chaoxing.mobile.group.p230ui.GroupMemberFragment;
import com.chaoxing.mobile.group.p230ui.TopicBodyActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.group.p230ui.TopicSubListFragment;
import com.chaoxing.mobile.live.C16651j3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeBodyActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListFragment;
import com.chaoxing.mobile.resource.C21592x;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceSelectorFragment;
import com.chaoxing.mobile.rklive.C21727k1;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.C23367z;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import hk.C33668q;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import ne.C37913i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p684jg.C35143b;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: bj.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2985b implements InterfaceC6933f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bj.b$a */
    public class a implements C21592x.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC7382u f3172a;

        public a(final InterfaceC7382u val$callback) {
            this.f3172a = val$callback;
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
            C21592x.m85366d().m85374i(null);
            if (!selectedResource.isEmpty()) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (Resource resource : selectedResource) {
                        JSONObject jSONObject = new JSONObject();
                        String key = resource.getKey();
                        if (!C26117w.m106865q(key)) {
                            if (key.startsWith("mooc_")) {
                                key = key.substring(5);
                            }
                            jSONObject.put("id", key);
                            jSONArray.put(jSONObject);
                        }
                    }
                    this.f3172a.onResult(jSONArray.toString());
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: bj.b$b */
    public class b implements C21592x.a {
        public b() {
        }

        @Override // com.chaoxing.mobile.resource.C21592x.a
        /* renamed from: a */
        public void mo4479a(List<Resource> selectedResource) {
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: p */
    public void mo4468p(Context context, String title, String url, String extras) {
        WebViewerParams webViewerParamsM4449J = m4449J(title, 2, url, 1);
        webViewerParamsM4449J.setExtras(extras);
        Intent intent = new Intent(context, (Class<?>) FanYaLessonWebActivity.class);
        intent.putExtra("webViewerParams", webViewerParamsM4449J);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: q */
    public void mo4469q(Activity activity, String title, int usetool, String url, int requestCode) {
        WebViewerParams webViewerParamsM4449J = m4449J(title, usetool, url, 1);
        Intent intent = new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParamsM4449J);
        activity.startActivityForResult(intent, requestCode);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: v */
    public void mo4474v(Context context, String title, int usetool, String url) {
        mo4463k(context, title, usetool, url, 1);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: B */
    public void mo4442B(Activity activity, String value) {
        if (C26117w.m106867s(value)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject = new JSONObject(value);
            int iOptInt = jSONObject.optInt("showIndex");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("imageUrls");
            Pattern patternCompile = Pattern.compile("/[0-9]*[0-9]_[0-9]*[0-9]/");
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                String strOptString = jSONArrayOptJSONArray.optJSONObject(i11).optString("imageUrl");
                if (strOptString.contains("star3") && !strOptString.contains("/origin/")) {
                    strOptString = patternCompile.matcher(strOptString).replaceAll("/origin/");
                }
                arrayList.add(strOptString);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            TopicImageViewerActivity.m60133E5(activity, arrayList, iOptInt, true);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: C */
    public Fragment mo4443C(String bbsid) {
        GroupMemberFragment groupMemberFragment = new GroupMemberFragment();
        Bundle bundle = new Bundle();
        Group group = new Group();
        group.setBbsid(bbsid);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("intent_from", GroupMemberFragment.f51903M);
        groupMemberFragment.setArguments(bundle);
        return groupMemberFragment;
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: D */
    public void mo4444D(Context context, final InterfaceC7382u callback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000017");
        Intent intentM84850Ba = ResourceSelectorFragment.m84850Ba(context, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT.ordinal(), false, arrayList, null, 1, false);
        if (!Activity.class.isInstance(context)) {
            intentM84850Ba.addFlags(268435456);
        }
        context.startActivity(intentM84850Ba);
        C21592x.m85366d().m85374i(new a(callback));
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: F */
    public void mo4446F(Context context, String bbsId, String groupId, long topicId) {
        Topic topic = new Topic();
        topic.setId(topicId);
        Group group = new Group();
        group.setId(groupId);
        group.setBbsid(bbsId);
        C14108f0.m54197h().m54217p(context, new TopicArgsBean(group, topic, 2));
        Intent intent = new Intent(context, (Class<?>) TopicBodyActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", 2);
        bundle.putString("groupId", groupId);
        bundle.putString("groupBBSId", bbsId);
        bundle.putLong("topicId", topicId);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: G */
    public void mo4447G(Context context, Clazz clazz, boolean openMission) {
        Intent intent = C26117w.m106865q(clazz.chatid) ? new Intent(context, (Class<?>) LargeCourseMessageActivity.class) : new Intent(context, (Class<?>) CourseChatActivity.class);
        ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(context).m33903s0(clazz, true);
        intent.putExtra("chatCourseInfo", chatCourseInfoM33903s0);
        intent.putExtra("imGroupName", chatCourseInfoM33903s0.getChatid());
        intent.putExtra("openMission", openMission);
        intent.putExtra(C10883e.f36843a, C10883e.f36873p);
        if (!C26117w.m106865q(clazz.chatid)) {
            CourseChatActivity.m36568Zb(context, intent);
            return;
        }
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: H */
    public void mo4448H(Activity activity, String url, String title, int requestCode, String jsonParams, String conf) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setTitle(title);
        webViewerParams.setUseClientTool(1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("webViewerParams", webViewerParams);
        bundle.putString("params", jsonParams);
        bundle.putString("conf", conf);
        C8107h.m31049d(activity, EditorForHtmlFragment.class, bundle, requestCode, false);
    }

    /* renamed from: J */
    public WebViewerParams m4449J(String title, int usetool, String url, int closeable) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setTitle(title);
        webViewerParams.setUseClientTool(1);
        webViewerParams.setUrl(url);
        webViewerParams.setShowCloseBtnOnForwardPage(closeable);
        return webViewerParams;
    }

    /* renamed from: K */
    public void m4450K(Activity activity, WebViewerParams webViewerParams) {
        Intent intent;
        if (webViewerParams == null || webViewerParams.getAction() == null || webViewerParams.getAction().trim().length() <= 0) {
            intent = (webViewerParams.getToolbarType() >= 0 ? webViewerParams.getToolbarType() : 2) == 2 ? new Intent(activity, (Class<?>) WebAppCommonViewer.class) : new Intent(activity, (Class<?>) WebAppViewerActivity.class);
        } else {
            intent = new Intent(webViewerParams.getAction());
            WebViewerParams webViewerParams2 = new WebViewerParams();
            webViewerParams2.setUrl(webViewerParams.getUrl());
            webViewerParams2.setTitle(webViewerParams.getTitle());
            webViewerParams2.setFavoritesType(webViewerParams.getFavoritesType());
            webViewerParams2.setHomeAction(webViewerParams.getHomeAction());
            webViewerParams2.setHomeBroadcastAction(webViewerParams.getHomeBroadcastAction());
            webViewerParams2.setExtras(webViewerParams.getExtras());
            if (webViewerParams.getToolbarType() >= 0) {
                webViewerParams2.setUseClientTool(webViewerParams.getToolbarType());
            } else {
                webViewerParams2.setUseClientTool(2);
            }
            intent.putExtra("webViewerParams", webViewerParams2);
        }
        intent.putExtra("isNewWebPage", true);
        intent.putExtra("webViewerParams", webViewerParams);
        webViewerParams.setLoadType(0);
        activity.startActivity(intent);
        activity.overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
    }

    /* renamed from: L */
    public void m4451L(Activity activity, String url) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(url));
        activity.startActivity(intent);
        activity.overridePendingTransition(C8207R.anim.slide_in_right, R.anim.fade_out);
    }

    /* renamed from: M */
    public final Clazz m4452M(ForwardSetting forwardSetting) {
        Clazz clazz = new Clazz();
        Course course = new Course();
        ForwardCourse forwardCourse = forwardSetting.getCourse().getData().get(0);
        course.f23564id = forwardCourse.getId();
        course.imageurl = forwardCourse.getImageurl();
        course.name = forwardCourse.getName();
        course.teacherfactor = forwardCourse.getTeacherfactor();
        clazz.course = course;
        clazz.f23564id = forwardSetting.getId();
        clazz.bbsid = forwardSetting.getBbsid();
        clazz.chatid = forwardSetting.getChatid();
        clazz.isretire = forwardSetting.getIsretire();
        clazz.isstart = forwardSetting.isstart();
        clazz.state = forwardSetting.getState();
        return clazz;
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: a */
    public void mo4453a(Context context, String json) {
        try {
            NoticeInfo noticeInfo = (NoticeInfo) C41243d.m166798a().m107935r(new JSONObject(json).toString(), NoticeInfo.class);
            Intent intent = new Intent(context, (Class<?>) NoticeBodyActivity.class);
            Bundle bundle = new Bundle();
            bundle.putInt(C33668q.f128738h, noticeInfo.getId());
            bundle.putString("noticeUUID", noticeInfo.getUuid());
            bundle.putString("idCode", noticeInfo.getIdCode());
            intent.putExtras(bundle);
            if (!Activity.class.isInstance(context)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: d */
    public void mo4456d(Activity activity, String uId, String noteCid, boolean edit) {
        if (C33960f.m137134j(1000L)) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("uId", uId);
        intent.putExtra("noteId", noteCid);
        intent.putExtra("edit", edit);
        activity.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: e */
    public Fragment mo4457e(String bbsid) {
        Bundle bundle = new Bundle();
        Group group = new Group();
        group.setBbsid(bbsid);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("from", 2);
        return TopicSubListFragment.m60680cd(bundle);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: f */
    public void mo4458f(Context context, String courseid, String coursename, int isMirror, ArrayList<Clazz> clazzList) {
        Intent intent = new Intent(context, (Class<?>) CreateNoticeEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("mFrom", 1);
        Course course = new Course();
        course.clazzList = clazzList;
        course.f23564id = courseid;
        course.name = coursename;
        course.isMirror = isMirror;
        C12265d.m47318b().m47322e("course", course);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: h */
    public Fragment mo4460h() {
        return new NoticeListFragment();
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: i */
    public void mo4461i(Context context, Course course, int role, String courseId, String classId) {
        if (course != null) {
            if (course.clazzList.size() > 1) {
                Intent intentM54290e = C14125v.m54290e(context, null, course.bbsid, null, course, role, 0, course.clazzList);
                if (!Activity.class.isInstance(context)) {
                    intentM54290e.addFlags(268435456);
                }
                context.startActivity(intentM54290e);
                return;
            }
            Intent intentM54290e2 = C14125v.m54290e(context, null, course.bbsid, null, course, role, 0, course.clazzList);
            if (!Activity.class.isInstance(context)) {
                intentM54290e2.addFlags(268435456);
            }
            context.startActivity(intentM54290e2);
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: l */
    public void mo4464l(Activity activity, String data, int status, String title) {
        try {
            LiveParams liveParams = (LiveParams) C41243d.m166798a().m107935r(new JSONObject(data).toString(), LiveParams.class);
            if (liveParams == null) {
                return;
            }
            if (liveParams.getIsYunShi() == 1) {
                C21727k1.m86033i(activity, liveParams, title);
            } else if (status == 4) {
                C16651j3.m64717k(activity, data, title);
            } else {
                C16651j3.m64722p(activity, data, title);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: m */
    public void mo4465m(Context context, Course2 course, Knowledge2 chapter) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(17);
        ForwardCourse forwardCourse = new ForwardCourse();
        forwardCourse.setId(course.getCourseId());
        forwardCourse.setName(course.name);
        forwardCourse.setImageurl(course.imageurl);
        forwardCourse.setTeacherfactor(course.teacherfactor);
        ArrayList arrayList = new ArrayList();
        arrayList.add(forwardCourse);
        CourseList courseList = new CourseList();
        courseList.setData(arrayList);
        ForwardSetting forwardSetting = new ForwardSetting();
        forwardSetting.setCourse(courseList);
        forwardSetting.setChapterid(chapter.f21929id);
        AttCourse attCourse = new AttCourse();
        attCourse.setforwardCourse(forwardSetting);
        attCourse.setKnowledgeId(chapter.f21929id);
        attCourse.setKnowledgeLogo(course.imageurl);
        if ("Dot".equals(course.bulletformat)) {
            attCourse.setKnowledgeLabel(chapter.name);
        } else {
            attCourse.setKnowledgeLabel(chapter.label + chapter.name);
        }
        List<KnowledgeCard> list = chapter.cardList;
        if (list != null && !list.isEmpty()) {
            attCourse.setCardId(chapter.cardList.get(0).f21930id);
        }
        attCourse.setKnowledgeUrl(String.format(C40267b.f146614d + "phone/nodedetailcontroller/visitnodedetail?courseId=%s&knowledgeId=%s", course.getCourseId(), chapter.f21929id));
        attCourse.setCourseName(course.name);
        attachment.setAtt_course(attCourse);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        C13449m.m51823M(context, sourceData);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: n */
    public void mo4466n(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ResCourseFragment.class);
        Bundle bundle = new Bundle();
        bundle.putInt("toolBar", 1);
        bundle.putInt("mode", 26929);
        bundle.putBoolean("filterCourse", true);
        intent.putExtras(bundle);
        C8107h.m31046a(activity, ResCourseFragment.class, bundle);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: o */
    public void mo4467o(Context context, final InterfaceC7382u callback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add("100000001");
        arrayList.add("100000017");
        Intent intentM84850Ba = ResourceSelectorFragment.m84850Ba(context, ResourceSelectorFragment.OPEN_MODE.LOCAL_SELECT_SPECIAL_CHAPTER.ordinal(), false, arrayList, null, 0, false);
        if (!Activity.class.isInstance(context)) {
            intentM84850Ba.addFlags(268435456);
        }
        context.startActivity(intentM84850Ba);
        C21592x.m85366d().m85374i(new b());
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: s */
    public void mo4471s(Context context, String title, int usetool, String url, Course course) {
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(url);
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(context, (Class<?>) WebAppCommonViewer.class);
        intent.putExtra("webViewerParams", webViewerParams);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: u */
    public void mo4473u(Activity activity, String json) {
        LiveParams liveParams;
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("description");
            if (C26117w.m106865q(strOptString) && (jSONObjectOptJSONObject = jSONObject.optJSONObject("description")) != null) {
                strOptString = jSONObjectOptJSONObject.toString();
            }
            if (!C26117w.m106865q(strOptString) && (liveParams = (LiveParams) C41243d.m166798a().m107935r(strOptString, LiveParams.class)) != null) {
                if (liveParams.getIsYunShi() == 1) {
                    C21727k1.m86033i(activity, liveParams, liveParams.getLiveTitle());
                } else {
                    C16651j3.m64722p(activity, strOptString, TextUtils.isEmpty(liveParams.getLiveTitle()) ? liveParams.getViewerName() : liveParams.getLiveTitle());
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: w */
    public void mo4475w(Context context, Course course, Knowledge chapter) {
        Attachment attachment = new Attachment();
        attachment.setAttachmentType(17);
        ForwardCourse forwardCourse = new ForwardCourse();
        forwardCourse.setId(course.f23564id);
        forwardCourse.setName(course.name);
        forwardCourse.setImageurl(course.imageurl);
        forwardCourse.setTeacherfactor(course.teacherfactor);
        ArrayList arrayList = new ArrayList();
        arrayList.add(forwardCourse);
        CourseList courseList = new CourseList();
        courseList.setData(arrayList);
        ForwardSetting forwardSetting = new ForwardSetting();
        forwardSetting.setCourse(courseList);
        forwardSetting.setChapterid(chapter.f23564id);
        AttCourse attCourse = new AttCourse();
        attCourse.setforwardCourse(forwardSetting);
        attCourse.setKnowledgeId(chapter.f23564id);
        attCourse.setKnowledgeLogo(course.imageurl);
        attCourse.setKnowledgeLabel(chapter.name);
        List<Card> list = chapter.cardList;
        if (list != null && !list.isEmpty()) {
            attCourse.setCardId(chapter.cardList.get(0).f23564id);
        }
        attCourse.setKnowledgeUrl(String.format(C40267b.f146614d + "phone/nodedetailcontroller/visitnodedetail?courseId=%s&knowledgeId=%s", course.f23564id, chapter.f23564id));
        attCourse.setCourseName(course.name);
        attachment.setAtt_course(attCourse);
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(9);
        sourceData.setChatAttachment(attachment);
        C13449m.m51823M(context, sourceData);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: x */
    public void mo4476x(Context context, String bbsid) {
        Intent intent = new Intent(context, (Class<?>) GroupMemberActivity.class);
        Bundle bundle = new Bundle();
        Group group = new Group();
        group.setBbsid(bbsid);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, group);
        bundle.putInt("intent_from", GroupMemberFragment.f51903M);
        intent.putExtra("args", bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: y */
    public void mo4477y(Activity activity, int requestCode) {
        C23366y.m93667a(activity, activity.getString(C8207R.string.import_course_resource_lib), C35143b.m139377b(0), requestCode);
    }

    /* renamed from: I */
    public static /* synthetic */ void m4440I(String str) {
        EMConversation conversation = EMClient.getInstance().chatManager().getConversation(str);
        if (conversation != null) {
            conversation.markAllMessagesAsRead();
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: A */
    public int mo4441A(Context context, String chatId) {
        EMConversation conversation;
        if (C26117w.m106865q(chatId) || EMClient.getInstance().chatManager() == null || (conversation = EMClient.getInstance().chatManager().getConversation(chatId)) == null) {
            return 0;
        }
        return conversation.getUnreadMsgCount();
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: E */
    public String mo4445E(Context context) {
        return AccountManager.m97946E().m97969F().getUid();
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: b */
    public void mo4454b(Activity activity, String json) {
        WebViewerParams webViewerParamsM93678i = C23367z.m93678i(json);
        if (webViewerParamsM93678i != null && !C26117w.m106867s(webViewerParamsM93678i.getUrl())) {
            if (webViewerParamsM93678i.getLoadType() == 1) {
                m4450K(activity, webViewerParamsM93678i);
            } else if (webViewerParamsM93678i.getLoadType() == 2) {
                m4451L(activity, webViewerParamsM93678i.getUrl());
            }
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: j */
    public void mo4462j(Context context, final String chatid) {
        if (C26117w.m106865q(chatid)) {
            return;
        }
        new Thread(new Runnable() { // from class: bj.a
            @Override // java.lang.Runnable
            public final void run() {
                C2985b.m4440I(chatid);
            }
        }).start();
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: k */
    public void mo4463k(Context context, String title, int usetool, String url, int closeable) {
        WebViewerParams webViewerParamsM4449J = m4449J(title, usetool, url, closeable);
        Intent intent = new Intent(context, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParamsM4449J);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: r */
    public boolean mo4470r(Context context) {
        return AccountManager.m97946E().m98019j0(AccountManager.m97946E().m97969F().getUnitConfigInfo());
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: t */
    public void mo4472t(Context context, List<String> imageList, int offset) {
        TopicImageViewerActivity.m60132C5(context, imageList, offset);
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: z */
    public void mo4478z(Context context, String json, int requestCode) {
        Attachment attachment = (Attachment) C41243d.m166798a().m107935r(json, Attachment.class);
        if (attachment != null) {
            C37913i.m155997r(context, attachment);
        }
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: g */
    public void mo4459g(Context context) {
    }

    @Override // com.chaoxing.fanya.aphone.InterfaceC6933f
    /* renamed from: c */
    public void mo4455c(final ViewMoocPetal flower, String courseid, String classid, final Activity activity) {
    }
}
