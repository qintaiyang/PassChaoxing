package gi;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.group.TopicImage;
import com.chaoxing.mobile.imagecompare.ImageCompareActivity;
import com.chaoxing.mobile.imagecompare.model.ImageItem;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gi.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C33360b {
    /* renamed from: a */
    public static ArrayList<ImageItem> m135202a(List<String> showImage1, List<TopicImage> showImage2, int currentPosition) {
        String imgUrl;
        String str;
        ArrayList<ImageItem> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        if (showImage1 == null || showImage1.isEmpty()) {
            imgUrl = "";
            if (showImage2 != null && !showImage2.isEmpty()) {
                TopicImage topicImage = showImage2.size() > currentPosition ? showImage2.get(currentPosition) : showImage2.get(0);
                imgUrl = topicImage != null ? topicImage.getImgUrl() : "";
                for (TopicImage topicImage2 : showImage2) {
                    if (topicImage2 != topicImage) {
                        ImageItem imageItem = new ImageItem();
                        imageItem.setImageUrl(topicImage2.getImgUrl());
                        arrayList2.add(imageItem);
                    }
                }
            }
            str = imgUrl;
        } else {
            str = showImage1.size() > currentPosition ? showImage1.get(currentPosition) : showImage1.get(0);
            for (String str2 : showImage1) {
                if (!C26117w.m106852d(str2, str)) {
                    ImageItem imageItem2 = new ImageItem();
                    imageItem2.setImageUrl(str2);
                    arrayList2.add(imageItem2);
                }
            }
        }
        ImageItem imageItem3 = new ImageItem();
        imageItem3.setImageUrl(str);
        arrayList.add(imageItem3);
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* renamed from: b */
    public static void m135203b(FragmentActivity activity, ArrayList<ImageItem> list, int position) {
        Intent intent = new Intent(activity, (Class<?>) ImageCompareActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("imageList", list);
        intent.putExtras(bundle);
        activity.startActivity(intent);
    }
}
