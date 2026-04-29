package com.chaoxing.mobile.editor;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.webkit.WebView;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.course.persistence.C11581i;
import com.chaoxing.mobile.fanya.MissionTask;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32518b;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class EditorForGroupTaskFragment extends EditorForHtmlFragment {

    /* renamed from: V1 */
    public String f41725V1;

    /* renamed from: W1 */
    public int f41726W1;

    /* renamed from: X1 */
    public MissionTask f41727X1;

    /* renamed from: Y1 */
    public boolean f41728Y1 = false;

    /* renamed from: Z1 */
    public boolean f41729Z1 = false;

    /* renamed from: a2 */
    public TextWatcher f41730a2 = new C12101a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForGroupTaskFragment$a */
    public class C12101a implements TextWatcher {
        public C12101a() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
            EditorForGroupTaskFragment.this.m46802yc(true);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            String strTrim = s11.toString().trim();
            if (!C26117w.m106865q(strTrim) && strTrim.length() >= 200) {
                C6518a.m23606k(EditorForGroupTaskFragment.this.getActivity(), "标题字数不能超过200字").m23623s();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForGroupTaskFragment$b */
    public class C12102b implements Observer<C32518b<Result>> {
        public C12102b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForGroupTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForGroupTaskFragment.this.m46786dc();
                EditorForGroupTaskFragment.this.m46726Ec(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditorForGroupTaskFragment.this.m46786dc();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.editor.EditorForGroupTaskFragment$c */
    public class C12103c implements Observer<C32518b<Result>> {
        public C12103c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                EditorForGroupTaskFragment.this.m46798tc();
                return;
            }
            if (apiResponse.m132376g()) {
                EditorForGroupTaskFragment.this.m46786dc();
                EditorForGroupTaskFragment.this.m46727Fc(apiResponse.f125855c);
            } else if (apiResponse.m132373d()) {
                EditorForGroupTaskFragment.this.m46786dc();
            }
        }
    }

    /* renamed from: Dc */
    public final WebViewerParams m46725Dc() throws UnsupportedEncodingException {
        WebViewerParams webViewerParams = new WebViewerParams();
        try {
            String strEncode = URLEncoder.encode("{nojob:true,nomenu:true}", "UTF-8");
            String string = new JSONObject().toString();
            webViewerParams.setUrl(String.format(C40267b.f146632v + "ananas/editor-inner.html?conf=%s&params=%s&t=%s", strEncode, string, System.currentTimeMillis() + ""));
            webViewerParams.setTitle(getContext().getString(C8207R.string.group_mission));
            webViewerParams.setUseClientTool(1);
            return webViewerParams;
        } catch (Exception e11) {
            e11.printStackTrace();
            return webViewerParams;
        }
    }

    /* renamed from: Ec */
    public final void m46726Ec(Result result) {
        if (result == null) {
            C6518a.m23606k(getContext(), "获取任务出错").m23623s();
            return;
        }
        if (result.getStatus() != 1) {
            String message = result.getMessage();
            C6518a.m23606k(getContext(), C26117w.m106865q(message) ? "获取任务出错" : message).m23623s();
        } else {
            this.f41727X1 = (MissionTask) result.getData();
            m46729Hc();
            this.f41729Z1 = true;
        }
    }

    /* renamed from: Gc */
    public final void m46728Gc() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("nojob", true);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("image");
            jSONArray.put("camera");
            jSONArray.put("audio");
            jSONArray.put("video");
            jSONArray.put("cloud");
            jSONArray.put("file");
            jSONArray.put("note");
            jSONArray.put("chapter");
            jSONObject.put("tools", jSONArray);
            this.f41773x1 = m46795pc(jSONObject.optString("tools"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Hc */
    public final void m46729Hc() {
        if (this.f41729Z1 && this.f41728Y1) {
            MissionTask missionTask = this.f41727X1;
            if (missionTask != null) {
                if (!C26117w.m106865q(missionTask.getTitle())) {
                    this.f41762m1.setText(this.f41727X1.getTitle());
                    EditText editText = this.f41762m1;
                    editText.setSelection(editText.getText().length());
                    this.f41762m1.setFocusable(true);
                }
                if (!C26117w.m106865q(this.f41727X1.getContent())) {
                    this.f41760k1.m30362D(this.f41727X1.getContent());
                }
            }
            m46802yc(true);
            m46786dc();
        }
        this.f41760k1.m30379q(getContext().getResources().getString(C8207R.string.mission_introduce));
    }

    /* renamed from: Ic */
    public final void m46730Ic() {
        C11581i.m44492c().m44493b(C21883s.m86735J4(this.f41725V1)).observe(this, new C12102b());
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment
    /* renamed from: qc */
    public void mo46733qc(String attachments, String content) {
        if (content == null) {
            content = "";
        }
        m46731Jc(this.f41762m1.getText().toString().trim(), content);
    }

    /* renamed from: Fc */
    public final void m46727Fc(Result result) {
        m46786dc();
        if (result.getStatus() == 1) {
            getActivity().finish();
            return;
        }
        String message = result.getMessage();
        if (C26117w.m106865q(message)) {
            message = "保存任务出错";
        }
        C6518a.m23606k(getContext(), message).m23623s();
    }

    /* renamed from: Jc */
    public final void m46731Jc(String title, String content) {
        try {
            String strM86622Bb = C21883s.m86622Bb();
            HashMap<String, Object> map = new HashMap<>();
            map.put("key", this.f41725V1);
            map.put("title", title);
            map.put("content", content);
            C11581i.m44492c().m44499i(strM86622Bb, map).observe(this, new C12103c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment
    /* renamed from: fc */
    public void mo46732fc() {
        m46728Gc();
        super.mo46732fc();
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment, com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        this.f41725V1 = arguments.getString("key", "");
        this.f41726W1 = arguments.getInt("needLoad");
        this.f41762m1.setHint(getContext().getString(C8207R.string.group_mission_introduce));
        this.f41762m1.addTextChangedListener(this.f41730a2);
        this.f41762m1.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200)});
        m46802yc(false);
        if (this.f41726W1 == 1) {
            m46730Ic();
        }
    }

    @Override // com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment, com.chaoxing.mobile.app.BaseFragment2, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        getArguments().putParcelable("webViewerParams", m46725Dc());
    }

    @Override // com.chaoxing.mobile.editor.EditorForHtmlFragment, com.chaoxing.mobile.webapp.p260ui.WebAppViewerFragment
    /* renamed from: ya */
    public void mo46330ya(WebView view, String url) {
        super.mo46330ya(view, url);
        this.f41728Y1 = true;
        if (this.f41726W1 == 0) {
            this.f41760k1.m30379q(getContext().getResources().getString(C8207R.string.mission_introduce));
            m46802yc(true);
        } else {
            m46729Hc();
        }
    }
}
