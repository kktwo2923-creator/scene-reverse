package com.omarea.common.ui;

import a.bb1;
import a.wr0;
import a.xk1;
import a.yi1;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class InputView extends LinearLayout {
    public int c;
    public wr0 d;
    public final TextView e;
    public final EditText f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        setOrientation(1);
        setBackgroundResource(R.drawable.input_bg);
        int a2 = a(10);
        setPadding(a2, a(4), a2, a(4));
        View.inflate(getContext(), R.layout.view_input, this);
        View findViewById = findViewById(R.id.input_view_title);
        xk1.z(findViewById, "findViewById(R.id.input_view_title)");
        this.e = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.input_view_edit);
        xk1.z(findViewById2, "findViewById(R.id.input_view_edit)");
        EditText editText = (EditText) findViewById2;
        this.f = editText;
        editText.addTextChangedListener(new yi1(2, this));
        if (attributeSet == null) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, bb1.b);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…s, R.styleable.InputView)");
        try {
            setTitle(obtainStyledAttributes.getText(7));
            CharSequence text = obtainStyledAttributes.getText(3);
            if (text != null) {
                setHint(text);
            }
            CharSequence text2 = obtainStyledAttributes.getText(2);
            if (text2 != null) {
                setText(text2);
            }
            if (obtainStyledAttributes.hasValue(6)) {
                setInputType(obtainStyledAttributes.getInt(6, 1));
            }
            setMaxLength(obtainStyledAttributes.getInt(5, 0));
            int i = obtainStyledAttributes.getInt(4, 0);
            if (i > 0) {
                editText.setMinLines(i);
            }
            int i2 = obtainStyledAttributes.getInt(1, -1);
            if (i2 != -1) {
                editText.setGravity(i2);
            }
            setEnabled(obtainStyledAttributes.getBoolean(0, true));
            obtainStyledAttributes.recycle();
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final int a(int i) {
        return (int) ((i * getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final EditText getEditText() {
        return this.f;
    }

    public final CharSequence getHint() {
        return this.f.getHint();
    }

    public final int getInputType() {
        return this.f.getInputType();
    }

    public final int getMaxLength() {
        return this.c;
    }

    public final wr0 getOnTextChanged() {
        return this.d;
    }

    public final CharSequence getText() {
        Editable text = this.f.getText();
        xk1.z(text, "editText.text");
        return text;
    }

    public final CharSequence getTitle() {
        return this.e.getText();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f.setEnabled(z);
    }

    public final void setHint(CharSequence charSequence) {
        this.f.setHint(charSequence);
    }

    public final void setInputType(int i) {
        this.f.setInputType(i);
    }

    public final void setMaxLength(int i) {
        this.c = i;
        this.f.setFilters(i > 0 ? new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i)} : new InputFilter[0]);
    }

    public final void setOnTextChanged(wr0 wr0Var) {
        this.d = wr0Var;
    }

    public final void setText(CharSequence charSequence) {
        xk1.A(charSequence, "value");
        EditText editText = this.f;
        editText.setText(charSequence);
        editText.setSelection(editText.getText().length());
    }

    public final void setTitle(CharSequence charSequence) {
        this.e.setText(charSequence);
    }
}
