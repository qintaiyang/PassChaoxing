package com.chaoxing.aivoiceui.p209ui.learning.source.adapter;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.aivoiceui.p209ui.learning.source.LearningSourceCategory;
import com.chaoxing.aivoiceui.p209ui.learning.source.learn.LearningLearnFragment;
import com.chaoxing.aivoiceui.p209ui.learning.source.special.LearningSpecialFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LearningSourcePagerAdapter extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<LearningSourceCategory> f18662a;

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        LearningSourceCategory learningSourceCategory = this.f18662a.get(i11);
        return TextUtils.equals(learningSourceCategory.getCategoryId(), LearningSourceCategory.ID_LEARN) ? LearningLearnFragment.m21856v9(learningSourceCategory) : LearningSpecialFragment.m21869x9(learningSourceCategory);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18662a.size();
    }

    /* renamed from: n */
    public void m21843n() {
        this.f18662a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: o */
    public void m21844o(List<LearningSourceCategory> list) {
        this.f18662a.clear();
        this.f18662a.addAll(list);
        notifyDataSetChanged();
    }

    public LearningSourcePagerAdapter(Fragment fragment) {
        super(fragment);
        this.f18662a = new ArrayList();
    }
}
