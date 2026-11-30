// sub_34b8b0 at 0x34b8b0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_34b8b0(int64_t x0, int64_t x1, int64_t x2)
{
    stack_80 = x30;
    stack_8 = x29;
    x0 = sub_34c960(w0, x1, x2);
    if (((w0 >> 0) & 1) != 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x1 = stack_90;
        x2 = stack_98;
        stack_68[0] = x1; stack_68[1] = x2;
        x0 = sub_34b7d0(sp + 0x68);
        stack_60 = x0;
        sub_36bb70(x0);
        x0 = stack_60;
        if (x0 == 0) {
label_34b9c0:
            w2 = stack_88;
            if (w2 != 0x1b) {
                if (w2 != 0x17) {
label_34ba3c:
                    if (x0 != 0) {
                        stack_8 = xzr;
                        sub_36bb70();
                        w2 = stack_88;
                    }
                    sub_34c8e0(x2, sp + 0x68);
                    x0 = stack_60;
                    if (x0 != 0) {
                        sub_36bb70(x0);
                    }
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x3 = *(uint64_t*)0x6e60ec;
                    if (w3 != 0) {
                        goto label_34ba3c;
                    } else {
                        x29 = stack_8;
                        x30 = stack_0;
                        return x0;
                    }
                }
            } else {
                x1 = stack_68;
                x1 = *(void*)(x1 + 8);
                if (w1 == 0x80) {
label_34b9ec:
                    __asm("cset x1, eq");
                } else {
                    wzr = w1 + 2;
                    if (wzr != 0) {
                        x1 = 1;
                    } else {
                        goto label_34b9ec;
                    }
                }
                if (((w1 >> 0) & 1) != 0) {
                    x1 = stack_70;
                    sub_34bb60(*(void*)(x1 + 0x1b8));
                }
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        } else {
            x2 = *(void*)(x0 + 0x30);
            if (x2 == 0) {
label_34b908:
                x0 = *(void*)(x2 + 0x48);
                sub_36bb70(x0);
                x2 = sp + 0x38;
                *(void*)(x2)[0] = xzr; *(void*)(x2)[1] = xzr;
                *(void*)(x2 + 16)[0] = xzr; *(void*)(x2 + 16)[1] = xzr;
                *(void*)(x2 + 0x20) = xzr;
                x0 = stack_60;
                x0 = sub_34bbb0(stack_88, *(void*)(x0 + 0x30));
                if (((w0 >> 0) & 1) == 0) {
                    x3 = stack_60;
                } else {
                    x3 = stack_60;
                    x4 = *(void*)(x3 + 0x30);
                    x4 = *(void*)(x4 + 0x48);
                    x5 = sp + 0x80;
                    *(void*)(x4 + 0x80) = x5;
                }
                x4 = *(void*)(x3 + 16);
                xzr = x4 + 0x4d2;
                if (xzr == 0) {
                    sub_365130("", 0x1b);
                    __halt(); /* stops here */
                } else {
                    stack_37 = w0;
                    sub_34be70(stack_88, stack_90, stack_98);
                    x4 = stack_60;
                    sub_36bb70(x0, x1, x2, x3, x4);
                    w0 = stack_37;
                    if (((w0 >> 0) & 1) != 0) {
                        x0 = *(void*)(x28 + 0x30);
                        x0 = *(void*)(x0 + 0x48);
                        x1 = stack_38[0]; x2 = stack_38[1];
                        *(void*)(x0)[0] = x1; *(void*)(x0)[1] = x2;
                        x1 = stack_48;
                        *(void*)(x0 + 16) = x1;
                        x1 = stack_50;
                        *(void*)(x0 + 0x18) = x1;
                        x1 = stack_58;
                        *(void*)(x0 + 0x80) = x1;
                    }
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                w3 = *(void*)(x2 + 0x11a);
                if (((w3 >> 0) & 1) != 0) {
                    goto label_34b9c0;
                } else {
                    goto label_34b908;
                }
            }
        }
    }
}

