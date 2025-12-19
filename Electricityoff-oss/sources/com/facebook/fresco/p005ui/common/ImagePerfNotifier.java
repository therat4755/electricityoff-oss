package com.facebook.fresco.p005ui.common;

import kotlin.Metadata;

/* compiled from: ImagePerfNotifier.kt */
@Metadata(m636d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, m637d2 = {"Lcom/facebook/fresco/ui/common/ImagePerfNotifier;", "", "notifyVisibilityUpdated", "", "state", "Lcom/facebook/fresco/ui/common/ImagePerfState;", "visibilityState", "Lcom/facebook/fresco/ui/common/VisibilityState;", "notifyStatusUpdated", "imageLoadStatus", "Lcom/facebook/fresco/ui/common/ImageLoadStatus;", "ui-common_release"}, m638k = 1, m639mv = {2, 0, 0}, m641xi = 48)
/* loaded from: classes.dex */
public interface ImagePerfNotifier {
    void notifyStatusUpdated(ImagePerfState state, ImageLoadStatus imageLoadStatus);

    void notifyVisibilityUpdated(ImagePerfState state, VisibilityState visibilityState);
}
