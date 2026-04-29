package com.android.common.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.android.common.utils.ResourcesUtils;
import com.android.common.widget.FragmentPagerWidget;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentPagerHost extends LinearLayout implements ViewPager.OnPageChangeListener {
    private ImageView cursorImageView;
    private int cursorWidth;
    private int fromXDelta;
    private Handler handler;
    protected int mCurrentPager;
    protected FragmentManager mLocalActivityManager;
    private ComicPagerAdapter mPagerAdapter;
    private ViewPager mPagerContent;
    private ViewPager.OnPageChangeListener mPagerListener;
    private ArrayList<PagerSpec> mPagerSpecs;
    protected FragmentPagerWidget mPagerWidget;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ComicPagerAdapter extends FragmentStatePagerAdapter {
        private ArrayList<PagerSpec> mPagerSpecs;

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getItemPosition(Object object) {
            return -2;
        }

        public ComicPagerAdapter(FragmentManager fm2, ArrayList<PagerSpec> mPagerSpecs) {
            super(fm2);
            this.mPagerSpecs = mPagerSpecs;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            return this.mPagerSpecs.size();
        }

        @Override // androidx.fragment.app.FragmentStatePagerAdapter
        public Fragment getItem(int arg0) {
            return this.mPagerSpecs.get(arg0).mContentStrategy.getContentView();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface ContentStrategy {
        Fragment getContentView();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class FragmentContentStrategy implements ContentStrategy {
        private final Fragment mFragment;
        private final String mTag;

        private FragmentContentStrategy(String tag, Fragment fragment) {
            this.mTag = tag;
            this.mFragment = fragment;
        }

        @Override // com.android.common.widget.FragmentPagerHost.ContentStrategy
        public Fragment getContentView() {
            return this.mFragment;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface IndicatorStrategy {
        View createIndicatorView();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface PagerContentFactory {
        View createPagerContent(String tag);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class PagerSpec {
        private ContentStrategy mContentStrategy;
        private IndicatorStrategy mIndicatorStrategy;
        private String mTag;

        private PagerSpec(String tag) {
            this.mTag = tag;
        }

        public String getTag() {
            return this.mTag;
        }

        public PagerSpec setContent(Fragment fragment) {
            this.mContentStrategy = new FragmentContentStrategy(this.mTag, fragment);
            return this;
        }

        public PagerSpec setIndicator(View view) {
            this.mIndicatorStrategy = new ViewIndicatorStrategy(view);
            return this;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ViewIndicatorStrategy implements IndicatorStrategy {
        private final View mView;

        private ViewIndicatorStrategy(View view) {
            this.mView = view;
        }

        @Override // com.android.common.widget.FragmentPagerHost.IndicatorStrategy
        public View createIndicatorView() {
            return this.mView;
        }
    }

    public FragmentPagerHost(Context context) {
        super(context);
        this.mPagerSpecs = new ArrayList<>(2);
        this.mCurrentPager = -1;
        this.mLocalActivityManager = null;
        this.handler = new Handler();
        initPagerHost();
    }

    private void initPagerHost() {
        setFocusableInTouchMode(true);
        setDescendantFocusability(262144);
        this.mCurrentPager = -1;
    }

    public void addPager(PagerSpec tabSpec) throws Resources.NotFoundException {
        addPager(tabSpec, false);
    }

    public void setCurrentPagerByTag(String tag) throws Resources.NotFoundException {
        for (int i11 = 0; i11 < this.mPagerSpecs.size(); i11++) {
            if (this.mPagerSpecs.get(i11).getTag().equals(tag)) {
                setCurrentPager(i11);
                return;
            }
        }
    }

    public void setup() {
        FragmentPagerWidget fragmentPagerWidget = (FragmentPagerWidget) findViewById(R.id.tabs);
        this.mPagerWidget = fragmentPagerWidget;
        if (fragmentPagerWidget == null) {
            throw new RuntimeException("Your FragmentPagerHost must have a FragmentPagerWidget whose id attribute is 'android.R.id.tabs'");
        }
        fragmentPagerWidget.setHost(this);
        this.mPagerWidget.setPagerSelectionListener(new FragmentPagerWidget.OnPagerSelectionChanged() { // from class: com.android.common.widget.FragmentPagerHost.2
            @Override // com.android.common.widget.FragmentPagerWidget.OnPagerSelectionChanged
            public void onPagerSelectionChanged(int tabIndex, boolean clicked) throws Resources.NotFoundException {
                FragmentPagerHost.this.setCurrentPager(tabIndex);
                if (clicked) {
                    FragmentPagerHost.this.mPagerContent.requestFocus(2);
                }
            }
        });
        ViewPager viewPager = (ViewPager) findViewById(R.id.tabcontent);
        this.mPagerContent = viewPager;
        if (viewPager == null) {
            throw new RuntimeException("Your FragmentPagerHost must have a ViewPager whose id attribute is 'android.R.id.tabcontent'");
        }
        this.cursorImageView = (ImageView) findViewById(ResourcesUtils.getIdentifier(getContext(), "cursor", "id"));
        initCursor();
    }

    public void addPager(PagerSpec tabSpec, boolean isGone) throws Resources.NotFoundException {
        if (tabSpec.mIndicatorStrategy == null) {
            throw new IllegalArgumentException("you must specify a way to create the tab indicator.");
        }
        if (tabSpec.mContentStrategy == null) {
            throw new IllegalArgumentException("you must specify a way to create the tab content");
        }
        View viewCreateIndicatorView = tabSpec.mIndicatorStrategy.createIndicatorView();
        if (isGone) {
            viewCreateIndicatorView.setVisibility(8);
        }
        this.mPagerWidget.addView(viewCreateIndicatorView);
        this.mPagerSpecs.add(tabSpec);
        ComicPagerAdapter comicPagerAdapter = this.mPagerAdapter;
        if (comicPagerAdapter != null) {
            comicPagerAdapter.notifyDataSetChanged();
        }
        if (this.mCurrentPager == -1) {
            setCurrentPager(0);
            this.mCurrentPager = 0;
        }
        initCursorOffset();
    }

    public void clearAllPagers() {
        this.mPagerWidget.removeAllViews();
        initPagerHost();
        this.mPagerContent.removeAllViews();
        this.mPagerSpecs.clear();
        ComicPagerAdapter comicPagerAdapter = this.mPagerAdapter;
        if (comicPagerAdapter != null) {
            comicPagerAdapter.notifyDataSetChanged();
        }
        requestLayout();
        invalidate();
    }

    public int getCurrentPager() {
        return this.mCurrentPager;
    }

    public String getCurrentPagerTag() {
        int i11 = this.mCurrentPager;
        if (i11 < 0 || i11 >= this.mPagerSpecs.size()) {
            return null;
        }
        return this.mPagerSpecs.get(this.mCurrentPager).getTag();
    }

    public int getPagerCount() {
        return this.mPagerSpecs.size();
    }

    public FragmentPagerWidget getPagerWidget() {
        return this.mPagerWidget;
    }

    public void initCursor() {
        ImageView imageView = this.cursorImageView;
        if (imageView == null) {
            return;
        }
        if (imageView.getDrawable() != null) {
            this.cursorWidth = this.cursorImageView.getDrawable().getIntrinsicWidth();
            C6335d.m22919d().mo22952m("cursorWidth:" + this.cursorWidth);
        }
        initCursorOffset();
    }

    public void initCursorOffset() {
        int i11;
        View childAt;
        int left;
        int right;
        if (this.cursorImageView == null || this.cursorWidth <= 0 || (i11 = this.mCurrentPager) == -1 || (right = childAt.getRight()) <= (left = (childAt = this.mPagerWidget.getChildAt(i11)).getLeft())) {
            return;
        }
        Matrix matrix = new Matrix();
        int i12 = left + (((right - left) - this.cursorWidth) / 2);
        C6335d.m22919d().mo22952m("dx:" + i12);
        matrix.postTranslate((float) i12, 0.0f);
        this.cursorImageView.clearAnimation();
        this.cursorImageView.setImageMatrix(matrix);
        this.cursorImageView.postInvalidate();
    }

    public boolean isFirstPager() {
        return this.mCurrentPager == 0;
    }

    public boolean isLastPager() {
        return this.mCurrentPager == this.mPagerSpecs.size() - 1;
    }

    public void moveCursor(final int oldIndex, final int newIndex) {
        if (this.cursorImageView == null || this.cursorWidth <= 0) {
            return;
        }
        View childAt = this.mPagerWidget.getChildAt(oldIndex);
        final View childAt2 = this.mPagerWidget.getChildAt(newIndex);
        if (childAt2.getVisibility() == 8) {
            return;
        }
        if (childAt.getVisibility() == 8) {
            this.handler.post(new Runnable() { // from class: com.android.common.widget.FragmentPagerHost.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    int left = childAt2.getLeft();
                    int right = childAt2.getRight();
                    if (right > left) {
                        Matrix matrix = new Matrix();
                        int i11 = left + (((right - left) - FragmentPagerHost.this.cursorWidth) / 2);
                        C6335d.m22919d().mo22952m("dx:" + i11);
                        matrix.postTranslate((float) i11, 0.0f);
                        FragmentPagerHost.this.cursorImageView.clearAnimation();
                        FragmentPagerHost.this.cursorImageView.setImageMatrix(matrix);
                        FragmentPagerHost.this.fromXDelta = 0;
                    }
                    FragmentPagerHost.this.cursorImageView.invalidate();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            return;
        }
        int left = (this.fromXDelta + (childAt2.getLeft() + (((childAt2.getRight() - childAt2.getLeft()) - this.cursorWidth) / 2))) - (childAt.getLeft() + (((childAt.getRight() - childAt.getLeft()) - this.cursorWidth) / 2));
        TranslateAnimation translateAnimation = new TranslateAnimation(this.fromXDelta, left, 0.0f, 0.0f);
        this.fromXDelta = left;
        translateAnimation.setFillAfter(true);
        translateAnimation.setDuration(300L);
        this.cursorImageView.startAnimation(translateAnimation);
    }

    public PagerSpec newPagerSpec(String tag) {
        return new PagerSpec(tag);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int arg0) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.mPagerListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrollStateChanged(arg0);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        ViewPager.OnPageChangeListener onPageChangeListener = this.mPagerListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageScrolled(position, positionOffset, positionOffsetPixels);
        }
    }

    public void setCurrentPager(int index) throws Resources.NotFoundException {
        if (index < 0 || index >= this.mPagerSpecs.size() || index == this.mCurrentPager) {
            return;
        }
        if (this.mPagerAdapter == null) {
            ComicPagerAdapter comicPagerAdapter = new ComicPagerAdapter(this.mLocalActivityManager, this.mPagerSpecs);
            this.mPagerAdapter = comicPagerAdapter;
            this.mPagerContent.setAdapter(comicPagerAdapter);
            this.mPagerContent.setOnPageChangeListener(this);
        }
        this.mPagerWidget.setCurrentPager(index);
        this.mPagerContent.setCurrentItem(index);
    }

    public void setOnPagerChangedListener(ViewPager.OnPageChangeListener l11) {
        this.mPagerListener = l11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int arg0) throws Resources.NotFoundException {
        setCurrentPager(arg0);
        moveCursor(this.mCurrentPager, arg0);
        this.mCurrentPager = arg0;
        ViewPager.OnPageChangeListener onPageChangeListener = this.mPagerListener;
        if (onPageChangeListener != null) {
            onPageChangeListener.onPageSelected(arg0);
        }
    }

    public FragmentPagerHost(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPagerSpecs = new ArrayList<>(2);
        this.mCurrentPager = -1;
        this.mLocalActivityManager = null;
        this.handler = new Handler();
        initPagerHost();
    }

    public void setup(FragmentManager activityGroup) {
        setup();
        this.mLocalActivityManager = activityGroup;
    }
}
