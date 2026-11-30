package com.omarea.ui;

import a.lr0;
import a.xk1;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class SearchInputEditText extends EditText {
    public lr0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
    }

    public final lr0 getOnBackPressed() {
        return this.c;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        lr0 lr0Var;
        if (i == 4 && keyEvent != null && keyEvent.getAction() == 1 && (lr0Var = this.c) != null && ((Boolean) lr0Var.b()).booleanValue()) {
            return true;
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    public final void setOnBackPressed(lr0 lr0Var) {
        this.c = lr0Var;
    }
}
