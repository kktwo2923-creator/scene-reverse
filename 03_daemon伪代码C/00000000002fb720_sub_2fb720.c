// sub_2fb720 at 0x2fb720, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_2fb720()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_2fb87c:
            stack_8[0] = x0; stack_8[1] = x1;
            stack_18[0] = x2; stack_18[1] = x3;
            stack_28[0] = x4; stack_28[1] = x5;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18[0]; x3 = stack_18[1];
            x4 = stack_28[0]; x5 = stack_28[1];
            continue;
        }
    }
label_2fb784:
    stack_60 = x1;
    x3 = stack_78;
    x8 = stack_98;
    x9 = stack_a0;
    sub_2fba30(x3, stack_80, x5, x3, x0, x5, x1, stack_90);
    x3 = x2;
    x2 = x1;
    x1 = stack_60;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_70 = x30;
    stack_8 = x29;
    stack_78 = x0;
    stack_90 = x3;
    stack_80 = x1;
    if (x1 != 0x1000) {
label_2fb82c:
        sub_336a30();
        sub_336fb0("", 0x1e);
        sub_336d80(stack_80);
        sub_336fb0("t cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w: %wALUOp(AtomicSourceClass(%s:%#xA14T6cgTotalNsPresetsAIZ6za6ALnVIGeBoost...", 6);
        sub_336d80(0x1000);
        sub_336c50();
        sub_336ab0();
        sub_3650f0("", 0x25);
        goto label_2fb87c;
    }
    stack_98 = x4;
    if (x4 != 0x10000) {
label_2fb7e0:
        sub_336a30();
        sub_336fb0("", 0x1e);
        sub_336d80(stack_98);
        sub_336fb0("t cmd/gocryptosigned%s: %snil %Tv%d.%d%d-%d\n%w: %wALUOp(AtomicSourceClass(%s:%#xA14T6cgTotalNsPresetsAIZ6za6ALnVIGeBoost...", 6);
        sub_336d80(0x10000);
        sub_336c50();
        sub_336ab0();
        sub_3650f0("", 0x25);
        goto label_2fb82c;
    }
    sub_2fb8a0(x0, x1, x2, x3, x4, x5);
    if (x2 != 0) {
        x0 = xzr;
        x1 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x5 = stack_88;
        if (x0 > x5 /* unsigned */) {
            sub_36bea0();
            goto label_2fb7e0;
        } else {
            goto label_2fb784;
        }
    }
}

