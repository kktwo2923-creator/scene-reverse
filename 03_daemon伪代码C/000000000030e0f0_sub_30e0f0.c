// sub_30e0f0 at 0x30e0f0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_30e0f0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_30e1ac:
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        }
    }
label_30e124:
    x4 = *(uint64_t*)0x698468;
    *(void*)(x3 + 8) = x4;
    x4 = *(uint64_t*)0x698468;
    if (x4 != 0) {
        if (x4 != 1) {
            stack_38 = x0;
            x0 = sub_30e1d0(x4, x1, x2, x3);
            __asm("sxtw x1, w0");
            x0 = stack_38;
            x2 = stack_48;
            x3 = stack_20;
            x4 = x1;
            x1 = stack_40;
        } else {
            x4 = xzr;
        }
    } else {
        x4 = 0x7fffffffffffffff;
    }
    sub_32e340(x0, x1, x2, x3, x4);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0 + 0xd0);
    if (x3 == 0) {
        x3 = *(uint64_t*)0x6e6820;
    } else {
        x3 = *(void*)(x3 + 0x38);
    }
    if (x3 == 0) {
        sub_365130("", 0x38);
        goto label_30e1ac;
    }
    goto label_30e124;
}

