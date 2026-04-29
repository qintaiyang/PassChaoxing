package p1147z6;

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
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoice.ShareTool;
import java.util.List;
import p006a5.AbstractC0095e;
import p006a5.C0096f;
import p1040w6.AbstractC41137a;
import p615h5.AbstractC33542a;
import p803o6.AbstractC38105b;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p943s6.AbstractC40017b;
import p958t6.C40206j;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40447f;
import p978u5.C40450i;
import p978u5.C40455n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: z6.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public interface InterfaceC41878a {
    /* renamed from: A */
    Fragment mo91609A(Context context, AiWebParams params);

    /* renamed from: B */
    ShareTool mo91610B();

    /* renamed from: C */
    String mo91611C();

    /* renamed from: D */
    void mo91612D(Activity activity);

    /* renamed from: E */
    void mo91613E(String puid, List<AiNoticeCache> aiNoticeCaches);

    /* renamed from: F */
    void mo91614F(Context context, AbstractC40454m message, Uri uri, @NonNull C0096f cloudSetting);

    /* renamed from: G */
    void mo91615G();

    /* renamed from: H */
    AbstractC39464e mo91616H(AbstractC39461b uploadManager);

    /* renamed from: I */
    long mo91617I(Context context, String puid);

    /* renamed from: J */
    void mo91618J(Context context);

    /* renamed from: K */
    AbstractC40454m mo91619K(AbstractC40445d askMessage, String msgId, AiData aiData, Uri uri);

    /* renamed from: L */
    LiveData<AiCallData<Integer>> mo91620L(Context context, String puid);

    /* renamed from: M */
    AbstractC33542a mo91621M();

    /* renamed from: N */
    AbstractC38105b mo91622N();

    /* renamed from: O */
    AbstractC40017b<AbstractC40454m> mo91623O();

    /* renamed from: P */
    C40206j mo91624P(int type);

    /* renamed from: Q */
    void mo91625Q(Context context, String eventId);

    /* renamed from: R */
    LiveData<Boolean> mo91626R(Context context, String puid, String[] noticeInfo);

    /* renamed from: a */
    void mo91629a(Context context, AiNoticeCache mMessage);

    /* renamed from: b */
    void mo91630b(Context context, C40450i message, AiIntentData data);

    /* renamed from: c */
    void mo91631c(Context context, C40455n message, AiData.MicroApp microApp);

    /* renamed from: d */
    void mo91632d(Context context, AbstractC40454m message, AiData.MenuItem menuItem);

    /* renamed from: e */
    void mo91633e(Context context, C40447f message);

    /* renamed from: f */
    void mo91634f(Context context, AiAgentFile agentFile);

    /* renamed from: g */
    LiveData<CozeDataModel<List<AiOcrItemResult>>> mo91635g(Context context, Uri uri);

    /* renamed from: h */
    boolean mo91636h(Activity activity);

    /* renamed from: i */
    AbstractC0095e mo91637i(LifecycleOwner owner);

    /* renamed from: j */
    boolean mo91638j();

    /* renamed from: k */
    void mo91639k(Context context, int type);

    /* renamed from: l */
    AbstractC41137a mo91640l(Fragment fragment, WebView webView);

    /* renamed from: m */
    void mo91641m(Context context, AbstractC40454m message, Uri uri);

    /* renamed from: n */
    LiveData<AiCallData<Long>> mo91642n(Context context, String puid);

    /* renamed from: o */
    boolean mo91643o();

    /* renamed from: p */
    void mo91644p(Context context, Uri uri);

    /* renamed from: q */
    MediatorLiveData<List<AiNoticeCache>> mo91645q();

    /* renamed from: r */
    boolean mo91646r(Context context, String puid, String[] noticeInfos);

    /* renamed from: s */
    void mo91647s(Context context, StudentAffairsRobot robot);

    /* renamed from: t */
    void mo91648t(Context context, String puid);

    /* renamed from: u */
    void mo91649u(Context context);

    /* renamed from: v */
    void mo91650v(Context context);

    /* renamed from: w */
    void mo91651w(Context context, String name, String url);

    /* renamed from: x */
    void mo91652x(Context context, AbstractC40454m message, Object object);

    /* renamed from: y */
    void mo91653y(Context context, AbstractC40454m message);

    /* renamed from: z */
    void mo91654z(FragmentActivity fragmentActivity, String content);
}
