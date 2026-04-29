package com.chaoxing.mobile.group.branch;

import android.content.Context;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.main.InterfaceC16967e;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14104d0 {

    /* renamed from: b */
    public Context f48405b;

    /* renamed from: d */
    public InterfaceC16967e<Group> f48407d;

    /* renamed from: e */
    public AbstractC14121r f48408e;

    /* renamed from: a */
    public List<Group> f48404a = new ArrayList();

    /* renamed from: c */
    public boolean f48406c = false;

    /* renamed from: f */
    public boolean f48409f = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.d0$a */
    public class a extends AbstractC14121r {
        public a(Context context) {
            super(context);
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: b */
        public void mo53085b(GroupManager.LoadMode mode) {
            C14104d0.this.f48406c = true;
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: c */
        public void mo53086c(GroupManager.LoadMode mode, String message) {
            C14104d0.this.f48406c = true;
            C14104d0.this.m54191d();
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: e */
        public void mo53088e(GroupManager.LoadMode mode, String message) {
            C14104d0.this.f48406c = true;
            C14104d0.this.m54191d();
        }

        @Override // com.chaoxing.mobile.group.branch.AbstractC14121r
        /* renamed from: d */
        public void mo53087d(GroupManager.LoadMode mode) {
        }
    }

    /* renamed from: c */
    public void m54190c() {
        if (this.f48409f) {
            return;
        }
        this.f48409f = true;
        m54191d();
    }

    /* renamed from: d */
    public final void m54191d() {
        List<Group> listM53112F = GroupManager.m53092I(this.f48405b).m53112F();
        this.f48404a = listM53112F;
        if (listM53112F.isEmpty() && !this.f48406c) {
            m54192e();
        }
        this.f48407d.mo65716a(this.f48404a);
    }

    /* renamed from: e */
    public final void m54192e() {
        GroupManager.m53092I(this.f48405b).m53128Y(this.f48405b, GroupManager.LoadMode.LOAD);
    }

    /* renamed from: f */
    public void m54193f() {
        GroupManager.m53092I(this.f48405b).m53135g0(this.f48408e);
    }

    public C14104d0(InterfaceC16967e<Group> groupOnDataReadyListener, Context context) {
        this.f48407d = groupOnDataReadyListener;
        this.f48405b = context;
        this.f48408e = new a(context);
        GroupManager.m53092I(context).m53140l(this.f48408e);
    }
}
