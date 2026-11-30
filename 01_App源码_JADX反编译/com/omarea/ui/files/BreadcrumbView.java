package com.omarea.ui.files;

import a.am1;
import a.fz;
import a.gz;
import a.lx;
import a.qj;
import a.wk1;
import a.wr0;
import a.xk1;
import a.zj;
import android.R;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class BreadcrumbView extends HorizontalScrollView {
    public static final /* synthetic */ int e = 0;
    public wr0 c;
    public final LinearLayout d;

    public BreadcrumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        this.d = linearLayout;
        setHorizontalScrollBarEnabled(false);
        addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPath$lambda$2(BreadcrumbView breadcrumbView) {
        xk1.A(breadcrumbView, "this$0");
        breadcrumbView.fullScroll(66);
    }

    public final void b(String str, String str2, boolean z) {
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setTextSize(14.0f);
        textView.setSingleLine(true);
        textView.setTextColor(c(z ? R.attr.textColorPrimary : R.attr.textColorSecondary));
        int i = (int) (textView.getResources().getDisplayMetrics().density * 8);
        textView.setPadding(i, 0, i, 0);
        if (z) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        } else {
            TypedValue typedValue = new TypedValue();
            textView.getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
            textView.setBackgroundResource(typedValue.resourceId);
            textView.setOnClickListener(new zj(this, 10, str2));
        }
        textView.setOnLongClickListener(new qj(textView, 2, str2));
        this.d.addView(textView);
    }

    public final int c(int i) {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(i, typedValue, true);
        int i2 = typedValue.type;
        if (i2 >= 28 && i2 <= 31) {
            return typedValue.data;
        }
        Context context = getContext();
        int i3 = typedValue.resourceId;
        Object obj = gz.f201a;
        return fz.a(context, i3);
    }

    public final wr0 getOnNavigate() {
        return this.c;
    }

    public final void setOnNavigate(wr0 wr0Var) {
        this.c = wr0Var;
    }

    public final void setPath(String str) {
        xk1.A(str, "path");
        if (str.length() > 1) {
            str = am1.F2(str, '/');
        }
        LinearLayout linearLayout = this.d;
        linearLayout.removeAllViews();
        List w2 = am1.w2(str, new String[]{"/"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : w2) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        b("/", "/", arrayList.isEmpty());
        Iterator it = arrayList.iterator();
        String str2 = "";
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            String str3 = (String) it.next();
            str2 = wk1.f(str2, "/", str3);
            TextView textView = new TextView(getContext());
            textView.setText("›");
            textView.setTextSize(14.0f);
            textView.setTextColor(c(R.attr.textColorSecondary));
            linearLayout.addView(textView);
            b(str3, str2, i == xk1.m0(arrayList));
            i = i2;
        }
        post(new lx(22, this));
    }
}
