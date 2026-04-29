package com.chaoxing.mobile.webapp.jsprotocal.course;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import be.C2947a;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.p246ui.CreateCourseActivity;
import com.chaoxing.mobile.webapp.Protocol;
import com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a;
import com.fanzhou.p295ui.WebClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Protocol(name = "CLIENT_CREATE_COURSE")
/* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22996k extends AbstractC22898a {

    /* renamed from: l */
    public static final int f84869l = 33795;

    /* renamed from: k */
    public Observer f84870k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.jsprotocal.course.k$a */
    public class a implements Observer<Resource> {
        public a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Resource resource) {
            if (resource != null) {
                C22996k.this.m91916q(C0133a.m642g(resource));
                C22996k.this.m92270J();
            }
        }
    }

    /* renamed from: I */
    private void m92269I(String value) {
        int iOptInt = 0;
        try {
            iOptInt = new JSONObject(value).optInt(CreateCourseActivity.f78417G, 0);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        m92271H(iOptInt);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m92270J() {
        if (C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class) != null) {
            C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class).removeObserver(this.f84870k);
        }
    }

    /* renamed from: H */
    public final void m92271H(int funTag) {
        Intent intent = new Intent(m91909j(), (Class<?>) CreateCourseActivity.class);
        intent.putExtra("mode", 30721);
        intent.putExtra(CreateCourseActivity.f78417G, funTag);
        intent.putExtra("folderId", "0");
        m91910k().startActivityForResult(intent, f84869l);
        if (C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class) != null) {
            C2947a.m4224h(CreateCourseActivity.f78425O, Resource.class).observe(m91910k(), this.f84870k);
        }
    }

    public C22996k(Activity activity, WebClient webClient) {
        super(activity, webClient);
        this.f84870k = new a();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void destory() {
        super.destory();
        m92270J();
    }

    @Override // com.chaoxing.mobile.webapp.jsprotocal.AbstractC22898a, com.chaoxing.mobile.webapp.jsprotocal.InterfaceC23018e
    public void execute(String value) {
        m92269I(value);
    }
}
