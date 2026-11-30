package com.omarea.ui;

import a.cb1;
import a.xk1;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class NavItem extends RelativeLayout {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        xk1.A(context, "context");
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, cb1.b);
        xk1.z(obtainStyledAttributes, "context.obtainStyledAttr…trs, R.styleable.NavItem)");
        LayoutInflater.from(context).inflate(attributeSet != null ? obtainStyledAttributes.getResourceId(1, R.layout.nav_item) : R.layout.nav_item, (ViewGroup) this, true);
        if (attributeSet != null) {
            CharSequence text = obtainStyledAttributes.getText(2);
            StringBuilder sb = new StringBuilder();
            sb.append((Object) text);
            String sb2 = sb.toString();
            Drawable drawable = obtainStyledAttributes.getDrawable(0);
            View findViewById = findViewById(android.R.id.icon);
            xk1.y(findViewById, "null cannot be cast to non-null type android.widget.ImageView");
            ((ImageView) findViewById).setImageDrawable(drawable);
            View findViewById2 = findViewById(android.R.id.title);
            xk1.y(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) findViewById2).setText(sb2);
        }
        obtainStyledAttributes.recycle();
    }

    public final CharSequence getText() {
        View findViewById = findViewById(android.R.id.title);
        xk1.y(findViewById, "null cannot be cast to non-null type android.widget.TextView");
        CharSequence text = ((TextView) findViewById).getText();
        xk1.z(text, "findViewById<View>(andro….title) as TextView).text");
        return text;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        ImageView imageView = (ImageView) findViewById(android.R.id.icon);
        TextView textView = (TextView) findViewById(android.R.id.title);
        imageView.setAlpha(z ? 1.0f : 0.5f);
        textView.setAlpha(z ? 1.0f : 0.5f);
    }

    public final void setText(String str) {
        ((TextView) findViewById(android.R.id.title)).setText(str);
    }
}
