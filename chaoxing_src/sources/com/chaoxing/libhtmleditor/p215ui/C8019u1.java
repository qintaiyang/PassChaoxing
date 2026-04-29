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
import com.chaoxing.libhtmleditor.bean.OpenImage;
import com.chaoxing.libhtmleditor.bean.PastedImage;
import com.chaoxing.libhtmleditor.manager.C7684a;
import com.chaoxing.libhtmleditor.manager.C7695l;
import com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper;
import com.chaoxing.libhtmleditor.widget.EditorWebView;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttWebPage;
import com.chaoxing.mobile.editor.bean.PlayVoiceAttachment;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import com.chaoxing.mobile.note.NoteImage;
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
import de.C32518b;
import java.io.File;
import java.io.FileNotFoundException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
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
import p858pd.C38979a;
import p918rd.C39510i;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import tg.C40302u;
import tj.C40307a;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.libhtmleditor.ui.u1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8019u1 implements PastedImageUploadHelper.InterfaceC7956k {

    /* renamed from: n */
    public static final String f26059n = "javaJs";

    /* renamed from: a */
    public Context f26060a;

    /* renamed from: b */
    public WebView f26061b;

    /* renamed from: d */
    public Handler f26063d;

    /* renamed from: e */
    public String f26064e;

    /* renamed from: f */
    public String f26065f;

    /* renamed from: g */
    public boolean f26066g;

    /* renamed from: h */
    public InterfaceC8028x1 f26067h;

    /* renamed from: j */
    public int f26069j;

    /* renamed from: k */
    public PastedImageUploadHelper f26070k;

    /* renamed from: l */
    public String f26071l;

    /* renamed from: m */
    public boolean f26072m;

    /* renamed from: c */
    public List<AbstractC37734d> f26062c = new ArrayList();

    /* renamed from: i */
    public boolean f26068i = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ long val$mills;

        public a(Attachment attachment, long j11) {
            this.val$attachment = attachment;
            this.val$mills = j11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29618o7(this.val$attachment, this.val$mills);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$a0 */
    public class a0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ArrayList val$pastedImages;

        public a0(ArrayList arrayList) {
            this.val$pastedImages = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26070k.m30140c(this.val$pastedImages);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$js;

        public b(String str) {
            this.val$js = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.m30638z0(this.val$js);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$b0 */
    public class b0 implements InterfaceC40498c<Object> {

        /* renamed from: a */
        public final /* synthetic */ PastedImage f26073a;

        public b0(PastedImage pastedImage) {
            this.f26073a = pastedImage;
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws NumberFormatException {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImageM163666m = C40302u.m163653k(C8019u1.this.f26060a.getApplicationContext()).m163666m(this.f26073a.getId());
            if (noteImageM163666m == null) {
                noteImageM163666m = new NoteImage();
                noteImageM163666m.setCode(this.f26073a.getId());
            }
            try {
                Uri uri = Uri.parse(this.f26073a.getUrl());
                String queryParameter = uri.getQueryParameter("rw");
                String queryParameter2 = uri.getQueryParameter("rh");
                if (!TextUtils.isEmpty(queryParameter) && !TextUtils.isEmpty(queryParameter2)) {
                    int i11 = Integer.parseInt(queryParameter);
                    int i12 = Integer.parseInt(queryParameter2);
                    if (i11 > 0) {
                        noteImageM163666m.setWidth(i11);
                    }
                    if (i12 > 0) {
                        noteImageM163666m.setHeight(i12);
                    }
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            noteImageM163666m.setImgUrl(this.f26073a.getUrl());
            C40302u.m163653k(C8019u1.this.f26060a.getApplicationContext()).m163676y(noteImageM163666m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$c */
    public class c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$cursorPos;
        final /* synthetic */ int val$windowHeight;

        public c(int i11, int i12) {
            this.val$cursorPos = i11;
            this.val$windowHeight = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29538U5(this.val$cursorPos, this.val$windowHeight);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$c0 */
    public class c0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public c0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29646u6();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$d */
    public class d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$windowHeight;

        public d(int i11) {
            this.val$windowHeight = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29640t8(this.val$windowHeight);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$d0 */
    public class d0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public d0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29461B8();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$e */
    public class e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ List val$imageUrl;
        final /* synthetic */ int val$position;

        public e(List list, int i11) {
            this.val$imageUrl = list;
            this.val$position = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            InterfaceC8028x1 interfaceC8028x1 = C8019u1.this.f26067h;
            List<String> list = this.val$imageUrl;
            interfaceC8028x1.mo29584g2(list, this.val$position % list.size());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$e0 */
    public class e0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$json;

        public e0(String str) {
            this.val$json = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29574e6(this.val$json);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$f */
    public class f implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public f(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29457A6(this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$f0 */
    public class f0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$json;

        public f0(String str) {
            this.val$json = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29526S6(this.val$json);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$g */
    public class g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;
        final /* synthetic */ int val$time;
        final /* synthetic */ int[] val$timeArr;

        public g(Attachment attachment, int i11, int[] iArr) {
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
            C8019u1.this.f26068i = true;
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
                            C8019u1.this.m30528X1(this.val$attachment.getCid(), i11);
                            break;
                        }
                        int i14 = length - 1;
                        if (this.val$time >= this.val$timeArr[i14]) {
                            C8019u1.this.m30528X1(this.val$attachment.getCid(), i14);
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
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$g0 */
    public class g0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public g0(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.m30433A0("cxeditor.closeVoiceAnimate('%s')", this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$h */
    public class h implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$firstY;
        final /* synthetic */ int val$lastY;

        public h(int i11, int i12) {
            this.val$firstY = i11;
            this.val$lastY = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29474F5((int) (this.val$firstY * C8019u1.this.f26061b.getScale()), (int) (this.val$lastY * C8019u1.this.f26061b.getScale()));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$h0 */
    public class h0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteImage val$noteImage;

        public h0(NoteImage noteImage) {
            this.val$noteImage = noteImage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163719m().mo63322b(this.val$noteImage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29506N2();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$i0 */
    public class i0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$json;

        public i0(String str) {
            this.val$json = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29518Q6(this.val$json);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$classtime;

        public j(String str) {
            this.val$classtime = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29475F6(this.val$classtime);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$j0 */
    public class j0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ NoteImage val$noteImage;

        public j0(NoteImage noteImage) {
            this.val$noteImage = noteImage;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163719m().mo63322b(this.val$noteImage);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$k */
    public class k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$type;

        public k(String str) {
            this.val$type = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29531T(this.val$type);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$k0 */
    public class k0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$attachmentStr;

        public k0(String str) {
            this.val$attachmentStr = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            AttChatCourse att_chat_course;
            LiveStatus liveStatusMo29564b9;
            NBSRunnableInstrumentation.preRunMethod(this);
            C6335d.m22919d().mo22909i("HtmlEditor", "onClickAttachment:" + this.val$attachmentStr);
            Attachment attachmentM156009a = C37914j.m156009a(this.val$attachmentStr);
            if (attachmentM156009a != null) {
                if (TextUtils.equals(C8019u1.this.f26071l, AccountManager.m97946E().m97969F().getPuid())) {
                    C8019u1.this.m30452E3(attachmentM156009a);
                }
                if (attachmentM156009a.getAttachmentType() == 29) {
                    C8019u1.this.m30503R1(attachmentM156009a);
                } else if (attachmentM156009a.getAttachmentType() == 26) {
                    if (attachmentM156009a.getAttachmentType() == 26 && TextUtils.equals(attachmentM156009a.getCid(), C23913a.m97488e0())) {
                        C6518a.m23606k(C8019u1.this.f26060a, "不能播放正在录制的音频").m23623s();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    C40307a.m163716j().mo63298j(C8019u1.this.f26060a, attachmentM156009a);
                } else {
                    if (attachmentM156009a.getAttachmentType() == 15 && (att_chat_course = attachmentM156009a.getAtt_chat_course()) != null) {
                        if (att_chat_course.getType() == 4) {
                            if (C8019u1.this.f26067h != null && (liveStatusMo29564b9 = C8019u1.this.f26067h.mo29564b9(attachmentM156009a)) != null) {
                                if (liveStatusMo29564b9.getLivestatus() == 0 && att_chat_course.getLiveParams(LiveParams.class) != null) {
                                    if (TextUtils.equals(((LiveParams) att_chat_course.getLiveParams(LiveParams.class)).getPuid() + "", AccountManager.m97946E().m97969F().getPuid()) && C23913a.m97492h0() != null && C23913a.m97492h0().m97565n0() == 1) {
                                        C6518a.m23606k(C8019u1.this.f26060a, "有录音正在进行，请稍后再试").m23623s();
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                }
                                att_chat_course.setLiveStatus(liveStatusMo29564b9);
                            }
                        } else if (att_chat_course.getAtype() == 5) {
                            if (att_chat_course.getStatus() == 0 && !C8019u1.this.m30458G1()) {
                                C6518a.m23606k(C8019u1.this.f26060a, "活动未发放").m23623s();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putString("courseId", C8019u1.this.f26065f);
                                bundle.putString("classId", C8019u1.this.f26064e);
                                bundle.putString("aid", att_chat_course.getAid());
                                C40307a.m163712f().mo63276b(C8019u1.this.f26060a, bundle);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        String url = att_chat_course.getUrl();
                        if (!C8019u1.this.f26066g && !TextUtils.isEmpty(C8019u1.this.f26064e) && !TextUtils.isEmpty(url)) {
                            if (url.contains("classId=&")) {
                                url = url.replace("classId=", "classId=" + C8019u1.this.f26064e);
                            } else if (!url.contains("classId=")) {
                                url = url.concat("&classId=" + C8019u1.this.f26064e);
                            }
                        }
                        if (!TextUtils.isEmpty(url)) {
                            if (url.contains("roleType=")) {
                                url = url.replace("roleType=", "roleType=" + C8019u1.this.f26069j);
                            } else if (!url.contains("roleType=")) {
                                if (!url.contains("?")) {
                                    url = url + "?roleType=" + C8019u1.this.f26069j;
                                } else {
                                    url = url + "&roleType=" + C8019u1.this.f26069j;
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
                    if (attachmentM156009a.getAttachmentType() != 19 || !C8019u1.this.f26066g) {
                        C40307a.m163716j().mo63298j(C8019u1.this.f26060a, attachmentM156009a);
                        if (attachmentM156009a.getAtt_note() != null) {
                            C40307a.m163722p().mo63333b();
                        }
                    }
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$l */
    public class l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$html;
        final /* synthetic */ String val$id;
        final /* synthetic */ int val$position;
        final /* synthetic */ String val$src;
        final /* synthetic */ int val$y;

        public l(String str, int i11, String str2, int i12, String str3) {
            this.val$html = str;
            this.val$y = i11;
            this.val$src = str2;
            this.val$position = i12;
            this.val$id = str3;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29498L4(this.val$html, this.val$y, this.val$src, this.val$position, this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$l0 */
    public class l0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public l0(Attachment attachment) {
            this.val$attachment = attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            LiveData<Attachment> liveDataMo63291c = C40307a.m163716j().mo63291c(C8019u1.this.f26060a, this.val$attachment);
            if (liveDataMo63291c != null) {
                liveDataMo63291c.observe((LifecycleOwner) C8019u1.this.f26060a, new Observer() { // from class: com.chaoxing.libhtmleditor.ui.v1
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        Attachment attachment = (Attachment) obj;
                        C8019u1.this.m30588m2(attachment, attachment.getAtt_video().getUrl());
                    }
                });
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$m */
    public class m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$html;
        final /* synthetic */ int val$position;
        final /* synthetic */ String val$src;
        final /* synthetic */ int val$y;

        public m(String str, int i11, String str2, int i12) {
            this.val$html = str;
            this.val$y = i11;
            this.val$src = str2;
            this.val$position = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29600k6(this.val$html, this.val$y, this.val$src, this.val$position);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$m0 */
    public class m0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Attachment val$attachment;

        public m0(Attachment attachment) {
            this.val$attachment = attachment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C40307a.m163716j().mo63298j(C8019u1.this.f26060a, this.val$attachment);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$n */
    public class n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$centerX;
        final /* synthetic */ String val$html;
        final /* synthetic */ int val$y;

        public n(String str, int i11, int i12) {
            this.val$html = str;
            this.val$centerX = i11;
            this.val$y = i12;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29537U3(this.val$html, (int) (C8019u1.this.f26061b.getScale() * this.val$centerX), this.val$y);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$n0 */
    public class n0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public n0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26061b instanceof q0) {
                ((q0) C8019u1.this.f26061b).setHorizontalScrollState(2);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$o */
    public class o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$url;

        public o(String str) {
            this.val$url = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29645u3(this.val$url);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$o0 */
    public class o0 implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public o0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26061b instanceof q0) {
                ((q0) C8019u1.this.f26061b).setHorizontalScrollState(1);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$p */
    public class p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$title;

        public p(String str) {
            this.val$title = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29580f8(this.val$title);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$p0 */
    public class p0 implements C7684a.e {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.libhtmleditor.ui.u1$p0$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$imageList;

            public a(List list) {
                this.val$imageList = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Iterator it = this.val$imageList.iterator();
                while (it.hasNext()) {
                    C40307a.m163719m().mo63322b((NoteImage) it.next());
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public p0() {
        }

        @Override // com.chaoxing.libhtmleditor.manager.C7684a.e
        /* renamed from: a */
        public void mo29113a(List<NoteImage> list) {
            if (!C8019u1.this.f26072m || list == null || list.isEmpty()) {
                return;
            }
            C8019u1.this.f26063d.postDelayed(new a(list), 200L);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$q */
    public class q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.f26067h.mo29542V();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$q0 */
    public interface q0 {
        void setHorizontalScrollState(int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$r */
    public class r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$callBack;
        final /* synthetic */ LinkedHashMap val$map;
        final /* synthetic */ String val$url;

        public r(String str, LinkedHashMap linkedHashMap, String str2) {
            this.val$url = str;
            this.val$map = linkedHashMap;
            this.val$callBack = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.m30582l0(this.val$url, this.val$map, this.val$callBack);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$s */
    public class s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$callBack;
        final /* synthetic */ LinkedHashMap val$map;
        final /* synthetic */ String val$url;

        public s(String str, LinkedHashMap linkedHashMap, String str2) {
            this.val$url = str;
            this.val$map = linkedHashMap;
            this.val$callBack = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.m30586m0(this.val$url, this.val$map, this.val$callBack);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$t */
    public class t implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f26076a;

        public t(String str) {
            this.f26076a = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<String> c32518b) {
            if (!c32518b.m132375f()) {
                String str = c32518b.f125855c;
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                if (!TextUtils.isEmpty(this.f26076a)) {
                    C6335d.m22919d().mo22909i("console", "---commonGetRequest---finalCallBack=" + this.f26076a + "---data" + str);
                    C8019u1.this.m30630x0(String.format(this.f26076a, str));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$u */
    public class u implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ String f26078a;

        public u(String str) {
            this.f26078a = str;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C32518b<String> c32518b) {
            if (!c32518b.m132375f()) {
                String str = c32518b.f125855c;
                if (TextUtils.isEmpty(str)) {
                    str = "";
                }
                if (!TextUtils.isEmpty(this.f26078a)) {
                    C6335d.m22919d().mo22909i("console", "---commonPostRequest---finalCallBack=" + this.f26078a + "---data" + str);
                    C8019u1.this.m30630x0(String.format(this.f26078a, str));
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$v */
    public class v implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$id;

        public v(String str) {
            this.val$id = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C8019u1.this.m30433A0("cxeditor.openVoiceAnimate('%s')", this.val$id);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$w */
    public class w implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public w() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29562b3();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$x */
    public class x implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ArrayList val$idList;
        final /* synthetic */ String val$ids;

        public x(String str, ArrayList arrayList) {
            this.val$ids = str;
            this.val$idList = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29593j2(this.val$ids, this.val$idList);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$y */
    public class y implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public y() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26067h != null) {
                C8019u1.this.f26067h.mo29654w4();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.u1$z */
    public class z implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ boolean val$b;

        public z(boolean z11) {
            this.val$b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C8019u1.this.f26060a != null && (C8019u1.this.f26060a instanceof Activity)) {
                if (this.val$b) {
                    ((Activity) C8019u1.this.f26060a).getWindow().addFlags(128);
                } else {
                    ((Activity) C8019u1.this.f26060a).getWindow().clearFlags(128);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: B2 */
    public void m30439B2(String str, String str2) {
        m30433A0("cxeditor.removePartComment('%s', '%s')", str, str2);
    }

    /* renamed from: C2 */
    public void m30443C2(String str, String str2) {
        m30634y0("cxeditor.changeAnnex(%s,'%s')", str, str2);
    }

    /* renamed from: D3 */
    public void m30448D3(String str) {
        m30634y0("cxeditor.updateAppImage(%s)", str);
    }

    /* renamed from: E2 */
    public void m30451E2(String str) {
        m30433A0("cxeditor.replacePasteImages('%s')", str);
    }

    /* renamed from: F0 */
    public void m30453F0(String str) {
        m30638z0(String.format("cxeditor.focusAfterImg('%s')", str));
    }

    /* renamed from: F2 */
    public void m30455F2(String str, String str2) {
        m30634y0("cxeditor.changeAnnexImg(%s,'%s')", str, str2);
    }

    /* renamed from: G0 */
    public void m30457G0(String str) {
        m30433A0("cxeditor.focusEditablePos('%s')", str);
    }

    /* renamed from: I3 */
    public void m30468I3(String str, String str2) {
        m30634y0("cxeditor.updateImageObjectId('%s','%s')", str, str2);
    }

    /* renamed from: L3 */
    public void m30480L3(String str, String str2) {
        m30433A0("cxeditor.liveStatus('%s',%s)", str, str2);
    }

    /* renamed from: M0 */
    public void m30481M0(String str, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.getAllmarkTimeString('%s')", str), abstractC37734d);
    }

    /* renamed from: N0 */
    public void m30485N0(String str, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.getOneAnnex('%s')", str), abstractC37734d);
    }

    /* renamed from: P0 */
    public final Bitmap m30493P0(Uri uri) {
        if (uri == null) {
            return null;
        }
        try {
            return NBSBitmapFactoryInstrumentation.decodeStream(this.f26060a.getContentResolver().openInputStream(uri));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            C6335d.m22919d().mo22908e("Exception", e11.getMessage(), e11);
            return null;
        }
    }

    /* renamed from: T */
    public void m30510T(String str, String str2) {
        m30638z0(String.format("cxeditor.addPartCommentEnd('%s','%s')", str, str2));
    }

    /* renamed from: U */
    public void m30514U(String str, String str2, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.addPartCommentStart('%s', '%s')", str, str2), abstractC37734d);
    }

    /* renamed from: U0 */
    public void m30515U0(AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.getLabelEditData()", new Object[0]), abstractC37734d);
    }

    /* renamed from: W0 */
    public void m30523W0(String str, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.getPartCommentContentByIds('%s')", str), abstractC37734d);
    }

    /* renamed from: Z */
    public void m30534Z(String str) {
        m30433A0("cxeditor.cancelMarktimeCur('%s')", str);
    }

    /* renamed from: a0 */
    public void m30538a0(String str) {
        m30638z0(String.format("cxeditor.canclePartComment('%s')", str));
    }

    /* renamed from: b2 */
    public void m30544b2(String str, final String str2) {
        for (int i11 = 0; i11 < this.f26062c.size(); i11++) {
            final AbstractC37734d abstractC37734d = this.f26062c.get(i11);
            if (TextUtils.equals(str, abstractC37734d.m155210a())) {
                this.f26063d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.n1
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC37734d.mo29676c(str2);
                    }
                }, 10L);
                this.f26062c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: c0 */
    public void m30546c0(String str) {
        m30433A0("cxeditor.changeCourseActivityNumberArr(%s)", str);
    }

    /* renamed from: c2 */
    public void m30548c2(String str, final String... strArr) {
        for (int i11 = 0; i11 < this.f26062c.size(); i11++) {
            final AbstractC37734d abstractC37734d = this.f26062c.get(i11);
            if (TextUtils.equals(str, abstractC37734d.m155210a())) {
                this.f26063d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.f1
                    @Override // java.lang.Runnable
                    public final void run() {
                        abstractC37734d.mo29678d(strArr);
                    }
                }, 10L);
                this.f26062c.remove(i11);
                return;
            }
        }
    }

    /* renamed from: e0 */
    public void m30554e0(String str, String str2) {
        m30433A0("cxeditor.changevoiceTit('%s','%s')", str, str2);
    }

    /* renamed from: h2 */
    public void m30568h2(String str, String str2) {
        m30433A0("cxeditor.openConnect('%s', '%s')", str, str2);
    }

    /* renamed from: k3 */
    public void m30581k3(String str, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.setLabelEdit(%s)", str), abstractC37734d);
    }

    /* renamed from: l3 */
    public void m30585l3(String str) {
        m30433A0("cxeditor.setNoticeButton(%s)", str);
    }

    /* renamed from: n2 */
    public void m30592n2(String str, String str2) {
        m30433A0("cxeditor.openVideoUrl('%s','%s')", str, str2);
    }

    /* renamed from: q0 */
    public void m30602q0(String str, String str2) {
        m30634y0("cxeditor.createNoteHandle(%s,%s)", str, str2);
    }

    /* renamed from: r0 */
    public void m30606r0(String str, AbstractC37734d abstractC37734d) {
        m30437B0(String.format("cxeditor.dataURLtoBlob('%s')", str), abstractC37734d);
    }

    /* renamed from: r2 */
    public final void m30608r2(Activity activity, Attachment attachment, String str) {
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
            C40307a.m163716j().mo63298j(this.f26060a, attachment2);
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
        InterfaceC8028x1 interfaceC8028x1 = this.f26067h;
        if (interfaceC8028x1 != null) {
            interfaceC8028x1.mo29560a6();
        }
    }

    /* renamed from: s3 */
    public void m30613s3(String str) {
        m30433A0("cxeditor.setTitle('%s')", str);
    }

    /* renamed from: t0 */
    public void m30614t0(String str) {
        m30433A0("cxeditor.deleteAttachment('%s')", str);
    }

    /* renamed from: t1 */
    public void m30615t1(String str) {
        m30433A0("cxeditor.insertHTML('%s')", str);
    }

    /* renamed from: v2 */
    public void m30624v2(String str, String str2) {
        m30433A0("cxeditor.receiveBase64('%s', '%s')", str, str2);
    }

    /* renamed from: x1 */
    public void m30631x1(String str) {
        m30433A0("setNoteHtml(%s)", str);
    }

    /* renamed from: z1 */
    public void m30639z1(String str, String str2, String str3, String str4) {
        m30634y0("cxeditor.insertRecentImage('%s', '%s', '%s', '%s')", str, str2, str3, str4);
    }

    /* renamed from: A3 */
    public void m30436A3(String str, int i11, String str2, int i12, String str3) {
        if (this.f26067h != null) {
            this.f26063d.post(new l(str, i11, str2, i12, str3));
        }
    }

    /* renamed from: B0 */
    public void m30437B0(String str, AbstractC37734d abstractC37734d) {
        if (abstractC37734d == null) {
            m30638z0(str);
            return;
        }
        this.f26062c.add(abstractC37734d);
        if (this.f26062c.size() > 10) {
            this.f26062c.remove(0);
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "executeJsForResult:" + str);
        WebView webView = this.f26061b;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("javascript:javaJs");
        sb2.append(abstractC37734d.mo29677b() ? ".onResults('" : ".onResult('");
        sb2.append(abstractC37734d.m155210a());
        sb2.append("',");
        sb2.append(str);
        sb2.append(")");
        webView.evaluateJavascript(sb2.toString(), null);
    }

    /* renamed from: B3 */
    public void m30440B3() {
        m30638z0("cxeditor.undo()");
    }

    /* renamed from: C0 */
    public void m30441C0(String str) {
        this.f26063d.post(new b(str));
    }

    /* renamed from: C1 */
    public boolean m30442C1() {
        return this.f26068i;
    }

    /* renamed from: C3 */
    public void m30444C3() {
        m30638z0("cxeditor.undoManagerSave()");
    }

    /* renamed from: D1 */
    public void m30446D1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.contrastContent()", abstractC37734d);
    }

    /* renamed from: D2 */
    public void m30447D2(String str, String str2, String str3, int i11, int i12, boolean z11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", str);
            jSONObject.put("objectId", str2);
            if (!z11) {
                jSONObject.put("imgUrl", str3);
            } else if (TextUtils.isEmpty(str3) || !str3.startsWith("http")) {
                jSONObject.put("localPath", str3);
            } else {
                jSONObject.put("imgUrl", str3);
            }
            jSONObject.put("width", i11);
            jSONObject.put("height", i12);
            m30634y0("cxeditor.replaceImg(%s)", jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: E0 */
    public void m30449E0() {
        m30638z0("cxeditor.focus(true)");
    }

    /* renamed from: E1 */
    public void m30450E1(final boolean z11) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.s0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26044a.f26067h.mo29549X(z11);
                }
            });
        }
    }

    /* renamed from: E3 */
    public void m30452E3(Attachment attachment) {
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

    /* renamed from: F1 */
    public void m30454F1(final boolean z11) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.c1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25927a.f26067h.mo29523R5(z11);
                }
            });
        }
    }

    /* renamed from: G1 */
    public boolean m30458G1() {
        int i11 = this.f26069j;
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    /* renamed from: I0 */
    public void m30465I0() {
        this.f26063d.post(new d0());
    }

    /* renamed from: I2 */
    public void m30467I2() {
        m30630x0("cxeditor.restoreRange()");
    }

    /* renamed from: J0 */
    public LiveData<String> m30469J0() {
        return m30630x0("cxeditor.getAllData()");
    }

    /* renamed from: J3 */
    public void m30472J3(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", str2);
            jSONObject.put("imgUrl", str);
            m30448D3(jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: K0 */
    public LiveData<String> m30473K0() {
        return m30630x0("cxeditor.getAllImage()");
    }

    /* renamed from: K3 */
    public void m30476K3(NoteImage noteImage, long j11, long j12, int i11) {
        if (noteImage != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                String localPath = noteImage.getLocalPath();
                C6335d.m22919d().m23008u().mo22909i("updateImgProgress", "--localPath==" + noteImage.getLocalPath() + "---objectId==" + noteImage.code);
                jSONObject.put("localPath", localPath);
                jSONObject.put("objectId", noteImage.code);
                jSONObject.put("width", noteImage.getWidth());
                jSONObject.put("height", noteImage.getHeight());
                m30634y0("cxeditor.updateImgProgress(%s, %d, %d, %d)", jSONObject.toString(), Long.valueOf(j11), Long.valueOf(j12), Integer.valueOf(i11));
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: L0 */
    public LiveData<String> m30477L0() {
        return m30630x0("cxeditor.getAllImageId()");
    }

    /* renamed from: M2 */
    public void m30483M2(String str) {
        this.f26063d.post(new f0(str));
    }

    /* renamed from: N1 */
    public void m30486N1() {
        m30638z0("cxeditor.offline()");
    }

    /* renamed from: N2 */
    public void m30487N2(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.saveNoteHandle()", abstractC37734d);
    }

    /* renamed from: N3 */
    public void m30488N3(String str) {
        this.f26063d.post(new i0(str));
    }

    /* renamed from: O0 */
    public void m30489O0(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getAllAnnex()", abstractC37734d);
    }

    /* renamed from: O1 */
    public void m30490O1(Activity activity, String str) {
        this.f26063d.post(new k0(str));
    }

    /* renamed from: O2 */
    public void m30491O2() {
        m30630x0("cxeditor.saveRange()");
    }

    /* renamed from: P1 */
    public void m30494P1(final String str, final String str2) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.h1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25962a.f26067h.mo29566c6(str, str2);
                }
            });
        }
    }

    /* renamed from: P2 */
    public void m30495P2(final int i11) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.g1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25956a.f26067h.mo29612n2(i11);
                }
            });
        }
    }

    /* renamed from: Q0 */
    public void m30497Q0(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getContent()", abstractC37734d);
    }

    /* renamed from: Q1 */
    public void m30498Q1(Attachment attachment, long j11) {
        if (this.f26067h != null) {
            this.f26063d.postDelayed(new a(attachment, j11), 100L);
        }
    }

    /* renamed from: R0 */
    public void m30502R0(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getEditContent()", abstractC37734d);
    }

    /* renamed from: R2 */
    public void m30504R2() {
        m30638z0("cxeditor.getAllrange()");
    }

    /* renamed from: R3 */
    public void m30505R3() {
        this.f26063d.post(new y());
    }

    /* renamed from: S */
    public void m30506S() {
        if (this.f26067h != null) {
            this.f26063d.post(new q());
        }
    }

    /* renamed from: S0 */
    public LiveData<String> m30507S0() {
        return m30630x0("$(document).height()");
    }

    /* renamed from: S2 */
    public void m30509S2(String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new j(str));
        }
    }

    /* renamed from: T0 */
    public void m30511T0(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getImageObjectIdAddUrl()", abstractC37734d);
    }

    /* renamed from: T2 */
    public void m30513T2(final String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.j1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25977a.f26067h.mo29603l4(str);
                }
            });
        }
    }

    /* renamed from: U1 */
    public void m30516U1(final ArrayList<OpenImage> arrayList, final int i11) {
        if (arrayList == null || arrayList.size() <= 0 || this.f26067h == null) {
            return;
        }
        this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.u0
            @Override // java.lang.Runnable
            public final void run() {
                C8019u1 c8019u1 = this.f26056a;
                ArrayList arrayList2 = arrayList;
                c8019u1.f26067h.mo29484H3(arrayList2, i11 % arrayList2.size());
            }
        });
    }

    /* renamed from: U2 */
    public void m30517U2(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.sendPanelStatus()", abstractC37734d);
    }

    /* renamed from: V */
    public void m30518V() {
        this.f26063d.post(new w());
    }

    /* renamed from: V1 */
    public void m30520V1(String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new f(str));
        }
    }

    /* renamed from: V2 */
    public void m30521V2() {
        m30638z0("cxeditor.setBold()");
    }

    /* renamed from: W */
    public void m30522W() {
        m30630x0("cxeditor.becomefocus()");
    }

    /* renamed from: W1 */
    public void m30524W1(final int i11, int[] iArr, final String str, final String str2) {
        this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.d1
            @Override // java.lang.Runnable
            public final void run() {
                C8019u1.m30411e(this.f25933a, i11, str, str2);
            }
        });
    }

    /* renamed from: W2 */
    public void m30525W2(String str) {
        this.f26064e = str;
    }

    /* renamed from: X */
    public void m30526X(String str) {
        this.f26063d.post(new e0(str));
    }

    /* renamed from: Y0 */
    public void m30531Y0(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getRangeText()", abstractC37734d);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x020d A[PHI: r3
  0x020d: PHI (r3v1 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v0 boolean), (r3v4 boolean) binds: [B:3:0x000f, B:5:0x0015, B:79:0x01ab, B:95:0x01f2] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: Y1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m30532Y1() {
        String string;
        final Attachment attachmentM156009a;
        ClipData clipDataM133246d = C32778a.m133243c(this.f26060a).m133246d();
        if (clipDataM133246d == null || clipDataM133246d.getItemCount() <= 0) {
            string = null;
        } else {
            ClipData.Item itemAt = clipDataM133246d.getItemAt(0);
            C40809b c40809bM165757d = C40809b.m165757d();
            if (c40809bM165757d.m165763g()) {
                return m30536Z1();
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
                        Bitmap bitmapM30493P0 = m30493P0(itemAt.getUri());
                        if (bitmapM30493P0 != null) {
                            String strM91542g = C22802x.m91542g(bitmapM30493P0, "");
                            if (!TextUtils.isEmpty(strM91542g)) {
                                final AlbumItem albumItem = new AlbumItem();
                                albumItem.setMediaPath(strM91542g);
                                albumItem.setMediaType(AlbumItem.MEDIATYPE.TYPE_PICTURE.ordinal());
                                albumItem.setUploadOriginal(true);
                                if (this.f26067h != null) {
                                    this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.y0
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f26101a.f26067h.mo29473F2(albumItem);
                                        }
                                    });
                                }
                                return "";
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            } else if (clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "attachment") && TextUtils.equals(c40808aM165761e.m165754e(), "attachment")) {
                String strM165767b = ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
                if (!TextUtils.isEmpty(strM165767b) && (attachmentM156009a = C37914j.m156009a(strM165767b)) != null) {
                    this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.v0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8019u1.m30421o(this.f26083a, attachmentM156009a);
                        }
                    });
                    return "";
                }
            } else if (clipDataM133246d.getDescription() != null && TextUtils.equals(clipDataM133246d.getDescription().getLabel(), "html") && TextUtils.equals(c40808aM165761e.m165754e(), "html")) {
                final String strM165767b2 = ((C40810c) c40808aM165761e.m165752c(0)).m165767b();
                if (!TextUtils.isEmpty(strM165767b2)) {
                    this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.w0
                        @Override // java.lang.Runnable
                        public final void run() {
                            C8019u1.m30410d(this.f26089a, strM165767b2);
                        }
                    });
                    return "";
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
                    if (this.f26067h != null) {
                        this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.x0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f26097a.f26067h.mo29473F2(albumItem2);
                            }
                        });
                    }
                    return "";
                }
            }
            if (itemAt != null) {
                WebView webView = this.f26061b;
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
                String strM29095i = C7684a.m29093o(this.f26060a).m29095i(null, string, new p0());
                if (!TextUtils.isEmpty(strM29095i)) {
                    string = strM29095i;
                }
            }
            if (this.f26067h != null) {
                this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f26107a.f26067h.mo29467D3();
                    }
                });
            }
        }
        return !TextUtils.isEmpty(string) ? string : "";
    }

    /* renamed from: Y2 */
    public void m30533Y2() {
        m30638z0("cxeditor.setContentEmpty()");
    }

    /* renamed from: Z0 */
    public int m30535Z0() {
        InterfaceC8028x1 interfaceC8028x1 = this.f26067h;
        if (interfaceC8028x1 != null) {
            return interfaceC8028x1.mo29659y8();
        }
        return 0;
    }

    /* renamed from: Z2 */
    public void m30537Z2(boolean z11) {
        this.f26072m = z11;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7956k
    /* renamed from: a */
    public void mo30159a(PastedImage pastedImage) {
        if (pastedImage != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(pastedImage);
            try {
                String strM107913D = C41243d.m166798a().m107913D(arrayList);
                C6335d.m22919d().mo22909i("PastedImage", strM107913D);
                m30635y1(pastedImage);
                m30451E2(strM107913D);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a1 */
    public LiveData<String> m30539a1() {
        return m30630x0("cxeditor.isEmptyRange()");
    }

    /* renamed from: a2 */
    public void m30540a2(String[] strArr, int i11) {
        ArrayList arrayList = new ArrayList();
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        Collections.addAll(arrayList, strArr);
        if (this.f26067h != null) {
            this.f26063d.post(new e(arrayList, i11));
        }
    }

    /* renamed from: a3 */
    public void m30541a3(String str) {
        this.f26065f = str;
    }

    @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7956k
    /* renamed from: b */
    public void mo30160b(PastedImage pastedImage) {
        if (pastedImage != null) {
            ArrayList arrayList = new ArrayList();
            pastedImage.setUrl("");
            arrayList.add(pastedImage);
            try {
                m30451E2(C41243d.m166798a().m107913D(arrayList));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b1 */
    public void m30543b1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.isEmptyRange()", abstractC37734d);
    }

    /* renamed from: b3 */
    public void m30545b3(String str) {
        this.f26071l = str;
    }

    /* renamed from: c1 */
    public final String m30547c1(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("templateType", str);
            return jSONObject.toString();
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: d0 */
    public void m30550d0(boolean z11) {
        this.f26063d.post(new z(z11));
    }

    /* renamed from: d1 */
    public void m30551d1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getText()", abstractC37734d);
    }

    /* renamed from: d2 */
    public void m30552d2(int i11, int i12) {
        if (this.f26067h != null) {
            this.f26063d.postDelayed(new h(i11, i12), 100L);
        }
    }

    /* renamed from: d3 */
    public void m30553d3(boolean z11) {
        this.f26066g = z11;
    }

    /* renamed from: e1 */
    public void m30555e1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getTextSome()", abstractC37734d);
    }

    /* renamed from: e2 */
    public void m30556e2(int i11, String str, String str2) {
        InterfaceC8028x1 interfaceC8028x1 = this.f26067h;
        if (interfaceC8028x1 != null) {
            interfaceC8028x1.mo29510O(i11, str, str2);
        }
    }

    /* renamed from: e3 */
    public void m30557e3(InterfaceC8028x1 interfaceC8028x1) {
        this.f26067h = interfaceC8028x1;
    }

    /* renamed from: f0 */
    public void m30558f0(ArrayList<PastedImage> arrayList) {
        this.f26063d.post(new a0(arrayList));
    }

    /* renamed from: f1 */
    public void m30559f1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.getTitle()", abstractC37734d);
    }

    /* renamed from: f2 */
    public void m30560f2(int i11) {
        if (this.f26067h != null) {
            this.f26063d.postDelayed(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.s1
                @Override // java.lang.Runnable
                public final void run() {
                    C8019u1 c8019u1 = this.f26046a;
                    c8019u1.f26067h.mo29543V3((int) (c8019u1.f26061b.getContentHeight() * c8019u1.f26061b.getScale()));
                }
            }, 100L);
        }
    }

    /* renamed from: g1 */
    public void m30563g1(AbstractC37734d abstractC37734d) {
        m30437B0("cxeditor.hasEditorContent()", abstractC37734d);
    }

    /* renamed from: g2 */
    public void m30564g2() {
        m30638z0("cxeditor.online()");
    }

    /* renamed from: h0 */
    public void m30566h0(String str, ArrayList<String> arrayList) {
        this.f26063d.post(new x(str, arrayList));
    }

    /* renamed from: h1 */
    public LiveData<String> m30567h1() {
        return m30630x0("cxeditor.hasRange()");
    }

    /* renamed from: i1 */
    public void m30571i1() {
        m30630x0("cxeditor.htmlGetWord()");
    }

    /* renamed from: j0 */
    public void m30574j0() {
        m30630x0("cxeditor.closeConnection()");
    }

    /* renamed from: j1 */
    public void m30575j1() {
        this.f26063d.post(new o0());
    }

    /* renamed from: j2 */
    public void m30576j2(String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new k(str));
        }
    }

    /* renamed from: j3 */
    public void m30577j3() {
        m30638z0("cxeditor.setItalic()");
    }

    /* renamed from: k0 */
    public void m30578k0(String str) {
        this.f26063d.postDelayed(new g0(str), 100L);
    }

    /* renamed from: k1 */
    public void m30579k1() {
        this.f26063d.post(new n0());
    }

    /* renamed from: k2 */
    public void m30580k2(String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new o(str));
        }
    }

    /* renamed from: l1 */
    public void m30583l1(String str, String str2, int i11) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", str);
            if (TextUtils.isEmpty(str2)) {
                jSONObject.put("resultData", str2);
            } else {
                jSONObject.put("resultData", new JSONObject(str2));
            }
            jSONObject.put("type", i11);
            m30634y0("cxeditor.initDraftEditor(%s)", jSONObject.toString());
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22909i("console", "-----initDraftEditor----json=" + e11.getMessage());
            e11.printStackTrace();
        }
    }

    /* renamed from: l2 */
    public void m30584l2(final String str, final String str2, final String str3) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.t1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26049a.f26067h.mo29658y2(str, str2, str3);
                }
            });
        }
    }

    /* renamed from: m2 */
    public void m30588m2(Attachment attachment, String str) {
        if (attachment == null) {
            return;
        }
        m30433A0("cxeditor.openVideoUrl(%s,'%s')", new C26861d().m107980f().m107979e().m107913D(attachment), str);
    }

    /* renamed from: m3 */
    public void m30589m3(String str, ValueCallback<String> valueCallback) {
        if (this.f26061b != null) {
            this.f26061b.evaluateJavascript(String.format("cxeditor.setNoticeInfor(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b())), valueCallback);
        }
    }

    /* renamed from: o0 */
    public void m30594o0(final String str, final String str2) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.m1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26013a.f26067h.mo29664z2(str, str2);
                }
            });
        }
    }

    /* renamed from: o2 */
    public void m30596o2(String str) {
        this.f26063d.postDelayed(new v(str), 100L);
    }

    /* renamed from: p0 */
    public void m30598p0() {
        m30630x0("cxeditor.createCoopWsConnect()");
    }

    /* renamed from: p1 */
    public void m30599p1(Attachment attachment, boolean z11) {
        String strM107913D;
        if (attachment == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        attachment.getCid();
        arrayList.add(attachment);
        try {
            strM107913D = new C26861d().m107980f().m107979e().m107913D(arrayList);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM107913D = null;
        }
        if (TextUtils.isEmpty(strM107913D)) {
            return;
        }
        m30603q1(strM107913D);
    }

    /* renamed from: p2 */
    public void m30600p2(final String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.e1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25940a.f26067h.mo29666z5(str);
                }
            });
        }
    }

    /* renamed from: p3 */
    public void m30601p3() {
        m30638z0("cxeditor.setStrikeThrough()");
    }

    /* renamed from: q3 */
    public void m30605q3() {
        m30630x0("cxeditor.setTeachContent()");
    }

    /* renamed from: r1 */
    public void m30607r1(List<Attachment> list) {
        String strM107913D;
        try {
            strM107913D = new C26861d().m107980f().m107979e().m107913D(list);
        } catch (Exception e11) {
            e11.printStackTrace();
            strM107913D = null;
        }
        if (TextUtils.isEmpty(strM107913D)) {
            return;
        }
        m30603q1(strM107913D);
    }

    /* renamed from: s0 */
    public void m30610s0(String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new p(str));
        }
    }

    /* renamed from: s1 */
    public void m30611s1() {
        m30638z0("cxeditor.insertBlank()");
    }

    /* renamed from: s2 */
    public void m30612s2(NoteImage noteImage) {
        this.f26063d.post(new h0(noteImage));
    }

    /* renamed from: t3 */
    public void m30617t3() {
        m30638z0("cxeditor.setUnderline()");
    }

    /* renamed from: u0 */
    public void m30618u0() {
        this.f26063d.post(new c0());
    }

    /* renamed from: u1 */
    public void m30619u1(String str, String str2, int i11, int i12, boolean z11, int i13, boolean z12) {
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("objectId", str2);
            if (!z11) {
                jSONObject.put("imgUrl", str);
            } else if (TextUtils.isEmpty(str) || !str.startsWith("http")) {
                jSONObject.put("localPath", str);
            } else {
                jSONObject.put("imgUrl", str);
            }
            jSONObject.put("width", i11);
            jSONObject.put("height", i12);
            jSONArray.put(jSONObject);
            m30501R(jSONArray.toString(), i13, z12);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u2 */
    public void m30620u2() {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.t0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26048a.f26067h.mo29634s4();
                }
            });
        }
    }

    /* renamed from: u3 */
    public void m30621u3() {
        WebView webView = this.f26061b;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            String str = settings.getUserAgentString() + WebClient.f100158l;
            WebClient.f100159m = str;
            C6335d.m22917b().m22960c("webview_htmlHelp_study_ua_" + WebClient.f100158l);
            C6335d.m22917b().m22960c("webview_htmlHelp_ua_" + str);
            settings.setUserAgentString(m30626w0(str));
            settings.setSavePassword(false);
        }
    }

    /* renamed from: v0 */
    public void m30622v0() {
        m30630x0("cxeditor.enabledEditingItems()");
    }

    /* renamed from: v3 */
    public void m30625v3(int i11) {
        this.f26069j = i11;
    }

    /* renamed from: w0 */
    public final String m30626w0(String str) {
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

    /* renamed from: w2 */
    public void m30628w2() {
        m30638z0("cxeditor.redo()");
    }

    /* renamed from: w3 */
    public void m30629w3(final String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.a1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25912a.f26067h.mo29563b5(str);
                }
            });
        }
    }

    /* renamed from: x2 */
    public void m30632x2() {
        if (this.f26067h != null) {
            this.f26063d.post(new i());
        }
    }

    /* renamed from: x3 */
    public void m30633x3(String str, int i11, int i12) {
        if (this.f26067h != null) {
            this.f26063d.post(new n(str, i11, i12));
        }
    }

    /* renamed from: y0 */
    public LiveData<String> m30634y0(String str, Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            str = String.format(str, objArr);
        }
        return m30630x0(str);
    }

    /* renamed from: y1 */
    public void m30635y1(PastedImage pastedImage) {
        if (pastedImage == null || TextUtils.isEmpty(pastedImage.getId()) || TextUtils.isEmpty(pastedImage.getUrl())) {
            return;
        }
        C40496a.m164886b().mo31222a(new b0(pastedImage)).execute();
    }

    /* renamed from: y2 */
    public void m30636y2() {
        m30638z0("cxeditor.removeFormat()");
    }

    /* renamed from: z2 */
    public void m30640z2(final String str) {
        if (this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.k1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26000a.f26067h.mo29594j3(str);
                }
            });
        }
    }

    /* renamed from: z3 */
    public void m30641z3(String str, int i11, String str2, int i12) {
        if (this.f26067h != null) {
            this.f26063d.post(new m(str, i11, str2, i12));
        }
    }

    public C8019u1(WebView webView, Handler handler) {
        this.f26063d = new Handler(Looper.getMainLooper());
        Context context = webView.getContext();
        this.f26060a = context;
        if (context instanceof MutableContextWrapper) {
            this.f26060a = ((MutableContextWrapper) context).getBaseContext();
        }
        this.f26061b = webView;
        if (handler != null) {
            this.f26063d = handler;
        }
        this.f26071l = AccountManager.m97946E().m97969F().getPuid();
        PastedImageUploadHelper pastedImageUploadHelper = new PastedImageUploadHelper(this.f26060a);
        this.f26070k = pastedImageUploadHelper;
        pastedImageUploadHelper.m30145i(this);
        if (Build.VERSION.SDK_INT >= 23 && (webView instanceof EditorWebView)) {
            C39510i c39510i = new C39510i();
            c39510i.m160343j(webView);
            c39510i.m160342i(this);
            ((EditorWebView) webView).setDragTouchHelperLisenter(c39510i);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m30410d(C8019u1 c8019u1, String str) {
        c8019u1.m30615t1(str);
        InterfaceC8028x1 interfaceC8028x1 = c8019u1.f26067h;
        if (interfaceC8028x1 != null) {
            interfaceC8028x1.mo29467D3();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m30411e(C8019u1 c8019u1, int i11, String str, String str2) {
        Attachment attachmentM156009a;
        int size;
        Attachment attachmentM156009a2;
        c8019u1.getClass();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (attachmentM156009a = C37914j.m156009a(str)) != null) {
            Attachment attachmentMo63307s = C40307a.m163716j().mo63307s(attachmentM156009a);
            if (attachmentMo63307s != null) {
                attachmentM156009a = attachmentMo63307s;
            }
            if (attachmentM156009a.getAttachmentType() == 26 && TextUtils.equals(attachmentM156009a.getCid(), C23913a.m97488e0())) {
                C6518a.m23606k(c8019u1.f26060a, "不能播放正在录制的音频").m23623s();
                return;
            }
            if (c8019u1.m30562g0(attachmentM156009a) == 1 && i11 == -1) {
                C40307a.m163728v().mo63175i(attachmentM156009a);
                c8019u1.m30578k0(attachmentM156009a.getCid());
                return;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            ArrayList arrayList = new ArrayList();
            if (!TextUtils.isEmpty(str2)) {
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
            } else {
                size = 0;
            }
            if (arrayList.isEmpty()) {
                int[][] iArr = {new int[]{size, i11 * 1000}};
                if (attachmentM156009a.getAttachmentType() == 26 || C40307a.m163716j().mo63307s(attachmentM156009a) != null) {
                    c8019u1.f26068i = true;
                    C40307a.m163716j().mo63297i(c8019u1.f26060a, arrayList, size, iArr);
                }
            }
        }
    }

    /* renamed from: m */
    public static /* synthetic */ void m30419m(C8019u1 c8019u1, Attachment attachment) {
        c8019u1.getClass();
        C6335d.m22919d().mo22935D("insertAttachment..");
        attachment.setCid(UUID.randomUUID().toString());
        c8019u1.m30599p1(attachment, false);
    }

    /* renamed from: o */
    public static /* synthetic */ void m30421o(C8019u1 c8019u1, Attachment attachment) {
        c8019u1.getClass();
        attachment.setCid(UUID.randomUUID().toString());
        c8019u1.m30599p1(attachment, false);
    }

    /* renamed from: A0 */
    public void m30433A0(String str, Object... objArr) {
        m30638z0(String.format(str, objArr));
    }

    /* renamed from: A1 */
    public void m30434A1(String str) {
        if (!TextUtils.isEmpty(str)) {
            String strM30547c1 = m30547c1(str);
            if (!TextUtils.isEmpty(strM30547c1)) {
                m30634y0("cxeditor.insertTemplate(%s)", strM30547c1);
            }
        }
    }

    /* renamed from: A2 */
    public void m30435A2(int i11) {
        m30433A0("cxeditor.removeImage(%d)", Integer.valueOf(i11));
    }

    /* renamed from: B1 */
    public void m30438B1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m30634y0("cxeditor.insertTemplateByType('%s')", str);
    }

    /* renamed from: D0 */
    public void m30445D0(String str, int i11) {
        m30433A0("cxeditor.exitFullscreen('%s',%d)", str, Integer.valueOf(i11));
    }

    /* renamed from: F3 */
    public void m30456F3(String str, int i11) {
        m30638z0(String.format("cxeditor.updateFailImage('%s', %d)", str, Integer.valueOf(i11)));
    }

    /* renamed from: G2 */
    public void m30459G2(String str) {
        m30433A0("cxeditor.replyNotice(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b()));
    }

    /* renamed from: G3 */
    public void m30460G3(int i11) {
        C6335d.m22919d().mo22909i("HtmlEditor", "EditorNotice: windowHeight:" + i11);
        if (this.f26067h != null) {
            this.f26063d.post(new d(i11));
        }
    }

    /* renamed from: H0 */
    public void m30461H0(String str) {
        if (TextUtils.isEmpty(str)) {
            m30630x0("cxeditor.focusEditor()");
        } else {
            m30630x0(String.format("cxeditor.focusEditor('%s')", str));
        }
    }

    /* renamed from: H1 */
    public void m30462H1(int i11, int i12) {
        m30433A0("cxeditor.lazyImg('%d','%d')", Integer.valueOf(i11), Integer.valueOf(i12));
    }

    /* renamed from: H2 */
    public void m30463H2(WebView webView) {
        Context context = webView.getContext();
        this.f26060a = context;
        if (context instanceof MutableContextWrapper) {
            this.f26060a = ((MutableContextWrapper) context).getBaseContext();
        }
        this.f26061b = webView;
        this.f26071l = AccountManager.m97946E().m97969F().getPuid();
        PastedImageUploadHelper pastedImageUploadHelper = new PastedImageUploadHelper(this.f26060a);
        this.f26070k = pastedImageUploadHelper;
        pastedImageUploadHelper.m30145i(this);
        if (Build.VERSION.SDK_INT >= 23 && (webView instanceof EditorWebView)) {
            C39510i c39510i = new C39510i();
            c39510i.m160343j(webView);
            c39510i.m160342i(this);
            ((EditorWebView) webView).setDragTouchHelperLisenter(c39510i);
        }
        m30621u3();
    }

    /* renamed from: H3 */
    public void m30464H3(String str, String str2, int i11, int i12, int i13) {
        m30634y0("cxeditor.updateImage('%s',%d,'%s',%d,%d)", str, Integer.valueOf(i11), str2, Integer.valueOf(i12), Integer.valueOf(i13));
    }

    /* renamed from: I1 */
    public void m30466I1(String str, long j11) {
        m30433A0("cxeditor.addRecordMark('%s', '%d')", str, Long.valueOf(j11));
    }

    /* renamed from: J1 */
    public void m30470J1(String str, int i11, String str2, int i12, int i13) {
        m30433A0("cxeditor.markCourse('%s', %d, '%s', %d, %d)", str, Integer.valueOf(i11), str2, Integer.valueOf(i12), Integer.valueOf(i13));
    }

    /* renamed from: J2 */
    public void m30471J2(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "reuploadFile:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26038a.f26067h.mo29665z4(attachmentM156009a);
                }
            });
        }
    }

    /* renamed from: K1 */
    public void m30474K1(String str, int i11) {
        m30433A0("cxeditor.markDoubt('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: K2 */
    public void m30475K2(String str, final String str2) {
        C6335d.m22919d().mo22909i("HtmlEditor", "revoiceTit:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.i1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25970a.f26067h.mo29502M2(attachmentM156009a, str2);
                }
            });
        }
    }

    /* renamed from: L1 */
    public void m30478L1(String str, int i11) {
        m30433A0("cxeditor.markFocus('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: L2 */
    public void m30479L2(String str, final String str2) {
        C6335d.m22919d().mo22909i("HtmlEditor", "revoiceTit:" + str);
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.q0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f26032a.f26067h.mo29502M2(attachmentM156009a, str2);
                }
            });
        }
    }

    /* renamed from: M3 */
    public void m30484M3(String str, int i11, long j11, int i12) {
        m30433A0("cxeditor.openProgress(%s,%d,%d,%d)", str, Integer.valueOf(i11), Long.valueOf(j11), Integer.valueOf(i12));
    }

    /* renamed from: O3 */
    public void m30492O3(String str, int i11, int[] iArr) {
        Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && i11 >= 0) {
            this.f26063d.post(new g(attachmentM156009a, i11, iArr));
        }
    }

    /* renamed from: P3 */
    public void m30496P3(String str, long j11, int i11) {
        m30433A0("cxeditor.videoMark('%s', '%d', '%d')", str, Long.valueOf(j11), Integer.valueOf(i11));
    }

    /* renamed from: Q2 */
    public void m30499Q2() {
        C6335d.m22919d().mo22909i("console", "-------scrollToCursorPos()------");
    }

    /* renamed from: Q3 */
    public void m30500Q3(String str, String str2) {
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

    /* renamed from: R */
    public void m30501R(String str, int i11, boolean z11) {
        m30634y0("cxeditor.addAppPlaceHolder(%s, %d, %d)", str, Integer.valueOf(i11), Integer.valueOf(z11 ? 1 : 0));
    }

    /* renamed from: R1 */
    public void m30503R1(Attachment attachment) {
        C40307a.m163716j().mo63298j(this.f26060a, attachment);
        this.f26063d.post(new m0(attachment));
    }

    /* renamed from: S1 */
    public void m30508S1(String str) {
        Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null) {
            if (C26117w.m106852d(this.f26071l, AccountManager.m97946E().m97969F().getPuid())) {
                m30452E3(attachmentM156009a);
            }
            if (attachmentM156009a.getAttachmentType() == 29) {
                this.f26063d.post(new l0(attachmentM156009a));
            }
        }
    }

    /* renamed from: T1 */
    public void m30512T1(String str) {
        EditingItemStatus editingItemStatusCreateFromJsValue;
        C6335d.m22919d().mo22909i("HtmlEditor", "onEditingItemStatusChanged:" + str);
        if (this.f26061b != null && this.f26060a != null && (editingItemStatusCreateFromJsValue = EditingItemStatus.createFromJsValue(str)) != null) {
            C7695l.m29279c(this.f26060a).m29287i(editingItemStatusCreateFromJsValue);
            EventBus.getDefault().post(new C38134a(this.f26060a, editingItemStatusCreateFromJsValue));
        }
    }

    /* renamed from: V0 */
    public void m30519V0(String str, String str2, ValueCallback<String> valueCallback) {
        C6335d.m22919d().mo22909i("console", "getNoteDetailHandle:" + str + "-----noteInfor ===" + str2);
        WebView webView = this.f26061b;
        if (webView != null) {
            webView.evaluateJavascript(String.format("cxeditor.getNoteDetailHandle(%s, %s)", str, str2), valueCallback);
        }
    }

    /* renamed from: X0 */
    public final String m30527X0(String str) throws NoSuchAlgorithmException {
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

    /* renamed from: X1 */
    public void m30528X1(String str, int i11) {
        m30433A0("cxeditor.onMarktimeCur('%s', '%d')", str, Integer.valueOf(i11));
    }

    /* renamed from: X2 */
    public void m30529X2(String str, String str2, String str3, ValueCallback<String> valueCallback) {
        if (TextUtils.isEmpty(str2)) {
            str2 = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        C6335d.m22919d().mo22909i("HtmlEditor", "setNoteContent:" + str + "-----imgArr ===" + str2);
        WebView webView = this.f26061b;
        if (webView != null) {
            webView.evaluateJavascript(String.format("cxeditor.setContent('%s', %s, %d, %s)", str, str2, 0, str3), valueCallback);
        }
    }

    /* renamed from: Y */
    public void m30530Y() {
        C6335d.m22919d().mo22909i("console", "-------calculateEditorHeightWithCaretPosition()------");
        m30638z0("cxeditor.calculateEditorHeightWithCaretPosition()");
    }

    /* renamed from: Z1 */
    public String m30536Z1() {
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
            C32778a c32778aM133243c = C32778a.m133243c(this.f26060a);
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
                                this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.o1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f26024a.m30615t1("[群公告]");
                                    }
                                });
                            } catch (Exception e11) {
                                e11.printStackTrace();
                                C6335d.m22919d().mo22954v("insertHtml  clipDataPublic error");
                            }
                        } else {
                            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.p1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    C8019u1.m30419m(this.f26027a, attachmentM156009a);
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
                        if (this.f26067h != null) {
                            C6335d.m22919d().mo22935D("onPasteImage..");
                            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.q1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f26035a.f26067h.mo29473F2(albumItem);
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
                            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.r1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f26040a.m30615t1(strM165771b);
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

    /* renamed from: b0 */
    public void m30542b0(String str, int i11) {
        m30433A0("cxeditor.changeCourseActivityNumber(%s, %d)", str, Integer.valueOf(i11));
    }

    /* renamed from: c3 */
    public void m30549c3(int i11) {
        m30638z0(String.format("cxeditor.setDefaultFontSize(%d)", Integer.valueOf(i11)));
    }

    /* renamed from: f3 */
    public void m30561f3(int i11) {
        m30638z0(String.format("cxeditor.setFontSize(%d)", Integer.valueOf(i11)));
    }

    /* renamed from: g0 */
    public final int m30562g0(Attachment attachment) {
        return C40307a.m163728v().mo63173g(attachment);
    }

    /* renamed from: g3 */
    public void m30565g3(int i11) {
        m30638z0(String.format("cxeditor.setHeading(%d)", Integer.valueOf(i11)));
    }

    /* renamed from: i0 */
    public void m30570i0(int i11, int i12) {
        C6335d.m22919d().mo22909i("HtmlEditor", "EditorNotice: cursorPos:" + i11 + ",windowHeight:" + i12);
        if (this.f26067h != null) {
            this.f26063d.post(new c(i11, i12));
        }
    }

    /* renamed from: i3 */
    public void m30573i3(boolean z11) {
        m30638z0(String.format("cxeditor.setBackgroundColor(%d)", Integer.valueOf(z11 ? 1 : 0)));
    }

    /* renamed from: l0 */
    public void m30582l0(String str, LinkedHashMap<String, String> linkedHashMap, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            str2 = str2.concat("(%s)");
        }
        C38979a.m158959d().m158960a(str, linkedHashMap).observe((LifecycleOwner) this.f26060a, new t(str2));
    }

    /* renamed from: m0 */
    public void m30586m0(String str, LinkedHashMap<String, String> linkedHashMap, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            str2 = str2.concat("(%s)");
        }
        C38979a.m158959d().m158961b(str, linkedHashMap).observe((LifecycleOwner) this.f26060a, new u(str2));
    }

    /* renamed from: m1 */
    public void m30587m1(String str, String str2, boolean z11) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6335d.m22919d().mo22909i("console", "-------initYedtior1--------time=0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cid", str2);
            jSONObject.put("isPreview", true);
            jSONObject.put("isCreator", z11);
            m30634y0("cxeditor.initYedtior(%s, %s)", str, jSONObject.toString());
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        C6335d.m22919d().mo22909i("console", "-------initYedtior1--------time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* renamed from: n0 */
    public void m30590n0(String str, String str2, LinkedHashMap<String, String> linkedHashMap, String str3) {
        if (!TextUtils.isEmpty(str2)) {
            if (TextUtils.equals(str.toLowerCase(), C40592d.f148095f)) {
                this.f26063d.post(new r(str2, linkedHashMap, str3));
            } else if (TextUtils.equals(str.toLowerCase(), "post")) {
                this.f26063d.post(new s(str2, linkedHashMap, str3));
            }
        }
    }

    /* renamed from: n1 */
    public void m30591n1(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            m30634y0("cxeditor.insertAnnexBefore(%s,'%s')", str2, str);
        }
    }

    /* renamed from: n3 */
    public void m30593n3(int i11) {
        m30433A0("cxeditor.setPaddingTop('%d')", Integer.valueOf(i11));
    }

    /* renamed from: o1 */
    public void m30595o1(String str, String str2) {
        C6335d.m22919d().mo22909i("insertAnnex", "---insertAnnexBeforeList---timemill=" + System.currentTimeMillis());
        if (!TextUtils.isEmpty(str2)) {
            m30634y0("cxeditor.insertAnnexBeforeList(%s, %s)", str2, str);
        }
    }

    /* renamed from: q1 */
    public void m30603q1(String str) {
        if (!TextUtils.isEmpty(str)) {
            m30449E0();
            m30634y0("cxeditor.insertAnnex(%s)", str);
        }
    }

    /* renamed from: r3 */
    public void m30609r3(int i11) {
        m30638z0(String.format("cxeditor.setTextColor(%d)", Integer.valueOf(i11)));
    }

    /* renamed from: t2 */
    public void m30616t2(String str, String str2) {
        String strM30139e = PastedImageUploadHelper.m30139e(str);
        if (!TextUtils.isEmpty(strM30139e) && !TextUtils.isEmpty(str2)) {
            ArrayList arrayList = new ArrayList();
            PastedImage pastedImage = new PastedImage();
            pastedImage.setUrl(strM30139e);
            pastedImage.setId(str2);
            arrayList.add(pastedImage);
            try {
                String strM107913D = C41243d.m166798a().m107913D(arrayList);
                C6335d.m22919d().mo22909i("PastedImage", strM107913D);
                m30635y1(pastedImage);
                m30451E2(strM107913D);
            } catch (Exception unused) {
            }
            NoteImage noteImage = new NoteImage();
            noteImage.setCode(str2);
            noteImage.setLocalPath(strM30139e);
            int[] iArrM91549n = C22802x.m91549n(strM30139e);
            noteImage.setWidth(iArrM91549n[0]);
            noteImage.setHeight(iArrM91549n[1]);
            C40302u.m163653k(this.f26060a.getApplicationContext()).m163676y(noteImage);
            if (this.f26072m) {
                this.f26063d.postDelayed(new j0(noteImage), 200L);
            }
        }
    }

    /* renamed from: v1 */
    public void m30623v1(String str, String str2, String str3, String str4, int i11) {
        m30634y0("cxeditor.insertImageListAndroid(%s, %s, %s, %s, %d)", str, str2, str3, str4, Integer.valueOf(i11));
    }

    /* renamed from: w1 */
    public void m30627w1(String str, ValueCallback<String> valueCallback) {
        C6335d.m22919d().mo22909i("HtmlEditor", "setNoteContent:" + str);
        if (this.f26061b != null) {
            this.f26061b.evaluateJavascript(String.format("setNoteContent(%s, %d)", str, Integer.valueOf(C40307a.m163725s().mo63340b())), valueCallback);
        }
    }

    /* renamed from: x0 */
    public LiveData<String> m30630x0(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "evaluateJavascript:" + str);
        final MutableLiveData mutableLiveData = new MutableLiveData();
        this.f26061b.evaluateJavascript(str, new ValueCallback() { // from class: com.chaoxing.libhtmleditor.ui.l1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                mutableLiveData.postValue((String) obj);
            }
        });
        return mutableLiveData;
    }

    /* renamed from: y3 */
    public void m30637y3(String str, final int i11, final String str2) {
        final Attachment attachmentM156009a = C37914j.m156009a(str);
        if (attachmentM156009a != null && this.f26067h != null) {
            this.f26063d.post(new Runnable() { // from class: com.chaoxing.libhtmleditor.ui.b1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f25919a.f26067h.mo29544V5(attachmentM156009a, i11, str2);
                }
            });
        }
    }

    /* renamed from: z0 */
    public void m30638z0(String str) {
        C6335d.m22919d().mo22909i("HtmlEditor", "executeJs:" + str);
        WebView webView = this.f26061b;
        if (webView != null) {
            webView.evaluateJavascript("javascript:" + str, null);
        }
    }

    /* renamed from: M1 */
    public void m30482M1() {
    }

    /* renamed from: i2 */
    public void m30572i2(String str, String str2) {
    }

    /* renamed from: o3 */
    public void m30597o3(String str, String str2) {
    }

    /* renamed from: h3 */
    public void m30569h3(String str, String str2, boolean z11) {
    }

    /* renamed from: q2 */
    public void m30604q2(String str, long j11, long j12) {
    }
}
