package com.chaoxing.libhtmleditor.p215ui;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.libhtmleditor.bean.EditingItemStatus;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7687d;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.record.manager.C23913a;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26117w;
import com.google.gson.C26861d;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.tencent.open.SocialConstants;
import java.io.File;
import java.io.FileNotFoundException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import md.AbstractC37734d;
import ne.C37914j;
import okhttp3.HttpUrl;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import p1028vv.C40808a;
import p1028vv.C40809b;
import p1028vv.C40810c;
import p1028vv.C40811d;
import p1028vv.C40812e;
import p1063wv.C41243d;
import p540e9.C32778a;
import p810od.C38134a;
import p918rd.C39506e;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.libhtmleditor.ui.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7988k0 {

    /* renamed from: l */
    public static final String f25981l = "javaJs";

    /* renamed from: a */
    public Context f25982a;

    /* renamed from: b */
    public WebView f25983b;

    /* renamed from: d */
    public Handler f25985d;

    /* renamed from: e */
    public String f25986e;

    /* renamed from: f */
    public String f25987f;

    /* renamed from: g */
    public boolean f25988g;

    /* renamed from: h */
    public InterfaceC8028x1 f25989h;

    /* renamed from: j */
    public int f25991j;

    /* renamed from: k */
    public String f25992k;

    /* renamed from: c */
    public List<AbstractC37734d> f25984c = new ArrayList();

    /* renamed from: i */
    public boolean f25990i = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cursorPos;
        final /* synthetic */ int val$windowHeight;

        public a(int i11, int i12) {
            this.val$cursorPos = i11;
            this.val$windowHeight = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29538U5(this.val$cursorPos, this.val$windowHeight);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$windowHeight;

        public b(int i11) {
            this.val$windowHeight = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29640t8(this.val$windowHeight);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$imageUrl;
        final /* synthetic */ int val$position;

        public c(List list, int i11) {
            this.val$imageUrl = list;
            this.val$position = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC8028x1 interfaceC8028x1 = C7988k0.this.f25989h;
            List<String> list = this.val$imageUrl;
            interfaceC8028x1.mo29584g2(list, this.val$position % list.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public d(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29457A6(this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$time;
        final /* synthetic */ int[] val$timeArr;

        public e(Attachment attachment, int i11, int[] iArr) {
            this.val$attachment = attachment;
            this.val$time = i11;
            this.val$timeArr = iArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25990i = true;
            C40307a.m163728v().mo63176j(this.val$attachment, this.val$time);
            int[] iArr = this.val$timeArr;
            if (iArr != null && iArr.length > 0) {
                int length = iArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        break;
                    }
                    int i12 = i11 + 1;
                    if (i12 < length) {
                        int i13 = this.val$time;
                        int[] iArr2 = this.val$timeArr;
                        if (i13 >= iArr2[i11] && i13 < iArr2[i12]) {
                            C7988k0.this.m30328q1(this.val$attachment.getCid(), i11);
                            break;
                        }
                        int i14 = length - 1;
                        if (this.val$time >= this.val$timeArr[i14]) {
                            C7988k0.this.m30328q1(this.val$attachment.getCid(), i14);
                            break;
                        }
                        i11 = i12;
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$firstY;
        final /* synthetic */ int val$lastY;

        public f(int i11, int i12) {
            this.val$firstY = i11;
            this.val$lastY = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29474F5((int) (this.val$firstY * C7988k0.this.f25983b.getScale()), (int) (this.val$lastY * C7988k0.this.f25983b.getScale()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29506N2();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$classtime;

        public h(String str) {
            this.val$classtime = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29475F6(this.val$classtime);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$html;
        final /* synthetic */ int val$position;
        final /* synthetic */ String val$src;
        final /* synthetic */ int val$y;

        public i(String str, int i11, String str2, int i12) {
            this.val$html = str;
            this.val$y = i11;
            this.val$src = str2;
            this.val$position = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29600k6(this.val$html, this.val$y, this.val$src, this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$centerX;
        final /* synthetic */ String val$html;
        final /* synthetic */ int val$y;

        public j(String str, int i11, int i12) {
            this.val$html = str;
            this.val$centerX = i11;
            this.val$y = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29537U3(this.val$html, (int) (C7988k0.this.f25983b.getScale() * this.val$centerX), this.val$y);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$k */
    public class k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$type;

        public k(String str) {
            this.val$type = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29531T(this.val$type);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$url;

        public l(String str) {
            this.val$url = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29645u3(this.val$url);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$m */
    public class m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$title;

        public m(String str) {
            this.val$title = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29580f8(this.val$title);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$n */
    public class n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29542V();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$o */
    public class o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public o(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.m30291e0("zss_editor.openVoiceAnimate('%s')", this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$p */
    public class p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public p(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.m30291e0("zss_editor.closeVoiceAnimate('%s')", this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$q */
    public class q extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ Activity f25993b;

        /* renamed from: c */
        public final /* synthetic */ Attachment f25994c;

        public q(Activity activity, Attachment attachment) {
            this.f25993b = activity;
            this.f25994c = attachment;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            C7988k0.this.m30225I1(this.f25993b, this.f25994c, str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$r */
    public class r extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ Attachment f25996b;

        public r(Attachment attachment) {
            this.f25996b = attachment;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            LiveData<Attachment> liveDataMo63291c;
            if (!TextUtils.isEmpty(str)) {
                Attachment attachmentM156009a = C37914j.m156009a(str);
                if (attachmentM156009a != null) {
                    liveDataMo63291c = C40307a.m163716j().mo63291c(C7988k0.this.f25982a, attachmentM156009a);
                } else {
                    liveDataMo63291c = C40307a.m163716j().mo63291c(C7988k0.this.f25982a, this.f25996b);
                }
                if (liveDataMo63291c != null) {
                    liveDataMo63291c.observe((LifecycleOwner) C7988k0.this.f25982a, new Observer() { // from class: com.chaoxing.libhtmleditor.ui.l0
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            Attachment attachment = (Attachment) obj;
                            C7988k0.this.m30213E1(attachment.getCid(), attachment.getAtt_video().getUrl());
                        }
                    });
                    return;
                }
                return;
            }
            C40307a.m163716j().mo63298j(C7988k0.this.f25982a, this.f25996b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$s */
    public class s extends AbstractC37734d {

        /* renamed from: b */
        public final /* synthetic */ Attachment f25998b;

        public s(Attachment attachment) {
            this.f25998b = attachment;
        }

        @Override // md.AbstractC37734d
        /* renamed from: c */
        public void mo29676c(String str) {
            if (!TextUtils.isEmpty(str)) {
                Attachment attachmentM156009a = C37914j.m156009a(str);
                if (attachmentM156009a != null) {
                    C40307a.m163716j().mo63298j(C7988k0.this.f25982a, attachmentM156009a);
                    return;
                } else {
                    C40307a.m163716j().mo63298j(C7988k0.this.f25982a, this.f25998b);
                    return;
                }
            }
            C40307a.m163716j().mo63298j(C7988k0.this.f25982a, this.f25998b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$t */
    public class t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$attachmentStr;
        final /* synthetic */ String val$cid;
        final /* synthetic */ int val$time;

        public t(int i11, String str, String str2) {
            this.val$time = i11;
            this.val$cid = str;
            this.val$attachmentStr = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C7988k0.this.f25989h != null) {
                C7988k0.this.f25989h.mo29510O(this.val$time, this.val$cid, this.val$attachmentStr);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$u */
    public class u implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ long val$mills;

        public u(Attachment attachment, long j11) {
            this.val$attachment = attachment;
            this.val$mills = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.f25989h.mo29618o7(this.val$attachment, this.val$mills);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$v */
    public class v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$js;

        public v(String str) {
            this.val$js = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7988k0.this.m30288d0(this.val$js);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.k0$w */
    public interface w {
        void setHorizontalScrollState(int i11);
    }

    /* renamed from: A1 */
    public void m30201A1(String str, String str2) {
        m30291e0("zss_editor.openCoprConnect('%s', '%s')", str, str2);
    }

    /* renamed from: E1 */
    public void m30213E1(String str, String str2) {
        m30291e0("zss_editor.openVideoUrl('%s','%s')", str, str2);
    }

    /* renamed from: G2 */
    public void m30220G2(String str, String str2) {
        m30285c0("zss_editor.updateImageObjectId('%s','%s')", str, str2);
    }

    /* renamed from: H2 */
    public void m30223H2(String str, String str2) {
        m30285c0("zss_editor.updateImageUrl('%s','%s')", str, str2);
    }

    /* renamed from: I1 */
    public final void m30225I1(Activity activity, Attachment attachment, String str) {
        ArrayList<Attachment> arrayListM156011c;
        Attachment attachment2 = null;
        if (str != null) {
            try {
                arrayListM156011c = C37914j.m156011c("[" + str + "]");
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            arrayListM156011c = null;
        }
        if (arrayListM156011c == null || arrayListM156011c.isEmpty()) {
            return;
        }
        Iterator<Attachment> it = arrayListM156011c.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Attachment next = it.next();
            if (Objects.equals(attachment.getCid(), next.getCid())) {
                attachment2 = next;
                break;
            }
        }
        if (attachment2 == null) {
            return;
        }
        if (attachment2.getAttachmentType() != 26) {
            C40307a.m163716j().mo63298j(this.f25982a, attachment2);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = 0;
        for (Attachment attachment3 : arrayListM156011c) {
            if (attachment3.getAttachmentType() == 26) {
                arrayList.add(attachment3);
                if (Objects.equals(attachment.getCid(), attachment3.getCid())) {
                    size = arrayList.size() - 1;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        C40307a.m163716j().mo63296h(activity, arrayList, size);
        InterfaceC8028x1 interfaceC8028x1 = this.f25989h;
        if (interfaceC8028x1 != null) {
            interfaceC8028x1.mo29560a6();
        }
    }

    /* renamed from: J2 */
    public void m30229J2(String str, String str2) {
        m30291e0("zss_editor.liveStatus('%s',%s)", str, str2);
    }

    /* renamed from: K1 */
    public void m30231K1(String str, String str2) {
        m30291e0("zss_editor.receiveBase64('%s', '%s')", str, str2);
    }

    /* renamed from: O0 */
    public void m30244O0(String str) {
        m30291e0("zss_editor.insertHTML('%s')", str);
    }

    /* renamed from: P */
    public void m30246P(String str) {
        m30291e0("zss_editor.cancelMarktimeCur('%s')", str);
    }

    /* renamed from: P1 */
    public void m30248P1(String str, String str2) {
        m30285c0("zss_editor.changeAnnex(%s,'%s')", str, str2);
    }

    /* renamed from: Q1 */
    public void m30251Q1(String str, String str2) {
        m30285c0("zss_editor.changeAnnexImg(%s,'%s')", str, str2);
    }

    /* renamed from: R */
    public void m30252R(String str) {
        m30291e0("zss_editor.changeCourseActivityNumberArr(%s)", str);
    }

    /* renamed from: S */
    public void m30255S(String str, String str2) {
        m30291e0("zss_editor.changevoiceTit('%s','%s')", str, str2);
    }

    /* renamed from: S0 */
    public void m30256S0(String str) {
        m30291e0("setNoteHtml(%s)", str);
    }

    /* renamed from: T0 */
    public void m30259T0(String str, String str2, String str3, String str4) {
        m30285c0("zss_editor.insertRecentImage('%s', '%s', '%s', '%s')", str, str2, str3, str4);
    }

    /* renamed from: X */
    public void m30270X(String str, AbstractC37734d abstractC37734d) {
        m30294f0(String.format("zss_editor.dataURLtoBlob('%s')", str), abstractC37734d);
    }

    /* renamed from: i0 */
    public void m30303i0(String str) {
        m30282b0(String.format("zss_editor.focusEditor('%s')", str));
    }

    /* renamed from: m0 */
    public void m30315m0(String str, AbstractC37734d abstractC37734d) {
        m30294f0(String.format("zss_editor.getAllmarkTimeString('%s')", str), abstractC37734d);
    }

    /* renamed from: m2 */
    public void m30317m2(String str, AbstractC37734d abstractC37734d) {
        m30294f0(String.format("zss_editor.setLabelEdit(%s)", str), abstractC37734d);
    }

    /* renamed from: n0 */
    public void m30318n0(String str, AbstractC37734d abstractC37734d) {
        m30294f0(String.format("zss_editor.getOneAnnex('%s')", str), abstractC37734d);
    }

    /* renamed from: n2 */
    public void m30320n2(String str) {
        m30291e0("zss_editor.setNoticeButton(%s)", str);
    }

    /* renamed from: p0 */
    public final Bitmap m30324p0(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return NBSBitmapFactoryInstrumentation.decodeStream(this.f25982a.getContentResolver().openInputStream(uri));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22908e("Exception", e11.getMessage(), e11);
            return null;
        }
    }

    /* renamed from: q2 */
    public void m30329q2(String str, String str2) {
        m30288d0(String.format("zss_editor.setPlaceHolder('%s', '%s')", str, str2));
    }

    /* renamed from: t2 */
    public void m30338t2(String str) {
        m30291e0("zss_editor.setTitle('%s')", str);
    }

    /* renamed from: u0 */
    public void m30339u0(AbstractC37734d abstractC37734d) {
        m30294f0(String.format("zss_editor.getLabelEditData()", new Object[0]), abstractC37734d);
    }

    /* renamed from: u1 */
    public void m30340u1(String str, final String str2) {
        for (int i11 = 0; i11 < this.f25984c.size(); i11++) {
            final AbstractC37734d abstractC37734d = this.f25984c.get(i11);
            if (TextUtils.equals(str, abstractC37734d.m155210a())) {
                this.f25985d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC37734d.mo29676c(str2);
                    }
                }, 10L);
                this.f25984c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: v1 */
    public void m30343v1(String str, final String... strArr) {
        for (int i11 = 0; i11 < this.f25984c.size(); i11++) {
            final AbstractC37734d abstractC37734d = this.f25984c.get(i11);
            if (TextUtils.equals(str, abstractC37734d.m155210a())) {
                this.f25985d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.h0
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC37734d.mo29678d(strArr);
                    }
                }, 10L);
                this.f25984c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: z1 */
    public void m30355z1(String str, String str2) {
        m30291e0("zss_editor.openConnect('%s', '%s')", str, str2);
    }

    /* renamed from: A0 */
    public void m30200A0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getText()", abstractC37734d);
    }

    /* renamed from: A2 */
    public void m30202A2() {
        m30288d0("zss_editor.undo()");
    }

    /* renamed from: B0 */
    public void m30203B0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getTextSome()", abstractC37734d);
    }

    /* renamed from: B1 */
    public void m30204B1(String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new k(str));
        }
    }

    /* renamed from: B2 */
    public void m30205B2() {
        m30288d0("zss_editor.undoManagerSave()");
    }

    /* renamed from: C0 */
    public void m30206C0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getTitle()", abstractC37734d);
    }

    /* renamed from: C1 */
    public void m30207C1(String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new l(str));
        }
    }

    /* renamed from: C2 */
    public void m30208C2(Attachment attachment) {
        if (attachment == null) {
            return;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 18 && attachment.getAtt_clouddisk() != null) {
            attachment.getAtt_clouddisk().setForbidDownload(0);
            return;
        }
        if (attachmentType == 26 && attachment.getAtt_voice() != null) {
            attachment.getAtt_voice().setForbidDownload(0);
        } else {
            if (attachmentType != 29 || attachment.getAtt_video() == null) {
                return;
            }
            attachment.getAtt_video().setForbidDownload(0);
        }
    }

    /* renamed from: D0 */
    public void m30209D0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.hasEditorContent()", abstractC37734d);
    }

    /* renamed from: D1 */
    public void m30210D1(final String str, final String str2, final String str3) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25950a.f25989h.mo29658y2(str, str2, str3);
                }
            });
        }
    }

    /* renamed from: E0 */
    public LiveData<String> m30212E0() {
        return m30282b0("zss_editor.hasRange()");
    }

    /* renamed from: F0 */
    public void m30215F0() {
        m30282b0("zss_editor.htmlGetWord()");
    }

    /* renamed from: F1 */
    public void m30216F1(String str) {
        this.f25985d.postDelayed(new o(str), 100L);
    }

    /* renamed from: G0 */
    public void m30218G0() {
        ViewParent viewParent = this.f25983b;
        if (viewParent instanceof w) {
            ((w) viewParent).setHorizontalScrollState(1);
        }
    }

    /* renamed from: G1 */
    public void m30219G1(final String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25910a.f25989h.mo29666z5(str);
                }
            });
        }
    }

    /* renamed from: H0 */
    public void m30221H0() {
        ViewParent viewParent = this.f25983b;
        if (viewParent instanceof w) {
            ((w) viewParent).setHorizontalScrollState(2);
        }
    }

    /* renamed from: J1 */
    public void m30228J1() {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.r
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26037a.f25989h.mo29634s4();
                }
            });
        }
    }

    /* renamed from: K0 */
    public void m30230K0(Attachment attachment, boolean z11) {
        String strM107913D;
        if (attachment == null) {
            return;
        }
        attachment.getCid();
        try {
            strM107913D = new C26861d().m107980f().m107979e().m107913D(attachment);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM107913D = null;
        }
        if (TextUtils.isEmpty(strM107913D)) {
            return;
        }
        if (z11) {
            m30224I0(attachment.getCid(), strM107913D);
        } else {
            m30233L0(attachment.getCid(), strM107913D);
        }
    }

    /* renamed from: L1 */
    public void m30234L1() {
        m30288d0("zss_editor.redo()");
    }

    /* renamed from: M0 */
    public void m30236M0() {
        m30288d0("zss_editor.insertBlank()");
    }

    /* renamed from: M1 */
    public void m30237M1() {
        if (this.f25989h != null) {
            this.f25985d.post(new g());
        }
    }

    /* renamed from: N */
    public void m30239N() {
        if (this.f25989h != null) {
            this.f25985d.post(new n());
        }
    }

    /* renamed from: N0 */
    public void m30240N0(Attachment attachment, double d11) {
        if (attachment != null) {
            attachment.getCid();
            try {
                String strM107913D = new C26861d().m107980f().m107979e().m107913D(attachment);
                JSONObject jSONObject = new JSONObject();
                if (d11 >= 0.0d) {
                    jSONObject.put("cid", attachment.getCid());
                    jSONObject.put("time", d11);
                }
                m30285c0("zss_editor.insertCourseVideo(%s,%s)", jSONObject.toString(), strM107913D);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: N1 */
    public void m30241N1(final String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.c0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25925a.f25989h.mo29594j3(str);
                }
            });
        }
    }

    /* renamed from: O */
    public void m30243O() {
        m30282b0("zss_editor.becomefocus()");
    }

    /* renamed from: S1 */
    public void m30257S1() {
        m30282b0("zss_editor.restoreRange()");
    }

    /* renamed from: V */
    public void m30264V(String str) {
        this.f25985d.postDelayed(new p(str), 100L);
    }

    /* renamed from: W */
    public void m30267W(final String str, final String str2) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25945a.f25989h.mo29664z2(str, str2);
                }
            });
        }
    }

    /* renamed from: W0 */
    public boolean m30268W0() {
        return this.f25990i;
    }

    /* renamed from: W1 */
    public void m30269W1(final int i11) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.h
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25958a.f25989h.mo29612n2(i11);
                }
            });
        }
    }

    /* renamed from: X0 */
    public void m30271X0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.contrastAllData()", abstractC37734d);
    }

    /* renamed from: Y */
    public void m30273Y(String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new m(str));
        }
    }

    /* renamed from: Y0 */
    public void m30274Y0(final boolean z11) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25923a.f25989h.mo29549X(z11);
                }
            });
        }
    }

    /* renamed from: Y1 */
    public void m30275Y1() {
        m30288d0("zss_editor.getAllrange()");
    }

    /* renamed from: Z */
    public void m30276Z() {
        m30282b0("zss_editor.enabledEditingItems()");
    }

    /* renamed from: Z0 */
    public void m30277Z0(final boolean z11) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25929a.f25989h.mo29523R5(z11);
                }
            });
        }
    }

    /* renamed from: Z1 */
    public void m30278Z1(String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new h(str));
        }
    }

    /* renamed from: a0 */
    public final String m30279a0(String str) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 31 || cCharAt >= 127) {
                sb2.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
            } else {
                sb2.append(cCharAt);
            }
        }
        return sb2.toString();
    }

    /* renamed from: a1 */
    public boolean m30280a1() {
        int i11 = this.f25991j;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    /* renamed from: a2 */
    public void m30281a2(final String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25975a.f25989h.mo29603l4(str);
                }
            });
        }
    }

    /* renamed from: b2 */
    public void m30284b2(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.sendPanelStatus()", abstractC37734d);
    }

    /* renamed from: c0 */
    public LiveData<String> m30285c0(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return m30282b0(str);
    }

    /* renamed from: c2 */
    public void m30287c2(String str) {
        this.f25986e = str;
    }

    /* renamed from: e2 */
    public void m30293e2() {
        m30288d0("zss_editor.setContentEmpty()");
    }

    /* renamed from: f0 */
    public void m30294f0(String str, AbstractC37734d abstractC37734d) {
        if (abstractC37734d == null) {
            m30288d0(str);
            return;
        }
        this.f25984c.add(abstractC37734d);
        if (this.f25984c.size() > 10) {
            this.f25984c.remove(0);
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "executeJsForResult:" + str);
        WebView webView = this.f25983b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("javascript:javaJs");
        sb2.append(abstractC37734d.mo29677b() ? ".onResults('" : ".onResult('");
        sb2.append(abstractC37734d.m155210a());
        sb2.append("',");
        sb2.append(str);
        sb2.append(")");
        webView.evaluateJavascript(sb2.toString(), null);
    }

    /* renamed from: f1 */
    public void m30295f1() {
        m30288d0("zss_editor.markVoiceBofore()");
    }

    /* renamed from: f2 */
    public void m30296f2(String str) {
        this.f25987f = str;
    }

    /* renamed from: g0 */
    public void m30297g0(String str) {
        this.f25985d.post(new v(str));
    }

    /* renamed from: g2 */
    public void m30299g2(String str) {
        this.f25992k = str;
    }

    /* renamed from: h1 */
    public void m30301h1(final String str, final String str2) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.v
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26080a.f25989h.mo29566c6(str, str2);
                }
            });
        }
    }

    /* renamed from: h2 */
    public void m30302h2(boolean z11) {
        this.f25988g = z11;
    }

    /* renamed from: i1 */
    public void m30304i1(Attachment attachment, long j11) {
        if (this.f25989h != null) {
            this.f25985d.postDelayed(new u(attachment, j11), 100L);
        }
    }

    /* renamed from: i2 */
    public void m30305i2(InterfaceC8028x1 interfaceC8028x1) {
        this.f25989h = interfaceC8028x1;
    }

    /* renamed from: j0 */
    public void m30306j0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getAllData()", abstractC37734d);
    }

    /* renamed from: j1 */
    public void m30307j1(final Attachment attachment) {
        this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.i0
            @Override // java.lang.Runnable
            public final void run() {
                C7988k0.m30188o(this.f25968a, attachment);
            }
        });
    }

    /* renamed from: k0 */
    public void m30309k0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getAllImage()", abstractC37734d);
    }

    /* renamed from: l0 */
    public LiveData<String> m30312l0() {
        return m30282b0("zss_editor.getAllImageId()");
    }

    /* renamed from: m1 */
    public void m30316m1(String[] strArr, final int i11) {
        final ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "onImageClick:" + strArr.toString() + ",position:" + i11);
        for (String str : strArr) {
            arrayList.add(str);
        }
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.w
                @Override // java.lang.Runnable
                public final void run() {
                    C7988k0 c7988k0 = this.f26086a;
                    List list = arrayList;
                    c7988k0.f25989h.mo29491J8(list, i11 % list.size());
                }
            });
        }
    }

    /* renamed from: n1 */
    public void m30319n1(String[] strArr, final int i11, final int[] iArr) {
        final ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "onImageClick3:" + strArr.toString() + ",position:" + i11);
        for (String str : strArr) {
            arrayList.add(str);
        }
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.z
                @Override // java.lang.Runnable
                public final void run() {
                    C7988k0 c7988k0 = this.f26103a;
                    List list = arrayList;
                    c7988k0.f25989h.mo29527S7(list, i11 % list.size(), iArr);
                }
            });
        }
    }

    /* renamed from: o0 */
    public void m30321o0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getAllAnnex()", abstractC37734d);
    }

    /* renamed from: o1 */
    public void m30322o1(String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new d(str));
        }
    }

    /* renamed from: o2 */
    public void m30323o2(String str, ValueCallback<String> valueCallback) {
        if (this.f25983b != null) {
            this.f25983b.evaluateJavascript(String.format("zss_editor.setNoticeInfor(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b())), valueCallback);
        }
    }

    /* renamed from: p1 */
    public void m30325p1(final int i11, int[] iArr, final String str, final String str2) {
        this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.b0
            @Override // java.lang.Runnable
            public final void run() {
                C7988k0.m30192s(this.f25915a, i11, str, str2);
            }
        });
    }

    /* renamed from: q0 */
    public void m30327q0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getContent()", abstractC37734d);
    }

    /* renamed from: r0 */
    public void m30330r0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getEditContent()", abstractC37734d);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0213 A[PHI: r3
  0x0213: PHI (r3v1 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v0 boolean), (r3v3 boolean) binds: [B:3:0x000f, B:5:0x0015, B:79:0x01b1, B:95:0x01f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: r1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m30331r1() {
        String string;
        final Attachment attachmentM156009a;
        ClipData clipDataM133246d = C32778a.m133243c(this.f25982a).m133246d();
        if (clipDataM133246d == null || clipDataM133246d.getItemCount() <= 0) {
            string = null;
        } else {
            ClipData.Item itemAt = clipDataM133246d.getItemAt(0);
            C40809b c40809bM165757d = C40809b.m165757d();
            if (c40809bM165757d.m165763g()) {
                return m30334s1();
            }
            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onPasteEvent = ");
            sb2.append(c40809bM165757d.m165763g() ? "多选粘贴" : "单选粘贴");
            abstractC6346oM22919d.mo22935D(sb2.toString());
            C40808a c40808aM165761e = c40809bM165757d.m165761e();
            if (itemAt == null || c40808aM165761e == null || c40808aM165761e.m165753d() <= 0) {
                if (itemAt.getUri() != null && clipDataM133246d.getDescription() != null && clipDataM133246d.getDescription().getMimeType(0).startsWith("image")) {
                    try {
                        Bitmap bitmapM30324p0 = m30324p0(itemAt.getUri());
                        if (bitmapM30324p0 != null) {
                            String strM91542g = C22802x.m91542g(bitmapM30324p0, "");
                            if (!TextUtils.isEmpty(strM91542g)) {
                                final AlbumItem albumItem = new AlbumItem();
                                albumItem.setMediaPath(strM91542g);
                                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                                albumItem.setUploadOriginal(true);
                                if (this.f25989h != null) {
                                    this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.o
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f26021a.f25989h.mo29473F2(albumItem);
                                        }
                                    });
                                }
                                return "      ";
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } else if (clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "attachment") && TextUtils.equals(c40808aM165761e.m165754e(), "attachment")) {
                String strM165767b = ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
                if (!TextUtils.isEmpty(strM165767b) && (attachmentM156009a = C37914j.m156009a(strM165767b)) != null) {
                    this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.k
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7988k0.m30189p(this.f25979a, attachmentM156009a);
                        }
                    });
                    return "   ";
                }
            } else if (clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "html") && TextUtils.equals(c40808aM165761e.m165754e(), "html")) {
                final String strM165767b2 = ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
                if (!TextUtils.isEmpty(strM165767b2)) {
                    this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7988k0.m30176c(this.f26002a, strM165767b2);
                        }
                    });
                    return "   ";
                }
            } else if (clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "image") && TextUtils.equals(c40808aM165761e.m165754e(), "image")) {
                String strM165767b3 = ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
                final AlbumItem albumItem2 = new AlbumItem();
                if (!TextUtils.isEmpty(strM165767b3)) {
                    if (strM165767b3.startsWith("http")) {
                        String strM98171b = ImageUrlBuilder.m98169l(strM165767b3).m98176g().m98171b();
                        if (TextUtils.isEmpty(strM98171b)) {
                            albumItem2.setMediaUrl(strM165767b3);
                        } else {
                            albumItem2.setMediaUrl(strM98171b);
                        }
                    } else {
                        albumItem2.setMediaPath(strM165767b3);
                    }
                    albumItem2.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                    albumItem2.setUploadOriginal(true);
                    if (this.f25989h != null) {
                        this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f26006a.f25989h.mo29473F2(albumItem2);
                            }
                        });
                    }
                    return "      ";
                }
            }
            if (itemAt != null) {
                WebView webView = this.f25983b;
                zM30947i = webView instanceof EditorWebView ? ((EditorWebView) webView).m30947i() : false;
                if (zM30947i) {
                    string = itemAt.getHtmlText();
                    if (TextUtils.isEmpty(string) && !TextUtils.isEmpty(itemAt.getText())) {
                        string = itemAt.getText().toString();
                        if (!TextUtils.isEmpty(string) && string.contains("\n")) {
                            string = string.replaceAll("\n", "<br>");
                        }
                    }
                } else if (itemAt.getText() != null) {
                    string = itemAt.getText().toString();
                    if (!TextUtils.isEmpty(string) && string.contains("\n")) {
                        string = string.replaceAll("\n", "<br>");
                    }
                }
            }
        }
        if (zM30947i) {
            if (!TextUtils.isEmpty(string)) {
                String strM29094h = C7684a.m29093o(this.f25982a).m29094h(null, string);
                if (!TextUtils.isEmpty(strM29094h)) {
                    string = strM29094h;
                }
            }
            if (this.f25989h != null) {
                this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26025a.f25989h.mo29467D3();
                    }
                });
            }
        }
        return !TextUtils.isEmpty(string) ? string : "";
    }

    /* renamed from: r2 */
    public void m30332r2() {
        m30282b0("zss_editor.setTeachContent()");
    }

    /* renamed from: s0 */
    public LiveData<String> m30333s0() {
        return m30282b0("$(document).height()");
    }

    /* renamed from: t0 */
    public void m30336t0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getImageObjectIdAddUrl()", abstractC37734d);
    }

    /* renamed from: t1 */
    public void m30337t1(String[] strArr, int i11) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        Collections.addAll(arrayList, strArr);
        if (this.f25989h != null) {
            this.f25985d.post(new c(arrayList, i11));
        }
    }

    /* renamed from: u2 */
    public void m30341u2() {
        WebView webView = this.f25983b;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            String str = settings.getUserAgentString() + WebClient.f100158l;
            WebClient.f100159m = str;
            C6335d.m22917b().m22960c("webview_htmlHelp_study_ua_" + WebClient.f100158l);
            C6335d.m22917b().m22960c("webview_htmlHelp_ua_" + str);
            settings.setUserAgentString(m30279a0(str));
            settings.setSavePassword(false);
        }
    }

    /* renamed from: v2 */
    public void m30344v2(int i11) {
        this.f25991j = i11;
    }

    /* renamed from: w0 */
    public void m30345w0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.getRangeText()", abstractC37734d);
    }

    /* renamed from: w1 */
    public void m30346w1(int i11, int i12) {
        if (this.f25989h != null) {
            this.f25985d.postDelayed(new f(i11, i12), 100L);
        }
    }

    /* renamed from: w2 */
    public void m30347w2(final String str) {
        if (this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25954a.f25989h.mo29563b5(str);
                }
            });
        }
    }

    /* renamed from: x0 */
    public int m30348x0() {
        InterfaceC8028x1 interfaceC8028x1 = this.f25989h;
        if (interfaceC8028x1 != null) {
            return interfaceC8028x1.mo29659y8();
        }
        return 0;
    }

    /* renamed from: x1 */
    public void m30349x1(int i11, String str, String str2) {
        this.f25985d.post(new t(i11, str, str2));
    }

    /* renamed from: x2 */
    public void m30350x2(String str, int i11, int i12) {
        if (this.f25989h != null) {
            this.f25985d.post(new j(str, i11, i12));
        }
    }

    /* renamed from: y0 */
    public void m30351y0(AbstractC37734d abstractC37734d) {
        m30294f0("zss_editor.restoreRangeText()", abstractC37734d);
    }

    /* renamed from: y1 */
    public void m30352y1(int i11) {
        if (this.f25989h != null) {
            this.f25985d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.t
                @Override // java.lang.Runnable
                public final void run() {
                    C7988k0 c7988k0 = this.f26047a;
                    c7988k0.f25989h.mo29543V3((int) (c7988k0.f25983b.getContentHeight() * c7988k0.f25983b.getScale()));
                }
            }, 100L);
        }
    }

    /* renamed from: z0 */
    public final String m30354z0(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("templateType", str);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: z2 */
    public void m30356z2(String str, int i11, String str2, int i12) {
        if (this.f25989h != null) {
            this.f25985d.post(new i(str, i11, str2, i12));
        }
    }

    public C7988k0(WebView webView, Handler handler) {
        this.f25985d = new Handler(Looper.getMainLooper());
        Context context = webView.getContext();
        this.f25982a = context;
        if (context instanceof MutableContextWrapper) {
            this.f25982a = ((MutableContextWrapper) context).getBaseContext();
        }
        this.f25983b = webView;
        if (handler != null) {
            this.f25985d = handler;
        }
        this.f25992k = AccountManager.m97946E().m97969F().getPuid();
        if (Build.VERSION.SDK_INT >= 23 && (webView instanceof EditorWebView)) {
            C39506e c39506e = new C39506e();
            c39506e.m160329j(webView);
            c39506e.m160328i(this);
            ((EditorWebView) webView).setDragTouchHelperLisenter(c39506e);
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m30176c(C7988k0 c7988k0, String str) {
        c7988k0.m30244O0(str);
        InterfaceC8028x1 interfaceC8028x1 = c7988k0.f25989h;
        if (interfaceC8028x1 != null) {
            interfaceC8028x1.mo29467D3();
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m30180g(C7988k0 c7988k0, Activity activity, Attachment attachment) {
        c7988k0.getClass();
        c7988k0.m30321o0(c7988k0.new q(activity, attachment));
    }

    /* renamed from: i */
    public static /* synthetic */ void m30182i(C7988k0 c7988k0, Attachment attachment) {
        c7988k0.getClass();
        c7988k0.m30318n0(attachment.getCid(), c7988k0.new r(attachment));
    }

    /* renamed from: o */
    public static /* synthetic */ void m30188o(C7988k0 c7988k0, Attachment attachment) {
        c7988k0.getClass();
        c7988k0.m30318n0(attachment.getCid(), c7988k0.new s(attachment));
    }

    /* renamed from: p */
    public static /* synthetic */ void m30189p(C7988k0 c7988k0, Attachment attachment) {
        c7988k0.getClass();
        attachment.setCid(UUID.randomUUID().toString());
        c7988k0.m30230K0(attachment, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m30192s(C7988k0 c7988k0, int i11, String str, String str2) {
        Attachment attachmentM156009a;
        int size;
        Attachment attachmentM156009a2;
        c7988k0.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (attachmentM156009a = C37914j.m156009a(str)) != null) {
            Attachment attachmentMo63307s = C40307a.m163716j().mo63307s(attachmentM156009a);
            if (attachmentMo63307s != null) {
                attachmentM156009a = attachmentMo63307s;
            }
            if (attachmentM156009a.getAttachmentType() == 26 && TextUtils.equals(attachmentM156009a.getCid(), C23913a.m97488e0())) {
                C6518a.m23606k(c7988k0.f25982a, "不能播放正在录制的音频").m23623s();
                return;
            }
            if (c7988k0.m30258T(attachmentM156009a) == 1 && i11 == -1) {
                C40307a.m163728v().mo63175i(attachmentM156009a);
                c7988k0.m30264V(attachmentM156009a.getCid());
                return;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            ArrayList arrayList = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(str2);
                size = 0;
                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                    try {
                        JSONArray jSONArray2 = jSONArray.getJSONArray(i12);
                        if (jSONArray2 != null && jSONArray2.length() > 0) {
                            String string = jSONArray2.getString(0);
                            String string2 = jSONArray2.getString(1);
                            if (!TextUtils.isEmpty(string2) && (attachmentM156009a2 = C37914j.m156009a(string2)) != null) {
                                if (attachmentM156009a2.getAttachmentType() == 26) {
                                    PlayVoiceAttachment playVoiceAttachment = new PlayVoiceAttachment();
                                    playVoiceAttachment.setAttachment(attachmentM156009a2);
                                    if (!TextUtils.isEmpty(string)) {
                                        JSONArray jSONArray3 = new JSONArray(string);
                                        if (jSONArray3.length() > 0) {
                                            ArrayList<Integer> arrayList2 = new ArrayList<>();
                                            for (int i13 = 0; i13 < jSONArray3.length(); i13++) {
                                                arrayList2.add(Integer.valueOf(jSONArray3.optInt(i13, 0)));
                                            }
                                            playVoiceAttachment.setTimes(arrayList2);
                                        }
                                    }
                                    if (TextUtils.equals(attachmentM156009a.getCid(), attachmentM156009a2.getCid())) {
                                        size = arrayList.size();
                                    }
                                    arrayList.add(playVoiceAttachment);
                                } else {
                                    Attachment attachmentMo63307s2 = C40307a.m163716j().mo63307s(attachmentM156009a2);
                                    if (attachmentMo63307s2 != null) {
                                        PlayVoiceAttachment playVoiceAttachment2 = new PlayVoiceAttachment();
                                        playVoiceAttachment2.setAttachment(attachmentMo63307s2);
                                        if (TextUtils.equals(attachmentM156009a.getCid(), attachmentMo63307s2.getCid())) {
                                            size = arrayList.size();
                                        }
                                        arrayList.add(playVoiceAttachment2);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        e.printStackTrace();
                        if (arrayList.isEmpty()) {
                        }
                    }
                }
            } catch (JSONException e12) {
                e = e12;
                size = 0;
            }
            if (arrayList.isEmpty()) {
                int[][] iArr = {new int[]{size, i11 * 1000}};
                if (attachmentM156009a.getAttachmentType() == 26 || C40307a.m163716j().mo63307s(attachmentM156009a) != null) {
                    c7988k0.f25990i = true;
                    C40307a.m163716j().mo63297i(c7988k0.f25982a, arrayList, size, iArr);
                }
            }
        }
    }

    /* renamed from: z */
    public static /* synthetic */ void m30199z(C7988k0 c7988k0, Attachment attachment) {
        c7988k0.getClass();
        C6335d.m22919d().mo22935D("insertAttachment..");
        attachment.setCid(UUID.randomUUID().toString());
        c7988k0.m30230K0(attachment, false);
    }

    /* renamed from: D2 */
    public void m30211D2(String str, int i11) {
        m30288d0(String.format("zss_editor.updateFailImage('%s', %d)", str, Integer.valueOf(i11)));
    }

    /* renamed from: E2 */
    public void m30214E2(int i11) {
        C6335d.m22919d().mo22909i("HtmlEditor", "EditorNotice: windowHeight:" + i11);
        if (this.f25989h != null) {
            this.f25985d.post(new b(i11));
        }
    }

    /* renamed from: F2 */
    public void m30217F2(String str, String str2, int i11, int i12, int i13) {
        m30285c0("zss_editor.updateImage('%s',%d,'%s',%d,%d)", str, Integer.valueOf(i11), str2, Integer.valueOf(i12), Integer.valueOf(i13));
    }

    /* renamed from: H1 */
    public void m30222H1(String str, long j11, long j12) {
        m30285c0("zss_editor.playProgress('%s', %d, %d)", str, Long.valueOf(j11), Long.valueOf(j12));
    }

    /* renamed from: I0 */
    public void m30224I0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            m30285c0("zss_editor.insertAnnexBefore(%s,'%s')", str2, str);
        }
    }

    /* renamed from: I2 */
    public void m30226I2(String str, long j11, long j12, int i11) {
        m30285c0("zss_editor.updateImgProgress('%s', %d, %d, %d)", str, Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i11));
    }

    /* renamed from: J0 */
    public void m30227J0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            m30285c0("zss_editor.insertAnnexBeforeList(%s, %s)", str2, str);
        }
    }

    /* renamed from: K2 */
    public void m30232K2(String str, int i11, int i12, int i13, long j11) {
        m30291e0("zss_editor.openProgress('%s',%d,%d,%d,%d)", str, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Long.valueOf(j11));
    }

    /* renamed from: L0 */
    public void m30233L0(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            m30285c0("zss_editor.insertAnnex(%s,'%s')", str2, str);
        }
    }

    /* renamed from: L2 */
    public void m30235L2(String str, int i11, int[] iArr) {
        Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && i11 >= 0) {
            this.f25985d.post(new e(attachmentM156009a, i11, iArr));
        }
    }

    /* renamed from: M2 */
    public void m30238M2(String str, long j11, int i11) {
        m30291e0("zss_editor.videoMark('%s', '%d', '%d')", str, Long.valueOf(j11), Integer.valueOf(i11));
    }

    /* renamed from: N2 */
    public void m30242N2(String str, String str2) {
        C6335d.m22919d().mo22909i("HtmlEditor", "wordSaveCloud: title:" + str2);
        if (!TextUtils.isEmpty(str)) {
            Matcher matcher = Pattern.compile("^data:application/vnd.openxmlformats-officedocument.wordprocessingml.document;base64,").matcher(str);
            if (matcher.find()) {
                String strSubstring = str.substring(matcher.end());
                String str3 = C3030c.m4692a(UUID.randomUUID().toString()) + "_" + str2;
                C6335d.m22919d().mo22909i("HtmlEditor", "wordSaveCloud: path:" + str3);
                C6335d.m22919d().mo22909i("HtmlEditor", "wordSaveCloud: data:" + strSubstring);
                C22802x.m91539d(strSubstring, str3);
            }
        }
    }

    /* renamed from: O1 */
    public void m30245O1(int i11) {
        m30291e0("zss_editor.removeImage(%d)", Integer.valueOf(i11));
    }

    /* renamed from: P0 */
    public void m30247P0(String str, String str2, int i11, int i12) {
        m30285c0("zss_editor.insertImage('%s','%s',%d,%d)", str, str2, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: Q */
    public void m30249Q(String str, int i11) {
        m30291e0("zss_editor.changeCourseActivityNumber(%s, %d)", str, Integer.valueOf(i11));
    }

    /* renamed from: Q0 */
    public void m30250Q0(String str, String str2, String str3, String str4, int i11) {
        m30285c0("zss_editor.insertImageListAndroid(%s, %s, %s, %s, %d)", str, str2, str3, str4, Integer.valueOf(i11));
    }

    /* renamed from: R0 */
    public void m30253R0(String str, ValueCallback<String> valueCallback) {
        C6335d.m22919d().mo22909i("HtmlEditor", "setNoteContent:" + str);
        if (this.f25983b != null) {
            this.f25983b.evaluateJavascript(String.format("setNoteContent(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b())), valueCallback);
        }
    }

    /* renamed from: R1 */
    public void m30254R1(String str) {
        m30291e0("zss_editor.replyNotice(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b()));
    }

    /* renamed from: T */
    public final int m30258T(Attachment attachment) {
        return C40307a.m163728v().mo63173g(attachment);
    }

    /* renamed from: T1 */
    public void m30260T1(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "reuploadFile:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.x
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26095a.f25989h.mo29665z4(attachmentM156009a);
                }
            });
        }
    }

    /* renamed from: U */
    public void m30261U(int i11, int i12) {
        C6335d.m22919d().mo22909i("HtmlEditor", "EditorNotice: cursorPos:" + i11 + ",windowHeight:" + i12);
        if (this.f25989h != null) {
            this.f25985d.post(new a(i11, i12));
        }
    }

    /* renamed from: U0 */
    public void m30262U0(String str) {
        if (!TextUtils.isEmpty(str)) {
            String strM30354z0 = m30354z0(str);
            if (!TextUtils.isEmpty(strM30354z0)) {
                m30285c0("zss_editor.insertTemplate(%s)", strM30354z0);
            }
        }
    }

    /* renamed from: U1 */
    public void m30263U1(String str, final String str2) {
        C6335d.m22919d().mo22909i("HtmlEditor", "revoiceTit:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.f
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25942a.f25989h.mo29502M2(attachmentM156009a, str2);
                }
            });
        }
    }

    /* renamed from: V0 */
    public void m30265V0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m30285c0("zss_editor.insertTemplateByType('%s')", str);
    }

    /* renamed from: V1 */
    public void m30266V1(String str, final String str2) {
        C6335d.m22919d().mo22909i("HtmlEditor", "revoiceTit:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.u
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26053a.f25989h.mo29502M2(attachmentM156009a, str2);
                }
            });
        }
    }

    /* renamed from: X1 */
    public void m30272X1() {
        C6335d.m22919d().mo22909i("console", "-------scrollToCursorPos()------");
        m30288d0("zss_editor.scrollToCursorPos()");
    }

    /* renamed from: b0 */
    public LiveData<String> m30282b0(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "evaluateJavascript:" + str);
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.f25983b.evaluateJavascript(str, new ValueCallback() { // from class: com.chaoxing.libhtmleditor.ui.e
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                mutableLiveData.postValue((String) obj);
            }
        });
        return mutableLiveData;
    }

    /* renamed from: b1 */
    public void m30283b1(String str, long j11) {
        m30291e0("zss_editor.mark('%s', '%d')", str, Long.valueOf(j11));
    }

    /* renamed from: c1 */
    public void m30286c1(String str, int i11, String str2, int i12, int i13) {
        m30291e0("zss_editor.markCourse('%s', %d, '%s', %d, %d)", str, Integer.valueOf(i11), str2, Integer.valueOf(i12), Integer.valueOf(i13));
    }

    /* renamed from: d0 */
    public void m30288d0(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "executeJs:" + str);
        WebView webView = this.f25983b;
        if (webView != null) {
            webView.evaluateJavascript("javascript:" + str, null);
        }
    }

    /* renamed from: d1 */
    public void m30289d1(String str, int i11) {
        m30291e0("zss_editor.markDoubt('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: d2 */
    public void m30290d2(String str, String str2, String str3, ValueCallback<String> valueCallback) {
        if (TextUtils.isEmpty(str2)) {
            str2 = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "setNoteContent:" + str + "-----imgArr ===" + str2);
        WebView webView = this.f25983b;
        if (webView != null) {
            webView.evaluateJavascript(String.format("zss_editor.setContent('%s', %s, %d, %s)", str, str2, 0, str3), valueCallback);
        }
    }

    /* renamed from: e0 */
    public void m30291e0(String str, Object... objArr) {
        m30288d0(String.format(str, objArr));
    }

    /* renamed from: e1 */
    public void m30292e1(String str, int i11) {
        m30291e0("zss_editor.markFocus('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: g1 */
    public void m30298g1(final Activity activity, String str) {
        AttChatCourse att_chat_course;
        LiveStatus liveStatusMo29564b9;
        C6335d.m22919d().mo22909i("HtmlEditor", "onClickAttachment:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null) {
            if (TextUtils.equals(this.f25992k, AccountManager.m97946E().m97969F().getPuid())) {
                m30208C2(attachmentM156009a);
            }
            if (attachmentM156009a.getAttachmentType() == 29) {
                m30307j1(attachmentM156009a);
                return;
            }
            if (attachmentM156009a.getAttachmentType() == 26) {
                if (attachmentM156009a.getAttachmentType() == 26 && TextUtils.equals(attachmentM156009a.getCid(), C23913a.m97488e0())) {
                    C6518a.m23606k(this.f25982a, "不能播放正在录制的音频").m23623s();
                    return;
                } else {
                    this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.q
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7988k0.m30180g(this.f26029a, activity, attachmentM156009a);
                        }
                    });
                    return;
                }
            }
            if (attachmentM156009a.getAttachmentType() == 15 && (att_chat_course = attachmentM156009a.getAtt_chat_course()) != null) {
                if (att_chat_course.getType() == 4) {
                    InterfaceC8028x1 interfaceC8028x1 = this.f25989h;
                    if (interfaceC8028x1 != null && (liveStatusMo29564b9 = interfaceC8028x1.mo29564b9(attachmentM156009a)) != null) {
                        if (liveStatusMo29564b9.getLivestatus() == 0 && att_chat_course.getLiveParams(LiveParams.class) != null) {
                            if (TextUtils.equals(((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getPuid() + "", AccountManager.m97946E().m97969F().getPuid()) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                                C6518a.m23606k(this.f25982a, "有录音正在进行，请稍后再试").m23623s();
                                return;
                            }
                        }
                        att_chat_course.setLiveStatus(liveStatusMo29564b9);
                    }
                } else if (att_chat_course.getAtype() == 5) {
                    if (att_chat_course.getStatus() == 0 && !m30280a1()) {
                        C6518a.m23606k(this.f25982a, "活动未发放").m23623s();
                        return;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("courseId", this.f25987f);
                    bundle.putString("classId", this.f25986e);
                    bundle.putString("aid", att_chat_course.getAid());
                    C40307a.m163712f().mo63276b(this.f25982a, bundle);
                    return;
                }
                String url = att_chat_course.getUrl();
                if (!this.f25988g && !TextUtils.isEmpty(this.f25986e) && !TextUtils.isEmpty(url)) {
                    if (url.contains("classId=&")) {
                        url = url.replace("classId=", "classId=" + this.f25986e);
                    } else if (!url.contains("classId=")) {
                        url = url.concat("&classId=" + this.f25986e);
                    }
                }
                if (!TextUtils.isEmpty(url)) {
                    if (url.contains("roleType=")) {
                        url = url.replace("roleType=", "roleType=" + this.f25991j);
                    } else if (!url.contains("roleType=")) {
                        if (!url.contains("?")) {
                            url = url + "?roleType=" + this.f25991j;
                        } else {
                            url = url + "&roleType=" + this.f25991j;
                        }
                    }
                    if (url.contains("ut=")) {
                        url = url.replace("ut=", "ut=t");
                    } else if (!url.contains("ut=")) {
                        if (!url.contains("?")) {
                            url = url + "?ut=t";
                        } else {
                            url = url + "&ut=t";
                        }
                    }
                }
                att_chat_course.setUrl(url);
                attachmentM156009a.setAtt_chat_course(att_chat_course);
            }
            if (attachmentM156009a.getAttachmentType() != 19 || !this.f25988g) {
                C40307a.m163716j().mo63298j(this.f25982a, attachmentM156009a);
                if (attachmentM156009a.getAtt_note() != null) {
                    C40307a.m163722p().mo63333b();
                }
            }
        }
    }

    /* renamed from: h0 */
    public void m30300h0(String str, int i11) {
        m30291e0("zss_editor.exitFullscreen('%s',%d)", str, Integer.valueOf(i11));
    }

    /* renamed from: j2 */
    public void m30308j2(int i11) {
        m30291e0("zss_editor.setFontSize('%d')", Integer.valueOf(i11));
    }

    /* renamed from: k1 */
    public void m30310k1(String str) {
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null) {
            if (TextUtils.equals(this.f25992k, AccountManager.m97946E().m97969F().getPuid())) {
                m30208C2(attachmentM156009a);
            }
            if (attachmentM156009a.getAttachmentType() == 29) {
                this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        C7988k0.m30182i(this.f26042a, attachmentM156009a);
                    }
                });
            }
        }
    }

    /* renamed from: l1 */
    public void m30313l1(String str) {
        EditingItemStatus editingItemStatusCreateFromJsValue;
        C6335d.m22919d().mo22909i("HtmlEditor", "onEditingItemStatusChanged:" + str);
        if (this.f25983b != null && this.f25982a != null && (editingItemStatusCreateFromJsValue = EditingItemStatus.createFromJsValue(str)) != null) {
            C7687d.m29162c(this.f25982a).m29169h(editingItemStatusCreateFromJsValue);
            EventBus.getDefault().post(new C38134a(this.f25982a, editingItemStatusCreateFromJsValue));
        }
    }

    /* renamed from: l2 */
    public void m30314l2(ArrayList<String> arrayList) {
        m30285c0("zss_editor.highlight(%s)", C41243d.m166798a().m107913D(arrayList));
    }

    /* renamed from: p2 */
    public void m30326p2(int i11) {
        m30291e0("zss_editor.setPaddingTop('%d')", Integer.valueOf(i11));
    }

    /* renamed from: q1 */
    public void m30328q1(String str, int i11) {
        m30291e0("zss_editor.onMarktimeCur('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: s1 */
    public String m30334s1() {
        C40808a c40808aM165761e;
        String str;
        final Attachment attachmentM156009a;
        AttWebPage att_web;
        C40809b c40809bM165757d = C40809b.m165757d();
        if (c40809bM165757d.m165763g()) {
            c40808aM165761e = c40809bM165757d.m165762f();
        } else {
            c40808aM165761e = c40809bM165757d.m165761e();
        }
        AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onPasteEventBatch = ");
        if (c40809bM165757d.m165763g()) {
            str = "多选粘贴";
        } else {
            str = "单选粘贴";
        }
        sb2.append(str);
        abstractC6346oM22919d.mo22935D(sb2.toString());
        if (c40808aM165761e != null && c40808aM165761e.m165753d() > 0) {
            C32778a c32778aM133243c = C32778a.m133243c(this.f25982a);
            for (int i11 = 0; i11 < c40808aM165761e.m165753d(); i11++) {
                C40808a.a aVarM165752c = c40808aM165761e.m165752c(i11);
                if (aVarM165752c instanceof C40810c) {
                    c32778aM133243c.m133251i(ClipData.newPlainText("attachment", "不支持在此处粘贴附件"));
                    String strM165767b = ((C40810c) c40808aM165761e.m165752c(i11)).m165767b();
                    if (!TextUtils.isEmpty(strM165767b) && (attachmentM156009a = C37914j.m156009a(strM165767b)) != null) {
                        if (attachmentM156009a.getAttachmentType() == 25 && (att_web = attachmentM156009a.getAtt_web()) != null && att_web.getType() == 1) {
                            c32778aM133243c.m133251i(ClipData.newPlainText("text", "[群公告]"));
                            try {
                                C6335d.m22919d().mo22935D("insertHtml..");
                                this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.n
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f26016a.m30244O0("[群公告]");
                                    }
                                });
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                C6335d.m22919d().mo22954v("insertHtml  clipDataPublic error");
                            }
                        } else {
                            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.y
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C7988k0.m30199z(this.f26099a, attachmentM156009a);
                                }
                            });
                        }
                    }
                } else if (aVarM165752c instanceof C40811d) {
                    c32778aM133243c.m133251i(ClipData.newPlainText("image", "[图片]"));
                    String strM165769b = ((C40811d) c40808aM165761e.m165752c(i11)).m165769b();
                    final AlbumItem albumItem = new AlbumItem();
                    if (!TextUtils.isEmpty(strM165769b)) {
                        if (!strM165769b.startsWith("http")) {
                            albumItem.setMediaPath(strM165769b);
                        } else {
                            String strM98171b = ImageUrlBuilder.m98169l(strM165769b).m98176g().m98171b();
                            if (!TextUtils.isEmpty(strM98171b)) {
                                albumItem.setMediaUrl(strM98171b);
                            } else {
                                albumItem.setMediaUrl(strM165769b);
                            }
                        }
                        albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                        albumItem.setUploadOriginal(true);
                        if (this.f25989h != null) {
                            C6335d.m22919d().mo22935D("onPasteImage..");
                            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.d0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f25931a.f25989h.mo29473F2(albumItem);
                                }
                            });
                        }
                    }
                } else if (aVarM165752c instanceof C40812e) {
                    final String strM165771b = ((C40812e) aVarM165752c).m165771b();
                    if (!TextUtils.isEmpty(strM165771b)) {
                        c32778aM133243c.m133251i(ClipData.newPlainText("text", strM165771b));
                        try {
                            C6335d.m22919d().mo22935D("insertHtml..");
                            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.e0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f25938a.m30244O0(strM165771b);
                                }
                            });
                        } catch (Exception e12) {
                            e12.printStackTrace();
                            C6335d.m22919d().mo22954v("insertHtml error");
                        }
                    }
                }
            }
            return "   ";
        }
        return "";
    }

    /* renamed from: s2 */
    public void m30335s2(int i11) {
        m30291e0("zss_editor.setTextColor('%d')", Integer.valueOf(i11));
    }

    /* renamed from: v0 */
    public final String m30342v0(String str) throws NoSuchAlgorithmException {
        Elements elementsSelect = Jsoup.parseBodyFragment(str).select(SocialConstants.PARAM_IMG_URL);
        if (elementsSelect != null && elementsSelect.size() > 0) {
            Iterator<Element> it = elementsSelect.iterator();
            while (it.hasNext()) {
                String strAttr = it.next().attr(MapBundleKey.MapObjKey.OBJ_SRC);
                if (!C26117w.m106867s(strAttr)) {
                    if (!C26117w.m106867s(strAttr)) {
                        Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(strAttr);
                        if (matcher.find()) {
                            String strGroup = matcher.group(1);
                            String strSubstring = strAttr.substring(matcher.end());
                            String strM4696e = C3030c.m4696e(C26104j.m106658d(strAttr) + C3734b.f7400h + strGroup);
                            if (!C26117w.m106867s(strM4696e) && (new File(strM4696e).exists() || C22802x.m91539d(strSubstring, strM4696e))) {
                                return strM4696e;
                            }
                        }
                    }
                    return strAttr;
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: y2 */
    public void m30353y2(String str, final int i11) {
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f25989h != null) {
            this.f25985d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.i
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25965a.f25989h.mo29544V5(attachmentM156009a, i11, "");
                }
            });
        }
    }

    /* renamed from: k2 */
    public void m30311k2(String str, String str2, boolean z11) {
    }
}
