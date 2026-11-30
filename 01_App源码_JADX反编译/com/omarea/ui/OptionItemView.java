package com.omarea.ui;

import a.cb1;
import a.ez;
import a.gz;
import a.xk1;
import a.yw;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class OptionItemView extends LinearLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptionItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xk1.A(context, "context");
        setOrientation(0);
        setGravity(16);
        if (getMinimumHeight() == 0) {
            setMinimumHeight((int) (getResources().getDisplayMetrics().density * 65.0f));
        }
        if (getBackground() == null) {
            Object obj = gz.f201a;
            setBackground(ez.b(context, R.drawable.krscript_item_ripple));
        }
        LayoutInflater.from(context).inflate(R.layout.scene_option_item, (ViewGroup) this, true);
        View findViewById = findViewById(R.id.option_item_icon);
        xk1.z(findViewById, "findViewById(R.id.option_item_icon)");
        ImageView imageView = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.option_item_title);
        xk1.z(findViewById2, "findViewById(R.id.option_item_title)");
        TextView textView = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.option_item_desc);
        xk1.z(findViewById3, "findViewById(R.id.option_item_desc)");
        TextView textView2 = (TextView) findViewById3;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.c, 0, 0);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…temView, defStyleAttr, 0)");
        try {
            Drawable drawable = obtainStyledAttributes.getDrawable(3);
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
            int color = obtainStyledAttributes.hasValue(1) ? obtainStyledAttributes.getColor(1, 0) : context.getColor(R.color.colorSecondary);
            imageView.setImageTintList(ColorStateList.valueOf(color));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.card_bg_radius));
            gradientDrawable.setColor(yw.d(color, 37));
            imageView.setBackground(gradientDrawable);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, -1);
            if (dimensionPixelSize >= 0) {
                imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            }
            String string = obtainStyledAttributes.getString(4);
            if (string != null) {
                textView.setText(string);
            }
            String string2 = obtainStyledAttributes.getString(0);
            if (string2 != null) {
                if (string2.length() == 0) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(string2);
                }
            }
            obtainStyledAttributes.recycle();
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.enabled});
            xk1.z(obtainStyledAttributes2, "context.obtainStyledAttr…(android.R.attr.enabled))");
            try {
                setEnabled(obtainStyledAttributes2.getBoolean(0, true));
            } finally {
                obtainStyledAttributes2.recycle();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }
}
