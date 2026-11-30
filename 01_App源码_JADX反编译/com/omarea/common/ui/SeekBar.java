package com.omarea.common.ui;

import a.bb1;
import a.k20;
import a.lj1;
import a.lx;
import a.wr0;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class SeekBar extends LinearLayout {
    public static final /* synthetic */ int i = 0;
    public final android.widget.SeekBar c;
    public final TextView d;
    public wr0 e;
    public SeekBar.OnSeekBarChangeListener f;
    public wr0 g;
    public int h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeekBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        this.e = new k20(1, this);
        View inflate = LayoutInflater.from(context).inflate(R.layout.view_seekbar, (ViewGroup) this, true);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, bb1.c);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr… R.styleable.ProgressBar)");
        setAlpha(1.0f);
        View findViewById = inflate.findViewById(R.id.seekbar);
        xk1.z(findViewById, "view.findViewById(R.id.seekbar)");
        this.c = (android.widget.SeekBar) findViewById;
        View findViewById2 = inflate.findViewById(R.id.value);
        xk1.z(findViewById2, "view.findViewById(R.id.value)");
        this.d = (TextView) findViewById2;
        int integer = obtainStyledAttributes.getInteger(1, 0);
        int integer2 = obtainStyledAttributes.getInteger(0, 100);
        int integer3 = obtainStyledAttributes.getInteger(2, 0);
        setMin(integer);
        setMax(integer2);
        setProgress(integer3);
        android.widget.SeekBar seekBar = this.c;
        if (seekBar == null) {
            xk1.C1("seekBar");
            throw null;
        }
        seekBar.setOnSeekBarChangeListener(new lj1(this));
        a();
    }

    public final void a() {
        TextView textView = this.d;
        if (textView != null) {
            textView.setText((CharSequence) this.e.i(Integer.valueOf(getProgress())));
        } else {
            xk1.C1("textView");
            throw null;
        }
    }

    public final int getMax() {
        android.widget.SeekBar seekBar = this.c;
        if (seekBar != null) {
            return seekBar.getMax() + this.h;
        }
        xk1.C1("seekBar");
        throw null;
    }

    public final int getMin() {
        return this.h;
    }

    public final int getProgress() {
        android.widget.SeekBar seekBar = this.c;
        if (seekBar != null) {
            return seekBar.getProgress() + this.h;
        }
        xk1.C1("seekBar");
        throw null;
    }

    public final void setFormatter(wr0 wr0Var) {
        xk1.A(wr0Var, "formatter");
        this.e = wr0Var;
    }

    public final void setMax(int i2) {
        android.widget.SeekBar seekBar = this.c;
        if (seekBar != null) {
            seekBar.setMax(i2 - this.h);
        } else {
            xk1.C1("seekBar");
            throw null;
        }
    }

    public final void setMin(int i2) {
        this.h = i2;
    }

    public final void setOnChange(wr0 wr0Var) {
        xk1.A(wr0Var, "listener");
        this.g = wr0Var;
    }

    public final void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        xk1.A(onSeekBarChangeListener, "listener");
        this.f = onSeekBarChangeListener;
    }

    public final void setProgress(int i2) {
        android.widget.SeekBar seekBar = this.c;
        if (seekBar == null) {
            xk1.C1("seekBar");
            throw null;
        }
        seekBar.setProgress(i2 - this.h);
        post(new lx(13, this));
    }
}
