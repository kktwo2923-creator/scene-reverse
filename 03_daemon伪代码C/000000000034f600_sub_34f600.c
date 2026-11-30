// sub_34f600 at 0x34f600, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34f600()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34f79c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_34f6e4:
    x2 = *(uint64_t*)0x6e60c4;
    if (w2 > 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x2 = *(void*)(x0)[0]; x3 = *(void*)(x0)[1];
        x2 = x3 - x2;
        __asm("lsr x1, x2, #0x1");
        if (x1 < 0x800 /* unsigned */) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x4 = *(void*)(x0 + 0x38);
            x3 -= x4;
            x3 += 0x320;
            if (x3 < ((uint64_t)x2 >> 2) /* unsigned */) {
                sub_34edb0();
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x0);
    if (x2 == 0) {
label_34f788:
        sub_365130("", 0x1c);
        goto label_34f79c;
    }
    x2 = x0 + 0x90;
    w3 = *(void*)(x2);
    if (((w3 >> 12) & 1) == 0) {
        x4 = *(void*)(x28 + 0x30);
        x4 = *(void*)(x4 + 0xb8);
        if (x0 != x4) {
label_34f778:
            sub_365130("", 0x19);
            goto label_34f788;
        } else {
            if (x28 == x4) {
                goto label_34f778;
            } else {
                if (w3 != 2) {
                    goto label_34f778;
                }
            }
        }
    }
    x3 = *(void*)(x0 + 0x68);
    if (x3 == 0) {
        w3 = *(void*)(x0 + 0xb4);
        if (((w3 >> 0) & 1) == 0) {
            x3 = x0 + 0xb9;
            w3 = *(void*)(x3);
            __asm("ubfx x3, x3, #0x0, #0x8");
            if (w3 == 0) {
                w2 = *(void*)(x2);
                x2 &= -0x1001;
                if (w2 != 4) {
label_34f6c0:
                    x1 = 1;
                } else {
                    w2 = *(void*)(x0 + 0xb0);
                    if (x2 >= 0x2f /* unsigned */) {
label_34f770:
                        sub_36bea0(0x2f);
                        goto label_34f778;
                    } else {
                        x3 += 0xec0;
                        w2 = *(void*)(x3 + x2);
                        if (((w2 >> 0) & 1) == 0) {
                            goto label_34f6c0;
                        } else {
                            x1 = xzr;
                        }
                    }
                }
            } else {
                x1 = xzr;
            }
        } else {
            x1 = xzr;
        }
    } else {
        x1 = xzr;
    }
    if (((w1 >> 0) & 1) == 0) {
label_34f760:
        sub_365130("", 0x17);
        goto label_34f770;
    }
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xb8);
    if (x0 == x2) {
        x2 = *(void*)(x0 + 0x30);
        x2 = *(void*)(x2 + 0x370);
        if (x2 != 0) {
            sub_365130("", 0x1a);
            goto label_34f760;
        }
    }
    goto label_34f6e4;
}

