package com.chaoxing.mobile.fanya.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import com.chaoxing.mobile.fanya.p229ui.TopicDiscussionSettingActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseDiscussSettingViewModel extends AndroidViewModel {

    /* renamed from: a */
    public TopicDiscussionSettingActivity.Params f45586a;

    /* renamed from: a */
    public TopicDiscussionSettingActivity.Params m51097a() {
        TopicDiscussionSettingActivity.Params params = this.f45586a;
        return params == null ? new TopicDiscussionSettingActivity.Params() : params;
    }

    /* renamed from: b */
    public void m51098b(TopicDiscussionSettingActivity.Params params) {
        this.f45586a = params;
    }

    public CourseDiscussSettingViewModel(@NonNull Application application) {
        super(application);
    }
}
