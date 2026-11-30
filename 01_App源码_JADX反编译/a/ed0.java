package a;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class ed0 extends InputConnectionWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f130a;
    public final fc0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed0(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        super(inputConnection, false);
        fc0 fc0Var = new fc0(14, (Object) null);
        this.f130a = editText;
        this.b = fc0Var;
        if (xc0.j != null) {
            xc0 a2 = xc0.a();
            if (a2.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            a2.e.G(editorInfo);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        Editable editableText = this.f130a.getEditableText();
        this.b.getClass();
        return fc0.m(this, editableText, i, i2, false) || super.deleteSurroundingText(i, i2);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        Editable editableText = this.f130a.getEditableText();
        this.b.getClass();
        return fc0.m(this, editableText, i, i2, true) || super.deleteSurroundingTextInCodePoints(i, i2);
    }
}
