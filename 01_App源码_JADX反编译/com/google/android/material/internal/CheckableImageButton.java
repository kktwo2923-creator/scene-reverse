package com.google.android.material.internal;

import a.qt1;
import a.sv;
import a.tu1;
import a.un;
import android.R;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Checkable;

/* loaded from: classes.dex */
public class CheckableImageButton extends un implements Checkable {
    public static final int[] i = {R.attr.state_checked};
    public boolean f;
    public boolean g;
    public boolean h;

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.omarea.vtools.R.attr.imageButtonStyle);
        this.g = true;
        this.h = true;
        qt1.o(this, new tu1(2, this));
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.f;
    }

    @Override // android.widget.ImageView, android.view.View
    public final int[] onCreateDrawableState(int i2) {
        return this.f ? View.mergeDrawableStates(super.onCreateDrawableState(i2 + 1), i) : super.onCreateDrawableState(i2);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof sv)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        sv svVar = (sv) parcelable;
        super.onRestoreInstanceState(svVar.c);
        setChecked(svVar.e);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        sv svVar = new sv(super.onSaveInstanceState());
        svVar.e = this.f;
        return svVar;
    }

    public void setCheckable(boolean z) {
        if (this.g != z) {
            this.g = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.g || this.f == z) {
            return;
        }
        this.f = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.h = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.h) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.f);
    }
}
