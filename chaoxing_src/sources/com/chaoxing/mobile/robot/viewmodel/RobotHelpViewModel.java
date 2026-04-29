package com.chaoxing.mobile.robot.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.robot.bean.HelpEntity;
import com.chaoxing.mobile.robot.datarepository.C21798a;
import de.C32518b;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class RobotHelpViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final MediatorLiveData<List<HelpEntity>> f80460a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.robot.viewmodel.RobotHelpViewModel$a */
    public class C21822a implements Observer<C32518b<List<HelpEntity>>> {

        /* renamed from: a */
        public final /* synthetic */ LiveData f80461a;

        public C21822a(final LiveData val$liveData) {
            this.f80461a = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<List<HelpEntity>> response) {
            if (!response.m132375f()) {
                RobotHelpViewModel.this.f80460a.removeSource(this.f80461a);
                if (response.m132376g()) {
                    RobotHelpViewModel.this.f80460a.setValue(response.f125855c);
                } else if (response.m132373d()) {
                    RobotHelpViewModel.this.f80460a.setValue(null);
                }
            }
        }
    }

    /* renamed from: c */
    public MediatorLiveData<List<HelpEntity>> m86292c() {
        return this.f80460a;
    }

    public RobotHelpViewModel(@NonNull Application application) {
        super(application);
        this.f80460a = new MediatorLiveData<>();
    }

    /* renamed from: b */
    public void m86291b() {
        LiveData<C32518b<List<HelpEntity>>> liveDataM86191a = C21798a.m86191a();
        this.f80460a.addSource(liveDataM86191a, new C21822a(liveDataM86191a));
    }
}
