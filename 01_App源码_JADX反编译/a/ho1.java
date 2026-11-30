package a;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* loaded from: classes.dex */
public final class ho1 extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lr0 f218a;

    public ho1(lr0 lr0Var) {
        this.f218a = lr0Var;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        xk1.A(view, "widget");
        this.f218a.b();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        xk1.A(textPaint, "ds");
        textPaint.setColor(textPaint.linkColor);
        textPaint.setUnderlineText(true);
    }
}
