package com.chaoxing.mobile.main;

import ae.C0133a;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.PopupWindow;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import bi.C2980e;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelfFragment;
import com.chaoxing.bookshelf.BookshelfHelper;
import com.chaoxing.document.Book;
import com.chaoxing.document.SsLibraryBook;
import com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.ChapterDetailActivity;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.common.view.BottomItem;
import com.chaoxing.mobile.group.p230ui.AddGroupByQRCodeActivity;
import com.chaoxing.mobile.group.p230ui.TopicImageViewerActivity;
import com.chaoxing.mobile.intelligentclassroom.ConfirmScreenActivity;
import com.chaoxing.mobile.intelligentclassroom.bean.ScanInfo;
import com.chaoxing.mobile.main.p235ui.ScanQrCodeMiddleActivity;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.p246ui.AttentionByScanCodeActivity;
import com.chaoxing.mobile.resource.p246ui.ValidateUserCodeActivity;
import com.chaoxing.mobile.scan.CaptureISBNLoading;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.reserveseat.p265ui.QRcodeVerifyActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.chaoxing.study.scan.ScanResultActivity;
import com.fanzhou.loader.DataLoadThread;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26109o;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p678j9.C35095f;
import p678j9.C35109t;
import p678j9.InterfaceC35110u;
import p770mj.C37762k;
import p983ub.C40492a;
import tf.C40279a;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.main.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16968f {

    /* renamed from: a */
    public AppCompatActivity f60350a;

    /* renamed from: b */
    public Fragment f60351b;

    /* renamed from: c */
    public JumpToScanActivity.C24714e f60352c;

    /* renamed from: d */
    public Handler f60353d = new Handler(Looper.getMainLooper());

    /* renamed from: e */
    public C21234p f60354e = new C21234p();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.f$a */
    public class a implements Observer<C35109t<SsLibraryBook>> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<SsLibraryBook> response) {
            if (response == null || response.m139286g() == null) {
                return;
            }
            BookshelfHelper.m23868d((AppCompatActivity) C8104e.m30969l().m30980n(), C16968f.this.m65726i(response.m139286g()));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.f$b */
    public class b implements InterfaceC35110u<SsLibraryBook> {
        public b() {
        }

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SsLibraryBook mo48250a(ResponseBody responseBody) throws IOException {
            String strString = responseBody.string();
            if (C26117w.m106867s(strString)) {
                return null;
            }
            return (SsLibraryBook) C0133a.m637b(strString, SsLibraryBook.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.f$c */
    public class c implements DataLoadThread.OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ Context f60357a;

        /* renamed from: b */
        public final /* synthetic */ String f60358b;

        /* renamed from: c */
        public final /* synthetic */ String f60359c;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.main.f$c$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Result val$result;

            public a(final Result val$result) {
                this.val$result = val$result;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!C26119y.m106919e0(c.this.f60357a)) {
                    if (this.val$result.getStatus() == 1) {
                        if (this.val$result.getData() != null) {
                            List list = (List) this.val$result.getData();
                            if (C33960f.m137131g(list)) {
                                c cVar = c.this;
                                C16968f.this.m65739v(cVar.f60357a, cVar.f60358b, cVar.f60359c, "");
                                if (C16968f.this.f60352c != null) {
                                    C16968f.this.f60352c.f94003a.finish();
                                }
                            } else if (list.size() <= 1) {
                                Clazz clazz = (Clazz) list.get(0);
                                c cVar2 = c.this;
                                C16968f.this.m65739v(cVar2.f60357a, cVar2.f60358b, cVar2.f60359c, clazz.f23564id);
                                if (C16968f.this.f60352c != null) {
                                    C16968f.this.f60352c.f94003a.finish();
                                }
                            } else {
                                c cVar3 = c.this;
                                C16968f.this.m65740x(cVar3.f60357a, cVar3.f60358b, cVar3.f60359c, list);
                            }
                        }
                    } else if (C16968f.this.f60352c != null) {
                        C16968f.this.f60352c.f94003a.finish();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public c(final Context val$context, final String val$knowledgeId, final String val$courseId) {
            this.f60357a = val$context;
            this.f60358b = val$knowledgeId;
            this.f60359c = val$courseId;
        }

        @Override // com.fanzhou.loader.DataLoadThread.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, boolean loadStatus, int loaderId, final Result result) {
            String rawData = result.getRawData();
            ArrayList arrayList = new ArrayList();
            if (!C26117w.m106865q(rawData)) {
                try {
                    JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
                    if (jSONArrayOptJSONArray.length() > 0) {
                        for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                            JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                            String strOptString = jSONObject.optString("clazzid");
                            String strOptString2 = jSONObject.optString("clazzname");
                            Clazz clazz = new Clazz();
                            clazz.f23564id = strOptString;
                            clazz.name = strOptString2;
                            arrayList.add(clazz);
                        }
                    }
                    result.setStatus(1);
                    result.setData(arrayList);
                } catch (JSONException e11) {
                    result.setStatus(0);
                    e11.printStackTrace();
                }
            } else {
                result.setStatus(0);
                result.setData(arrayList);
            }
            C16968f.this.f60353d.post(new a(result));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.f$d */
    public class d implements PopupWindow.OnDismissListener {
        public d() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (C16968f.this.f60352c != null) {
                C16968f.this.f60352c.f94003a.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.f$e */
    public class e implements C40279a.g {

        /* renamed from: a */
        public final /* synthetic */ Context f60362a;

        /* renamed from: b */
        public final /* synthetic */ String f60363b;

        /* renamed from: c */
        public final /* synthetic */ String f60364c;

        /* renamed from: d */
        public final /* synthetic */ C40279a f60365d;

        public e(final Context val$context, final String val$knowledgeId, final String val$courseId, final C40279a val$window) {
            this.f60362a = val$context;
            this.f60363b = val$knowledgeId;
            this.f60364c = val$courseId;
            this.f60365d = val$window;
        }

        @Override // tf.C40279a.g
        /* renamed from: b */
        public void mo65745b(BottomItem item) {
            C16968f.this.m65739v(this.f60362a, this.f60363b, this.f60364c, item.getOption());
            this.f60365d.m163563m();
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    public C16968f(AppCompatActivity activity) {
        this.f60350a = activity;
    }

    /* renamed from: q */
    public final String[] m65734q(HashMap<String, String> paramMap) {
        if (paramMap == null || paramMap.size() == 0 || !paramMap.containsKey("params")) {
            return null;
        }
        String[] strArr = new String[2];
        try {
            JSONObject jSONObject = new JSONObject(URLDecoder.decode(paramMap.get("params"), "UTF-8"));
            strArr[0] = jSONObject.optString("uid");
            strArr[1] = jSONObject.optString("puid");
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        } catch (Exception unused) {
        }
        return strArr;
    }

    /* renamed from: w */
    public static void m65722w(Context context, String uid, String puid, String from) {
        Intent intent = new Intent(context, (Class<?>) AttentionByScanCodeActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("uid", uid);
        bundle.putString("puid", puid);
        bundle.putString("from", from);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: i */
    public final Book m65726i(SsLibraryBook body) {
        Book book = new Book();
        book.setTitle(body.getBookname());
        book.setSsid(body.getSsid());
        book.setCover(body.getCover());
        book.setBook_source(15);
        book.setExtras(C0133a.m642g(body));
        book.setBookType(m65725h(body.getType()));
        book.statisticExt = body.getExt();
        book.pdzUrl = body.getPath();
        book.bookProtocol = body.getPath();
        return book;
    }

    /* renamed from: k */
    public final String m65728k(HashMap<String, String> paramMap) {
        if (paramMap != null && paramMap.containsKey("courseId")) {
            return paramMap.get("courseId");
        }
        return null;
    }

    /* renamed from: l */
    public final Object m65729l() {
        AppCompatActivity appCompatActivity = this.f60350a;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Fragment fragment = this.f60351b;
        if (fragment != null) {
            return fragment;
        }
        return null;
    }

    /* renamed from: m */
    public final String m65730m(HashMap<String, String> paramMap) {
        if (paramMap == null || paramMap.size() == 0 || !paramMap.containsKey(InviteCodeManager.f81663c)) {
            return null;
        }
        return paramMap.get(InviteCodeManager.f81663c);
    }

    /* renamed from: n */
    public final List<BottomItem> m65731n(List<Clazz> list) {
        ArrayList arrayList = new ArrayList();
        for (Clazz clazz : list) {
            BottomItem bottomItem = new BottomItem();
            bottomItem.setOption(clazz.f23564id);
            bottomItem.setTitle(clazz.name);
            arrayList.add(bottomItem);
        }
        return arrayList;
    }

    /* renamed from: o */
    public final String m65732o(HashMap<String, String> paramMap) {
        if (paramMap != null && paramMap.containsKey("knowledgeId")) {
            return paramMap.get("knowledgeId");
        }
        return null;
    }

    /* renamed from: p */
    public final int m65733p(HashMap<String, String> paramMap) {
        if (paramMap == null || paramMap.size() == 0 || !paramMap.containsKey("_type")) {
            return -50;
        }
        return Integer.parseInt(paramMap.get("_type"));
    }

    /* renamed from: s */
    public void m65736s(String data) {
        if (data != null) {
            try {
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
            if (m65727j() != null) {
                Intent intent = new Intent(m65727j(), (Class<?>) CaptureISBNLoading.class);
                intent.putExtra("CaptureIsbn", data);
                if (!data.contains(BookShelfFragment.f20177o) && !data.contains(BookShelfFragment.f20178p)) {
                    if (data.contains(C2980e.f3165j)) {
                        m65723f(data);
                        return;
                    }
                    if (data.startsWith(C2980e.f3157b)) {
                        Intent intent2 = new Intent(m65727j(), (Class<?>) AddGroupByQRCodeActivity.class);
                        intent2.putExtra("CaptureIsbn", data);
                        m65741y(m65729l(), intent2);
                        return;
                    }
                    if (data.startsWith(C2980e.f3159d)) {
                        if (m65738u(m65727j())) {
                            return;
                        }
                        C37762k.m155292b(m65727j(), data.replace(C2980e.f3159d, ""));
                        return;
                    }
                    if (data.startsWith(C2980e.f3160e)) {
                        if (m65738u(m65727j())) {
                            return;
                        }
                        String strSubstring = data.substring(17);
                        Intent intent3 = new Intent(m65727j(), (Class<?>) ValidateUserCodeActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putString(InviteCodeManager.f81663c, strSubstring);
                        intent3.putExtra("args", bundle);
                        m65741y(m65729l(), intent3);
                        return;
                    }
                    if (data.startsWith(C2980e.f3158c)) {
                        try {
                            WebViewerParams webViewerParams = new WebViewerParams();
                            String strM86723I7 = C21883s.m86723I7(URLEncoder.encode(data, "utf-8"), AccountManager.m97946E().m97969F().getPuid());
                            webViewerParams.setUseClientTool(0);
                            webViewerParams.setToolbarType(2);
                            webViewerParams.setUrl(strM86723I7);
                            Intent intent4 = new Intent(m65727j(), (Class<?>) WebAppCommonViewer.class);
                            intent4.putExtra("webViewerParams", webViewerParams);
                            m65741y(m65729l(), intent4);
                            return;
                        } catch (UnsupportedEncodingException e12) {
                            e12.printStackTrace();
                            return;
                        }
                    }
                    if (data.startsWith(C2980e.f3161f)) {
                        String strReplace = data.replace(C2980e.f3161f, "");
                        Intent intent5 = new Intent(m65727j(), (Class<?>) QRcodeVerifyActivity.class);
                        Bundle bundle2 = new Bundle();
                        bundle2.putString(C40304w.f146844x, strReplace);
                        intent5.putExtra("args", bundle2);
                        m65741y(m65729l(), intent5);
                        return;
                    }
                    if (!data.startsWith("https://weixin.qq.com/q") && !data.startsWith("https://weixin.qq.com/q")) {
                        if (data.startsWith(C2980e.f3164i)) {
                            String strSubstring2 = data.substring(22);
                            if (C26117w.m106865q(strSubstring2)) {
                                C6518a.m23605j(m65727j(), C8207R.string.scan_error).m23623s();
                                return;
                            }
                            ScanInfo scanInfo = (ScanInfo) C0133a.m637b(strSubstring2, ScanInfo.class);
                            if (scanInfo != null && !scanInfo.isStrictEmpty() && !scanInfo.isEmpty()) {
                                Intent intent6 = new Intent(m65727j(), (Class<?>) ConfirmScreenActivity.class);
                                intent6.putExtra("scan_info", scanInfo);
                                m65741y(m65729l(), intent6);
                                return;
                            }
                            C6518a.m23605j(m65727j(), C8207R.string.scan_error).m23623s();
                            return;
                        }
                        if (!C26109o.m106686f(data) && !C26109o.m106685e(data)) {
                            if (!C26109o.m106682b(data)) {
                                Intent intent7 = new Intent(m65727j(), (Class<?>) ScanResultActivity.class);
                                intent7.putExtra("result", data);
                                m65727j().startActivity(intent7);
                                return;
                            }
                            AppInfo appInfo = new AppInfo();
                            appInfo.setCataId("100000009");
                            appInfo.setAppId(m65727j().getString(C8207R.string.site_id_scan));
                            appInfo.setResourceType(0);
                            appInfo.setAvailable(1);
                            appInfo.setNeedLogin(1);
                            appInfo.setLoginId(1);
                            appInfo.setDescription(data);
                            appInfo.setAid(data);
                            C21234p c21234p = this.f60354e;
                            if (c21234p != null) {
                                c21234p.m83857i(m65727j(), this.f60350a, ResourceClassBridge.m82682a(appInfo));
                                return;
                            }
                            return;
                        }
                        Uri uri = Uri.parse(data);
                        String scheme = uri.getScheme();
                        if (!"https".equalsIgnoreCase(scheme) && !"http".equalsIgnoreCase(scheme) && !"ftp".equalsIgnoreCase(scheme)) {
                            try {
                                Intent intent8 = new Intent();
                                intent8.setData(Uri.parse(data));
                                intent8.setAction("android.intent.action.VIEW");
                                intent8.setFlags(268435456);
                                m65727j().startActivity(intent8);
                                return;
                            } catch (Exception e13) {
                                e13.printStackTrace();
                                C22674c.m90872c(m65727j(), null, data);
                                return;
                            }
                        }
                        HashMap<String, String> mapM65735r = m65735r(data);
                        int iM65733p = m65733p(mapM65735r);
                        String strM65730m = m65730m(mapM65735r);
                        if (iM65733p == 1 && !C26117w.m106865q(strM65730m)) {
                            if (m65738u(m65727j())) {
                                return;
                            }
                            String[] strArrM65734q = m65734q(mapM65735r);
                            if (strArrM65734q != null && (!C26117w.m106865q(strArrM65734q[0]) || !C26117w.m106865q(strArrM65734q[1]))) {
                                m65722w(m65727j(), strArrM65734q[0], strArrM65734q[1], "scan");
                                return;
                            }
                            Intent intent9 = new Intent(m65727j(), (Class<?>) ValidateUserCodeActivity.class);
                            Bundle bundle3 = new Bundle();
                            bundle3.putString(InviteCodeManager.f81663c, strM65730m);
                            intent9.putExtra("args", bundle3);
                            m65741y(m65729l(), intent9);
                            return;
                        }
                        if (iM65733p == 3) {
                            if (m65738u(m65727j())) {
                                return;
                            }
                            m65724g(m65727j(), m65728k(mapM65735r), m65732o(mapM65735r));
                            return;
                        }
                        if (m65737t(uri) && C26109o.m106683c(uri.toString())) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(uri.toString());
                            TopicImageViewerActivity.m60133E5(m65727j(), arrayList, 0, true);
                            return;
                        } else {
                            WebViewerParams webViewerParams2 = new WebViewerParams();
                            webViewerParams2.setUseClientTool(1);
                            webViewerParams2.setUrl(data);
                            Intent intent10 = new Intent(m65727j(), (Class<?>) WebAppViewerActivity.class);
                            intent10.putExtra("webViewerParams", webViewerParams2);
                            m65741y(m65729l(), intent10);
                            return;
                        }
                    }
                    Intent intent11 = new Intent(m65727j(), (Class<?>) ScanQrCodeMiddleActivity.class);
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("codeUrl", data);
                    intent11.putExtras(bundle4);
                    m65741y(m65729l(), intent11);
                    return;
                    e11.printStackTrace();
                    return;
                }
                m65742z(m65729l(), intent, 993);
                JumpToScanActivity.C24714e c24714e = this.f60352c;
                if (c24714e != null) {
                    c24714e.m101088c();
                }
            }
        }
    }

    /* renamed from: v */
    public final void m65739v(Context context, String knowledgeId, String courseId, String clazzId) {
        Intent intent = new Intent(m65727j(), (Class<?>) ChapterDetailActivity.class);
        intent.putExtra("knowledgeId", knowledgeId);
        if (C33960f.m137139o(clazzId)) {
            intent.putExtra("clazzId", clazzId);
            intent.putExtra("comefrom", ChapterDetailActivity.f21979P);
        } else {
            intent.putExtra("courseId", courseId);
            intent.putExtra("comefrom", ChapterDetailActivity.f21981R);
        }
        context.startActivity(intent);
    }

    /* renamed from: x */
    public final void m65740x(final Context context, final String knowledgeId, final String courseId, List<Clazz> list) {
        View decorView = context instanceof Activity ? ((Activity) context).getWindow().getDecorView() : null;
        if (decorView == null) {
            return;
        }
        C40279a c40279a = new C40279a();
        c40279a.m163558C(context, m65731n(list), "", false, new d());
        c40279a.m163574x(new e(context, knowledgeId, courseId, c40279a));
        c40279a.m163576z(decorView);
    }

    /* renamed from: y */
    public final void m65741y(Object host, Intent intent) {
        if (host instanceof Activity) {
            ((Activity) host).startActivity(intent);
        } else if (host instanceof Fragment) {
            ((Fragment) host).startActivity(intent);
        } else if (host instanceof android.app.Fragment) {
            ((android.app.Fragment) host).startActivity(intent);
        }
    }

    /* renamed from: z */
    public final void m65742z(Object host, Intent intent, int requestCode) {
        if (host instanceof Activity) {
            ((Activity) host).startActivityForResult(intent, requestCode);
        } else if (host instanceof Fragment) {
            ((Fragment) host).startActivityForResult(intent, requestCode);
        } else if (host instanceof android.app.Fragment) {
            ((android.app.Fragment) host).startActivityForResult(intent, requestCode);
        }
    }

    /* renamed from: f */
    public final void m65723f(String data) {
        C35095f.m139230l(data).m139267d().m139262a().m139171a().m139159d(new b()).observeForever(new a());
    }

    /* renamed from: g */
    public final void m65724g(final Context context, final String courseId, final String knowledgeId) {
        DataLoadThread dataLoadThread = new DataLoadThread(context, 0, String.format(C40492a.m164772g2(), courseId, "", AccountManager.m97946E().m97969F().getPuid()));
        dataLoadThread.setOnCompleteListener(new c(context, knowledgeId, courseId));
        JumpToScanActivity.C24714e c24714e = this.f60352c;
        if (c24714e != null) {
            c24714e.m101088c();
        }
        dataLoadThread.loadData();
    }

    /* renamed from: h */
    public final int m65725h(String type) {
        if (C26117w.m106867s(type)) {
            return 1;
        }
        type.getClass();
        switch (type) {
            case "pdf":
                return 2;
            case "pdz":
                return 0;
            case "pgd":
                return 3;
            case "txt":
                return 4;
            case "pdzx":
                return 5;
            default:
                return 1;
        }
    }

    /* renamed from: j */
    public final Context m65727j() {
        Object objM65729l = m65729l();
        if (objM65729l instanceof Activity) {
            return (Activity) objM65729l;
        }
        if (objM65729l instanceof Fragment) {
            return ((Fragment) objM65729l).getContext();
        }
        if (objM65729l instanceof android.app.Fragment) {
            return ((android.app.Fragment) objM65729l).getActivity();
        }
        return null;
    }

    /* renamed from: r */
    public final HashMap<String, String> m65735r(String url) throws UnsupportedEncodingException {
        String strDecode;
        String strDecode2;
        int i11;
        if (C26117w.m106865q(url)) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        try {
            for (String str : url.substring(url.indexOf("?") + 1).split("&")) {
                int iIndexOf = str.indexOf("=");
                if (iIndexOf > 0) {
                    strDecode = URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8");
                } else {
                    strDecode = str;
                }
                if (iIndexOf > 0 && str.length() > (i11 = iIndexOf + 1)) {
                    strDecode2 = URLDecoder.decode(str.substring(i11), "UTF-8");
                } else {
                    strDecode2 = null;
                }
                map.put(strDecode, strDecode2);
            }
            return map;
        } catch (Exception e11) {
            e11.printStackTrace();
            return map;
        }
    }

    /* renamed from: t */
    public final boolean m65737t(Uri uri) {
        String host = uri.getHost();
        if (!host.contains("p.ananas.chaoxing.com") && !host.contains("p.cldisk.com")) {
            return false;
        }
        return true;
    }

    /* renamed from: u */
    public final boolean m65738u(Context context) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return true;
        }
        return false;
    }

    public C16968f(Fragment fragment) {
        this.f60351b = fragment;
    }

    public C16968f(JumpToScanActivity.C24714e holder) {
        this.f60350a = holder.f94003a;
        this.f60352c = holder;
    }
}
