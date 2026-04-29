package p032ap;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.launcher.C3731a;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.bookshelf.BookShelf;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8814z2;
import com.chaoxing.mobile.chat.p217ui.GroupNameEditActivity;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.clouddisk.bean.CloudParams;
import com.chaoxing.mobile.clouddisk.bean.FolderShare;
import com.chaoxing.mobile.clouddisk.p219ui.CloudFragment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.course.persistence.C11585k;
import com.chaoxing.mobile.courseschedule.p226ui.CourseScheduleFragment;
import com.chaoxing.mobile.mobileoa.schedule.C17267s;
import com.chaoxing.mobile.note.C17387u;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.util.C18599q;
import com.chaoxing.mobile.notify.C19069i;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.mobile.notify.p239ui.NoticeListActivity;
import com.chaoxing.mobile.office.utils.C20077a2;
import com.chaoxing.mobile.recent.C20740h;
import com.chaoxing.mobile.resource.C21128g;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.C21247q;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.util.C22674c;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.router.clouddisk.services.ICloudDiskService;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.p267ui.ContactsPersonActivity;
import com.chaoxing.study.scan.JumpToScanActivity;
import com.fanzhou.scholarship.p293ui.ResourceChannelActivity;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMConversation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import hk.C33659h;
import java.net.URLDecoder;
import java.util.List;
import p011aa.C0117a;
import p684jg.C35143b;
import p777n5.C37875a;
import p983ub.C40492a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ap.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C2787d {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$a */
    public class a implements InterfaceC40499d<List<MessageSearchResult>> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2720a;

        public a(final FragmentActivity val$context) {
            this.f2720a = val$context;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MessageSearchResult> messageSearchResults) {
            if (messageSearchResults == null || messageSearchResults.isEmpty()) {
                C6518a.m23606k(this.f2720a, "暂未找到相关聊天").m23623s();
                return;
            }
            MessageSearchResult messageSearchResult = messageSearchResults.get(0);
            if (messageSearchResult == null || messageSearchResult.getConversationInfo() == null) {
                C6518a.m23606k(this.f2720a, "暂未找到相关聊天").m23623s();
            } else {
                C8768q1.m33744c2(this.f2720a, messageSearchResult.getConversationInfo());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6518a.m23606k(this.f2720a, "暂未找到相关聊天").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ap.d$b */
    public class b implements InterfaceC40498c<List<MessageSearchResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f2721a;

        public b(final String val$chatcontent) {
            this.f2721a = val$chatcontent;
        }

        /* renamed from: a */
        public List<MessageSearchResult> m2909a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageSearchResult> listM33904s2 = C8768q1.m33732N0().m33904s2(this.f2721a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33904s2;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MessageSearchResult> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MessageSearchResult> listM2909a = m2909a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM2909a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$c */
    public class c implements InterfaceC40499d<List<EMConversation>> {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2722a;

        public c(final FragmentActivity val$activity) {
            this.f2722a = val$activity;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<EMConversation> emConversations) {
            if (emConversations == null || emConversations.isEmpty()) {
                C6518a.m23606k(this.f2722a, "暂未找到相关聊天").m23623s();
            } else {
                C8768q1.m33746d2(this.f2722a, emConversations.get(0));
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
            C6518a.m23606k(this.f2722a, "暂未找到相关聊天").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ap.d$d */
    public class d implements InterfaceC40498c<List<EMConversation>> {

        /* renamed from: a */
        public final /* synthetic */ String f2723a;

        public d(final String val$chatname) {
            this.f2723a = val$chatname;
        }

        /* renamed from: a */
        public List<EMConversation> m2911a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<EMConversation> listM33781w0 = C8768q1.m33781w0(this.f2723a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM33781w0;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<EMConversation> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<EMConversation> listM2911a = m2911a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM2911a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$e */
    public class e implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2724a;

        public e(final FragmentActivity val$context) {
            this.f2724a = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            String strM139396u;
            if (resource == null) {
                C6518a.m23606k(this.f2724a, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                strM139396u = String.format(C40492a.m164674J2(), ((Course) contents).f23564id);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM139396u = C35143b.m139396u(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM139396u = "";
            }
            if (C26117w.m106865q(strM139396u)) {
                return;
            }
            C2787d.m2907u(this.f2724a, strM139396u);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$f */
    public class f implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ String f2725a;

        /* renamed from: b */
        public final /* synthetic */ FragmentActivity f2726b;

        public f(final String val$courseName, final FragmentActivity val$context) {
            this.f2725a = val$courseName;
            this.f2726b = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            if (resource == null) {
                C6518a.m23606k(this.f2726b, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            String strM139381f = contents instanceof Course ? C35143b.m139381f(((Course) contents).f23564id, this.f2725a, 3, "t") : contents instanceof Clazz ? C35143b.m139381f(((Clazz) contents).course.f23564id, this.f2725a, 3, "s") : "";
            if (C26117w.m106865q(strM139381f)) {
                return;
            }
            C2787d.m2907u(this.f2726b, strM139381f);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$g */
    public class g implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2727a;

        public g(final FragmentActivity val$context) {
            this.f2727a = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            String str;
            if (resource == null) {
                C6518a.m23606k(this.f2727a, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                str = String.format(C40492a.m164797l2(), clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                str = "";
            }
            if (C26117w.m106865q(str)) {
                return;
            }
            C2787d.m2907u(this.f2727a, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$h */
    public class h implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2728a;

        public h(final FragmentActivity val$context) {
            this.f2728a = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            String strM164822q2;
            if (resource == null) {
                C6518a.m23606k(this.f2728a, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                Course course = (Course) contents;
                strM164822q2 = String.format(C40492a.m164721V1(), course.f23564id, course.clazzList.isEmpty() ? 0 : course.clazzList.get(0), course.cpi);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM164822q2 = C40492a.m164822q2(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM164822q2 = "";
            }
            if (C26117w.m106865q(strM164822q2)) {
                return;
            }
            C2787d.m2907u(this.f2728a, strM164822q2);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$i */
    public class i implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2729a;

        public i(final FragmentActivity val$context) {
            this.f2729a = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            String strM139382g;
            if (resource == null) {
                C6518a.m23606k(this.f2729a, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                strM139382g = String.format(C40492a.m164682L2(), ((Course) contents).f23564id);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM139382g = C35143b.m139382g(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM139382g = "";
            }
            if (C26117w.m106865q(strM139382g)) {
                return;
            }
            C2787d.m2907u(this.f2729a, strM139382g);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$j */
    public class j implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2730a;

        public j(final FragmentActivity val$context) {
            this.f2730a = val$context;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            String strM139396u;
            if (resource == null) {
                C6518a.m23606k(this.f2730a, "暂未找到相关课程").m23623s();
                return;
            }
            Object contents = resource.getContents();
            if (contents instanceof Course) {
                strM139396u = String.format(C40492a.m164674J2(), ((Course) contents).f23564id);
            } else if (contents instanceof Clazz) {
                Clazz clazz = (Clazz) contents;
                strM139396u = C35143b.m139396u(clazz.course.f23564id, clazz.f23564id, clazz.cpi);
            } else {
                strM139396u = "";
            }
            if (C26117w.m106865q(strM139396u)) {
                return;
            }
            C2787d.m2907u(this.f2730a, strM139396u);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$k */
    public class k implements C11585k.d {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f2731a;

        public k(final FragmentActivity val$activity) {
            this.f2731a = val$activity;
        }

        @Override // com.chaoxing.mobile.course.persistence.C11585k.d
        /* renamed from: a */
        public void mo2912a(Resource resource) {
            if (resource == null) {
                C6518a.m23606k(this.f2731a, "暂未找到相关课程").m23623s();
                return;
            }
            C21234p c21234p = new C21234p();
            FragmentActivity fragmentActivity = this.f2731a;
            c21234p.m83857i(fragmentActivity, fragmentActivity, resource);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ap.d$l */
    public class l implements InterfaceC40499d<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ Context f2732a;

        public l(final Context val$context) {
            this.f2732a = val$context;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(NoticeInfo noticeInfo) {
            if (noticeInfo == null || C26117w.m106867s(noticeInfo.getSourceUrl())) {
                C6518a.m23606k(this.f2732a, "暂未找到最近的审批").m23623s();
                return;
            }
            String puid = AccountManager.m97946E().m97969F().getPuid();
            if (noticeInfo.getIsread() == 0 || (noticeInfo.getIsread() == 0 && noticeInfo.getRedDot() == 1)) {
                noticeInfo.setIsread(1);
                noticeInfo.setRedDot(1);
                noticeInfo.setCount_read(noticeInfo.getCount_read() + 1);
                C33659h.m136085t(this.f2732a).m136144s0(noticeInfo, puid);
                C8814z2.m34267t(this.f2732a).m34276J(3);
            } else if (noticeInfo.getReadStatus() == 1) {
                noticeInfo.setReadStatus(0);
                C33659h.m136085t(this.f2732a).m136144s0(noticeInfo, puid);
                C8814z2.m34267t(this.f2732a).m34278L(1, false);
            }
            Intent intent = new Intent(this.f2732a, (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle("");
            webViewerParams.setUseClientTool(1);
            webViewerParams.setUrl(noticeInfo.getSourceUrl());
            intent.putExtra("webViewerParams", webViewerParams);
            this.f2732a.startActivity(intent);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: ap.d$m */
    public class m implements InterfaceC40498c<NoticeInfo> {

        /* renamed from: a */
        public final /* synthetic */ Context f2733a;

        public m(final Context val$context) {
            this.f2733a = val$context;
        }

        /* renamed from: a */
        public NoticeInfo m2914a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int iM136153y = C33659h.m136085t(this.f2733a).m136153y();
            NoticeInfo noticeInfoM136094F = C33659h.m136085t(this.f2733a).m136094F(iM136153y + "");
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM136094F;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ NoticeInfo doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoticeInfo noticeInfoM2914a = m2914a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return noticeInfoM2914a;
        }
    }

    /* renamed from: d */
    public static void m2890d(Context context, Uri uri) {
        String strDecode;
        if (uri == null) {
            return;
        }
        String path = uri.getPath();
        if (C0117a.m582d(path)) {
            return;
        }
        if (C37875a.f139858M.equals(path)) {
            C21128g.m83502a(context, 0);
            return;
        }
        if (C37875a.f139859N.equals(path)) {
            try {
                String strDecode2 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode2)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2899m((FragmentActivity) context, strDecode2);
                    return;
                }
            } catch (Exception unused) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139860O.equals(path)) {
            try {
                String strDecode3 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode3)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2897k((FragmentActivity) context, strDecode3);
                    return;
                }
            } catch (Exception unused2) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139861P.equals(path)) {
            try {
                String strDecode4 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode4)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2898l((FragmentActivity) context, strDecode4);
                    return;
                }
            } catch (Exception unused3) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139863R.equals(path)) {
            try {
                String strDecode5 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode5)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2901o((FragmentActivity) context, strDecode5);
                    return;
                }
            } catch (Exception unused4) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139864S.equals(path)) {
            try {
                String strDecode6 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode6)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2896j((FragmentActivity) context, strDecode6);
                    return;
                }
            } catch (Exception unused5) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139865T.equals(path)) {
            try {
                String strDecode7 = URLDecoder.decode(uri.getQueryParameter("courseName"), "UTF-8");
                if (C26117w.m106867s(strDecode7)) {
                    C6518a.m23606k(context, "暂不支持该指令").m23623s();
                    return;
                } else {
                    m2900n((FragmentActivity) context, strDecode7);
                    return;
                }
            } catch (Exception unused6) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
        }
        if (C37875a.f139851F.equals(path)) {
            Intent intent = new Intent(context, (Class<?>) NoticeListActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36883u);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return;
        }
        if (C37875a.f139854I.equals(path)) {
            Intent intent2 = new Intent(context, (Class<?>) ContactsPersonActivity.class);
            if (!Activity.class.isInstance(context)) {
                intent2.addFlags(268435456);
            }
            context.startActivity(intent2);
            return;
        }
        if (C37875a.f139893s.equals(path)) {
            CloudParams cloudParams = new CloudParams();
            cloudParams.setFolderEnable(1);
            cloudParams.setTitleClickAble(0);
            cloudParams.setCloudType(0);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39759b(context, cloudParams);
            return;
        }
        if (C37875a.f139894t.equals(path)) {
            String queryParameter = uri.getQueryParameter("shareId");
            String queryParameter2 = uri.getQueryParameter("resId");
            String queryParameter3 = "资源文件夹";
            try {
                queryParameter3 = uri.getQueryParameter("folderName");
                strDecode = URLDecoder.decode(queryParameter3, "UTF-8");
            } catch (Exception e11) {
                e11.printStackTrace();
                strDecode = queryParameter3;
            }
            if (C26117w.m106865q(queryParameter2)) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
                return;
            }
            CloudDiskFile1 cloudDiskFile1 = new CloudDiskFile1();
            cloudDiskFile1.setResid(queryParameter2);
            cloudDiskFile1.setIsfile(false);
            cloudDiskFile1.setRestype(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_FOLDER.name());
            cloudDiskFile1.setName(strDecode);
            if (!C26117w.m106867s(queryParameter)) {
                FolderShare folderShare = new FolderShare();
                folderShare.setShareid(queryParameter);
                folderShare.setRestype("RES_TYPE_YUNPAN_SHARE");
                folderShare.setType("SHARE_APP");
                cloudDiskFile1.setShareInfo(folderShare);
            }
            CloudParams cloudParams2 = new CloudParams();
            cloudParams2.setFolderEnable(0);
            cloudParams2.setTitleClickAble(0);
            cloudParams2.setCloudType(CloudFragment.CLOUD_TYPE.TYPE_SHARE_FOLDER.ordinal());
            cloudParams2.setCloudDiskFile(cloudDiskFile1);
            ((ICloudDiskService) C3731a.m9676j().m9692p(ICloudDiskService.class)).mo39760c(context, cloudParams2);
            return;
        }
        if (C37875a.f139900z.equals(path)) {
            Intent intent3 = new Intent(context, (Class<?>) BookShelf.class);
            intent3.putExtra("title", "书架");
            if (!Activity.class.isInstance(context)) {
                intent3.addFlags(268435456);
            }
            context.startActivity(intent3);
            return;
        }
        if (C37875a.f139846A.equals(path)) {
            Bundle bundle = new Bundle();
            bundle.putInt(CourseScheduleFragment.f41319l1, 1);
            C8107h.m31046a(context, CourseScheduleFragment.class, bundle);
            return;
        }
        if (C37875a.f139884j.equals(path)) {
            C8107h.m31046a(context, NoteListResultFragment.class, new Bundle());
            Resource resourceM83923e = C21247q.m83923e();
            if (resourceM83923e != null) {
                C20740h.m82046l().m82057k(context, resourceM83923e);
                return;
            }
            return;
        }
        if (C37875a.f139875b0.equals(path)) {
            Activity activityM30980n = C8104e.m30969l().m30980n();
            if (activityM30980n != null) {
                activityM30980n.finish();
                return;
            }
            return;
        }
        if (C37875a.f139877c0.equals(path)) {
            return;
        }
        if (C37875a.f139892r.equals(path)) {
            String queryParameter4 = uri.getQueryParameter("fileType");
            if (C0117a.m582d(queryParameter4) || !C10355f0.m39487j0(queryParameter4)) {
                C6518a.m23606k(context, "暂不支持该指令").m23623s();
                return;
            } else {
                m2903q((FragmentActivity) context);
                return;
            }
        }
        if (C37875a.f139856K.equals(path)) {
            String queryParameter5 = uri.getQueryParameter("courseName");
            if (C0117a.m583e(queryParameter5)) {
                C6518a.m23606k(context, "暂不支持该指令").m23623s();
                return;
            }
            try {
                queryParameter5 = URLDecoder.decode(queryParameter5, "UTF-8");
            } catch (Exception unused7) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
            }
            m2895i((FragmentActivity) context, queryParameter5);
            return;
        }
        if (C37875a.f139857L.equals(path)) {
            m2902p((FragmentActivity) context);
            return;
        }
        if (C37875a.f139878d.equals(path)) {
            CreateNoticeEditorActivity.m75495e8(context);
            return;
        }
        if (C37875a.f139879e.equals(path)) {
            m2892f(context);
            return;
        }
        if (C37875a.f139880f.equals(path)) {
            m2906t(context);
            return;
        }
        if (C37875a.f139881g.equals(path)) {
            C19069i.m75050c(context).m75052e();
            return;
        }
        if (C37875a.f139883i.equals(path)) {
            C18599q.m73220g(context, 0);
            return;
        }
        if (C37875a.f139885k.equals(path)) {
            C17387u.m67739a(context, 0, C17387u.f62349d, context.getString(C8207R.string.site_id_worklogs));
            return;
        }
        if (C37875a.f139887m.equals(path)) {
            C20077a2.m79223K(context, null);
            return;
        }
        if (C37875a.f139888n.equals(path)) {
            m2905s(context);
            return;
        }
        if (C37875a.f139889o.equals(path)) {
            String queryParameter6 = uri.getQueryParameter("url");
            if (C0117a.m582d(queryParameter6)) {
                return;
            }
            try {
                m2907u(context, URLDecoder.decode(queryParameter6, "UTF-8"));
                return;
            } catch (Exception e12) {
                throw new RuntimeException(e12);
            }
        }
        if (C37875a.f139899y.equals(path)) {
            m2904r(context);
            return;
        }
        if (C37875a.f139850E.equals(path)) {
            m2889c(context);
            return;
        }
        if (C37875a.f139852G.equals(path)) {
            String queryParameter7 = uri.getQueryParameter("chatname");
            if (C0117a.m583e(queryParameter7)) {
                C6518a.m23606k(context, "暂不支持该指令").m23623s();
                return;
            }
            try {
                queryParameter7 = URLDecoder.decode(queryParameter7, "UTF-8");
            } catch (Exception unused8) {
                C6518a.m23606k(context, "指令参数错误").m23623s();
            }
            m2893g((FragmentActivity) context, queryParameter7);
            return;
        }
        if (!C37875a.f139853H.equals(path)) {
            if (C37875a.f139896v.equals(path)) {
                m2891e(context);
                return;
            } else {
                C6518a.m23606k(context, "暂不支持该指令").m23623s();
                return;
            }
        }
        String queryParameter8 = uri.getQueryParameter("chatcontent");
        if (C0117a.m583e(queryParameter8)) {
            C6518a.m23606k(context, "暂不支持该指令").m23623s();
            return;
        }
        try {
            queryParameter8 = URLDecoder.decode(queryParameter8, "UTF-8");
        } catch (Exception unused9) {
            C6518a.m23606k(context, "指令参数错误").m23623s();
        }
        m2894h((FragmentActivity) context, queryParameter8);
    }

    /* renamed from: a */
    public static /* synthetic */ void m2887a(FragmentActivity fragmentActivity, ResourceLog resourceLog) {
        if (resourceLog != null) {
            new C21234p().m83857i(fragmentActivity, fragmentActivity, resourceLog.getResource());
        } else {
            C6518a.m23606k(fragmentActivity, "暂未找到最近使用的课程").m23623s();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m2888b(FragmentActivity fragmentActivity, ResourceLog resourceLog) {
        if (resourceLog != null) {
            new C21234p().m83857i(fragmentActivity, fragmentActivity, resourceLog.getResource());
        } else {
            C6518a.m23606k(fragmentActivity, "暂未找到最近使用的ppt").m23623s();
        }
    }

    /* renamed from: c */
    public static void m2889c(Context context) {
        Intent intent = new Intent(context, (Class<?>) GroupNameEditActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: e */
    public static void m2891e(Context context) {
        Intent intent = new Intent(context, (Class<?>) ResourceChannelActivity.class);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: r */
    public static void m2904r(Context context) {
        context.startActivity(JumpToScanActivity.m101082W4(context, new ScanOptions.C6453b().m23463c(true).m23462b(true).m23461a()));
    }

    /* renamed from: t */
    public static void m2906t(Context context) {
        Intent intent = new Intent(context, (Class<?>) NoticeListActivity.class);
        intent.putExtra("notice_type", 4);
        context.startActivity(intent);
    }

    /* renamed from: f */
    public static void m2892f(Context context) {
        C40496a.m164886b().mo31222a(new m(context)).mo31205b(new l(context));
    }

    /* renamed from: g */
    public static void m2893g(FragmentActivity activity, String chatname) {
        C40496a.m164886b().mo31222a(new d(chatname)).mo31205b(new c(activity));
    }

    /* renamed from: h */
    public static void m2894h(FragmentActivity context, String chatcontent) {
        C40496a.m164886b().mo31222a(new b(chatcontent)).mo31205b(new a(context));
    }

    /* renamed from: i */
    public static void m2895i(FragmentActivity activity, String courseName) {
        C11585k.m44556f().m44558c(courseName, new k(activity));
    }

    /* renamed from: j */
    public static void m2896j(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new h(context));
    }

    /* renamed from: k */
    public static void m2897k(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new j(context));
    }

    /* renamed from: l */
    public static void m2898l(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new e(context));
    }

    /* renamed from: m */
    public static void m2899m(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new i(context));
    }

    /* renamed from: n */
    public static void m2900n(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new g(context));
    }

    /* renamed from: o */
    public static void m2901o(FragmentActivity context, String courseName) {
        C11585k.m44556f().m44558c(courseName, new f(courseName, context));
    }

    /* renamed from: p */
    public static void m2902p(final FragmentActivity activity) {
        C2792i.m2919e().observe(activity, new Observer() { // from class: ap.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C2787d.m2887a(activity, (ResourceLog) obj);
            }
        });
    }

    /* renamed from: q */
    public static void m2903q(final FragmentActivity activity) {
        C2792i.m2921g().observe(activity, new Observer() { // from class: ap.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C2787d.m2888b(activity, (ResourceLog) obj);
            }
        });
    }

    /* renamed from: s */
    public static void m2905s(Context context) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        C17267s.m66911e(context);
        Resource resourceM83924f = C21247q.m83924f();
        if (resourceM83924f != null) {
            C20740h.m82046l().m82057k(context, resourceM83924f);
        }
    }

    /* renamed from: u */
    public static void m2907u(Context context, String url) {
        if (C0117a.m582d(url)) {
            return;
        }
        C22674c.m90872c(context, "", url);
    }
}
