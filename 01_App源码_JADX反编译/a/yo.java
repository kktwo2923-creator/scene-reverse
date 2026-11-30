package a;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* loaded from: classes.dex */
public class yo extends TextView {
    public final rm c;
    public final vo d;
    public final sn e;
    public tn f;
    public boolean g;
    public ux0 h;
    public Future i;

    public yo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yo(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        qp1.a(context);
        this.g = false;
        this.h = null;
        uo1.a(getContext(), this);
        rm rmVar = new rm(this);
        this.c = rmVar;
        rmVar.e(attributeSet, i);
        vo voVar = new vo(this);
        this.d = voVar;
        voVar.f(attributeSet, i);
        voVar.b();
        this.e = new sn(this);
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private tn getEmojiTextViewHelper() {
        if (this.f == null) {
            this.f = new tn(this);
        }
        return this.f;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rm rmVar = this.c;
        if (rmVar != null) {
            rmVar.a();
        }
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (hv1.b) {
            return super.getAutoSizeMaxTextSize();
        }
        vo voVar = this.d;
        if (voVar != null) {
            return Math.round(voVar.i.e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (hv1.b) {
            return super.getAutoSizeMinTextSize();
        }
        vo voVar = this.d;
        if (voVar != null) {
            return Math.round(voVar.i.d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (hv1.b) {
            return super.getAutoSizeStepGranularity();
        }
        vo voVar = this.d;
        if (voVar != null) {
            return Math.round(voVar.i.c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (hv1.b) {
            return super.getAutoSizeTextAvailableSizes();
        }
        vo voVar = this.d;
        return voVar != null ? voVar.i.f : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (hv1.b) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        vo voVar = this.d;
        if (voVar != null) {
            return voVar.i.f158a;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        ActionMode.Callback customSelectionActionModeCallback = super.getCustomSelectionActionModeCallback();
        return customSelectionActionModeCallback instanceof po1 ? ((po1) customSelectionActionModeCallback).f468a : customSelectionActionModeCallback;
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public wo getSuperCaller() {
        if (this.h == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.h = new xo(this);
            } else {
                this.h = new ux0(6, this);
            }
        }
        return this.h;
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        l();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        sn snVar;
        if (Build.VERSION.SDK_INT >= 28 || (snVar = this.e) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) snVar.e;
        return textClassifier == null ? oo.a((TextView) snVar.d) : textClassifier;
    }

    public j91 getTextMetricsParamsCompat() {
        return q30.o0(this);
    }

    public final void l() {
        Future future = this.i;
        if (future == null) {
            return;
        }
        try {
            this.i = null;
            dl1.t(future.get());
            if (Build.VERSION.SDK_INT >= 29) {
                throw null;
            }
            q30.o0(this);
            throw null;
        } catch (InterruptedException | ExecutionException unused) {
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.d.getClass();
        vo.h(this, onCreateInputConnection, editorInfo);
        q30.U0(this, editorInfo, onCreateInputConnection);
        return onCreateInputConnection;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vo voVar = this.d;
        if (voVar == null || hv1.b) {
            return;
        }
        voVar.i.a();
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        l();
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        vo voVar = this.d;
        if (voVar == null || hv1.b) {
            return;
        }
        fp fpVar = voVar.i;
        if (fpVar.f()) {
            fpVar.a();
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().b(z);
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i, int i2, int i3, int i4) {
        if (hv1.b) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
            return;
        }
        vo voVar = this.d;
        if (voVar != null) {
            voVar.i(i, i2, i3, i4);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i) {
        if (hv1.b) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
            return;
        }
        vo voVar = this.d;
        if (voVar != null) {
            voVar.j(iArr, i);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i) {
        if (hv1.b) {
            super.setAutoSizeTextTypeWithDefaults(i);
            return;
        }
        vo voVar = this.d;
        if (voVar != null) {
            voVar.k(i);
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

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i != 0 ? q30.V(context, i) : null, i2 != 0 ? q30.V(context, i2) : null, i3 != 0 ? q30.V(context, i3) : null, i4 != 0 ? q30.V(context, i4) : null);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i != 0 ? q30.V(context, i) : null, i2 != 0 ? q30.V(context, i2) : null, i3 != 0 ? q30.V(context, i3) : null, i4 != 0 ? q30.V(context, i4) : null);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(q30.N1(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(((fc0) getEmojiTextViewHelper().b.d).g(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().m(i);
        } else {
            q30.t1(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().l(i);
        } else {
            q30.u1(this, i);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i) {
        q30.m(i);
        if (i != getPaint().getFontMetricsInt(null)) {
            setLineSpacing(i - r0, 1.0f);
        }
    }

    public void setPrecomputedText(k91 k91Var) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        q30.o0(this);
        throw null;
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        vo voVar = this.d;
        voVar.l(colorStateList);
        voVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        vo voVar = this.d;
        voVar.m(mode);
        voVar.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.g(context, i);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        sn snVar;
        if (Build.VERSION.SDK_INT >= 28 || (snVar = this.e) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            snVar.e = textClassifier;
        }
    }

    public void setTextFuture(Future<k91> future) {
        this.i = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(j91 j91Var) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = j91Var.b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i = 7;
            }
        }
        lo1.h(this, i);
        getPaint().set(j91Var.f274a);
        mo1.e(this, j91Var.c);
        mo1.h(this, j91Var.d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        boolean z = hv1.b;
        if (z) {
            super.setTextSize(i, f);
            return;
        }
        vo voVar = this.d;
        if (voVar == null || z) {
            return;
        }
        fp fpVar = voVar.i;
        if (fpVar.f()) {
            return;
        }
        fpVar.g(i, f);
    }

    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i) {
        Typeface typeface2;
        if (this.g) {
            return;
        }
        if (typeface == null || i <= 0) {
            typeface2 = null;
        } else {
            Context context = getContext();
            ux0 ux0Var = kr1.f326a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typeface2 = Typeface.create(typeface, i);
        }
        this.g = true;
        if (typeface2 != null) {
            typeface = typeface2;
        }
        try {
            super.setTypeface(typeface, i);
        } finally {
            this.g = false;
        }
    }
}
