package com.chaoxing.mobile.player.course.model;

import anet.channel.entity.ConnType;
import ax.C2815a;
import com.android.common.utils.UnicodeUtil;
import com.chaoxing.fanya.aphone.p212ui.video.VideoLineBean;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.player.course.model.TestItem;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.model.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C20572d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.player.course.model.d$a */
    public class a extends C2815a<List<TestItem>> {
    }

    /* renamed from: a */
    public static Result m81454a(String json) {
        Result result = new Result();
        if (!C26117w.m106865q(json)) {
            try {
                JSONArray jSONArray = new JSONArray(json);
                if (jSONArray.length() > 0) {
                    String strOptString = jSONArray.optJSONObject(0).optString("url");
                    result.setStatus(1);
                    result.setData(strOptString);
                    return result;
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return result;
            }
        }
        return result;
    }

    /* renamed from: b */
    public static Result m81455b(String json) {
        Result result = new Result();
        if (C26117w.m106867s(json)) {
            return result;
        }
        try {
            JSONArray jSONArray = new JSONArray(json);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i11);
                String strOptString = jSONObjectOptJSONObject.optString("style");
                if ("QUIZ".equals(strOptString) || "IMG".equals(strOptString) || "WEB".equals(strOptString) || "FACE".equals(strOptString) || Objects.equals(TestItem.STYLE.PPT.name(), strOptString) || Objects.equals(TestItem.STYLE.ANNOTATION.name(), strOptString)) {
                    ArrayList arrayList2 = (ArrayList) C40262a.m163449b(jSONObjectOptJSONObject.optString("datas"), new a().m2969g());
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((TestItem) it.next()).setStyle(strOptString);
                    }
                    arrayList.addAll(arrayList2);
                }
            }
            result.setData(arrayList);
            result.setStatus(1);
            return result;
        } catch (Exception e11) {
            e11.printStackTrace();
            return result;
        }
    }

    /* renamed from: c */
    public static CourseVideo m81456c(String json, String title) {
        String str;
        CourseVideo courseVideo = new CourseVideo();
        try {
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("http");
            if (strOptString.indexOf("?") >= 0) {
                str = strOptString + "&_rd=" + System.currentTimeMillis();
            } else {
                str = strOptString + "?_rd=" + System.currentTimeMillis();
            }
            String strOptString2 = jSONObject.optString("videoName");
            if (!C33960f.m137127c(strOptString2)) {
                title = strOptString2;
            }
            courseVideo.setTitle(title);
            courseVideo.setUrl(str);
            courseVideo.setDuration(jSONObject.optInt("duration"));
            courseVideo.setOtherInfo(jSONObject.optString("otherInfo"));
            courseVideo.setObjectid(jSONObject.optString("objectid"));
            courseVideo.setJobid(jSONObject.optString("jobid"));
            courseVideo.setFastforward(jSONObject.optBoolean("fastforward"));
            courseVideo.setVbegin(jSONObject.optInt("vbegin"));
            courseVideo.setVend(jSONObject.optInt("vend"));
            courseVideo.setScreenshot(jSONObject.optString("screenshot"));
            int iOptInt = jSONObject.optInt("headOffset", -2);
            courseVideo.setHeadOffsetVersion(jSONObject.optInt("headOffsetVersion", 0));
            if (iOptInt == -2) {
                courseVideo.setHeadOffset(0);
            } else if (iOptInt == 0) {
                courseVideo.setHeadOffset(-1);
            } else {
                courseVideo.setHeadOffset(iOptInt);
            }
            courseVideo.setPlayTime(jSONObject.optInt("playTime"));
            int iOptInt2 = jSONObject.optInt("reportTimeInterval");
            if (iOptInt2 <= 0) {
                iOptInt2 = 60;
            }
            courseVideo.setReportTimeInterval(iOptInt2);
            courseVideo.setReportUrl(jSONObject.optString("reportUrl"));
            courseVideo.setKnowledgeId(jSONObject.optString("knowledgeid"));
            courseVideo.setCourseId(jSONObject.optString("courseid"));
            courseVideo.setClazzId(jSONObject.optString("clazzId"));
            courseVideo.setMid(jSONObject.optString("mid"));
            courseVideo.setInitDataUrl(jSONObject.optString("initDataUrl"));
            courseVideo.setRt(jSONObject.optDouble("rt"));
            courseVideo.setCardId(jSONObject.optString("cardid"));
            courseVideo.setCpi(jSONObject.optString("cpi"));
            courseVideo.setAid(jSONObject.optString("aid"));
            courseVideo.setVideoAutoPlay(jSONObject.optInt("videoAutoPlay"));
            courseVideo.setMarkData((MarkData) C40262a.m163448a(jSONObject.optString("markData"), MarkData.class));
            courseVideo.setShowVideoWaterMark(jSONObject.optInt("showVideoWaterMark", 1));
            courseVideo.setDoubleSpeed(jSONObject.optString("doublespeed"));
            courseVideo.setCaptureConfig(jSONObject.optString("captureConfig"));
            courseVideo.setFaceRecConfig(jSONObject.optString("faceRecConfig"));
            courseVideo.setChapterVideoTranslate(jSONObject.optString("chapterVideoTranslate"));
            courseVideo.setVideoNoteAttachment((Attachment) C40262a.m163448a(jSONObject.optString("videoNoteAttachment"), Attachment.class));
            courseVideo.setDanmu(jSONObject.optInt("danmu"));
            courseVideo.setShowAiAssistant(jSONObject.optInt("showAiAssistant"));
            courseVideo.setAiVideoInterpretation(jSONObject.optInt("aiVideoInterpretation"));
            courseVideo.setBelongschoolid(jSONObject.optString("belongschoolid"));
            courseVideo.setVideoLines(m81457d(jSONObject.optJSONArray(ConnType.PK_CDN)));
            courseVideo.setJsonStr(json);
            return courseVideo;
        } catch (Exception e11) {
            e11.printStackTrace();
            return courseVideo;
        }
    }

    /* renamed from: d */
    public static List<VideoLineBean> m81457d(JSONArray ja2) throws JSONException {
        if (ja2 == null || ja2.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < ja2.length(); i11++) {
            JSONObject jSONObject = ja2.getJSONObject(i11);
            VideoLineBean videoLineBean = new VideoLineBean();
            videoLineBean.setNetworkType(jSONObject.optInt("networkType", -1));
            videoLineBean.setResolution(jSONObject.optInt("resolution", -1));
            String strOptString = jSONObject.optString("name");
            if (strOptString.startsWith("/u")) {
                try {
                    strOptString = UnicodeUtil.decodeUnicode(strOptString);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
            videoLineBean.setLineName(strOptString);
            videoLineBean.setLineUrl(jSONObject.optString("url"));
            videoLineBean.setLine(jSONObject.optString("line"));
            videoLineBean.setPx(jSONObject.optString("px"));
            videoLineBean.setSourcetype(jSONObject.optInt("sourcetype", 0));
            arrayList.add(videoLineBean);
        }
        return arrayList;
    }
}
