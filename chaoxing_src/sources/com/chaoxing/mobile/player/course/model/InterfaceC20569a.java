package com.chaoxing.mobile.player.course.model;

import androidx.lifecycle.LiveData;
import com.chaoxing.videoplayer.model.LanguageData;
import com.fanzhou.loader.Result;
import de.C32518b;
import okhttp3.ResponseBody;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40261y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.player.course.model.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public interface InterfaceC20569a {

    /* renamed from: a */
    public static final String f75642a = "?otherInfo=%s&playingTime=%s&duration=%d&akid=null&jobid=%s&clipTime=%s&clazzId=%s&objectId=%s&userid=%s&isdrag=%d&enc=%s&rt=%s&dtype=Video&view=json";

    /* renamed from: b */
    public static final String f75643b = "https://convertservice.chaoxing.com/";

    @InterfaceC40242f
    /* renamed from: a */
    InterfaceC39530d<ResponseBody> m81416a(@InterfaceC40261y String url);

    @InterfaceC40242f("richvideo/subtitle")
    /* renamed from: b */
    InterfaceC39530d<Result> m81417b(@InterfaceC40256t("mid") String mid, @InterfaceC40256t("view") String view);

    @InterfaceC40242f
    /* renamed from: c */
    InterfaceC39530d<Result> m81418c(@InterfaceC40261y String url);

    @InterfaceC40242f
    /* renamed from: d */
    InterfaceC39530d<Result> m81419d(@InterfaceC40261y String url);

    @InterfaceC40251o("knowledge/getknowledgecurvideo")
    @InterfaceC40241e
    /* renamed from: e */
    LiveData<C32518b<Result<NextPlayerVideo>>> m81420e(@InterfaceC40239c("courseid") String courseid, @InterfaceC40239c("clazzid") String clazzid, @InterfaceC40239c("knowledgeid") String knowledgeId, @InterfaceC40239c("cpi") String cpi, @InterfaceC40239c("mid") String mid);

    @InterfaceC40242f
    /* renamed from: f */
    InterfaceC39530d<CourseDotRes> m81421f(@InterfaceC40261y String url);

    @InterfaceC40242f("srt/querySrtResult")
    /* renamed from: g */
    LiveData<C32518b<LanguageData>> m81422g(@InterfaceC40256t("objectid") String objectId);

    @InterfaceC40242f("knowledge/getnextknowledgevideo")
    /* renamed from: h */
    LiveData<C32518b<Result<NextPlayerVideo>>> m81423h(@InterfaceC40256t("clazzId") String clazzId, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("knowledgeId") String knowledgeId, @InterfaceC40256t("cardId") String cardId, @InterfaceC40256t("cpi") String cpi, @InterfaceC40256t("attachmentId") String aid, @InterfaceC40256t("isPhone") int isPhone);
}
