package expo.modules.localization;

import android.content.Context;
import android.content.res.Configuration;
import expo.modules.core.interfaces.ApplicationLifecycleListener;
import expo.modules.core.interfaces.Package;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: LocalizationPackage.kt */
@Metadata(m636d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, m637d2 = {"Lexpo/modules/localization/LocalizationPackage;", "Lexpo/modules/core/interfaces/Package;", "<init>", "()V", "createApplicationLifecycleListeners", "", "Lexpo/modules/core/interfaces/ApplicationLifecycleListener;", "context", "Landroid/content/Context;", "expo-localization_release"}, m638k = 1, m639mv = {2, 1, 0}, m641xi = 48)
/* loaded from: classes3.dex */
public final class LocalizationPackage implements Package {
    @Override // expo.modules.core.interfaces.Package
    public List<ApplicationLifecycleListener> createApplicationLifecycleListeners(Context context) {
        return CollectionsKt.listOf(new ApplicationLifecycleListener() { // from class: expo.modules.localization.LocalizationPackage.createApplicationLifecycleListeners.1
            @Override // expo.modules.core.interfaces.ApplicationLifecycleListener
            public void onConfigurationChanged(Configuration newConfig) {
                super.onConfigurationChanged(newConfig);
                Notifier.INSTANCE.onConfigurationChanged();
            }
        });
    }
}
