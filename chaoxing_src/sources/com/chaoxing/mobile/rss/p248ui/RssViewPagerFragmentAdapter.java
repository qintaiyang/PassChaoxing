package com.chaoxing.mobile.rss.p248ui;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.rss.RssChannelItemInfo;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerWithBarFragment;
import com.fanzhou.document.SearchResultInfo;
import com.fanzhou.scholarship.p293ui.BookDetailActivity;
import com.fanzhou.scholarship.p293ui.JournalDetailActivity;
import com.fanzhou.util.C26108n;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p1126yl.C41651g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RssViewPagerFragmentAdapter extends FragmentStatePagerAdapter {

    /* renamed from: g */
    public static final String f80722g = "RssViewPagerFragmentAdapter";

    /* renamed from: h */
    public static final int f80723h = 0;

    /* renamed from: i */
    public static final int f80724i = 1;

    /* renamed from: a */
    public Context f80725a;

    /* renamed from: b */
    public ArrayList<RssChannelItemInfo> f80726b;

    /* renamed from: c */
    public Fragment f80727c;

    /* renamed from: d */
    public String f80728d;

    /* renamed from: e */
    public String f80729e;

    /* renamed from: f */
    public int f80730f;

    public RssViewPagerFragmentAdapter(FragmentManager fm2) {
        super(fm2);
        this.f80728d = "";
    }

    /* renamed from: c */
    public void m86578c(RssChannelItemInfo channelItemInfo) {
        this.f80726b.add(channelItemInfo);
    }

    /* renamed from: d */
    public void m86579d(List<RssChannelItemInfo> tempChannelList) {
        this.f80726b.addAll(tempChannelList);
    }

    /* renamed from: e */
    public void m86580e() {
        this.f80726b.clear();
    }

    /* renamed from: f */
    public Fragment m86581f() {
        return this.f80727c;
    }

    /* renamed from: g */
    public void m86582g(int type) {
        this.f80730f = type;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.f80726b.size();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public Fragment getItem(int position) {
        RssChannelItemInfo rssChannelItemInfo = this.f80726b.get(position);
        if (rssChannelItemInfo.getResourceType() == 11) {
            Bundle bundle = new Bundle();
            SearchResultInfo searchResultInfoM168666e = C41651g.m168666e(rssChannelItemInfo);
            bundle.putInt(BookDetailActivity.f99068k, 3);
            bundle.putParcelable(BookDetailActivity.f99069l, searchResultInfoM168666e);
            bundle.putString(BookDetailActivity.f99071n, rssChannelItemInfo.getId());
            bundle.putString(BookDetailActivity.f99072o, rssChannelItemInfo.getArticle());
            return BookDetailActivity.BookDetailFragment.m105808O9(bundle);
        }
        if (rssChannelItemInfo.getResourceType() == 12) {
            JournalDetailActivity.JournalDetailFragment journalDetailFragment = new JournalDetailActivity.JournalDetailFragment();
            SearchResultInfo searchResultInfoM168666e2 = C41651g.m168666e(rssChannelItemInfo);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("searchResultInfo", searchResultInfoM168666e2);
            bundle2.putBoolean("isFromFavorite", true);
            journalDetailFragment.setArguments(bundle2);
            return journalDetailFragment;
        }
        if (rssChannelItemInfo.getResourceType() == 101) {
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setTitle(rssChannelItemInfo.getTitle());
            webViewerParams.setUrl(rssChannelItemInfo.getDeatilUrl());
            webViewerParams.setUseClientTool(0);
            webViewerParams.setHomeAction(C26108n.f100231e);
            webViewerParams.setHomeBroadcastAction(C26108n.f100232f);
            return WebAppViewerWithBarFragment.m93588nb(webViewerParams);
        }
        if (rssChannelItemInfo.getResourceType() != 102) {
            return this.f80730f == 1 ? rssChannelItemInfo.getVersion() == 0 ? RssArticleFragment.m86483y9(this.f80728d, position, rssChannelItemInfo) : NewRssArticleFragment.m86421P9(rssChannelItemInfo.getChnlUuid(), position, rssChannelItemInfo, rssChannelItemInfo.getCataId()) : (rssChannelItemInfo.getVersion() != 0 || rssChannelItemInfo.getArticle() == null || C33960f.m137136l(this.f80725a)) ? NewRssArticleFragment.m86421P9(this.f80728d, position, rssChannelItemInfo, this.f80729e) : RssArticleFragment.m86483y9(this.f80728d, position, rssChannelItemInfo);
        }
        WebViewerParams webViewerParams2 = new WebViewerParams();
        webViewerParams2.setUseClientTool(0);
        webViewerParams2.setTitle(rssChannelItemInfo.getTitle());
        webViewerParams2.setUrl(rssChannelItemInfo.getDeatilUrl());
        webViewerParams2.setUseClientTool(0);
        webViewerParams2.setHomeAction(C26108n.f100231e);
        return WebAppViewerWithBarFragment.m93588nb(webViewerParams2);
    }

    /* renamed from: h */
    public void m86583h(String cataId) {
        this.f80729e = cataId;
    }

    /* renamed from: i */
    public void m86584i(String uuid) {
        this.f80728d = uuid;
    }

    public RssViewPagerFragmentAdapter(FragmentManager fm2, ArrayList<RssChannelItemInfo> channelItemList, Context context) {
        super(fm2);
        this.f80728d = "";
        this.f80726b = channelItemList;
        this.f80725a = context;
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        return super.instantiateItem(container, position);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        super.setPrimaryItem(container, position, object);
        Fragment fragment = (Fragment) object;
        if (this.f80727c != fragment) {
            C6335d.m22919d().mo22909i(f80722g, "setPrimaryItem:" + position);
            this.f80727c = fragment;
            if (fragment instanceof RssArticleFragment) {
                ((RssArticleFragment) fragment).m86484A9();
            } else if (fragment instanceof NewRssArticleFragment) {
                ((NewRssArticleFragment) fragment).m86457U9();
                ((NewRssArticleFragment) this.f80727c).m86456T9();
            }
        }
    }
}
