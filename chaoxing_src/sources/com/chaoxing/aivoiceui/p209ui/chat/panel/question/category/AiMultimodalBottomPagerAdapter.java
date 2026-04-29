package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aivoiceui.p209ui.chat.panel.question.question.AiGuideQuestionFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalBottomPagerAdapter extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<AiGuideCategory> f18171a;

    /* renamed from: o */
    public int m21213o(String str) {
        for (int i11 = 0; i11 < this.f18171a.size(); i11++) {
            if (TextUtils.equals(str, this.f18171a.get(i11).getChannelId())) {
                return i11;
            }
        }
        return -1;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i11) {
        return AiGuideQuestionFragment.m21240v9(this.f18171a.get(i11).getChannelId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f18171a.size();
    }

    /* renamed from: n */
    public void m21212n() {
        this.f18171a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m21214p(List<AiGuideCategory> list) {
        this.f18171a.clear();
        this.f18171a.addAll(list);
        notifyDataSetChanged();
    }

    public AiMultimodalBottomPagerAdapter(Fragment fragment) {
        super(fragment);
        this.f18171a = new ArrayList();
    }
}
