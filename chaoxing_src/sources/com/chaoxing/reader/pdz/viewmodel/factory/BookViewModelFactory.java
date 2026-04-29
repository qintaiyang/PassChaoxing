package com.chaoxing.reader.pdz.viewmodel.factory;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.reader.pdz.viewmodel.BaseBookViewModel;
import java.lang.reflect.InvocationTargetException;
import p929rq.C39599g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class BookViewModelFactory extends ViewModelProvider.AndroidViewModelFactory {

    /* renamed from: a */
    public Application f89322a;

    /* renamed from: b */
    public C39599g f89323b;

    @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    @NonNull
    public <T extends ViewModel> T create(@NonNull Class<T> cls) {
        if (!BaseBookViewModel.class.isAssignableFrom(cls)) {
            return (T) super.create(cls);
        }
        try {
            return cls.getConstructor(Application.class, C39599g.class).newInstance(this.f89322a, this.f89323b);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        } catch (NoSuchMethodException e13) {
            throw new RuntimeException("Cannot create an instance of " + cls, e13);
        } catch (InvocationTargetException e14) {
            throw new RuntimeException("Cannot create an instance of " + cls, e14);
        }
    }

    public BookViewModelFactory(@NonNull Application application, C39599g bookStorage) {
        super(application);
        this.f89322a = application;
        this.f89323b = bookStorage;
    }
}
