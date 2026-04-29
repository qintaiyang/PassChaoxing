package com.daimajia.swipe.adapters;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.daimajia.swipe.SwipeLayout;
import com.daimajia.swipe.util.Attributes;
import java.util.List;
import mv.C37818a;
import p792nv.InterfaceC38020a;
import p792nv.InterfaceC38021b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class RecyclerSwipeAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> implements InterfaceC38021b, InterfaceC38020a {

    /* renamed from: a */
    public C37818a f96996a = new C37818a(this);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public abstract void onBindViewHolder(VH vh2, int i11);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public abstract VH onCreateViewHolder(ViewGroup viewGroup, int i11);

    @Override // p792nv.InterfaceC38021b
    /* renamed from: a */
    public void mo104097a(Attributes.Mode mode) {
        this.f96996a.mo104097a(mode);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: b */
    public void mo104098b(int i11) {
        this.f96996a.mo104098b(i11);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: d */
    public void mo104099d(SwipeLayout swipeLayout) {
        this.f96996a.mo104099d(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: e */
    public void mo104100e(int i11) {
        this.f96996a.mo104100e(i11);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: f */
    public boolean mo104101f(int i11) {
        return this.f96996a.mo104101f(i11);
    }

    @Override // p792nv.InterfaceC38021b
    public Attributes.Mode getMode() {
        return this.f96996a.getMode();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: i */
    public List<SwipeLayout> mo104102i() {
        return this.f96996a.mo104102i();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: j */
    public void mo104103j() {
        this.f96996a.mo104103j();
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: k */
    public void mo104104k(SwipeLayout swipeLayout) {
        this.f96996a.mo104104k(swipeLayout);
    }

    @Override // p792nv.InterfaceC38021b
    /* renamed from: m */
    public List<Integer> mo104105m() {
        return this.f96996a.mo104105m();
    }

    @Override // p792nv.InterfaceC38020a
    /* renamed from: l */
    public void mo104106l() {
        super.notifyDataSetChanged();
    }
}
