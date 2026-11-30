package a;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class od0 implements TextWatcher {
    public final EditText c;
    public nd0 e;
    public final boolean d = false;
    public boolean f = true;

    public od0(EditText editText) {
        this.c = editText;
    }

    public static void a(EditText editText, int i) {
        int length;
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            xc0 a2 = xc0.a();
            if (editableText == null) {
                length = 0;
            } else {
                a2.getClass();
                length = editableText.length();
            }
            a2.f(0, length, editableText);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.c;
        if (editText.isInEditMode() || !this.f) {
            return;
        }
        if ((this.d || xc0.j != null) && i2 <= i3 && (charSequence instanceof Spannable)) {
            int b = xc0.a().b();
            if (b != 0) {
                if (b == 1) {
                    xc0.a().f(i, i3 + i, (Spannable) charSequence);
                    return;
                } else if (b != 3) {
                    return;
                }
            }
            xc0 a2 = xc0.a();
            if (this.e == null) {
                this.e = new nd0(editText);
            }
            a2.g(this.e);
        }
    }
}
