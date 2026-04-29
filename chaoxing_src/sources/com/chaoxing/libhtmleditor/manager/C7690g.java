package com.chaoxing.libhtmleditor.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.libhtmleditor.bean.EditorUpdateResponse;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e;
import com.chaoxing.mobile.study.api.Data;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.mobile.util.C22801w0;
import com.fanzhou.util.C26099e;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.UUID;
import org.json.JSONObject;
import p010a9.C0112b;
import p047bk.C2986a;
import p584ft.C33154n;
import p783nd.InterfaceC37904a;
import p881qd.C39275a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libhtmleditor.manager.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C7690g extends C10880b {

    /* renamed from: n */
    public static final String f24998n = "EditorUpdateManager";

    /* renamed from: o */
    public static final String f24999o = "editor";

    /* renamed from: p */
    public static C7690g f25000p = null;

    /* renamed from: q */
    public static final String f25001q = "SP_CUR_HTML_EDITOR_VERSION";

    /* renamed from: r */
    public static final String f25002r = "SP_LOCAL_HTML_EDITOR_VERSION";

    /* renamed from: s */
    public static final String f25003s = "SP_CUR_COOPERATE_HTML_EDITOR_VERSION";

    /* renamed from: t */
    public static final String f25004t = "SP_LOCAL_COOPERATE_HTML_EDITOR_VERSION";

    /* renamed from: u */
    public static final int f25005u = 567;

    /* renamed from: v */
    public static final int f25006v = 198;

    /* renamed from: b */
    public Handler f25007b;

    /* renamed from: c */
    public File f25008c;

    /* renamed from: d */
    public File f25009d;

    /* renamed from: e */
    public File f25010e;

    /* renamed from: f */
    public File f25011f;

    /* renamed from: g */
    public boolean f25012g;

    /* renamed from: h */
    public boolean f25013h;

    /* renamed from: i */
    public InterfaceC7697n f25014i;

    /* renamed from: j */
    public InterfaceC7696m f25015j;

    /* renamed from: k */
    public InterfaceC7689f f25016k;

    /* renamed from: l */
    public MediatorLiveData<Boolean> f25017l;

    /* renamed from: m */
    public MediatorLiveData<Boolean> f25018m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$a */
    public class a implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EditorUpdateResponse f25019a;

        public a(EditorUpdateResponse editorUpdateResponse) {
            this.f25019a = editorUpdateResponse;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            C6335d.m22919d().mo22905d(C7690g.f24998n, "---onDownLoadNewFinished--editorUpdateResponse.getVersion()=----" + this.f25019a.getVersion());
            C7690g.this.m29249q0(this.f25019a.getVersion());
            C7690g.this.m29239g0();
            C7690g.this.m29216F();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$b */
    public class b implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ File f25021a;

        public b(File file) {
            this.f25021a = file;
        }

        /* renamed from: a */
        public Boolean m29254a() {
            boolean z11;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                file = new File(C7690g.this.f36805a.getFilesDir(), "temp_" + C7690g.this.f25010e.getName());
                C26099e.m106604b(file);
                file.mkdirs();
                String path = file.getPath();
                String str = File.separator;
                if (!path.endsWith(str)) {
                    path = path + str;
                }
                C22801w0.m91535b(this.f25021a, path);
            } catch (Exception e11) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "--Exception--" + e11);
                e11.printStackTrace();
                z11 = false;
            }
            if (!C7690g.this.m29252t0(file)) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "---onDownLoadNewFinished--md5验证失败！");
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            C6335d.m22919d().mo22905d(C7690g.f24998n, "----onDownLoadNewFinished----md5验证成功！");
            C26099e.m106604b(C7690g.this.f25010e);
            file.renameTo(C7690g.this.f25010e);
            z11 = true;
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM29254a = m29254a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM29254a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$c */
    public class c implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ EditorUpdateResponse f25023a;

        public c(EditorUpdateResponse editorUpdateResponse) {
            this.f25023a = editorUpdateResponse;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            if (bool == null || !bool.booleanValue()) {
                return;
            }
            C7690g.this.m29248p0(this.f25023a.getVersion());
            C7690g.this.m29240h0();
            C7690g.this.m29215E();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$d */
    public class d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ File f25025a;

        public d(File file) {
            this.f25025a = file;
        }

        /* renamed from: a */
        public Boolean m29256a() {
            boolean z11;
            File file;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                file = new File(C7690g.this.f36805a.getFilesDir(), "temp_" + C7690g.this.f25008c.getName());
                C26099e.m106604b(file);
                file.mkdirs();
                String path = file.getPath();
                String str = File.separator;
                if (!path.endsWith(str)) {
                    path = path + str;
                }
                C22801w0.m91535b(this.f25025a, path);
            } catch (Exception e11) {
                e11.printStackTrace();
                z11 = false;
            }
            if (!C7690g.this.m29252t0(file)) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "md5验证失败！");
                Boolean bool = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            }
            C6335d.m22919d().mo22905d(C7690g.f24998n, "md5验证成功！");
            C26099e.m106604b(C7690g.this.f25008c);
            file.renameTo(C7690g.this.f25008c);
            z11 = true;
            Boolean boolValueOf = Boolean.valueOf(z11);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM29256a = m29256a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM29256a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$e */
    public class e implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ t f25027a;

        public e(t tVar) {
            this.f25027a = tVar;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            t tVar = this.f25027a;
            if (tVar != null) {
                tVar.mo29262a(bool == null ? false : bool.booleanValue());
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            t tVar = this.f25027a;
            if (tVar != null) {
                tVar.mo29262a(false);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$f */
    public class f implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ File f25029a;

        public f(File file) {
            this.f25029a = file;
        }

        /* renamed from: a */
        public Boolean m29258a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C7690g.this.m29252t0(this.f25029a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM29258a = m29258a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM29258a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$g */
    public class g implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f25031a;

        public g(MediatorLiveData mediatorLiveData) {
            this.f25031a = mediatorLiveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            MediatorLiveData mediatorLiveData = this.f25031a;
            if (mediatorLiveData != null) {
                if (bool != null) {
                    mediatorLiveData.postValue(bool);
                } else {
                    mediatorLiveData.postValue(Boolean.FALSE);
                }
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
            MediatorLiveData mediatorLiveData = this.f25031a;
            if (mediatorLiveData != null) {
                mediatorLiveData.postValue(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$h */
    public class h implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ File f25033a;

        public h(File file) {
            this.f25033a = file;
        }

        /* renamed from: a */
        public Boolean m29260a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolValueOf = Boolean.valueOf(C7690g.this.m29252t0(this.f25033a));
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolValueOf;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM29260a = m29260a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM29260a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$i */
    public class i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C7690g.this.f25014i != null) {
                C7690g.this.f25014i.mo4676a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$j */
    public class j implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C7690g.this.f25015j != null) {
                C7690g.this.f25015j.mo4639a();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$k */
    public class k implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C7690g.this.m29215E();
            C7690g.this.m29216F();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$l */
    public class l implements InterfaceC40499d<Object> {
        public l() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            C7690g.this.m29231X();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$m */
    public class m implements InterfaceC40498c<Object> {
        public m() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C0112b.m563d()) {
                int iM29234a0 = C7690g.this.m29234a0();
                C7690g c7690g = C7690g.this;
                boolean zM29252t0 = c7690g.m29252t0(c7690g.f25011f);
                C6335d.m22919d().mo22909i(C7690g.f24998n, "checkNewEditorUpdate---------localEditorDir----------" + C7690g.this.f25011f.getAbsolutePath());
                C6335d.m22919d().mo22909i(C7690g.f24998n, "checkNewEditorUpdate---------isSuccess----------" + zM29252t0 + "--------localVersion------" + iM29234a0);
                if (C7690g.this.f25011f.exists() && iM29234a0 >= 198 && zM29252t0) {
                    C7690g.this.f25013h = true;
                    C6335d.m22919d().mo22905d(C7690g.f24998n, "---checkNewEditorUpdate--isCopyAssetNewFile==" + C7690g.this.f25013h);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
            C26099e.m106604b(C7690g.this.f25011f);
            C7690g.m29185H(C7690g.this.f36805a, "editorpack", C7690g.this.f25011f.getPath());
            try {
                C39275a.m159843a(C7690g.this.f25011f);
                C7690g.this.m29239g0();
                if (new File(C7690g.this.f25011f, "/edit.html").isFile()) {
                    C7690g.this.f25013h = true;
                }
                C7690g.this.m29244l0(198);
            } catch (IOException e11) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "---checkNewEditorUpdate--e2==" + e11);
                e11.printStackTrace();
            } catch (NoSuchAlgorithmException e12) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "---checkNewEditorUpdate--e1==" + e12);
                e12.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$n */
    public class n implements InterfaceC40499d<Object> {
        public n() {
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            C7690g.this.m29222N();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable th2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$o */
    public class o implements InterfaceC40498c<Object> {
        public o() {
        }

        @Override // p985ud.InterfaceC40498c
        public Object doInBackground() throws Throwable {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C0112b.m563d()) {
                int iM29228U = C7690g.this.m29228U();
                C7690g c7690g = C7690g.this;
                boolean zM29252t0 = c7690g.m29252t0(c7690g.f25009d);
                C6335d.m22919d().mo22909i(C7690g.f24998n, "---------localEditorDir----------" + C7690g.this.f25009d.getAbsolutePath());
                C6335d.m22919d().mo22909i(C7690g.f24998n, "---------isSuccess----------" + zM29252t0 + "--------localVersion------" + iM29228U);
                if (C7690g.this.f25009d.exists() && iM29228U >= 567 && zM29252t0) {
                    C7690g.this.f25012g = true;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return null;
                }
            }
            C26099e.m106604b(C7690g.this.f25009d);
            C7690g.m29185H(C7690g.this.f36805a, C7690g.f24999o, C7690g.this.f25009d.getPath());
            try {
                C39275a.m159843a(C7690g.this.f25009d);
                C7690g.this.m29240h0();
                if (new File(C7690g.this.f25009d, "/editor.html").isFile()) {
                    C7690g.this.f25012g = true;
                }
                C7690g.this.m29243k0(C7690g.f25005u);
            } catch (IOException e11) {
                e11.printStackTrace();
            } catch (NoSuchAlgorithmException e12) {
                e12.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$p */
    public class p implements Observer<C32518b<Data<EditorUpdateResponse>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.manager.g$p$a */
        public class a implements t {

            /* renamed from: a */
            public final /* synthetic */ EditorUpdateResponse f25040a;

            public a(EditorUpdateResponse editorUpdateResponse) {
                this.f25040a = editorUpdateResponse;
            }

            @Override // com.chaoxing.libhtmleditor.manager.C7690g.t
            /* renamed from: a */
            public void mo29262a(boolean z11) {
                int iM29219K = C7690g.this.m29219K();
                if (!z11 || iM29219K < this.f25040a.getVersion()) {
                    C7690g.this.m29217I(this.f25040a);
                }
            }
        }

        public p() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<EditorUpdateResponse>> c32518b) {
            EditorUpdateResponse editorUpdateResponse;
            if (c32518b.m132376g() && (editorUpdateResponse = (EditorUpdateResponse) c32518b.f125855c.getData()) != null && editorUpdateResponse.getVersion() != 0) {
                C7690g c7690g = C7690g.this;
                c7690g.m29251s0(c7690g.f25008c, new a(editorUpdateResponse));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$q */
    public class q implements Observer<C32518b<Data<EditorUpdateResponse>>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.libhtmleditor.manager.g$q$a */
        public class a implements t {

            /* renamed from: a */
            public final /* synthetic */ EditorUpdateResponse f25043a;

            public a(EditorUpdateResponse editorUpdateResponse) {
                this.f25043a = editorUpdateResponse;
            }

            @Override // com.chaoxing.libhtmleditor.manager.C7690g.t
            /* renamed from: a */
            public void mo29262a(boolean z11) {
                int iM29220L = C7690g.this.m29220L();
                C6335d.m22919d().m23008u().mo22905d(C7690g.f24998n, "---getNewEditorVersionByServer--curEditorVersion==" + iM29220L);
                if (!z11 || iM29220L < this.f25043a.getVersion()) {
                    C7690g.this.m29218J(this.f25043a);
                    return;
                }
                C6335d.m22919d().mo22905d(C7690g.f24998n, "---getNewEditorVersionByServer--1111111---" + this.f25043a.getVersion());
            }
        }

        public q() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Data<EditorUpdateResponse>> c32518b) {
            EditorUpdateResponse editorUpdateResponse;
            if (c32518b.m132376g() && (editorUpdateResponse = (EditorUpdateResponse) c32518b.f125855c.getData()) != null && editorUpdateResponse.getVersion() != 0) {
                C7690g c7690g = C7690g.this;
                c7690g.m29251s0(c7690g.f25010e, new a(editorUpdateResponse));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$r */
    public class r implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ String f25045a;

        /* renamed from: b */
        public final /* synthetic */ EditorUpdateResponse f25046b;

        public r(String str, EditorUpdateResponse editorUpdateResponse) {
            this.f25045a = str;
            this.f25046b = editorUpdateResponse;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String str, String str2) {
            C6335d.m22919d().mo22905d(C7690g.f24998n, "---downLoadNewEditor--onDownloadFinish--filepath==" + str + "---id==" + str2);
            if (TextUtils.equals(str2, this.f25045a)) {
                C7690g.this.m29242j0(new File(str), this.f25046b);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String str) {
            C6335d.m22919d().m23008u().mo22905d(C7690g.f24998n, "---downLoadNewEditor--onDownloadFail--" + str);
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long j11, long j12, int i11, String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$s */
    public class s implements InterfaceC12047e {

        /* renamed from: a */
        public final /* synthetic */ String f25048a;

        /* renamed from: b */
        public final /* synthetic */ EditorUpdateResponse f25049b;

        public s(String str, EditorUpdateResponse editorUpdateResponse) {
            this.f25048a = str;
            this.f25049b = editorUpdateResponse;
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: e */
        public void mo737e(String str, String str2) {
            if (TextUtils.equals(str2, this.f25048a)) {
                C6335d.m22919d().mo22905d(C7690g.f24998n, "---downLoadEditor-onDownloadFinish-filepath==" + str + "---id==" + str2);
                C7690g.this.m29241i0(new File(str), this.f25049b);
            }
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: a */
        public void mo733a(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: b */
        public void mo734b(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: c */
        public void mo735c(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: f */
        public void mo738f(String str) {
        }

        @Override // com.chaoxing.mobile.downloadcenter.download.InterfaceC12047e
        /* renamed from: d */
        public void mo736d(long j11, long j12, int i11, String str) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.libhtmleditor.manager.g$t */
    public interface t {
        /* renamed from: a */
        void mo29262a(boolean z11);
    }

    /* renamed from: e0 */
    public final File m29238e0(String str) {
        return null;
    }

    /* renamed from: H */
    public static void m29185H(Context context, String str, String str2) throws IOException {
        C6335d.m22919d().mo22905d(f24998n, "copyFolderFromAssets rootDirFullPath-" + str + " targetDirFullPath-" + str2);
        try {
            for (String str3 : context.getAssets().list(str)) {
                C6335d.m22919d().mo22905d(f24998n, "name-" + str + "/" + str3);
                if (m29193f0(str3)) {
                    m29184G(context, str + "/" + str3, str2 + "/" + str3);
                } else {
                    String str4 = str + "/" + str3;
                    String str5 = str2 + "/" + str3;
                    new File(str5).mkdirs();
                    m29185H(context, str4, str5);
                }
            }
        } catch (IOException e11) {
            C6335d.m22919d().mo22905d(f24998n, "copyFolderFromAssets IOException-" + e11.getMessage());
            C6335d.m22919d().mo22905d(f24998n, "copyFolderFromAssets IOException-" + e11.getLocalizedMessage());
            e11.printStackTrace();
        }
    }

    /* renamed from: T */
    public static C7690g m29186T(Context context) {
        if (f25000p == null) {
            f25000p = new C7690g(context.getApplicationContext());
        }
        return f25000p;
    }

    /* renamed from: f0 */
    public static boolean m29193f0(String str) {
        return str.contains(C3734b.f7400h);
    }

    /* renamed from: D */
    public void m29214D(long j11) {
        this.f25007b.postDelayed(new k(), j11);
    }

    /* renamed from: E */
    public void m29215E() {
        if (this.f25012g) {
            m29222N();
        } else {
            C40496a.m164886b().mo31222a(new o()).mo31205b(new n());
        }
    }

    /* renamed from: F */
    public void m29216F() {
        if (this.f25013h) {
            m29231X();
        } else {
            C40496a.m164886b().mo31222a(new m()).mo31205b(new l());
        }
    }

    /* renamed from: K */
    public final int m29219K() {
        return C22775j0.m91364c(this.f36805a, f25001q, 0);
    }

    /* renamed from: L */
    public final int m29220L() {
        return C22775j0.m91364c(this.f36805a, f25003s, 0);
    }

    /* renamed from: N */
    public final void m29222N() {
        ((InterfaceC37904a) C32535s.m132432d(C2986a.f3177c, true).m160426g(InterfaceC37904a.class)).m155904d(m29221M() + "", 1).observeForever(new p());
    }

    /* renamed from: O */
    public File m29223O() {
        return this.f25008c;
    }

    /* renamed from: P */
    public String m29224P() {
        File file;
        File fileM29238e0 = m29238e0("editor.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/editor.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("editor.html");
    }

    /* renamed from: Q */
    public String m29225Q() {
        File file;
        File fileM29238e0 = m29238e0("editorNoTitle.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/editorNoTitle.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("editorNoTitle.html");
    }

    /* renamed from: R */
    public String m29226R() {
        File file;
        File fileM29238e0 = m29238e0("previewnew.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/previewnew.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("previewnew.html");
    }

    /* renamed from: S */
    public String m29227S() {
        File file;
        File fileM29238e0 = m29238e0("previewnew.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/previewnew.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("previewnew.html");
    }

    /* renamed from: U */
    public final int m29228U() {
        return C22775j0.m91364c(this.f36805a, f25002r, 0);
    }

    /* renamed from: V */
    public final String m29229V(String str) {
        File file = new File(this.f25009d, str);
        if (file.isFile() && this.f25012g) {
            return Uri.fromFile(file).toString();
        }
        return "file:///android_asset/editor/" + str;
    }

    /* renamed from: X */
    public final void m29231X() {
        ((InterfaceC37904a) C32535s.m132432d(C2986a.f3177c, true).m160426g(InterfaceC37904a.class)).m155904d(m29230W() + "", 2).observeForever(new q());
    }

    /* renamed from: a0 */
    public final int m29234a0() {
        return C22775j0.m91364c(this.f36805a, f25004t, 0);
    }

    /* renamed from: b0 */
    public final String m29235b0(String str) {
        File file = new File(this.f25011f, str);
        if (file.isFile() && this.f25013h) {
            return Uri.fromFile(file).toString();
        }
        return "file:///android_asset/editorpack/" + str;
    }

    /* renamed from: c0 */
    public String m29236c0() {
        File file;
        File fileM29238e0 = m29238e0("editorNotice.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/editorNotice.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("editorNotice.html");
    }

    /* renamed from: d0 */
    public String m29237d0() {
        File file;
        File fileM29238e0 = m29238e0("previewnew.html");
        if (fileM29238e0 != null && fileM29238e0.isFile()) {
            return Uri.fromFile(fileM29238e0).toString();
        }
        if (!C0112b.m563d() && 567 < m29219K() && (file = this.f25008c) != null && file.exists()) {
            File file2 = new File(this.f25008c, "/previewnew.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29229V("previewnew.html");
    }

    /* renamed from: g0 */
    public final void m29239g0() {
        this.f25007b.post(new j());
    }

    /* renamed from: h0 */
    public final void m29240h0() {
        this.f25007b.post(new i());
    }

    /* renamed from: i0 */
    public final void m29241i0(File file, EditorUpdateResponse editorUpdateResponse) {
        if (file == null || !file.isFile()) {
            return;
        }
        C40496a.m164886b().mo31222a(new d(file)).mo31205b(new c(editorUpdateResponse));
    }

    /* renamed from: j0 */
    public final void m29242j0(File file, EditorUpdateResponse editorUpdateResponse) {
        if (file == null || !file.isFile()) {
            return;
        }
        C40496a.m164886b().mo31222a(new b(file)).mo31205b(new a(editorUpdateResponse));
    }

    /* renamed from: k0 */
    public final void m29243k0(int i11) {
        C22775j0.m91369h(this.f36805a, f25002r, i11);
    }

    /* renamed from: l0 */
    public final void m29244l0(int i11) {
        C22775j0.m91369h(this.f36805a, f25004t, i11);
    }

    /* renamed from: m0 */
    public void m29245m0(InterfaceC7689f interfaceC7689f) {
        this.f25016k = interfaceC7689f;
    }

    /* renamed from: n0 */
    public void m29246n0(InterfaceC7696m interfaceC7696m) {
        this.f25015j = interfaceC7696m;
    }

    /* renamed from: o0 */
    public void m29247o0(InterfaceC7697n interfaceC7697n) {
        this.f25014i = interfaceC7697n;
    }

    /* renamed from: p0 */
    public final void m29248p0(int i11) {
        C22775j0.m91369h(this.f36805a, f25001q, i11);
    }

    /* renamed from: r0 */
    public final LiveData<Boolean> m29250r0(File file) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        C40496a.m164886b().mo31222a(new h(file)).mo31205b(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: t0 */
    public final boolean m29252t0(File file) throws Throwable {
        BufferedReader bufferedReader;
        File file2 = new File(file, "md5.txt");
        if (!file2.isFile()) {
            return false;
        }
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file2));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
            }
            JSONObject jSONObject = new JSONObject(sb2.toString());
            Iterator itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String str = (String) itKeys.next();
                String string = jSONObject.getString(str);
                File file3 = new File(file, str);
                if (!file3.isFile() || !TextUtils.equals(string, C33154n.m134638c(file3))) {
                    try {
                        bufferedReader.close();
                        return false;
                    } catch (IOException e12) {
                        e12.printStackTrace();
                        return false;
                    }
                }
            }
            try {
                bufferedReader.close();
                return true;
            } catch (IOException e13) {
                e13.printStackTrace();
                return true;
            }
        } catch (Exception e14) {
            e = e14;
            bufferedReader2 = bufferedReader;
            e.printStackTrace();
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e15) {
                    e15.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
            }
            throw th;
        }
    }

    public C7690g(Context context) {
        super(context);
        this.f25007b = new Handler(Looper.getMainLooper());
        this.f25012g = false;
        this.f25013h = false;
        this.f25017l = new MediatorLiveData<>();
        this.f25018m = new MediatorLiveData<>();
        this.f25008c = new File(context.getFilesDir(), "htmlEditor");
        this.f25009d = new File(context.getFilesDir(), "localEditorDir");
        this.f25010e = new File(context.getFilesDir(), "newHtmlEditorDir");
        this.f25011f = new File(context.getFilesDir(), "newLocalEditorDir");
    }

    /* renamed from: G */
    public static void m29184G(Context context, String str, String str2) {
        C6335d.m22919d().mo22905d(f24998n, "copyFileFromAssets ");
        try {
            C26099e.m106612j(str2, context.getAssets().open(str), null);
        } catch (IOException e11) {
            C6335d.m22919d().mo22905d(f24998n, "copyFileFromAssets IOException-" + e11.getMessage());
            e11.printStackTrace();
        } catch (Exception e12) {
            e12.printStackTrace();
        }
    }

    /* renamed from: I */
    public void m29217I(EditorUpdateResponse editorUpdateResponse) {
        String downloadUrl = editorUpdateResponse.getDownloadUrl();
        String string = UUID.randomUUID().toString();
        C6335d.m22919d().mo22905d(f24998n, "---downLoadEditor--url==" + downloadUrl + "---taskId==" + string);
        C40307a.m163714h().mo63282a(string, downloadUrl, new File(this.f36805a.getFilesDir(), "temp/tempEditor.zip"), new s(string, editorUpdateResponse));
    }

    /* renamed from: J */
    public void m29218J(EditorUpdateResponse editorUpdateResponse) {
        String downloadUrl = editorUpdateResponse.getDownloadUrl();
        String string = UUID.randomUUID().toString();
        C6335d.m22919d().mo22905d(f24998n, "---downLoadNewEditor--url==" + downloadUrl + "---taskId==" + string);
        C40307a.m163714h().mo63282a(string, downloadUrl, new File(this.f36805a.getFilesDir(), "temp/tempNewEditor.zip"), new r(string, editorUpdateResponse));
    }

    /* renamed from: M */
    public int m29221M() {
        int iM29219K = m29219K();
        if (iM29219K < 567) {
            return f25005u;
        }
        return iM29219K;
    }

    /* renamed from: W */
    public int m29230W() {
        int iM29220L = m29220L();
        if (iM29220L < 198) {
            return 198;
        }
        return iM29220L;
    }

    /* renamed from: Y */
    public String m29232Y() {
        File file;
        if (!C0112b.m563d() && 198 < m29220L() && (file = this.f25010e) != null && file.exists()) {
            File file2 = new File(this.f25010e, "/edit.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29235b0("edit.html");
    }

    /* renamed from: Z */
    public String m29233Z() {
        File file;
        if (!C0112b.m563d() && 198 < m29220L() && (file = this.f25010e) != null && file.exists()) {
            File file2 = new File(this.f25010e, "/preview.html");
            if (file2.isFile()) {
                return Uri.fromFile(file2).toString();
            }
        }
        return m29235b0("preview.html");
    }

    /* renamed from: q0 */
    public final void m29249q0(int i11) {
        C6335d.m22919d().mo22905d("updateCurNewEditorVersion", "---version--" + i11);
        C22775j0.m91369h(this.f36805a, f25003s, i11);
    }

    /* renamed from: s0 */
    public final void m29251s0(File file, t tVar) {
        C40496a.m164886b().mo31222a(new f(file)).mo31205b(new e(tVar));
    }
}
