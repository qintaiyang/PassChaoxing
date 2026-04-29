package com.chaoxing.mobile.robot.datarepository;

import ae.C0133a;
import androidx.lifecycle.LiveData;
import ax.C2815a;
import com.chaoxing.mobile.InterfaceC8509b;
import com.chaoxing.mobile.robot.bean.HelpEntity;
import com.chaoxing.mobile.robot.bean.ReplyEntity;
import com.chaoxing.mobile.robot.bean.RobotEntity;
import de.C32518b;
import de.C32535s;
import ge.AbstractC33340c;
import java.io.IOException;
import java.util.List;
import okhttp3.ResponseBody;
import p1020vl.InterfaceC40761a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.robot.datarepository.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21798a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.datarepository.a$a */
    public class a extends AbstractC33340c<RobotEntity> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public RobotEntity mo879a(ResponseBody responseBody) throws IOException {
            return (RobotEntity) C0133a.m637b(responseBody.string(), RobotEntity.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.datarepository.a$b */
    public class b extends AbstractC33340c<ReplyEntity> {
        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public ReplyEntity mo879a(ResponseBody responseBody) throws IOException {
            return (ReplyEntity) C0133a.m637b(responseBody.string(), ReplyEntity.class);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.datarepository.a$c */
    public class c extends AbstractC33340c<List<HelpEntity>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.robot.datarepository.a$c$a */
        public class a extends C2815a<List<HelpEntity>> {
            public a() {
            }
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public List<HelpEntity> mo879a(ResponseBody responseBody) throws IOException {
            return (List) C0133a.m638c(responseBody.string(), new a().m2969g());
        }
    }

    public C21798a() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static LiveData<C32518b<List<HelpEntity>>> m86191a() {
        return ((InterfaceC40761a) C32535s.m132429a().m135176k(new c()).m135168c(InterfaceC8509b.f27857p).m160426g(InterfaceC40761a.class)).m165634a();
    }

    /* renamed from: b */
    public static LiveData<C32518b<RobotEntity>> m86192b(String msg) {
        return ((InterfaceC40761a) C32535s.m132429a().m135176k(new a()).m135168c(InterfaceC8509b.f27857p).m160426g(InterfaceC40761a.class)).query(msg);
    }

    /* renamed from: c */
    public static LiveData<C32518b<ReplyEntity>> m86193c(String cpi, String mode) {
        return ((InterfaceC40761a) C32535s.m132429a().m135176k(new b()).m135168c(InterfaceC8509b.f27857p).m160426g(InterfaceC40761a.class)).m165635b(cpi, mode);
    }
}
