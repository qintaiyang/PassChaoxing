package p1097xs;

import com.squareup.moshi.InterfaceC30153g;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p1133ys.C41760a;
import p1133ys.C41761b;
import p1133ys.C41762c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xs.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41471c implements InterfaceC41469a<String, C41762c> {

    /* renamed from: a */
    public static final Pattern f150789a = Pattern.compile("([^:\\s]+)\\s*:\\s*([^:\\s]+)");

    @Override // p1097xs.InterfaceC41469a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C41762c mo167859b(String str) {
        if (str == null || str.trim().isEmpty()) {
            return new C41762c(C41760a.f151453n, null, null);
        }
        Scanner scanner = new Scanner(new StringReader(str));
        scanner.useDelimiter("\n");
        String next = scanner.next();
        ArrayList arrayList = new ArrayList();
        while (true) {
            Pattern pattern = f150789a;
            if (!scanner.hasNext(pattern)) {
                break;
            }
            Matcher matcher = pattern.matcher(scanner.next());
            if (matcher.find()) {
                arrayList.add(new C41761b(matcher.group(1), matcher.group(2)));
            }
        }
        scanner.useDelimiter(InterfaceC30153g.f114645I);
        return new C41762c(C41760a.m168867a(next), arrayList, scanner.hasNext() ? scanner.next() : "");
    }
}
