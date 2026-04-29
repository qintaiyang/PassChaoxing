package com.chaoxing.mobile.datamigration.courseplayer;

import android.content.Context;
import androidx.annotation.NonNull;
import ax.C2815a;
import com.chaoxing.mobile.player.course.p243db.CoursePlayRecordNew;
import com.chaoxing.mobile.player.p244db.PlayerDatabase;
import com.chaoxing.mobile.player.p244db.PlayerDatabaseNew;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.List;
import p011aa.C0117a;
import p961t9.C40262a;
import ug.AbstractC40513g;
import ug.AbstractC40514h;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.datamigration.courseplayer.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12035a extends AbstractC40513g {

    /* renamed from: c */
    public static final int f41400c = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.datamigration.courseplayer.a$a */
    public class a extends C2815a<ArrayList<CoursePlayRecordNew>> {
        public a() {
        }
    }

    public C12035a(@NonNull Context context) {
        super(context, 1);
    }

    @Override // ug.AbstractC40513g
    /* renamed from: c */
    public void mo46393c(@NonNull AbstractC40514h helper) {
        try {
            List<CoursePlayRecordNew> list = (List) C40262a.m163449b(C40262a.m163454g(PlayerDatabase.m81713i(m164904b()).mo81714h().mo896c(AccountManager.m97946E().m97969F().getPuid())), new a().m2969g());
            for (CoursePlayRecordNew coursePlayRecordNew : list) {
                if (C0117a.m583e(coursePlayRecordNew.getCourseId())) {
                    coursePlayRecordNew.setCourseId("-1");
                }
                if (C0117a.m583e(coursePlayRecordNew.getClassId())) {
                    coursePlayRecordNew.setClassId("-1");
                }
            }
            PlayerDatabaseNew.m81716i(m164904b()).mo81717h().mo901c(list);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        helper.m164909f(m164904b(), 1);
    }
}
