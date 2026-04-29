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
import p956t4.C40175r;
import retrofit2.InterfaceC39530d;
import t80.InterfaceC40237a;
import t80.InterfaceC40239c;
import t80.InterfaceC40241e;
import t80.InterfaceC40242f;
import t80.InterfaceC40251o;
import t80.InterfaceC40256t;
import t80.InterfaceC40257u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicore.platform.learning.repository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC5846a {

    /* renamed from: a */
    public static final String f17130a = "https://stat2-ans.chaoxing.com/";

    @InterfaceC40242f("study-ai/api/new-conversation")
    /* renamed from: a */
    InterfaceC39530d<LearningDataModel<LearningConversation>> m19572a(@InterfaceC40256t("courseid") String courseId, @InterfaceC40256t("clazzids") String clazzIds, @InterfaceC40256t("cpi") String personId, @InterfaceC40256t("mode") int mode);

    @InterfaceC40251o("study-ai/api/feedback")
    @InterfaceC40241e
    /* renamed from: b */
    LiveData<C40175r<LearningDataModel<String>>> m19573b(@InterfaceC40239c("courseid") String courseId, @InterfaceC40239c("recordid") String recordId, @InterfaceC40239c("reasonType") String reasonType, @InterfaceC40239c("content") String content);

    @InterfaceC40242f("stat2/study-ai/api/datasource")
    /* renamed from: c */
    InterfaceC39530d<LearningDataModel<LearningSourceKey>> m19574c(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40242f("study-ai/api/chat-cancel")
    /* renamed from: d */
    InterfaceC39530d<LearningDataModel<String>> m19575d(@InterfaceC40256t("courseid") String courseId, @InterfaceC40256t("uid") String uid, @InterfaceC40256t("conversationid") String conversationid);

    @InterfaceC40242f("study-ai/api/update-record")
    /* renamed from: e */
    LiveData<C40175r<LearningDataModel<String>>> m19576e(@InterfaceC40256t("courseid") String courseId, @InterfaceC40256t("recordid") String recordId, @InterfaceC40256t("praise") int praise);

    @InterfaceC40242f("study-ai/api/datasource")
    /* renamed from: f */
    InterfaceC39530d<LearningDataModel<LearningSourceKey>> m19577f(@InterfaceC40257u Map<String, String> params);

    @InterfaceC40242f("stat2/study-ai/api/welcome/data")
    /* renamed from: g */
    InterfaceC39530d<LearningDataModel<LearningWelcome>> m19578g(@InterfaceC40256t("courseid") String courseId, @InterfaceC40256t("clazzid") String clazzId, @InterfaceC40256t("cpi") String personId);

    @InterfaceC40251o("study-ai/api/info")
    @InterfaceC40241e
    /* renamed from: h */
    InterfaceC39530d<LearningDataModel<LearningRobot>> m19579h(@InterfaceC40239c("courseid") String courseId, @InterfaceC40239c("clazzids") String clazzIds, @InterfaceC40239c("cpi") String personId);

    @InterfaceC40251o("study-ai/api/upload-file")
    /* renamed from: i */
    InterfaceC39530d<LearningDataModel<LearningUploadData>> m19580i(@InterfaceC40257u Map<String, String> queryParam, @InterfaceC40237a MultipartBody body);

    @InterfaceC40242f("study-ai/api/last-record")
    /* renamed from: j */
    InterfaceC39530d<LearningDataModel<String>> m19581j(@InterfaceC40256t("courseid") String courseId);

    @InterfaceC40251o("stat2/study-ai/api/special-data/list")
    @InterfaceC40241e
    /* renamed from: k */
    LiveData<C40175r<LearningDataModel<List<LearningSpecial>>>> m19582k(@InterfaceC40239c("courseid") String courseId, @InterfaceC40239c("clazzids") String clazzIds, @InterfaceC40239c("cpi") String personId, @InterfaceC40239c("dataSourceType") String dataSourceType);
}
