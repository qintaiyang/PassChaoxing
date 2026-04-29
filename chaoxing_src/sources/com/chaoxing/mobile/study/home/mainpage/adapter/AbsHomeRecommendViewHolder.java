package com.chaoxing.mobile.study.home.mainpage.adapter;

import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.study.home.mainpage.adapter.MainPageListAdapter;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import p1021vm.InterfaceC40762a;
import p1021vm.InterfaceC40764c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class AbsHomeRecommendViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public InterfaceC40762a f81795a;

    /* renamed from: b */
    public InterfaceC40764c f81796b;

    /* renamed from: c */
    public MainPageListAdapter.InterfaceC22192b f81797c;

    /* renamed from: j */
    public abstract void mo88334j(RecommendData data);

    /* renamed from: l */
    public Parcelable mo88336l() {
        return null;
    }

    /* renamed from: m */
    public void m88337m(InterfaceC40762a listener) {
        this.f81795a = listener;
    }

    /* renamed from: n */
    public void m88338n(MainPageListAdapter.InterfaceC22192b lookListener) {
        this.f81797c = lookListener;
    }

    /* renamed from: o */
    public void m88339o(InterfaceC40764c listener) {
        this.f81796b = listener;
    }

    public AbsHomeRecommendViewHolder(View itemView) {
        super(itemView);
    }

    /* renamed from: k */
    public void mo88335k(Parcelable state) {
    }
}
