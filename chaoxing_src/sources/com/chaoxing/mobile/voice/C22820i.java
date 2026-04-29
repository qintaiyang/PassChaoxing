package com.chaoxing.mobile.voice;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import ax.C2815a;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.coze.bean.CozeDataModel;
import com.chaoxing.aicore.data.AiAgentFile;
import com.chaoxing.aicore.data.AiData;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.aicore.data.AiIntentExtra;
import com.chaoxing.aicore.data.AiIntentListData;
import com.chaoxing.aicore.data.AiOcrItemResult;
import com.chaoxing.aicore.data.AiResource;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.notice.p208db.model.AiNoticeCache;
import com.chaoxing.aicore.request.C5928r;
import com.chaoxing.aicore.web.AiWebParams;
import com.chaoxing.aicore.xuegong.model.StudentAffairsRobot;
import com.chaoxing.aivoice.C5945a;
import com.chaoxing.aivoice.ShareTool;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.clouddisk.C10361l;
import com.chaoxing.mobile.clouddisk.bean.CloudBaseResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDetailsResponse;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.UserProfile;
import com.chaoxing.mobile.group.p230ui.GroupReportActivity;
import com.chaoxing.mobile.main.p235ui.MainTabActivity;
import com.chaoxing.mobile.note.C17387u;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21247q;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.voice.cloud.AiCloudFileSelector;
import com.chaoxing.mobile.voice.cloud.C22812a;
import com.chaoxing.mobile.voice.cloud.C22814c;
import com.chaoxing.mobile.voice.jsprotocal.C22825e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment;
import com.chaoxing.ocr.model.ImageOcrResult;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.UnitConfigInfo;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.mine.C24703x;
import com.chaoxing.webkit.WebLink;
import com.taobao.accs.common.Constants;
import com.umeng.analytics.MobclickAgent;
import cu.C32300a;
import hk.C33665n;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import ne.C37913i;
import org.greenrobot.eventbus.EventBus;
import p006a5.AbstractC0095e;
import p006a5.C0091a;
import p006a5.C0096f;
import p011aa.C0117a;
import p032ap.C2784a;
import p032ap.C2787d;
import p049bp.C3009a;
import p049bp.C3010b;
import p1009v5.C40655h;
import p1040w6.AbstractC41137a;
import p1063wv.C41243d;
import p1145z4.C41869a;
import p1147z6.InterfaceC41878a;
import p507d7.C32434u;
import p517di.C32600h;
import p521dq.C32638a;
import p615h5.AbstractC33542a;
import p770mj.C37752a;
import p803o6.AbstractC38105b;
import p874q5.C39198a;
import p910r5.C39444a;
import p911r6.AbstractC39461b;
import p911r6.AbstractC39464e;
import p926rm.C39588a;
import p943s6.AbstractC40017b;
import p958t6.C40206j;
import p961t9.C40262a;
import p978u5.AbstractC40445d;
import p978u5.AbstractC40454m;
import p978u5.C40446e;
import p978u5.C40447f;
import p978u5.C40450i;
import p978u5.C40455n;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.voice.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22820i implements InterfaceC41878a {

    /* renamed from: b */
    public static String f84288b = "0.001";

    /* renamed from: c */
    public static String f84289c = "0";

    /* renamed from: d */
    public static int f84290d = -1;

    /* renamed from: a */
    public final Handler f84291a = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.voice.i$a */
    public class a extends C2815a<List<AiOcrItemResult>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.voice.i$b */
    public class b extends C2815a<List<Attachment>> {
        public b() {
        }
    }

    /* renamed from: T */
    public static /* synthetic */ void m91603T(AbstractC40454m abstractC40454m, Uri uri, C0096f c0096f, Context context, AiCallData aiCallData) {
        abstractC40454m.m164453S(uri, false);
        if (aiCallData != null && aiCallData.isSuccess() && aiCallData.getData() != null) {
            CloudBaseResponse cloudBaseResponse = (CloudBaseResponse) aiCallData.getData();
            if (cloudBaseResponse.getResult()) {
                abstractC40454m.mo19444T(c0096f.m429b(), 1);
                C6518a.m23606k(context, "保存成功").m23623s();
            } else if (!TextUtils.isEmpty(cloudBaseResponse.getMsg())) {
                C6518a.m23606k(context, cloudBaseResponse.getMsg()).m23623s();
            }
        }
        MessageCenter.m19324q().m19329E(abstractC40454m, new MessageSetting());
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: M */
    public AbstractC33542a mo91621M() {
        return null;
    }

    /* renamed from: W */
    public static /* synthetic */ void m91606W(Uri uri, Context context, AbstractC40454m abstractC40454m, C0096f c0096f, Uri uri2) {
        if (uri2 == null) {
            uri2 = uri;
        }
        m91608a0(context, abstractC40454m, uri2, uri, c0096f);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: A */
    public Fragment mo91609A(Context context, AiWebParams params) {
        if (params == null) {
            return null;
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(params.getUrl());
        webViewerParams.setUseClientTool(0);
        return WebAppViewerFragment.m93488qa(webViewerParams);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: B */
    public ShareTool mo91610B() {
        return new C5945a();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: H */
    public AbstractC39464e mo91616H(AbstractC39461b uploadManager) {
        return new C22814c(uploadManager);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: N */
    public AbstractC38105b mo91622N() {
        return new C22812a();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: O */
    public AbstractC40017b<AbstractC40454m> mo91623O() {
        return new C3010b();
    }

    /* renamed from: Y */
    public final void m91627Y(Context context, C40450i c40450i, AiIntentData aiIntentData) {
        if (context == null || aiIntentData == null) {
            return;
        }
        Object objM163448a = aiIntentData.getDataType() == AiIntentData.DataType.CONTACTPERSONINFO.ordinal() ? C40262a.m163448a(aiIntentData.getExtraData(), ContactPersonInfo.class) : aiIntentData.getDataType() == AiIntentData.DataType.MULTIPLEUNITSINFO.ordinal() ? C40262a.m163448a(aiIntentData.getExtraData(), CommonReceiver.class) : aiIntentData.getDataType() == AiIntentData.DataType.CONTACTSDEPARTMENTINFO.ordinal() ? C40262a.m163448a(aiIntentData.getExtraData(), ContactsDepartmentInfo.class) : aiIntentData.getDataType() == AiIntentData.DataType.GROUP.ordinal() ? C40262a.m163448a(aiIntentData.getExtraData(), Group.class) : null;
        if (objM163448a == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) CreateNoticeEditorActivity.class);
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        selPersonInfo.addItem(objM163448a);
        intent.putExtra(Constants.KEY_SEND_TYPE, "100002".equals(c40450i.m164423w0().getType()) ? 1 : 0);
        intent.putExtra(C33665n.f128666z, selPersonInfo);
        context.startActivity(intent);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: a */
    public void mo91629a(Context context, AiNoticeCache cache) {
        List list;
        if (cache == null || (list = (List) C40262a.m163449b(cache.getAttachmentJson(), new b().m2969g())) == null || list.isEmpty()) {
            return;
        }
        C37913i.m155997r(context, (Attachment) list.get(0));
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: b */
    public void mo91630b(Context context, C40450i message, AiIntentData data) {
        if (data == null) {
            return;
        }
        if ("100001".equals(message.m164423w0().getType())) {
            m91628Z(context, message.m164423w0(), data);
            return;
        }
        if (C39198a.f142503a.equals(message.m164423w0().getType())) {
            C24703x.m101058b(context, data.getTitle());
        } else if ("100002".equals(message.m164423w0().getType()) || "100003".equals(message.m164423w0().getType())) {
            m91627Y(context, message, data);
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: c */
    public void mo91631c(Context context, C40455n message, AiData.MicroApp microApp) {
        if (TextUtils.isEmpty(microApp.mobileUrl)) {
            return;
        }
        C2787d.m2907u(context, microApp.mobileUrl);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: h */
    public boolean mo91636h(Activity activity) {
        return (activity instanceof MainTabActivity) && ((MainTabActivity) activity).m66078i6();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: i */
    public AbstractC0095e mo91637i(LifecycleOwner owner) {
        return new AiCloudFileSelector(owner);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: j */
    public boolean mo91638j() throws NumberFormatException {
        float f11;
        long j11;
        if (TextUtils.equals("0", f84289c)) {
            return false;
        }
        try {
            f11 = Float.parseFloat(f84289c);
        } catch (Exception e11) {
            e11.printStackTrace();
            f11 = 0.0f;
        }
        if (f11 == 0.0f) {
            return false;
        }
        int iIntValue = new BigDecimal(1).divide(new BigDecimal(f84289c)).intValue();
        try {
            j11 = Long.parseLong(AccountManager.m97946E().m97969F().getPuid());
        } catch (Exception e12) {
            e12.printStackTrace();
            j11 = -1;
        }
        return j11 % ((long) iIntValue) < 1;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: k */
    public void mo91639k(final Context context, int type) {
        new C10361l().m39532k(AccountManager.m97946E().m97969F().getPuid(), type == 0 ? C0096f.f296f : type == 1 ? "图书" : C0096f.f297g).observeForever(new Observer() { // from class: com.chaoxing.mobile.voice.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22820i.m91602S(context, (AiCallData) obj);
            }
        });
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: l */
    public AbstractC41137a mo91640l(Fragment fragment, WebView webView) {
        return new C22825e(fragment, webView);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: o */
    public boolean mo91643o() throws NumberFormatException {
        float f11;
        long j11;
        if (f84290d == 1) {
            return true;
        }
        if (m91607X() || f84290d == 0) {
            return false;
        }
        try {
            f11 = Float.parseFloat(f84288b);
        } catch (Exception e11) {
            e11.printStackTrace();
            f11 = 0.001f;
        }
        if (f11 == 0.0f) {
            return true;
        }
        if (AccountManager.m97946E().m97969F().getCopyRight() >= 400) {
            return false;
        }
        try {
            j11 = Long.parseLong(AccountManager.m97946E().m97969F().getPuid());
        } catch (Exception e12) {
            e12.printStackTrace();
            j11 = -1;
        }
        return ((float) (j11 % 1000)) >= f11 * 1000.0f;
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: w */
    public void mo91651w(Context context, String name, String url) {
        C32300a.m131644a().m131646b().mo4595a(context, new WebLink().setTitle(name).setUrl(url).setToolbarType(2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1147z6.InterfaceC41878a
    /* renamed from: x */
    public void mo91652x(Context context, AbstractC40454m message, Object object) {
        C21234p c21234p = new C21234p();
        if (!(object instanceof AiResource)) {
            if (object instanceof AiData.MenuItem) {
                mo91632d(context, null, (AiData.MenuItem) object);
            }
        } else {
            try {
                c21234p.m83857i(context, (LifecycleOwner) context, (Resource) C41243d.m166798a().m107935r(((AiResource) object).getExtJson(), Resource.class));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: y */
    public void mo91653y(Context context, AbstractC40454m message) {
        if (message instanceof C40450i) {
            AiIntentListData aiIntentListDataM164423w0 = ((C40450i) message).m164423w0();
            AiIntentData aiIntentData = aiIntentListDataM164423w0.getData().get(0);
            if (Integer.valueOf(aiIntentData.getDataType()).equals(Integer.valueOf(AiIntentData.DataType.CONTACTPERSONINFO.ordinal()))) {
                AiIntentExtra extra = aiIntentListDataM164423w0.getExtra();
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) C41869a.m169301a(aiIntentData.getExtraData(), ContactPersonInfo.class);
                if (contactPersonInfo != null) {
                    C8768q1.m33779v2(context, contactPersonInfo.getUid(), extra.getContent());
                }
            }
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: z */
    public void mo91654z(FragmentActivity activity, String content) {
        Intent intent = new Intent(activity, (Class<?>) GroupReportActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("type", "aiContentForFirefly");
        bundle.putString("uid", AccountManager.m97946E().m97969F().getUid());
        bundle.putString("puid", AccountManager.m97946E().m97969F().getPuid());
        bundle.putString("sourceIdstr", UUID.randomUUID().toString());
        bundle.putString("sourceContent", content);
        intent.putExtra("args", bundle);
        activity.startActivity(intent);
    }

    /* renamed from: S */
    public static /* synthetic */ void m91602S(Context context, AiCallData aiCallData) {
        if (aiCallData.isSuccess()) {
            CloudBaseResponse cloudBaseResponse = (CloudBaseResponse) aiCallData.getData();
            if (cloudBaseResponse.getResult() && (cloudBaseResponse instanceof CloudDetailsResponse)) {
                CloudDiskFile1 data = ((CloudDetailsResponse) cloudBaseResponse).getData();
                data.setIsfile(false);
                CloudParams cloudParams = new CloudParams();
                cloudParams.setCloudDiskFile(data);
                ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39769n(context, cloudParams);
            }
        }
    }

    /* renamed from: V */
    public static /* synthetic */ CozeDataModel m91605V(C22820i c22820i, ImageOcrResult imageOcrResult) {
        c22820i.getClass();
        CozeDataModel cozeDataModel = new CozeDataModel();
        if (imageOcrResult.isSuccess() && imageOcrResult.getData() != null && imageOcrResult.getData().getItemList() != null) {
            List list = (List) C40262a.m163449b(C40262a.m163454g(imageOcrResult.getData().getItemList()), c22820i.new a().m2969g());
            cozeDataModel.setResult(1);
            cozeDataModel.setData(list);
        }
        return cozeDataModel;
    }

    /* renamed from: X */
    public static boolean m91607X() {
        List<UnitConfigInfo> unitConfigInfos = AccountManager.m97946E().m97969F().getUnitConfigInfos();
        if (unitConfigInfos != null) {
            for (UnitConfigInfo unitConfigInfo : unitConfigInfos) {
                if (unitConfigInfo != null && 1385 == unitConfigInfo.getFid()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    /* renamed from: a0 */
    public static void m91608a0(final Context context, final AbstractC40454m message, Uri saveUri, final Uri srcUri, @NonNull final C0096f cloudSetting) {
        new C10361l().m39535n(AccountManager.m97946E().m97969F().getPuid(), saveUri, cloudSetting.m428a(), cloudSetting.m430c()).observeForever(new Observer() { // from class: com.chaoxing.mobile.voice.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22820i.m91603T(message, srcUri, cloudSetting, context, (AiCallData) obj);
            }
        });
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: C */
    public String mo91611C() {
        return C32600h.m132537d();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: E */
    public void mo91613E(String puid, List<AiNoticeCache> aiNoticeCaches) {
        C40655h.m165396g().m165407p(puid, aiNoticeCaches);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: F */
    public void mo91614F(final Context context, final AbstractC40454m message, final Uri uri, @NonNull final C0096f cloudSetting) {
        if (!message.m164441C(uri)) {
            message.m164453S(uri, true);
            MessageCenter.m19324q().m19329E(message, new MessageSetting());
        }
        if (!cloudSetting.m432e()) {
            m91608a0(context, message, uri, uri, cloudSetting);
        } else {
            C32434u.m132076g(context, uri, cloudSetting.m431d()).observeForever(new Observer() { // from class: com.chaoxing.mobile.voice.f
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C22820i.m91606W(uri, context, message, cloudSetting, (Uri) obj);
                }
            });
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: G */
    public void mo91615G() {
        AccountManager.m97946E().m97988O0();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: I */
    public long mo91617I(Context context, String puid) {
        return C40655h.m165396g().m165404m(context, puid);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: K */
    public AbstractC40454m mo91619K(AbstractC40445d askMessage, String msgId, AiData aiData, Uri uri) {
        return C2784a.m2858C(askMessage, msgId, aiData, uri);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: L */
    public LiveData<AiCallData<Integer>> mo91620L(Context context, String puid) {
        return C40655h.m165396g().m165401j(context, puid);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: P */
    public C40206j mo91624P(int type) {
        return C3009a.m4543a(type);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: Q */
    public void mo91625Q(Context context, String eventId) {
        MobclickAgent.onEvent(context, eventId);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: R */
    public LiveData<Boolean> mo91626R(Context context, String puid, String[] noticeInfos) {
        return C40655h.m165396g().m165403l(context, puid, noticeInfos);
    }

    /* renamed from: Z */
    public final void m91628Z(Context context, AiIntentListData data, AiIntentData intentData) {
        ContactPersonInfo contactPersonInfo;
        String content;
        AiIntentExtra extra;
        if (intentData.getExtraData() != null && (contactPersonInfo = (ContactPersonInfo) C40262a.m163448a(intentData.getExtraData(), ContactPersonInfo.class)) != null) {
            if (TextUtils.equals(data.getType(), "100001") && (extra = data.getExtra()) != null && extra.getState() == 0) {
                content = data.getExtra().getContent();
            } else {
                content = "";
            }
            if (!TextUtils.isEmpty(content)) {
                C8768q1.m33777u2(context, contactPersonInfo.getUid(), content);
                return;
            }
            UserProfile userProfile = new UserProfile();
            userProfile.setUid(contactPersonInfo.getUid());
            userProfile.setNick(contactPersonInfo.getNick());
            userProfile.setPic(contactPersonInfo.getPic());
            C37752a.m155286c(context, userProfile);
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: d */
    public void mo91632d(Context context, AbstractC40454m message, AiData.MenuItem menuItem) {
        if (!C0117a.m583e(menuItem.getUrl())) {
            C2787d.m2907u(context, menuItem.getUrl());
            return;
        }
        if (!TextUtils.isEmpty(menuItem.getExtParams())) {
            if (menuItem.getExtParam() != null && menuItem.getExtParam().getMobile_link_url() != null) {
                C2787d.m2907u(context, menuItem.getExtParam().getMobile_link_url());
                return;
            }
            return;
        }
        C40446e c40446eM19398r = C5807m.m19398r(C40262a.m163454g(menuItem));
        c40446eM19398r.m164494r0(message.m164439A());
        C5928r.m20149b().m20157i(c40446eM19398r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p1147z6.InterfaceC41878a
    /* renamed from: e */
    public void mo91633e(Context context, C40447f message) {
        Resource resource;
        ConversationInfo conversationInfo;
        if (message.m164398w0() != null && message.m164398w0().getAiResource() != null) {
            try {
                resource = (Resource) C41243d.m166798a().m107935r(message.m164398w0().getAiResource().getExtJson(), Resource.class);
            } catch (Exception e11) {
                e11.printStackTrace();
                resource = null;
            }
            if (resource != null) {
                C21234p c21234p = new C21234p();
                Object contents = resource.getContents();
                if (contents instanceof AppInfo) {
                    String appId = ((AppInfo) contents).getAppId();
                    if (C39444a.f143184a.equals(appId)) {
                        C2787d.m2904r(context);
                        return;
                    }
                    if (C39444a.f143187d.equals(appId)) {
                        C2787d.m2889c(context);
                        return;
                    }
                    if (C39444a.f143188e.equals(appId)) {
                        C18599q.m73220g(context, 0);
                        return;
                    }
                    if (C39444a.f143189f.equals(appId)) {
                        if (resource.getExtInfo() != null && (conversationInfo = (ConversationInfo) C40262a.m163448a(resource.getExtInfo(), ConversationInfo.class)) != null) {
                            C8768q1.m33744c2(context, conversationInfo);
                            return;
                        }
                        return;
                    }
                    if (C39444a.f143190g.equals(appId)) {
                        C17387u.m67739a(context, 0, C17387u.f62349d, context.getString(C8207R.string.site_id_worklogs));
                        return;
                    } else {
                        c21234p.m83857i(context, (LifecycleOwner) context, resource);
                        return;
                    }
                }
                if ("100000036".equals(resource.getCataid())) {
                    C0091a.m356e(context);
                }
                c21234p.m83857i(context, (LifecycleOwner) context, resource);
            }
        }
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: f */
    public void mo91634f(Context context, AiAgentFile agentFile) {
        C22810c.m91580f(context, agentFile);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: g */
    public LiveData<CozeDataModel<List<AiOcrItemResult>>> mo91635g(Context context, Uri uri) {
        return Transformations.map(C32638a.m132639a(context.getApplicationContext(), uri).m132641b("1").m132642c(AccountManager.m97946E().m97969F().getPuid()).mo132640a(), new InterfaceC39210l() { // from class: com.chaoxing.mobile.voice.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return C22820i.m91605V(this.f84278a, (ImageOcrResult) obj);
            }
        });
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: n */
    public LiveData<AiCallData<Long>> mo91642n(Context context, String puid) {
        return C40655h.m165396g().m165399h(context, puid);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: p */
    public void mo91644p(Context context, Uri uri) {
        C2787d.m2890d(context, uri);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: q */
    public MediatorLiveData<List<AiNoticeCache>> mo91645q() {
        return C40655h.m165396g().m165398f();
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: r */
    public boolean mo91646r(Context context, String puid, String[] noticeInfos) {
        return C40655h.m165396g().m165405n(context, puid, noticeInfos);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: t */
    public void mo91648t(Context context, String puid) {
        C40655h.m165396g().m165400i(context, puid);
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: u */
    public void mo91649u(Context context) {
        C20740h.m82046l().m82057k(context.getApplicationContext(), C21247q.m83919a());
        if (context instanceof MainTabActivity) {
            this.f84291a.postDelayed(new Runnable() { // from class: com.chaoxing.mobile.voice.d
                @Override // java.lang.Runnable
                public final void run() {
                    EventBus.getDefault().post(new C39588a(true));
                }
            }, 400L);
        }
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
    /* renamed from: v */
    public void mo91650v(Context context) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: s */
    public void mo91647s(Context context, StudentAffairsRobot robot) {
    }

    @Override // p1147z6.InterfaceC41878a
    /* renamed from: m */
    public void mo91641m(Context context, AbstractC40454m message, Uri uri) {
    }
}
