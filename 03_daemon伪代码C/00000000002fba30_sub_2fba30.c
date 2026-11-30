// sub_2fba30 at 0x2fba30, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fba30()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        x17 = sp - 0x30;
        if (x17 <= x16 /* unsigned */) {
label_2fbc68:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            stack_38[0] = x6; stack_38[1] = x7;
            stack_48[0] = x8; stack_48[1] = x9;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            x6 = stack_38[0]; x7 = stack_38[1];
            x8 = stack_48[0]; x9 = stack_48[1];
            continue;
        }
    }
label_2fba78:
    stack_b8 = x0;
    stack_d8 = x4;
    stack_100 = x9;
    stack_c8 = x2;
    stack_d0 = x3;
    x27 = "/proc/self/mountinfo";
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x27 = sp + 0x73;
    *(void*)(x27)[0] = x3; *(void*)(x27)[1] = x4;
    x3 = 0x6f666e69746e75;
    sub_2f9cd0(sp + 0x73, 0x80000, xzr, x3, x4, x5, x6, x7);
    if (x1 == 2) {
        x27 += 0xa70;
        x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        if (x1 != 0) {
            x27 += 0xac0;
            x1 = *(void*)(x27)[0]; x2 = *(void*)(x27)[1];
            x0 = xzr;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x1 += 0x6c8;
            x8 = stack_e8;
            x9 = stack_f0;
            x10 = stack_f8;
            x11 = stack_100;
            sub_2fa670(x0, x1, stack_b8, stack_c0, stack_c8, stack_d0, stack_d8, stack_e0);
            if (x1 == 0) {
                stack_88 = x0;
                x0 = 0x39;
                stack_8 = x0;
                x0 = stack_90;
                stack_10[0] = x0; stack_10[1] = xzr;
                stack_20[0] = xzr; stack_20[1] = xzr;
                stack_30[0] = xzr; stack_30[1] = xzr;
                sub_2f9e40();
                x0 = stack_88;
                x1 = xzr;
                x2 = xzr;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x0 = 0x39;
                stack_8 = x0;
                x0 = stack_90;
                stack_10[0] = x0; stack_10[1] = xzr;
                stack_20[0] = xzr; stack_20[1] = xzr;
                stack_30[0] = xzr; stack_30[1] = xzr;
                sub_2f9e40(x0, x1, x2);
                x0 = xzr;
                x1 = stack_98;
                x2 = stack_a0;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
    stack_b0 = x30;
    stack_8 = x29;
    stack_b8 = x0;
    stack_d0 = x3;
    stack_f0 = x7;
    stack_c0 = x1;
    if (x1 != 0x1000) {
label_2fbc18:
        sub_336a30();
        sub_336fb0("", 0x1e);
        sub_336d80(stack_c0);
        sub_336fb0("t cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w: %wALUOp(AtomicSourceClass(%s:%#xA14T6cgTotalNsPresetsAIZ6za6ALnVIGeBoost...", 6);
        sub_336d80(0x1000);
        sub_336c50();
        sub_336ab0();
        sub_3650f0("", 0x25);
        goto label_2fbc68;
    }
    stack_f8 = x8;
    if (x8 != 0x10000) {
        sub_336a30();
        sub_336fb0("", 0x1e);
        sub_336d80(stack_f8);
        sub_336fb0("t cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w: %wALUOp(AtomicSourceClass(%s:%#xA14T6cgTotalNsPresetsAIZ6za6ALnVIGeBoost...", 6);
        sub_336d80(0x10000);
        sub_336c50();
        sub_336ab0();
        sub_3650f0("", 0x25);
        goto label_2fbc18;
    }
    goto label_2fba78;
}

