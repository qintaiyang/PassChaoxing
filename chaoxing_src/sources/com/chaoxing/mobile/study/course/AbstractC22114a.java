package com.chaoxing.mobile.study.course;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.library.app.C8104e;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.course.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC22114a<T> extends AbstractC33340c<T> {

    /* renamed from: a */
    public C22115b f81574a;

    /* renamed from: b */
    public boolean f81575b;

    public AbstractC22114a(AppCompatActivity activity, InterfaceC22118e callback) {
        this(activity, activity, callback);
    }

    /* renamed from: c */
    public abstract T mo25639c(String json) throws IOException;

    public AbstractC22114a(Fragment fragment, InterfaceC22118e callback) {
        this(fragment.getContext(), fragment, callback);
    }

    public AbstractC22114a(LifecycleOwner owner, InterfaceC22118e callback) {
        this(C8104e.m30969l().m30979m(), owner, callback);
    }

    @Override // ge.AbstractC33340c
    /* renamed from: a */
    public T mo879a(ResponseBody responseBody) throws IOException {
        String strString = responseBody.string();
        if (this.f81575b) {
            try {
                this.f81574a.m88092c(strString);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return mo25639c(strString);
    }

    public AbstractC22114a(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
        this(context, owner, callback, false);
    }

    public AbstractC22114a(Context context, LifecycleOwner owner, InterfaceC22118e callback, boolean verify) {
        this.f81575b = verify;
        this.f81574a = new C22115b(context.getApplicationContext(), owner, callback);
    }
}
