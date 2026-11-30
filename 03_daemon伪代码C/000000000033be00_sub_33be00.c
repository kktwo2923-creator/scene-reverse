// sub_33be00 at 0x33be00, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_33be00()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_33c09c:
            sub_369b70(x0, w1, w2, x30);
            x0 = stack_8;
            w1 = stack_10;
            w2 = stack_11;
            continue;
        }
    }
label_33beec:
    x0 = sub_3387a0();
    stack_28 = x0;
    x0 += 0x5a0;
    sub_30bda0();
    w0 = stack_60;
    x0 += 0x310;
    __asm("csel x0, x0, xzr, ne");
    sub_33b840(x0, stack_38, stack_28);
    w0 = stack_61;
    if (((w0 >> 0) & 1) != 0) {
        x0 += 0x5a0;
        sub_30b8d0();
    }
    x0 = stack_30;
    x1 = *(void*)(x0 + 0x108);
    x2 = x1 - 1;
    *(void*)(x0 + 0x108) = w2;
    if (w1 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_50 = x30;
    stack_8 = x29;
    stack_60 = w1;
    stack_61 = w2;
    x3 = *(void*)(x28 + 0x30);
    x4 = *(void*)(x3 + 0x108);
    x4 += 1;
    *(void*)(x3 + 0x108) = w4;
    x3 = *(void*)(x28 + 0x30);
    stack_30 = x3;
    if (((w2 >> 0) & 1) == 0) {
        stack_58 = x0;
        x0 += 0x5a0;
        sub_30b8d0();
        x0 = stack_58;
        w1 = stack_60;
        w2 = stack_61;
        x3 = stack_30;
    }
    if (x0 != 0) {
label_33be7c:
        stack_38 = x0;
        x0 += 0x5a8;
        x0 = sub_30b1f0();
        if (x0 != 0) {
            x2 = *(uint64_t*)0x6bd5c0;
            x2 -= 1;
            *(uint64_t*)0x6bd5c0 = w2;
        }
        if (x0 == 0) {
            goto label_33beec;
        } else {
            w1 = stack_61;
            if (((w1 >> 0) & 1) == 0) {
                stack_40 = x0;
                x0 += 0x5a0;
                sub_30bda0();
                x0 = stack_40;
            }
            w2 = *(void*)(x0 + 0x114);
            if (((w2 >> 0) & 1) != 0) {
label_33c078:
                sub_365130("size too largesha3: Write after Readsimulated CAST failurecom.microsoft.emmx.betacom.miui.touchassistantcom.miui.securit...", 0x15);
label_33c088:
                sub_365130("", 0x24);
                goto label_33c09c;
            } else {
                x2 = *(void*)(x0 + 0xd8);
                if (x2 != 0) {
label_33c068:
                    sub_365130("", 15);
                    goto label_33c078;
                } else {
                    w1 = stack_60;
                    if (((w1 >> 0) & 1) == 0) {
label_33bfd0:
                        *(void*)(x0 + 0x114) = w1;
                        x1 = x0 + 0x158;
                        x2 = stack_38;
                        sub_30b390(x1, x1, x2);
                        x1 = stack_30;
                        x2 = *(void*)(x1 + 0x108);
                        x3 = x2 - 1;
                        *(void*)(x1 + 0x108) = w3;
                        if (w2 == 1) {
                            w0 = *(void*)(x28 + 0xb1);
                            if (((w0 >> 0) & 1) != 0) {
                                x0 = -0x522;
                                *(void*)(x28 + 16) = x0;
                            }
                        }
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    } else {
                        x2 = stack_38;
                        while (true) {
                            x27 = *(void*)(x2);
                            x3 = x2 + 0x190;
                            w3 = *(void*)(x3);
                            x4 = x2 + 0x194;
                            w5 = *(void*)(x4);
                            x6 = x2 + 0x998;
                            x6 = *(void*)(x6);
                            w4 = *(void*)(x4);
                            if (w4 == w5) break;
                        }
                        if (w5 != w3) {
label_33c058:
                            sub_365130("", 0x19);
                            goto label_33c068;
                        } else {
                            if (x6 == 0) {
                                goto label_33bfd0;
                            } else {
                                goto label_33c058;
                            }
                        }
                    }
                }
            }
        }
    } else {
        if (((w1 >> 0) & 1) != 0) {
            goto label_33c088;
        } else {
            x0 = sub_345240(xzr);
            if (x0 == 0) {
                w0 = stack_61;
                if (((w0 >> 0) & 1) == 0) {
                    x0 += 0x5a0;
                    sub_30bda0();
                }
                x0 = stack_30;
                x1 = *(void*)(x0 + 0x108);
                x2 = x1 - 1;
                *(void*)(x0 + 0x108) = w2;
                if (w1 == 1) {
                    w0 = *(void*)(x28 + 0xb1);
                    if (((w0 >> 0) & 1) != 0) {
                        x0 = -0x522;
                        *(void*)(x28 + 16) = x0;
                    }
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            } else {
                goto label_33be7c;
            }
        }
    }
}

