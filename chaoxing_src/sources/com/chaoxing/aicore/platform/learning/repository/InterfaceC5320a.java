package com.chaoxing.aicore.platform.learning.repository;

import androidx.lifecycle.LiveData;
import com.chaoxing.aicore.platform.learning.model.LearningConversation;
import com.chaoxing.aicore.platform.learning.model.LearningDataModel;
import com.chaoxing.aicore.platform.learning.model.LearningRobot;
import com.chaoxing.aicore.platform.learning.model.LearningSourceKey;
import com.chaoxing.aicore.platform.learning.model.LearningSpecial;
import com.chaoxing.aicore.platform.learning.model.LearningWelcome;
import com.chaoxing.aicore.platform.learning.upload.LearningUploadData;
import java.util.List;
import java.util.Map;
import okhttp3.MultipartBody;
import p352t4.C7271r;
import retrofit2.InterfaceC6804d;
import t80.InterfaceC7305a;
import t80.InterfaceC7307c;
import t80.InterfaceC7309e;
import t80.InterfaceC7310f;
import t80.InterfaceC7319o;
import t80.InterfaceC7324t;
import t80.InterfaceC7325u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.learning.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5320a {

    /* renamed from: a */
    public static final String f15403a = "https://stat2-ans.chaoxing.com/";

    @InterfaceC7310f("study-ai/api/new-conversation")
    /* renamed from: a */
    InterfaceC6804d<LearningDataModel<LearningConversation>> m16312a(@InterfaceC7324t("courseid") String courseId, @InterfaceC7324t("clazzids") String clazzIds, @InterfaceC7324t("cpi") String personId, @InterfaceC7324t("mode") int mode);

    @InterfaceC7319o("study-ai/api/feedback")
    @InterfaceC7309e
    /* renamed from: b */
    LiveData<C7271r<LearningDataModel<String>>> m16313b(@InterfaceC7307c("courseid") String courseId, @InterfaceC7307c("recordid") String recordId, @InterfaceC7307c("reasonType") String reasonType, @InterfaceC7307c("content") String content);

    @InterfaceC7310f("stat2/study-ai/api/datasource")
    /* renamed from: c */
    InterfaceC6804d<LearningDataModel<LearningSourceKey>> m16314c(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7310f("study-ai/api/chat-cancel")
    /* renamed from: d */
    InterfaceC6804d<LearningDataModel<String>> m16315d(@InterfaceC7324t("courseid") String courseId, @InterfaceC7324t("uid") String uid, @InterfaceC7324t("conversationid") String conversationid);

    @InterfaceC7310f("study-ai/api/update-record")
    /* renamed from: e */
    LiveData<C7271r<LearningDataModel<String>>> m16316e(@InterfaceC7324t("courseid") String courseId, @InterfaceC7324t("recordid") String recordId, @InterfaceC7324t("praise") int praise);

    @InterfaceC7310f("study-ai/api/datasource")
    /* renamed from: f */
    InterfaceC6804d<LearningDataModel<LearningSourceKey>> m16317f(@InterfaceC7325u Map<String, String> params);

    @InterfaceC7310f("stat2/study-ai/api/welcome/data")
    /* renamed from: g */
    InterfaceC6804d<LearningDataModel<LearningWelcome>> m16318g(@InterfaceC7324t("courseid") String courseId, @InterfaceC7324t("clazzid") String clazzId, @InterfaceC7324t("cpi") String personId);

    @InterfaceC7319o("study-ai/api/info")
    @InterfaceC7309e
    /* renamed from: h */
    InterfaceC6804d<LearningDataModel<LearningRobot>> m16319h(@InterfaceC7307c("courseid") String courseId, @InterfaceC7307c("clazzids") String clazzIds, @InterfaceC7307c("cpi") String personId);

    @InterfaceC7319o("study-ai/api/upload-file")
    /* renamed from: i */
    InterfaceC6804d<LearningDataModel<LearningUploadData>> m16320i(@InterfaceC7325u Map<String, String> queryParam, @InterfaceC7305a MultipartBody body);

    @InterfaceC7310f("study-ai/api/last-record")
    /* renamed from: j */
    InterfaceC6804d<LearningDataModel<String>> m16321j(@InterfaceC7324t("courseid") String courseId);

    @InterfaceC7319o("stat2/study-ai/api/special-data/list")
    @InterfaceC7309e
    /* renamed from: k */
    LiveData<C7271r<LearningDataModel<List<LearningSpecial>>>> m16322k(@InterfaceC7307c("courseid") String courseId, @InterfaceC7307c("clazzids") String clazzIds, @InterfaceC7307c("cpi") String personId, @InterfaceC7307c("dataSourceType") String dataSourceType);
}
