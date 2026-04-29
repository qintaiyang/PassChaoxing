package com.chaoxing.mobile.conferencesw.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.conferencesw.C11330m;
import com.chaoxing.mobile.conferencesw.C11350s1;
import com.chaoxing.mobile.conferencesw.LessonOnlineManager;
import com.chaoxing.mobile.conferencesw.UserStatusData;
import io.agora.rtc2.IRtcEngineEventHandler;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class MicStatusView extends AppCompatImageView {

    /* renamed from: f */
    public static final int[] f38791f = {C8207R.mipmap.ic_online_course_mic_2_1, C8207R.mipmap.ic_online_course_mic_2_2, C8207R.mipmap.ic_online_course_mic_2_3, C8207R.mipmap.ic_online_course_mic_2_4, C8207R.mipmap.ic_online_course_mic_2_5, C8207R.mipmap.ic_online_course_mic_2_6, C8207R.mipmap.ic_online_course_mic_2_7, C8207R.mipmap.ic_online_course_mic_2_8};

    /* renamed from: g */
    public static final int[] f38792g = {C8207R.mipmap.ic_online_course_mic_1_1, C8207R.mipmap.ic_online_course_mic_1_2, C8207R.mipmap.ic_online_course_mic_1_3, C8207R.mipmap.ic_online_course_mic_1_4, C8207R.mipmap.ic_online_course_mic_1_5, C8207R.mipmap.ic_online_course_mic_1_6, C8207R.mipmap.ic_online_course_mic_1_7, C8207R.mipmap.ic_online_course_mic_1_8};

    /* renamed from: h */
    public static final int[] f38793h = {C8207R.mipmap.ic_online_course_mic_3_1, C8207R.mipmap.ic_online_course_mic_3_2, C8207R.mipmap.ic_online_course_mic_3_3, C8207R.mipmap.ic_online_course_mic_3_4, C8207R.mipmap.ic_online_course_mic_3_5, C8207R.mipmap.ic_online_course_mic_3_6, C8207R.mipmap.ic_online_course_mic_3_7};

    /* renamed from: a */
    public int f38794a;

    /* renamed from: b */
    public UserStatusData f38795b;

    /* renamed from: c */
    public Observer<UserStatusData> f38796c;

    /* renamed from: d */
    public boolean f38797d;

    /* renamed from: e */
    public int f38798e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.conferencesw.view.MicStatusView$a */
    public class C11398a implements Observer<UserStatusData> {
        public C11398a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable UserStatusData userStatusData) {
            MicStatusView.this.m43785b(userStatusData);
        }
    }

    public MicStatusView(Context context) {
        this(context, null);
    }

    public MicStatusView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        setVolume(-1);
        this.f38796c = new C11398a();
    }

    /* renamed from: b */
    public void m43785b(UserStatusData userStatusData) {
        if (userStatusData == null) {
            return;
        }
        if (userStatusData.containStatus(2)) {
            setVolume(-1);
            return;
        }
        IRtcEngineEventHandler.AudioVolumeInfo audioVolumeInfo = userStatusData.getAudioVolumeInfo();
        if (audioVolumeInfo == null) {
            setVolume(0);
        } else {
            setVolume(audioVolumeInfo.volume);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        UserStatusData userStatusData = this.f38795b;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38796c);
        }
        super.onDetachedFromWindow();
    }

    public void setFrom(int from) {
        this.f38798e = from;
    }

    public void setNomalStaus(boolean nomalStaus) {
        this.f38797d = nomalStaus;
        setClickable(nomalStaus);
    }

    public void setUserId(int userId) {
        this.f38794a = userId;
        UserStatusData userStatusData = this.f38795b;
        if (userStatusData != null) {
            userStatusData.getLiveDataStatus().removeObserver(this.f38796c);
        }
        UserStatusData userStatusDataM43570I = C11350s1.m43545A().m43570I(userId);
        this.f38795b = userStatusDataM43570I;
        if (userStatusDataM43570I != null) {
            if (getContext() instanceof LifecycleOwner) {
                this.f38795b.getLiveDataStatus().observe((LifecycleOwner) getContext(), this.f38796c);
            } else {
                this.f38795b.getLiveDataStatus().observeForever(this.f38796c);
            }
        }
    }

    public void setVolume(int volume) {
        int i11 = this.f38798e;
        if (i11 == 1) {
            if (volume >= 0) {
                if (volume == 0) {
                    setImageResource(f38792g[0]);
                    return;
                } else {
                    int[] iArr = f38792g;
                    setImageResource(iArr[m43784a(volume, iArr.length)]);
                    return;
                }
            }
            if (C11330m.m43460j() == 1 && C11330m.m43457g() == 0 && C11330m.m43455e() == 0 && C11350s1.m43554W(String.valueOf(C11350s1.m43545A().f38513i))) {
                setImageResource(C8207R.drawable.ic_online_course_voice_cont_open);
                return;
            } else {
                setImageResource(C8207R.drawable.ic_online_course_voice_close);
                return;
            }
        }
        if (i11 == 2) {
            if (volume < 0) {
                setImageResource(C8207R.mipmap.ic_online_course_no_mic_3);
                return;
            } else if (volume == 0) {
                setImageResource(f38793h[0]);
                return;
            } else {
                int[] iArr2 = f38793h;
                setImageResource(iArr2[m43784a(volume, iArr2.length)]);
                return;
            }
        }
        if (volume < 0) {
            setImageResource(C8207R.mipmap.ic_online_course_no_mic_2);
        } else if (volume == 0) {
            setImageResource(f38791f[0]);
        } else {
            int[] iArr3 = f38791f;
            setImageResource(iArr3[m43784a(volume, iArr3.length)]);
        }
    }

    /* renamed from: a */
    public final int m43784a(int volume, int length) {
        int i11;
        int i12;
        int iM41847D3 = LessonOnlineManager.m41732W3(getContext()).m41847D3();
        if (volume <= iM41847D3 || iM41847D3 > 255 || length <= 1 || (i12 = (256 - iM41847D3) / (length - 1)) < 1) {
            return 0;
        }
        int i13 = ((volume - iM41847D3) / i12) + 1;
        if (i13 >= length) {
            return i11;
        }
        return i13;
    }
}
