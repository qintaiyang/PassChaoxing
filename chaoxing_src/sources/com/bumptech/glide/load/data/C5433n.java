package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.UriMatcher;
import android.net.Uri;
import android.provider.ContactsContract;
import androidx.annotation.NonNull;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.data.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5433n extends AbstractC5431l<InputStream> {

    /* renamed from: e */
    public static final int f15839e = 1;

    /* renamed from: f */
    public static final int f15840f = 2;

    /* renamed from: g */
    public static final int f15841g = 3;

    /* renamed from: h */
    public static final int f15842h = 4;

    /* renamed from: i */
    public static final int f15843i = 5;

    /* renamed from: j */
    public static final UriMatcher f15844j;

    /* renamed from: i */
    public final InputStream m17663i(ContentResolver contentResolver, Uri uri) {
        return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
    }

    static {
        UriMatcher uriMatcher = new UriMatcher(-1);
        f15844j = uriMatcher;
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/lookup/*", 1);
        uriMatcher.addURI("com.android.contacts", "contacts/#/photo", 2);
        uriMatcher.addURI("com.android.contacts", "contacts/#", 3);
        uriMatcher.addURI("com.android.contacts", "contacts/#/display_photo", 4);
        uriMatcher.addURI("com.android.contacts", "phone_lookup/*", 5);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC5423d
    @NonNull
    /* renamed from: a */
    public Class<InputStream> mo17628a() {
        return InputStream.class;
    }

    /* renamed from: h */
    public final InputStream m17662h(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        int iMatch = f15844j.match(uri);
        if (iMatch != 1) {
            if (iMatch == 3) {
                return m17663i(contentResolver, uri);
            }
            if (iMatch != 5) {
                return contentResolver.openInputStream(uri);
            }
        }
        Uri uriLookupContact = ContactsContract.Contacts.lookupContact(contentResolver, uri);
        if (uriLookupContact != null) {
            return m17663i(contentResolver, uriLookupContact);
        }
        throw new FileNotFoundException("Contact cannot be found");
    }

    public C5433n(ContentResolver contentResolver, Uri uri) {
        super(contentResolver, uri);
    }

    @Override // com.bumptech.glide.load.data.AbstractC5431l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public void mo17629d(InputStream inputStream) throws IOException {
        inputStream.close();
    }

    @Override // com.bumptech.glide.load.data.AbstractC5431l
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public InputStream mo17630e(Uri uri, ContentResolver contentResolver) throws FileNotFoundException {
        InputStream inputStreamM17662h = m17662h(uri, contentResolver);
        if (inputStreamM17662h != null) {
            return inputStreamM17662h;
        }
        throw new FileNotFoundException("InputStream is null for " + uri);
    }
}
