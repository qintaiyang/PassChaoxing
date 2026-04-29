package p414z6;

import a5.e;
import a5.f;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiOcrItemResult;
import com.chaoxing.aicore.persistent.notice.p175db.model.AiNoticeCache;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoice.ShareTool;
import java.util.List;
import p227h5.AbstractC5985a;
import p298o6.AbstractC6339b;
import p333r6.AbstractC6767b;
import p333r6.AbstractC6770e;
import p344s6.AbstractC7213b;
import p354t6.C7286j;
import p363u5.AbstractC7375d;
import p363u5.AbstractC7384m;
import p363u5.C7377f;
import p363u5.C7380i;
import p363u5.C7385n;
import p384w6.AbstractC7690a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC7909a {
    /* renamed from: A */
    Fragment mo26133A(Context context, AiWebParams params);

    /* renamed from: B */
    ShareTool mo26134B();

    /* renamed from: C */
    String mo26135C();

    /* renamed from: D */
    void mo26136D(Activity activity);

    /* renamed from: E */
    void mo26137E(String puid, List<AiNoticeCache> aiNoticeCaches);

    /* renamed from: F */
    void mo26138F(Context context, AbstractC7384m message, Uri uri, @NonNull f cloudSetting);

    /* renamed from: G */
    void mo26139G();

    /* renamed from: H */
    AbstractC6770e mo26140H(AbstractC6767b uploadManager);

    /* renamed from: I */
    long mo26141I(Context context, String puid);

    /* renamed from: J */
    void mo26142J(Context context);

    /* renamed from: K */
    AbstractC7384m mo26143K(AbstractC7375d askMessage, String msgId, AiData aiData, Uri uri);

    /* renamed from: L */
    LiveData<AiCallData<Integer>> mo26144L(Context context, String puid);

    /* renamed from: M */
    AbstractC5985a mo26145M();

    /* renamed from: N */
    AbstractC6339b mo26146N();

    /* renamed from: O */
    AbstractC7213b<AbstractC7384m> mo26147O();

    /* renamed from: P */
    C7286j mo26148P(int type);

    /* renamed from: Q */
    void mo26149Q(Context context, String eventId);

    /* renamed from: R */
    LiveData<Boolean> mo26150R(Context context, String puid, String[] noticeInfo);

    /* renamed from: a */
    void mo26151a(Context context, AiNoticeCache mMessage);

    /* renamed from: b */
    void mo26152b(Context context, C7380i message, AiIntentData data);

    /* renamed from: c */
    void mo26153c(Context context, C7385n message, AiData.MicroApp microApp);

    /* renamed from: d */
    void mo26154d(Context context, AbstractC7384m message, AiData.MenuItem menuItem);

    /* renamed from: e */
    void mo26155e(Context context, C7377f message);

    /* renamed from: f */
    void mo26156f(Context context, AiAgentFile agentFile);

    /* renamed from: g */
    LiveData<CozeDataModel<List<AiOcrItemResult>>> mo26157g(Context context, Uri uri);

    /* renamed from: h */
    boolean mo26158h(Activity activity);

    /* renamed from: i */
    e mo26159i(LifecycleOwner owner);

    /* renamed from: j */
    boolean mo26160j();

    /* renamed from: k */
    void mo26161k(Context context, int type);

    /* renamed from: l */
    AbstractC7690a mo26162l(Fragment fragment, WebView webView);

    /* renamed from: m */
    void mo26163m(Context context, AbstractC7384m message, Uri uri);

    /* renamed from: n */
    LiveData<AiCallData<Long>> mo26164n(Context context, String puid);

    /* renamed from: o */
    boolean mo26165o();

    /* renamed from: p */
    void mo26166p(Context context, Uri uri);

    /* renamed from: q */
    MediatorLiveData<List<AiNoticeCache>> mo26167q();

    /* renamed from: r */
    boolean mo26168r(Context context, String puid, String[] noticeInfos);

    /* renamed from: s */
    void mo26169s(Context context, StudentAffairsRobot robot);

    /* renamed from: t */
    void mo26170t(Context context, String puid);

    /* renamed from: u */
    void mo26171u(Context context);

    /* renamed from: v */
    void mo26172v(Context context);

    /* renamed from: w */
    void mo26173w(Context context, String name, String url);

    /* renamed from: x */
    void mo26174x(Context context, AbstractC7384m message, Object object);

    /* renamed from: y */
    void mo26175y(Context context, AbstractC7384m message);

    /* renamed from: z */
    void mo26176z(FragmentActivity fragmentActivity, String content);
}
