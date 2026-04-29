package com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ChapterWrapperFragment extends LazyFragment {

    /* renamed from: i */
    public String f22065i;

    /* renamed from: j */
    public String f22066j;

    /* renamed from: k */
    public int f22067k;

    /* renamed from: l */
    public Fragment f22068l;

    /* renamed from: s9 */
    public static ChapterWrapperFragment m25921s9(String knowledgeid, String cardid, int usetp) {
        ChapterWrapperFragment chapterWrapperFragment = new ChapterWrapperFragment();
        Bundle bundle = new Bundle();
        bundle.putString("knowledgeid", knowledgeid);
        bundle.putString("cardid", cardid);
        bundle.putInt("usetp", usetp);
        chapterWrapperFragment.setArguments(bundle);
        return chapterWrapperFragment;
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: j9 */
    public void mo25922j9() {
        try {
            this.f22068l = ChapterCardFragment.m25792Ab(this.f22065i, this.f22066j, this.f22067k);
            getChildFragmentManager().beginTransaction().replace(C8207R.id.fl_container, this.f22068l).commitAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment
    /* renamed from: k9 */
    public View mo25923k9(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(C8207R.layout.fragment_chapter_card_wrapper, container, false);
    }

    /* renamed from: r9 */
    public Fragment m25924r9() {
        return this.f22068l;
    }

    /* renamed from: t9 */
    public void m25925t9() {
        try {
            Fragment fragment = this.f22068l;
            if (fragment == null || !fragment.isAdded()) {
                return;
            }
            getChildFragmentManager().beginTransaction().remove(this.f22068l).commitAllowingStateLoss();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.chaoxing.fanya.aphone.p212ui.chapter.detail.p213ui.LazyFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        this.f22065i = arguments.getString("knowledgeid");
        this.f22066j = arguments.getString("cardid");
        this.f22067k = arguments.getInt("usetp");
    }
}
