package coil3;

import android.content.Context;
import androidx.concurrent.futures.C0181xc40028dd;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SingletonImageLoader.kt */
@Metadata(m636d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0007H\u0007J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u0011\u001a\u00020\fH\u0007J\u0014\u0010\u0012\u001a\u00020\u00072\n\u0010\b\u001a\u00060\tj\u0002`\nH\u0002R\u0011\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u0004¨\u0006\u0014"}, m637d2 = {"Lcoil3/SingletonImageLoader;", "", "<init>", "()V", "reference", "Lkotlinx/atomicfu/AtomicRef;", "get", "Lcoil3/ImageLoader;", "context", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "setSafe", "", "factory", "Lcoil3/SingletonImageLoader$Factory;", "setUnsafe", "imageLoader", "reset", "newImageLoader", "Factory", "coil_release"}, m638k = 1, m639mv = {2, 0, 0}, m641xi = 48)
/* loaded from: classes.dex */
public final class SingletonImageLoader {
    public static final SingletonImageLoader INSTANCE = new SingletonImageLoader();
    private static final /* synthetic */ C0849x535a4b86 singletonImageLoader$VolatileWrapper$atomicfu$private = new C0849x535a4b86(null);

    /* compiled from: SingletonImageLoader.kt */
    @Metadata(m636d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u00020\u00032\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m637d2 = {"Lcoil3/SingletonImageLoader$Factory;", "", "newImageLoader", "Lcoil3/ImageLoader;", "context", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "coil_release"}, m638k = 1, m639mv = {2, 0, 0}, m641xi = 48)
    public interface Factory {
        ImageLoader newImageLoader(Context context);
    }

    private final /* synthetic */ Object updateAndGet$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, ? extends Object> function1) {
        Object obj2;
        Object objInvoke;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
            objInvoke = function1.invoke(obj2);
        } while (!C0181xc40028dd.m7m(atomicReferenceFieldUpdater, obj, obj2, objInvoke));
        return objInvoke;
    }

    private SingletonImageLoader() {
    }

    @JvmStatic
    public static final ImageLoader get(Context context) {
        Object obj = C0849x535a4b86.reference$volatile$FU.get(singletonImageLoader$VolatileWrapper$atomicfu$private);
        ImageLoader imageLoader = obj instanceof ImageLoader ? (ImageLoader) obj : null;
        return imageLoader == null ? INSTANCE.newImageLoader(context) : imageLoader;
    }

    @JvmStatic
    public static final void setSafe(Factory factory) {
        Object obj = C0849x535a4b86.reference$volatile$FU.get(singletonImageLoader$VolatileWrapper$atomicfu$private);
        if (obj instanceof ImageLoader) {
            if (SingletonImageLoaderKt.isDefault((ImageLoader) obj)) {
                throw new IllegalStateException("The singleton image loader has already been created. This indicates that\n                    'setSafe' is being called after the first 'get' call. Ensure that 'setSafe' is\n                    called before any Coil API usages (e.g. `load`, `AsyncImage`,\n                    `rememberAsyncImagePainter`, etc.).".toString());
            }
        } else {
            C0181xc40028dd.m7m(C0849x535a4b86.reference$volatile$FU, singletonImageLoader$VolatileWrapper$atomicfu$private, obj, factory);
        }
    }

    @JvmStatic
    public static final void setUnsafe(ImageLoader imageLoader) {
        C0849x535a4b86.reference$volatile$FU.set(singletonImageLoader$VolatileWrapper$atomicfu$private, imageLoader);
    }

    @JvmStatic
    public static final void setUnsafe(Factory factory) {
        C0849x535a4b86.reference$volatile$FU.set(singletonImageLoader$VolatileWrapper$atomicfu$private, factory);
    }

    @JvmStatic
    public static final void reset() {
        C0849x535a4b86.reference$volatile$FU.set(singletonImageLoader$VolatileWrapper$atomicfu$private, null);
    }

    private final ImageLoader newImageLoader(Context context) {
        ImageLoader imageLoader;
        C0849x535a4b86 c0849x535a4b86 = singletonImageLoader$VolatileWrapper$atomicfu$private;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0849x535a4b86.reference$volatile$FU;
        ImageLoader imageLoaderNewImageLoader = null;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(c0849x535a4b86);
            if (obj instanceof ImageLoader) {
                imageLoader = imageLoaderNewImageLoader;
                imageLoaderNewImageLoader = (ImageLoader) obj;
            } else {
                if (imageLoaderNewImageLoader == null) {
                    Factory factory = obj instanceof Factory ? (Factory) obj : null;
                    if (factory == null || (imageLoaderNewImageLoader = factory.newImageLoader(context)) == null) {
                        Factory factoryApplicationImageLoaderFactory = SingletonImageLoader_androidKt.applicationImageLoaderFactory(context);
                        imageLoaderNewImageLoader = factoryApplicationImageLoaderFactory != null ? factoryApplicationImageLoaderFactory.newImageLoader(context) : SingletonImageLoaderKt.DefaultSingletonImageLoaderFactory.newImageLoader(context);
                    }
                }
                imageLoader = imageLoaderNewImageLoader;
            }
            if (C0181xc40028dd.m7m(atomicReferenceFieldUpdater, c0849x535a4b86, obj, imageLoaderNewImageLoader)) {
                Intrinsics.checkNotNull(imageLoaderNewImageLoader, "null cannot be cast to non-null type coil3.ImageLoader");
                return imageLoaderNewImageLoader;
            }
            imageLoaderNewImageLoader = imageLoader;
        }
    }
}
