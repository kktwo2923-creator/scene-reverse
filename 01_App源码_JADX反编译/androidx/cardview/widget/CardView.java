package androidx.cardview.widget;

import a.db1;
import a.gf1;
import a.mz;
import a.sn;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] h = {R.attr.colorBackground};
    public static final mz i = new mz();
    public boolean c;
    public boolean d;
    public final Rect e;
    public final Rect f;
    public final sn g;

    public CardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.omarea.vtools.R.attr.cardViewStyle);
        ColorStateList valueOf;
        Rect rect = new Rect();
        this.e = rect;
        this.f = new Rect();
        sn snVar = new sn(this);
        this.g = snVar;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, db1.f102a, com.omarea.vtools.R.attr.cardViewStyle, com.omarea.vtools.R.style.CardView);
        if (obtainStyledAttributes.hasValue(2)) {
            valueOf = obtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray obtainStyledAttributes2 = getContext().obtainStyledAttributes(h);
            int color = obtainStyledAttributes2.getColor(0, 0);
            obtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            valueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.omarea.vtools.R.color.cardview_light_background) : getResources().getColor(com.omarea.vtools.R.color.cardview_dark_background));
        }
        float dimension = obtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = obtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = obtainStyledAttributes.getDimension(5, 0.0f);
        this.c = obtainStyledAttributes.getBoolean(7, false);
        this.d = obtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = obtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = obtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = obtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = obtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.getDimensionPixelSize(1, 0);
        obtainStyledAttributes.recycle();
        mz mzVar = i;
        gf1 gf1Var = new gf1(dimension, valueOf);
        snVar.d = gf1Var;
        ((CardView) snVar.e).setBackgroundDrawable(gf1Var);
        CardView cardView = (CardView) snVar.e;
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        mzVar.S(dimension3, snVar);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((gf1) ((Drawable) this.g.d)).h;
    }

    public float getCardElevation() {
        return ((CardView) this.g.e).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.e.left;
    }

    public int getContentPaddingRight() {
        return this.e.right;
    }

    public int getContentPaddingTop() {
        return this.e.top;
    }

    public float getMaxCardElevation() {
        return ((gf1) ((Drawable) this.g.d)).e;
    }

    public boolean getPreventCornerOverlap() {
        return this.d;
    }

    public float getRadius() {
        return ((gf1) ((Drawable) this.g.d)).f183a;
    }

    public boolean getUseCompatPadding() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        ColorStateList valueOf = ColorStateList.valueOf(i2);
        gf1 gf1Var = (gf1) ((Drawable) this.g.d);
        if (valueOf == null) {
            gf1Var.getClass();
            valueOf = ColorStateList.valueOf(0);
        }
        gf1Var.h = valueOf;
        gf1Var.b.setColor(valueOf.getColorForState(gf1Var.getState(), gf1Var.h.getDefaultColor()));
        gf1Var.invalidateSelf();
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        gf1 gf1Var = (gf1) ((Drawable) this.g.d);
        if (colorStateList == null) {
            gf1Var.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        gf1Var.h = colorStateList;
        gf1Var.b.setColor(colorStateList.getColorForState(gf1Var.getState(), gf1Var.h.getDefaultColor()));
        gf1Var.invalidateSelf();
    }

    public void setCardElevation(float f) {
        ((CardView) this.g.e).setElevation(f);
    }

    public void setMaxCardElevation(float f) {
        i.S(f, this.g);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        super.setMinimumWidth(i2);
    }

    @Override // android.view.View
    public final void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.d) {
            this.d = z;
            mz mzVar = i;
            sn snVar = this.g;
            mzVar.S(((gf1) ((Drawable) snVar.d)).e, snVar);
        }
    }

    public void setRadius(float f) {
        gf1 gf1Var = (gf1) ((Drawable) this.g.d);
        if (f == gf1Var.f183a) {
            return;
        }
        gf1Var.f183a = f;
        gf1Var.b(null);
        gf1Var.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z) {
        if (this.c != z) {
            this.c = z;
            mz mzVar = i;
            sn snVar = this.g;
            mzVar.S(((gf1) ((Drawable) snVar.d)).e, snVar);
        }
    }
}
