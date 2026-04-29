package com.chaoxing.mobile.webapp.jsprotocal.course;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.aphone.view.DialogC7400c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.data.DataModel;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.p229ui.CreateClassActivity;
import com.chaoxing.mobile.resource.CourseQrCode;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import com.fanzhou.util.C26117w;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_SHOW_CUSTOMER_DIALOG")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.k0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22997k0 extends AbstractC22898a {

    /* renamed from: o */
    public static final int f84872o = 37640;

    /* renamed from: k */
    public Activity f84873k;

    /* renamed from: l */
    public Clazz f84874l;

    /* renamed from: m */
    public int f84875m;

    /* renamed from: n */
    public DialogC7400c f84876n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.k0$a */
    public class a implements Observer<Clazz> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz == null) {
                return;
            }
            C22997k0.this.f84874l = clazz;
            C22997k0 c22997k0 = C22997k0.this;
            c22997k0.m92281M(c22997k0.f84874l);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.k0$b */
    public class b implements Observer<C32518b<DataModel<CourseQrCode>>> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f84878a;

        public b(final Clazz val$clazz) {
            this.f84878a = val$clazz;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<DataModel<CourseQrCode>> apiResponse) {
            if (!apiResponse.m132375f()) {
                if (apiResponse.m132376g()) {
                    DataModel<CourseQrCode> dataModel = apiResponse.f125855c;
                    if (dataModel != null) {
                        C22997k0.this.m92282O(this.f84878a.course, dataModel.getData());
                        return;
                    }
                    return;
                }
                apiResponse.m132373d();
            }
        }
    }

    /* renamed from: K */
    public final void m92279K(String name, Course course, Clazz clazz) {
        Intent intent = new Intent(this.f84873k, (Class<?>) CreateClassActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("courseid", course.f23564id);
        bundle.putString("clazzid", clazz.f23564id);
        bundle.putString("clazzname", clazz.name);
        bundle.putString("title", this.f84873k.getString(C8207R.string.teacher_class_name));
        intent.putExtras(bundle);
        m91904D(intent, f84872o);
    }

    /* renamed from: L */
    public final void m92280L(String clazzId) {
        C6932e.m25624f(this.f84873k, clazzId, m91910k(), new a());
    }

    /* renamed from: M */
    public final void m92281M(Clazz clazz) {
        ((InterfaceC37478d) new C33346i().m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154055A(clazz.courseid, clazz.f23564id, "").observe(m91910k(), new b(clazz));
    }

    /* renamed from: O */
    public final void m92282O(Course course, CourseQrCode qrCode) {
        if (qrCode != null) {
            DialogC7400c dialogC7400c = this.f84876n;
            if (dialogC7400c != null && !dialogC7400c.isShowing()) {
                this.f84876n.m27495y(this.f84874l.f23564id);
                this.f84876n.m27494x(this.f84874l.name);
                this.f84876n.show();
                return;
            }
            DialogC7400c dialogC7400c2 = new DialogC7400c(this.f84873k);
            this.f84876n = dialogC7400c2;
            dialogC7400c2.m27486p(qrCode);
            this.f84876n.m27495y(this.f84874l.f23564id);
            this.f84876n.m27494x(this.f84874l.name);
            this.f84876n.m27479A(course.name);
            this.f84876n.m27496z(course);
            this.f84876n.m27482D(this.f84875m != 1);
            this.f84876n.show();
        }
    }

    public C22997k0(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84873k = activity;
    }

    /* renamed from: N */
    private CourseQrCode m92277N(String rawData) {
        if (C26117w.m106865q(rawData)) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(rawData).optJSONArray("data");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return (CourseQrCode) C41243d.m166798a().m107935r(jSONArrayOptJSONArray.get(0).toString(), CourseQrCode.class);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: P */
    private void m92278P(String value) {
        try {
            if (!C26117w.m106867s(value)) {
                JSONObject jSONObject = new JSONObject(value);
                int iOptInt = jSONObject.optInt("type");
                this.f84875m = iOptInt;
                if (iOptInt == 1) {
                    m92280L(jSONObject.optJSONObject("data").optString("clazzId"));
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    /* renamed from: a */
    public void mo88545a(int requestCode, int resultCode, Intent data) {
        super.mo88545a(requestCode, resultCode, data);
        if (requestCode == 37640 && resultCode == -1 && data != null) {
            String stringExtra = data.getStringExtra("clazzid");
            String stringExtra2 = data.getStringExtra("clazzid");
            if (!C26117w.m106867s(stringExtra2) && C26117w.m106852d(stringExtra, this.f84874l.f23564id)) {
                Clazz clazz = this.f84874l;
                clazz.name = stringExtra2;
                this.f84876n.m27495y(clazz.f23564id);
                this.f84876n.m27494x(this.f84874l.name);
            }
        }
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92278P(value);
    }
}
