package a;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.omarea.krscript.model.TextNode;

/* loaded from: classes.dex */
public final class hz0 extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jz0 f229a;
    public final /* synthetic */ TextNode.TextRow b;

    public hz0(TextNode.TextRow textRow, jz0 jz0Var) {
        this.f229a = jz0Var;
        this.b = textRow;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        xk1.A(view, "widget");
        new w51(this.f229a.g, this.b.getActivity$krscript_release_mini()).k();
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        xk1.A(textPaint, "ds");
        TextNode.TextRow textRow = this.b;
        textPaint.setColor(textRow.getColor$krscript_release_mini() != 1 ? textPaint.linkColor : textRow.getColor$krscript_release_mini());
        textPaint.setUnderlineText(textRow.getUnderline$krscript_release_mini());
    }
}
