package com.omarea.ui;

import a.bt;
import a.if1;
import a.mw;
import a.nw;
import a.oq1;
import a.ui1;
import a.vi1;
import a.wr0;
import a.xk1;
import a.yi1;
import a.zb0;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class SearchInput extends BlurViewLinearLayout {
    public static final /* synthetic */ int m = 0;
    public int f;
    public wr0 g;
    public wr0 h;
    public boolean i;
    public boolean j;
    public int k;
    public final SearchInputEditText l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchInput(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        xk1.A(attributeSet, "attrs");
        this.f = -1;
        int i = 0;
        setOrientation(0);
        setGravity(16);
        View.inflate(getContext(), R.layout.view_search_input, this);
        View findViewById = findViewById(R.id.search_input_edit);
        xk1.z(findViewById, "findViewById(R.id.search_input_edit)");
        this.l = (SearchInputEditText) findViewById;
        ((ImageView) findViewById(R.id.search_input_btn)).setOnClickListener(new mw(15, this));
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText == null) {
            xk1.C1("editText");
            throw null;
        }
        int i2 = 2;
        searchInputEditText.setOnFocusChangeListener(new nw(i2, this));
        SearchInputEditText searchInputEditText2 = this.l;
        if (searchInputEditText2 == null) {
            xk1.C1("editText");
            throw null;
        }
        searchInputEditText2.addTextChangedListener(new yi1(4, this));
        SearchInputEditText searchInputEditText3 = this.l;
        if (searchInputEditText3 == null) {
            xk1.C1("editText");
            throw null;
        }
        searchInputEditText3.setOnEditorActionListener(new ui1(this, i));
        SearchInputEditText searchInputEditText4 = this.l;
        if (searchInputEditText4 != null) {
            searchInputEditText4.setOnBackPressed(new vi1(this, i2));
        } else {
            xk1.C1("editText");
            throw null;
        }
    }

    public final void a(int i, int i2, vi1 vi1Var) {
        this.j = true;
        ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.setDuration(250L);
        ofInt.addUpdateListener(new zb0(4, this));
        ofInt.addListener(new oq1(this, vi1Var));
        ofInt.start();
    }

    public final void b() {
        if (!this.i || this.j) {
            return;
        }
        int i = 0;
        this.i = false;
        c();
        int width = getWidth();
        int i2 = this.k;
        if (i2 <= 0) {
            i2 = (int) ((40 * getResources().getDisplayMetrics().density) + 0.5f);
        }
        a(width, i2, new vi1(this, i));
    }

    public final void c() {
        Object systemService = getContext().getSystemService("input_method");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText != null) {
            inputMethodManager.hideSoftInputFromWindow(searchInputEditText.getWindowToken(), 0);
        } else {
            xk1.C1("editText");
            throw null;
        }
    }

    public final void d() {
        Object systemService = getContext().getSystemService("input_method");
        xk1.y(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText != null) {
            inputMethodManager.showSoftInput(searchInputEditText, 1);
        } else {
            xk1.C1("editText");
            throw null;
        }
    }

    public final int getExpandedWidthDp() {
        return this.f;
    }

    public final CharSequence getHint() {
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText != null) {
            return searchInputEditText.getHint();
        }
        xk1.C1("editText");
        throw null;
    }

    public final wr0 getOnKeywordChanged() {
        return this.g;
    }

    public final wr0 getOnSubmit() {
        return this.h;
    }

    @Override // com.omarea.ui.BlurViewLinearLayout, android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        xk1.A(canvas, "canvas");
        Bitmap bitmap = bt.f;
        setBorderRadius((getHeight() / 2.0f) - bt.k.getStrokeWidth());
        super.onDraw(canvas);
    }

    @Override // com.omarea.ui.BlurViewLinearLayout, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        setOutlineProvider(new if1(i2 / 2.0f));
        super.onSizeChanged(i, i2, i3, i4);
    }

    public final void setExpandedWidthDp(int i) {
        this.f = i;
    }

    public final void setHint(CharSequence charSequence) {
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText != null) {
            searchInputEditText.setHint(charSequence);
        } else {
            xk1.C1("editText");
            throw null;
        }
    }

    public final void setKeyword(String str) {
        xk1.A(str, "value");
        SearchInputEditText searchInputEditText = this.l;
        if (searchInputEditText == null) {
            xk1.C1("editText");
            throw null;
        }
        searchInputEditText.setText(str);
        SearchInputEditText searchInputEditText2 = this.l;
        if (searchInputEditText2 != null) {
            searchInputEditText2.setSelection(str.length());
        } else {
            xk1.C1("editText");
            throw null;
        }
    }

    public final void setOnKeywordChanged(wr0 wr0Var) {
        this.g = wr0Var;
    }

    public final void setOnSubmit(wr0 wr0Var) {
        this.h = wr0Var;
    }
}
