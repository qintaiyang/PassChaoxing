package com.chaoxing.aivoiceui.p176ui.learning.source.adapter;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.aivoiceui.p176ui.learning.source.LearningSourceCategory;
import com.chaoxing.aivoiceui.p176ui.learning.source.learn.LearningLearnFragment;
import com.chaoxing.aivoiceui.p176ui.learning.source.special.LearningSpecialFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourcePagerAdapter extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<LearningSourceCategory> f16935a;

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i9) {
        LearningSourceCategory learningSourceCategory = this.f16935a.get(i9);
        return TextUtils.equals(learningSourceCategory.getCategoryId(), LearningSourceCategory.ID_LEARN) ? LearningLearnFragment.m18610v9(learningSourceCategory) : LearningSpecialFragment.m18624x9(learningSourceCategory);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16935a.size();
    }

    /* renamed from: n */
    public void m18597n() {
        this.f16935a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m18598o(List<LearningSourceCategory> list) {
        this.f16935a.clear();
        this.f16935a.addAll(list);
        notifyDataSetChanged();
    }

    public LearningSourcePagerAdapter(Fragment fragment) {
        super(fragment);
        this.f16935a = new ArrayList();
    }
}
