package a;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public class zn extends RadioButton implements tp1 {
    public final wm c;
    public final rm d;
    public final vo e;
    public tn f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        qp1.a(context);
        uo1.a(getContext(), this);
        wm wmVar = new wm(this, 1);
        this.c = wmVar;
        wmVar.c(attributeSet, R.attr.radioButtonStyle);
        rm rmVar = new rm(this);
        this.d = rmVar;
        rmVar.e(attributeSet, R.attr.radioButtonStyle);
        vo voVar = new vo(this);
        this.e = voVar;
        voVar.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().a(attributeSet, R.attr.radioButtonStyle);
    }

    private tn getEmojiTextViewHelper() {
        if (this.f == null) {
            this.f = new tn(this);
        }
        return this.f;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.a();
        }
        vo voVar = this.e;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        wm wmVar = this.c;
        if (wmVar != null) {
            wmVar.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        rm rmVar = this.d;
        if (rmVar != null) {
            return rmVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        rm rmVar = this.d;
        if (rmVar != null) {
            return rmVar.d();
        }
        return null;
    }

    @Override // a.tp1
    public ColorStateList getSupportButtonTintList() {
        wm wmVar = this.c;
        if (wmVar != null) {
            return wmVar.b;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        wm wmVar = this.c;
        if (wmVar != null) {
            return wmVar.c;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.e.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.e.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.g(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(q30.V(getContext(), i));
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        wm wmVar = this.c;
        if (wmVar != null) {
            if (wmVar.f) {
                wmVar.f = false;
            } else {
                wmVar.f = true;
                wmVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.e;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.e;
        if (voVar != null) {
            voVar.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((fc0) getEmojiTextViewHelper().b.d).g(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        rm rmVar = this.d;
        if (rmVar != null) {
            rmVar.j(mode);
        }
    }

    @Override // a.tp1
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        wm wmVar = this.c;
        if (wmVar != null) {
            wmVar.b = colorStateList;
            wmVar.d = true;
            wmVar.a();
        }
    }

    @Override // a.tp1
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        wm wmVar = this.c;
        if (wmVar != null) {
            wmVar.c = mode;
            wmVar.e = true;
            wmVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        vo voVar = this.e;
        voVar.l(colorStateList);
        voVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        vo voVar = this.e;
        voVar.m(mode);
        voVar.b();
    }
}
