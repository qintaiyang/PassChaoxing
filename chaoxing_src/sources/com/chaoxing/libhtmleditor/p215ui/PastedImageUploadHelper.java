package com.chaoxing.libhtmleditor.p215ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bw.C3030c;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.PastedImage;
import com.chaoxing.mobile.C19747o;
import com.chaoxing.mobile.clouddisk.InterfaceC10351d0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
import com.chaoxing.mobile.note.NoteImage;
import com.chaoxing.mobile.util.C22802x;
import com.chaoxing.study.account.InterfaceC24110v;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26099e;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p005a4.InterfaceC0070f;
import p1144z3.AbstractC41861n;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tg.C40302u;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class PastedImageUploadHelper {

    /* renamed from: a */
    public ArrayList<PastedImage> f25881a = new ArrayList<>();

    /* renamed from: b */
    public boolean f25882b = false;

    /* renamed from: c */
    public Context f25883c;

    /* renamed from: d */
    public InterfaceC7956k f25884d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$a */
    public class C7946a implements InterfaceC7955j {

        /* renamed from: a */
        public final /* synthetic */ PastedImage f25886a;

        public C7946a(PastedImage pastedImage) {
            this.f25886a = pastedImage;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7955j
        /* renamed from: b */
        public void mo30148b(String str) {
            PastedImageUploadHelper.this.m30146j(this.f25886a, str);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7955j
        /* renamed from: c */
        public void mo30149c() {
            if (PastedImageUploadHelper.this.f25884d != null) {
                PastedImageUploadHelper.this.f25884d.mo30160b(this.f25886a);
            }
            PastedImageUploadHelper pastedImageUploadHelper = PastedImageUploadHelper.this;
            pastedImageUploadHelper.f25882b = false;
            pastedImageUploadHelper.m30147k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$b */
    public class C7947b implements InterfaceC7954i {

        /* renamed from: a */
        public final /* synthetic */ PastedImage f25888a;

        public C7947b(PastedImage pastedImage) {
            this.f25888a = pastedImage;
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7954i
        /* renamed from: a */
        public void mo30150a(String str) {
            PastedImageUploadHelper.this.m30146j(this.f25888a, str);
        }

        @Override // com.chaoxing.libhtmleditor.p215ui.PastedImageUploadHelper.InterfaceC7954i
        /* renamed from: b */
        public void mo30151b() {
            if (PastedImageUploadHelper.this.f25884d != null) {
                PastedImageUploadHelper.this.f25884d.mo30160b(this.f25888a);
            }
            PastedImageUploadHelper pastedImageUploadHelper = PastedImageUploadHelper.this;
            pastedImageUploadHelper.f25882b = false;
            pastedImageUploadHelper.m30147k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$c */
    public class C7948c implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC7954i f25890a;

        public C7948c(InterfaceC7954i interfaceC7954i) {
            this.f25890a = interfaceC7954i;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String str) {
            if (this.f25890a != null) {
                if (TextUtils.isEmpty(str)) {
                    this.f25890a.mo30151b();
                } else {
                    this.f25890a.mo30150a(str);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            InterfaceC7954i interfaceC7954i = this.f25890a;
            if (interfaceC7954i != null) {
                interfaceC7954i.mo30151b();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$d */
    public class C7949d implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ String f25892a;

        public C7949d(String str) {
            this.f25892a = str;
        }

        /* renamed from: a */
        public String m30153a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM30139e = PastedImageUploadHelper.m30139e(this.f25892a);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM30139e;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM30153a = m30153a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM30153a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$e */
    public class C7950e implements InterfaceC10351d0 {

        /* renamed from: a */
        public final /* synthetic */ String f25894a;

        /* renamed from: b */
        public final /* synthetic */ PastedImage f25895b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$e$a */
        public class a implements InterfaceC24110v {

            /* renamed from: a */
            public final /* synthetic */ String f25897a;

            public a(String str) {
                this.f25897a = str;
            }

            @Override // com.chaoxing.study.account.InterfaceC24110v
            /* renamed from: a */
            public void mo30046a() {
                C7950e.this.f25895b.setUrl(this.f25897a);
                C6335d.m22919d().mo22909i("PastedImage", this.f25897a);
                if (PastedImageUploadHelper.this.f25884d != null) {
                    PastedImageUploadHelper.this.f25884d.mo30159a(C7950e.this.f25895b);
                }
                PastedImageUploadHelper pastedImageUploadHelper = PastedImageUploadHelper.this;
                pastedImageUploadHelper.f25882b = false;
                pastedImageUploadHelper.m30147k();
            }
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: a */
        public void mo30154a(Result result) {
            CloudDiskFile1 cloudDiskFile1;
            if (result == null || result.getStatus() != 1 || (cloudDiskFile1 = (CloudDiskFile1) result.getData()) == null || C33960f.m137127c(cloudDiskFile1.getObjectId()) || !C33960f.m137137m(cloudDiskFile1.getPreviewUrl())) {
                if (PastedImageUploadHelper.this.f25884d != null) {
                    PastedImageUploadHelper.this.f25884d.mo30160b(this.f25895b);
                }
                PastedImageUploadHelper pastedImageUploadHelper = PastedImageUploadHelper.this;
                pastedImageUploadHelper.f25882b = false;
                pastedImageUploadHelper.m30147k();
                return;
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            try {
                NBSBitmapFactoryInstrumentation.decodeFile(this.f25894a, options);
            } catch (Exception unused) {
            }
            String str = String.format(cloudDiskFile1.getPreviewUrl() + "?rw=%d&rh=%d&_fileSize=%s&_orientation=1", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), cloudDiskFile1.getSize());
            PastedImageUploadHelper.this.m30144h(this.f25895b, str, new a(str));
        }

        public C7950e(String str, PastedImage pastedImage) {
            this.f25894a = str;
            this.f25895b = pastedImage;
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        public void onStart() {
        }

        @Override // com.chaoxing.mobile.clouddisk.InterfaceC10351d0
        /* renamed from: b */
        public void mo30155b(int i11, int i12) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$f */
    public class C7951f implements InterfaceC40499d<String> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f25899a;

        public C7951f(InterfaceC24110v interfaceC24110v) {
            this.f25899a = interfaceC24110v;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String str) {
            this.f25899a.mo30046a();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$g */
    public class C7952g implements InterfaceC40498c<String> {

        /* renamed from: a */
        public final /* synthetic */ PastedImage f25901a;

        /* renamed from: b */
        public final /* synthetic */ String f25902b;

        public C7952g(PastedImage pastedImage, String str) {
            this.f25901a = pastedImage;
            this.f25902b = str;
        }

        /* renamed from: a */
        public String m30157a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NoteImage noteImageM163666m = C40302u.m163653k(PastedImageUploadHelper.this.f25883c).m163666m(this.f25901a.getId());
            if (noteImageM163666m == null) {
                noteImageM163666m = new NoteImage();
                noteImageM163666m.setCode(this.f25901a.getId());
            }
            noteImageM163666m.setImgUrl(this.f25902b);
            C40302u.m163653k(PastedImageUploadHelper.this.f25883c).m163676y(noteImageM163666m);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return "";
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM30157a = m30157a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM30157a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$h */
    public class C7953h extends AbstractC41861n<File> {

        /* renamed from: d */
        public final /* synthetic */ String f25904d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7955j f25905e;

        public C7953h(String str, InterfaceC7955j interfaceC7955j) {
            this.f25904d = str;
            this.f25905e = interfaceC7955j;
        }

        @Override // p1144z3.InterfaceC41863p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo5112b(File file, InterfaceC0070f<? super File> interfaceC0070f) throws IOException {
            C26099e.m106603a(file, new File(this.f25904d));
            InterfaceC7955j interfaceC7955j = this.f25905e;
            if (interfaceC7955j != null) {
                interfaceC7955j.mo30148b(this.f25904d);
            }
        }

        @Override // p1144z3.AbstractC41849b, p1144z3.InterfaceC41863p
        /* renamed from: o */
        public void mo5114o(@Nullable Drawable drawable) {
            super.mo5114o(drawable);
            InterfaceC7955j interfaceC7955j = this.f25905e;
            if (interfaceC7955j != null) {
                interfaceC7955j.mo30149c();
            }
            PastedImageUploadHelper pastedImageUploadHelper = PastedImageUploadHelper.this;
            pastedImageUploadHelper.f25882b = false;
            pastedImageUploadHelper.m30147k();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$i */
    public interface InterfaceC7954i {
        /* renamed from: a */
        void mo30150a(String str);

        /* renamed from: b */
        void mo30151b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$j */
    public interface InterfaceC7955j {
        /* renamed from: b */
        void mo30148b(String str);

        /* renamed from: c */
        void mo30149c();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper$k */
    public interface InterfaceC7956k {
        /* renamed from: a */
        void mo30159a(PastedImage pastedImage);

        /* renamed from: b */
        void mo30160b(PastedImage pastedImage);
    }

    /* renamed from: e */
    public static String m30139e(String str) {
        Matcher matcher = Pattern.compile("^data:image/(\\w{3,4});base64,").matcher(str);
        if (!matcher.find()) {
            return null;
        }
        String strGroup = matcher.group(1);
        String strSubstring = str.substring(matcher.end());
        String strM4696e = C3030c.m4696e(C26104j.m106658d(str) + C3734b.f7400h + strGroup);
        if (TextUtils.isEmpty(strM4696e)) {
            return null;
        }
        if (new File(strM4696e).exists() || C22802x.m91539d(strSubstring, strM4696e)) {
            return strM4696e;
        }
        return null;
    }

    /* renamed from: c */
    public void m30140c(ArrayList<PastedImage> arrayList) {
        this.f25881a.addAll(arrayList);
        if (this.f25882b) {
            return;
        }
        m30147k();
    }

    /* renamed from: d */
    public void m30141d() {
        this.f25881a.clear();
    }

    /* renamed from: h */
    public void m30144h(PastedImage pastedImage, String str, InterfaceC24110v interfaceC24110v) {
        if (pastedImage == null || TextUtils.isEmpty(pastedImage.getId())) {
            interfaceC24110v.mo30046a();
        } else {
            C40496a.m164886b().mo31222a(new C7952g(pastedImage, str)).mo31205b(new C7951f(interfaceC24110v));
        }
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: i */
    public void m30145i(InterfaceC7956k interfaceC7956k) {
        this.f25884d = interfaceC7956k;
        Object obj = this.f25883c;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.libhtmleditor.ui.PastedImageUploadHelper.1
                @Override // androidx.lifecycle.LifecycleEventObserver
                public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        PastedImageUploadHelper.this.f25884d = null;
                        PastedImageUploadHelper.this.m30141d();
                    }
                }
            });
        }
    }

    /* renamed from: k */
    public void m30147k() {
        if (this.f25882b) {
            return;
        }
        if (this.f25881a.isEmpty()) {
            this.f25882b = false;
            return;
        }
        PastedImage pastedImageRemove = this.f25881a.remove(0);
        if (pastedImageRemove == null || TextUtils.isEmpty(pastedImageRemove.getUrl())) {
            InterfaceC7956k interfaceC7956k = this.f25884d;
            if (interfaceC7956k != null) {
                interfaceC7956k.mo30160b(pastedImageRemove);
            }
            this.f25882b = false;
            m30147k();
            return;
        }
        String url = pastedImageRemove.getUrl();
        if (!url.startsWith("http")) {
            if (url.startsWith("data:image/")) {
                m30142f(url, new C7947b(pastedImageRemove));
                return;
            } else {
                m30146j(pastedImageRemove, url);
                return;
            }
        }
        if (!url.contains(".chaoxing.com/") && !url.contains("p.cldisk.com")) {
            m30143g(pastedImageRemove, new C7946a(pastedImageRemove));
            return;
        }
        InterfaceC7956k interfaceC7956k2 = this.f25884d;
        if (interfaceC7956k2 != null) {
            interfaceC7956k2.mo30159a(pastedImageRemove);
        }
        this.f25882b = false;
        m30147k();
    }

    public PastedImageUploadHelper(Context context) {
        this.f25883c = context;
    }

    /* renamed from: f */
    public void m30142f(String str, InterfaceC7954i interfaceC7954i) {
        C40496a.m164886b().mo31222a(new C7949d(str)).mo31205b(new C7948c(interfaceC7954i));
    }

    /* renamed from: g */
    public void m30143g(PastedImage pastedImage, InterfaceC7955j interfaceC7955j) {
        String url = pastedImage.getUrl();
        String strConcat = C3030c.m4697f(url).concat(C19747o.f72588d);
        if (C26119y.m106919e0(this.f25883c)) {
            return;
        }
        ComponentCallbacks2C5403c.m17354E(this.f25883c).mo17594v().load(url).m17544j1(new C7953h(strConcat, interfaceC7955j));
    }

    /* renamed from: j */
    public void m30146j(PastedImage pastedImage, String str) {
        C40307a.m163718l().mo63319d(str, new C7950e(str, pastedImage));
    }
}
