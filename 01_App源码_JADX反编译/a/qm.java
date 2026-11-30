package a;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;

/* loaded from: classes.dex */
public class qm extends AutoCompleteTextView {
    public static final int[] f = {R.attr.popupBackground};
    public final rm c;
    public final vo d;
    public final sn e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qm(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.omarea.vtools.R.attr.autoCompleteTextViewStyle);
        qp1.a(context);
        uo1.a(getContext(), this);
        ql G = ql.G(getContext(), attributeSet, f, com.omarea.vtools.R.attr.autoCompleteTextViewStyle);
        if (G.C(0)) {
            setDropDownBackgroundDrawable(G.l(0));
        }
        G.K();
        rm rmVar = new rm(this);
        this.c = rmVar;
        rmVar.e(attributeSet, com.omarea.vtools.R.attr.autoCompleteTextViewStyle);
        vo voVar = new vo(this);
        this.d = voVar;
        voVar.f(attributeSet, com.omarea.vtools.R.attr.autoCompleteTextViewStyle);
        voVar.b();
        sn snVar = new sn((EditText) this);
        this.e = snVar;
        snVar.z(attributeSet, com.omarea.vtools.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean isFocusable = super.isFocusable();
            boolean isClickable = super.isClickable();
            boolean isLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener s = snVar.s(keyListener);
            if (s == keyListener) {
                return;
            }
            super.setKeyListener(s);
            super.setRawInputType(inputType);
            super.setFocusable(isFocusable);
            super.setClickable(isClickable);
            super.setLongClickable(isLongClickable);
        }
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        q30.U0(this, editorInfo, onCreateInputConnection);
        return this.e.A(onCreateInputConnection, editorInfo);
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
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(q30.N1(callback, this));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(q30.V(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((cd0) this.e.e).f75a.w(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.e.s(keyListener));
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
}
