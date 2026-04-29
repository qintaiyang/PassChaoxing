package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.chaoxing.aicore.persistent.guide.AiGuideCategory;
import com.chaoxing.aivoiceui.p176ui.chat.panel.question.question.AiGuideQuestionFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiMultimodalBottomPagerAdapter extends FragmentStateAdapter {

    /* renamed from: a */
    public final List<AiGuideCategory> f16444a;

    /* renamed from: o */
    public int m17962o(String str) {
        for (int i9 = 0; i9 < this.f16444a.size(); i9++) {
            if (TextUtils.equals(str, this.f16444a.get(i9).getChannelId())) {
                return i9;
            }
        }
        return -1;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    public Fragment createFragment(int i9) {
        return AiGuideQuestionFragment.m17989v9(this.f16444a.get(i9).getChannelId());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f16444a.size();
    }

    /* renamed from: n */
    public void m17961n() {
        this.f16444a.clear();
        notifyDataSetChanged();
    }

    /* renamed from: p */
    public void m17963p(List<AiGuideCategory> list) {
        this.f16444a.clear();
        this.f16444a.addAll(list);
        notifyDataSetChanged();
    }

    public AiMultimodalBottomPagerAdapter(Fragment fragment) {
        super(fragment);
        this.f16444a = new ArrayList();
    }
}
