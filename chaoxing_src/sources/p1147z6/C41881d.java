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
import com.chaoxing.aivoice.C5945a;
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
/* renamed from: z6.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41881d implements InterfaceC41878a {
    @Override // p1147z6.InterfaceC41878a
    /* renamed from: A */
    public Fragment mo91609A(Context context, AiWebParams webParams) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: H */
    public AbstractC39464e mo91616H(AbstractC39461b uploadManager) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: K */
    public AbstractC40454m mo91619K(AbstractC40445d askMessage, String msgId, AiData aiData, Uri uri) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: L */
    public LiveData<AiCallData<Integer>> mo91620L(Context context, String puid) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: M */
    public AbstractC33542a mo91621M() {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: N */
    public AbstractC38105b mo91622N() {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: O */
    public AbstractC40017b<AbstractC40454m> mo91623O() {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: P */
    public C40206j mo91624P(int type) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: R */
    public LiveData<Boolean> mo91626R(Context context, String puid, String[] noticeInfo) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: g */
    public LiveData<CozeDataModel<List<AiOcrItemResult>>> mo91635g(Context context, Uri uri) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: h */
    public boolean mo91636h(Activity activity) {
        return true;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: i */
    public AbstractC0095e mo91637i(LifecycleOwner owner) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: j */
    public boolean mo91638j() {
        return false;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: l */
    public AbstractC41137a mo91640l(Fragment fragment, WebView webView) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: n */
    public LiveData<AiCallData<Long>> mo91642n(Context context, String puid) {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: o */
    public boolean mo91643o() {
        return false;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: q */
    public MediatorLiveData<List<AiNoticeCache>> mo91645q() {
        return null;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: r */
    public boolean mo91646r(Context context, String puid, String[] noticeInfos) {
        return false;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: B */
    public ShareTool mo91610B() {
        return new C5945a();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: C */
    public String mo91611C() {
        return "";
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: I */
    public long mo91617I(Context context, String puid) {
        return 0L;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: G */
    public void mo91615G() {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: D */
    public void mo91612D(Activity activity) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: J */
    public void mo91618J(Context context) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: u */
    public void mo91649u(Context context) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: v */
    public void mo91650v(Context context) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: E */
    public void mo91613E(String puid, List<AiNoticeCache> aiNoticeCaches) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: Q */
    public void mo91625Q(Context context, String eventId) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: a */
    public void mo91629a(Context context, AiNoticeCache mMessage) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: e */
    public void mo91633e(Context context, C40447f message) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: f */
    public void mo91634f(Context context, AiAgentFile agentFile) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: k */
    public void mo91639k(Context context, int type) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: p */
    public void mo91644p(Context context, Uri uri) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: s */
    public void mo91647s(Context context, StudentAffairsRobot robot) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: t */
    public void mo91648t(Context context, String puid) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: y */
    public void mo91653y(Context context, AbstractC40454m message) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: z */
    public void mo91654z(FragmentActivity fragmentActivity, String content) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: b */
    public void mo91630b(Context context, C40450i message, AiIntentData data) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: c */
    public void mo91631c(Context context, C40455n message, AiData.MicroApp microApp) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: d */
    public void mo91632d(Context context, AbstractC40454m message, AiData.MenuItem menuItem) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: m */
    public void mo91641m(Context context, AbstractC40454m message, Uri uri) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: w */
    public void mo91651w(Context context, String name, String url) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: x */
    public void mo91652x(Context context, AbstractC40454m message, Object object) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: F */
    public void mo91614F(Context context, AbstractC40454m message, Uri uri, @NonNull C0096f cloudSetting) {
    }
}
