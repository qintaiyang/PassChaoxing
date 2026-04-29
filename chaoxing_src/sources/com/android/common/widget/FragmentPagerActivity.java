package com.android.common.widget;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import com.chaoxing.library.app.BaseActivity;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class FragmentPagerActivity extends BaseActivity {
    private String mDefaultPager = null;
    private int mDefaultPagerIndex = -1;
    private FragmentPagerHost mPagerHost;

    public void setDefaultPager(String tag) {
        this.mDefaultPager = tag;
        this.mDefaultPagerIndex = -1;
    }

    public FragmentPagerHost getPagerHost() {
        return this.mPagerHost;
    }

    public FragmentPagerWidget getPagerWidget() {
        return this.mPagerHost.getPagerWidget();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        super.onContentChanged();
        FragmentPagerHost fragmentPagerHost = (FragmentPagerHost) findViewById(R.id.tabhost);
        this.mPagerHost = fragmentPagerHost;
        if (fragmentPagerHost != null) {
            fragmentPagerHost.setup(getSupportFragmentManager());
            return;
        }
        throw new RuntimeException("Your content must have a FragmentPagerHost whose id attribute is 'android.R.id.tabhost'");
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle icicle) throws Resources.NotFoundException {
        super.onPostCreate(icicle);
        if (this.mPagerHost.getCurrentPager() == -1) {
            this.mPagerHost.setCurrentPager(0);
        }
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle state) throws Resources.NotFoundException {
        super.onRestoreInstanceState(state);
        String string = state.getString("currentPager");
        if (string != null) {
            this.mPagerHost.setCurrentPagerByTag(string);
        }
        if (this.mPagerHost.getCurrentPager() < 0) {
            String str = this.mDefaultPager;
            if (str != null) {
                this.mPagerHost.setCurrentPagerByTag(str);
                return;
            }
            int i11 = this.mDefaultPagerIndex;
            if (i11 >= 0) {
                this.mPagerHost.setCurrentPager(i11);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        String currentPagerTag = this.mPagerHost.getCurrentPagerTag();
        if (currentPagerTag != null) {
            outState.putString("currentPager", currentPagerTag);
        }
    }

    public void setDefaultPager(int index) {
        this.mDefaultPager = null;
        this.mDefaultPagerIndex = index;
    }
}
