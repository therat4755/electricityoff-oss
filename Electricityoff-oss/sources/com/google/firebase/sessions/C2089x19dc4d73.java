package com.google.firebase.sessions;

import com.google.firebase.FirebaseApp;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.dagger.internal.Factory;
import com.google.firebase.sessions.dagger.internal.Preconditions;
import javax.inject.Provider;

/* renamed from: com.google.firebase.sessions.FirebaseSessionsComponent_MainModule_Companion_ApplicationInfoFactory */
/* loaded from: classes3.dex */
public final class C2089x19dc4d73 implements Factory<ApplicationInfo> {
    private final Provider<FirebaseApp> firebaseAppProvider;

    public C2089x19dc4d73(Provider<FirebaseApp> provider) {
        this.firebaseAppProvider = provider;
    }

    @Override // javax.inject.Provider
    public ApplicationInfo get() {
        return applicationInfo(this.firebaseAppProvider.get());
    }

    public static C2089x19dc4d73 create(Provider<FirebaseApp> provider) {
        return new C2089x19dc4d73(provider);
    }

    public static ApplicationInfo applicationInfo(FirebaseApp firebaseApp) {
        return (ApplicationInfo) Preconditions.checkNotNullFromProvides(FirebaseSessionsComponent.MainModule.INSTANCE.applicationInfo(firebaseApp));
    }
}
