package androidx.appcompat.widget;

import a.bo;
import a.cd0;
import a.hv0;
import a.j61;
import a.l6;
import a.oo;
import a.po1;
import a.q30;
import a.qo1;
import a.qp1;
import a.qt1;
import a.rm;
import a.rn;
import a.sn;
import a.uo1;
import a.vo;
import a.vy;
import a.wy;
import a.xy;
import a.zy;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements j61 {
    public final rm c;
    public final vo d;
    public final sn e;
    public final qo1 f;
    public final sn g;
    public rn h;

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, R.attr.editTextStyle);
        qp1.a(context);
        uo1.a(getContext(), this);
        rm rmVar = new rm(this);
        this.c = rmVar;
        rmVar.e(attributeSet, R.attr.editTextStyle);
        vo voVar = new vo(this);
        this.d = voVar;
        voVar.f(attributeSet, R.attr.editTextStyle);
        voVar.b();
        this.e = new sn((TextView) this);
        this.f = new qo1();
        sn snVar = new sn((EditText) this);
        this.g = snVar;
        snVar.z(attributeSet, R.attr.editTextStyle);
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

    private rn getSuperCaller() {
        if (this.h == null) {
            this.h = new rn(this);
        }
        return this.h;
    }

    @Override // a.j61
    public final zy a(zy zyVar) {
        return this.f.a(this, zyVar);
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

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] g;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.d.getClass();
        vo.h(this, onCreateInputConnection, editorInfo);
        q30.U0(this, editorInfo, onCreateInputConnection);
        if (onCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (g = qt1.g(this)) != null) {
            editorInfo.contentMimeTypes = g;
            onCreateInputConnection = new hv0(onCreateInputConnection, new l6(this));
        }
        return this.g.A(onCreateInputConnection, editorInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && qt1.g(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + this);
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3 && bo.a(dragEvent, this, activity)) {
                return true;
            }
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final boolean onTextContextMenuItem(int i) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31 || qt1.g(this) == null || !(i == 16908322 || i == 16908337)) {
            return super.onTextContextMenuItem(i);
        }
        ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            wy vyVar = i2 >= 31 ? new vy(primaryClip, 1) : new xy(primaryClip, 1);
            vyVar.e(i == 16908322 ? 0 : 1);
            qt1.k(this, vyVar.a());
        }
        return true;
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

    public void setEmojiCompatEnabled(boolean z) {
        ((cd0) this.g.e).f75a.w(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.g.s(keyListener));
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
    public void setTextClassifier(TextClassifier textClassifier) {
        sn snVar;
        if (Build.VERSION.SDK_INT >= 28 || (snVar = this.e) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            snVar.e = textClassifier;
        }
    }
}
