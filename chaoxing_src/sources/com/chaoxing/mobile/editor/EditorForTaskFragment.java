package com.chaoxing.mobile.editor;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Card;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.Knowledge;
import com.chaoxing.libhtmleditor.bean.CloudInfo;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8722h0;
import com.chaoxing.mobile.chat.manager.C8751n;
import com.chaoxing.mobile.course.persistence.C11581i;
import com.chaoxing.mobile.fanya.GroupActiveData;
import com.chaoxing.mobile.fanya.MissionTask;
import com.chaoxing.mobile.forward.ForwardParams;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p963tb.C40267b;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditorForTaskFragment extends EditorForHtmlFragment {

    /* renamed from: n2 */
    public static final int f41803n2 = 34928;

    /* renamed from: o2 */
    public static final int f41804o2 = 0;

    /* renamed from: p2 */
    public static final int f41805p2 = 1;

    /* renamed from: q2 */
    public static final int f41806q2 = 2;

    /* renamed from: r2 */
    public static final int f41807r2 = 3;

    /* renamed from: W1 */
    public String f41809W1;

    /* renamed from: X1 */
    public String f41810X1;

    /* renamed from: Y1 */
    public int f41811Y1;

    /* renamed from: Z1 */
    public String f41812Z1;

    /* renamed from: a2 */
    public int f41813a2;

    /* renamed from: b2 */
    public int f41814b2;

    /* renamed from: d2 */
    public MissionTask f41816d2;

    /* renamed from: e2 */
    public int f41817e2;

    /* renamed from: f2 */
    public String f41818f2;

    /* renamed from: g2 */
    public ForwardParams f41819g2;

    /* renamed from: j2 */
    public String f41822j2;

    /* renamed from: V1 */
    public String f41808V1 = "";

    /* renamed from: c2 */
    public String f41815c2 = "";

    /* renamed from: h2 */
    public List<Attachment> f41820h2 = new ArrayList();

    /* renamed from: i2 */
    public Handler f41821i2 = new Handler();

    /* renamed from: k2 */
    public boolean f41823k2 = false;

    /* renamed from: l2 */
    public TextWatcher f41824l2 = new C12136k();

    /* renamed from: m2 */
    public boolean f41825m2 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$a */
    public class C12126a implements Observer<C32518b<Result>> {
        public C12126a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForTaskFragment.this.m46786dc();
                EditorForTaskFragment.this.m46822Oc(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditorForTaskFragment.this.m46786dc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$b */
    public class C12127b implements Observer<C32518b<Result>> {
        public C12127b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForTaskFragment.this.m46786dc();
                EditorForTaskFragment.this.m46819Lc(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditorForTaskFragment.this.m46786dc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$c */
    public class C12128c implements Observer<C32518b<Result>> {
        public C12128c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForTaskFragment.this.m46786dc();
                EditorForTaskFragment.this.m46821Nc(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditorForTaskFragment.this.m46786dc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$d */
    public class DialogInterfaceOnClickListenerC12129d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12129d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$e */
    public class DialogInterfaceOnClickListenerC12130e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ String f41830a;

        /* renamed from: b */
        public final /* synthetic */ String f41831b;

        public DialogInterfaceOnClickListenerC12130e(final String val$content, final String val$codes) {
            this.f41830a = val$content;
            this.f41831b = val$codes;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EditorForTaskFragment.this.m46827Uc(this.f41830a, this.f41831b, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$f */
    public class C12131f extends C2815a<ArrayList<Attachment>> {
        public C12131f() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$g */
    public class RunnableC12132g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$finalContent;

        public RunnableC12132g(final String val$finalContent) {
            this.val$finalContent = val$finalContent;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            EditorForTaskFragment.this.f41760k1.m30362D(this.val$finalContent);
            EditorForTaskFragment editorForTaskFragment = EditorForTaskFragment.this;
            editorForTaskFragment.f41760k1.m30379q(editorForTaskFragment.getResources().getString(C8207R.string.mission_introduce));
            EditorForTaskFragment.this.m46786dc();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$h */
    public class C12133h extends TimerTask {
        public C12133h() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C26119y.m106951u0(EditorForTaskFragment.this.f86062i, EditorForTaskFragment.this.f41762m1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$i */
    public class C12134i extends C2815a<ArrayList<Attachment>> {
        public C12134i() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$j */
    public class C12135j extends TimerTask {
        public C12135j() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C26119y.m106951u0(EditorForTaskFragment.this.f86062i, EditorForTaskFragment.this.f41762m1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$k */
    public class C12136k implements TextWatcher {
        public C12136k() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            EditorForTaskFragment.this.m46802yc(true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (!C26117w.m106865q(strTrim) && strTrim.length() >= 200) {
                C6518a.m23606k(EditorForTaskFragment.this.getActivity(), "标题字数不能超过200字").m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$l */
    public class RunnableC12137l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12137l(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30385w(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$m */
    public class RunnableC12138m implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12138m(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30377o(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$n */
    public class RunnableC12139n implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12139n(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30384v(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$o */
    public class RunnableC12140o implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12140o(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30376n(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$p */
    public class RunnableC12141p implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12141p(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30375m(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$q */
    public class RunnableC12142q implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$content;

        public RunnableC12142q(final String val$content) {
            this.val$content = val$content;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(EditorForTaskFragment.this.getContext())) {
                NBSRunnableInstrumentation.sufRunMethod(this);
            } else {
                EditorForTaskFragment.this.f41760k1.m30359A(this.val$content);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$r */
    public class DialogInterfaceOnClickListenerC12143r implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12143r() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            EditorForTaskFragment.this.m46802yc(true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForTaskFragment$s */
    public class C12144s implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ String f41837a;

        /* renamed from: b */
        public final /* synthetic */ String f41838b;

        public C12144s(final String val$content, final String val$codes) {
            this.f41837a = val$content;
            this.f41838b = val$codes;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForTaskFragment.this.m46786dc();
                EditorForTaskFragment.this.m46820Mc(apiResponse.f125855c, this.f41837a, this.f41838b);
            } else if (apiResponse.m132373d()) {
                EditorForTaskFragment.this.m46786dc();
            }
        }
    }

    /* renamed from: Mc */
    public final void m46820Mc(Result result, final String content, final String codes) {
        m46802yc(true);
        if (result != null) {
            if (result.getStatus() != 1) {
                C6518a.m23606k(getContext(), result.getMessage()).m23623s();
                return;
            }
            WebViewerUtil.m93623c().m93629h(1);
            GroupActiveData groupActiveData = (GroupActiveData) result.getData();
            if (groupActiveData == null || groupActiveData.getStatus() != 2) {
                m46828Vc(result);
                WebViewerUtil.m93623c().m93629h(1);
                C6518a.m23606k(getContext(), groupActiveData.getMessage()).m23623s();
                getActivity().setResult(-1);
                getActivity().finish();
                return;
            }
            CustomerDialog customerDialog = new CustomerDialog(getContext());
            customerDialog.m24879v(groupActiveData.getMessage());
            customerDialog.m24864I(getResources().getString(C8207R.string.cancel), new DialogInterfaceOnClickListenerC12129d());
            customerDialog.m24869N(getResources().getString(C8207R.string.f26861ok), new DialogInterfaceOnClickListenerC12130e(content, codes));
            customerDialog.show();
        }
    }

    /* renamed from: Rc */
    public final void m46824Rc(int type, final String content) {
        if (type == 2) {
            this.f41821i2.postDelayed(new RunnableC12137l(content), 3000L);
            return;
        }
        if (type == 18) {
            this.f41821i2.postDelayed(new RunnableC12138m(content), 3000L);
            return;
        }
        if (type == 3 || type == 6 || type == 4) {
            this.f41821i2.postDelayed(new RunnableC12139n(content), 3000L);
            return;
        }
        if (type == 17) {
            this.f41821i2.postDelayed(new RunnableC12140o(content), 3000L);
        } else if (type == 26) {
            this.f41821i2.postDelayed(new RunnableC12141p(content), 3000L);
        } else if (type == 29) {
            this.f41821i2.postDelayed(new RunnableC12142q(content), 3000L);
        }
    }

    /* renamed from: Kc */
    private WebViewerParams m46815Kc() throws UnsupportedEncodingException {
        WebViewerParams webViewerParams = new WebViewerParams();
        try {
            this.f41808V1 = "{nojob:true,nomenu:true}";
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("courseid", this.f41809W1);
            jSONObject.put("classid", 0);
            jSONObject.put("knowledgeid", 0);
            String string = jSONObject.toString();
            String strEncode = URLEncoder.encode(this.f41808V1, "UTF-8");
            String strEncode2 = URLEncoder.encode(string, "UTF-8");
            webViewerParams.setUrl(String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, strEncode2, System.currentTimeMillis() + ""));
            int i11 = this.f41817e2;
            if (i11 == 0 || i11 == 2 || i11 == 3) {
                webViewerParams.setTitle(getContext().getString(C8207R.string.group_mission));
            } else {
                webViewerParams.setTitle(getContext().getString(C8207R.string.submit_group_mission));
            }
            webViewerParams.setUseClientTool(1);
            return webViewerParams;
        } catch (UnsupportedEncodingException e11) {
            e11.printStackTrace();
            return webViewerParams;
        } catch (JSONException e12) {
            e12.printStackTrace();
            return webViewerParams;
        }
    }

    /* renamed from: Pc */
    private void m46816Pc() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f41817e2 == 1) {
                jSONObject.put("nojob", true);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("image");
                jSONArray.put("camera");
                jSONArray.put("audio");
                jSONArray.put("cloud");
                jSONArray.put("file");
                jSONArray.put("note");
                jSONArray.put("chapter");
                jSONObject.put("tools", jSONArray);
                this.f41808V1 = jSONObject.toString();
            } else {
                jSONObject.put("nojob", true);
                JSONArray jSONArray2 = new JSONArray();
                jSONArray2.put("image");
                jSONArray2.put("camera");
                jSONArray2.put("audio");
                jSONArray2.put("cloud");
                jSONArray2.put("file");
                jSONArray2.put("note");
                jSONArray2.put("chapter");
                jSONObject.put("tools", jSONArray2);
                this.f41808V1 = jSONObject.toString();
            }
            this.f41773x1 = m46795pc(jSONObject.optString("tools"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Ic */
    public final String m46817Ic() {
        AttCourse att_course = this.f41820h2.get(0).getAtt_course();
        Course course = new Course();
        if (att_course != null) {
            course.imageurl = att_course.getforwardCourse().getCourse().getData().get(0).getImageurl();
            course.f23564id = att_course.getforwardCourse().getCourse().getData().get(0).getId();
            course.name = att_course.getforwardCourse().getCourse().getData().get(0).getName();
            course.teacherfactor = att_course.getforwardCourse().getCourse().getData().get(0).getTeacherfactor();
            Knowledge knowledge = new Knowledge();
            knowledge.label = att_course.getKnowledgeLabel();
            knowledge.f23564id = att_course.getKnowledgeId();
            knowledge.name = att_course.getKnowledgeLabel();
            ArrayList arrayList = new ArrayList();
            Card card = new Card();
            card.f23564id = att_course.getCardId();
            arrayList.add(card);
            ArrayList arrayList2 = new ArrayList();
            knowledge.cardList = arrayList2;
            arrayList2.addAll(arrayList);
            course.chapterList.add(knowledge);
        }
        return C41243d.m166798a().m107913D(course);
    }

    /* renamed from: Jc */
    public final String m46818Jc() {
        ArrayList arrayList = new ArrayList();
        Iterator<Attachment> it = this.f41820h2.iterator();
        while (it.hasNext()) {
            AttCloudDiskFile att_clouddisk = it.next().getAtt_clouddisk();
            if (att_clouddisk != null) {
                CloudInfo cloudInfo = new CloudInfo();
                cloudInfo.name = att_clouddisk.getName();
                cloudInfo.size = att_clouddisk.getSize();
                cloudInfo.objectid = att_clouddisk.getFileId();
                arrayList.add(cloudInfo);
            }
        }
        return C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: Qc */
    public final void m46823Qc() {
        int attachmentType = this.f41820h2.get(0).getAttachmentType();
        if (attachmentType == 2 || attachmentType == 3 || attachmentType == 4 || attachmentType == 6 || attachmentType == 26 || attachmentType == 29) {
            m46824Rc(attachmentType, C41243d.m166798a().m107913D(this.f41820h2));
        } else if (attachmentType == 17) {
            m46824Rc(attachmentType, m46817Ic());
        } else {
            if (attachmentType != 18) {
                return;
            }
            m46824Rc(attachmentType, m46818Jc());
        }
    }

    /* renamed from: Tc */
    public final void m46826Tc(String aid) {
        C11581i.m44492c().m44496f(this.f41817e2 == 2 ? C40492a.m164634B(aid, 1) : C40492a.m164634B(aid, 0)).observe(this, new C12128c());
    }

    /* renamed from: Uc */
    public final void m46827Uc(String content, String codes, boolean forceSave) {
        String strTrim = this.f41762m1.getText().toString().trim();
        try {
            String strM164818p3 = C40492a.m164818p3();
            HashMap<String, Object> map = new HashMap<>();
            map.put("groupId", this.f41818f2);
            if (!C26117w.m106867s(strTrim)) {
                map.put("title", strTrim);
            }
            if (!C26117w.m106867s(this.f41812Z1)) {
                map.put("editVersion", this.f41812Z1);
            }
            if (!C26117w.m106867s(content)) {
                map.put("content", content);
            }
            if (!C26117w.m106867s(this.f41815c2)) {
                map.put("activeId", this.f41815c2);
            }
            if (forceSave) {
                map.put("forceSave", "1");
            }
            C11581i.m44492c().m44498h(strM164818p3, map).observe(this, new C12144s(content, codes));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Xc */
    public final void m46830Xc() {
        if (this.f41823k2) {
            this.f41762m1.setText(this.f41816d2.getTitle());
            this.f41760k1.m30362D(this.f41816d2.getContent());
            this.f41760k1.m30379q(getContext().getResources().getString(C8207R.string.mission_introduce));
            m46786dc();
            EditText editText = this.f41762m1;
            editText.setSelection(editText.getText().length());
            this.f41762m1.setFocusable(true);
            this.f41762m1.setFocusableInTouchMode(true);
            this.f41762m1.requestFocus();
            new Timer().schedule(new C12135j(), 300L);
        }
    }

    /* renamed from: Yc */
    public final void m46831Yc() {
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C("标题与内容不能同时为空");
        customerDialog.m24866K(getResources().getString(C8207R.string.common_dialog_know), new DialogInterfaceOnClickListenerC12143r());
        customerDialog.show();
    }

    /* renamed from: Zc */
    public final void m46832Zc(String content, String codes, String puid) {
        String strTrim = this.f41762m1.getText().toString().trim();
        try {
            String strM164648D3 = C40492a.m164648D3();
            HashMap<String, Object> map = new HashMap<>();
            map.put("stuId", this.f41818f2);
            if (!C26117w.m106867s(strTrim)) {
                map.put("title", strTrim);
            }
            if (!C26117w.m106867s(content)) {
                map.put("content", content);
            }
            if (!C26117w.m106867s(this.f41808V1)) {
                map.put("config", this.f41808V1);
            }
            C11581i.m44492c().m44500j(strM164648D3, map).observe(this, new C12126a());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: bd */
    public final void m46834bd(String contents, String codes) {
        String puid;
        int i11 = this.f41813a2;
        if (i11 == 0 || i11 == 3) {
            puid = AccountManager.m97946E().m97969F().getPuid();
        } else if (i11 == 1) {
            if (this.f41817e2 != 3) {
                this.f41810X1 = this.f41816d2.getClassId();
            }
            this.f41809W1 = this.f41816d2.getCourseId();
            puid = this.f41816d2.getPuid();
        } else {
            puid = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strTrim = this.f41762m1.getText().toString().trim();
        int i12 = this.f41817e2;
        if (i12 == 0) {
            if (this.f41813a2 != 1) {
                linkedHashMap.put("courseId", this.f41809W1);
                linkedHashMap.put("puid", puid);
                linkedHashMap.put("classId", this.f41810X1);
                linkedHashMap.put("title", strTrim);
                linkedHashMap.put("content", contents);
                linkedHashMap.put("configs", this.f41808V1);
                linkedHashMap.put("codes", codes);
                linkedHashMap.put("aid", this.f41815c2);
            } else if (this.f41814b2 == 1) {
                linkedHashMap.put("courseId", this.f41809W1);
                linkedHashMap.put("puid", puid);
                linkedHashMap.put("classId", this.f41810X1);
                linkedHashMap.put("title", strTrim);
                linkedHashMap.put("content", contents);
                linkedHashMap.put("configs", this.f41808V1);
                linkedHashMap.put("codes", codes);
                linkedHashMap.put("aid", this.f41815c2);
                linkedHashMap.put("activeLibraryOrNotBegin", "2");
            } else {
                linkedHashMap.put("courseId", this.f41809W1);
                linkedHashMap.put("puid", puid);
                linkedHashMap.put("classId", this.f41810X1);
                linkedHashMap.put("title", strTrim);
                linkedHashMap.put("content", contents);
                linkedHashMap.put("configs", this.f41808V1);
                linkedHashMap.put("codes", codes);
                linkedHashMap.put("aid", this.f41815c2);
                linkedHashMap.put("activeLibraryOrNotBegin", "0");
            }
        } else if (i12 == 2 || i12 == 3) {
            linkedHashMap.put("courseId", this.f41809W1);
            linkedHashMap.put("puid", puid);
            linkedHashMap.put("classId", this.f41810X1);
            linkedHashMap.put("title", strTrim);
            linkedHashMap.put("content", contents);
            linkedHashMap.put("configs", this.f41808V1);
            linkedHashMap.put("codes", codes);
            linkedHashMap.put("aid", this.f41815c2);
            linkedHashMap.put("isclone", "1");
            linkedHashMap.put("activeLibraryOrNotBegin", "1");
        }
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(this.f41813a2 == 1 ? C40492a.m164643C3() : C40492a.m164638B3());
        webViewerParams.setUseClientTool(1);
        webViewerParams.setToolbarType(2);
        webViewerParams.setPostFields(linkedHashMap);
        Intent intent = new Intent(getActivity(), (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        startActivityForResult(intent, f41803n2);
    }

    /* renamed from: Lc */
    public final void m46819Lc(Result result) {
        String title;
        if (result.getStatus() == 1) {
            MissionTask missionTask = (MissionTask) result.getData();
            this.f41816d2 = missionTask;
            this.f41812Z1 = missionTask.getCurrentVersion();
            MissionTask missionTask2 = this.f41816d2;
            String content = "";
            if (missionTask2 == null || C26117w.m106865q(missionTask2.getTitle())) {
                title = "";
            } else {
                title = this.f41816d2.getTitle();
            }
            MissionTask missionTask3 = this.f41816d2;
            if (missionTask3 != null && !C26117w.m106865q(missionTask3.getContent())) {
                content = this.f41816d2.getContent();
            }
            this.f41762m1.setText(title);
            this.f41762m1.postDelayed(new RunnableC12132g(content), 3000L);
            EditText editText = this.f41762m1;
            editText.setSelection(editText.getText().length());
            this.f41762m1.setFocusable(true);
            this.f41762m1.setFocusableInTouchMode(true);
            this.f41762m1.requestFocus();
            new Timer().schedule(new C12133h(), 800L);
            return;
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "加载失败";
        }
        C6518a.m23606k(this.f86062i, message).m23623s();
    }

    /* renamed from: Nc */
    public final void m46821Nc(Result result) {
        if (result.getStatus() == 1) {
            this.f41816d2 = (MissionTask) result.getData();
            m46830Xc();
        } else {
            String message = result.getMessage();
            if (C26117w.m106865q(message)) {
                message = "加载失败";
            }
            C6518a.m23606k(this.f86062i, message).m23623s();
        }
    }

    /* renamed from: Oc */
    public final void m46822Oc(Result result) {
        m46786dc();
        if (result.getStatus() == 1) {
            m46829Wc(result);
            C6518a.m23606k(this.f86062i, result.getMessage()).m23623s();
            getActivity().setResult(-1);
            getActivity().finish();
            return;
        }
        C6518a.m23606k(this.f86062i, result.getMessage()).m23623s();
        m46802yc(true);
    }

    /* renamed from: Sc */
    public final void m46825Sc(String stuId) {
        C11581i.m44492c().m44494d(this.f41811Y1, stuId).observe(this, new C12127b());
    }

    /* renamed from: Vc */
    public final void m46828Vc(Result result) {
        ChatCourseInfo chatCourseInfo;
        try {
            if (!C26117w.m106867s(result.getRawData())) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(result.getRawData()).optJSONObject("data").optJSONObject("chatData");
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optJSONArray("message").toString(), new C12131f().m2969g());
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("openChatView", true);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("courseChatInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), ChatCourseInfo.class);
                } else {
                    chatCourseInfo = null;
                }
                String chatid = "";
                if (chatCourseInfo != null && !C26117w.m106865q(chatCourseInfo.getChatid())) {
                    chatid = chatCourseInfo.getChatid();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AttChatCourse att_chat_course = ((Attachment) it.next()).getAtt_chat_course();
                        if (att_chat_course != null && att_chat_course.getType() == 5) {
                            C8751n.m33614L(getActivity()).m33691x0(chatid, true, chatCourseInfo);
                        }
                    }
                }
                if (!zOptBoolean) {
                    new C8722h0(this.f86062i).m33446g(chatid, true, arrayList);
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Wc */
    public final void m46829Wc(Result result) {
        ChatCourseInfo chatCourseInfo;
        try {
            if (!C26117w.m106867s(result.getRawData())) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(result.getRawData()).optJSONObject("data");
                ArrayList arrayList = (ArrayList) C41243d.m166798a().m107936s(jSONObjectOptJSONObject.optJSONArray("message").toString(), new C12134i().m2969g());
                boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("openChatView", true);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("courseChatInfo");
                if (jSONObjectOptJSONObject2 != null) {
                    chatCourseInfo = (ChatCourseInfo) C41243d.m166798a().m107935r(jSONObjectOptJSONObject2.toString(), ChatCourseInfo.class);
                } else {
                    chatCourseInfo = null;
                }
                String chatid = "";
                if (chatCourseInfo != null && !C26117w.m106865q(chatCourseInfo.getChatid())) {
                    chatid = chatCourseInfo.getChatid();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        AttChatCourse att_chat_course = ((Attachment) it.next()).getAtt_chat_course();
                        if (att_chat_course != null && att_chat_course.getType() == 5) {
                            C8751n.m33614L(getActivity()).m33691x0(chatid, true, chatCourseInfo);
                        }
                    }
                }
                if (!zOptBoolean) {
                    new C8722h0(this.f86062i).m33446g(chatid, true, arrayList);
                }
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ad */
    public final void m46833ad(final String content, final String codes) {
        String puid = AccountManager.m97946E().m97969F().getPuid();
        if (this.f41811Y1 == 1) {
            m46827Uc(content, codes, this.f41825m2);
        } else {
            m46832Zc(content, codes, puid);
        }
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment
    /* renamed from: fc */
    public void mo46732fc() {
        m46816Pc();
        super.mo46732fc();
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment, com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41808V1 = (String) arguments.get("conf");
        }
        int i11 = this.f41817e2;
        if (i11 != 0 && i11 != 2 && i11 != 3) {
            this.f41761l1.setActionText("提交");
            if (this.f41813a2 == 1) {
                m46825Sc(this.f41818f2);
            }
        } else {
            this.f41761l1.setActionText("下一步");
            int i12 = this.f41813a2;
            if (i12 == 1) {
                m46826Tc(this.f41815c2);
            } else if (i12 == 3) {
                m46823Qc();
            }
        }
        super.onActivityCreated(savedInstanceState);
        if (this.f41817e2 == 0) {
            this.f41762m1.setHint(getContext().getString(C8207R.string.group_mission_introduce));
        } else {
            this.f41762m1.setHint("请输入标题");
        }
        this.f41762m1.addTextChangedListener(this.f41824l2);
        this.f41762m1.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200)});
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment, com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws IllegalArgumentException {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 34928) {
            if (resultCode == -1) {
                getActivity().setResult(-1);
                getActivity().finish();
            } else {
                m46802yc(true);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f41817e2 = arguments.getInt("from");
            this.f41809W1 = (String) arguments.get("courseId");
            this.f41810X1 = (String) arguments.get("classId");
            int i11 = arguments.getInt("mode");
            this.f41813a2 = i11;
            if (this.f41817e2 == 1) {
                this.f41818f2 = (String) arguments.get("stuId");
                this.f41815c2 = (String) arguments.get("aid");
                this.f41811Y1 = arguments.getInt("groupActive");
            } else if (i11 == 1) {
                this.f41815c2 = (String) arguments.get("aid");
                this.f41814b2 = arguments.getInt("editType");
            } else if (i11 == 3) {
                ForwardParams forwardParams = (ForwardParams) arguments.get("forwardParams");
                this.f41819g2 = forwardParams;
                this.f41820h2 = forwardParams.getAttachmentList();
            }
            arguments.putParcelable("webViewerParams", m46815Kc());
        }
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment
    /* renamed from: qc */
    public void mo46733qc(String codes, String content) {
        C8162a.m31301a(getActivity().getCurrentFocus());
        if (C26117w.m106865q(this.f41762m1.getText().toString().trim()) && C26117w.m106867s(content)) {
            m46831Yc();
            return;
        }
        int i11 = this.f41817e2;
        if (i11 != 0 && i11 != 2 && i11 != 3) {
            m46833ad(content, codes);
        } else {
            m46834bd(content, codes);
        }
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment, com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        super.mo46330ya(view, url);
        this.f41760k1.m30379q(getResources().getString(C8207R.string.mission_introduce));
        this.f41823k2 = true;
        if (this.f41816d2 != null) {
            m46830Xc();
        }
    }
}
