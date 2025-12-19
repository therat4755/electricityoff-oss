package com.facebook.imagepipeline.transformation;

import android.graphics.Bitmap;
import com.facebook.react.uimanager.ViewProps;
import kotlin.Metadata;

/* compiled from: BitmapTransformation.kt */
@Metadata(m636d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m637d2 = {"Lcom/facebook/imagepipeline/transformation/BitmapTransformation;", "", ViewProps.TRANSFORM, "", "bitmap", "Landroid/graphics/Bitmap;", "modifiesTransparency", "", "imagepipeline-base_release"}, m638k = 1, m639mv = {2, 0, 0}, m641xi = 48)
/* loaded from: classes.dex */
public interface BitmapTransformation {
    boolean modifiesTransparency();

    void transform(Bitmap bitmap);
}
