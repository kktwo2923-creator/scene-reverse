package a;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.omarea.krscript.model.TextNode;
import com.omarea.vtools.R;

/* loaded from: classes.dex */
public final class iz0 extends ClickableSpan {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ jz0 f267a;
    public final /* synthetic */ TextNode.TextRow b;
    public final /* synthetic */ TextNode c;

    public iz0(jz0 jz0Var, TextNode.TextRow textRow, TextNode textNode) {
        this.f267a = jz0Var;
        this.b = textRow;
        this.c = textNode;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        xk1.A(view, "widget");
        jz0 jz0Var = this.f267a;
        String N = q30.N(jz0Var.g, this.b.getOnClickScript$krscript_release_mini(), this.c);
        xk1.z(N, "result");
        if (am1.D2(N).toString().length() > 0) {
            int i = w80.f674a;
            Context context = jz0Var.g;
            String string = context.getString(R.string.kr_slice_script_result);
            xk1.z(string, "context.getString(R.string.kr_slice_script_result)");
            nv1.G(context, string, N, null);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        xk1.A(textPaint, "ds");
        TextNode.TextRow textRow = this.b;
        textPaint.setColor(textRow.getColor$krscript_release_mini() != 1 ? textPaint.linkColor : textRow.getColor$krscript_release_mini());
        textPaint.setUnderlineText(textRow.getUnderline$krscript_release_mini());
    }
}
