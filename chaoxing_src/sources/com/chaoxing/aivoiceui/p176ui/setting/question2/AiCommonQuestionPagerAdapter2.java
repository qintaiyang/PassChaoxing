package com.chaoxing.aivoiceui.p176ui.setting.question2;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bumptech.glide.load.engine.GlideException;
import com.chaoxing.aicore.persistent.find.bean.AiCommonQuestionTab;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiCommonQuestionPagerAdapter2 extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<AiCommonQuestionTab> f17031a;

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i9) {
        return AiQuestionChildFragment2.m18739s9(this.f17031a.get(i9).getId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f17031a.size();
    }

    public CharSequence getPageTitle(int i9) {
        return (i9 < 0 || i9 >= this.f17031a.size()) ? GlideException.C4914a.f14130d : this.f17031a.get(i9).getChannel();
    }

    /* renamed from: n */
    public void m18730n() {
        this.f17031a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m18731o(List<AiCommonQuestionTab> list) {
        this.f17031a.clear();
        this.f17031a.addAll(list);
        notifyDataSetChanged();
    }

    public AiCommonQuestionPagerAdapter2(Fragment fragment) {
        super(fragment);
        this.f17031a = new ArrayList();
    }
}
