package com.chaoxing.mobile.webapp.jsprotocal.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.Observer;
import com.chaoxing.android.scan.C6475c;
import com.chaoxing.android.scan.ScanOptions;
import com.chaoxing.android.scan.ScanResult;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.chaoxing.mobile.webapp.p260ui.WebAppWebViewer;
import com.chaoxing.study.course.scanner.C24568c;
import com.chaoxing.study.course.scanner.Option;
import com.chaoxing.study.course.scanner.OptionScan;
import com.chaoxing.study.course.scanner.Student;
import com.chaoxing.study.course.scanner.activity.ActivityQuestion;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = WebAppWebViewer.f86099C)
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.y0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22973y0 extends AbstractC22898a {

    /* renamed from: l */
    public static final int f84824l = 1;

    /* renamed from: k */
    public final Handler f84825k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.common.y0$a */
    public class a implements Observer<C24568c> {

        /* renamed from: a */
        public final /* synthetic */ int f84826a;

        public a(final int val$funTag) {
            this.f84826a = val$funTag;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C24568c result) {
            try {
                if (C22973y0.this.m91910k() == null || !C22973y0.this.m91910k().getViewLifecycleOwner().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.CREATED)) {
                    return;
                }
                if (result.f93535a != 1) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cancelFlag", 1);
                    C22973y0.this.m91916q(jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(CreateCourseActivity.f78417G, this.f84826a);
                JSONArray jSONArray = new JSONArray();
                for (Option option : result.f93537c) {
                    JSONObject jSONObject3 = new JSONObject();
                    Student student = (Student) option.cardholder;
                    jSONObject3.put("uid", student.getUid());
                    jSONObject3.put("codeNum", student.getCodeNum());
                    jSONObject3.put("rightAnswer", option.optionString);
                    jSONArray.put(jSONObject3);
                }
                jSONObject2.put("answers", jSONArray);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("message", jSONObject2);
                C22973y0.this.m91916q(jSONObject4.toString());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m92232H(String scannerJsonString) {
        JSONObject jSONObjectOptJSONObject;
        int iOptInt;
        int iOptInt2;
        try {
            jSONObjectOptJSONObject = new JSONObject(scannerJsonString).optJSONObject("multipleScanConfig");
        } catch (Exception e11) {
            e11.printStackTrace();
            jSONObjectOptJSONObject = null;
        }
        if (jSONObjectOptJSONObject != null) {
            int iOptInt3 = jSONObjectOptJSONObject.optInt(CreateCourseActivity.f78417G);
            if (iOptInt3 == 1) {
                try {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data");
                    if (jSONObjectOptJSONObject2 != null) {
                        ActivityQuestion activityQuestion = (ActivityQuestion) C40262a.m163448a(jSONObjectOptJSONObject2.toString(), ActivityQuestion.class);
                        OptionScan.m100433h(activityQuestion).m100444f(activityQuestion.getTitle()).m100442d(m91910k().getViewLifecycleOwner()).m100443e(m91910k().requireContext()).m100436e().observeForever(new a(iOptInt3));
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    e12.printStackTrace();
                    return;
                }
            }
            return;
        }
        if (!TextUtils.isEmpty(scannerJsonString)) {
            try {
                JSONObject jSONObject = new JSONObject(scannerJsonString);
                jSONObject.optString("manualInputTitle");
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("config");
                if (jSONObjectOptJSONObject3 != null) {
                    iOptInt = jSONObjectOptJSONObject3.optInt("inputUnable");
                    try {
                        jSONObjectOptJSONObject3.optInt("lightUnable");
                        iOptInt2 = jSONObjectOptJSONObject3.optInt("albumUnable");
                    } catch (JSONException e13) {
                        e = e13;
                        iOptInt2 = 1;
                        e.printStackTrace();
                        m91910k().startActivityForResult(C6475c.m23582a(m91910k().requireContext(), new ScanOptions.C6453b().m23463c(iOptInt != 1).m23462b(iOptInt2 != 1).m23461a()), 1);
                    }
                    try {
                        jSONObjectOptJSONObject3.optInt("cancleUnable");
                    } catch (JSONException e14) {
                        e = e14;
                        e.printStackTrace();
                        m91910k().startActivityForResult(C6475c.m23582a(m91910k().requireContext(), new ScanOptions.C6453b().m23463c(iOptInt != 1).m23462b(iOptInt2 != 1).m23461a()), 1);
                    }
                } else {
                    iOptInt = 1;
                    iOptInt2 = 1;
                }
            } catch (JSONException e15) {
                e = e15;
                iOptInt = 1;
            }
        }
        m91910k().startActivityForResult(C6475c.m23582a(m91910k().requireContext(), new ScanOptions.C6453b().m23463c(iOptInt != 1).m23462b(iOptInt2 != 1).m23461a()), 1);
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(final String value) {
        this.f84825k.post(new Runnable() { // from class: com.chaoxing.mobile.webapp.jsprotocal.common.x0
            @Override // java.lang.Runnable
            public final void run() {
                this.f84821a.m92232H(value);
            }
        });
    }

    public C22973y0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84825k = new Handler(Looper.getMainLooper());
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        ScanResult scanResult;
        ScanResult.Scan[] scanArr;
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1 && data != null) {
                scanResult = (ScanResult) data.getParcelableExtra("SCAN_RESULT");
            } else {
                scanResult = null;
            }
            if (scanResult != null && (scanArr = scanResult.scans) != null) {
                m91916q(String.format("{\"message\" : \"%s\"}", scanArr[0].content));
            } else {
                m91916q(String.format("{\"cancelFlag\" : \"%s\"}", 1));
            }
        }
    }
}
