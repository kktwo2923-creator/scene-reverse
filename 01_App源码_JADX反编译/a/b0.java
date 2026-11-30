package a;

import android.graphics.Typeface;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* loaded from: classes.dex */
public abstract /* synthetic */ class b0 {
    public static /* synthetic */ PrecomputedText.Params.Builder j(TextPaint textPaint) {
        return new PrecomputedText.Params.Builder(textPaint);
    }

    public static /* synthetic */ TypefaceSpan m(Typeface typeface) {
        return new TypefaceSpan(typeface);
    }

    public static /* bridge */ /* synthetic */ boolean v(Spannable spannable) {
        return spannable instanceof PrecomputedText;
    }
}
