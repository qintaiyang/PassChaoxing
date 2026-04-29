package androidx.test.espresso.action;

import android.net.Uri;
import android.text.Spanned;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.core.internal.deps.guava.base.Preconditions;
import androidx.test.espresso.core.internal.deps.guava.collect.Lists;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.espresso.util.HumanReadables;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import org.hamcrest.Matcher;
import org.hamcrest.Matchers;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class OpenLinkAction implements ViewAction {
    private final Matcher<String> linkTextMatcher;
    private final Matcher<Uri> uriMatcher;

    @Override // androidx.test.espresso.ViewAction
    public String getDescription() {
        return String.format(Locale.ROOT, "open link with text %s and uri %s", this.linkTextMatcher, this.uriMatcher);
    }

    @Override // androidx.test.espresso.ViewAction
    public void perform(UiController uiController, View view) {
        TextView textView = (TextView) view;
        String string = textView.getText().toString();
        URLSpan[] urls = textView.getUrls();
        Spanned spanned = (Spanned) textView.getText();
        ArrayList arrayListNewArrayList = Lists.newArrayList();
        int length = urls.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                throw new PerformException.Builder().withActionDescription(getDescription()).withViewDescription(HumanReadables.describe(view)).withCause(new RuntimeException(String.format(Locale.ROOT, "Link with text '%s' and uri '%s' not found. List of links found in this view: %s\nList of uris: %s", this.linkTextMatcher, this.uriMatcher, arrayListNewArrayList, Arrays.asList(urls)))).build();
            }
            URLSpan uRLSpan = urls[i11];
            int spanStart = spanned.getSpanStart(uRLSpan);
            boolean z11 = spanStart != -1;
            Preconditions.checkState(z11, "Unable to get start of text associated with url: " + String.valueOf(uRLSpan));
            int spanEnd = spanned.getSpanEnd(uRLSpan);
            boolean z12 = spanEnd != -1;
            Preconditions.checkState(z12, "Unable to get end of text associated with url: " + String.valueOf(uRLSpan));
            String strSubstring = string.substring(spanStart, spanEnd);
            arrayListNewArrayList.add(strSubstring);
            if (this.linkTextMatcher.matches(strSubstring) && this.uriMatcher.matches(Uri.parse(uRLSpan.getURL()))) {
                uRLSpan.onClick(view);
                return;
            }
            i11++;
        }
    }

    public OpenLinkAction(Matcher<String> matcher, Matcher<Uri> matcher2) {
        this.linkTextMatcher = (Matcher) Preconditions.checkNotNull(matcher);
        this.uriMatcher = (Matcher) Preconditions.checkNotNull(matcher2);
    }

    @Override // androidx.test.espresso.ViewAction
    public Matcher<View> getConstraints() {
        return Matchers.allOf(ViewMatchers.isDisplayed(), ViewMatchers.isAssignableFrom(TextView.class), ViewMatchers.hasLinks());
    }
}
