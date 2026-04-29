package com.chaoxing.webkit.layer;

import ae.C0133a;
import android.app.Application;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.webkit.layer.bean.AttDOMRect;
import com.chaoxing.webkit.layer.bean.AttDom;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.webkit.layer.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25073n {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.n$a */
    public class a extends C2815a<ArrayList<AttDom>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.n$b */
    public class b extends C2815a<ArrayList<AttDom>> {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.n$c */
    public class c extends C2815a<Attachment> {
    }

    /* renamed from: b */
    public static LiveData<List<AttDom>> m102750b(final String value) {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: com.chaoxing.webkit.layer.m
            @Override // java.lang.Runnable
            public final void run() {
                mutableLiveData.postValue(C25073n.m102752d(value));
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: d */
    public static List<AttDom> m102752d(String value) {
        ArrayList arrayList = new ArrayList();
        try {
            List<AttDom> list = (List) C0133a.m638c(value, new a().m2969g());
            if (list != null) {
                for (AttDom attDom : list) {
                    if (!C33960f.m137127c(attDom.getAttStr())) {
                        attDom.setDomBounds(m102751c(attDom.getDomBounds()));
                        attDom.setAttachment(m102753e(attDom.getAttStr()));
                        if (attDom.getAttachment() != null) {
                            arrayList.add(attDom);
                        }
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: e */
    public static Attachment m102753e(String attStr) {
        try {
            return (Attachment) C0133a.m638c(attStr, new c().m2969g());
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* renamed from: f */
    public static List<AttDom> m102754f(String value) {
        ArrayList arrayList = new ArrayList();
        try {
            List<AttDom> list = (List) C0133a.m638c(value, new b().m2969g());
            if (list != null) {
                for (AttDom attDom : list) {
                    attDom.setDomBounds(m102751c(attDom.getDomBounds()));
                    arrayList.add(attDom);
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: c */
    public static AttDOMRect m102751c(AttDOMRect rect) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        return new AttDOMRect(C6514d.m23592a(applicationM30979m, rect.getX()), C6514d.m23592a(applicationM30979m, rect.getY()), (int) C6514d.m23592a(applicationM30979m, rect.getWidth()), (int) C6514d.m23592a(applicationM30979m, rect.getHeight()));
    }
}
