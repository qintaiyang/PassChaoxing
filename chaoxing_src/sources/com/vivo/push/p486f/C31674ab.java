package com.vivo.push.p486f;

import com.vivo.push.AbstractC31808v;
import com.vivo.push.C31715m;
import com.vivo.push.C31766t;
import com.vivo.push.p481b.C31639t;
import com.vivo.push.util.C31802u;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.ab */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31674ab extends AbstractC31673aa {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) {
        C31639t c31639t = (C31639t) abstractC31808v;
        ArrayList<String> arrayListM127719d = c31639t.m127719d();
        List<String> listM127720e = c31639t.m127720e();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int iM127718i = c31639t.m127718i();
        C31802u.m128148c("OnSetTagsTask", "doTask,删除成功的标签 = " + arrayListM127719d + " 删除失败的= " + listM127720e + " 错误码= " + iM127718i);
        String strM127717h = c31639t.m127717h();
        if (arrayListM127719d != null) {
            for (String str : arrayListM127719d) {
                if (str.startsWith("ali/")) {
                    arrayList2.add(str.replace("ali/", ""));
                } else if (str.startsWith("tag/")) {
                    arrayList.add(str.replace("tag/", ""));
                }
            }
        }
        if (listM127720e != null) {
            for (String str2 : listM127720e) {
                if (str2.startsWith("ali/")) {
                    arrayList4.add(str2.replace("ali/", ""));
                } else if (str2.startsWith("tag/")) {
                    arrayList3.add(str2.replace("tag/", ""));
                }
            }
        }
        if (arrayList.size() > 0 || arrayList3.size() > 0) {
            C31802u.m128148c("OnSetTagsTask", "doTask1,订阅成功的标签 = " + arrayList + " 订阅失败的标签= " + arrayList3 + " 错误码= " + iM127718i);
            if (arrayList.size() > 0) {
                C31715m.m127857a();
                C31715m.m127861a(arrayList);
            }
            C31715m.m127857a().m127875a(c31639t.m127717h(), iM127718i);
            C31766t.m128011b(new RunnableC31675ac(this, iM127718i, arrayList, arrayList3, strM127717h));
        }
        if (arrayList2.size() > 0 || arrayList4.size() > 0) {
            C31802u.m128148c("OnSetTagsTask", "doTask1,订阅成功的别名 = " + arrayList + " 订阅失败的别名= " + arrayList3 + " 错误码= " + iM127718i);
            if (arrayList2.size() > 0) {
                C31715m.m127857a().m127874a((String) arrayList2.get(0));
            }
            C31715m.m127857a().m127875a(c31639t.m127717h(), iM127718i);
            C31766t.m128011b(new RunnableC31676ad(this, iM127718i, arrayList2, arrayList4, strM127717h));
        }
    }

    public C31674ab(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
