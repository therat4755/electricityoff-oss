package com.horcrux.svg;

import android.graphics.Rect;
import android.graphics.RectF;
import com.facebook.react.bridge.Dynamic;
import com.horcrux.svg.FilterProperties;
import com.horcrux.svg.SVGLength;

/* loaded from: classes3.dex */
public class FilterRegion {

    /* renamed from: mH */
    SVGLength f502mH;

    /* renamed from: mW */
    SVGLength f503mW;

    /* renamed from: mX */
    SVGLength f504mX;

    /* renamed from: mY */
    SVGLength f505mY;

    public void setX(Dynamic dynamic) {
        this.f504mX = SVGLength.from(dynamic);
    }

    public void setY(Dynamic dynamic) {
        this.f505mY = SVGLength.from(dynamic);
    }

    public void setWidth(Dynamic dynamic) {
        this.f503mW = SVGLength.from(dynamic);
    }

    public void setHeight(Dynamic dynamic) {
        this.f502mH = SVGLength.from(dynamic);
    }

    private double getRelativeOrDefault(VirtualView virtualView, SVGLength sVGLength, float f, double d) {
        return (sVGLength == null || sVGLength.unit == SVGLength.UnitType.UNKNOWN) ? d : virtualView.relativeOn(sVGLength, f);
    }

    public Rect getCropRect(VirtualView virtualView, FilterProperties.Units units, RectF rectF) {
        double dRelativeOnFraction;
        double relativeOrDefault;
        double dRelativeOnFraction2;
        double dRelativeOnFraction3;
        if (rectF == null) {
            return new Rect(0, 0, 0, 0);
        }
        if (units == FilterProperties.Units.OBJECT_BOUNDING_BOX) {
            dRelativeOnFraction = rectF.left + virtualView.relativeOnFraction(this.f504mX, rectF.width());
            dRelativeOnFraction3 = rectF.top + virtualView.relativeOnFraction(this.f505mY, rectF.height());
            dRelativeOnFraction2 = virtualView.relativeOnFraction(this.f503mW, rectF.width());
            relativeOrDefault = virtualView.relativeOnFraction(this.f502mH, rectF.height());
        } else {
            float canvasWidth = virtualView.getSvgView().getCanvasWidth();
            float canvasHeight = virtualView.getSvgView().getCanvasHeight();
            double relativeOrDefault2 = getRelativeOrDefault(virtualView, this.f504mX, canvasWidth, rectF.left);
            double relativeOrDefault3 = getRelativeOrDefault(virtualView, this.f505mY, canvasHeight, rectF.top);
            double relativeOrDefault4 = getRelativeOrDefault(virtualView, this.f503mW, canvasWidth, rectF.width());
            dRelativeOnFraction = relativeOrDefault2;
            relativeOrDefault = getRelativeOrDefault(virtualView, this.f502mH, canvasHeight, rectF.height());
            dRelativeOnFraction2 = relativeOrDefault4;
            dRelativeOnFraction3 = relativeOrDefault3;
        }
        return new Rect((int) dRelativeOnFraction, (int) dRelativeOnFraction3, (int) (dRelativeOnFraction + dRelativeOnFraction2), (int) (dRelativeOnFraction3 + relativeOrDefault));
    }
}
