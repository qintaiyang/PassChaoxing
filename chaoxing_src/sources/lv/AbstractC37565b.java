package lv;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.util.Attributes;
import java.util.List;
import mv.C37818a;
import p792nv.InterfaceC38020a;
import p792nv.InterfaceC38021b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: lv.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbstractC37565b extends BaseAdapter implements InterfaceC38021b, InterfaceC38020a {

    /* renamed from: a */
    public C37818a f138571a = new C37818a(this);

    /* renamed from: c */
    public abstract void mo139792c(int i11, View view);

    /* renamed from: g */
    public abstract View mo139793g(int i11, ViewGroup viewGroup);

    /* renamed from: h */
    public abstract int mo66760h(int i11);

    @Override // p792nv.InterfaceC38021b
    /* renamed from: a */
    public void mo104097a(Attributes.Mode mode) {
        this.f138571a.mo104097a(mode);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: b */
    public void mo104098b(int i11) {
        this.f138571a.mo104098b(i11);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: d */
    public void mo104099d(SwipeLayout swipeLayout) {
        this.f138571a.mo104099d(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: e */
    public void mo104100e(int i11) {
        this.f138571a.mo104100e(i11);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: f */
    public boolean mo104101f(int i11) {
        return this.f138571a.mo104101f(i11);
    }

    @Override // p792nv.InterfaceC38021b
    public Attributes.Mode getMode() {
        return this.f138571a.getMode();
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = mo139793g(i11, viewGroup);
        }
        this.f138571a.m155579g(view, i11);
        mo139792c(i11, view);
        return view;
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: i */
    public List<SwipeLayout> mo104102i() {
        return this.f138571a.mo104102i();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: j */
    public void mo104103j() {
        this.f138571a.mo104103j();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: k */
    public void mo104104k(SwipeLayout swipeLayout) {
        this.f138571a.mo104104k(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: m */
    public List<Integer> mo104105m() {
        return this.f138571a.mo104105m();
    }

    @Override // p792nv.InterfaceC38020a
    /* renamed from: l */
    public void mo104106l() {
        super.notifyDataSetChanged();
    }
}
