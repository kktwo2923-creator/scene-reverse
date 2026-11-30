// sub_34fa50 at 0x34fa50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34fa50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_34fc6c:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_34fa7c:
    __asm("sbfx x3, x5, #0x1f, #0x1");
    x3 = x5 + ((uint64_t)x3 >> 29);
    __asm("sbfx x0, x3, #0x3, #0x1d");
    x1 = xzr;
    x2 = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_40 = x30;
    stack_8 = x29;
    x3 = *(void*)(x0)[0]; x4 = *(void*)(x0)[1];
    x5 = *(void*)(x3 + 8);
    x6 = -0x80000000;
    if (w5 == w6) {
        stack_48 = x0;
        stack_28 = x3;
        stack_20 = x4;
        sub_352000(x4, *(void*)(x3 + 4));
        if (x1 == 0x14) {
            x0 = sub_2f3790("Stubtrace: out of memorywirep: already in goinvalid request codebad font file formatconnection timed outis a named type ...", x0, 0x14);
            if (((w0 >> 0) & 1) != 0) {
label_34fb0c:
                x2 = stack_48;
                x3 = *(void*)(x2 + 0x28)[0]; x4 = *(void*)(x2 + 0x28)[1];
                x5 = x3 + 8;
                if (x4 > x5 /* unsigned */) {
                    x2 = *(void*)(x5);
                    stack_30 = x2;
                    x2 = x3 + 0x28;
                    x3 = stack_28;
                    w4 = *(void*)(x3);
                    x3 = *(void*)(x3 + 4);
                    x5 = 0x7cd0b7fd;
                    w3 = w5 * w3;
                    w2 = *(void*)(x2);
                    x0 = sub_351f50(stack_20, x4 ^ x3, w2);
                    x2 = stack_30;
                    x3 = *(void*)(x2);
                    if (x0 != x3) {
                        x2 = stack_28;
                        sub_352000(stack_20, *(void*)(x2 + 4));
                        sub_365130("", 16);
label_34fc1c:
                        x2 = stack_28;
                        sub_352000(stack_20, *(void*)(x2 + 4));
                        x2 = stack_28;
                        w3 = *(void*)(x2);
                        x2 = *(void*)(x2 + 4);
                        x4 = 0x7cd0b7fd;
                        w2 *= w4;
                        sub_351f50(stack_20, x2 ^ x3);
                        sub_365130("", 16);
                        goto label_34fc6c;
                    } else {
                        x3 = *(void*)(x2 + 8);
                        x4 = *(void*)(x3);
                        w0 = stack_1f;
                        if (((w0 >> 0) & 1) == 0) {
                            x5 = *(void*)(x2 + 16);
                            x5 &= -8;
                            __asm("lsr x5, x5, #0x3");
                            __asm("csel x4, x5, x4, gt");
                        }
                        x3 = *(void*)(x3 + 8);
                        x0 = 1;
label_34fbe0:
                        x1 = x3;
                        x2 = x0;
                        x0 = x4;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                } else {
                    x2 = stack_28;
                    w3 = *(void*)(x2);
                    x2 = *(void*)(x2 + 4);
                    x4 = 0x7cd0b7fd;
                    w2 = w4 * w2;
                    x0 = sub_351f50(stack_20, x3 ^ x2);
                    x2 = stack_48;
                    x2 = *(void*)(x2 + 16);
                    if (x0 != x2) {
                        goto label_34fc1c;
                    } else {
                        x0 = xzr;
                        x1 = xzr;
                        x2 = xzr;
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            } else {
label_34fafc:
                x0 = xzr;
                x4 = xzr;
                x3 = xzr;
                goto label_34fbe0;
            }
        } else {
            if (x1 != 0x17) {
                goto label_34fafc;
            } else {
                x0 = sub_2f3790("", x0, 0x17);
                if (((w0 >> 0) & 1) == 0) {
                    goto label_34fafc;
                } else {
                    goto label_34fb0c;
                }
            }
        }
    } else {
        goto label_34fa7c;
    }
}

