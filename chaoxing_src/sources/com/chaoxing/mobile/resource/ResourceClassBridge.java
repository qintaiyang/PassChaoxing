package com.chaoxing.mobile.resource;

import ae.C0133a;
import com.chaoxing.document.BookWeb;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.p246ui.ResCourseTask;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.rss.RssCollectionsInfo;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.heytap.mcssdk.constant.C27108b;
import com.rongkecloud.chat.p437db.table.ChatTableChatsProperty;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p1161zl.C41948a;
import p740le.C37439d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceClassBridge {

    /* renamed from: a */
    public static final Map<String, Object> f76910a = new HashMap<String, Object>() { // from class: com.chaoxing.mobile.resource.ResourceClassBridge.1
        {
            put(CommonNetImpl.STYPE, 0);
        }
    };

    /* renamed from: e */
    public static String m82686e(String content) {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (C26117w.m106865q(content) || (jSONObjectOptJSONObject = new JSONObject(content).optJSONObject("otherConfig")) == null) {
                return null;
            }
            return jSONObjectOptJSONObject.optString("authorPuid");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: v */
    public static Object m82703v(Resource resource) {
        YunPan yunPan = null;
        try {
            CloudDiskFile1 cloudDiskFile1 = (CloudDiskFile1) C41243d.m166798a().m107935r(resource.getContent(), CloudDiskFile1.class);
            if (C26117w.m106865q(resource.getContent())) {
                return null;
            }
            YunPan yunPan2 = (YunPan) C41243d.m166798a().m107935r(resource.getContent(), YunPan.class);
            try {
                if (!C26117w.m106865q(cloudDiskFile1.getObjectId()) || !C26117w.m106865q(yunPan2.getId())) {
                    if (C26117w.m106865q(yunPan2.getId())) {
                        yunPan2.setId(cloudDiskFile1.getObjectId());
                    }
                    return yunPan2;
                }
                JSONObject jSONObject = new JSONObject(resource.getContent());
                String strOptString = jSONObject.optString("objectIdStr");
                if (C26117w.m106865q(strOptString)) {
                    strOptString = jSONObject.optString("fileId");
                }
                yunPan2.setObjectId(strOptString);
                yunPan2.setId(strOptString);
                return yunPan2;
            } catch (Exception e11) {
                e = e11;
                yunPan = yunPan2;
                e.printStackTrace();
                return yunPan;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: C */
    public static Clazz m82677C(Resource resource) {
        Clazz clazz = new Clazz();
        Course course = new Course();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            clazz.f23564id = jSONObject.optString("id");
            clazz.bbsid = jSONObject.optString("bbsid");
            clazz.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
            clazz.name = jSONObject.optString("name");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                    course.f23564id = jSONObjectOptJSONObject2.optString("id");
                    course.isMirror = jSONObjectOptJSONObject2.optInt("isMirror", 0);
                    course.imageurl = jSONObjectOptJSONObject2.optString("imageurl");
                    course.name = jSONObjectOptJSONObject2.optString("name");
                    course.teacherfactor = jSONObjectOptJSONObject2.optString("teacherfactor");
                }
            }
            clazz.course = course;
            return clazz;
        } catch (Exception e11) {
            e11.printStackTrace();
            return clazz;
        }
    }

    /* renamed from: E */
    public static Resource m82679E(RssChannelInfo rss) {
        Resource resource = new Resource();
        resource.setCataid("100000008");
        resource.setCataName(C21232n.f78072K.get("100000008"));
        resource.setKey(rss.getUuid());
        resource.setContent(rss.getJsonStr());
        return resource;
    }

    /* renamed from: F */
    public static Resource m82680F(Object object, Account user) {
        if (object instanceof AppInfo) {
            Resource resourceM82682a = m82682a((AppInfo) object);
            resourceM82682a.setOwner(user.getUid());
            resourceM82682a.setUnitId(user.getFid());
            return resourceM82682a;
        }
        if (!(object instanceof RssChannelInfo)) {
            return null;
        }
        RssChannelInfo rssChannelInfo = (RssChannelInfo) object;
        Resource resourceM82678D = m82678D(rssChannelInfo);
        resourceM82678D.setContent(rssChannelInfo.getJsonStr());
        resourceM82678D.setOwner(user.getUid());
        resourceM82678D.setUnitId(user.getFid());
        return resourceM82678D;
    }

    /* renamed from: G */
    public static Resource m82681G(RssChannelInfo video) {
        Resource resource = new Resource();
        resource.setCataid("100000011");
        resource.setCataName(C21232n.f78072K.get("100000011"));
        resource.setKey(video.getUuid());
        resource.setContent(video.getJsonStr());
        return resource;
    }

    /* renamed from: a */
    public static Resource m82682a(AppInfo app) {
        Resource resource = new Resource();
        resource.setCataid(app.getCataId());
        resource.setCataName(C21232n.f78072K.get(app.getCataId()));
        resource.setKey(app.getAid());
        if (C26117w.m106867s(app.getJsonStr())) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("aid", app.getAid());
                jSONObject.put("cataid", app.getCataId());
                jSONObject.put("appid", app.getAppId());
                jSONObject.put("appname", app.getName());
                jSONObject.put("appurl", app.getUrl());
                jSONObject.put("available", app.getAvailable());
                jSONObject.put("needLogin", app.getNeedLogin());
                jSONObject.put("loginId", app.getLoginId());
                jSONObject.put("description", app.getDescription());
                resource.setContent(jSONObject.toString());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        } else {
            resource.setContent(app.getJsonStr());
        }
        resource.setOwner(app.getOwner());
        resource.setUnitId(app.getUnitId());
        return resource;
    }

    /* renamed from: b */
    public static Resource m82683b(RssChannelInfo audio) {
        Resource resource = new Resource();
        resource.setCataid("100000012");
        resource.setCataName(C21232n.f78072K.get("100000012"));
        resource.setKey(audio.getUuid());
        resource.setContent(audio.getJsonStr());
        return resource;
    }

    /* renamed from: c */
    public static Resource m82684c(FolderInfo folder) {
        Resource resource = new Resource();
        resource.setCataid("100000017");
        resource.setCataName("文件夹");
        resource.setKey(folder.getCfid() + "");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cfid", folder.getCfid());
            jSONObject.put("folderName", folder.getFolderName());
            jSONObject.put("subsCount", folder.getSubsCount());
            jSONObject.put("uid", folder.getUid());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        resource.setContent(jSONObject.toString());
        return resource;
    }

    /* renamed from: d */
    public static RssCollectionsInfo m82685d(Resource resource) {
        RssCollectionsInfo rssCollectionsInfo = new RssCollectionsInfo();
        rssCollectionsInfo.setCateId(resource.getCataid());
        rssCollectionsInfo.setCateName(resource.getCataName());
        rssCollectionsInfo.setOwner(resource.getOwner());
        rssCollectionsInfo.setUnitId(resource.getUnitId());
        return rssCollectionsInfo;
    }

    /* renamed from: f */
    public static Resource m82687f(RssChannelInfo newspaper) {
        Resource resource = new Resource();
        resource.setCataid("100000005");
        resource.setCataName(C21232n.f78072K.get("100000005"));
        resource.setKey(newspaper.getUuid());
        resource.setContent(newspaper.getJsonStr());
        return resource;
    }

    /* renamed from: h */
    public static RssChannelInfo m82689h(Resource resource) {
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssChannelInfo.setUuid(jSONObject.optString(C41948a.c.f152355i));
            rssChannelInfo.setCataId(jSONObject.optString("cataid"));
            rssChannelInfo.setChannel(jSONObject.optString("audioName"));
            rssChannelInfo.setEpisode(jSONObject.optInt("itemCount"));
            rssChannelInfo.setResourceType(4);
            return rssChannelInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssChannelInfo;
        }
    }

    /* renamed from: i */
    public static Clazz m82690i(Resource resource) {
        int iIndexOf;
        int iIndexOf2;
        Clazz clazz = new Clazz();
        Course course = new Course();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            String strOptString = jSONObject.optString("id");
            clazz.cpi = jSONObject.optString("cpi");
            clazz.knowledgeId = jSONObject.optString("knowledgeId");
            clazz.comeFrom = jSONObject.optInt("comeFrom");
            clazz.f23564id = strOptString;
            if (!C26115u.m106829l(strOptString) && (iIndexOf2 = strOptString.indexOf("_fy_")) > -1) {
                clazz.f23564id = strOptString.substring(iIndexOf2 + 4);
            }
            clazz.bbsid = jSONObject.optString("bbsid");
            clazz.state = jSONObject.optInt("state", 0);
            clazz.isretire = jSONObject.optInt("isretire");
            clazz.chatid = jSONObject.optString(ChatTableChatsProperty.CHAT_ID);
            clazz.isstart = jSONObject.optBoolean("isstart");
            clazz.roletype = jSONObject.optInt("roletype");
            clazz.studentcount = jSONObject.optInt("studentcount");
            clazz.name = jSONObject.optString("name");
            clazz.beginDate = jSONObject.optString("beginDate");
            clazz.endDate = jSONObject.optString(C27108b.f102113t);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("course");
            if (jSONObjectOptJSONObject != null) {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray.length() > 0) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(0);
                    String strOptString2 = jSONObjectOptJSONObject2.optString("id");
                    course.isCourseSquare = jSONObjectOptJSONObject2.optInt("isCourseSquare", 0);
                    course.courseSquareUrl = jSONObjectOptJSONObject2.optString("courseSquareUrl");
                    course.f23564id = strOptString2;
                    if (!C26115u.m106829l(strOptString2) && (iIndexOf = strOptString2.indexOf("_fy_")) > -1) {
                        course.f23564id = strOptString2.substring(iIndexOf + 4);
                    }
                    course.isMirror = jSONObjectOptJSONObject2.optInt("isMirror", 0);
                    course.fid = jSONObjectOptJSONObject2.optString("fid");
                    course.belongschoolid = jSONObjectOptJSONObject2.optString("belongSchoolId");
                    course.imageurl = jSONObjectOptJSONObject2.optString("imageurl");
                    course.coursestate = jSONObjectOptJSONObject2.optInt("coursestate", 0);
                    course.name = jSONObjectOptJSONObject2.optString("name");
                    course.schools = jSONObjectOptJSONObject2.optString("schools");
                    course.smartCourseState = jSONObjectOptJSONObject2.optInt("smartCourseState", 0);
                    course.teacherfactor = jSONObjectOptJSONObject2.optString("teacherfactor");
                }
            }
            clazz.course = course;
            return clazz;
        } catch (Exception e11) {
            e11.printStackTrace();
            return clazz;
        }
    }

    /* renamed from: j */
    public static Course m82691j(Resource resource) {
        int iIndexOf;
        Course course = new Course();
        ArrayList<Clazz> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            String strOptString = jSONObject.optString("id");
            course.f23564id = strOptString;
            if (!C26115u.m106829l(strOptString) && (iIndexOf = strOptString.indexOf("_fy_")) > -1) {
                course.f23564id = strOptString.substring(iIndexOf + 4);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("person");
            if (jSONObjectOptJSONObject != null) {
                course.createrid = jSONObjectOptJSONObject.optJSONArray("data").optJSONObject(0).optString("userid");
            }
            course.isMirror = jSONObject.optInt("isMirror", 0);
            course.fid = jSONObject.optString("fid");
            course.isCourseSquare = jSONObject.optInt("isCourseSquare", 0);
            course.courseSquareUrl = jSONObject.optString("courseSquareUrl");
            course.imageurl = jSONObject.optString("imageurl");
            course.coursestate = jSONObject.optInt("coursestate", 0);
            course.schools = jSONObject.optString("schools");
            course.cpi = jSONObject.optString("cpi");
            course.name = jSONObject.optString("name");
            course.smartCourseState = jSONObject.optInt("smartCourseState", 0);
            course.teacherfactor = jSONObject.optString("teacherfactor");
            course.roletype = jSONObject.optInt("roletype");
            course.bbsid = jSONObject.optString("bbsid");
            course.appinfo = jSONObject.optString("appInfo");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("clazz");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i11);
                    Clazz clazz = new Clazz();
                    clazz.f23564id = jSONObjectOptJSONObject2.optString("clazzId");
                    clazz.name = jSONObjectOptJSONObject2.optString("clazzName");
                    clazz.studentcount = jSONObjectOptJSONObject2.optInt("clazzStudentCount");
                    clazz.chatid = jSONObjectOptJSONObject2.optString(ChatTableChatsProperty.CHAT_ID);
                    arrayList.add(clazz);
                }
            }
            course.clazzList = arrayList;
            return course;
        } catch (Exception e11) {
            e11.printStackTrace();
            return course;
        }
    }

    /* renamed from: k */
    public static FolderInfo m82692k(Resource resource) {
        FolderInfo folderInfo = new FolderInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            folderInfo.setCfid(jSONObject.optLong("cfid"));
            folderInfo.setFolderName(jSONObject.optString("folderName"));
            folderInfo.setSubsCount(jSONObject.optInt("subsCount"));
            folderInfo.setUid(jSONObject.optString("uid"));
            folderInfo.setCpi(jSONObject.optString("cpi"));
            if (jSONObject.has("isOpen")) {
                folderInfo.setIsOpen(jSONObject.optString("isOpen"));
            }
            if (jSONObject.has("teacherTeamNameStr")) {
                folderInfo.setTeacherTeamNameStr(jSONObject.optString("teacherTeamNameStr"));
            }
            if (jSONObject.has("clazzNameStr")) {
                folderInfo.setClazzNameStr(jSONObject.optString("clazzNameStr"));
            }
            if (jSONObject.has("mergeNameStr")) {
                folderInfo.setMergeNameStr(jSONObject.optString("mergeNameStr"));
            }
            folderInfo.setPid(jSONObject.optLong("pid"));
            folderInfo.setUnitId(resource.getUnitId());
            folderInfo.setShareType(jSONObject.optInt("shareType"));
            return folderInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return folderInfo;
        }
    }

    /* renamed from: m */
    public static RssChannelInfo m82694m(Resource resource) {
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssChannelInfo.setUuid(jSONObject.optString(C41948a.c.f152355i));
            rssChannelInfo.setChannel(jSONObject.optString("npName"));
            rssChannelInfo.setLogoUrl(jSONObject.optString(C41948a.c.f152356j));
            rssChannelInfo.setImgUrl(jSONObject.optString("cover"));
            rssChannelInfo.setAppurl(jSONObject.optString("appurl"));
            rssChannelInfo.setResourceType(2);
            return rssChannelInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssChannelInfo;
        }
    }

    /* renamed from: n */
    public static Object m82695n(Resource resource) {
        ResVideo resVideo = new ResVideo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            resVideo.setSeriesid(jSONObject.optString("seriesid"));
            resVideo.setTitle(jSONObject.optString("title"));
            resVideo.setImgUrl(jSONObject.optString("imgUrl"));
            resVideo.setCreator(jSONObject.optString("creator"));
            resVideo.setCandownload(jSONObject.optInt("candownload"));
            resVideo.setVideoItemUrl(jSONObject.optString("videoItemUrl"));
            return resVideo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return resVideo;
        }
    }

    /* renamed from: q */
    public static RssChannelInfo m82698q(Resource resource) {
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssChannelInfo.setCataId(jSONObject.optString("cataid"));
            rssChannelInfo.setCataName(jSONObject.optString("cataName"));
            rssChannelInfo.setUuid(jSONObject.optString("uuid"));
            rssChannelInfo.setChannel(jSONObject.optString("channel"));
            rssChannelInfo.setLogoUrl(jSONObject.optString("imgUrl"));
            rssChannelInfo.setSorder(jSONObject.optInt("sorder"));
            rssChannelInfo.setResourceType(5);
            return rssChannelInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssChannelInfo;
        }
    }

    /* renamed from: s */
    public static RssChannelInfo m82700s(Resource resource) {
        RssChannelInfo rssChannelInfo = new RssChannelInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssChannelInfo.setUuid(jSONObject.optString(C41948a.c.f152355i));
            rssChannelInfo.setChannel(jSONObject.optString("videoName"));
            rssChannelInfo.setCataName(jSONObject.optString("seriesId"));
            rssChannelInfo.setImgUrl(jSONObject.optString("cover"));
            rssChannelInfo.setVideoOwner(jSONObject.optString("author"));
            rssChannelInfo.setResourceType(3);
            return rssChannelInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssChannelInfo;
        }
    }

    /* renamed from: t */
    public static AppInfo m82701t(Resource resource) {
        AppInfo appInfo = new AppInfo();
        appInfo.setOwner(resource.getOwner());
        appInfo.setUnitId(resource.getUnitId());
        try {
            C37439d.m153782c(new JSONObject(resource.getContent()), appInfo);
            return appInfo;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return appInfo;
        }
    }

    /* renamed from: u */
    public static FolderInfo m82702u(Resource resource) {
        FolderInfo folderInfo = new FolderInfo();
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            if (!C26115u.m106829l(resource.getId())) {
                folderInfo.setCfid(Long.parseLong(resource.getId()));
            }
            folderInfo.setPid(jSONObject.optLong("pid"));
            folderInfo.setFolderName(jSONObject.optString("folderName"));
            folderInfo.setLogopath(jSONObject.optString("logopath"));
            folderInfo.setUseClientTool(jSONObject.optInt("useClientTool"));
            folderInfo.setHasSubItem(jSONObject.optInt("hasSubItem"));
            folderInfo.setResurl(jSONObject.optString("resurl"));
            folderInfo.setUid(jSONObject.optString("uid"));
            folderInfo.setUnitId(resource.getUnitId());
            return folderInfo;
        } catch (Exception e11) {
            e11.printStackTrace();
            return folderInfo;
        }
    }

    /* renamed from: x */
    public static Group m82705x(Resource resource) {
        Group group = new Group();
        try {
            return (Group) C41243d.m166798a().m107935r(new JSONObject(resource.getContent()).toString(), Group.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return group;
        }
    }

    /* renamed from: z */
    public static Region m82707z(Resource resource) {
        return C26117w.m106865q(resource.getContent()) ? new Region() : (Region) C41243d.m166798a().m107935r(resource.getContent(), Region.class);
    }

    /* renamed from: A */
    public static Object m82675A(Resource resource) {
        int i11;
        if (C21232n.m83839h(resource.getCataid())) {
            return m82701t(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000002")) {
            if (resource.getKey().contains("tea")) {
                return m82691j(resource);
            }
            return m82690i(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000005")) {
            return m82694m(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000008")) {
            return m82698q(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000011")) {
            return m82700s(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000012")) {
            return m82689h(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000017")) {
            return m82692k(resource);
        }
        if (Objects.equals(resource.getCataid(), "100000014")) {
            return m82702u(resource);
        }
        if (C26117w.m106852d(resource.getCataid(), "100000016")) {
            return m82695n(resource);
        }
        if (C26117w.m106852d(resource.getCataid(), "100000015")) {
            return m82696o(resource);
        }
        if (!C26117w.m106852d(resource.getCataid(), "100000013") && !C26117w.m106852d(resource.getCataid(), "100000024")) {
            if (C26117w.m106852d(resource.getCataid(), "100000018")) {
                return m82707z(resource);
            }
            if (!C26117w.m106852d(resource.getCataid(), "100000019") && !C26117w.m106852d(resource.getCataid(), "100000036")) {
                if (C26117w.m106852d(resource.getCataid(), "100000020")) {
                    return m82676B(resource);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000021")) {
                    return m82706y(resource);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000013")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), Group.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000023")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), NoteBook.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000026")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResMicroCourse.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000027")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ExcellentCourse.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000028")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResNotice.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000027")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ExcellentCourse.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000022")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResLive.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000032")) {
                    return m82677C(resource);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000033")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResCourseTask.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000031")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), InviteCode.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000034")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResXyCourse.class);
                }
                if (C26117w.m106852d(resource.getCataid(), "100000035")) {
                    return C41243d.m166798a().m107935r(resource.getContent(), ResActive.class);
                }
                if (Objects.equals(resource.getCataid(), "100000004")) {
                    try {
                        i11 = Integer.parseInt(resource.getKey().split("_")[0]);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        i11 = -1;
                    }
                    if (i11 == 4) {
                        return C0133a.m637b(resource.getContent(), BookWeb.class);
                    }
                    if (i11 == 14) {
                        return C0133a.m637b(resource.getContent(), YunPan.class);
                    }
                }
                return null;
            }
            return m82703v(resource);
        }
        return m82705x(resource);
    }

    /* renamed from: B */
    public static ResTopic m82676B(Resource resource) {
        return (ResTopic) C41243d.m166798a().m107935r(resource.getContent(), ResTopic.class);
    }

    /* renamed from: D */
    public static Resource m82678D(RssChannelInfo channelInfo) {
        if (channelInfo.getResourceType() == 2) {
            return m82687f(channelInfo);
        }
        if (channelInfo.getResourceType() == 5) {
            return m82679E(channelInfo);
        }
        if (channelInfo.getResourceType() == 3) {
            return m82681G(channelInfo);
        }
        if (channelInfo.getResourceType() == 4) {
            return m82683b(channelInfo);
        }
        return null;
    }

    /* renamed from: g */
    public static RssCollectionsInfo m82688g(Resource resource) {
        RssCollectionsInfo rssCollectionsInfoM82685d = m82685d(resource);
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssCollectionsInfoM82685d.setSiteId(jSONObject.optString(C41948a.c.f152355i));
            rssCollectionsInfoM82685d.setSiteName(jSONObject.optString("audioName"));
            rssCollectionsInfoM82685d.setAudioEpisode(jSONObject.optInt("itemCount"));
            rssCollectionsInfoM82685d.setResourceType(4);
            return rssCollectionsInfoM82685d;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssCollectionsInfoM82685d;
        }
    }

    /* renamed from: l */
    public static RssCollectionsInfo m82693l(Resource resource) {
        RssCollectionsInfo rssCollectionsInfoM82685d = m82685d(resource);
        rssCollectionsInfoM82685d.setCateId(resource.getCataid());
        rssCollectionsInfoM82685d.setCateName(resource.getCataName());
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssCollectionsInfoM82685d.setSiteId(jSONObject.optString(C41948a.c.f152355i));
            rssCollectionsInfoM82685d.setSiteName(jSONObject.optString("npName"));
            rssCollectionsInfoM82685d.setCover(jSONObject.optString("cover"));
            rssCollectionsInfoM82685d.setLogoUrl(jSONObject.optString(C41948a.c.f152356j));
            rssCollectionsInfoM82685d.setResourceType(2);
            return rssCollectionsInfoM82685d;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssCollectionsInfoM82685d;
        }
    }

    /* renamed from: o */
    public static Object m82696o(Resource resource) {
        if (resource.getContent() != null) {
            return ResWeb.parse(resource.getContent());
        }
        return null;
    }

    /* renamed from: p */
    public static RssCollectionsInfo m82697p(Resource resource) {
        RssCollectionsInfo rssCollectionsInfoM82685d = m82685d(resource);
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssCollectionsInfoM82685d.setCateId(jSONObject.optString("cataid"));
            rssCollectionsInfoM82685d.setCateName(jSONObject.optString("cataName"));
            rssCollectionsInfoM82685d.setSiteId(jSONObject.optString("uuid"));
            rssCollectionsInfoM82685d.setSiteName(jSONObject.optString("channel"));
            rssCollectionsInfoM82685d.setLogoUrl(jSONObject.optString("imgUrl"));
            rssCollectionsInfoM82685d.setResourceType(5);
            return rssCollectionsInfoM82685d;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssCollectionsInfoM82685d;
        }
    }

    /* renamed from: r */
    public static RssCollectionsInfo m82699r(Resource resource) {
        RssCollectionsInfo rssCollectionsInfoM82685d = m82685d(resource);
        try {
            JSONObject jSONObject = new JSONObject(resource.getContent());
            rssCollectionsInfoM82685d.setSiteId(jSONObject.optString(C41948a.c.f152355i));
            rssCollectionsInfoM82685d.setSiteName(jSONObject.optString("videoName"));
            rssCollectionsInfoM82685d.setCateName(jSONObject.optString("seriesId"));
            rssCollectionsInfoM82685d.setCover(jSONObject.optString("cover"));
            rssCollectionsInfoM82685d.setAbstracts(jSONObject.optString("author"));
            rssCollectionsInfoM82685d.setResourceType(3);
            return rssCollectionsInfoM82685d;
        } catch (JSONException e11) {
            e11.printStackTrace();
            return rssCollectionsInfoM82685d;
        }
    }

    /* renamed from: w */
    public static Object m82704w(Resource resource) {
        if (C21232n.m83839h(resource.getCataid())) {
            return m82701t(resource);
        }
        if (!Objects.equals(resource.getCataid(), "100000002")) {
            if (Objects.equals(resource.getCataid(), "100000005")) {
                return m82693l(resource);
            }
            if (Objects.equals(resource.getCataid(), "100000008")) {
                return m82697p(resource);
            }
            if (Objects.equals(resource.getCataid(), "100000011")) {
                return m82699r(resource);
            }
            if (Objects.equals(resource.getCataid(), "100000012")) {
                return m82688g(resource);
            }
            return null;
        }
        return null;
    }

    /* renamed from: y */
    public static ResNote m82706y(Resource resource) {
        return (ResNote) C41243d.m166798a().m107935r(resource.getContent(), ResNote.class);
    }
}
