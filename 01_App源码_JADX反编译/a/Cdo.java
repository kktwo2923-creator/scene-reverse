package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import com.omarea.vtools.R;

/* renamed from: a.do, reason: invalid class name */
/* loaded from: classes.dex */
public final class Cdo extends yn {
    public final SeekBar d;
    public Drawable e;
    public ColorStateList f;
    public PorterDuff.Mode g;
    public boolean h;
    public boolean i;

    public Cdo(SeekBar seekBar) {
        super(seekBar);
        this.f = null;
        this.g = null;
        this.h = false;
        this.i = false;
        this.d = seekBar;
    }

    @Override // a.yn
    public final void a(AttributeSet attributeSet, int i) {
        super.a(attributeSet, R.attr.seekBarStyle);
        SeekBar seekBar = this.d;
        Context context = seekBar.getContext();
        int[] iArr = mb1.g;
        ql G = ql.G(context, attributeSet, iArr, R.attr.seekBarStyle);
        qt1.n(seekBar, seekBar.getContext(), iArr, attributeSet, (TypedArray) G.e, R.attr.seekBarStyle);
        Drawable m = G.m(0);
        if (m != null) {
            seekBar.setThumb(m);
        }
        Drawable l = G.l(1);
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.e = l;
        if (l != null) {
            l.setCallback(seekBar);
            jb0.b(l, zs1.d(seekBar));
            if (l.isStateful()) {
                l.setState(seekBar.getDrawableState());
            }
            c();
        }
        seekBar.invalidate();
        if (G.C(3)) {
            this.g = mb0.b(G.o(3, -1), this.g);
            this.i = true;
        }
        if (G.C(2)) {
            this.f = G.i(2);
            this.h = true;
        }
        G.K();
        c();
    }

    public final void c() {
        Drawable drawable = this.e;
        if (drawable != null) {
            if (this.h || this.i) {
                Drawable mutate = drawable.mutate();
                this.e = mutate;
                if (this.h) {
                    ib0.h(mutate, this.f);
                }
                if (this.i) {
                    ib0.i(this.e, this.g);
                }
                if (this.e.isStateful()) {
                    this.e.setState(this.d.getDrawableState());
                }
            }
        }
    }

    public final void d(Canvas canvas) {
        if (this.e != null) {
            int max = this.d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.e.getIntrinsicWidth();
                int intrinsicHeight = this.e.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.e.setBounds(-i, -i2, i, i2);
                float width = ((r0.getWidth() - r0.getPaddingLeft()) - r0.getPaddingRight()) / max;
                int save = canvas.save();
                canvas.translate(r0.getPaddingLeft(), r0.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(save);
            }
        }
    }
}
