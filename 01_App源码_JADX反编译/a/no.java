package a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* loaded from: classes.dex */
public final class no extends Spinner {
    public static final int[] k = {R.attr.spinnerMode};
    public final rm c;
    public final Context d;
    public final j2 e;
    public SpinnerAdapter f;
    public final boolean g;
    public final mo h;
    public int i;
    public final Rect j;

    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r6 == null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public no(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.omarea.vtools.R.attr.spinnerStyle);
        TypedArray typedArray;
        this.j = new Rect();
        uo1.a(getContext(), this);
        int[] iArr = mb1.v;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, com.omarea.vtools.R.attr.spinnerStyle, 0);
        this.c = new rm(this);
        int resourceId = obtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            this.d = new jz(context, resourceId);
        } else {
            this.d = context;
        }
        int i = -1;
        TypedArray typedArray2 = null;
        try {
            typedArray = context.obtainStyledAttributes(attributeSet, k, com.omarea.vtools.R.attr.spinnerStyle, 0);
            try {
                try {
                    if (typedArray.hasValue(0)) {
                        i = typedArray.getInt(0, 0);
                    }
                } catch (Exception e) {
                    e = e;
                    Log.i("AppCompatSpinner", "Could not read android:spinnerMode", e);
                }
            } catch (Throwable th) {
                th = th;
                typedArray2 = typedArray;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            typedArray = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray2 != null) {
            }
            throw th;
        }
        typedArray.recycle();
        int i2 = 1;
        if (i == 0) {
            ho hoVar = new ho(this);
            this.h = hoVar;
            hoVar.f = obtainStyledAttributes.getString(2);
        } else if (i == 1) {
            ko koVar = new ko(this, this.d, attributeSet);
            ql G = ql.G(this.d, attributeSet, iArr, com.omarea.vtools.R.attr.spinnerStyle);
            this.i = ((TypedArray) G.e).getLayoutDimension(3, -2);
            koVar.m(G.l(1));
            koVar.E = obtainStyledAttributes.getString(2);
            G.K();
            this.h = koVar;
            this.e = new j2(this, this, koVar, i2);
        }
        CharSequence[] textArray = obtainStyledAttributes.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter.setDropDownViewResource(com.omarea.vtools.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter);
        }
        obtainStyledAttributes.recycle();
        this.g = true;
        SpinnerAdapter spinnerAdapter = this.f;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f = null;
        }
        this.c.e(attributeSet, com.omarea.vtools.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i2 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i2 = Math.max(i2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i2;
        }
        Rect rect = this.j;
        drawable.getPadding(rect);
        return i2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.a();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        mo moVar = this.h;
        return moVar != null ? moVar.d() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        mo moVar = this.h;
        return moVar != null ? moVar.g() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.h != null ? this.i : super.getDropDownWidth();
    }

    public final mo getInternalPopup() {
        return this.h;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        mo moVar = this.h;
        return moVar != null ? moVar.i() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.d;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        mo moVar = this.h;
        return moVar != null ? moVar.j() : super.getPrompt();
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

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo moVar = this.h;
        if (moVar == null || !moVar.b()) {
            return;
        }
        moVar.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.h == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        lo loVar = (lo) parcelable;
        super.onRestoreInstanceState(loVar.getSuperState());
        if (!loVar.c || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new lu(2, this));
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        lo loVar = new lo(super.onSaveInstanceState());
        mo moVar = this.h;
        loVar.c = moVar != null && moVar.b();
        return loVar;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j2 j2Var = this.e;
        if (j2Var == null || !j2Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        mo moVar = this.h;
        if (moVar == null) {
            return super.performClick();
        }
        if (moVar.b()) {
            return true;
        }
        this.h.e(fo.b(this), fo.a(this));
        return true;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.g) {
            this.f = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        mo moVar = this.h;
        if (moVar != null) {
            Context context = this.d;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            io ioVar = new io();
            ioVar.c = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                ioVar.d = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                go.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            moVar.o(ioVar);
        }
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

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        mo moVar = this.h;
        if (moVar == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            moVar.p(i);
            moVar.c(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        mo moVar = this.h;
        if (moVar != null) {
            moVar.n(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.h != null) {
            this.i = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        mo moVar = this.h;
        if (moVar != null) {
            moVar.m(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i) {
        setPopupBackgroundDrawable(q30.V(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        mo moVar = this.h;
        if (moVar != null) {
            moVar.l(charSequence);
        } else {
            super.setPrompt(charSequence);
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
}
