package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.bumptech.glide.request.C5576h;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.gallery.AlbumResult;
import com.chaoxing.gallery.AlbumSelector;
import com.chaoxing.gallery.CropConfig;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.async2.CallData;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.activity.PrivacyPolicyHelper;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.clouddisk.C10382r;
import com.chaoxing.mobile.clouddisk.C10412t;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.bean.JCameraConfig;
import com.chaoxing.mobile.group.bean.JCameraResult;
import com.chaoxing.mobile.group.p230ui.JCameraActivity;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.resource.C21092c0;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.SubjectActivity;
import com.chaoxing.mobile.resource.bean.SubjectResponse;
import com.chaoxing.mobile.resource.viewmodel.CreateSubjectViewModel;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22784o;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26107m;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import ie.C33960f;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ml.C37769f;
import ml.C37773j;
import okhttp3.FormBody;
import okhttp3.HttpUrl;
import okhttp3.MultipartBody;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1015vd.C40729a;
import p1015vd.InterfaceC40731c;
import p1063wv.C41243d;
import p1063wv.C41244e;
import p1119yd.C41628a;
import p20.C38876c;
import p807oa.C38122a;
import p807oa.C38123b;
import p951t.C40111a;
import qa.C39265a;
import tf.C40279a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CreateSubjectActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: A */
    public static final int f78502A = 30720;

    /* renamed from: B */
    public static final int f78503B = 30721;

    /* renamed from: C */
    public static final int f78504C = 30722;

    /* renamed from: D */
    public static final int f78505D = 30723;

    /* renamed from: E */
    public static final int f78506E = 1024;

    /* renamed from: F */
    public static final String f78507F = "name";

    /* renamed from: G */
    public static final String f78508G = "link";

    /* renamed from: H */
    public static final String f78509H = "flag";

    /* renamed from: I */
    public static final String f78510I = "noteFolderId";

    /* renamed from: J */
    public static final String f78511J = "description";

    /* renamed from: K */
    public static final String f78512K = "jsontext";

    /* renamed from: L */
    public static int f78513L = 5;

    /* renamed from: M */
    public static int f78514M = 3;

    /* renamed from: x */
    public static final int f78515x = 30465;

    /* renamed from: y */
    public static final int f78516y = 30466;

    /* renamed from: z */
    public static final int f78517z = 30468;

    /* renamed from: a */
    public EditText f78518a;

    /* renamed from: b */
    public EditText f78519b;

    /* renamed from: c */
    public View f78520c;

    /* renamed from: d */
    public ImageView f78521d;

    /* renamed from: e */
    public CToolbar f78522e;

    /* renamed from: f */
    public TextView f78523f;

    /* renamed from: g */
    public ImageView f78524g;

    /* renamed from: h */
    public ImageView f78525h;

    /* renamed from: i */
    public File f78526i;

    /* renamed from: j */
    public View f78527j;

    /* renamed from: k */
    public Uri f78528k;

    /* renamed from: m */
    public File f78530m;

    /* renamed from: n */
    public C38876c f78531n;

    /* renamed from: o */
    public int f78532o;

    /* renamed from: p */
    public String f78533p;

    /* renamed from: q */
    public String f78534q;

    /* renamed from: r */
    public String f78535r;

    /* renamed from: s */
    public CreateSubjectViewModel f78536s;

    /* renamed from: t */
    public String f78537t;

    /* renamed from: l */
    public Handler f78529l = new Handler();

    /* renamed from: u */
    public CToolbar.InterfaceC8173c f78538u = new C21359h();

    /* renamed from: v */
    public TextWatcher f78539v = new C21360i();

    /* renamed from: w */
    public TextWatcher f78540w = new C21361j();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$a */
    public class C21352a implements Observer<C32518b<SubjectResponse<Resource>>> {
        public C21352a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse<Resource>> response) {
            if (response.m132375f()) {
                CreateSubjectActivity.this.f78527j.setVisibility(0);
                CreateSubjectActivity.this.f78523f.setText("正在创建专题中...");
            } else if (response.m132376g()) {
                CreateSubjectActivity.this.m84316P5(response.f125855c);
            } else if (response.m132373d()) {
                CreateSubjectActivity.this.f78527j.setVisibility(8);
                C6518a.m23606k(CreateSubjectActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$b */
    public class C21353b implements C40279a.h {
        public C21353b() {
        }

        @Override // tf.C40279a.h
        /* renamed from: a */
        public void mo26404a(String item) {
            if (C26117w.m106852d(item, CreateSubjectActivity.this.getResources().getString(C8207R.string.choose_camera))) {
                CreateSubjectActivity.this.m84292g6();
            } else if (C26117w.m106852d(item, CreateSubjectActivity.this.getResources().getString(C8207R.string.choose_pick))) {
                CreateSubjectActivity.this.m84281V5();
            }
        }

        @Override // tf.C40279a.h
        public void onCancel() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$c */
    public class RunnableC21354c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC21354c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            CreateSubjectActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$d */
    public class C21355d implements C10412t.e {
        public C21355d() {
        }

        @Override // com.chaoxing.mobile.clouddisk.C10412t.e
        /* renamed from: a */
        public void mo39704a(int code, String message) {
            EventBus.getDefault().post(new C10382r());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$e */
    public class C21356e extends Thread {
        final /* synthetic */ Context val$appContext;
        final /* synthetic */ Resource val$resource;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$e$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                C21092c0.m83175u().m83197v(C21356e.this.val$appContext, false);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public C21356e(final Context val$appContext, final Resource val$resource) {
            this.val$appContext = val$appContext;
            this.val$resource = val$resource;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            C37769f c37769fM155342o = C37769f.m155342o(this.val$appContext);
            if (c37769fM155342o.m155348k(AccountManager.m97946E().m97969F().getUid(), this.val$resource.getCataid(), this.val$resource.getKey())) {
                return;
            }
            this.val$resource.setOwner(AccountManager.m97946E().m97969F().getUid());
            this.val$resource.setOrder(c37769fM155342o.m155352p());
            this.val$resource.setCfid((CreateSubjectActivity.this.f78532o == 30721 || CreateSubjectActivity.this.f78532o == 30722) ? -1L : Long.parseLong(CreateSubjectActivity.this.f78533p));
            c37769fM155342o.m155344g(this.val$resource);
            CreateSubjectActivity.this.f78529l.post(new a());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$f */
    public class C21357f extends Thread {
        final /* synthetic */ String val$folderId;
        final /* synthetic */ String val$puid;
        final /* synthetic */ String val$resinfo;
        final /* synthetic */ Resource val$resource;
        final /* synthetic */ String val$uid;

        public C21357f(final Resource val$resource, final String val$uid, final String val$puid, final String val$folderId, final String val$resinfo) {
            this.val$resource = val$resource;
            this.val$uid = val$uid;
            this.val$puid = val$puid;
            this.val$folderId = val$folderId;
            this.val$resinfo = val$resinfo;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                int iOptInt = new JSONObject(this.val$resource.getContent()).optInt("_source_");
                String strM106679l = C26107m.m106679l(C21883s.m86745K(this.val$uid, this.val$puid, this.val$folderId + "", iOptInt + ""), new FormBody.Builder().add("resinfo", this.val$resinfo).build());
                if (C26117w.m106865q(strM106679l)) {
                    return;
                }
                new JSONObject(strM106679l).optInt("result");
            } catch (Exception unused) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$g */
    public class C21358g extends ClickableSpan {
        public C21358g() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View widget) {
            NBSActionInstrumentation.onClickEventEnter(widget);
            C39265a.m159745a(CreateSubjectActivity.this).m159747b(PrivacyPolicyHelper.f26885b).m159749d();
            NBSActionInstrumentation.onClickEventExit();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint ds2) {
            super.updateDrawState(ds2);
            ds2.setColor(-16737793);
            ds2.setUnderlineText(false);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$h */
    public class C21359h implements CToolbar.InterfaceC8173c {
        public C21359h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                CreateSubjectActivity.this.finish();
            } else if (view == cToolbar.getRightAction()) {
                CreateSubjectActivity.this.m84285Y5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$i */
    public class C21360i implements TextWatcher {
        public C21360i() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                CreateSubjectActivity.this.f78525h.setVisibility(8);
            } else {
                CreateSubjectActivity.this.f78525h.setVisibility(0);
            }
            CreateSubjectActivity.this.m84283W5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$j */
    public class C21361j implements TextWatcher {
        public C21361j() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (C26117w.m106865q(s11.toString())) {
                CreateSubjectActivity.this.f78524g.setVisibility(8);
            } else {
                CreateSubjectActivity.this.f78524g.setVisibility(0);
            }
            CreateSubjectActivity.this.m84283W5();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$k */
    public class C21362k implements Observer<CallData<String>> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f78548a;

        public C21362k(final MediatorLiveData val$liveData) {
            this.f78548a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable CallData<String> callData) {
            this.f78548a.postValue(callData != null ? callData.getData() : null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$l */
    public class C21363l implements InterfaceC40731c<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f78550a;

        /* renamed from: b */
        public final /* synthetic */ Uri f78551b;

        public C21363l(final Context val$appContext, final Uri val$imageUri) {
            this.f78550a = val$appContext;
            this.f78551b = val$imageUri;
        }

        /* renamed from: a */
        public String m84328a() throws Exception {
            String strM91410j;
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM166804f = C41244e.m166804f(this.f78550a, this.f78551b);
            if (C33960f.m137137m(strM166804f)) {
                strM91410j = C22784o.m91410j(strM166804f);
            } else {
                strM91410j = null;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM91410j;
        }

        @Override // p1015vd.InterfaceC40731c
        public /* bridge */ /* synthetic */ String doInBackground() throws Exception {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM84328a = m84328a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM84328a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$m */
    public class RunnableC21364m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$m$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$jaResource;

            public a(final JSONArray val$jaResource) {
                this.val$jaResource = val$jaResource;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateSubjectActivity.this.m84321b6(this.val$jaResource.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21364m(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155349l = C37769f.m155342o(this.val$appContext).m155349l(AccountManager.m97946E().m97969F().getUid(), Long.parseLong(CreateSubjectActivity.this.f78533p));
            List listM84314L5 = CreateSubjectActivity.this.m84314L5(listM155349l);
            List listM84309F5 = CreateSubjectActivity.this.m84309F5(listM155349l);
            JSONArray jSONArray = new JSONArray();
            Iterator it = listM84314L5.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM84306A5 = CreateSubjectActivity.this.m84306A5((Resource) it.next());
                if (jSONObjectM84306A5 != null) {
                    jSONArray.put(jSONObjectM84306A5);
                }
            }
            Iterator it2 = listM84309F5.iterator();
            while (it2.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A((Resource) it2.next());
                if (objM82675A instanceof FolderInfo) {
                    FolderInfo folderInfo = (FolderInfo) objM82675A;
                    List listM84314L52 = CreateSubjectActivity.this.m84314L5(C37769f.m155342o(this.val$appContext).m155349l(AccountManager.m97946E().m97969F().getUid(), folderInfo.getCfid()));
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it3 = listM84314L52.iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObjectM84306A52 = CreateSubjectActivity.this.m84306A5((Resource) it3.next());
                        if (jSONObjectM84306A52 != null) {
                            jSONArray2.put(jSONObjectM84306A52);
                        }
                    }
                    try {
                        if (jSONArray2.length() > 0) {
                            jSONObject = new JSONObject();
                            jSONObject.put("name", folderInfo.getFolderName());
                            jSONObject.put("second-level", jSONArray2);
                        } else {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            jSONArray.put(jSONObject);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            try {
                CreateSubjectActivity.this.f78529l.post(new a(jSONArray));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$n */
    public class RunnableC21365n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Context val$appContext;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$n$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ JSONArray val$jaResource;

            public a(final JSONArray val$jaResource) {
                this.val$jaResource = val$jaResource;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                CreateSubjectActivity.this.m84322c6(this.val$jaResource.toString());
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21365n(final Context val$appContext) {
            this.val$appContext = val$appContext;
        }

        @Override // java.lang.Runnable
        public void run() {
            JSONObject jSONObject;
            NBSRunnableInstrumentation.preRunMethod(this);
            List<Resource> listM155421u = C37773j.m155402w(this.val$appContext).m155421u(AccountManager.m97946E().m97969F().getUid(), Long.parseLong(CreateSubjectActivity.this.f78533p));
            List listM84314L5 = CreateSubjectActivity.this.m84314L5(listM155421u);
            List listM84309F5 = CreateSubjectActivity.this.m84309F5(listM155421u);
            JSONArray jSONArray = new JSONArray();
            Iterator it = listM84314L5.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM84306A5 = CreateSubjectActivity.this.m84306A5((Resource) it.next());
                if (jSONObjectM84306A5 != null) {
                    jSONArray.put(jSONObjectM84306A5);
                }
            }
            Iterator it2 = listM84309F5.iterator();
            while (it2.hasNext()) {
                Object objM82675A = ResourceClassBridge.m82675A((Resource) it2.next());
                if (objM82675A instanceof FolderInfo) {
                    FolderInfo folderInfo = (FolderInfo) objM82675A;
                    List listM84314L52 = CreateSubjectActivity.this.m84314L5(C37773j.m155402w(this.val$appContext).m155421u(AccountManager.m97946E().m97969F().getUid(), folderInfo.getCfid()));
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it3 = listM84314L52.iterator();
                    while (it3.hasNext()) {
                        JSONObject jSONObjectM84306A52 = CreateSubjectActivity.this.m84306A5((Resource) it3.next());
                        if (jSONObjectM84306A52 != null) {
                            jSONArray2.put(jSONObjectM84306A52);
                        }
                    }
                    try {
                        if (jSONArray2.length() > 0) {
                            jSONObject = new JSONObject();
                            jSONObject.put("name", folderInfo.getFolderName());
                            jSONObject.put("second-level", jSONArray2);
                        } else {
                            jSONObject = null;
                        }
                        if (jSONObject != null) {
                            jSONArray.put(jSONObject);
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
            try {
                CreateSubjectActivity.this.f78529l.post(new a(jSONArray));
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.CreateSubjectActivity$o */
    public class C21366o implements Observer<C32518b<SubjectResponse<Resource>>> {
        public C21366o() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<SubjectResponse<Resource>> response) {
            if (response.m132375f()) {
                CreateSubjectActivity.this.f78527j.setVisibility(0);
                CreateSubjectActivity.this.f78523f.setText("正在创建专题中...");
            } else if (response.m132376g()) {
                CreateSubjectActivity.this.m84316P5(response.f125855c);
            } else if (response.m132373d()) {
                CreateSubjectActivity.this.f78527j.setVisibility(8);
                C6518a.m23606k(CreateSubjectActivity.this, C41628a.m168537a(response.f125856d)).m23623s();
            }
        }
    }

    /* renamed from: G5 */
    private List<String> m84276G5() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getResources().getString(C8207R.string.choose_camera));
        arrayList.add(getResources().getString(C8207R.string.choose_pick));
        return arrayList;
    }

    /* renamed from: T5 */
    private void m84279T5() {
        C40279a c40279a = new C40279a();
        c40279a.m163559i(this, m84276G5());
        c40279a.m163574x(new C21353b());
        c40279a.m163576z(this.f78522e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W5 */
    public void m84283W5() {
        this.f78522e.getRightAction().setActionText(C8207R.string.oprate_ok);
        if (this.f78518a.getText().length() > 0) {
            this.f78522e.getRightAction().setTextColor(Color.parseColor(WheelView.f45509w));
            this.f78522e.getRightAction().setClickable(true);
        } else {
            this.f78522e.getRightAction().setTextColor(Color.parseColor("#999999"));
            this.f78522e.getRightAction().setClickable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g6 */
    public void m84292g6() {
        JCameraConfig.C13697b c13697b = new JCameraConfig.C13697b();
        JCameraConfig.CutImageConfig cutImageConfig = new JCameraConfig.CutImageConfig();
        cutImageConfig.aspectX = f78513L;
        cutImageConfig.aspectY = f78514M;
        cutImageConfig.maxPx = 1024;
        c13697b.m52631f(cutImageConfig);
        c13697b.m52629d(1);
        c13697b.m52641p(257);
        JCameraActivity.m58700j6(this, c13697b.m52626a(), 30465);
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.viewTitleBar);
        this.f78522e = cToolbar;
        if (this.f78532o == 30720) {
            cToolbar.setTitle(getString(C8207R.string.new_composition));
        } else {
            cToolbar.setTitle("一键专题");
        }
        this.f78522e.setOnActionClickListener(this.f78538u);
        EditText editText = (EditText) findViewById(C8207R.id.et_course_name);
        this.f78518a = editText;
        editText.requestFocus();
        EditText editText2 = (EditText) findViewById(C8207R.id.et_teacher);
        this.f78519b = editText2;
        editText2.addTextChangedListener(this.f78539v);
        this.f78518a.addTextChangedListener(this.f78540w);
        View viewFindViewById = findViewById(C8207R.id.cover);
        this.f78520c = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        this.f78521d = (ImageView) findViewById(C8207R.id.iv_cover);
        View viewFindViewById2 = findViewById(C8207R.id.loading_transparent);
        this.f78527j = viewFindViewById2;
        this.f78523f = (TextView) viewFindViewById2.findViewById(C8207R.id.tvLoading);
        this.f78527j.setVisibility(8);
        this.f78524g = (ImageView) findViewById(C8207R.id.iv_delete);
        ImageView imageView = (ImageView) findViewById(C8207R.id.iv_delete_teacher);
        this.f78525h = imageView;
        imageView.setOnClickListener(this);
        this.f78524g.setOnClickListener(this);
        this.f78524g.setVisibility(8);
        this.f78525h.setVisibility(8);
        SpannableString spannableStringM156917c = C38122a.m156914g().m156915a(getString(C8207R.string.subject_user_agreement_tips_1)).m156916b(new C38123b(getString(C8207R.string.subject_user_agreement_tips_2), new C21358g(), 33)).m156915a(getString(C8207R.string.subject_user_agreement_tips_3)).m156917c();
        TextView textView = (TextView) findViewById(C8207R.id.tvUserAgreementTips);
        textView.setText(spannableStringM156917c);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        m84283W5();
    }

    /* renamed from: z5 */
    private LiveData<String> m84305z5(Context context, Uri imageUri) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        if (imageUri == null) {
            mediatorLiveData.postValue(null);
            return mediatorLiveData;
        }
        mediatorLiveData.addSource(C40729a.m165576b(new C21363l(context.getApplicationContext(), imageUri)).execute(), new C21362k(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: A5 */
    public final JSONObject m84306A5(Resource resource) {
        JSONObject jSONObject = new JSONObject();
        try {
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof AppInfo) {
                AppInfo appInfo = (AppInfo) objM82675A;
                jSONObject.put("name", appInfo.getName());
                jSONObject.put("link", appInfo.getUrl());
                return jSONObject;
            }
            if (objM82675A instanceof RssChannelInfo) {
                RssChannelInfo rssChannelInfo = (RssChannelInfo) objM82675A;
                jSONObject.put("name", rssChannelInfo.getChannel());
                if (resource.getCataid().equals("100000005")) {
                    jSONObject.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=np", rssChannelInfo.getUuid()));
                    return jSONObject;
                }
                if (resource.getCataid().equals("100000008")) {
                    jSONObject.put("link", String.format("https://learn.chaoxing.com/webapp/scribe/index?skey=%s&stype=rss", rssChannelInfo.getUuid()));
                    return jSONObject;
                }
            } else {
                if (!(objM82675A instanceof ResWeb)) {
                    if (objM82675A instanceof ResTopic) {
                        ResTopic resTopic = (ResTopic) objM82675A;
                        jSONObject.put("name", resTopic.getTitle());
                        jSONObject.put("link", resTopic.getShareUrl());
                        return jSONObject;
                    }
                    if (!(objM82675A instanceof ResNote)) {
                        return null;
                    }
                    ResNote resNote = (ResNote) objM82675A;
                    jSONObject.put("name", resNote.getTitle());
                    jSONObject.put("link", resNote.getShareUrl());
                    return jSONObject;
                }
                ResWeb resWeb = (ResWeb) objM82675A;
                jSONObject.put("name", resWeb.getResTitle());
                jSONObject.put("link", resWeb.getResUrl());
                if (resWeb.getSourceConfig() != null) {
                    jSONObject.put("description", C41243d.m166798a().m107913D(resWeb.getSourceConfig()));
                }
            }
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return jSONObject;
        }
    }

    /* renamed from: C5 */
    public final void m84307C5(MultipartBody params) {
        this.f78536s.m85314a(params).observe(this, new C21366o());
    }

    /* renamed from: E5 */
    public final void m84308E5(MultipartBody params) {
        this.f78536s.m85315b(params).observe(this, new C21352a());
    }

    /* renamed from: F5 */
    public final List<Resource> m84309F5(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: H5 */
    public final void m84310H5() {
        String string;
        if (C26117w.m106867s(this.f78533p)) {
            string = HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        } else {
            try {
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("flag", "1");
                jSONObject.put(f78510I, this.f78533p);
                jSONArray.put(jSONObject);
                string = jSONArray.toString();
            } catch (Exception e11) {
                e11.printStackTrace();
                string = null;
            }
        }
        m84319Z5(string);
    }

    /* renamed from: I5 */
    public final String m84311I5(List<NoteInfo> list) {
        if (list == null || list.isEmpty()) {
            return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            for (NoteInfo noteInfo : list) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", noteInfo.getTitle());
                jSONObject.put("link", noteInfo.getUrl());
                jSONArray.put(jSONObject);
            }
            return jSONArray.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: L5 */
    public final List<Resource> m84314L5(List<Resource> resourceList) {
        ArrayList arrayList = new ArrayList();
        for (Resource resource : resourceList) {
            if (C26117w.m106852d(resource.getCataid(), "100000001") || C26117w.m106852d(resource.getCataid(), "100000005") || C26117w.m106852d(resource.getCataid(), "100000006") || C26117w.m106852d(resource.getCataid(), "100000008") || C26117w.m106852d(resource.getCataid(), "100000015") || C26117w.m106852d(resource.getCataid(), "100000020") || C26117w.m106852d(resource.getCataid(), "100000021")) {
                arrayList.add(resource);
            }
        }
        return arrayList;
    }

    /* renamed from: O5 */
    public final void m84315O5(String content) {
        try {
            JSONObject jSONObject = new JSONObject(content);
            String strOptString = jSONObject.optString("aid");
            if (strOptString.contains("mooc")) {
                strOptString = strOptString.replaceAll("mooc_", "");
            }
            String strOptString2 = jSONObject.optString("appname");
            Intent intent = new Intent(this, (Class<?>) SubjectActivity.class);
            intent.putExtra("title", strOptString2);
            intent.putExtra("id", strOptString);
            startActivity(intent);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: P5 */
    public final void m84316P5(SubjectResponse<Resource> data) {
        this.f78527j.setVisibility(8);
        if (data.getResult() != 1) {
            C6518a.m23606k(this, data.getErrorMsg()).m23623s();
            return;
        }
        Resource data2 = data.getData();
        if (C33960f.m137137m(this.f78534q)) {
            m84325y5(data2, this.f78534q);
        } else {
            m84324e6(data2, data.getRawData(), this.f78533p);
        }
        m84317U5(data2);
        m84315O5(data2.getContent());
        C21234p.m83846c(getApplicationContext(), data2);
        if (this.f78532o == 30720 && C33960f.m137137m(this.f78534q)) {
            C6518a.m23606k(this, getString(C8207R.string.create_subject_tip)).m23623s();
        } else {
            int i11 = this.f78532o;
            if (i11 == 30721 || i11 == 30722) {
                C6518a.m23606k(this, getString(C8207R.string.note_create_subject_tip)).m23623s();
            } else {
                C6518a.m23606k(this, data.getMsg()).m23623s();
            }
        }
        this.f78529l.postDelayed(new RunnableC21354c(), 600L);
    }

    /* renamed from: U5 */
    public final void m84317U5(final Resource resource) {
        new C21356e(this, resource).start();
    }

    /* renamed from: X5 */
    public final void m84318X5(Uri imageUri) {
        this.f78528k = imageUri;
        ComponentCallbacks2C5403c.m17357H(this).mo17592t().mo17509k(imageUri).mo17535b(new C5576h().mo18336x0(C8207R.drawable.ic_course_cover_select)).m17547m1(this.f78521d);
    }

    /* renamed from: Z5 */
    public final void m84319Z5(final String jsonText) {
        final String string = this.f78518a.getText().toString();
        final String string2 = this.f78519b.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, "请输入专题名称").m23623s();
        } else {
            m84305z5(this, this.f78528k).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.o
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateSubjectActivity.m84278T4(this.f79317a, string2, jsonText, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: a6 */
    public final void m84320a6(final String jsonText) {
        final String string = this.f78518a.getText().toString();
        final String string2 = this.f78519b.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, "请输入专题名称").m23623s();
        } else {
            m84305z5(this, this.f78528k).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.p
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateSubjectActivity.m84284X4(this.f79321a, string2, jsonText, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: b6 */
    public final void m84321b6(final String jsonText) {
        final String string = this.f78518a.getText().toString();
        final String string2 = this.f78519b.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, "请输入专题名称").m23623s();
        } else {
            m84305z5(this, this.f78528k).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.q
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateSubjectActivity.m84282W4(this.f79325a, string2, jsonText, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: c6 */
    public final void m84322c6(final String jsonText) {
        final String string = this.f78518a.getText().toString();
        final String string2 = this.f78519b.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, "请输入专题名称").m23623s();
        } else {
            m84305z5(this, this.f78528k).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.m
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateSubjectActivity.m84280U4(this.f79310a, string2, jsonText, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: d6 */
    public final void m84323d6() {
        final String string = this.f78518a.getText().toString();
        final String string2 = this.f78519b.getText().toString();
        if (C26117w.m106865q(string)) {
            C6518a.m23606k(this, "请输入专题名称").m23623s();
        } else {
            m84305z5(this, this.f78528k).observe(this, new Observer() { // from class: com.chaoxing.mobile.resource.ui.n
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    CreateSubjectActivity.m84286a5(this.f79314a, string2, string, (String) obj);
                }
            });
        }
    }

    /* renamed from: R5 */
    private void m84277R5() {
        C8162a.m31301a(getCurrentFocus());
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m84278T4(CreateSubjectActivity createSubjectActivity, String str, String str2, String str3, String str4) {
        createSubjectActivity.getClass();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        try {
            if (!C26117w.m106865q(str4)) {
                type.addFormDataPart("coverLandUrl", str4);
            }
            if (!C26117w.m106865q(str)) {
                type.addFormDataPart("teachers", str);
            }
            type.addFormDataPart(f78512K, str2);
            type.addFormDataPart("name", str3);
            type.addFormDataPart("type", "HB");
            type.addFormDataPart("specialType", "HB");
            type.addFormDataPart("isInterface", C40111a.f146200j);
            type.addFormDataPart("title ", createSubjectActivity.f78535r);
            type.addFormDataPart("opertaion", "instantSubject_note");
            createSubjectActivity.m84307C5(type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: U4 */
    public static /* synthetic */ void m84280U4(CreateSubjectActivity createSubjectActivity, String str, String str2, String str3, String str4) {
        createSubjectActivity.getClass();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        try {
            if (!C26117w.m106865q(str4)) {
                type.addFormDataPart("coverLandUrl", str4);
            }
            if (!C26117w.m106865q(str)) {
                type.addFormDataPart("teachers", str);
            }
            type.addFormDataPart(f78512K, str2);
            type.addFormDataPart("name", str3);
            type.addFormDataPart("type", "HB");
            type.addFormDataPart("specialType", "HB");
            type.addFormDataPart("isInterface", C40111a.f146200j);
            type.addFormDataPart("title", createSubjectActivity.f78535r);
            type.addFormDataPart("cfid", createSubjectActivity.f78533p);
            type.addFormDataPart("opertaion", "instantSubject_collection");
            createSubjectActivity.m84307C5(type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V5 */
    public void m84281V5() {
        AlbumSelector.m27593c().m27601d(0).m27604g(1).m27598a(CropConfig.create(true).setSupportSettingSize(false).setAspectRatioX(f78513L).setAspectRatioY(f78514M)).m27606i(AlbumSelector.UriMode.MEDIA).m27609l(this, 30466);
    }

    /* renamed from: W4 */
    public static /* synthetic */ void m84282W4(CreateSubjectActivity createSubjectActivity, String str, String str2, String str3, String str4) {
        createSubjectActivity.getClass();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        try {
            if (!C26117w.m106865q(str4)) {
                type.addFormDataPart("coverLandUrl", str4);
            }
            if (!C26117w.m106865q(str)) {
                type.addFormDataPart("teachers", str);
            }
            type.addFormDataPart(f78512K, str2);
            type.addFormDataPart("name", str3);
            type.addFormDataPart("type", "HB");
            type.addFormDataPart("specialType", "HB");
            type.addFormDataPart("isInterface", C40111a.f146200j);
            type.addFormDataPart("title", createSubjectActivity.f78535r);
            type.addFormDataPart("cfid", createSubjectActivity.f78533p);
            type.addFormDataPart("opertaion", "instantSubject_selfbuilt");
            createSubjectActivity.m84307C5(type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X4 */
    public static /* synthetic */ void m84284X4(CreateSubjectActivity createSubjectActivity, String str, String str2, String str3, String str4) {
        createSubjectActivity.getClass();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        try {
            if (!C26117w.m106865q(str4)) {
                type.addFormDataPart("coverLandUrl", str4);
            }
            if (!C26117w.m106865q(str)) {
                type.addFormDataPart("teachers", str);
            }
            type.addFormDataPart(f78512K, str2);
            type.addFormDataPart("name", str3);
            type.addFormDataPart("type", "HB");
            type.addFormDataPart("specialType", "HB");
            type.addFormDataPart("isInterface", C40111a.f146200j);
            if (!C26117w.m106865q(createSubjectActivity.f78535r)) {
                type.addFormDataPart("title ", createSubjectActivity.f78535r);
            }
            type.addFormDataPart("opertaion", "instantSubject_note");
            createSubjectActivity.m84308E5(type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y5 */
    public void m84285Y5() {
        m84277R5();
        int i11 = this.f78532o;
        if (i11 == 30720) {
            m84323d6();
            return;
        }
        if (i11 == 30721) {
            m84312J5();
            return;
        }
        if (i11 == 30723) {
            m84313K5();
        } else if (!C26117w.m106867s(this.f78537t)) {
            m84320a6(this.f78537t);
        } else {
            m84310H5();
        }
    }

    /* renamed from: a5 */
    public static /* synthetic */ void m84286a5(CreateSubjectActivity createSubjectActivity, String str, String str2, String str3) {
        createSubjectActivity.getClass();
        MultipartBody.Builder type = new MultipartBody.Builder().setType(MultipartBody.FORM);
        try {
            if (!C26117w.m106865q(str3)) {
                type.addFormDataPart("coverLandUrl", str3);
            }
            if (!C26117w.m106865q(str)) {
                type.addFormDataPart("teachers", str);
            }
            type.addFormDataPart("cfid", createSubjectActivity.f78533p);
            type.addFormDataPart("name", str2);
            type.addFormDataPart("type", "ZT");
            type.addFormDataPart("specialType", "ZT");
            type.addFormDataPart("isInterface", C40111a.f146200j);
            type.addFormDataPart("opertaion", "createSubject");
            createSubjectActivity.m84307C5(type.build());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: J5 */
    public final void m84312J5() {
        new Thread(new RunnableC21365n(getApplicationContext())).start();
    }

    /* renamed from: K5 */
    public final void m84313K5() {
        new Thread(new RunnableC21364m(getApplicationContext())).start();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e6 */
    public final void m84324e6(final Resource resource, final String resinfo, String folderId) {
        String uid = AccountManager.m97946E().m97969F().getUid();
        String puid = AccountManager.m97946E().m97969F().getPuid();
        AccountManager.m97946E().m97969F().getFid();
        C37773j.m155402w(this);
        new C21357f(resource, uid, puid, folderId, resinfo).start();
    }

    @Override // com.chaoxing.library.app.BaseActivity, android.app.Activity
    public void finish() {
        m84277R5();
        super.finish();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        JCameraResult jCameraResult;
        List<Uri> imageUris;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 30465) {
            if (data != null && (jCameraResult = (JCameraResult) data.getParcelableExtra("data")) != null && jCameraResult.getOptMode() == 1 && (imageUris = jCameraResult.getImageUris()) != null && !imageUris.isEmpty()) {
                m84318X5(imageUris.get(0));
                return;
            }
            return;
        }
        if (requestCode == 30466 && resultCode == -1 && data != null) {
            AlbumResult albumResultM27595e = AlbumSelector.m27595e(data);
            if (!albumResultM27595e.getSelectedList().isEmpty()) {
                m84318X5(albumResultM27595e.getSelectedList().get(0));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.cover || id2 == C8207R.id.iv_cover) {
            m84277R5();
            m84279T5();
        } else if (id2 == C8207R.id.iv_delete) {
            this.f78518a.setText("");
        } else if (id2 == C8207R.id.iv_delete_teacher) {
            this.f78519b.setText("");
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_subject);
        this.f78531n = new C38876c(this);
        this.f78536s = (CreateSubjectViewModel) new ViewModelProvider(this).get(CreateSubjectViewModel.class);
        Intent intent = getIntent();
        if (intent != null) {
            this.f78532o = intent.getIntExtra("type", f78502A);
            this.f78533p = intent.getStringExtra("folderId");
            this.f78534q = intent.getStringExtra("folderResId");
            this.f78535r = intent.getStringExtra("title");
            this.f78537t = intent.getStringExtra(f78512K);
        }
        if (C26117w.m106865q(this.f78533p)) {
            this.f78533p = "-1";
        }
        initView();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    /* renamed from: y5 */
    public final void m84325y5(Resource resource, String mFolderId) {
        C10412t.m39772a(this).m39777f(this, resource, mFolderId, new C21355d());
    }
}
