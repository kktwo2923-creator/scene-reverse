package a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* loaded from: classes.dex */
public class sm extends Button {
    public final rm c;
    public final vo d;
    public tn e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sm(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        qp1.a(context);
        uo1.a(getContext(), this);
        rm rmVar = new rm(this);
        this.c = rmVar;
        rmVar.e(attributeSet, i);
        vo voVar = new vo(this);
        this.d = voVar;
        voVar.f(attributeSet, i);
        voVar.b();
        getEmojiTextViewHelper().a(attributeSet, i);
    }

    private tn getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new tn(this);
        }
        return this.e;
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

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        vo voVar = this.d;
        if (voVar == null || hv1.b) {
            return;
        }
        voVar.i.a();
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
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

    public void setSupportAllCaps(boolean z) {
        vo voVar = this.d;
        if (voVar != null) {
            voVar.f655a.setAllCaps(z);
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
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        vo voVar = this.d;
        if (voVar != null) {
            voVar.g(context, i);
        }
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
}
