package com.chaoxing.aivoiceui.p209ui.setting.question2;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionPagerAdapter2 extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<AiCommonQuestionTab> f18758a;

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        return AiQuestionChildFragment2.m21978s9(this.f18758a.get(i11).getId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18758a.size();
    }

    public CharSequence getPageTitle(int i11) {
        return (i11 < 0 || i11 >= this.f18758a.size()) ? "  " : this.f18758a.get(i11).getChannel();
    }

    /* renamed from: n */
    public void m21969n() {
        this.f18758a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m21970o(List<AiCommonQuestionTab> list) {
        this.f18758a.clear();
        this.f18758a.addAll(list);
        notifyDataSetChanged();
    }

    public AiCommonQuestionPagerAdapter2(Fragment fragment) {
        super(fragment);
        this.f18758a = new ArrayList();
    }
}
