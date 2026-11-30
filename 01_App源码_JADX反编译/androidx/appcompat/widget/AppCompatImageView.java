package androidx.appcompat.widget;

import a.qp1;
import a.rm;
import a.rp1;
import a.uo1;
import a.vn;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    public final rm c;
    public final vn d;
    public boolean e;

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        qp1.a(context);
        this.e = false;
        uo1.a(getContext(), this);
        rm rmVar = new rm(this);
        this.c = rmVar;
        rmVar.e(attributeSet, i);
        vn vnVar = new vn(this);
        this.d = vnVar;
        vnVar.b(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.a();
        }
        vn vnVar = this.d;
        if (vnVar != null) {
            vnVar.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        rm rmVar = this.c;
        if (rmVar != null) {
            return rmVar.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        rm rmVar = this.c;
        if (rmVar != null) {
            return rmVar.d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        rp1 rp1Var;
        vn vnVar = this.d;
        if (vnVar == null || (rp1Var = vnVar.b) == null) {
            return null;
        }
        return rp1Var.f516a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        rp1 rp1Var;
        vn vnVar = this.d;
        if (vnVar == null || (rp1Var = vnVar.b) == null) {
            return null;
        }
        return rp1Var.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return ((this.d.f653a.getBackground() instanceof RippleDrawable) ^ true) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.f();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.g(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        vn vnVar = this.d;
        if (vnVar != null) {
            vnVar.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        vn vnVar = this.d;
        if (vnVar != null && drawable != null && !this.e) {
            vnVar.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (vnVar != null) {
            vnVar.a();
            if (this.e) {
                return;
            }
            ImageView imageView = vnVar.f653a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(vnVar.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.e = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        vn vnVar = this.d;
        if (vnVar != null) {
            vnVar.c(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        vn vnVar = this.d;
        if (vnVar != null) {
            vnVar.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        vn vnVar = this.d;
        if (vnVar != null) {
            if (vnVar.b == null) {
                vnVar.b = new rp1();
            }
            rp1 rp1Var = vnVar.b;
            rp1Var.f516a = colorStateList;
            rp1Var.d = true;
            vnVar.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        vn vnVar = this.d;
        if (vnVar != null) {
            if (vnVar.b == null) {
                vnVar.b = new rp1();
            }
            rp1 rp1Var = vnVar.b;
            rp1Var.b = mode;
            rp1Var.c = true;
            vnVar.a();
        }
    }
}
