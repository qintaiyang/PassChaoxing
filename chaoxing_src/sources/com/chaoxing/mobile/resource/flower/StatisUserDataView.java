package com.chaoxing.mobile.resource.flower;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.RelativeLayout;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class StatisUserDataView extends RelativeLayout {

    /* renamed from: m */
    public static final int f77497m = 1;

    /* renamed from: n */
    public static final int f77498n = 2;

    /* renamed from: o */
    public static final int f77499o = 9;

    /* renamed from: p */
    public static final int f77500p = 18;

    /* renamed from: q */
    public static int f77501q = 2;

    /* renamed from: a */
    public ViewUserPetal f77502a;

    /* renamed from: b */
    public RatingBar f77503b;

    /* renamed from: c */
    public LinearLayout f77504c;

    /* renamed from: d */
    public LinearLayout f77505d;

    /* renamed from: e */
    public Context f77506e;

    /* renamed from: f */
    public UserFlowerData f77507f;

    /* renamed from: g */
    public Account f77508g;

    /* renamed from: h */
    public Dialog f77509h;

    /* renamed from: i */
    public boolean f77510i;

    /* renamed from: j */
    public boolean f77511j;

    /* renamed from: k */
    public int f77512k;

    /* renamed from: l */
    public int f77513l;

    public StatisUserDataView(Context context) {
        this(context, null);
    }

    /* renamed from: f */
    public final void m83329f(RatioData[] ratios) {
        int i11 = 0;
        int i12 = 1;
        while (true) {
            if (i11 >= 3) {
                i11 = i12;
                break;
            }
            int i13 = i11 + 1;
            int i14 = i13 * 9;
            for (int i15 = 0; i15 < 5; i15++) {
                if (ratios[i15].getStage() <= i14) {
                    float[] fArr = new float[5];
                    int[] iArr = new int[5];
                    for (int i16 = 0; i16 < 5; i16++) {
                        if (ratios[i16].getStage() > i14) {
                            iArr[i16] = 9;
                            if (i14 == 9) {
                                fArr[i16] = ratios[i16].getRatio_9();
                            } else if (i14 == 18) {
                                fArr[i16] = ratios[i16].getRatio_18();
                            }
                        } else {
                            iArr[i16] = ratios[i16].getStage() - (i11 * 9);
                            fArr[i16] = ratios[i16].getRatio();
                        }
                    }
                    m83331h(fArr, iArr, i11);
                }
            }
            m83331h(i14 == 9 ? new float[]{ratios[0].getRatio_9(), ratios[1].getRatio_9(), ratios[2].getRatio_9(), ratios[3].getRatio_9(), ratios[4].getRatio_9()} : i14 == 18 ? new float[]{ratios[0].getRatio_18(), ratios[1].getRatio_18(), ratios[2].getRatio_18(), ratios[3].getRatio_18(), ratios[4].getRatio_18()} : new float[]{ratios[0].getRatio(), ratios[1].getRatio(), ratios[2].getRatio(), ratios[3].getRatio(), ratios[4].getRatio()}, new int[]{9, 9, 9, 9, 9}, i11);
            i12 = i11;
            i11 = i13;
        }
        for (int childCount = this.f77505d.getChildCount() - 1; childCount > i11; childCount--) {
            if (this.f77505d.getChildAt(childCount) != null) {
                this.f77505d.removeViewAt(childCount);
            }
        }
    }

    /* renamed from: g */
    public final boolean m83330g(UserFlowerData statisData) {
        if (statisData == null) {
            return true;
        }
        return statisData.getPv() == 0 && statisData.getNote_topic_count() == 0 && statisData.getFolowCount() == 0 && statisData.getSubCount() == 0 && statisData.getReadDuration() == 0;
    }

    /* renamed from: i */
    public void m83332i(float starCount, long mySubjectSubscriCount) {
        if (starCount <= 0.0f || !this.f77511j) {
            this.f77503b.setVisibility(8);
            return;
        }
        this.f77503b.setStepSize(0.1f);
        int i11 = (int) starCount;
        if (i11 < starCount) {
            i11++;
        }
        int i12 = this.f77513l;
        if (i12 == 0 || i12 > i11) {
            this.f77503b.setNumStars(i11);
        } else {
            this.f77503b.setNumStars(i12);
        }
        this.f77503b.setRating(starCount);
        this.f77503b.setVisibility(0);
    }

    public void setCanCLick(boolean isClickable) {
        if (isClickable) {
            this.f77504c.setOnClickListener(new ViewOnClickListenerC21103b());
        } else {
            this.f77504c.setOnClickListener(null);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.flower.StatisUserDataView$b */
    public class ViewOnClickListenerC21103b implements View.OnClickListener {
        public ViewOnClickListenerC21103b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            StatisUserDataView.this.m83337n("");
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    public StatisUserDataView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f77510i = true;
        this.f77511j = true;
        this.f77512k = -1;
        this.f77513l = 0;
        this.f77506e = context;
        m83328e(context);
    }

    /* renamed from: b */
    public void m83325b() {
        this.f77504c.setClickable(false);
    }

    /* renamed from: d */
    public void m83327d(boolean isShowStar) {
        this.f77511j = isShowStar;
    }

    /* renamed from: e */
    public final void m83328e(Context context) {
        View.inflate(context, C25727R.layout.statisuserdataview, this);
        this.f77502a = (ViewUserPetal) findViewById(C25727R.id.flowerView);
        this.f77503b = (RatingBar) findViewById(C25727R.id.starView);
        this.f77504c = (LinearLayout) findViewById(C25727R.id.rootView);
        this.f77505d = (LinearLayout) findViewById(C25727R.id.llFlowerView);
        this.f77504c.setOnClickListener(new ViewOnClickListenerC21103b());
        m83333j();
    }

    /* renamed from: h */
    public final void m83331h(float[] ratiosF, int[] stages, int position) {
        ViewUserPetal viewUserPetal;
        if (this.f77505d.getChildAt(position) == null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams((int) C6514d.m23592a(this.f77506e, 24.0f), (int) C6514d.m23592a(this.f77506e, 24.0f));
            viewUserPetal = new ViewUserPetal(this.f77506e);
            this.f77505d.addView(viewUserPetal, layoutParams);
        } else {
            viewUserPetal = (ViewUserPetal) this.f77505d.getChildAt(position);
        }
        viewUserPetal.m83417k(ratiosF, stages);
    }

    /* renamed from: k */
    public int m83334k(UserFlowerData statisData, Account user) {
        if (this.f77510i) {
            if (statisData == null) {
                statisData = new UserFlowerData();
            }
        } else if (m83330g(statisData)) {
            return 0;
        }
        this.f77507f = statisData;
        this.f77508g = user;
        this.f77512k = -1;
        setFlowerViewData(statisData);
        m83332i(statisData.getMyStarCount(), statisData.getMySpecialsSubCount());
        return 1;
    }

    /* renamed from: l */
    public int m83335l(UserFlowerData statisData, Account account, int friendStatus) {
        if (statisData == null) {
            return 0;
        }
        this.f77507f = statisData;
        this.f77508g = account;
        this.f77512k = friendStatus;
        setFlowerViewData(statisData);
        m83332i(statisData.getMyStarCount(), statisData.getMySpecialsSubCount());
        return 1;
    }

    /* renamed from: m */
    public void m83336m(boolean isShowEmptyFlower) {
        this.f77510i = isShowEmptyFlower;
    }

    /* renamed from: n */
    public final void m83337n(String title) {
        if (this.f77509h == null) {
            this.f77509h = C40307a.m163715i().mo63283a(this.f77506e);
        }
        C40307a.m163715i().mo63286d(this.f77509h, title, this.f77507f, this.f77508g, this.f77512k);
    }

    public void setFlowerViewData(UserFlowerData flowerData) {
        if (flowerData == null) {
            this.f77502a.setVisibility(8);
            this.f77505d.setVisibility(8);
            return;
        }
        RatioData[] ratioDataArrMo63287e = C40307a.m163715i().mo63287e(getContext(), flowerData);
        if (ratioDataArrMo63287e == null) {
            this.f77502a.setVisibility(8);
            this.f77505d.setVisibility(8);
            return;
        }
        int i11 = f77501q;
        if (i11 == 1) {
            this.f77502a.m83417k(new float[]{ratioDataArrMo63287e[0].getRatio(), ratioDataArrMo63287e[1].getRatio(), ratioDataArrMo63287e[2].getRatio(), ratioDataArrMo63287e[3].getRatio(), ratioDataArrMo63287e[4].getRatio()}, new int[]{ratioDataArrMo63287e[0].getStage(), ratioDataArrMo63287e[1].getStage(), ratioDataArrMo63287e[2].getStage(), ratioDataArrMo63287e[3].getStage(), ratioDataArrMo63287e[4].getStage()});
            this.f77502a.setVisibility(0);
        } else if (i11 == 2) {
            m83329f(ratioDataArrMo63287e);
            this.f77505d.setVisibility(0);
        }
    }

    public void setStarNum(int starNum) {
        this.f77513l = starNum;
    }

    /* renamed from: c */
    public void m83326c() {
        C40307a.m163715i().mo63285c();
    }

    /* renamed from: j */
    public final void m83333j() {
        int height = NBSBitmapFactoryInstrumentation.decodeResource(getResources(), C25727R.drawable.star_solid).getHeight();
        if (height != 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f77503b.getLayoutParams();
            layoutParams.height = height;
            this.f77503b.setLayoutParams(layoutParams);
        }
    }
}
