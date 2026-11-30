package com.omarea.ui;

import a.cb1;
import a.xk1;
import a.yw;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class SwitchOptionItemView extends LinearLayout implements Checkable {
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final Switch f;
    public final ImageView g;
    public final boolean h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchOptionItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        xk1.A(context, "context");
        setOrientation(0);
        setGravity(16);
        setClickable(true);
        if (getMinimumHeight() == 0) {
            setMinimumHeight((int) (getResources().getDisplayMetrics().density * 60.0f));
        }
        LayoutInflater.from(context).inflate(R.layout.scene_switch_option_item, (ViewGroup) this, true);
        View findViewById = findViewById(R.id.switch_option_item_icon);
        xk1.z(findViewById, "findViewById(R.id.switch_option_item_icon)");
        ImageView imageView = (ImageView) findViewById;
        this.c = imageView;
        View findViewById2 = findViewById(R.id.switch_option_item_title);
        xk1.z(findViewById2, "findViewById(R.id.switch_option_item_title)");
        TextView textView = (TextView) findViewById2;
        this.d = textView;
        View findViewById3 = findViewById(R.id.switch_option_item_desc);
        xk1.z(findViewById3, "findViewById(R.id.switch_option_item_desc)");
        TextView textView2 = (TextView) findViewById3;
        this.e = textView2;
        View findViewById4 = findViewById(R.id.switch_option_item_switch);
        xk1.z(findViewById4, "findViewById(R.id.switch_option_item_switch)");
        Switch r5 = (Switch) findViewById4;
        this.f = r5;
        View findViewById5 = findViewById(R.id.switch_option_item_arrow);
        xk1.z(findViewById5, "findViewById(R.id.switch_option_item_arrow)");
        ImageView imageView2 = (ImageView) findViewById5;
        this.g = imageView2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.e, 0, 0);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…temView, defStyleAttr, 0)");
        try {
            Drawable drawable = obtainStyledAttributes.getDrawable(4);
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
            int color = obtainStyledAttributes.hasValue(2) ? obtainStyledAttributes.getColor(2, 0) : context.getColor(R.color.colorSecondary);
            imageView.setImageTintList(ColorStateList.valueOf(color));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(getResources().getDimension(R.dimen.card_bg_radius));
            gradientDrawable.setColor(yw.d(color, 37));
            imageView.setBackground(gradientDrawable);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(3, -1);
            if (dimensionPixelSize >= 0) {
                imageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            }
            String string = obtainStyledAttributes.getString(5);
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
            boolean z = obtainStyledAttributes.getBoolean(1, false);
            this.h = z;
            obtainStyledAttributes.recycle();
            if (z) {
                r5.setVisibility(8);
                imageView2.setVisibility(0);
            }
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.enabled, android.R.attr.checked});
            xk1.z(obtainStyledAttributes2, "context.obtainStyledAttr…R.attr.checked)\n        )");
            try {
                setEnabled(obtainStyledAttributes2.getBoolean(0, true));
                setChecked(obtainStyledAttributes2.getBoolean(1, false));
            } finally {
                obtainStyledAttributes2.recycle();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final TextView getDescView() {
        return this.e;
    }

    public final TextView getTitleView() {
        return this.d;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.i;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        xk1.A(motionEvent, "ev");
        if (motionEvent.getActionMasked() == 0) {
            Switch r0 = this.f;
            if (r0.getVisibility() == 0) {
                Rect rect = new Rect();
                r0.getHitRect(rect);
                if (rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                    return true;
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (!isEnabled()) {
            return false;
        }
        toggle();
        return super.performClick();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (this.i != z) {
            this.i = z;
            this.f.setChecked(z);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f.setEnabled(z);
        this.d.setEnabled(z);
        this.e.setEnabled(z);
        this.c.setEnabled(z);
        this.g.setEnabled(z);
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        if (this.h) {
            return;
        }
        setChecked(!this.i);
    }
}
