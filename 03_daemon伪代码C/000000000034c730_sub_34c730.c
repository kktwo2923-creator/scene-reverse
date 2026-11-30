// sub_34c730 at 0x34c730, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int32_t sub_34c730()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(w0, x1, x2, x30);
            w0 = stack_8;
            x1 = stack_10;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    if (w0 == 0x1b) {
        x29 = stack_8;
        x30 = stack_0;
        return w0;
    } else {
        if (w0 < 0x41 /* unsigned */) {
            w2 = w0;
            x3 += 0xf40;
            x2 = x3 + (x2 << 3);
            x2 = *(void*)(x2);
            __asm("ubfiz x3, x0, #0x3, #0x20");
            x3 += (x3 << 1);
            x4 += 0x4a0;
            x3 = *(void*)(x4 + x3);
        } else {
            x2 = xzr;
            x3 = xzr;
        }
        if (x2 == 1) {
            x29 = stack_8;
            x30 = stack_0;
            return w0;
        } else {
            stack_40 = x1;
            stack_20 = x2;
            if (x2 != 0) {
label_34c7b0:
                sub_34cb70(w0);
                sub_332ac0(stack_38, stack_20);
                w1 = *(uint64_t*)0x6e55be;
                if (((w1 >> 0) & 1) != 0) {
label_34c7dc:
                    x0 = stack_20;
                    if (x0 != 0) {
label_34c80c:
                        w0 = stack_38;
                        sub_36c5d0(w0);
                        x0 = 0x3e8;
                        sub_36c560(w0);
                        sub_332ac0(stack_38, &sub_34be70);
                        x29 = stack_8;
                        x30 = stack_0;
                        return w0;
                    } else {
                        x0 = stack_40;
                        x0 = *(void*)(x0);
                        x0 = *(void*)(x0 + 8);
                        if (w0 == 0) {
                            goto label_34c80c;
                        } else {
                            wzr = w0 + 6;
                            if (wzr == 0) {
                                goto label_34c80c;
                            } else {
                                x29 = stack_8;
                                x30 = stack_0;
                                return w0;
                            }
                        }
                    }
                } else {
                    w0 = *(uint64_t*)0x6e55bd;
                    if (((w0 >> 0) & 1) == 0) {
                        goto label_34c80c;
                    } else {
                        goto label_34c7dc;
                    }
                }
            } else {
                if (((w3 >> 8) & 1) == 0) {
                    goto label_34c7b0;
                } else {
                    x29 = stack_8;
                    x30 = stack_0;
                    return w0;
                }
            }
        }
    }
}

